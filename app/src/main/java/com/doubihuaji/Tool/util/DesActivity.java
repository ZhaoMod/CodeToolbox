package com.doubihuaji.Tool.util;

import android.os.Bundle;
import android.util.Base64;
import android.view.View;
import com.doubihuaji.Tool.R;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* loaded from: classes.dex */
public class DesActivity extends UtilActivity {
    public DesActivity() {
        setActivity(this);
    }

    @Override // com.doubihuaji.Tool.util.UtilActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setTitle("DES");
        setButton("算法", "编码", "加密", "解密");
        setKeyCounter(true);
        setKeyInputCode(true);
        setIvCounter(true);
        setIvInputCode(true);
        setByteCounter(true);
        setKEYEditText("");
        setIVEditText("");
        ivlayout(getAlgorithmType().split("/"));
        setAllAlgorithm(new String[]{"DES/ECB/Pkcs7Padding", "DES/ECB/Pkcs5Padding", "DES/ECB/ISO10126Padding", "DES/ECB/NoPadding", "DES/CBC/Pkcs7Padding", "DES/CBC/Pkcs5Padding", "DES/CBC/ISO10126Padding", "DES/CBC/NoPadding", "DES/CFB/Pkcs7Padding", "DES/CFB/Pkcs5Padding", "DES/CFB/ISO10126Padding", "DES/CFB/NoPadding", "DES/OFB/Pkcs7Padding", "DES/OFB/Pkcs5Padding", "DES/OFB/ISO10126Padding", "DES/OFB/NoPadding"});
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
        return DES(getTextBytes(), str);
    }

    private Object DES(byte[] bArr, String str) throws Exception {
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
        SecretKeySpec secretKeySpec = new SecretKeySpec(key, "DES");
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
        byte[] kEYBytes = getKEYBytes();
        int i = 0;
        if (kEYBytes.length >= 8) {
            byte[] bArr = new byte[8];
            while (i < 8) {
                bArr[i] = kEYBytes[i];
                i++;
            }
            return bArr;
        }
        byte[] bArr2 = new byte[8];
        while (i < kEYBytes.length) {
            bArr2[i] = kEYBytes[i];
            i++;
        }
        return bArr2;
    }

    private IvParameterSpec getIv() {
        byte[] iVBytes = getIVBytes();
        int i = 0;
        if (iVBytes.length >= 8) {
            byte[] bArr = new byte[8];
            while (i < 8) {
                bArr[i] = iVBytes[i];
                i++;
            }
            return new IvParameterSpec(bArr);
        }
        byte[] bArr2 = new byte[8];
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
