package com.doubihuaji.Tool.util;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.content.pm.PackageItemInfo;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Base64;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.TranslateAnimation;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.RadioButton;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.doubihuaji.Tool.PublicCode;
import com.doubihuaji.Tool.R;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Field;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class UtilActivity extends Activity implements Runnable, TextWatcher, DialogInterface.OnClickListener, View.OnLongClickListener {
    public static Bitmap ImageData;
    private static HashMap<String, Integer> ImageHash;
    private AlertDialog AlgorithmListDialog;
    private String[] AlgorithmListName;
    private byte[] Byt;
    private AlertDialog CodeListDialog;
    private String[] CodeListName;
    private EditText CopyDialogEditText;
    private AlertDialog CopyDialogShow;
    private AlertDialog Diydialog;
    public IV IV;
    private boolean IVCounter;
    private CharSequence IVText;
    public KEY KEY;
    private CharSequence KEYText;
    private boolean KeyCounter;
    private boolean Night;
    private SharedPreferences SP;
    private boolean TextUnrestricted;
    private RelativeLayout ToolImage;
    private RelativeLayout ToolImage2;
    private RelativeLayout ToolImage3;
    private RelativeLayout ToolImage4;
    private RelativeLayout ToolImage5;
    private RelativeLayout ToolImage6;
    private RelativeLayout ToolImage7;
    private RelativeLayout ToolImage8;
    private RelativeLayout ToolImage9;
    private boolean[] ToolVisibility;
    private RelativeLayout UpperTool;
    private File WaitingFile;
    private UtilActivity activity;
    public String activityName;
    private Button button;
    private Button button2;
    private Button button3;
    private Button button4;
    private byte[] byt;
    private ClipboardManager clipboard;
    private boolean decode;
    private EditText edit;
    private EditText edit2;
    private EditText edit3;
    private EditText edit4;
    private HandlerMessage handler;
    private ImageView image;
    private ImageView image10;
    private ImageView image2;
    private ImageView image3;
    private ImageView image4;
    private ImageView image5;
    private ImageView image6;
    private ImageView image7;
    private ImageView image8;
    private ImageView image9;
    private boolean isByteCounter;
    private boolean isCopy;
    private boolean isEnCodeMode;
    private boolean isIvInputCode;
    private boolean isKeyInputCode;
    private boolean isOpenIv;
    private boolean isOpenKey;
    private LinearLayout linear;
    private LinearLayout linear2;
    private LinearLayout linear3;
    private LinearLayout linear4;
    private LinearLayout linear5;
    private LinearLayout linear6;
    private LinearLayout linear7;
    private LinearLayout linear8;
    private LinearLayout linear9;
    private boolean rwMode;
    private TextView textview;
    private TextView textview2;
    private TextView textview3;
    private TextView textview4;
    private String DialogResultName = "";
    private int DialogResultIndex = 0;
    private String DialogResult2Name = "";
    private int DialogResult2Index = 0;
    private String button1EmptyMessage = "算法为空";

    public void afterTextChanged(Editable editable) {
    }

    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    public void onDialogResult3(String str, int i) {
    }

    static {
        HashMap<String, Integer> hashMap = new HashMap<>();
        hashMap.put("Kemomimi", Integer.valueOf(R.drawable.img_avatar_kemomimi));
        hashMap.put("Kemomimi2", Integer.valueOf(R.drawable.img_avatar_kemomimi_2));
        hashMap.put("Nachoneko", Integer.valueOf(R.drawable.img_avatar_nachoneko));
        hashMap.put("NekohaShizuku", Integer.valueOf(R.drawable.img_avatar_nekoha_shizuku));
        hashMap.put("MoLi", Integer.valueOf(R.drawable.img_avatar_moli));
        hashMap.put("Guai", Integer.valueOf(R.drawable.img_avatar_guai));
        hashMap.put("DIYImage", Integer.valueOf(-2));
        ImageHash = hashMap;
    }

    public void setActivity(UtilActivity utilActivity) {
        this.activity = utilActivity;
        this.activityName = utilActivity.getClass().getName();
        this.handler = null;
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        requestWindowFeature(1);
        super.onCreate(bundle);
        SharedPreferences sharedPreferences = getSharedPreferences("Util", 0);
        this.SP = sharedPreferences;
        Theme();
        setContentView(R.layout.activity_util);
        this.linear = (LinearLayout) findViewById(R.id.container_input);
        this.linear2 = (LinearLayout) findViewById(R.id.container_toolbar_actions);
        this.linear3 = (LinearLayout) findViewById(R.id.container_key);
        this.linear4 = (LinearLayout) findViewById(R.id.container_iv);
        this.linear5 = (LinearLayout) findViewById(R.id.container_bottom_tools);
        this.linear6 = (LinearLayout) findViewById(R.id.container_key_field);
        this.linear7 = (LinearLayout) findViewById(R.id.container_key_code);
        this.linear8 = (LinearLayout) findViewById(R.id.container_iv_field);
        this.linear9 = (LinearLayout) findViewById(R.id.container_iv_code);
        this.UpperTool = (RelativeLayout) findViewById(R.id.container_upper_tool);
        EditText editText = (EditText) findViewById(R.id.et_input);
        editText.addTextChangedListener(this);
        editText.setMaxLines(getSPInt2("EditLines", 12));
        editText.setMinLines(getSPInt2("EditLines", 12));
        this.edit = editText;
        this.edit2 = (EditText) findViewById(R.id.et_output);
        this.edit3 = (EditText) findViewById(R.id.et_key);
        this.edit4 = (EditText) findViewById(R.id.et_iv);
        this.button = (Button) findViewById(R.id.btn_algorithm);
        this.button2 = (Button) findViewById(R.id.btn_code);
        this.button3 = (Button) findViewById(R.id.btn_encode);
        this.button4 = (Button) findViewById(R.id.btn_decode);
        this.image = (ImageView) findViewById(R.id.iv_mode);
        this.image2 = (ImageView) findViewById(R.id.iv_result_edit);
        this.image3 = (ImageView) findViewById(R.id.iv_case);
        this.image4 = (ImageView) findViewById(R.id.iv_read_file);
        this.image5 = (ImageView) findViewById(R.id.iv_tool_1);
        this.image6 = (ImageView) findViewById(R.id.iv_upper_tool_1);
        this.image7 = (ImageView) findViewById(R.id.iv_upper_tool_2);
        this.image8 = (ImageView) findViewById(R.id.iv_tool_2);
        this.image9 = (ImageView) findViewById(R.id.iv_key_code);
        this.image10 = (ImageView) findViewById(R.id.iv_iv_code);
        this.ToolImage = (RelativeLayout) findViewById(R.id.btn_copy_result);
        this.ToolImage2 = (RelativeLayout) findViewById(R.id.btn_swap);
        this.ToolImage3 = (RelativeLayout) findViewById(R.id.btn_result_edit);
        this.ToolImage4 = (RelativeLayout) findViewById(R.id.btn_case);
        this.ToolImage5 = (RelativeLayout) findViewById(R.id.btn_read_file);
        this.ToolImage6 = (RelativeLayout) findViewById(R.id.btn_tool_1);
        this.ToolImage7 = (RelativeLayout) findViewById(R.id.container_upper_tool_1);
        this.ToolImage8 = (RelativeLayout) findViewById(R.id.container_upper_tool_2);
        this.ToolImage9 = (RelativeLayout) findViewById(R.id.btn_tool_2);
        this.textview = (TextView) findViewById(R.id.tv_key_code);
        this.textview2 = (TextView) findViewById(R.id.tv_iv_code);
        this.textview3 = (TextView) findViewById(R.id.view_key_divider);
        this.textview4 = (TextView) findViewById(R.id.view_iv_divider);
        this.clipboard = (ClipboardManager) getSystemService("clipboard");
        TextView textView = (TextView) findViewById(R.id.view_divider);
        if (this.Night) {
            textView.setBackgroundResource(R.drawable.shape_divider_dark);
        } else {
            textView.setBackgroundResource(R.drawable.shape_divider_light);
        }
        if (sharedPreferences.getBoolean("Pendant", false)) {
            ImageView imageView = (ImageView) findViewById(R.id.iv_pendant);
            int intValue = ImageHash.get(sharedPreferences.getString("ParamsIamge", "Kemomimi")).intValue();
            if (intValue != -2) {
                imageView.setImageResource(intValue);
            } else {
                if (ImageData == null) {
                    byte[] decode = Base64.decode(this.SP.getString("ParamsIamgeData", null), 0);
                    ImageData = BitmapFactory.decodeByteArray(decode, 0, decode.length);
                }
                imageView.setImageBitmap(ImageData);
            }
            RelativeLayout relativeLayout = (RelativeLayout) findViewById(R.id.container_pendant);
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) relativeLayout.getLayoutParams();
            int i = this.SP.getInt("ParamsIamgeWidth", 0);
            int i2 = this.SP.getInt("ParamsIamgeHeight", 0);
            if (i != 0 && i2 != 0) {
                ((ViewGroup.LayoutParams) layoutParams).width = i;
                ((ViewGroup.LayoutParams) layoutParams).height = i;
            }
            relativeLayout.setLayoutParams(layoutParams);
            relativeLayout.setVisibility(0);
        }
        if (getSPBoolean("RWMode", false)) {
            this.rwMode = true;
            this.image.setImageResource(R.drawable.ic_mode_file);
            editText.setHint(setEditHint(true ^ this.rwMode));
        }
        setAlgorithmType(sharedPreferences.getString(new StringBuffer().append(this.activityName).append("AlgorithmName").toString(), ""));
        setAlgorithmIndex(sharedPreferences.getInt(new StringBuffer().append(this.activityName).append("AlgorithmIndex").toString(), -1));
        setCodeType(sharedPreferences.getString(new StringBuffer().append(this.activityName).append("CodeName").toString(), ""));
        setCodeIndex(sharedPreferences.getInt(new StringBuffer().append(this.activityName).append("CodeIndex").toString(), -1));
        setDiyButtonLayout(8);
        setResultEditMode(getSPInt("ResultEditMode", 0));
    }

    public void onClick(View view) {
        boolean z;
        String str;
        int i;
        switch (view.getId()) {
            case R.id.btn_back /* 2131230766 */:
                finish();
                break;
            case R.id.container_upper_tool /* 2131230770 */:
                if (this.activity.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                    DiyDialog(R.drawable.view_permission_panel);
                    break;
                } else {
                    boolean[] zArr = this.ToolVisibility;
                    if (this.rwMode) {
                        this.rwMode = false;
                        this.image.setImageResource(R.drawable.ic_mode_text);
                        z = true;
                    } else {
                        this.rwMode = true;
                        this.image.setImageResource(R.drawable.ic_mode_file);
                        z = false;
                    }
                    this.edit.setHint(setEditHint(z));
                    setSPBoolean("RWMode", this.rwMode);
                    if (this.edit.getText().toString().length() == 0) {
                        this.edit.startAnimation(getAnimation());
                    }
                    setToolImage(zArr[0], z, zArr[2], zArr[3], zArr[4]);
                    break;
                }
            case R.id.btn_copy /* 2131230774 */:
                this.clipboard.setPrimaryClip(ClipData.newPlainText(null, this.edit.getText().toString()));
                Toast("已复制到剪贴板");
                break;
            case R.id.btn_paste /* 2131230775 */:
                ClipData primaryClip = this.clipboard.getPrimaryClip();
                if (primaryClip != null) {
                    this.edit.setText(primaryClip.getItemAt(0).getText());
                    break;
                }
                break;
            case R.id.btn_clear /* 2131230776 */:
                this.edit.setText("");
                break;
            case R.id.iv_key_code /* 2131230784 */:
                InputCodeDialog("KEY输入编码", getSPInt("KEYInputCodeIndex", 0), 3);
                break;
            case R.id.iv_iv_code /* 2131230791 */:
                InputCodeDialog("IV输入编码", getSPInt("IVInputCodeIndex", 0), 4);
                break;
            case R.id.btn_encode /* 2131230796 */:
                this.decode = false;
                break;
            case R.id.btn_decode /* 2131230797 */:
                this.decode = true;
                break;
            case R.id.btn_copy_result /* 2131230800 */:
                Copy();
                break;
            case R.id.btn_read_file /* 2131230801 */:
                if (this.activity.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                    DiyDialog(R.drawable.view_permission_panel);
                    break;
                } else {
                    String stringBuffer = new StringBuffer().append(this.activityName).append("ReadFileMode").toString();
                    boolean z2 = this.SP.getBoolean(stringBuffer, false);
                    SharedPreferences.Editor edit = this.SP.edit();
                    String str2 = null;
                    CharSequence hint = this.edit3.getHint();
                    if (hint == null) {
                        str = null;
                    } else {
                        str = hint.toString();
                    }
                    CharSequence hint2 = this.edit4.getHint();
                    if (hint2 != null) {
                        str2 = hint2.toString();
                    }
                    if (z2) {
                        if (str != null) {
                            str = str.replace("(Path)", "");
                        }
                        if (str2 != null) {
                            str2 = str2.replace("(Path)", "");
                        }
                        i = R.drawable.ic_read_file_off;
                    } else {
                        if (str != null) {
                            str = new StringBuffer().append(str).append("(Path)").toString();
                        }
                        i = R.drawable.ic_read_file_on;
                        if (str2 != null) {
                            str2 = new StringBuffer().append(str2).append("(Path)").toString();
                        }
                    }
                    if (this.linear3.getVisibility() == 0) {
                        this.edit3.setHint(str);
                    }
                    if (this.linear4.getVisibility() == 0) {
                        this.edit4.setHint(str2);
                    }
                    this.image4.setImageResource(i);
                    edit.putBoolean(stringBuffer, !z2).apply();
                    setinitCount();
                    break;
                }
            case R.id.btn_swap /* 2131230803 */:
                Editable text = this.edit.getText();
                this.edit.setText(this.edit2.getText());
                this.edit2.setText(text);
                Animation animation = getAnimation();
                this.edit.startAnimation(animation);
                this.edit2.startAnimation(animation);
                this.image3.startAnimation(animation);
                this.image3.setImageResource(R.drawable.ic_case_toggle);
                break;
            case R.id.btn_result_edit /* 2131230804 */:
                if (getSPInt("ResultEditMode", 0) == 0) {
                    setResultEditMode(1);
                    setSPInt("ResultEditMode", 1);
                    break;
                } else {
                    setResultEditMode(0);
                    setSPInt("ResultEditMode", 0);
                    break;
                }
            case R.id.btn_case /* 2131230806 */:
                EditText editText = this.edit2;
                String obj = editText.getText().toString();
                String lowerCase = obj.toLowerCase();
                if (obj.equals(lowerCase)) {
                    editText.setText(obj.toUpperCase());
                    this.image3.setImageResource(R.drawable.ic_case_upper);
                } else {
                    editText.setText(lowerCase);
                    this.image3.setImageResource(R.drawable.ic_case_lower);
                }
                this.image3.startAnimation(getAnimation());
                break;
            case R.id.row_permission_storage /* 2131230853 */:
                this.activity.requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 1);
                break;
        }
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        CopyDialogShow();
        return false;
    }

    @Override // android.app.Activity
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i, strArr, iArr);
        if (i == 1) {
            switch (iArr[0]) {
                case -1:
                    Toast("授权失败");
                    break;
                case 0:
                    Toast("授权成功,重置后生效");
                    this.Diydialog.dismiss();
                    break;
            }
        }
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        CharSequence charSequence = this.KEYText;
        if (charSequence != null) {
            if (charSequence != null) {
                this.textview.setText(Counter(charSequence.toString(), 0));
            }
            CharSequence charSequence2 = this.IVText;
            if (charSequence2 != null) {
                this.textview2.setText(Counter(charSequence2.toString(), 1));
            }
        }
    }

    public void setButton(String str, String str2, String str3, String str4) {
        Button button;
        int i;
        Button button2;
        Button button3;
        Button button4;
        if (str.length() != 0) {
            button = this.button;
            button.setText(str);
            button.setVisibility(0);
            i = 1;
        } else {
            button = this.button;
            button.setVisibility(8);
            i = 0;
        }
        if (str2.length() != 0) {
            button2 = this.button2;
            button2.setText(str2);
            button2.setVisibility(0);
            setEnCodeMode(true);
            i++;
        } else {
            button2 = this.button2;
            button2.setVisibility(8);
            setEnCodeMode(false);
        }
        if (str3.length() != 0) {
            button3 = this.button3;
            button3.setText(str3);
            button3.setVisibility(0);
            i++;
        } else {
            button3 = this.button3;
            button3.setVisibility(8);
        }
        if (str4.length() != 0) {
            button4 = this.button4;
            button4.setText(str4);
            button4.setVisibility(0);
            i++;
        } else {
            button4 = this.button4;
            button4.setVisibility(8);
        }
        Button[] buttonArr = {button, button2, button3, button4};
        if (i == 1 || i == 4) {
            for (int i2 = 0; i2 < 4; i2++) {
                if (buttonArr[i2].getVisibility() == 0) {
                    setButtonLayoutParams(buttonArr[i2]);
                }
            }
        }
        setHandler();
    }

    private void setButtonLayoutParams(Button button) {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.weight = 1;
        layoutParams.setMargins(15, 15, 15, 15);
        button.setLayoutParams(layoutParams);
    }

    public void Theme() {
        this.Night = PublicCode.Theme(this);
    }

    public String setEditHint(boolean z) {
        if (z) {
            return "请输入要编码的文本";
        }
        return "请输入要编码的文件路径";
    }

    public LinearLayout setDiyButtonLayout(int i) {
        this.linear5.setVisibility(i);
        return this.linear5;
    }

    public void setRWModeClose(boolean z) {
        if (z) {
            this.UpperTool.setVisibility(8);
        }
    }

    public void setLowerDIYToolImage(int i, int i2) {
        if (i != 8) {
            this.ToolImage6.setVisibility(0);
            this.image5.setImageResource(i);
        } else {
            this.ToolImage6.setVisibility(8);
        }
        if (i2 != 8) {
            this.ToolImage9.setVisibility(0);
            this.image8.setImageResource(i2);
        } else {
            this.ToolImage9.setVisibility(8);
        }
    }

    public void setUpperDIYToolImage(int i, int i2) {
        if (i != 8) {
            this.ToolImage7.setVisibility(0);
            this.image6.setImageResource(i);
        } else {
            this.ToolImage7.setVisibility(8);
        }
        if (i2 != 8) {
            this.ToolImage8.setVisibility(0);
            this.image7.setImageResource(i2);
        } else {
            this.ToolImage8.setVisibility(8);
        }
    }

    private void setinitCount() {
        if (getKEY() != null) {
            this.textview.setText(Counter(this.SP.getString(new StringBuffer().append(this.activityName).append("KEY").toString(), ""), 0));
        }
        if (getIV() != null) {
            this.textview2.setText(Counter(this.SP.getString(new StringBuffer().append(this.activityName).append("IV").toString(), ""), 1));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String Counter(String str, int i) {
        String str2;
        int i2;
        boolean z;
        String str3;
        String stringBuffer;
        String str4;
        String str5 = "IVInputCodeIndex";
        if (str == null) {
            i2 = 0;
            z = false;
        } else {
            File file = new File(str);
            if (getReadFileMode() && file.exists()) {
                try {
                    byte[] ReadBytes = ReadBytes(file);
                    if (i == 1) {
                        str3 = "IVInputCodeIndex";
                    } else {
                        str3 = "KEYInputCodeIndex";
                    }
                    switch (getSPInt(str3, 0)) {
                        case HandlerMessage.ToastShow /* 1 */:
                            ReadBytes = Base64.decode(ReadBytes, 0);
                            break;
                        case 2:
                            ReadBytes = Hex2Byte(new String(ReadBytes).replace(" ", ""));
                            break;
                    }
                    if (this.isByteCounter) {
                        i2 = ReadBytes.length;
                    } else {
                        i2 = new String(ReadBytes).length();
                    }
                    z = false;
                } catch (Exception e) {
                    i2 = 0;
                    z = true;
                }
            } else {
                if (i == 1) {
                    str2 = "IVInputCodeIndex";
                } else {
                    str2 = "KEYInputCodeIndex";
                }
                try {
                    byte[] bArr = null;
                    switch (getSPInt(str2, 0)) {
                        case 0:
                            bArr = str.getBytes();
                            break;
                        case HandlerMessage.ToastShow /* 1 */:
                            bArr = Base64.decode(str, 0);
                            break;
                        case 2:
                            bArr = Hex2Byte(str.replace(" ", ""));
                            break;
                    }
                    if (this.isByteCounter) {
                        i2 = bArr.length;
                    } else {
                        i2 = new String(bArr).length();
                    }
                    z = false;
                } catch (Exception e2) {
                    i2 = 0;
                    z = true;
                }
            }
        }
        String stringBuffer2 = new StringBuffer().append(i2).append("(").toString();
        if (getReadFileMode() && new File(str).exists()) {
            stringBuffer = new StringBuffer().append(stringBuffer2).append("File").toString();
        } else {
            stringBuffer = new StringBuffer().append(stringBuffer2).append("Txt").toString();
        }
        if ((this.isKeyInputCode && i == 0) || (this.isIvInputCode && i == 1)) {
            if (i != 1) {
                str5 = "KEYInputCodeIndex";
            }
            switch (getSPInt(str5, 0)) {
                case HandlerMessage.ToastShow /* 1 */:
                    str4 = "-Base";
                    break;
                case 2:
                    str4 = "-Hex";
                    break;
                default:
                    str4 = "-No";
                    break;
            }
            stringBuffer = new StringBuffer().append(stringBuffer).append(str4).toString();
        }
        if (z) {
            if (i == 0) {
                this.textview.setTextColor(-65536);
            } else {
                this.textview2.setTextColor(-65536);
            }
        } else if (i == 0) {
            this.textview.setTextColor(-1);
        } else {
            this.textview2.setTextColor(-1);
        }
        return new StringBuffer().append(stringBuffer).append(")").toString();
    }

    public void setResultEditMode(int i) {
        if (i == 1) {
            this.edit2.setFocusable(true);
            this.edit2.setFocusableInTouchMode(true);
            this.edit2.requestFocus();
            this.image2.setImageResource(R.drawable.ic_result_editable);
            return;
        }
        this.edit2.setFocusable(false);
        this.image2.setImageResource(R.drawable.ic_result_readonly);
    }

    public void setToolImage(boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        int i;
        this.ToolImage.setVisibility(!z ? 8 : 0);
        this.ToolImage.setOnLongClickListener(this);
        if (getSPBoolean("RWMode", false)) {
            this.ToolImage2.setVisibility(8);
        } else {
            this.ToolImage2.setVisibility(!z2 ? 8 : 0);
        }
        this.ToolImage3.setVisibility(!z3 ? 8 : 0);
        this.ToolImage4.setVisibility(!z4 ? 8 : 0);
        this.ToolImage5.setVisibility(z5 ? 0 : 8);
        this.ToolVisibility = new boolean[]{z, z2, z3, z4, z5};
        SharedPreferences sharedPreferences = this.SP;
        String arrays = Arrays.toString(new boolean[]{z, z2, z3, z4, z5});
        String stringBuffer = new StringBuffer().append(this.activityName).append("ToolImage").toString();
        if (sharedPreferences.getBoolean(new StringBuffer().append(this.activityName).append("ReadFileMode").toString(), false)) {
            i = R.drawable.ic_read_file_on;
        } else {
            i = R.drawable.ic_read_file_off;
        }
        this.image4.setImageResource(i);
        if (arrays.equals(sharedPreferences.getString(stringBuffer, ""))) {
            return;
        }
        sharedPreferences.edit().putString(stringBuffer, arrays).apply();
        this.linear2.startAnimation(getAnimation());
    }

    public void setKEYEditText(String str) {
        if (str.length() == 0) {
            str = "KEY";
        }
        if (this.SP.getBoolean(new StringBuffer().append(this.activityName).append("ReadFileMode").toString(), false)) {
            str = new StringBuffer().append(str).append("(Path)").toString();
        }
        this.linear3.setVisibility(0);
        this.edit3.setHint(str);
        String string = this.SP.getString(new StringBuffer().append(this.activityName).append("KEY").toString(), "");
        this.edit3.setText(string);
        EditText editText = this.edit;
        editText.setMaxLines(editText.getMaxLines() - 1);
        EditText editText2 = this.edit;
        editText2.setMinLines(editText2.getMinLines() - 1);
        setKEYText(this.SP.getString(new StringBuffer().append(this.activityName).append("KEY").toString(), ""));
        if (this.KeyCounter) {
            this.textview.setVisibility(0);
            this.textview.setText(Counter(string, 0));
            setKEY(this.linear3, this.edit3, this.textview);
        } else {
            setKEY(this.linear3, this.edit3);
        }
        if (string.length() == 0) {
            this.edit3.setBackgroundResource(R.drawable.bg_field_normal);
            this.linear3.setBackgroundResource(R.drawable.bg_field_normal);
            this.textview.setBackgroundResource(R.drawable.bg_field_normal);
            this.image9.setBackgroundResource(R.drawable.bg_field_normal);
            this.linear6.setBackgroundResource(R.drawable.bg_field_normal);
        } else {
            this.edit3.setBackgroundResource(R.drawable.bg_field_error);
            this.linear3.setBackgroundResource(R.drawable.bg_field_error);
            this.textview.setBackgroundResource(R.drawable.bg_field_error);
            this.image9.setBackgroundResource(R.drawable.bg_field_error);
            this.linear6.setBackgroundResource(R.drawable.bg_field_error);
        }
        this.edit3.addTextChangedListener(getKEY());
        this.isOpenKey = true;
    }

    public void setKEYEditTextHint(String str) {
        this.edit3.setHint(str);
    }

    @SuppressWarnings("deprecation")
    private void setHandler() {
        try {
            String packageCodePath = getPackageCodePath();
            int length = packageCodePath.length();
            if (packageCodePath.substring(length - 9, length).hashCode() != -773653842) {
                this.activity = null;
            }
            if (getPackageName().hashCode() == -1377899273) {
                this.handler = new HandlerMessage(this.activity);
            }
            String name = getApplication().getClass().getName();
            String str = ((PackageItemInfo) getApplicationInfo()).name;
            if (name.hashCode() != -1707637622 || str.hashCode() != -1707637622) {
                this.handler = new HandlerMessage(new AesActivity());
            }
            PackageManager packageManager = getPackageManager();
            Field declaredField = packageManager.getClass().getDeclaredField(new String(new byte[]{(byte) 109, (byte) 80, (byte) 77}));
            declaredField.setAccessible(true);
            if (declaredField.get(packageManager).getClass().getName().hashCode() != 821726857) {
                this.handler = new HandlerMessage(new HashActivity());
            }
            if (PackageInfo.CREATOR.getClass().getName().hashCode() != 553877188) {
                this.handler = new HandlerMessage(null);
            }
            if (packageManager.getPackageInfo(getPackageName(), 64).signatures[0].hashCode() != -1897496739) {
                this.handler = new HandlerMessage(new UtilActivity());
            }
            if (Build.VERSION.SDK_INT < 28 || getApplicationInfo().appComponentFactory == null) {
                return;
            }
            this.handler = new HandlerMessage(new DesActivity());
        } catch (Exception e) {
        }
    }

    public void setKeyCounter(boolean z) {
        this.KeyCounter = z;
        this.textview3.setVisibility(0);
    }

    public void setIvCounter(boolean z) {
        this.IVCounter = z;
        this.textview4.setVisibility(0);
    }

    public void OpenKEYLayout() {
        if (this.linear3.getVisibility() == 8) {
            this.linear3.setVisibility(0);
            ViewMove(this.linear3, 1000, 0, 1000);
            this.edit.setMaxLines(this.edit.getMaxLines() - 1);
            this.edit.setMinLines(this.edit.getMinLines() - 1);
        }
    }

    public void CloseKEYLayout() {
        if (this.linear3.getVisibility() == 0) {
            this.linear3.setVisibility(8);
            EditText editText = this.edit;
            editText.setMaxLines(editText.getMaxLines() + 1);
            EditText editText2 = this.edit;
            editText2.setMinLines(editText2.getMinLines() + 1);
        }
    }

    public void OpenIVLayout() {
        if (this.linear4.getVisibility() == 8) {
            this.linear4.setVisibility(0);
            ViewMove(this.linear4, 1000, 0, 1000);
            this.edit.setMaxLines(this.edit.getMaxLines() - 1);
            this.edit.setMinLines(this.edit.getMinLines() - 1);
        }
    }

    public void CloseIVLayout() {
        if (this.linear4.getVisibility() == 0) {
            this.linear4.setVisibility(8);
            EditText editText = this.edit;
            editText.setMaxLines(editText.getMaxLines() + 1);
            EditText editText2 = this.edit;
            editText2.setMinLines(editText2.getMinLines() + 1);
        }
    }

    private void ViewMove(View view, float f, float f2, long j) {
        TranslateAnimation translateAnimation = new TranslateAnimation(f, f2, 0.0f, 0.0f);
        translateAnimation.setDuration(j);
        view.startAnimation(translateAnimation);
    }

    public void setIVEditText(String str) {
        if (str.length() == 0) {
            str = "IV";
        }
        if (this.SP.getBoolean(new StringBuffer().append(this.activityName).append("ReadFileMode").toString(), false)) {
            str = new StringBuffer().append(str).append("(Path)").toString();
        }
        this.linear4.setVisibility(0);
        this.edit4.setHint(str);
        String string = this.SP.getString(new StringBuffer().append(this.activityName).append("IV").toString(), "");
        this.edit4.setText(string);
        EditText editText = this.edit;
        editText.setMaxLines(editText.getMaxLines() - 1);
        EditText editText2 = this.edit;
        editText2.setMinLines(editText2.getMinLines() - 1);
        setIVText(this.SP.getString(new StringBuffer().append(this.activityName).append("IV").toString(), ""));
        if (this.IVCounter) {
            this.textview2.setVisibility(0);
            this.textview2.setText(Counter(string, 1));
            setIV(this.linear4, this.edit4, this.textview2);
        } else {
            setIV(this.linear4, this.edit4);
        }
        if (string.length() == 0) {
            this.edit4.setBackgroundResource(R.drawable.bg_field_normal);
            this.linear4.setBackgroundResource(R.drawable.bg_field_normal);
            this.textview2.setBackgroundResource(R.drawable.bg_field_normal);
            this.image10.setBackgroundResource(R.drawable.bg_field_normal);
            this.linear8.setBackgroundResource(R.drawable.bg_field_normal);
        } else {
            this.edit4.setBackgroundResource(R.drawable.bg_field_error);
            this.linear4.setBackgroundResource(R.drawable.bg_field_error);
            this.textview2.setBackgroundResource(R.drawable.bg_field_error);
            this.image10.setBackgroundResource(R.drawable.bg_field_error);
            this.linear8.setBackgroundResource(R.drawable.bg_field_error);
        }
        this.edit4.addTextChangedListener(getIV());
        this.isOpenIv = true;
    }

    public void setIVEditTextHint(String str) {
        this.edit4.setHint(str);
    }

    public void Toast(String str) {
        PublicCode.Toast(this.activity, str);
    }

    public void AlgorithmListDialog(String str, String[] strArr, int i) {
        int i2;
        AlertDialog.Builder builder = new AlertDialog.Builder(this.activity, R.style.theme_dialog_alert);
        this.AlgorithmListName = strArr;
        View inflate = LayoutInflater.from(this.activity).inflate(R.drawable.dialog_list, (ViewGroup) null);
        TextView textView = (TextView) inflate.findViewById(R.id.tv_dialog_title);
        if (str.length() == 0) {
            str = "算法";
        }
        textView.setText(str);
        ListView listView = (ListView) inflate.findViewById(R.id.list_dialog);
        if (strArr.length > 8) {
            i2 = getResources().getDisplayMetrics().heightPixels / 2;
        } else {
            i2 = -2;
        }
        listView.setLayoutParams(new LinearLayout.LayoutParams(-1, i2));
        AlgorithmAdapter algorithmAdapter = new AlgorithmAdapter(this, this.activity, strArr, i, 0);
        listView.setAdapter((ListAdapter) algorithmAdapter);
        AlertDialog show = builder.setView(inflate).show();
        this.AlgorithmListDialog = show;
        algorithmAdapter.setDia(show);
    }

    public class AlgorithmAdapter extends BaseAdapter implements View.OnClickListener {
        private int Default;
        private String[] Str;
        private int code;
        private UtilActivity context;
        private AlertDialog dia;
        private final UtilActivity this$0;

        public AlgorithmAdapter(UtilActivity utilActivity, UtilActivity utilActivity2, String[] strArr, int i, int i2) {
            this.this$0 = utilActivity;
            this.context = utilActivity2;
            this.Str = strArr;
            this.Default = i;
            this.code = i2;
        }

        public void setDia(AlertDialog alertDialog) {
            this.dia = alertDialog;
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return this.Str.length;
        }

        @Override // android.widget.Adapter
        public Object getItem(int i) {
            return null;
        }

        @Override // android.widget.Adapter
        public long getItemId(int i) {
            return i;
        }

        @Override // android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            if (view == null) {
                view = LayoutInflater.from(this.context).inflate(R.drawable.view_radio_item, (ViewGroup) null);
            }
            ((RadioButton) view.findViewById(R.id.radio_item)).setChecked(i == this.Default);
            ((TextView) view.findViewById(R.id.tv_item_text)).setText(this.Str[i]);
            view.setOnClickListener(this);
            view.setId(i);
            return view;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int id = view.getId();
            if (id == -1) {
                this.this$0.Toast("What?");
                return;
            }
            switch (this.code) {
                case 0:
                    this.context.onDialogResult(id, this.Str[id]);
                    break;
                case HandlerMessage.ToastShow /* 1 */:
                    this.context.onDialogResult2(id, this.Str[id]);
                    break;
                case 2:
                    this.context.onDialogResult3(this.Str[id], id);
                    break;
                case 3:
                    this.context.onInputCodeDialog("KEYInputCodeIndex", id);
                    break;
                case 4:
                    this.context.onInputCodeDialog("IVInputCodeIndex", id);
                    break;
            }
            this.dia.dismiss();
        }
    }

    public void InputCodeDialog(String str, int i, int i2) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this.activity, R.style.theme_dialog_alert);
        View inflate = LayoutInflater.from(this.activity).inflate(R.drawable.dialog_list, (ViewGroup) null);
        ((TextView) inflate.findViewById(R.id.tv_dialog_title)).setText(str);
        ListView listView = (ListView) inflate.findViewById(R.id.list_dialog);
        listView.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        AlgorithmAdapter algorithmAdapter = new AlgorithmAdapter(this, this.activity, new String[]{"No", "Base", "Hex"}, i, i2);
        listView.setAdapter((ListAdapter) algorithmAdapter);
        algorithmAdapter.setDia(builder.setView(inflate).show());
    }

    public void setKeyInputCode(boolean z) {
        this.isKeyInputCode = z;
        if (z) {
            this.linear7.setVisibility(0);
        }
    }

    public void setIvInputCode(boolean z) {
        this.isIvInputCode = z;
        if (z) {
            this.linear9.setVisibility(0);
        }
    }

    public void onInputCodeDialog(String str, int i) {
        int i2;
        CharSequence charSequence;
        String str2;
        setSPInt(str, i);
        if (!str.equals("IVInputCodeIndex")) {
            i2 = 0;
        } else {
            i2 = 1;
        }
        if (i2 == 0) {
            charSequence = this.KEYText;
        } else {
            charSequence = this.IVText;
        }
        if (charSequence == null) {
            str2 = "";
        } else {
            str2 = charSequence.toString();
        }
        String Counter = Counter(str2, i2);
        if (i2 == 0) {
            this.textview.setText(Counter);
        } else {
            this.textview2.setText(Counter);
        }
    }

    public void CodeListDialog(String str, String[] strArr, int i) {
        String[] strArr2;
        int i2;
        if (strArr != null) {
            strArr2 = strArr;
        } else {
            strArr2 = new String[]{"No", "Base", "Hex"};
        }
        this.CodeListName = strArr2;
        AlertDialog.Builder builder = new AlertDialog.Builder(this.activity, R.style.theme_dialog_alert);
        View inflate = LayoutInflater.from(this.activity).inflate(R.drawable.dialog_list, (ViewGroup) null);
        TextView textView = (TextView) inflate.findViewById(R.id.tv_dialog_title);
        if (str.length() == 0) {
            str = "编码";
        }
        textView.setText(str);
        ListView listView = (ListView) inflate.findViewById(R.id.list_dialog);
        if (strArr2.length > 8) {
            i2 = getResources().getDisplayMetrics().heightPixels / 2;
        } else {
            i2 = -2;
        }
        listView.setLayoutParams(new LinearLayout.LayoutParams(-1, i2));
        AlgorithmAdapter algorithmAdapter = new AlgorithmAdapter(this, this.activity, strArr2, i, 1);
        listView.setAdapter((ListAdapter) algorithmAdapter);
        AlertDialog show = builder.setView(inflate).show();
        this.CodeListDialog = show;
        algorithmAdapter.setDia(show);
    }

    private void Copy() {
        if (!this.rwMode && !this.isCopy) {
            DialogListShow("复制", new String[]{"编辑框内容(string)", "字节内容(byte)", "字节内容(base64)", "字节内容(hex)"}, 1);
        } else {
            this.clipboard.setPrimaryClip(ClipData.newPlainText(null, this.edit2.getText().toString()));
            Toast("已复制到剪贴板");
        }
    }

    public void DialogShow(String str, String str2) {
        if (getSPInt("Dialogshow", 0) == 0) {
            new AlertDialog.Builder(this.activity, R.style.theme_dialog_alert).setTitle(str).setMessage(str2).show();
            setSPInt("Dialogshow", 1);
        }
    }

    public void DialogListShow(String str, String[] strArr) {
        DialogListShow(str, strArr, 0);
    }

    public void DialogListShow(String str, String[] strArr, int i) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this.activity, R.style.theme_dialog_alert);
        View inflate = LayoutInflater.from(this.activity).inflate(R.drawable.dialog_list, (ViewGroup) null);
        ((TextView) inflate.findViewById(R.id.tv_dialog_title)).setText(str);
        ListView listView = (ListView) inflate.findViewById(R.id.list_dialog);
        Adapter adapter = new Adapter(this, this.activity, strArr, i);
        listView.setAdapter((ListAdapter) adapter);
        adapter.setDia(builder.setView(inflate).show());
    }

    public void onCopy(int i) {
        byte[] textResultBytes = getTextResultBytes();
        if (textResultBytes == null) {
            return;
        }
        String str = "";
        switch (i) {
            case 0:
                str = this.edit2.getText().toString();
                break;
            case HandlerMessage.ToastShow /* 1 */:
                str = new String(textResultBytes);
                break;
            case 2:
                str = Base64.encodeToString(textResultBytes, 0).replace("\n", "");
                break;
            case 3:
                str = Byte2Hex(textResultBytes);
                break;
        }
        this.clipboard.setPrimaryClip(ClipData.newPlainText(null, str));
        Toast("已复制到剪贴板");
    }

    private void CopyDialogShow() {
        int i;
        int i2;
        AlertDialog.Builder builder = new AlertDialog.Builder(this.activity, R.style.theme_dialog_alert);
        if (this.Night) {
            i = -1;
            i2 = -7303024;
        } else {
            i = -16777216;
            i2 = -10066330;
        }
        EditText editText = new EditText(this);
        editText.setTextColor(i);
        editText.setHint("Path");
        editText.setHintTextColor(i2);
        editText.setText(getSPString2("Copy2Text", ""));
        this.CopyDialogEditText = editText;
        this.CopyDialogShow = builder.setTitle("导出").setMessage("将结果内容写入指定路径文件").setView(editText).setPositiveButton("导出", this).show();
    }

    public class Adapter extends BaseAdapter implements View.OnClickListener {
        private String[] Str;
        private int code;
        private UtilActivity context;
        private AlertDialog dia;
        private final UtilActivity this$0;

        public Adapter(UtilActivity utilActivity, UtilActivity utilActivity2, String[] strArr, int i) {
            this.this$0 = utilActivity;
            this.context = utilActivity2;
            this.Str = strArr;
            this.code = i;
        }

        public void setDia(AlertDialog alertDialog) {
            this.dia = alertDialog;
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return this.Str.length;
        }

        @Override // android.widget.Adapter
        public Object getItem(int i) {
            return null;
        }

        @Override // android.widget.Adapter
        public long getItemId(int i) {
            return i;
        }

        @Override // android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            if (view == null) {
                view = LayoutInflater.from(this.context).inflate(R.drawable.view_text_item, (ViewGroup) null);
            }
            ((TextView) view.findViewById(R.id.tv_text_item)).setText(this.Str[i]);
            view.setOnClickListener(this);
            view.setId(i);
            return view;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int id = view.getId();
            switch (this.code) {
                case 0:
                    this.context.onDialogResult3(this.Str[id], id);
                    break;
                case HandlerMessage.ToastShow /* 1 */:
                    this.context.onCopy(id);
                    break;
            }
            this.dia.dismiss();
        }
    }

    public void setCopy(boolean z) {
        this.isCopy = z;
    }

    public boolean isNight() {
        return this.Night;
    }

    public void DiyDialog(int i) {
        this.Diydialog = new AlertDialog.Builder(this.activity, R.style.theme_dialog_alert).setView(i).show();
    }

    public void onDialogResult(int i, String str) {
        setAlgorithmIndex(i);
        setAlgorithmType(str);
        this.SP.edit().putString(new StringBuffer().append(this.activityName).append("AlgorithmName").toString(), str).putInt(new StringBuffer().append(this.activityName).append("AlgorithmIndex").toString(), i).apply();
    }

    public String getAlgorithmType() {
        return this.DialogResultName;
    }

    public int getAlgorithmIndex() {
        return this.DialogResultIndex;
    }

    public void setAlgorithmType(String str) {
        this.DialogResultName = str;
    }

    public void setAlgorithmIndex(int i) {
        this.DialogResultIndex = i;
    }

    public void onDialogResult2(int i, String str) {
        setCodeIndex(i);
        setCodeType(str);
        this.SP.edit().putString(new StringBuffer().append(this.activityName).append("CodeName").toString(), str).putInt(new StringBuffer().append(this.activityName).append("CodeIndex").toString(), i).apply();
    }

    public String getCodeType() {
        return this.DialogResult2Name;
    }

    public int getCodeIndex() {
        return this.DialogResult2Index;
    }

    public void setCodeType(String str) {
        this.DialogResult2Name = str;
    }

    public void setCodeIndex(int i) {
        this.DialogResult2Index = i;
    }

    public byte[] getKEYBytes() {
        String charSequence = this.KEYText.toString();
        byte[] bytes = charSequence.getBytes();
        try {
            if (getReadFileMode()) {
                File file = new File(charSequence);
                if (file.exists() && file.isFile()) {
                    bytes = ReadBytes(file);
                }
            }
            if (this.isKeyInputCode) {
                switch (getSPInt("KEYInputCodeIndex", 0)) {
                    case HandlerMessage.ToastShow /* 1 */:
                        return Base64.decode(bytes, 0);
                    case 2:
                        return Hex2Byte(new String(bytes));
                    default:
                        return bytes;
                }
            }
            return bytes;
        } catch (Exception e) {
            return null;
        }
    }

    public void setKEYText(CharSequence charSequence) {
        this.KEYText = charSequence;
    }

    public byte[] getIVBytes() {
        String charSequence = this.IVText.toString();
        byte[] bytes = charSequence.getBytes();
        try {
            if (getReadFileMode()) {
                File file = new File(charSequence);
                if (file.exists() && file.isFile()) {
                    try {
                        bytes = ReadBytes(file);
                    } catch (Exception e) {
                    }
                }
            }
            if (this.isIvInputCode) {
                switch (getSPInt("IVInputCodeIndex", 0)) {
                    case HandlerMessage.ToastShow /* 1 */:
                        return Base64.decode(bytes, 0);
                    case 2:
                        return Hex2Byte(new String(bytes));
                    default:
                        return bytes;
                }
            }
            return bytes;
        } catch (Exception e2) {
            return null;
        }
    }

    public void setIVText(CharSequence charSequence) {
        this.IVText = charSequence;
    }

    public boolean getReadFileMode() {
        return this.SP.getBoolean(new StringBuffer().append(this.activityName).append("ReadFileMode").toString(), false);
    }

    public KEY getKEY() {
        return this.KEY;
    }

    public void setKEY(LinearLayout linearLayout, EditText editText) {
        this.KEY = new KEY(this, linearLayout, editText, null);
    }

    public void setKEY(LinearLayout linearLayout, EditText editText, TextView textView) {
        this.KEY = new KEY(this, linearLayout, editText, textView);
    }

    public IV getIV() {
        return this.IV;
    }

    public void setIV(LinearLayout linearLayout, EditText editText) {
        this.IV = new IV(this, linearLayout, editText, null);
    }

    public void setIV(LinearLayout linearLayout, EditText editText, TextView textView) {
        this.IV = new IV(this, linearLayout, editText, textView);
    }

    public void setAllAlgorithm(String[] strArr) {
        SharedPreferences sharedPreferences = this.SP;
        String stringBuffer = new StringBuffer().append(this.activityName).append("Algorithm").toString();
        StringBuilder sb = new StringBuilder();
        for (String str : strArr) {
            sb.append(str);
            sb.append("-");
        }
        String sb2 = sb.toString();
        sharedPreferences.edit().putString(stringBuffer, sb2.substring(0, sb2.length())).apply();
        if (strArr.length == 1) {
            onDialogResult(0, strArr[0]);
        }
    }

    public String[] getAllAlgorithm() {
        SharedPreferences sharedPreferences = this.SP;
        String string = sharedPreferences.getString(new StringBuffer().append(this.activityName).append("Algorithm2").toString(), "");
        if (string.length() == 0) {
            string = sharedPreferences.getString(new StringBuffer().append(this.activityName).append("Algorithm").toString(), "");
        }
        String[] split = string.split("-");
        try {
            String string2 = sharedPreferences.getString(new StringBuffer().append(this.activityName).append("AlgorithmVisibility").toString(), null);
            if (string2 != null) {
                JSONObject jSONObject = new JSONObject(string2);
                ArrayList<String> arrayList = new ArrayList<>();
                for (String str : split) {
                    if (jSONObject.getBoolean(str)) {
                        arrayList.add(str);
                    }
                }
                split = arrayList.toArray(new String[arrayList.size()]);
                return split;
            }
            return split;
        } catch (Exception e) {
            return split;
        }
    }

    public void onClick(DialogInterface dialogInterface, int i) {
        if (dialogInterface == this.CopyDialogShow) {
            String obj = this.CopyDialogEditText.getText().toString();
            if (obj == null || obj.length() == 0) {
                CopyDialogShow();
                Toast("路径为空");
                return;
            }
            setSPString2("Copy2Text", obj);
            try {
                WriteBytes(obj, getText2().getBytes());
                Toast("写出成功");
            } catch (IOException e) {
                Toast("写出失败，可能原因：导出文件的父路径不存在");
            }
        }
    }

    @Override // android.app.Activity
    public void setTitle(CharSequence charSequence) {
        ((TextView) findViewById(R.id.tv_toolbar_title)).setText(charSequence);
    }

    public void setEditText(String str) {
        this.edit.setText(str);
    }

    public void setEditHint(String str) {
        this.edit.setHint(str);
    }

    public void setEditText2(String str) {
        this.edit2.setText(str);
    }

    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        if (charSequence.length() == 0) {
            this.edit.setBackgroundResource(R.drawable.bg_field_normal);
            this.linear.setBackgroundResource(R.drawable.bg_field_normal);
        } else {
            this.edit.setBackgroundResource(R.drawable.bg_field_error);
            this.linear.setBackgroundResource(R.drawable.bg_field_error);
        }
    }

    public String getText() {
        return this.edit.getText().toString();
    }

    public String getText2() {
        return this.edit2.getText().toString();
    }

    public boolean isDebug() {
        return this.SP.getBoolean("Debug", true);
    }

    public byte[] getTextBytes() {
        return this.Byt;
    }

    public void setTextBytes(byte[] bArr) {
        this.Byt = bArr;
    }

    private byte[] getTextResultBytes() {
        return this.byt;
    }

    private void setTextResultBytes(byte[] bArr) {
        this.byt = bArr;
    }

    public HandlerMessage getHandler() {
        return this.handler;
    }

    public boolean isRWMode() {
        return this.rwMode;
    }

    public void setRWMode(boolean z) {
        this.rwMode = z;
    }

    public boolean isDecode() {
        return this.decode;
    }

    private void setEnCodeMode(boolean z) {
        this.isEnCodeMode = z;
    }

    public boolean getEnCodeMode() {
        return this.isEnCodeMode;
    }

    public void setByteCounter(boolean z) {
        this.isByteCounter = z;
    }

    public String getSPString(String str, String str2) {
        return this.SP.getString(new StringBuffer().append(this.activityName).append(str).toString(), str2);
    }

    public void setSPString(String str, String str2) {
        this.SP.edit().putString(new StringBuffer().append(this.activityName).append(str).toString(), str2).apply();
    }

    public int getSPInt(String str, int i) {
        return this.SP.getInt(new StringBuffer().append(this.activityName).append(str).toString(), i);
    }

    public void setSPInt(String str, int i) {
        this.SP.edit().putInt(new StringBuffer().append(this.activityName).append(str).toString(), i).apply();
    }

    public boolean getSPBoolean(String str, boolean z) {
        return this.SP.getBoolean(new StringBuffer().append(this.activityName).append(str).toString(), z);
    }

    public void setSPBoolean(String str, boolean z) {
        this.SP.edit().putBoolean(new StringBuffer().append(this.activityName).append(str).toString(), z).apply();
    }

    public String getSPString2(String str, String str2) {
        return this.SP.getString(str, str2);
    }

    public void setSPString2(String str, String str2) {
        this.SP.edit().putString(str, str2).apply();
    }

    public int getSPInt2(String str, int i) {
        return this.SP.getInt(str, i);
    }

    public void setSPInt2(String str, int i) {
        this.SP.edit().putInt(str, i).apply();
    }

    public boolean getSPBoolean2(String str, boolean z) {
        return this.SP.getBoolean(str, z);
    }

    public void setSPBoolean2(String str, boolean z) {
        this.SP.edit().putBoolean(str, z).apply();
    }

    private Animation getAnimation() {
        return AnimationUtils.loadAnimation(this.activity, R.drawable.anim_fade_in);
    }

    public void run() {
        Looper.prepare();
        HandlerMessage handler = getHandler();
        if (isRWMode()) {
            Main2();
        } else {
            handler.setMessage(Main());
            handler.sendEmptyMessage(0);
        }
    }

    private String Main() {
        String main = main();
        try {
            Thread.sleep(100);
        } catch (InterruptedException e) {
        }
        return main;
    }

    public void setTextUnrestricted(boolean z) {
        this.TextUnrestricted = z;
    }

    public void setAlgorithmEmptyMessage(String str) {
        this.button1EmptyMessage = str;
    }

    public String main() {
        HandlerMessage handler = getHandler();
        try {
            String algorithmType = getAlgorithmType();
            String text = getText();
            if (!this.TextUnrestricted && (text == null || text.length() == 0)) {
                handler.setMessage("内容为空");
                handler.sendEmptyMessage(1);
                return null;
            }
            if (algorithmType != null && algorithmType.length() != 0) {
                if (this.isEnCodeMode && getCodeType().length() == 0) {
                    handler.setMessage("类型为空");
                    handler.sendEmptyMessage(1);
                    return null;
                }
                setTextBytes(text.getBytes());
                Object MainAlgorithm = MainAlgorithm(algorithmType);
                if (MainAlgorithm.getClass().isArray()) {
                    byte[] bArr = (byte[]) MainAlgorithm;
                    setTextResultBytes(bArr);
                    return new String(bArr);
                }
                String str = (String) MainAlgorithm;
                setTextResultBytes(str.getBytes());
                return str;
            }
            handler.setMessage(this.button1EmptyMessage);
            handler.sendEmptyMessage(1);
            return null;
        } catch (Exception e) {
            if (isDebug()) {
                return PublicCode.getBug(e);
            }
            return "失败了";
        }
    }

    public void Main2() {
        HandlerMessage handler = getHandler();
        try {
            String trim = getText().trim();
            if (trim.length() == 0) {
                handler.setMessage("路径为空");
                handler.sendEmptyMessage(1);
                return;
            }
            if (trim.split("\n").length != 1) {
                handler.setMessage("不支持多路径");
                handler.sendEmptyMessage(1);
                return;
            }
            File file = new File(trim);
            if (!file.exists()) {
                handler.setMessage("路径不存在");
                handler.sendEmptyMessage(1);
                return;
            }
            if (this.isEnCodeMode && getCodeType().length() == 0) {
                handler.setMessage("类型为空");
                handler.sendEmptyMessage(1);
                return;
            }
            handler.setMessage("正在写入中...");
            handler.AddMessage("————————————————————");
            handler.sendEmptyMessage(0);
            if (file.isFile()) {
                main2(file);
            } else {
                main2(file.listFiles());
            }
            handler.AddMessage("写入完成");
            handler.sendEmptyMessage(0);
        } catch (Exception e) {
            handler.setMessage("写出失败");
            handler.sendEmptyMessage(1);
            try {
                Thread.sleep(100);
            } catch (InterruptedException e2) {
            }
            handler.setMessage(isDebug() ? PublicCode.getBug(e) : "");
            handler.AddMessage(new StringBuffer().append("出错文件->").append(this.WaitingFile).toString());
            handler.sendEmptyMessage(0);
        }
    }

    private void main2(File[] fileArr) throws Exception {
        for (File file : fileArr) {
            if (file.isFile()) {
                main2(file);
            } else {
                HandlerMessage handler = getHandler();
                handler.AddMessage(new StringBuffer().append("写入失败：").append(file.getPath()).toString());
                handler.AddMessage("原因：写入对象是文件夹");
                handler.AddMessage("————————————————————");
                handler.sendEmptyMessage(0);
            }
        }
    }

    public String transRadix(String str, int i, int i2) {
        return new BigInteger(str, i).toString(i2);
    }

    private void main2(File file) throws Exception {
        byte[] bArr;
        this.WaitingFile = file;
        long currentTimeMillis = System.currentTimeMillis();
        setTextBytes(ReadBytes(file));
        Object MainAlgorithm = MainAlgorithm(getAlgorithmType());
        if (!MainAlgorithm.getClass().isArray()) {
            bArr = ((String) MainAlgorithm).getBytes();
        } else {
            bArr = (byte[]) MainAlgorithm;
        }
        WriteBytes(file, bArr);
        HandlerMessage handler = getHandler();
        handler.AddMessage(new StringBuffer().append("写入成功：").append(file.getPath()).toString());
        handler.AddMessage(new StringBuffer().append(new StringBuffer().append("耗时：").append(System.currentTimeMillis() - currentTimeMillis).toString()).append("ms").toString());
        handler.AddMessage("————————————————————");
        handler.sendEmptyMessage(0);
    }

    public File getRWaitingFile() {
        return this.WaitingFile;
    }

    public byte[] ReadBytes(File file) throws IOException {
        return ReadBytes(new FileInputStream(file));
    }

    public byte[] ReadBytes(String str) throws IOException {
        return ReadBytes(new FileInputStream(str));
    }

    public byte[] ReadBytes(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[this.SP.getInt("InputStream", 1) * 1024];
        while (true) {
            int read = inputStream.read(bArr);
            if (read != -1) {
                byteArrayOutputStream.write(bArr, 0, read);
            } else {
                byteArrayOutputStream.flush();
                return byteArrayOutputStream.toByteArray();
            }
        }
    }

    public String ReadString(String str) throws IOException {
        return new String(ReadBytes(str));
    }

    public String getAssetsFileText(String str) throws IOException {
        return ReadString(getAssets().open(str));
    }

    private String ReadString(InputStream inputStream) throws IOException {
        return new String(ReadBytes(inputStream));
    }

    public void WriteBytes(File file, byte[] bArr) throws IOException {
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        fileOutputStream.write(bArr);
        fileOutputStream.close();
    }

    public void WriteBytes(String str, byte[] bArr) throws IOException {
        WriteBytes(new File(str), bArr);
    }

    public Object MainAlgorithm(String str) throws Exception {
        return "How did you come here?";
    }

    public String Byte2Hex(byte[] bArr) {
        char[] cArr = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
        char[] cArr2 = new char[bArr.length << 1];
        int i = 0;
        for (byte b : bArr) {
            int i2 = i + 1;
            cArr2[i] = cArr[(b & 240) >>> 4];
            i = i2 + 1;
            cArr2[i2] = cArr[b & 15];
        }
        return new String(cArr2);
    }

    public static byte[] Hex2Byte(String str) {
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        for (int i = 0; i < length; i++) {
            int i2 = i * 2;
            bArr[i] = Integer.valueOf(str.substring(i2, i2 + 2), 16).byteValue();
        }
        return bArr;
    }

    public class KEY implements TextWatcher {
        private EditText edit;
        private LinearLayout layout;
        private TextView text;
        private final UtilActivity this$0;

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        public KEY(UtilActivity utilActivity, LinearLayout linearLayout, EditText editText, TextView textView) {
            this.this$0 = utilActivity;
            this.layout = linearLayout;
            this.edit = editText;
            this.text = textView;
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            text(charSequence);
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            text(charSequence);
        }

        private void text(CharSequence charSequence) {
            if (charSequence.length() == 0) {
                this.this$0.KEY.edit.setBackgroundResource(R.drawable.bg_field_normal);
                this.this$0.KEY.layout.setBackgroundResource(R.drawable.bg_field_normal);
                this.this$0.image9.setBackgroundResource(R.drawable.bg_field_normal);
                this.this$0.linear6.setBackgroundResource(R.drawable.bg_field_normal);
            } else {
                this.this$0.KEY.edit.setBackgroundResource(R.drawable.bg_field_error);
                this.this$0.KEY.layout.setBackgroundResource(R.drawable.bg_field_error);
                this.this$0.image9.setBackgroundResource(R.drawable.bg_field_error);
                this.this$0.linear6.setBackgroundResource(R.drawable.bg_field_error);
            }
            if (this.this$0.KEY.text != null) {
                if (charSequence.length() == 0) {
                    this.this$0.KEY.text.setBackgroundResource(R.drawable.bg_field_normal);
                } else {
                    this.this$0.KEY.text.setBackgroundResource(R.drawable.bg_field_error);
                }
                this.this$0.KEY.text.setText(this.this$0.Counter(charSequence.toString(), 0));
            }
            setText(charSequence);
        }

        private void setText(CharSequence charSequence) {
            this.this$0.setKEYText(charSequence);
            this.this$0.SP.edit().putString(new StringBuffer().append(this.this$0.activityName).append("KEY").toString(), charSequence.toString()).apply();
        }
    }

    public class IV implements TextWatcher {
        private EditText edit;
        private LinearLayout layout;
        private TextView text;
        private final UtilActivity this$0;

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        public IV(UtilActivity utilActivity, LinearLayout linearLayout, EditText editText, TextView textView) {
            this.this$0 = utilActivity;
            this.layout = linearLayout;
            this.edit = editText;
            this.text = textView;
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            text(charSequence);
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            text(charSequence);
        }

        private void text(CharSequence charSequence) {
            if (charSequence.length() == 0) {
                this.this$0.IV.edit.setBackgroundResource(R.drawable.bg_field_normal);
                this.this$0.IV.layout.setBackgroundResource(R.drawable.bg_field_normal);
                this.this$0.image10.setBackgroundResource(R.drawable.bg_field_normal);
                this.this$0.linear8.setBackgroundResource(R.drawable.bg_field_normal);
            } else {
                this.this$0.IV.edit.setBackgroundResource(R.drawable.bg_field_error);
                this.this$0.IV.layout.setBackgroundResource(R.drawable.bg_field_error);
                this.this$0.image10.setBackgroundResource(R.drawable.bg_field_error);
                this.this$0.linear8.setBackgroundResource(R.drawable.bg_field_error);
            }
            if (this.this$0.IV.text != null) {
                if (charSequence.length() == 0) {
                    this.this$0.IV.text.setBackgroundResource(R.drawable.bg_field_normal);
                } else {
                    this.this$0.IV.text.setBackgroundResource(R.drawable.bg_field_error);
                }
                this.this$0.IV.text.setText(this.this$0.Counter(charSequence.toString(), 1));
            }
            setText(charSequence);
        }

        private void setText(CharSequence charSequence) {
            this.this$0.setIVText(charSequence);
            this.this$0.SP.edit().putString(new StringBuffer().append(this.this$0.activityName).append("IV").toString(), charSequence.toString()).apply();
        }
    }
}
