package com.doubihuaji.Tool.util;

import android.os.Bundle;
import android.view.View;
import com.doubihuaji.Tool.R;

/* loaded from: classes.dex */
public class AsciiActivity extends UtilActivity {
    public AsciiActivity() {
        setActivity(this);
    }

    @Override // com.doubihuaji.Tool.util.UtilActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setTitle("StrToAscii");
        setAllAlgorithm(new String[]{"default", "&#"});
        setAlgorithmEmptyMessage("还没选择格式");
        setButton("格式", "", "编码", "解码");
        setToolImage(true, true, true, false, false);
        setCopy(true);
    }

    @Override // com.doubihuaji.Tool.util.UtilActivity
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.btn_algorithm /* 2131230794 */:
                AlgorithmListDialog("格式", getAllAlgorithm(), getAlgorithmIndex());
                return;
            case R.id.btn_encode /* 2131230796 */:
            case R.id.btn_decode /* 2131230797 */:
                new Thread(this).start();
                break;
        }
        super.onClick(view);
    }

    @Override // com.doubihuaji.Tool.util.UtilActivity
    public Object MainAlgorithm(String str) {
        String str2 = new String(getTextBytes());
        if (isDecode()) {
            return AsciiToString(str2);
        }
        return StringToAscii(str2);
    }

    private String StringToAscii(String str) {
        StringBuffer stringBuffer = new StringBuffer();
        if (getAlgorithmIndex() == 1) {
            for (int i = 0; i < str.length(); i++) {
                stringBuffer.append("&#");
                stringBuffer.append((int) str.charAt(i));
                stringBuffer.append(";");
            }
        } else {
            for (int i2 = 0; i2 < str.length(); i2++) {
                stringBuffer.append((int) str.charAt(i2));
                stringBuffer.append(",");
            }
            String stringBuffer2 = stringBuffer.toString();
            stringBuffer = new StringBuffer();
            stringBuffer.append("[");
            stringBuffer.append(stringBuffer2.substring(0, stringBuffer2.length() - 1));
            stringBuffer.append("]");
        }
        return stringBuffer.toString();
    }

    private String AsciiToString(String str) {
        String[] split;
        StringBuffer stringBuffer = new StringBuffer();
        if (getAlgorithmIndex() == 1) {
            split = str.replace("&#", "").split(";");
        } else {
            split = str.replace("[", "").replace("]", "").replace(" ", "").split(",");
        }
        for (String str2 : split) {
            stringBuffer.append((char) Integer.parseInt(str2));
        }
        return stringBuffer.toString();
    }
}
