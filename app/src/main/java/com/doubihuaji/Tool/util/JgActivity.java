package com.doubihuaji.Tool.util;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.pm.PackageInfo;
import android.os.Bundle;
import android.os.Looper;
import android.view.View;
import com.doubihuaji.Tool.PublicCode;
import com.doubihuaji.Tool.R;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.MessageDigest;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class JgActivity extends UtilActivity {
    private String application;

    public JgActivity() {
        setActivity(this);
    }

    @Override // com.doubihuaji.Tool.util.UtilActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setTitle("APK Decryption");
        setEditHint("请输入App路径");
        setRWModeClose(true);
        DialogShow("提示", "支持解密随风加固2.1-2.2版本和arm加固");
        setAllAlgorithm(new String[]{"随风加固", "Arm加固"});
        setButton("类型", "", "解密", "");
        setToolImage(true, false, true, false, false);
        setCopy(true);
    }

    @Override // com.doubihuaji.Tool.util.UtilActivity
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.btn_algorithm /* 2131230794 */:
                AlgorithmListDialog("类型", getAllAlgorithm(), getAlgorithmIndex());
                break;
            case R.id.btn_encode /* 2131230796 */:
                new Thread(this).start();
                break;
            case R.id.btn_copy_result /* 2131230800 */:
                if (this.application != null) {
                    ((ClipboardManager) getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText(null, this.application));
                    Toast("application入口已复制到剪贴板");
                    return;
                }
                return;
        }
        super.onClick(view);
    }

    @Override // com.doubihuaji.Tool.util.UtilActivity, java.lang.Runnable
    public void run() {
        Looper.prepare();
        HandlerMessage handler = getHandler();
        String text = getText();
        File file = new File(text);
        if (!file.exists() || !file.isFile()) {
            handler.setMessage("请输入有效apk文件路径");
            handler.sendEmptyMessage(1);
        } else if (getAlgorithmIndex() == -1) {
            handler.setMessage("还没选择加固类型");
            handler.sendEmptyMessage(1);
        } else if (getAlgorithmIndex() == 0) {
            suifeng21(handler, text);
        } else if (getAlgorithmIndex() == 1) {
            Arm(handler, text);
        }
    }

    private void Arm(HandlerMessage handlerMessage, String str) {
        String parent = new File(str).getParent();
        int i = 0;
        try {
            handlerMessage.setMessage("正在解析APK：");
            handlerMessage.addMessage(str);
            handlerMessage.sendEmptyMessage(0);
            long j = 250;
            Thread.sleep(j);
            ZipFile zipFile = new ZipFile(str);
            handlerMessage.addMessage("解析assets目录获取真实dex");
            handlerMessage.sendEmptyMessage(0);
            long j2 = 500;
            Thread.sleep(j2);
            handlerMessage.addMessage("解密Dex...");
            handlerMessage.sendEmptyMessage(0);
            int i2 = 1;
            int i3 = 1;
            while (true) {
                String stringBuffer = i3 == i2 ? new StringBuffer().append("assets/classes").append(".dex").toString() : new StringBuffer().append(new StringBuffer().append("assets/classes").append(i3).toString()).append(".dex").toString();
                i3++;
                ZipEntry entry = zipFile.getEntry(stringBuffer);
                if (entry == null) {
                    break;
                }
                byte[] read = read(zipFile.getInputStream(entry));
                for (int i4 = 0; i4 < read.length; i4++) {
                    read[i4] = (byte) ((~read[i4]) & 255);
                }
                String stringBuffer2 = new StringBuffer().append(parent).append(stringBuffer.replace("assets", "")).toString();
                handlerMessage.addMessage("写出解密dex文件：");
                handlerMessage.addMessage(stringBuffer2);
                handlerMessage.sendEmptyMessage(0);
                FileOutputStream fileOutputStream = new FileOutputStream(stringBuffer2);
                fileOutputStream.write(read);
                fileOutputStream.close();
                i = 0;
                i2 = 1;
            }
            handlerMessage.addMessage("读取数据文件：Classes.dex");
            handlerMessage.sendEmptyMessage(i);
            byte[] read2 = read(zipFile.getInputStream(zipFile.getEntry("classes.dex")));
            String stringBuffer3 = new StringBuffer().append(parent).append("/Data.dex").toString();
            FileOutputStream fileOutputStream2 = new FileOutputStream(stringBuffer3);
            fileOutputStream2.write(read2);
            fileOutputStream2.close();
            handlerMessage.addMessage("解析原Application...");
            handlerMessage.sendEmptyMessage(i);
            Thread.sleep(j);
            Runtime runtime = Runtime.getRuntime();
            String[] strArr = new String[3];
            strArr[i] = "/apex/com.android.art/bin/dexdump";
            strArr[i2] = "-d";
            strArr[2] = stringBuffer3;
            String str2 = new String(read(runtime.exec(strArr).getInputStream()));
            String[] split = str2.split("\n");
            int i5 = 0;
            while (true) {
                if (i5 >= split.length) {
                    break;
                }
                String trim = split[i5].trim();
                if (trim.startsWith("value")) {
                    str2 = trim;
                    break;
                }
                i5++;
            }
            this.application = str2.split("\"")[i2];
            handlerMessage.addMessage("Application：");
            handlerMessage.addMessage(this.application);
            handlerMessage.sendEmptyMessage(i);
            new File(stringBuffer3).delete();
            Thread.sleep(j2);
            handlerMessage.setMessage("解密成功");
            handlerMessage.sendEmptyMessage(i2);
        } catch (Exception e) {
            handlerMessage.setMessage(PublicCode.getBug(e));
            handlerMessage.sendEmptyMessage(0);
        }
    }

    @SuppressWarnings("deprecation")
    private void suifeng21(HandlerMessage handlerMessage, String str) {
        File file;
        String stringBuffer = new StringBuffer().append("src/").append(MD5("application")).toString();
        try {
            handlerMessage.setMessage("正在解压APK：");
            handlerMessage.addMessage(str);
            handlerMessage.sendEmptyMessage(0);
            ZipFile zipFile = new ZipFile(str);
            ZipEntry entry = zipFile.getEntry(stringBuffer);
            handlerMessage.addMessage("读取数据文件：");
            handlerMessage.addMessage(entry.getName());
            handlerMessage.sendEmptyMessage(0);
            PackageInfo packageArchiveInfo = getPackageManager().getPackageArchiveInfo(str, 1);
            String substring = MD5(packageArchiveInfo.packageName).substring(8, 24);
            handlerMessage.addMessage("获取主要密钥：");
            handlerMessage.addMessage(packageArchiveInfo.packageName);
            handlerMessage.sendEmptyMessage(0);
            Cipher cipher = Cipher.getInstance("AES/ECB/PKCS5Padding");
            cipher.init(2, new SecretKeySpec(substring.getBytes(), "AES"));
            String str2 = new String(cipher.doFinal(read(zipFile.getInputStream(entry))));
            handlerMessage.addMessage("解密数据文件：");
            handlerMessage.addMessage(str2);
            handlerMessage.sendEmptyMessage(0);
            JSONObject jSONObject = new JSONObject(str2);
            String string = jSONObject.getString("application");
            this.application = string;
            handlerMessage.addMessage("获取原Application入口：");
            handlerMessage.addMessage(string);
            handlerMessage.addMessage("正在解密dex...\n");
            handlerMessage.sendEmptyMessage(0);
            File file2 = new File(new StringBuffer().append(new File(str).getParent()).append("/Dex").toString());
            file2.mkdir();
            String stringBuffer2 = new StringBuffer().append(file2.getPath()).append("/classes").toString();
            int i = 1;
            for (String str3 : jSONObject.getString("dex").split(",")) {
                byte[] de = de(read(zipFile.getInputStream(zipFile.getEntry(new StringBuffer().append("src/").append(str3).toString()))), packageArchiveInfo.packageName);
                if (i != 1) {
                    file = new File(new StringBuffer().append(new StringBuffer().append(stringBuffer2).append(i).toString()).append(".dex").toString());
                } else {
                    file = new File(new StringBuffer().append(stringBuffer2).append(".dex").toString());
                }
                FileOutputStream fileOutputStream = new FileOutputStream(file);
                fileOutputStream.write(de);
                fileOutputStream.close();
                i++;
                handlerMessage.addMessage("写出解密dex文件：");
                handlerMessage.addMessage(file.getPath());
                handlerMessage.sendEmptyMessage(0);
            }
            Thread.sleep(500);
            handlerMessage.setMessage("解密成功");
            handlerMessage.sendEmptyMessage(1);
        } catch (Exception e) {
            handlerMessage.setMessage(PublicCode.getBug(e));
            handlerMessage.sendEmptyMessage(0);
        }
    }

    private byte[] de(byte[] bArr, String str) {
        byte[] bytes = str.getBytes();
        byte[] bArr2 = new byte[bArr.length];
        for (int i = 0; i < bArr.length; i++) {
            bArr2[i] = (byte) (bArr[i] ^ bytes[i % bytes.length]);
        }
        return bArr2;
    }

    private byte[] read(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[1024];
        while (true) {
            int read = inputStream.read(bArr);
            if (read != -1) {
                byteArrayOutputStream.write(bArr, 0, read);
            } else {
                byteArrayOutputStream.flush();
                return byteArrayOutputStream.toByteArray();
            }
        }
    }

    private String MD5(String str) {
        try {
            return Byte2Hex(MessageDigest.getInstance("MD5").digest(str.getBytes()));
        } catch (Exception e) {
            return null;
        }
    }
}
