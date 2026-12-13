package com.doubihuaji.Tool.util;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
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
public class HexActivity extends UtilActivity implements SeekBar.OnSeekBarChangeListener, TextWatcher {
    private SeekBar SeekBar;
    private SeekBar SeekBar2;
    private int progress;
    private int progress2;
    private TextView textview;
    private TextView textview2;

    @Override // com.doubihuaji.Tool.util.UtilActivity, android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
    }

    @Override // com.doubihuaji.Tool.util.UtilActivity, android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStartTrackingTouch(SeekBar seekBar) {
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStopTrackingTouch(SeekBar seekBar) {
    }

    public HexActivity() {
        setActivity(this);
    }

    @Override // com.doubihuaji.Tool.util.UtilActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setTitle("Radix");
        setRWModeClose(true);
        setEditHint("请输入要转换的文本");
        setAllAlgorithm(new String[]{"HexActivity"});
        ((EditText) findViewById(R.id.et_input)).addTextChangedListener(this);
        setToolImage(true, true, true, true, false);
        setCopy(true);
    }

    @Override // com.doubihuaji.Tool.util.UtilActivity
    public LinearLayout setDiyButtonLayout(int i) {
        LinearLayout diyButtonLayout = super.setDiyButtonLayout(0);
        EditText editText = (EditText) findViewById(R.id.et_input);
        editText.setMaxLines(11);
        editText.setMinLines(11);
        View inflate = LayoutInflater.from(this).inflate(R.layout.view_seekbar_panel, (ViewGroup) diyButtonLayout, false);
        diyButtonLayout.addView(inflate);
        ((LinearLayout) inflate.findViewById(R.id.container_seekbar_secondary)).setVisibility(0);
        this.textview = (TextView) inflate.findViewById(R.id.tv_seekbar_value);
        SeekBar seekBar = (SeekBar) inflate.findViewById(R.id.seekbar_primary);
        seekBar.setMin(2);
        seekBar.setMax(36);
        StringBuffer stringBuffer = new StringBuffer();
        int sPInt = getSPInt("Progress", 10);
        stringBuffer.append("转换前：");
        stringBuffer.append(sPInt);
        stringBuffer.append("进制");
        this.textview.setText(stringBuffer.toString());
        seekBar.setProgress(sPInt);
        setprogress(sPInt);
        this.SeekBar = seekBar;
        this.textview2 = (TextView) inflate.findViewById(R.id.tv_seekbar_value_secondary);
        SeekBar seekBar2 = (SeekBar) inflate.findViewById(R.id.seekbar_secondary);
        seekBar2.setMin(2);
        seekBar2.setMax(36);
        StringBuffer stringBuffer2 = new StringBuffer();
        int sPInt2 = getSPInt("Progress2", 16);
        stringBuffer2.append("转换后：");
        stringBuffer2.append(sPInt2);
        stringBuffer2.append("进制");
        this.textview2.setText(stringBuffer2.toString());
        seekBar2.setProgress(sPInt2);
        setprogress2(sPInt2);
        this.SeekBar2 = seekBar2;
        seekBar.setOnSeekBarChangeListener(this);
        seekBar2.setOnSeekBarChangeListener(this);
        return diyButtonLayout;
    }

    public String transRadix(String str, int i, int i2) {
        return new BigInteger(str, i).toString(i2);
    }

    private void set(int i) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("转换前：");
        stringBuffer.append(i);
        stringBuffer.append("进制");
        this.textview.setText(stringBuffer.toString());
        this.progress = i;
        setSPInt("Progress", i);
    }

    private void set2(int i) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("转换后：");
        stringBuffer.append(i);
        stringBuffer.append("进制");
        this.textview2.setText(stringBuffer.toString());
        this.progress2 = i;
        setSPInt("Progress2", i);
    }

    private int getprogress() {
        return this.progress;
    }

    private void setprogress(int i) {
        this.progress = i;
    }

    private int getprogress2() {
        return this.progress2;
    }

    private void setprogress2(int i) {
        this.progress2 = i;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        try {
            if (seekBar == this.SeekBar) {
                set(i);
                setprogress(i);
            } else {
                set2(i);
                setprogress2(i);
            }
            setEditText2(transRadix(((EditText) findViewById(R.id.et_input)).getText().toString(), getprogress(), getprogress2()));
        } catch (Exception e) {
            setEditText2("无法转换");
        }
    }

    @Override // com.doubihuaji.Tool.util.UtilActivity, android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        try {
            setEditText2(transRadix(charSequence.toString(), getprogress(), getprogress2()));
            super.onTextChanged(charSequence, i, i2, i3);
        } catch (Exception e) {
            setEditText2("无法转换");
        }
    }
}
