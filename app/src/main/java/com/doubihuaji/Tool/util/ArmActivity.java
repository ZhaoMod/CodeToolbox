package com.doubihuaji.Tool.util;

import android.os.Bundle;
import android.view.View;
import com.doubihuaji.Tool.Http;
import com.doubihuaji.Tool.R;
import java.io.IOException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class ArmActivity extends UtilActivity {
    public ArmActivity() {
        setActivity(this);
    }

    @Override // com.doubihuaji.Tool.util.UtilActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setTitle("Arm");
        setRWModeClose(true);
        setEditHint("请输入要转换的文本");
        setAlgorithmEmptyMessage("还没选择转换类型");
        setButton("类型", "", "十六进制", "汇编");
        setAllAlgorithm(new String[]{"arm", "arm64"});
        setToolImage(true, true, true, getAlgorithmType().equals("BASE16"), false);
        DialogShow("提示", "此功能需联网使用");
        setCopy(true);
    }

    @Override // com.doubihuaji.Tool.util.UtilActivity
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.btn_algorithm /* 2131230794 */:
                AlgorithmListDialog("类型", getAllAlgorithm(), getAlgorithmIndex());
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
        setToolImage(true, true, true, str.equals("BASE16"), false);
    }

    @Override // com.doubihuaji.Tool.util.UtilActivity
    public Object MainAlgorithm(String str) throws Exception {
        String str2 = new String(getTextBytes());
        String algorithmType = getAlgorithmType();
        if (isDecode()) {
            return new JSONObject(POST("{\"hex\":\"text\",\"offset\":\"\",\"arch\":[\"arm64\",\"arm\",\"thumb\"]}".replace("text", str2.replace("\n", "\\n")))).getJSONObject("asm").getJSONArray(algorithmType).getString(1).replace("\\n", "\n");
        }
        return new JSONObject(POST("{\"asm\":\"text\",\"offset\":\"\",\"arch\":[\"arm64\",\"arm\",\"thumb\"]}".replace("text", str2.replace("\n", "\\n")))).getJSONObject("hex").getJSONArray(algorithmType).getString(1).replace("\\n", "\n");
    }

    private static String POST(String str) throws IOException {
        return new Http("https://armconverter.com/api/convert").post().setRequestHeader("Content-Type", "text/plain;charset=UTF-8").setRequestText(str).Connection().Response().getResponseText();
    }
}
