package com.doubihuaji.Tool;

import android.animation.ObjectAnimator;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

/* loaded from: classes.dex */
public class WeiActivity extends Activity implements DialogInterface.OnClickListener {
    private static final String email = "1096964698@qq.com";
    private boolean Developer;
    private AlertDialog FeedbackDialog;
    private AlertDialog ProDialog;
    private SharedPreferences SP;
    private SharedPreferences.Editor SP2;
    private int num;
    private float random;
    private TextView text;
    private TextView text2;

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        SharedPreferences sharedPreferences = getSharedPreferences("Util", 0);
        this.SP = sharedPreferences;
        this.SP2 = sharedPreferences.edit();
        this.Developer = this.SP.getBoolean("Developer", false);
        PublicCode.Theme(this);
        setContentView(R.layout.activity_about);
        setTitle("关于");
        TextView textView = (TextView) findViewById(R.id.tv_version);
        this.text = textView;
        textView.setText(getVersion());
        this.text2 = (TextView) findViewById(R.id.tv_app_name);
        if (this.Developer) {
            this.text.setTextColor(-10496);
            this.text2.setText("🐱编码工具箱 Pro Max🐟");
            this.text2.setTextColor(-10496);
        }
    }

    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.layout_profile_card /* 2131230815 */:
                int i = this.num;
                if (i != 9 || this.Developer) {
                    ImageView imageView = (ImageView) findViewById(R.id.iv_avatar);
                    float random = (float) (Math.random() * 360);
                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(imageView, "rotation", this.random, random);
                    ofFloat.setDuration(250);
                    ofFloat.start();
                    this.random = random;
                    this.num++;
                    break;
                } else {
                    this.num = i + 1;
                    ProDialog();
                    break;
                }
            case R.id.row_home_page /* 2131230819 */:
                Jump("https://bbs.binmt.cc/home.php?mod=space&uid=48894&do=profile");
                break;
            case R.id.row_qq_group /* 2131230820 */:
                Jump("http://qm.qq.com/cgi-bin/qm/qr?_wv=1027&k=w5CDFejm2WSASekz0vwu1mVObZERr__w&authKey=JwFFhM4l32%2FgO5W9SWmYIUJ7Ye96wDu8jrlJR55axtqnAqxh9jbTt0BzFBSh06ns&noverify=0&group_code=787323730");
                break;
            case R.id.row_feedback /* 2131230821 */:
                dialog();
                break;
            case R.id.row_update_content /* 2131230822 */:
                new AlertDialog.Builder(this, R.style.theme_dialog_alert).setTitle("更新内容").setMessage("我不知道").show();
                break;
        }
    }

    private void dialog() {
        this.FeedbackDialog = new AlertDialog.Builder(this, R.style.theme_dialog_alert).setTitle("意见反馈").setMessage(new StringBuffer().append("Email：").append(email).toString()).setPositiveButton("复制", this).setNegativeButton("关闭", this).show();
    }

    private void ProDialog() {
        byte b = (byte) (-26);
        byte b2 = (byte) (-27);
        byte b3 = (byte) (-100);
        byte b4 = (byte) (-28);
        byte b5 = (byte) (-67);
        byte b6 = (byte) (-96);
        byte b7 = (byte) (-24);
        byte b8 = (byte) (-70);
        byte b9 = (byte) (-122);
        byte b10 = (byte) (-84);
        byte b11 = (byte) (-87);
        byte b12 = (byte) (-101);
        byte b13 = (byte) (-116);
        byte b14 = (byte) (-80);
        byte b15 = (byte) (-105);
        byte b16 = (byte) (-72);
        byte b17 = (byte) (-128);
        byte b18 = (byte) (-23);
        byte b19 = (byte) (-123);
        byte b20 = (byte) (-119);
        byte b21 = (byte) 32;
        this.ProDialog = new AlertDialog.Builder(this, R.style.theme_dialog_alert).setTitle("编码工具箱 Pro Max").setMessage(new String(new byte[]{b, (byte) (-127), (byte) (-83), b2, (byte) (-106), b3, b4, b5, b6, b7, (byte) (-89), (byte) (-90), b2, (byte) (-113), (byte) (-111), b4, b8, b9, b, b3, b10, b, b10, (byte) (-95), (byte) (-25), (byte) (-102), (byte) (-124), b2, b5, b11, b7, b12, (byte) (-117), (byte) (-17), (byte) (-68), b13, b4, b5, b6, b2, b14, b9, b7, (byte) (-114), (byte) (-73), b2, (byte) (-66), b15, b4, b16, b17, b2, (byte) (-91), b15, b4, b16, (byte) (-69), b18, (byte) (-94), (byte) (-104), b18, b19, (byte) (-115), b7, b20, (byte) (-78), b21, b7, (byte) (-65), b3, b2, (byte) (-77), b14, b7, (byte) (-109), (byte) (-99), (byte) 40, (byte) 80, (byte) 114, (byte) 111, b21, (byte) 77, (byte) 97, (byte) 120, (byte) 41, b21, b2, (byte) (-110), b13, b4, b16, b17, b4, b8, b12, b, b20, b11, b2, (byte) (-79), (byte) (-107), b2, b9, b19, b2, (byte) (-82), (byte) (-71)})).setCancelable(false).setPositiveButton("领取", this).setNeutralButton("我不要", this).show();
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        if (dialogInterface == this.FeedbackDialog && i == -1) {
            ((ClipboardManager) getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText(null, email));
            PublicCode.Toast(this, "已复制邮箱到剪贴板");
        }
        if (dialogInterface == this.ProDialog) {
            if (i == -1) {
                PublicCode.Toast(this, "Developer Mode");
                this.SP2.putBoolean("Developer", true).apply();
                this.text.setTextColor(-10496);
                this.text2.setText("🐱编码工具箱 Pro Max🐟");
                this.text2.setTextColor(-10496);
                this.Developer = true;
            }
            if (i == -3) {
                this.num = 0;
            }
        }
    }

    private void Jump(String str) {
        Uri parse = Uri.parse(str);
        Intent intent = new Intent();
        intent.setAction("android.intent.action.VIEW");
        intent.setData(parse);
        startActivity(intent);
    }

    @SuppressWarnings("deprecation")
    private String getVersion() {
        try {
            return new StringBuffer().append("Version:").append(getPackageManager().getPackageInfo(getPackageName(), 64).versionName).toString();
        } catch (Exception e) {
            return "Version:�";
        }
    }
}
