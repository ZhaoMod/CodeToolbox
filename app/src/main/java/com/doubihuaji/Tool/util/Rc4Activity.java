package com.doubihuaji.Tool.util;

import android.os.Bundle;
import android.util.Base64;
import android.view.View;
import com.doubihuaji.Tool.R;

/* loaded from: classes.dex */
public class Rc4Activity extends UtilActivity {
    public Rc4Activity() {
        setActivity(this);
    }

    @Override // com.doubihuaji.Tool.util.UtilActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setTitle("RC4");
        setButton("", "编码", "加密", "解密");
        setKeyCounter(true);
        setKeyInputCode(true);
        setAllAlgorithm(new String[]{"RC4"});
        setToolImage(true, true, true, false, true);
        setKEYEditText("");
    }

    @Override // com.doubihuaji.Tool.util.UtilActivity
    public void onDialogResult2(int i, String str) {
        super.onDialogResult2(i, str);
        setToolImage(true, true, true, str.equals("Hex"), true);
    }

    @Override // com.doubihuaji.Tool.util.UtilActivity
    public void onClick(View view) {
        switch (view.getId()) {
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
    public Object MainAlgorithm(String str) throws Exception {
        byte[] textBytes = getTextBytes();
        if (str.equals("RC4")) {
            return RC4(textBytes);
        }
        return ":)";
    }

    private Object RC4(byte[] bArr) throws Exception {
        if (isDecode()) {
            return Rc4Decode(bArr);
        }
        return Rc4Encode(bArr);
    }

    private String Rc4Encode(byte[] bArr) throws Exception {
        byte[] Rc4 = Rc4(bArr);
        String codeType = getCodeType();
        if (codeType.equals("Base")) {
            return Base64.encodeToString(Rc4, 0).replace("\n", "");
        }
        if (codeType.equals("Hex")) {
            return Byte2Hex(Rc4);
        }
        return new String(Rc4);
    }

    private byte[] Rc4Decode(byte[] bArr) throws Exception {
        String codeType = getCodeType();
        if (codeType.equals("Base")) {
            bArr = Base64.decode(bArr, 0);
        } else if (codeType.equals("Hex")) {
            bArr = UtilActivity.Hex2Byte(new String(bArr));
        }
        return Rc4(bArr);
    }

    private byte[] Rc4(byte[] bArr) throws Exception {
        byte[] kEYBytes = getKEYBytes();
        byte[] bArr2 = new byte[256];
        for (int i = 0; i < 256; i++) {
            bArr2[i] = (byte) i;
        }
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < 256; i4++) {
            int i5 = kEYBytes[i2] & 255;
            byte b = bArr2[i4];
            i3 = (i5 + (b & 255) + i3) & 255;
            bArr2[i4] = bArr2[i3];
            bArr2[i3] = b;
            i2 = (i2 + 1) % kEYBytes.length;
        }
        byte[] bArr3 = new byte[bArr.length];
        int i6 = 0;
        int i7 = 0;
        for (int i8 = 0; i8 < bArr.length; i8++) {
            i6 = (i6 + 1) & 255;
            byte b2 = bArr2[i6];
            i7 = ((b2 & 255) + i7) & 255;
            bArr2[i6] = bArr2[i7];
            bArr2[i7] = b2;
            int i9 = ((bArr2[i6] & 255) + (b2 & 255)) & 255;
            bArr3[i8] = (byte) (bArr2[i9] ^ bArr[i8]);
        }
        return bArr3;
    }
}
