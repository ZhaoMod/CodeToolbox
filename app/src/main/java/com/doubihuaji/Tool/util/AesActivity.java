package com.doubihuaji.Tool.util;

import android.os.Bundle;
import android.util.Base64;
import android.view.View;
import com.doubihuaji.Tool.R;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* loaded from: classes.dex */
public class AesActivity extends UtilActivity {
    public AesActivity() {
        setActivity(this);
    }

    @Override // com.doubihuaji.Tool.util.UtilActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setTitle("AES");
        setButton("算法", "编码", "加密", "解密");
        setKeyCounter(true);
        setKeyInputCode(true);
        setIvCounter(true);
        setIvInputCode(true);
        setByteCounter(true);
        setKEYEditText("");
        setIVEditText("");
        ivlayout(getAlgorithmType().split("/"));
        setAllAlgorithm(new String[]{"AES/ECB/Pkcs7Padding", "AES/ECB/Pkcs5Padding", "AES/ECB/ISO10126Padding", "AES/ECB/NoPadding", "AES/CBC/Pkcs7Padding", "AES/CBC/Pkcs5Padding", "AES/CBC/ISO10126Padding", "AES/CBC/NoPadding", "AES/CFB/Pkcs7Padding", "AES/CFB/Pkcs5Padding", "AES/CFB/ISO10126Padding", "AES/CFB/NoPadding", "AES/OFB/Pkcs7Padding", "AES/OFB/Pkcs5Padding", "AES/OFB/ISO10126Padding", "AES/OFB/NoPadding"});
        setToolImage(true, true, true, getCodeType().equals("Hex"), true);
    }

    @Override // com.doubihuaji.Tool.util.UtilActivity
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.btn_algorithm /* 2131230794 */:
                AlgorithmListDialog("", getAllAlgorithm(), getAlgorithmIndex());
                return;
            case R.id.btn_code /* 2131230795 */:
                CodeListDialog("", null, getCodeIndex());
                return;
            case R.id.btn_encode /* 2131230796 */:
            case R.id.btn_decode /* 2131230797 */:
                new Thread(this).start();
                break;
        }
        super.onClick(view);
    }

    @Override // com.doubihuaji.Tool.util.UtilActivity
    public void onDialogResult(int i, String str) {
        super.onDialogResult(i, str);
        ivlayout(str.split("/"));
    }

    private void ivlayout(String[] strArr) {
        if (strArr.length > 1) {
            if (strArr[1].equals("ECB")) {
                CloseIVLayout();
            } else {
                OpenIVLayout();
            }
        }
    }

    @Override // com.doubihuaji.Tool.util.UtilActivity
    public void onDialogResult2(int i, String str) {
        super.onDialogResult2(i, str);
        setToolImage(true, true, true, str.equals("Hex"), true);
    }

    @Override // com.doubihuaji.Tool.util.UtilActivity
    public Object MainAlgorithm(String str) throws Exception {
        return AES(getTextBytes(), str);
    }

    private Object AES(byte[] bArr, String str) throws Exception {
        int i;
        if (isDecode()) {
            bArr = Decode(bArr);
        }
        byte[] key = getKey();
        if (!isDecode()) {
            bArr = Padding(bArr, key, str);
        }
        Cipher cipher = Cipher.getInstance(str);
        if (isDecode()) {
            i = 2;
        } else {
            i = 1;
        }
        SecretKeySpec secretKeySpec = new SecretKeySpec(key, "AES");
        if (str.split("/")[1].equals("ECB")) {
            cipher.init(i, secretKeySpec);
        } else {
            cipher.init(i, secretKeySpec, getIv());
        }
        return toResult(cipher.doFinal(bArr));
    }

    private byte[] Padding(byte[] bArr, byte[] bArr2, String str) {
        if (str.split("/")[2].equals("NoPadding")) {
            int length = bArr.length;
            int length2 = bArr2.length;
            int i = length2 - (length % length2);
            if (i != 0) {
                byte[] bArr3 = new byte[length + i];
                System.arraycopy(bArr, 0, bArr3, 0, bArr.length);
                System.arraycopy(new byte[i], 0, bArr3, bArr.length, i);
                return bArr3;
            }
            return bArr;
        }
        return bArr;
    }

    private byte[] getKey() throws Exception {
        byte[] bArr;
        byte[] kEYBytes = getKEYBytes();
        int length = kEYBytes.length;
        if (length > 24) {
            bArr = new byte[32];
        } else if (length > 16) {
            bArr = new byte[24];
        } else {
            bArr = new byte[16];
        }
        int length2 = kEYBytes.length;
        int i = length2 <= 32 ? length2 : 32;
        for (int i2 = 0; i2 < i; i2++) {
            bArr[i2] = kEYBytes[i2];
        }
        return bArr;
    }

    private IvParameterSpec getIv() {
        byte[] iVBytes = getIVBytes();
        int i = 0;
        if (iVBytes.length >= 16) {
            byte[] bArr = new byte[16];
            while (i < 16) {
                bArr[i] = iVBytes[i];
                i++;
            }
            return new IvParameterSpec(bArr);
        }
        byte[] bArr2 = new byte[16];
        while (i < iVBytes.length) {
            bArr2[i] = iVBytes[i];
            i++;
        }
        return new IvParameterSpec(bArr2);
    }

    private byte[] Decode(byte[] bArr) {
        String codeType = getCodeType();
        if (codeType.equals("No")) {
            return bArr;
        }
        if (codeType.equals("Base")) {
            return Base64.decode(bArr, 0);
        }
        if (codeType.equals("Hex")) {
            return UtilActivity.Hex2Byte(new String(bArr));
        }
        return bArr;
    }

    private Object toResult(byte[] bArr) {
        if (isDecode()) {
            return bArr;
        }
        String codeType = getCodeType();
        if (codeType.equals("No")) {
            return bArr;
        }
        if (codeType.equals("Base")) {
            return Base64.encodeToString(bArr, 0).replace("\n", "");
        }
        if (codeType.equals("Hex")) {
            return Byte2Hex(bArr);
        }
        return bArr;
    }
}
