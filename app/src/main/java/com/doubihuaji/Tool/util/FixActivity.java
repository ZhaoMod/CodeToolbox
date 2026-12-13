package com.doubihuaji.Tool.util;

import android.os.Bundle;
import android.view.View;
import com.doubihuaji.Tool.R;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.zip.Adler32;

/* loaded from: classes.dex */
public class FixActivity extends UtilActivity {
    public FixActivity() {
        setActivity(this);
    }

    @Override // com.doubihuaji.Tool.util.UtilActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setTitle("DexFix");
        setEditHint("请输入Dex路径");
        setRWModeClose(true);
        setRWMode(true);
        DialogShow("提示", "此功能主要修理dex头部信息(Sum，Sha1，Size)");
        setAllAlgorithm(new String[]{"FixActivity"});
        setButton("", "", "修复", "");
        setToolImage(true, false, true, false, false);
        setCopy(true);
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
    public Object MainAlgorithm(String str) throws Exception {
        return Byte(getTextBytes());
    }

    public byte[] Byte(byte[] bArr) throws NoSuchAlgorithmException {
        byte[] bArr2 = {(byte) 100, (byte) 101, (byte) 120, (byte) 10, (byte) 48, (byte) 51, (byte) 56, (byte) 0};
        for (int i = 0; i < 8; i++) {
            bArr[i] = bArr2[i];
        }
        String hexString = Integer.toHexString(bArr.length);
        for (int length = hexString.length(); length < 8; length++) {
            hexString = new StringBuffer().append("0").append(hexString).toString();
        }
        int i2 = 2;
        for (int i3 = 35; i3 >= 32; i3--) {
            bArr[i3] = (byte) Integer.valueOf(transRadix(hexString.substring(i2 - 2, i2), 16, 10)).intValue();
            i2 += 2;
        }
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-1");
        messageDigest.update(bArr, 32, bArr.length - 32);
        byte[] digest = messageDigest.digest();
        int i4 = 12;
        for (byte b : digest) {
            bArr[i4] = b;
            i4++;
        }
        Adler32 adler32 = new Adler32();
        adler32.update(bArr, 12, bArr.length - 12);
        String hexString2 = Long.toHexString(adler32.getValue());
        for (int length2 = hexString2.length(); length2 < 8; length2++) {
            hexString2 = new StringBuffer().append("0").append(hexString2).toString();
        }
        int i5 = 2;
        for (int i6 = 11; i6 >= 8; i6--) {
            bArr[i6] = (byte) Integer.valueOf(transRadix(hexString2.substring(i5 - 2, i5), 16, 10)).intValue();
            i5 += 2;
        }
        return bArr;
    }
}
