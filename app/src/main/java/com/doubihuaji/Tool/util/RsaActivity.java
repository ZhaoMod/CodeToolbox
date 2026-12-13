package com.doubihuaji.Tool.util;

import android.app.AlertDialog;
import android.os.Bundle;
import android.util.Base64;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.PopupMenu;
import android.widget.TextView;
import com.doubihuaji.Tool.PublicCode;
import com.doubihuaji.Tool.R;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.security.KeyFactory;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.crypto.Cipher;

/* loaded from: classes.dex */
public class RsaActivity extends UtilActivity implements PopupMenu.OnMenuItemClickListener, PopupMenu.OnDismissListener {
    private EditText editview;
    private ImageView image;
    private ImageView imageview;
    private int mode;
    private int onclick;
    private AlertDialog rsadia;
    private String[] rsakey;
    private TextView textview;
    private View view;

    public RsaActivity() {
        setActivity(this);
    }

    @Override // com.doubihuaji.Tool.util.UtilActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setTitle("RSA");
        setButton("算法", "编码", "加密", "解密");
        setKEYEditText("公钥");
        setIVEditText("私钥");
        int i = R.drawable.ic_rsa_mode_public;
        setLowerDIYToolImage(R.drawable.ic_rsa_mode_public, 8);
        setUpperDIYToolImage(8, R.drawable.ic_key_generate);
        setAllAlgorithm(new String[]{"RSA/ECB/PKCS1Padding", "RSA/ECB/NoPadding"});
        setToolImage(true, true, true, getCodeType().equals("Hex"), true);
        this.image = (ImageView) findViewById(R.id.iv_tool_1);
        if (getSPInt("Mode", 0) == 0) {
            this.mode = 0;
        } else {
            this.mode = 1;
            i = R.drawable.ic_rsa_mode_private;
        }
        this.image.setImageResource(i);
    }

    @Override // com.doubihuaji.Tool.util.UtilActivity
    public void onClick(View view) {
        int i;
        switch (view.getId()) {
            case R.id.container_upper_tool_2 /* 2131230772 */:
                if (checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                    DiyDialog(R.drawable.view_permission_panel);
                    return;
                } else {
                    RsaDialog();
                    return;
                }
            case R.id.btn_algorithm /* 2131230794 */:
                AlgorithmListDialog("", getAllAlgorithm(), getAlgorithmIndex());
                return;
            case R.id.btn_code /* 2131230795 */:
                CodeListDialog("", null, getCodeIndex());
                return;
            case R.id.btn_encode /* 2131230796 */:
            case R.id.btn_decode /* 2131230797 */:
                new Thread(this).start();
                break;
            case R.id.btn_tool_1 /* 2131230808 */:
                if (this.mode == 0) {
                    this.mode = 1;
                    Toast("私钥加密公钥解密");
                    i = R.drawable.ic_rsa_mode_private;
                } else {
                    this.mode = 0;
                    Toast("公钥加密私钥解密");
                    i = R.drawable.ic_rsa_mode_public;
                }
                setSPInt("Mode", this.mode);
                this.image.setImageResource(i);
                return;
            case R.id.layout_key_length /* 2131230855 */:
                RsaDialogShow(0);
                return;
            case R.id.layout_key_encoding /* 2131230858 */:
                RsaDialogShow(1);
                return;
            case R.id.tv_generate_key /* 2131230861 */:
                NewKey();
                return;
        }
        super.onClick(view);
    }

    private void RsaDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this, R.style.theme_dialog_alert);
        View inflate = LayoutInflater.from(this).inflate(R.drawable.dialog_rsa_key, (ViewGroup) null);
        this.editview = (EditText) inflate.findViewById(R.id.et_key_path);
        this.rsakey = new String[]{"1024", "No"};
        this.rsadia = builder.setView(inflate).show();
        this.view = inflate;
    }

    private void RsaDialogShow(int i) {
        int i2;
        int i3;
        int i4;
        if (i == 0) {
            i2 = R.id.tv_key_length;
            i3 = R.id.iv_key_length_arrow;
            i4 = R.menu.menu_rsa_key_length;
        } else {
            i2 = R.id.tv_key_encoding;
            i3 = R.id.iv_key_encoding_arrow;
            i4 = R.menu.menu_rsa_encoding;
        }
        this.onclick = i;
        this.textview = (TextView) this.view.findViewById(i2);
        ImageView imageView = (ImageView) this.view.findViewById(i3);
        this.imageview = imageView;
        imageView.setImageResource(R.drawable.ic_arrow_drop_up);
        PopupMenu popupMenu = new PopupMenu(this, this.imageview);
        popupMenu.setOnMenuItemClickListener(this);
        popupMenu.setOnDismissListener(this);
        getMenuInflater().inflate(i4, popupMenu.getMenu());
        popupMenu.show();
    }

    private void NewKey() {
        try {
            String obj = this.editview.getText().toString();
            if (obj.length() == 0) {
                PublicCode.Toast(this, "路径为空");
                return;
            }
            String absolutePath = new File(obj).getAbsolutePath();
            if (new File(absolutePath).exists() && new File(absolutePath).isDirectory()) {
                KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("RSA");
                Integer valueOf = Integer.valueOf(this.rsakey[0]);
                Integer num = valueOf;
                keyPairGenerator.initialize(valueOf.intValue());
                KeyPair generateKeyPair = keyPairGenerator.generateKeyPair();
                byte[] encoded = generateKeyPair.getPrivate().getEncoded();
                String str = this.rsakey[1];
                if (str.equals("Base")) {
                    encoded = Base64.encodeToString(encoded, 0).replace("\n", "").getBytes();
                } else if (str.equals("Hex")) {
                    encoded = Byte2Hex(encoded).getBytes();
                }
                write(new StringBuffer().append(absolutePath).append("/PrivateKey.key").toString(), encoded);
                byte[] encoded2 = generateKeyPair.getPublic().getEncoded();
                String str2 = this.rsakey[1];
                if (str2.equals("Base")) {
                    encoded2 = Base64.encodeToString(encoded2, 0).replace("\n", "").getBytes();
                } else if (str2.equals("Hex")) {
                    encoded2 = Byte2Hex(encoded2).getBytes();
                }
                write(new StringBuffer().append(absolutePath).append("/PublicKey.key").toString(), encoded2);
                PublicCode.Toast(this, new StringBuffer().append("生成成功：").append(absolutePath).toString());
                this.rsadia.dismiss();
                return;
            }
            PublicCode.Toast(this, "非法文件夹路径");
        } catch (Exception e) {
            PublicCode.Toast(this, "生成错误");
        }
    }

    private void write(String str, byte[] bArr) throws IOException {
        FileOutputStream fileOutputStream = new FileOutputStream(new File(str));
        fileOutputStream.write(bArr);
        fileOutputStream.close();
    }

    @Override // android.widget.PopupMenu.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        String charSequence = menuItem.getTitle().toString();
        this.textview.setText(charSequence);
        this.rsakey[this.onclick] = charSequence;
        return false;
    }

    @Override // android.widget.PopupMenu.OnDismissListener
    public void onDismiss(PopupMenu popupMenu) {
        this.imageview.setImageResource(R.drawable.ic_arrow_drop_down);
    }

    @Override // com.doubihuaji.Tool.util.UtilActivity
    public void onDialogResult2(int i, String str) {
        super.onDialogResult2(i, str);
        setToolImage(true, true, true, str.equals("Hex"), true);
    }

    @Override // com.doubihuaji.Tool.util.UtilActivity
    public Object MainAlgorithm(String str) throws Exception {
        return RSA();
    }

    private byte[] getKey() throws Exception {
        byte[] kEYBytes = getKEYBytes();
        String str = new String(kEYBytes);
        if (isHex(str)) {
            return UtilActivity.Hex2Byte(str);
        }
        if (isBase(str)) {
            return Base64.decode(kEYBytes, 0);
        }
        return kEYBytes;
    }

    private byte[] getIv() {
        byte[] iVBytes = getIVBytes();
        String str = new String(iVBytes);
        if (isHex(str)) {
            return UtilActivity.Hex2Byte(str);
        }
        if (isBase(str)) {
            return Base64.decode(iVBytes, 0);
        }
        return iVBytes;
    }

    private boolean isHex(String str) {
        Matcher matcher = Pattern.compile("^[a-f|0-9|A-F]+$").matcher(str);
        if (matcher.find()) {
            return str.equals(matcher.group());
        }
        return false;
    }

    private boolean isBase(String str) {
        Matcher matcher = Pattern.compile("^[A-Z|a-z|0-9|+|/|=]+$").matcher(str);
        if (matcher.find()) {
            return str.equals(matcher.group());
        }
        return false;
    }

    private Object RSA() throws Exception {
        PrivateKey generatePrivate;
        PublicKey publicKey = null;
        Cipher cipher = Cipher.getInstance(getAlgorithmType());
        KeyFactory keyFactory = KeyFactory.getInstance("RSA");
        if (this.mode == 0) {
            if (isDecode()) {
                generatePrivate = keyFactory.generatePrivate(new PKCS8EncodedKeySpec(getIv()));
            } else {
                PublicKey generatePublic = keyFactory.generatePublic(new X509EncodedKeySpec(getKey()));
                generatePrivate = null;
                publicKey = generatePublic;
            }
        } else if (isDecode()) {
            PublicKey generatePublic2 = keyFactory.generatePublic(new X509EncodedKeySpec(getKey()));
            generatePrivate = null;
            publicKey = generatePublic2;
        } else {
            generatePrivate = keyFactory.generatePrivate(new PKCS8EncodedKeySpec(getIv()));
        }
        if (isDecode()) {
            switch (this.mode) {
                case 0:
                    cipher.init(2, generatePrivate);
                    break;
                case HandlerMessage.ToastShow /* 1 */:
                    cipher.init(2, publicKey);
                    break;
            }
        } else {
            switch (this.mode) {
                case 0:
                    cipher.init(1, publicKey);
                    break;
                case HandlerMessage.ToastShow /* 1 */:
                    cipher.init(1, generatePrivate);
                    break;
            }
        }
        byte[] textBytes = getTextBytes();
        if (isDecode()) {
            String codeType = getCodeType();
            if (codeType.equals("Base")) {
                textBytes = Base64.decode(textBytes, 0);
            } else if (codeType.equals("Hex")) {
                textBytes = UtilActivity.Hex2Byte(new String(textBytes));
            }
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int length = textBytes.length;
        int blockSize = cipher.getBlockSize();
        for (int i = 0; i < length; i += blockSize) {
            byteArrayOutputStream.write(cipher.doFinal(textBytes, i, Math.min(blockSize, length - i)));
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        if (!isDecode()) {
            String codeType2 = getCodeType();
            if (codeType2.equals("Base")) {
                return Base64.encodeToString(byteArray, 0).replace("\n", "");
            }
            if (codeType2.equals("Hex")) {
                return Byte2Hex(byteArray);
            }
        }
        return byteArray;
    }
}
