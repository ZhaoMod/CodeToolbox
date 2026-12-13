package com.doubihuaji.Tool.util;

import android.os.Bundle;
import android.util.Base64;
import android.view.View;
import com.doubihuaji.Tool.R;
import java.io.ByteArrayOutputStream;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public class BaseActivity extends UtilActivity {
    private static char[] base32 = "ABCDEFGHIJKLMNOPQRSTUVWXYZ234567".toCharArray();
    private static char[] base58 = "123456789ABCDEFGHJKLMNPQRSTUVWXYZabcdefghijkmnopqrstuvwxyz".toCharArray();
    private static char[] base62 = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/".toCharArray();
    private static byte[] base91 = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789!#$%&()*+,./:;'=\\?@[]^_`{-}~\"".getBytes();

    public BaseActivity() {
        setActivity(this);
    }

    @Override // com.doubihuaji.Tool.util.UtilActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setTitle("BASE");
        setButton("算法", "", "加密", "解密");
        setAllAlgorithm(new String[]{"BASE91", "BASE85", "BASE64", "BASE62", "BASE58", "BASE36", "BASE32", "BASE16"});
        setToolImage(true, true, true, getAlgorithmType().equals("BASE16"), false);
    }

    @Override // com.doubihuaji.Tool.util.UtilActivity
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.btn_algorithm /* 2131230794 */:
                AlgorithmListDialog("", getAllAlgorithm(), getAlgorithmIndex());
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
        setToolImage(true, true, true, str.equals("BASE16"), false);
    }

    @Override // com.doubihuaji.Tool.util.UtilActivity
    public Object MainAlgorithm(String str) {
        byte[] textBytes = getTextBytes();
        if (str.equals("BASE91")) {
            return Base91(textBytes);
        }
        if (str.equals("BASE85")) {
            return Base85(textBytes);
        }
        if (str.equals("BASE64")) {
            return Base64(textBytes);
        }
        if (str.equals("BASE62")) {
            return Base62(textBytes);
        }
        if (str.equals("BASE58")) {
            return Base58(textBytes);
        }
        if (str.equals("BASE36")) {
            return Base36(textBytes);
        }
        if (str.equals("BASE32")) {
            return Base32(textBytes);
        }
        if (str.equals("BASE16")) {
            return Base16(textBytes);
        }
        return ":)";
    }

    private Object Base91(byte[] bArr) {
        if (isDecode()) {
            return BASE91Decode(bArr);
        }
        return BASE91Encode(bArr);
    }

    private byte[] BASE91Encode(byte[] bArr) {
        byte[] bArr2 = base91;
        int length = bArr2.length;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream((int) Math.ceil(bArr.length * 1.2297f));
        int i = 0;
        int i2 = 0;
        for (byte b : bArr) {
            i |= (b & 255) << i2;
            i2 += 8;
            if (i2 > 13) {
                int i3 = i & 8191;
                if (i3 > 88) {
                    i2 -= 13;
                    i >>= 13;
                } else {
                    i3 = i & 16383;
                    i2 -= 14;
                    i >>= 14;
                }
                byteArrayOutputStream.write(bArr2[i3 % length]);
                byteArrayOutputStream.write(bArr2[i3 / length]);
            }
        }
        if (i2 > 0) {
            byteArrayOutputStream.write(bArr2[i % length]);
            if (i2 > 7 || i > 90) {
                byteArrayOutputStream.write(bArr2[i / length]);
            }
        }
        return byteArrayOutputStream.toByteArray();
    }

    private byte[] BASE91Decode(byte[] bArr) {
        byte[] bArr2 = base91;
        int length = bArr2.length;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(Math.round(bArr.length / 1.2297f));
        byte[] bArr3 = new byte[256];
        for (int i = 0; i < 256; i++) {
            bArr3[i] = (byte) (-1);
        }
        for (int i2 = 0; i2 < length; i2++) {
            bArr3[bArr2[i2]] = (byte) i2;
        }
        byte b = (byte) (-1);
        byte b2 = b;
        int i3 = 0;
        int i4 = 0;
        for (byte b3 : bArr) {
            byte b4 = bArr3[b3];
            if (b4 != -1) {
                if (b2 == -1) {
                    b2 = b4;
                } else {
                    int i5 = b2 + (b4 * length);
                    i3 |= i5 << i4;
                    i4 += (i5 & 8191) > 88 ? 13 : 14;
                    do {
                        byteArrayOutputStream.write((byte) i3);
                        i3 >>= 8;
                        i4 -= 8;
                    } while (i4 > 7);
                    b2 = b;
                }
            }
        }
        if (b2 != -1) {
            byteArrayOutputStream.write((byte) ((b2 << i4) | i3));
        }
        return byteArrayOutputStream.toByteArray();
    }

    private Object Base85(byte[] bArr) {
        if (isDecode()) {
            return BASE85Decode(bArr);
        }
        return BASE85Encode(bArr);
    }

    public String BASE85Encode(byte[] bArr) {
        StringBuilder sb = new StringBuilder((bArr.length * 5) / 4);
        byte[] bArr2 = new byte[4];
        int i = 0;
        for (byte b : bArr) {
            int i2 = i + 1;
            bArr2[i] = b;
            if (i2 == 4) {
                int byteToInt = byteToInt(bArr2);
                if (byteToInt == 0) {
                    sb.append('z');
                } else {
                    sb.append(encodeChunk(byteToInt));
                }
                Arrays.fill(bArr2, (byte) 0);
                i = 0;
            } else {
                i = i2;
            }
        }
        if (i > 0) {
            Arrays.fill(bArr2, i, 4, (byte) 0);
            char[] encodeChunk = encodeChunk(byteToInt(bArr2));
            for (int i3 = 0; i3 < encodeChunk.length - (4 - i); i3++) {
                sb.append(encodeChunk[i3]);
            }
        }
        return sb.toString();
    }

    private char[] encodeChunk(int i) {
        int[] iArr = {1, 85, 7225, 614125, 52200625};
        long j = 4294967295L & i;
        char[] cArr = new char[5];
        for (int i2 = 0; i2 < 5; i2++) {
            int i3 = iArr[4 - i2];
            cArr[i2] = (char) ((j / i3) + 33);
            j %= i3;
        }
        return cArr;
    }

    private int byteToInt(byte[] bArr) {
        return ByteBuffer.wrap(bArr).getInt();
    }

    public byte[] BASE85Decode(byte[] bArr) {
        int i;
        Pattern compile = Pattern.compile("\\s+");
        String str = new String(bArr);
        int length = str.length();
        int i2 = 0;
        for (int i3 = 0; i3 < str.length(); i3++) {
            if (str.charAt(i3) == 'e') {
                i2++;
            }
        }
        ByteBuffer allocate = ByteBuffer.allocate(BigDecimal.valueOf(i2).multiply(BigDecimal.valueOf(4L)).add(BigDecimal.valueOf(length - i2).multiply(BigDecimal.valueOf(4L)).divide(BigDecimal.valueOf(5L))).intValue());
        byte[] bArr2 = new byte[5];
        byte[] bytes = compile.matcher(str).replaceAll("").getBytes();
        int i4 = 0;
        for (byte b : bytes) {
            if (b == 122) {
                int i5 = i4 + 1;
                byte b2 = (byte) 33;
                bArr2[i4] = b2;
                int i6 = i5 + 1;
                bArr2[i5] = b2;
                int i7 = i6 + 1;
                bArr2[i6] = b2;
                int i8 = i7 + 1;
                bArr2[i7] = b2;
                i = i8 + 1;
                bArr2[i8] = b2;
            } else {
                bArr2[i4] = b;
                i = i4 + 1;
            }
            if (i != 5) {
                i4 = i;
            } else {
                allocate.put(decodeChunk(bArr2));
                Arrays.fill(bArr2, (byte) 0);
                i4 = 0;
            }
        }
        if (i4 > 0) {
            Arrays.fill(bArr2, i4, 5, (byte) 117);
            byte[] decodeChunk = decodeChunk(bArr2);
            for (int i9 = 0; i9 < decodeChunk.length - (5 - i4); i9++) {
                allocate.put(decodeChunk[i9]);
            }
        }
        allocate.flip();
        return Arrays.copyOf(allocate.array(), allocate.limit());
    }

    private byte[] decodeChunk(byte[] bArr) {
        int[] iArr = {1, 85, 7225, 614125, 52200625};
        byte b = bArr[0];
        int i = iArr[4];
        byte b2 = bArr[1];
        return intToByte(((b - 33) * i) + 0 + ((b2 - 33) * iArr[3]) + ((bArr[2] - 33) * iArr[2]) + ((bArr[3] - 33) * iArr[1]) + ((bArr[4] - 33) * iArr[0]));
    }

    private byte[] intToByte(int i) {
        return new byte[]{(byte) (i >>> 24), (byte) (i >>> 16), (byte) (i >>> 8), (byte) i};
    }

    private Object Base64(byte[] bArr) {
        if (isDecode()) {
            return Base64.decode(bArr, 0);
        }
        return Base64.encodeToString(bArr, 0).replace("\n", "");
    }

    private Object Base62(byte[] bArr) {
        if (isDecode()) {
            return BASE62Decode(bArr);
        }
        return BASE62Encode(bArr);
    }

    public static String BASE62Encode(byte[] bArr) {
        String str;
        String str2;
        String valueOf;
        char[] cArr = base62;
        StringBuffer stringBuffer = new StringBuffer(bArr.length * 2);
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            str = "ic";
            str2 = "ia";
            if (i >= bArr.length) {
                break;
            }
            i2 = (i2 << 8) | (bArr[i] & 255);
            i3 += 8;
            while (i3 > 5) {
                i3 -= 6;
                char c = cArr[i2 >> i3];
                if (c == 'i') {
                    valueOf = "ia";
                } else {
                    valueOf = c == '+' ? "ib" : c == '/' ? "ic" : String.valueOf(c);
                }
                stringBuffer.append(valueOf);
                i2 &= (1 << i3) - 1;
            }
            i++;
        }
        if (i3 > 0) {
            char c2 = cArr[i2 << (6 - i3)];
            if (c2 != 'i') {
                if (c2 == '+') {
                    str = "ib";
                } else if (c2 != '/') {
                    str = String.valueOf(c2);
                }
                str2 = str;
            }
            stringBuffer.append(str2);
        }
        return stringBuffer.toString();
    }

    public static byte[] BASE62Decode(byte[] bArr) {
        char[] cArr = base62;
        byte[] bArr2 = new byte[256];
        char[] charArray = new String(bArr).toCharArray();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(charArray.length);
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (i < charArray.length) {
            char c = charArray[i];
            if (c == 'i') {
                i++;
                char c2 = charArray[i];
                if (c2 == 'a') {
                    c = 'i';
                } else if (c2 == 'b') {
                    c = '+';
                } else if (c2 == 'c') {
                    c = '/';
                } else {
                    i--;
                    c = charArray[i];
                }
            }
            for (int i4 = 0; i4 < cArr.length; i4++) {
                bArr2[cArr[i4]] = (byte) i4;
            }
            i2 = (i2 << 6) | bArr2[c];
            i3 += 6;
            while (i3 > 7) {
                i3 -= 8;
                byteArrayOutputStream.write(i2 >> i3);
                i2 &= (1 << i3) - 1;
            }
            i++;
        }
        return byteArrayOutputStream.toByteArray();
    }

    private Object Base58(byte[] bArr) {
        if (isDecode()) {
            return BASE58Decode(bArr);
        }
        return BASE58Ebcode(bArr);
    }

    private byte[] BASE58Ebcode(byte[] bArr) {
        char[] cArr = base58;
        byte[] copyOfRange = copyOfRange(bArr, 0, bArr.length);
        int i = 0;
        while (i < copyOfRange.length && copyOfRange[i] == 0) {
            i++;
        }
        int length = copyOfRange.length * 2;
        byte[] bArr2 = new byte[length];
        int i2 = i;
        int i3 = length;
        while (i2 < copyOfRange.length) {
            byte divmod58 = divmod58(copyOfRange, i2);
            if (copyOfRange[i2] == 0) {
                i2++;
            }
            i3--;
            bArr2[i3] = (byte) cArr[divmod58];
        }
        while (i3 < length && bArr2[i3] == cArr[0]) {
            i3++;
        }
        while (true) {
            i--;
            if (i >= 0) {
                i3--;
                bArr2[i3] = (byte) cArr[0];
            } else {
                return copyOfRange(bArr2, i3, length);
            }
        }
    }

    private byte divmod58(byte[] bArr, int i) {
        char[] cArr = base58;
        int i2 = 0;
        while (i < bArr.length) {
            int i3 = (i2 * 256) + (bArr[i] & 255);
            bArr[i] = (byte) (i3 / cArr.length);
            i2 = i3 % cArr.length;
            i++;
        }
        return (byte) i2;
    }

    public byte[] BASE58Decode(byte[] bArr) {
        char[] cArr = base58;
        String str = new String(bArr);
        int[] iArr = new int[128];
        for (int i = 0; i < 128; i++) {
            iArr[i] = -1;
        }
        for (int i2 = 0; i2 < cArr.length; i2++) {
            iArr[cArr[i2]] = i2;
        }
        int length = str.length();
        byte[] bArr2 = new byte[length];
        for (int i3 = 0; i3 < str.length(); i3++) {
            char charAt = str.charAt(i3);
            bArr2[i3] = (byte) ((charAt < 0 || charAt >= 128) ? -1 : iArr[charAt]);
        }
        int i4 = 0;
        while (i4 < length && bArr2[i4] == 0) {
            i4++;
        }
        int length2 = str.length();
        byte[] bArr3 = new byte[length2];
        int i5 = i4;
        int i6 = length2;
        while (i5 < length) {
            byte divmod256 = divmod256(bArr2, i5);
            if (bArr2[i5] == 0) {
                i5++;
            }
            i6--;
            bArr3[i6] = divmod256;
        }
        while (i6 < length2 && bArr3[i6] == 0) {
            i6++;
        }
        return copyOfRange(bArr3, i6 - i4, length2);
    }

    private byte divmod256(byte[] bArr, int i) {
        char[] cArr = base58;
        int i2 = 0;
        while (i < bArr.length) {
            int length = (i2 * cArr.length) + (bArr[i] & 255);
            bArr[i] = (byte) (length / 256);
            i2 = length % 256;
            i++;
        }
        return (byte) i2;
    }

    private byte[] copyOfRange(byte[] bArr, int i, int i2) {
        int i3 = i2 - i;
        byte[] bArr2 = new byte[i3];
        System.arraycopy(bArr, i, bArr2, 0, i3);
        return bArr2;
    }

    private Object Base36(byte[] bArr) {
        if (isDecode()) {
            return BASE36Decode(new String(bArr));
        }
        return BASE36Encode(bArr);
    }

    private String BASE36Encode(byte[] bArr) {
        String bigInteger = new BigInteger(bArr).toString(36);
        if (bigInteger.charAt(0) == '-') {
            StringBuffer stringBuffer = new StringBuffer(bigInteger);
            stringBuffer.setCharAt(0, 'f');
            return stringBuffer.toString();
        }
        return new StringBuffer().append("z").append(bigInteger).toString();
    }

    private byte[] BASE36Decode(String str) {
        String stringBuffer;
        if (str.charAt(0) == 'z') {
            stringBuffer = str.substring(1);
        } else {
            stringBuffer = new StringBuffer().append("-").append(str.substring(1)).toString();
        }
        return new BigInteger(stringBuffer, 36).toByteArray();
    }

    private Object Base32(byte[] bArr) {
        if (isDecode()) {
            return BASE32Decode(new String(bArr));
        }
        return BASE32Encode(bArr);
    }

    private String BASE32Encode(byte[] bArr) {
        char[] cArr = base32;
        int length = ((bArr.length * 8) / 5) + (bArr.length % 5 != 0 ? 1 : 0);
        char[] cArr2 = new char[length];
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3++) {
            if (i > 3) {
                int i4 = bArr[i2] & (255 >> i);
                i = (i + 5) % 8;
                int i5 = i4 << i;
                if (i2 < bArr.length - 1) {
                    i5 |= (255 & bArr[i2 + 1]) >> (8 - i);
                }
                cArr2[i3] = cArr[i5];
                i2++;
            } else {
                int i6 = i + 5;
                cArr2[i3] = cArr[(bArr[i2] >> (8 - i6)) & 31];
                i = i6 % 8;
                if (i == 0) {
                    i2++;
                }
            }
        }
        return new String(cArr2);
    }

    private byte[] BASE32Decode(String str) {
        char[] cArr = base32;
        byte[] bArr = new byte[128];
        for (int i = 0; i < 128; i++) {
            bArr[i] = -1;
        }
        for (int i2 = 0; i2 < cArr.length; i2++) {
            char c = cArr[i2];
            byte b = (byte) i2;
            bArr[c] = b;
            if (i2 < 24) {
                bArr[Character.toLowerCase(c)] = b;
            }
        }
        char[] charArray = new String(str).toCharArray();
        int length = (charArray.length * 5) / 8;
        byte[] bArr2 = new byte[length];
        int i3 = 0;
        int i4 = 0;
        for (char c2 : charArray) {
            byte b2 = bArr[c2];
            if (i3 <= 3) {
                i3 = (i3 + 5) % 8;
                if (i3 == 0) {
                    bArr2[i4] = (byte) (b2 | bArr2[i4]);
                    i4++;
                } else {
                    bArr2[i4] = (byte) ((b2 << (8 - i3)) | bArr2[i4]);
                }
            } else {
                i3 = (i3 + 5) % 8;
                int i5 = i4 + 1;
                bArr2[i4] = (byte) (bArr2[i4] | (b2 >> i3));
                if (i5 < length) {
                    bArr2[i5] = (byte) (bArr2[i5] | (b2 << (8 - i3)));
                }
                i4 = i5;
            }
        }
        return bArr2;
    }

    private Object Base16(byte[] bArr) {
        if (isDecode()) {
            return UtilActivity.Hex2Byte(new String(bArr));
        }
        return Byte2Hex(bArr);
    }
}
