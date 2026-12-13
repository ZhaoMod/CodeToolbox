package com.doubihuaji.Tool.util;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import com.doubihuaji.Tool.R;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.util.Arrays;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public class CodeActivity extends UtilActivity {
    private boolean ByteRegular;
    private ImageView image;

    public CodeActivity() {
        setActivity(this);
    }

    @Override // com.doubihuaji.Tool.util.UtilActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setTitle("Code");
        setButton("算法", "", "加密", "解密");
        setAllAlgorithm(new String[]{"BYTE", "URL", "Unicode", "Tianyu"});
        boolean equals = getAlgorithmType().equals("BYTE");
        int i = R.drawable.ic_byte_array_off;
        if (equals) {
            setLowerDIYToolImage(R.drawable.ic_byte_array_off, 8);
        } else {
            setLowerDIYToolImage(8, 8);
        }
        setToolImage(true, true, true, false, false);
        this.image = (ImageView) findViewById(R.id.iv_tool_1);
        if (!getSPBoolean("Byte2", false)) {
            this.ByteRegular = false;
        } else {
            this.ByteRegular = true;
            i = R.drawable.ic_byte_array_on;
        }
        this.image.setImageResource(i);
    }

    @Override // com.doubihuaji.Tool.util.UtilActivity
    public void onClick(View view) {
        int i;
        switch (view.getId()) {
            case R.id.btn_algorithm /* 2131230794 */:
                AlgorithmListDialog("", getAllAlgorithm(), getAlgorithmIndex());
                return;
            case R.id.btn_encode /* 2131230796 */:
            case R.id.btn_decode /* 2131230797 */:
                new Thread(this).start();
                break;
            case R.id.btn_tool_1 /* 2131230808 */:
                DialogShow("提示", "在我们Log打印日志时，难免会有可能打印到很多Byte数组，此时如果想看到数组内容，得一串一串扔进工具箱解码难免会有点繁琐，而此功能会从你给的文本中匹配[]中的内容进行解码，从而能更快捷的解码所有数组");
                if (this.ByteRegular) {
                    this.ByteRegular = false;
                    i = R.drawable.ic_byte_array_off;
                } else {
                    this.ByteRegular = true;
                    i = R.drawable.ic_byte_array_on;
                }
                this.image.setImageResource(i);
                setSPBoolean("Byte2", this.ByteRegular);
                return;
        }
        super.onClick(view);
    }

    @Override // com.doubihuaji.Tool.util.UtilActivity
    public void onDialogResult(int i, String str) {
        super.onDialogResult(i, str);
        if (str.equals("BYTE")) {
            setLowerDIYToolImage(R.drawable.ic_byte_array_off, 8);
        } else if (str.equals("Tianyu")) {
            setButton("算法", "", "", "解密");
        } else {
            setLowerDIYToolImage(8, 8);
        }
    }

    @Override // com.doubihuaji.Tool.util.UtilActivity
    public Object MainAlgorithm(String str) {
        byte[] textBytes = getTextBytes();
        if (str.equals("BYTE")) {
            return BYTE(textBytes);
        }
        if (str.equals("URL")) {
            return URL(textBytes);
        }
        if (str.equals("Unicode")) {
            return Unicode(textBytes);
        }
        if (str.equals("Tianyu")) {
            return Tianyu(textBytes);
        }
        return ":)";
    }

    private byte[] Tianyu(byte[] bArr) {
        return bArr;
    }

    private Object Unicode(byte[] bArr) {
        String str = new String(bArr);
        if (isDecode()) {
            return UnicodeDecode(str);
        }
        return UnicodeEncode(str);
    }

    private String UnicodeEncode(String str) {
        String valueOf;
        String str2 = "";
        for (int i = 0; i < str.length(); i++) {
            char charAt = str.charAt(i);
            if (charAt > 127) {
                valueOf = new StringBuffer().append("\\u").append(Integer.toHexString(charAt)).toString();
            } else {
                valueOf = String.valueOf(str.charAt(i));
            }
            str2 = new StringBuffer().append(str2).append(valueOf).toString();
        }
        return str2;
    }

    private String UnicodeDecode(String str) {
        int i;
        char c;
        int length = str.length();
        StringBuffer stringBuffer = new StringBuffer(length);
        int i2 = 0;
        while (i2 < length) {
            int i3 = i2 + 1;
            char charAt = str.charAt(i2);
            if (charAt == '\\') {
                i2 = i3 + 1;
                char charAt2 = str.charAt(i3);
                if (charAt2 == 'u') {
                    int i4 = 0;
                    int i5 = 0;
                    while (i4 < 4) {
                        if (i2 < str.length()) {
                            i = i2 + 1;
                            c = str.charAt(i2);
                        } else {
                            i = i2;
                            c = '!';
                        }
                        switch (c) {
                            case '0':
                            case '1':
                            case '2':
                            case '3':
                            case '4':
                            case '5':
                            case '6':
                            case '7':
                            case '8':
                            case '9':
                                i5 = ((i5 << 4) + c) - 48;
                                break;
                            case 'A':
                            case 'B':
                            case 'C':
                            case 'D':
                            case 'E':
                            case 'F':
                                i5 = (((i5 << 4) + 10) + c) - 65;
                                break;
                            case 'a':
                            case 'b':
                            case 'c':
                            case 'd':
                            case 'e':
                            case 'f':
                                i5 = (((i5 << 4) + 10) + c) - 97;
                                break;
                            default:
                                return "";
                        }
                        i4++;
                        i2 = i;
                    }
                    stringBuffer.append((char) i5);
                } else {
                    if (charAt2 == 't') {
                        charAt2 = '\t';
                    } else if (charAt2 == 'r') {
                        charAt2 = '\r';
                    } else if (charAt2 == 'n') {
                        charAt2 = '\n';
                    } else if (charAt2 == 'f') {
                        charAt2 = '\f';
                    }
                    stringBuffer.append(charAt2);
                }
            } else {
                stringBuffer.append(charAt);
                i2 = i3;
            }
        }
        return stringBuffer.toString();
    }

    private Object URL(byte[] bArr) {
        String str = new String(bArr);
        try {
            if (isDecode()) {
                return URLDecoder.decode(str, "UTF-8");
            }
            return URLEncoder.encode(str, "UTF-8");
        } catch (UnsupportedEncodingException e) {
            return str;
        }
    }

    private Object BYTE(byte[] bArr) {
        if (isDecode()) {
            String str = new String(bArr);
            if (this.ByteRegular) {
                Matcher matcher = Pattern.compile("\\[.*\\]").matcher(str);
                while (matcher.find()) {
                    String group = matcher.group();
                    if (!group.equals("[]")) {
                        try {
                            str = str.replace(group, new String(Byte(group)));
                        } catch (Exception e) {
                            return str;
                        }
                    }
                }
                return str;
            }
            return Byte(str);
        }
        return Arrays.toString(bArr);
    }

    private byte[] Byte(String str) {
        String[] split = str.replace("\n", "").replace("[", "").replace("]", "").replace("(byte)", "").replace(" ", "").split(",");
        int length = split.length;
        byte[] bArr = new byte[length];
        for (int i = 0; length > i; i++) {
            bArr[i] = (byte) Integer.valueOf(split[i]).intValue();
        }
        return bArr;
    }
}
