package com.doubihuaji.Tool.util;

import android.os.Bundle;
import android.view.View;
import com.doubihuaji.Tool.PublicCode;
import com.doubihuaji.Tool.R;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class FileMergeActivity extends UtilActivity {
    public FileMergeActivity() {
        setActivity(this);
    }

    @Override // com.doubihuaji.Tool.util.UtilActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setTitle("FileMerge");
        setButton("", "", "合并", "");
        setEditHint("请输入要合并的文件夹路径");
        setToolImage(true, false, true, false, false);
        setCopy(true);
        setRWMode(true);
        setRWModeClose(true);
    }

    @Override // com.doubihuaji.Tool.util.UtilActivity
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.btn_encode /* 2131230796 */:
                new Thread(this).start();
                break;
        }
        super.onClick(view);
    }

    @Override // com.doubihuaji.Tool.util.UtilActivity
    public void Main2() {
        String str;
        HandlerMessage handler = getHandler();
        String text = getText();
        if (text != null) {
            try {
                if (text.length() != 0) {
                    if (text.split("\n").length != 1) {
                        handler.setMessage("不支持多路径");
                        handler.sendEmptyMessage(1);
                        return;
                    }
                    File file = new File(text);
                    if (file.exists() && file.isDirectory()) {
                        handler.setMessage("正在处理中...");
                        handler.sendEmptyMessage(0);
                        ArrayList<File> arrayList = new ArrayList<>();
                        for (File file2 : file.listFiles()) {
                            if (file2.isFile()) {
                                arrayList.add(file2);
                            }
                        }
                        handler.addMessage(new StringBuffer().append(new StringBuffer().append("总合并").append(arrayList.size()).toString()).append("份文件").toString());
                        handler.sendEmptyMessage(0);
                        long currentTimeMillis = System.currentTimeMillis();
                        String name = arrayList.get(0).getName();
                        int lastIndexOf = name.lastIndexOf(".");
                        if (lastIndexOf != -1) {
                            str = name.substring(lastIndexOf, name.length());
                        } else {
                            str = ".txt";
                        }
                        String stringBuffer = new StringBuffer().append(text).append(new StringBuffer().append("/#Merge").append(str).toString()).toString();
                        int size = arrayList.size();
                        for (int i = 0; i < size; i++) {
                            FileInputStream fileInputStream = new FileInputStream(arrayList.get(i));
                            byte[] bArr = new byte[5242880];
                            while (true) {
                                int read = fileInputStream.read(bArr);
                                if (read == -1) {
                                    break;
                                }
                                FileOutputStream fileOutputStream = new FileOutputStream(stringBuffer, true);
                                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                                byteArrayOutputStream.write(bArr, 0, read);
                                byteArrayOutputStream.flush();
                                fileOutputStream.write(byteArrayOutputStream.toByteArray());
                                fileOutputStream.close();
                            }
                        }
                        handler.addMessage("合并完成...");
                        handler.addMessage(new StringBuffer().append(new StringBuffer().append("总耗时").append(System.currentTimeMillis() - currentTimeMillis).toString()).append("ms").toString());
                        handler.addMessage(new StringBuffer().append("写出路径：").append(stringBuffer).toString());
                        handler.sendEmptyMessage(0);
                        return;
                    }
                    handler.setMessage("该路径不合法或不是文件夹");
                    handler.sendEmptyMessage(1);
                    return;
                }
            } catch (Exception e) {
                handler.setMessage("写出失败");
                handler.sendEmptyMessage(1);
                try {
                    Thread.sleep(100);
                } catch (InterruptedException e2) {
                }
                handler.setMessage(isDebug() ? PublicCode.getBug(e) : "");
                handler.AddMessage(new StringBuffer().append("出错文件->").append(text).toString());
                handler.sendEmptyMessage(0);
                return;
            }
        }
        handler.setMessage("内容为空");
        handler.sendEmptyMessage(1);
    }
}
