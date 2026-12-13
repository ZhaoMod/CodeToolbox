package com.doubihuaji.Tool.util;

import android.os.Bundle;
import android.view.View;
import com.doubihuaji.Tool.PublicCode;
import com.doubihuaji.Tool.R;
import java.io.File;

/* loaded from: classes.dex */
public class FileByteActivity extends UtilActivity {
    public FileByteActivity() {
        setActivity(this);
    }

    @Override // com.doubihuaji.Tool.util.UtilActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setTitle("FileByte");
        setAllAlgorithm(new String[]{"FileByteActivity"});
        setButton("", "", "对比", "");
        setEditHint("请输入两个需要比较的文件路径，用回车隔开\n例子：\n/storage/emulated/0/1.so\n/storage/emulated/0/2.so");
        setToolImage(true, false, true, true, false);
        setCopy(true);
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
    public String main() {
        HandlerMessage handler = getHandler();
        try {
            String text = getText();
            int i = 1;
            if (text != null && text.length() != 0) {
                String[] split = text.split("\n");
                if (split.length != 2) {
                    handler.setMessage("请输入两个需要对比的文件路径");
                    handler.sendEmptyMessage(1);
                    return null;
                }
                File file = new File(split[0]);
                if (file.exists() && file.isFile()) {
                    File file2 = new File(split[1]);
                    if (file2.exists() && file2.isFile()) {
                        byte[] ReadBytes = ReadBytes(file);
                        byte[] ReadBytes2 = ReadBytes(file2);
                        if (ReadBytes.length != ReadBytes2.length) {
                            handler.setMessage("两个文件字节长度不一致");
                            handler.sendEmptyMessage(1);
                            return null;
                        }
                        StringBuffer stringBuffer = new StringBuffer();
                        stringBuffer.append("File1：").append(file.getPath()).append("\n").append("File2：").append(file2.getPath()).append("\n\n");
                        StringBuffer stringBuffer2 = null;
                        StringBuffer stringBuffer3 = null;
                        for (int i2 = 0; i2 < ReadBytes.length; i2++) {
                            byte b = ReadBytes[i2];
                            byte b2 = ReadBytes2[i2];
                            if (b == b2) {
                                if (stringBuffer2 != null) {
                                    int length = stringBuffer2.length();
                                    int length2 = stringBuffer3.length();
                                    stringBuffer.append(stringBuffer2.delete(length - 1, length)).append("\n").append(stringBuffer3.delete(length2 - 1, length2)).append("\n\n");
                                    i++;
                                    stringBuffer2 = null;
                                    stringBuffer3 = null;
                                }
                            } else {
                                if (stringBuffer2 == null) {
                                    stringBuffer.append("[第").append(i).append("处不同偏移地址(Hex) -> ").append(Integer.toHexString(i2)).append("]\n");
                                    stringBuffer2 = new StringBuffer("File1");
                                    stringBuffer2.append("(Hex)：\n");
                                    stringBuffer3 = new StringBuffer("File2");
                                    stringBuffer3.append("(Hex)：\n");
                                }
                                stringBuffer2.append(BytetoString(b)).append(" ");
                                stringBuffer3.append(BytetoString(b2)).append(" ");
                            }
                        }
                        return stringBuffer.toString();
                    }
                    handler.setMessage(new StringBuffer().append("无效文件2：").append(split[1]).toString());
                    handler.sendEmptyMessage(1);
                    return null;
                }
                handler.setMessage(new StringBuffer().append("无效文件1：").append(split[0]).toString());
                handler.sendEmptyMessage(1);
                return null;
            }
            handler.setMessage("内容为空");
            handler.sendEmptyMessage(1);
            return null;
        } catch (Exception e) {
            return PublicCode.getBug(e);
        }
    }

    private String BytetoString(byte b) {
        StringBuffer stringBuffer = new StringBuffer();
        int i = b & 255;
        if (i < 16) {
            stringBuffer.append("0");
        }
        stringBuffer.append(Integer.toHexString(i));
        return stringBuffer.toString();
    }
}
