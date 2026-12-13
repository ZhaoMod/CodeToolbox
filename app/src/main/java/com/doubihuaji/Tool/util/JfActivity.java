package com.doubihuaji.Tool.util;

import android.os.Bundle;
import android.view.View;
import com.doubihuaji.Tool.R;
import java.io.File;

/* loaded from: classes.dex */
public class JfActivity extends UtilActivity {
    public JfActivity() {
        setActivity(this);
    }

    @Override // com.doubihuaji.Tool.util.UtilActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setTitle("简繁体");
        setButton("规则", "", "简体", "繁体");
        setKEYEditText("字典(默认简体)");
        setIVEditText("字典2(默认繁体)");
        setAlgorithmEmptyMessage("还没选择字典");
        setAllAlgorithm(new String[]{"默认字典", "DIY字典", "默认字典+DIY字典"});
        setEditHint("请输入要转换的文本");
        setToolImage(true, true, true, false, false);
        Uplayout(getAlgorithmIndex());
        setCopy(true);
    }

    @Override // com.doubihuaji.Tool.util.UtilActivity
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.btn_algorithm /* 2131230794 */:
                AlgorithmListDialog("规则", getAllAlgorithm(), getAlgorithmIndex());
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
        Uplayout(i);
        if (i != 0) {
            DialogShow("提示", "规则优先使用DIY字典替换，如果使用DIY字典需要注意两个字典长度必须一致！！！");
        }
    }

    private void Uplayout(int i) {
        if (i != 0) {
            OpenKEYLayout();
            OpenIVLayout();
        } else {
            CloseKEYLayout();
            CloseIVLayout();
        }
    }

    @Override // com.doubihuaji.Tool.util.UtilActivity
    public String setEditHint(boolean z) {
        if (z) {
            return "请输入要转换的文本";
        }
        return "请输入要转换的文件路径";
    }

    @Override // com.doubihuaji.Tool.util.UtilActivity
    public Object MainAlgorithm(String str) throws Exception {
        String str2;
        String str3;
        String assetsFileText;
        String[] strArr;
        String str4 = null;
        int algorithmIndex = getAlgorithmIndex();
        if (algorithmIndex == 0) {
            str2 = null;
            str3 = null;
        } else {
            str2 = new String(getKEYBytes());
            str3 = new String(getIVBytes());
            if (new File(str2).isFile()) {
                str2 = ReadString(str2);
            }
            if (new File(str3).isFile()) {
                str3 = ReadString(str3);
            }
        }
        switch (algorithmIndex) {
            case 0:
                str4 = getAssetsFileText("Simplified Chinese.txt");
                assetsFileText = getAssetsFileText("Traditional Chinese.txt");
                break;
            case HandlerMessage.ToastShow /* 1 */:
                str4 = str2;
                assetsFileText = str3;
                break;
            case 2:
                str4 = new StringBuffer().append(str2).append(getAssetsFileText("Simplified Chinese.txt")).toString();
                assetsFileText = new StringBuffer().append(str3).append(getAssetsFileText("Traditional Chinese.txt")).toString();
                break;
            default:
                assetsFileText = null;
                break;
        }
        String[] split = str4.split("");
        String[] split2 = assetsFileText.split("");
        if (isDecode()) {
            strArr = split;
        } else {
            strArr = split2;
            split2 = split;
        }
        String str5 = new String(getTextBytes());
        for (int i = 0; i < split.length; i++) {
            if (str5.contains(split2[i])) {
                str5 = str5.replaceAll(split2[i], strArr[i]);
            }
        }
        return str5;
    }
}
