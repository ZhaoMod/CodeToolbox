package com.doubihuaji.Tool.util;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import com.doubihuaji.Tool.R;
import java.math.BigInteger;

/* loaded from: classes.dex */
public class HexStrActivity extends UtilActivity implements SeekBar.OnSeekBarChangeListener {
    private int progress;
    private TextView textview;

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStartTrackingTouch(SeekBar seekBar) {
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStopTrackingTouch(SeekBar seekBar) {
    }

    public HexStrActivity() {
        setActivity(this);
    }

    @Override // com.doubihuaji.Tool.util.UtilActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        String str;
        super.onCreate(bundle);
        setTitle("StrToHex");
        setAllAlgorithm(new String[]{"default", "0x*"});
        setEditHint("请输入要转换的文本");
        if (getAlgorithmIndex() == -1) {
            setAlgorithmIndex(0);
            setAlgorithmType("default");
        }
        if (this.progress == 16) {
            str = "格式";
        } else {
            str = "";
        }
        setButton(str, "", "编码", "解码");
        setToolImage(true, true, true, true, false);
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
    public String setEditHint(boolean z) {
        if (z) {
            return "请输入要转换的文本";
        }
        return "请输入要转换的文件路径";
    }

    @Override // com.doubihuaji.Tool.util.UtilActivity
    public LinearLayout setDiyButtonLayout(int i) {
        LinearLayout diyButtonLayout = super.setDiyButtonLayout(0);
        EditText editText = (EditText) findViewById(R.id.et_input);
        editText.setMaxLines(11);
        editText.setMinLines(11);
        View inflate = LayoutInflater.from(this).inflate(R.layout.view_seekbar_panel, (ViewGroup) diyButtonLayout, false);
        diyButtonLayout.addView(inflate);
        this.textview = (TextView) inflate.findViewById(R.id.tv_seekbar_value);
        SeekBar seekBar = (SeekBar) inflate.findViewById(R.id.seekbar_primary);
        seekBar.setMin(2);
        seekBar.setMax(36);
        StringBuffer stringBuffer = new StringBuffer();
        int sPInt = getSPInt("Progress", 10);
        this.progress = sPInt;
        stringBuffer.append("进制：");
        stringBuffer.append(sPInt);
        stringBuffer.append("进制");
        this.textview.setText(stringBuffer.toString());
        seekBar.setProgress(sPInt);
        seekBar.setOnSeekBarChangeListener(this);
        return diyButtonLayout;
    }

    private String transRadix(byte[] bArr) {
        if (isDecode()) {
            String str = new String(bArr);
            if (this.progress == 16 && getAlgorithmIndex() == 1) {
                str = str.replace("0x", "").replace("0X", "").replace(" ", "");
            }
            return new String(new BigInteger(str, this.progress).toByteArray());
        }
        String bigInteger = new BigInteger(1, bArr).toString(this.progress);
        if (this.progress == 16 && getAlgorithmIndex() == 1) {
            StringBuffer stringBuffer = new StringBuffer();
            for (int i = 0; i < bigInteger.length() / 2; i++) {
                int i2 = i * 2;
                stringBuffer.append("0x").append(bigInteger.substring(i2, i2 + 2)).append(" ");
            }
            String stringBuffer2 = stringBuffer.toString();
            return stringBuffer2.substring(0, stringBuffer2.length() - 1);
        }
        return bigInteger;
    }

    @Override // com.doubihuaji.Tool.util.UtilActivity
    public Object MainAlgorithm(String str) {
        return transRadix(getTextBytes());
    }

    private void set(int i) {
        String str;
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("进制：");
        stringBuffer.append(i);
        stringBuffer.append("进制");
        this.textview.setText(stringBuffer.toString());
        this.progress = i;
        setSPInt("Progress", i);
        if (i == 16) {
            str = "格式";
        } else {
            str = "";
        }
        setButton(str, "", "编码", "解码");
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        try {
            set(i);
            String str = new String(getTextBytes());
            if (getText2() == null || getText2().length() == 0 || str.length() == 0) {
                return;
            }
            setEditText2(transRadix(getTextBytes()));
        } catch (Exception e) {
            setEditText2("无法转换");
        }
    }
}
