package com.doubihuaji.Tool.util;

import android.os.Bundle;
import android.view.View;
import com.doubihuaji.Tool.R;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public class ReplaceActivity extends UtilActivity {
    public ReplaceActivity() {
        setActivity(this);
    }

    @Override // com.doubihuaji.Tool.util.UtilActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setTitle("Replace");
        setKEYEditText("替换....");
        setIVEditText("为...");
        setAllAlgorithm(new String[]{"default", "Regex"});
        setButton("方式", "", "替换", "");
        setEditHint("请输入要替换的文本");
        setAlgorithmEmptyMessage("还没选择替换方式");
        setToolImage(true, true, true, false, false);
        setCopy(true);
    }

    @Override // com.doubihuaji.Tool.util.UtilActivity
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.btn_algorithm /* 2131230794 */:
                AlgorithmListDialog("方式", getAllAlgorithm(), getAlgorithmIndex());
                return;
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
            return "请输入要替换的文本";
        }
        return "请输入要替换的文件路径";
    }

    @Override // com.doubihuaji.Tool.util.UtilActivity
    public Object MainAlgorithm(String str) throws Exception {
        String str2 = new String(getTextBytes());
        String str3 = new String(getKEYBytes());
        String str4 = new String(getIVBytes());
        if (getAlgorithmIndex() == 0) {
            return str2.replace(str3, str4);
        }
        Matcher matcher = Pattern.compile(str3).matcher(str2);
        while (matcher.find()) {
            str2 = str2.replace(matcher.group(), str4);
        }
        return str2;
    }
}
