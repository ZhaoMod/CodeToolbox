package com.doubihuaji.Tool.util;

import android.os.Bundle;
import android.view.View;
import com.doubihuaji.Tool.R;

/* loaded from: classes.dex */
public class FzActivity extends UtilActivity {
    public FzActivity() {
        setActivity(this);
    }

    @Override // com.doubihuaji.Tool.util.UtilActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setTitle("Reverse");
        setAllAlgorithm(new String[]{"FzActivity"});
        setButton("", "", "反转", "");
        setEditHint("请输入要转换的文本");
        setToolImage(true, true, true, true, false);
        setCopy(true);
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
    public String setEditHint(boolean z) {
        if (z) {
            return "请输入要转换的文本";
        }
        return "请输入要转换的文件路径";
    }

    @Override // com.doubihuaji.Tool.util.UtilActivity
    public Object MainAlgorithm(String str) {
        StringBuffer stringBuffer = new StringBuffer(new String(getTextBytes()));
        stringBuffer.reverse();
        return stringBuffer.toString();
    }
}
