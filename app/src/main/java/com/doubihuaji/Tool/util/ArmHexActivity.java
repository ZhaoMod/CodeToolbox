package com.doubihuaji.Tool.util;

import android.os.Bundle;
import android.view.View;
import com.doubihuaji.Tool.R;

/* loaded from: classes.dex */
public class ArmHexActivity extends UtilActivity {
    public ArmHexActivity() {
        setActivity(this);
    }

    @Override // com.doubihuaji.Tool.util.UtilActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setTitle("ArmHextoHex");
        setButton("", "", "反转", "");
        setEditHint("请输入要转换的文本");
        setAllAlgorithm(new String[]{"ArmHexActivity"});
        setToolImage(true, true, true, false, false);
        setCopy(true);
        setRWModeClose(true);
    }

    @Override // com.doubihuaji.Tool.util.UtilActivity
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.btn_encode /* 2131230796 */:
            case R.id.btn_decode /* 2131230797 */:
                new Thread(this).start();
                break;
        }
        super.onClick(view);
    }

    @Override // com.doubihuaji.Tool.util.UtilActivity
    public Object MainAlgorithm(String str) throws Exception {
        return Hex(getText().replace(" ", "").replace("\n", ""));
    }

    private String Hex(String str) {
        StringBuilder sb = new StringBuilder();
        int i = 0;
        while (i < str.length()) {
            int i2 = i + 2;
            sb.insert(0, str.substring(i, Math.min(i2, str.length())));
            i = i2;
        }
        return sb.toString();
    }
}
