package com.doubihuaji.Tool.util;

import android.os.Bundle;
import android.view.View;
import com.doubihuaji.Tool.PublicCode;
import com.doubihuaji.Tool.R;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

/* loaded from: classes.dex */
public class FileSplitActivity extends UtilActivity implements Runnable {

    private String Method;

    public FileSplitActivity() {
        setActivity(this);
    }

    @Override // com.doubihuaji.Tool.util.UtilActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setTitle("FileSplit");
        setAllAlgorithm(new String[]{"以指定字符拆分文件(str)", "以指定长度拆分文件(str)", "以指定大小拆分文件(byte)", "以指定数量拆分文件(byte)"});
        String str = "";
        setButton("方案", "", "拆分", "");
        setEditHint("请输入要拆分的文件路径");
        switch (getAlgorithmIndex()) {
            case 0:
                str = "分割字符";
                break;
            case HandlerMessage.ToastShow /* 1 */:
                str = "分割长度";
                break;
            case 2:
                str = "分割大小(单位：B)";
                break;
            case 3:
                str = "分割数量";
                break;
        }
        this.Method = str;
        setKEYEditText(str);
        setToolImage(true, false, true, false, false);
        setCopy(true);
        setRWMode(true);
        setRWModeClose(true);
    }

    @Override // com.doubihuaji.Tool.util.UtilActivity
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.btn_algorithm /* 2131230794 */:
                AlgorithmListDialog("方案", getAllAlgorithm(), getAlgorithmIndex());
                break;
            case R.id.btn_encode /* 2131230796 */:
                new Thread(this).start();
                break;
        }
        super.onClick(view);
    }

    @Override // com.doubihuaji.Tool.util.UtilActivity
    public void onDialogResult(int i, String str) {
        String str2;
        super.onDialogResult(i, str);
        switch (i) {
            case 0:
                str2 = "分割字符";
                break;
            case HandlerMessage.ToastShow /* 1 */:
                str2 = "分割长度";
                break;
            case 2:
                str2 = "分割大小(单位：B)";
                break;
            case 3:
                str2 = "分割数量";
                break;
            default:
                str2 = "";
                break;
        }
        this.Method = str2;
        setKEYEditTextHint(str2);
    }

    @Override // com.doubihuaji.Tool.util.UtilActivity, java.lang.Runnable
    public void run() {
        Main2();
    }

    @Override // com.doubihuaji.Tool.util.UtilActivity
    public void Main2() {
        String str;
        byte[] bArr;
        HandlerMessage handler = getHandler();
        String text = getText();
        String algorithmType = getAlgorithmType();
        if (text != null) {
            try {
                if (text.length() != 0) {
                    if (algorithmType != null && algorithmType.length() != 0) {
                        if (text.split("\n").length != 1) {
                            handler.setMessage("不支持多路径");
                            handler.sendEmptyMessage(1);
                            return;
                        }
                        File file = new File(text);
                        if (file.exists() && file.isFile()) {
                            Object[] objArr = null;
                            String str2 = new String(getKEYBytes());
                            if (str2.length() == 0) {
                                handler.setMessage(new StringBuffer().append(this.Method).append("为空").toString());
                                handler.sendEmptyMessage(1);
                                return;
                            }
                            handler.setMessage("正在处理中...");
                            handler.sendEmptyMessage(0);
                            long currentTimeMillis = System.currentTimeMillis();
                            switch (getAlgorithmIndex()) {
                                case 0:
                                    objArr = ReadString(text).split(str2);
                                    break;
                                case HandlerMessage.ToastShow /* 1 */:
                                    objArr = StrSplit(text, str2);
                                    break;
                                case 2:
                                    objArr = ByteSplit(text, str2, 0);
                                    break;
                                case 3:
                                    objArr = ByteSplit(text, str2, 1);
                                    break;
                            }
                            String stringBuffer = new StringBuffer().append(file.getParent()).append("/Split").toString();
                            new File(stringBuffer).mkdir();
                            String stringBuffer2 = new StringBuffer().append(stringBuffer).append("/").toString();
                            String name = file.getName();
                            int lastIndexOf = name.lastIndexOf(".");
                            if (lastIndexOf != -1) {
                                str = name.substring(lastIndexOf, name.length());
                            } else {
                                str = ".txt";
                            }
                            for (int i = 0; i < objArr.length; i++) {
                                String stringBuffer3 = new StringBuffer().append(new StringBuffer().append(stringBuffer2).append(i).toString()).append(str).toString();
                                Object obj = objArr[i];
                                try {
                                    if (obj.getClass() == Class.forName("java.lang.String")) {
                                        bArr = ((String) obj).getBytes();
                                    } else {
                                        bArr = (byte[]) obj;
                                    }
                                    WriteBytes(stringBuffer3, bArr);
                                } catch (ClassNotFoundException e) {
                                    throw new NoClassDefFoundError(e.getMessage());
                                }
                            }
                            handler.addMessage(new StringBuffer().append(new StringBuffer().append("总拆分").append(objArr.length).toString()).append("份文件").toString());
                            handler.addMessage(new StringBuffer().append(new StringBuffer().append("总耗时：").append(System.currentTimeMillis() - currentTimeMillis).toString()).append("ms").toString());
                            handler.addMessage(new StringBuffer().append("写出路径：").append(stringBuffer2).toString());
                            handler.sendEmptyMessage(0);
                            return;
                        }
                        handler.setMessage("该路径不合法或不是文件");
                        handler.sendEmptyMessage(1);
                        return;
                    }
                    handler.setMessage("方案为空");
                    handler.sendEmptyMessage(1);
                    return;
                }
            } catch (Exception e2) {
                handler.setMessage("写出失败");
                handler.sendEmptyMessage(1);
                try {
                    Thread.sleep(100);
                } catch (InterruptedException e3) {
                }
                handler.setMessage(isDebug() ? PublicCode.getBug(e2) : "");
                handler.AddMessage(new StringBuffer().append("出错文件->").append(text).toString());
                handler.sendEmptyMessage(0);
                return;
            }
        }
        handler.setMessage("内容为空");
        handler.sendEmptyMessage(1);
    }

    private Object[] StrSplit(String str, String str2) throws Exception {
        int i;
        String ReadString = ReadString(str);
        int length = ReadString.length();
        int intValue = Integer.valueOf(str2).intValue();
        int i2 = length / intValue;
        int i3 = length % intValue;
        if (i3 == 0) {
            i = i2;
        } else {
            i = i2 + 1;
        }
        String[] strArr = new String[i];
        int i4 = 0;
        int i5 = intValue;
        int i6 = 0;
        int i7 = 2;
        while (i4 < i2) {
            strArr[i4] = ReadString.substring(i6, i5);
            int i8 = i7 * intValue;
            i7++;
            i4++;
            int i9 = i5;
            i5 = i8;
            i6 = i9;
        }
        if (i3 != 0) {
            strArr[i - 1] = ReadString.substring(length - i3, length);
        }
        return strArr;
    }

    private Object[] ByteSplit(String str, String str2, int i) throws IOException {
        int i2;
        byte[] ReadBytes = ReadBytes(str);
        int length = ReadBytes.length;
        int intValue = Integer.valueOf(str2).intValue();
        if (i == 1) {
            intValue = length / intValue;
        }
        int i3 = length / intValue;
        int i4 = length % intValue;
        if (i4 != 0 && i == 0) {
            i2 = i3 + 1;
        } else {
            i2 = i3;
        }
        byte[][] bArr = new byte[i2][];
        int i5 = 0;
        int i6 = 1;
        for (int i7 = 0; i7 < i3; i7++) {
            byte[] bArr2 = new byte[intValue];
            System.arraycopy(ReadBytes, i5, bArr2, 0, intValue);
            bArr[i7] = bArr2;
            i5 = intValue * i6;
            i6++;
        }
        if (i4 != 0) {
            if (i == 0) {
                byte[] bArr3 = new byte[i4];
                System.arraycopy(ReadBytes, length - i4, bArr3, 0, i4);
                bArr[i2 - 1] = bArr3;
            } else {
                int i8 = length - i4;
                int i9 = i2 - 1;
                int length2 = bArr[i9].length;
                int i10 = i4 + length2;
                byte[] bArr4 = new byte[i10];
                System.arraycopy(ReadBytes, i8 - length2, bArr4, 0, i10);
                bArr[i9] = bArr4;
            }
        }
        return bArr;
    }

    private void ByteSplit2(String str, String str2, int i) throws Exception {
        String substring;
        HandlerMessage handler = getHandler();
        File file = new File(str);
        String stringBuffer = new StringBuffer().append(file.getParent()).append("/Split").toString();
        File file2 = new File(stringBuffer);
        int i2 = 0;
        if (file2.exists()) {
            handler.setMessage("存在路径：");
            handler.addMessage(stringBuffer);
            handler.sendEmptyMessage(0);
            return;
        }
        file2.mkdir();
        String stringBuffer2 = new StringBuffer().append(stringBuffer).append("/").toString();
        String name = file.getName();
        int lastIndexOf = name.lastIndexOf(".");
        if (lastIndexOf == -1) {
            substring = ".txt";
        } else {
            substring = name.substring(lastIndexOf, name.length());
        }
        long longValue = Long.valueOf(str2).longValue();
        int length = (int) (file.length() / longValue);
        if (((int) (file.length() % longValue)) != 0) {
            length++;
        }
        long currentTimeMillis = System.currentTimeMillis();
        String[] strArr = new String[length];
        int i3 = 0;
        while (i3 < length) {
            strArr[i3] = new StringBuffer().append(new StringBuffer().append(stringBuffer2).append(i3).toString()).append(substring).toString();
            i3++;
            handler = handler;
            i2 = 0;
        }
        FileInputStream fileInputStream = new FileInputStream(file);
        int i4 = 0;
        while (i4 < length) {
            String str3 = strArr[i4];
            long length2 = new File(str3).length();
            while (length2 != longValue) {
                byte[] Buffer = Buffer(longValue);
                if (longValue < length2 + Buffer.length) {
                    Buffer = new byte[(int) (longValue - length2)];
                }
                int read = fileInputStream.read(Buffer);
                if (read == -1) {
                    break;
                }
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                FileOutputStream fileOutputStream = new FileOutputStream(str3, true);
                byteArrayOutputStream.write(Buffer, 0, read);
                fileOutputStream.write(byteArrayOutputStream.toByteArray());
                fileOutputStream.close();
                length2 += Buffer.length;
                handler = handler;
            }
            i4++;
            i2 = 0;
        }
        handler.addMessage(new StringBuffer().append(new StringBuffer().append("总拆分").append(length).toString()).append("份文件").toString());
        handler.addMessage(new StringBuffer().append(new StringBuffer().append("总耗时：").append(System.currentTimeMillis() - currentTimeMillis).toString()).append("ms").toString());
        handler.addMessage(new StringBuffer().append("写出路径：").append(stringBuffer2).toString());
        handler.sendEmptyMessage(i2);
    }

    private byte[] Buffer(long j) {
        if (j < 3145728) {
            return new byte[(int) j];
        }
        return new byte[3145728];
    }
}
