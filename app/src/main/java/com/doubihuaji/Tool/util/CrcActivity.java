package com.doubihuaji.Tool.util;

import android.os.Bundle;
import android.view.View;
import com.doubihuaji.Tool.PublicCode;
import com.doubihuaji.Tool.R;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.zip.CRC32;

/* loaded from: classes.dex */
public class CrcActivity extends UtilActivity {
    private static long[] crc32Table = new long[256];

    static {
        for (int i = 0; i < 256; i++) {
            long j = i;
            for (int i2 = 0; i2 < 8; i2++) {
                long j2 = 1;
                if ((j & j2) == j2) {
                    j = (j >> 1) ^ 3988292384L;
                } else {
                    j >>= 1;
                }
            }
            crc32Table[i] = j;
        }
    }

    public CrcActivity() {
        setActivity(this);
    }

    @Override // com.doubihuaji.Tool.util.UtilActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setTitle("CRC32");
        setButton("", "", "修改", "");
        setEditHint("需修改CRC32的文件路径");
        setKEYEditText("修改后的CRC32");
        setRWModeClose(true);
        setRWMode(true);
        setAllAlgorithm(new String[]{"CRC32"});
        setToolImage(true, false, true, false, false);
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
    public void Main2() {
        HandlerMessage handler = getHandler();
        String text = getText();
        byte[] kEYBytes = getKEYBytes();
        if (text != null) {
            try {
                if (text.length() != 0) {
                    if (kEYBytes != null && kEYBytes.length != 0) {
                        if (text.split("\n").length != 1) {
                            handler.setMessage("不支持多路径");
                            handler.sendEmptyMessage(1);
                            return;
                        }
                        File file = new File(text);
                        if (file.exists() && file.isFile()) {
                            handler.setMessage("正在修改Crc...");
                            handler.sendEmptyMessage(0);
                            Long valueOf = Long.valueOf(new String(kEYBytes), 16);
                            Long l = valueOf;
                            long longValue = valueOf.longValue();
                            while (getFileCrc32(text) != longValue) {
                                FileOutputStream fileOutputStream = new FileOutputStream(text, true);
                                fileOutputStream.write(getAddBytes(getFileCrc32(text), longValue));
                                fileOutputStream.close();
                            }
                            handler.addMessage(new StringBuffer().append("写入CRC值：").append(Long.toHexString(longValue)).toString());
                            handler.addMessage("成功");
                            handler.sendEmptyMessage(0);
                            try {
                                Thread.sleep(300);
                            } catch (InterruptedException e) {
                            }
                            handler.setMessage("修改成功");
                            handler.sendEmptyMessage(1);
                            return;
                        }
                        handler.setMessage("该路径不合法或不是文件");
                        handler.sendEmptyMessage(1);
                        return;
                    }
                    handler.setMessage("CRC值为空");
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

    public long getFileCrc32(String str) {
        long j = -1;
        try {
            CRC32 crc32 = new CRC32();
            FileInputStream fileInputStream = new FileInputStream(str);
            byte[] bArr = new byte[getSPInt2("InputStream", 1) * 1024];
            while (true) {
                int read = fileInputStream.read(bArr);
                if (read != -1) {
                    crc32.update(bArr, 0, read);
                } else {
                    fileInputStream.close();
                    j = crc32.getValue();
                    return j;
                }
            }
        } catch (Exception e) {
            return j;
        }
    }

    private byte[] getAddBytes(long j, long j2) {
        byte[] bArr = new byte[4];
        int[] iArr = new int[4];
        long[] jArr = new long[4];
        long[] jArr2 = new long[4];
        long j3 = j2 ^ 4294967295L;
        jArr[3] = j3;
        int index = getIndex(j3 >> 24);
        iArr[3] = index;
        long j4 = crc32Table[index] ^ jArr[3];
        jArr[2] = j4;
        int index2 = getIndex(j4 >> 16);
        iArr[2] = index2;
        long j5 = (crc32Table[index2] >> 8) ^ jArr[2];
        jArr[1] = j5;
        int index3 = getIndex(j5 >> 8);
        iArr[1] = index3;
        long j6 = (crc32Table[index3] >> 16) ^ jArr[1];
        jArr[0] = j6;
        int index4 = getIndex(j6);
        iArr[0] = index4;
        long j7 = j ^ 4294967295L;
        jArr2[0] = j7;
        byte b = getByte(j7, index4);
        bArr[0] = b;
        long xor = getXor(jArr2[0], b);
        jArr2[1] = xor;
        byte b2 = getByte(xor, iArr[1]);
        bArr[1] = b2;
        long xor2 = getXor(jArr2[1], b2);
        jArr2[2] = xor2;
        byte b3 = getByte(xor2, iArr[2]);
        bArr[2] = b3;
        long xor3 = getXor(jArr2[2], b3);
        jArr2[3] = xor3;
        bArr[3] = getByte(xor3, iArr[3]);
        return bArr;
    }

    private long getXor(long j, byte b) {
        return (j >> 8) ^ crc32Table[(int) ((b ^ j) & 255)];
    }

    private int getIndex(long j) {
        int i = 0;
        while (true) {
            long[] jArr = crc32Table;
            if (i >= jArr.length) {
                return 0;
            }
            if ((jArr[i] >> 24) != j) {
                i++;
            } else {
                return i;
            }
        }
    }

    private byte getByte(long j, int i) {
        int i2 = -128;
        while (true) {
            byte b = (byte) i2;
            if (b < Byte.MAX_VALUE) {
                if (i != ((int) ((b ^ j) & 255))) {
                    i2 = b + 1;
                } else {
                    return b;
                }
            } else {
                return (byte) 0;
            }
        }
    }
}
