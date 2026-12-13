package com.doubihuaji.Tool.util;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import com.doubihuaji.Tool.R;

/* loaded from: classes.dex */
public class FloatActivity extends UtilActivity {
    private boolean Base;

    public FloatActivity() {
        setActivity(this);
    }

    @Override // com.doubihuaji.Tool.util.UtilActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        int i;
        String str;
        super.onCreate(bundle);
        setTitle("FloatToHex");
        setRWModeClose(true);
        setEditHint("请输入要转换的文本");
        setAlgorithmEmptyMessage("还没选择转换类型");
        setAllAlgorithm(new String[]{"Double", "Float"});
        if (getCodeIndex() == -1) {
            setCodeIndex(0);
        }
        boolean sPBoolean = getSPBoolean("Base", false);
        this.Base = sPBoolean;
        if (sPBoolean) {
            i = R.drawable.ic_radix_dec;
            str = "十进制";
        } else {
            i = R.drawable.ic_radix_hex;
            str = "十六进制";
        }
        setButton("类型", "输入进制", str, "浮点数");
        setLowerDIYToolImage(i, R.drawable.ic_smali_code);
        setToolImage(true, true, true, false, false);
        setCopy(true);
    }

    @Override // com.doubihuaji.Tool.util.UtilActivity
    public void onClick(View view) {
        int i;
        String stringBuffer;
        String str = "十六进制";
        switch (view.getId()) {
            case R.id.btn_algorithm /* 2131230794 */:
                AlgorithmListDialog("类型", getAllAlgorithm(), getAlgorithmIndex());
                return;
            case R.id.btn_code /* 2131230795 */:
                CodeListDialog("输入进制", new String[]{"十进制", "十六进制"}, getCodeIndex());
                return;
            case R.id.btn_encode /* 2131230796 */:
            case R.id.btn_decode /* 2131230797 */:
                new Thread(this).start();
                break;
            case R.id.btn_tool_1 /* 2131230808 */:
                ImageView imageView = (ImageView) findViewById(R.id.iv_tool_1);
                if (!this.Base) {
                    Toast("输出进制：十进制");
                    i = R.drawable.ic_radix_dec;
                    str = "十进制";
                } else {
                    Toast("输出进制：十六进制");
                    i = R.drawable.ic_radix_hex;
                }
                boolean z = !this.Base;
                this.Base = z;
                setSPBoolean("Base", z);
                imageView.setImageResource(i);
                setButton("类型", "输入进制", str, "浮点数");
                return;
            case R.id.btn_tool_2 /* 2131230810 */:
                String text2 = getText2();
                if (text2 == null || text2.length() == 0 || isDecode()) {
                    Toast("无法转换为smali代码");
                    return;
                }
                if (text2.length() > 10) {
                    stringBuffer = new StringBuffer().append(new StringBuffer().append("const-wide v0, 0x").append(transRadix3(text2)).toString()).append("L").toString();
                } else {
                    stringBuffer = new StringBuffer().append("const v0, 0x").append(transRadix3(text2)).toString();
                }
                ((ClipboardManager) getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText(null, stringBuffer));
                Toast("已复制Smali代码");
                return;
        }
        super.onClick(view);
    }

    @Override // com.doubihuaji.Tool.util.UtilActivity
    public Object MainAlgorithm(String str) {
        String str2 = new String(getTextBytes());
        if (str.equals("Double")) {
            return Double(str2);
        }
        if (str.equals("Float")) {
            return Float(str2);
        }
        return str2;
    }

    private String Float(String str) {
        String transRadix = transRadix(str);
        if (!isDecode()) {
            return transRadix2(Integer.toString(Float.floatToIntBits(Float.valueOf(transRadix).floatValue())));
        }
        return transRadix2(String.valueOf(Float.intBitsToFloat((int) Long.parseLong(transRadix))).replace(".0", ""));
    }

    private String Double(String str) {
        String transRadix = transRadix(str);
        if (!isDecode()) {
            return transRadix2(Long.toString(Double.doubleToLongBits(Double.valueOf(transRadix).doubleValue())));
        }
        return transRadix2(String.valueOf(Double.valueOf(Double.longBitsToDouble(Long.valueOf(Long.parseLong(transRadix)).longValue()))).replace(".0", ""));
    }

    private String transRadix(String str) {
        if (getCodeIndex() == 1) {
            return transRadix(str, 16, 10);
        }
        return str;
    }

    private String transRadix2(String str) {
        if (this.Base) {
            return str;
        }
        return transRadix(str, 10, 16);
    }

    private String transRadix3(String str) {
        if (this.Base) {
            return transRadix(str, 10, 16);
        }
        return str;
    }
}
