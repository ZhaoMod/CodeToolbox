package com.doubihuaji.Tool.util;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import com.doubihuaji.Tool.R;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public class RegexActivity extends UtilActivity implements DialogInterface.OnClickListener {
    private static String[] Regex = {"$0 \\n ", "$0 \\n const $1,1", "$0 \\n const-wide $1, 0x1a5d6150d4c0L", "$0 \\n const-string $1, \"\"", "const $1,1", "const-wide $1, 0x1a5d6150d4c0L", "const-string $1, \"\""};

    @Override // com.doubihuaji.Tool.util.UtilActivity, android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
    }

    public RegexActivity() {
        setActivity(this);
    }

    @Override // com.doubihuaji.Tool.util.UtilActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setTitle("Regex");
        setButton("", "", "正则", "");
        setRWModeClose(true);
        setLowerDIYToolImage(R.drawable.ic_smali_code, 8);
        setEditHint("请输入要正则的文本");
        setAllAlgorithm(new String[]{"RegexActivity"});
        setToolImage(true, false, true, false, false);
        setCopy(true);
    }

    @Override // com.doubihuaji.Tool.util.UtilActivity
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.btn_encode /* 2131230796 */:
                new Thread(this).start();
                break;
            case R.id.btn_tool_1 /* 2131230808 */:
                DialogListShow("正则表达式", Regex);
                return;
        }
        super.onClick(view);
    }

    @Override // com.doubihuaji.Tool.util.UtilActivity
    public void onDialogResult3(String str, int i) {
        ((ClipboardManager) getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText(null, Regex[i]));
        Toast("已复制到剪贴板");
    }

    @Override // com.doubihuaji.Tool.util.UtilActivity
    public Object MainAlgorithm(String str) {
        return Regex(new String(getTextBytes()).split("\n"));
    }

    private String Regex(String[] strArr) {
        StringBuffer stringBuffer = new StringBuffer();
        int i = 0;
        while (i < strArr.length) {
            boolean z = i == strArr.length - 1;
            String trim = strArr[i].trim();
            if (trim.length() > 5) {
                if (trim.startsWith("invoke-")) {
                    stringBuffer.append(invoke(trim));
                } else if (trim.startsWith("new-instance")) {
                    stringBuffer.append("new-instance .*, ");
                    stringBuffer.append(Escape(trim.split("\\s+")[2]));
                } else if (trim.startsWith("iget") || trim.startsWith("iput") || trim.startsWith("sget") || trim.startsWith("sput")) {
                    stringBuffer.append(Field(trim, z));
                } else if (trim.startsWith("const")) {
                    stringBuffer.append(Const(trim, z));
                } else if (trim.startsWith("if-") || trim.startsWith("goto")) {
                    stringBuffer.append(IF(trim));
                } else if (trim.startsWith("move-result")) {
                    stringBuffer.append(trim.split("\\s+")[0]);
                    if (z) {
                        stringBuffer.append(" (.*)");
                    } else {
                        stringBuffer.append(" .*");
                    }
                } else if (trim.startsWith(":try_start_") || trim.startsWith(":try_end_") || trim.startsWith(":catch_") || trim.startsWith(".catch")) {
                    stringBuffer.append(ex(trim));
                } else if (trim.startsWith(".")) {
                    stringBuffer.append("\\..*");
                } else {
                    Matcher matcher = Pattern.compile("[v|p](?:\\d{2}|\\d)").matcher(trim);
                    while (matcher.find()) {
                        trim = trim.replace(matcher.group(), "逗比滑稽");
                    }
                    stringBuffer.append(Escape(trim).replace("逗比滑稽", ".*"));
                }
                stringBuffer.append("\\s+");
            }
            i++;
        }
        String stringBuffer2 = stringBuffer.toString();
        if (stringBuffer2.length() > 10) {
            return stringBuffer2.substring(0, stringBuffer2.length() - 3);
        }
        return stringBuffer2;
    }

    private String ex(String str) {
        StringBuffer stringBuffer = new StringBuffer();
        String[] split = str.split("\\s+");
        if (str.startsWith(":try_start_")) {
            stringBuffer.append(":try_start_.*");
        } else if (str.startsWith(":try_end_")) {
            stringBuffer.append(":try_end_.*");
        } else if (str.startsWith(":catch_")) {
            stringBuffer.append(":catch_.*");
        } else {
            stringBuffer.append(split[0]);
            stringBuffer.append(" ");
            stringBuffer.append(Escape(split[1]));
            stringBuffer.append(" \\{:try_start_.* \\.\\. :try_end_.*\\} :catch_.*");
        }
        return stringBuffer.toString();
    }

    private String IF(String str) {
        StringBuffer stringBuffer = new StringBuffer();
        String[] split = str.split("\\s+");
        stringBuffer.append(split[0]);
        if (str.startsWith("goto")) {
            stringBuffer.append(" :goto_.*");
        } else if (!split[0].contains("z")) {
            stringBuffer.append(" .*, .*, :cond_.*");
        } else {
            stringBuffer.append(" .*, :cond_.*");
        }
        return stringBuffer.toString();
    }

    private String Const(String str, boolean z) {
        StringBuffer stringBuffer = new StringBuffer();
        String[] split = str.split("\\s+");
        stringBuffer.append(split[0]);
        if (z) {
            stringBuffer.append(" (.*), ");
        } else {
            stringBuffer.append(" .*, ");
        }
        if (split[0].startsWith("const-class")) {
            stringBuffer.append(split[2].replace("$", "\\$"));
        } else if (split[0].startsWith("const-string")) {
            stringBuffer.append("\\\"");
            String str2 = split[2];
            if (str2.length() > 2) {
                stringBuffer.append(Escape(str2.substring(1, str2.length() - 1)));
            }
            stringBuffer.append("\\\"");
        } else if (split[split.length - 1].contains("-")) {
            stringBuffer.append("-0x.*");
        } else {
            stringBuffer.append("0x.*");
        }
        return stringBuffer.toString();
    }

    private String invoke(String str) {
        StringBuffer stringBuffer = new StringBuffer();
        String[] split = str.split("\\s+");
        stringBuffer.append(split[0]);
        stringBuffer.append(" ");
        if (split[1].length() == 3 && !split[2].equals("..")) {
            stringBuffer.append("\\{\\}, ");
        } else {
            stringBuffer.append("\\{.*\\}, ");
        }
        stringBuffer.append(Escape(split[split.length - 1]));
        return stringBuffer.toString();
    }

    private String Field(String str, boolean z) {
        String str2;
        StringBuffer stringBuffer = new StringBuffer();
        String[] split = str.split("\\s+");
        stringBuffer.append(split[0]);
        stringBuffer.append(" ");
        if (str.startsWith("s")) {
            if (z) {
                stringBuffer.append("(.*), ");
            } else {
                stringBuffer.append(".*, ");
            }
            str2 = split[2];
        } else {
            if (z) {
                stringBuffer.append("(.*), .*, ");
            } else {
                stringBuffer.append(".*, .*, ");
            }
            str2 = split[3];
        }
        stringBuffer.append(str2.replace("[", "\\[").replace("$", "\\$"));
        return stringBuffer.toString();
    }

    private String Escape(String str) {
        return str.replace("\\", "\\\\").replace("$", "\\$").replace("*", "\\*").replace("+", "\\+").replace(".", "\\.").replace("?", "\\?").replace("^", "\\^").replace("|", "\\|").replace("(", "\\(").replace(")", "\\)").replace("{", "\\{").replace("}", "\\}").replace("[", "\\[").replace("]", "\\]");
    }
}
