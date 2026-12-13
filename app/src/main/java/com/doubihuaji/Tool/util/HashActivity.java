package com.doubihuaji.Tool.util;

import android.app.AlertDialog;
import android.os.Bundle;
import android.util.Base64;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.doubihuaji.Tool.PublicCode;
import com.doubihuaji.Tool.R;
import com.doubihuaji.Tool.util.UtilActivity;
import java.io.File;
import java.security.MessageDigest;
import java.util.zip.Adler32;
import java.util.zip.CRC32;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* loaded from: classes.dex */
public class HashActivity extends UtilActivity {
    public HashActivity() {
        setActivity(this);
    }

    @Override // com.doubihuaji.Tool.util.UtilActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setTitle("Hash");
        setButton("算法", "输入编码", "输出编码", "加密");
        if (getAlgorithmType().startsWith("Hmac")) {
            setKeyCounter(true);
            setKeyInputCode(true);
            setByteCounter(true);
            setKEYEditText("Key");
        }
        setAllAlgorithm(new String[]{"MD5", "MD4", "MD2", "SHA", "SHA224", "SHA256", "SHA384", "SHA512", "HmacMD5", "HmacSHA1", "HmacSHA224", "HmacSHA256", "HmacSHA384", "HmacSHA512", "Hash", "CRC32", "Adler32"});
        setCopy(true);
        setToolImage(true, true, true, getCodeType().equals("Hex"), false);
    }

    @Override // com.doubihuaji.Tool.util.UtilActivity
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.btn_algorithm /* 2131230794 */:
                AlgorithmListDialog("", getAllAlgorithm(), getAlgorithmIndex());
                return;
            case R.id.btn_code /* 2131230795 */:
                AlertDialog.Builder builder = new AlertDialog.Builder(this, R.style.theme_dialog_alert);
                View inflate = LayoutInflater.from(this).inflate(R.drawable.dialog_list, (ViewGroup) null);
                ((TextView) inflate.findViewById(R.id.tv_dialog_title)).setText("输入编码");
                ListView listView = (ListView) inflate.findViewById(R.id.list_dialog);
                listView.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
                UtilActivity.AlgorithmAdapter algorithmAdapter = new UtilActivity.AlgorithmAdapter(this, this, new String[]{"No", "Base", "Hex"}, getSPInt("inputcode", 0), 2);
                listView.setAdapter((ListAdapter) algorithmAdapter);
                algorithmAdapter.setDia(builder.setView(inflate).show());
                return;
            case R.id.btn_encode /* 2131230796 */:
                CodeListDialog("输出编码", null, getCodeIndex());
                return;
            case R.id.btn_decode /* 2131230797 */:
                new Thread(this).start();
                break;
        }
        super.onClick(view);
    }

    @Override // com.doubihuaji.Tool.util.UtilActivity
    public void onDialogResult(int i, String str) {
        super.onDialogResult(i, str);
        if (str.startsWith("Hmac")) {
            setKeyCounter(true);
            setKeyInputCode(true);
            setByteCounter(true);
            OpenKEYLayout();
            return;
        }
        CloseKEYLayout();
    }

    @Override // com.doubihuaji.Tool.util.UtilActivity
    public void onDialogResult2(int i, String str) {
        super.onDialogResult2(i, str);
        setToolImage(true, true, true, str.equals("Hex"), false);
    }

    @Override // com.doubihuaji.Tool.util.UtilActivity
    public void onDialogResult3(String str, int i) {
        setSPInt("inputcode", i);
    }

    @Override // com.doubihuaji.Tool.util.UtilActivity
    public Object MainAlgorithm(String str) {
        byte[] textBytes = getTextBytes();
        switch (getSPInt("inputcode", 0)) {
            case HandlerMessage.ToastShow /* 1 */:
                textBytes = Base64.decode(textBytes, 0);
                break;
            case 2:
                textBytes = UtilActivity.Hex2Byte(new String(textBytes));
                break;
        }
        if (str.equals("MD5")) {
            textBytes = MD(textBytes);
        } else if (str.equals("MD4")) {
            byte[] MD4 = MD4(textBytes);
            byte[] bArr = new byte[16];
            for (int i = 0; i < 16; i++) {
                bArr[i] = MD4[i];
            }
            textBytes = bArr;
        } else if (str.equals("MD2")) {
            textBytes = MD2(textBytes);
        } else if (str.equals("Hash")) {
            textBytes = String.valueOf(new String(textBytes).hashCode()).getBytes();
        } else if (str.equals("CRC32")) {
            CRC32 crc32 = new CRC32();
            crc32.update(textBytes);
            textBytes = Long.toHexString(crc32.getValue()).getBytes();
        } else if (str.equals("Adler32")) {
            Adler32 adler32 = new Adler32();
            adler32.update(textBytes);
            textBytes = Long.toHexString(adler32.getValue()).getBytes();
        } else if (str.equals("HmacMD5") || str.equals("HmacSHA1") || str.equals("HmacSHA224") || str.equals("HmacSHA256") || str.equals("HmacSHA384") || str.equals("HmacSHA512")) {
            textBytes = HMAC(textBytes);
        }
        if (str.startsWith("SHA")) {
            textBytes = MD(textBytes);
        }
        String codeType = getCodeType();
        if (codeType.equals("Base")) {
            return Base64.encodeToString(textBytes, 0).replace("\n", "");
        }
        if (codeType.equals("Hex")) {
            return Byte2Hex(textBytes);
        }
        return textBytes;
    }

    private byte[] MD(byte[] bArr) {
        try {
            return MessageDigest.getInstance(getAlgorithmType()).digest(bArr);
        } catch (Exception e) {
            return new byte[0];
        }
    }

    private byte[] HMAC(byte[] bArr) {
        try {
            Mac mac = Mac.getInstance(getAlgorithmType());
            mac.init(new SecretKeySpec(getKEYBytes(), getAlgorithmType()));
            return mac.doFinal(bArr);
        } catch (Exception e) {
            return new byte[0];
        }
    }

    @Override // com.doubihuaji.Tool.util.UtilActivity
    public void Main2() {
        HandlerMessage handler = getHandler();
        try {
            String text = getText();
            if (text.length() == 0) {
                handler.setMessage("路径为空");
                handler.sendEmptyMessage(1);
                return;
            }
            if (text.split("\n").length != 1) {
                handler.setMessage("不支持多路径");
                handler.sendEmptyMessage(1);
                return;
            }
            File file = new File(text);
            if (!file.exists()) {
                handler.setMessage("路径不存在");
                handler.sendEmptyMessage(1);
                return;
            }
            if (getEnCodeMode() && getCodeType().length() == 0) {
                handler.setMessage("类型为空");
                handler.sendEmptyMessage(1);
                return;
            }
            handler.setMessage("");
            if (file.isFile()) {
                setTextBytes(ReadBytes(file));
                main(file);
            } else {
                file(file.listFiles());
            }
        } catch (Exception e) {
            handler.setMessage(PublicCode.getBug(e));
            handler.sendEmptyMessage(0);
        }
    }

    private void file(File[] fileArr) throws Exception {
        for (File file : fileArr) {
            if (file.isFile()) {
                setTextBytes(ReadBytes(file));
                main(file);
            }
        }
    }

    private void main(File file) {
        String str;
        HandlerMessage handler = getHandler();
        Object MainAlgorithm = MainAlgorithm(getAlgorithmType());
        if (MainAlgorithm.getClass().isArray()) {
            str = new String((byte[]) MainAlgorithm);
        } else {
            str = (String) MainAlgorithm;
        }
        handler.AddMessage("————————————————————");
        handler.AddMessage(file.getPath());
        handler.AddMessage(str);
        handler.sendEmptyMessage(0);
    }

    private byte[] MD2(byte[] bArr) {
        MD2Digest mD2Digest = new MD2Digest(this);
        mD2Digest.update(bArr, 0, bArr.length);
        byte[] bArr2 = new byte[mD2Digest.getDigestSize()];
        mD2Digest.doFinal(bArr2, 0);
        return bArr2;
    }

    public class MD2Digest {
        private static final int DIGEST_LENGTH = 16;
        private final byte[] S = {(byte) 41, (byte) 46, (byte) 67, (byte) (-55), (byte) (-94), (byte) (-40), (byte) 124, (byte) 1, (byte) 61, (byte) 54, (byte) 84, (byte) (-95), (byte) (-20), (byte) (-16), (byte) 6, (byte) 19, (byte) 98, (byte) (-89), (byte) 5, (byte) (-13), (byte) (-64), (byte) (-57), (byte) 115, (byte) (-116), (byte) (-104), (byte) (-109), (byte) 43, (byte) (-39), (byte) (-68), (byte) 76, (byte) (-126), (byte) (-54), (byte) 30, (byte) (-101), (byte) 87, (byte) 60, (byte) (-3), (byte) (-44), (byte) (-32), (byte) 22, (byte) 103, (byte) 66, (byte) 111, (byte) 24, (byte) (-118), (byte) 23, (byte) (-27), (byte) 18, (byte) (-66), (byte) 78, (byte) (-60), (byte) (-42), (byte) (-38), (byte) (-98), (byte) (-34), (byte) 73, (byte) (-96), (byte) (-5), (byte) (-11), (byte) (-114), (byte) (-69), (byte) 47, (byte) (-18), (byte) 122, (byte) (-87), (byte) 104, (byte) 121, (byte) (-111), (byte) 21, (byte) (-78), (byte) 7, (byte) 63, (byte) (-108), (byte) (-62), (byte) DIGEST_LENGTH, (byte) (-119), (byte) 11, (byte) 34, (byte) 95, (byte) 33, Byte.MIN_VALUE, Byte.MAX_VALUE, (byte) 93, (byte) (-102), (byte) 90, (byte) (-112), (byte) 50, (byte) 39, (byte) 53, (byte) 62, (byte) (-52), (byte) (-25), (byte) (-65), (byte) (-9), (byte) (-105), (byte) 3, (byte) (-1), (byte) 25, (byte) 48, (byte) (-77), (byte) 72, (byte) (-91), (byte) (-75), (byte) (-47), (byte) (-41), (byte) 94, (byte) (-110), (byte) 42, (byte) (-84), (byte) 86, (byte) (-86), (byte) (-58), (byte) 79, (byte) (-72), (byte) 56, (byte) (-46), (byte) (-106), (byte) (-92), (byte) 125, (byte) (-74), (byte) 118, (byte) (-4), (byte) 107, (byte) (-30), (byte) (-100), (byte) 116, (byte) 4, (byte) (-15), (byte) 69, (byte) (-99), (byte) 112, (byte) 89, (byte) 100, (byte) 113, (byte) (-121), (byte) 32, (byte) (-122), (byte) 91, (byte) (-49), (byte) 101, (byte) (-26), (byte) 45, (byte) (-88), (byte) 2, (byte) 27, (byte) 96, (byte) 37, (byte) (-83), (byte) (-82), (byte) (-80), (byte) (-71), (byte) (-10), (byte) 28, (byte) 70, (byte) 97, (byte) 105, (byte) 52, (byte) 64, (byte) 126, (byte) 15, (byte) 85, (byte) 71, (byte) (-93), (byte) 35, (byte) (-35), (byte) 81, (byte) (-81), (byte) 58, (byte) (-61), (byte) 92, (byte) (-7), (byte) (-50), (byte) (-70), (byte) (-59), (byte) (-22), (byte) 38, (byte) 44, (byte) 83, (byte) 13, (byte) 110, (byte) (-123), (byte) 40, (byte) (-124), (byte) 9, (byte) (-45), (byte) (-33), (byte) (-51), (byte) (-12), (byte) 65, (byte) (-127), (byte) 77, (byte) 82, (byte) 106, (byte) (-36), (byte) 55, (byte) (-56), (byte) 108, (byte) (-63), (byte) (-85), (byte) (-6), (byte) 36, (byte) (-31), (byte) 123, (byte) 8, (byte) 12, (byte) (-67), (byte) (-79), (byte) 74, (byte) 120, (byte) (-120), (byte) (-107), (byte) (-117), (byte) (-29), (byte) 99, (byte) (-24), (byte) 109, (byte) (-23), (byte) (-53), (byte) (-43), (byte) (-2), (byte) 59, (byte) 0, (byte) 29, (byte) 57, (byte) (-14), (byte) (-17), (byte) (-73), (byte) 14, (byte) 102, (byte) 88, (byte) (-48), (byte) (-28), (byte) (-90), (byte) 119, (byte) 114, (byte) (-8), (byte) (-21), (byte) 117, (byte) 75, (byte) 10, (byte) 49, (byte) 68, (byte) 80, (byte) (-76), (byte) (-113), (byte) (-19), (byte) 31, (byte) 26, (byte) (-37), (byte) (-103), (byte) (-115), (byte) 51, (byte) (-97), (byte) 17, (byte) (-125), (byte) 20};
        private byte[] C;
        private int COff;
        private byte[] M;
        private byte[] X;
        private int mOff;
        private final HashActivity this$0;
        private int xOff;

        public MD2Digest(HashActivity hashActivity) {
            this.this$0 = hashActivity;
            this.X = new byte[48];
            this.M = new byte[DIGEST_LENGTH];
            this.C = new byte[DIGEST_LENGTH];
            reset();
        }

        MD2Digest(HashActivity hashActivity, MD2Digest mD2Digest) {
            this.this$0 = hashActivity;
            this.X = new byte[48];
            this.M = new byte[DIGEST_LENGTH];
            this.C = new byte[DIGEST_LENGTH];
            copyIn(mD2Digest);
        }

        private void copyIn(MD2Digest mD2Digest) {
            byte[] bArr = mD2Digest.X;
            System.arraycopy(bArr, 0, this.X, 0, bArr.length);
            this.xOff = mD2Digest.xOff;
            byte[] bArr2 = mD2Digest.M;
            System.arraycopy(bArr2, 0, this.M, 0, bArr2.length);
            this.mOff = mD2Digest.mOff;
            byte[] bArr3 = mD2Digest.C;
            System.arraycopy(bArr3, 0, this.C, 0, bArr3.length);
            this.COff = mD2Digest.COff;
        }

        public int doFinal(byte[] bArr, int i) {
            int length = this.M.length;
            int i2 = this.mOff;
            byte b = (byte) (length - i2);
            while (true) {
                byte[] bArr2 = this.M;
                if (i2 < bArr2.length) {
                    bArr2[i2] = b;
                    i2++;
                } else {
                    processCheckSum(bArr2);
                    processBlock(this.M);
                    processBlock(this.C);
                    System.arraycopy(this.X, this.xOff, bArr, i, DIGEST_LENGTH);
                    reset();
                    return DIGEST_LENGTH;
                }
            }
        }

        public String getAlgorithmName() {
            return "MD2";
        }

        public int getByteLength() {
            return DIGEST_LENGTH;
        }

        public int getDigestSize() {
            return DIGEST_LENGTH;
        }

        protected void processBlock(byte[] bArr) {
            for (int i = 0; i < DIGEST_LENGTH; i++) {
                byte[] bArr2 = this.X;
                bArr2[i + DIGEST_LENGTH] = bArr[i];
                bArr2[i + 32] = (byte) (bArr[i] ^ bArr2[i]);
            }
            int i2 = 0;
            for (int i3 = 0; i3 < 18; i3++) {
                for (int i4 = 0; i4 < 48; i4++) {
                    byte[] bArr3 = this.X;
                    byte b = (byte) (S[i2] ^ bArr3[i4]);
                    bArr3[i4] = b;
                    i2 = b & 255;
                }
                i2 = (i2 + i3) % 256;
            }
        }

        protected void processCheckSum(byte[] bArr) {
            byte b = this.C[15];
            for (int i = 0; i < DIGEST_LENGTH; i++) {
                byte[] bArr2 = this.C;
                b = (byte) (S[(b ^ bArr[i]) & 255] ^ bArr2[i]);
                bArr2[i] = b;
            }
        }

        public void reset() {
            this.xOff = 0;
            int i = 0;
            while (true) {
                byte[] bArr = this.X;
                if (i == bArr.length) {
                    break;
                }
                bArr[i] = (byte) 0;
                i++;
            }
            this.mOff = 0;
            int i2 = 0;
            while (true) {
                byte[] bArr2 = this.M;
                if (i2 == bArr2.length) {
                    break;
                }
                bArr2[i2] = (byte) 0;
                i2++;
            }
            this.COff = 0;
            int i3 = 0;
            while (true) {
                byte[] bArr3 = this.C;
                if (i3 == bArr3.length) {
                    return;
                }
                bArr3[i3] = (byte) 0;
                i3++;
            }
        }

        public void update(byte b) {
            byte[] bArr = this.M;
            int i = this.mOff;
            int i2 = i + 1;
            this.mOff = i2;
            bArr[i] = b;
            if (i2 == DIGEST_LENGTH) {
                processCheckSum(bArr);
                processBlock(this.M);
                this.mOff = 0;
            }
        }

        public void update(byte[] bArr, int i, int i2) {
            while (this.mOff != 0 && i2 > 0) {
                update(bArr[i]);
                i++;
                i2--;
            }
            while (i2 > DIGEST_LENGTH) {
                System.arraycopy(bArr, i, this.M, 0, DIGEST_LENGTH);
                processCheckSum(this.M);
                processBlock(this.M);
                i2 -= 16;
                i += DIGEST_LENGTH;
            }
            while (i2 > 0) {
                update(bArr[i]);
                i++;
                i2--;
            }
        }
    }

    private byte[] MD4(byte[] bArr) {
        return new MD4Digest(this).digest(bArr);
    }

    public class MD4Digest {
        private int A;
        private int B;
        private int C;
        private int D;
        private int[] X = new int[16];
        private final HashActivity this$0;

        private int ROUND1(int i, int i2, int i3, int i4, int i5, int i6) {
            int i7 = i + (((~i2) & i4) | (i3 & i2)) + this.X[i5];
            if (i6 == 0) {
                return i7;
            }
            return ((i7 >> (32 - i6)) & (Integer.MAX_VALUE >> (31 - i6))) | ((i7 << i6) & (-1));
        }

        private int ROUND2(int i, int i2, int i3, int i4, int i5, int i6) {
            int i7 = i + ((i2 & i4) | (i2 & i3) | (i3 & i4)) + this.X[i5] + 1518500249;
            if (i6 == 0) {
                return i7;
            }
            return ((i7 >> (32 - i6)) & (Integer.MAX_VALUE >> (31 - i6))) | ((i7 << i6) & (-1));
        }

        private int ROUND3(int i, int i2, int i3, int i4, int i5, int i6) {
            int i7 = i + ((i2 ^ i3) ^ i4) + this.X[i5] + 1859775393;
            if (i6 == 0) {
                return i7;
            }
            return ((i7 >> (32 - i6)) & (Integer.MAX_VALUE >> (31 - i6))) | ((i7 << i6) & (-1));
        }

        private void mdfour64(int[] iArr) {
            for (int i = 0; i < 16; i++) {
                this.X[i] = iArr[i];
            }
            int i2 = this.A;
            int i3 = this.B;
            int i4 = this.C;
            int i5 = this.D;
            int ROUND1 = ROUND1(i2, i3, i4, i5, 0, 3);
            this.A = ROUND1;
            int ROUND12 = ROUND1(this.D, ROUND1, this.B, this.C, 1, 7);
            this.D = ROUND12;
            int ROUND13 = ROUND1(this.C, ROUND12, this.A, this.B, 2, 11);
            this.C = ROUND13;
            int ROUND14 = ROUND1(this.B, ROUND13, this.D, this.A, 3, 19);
            this.B = ROUND14;
            int ROUND15 = ROUND1(this.A, ROUND14, this.C, this.D, 4, 3);
            this.A = ROUND15;
            int ROUND16 = ROUND1(this.D, ROUND15, this.B, this.C, 5, 7);
            this.D = ROUND16;
            int ROUND17 = ROUND1(this.C, ROUND16, this.A, this.B, 6, 11);
            this.C = ROUND17;
            int ROUND18 = ROUND1(this.B, ROUND17, this.D, this.A, 7, 19);
            this.B = ROUND18;
            int ROUND19 = ROUND1(this.A, ROUND18, this.C, this.D, 8, 3);
            this.A = ROUND19;
            int ROUND110 = ROUND1(this.D, ROUND19, this.B, this.C, 9, 7);
            this.D = ROUND110;
            int ROUND111 = ROUND1(this.C, ROUND110, this.A, this.B, 10, 11);
            this.C = ROUND111;
            int ROUND112 = ROUND1(this.B, ROUND111, this.D, this.A, 11, 19);
            this.B = ROUND112;
            int ROUND113 = ROUND1(this.A, ROUND112, this.C, this.D, 12, 3);
            this.A = ROUND113;
            int ROUND114 = ROUND1(this.D, ROUND113, this.B, this.C, 13, 7);
            this.D = ROUND114;
            int ROUND115 = ROUND1(this.C, ROUND114, this.A, this.B, 14, 11);
            this.C = ROUND115;
            int ROUND116 = ROUND1(this.B, ROUND115, this.D, this.A, 15, 19);
            this.B = ROUND116;
            int ROUND2 = ROUND2(this.A, ROUND116, this.C, this.D, 0, 3);
            this.A = ROUND2;
            int ROUND22 = ROUND2(this.D, ROUND2, this.B, this.C, 4, 5);
            this.D = ROUND22;
            int ROUND23 = ROUND2(this.C, ROUND22, this.A, this.B, 8, 9);
            this.C = ROUND23;
            int ROUND24 = ROUND2(this.B, ROUND23, this.D, this.A, 12, 13);
            this.B = ROUND24;
            int ROUND25 = ROUND2(this.A, ROUND24, this.C, this.D, 1, 3);
            this.A = ROUND25;
            int ROUND26 = ROUND2(this.D, ROUND25, this.B, this.C, 5, 5);
            this.D = ROUND26;
            int ROUND27 = ROUND2(this.C, ROUND26, this.A, this.B, 9, 9);
            this.C = ROUND27;
            int ROUND28 = ROUND2(this.B, ROUND27, this.D, this.A, 13, 13);
            this.B = ROUND28;
            int ROUND29 = ROUND2(this.A, ROUND28, this.C, this.D, 2, 3);
            this.A = ROUND29;
            int ROUND210 = ROUND2(this.D, ROUND29, this.B, this.C, 6, 5);
            this.D = ROUND210;
            int ROUND211 = ROUND2(this.C, ROUND210, this.A, this.B, 10, 9);
            this.C = ROUND211;
            int ROUND212 = ROUND2(this.B, ROUND211, this.D, this.A, 14, 13);
            this.B = ROUND212;
            int ROUND213 = ROUND2(this.A, ROUND212, this.C, this.D, 3, 3);
            this.A = ROUND213;
            int ROUND214 = ROUND2(this.D, ROUND213, this.B, this.C, 7, 5);
            this.D = ROUND214;
            int ROUND215 = ROUND2(this.C, ROUND214, this.A, this.B, 11, 9);
            this.C = ROUND215;
            int ROUND216 = ROUND2(this.B, ROUND215, this.D, this.A, 15, 13);
            this.B = ROUND216;
            int ROUND3 = ROUND3(this.A, ROUND216, this.C, this.D, 0, 3);
            this.A = ROUND3;
            int ROUND32 = ROUND3(this.D, ROUND3, this.B, this.C, 8, 9);
            this.D = ROUND32;
            int ROUND33 = ROUND3(this.C, ROUND32, this.A, this.B, 4, 11);
            this.C = ROUND33;
            int ROUND34 = ROUND3(this.B, ROUND33, this.D, this.A, 12, 15);
            this.B = ROUND34;
            int ROUND35 = ROUND3(this.A, ROUND34, this.C, this.D, 2, 3);
            this.A = ROUND35;
            int ROUND36 = ROUND3(this.D, ROUND35, this.B, this.C, 10, 9);
            this.D = ROUND36;
            int ROUND37 = ROUND3(this.C, ROUND36, this.A, this.B, 6, 11);
            this.C = ROUND37;
            int ROUND38 = ROUND3(this.B, ROUND37, this.D, this.A, 14, 15);
            this.B = ROUND38;
            int ROUND39 = ROUND3(this.A, ROUND38, this.C, this.D, 1, 3);
            this.A = ROUND39;
            int ROUND310 = ROUND3(this.D, ROUND39, this.B, this.C, 9, 9);
            this.D = ROUND310;
            int ROUND311 = ROUND3(this.C, ROUND310, this.A, this.B, 5, 11);
            this.C = ROUND311;
            int ROUND312 = ROUND3(this.B, ROUND311, this.D, this.A, 13, 15);
            this.B = ROUND312;
            int ROUND313 = ROUND3(this.A, ROUND312, this.C, this.D, 3, 3);
            this.A = ROUND313;
            int ROUND314 = ROUND3(this.D, ROUND313, this.B, this.C, 11, 9);
            this.D = ROUND314;
            int ROUND315 = ROUND3(this.C, ROUND314, this.A, this.B, 7, 11);
            this.C = ROUND315;
            int ROUND316 = ROUND3(this.B, ROUND315, this.D, this.A, 15, 15);
            this.B = ROUND316;
            int i6 = this.A + i2;
            this.A = i6;
            int i7 = ROUND316 + i3;
            this.B = i7;
            int i8 = this.C + i4;
            this.C = i8;
            int i9 = this.D + i5;
            this.D = i9;
            this.A = i6 & (-1);
            this.B = i7 & (-1);
            this.C = i8 & (-1);
            this.D = i9 & (-1);
        }

        public byte[] digest(byte[] bArr) {
            int i;
            int i2 = 128;
            byte[] bArr2 = new byte[128];
            int length = bArr.length;
            int[] iArr = new int[16];
            int i3 = length * 8;
            this.A = 1732584193;
            this.B = -271733879;
            this.C = -1732584194;
            this.D = 271733878;
            int i4 = 0;
            while (true) {
                i = 64;
                if (length <= 64) {
                    break;
                }
                for (int i5 = 0; i5 < 16; i5++) {
                    int i6 = (i5 * 4) + i4;
                    iArr[i5] = (bArr[i6 + 0] & 255) | ((bArr[i6 + 3] << 24) & (-16777216)) | ((bArr[i6 + 2] << 16) & 16711680) | ((bArr[i6 + 1] << 8) & 65280);
                }
                mdfour64(iArr);
                i4 += 64;
                length -= 64;
                i2 = 128;
            }
            int i7 = 0;
            while (i7 < i2) {
                int i8 = i7 + i4;
                bArr2[i7] = i8 < bArr.length ? bArr[i8] : (byte) 0;
                i7++;
                i2 = 128;
                i = 64;
            }
            bArr2[length] = Byte.MIN_VALUE;
            if (length <= 55) {
                bArr2[56] = (byte) (i3 & 255);
                bArr2[57] = (byte) ((i3 >> 8) & 255);
                bArr2[58] = (byte) ((i3 >> 16) & 255);
                bArr2[59] = (byte) ((i3 >> 24) & 255);
                for (int i9 = 0; i9 < 16; i9++) {
                    int i10 = (i9 * 4) + 0;
                    iArr[i9] = (bArr2[i10 + 0] & 255) | ((bArr2[i10 + 3] << 24) & (-16777216)) | ((bArr2[i10 + 2] << 16) & 16711680) | ((bArr2[i10 + 1] << 8) & 65280);
                }
                mdfour64(iArr);
            } else {
                bArr2[56] = (byte) (i3 & 255);
                bArr2[57] = (byte) ((i3 >> 8) & 255);
                bArr2[58] = (byte) ((i3 >> 16) & 255);
                bArr2[59] = (byte) ((i3 >> 24) & 255);
                for (int i11 = 0; i11 < 16; i11++) {
                    int i12 = (i11 * 4) + 0;
                    iArr[i11] = (bArr2[i12 + 0] & 255) | ((bArr2[i12 + 3] << 24) & (-16777216)) | ((bArr2[i12 + 2] << 16) & 16711680) | ((bArr2[i12 + 1] << 8) & 65280);
                }
                mdfour64(iArr);
                for (int i13 = 0; i13 < 16; i13++) {
                    int i14 = (i13 * 4) + i;
                    iArr[i13] = (bArr2[i14 + 0] & 255) | ((bArr2[i14 + 3] << 24) & (-16777216)) | ((bArr2[i14 + 2] << 16) & 16711680) | ((bArr2[i14 + 1] << 8) & 65280);
                }
                mdfour64(iArr);
            }
            for (int i15 = 0; i15 < i2; i15++) {
                bArr2[i15] = (byte) 0;
            }
            for (int i16 = 0; i16 < 16; i16++) {
                int i17 = (i16 * 4) + 0;
                iArr[i16] = (bArr2[i17 + 0] & 255) | ((bArr2[i17 + 3] << 24) & (-16777216)) | ((bArr2[i17 + 2] << 16) & 16711680) | ((bArr2[i17 + 1] << 8) & 65280);
            }
            int i18 = this.A;
            bArr2[0] = (byte) (i18 & 255);
            bArr2[1] = (byte) ((i18 >> 8) & 255);
            bArr2[2] = (byte) ((i18 >> 16) & 255);
            bArr2[3] = (byte) ((i18 >> 24) & 255);
            int i19 = this.B;
            bArr2[4] = (byte) (i19 & 255);
            bArr2[5] = (byte) ((i19 >> 8) & 255);
            bArr2[6] = (byte) ((i19 >> 16) & 255);
            bArr2[7] = (byte) ((i19 >> 24) & 255);
            int i20 = this.C;
            bArr2[8] = (byte) (i20 & 255);
            bArr2[9] = (byte) ((i20 >> 8) & 255);
            bArr2[10] = (byte) ((i20 >> 16) & 255);
            bArr2[11] = (byte) ((i20 >> 24) & 255);
            int i21 = this.D;
            bArr2[12] = (byte) (i21 & 255);
            bArr2[13] = (byte) ((i21 >> 8) & 255);
            bArr2[14] = (byte) ((i21 >> 16) & 255);
            bArr2[15] = (byte) ((i21 >> 24) & 255);
            this.D = 0;
            this.C = 0;
            this.B = 0;
            this.A = 0;
            return bArr2;
        }

        public MD4Digest(HashActivity hashActivity) {
            this.this$0 = hashActivity;
        }
    }
}
