package com.doubihuaji.Tool.util;

import android.app.AlertDialog;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.pm.Signature;
import android.content.res.XmlResourceParser;
import android.os.Bundle;
import android.os.Looper;
import android.util.Base64;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Switch;
import com.doubihuaji.Tool.PublicCode;
import com.doubihuaji.Tool.R;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.InputStream;
import java.lang.reflect.Constructor;
import java.security.KeyFactory;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.MessageDigest;
import java.security.spec.X509EncodedKeySpec;
import java.util.Random;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class StubActivity extends UtilActivity {
    private Switch Switch_Class;
    private Switch Switch_Frame;
    private Switch Switch_Load;
    private Switch Switch_Local;
    private Switch Switch_Name;
    private Switch Switch_Sign;
    private Switch Switch_Virtual;
    private Switch Switch_Xposed;
    private View config;

    public StubActivity() {
        setActivity(this);
    }

    @Override // com.doubihuaji.Tool.util.UtilActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setTitle("StubApp");
        setEditHint("请输入Apk路径");
        setRWModeClose(true);
        setRWMode(true);
        setAllAlgorithm(new String[]{"StubActivity"});
        setButton("", "", "加密", "");
        setToolImage(true, false, true, false, false);
        setCopy(true);
        setLowerDIYToolImage(R.drawable.ic_config, 8);
    }

    @Override // com.doubihuaji.Tool.util.UtilActivity
    public void onClick(View view) {
        boolean z = true;
        switch (view.getId()) {
            case R.id.btn_encode /* 2131230796 */:
                new Thread(this).start();
                break;
            case R.id.btn_copy_result /* 2131230800 */:
                ((ClipboardManager) getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText(null, "com.doubihuaji.StubApp"));
                Toast("加固入口已复制到剪贴板");
                return;
            case R.id.btn_tool_1 /* 2131230808 */:
                AlertDialog.Builder builder = new AlertDialog.Builder(this, R.style.theme_dialog_alert);
                View inflate = LayoutInflater.from(this).inflate(R.drawable.view_config_panel, (ViewGroup) null);
                this.config = inflate;
                Switch r0 = (Switch) inflate.findViewById(R.id.switch_verify_signature);
                this.Switch_Sign = r0;
                r0.setChecked(getSPBoolean("Switch_Sign", false));
                Switch r02 = (Switch) this.config.findViewById(R.id.switch_verify_package);
                this.Switch_Name = r02;
                r02.setChecked(getSPBoolean("Switch_Name", false));
                Switch r03 = (Switch) this.config.findViewById(R.id.switch_verify_class_count);
                this.Switch_Class = r03;
                r03.setChecked(getSPBoolean("Switch_Class", false));
                Switch r04 = (Switch) this.config.findViewById(R.id.switch_verify_framework);
                this.Switch_Frame = r04;
                r04.setChecked(getSPBoolean("Switch_Frame", false));
                Switch r05 = (Switch) this.config.findViewById(R.id.switch_verify_virtual_machine);
                this.Switch_Virtual = r05;
                r05.setChecked(getSPBoolean("Switch_Virtual", false));
                Switch r06 = (Switch) this.config.findViewById(R.id.switch_verify_xposed);
                this.Switch_Xposed = r06;
                r06.setChecked(getSPBoolean("Switch_Xposed", false));
                Switch r07 = (Switch) this.config.findViewById(R.id.switch_dex_release_delete);
                this.Switch_Local = r07;
                r07.setChecked(getSPBoolean("Switch_Local", false));
                this.Switch_Load = (Switch) this.config.findViewById(R.id.switch_dex_no_landing);
                boolean sPBoolean = getSPBoolean("Switch_Load", false);
                this.config.findViewById(R.id.row_dex_release_delete).setVisibility(sPBoolean ? 8 : 0);
                this.Switch_Load.setChecked(sPBoolean);
                builder.setView(this.config).show();
                return;
            case R.id.row_verify_signature /* 2131230837 */:
                if (this.Switch_Sign.isChecked()) {
                    this.Switch_Sign.setChecked(false);
                    z = false;
                } else {
                    this.Switch_Sign.setChecked(true);
                }
                setSPBoolean("Switch_Sign", z);
                return;
            case R.id.row_verify_package /* 2131230839 */:
                if (this.Switch_Name.isChecked()) {
                    this.Switch_Name.setChecked(false);
                    z = false;
                } else {
                    this.Switch_Name.setChecked(true);
                }
                setSPBoolean("Switch_Name", z);
                return;
            case R.id.row_verify_class_count /* 2131230841 */:
                if (this.Switch_Class.isChecked()) {
                    this.Switch_Class.setChecked(false);
                    z = false;
                } else {
                    this.Switch_Class.setChecked(true);
                }
                setSPBoolean("Switch_Class", z);
                return;
            case R.id.row_verify_framework /* 2131230843 */:
                if (this.Switch_Frame.isChecked()) {
                    this.Switch_Frame.setChecked(false);
                    z = false;
                } else {
                    this.Switch_Frame.setChecked(true);
                }
                setSPBoolean("Switch_Frame", z);
                return;
            case R.id.row_verify_virtual_machine /* 2131230845 */:
                if (this.Switch_Virtual.isChecked()) {
                    this.Switch_Virtual.setChecked(false);
                    z = false;
                } else {
                    this.Switch_Virtual.setChecked(true);
                }
                setSPBoolean("Switch_Virtual", z);
                return;
            case R.id.row_verify_xposed /* 2131230847 */:
                if (this.Switch_Xposed.isChecked()) {
                    this.Switch_Xposed.setChecked(false);
                    z = false;
                } else {
                    this.Switch_Xposed.setChecked(true);
                }
                setSPBoolean("Switch_Xposed", z);
                return;
            case R.id.row_dex_release_delete /* 2131230849 */:
                if (this.Switch_Local.isChecked()) {
                    this.Switch_Local.setChecked(false);
                    z = false;
                } else {
                    this.Switch_Local.setChecked(true);
                }
                setSPBoolean("Switch_Local", z);
                return;
            case R.id.row_dex_no_landing /* 2131230851 */:
                if (this.Switch_Load.isChecked()) {
                    this.Switch_Load.setChecked(false);
                    z = false;
                } else {
                    this.Switch_Load.setChecked(true);
                }
                setSPBoolean("Switch_Load", z);
                this.config.findViewById(R.id.row_dex_release_delete).setVisibility(z ? 8 : 0);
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
        } else {
            jm(text);
        }
    }

    private void Additional(String str, JSONObject jSONObject) throws Exception {
        HandlerMessage handler = getHandler();
        if (getSPBoolean("Switch_Sign", false)) {
            handler.addMessage("正在添加签名校验...");
            handler.sendEmptyMessage(0);
            Signature PackageParser = PackageParser(str);
            if (PackageParser != null) {
                byte[] digest = MessageDigest.getInstance("MD5").digest(PackageParser.toByteArray());
                handler.addMessage("解析签名MD5：");
                handler.addMessage(Byte2Hex(digest));
                handler.sendEmptyMessage(0);
                jSONObject.put("MD5", Base64.encodeToString(digest, 0).replace("\n", ""));
                handler.addMessage("添加成功");
                handler.sendEmptyMessage(0);
            } else {
                handler.addMessage("添加失败：应用未签名");
                handler.sendEmptyMessage(0);
            }
        }
        if (getSPBoolean("Switch_Name", false)) {
            handler.addMessage("正在添加包名校验...");
            handler.sendEmptyMessage(0);
            String packageName = getPackageName(str);
            if (packageName != null) {
                handler.addMessage("解析包名：");
                handler.addMessage(packageName);
                handler.sendEmptyMessage(0);
                jSONObject.put("Name", packageName);
                handler.addMessage("添加成功");
                handler.sendEmptyMessage(0);
            } else {
                handler.addMessage("添加失败：未找到包名");
                handler.sendEmptyMessage(0);
            }
        }
        if (getSPBoolean("Switch_Class", false)) {
            handler.addMessage("正在添加类数量校验...");
            handler.sendEmptyMessage(0);
            jSONObject.put("DexNum", "ClassNum");
            handler.addMessage("添加成功");
            handler.sendEmptyMessage(0);
        }
        if (getSPBoolean("Switch_Frame", false)) {
            handler.addMessage("正在添加框架校验...");
            handler.sendEmptyMessage(0);
            jSONObject.put("Frame", "android.content.pm.IPackageManager$Stub$Proxy");
            handler.addMessage("添加成功");
            handler.sendEmptyMessage(0);
        }
        if (getSPBoolean("Switch_Virtual", false)) {
            handler.addMessage("正在添加虚拟机校验...");
            handler.sendEmptyMessage(0);
            jSONObject.put("Virtual", "sensor");
            handler.addMessage("添加成功");
            handler.sendEmptyMessage(0);
        }
        if (getSPBoolean("Switch_Xposed", false)) {
            handler.addMessage("正在添加Xposed校验...");
            handler.sendEmptyMessage(0);
            jSONObject.put("Xposed", "de.robv.android.xposed.XposedHelpers");
            handler.addMessage("添加成功");
            handler.sendEmptyMessage(0);
        }
        boolean sPBoolean = getSPBoolean("Switch_Load", false);
        if (getSPBoolean("Switch_Local", false) && !sPBoolean) {
            handler.addMessage("Dex释放本地并加载完后删除...");
            handler.sendEmptyMessage(0);
            jSONObject.put("Delete", true);
        }
        if (sPBoolean) {
            handler.addMessage("Dex不落地加载...");
            handler.sendEmptyMessage(0);
            jSONObject.put("ByteLoad", true);
        }
    }

    private String getPackageName(String str) {
        try {
            ZipFile zipFile = new ZipFile(str);
            InputStream inputStream = zipFile.getInputStream(zipFile.getEntry("AndroidManifest.xml"));
            Class<?> cls = Class.forName("android.content.res.XmlBlock");
            Class<?>[] clsArr = new Class<?>[1];
            try {
                clsArr[0] = Class.forName("[B");
                XmlResourceParser xmlResourceParser = (XmlResourceParser) cls.getMethod("newParser", new Class<?>[0]).invoke(cls.getConstructor(clsArr).newInstance(ReadBytes(inputStream)), new Object[0]);
                for (int eventType = xmlResourceParser.getEventType(); eventType != 1; eventType = xmlResourceParser.next()) {
                    if (eventType == 2 && xmlResourceParser.getName().equals("manifest")) {
                        return xmlResourceParser.getAttributeValue(null, "package");
                    }
                }
            } catch (ClassNotFoundException e) {
                throw new NoClassDefFoundError(e.getMessage());
            }
        } catch (Exception e2) {
        }
        return null;
    }

    private Signature PackageParser(String str) {
        try {
            Class<?> cls = Class.forName("android.content.pm.PackageParser");
            Object newInstance = cls.newInstance();
            Class<?>[] clsArr = new Class<?>[2];
            try {
                clsArr[0] = Class.forName("java.io.File");
                clsArr[1] = Integer.TYPE;
                Object invoke = cls.getMethod("parsePackage", clsArr).invoke(newInstance, new File(str), Integer.valueOf(0));
                Class<?> cls2 = Class.forName("android.content.pm.PackageParser$Package");
                cls.getMethod("collectCertificates", cls2, Boolean.TYPE).invoke(null, invoke, Boolean.valueOf(true));
                return ((Signature[]) Class.forName("android.content.pm.PackageParser$SigningDetails").getField("signatures").get(cls2.getField("mSigningDetails").get(invoke)))[0];
            } catch (ClassNotFoundException e) {
                throw new NoClassDefFoundError(e.getMessage());
            }
        } catch (Exception e2) {
            return null;
        }
    }

    private void jm(String str) {
        Random random;
        String stringBuffer;
        Random random2;
        JSONObject jSONObject;
        long j;
        String str2 = str;
        String str3 = "RSA";
        String str4 = "\n";
        HandlerMessage handler = getHandler();
        try {
            handler.setMessage("初始化...");
            handler.sendEmptyMessage(0);
            ZipFile zipFile = new ZipFile(str2);
            JSONObject jSONObject2 = new JSONObject();
            JSONArray jSONArray = new JSONArray();
            byte[] ReadBytes = ReadBytes(getAssets().open("jiagu.dex"));
            long j2 = 250;
            Thread.sleep(j2);
            handler.addMessage("正在处理dex...");
            handler.sendEmptyMessage(0);
            String str5 = "classes";
            Random random3 = new Random();
            int i = 1;
            int i2 = 1;
            int i3 = 0;
            while (true) {
                if (i2 == i) {
                    stringBuffer = new StringBuffer().append(str5).append(".dex").toString();
                    random = random3;
                } else {
                    random = random3;
                    stringBuffer = new StringBuffer().append(new StringBuffer().append(str5).append(i2).toString()).append(".dex").toString();
                }
                ZipEntry entry = zipFile.getEntry(stringBuffer);
                String str6 = str5;
                String str7 = "";
                if (entry != null) {
                    handler.addMessage(stringBuffer);
                    String str8 = str3;
                    handler.sendEmptyMessage(0);
                    byte[] bArr = {(byte) 10};
                    byte[] ReadBytes2 = ReadBytes(zipFile.getInputStream(entry));
                    String str9 = str4;
                    Random random4 = random;
                    int nextInt = random4.nextInt(10000);
                    ZipFile zipFile2 = zipFile;
                    int nextInt2 = random4.nextInt(3);
                    switch (nextInt2) {
                        case 0:
                            random2 = random4;
                            jSONObject = jSONObject2;
                            j = j2;
                            for (int i4 = 0; i4 < ReadBytes2.length; i4++) {
                                ReadBytes2[i4] = (byte) ((ReadBytes2[i4] ^ nextInt) & 255);
                            }
                            break;
                        case HandlerMessage.ToastShow /* 1 */:
                            random2 = random4;
                            jSONObject = jSONObject2;
                            j = j2;
                            Cipher cipher = Cipher.getInstance("AES/ECB/Pkcs7Padding");
                            str7 = RandomKey(16);
                            cipher.init(1, new SecretKeySpec(str7.getBytes(), "AES"));
                            ReadBytes2 = cipher.doFinal(ReadBytes2);
                            break;
                        case 2:
                            Cipher cipher2 = Cipher.getInstance("DES/ECB/Pkcs7Padding");
                            random2 = random4;
                            String RandomKey = RandomKey(8);
                            jSONObject = jSONObject2;
                            j = j2;
                            cipher2.init(1, new SecretKeySpec(RandomKey.getBytes(), "DES"));
                            ReadBytes2 = cipher2.doFinal(ReadBytes2);
                            str7 = RandomKey;
                            break;
                        default:
                            random2 = random4;
                            jSONObject = jSONObject2;
                            j = j2;
                            break;
                    }
                    byte[] addBytes = addBytes(bArr, ReadBytes2);
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("Name", new StringBuffer().append("/").append(stringBuffer).toString()).put("StartIndex", ReadBytes.length + 1).put("Length", addBytes.length - 1).put("Xor", nextInt).put("Algorithm", nextInt2).put("Key", str7);
                    int i5 = i3;
                    jSONArray.put(i5, jSONObject3);
                    ReadBytes = addBytes(ReadBytes, addBytes);
                    i2++;
                    i3 = i5 + 1;
                    str2 = str;
                    zipFile = zipFile2;
                    str5 = str6;
                    str3 = str8;
                    str4 = str9;
                    random3 = random2;
                    jSONObject2 = jSONObject;
                    j2 = j;
                    i = 1;
                } else {
                    handler.addMessage("解析AndroidManifest.xml...");
                    handler.sendEmptyMessage(0);
                    Thread.sleep(j2);
                    byte[] ReadBytes3 = ReadBytes(zipFile.getInputStream(zipFile.getEntry("AndroidManifest.xml")));
                    Class<?> cls = Class.forName("android.content.res.XmlBlock");
                    Class<?>[] clsArr = new Class<?>[1];
                    try {
                        clsArr[0] = Class.forName("[B");
                        Constructor<?> constructor = cls.getConstructor(clsArr);
                        constructor.setAccessible(true);
                        XmlResourceParser xmlResourceParser = (XmlResourceParser) cls.getMethod("newParser", new Class<?>[0]).invoke(constructor.newInstance(ReadBytes3), new Object[0]);
                        String str10 = null;
                        for (int eventType = xmlResourceParser.getEventType(); eventType != 1; eventType = xmlResourceParser.next()) {
                            if (eventType == 2 && xmlResourceParser.getName().equals("application")) {
                                str10 = xmlResourceParser.getAttributeValue("http://schemas.android.com/apk/res/android", "name");
                            }
                        }
                        handler.addMessage("Application：");
                        handler.addMessage(str10 == null ? "android.app.Application" : str10);
                        handler.sendEmptyMessage(0);
                        Thread.sleep(100);
                        if (str10 == null) {
                            str10 = "android.app.Application";
                        }
                        jSONObject2.put("Dex", jSONArray).put("Application", str10);
                        handler.addMessage("添加附加配置...");
                        handler.sendEmptyMessage(0);
                        Additional(str2, jSONObject2);
                        handler.addMessage("封装数据中...");
                        handler.sendEmptyMessage(0);
                        byte[] bytes = jSONObject2.toString().getBytes();
                        Cipher cipher3 = Cipher.getInstance("RSA/ECB/PKCS1Padding");
                        KeyFactory keyFactory = KeyFactory.getInstance(str3);
                        KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance(str3);
                        keyPairGenerator.initialize(1024);
                        KeyPair generateKeyPair = keyPairGenerator.generateKeyPair();
                        cipher3.init(1, keyFactory.generatePublic(new X509EncodedKeySpec(generateKeyPair.getPublic().getEncoded())));
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        int length = bytes.length;
                        int blockSize = cipher3.getBlockSize();
                        for (int i6 = 0; i6 < length; i6 += blockSize) {
                            byteArrayOutputStream.write(cipher3.doFinal(bytes, i6, Math.min(blockSize, length - i6)));
                        }
                        byte[] addBytes2 = addBytes(addBytes(ReadBytes, new StringBuffer().append(str4).append(Base64.encodeToString(byteArrayOutputStream.toByteArray(), 0).replace(str4, "")).toString().getBytes()), new StringBuffer().append(str4).append(Base64.encodeToString(generateKeyPair.getPrivate().getEncoded(), 0).replace(str4, "").substring(1)).toString().getBytes());
                        String stringBuffer2 = new StringBuffer().append(new File(str2).getParent()).append("/classes.dex").toString();
                        WriteBytes(stringBuffer2, new FixActivity().Byte(addBytes2));
                        handler.addMessage("JiaguDex写出成功...");
                        handler.addMessage(stringBuffer2);
                        handler.addMessage("请自行手动修改入口并添加dex文件：");
                        handler.addMessage("com.doubihuaji.StubApp");
                        handler.sendEmptyMessage(0);
                        Thread.sleep(500);
                        handler.setMessage("加密成功");
                        handler.sendEmptyMessage(1);
                        return;
                    } catch (ClassNotFoundException e) {
                        throw new NoClassDefFoundError(e.getMessage());
                    }
                }
            }
        } catch (Exception e2) {
            handler.setMessage(PublicCode.getBug(e2));
            handler.sendEmptyMessage(0);
        }
    }

    private String RandomKey(int i) {
        Random random = new Random();
        StringBuffer stringBuffer = new StringBuffer();
        for (int i2 = 0; i2 < i; i2++) {
            stringBuffer.append("0123456789abcdef".charAt(random.nextInt(16)));
        }
        return stringBuffer.toString();
    }

    private byte[] addBytes(byte[] bArr, byte[] bArr2) {
        byte[] bArr3 = new byte[bArr.length + bArr2.length];
        System.arraycopy(bArr, 0, bArr3, 0, bArr.length);
        System.arraycopy(bArr2, 0, bArr3, bArr.length, bArr2.length);
        return bArr3;
    }
}
