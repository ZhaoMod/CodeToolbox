package com.doubihuaji.Tool.util;

import android.os.Bundle;
import android.view.View;
import com.doubihuaji.Tool.R;
import java.util.HashMap;

/* loaded from: classes.dex */
public class DxxActivity extends UtilActivity {
    private static HashMap<Integer, String> map;

    static {
        HashMap<Integer, String> hashMap = new HashMap<>();
        for (int i = 0; i < "ABCDEFGHIJKLNMOPQRSTUVWSYZ".length(); i++) {
            char charAt = "ABCDEFGHIJKLNMOPQRSTUVWSYZ".charAt(i);
            char charAt2 = "abcdefghijklnmopqrstuvwsyz".charAt(i);
            hashMap.put(Integer.valueOf(charAt), String.valueOf(charAt2));
            hashMap.put(Integer.valueOf(charAt2), String.valueOf(charAt));
        }
        map = hashMap;
    }

    public DxxActivity() {
        setActivity(this);
    }

    @Override // com.doubihuaji.Tool.util.UtilActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setTitle("大小写");
        setAllAlgorithm(new String[]{"default", "Alternate"});
        setEditHint("请输入要转换的文本");
        setAlgorithmEmptyMessage("还没选择转换方式");
        setToolImage(true, true, true, false, false);
        setCopy(true);
        if (getAlgorithmIndex() == 1) {
            setButton("方式", "", "交替", "");
        } else {
            setButton("方式", "", "大写", "小写");
        }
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
    public void onDialogResult(int i, String str) {
        super.onDialogResult(i, str);
        if (i == 1) {
            setButton("方式", "", "交替", "");
        } else {
            setButton("方式", "", "大写", "小写");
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
    public Object MainAlgorithm(String str) {
        String str2 = new String(getTextBytes());
        if (getAlgorithmIndex() == 0) {
            return fun1(str2);
        }
        return fun2(str2);
    }

    private String fun1(String str) {
        if (isDecode()) {
            return str.toLowerCase();
        }
        return str.toUpperCase();
    }

    private String fun2(String str) {
        char[] charArray = str.toCharArray();
        for (int i = 0; i < charArray.length; i++) {
            charArray[i] = map.get(Integer.valueOf(charArray[i])).toCharArray()[0];
        }
        return new String(charArray);
    }
}
