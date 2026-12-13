package com.doubihuaji.Tool.util;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.DialogInterface;
import android.icu.text.SimpleDateFormat;
import android.os.Bundle;
import android.view.View;
import com.doubihuaji.Tool.R;
import java.util.Date;

/* loaded from: classes.dex */
public class TimeActivity extends UtilActivity implements DialogInterface.OnClickListener {
    private static String[] Time = {"yyyy-MM-dd HH:mm:ss", "yyyy-MM-dd", "System.currentTimeMillis"};
    private ClipboardManager clipboard;

    public TimeActivity() {
        setActivity(this);
    }

    @Override // com.doubihuaji.Tool.util.UtilActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.clipboard = (ClipboardManager) getSystemService("clipboard");
        setTitle("Time");
        setAllAlgorithm(new String[]{"yyyy_MM_dd HH:mm:ss", "yyyy_MM_dd"});
        setButton("格式", "输入进制", "时间戳", "日期");
        setToolImage(true, true, true, false, false);
        setEditHint("请输入要转换的文本");
        setAlgorithmEmptyMessage("还没选择格式");
        setLowerDIYToolImage(R.drawable.ic_time_date, R.drawable.ic_smali_code);
        setRWModeClose(true);
        setCopy(true);
    }

    @Override // com.doubihuaji.Tool.util.UtilActivity
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.btn_algorithm /* 2131230794 */:
                AlgorithmListDialog("格式", getAllAlgorithm(), getAlgorithmIndex());
                return;
            case R.id.btn_code /* 2131230795 */:
                CodeListDialog("输入进制", new String[]{"十进制", "十六进制"}, getCodeIndex());
                return;
            case R.id.btn_encode /* 2131230796 */:
            case R.id.btn_decode /* 2131230797 */:
                new Thread(this).start();
                break;
            case R.id.btn_tool_1 /* 2131230808 */:
                DialogListShow("Time", Time);
                break;
            case R.id.btn_tool_2 /* 2131230810 */:
                DialogListShow("Code", new String[]{"Smali", "Hex"});
                break;
        }
        super.onClick(view);
    }

    @Override // com.doubihuaji.Tool.util.UtilActivity
    public void onDialogResult3(String str, int i) {
        String text2 = getText2();
        if (str.equals("yyyy-MM-dd HH:mm:ss") || str.equals("yyyy-MM-dd")) {
            setEditText(new SimpleDateFormat(Time[i]).format(new Date(System.currentTimeMillis())));
            return;
        }
        if (str.equals("System.currentTimeMillis")) {
            setEditText(String.valueOf(System.currentTimeMillis()));
            return;
        }
        if (str.equals("Smali")) {
            if (text2.length() != 0) {
                this.clipboard.setPrimaryClip(ClipData.newPlainText(null, new StringBuffer().append(new StringBuffer().append("const-wide v0, 0x").append(transRadix(text2, 10, 16)).toString()).append("L").toString()));
                Toast("已复制到剪贴板");
                return;
            }
            return;
        }
        if (str.equals("Hex") && text2.length() != 0) {
            this.clipboard.setPrimaryClip(ClipData.newPlainText(null, new StringBuffer().append("0x").append(transRadix(text2, 10, 16)).toString()));
            Toast("已复制到剪贴板");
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
        String str2 = new String(getTextBytes());
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(str.replace("_", "-"));
        String str3 = new String(str2);
        if (isDecode()) {
            return simpleDateFormat.format(new Date(Long.valueOf(transRadix(str3)).longValue()));
        }
        return String.valueOf(simpleDateFormat.parse(str3).getTime());
    }

    private String transRadix(String str) {
        if (getCodeIndex() == 1) {
            return transRadix(str, 16, 10);
        }
        return str;
    }
}
