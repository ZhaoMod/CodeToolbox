package com.doubihuaji.Tool;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.text.InputFilter;
import android.util.Base64;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.Switch;
import android.widget.TextView;
import com.doubihuaji.Tool.UI.DragAdapter;
import com.doubihuaji.Tool.UI.DragListView;
import com.doubihuaji.Tool.util.HandlerMessage;
import com.doubihuaji.Tool.util.UtilActivity;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class SettingsActivity extends Activity {
    public static String[] AlgorithmList;
    public static HashMap<String, String> Map;
    private static MediaPlayer Music;
    public String[] ColorName = {"默认", "橙色", "绿色", "淡蓝色", "蓝色", "粉色"};
    private boolean NightMode;
    public SharedPreferences SP;
    public SharedPreferences.Editor SP2;
    private Switch Switch;
    private Switch Switch2;
    private Switch Switch3;
    private Switch Switch4;
    private Switch Switch5;
    private Switch Switch6;
    private Switch Switch7;
    private Switch Switch8;
    private AlgorithmLayout algorithmLayout;

    static {
        HashMap<String, String> hashMap = new HashMap<>();
        Map = hashMap;
        hashMap.put("BASE", "com.doubihuaji.Tool.util.BaseActivity");
        Map.put("Code", "com.doubihuaji.Tool.util.CodeActivity");
        Map.put("AES", "com.doubihuaji.Tool.util.AesActivity");
        Map.put("DES", "com.doubihuaji.Tool.util.DesActivity");
        Map.put("Hash", "com.doubihuaji.Tool.util.HashActivity");
        AlgorithmList = new String[]{"BASE", "Code", "AES", "DES", "Hash"};
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        String stringBuffer;
        super.onCreate(bundle);
        SharedPreferences sharedPreferences = getSharedPreferences("Util", 0);
        this.SP = sharedPreferences;
        this.SP2 = sharedPreferences.edit();
        this.NightMode = PublicCode.Theme(this);
        this.algorithmLayout = new AlgorithmLayout(this, this);
        setContentView(R.layout.activity_settings);
        setTitle("设置");
        Switch r10 = (Switch) findViewById(R.id.switch_debug_mode);
        this.Switch = r10;
        r10.setChecked(this.SP.getBoolean("Debug", true));
        Switch r102 = (Switch) findViewById(R.id.switch_night_mode);
        this.Switch2 = r102;
        r102.setChecked(this.SP.getBoolean("NightMode", false));
        this.Switch3 = (Switch) findViewById(R.id.switch_auto_night);
        boolean z = this.SP.getBoolean("AutoNightMode", false);
        this.Switch3.setChecked(z);
        Switch r1 = (Switch) findViewById(R.id.switch_update_check);
        this.Switch4 = r1;
        r1.setChecked(this.SP.getBoolean("UpDateCheck", true));
        Switch r12 = (Switch) findViewById(R.id.switch_nya);
        this.Switch5 = r12;
        r12.setChecked(this.SP.getBoolean("Cat", false));
        Switch r13 = (Switch) findViewById(R.id.switch_hello_world);
        this.Switch6 = r13;
        r13.setChecked(this.SP.getBoolean("Hello", false));
        Switch r14 = (Switch) findViewById(R.id.switch_image_toast);
        this.Switch7 = r14;
        r14.setChecked(this.SP.getBoolean("ICYToast", false));
        Switch r15 = (Switch) findViewById(R.id.switch_widget);
        this.Switch8 = r15;
        r15.setChecked(this.SP.getBoolean("Pendant", false));
        ((TextView) findViewById(R.id.tv_file_input_stream)).setText(new StringBuffer().append(this.SP.getInt("InputStream", 1)).append("kb").toString());
        if (z) {
            ((LinearLayout) findViewById(R.id.row_night_mode)).setVisibility(8);
        }
        if (this.SP.getBoolean("Developer", false)) {
            ((LinearLayout) findViewById(R.id.container_developer)).setVisibility(0);
            int length = this.ColorName.length;
            String[] strArr = new String[length + 1];
            strArr[length] = "远峰蓝(Pro Max)";
            int i = 0;
            while (true) {
                String[] strArr2 = this.ColorName;
                if (i >= strArr2.length) {
                    break;
                }
                strArr[i] = strArr2[i];
                i++;
            }
            this.ColorName = strArr;
            try {
                TextView textView = (TextView) findViewById(R.id.tv_nya);
                String[] split = ReadString(getAssets().open("Ciallo.txt")).split("\n");
                textView.setText(split[new Random().nextInt(split.length)]);
            } catch (IOException e) {
            }
            if (this.SP.getBoolean("Hello", false)) {
                ((LinearLayout) findViewById(R.id.row_diy_hello)).setVisibility(0);
                ((TextView) findViewById(R.id.tv_diy_hello)).setText(this.SP.getString("DiyHello", "ご主人様、お帰りなさいฅ(^•ω•^)ฅ"));
            }
            if (this.SP.getBoolean("ICYToast", false)) {
                ((LinearLayout) findViewById(R.id.row_select_image)).setVisibility(0);
            }
            if (this.SP.getBoolean("Pendant", false)) {
                ((LinearLayout) findViewById(R.id.row_widget_image)).setVisibility(0);
                TextView textView2 = (TextView) findViewById(R.id.tv_widget_image);
                String string = this.SP.getString("ParamsIamge", null);
                if (string == null) {
                    stringBuffer = " ( ꒪Д꒪)ノKemomimi";
                } else {
                    stringBuffer = new StringBuffer().append(" ( ꒪Д꒪)ノ").append(string).toString();
                }
                textView2.setText(stringBuffer);
                ((LinearLayout) findViewById(R.id.row_widget_image_size)).setVisibility(0);
                TextView textView3 = (TextView) findViewById(R.id.tv_widget_image_size);
                int i2 = this.SP.getInt("ParamsIamgeWidth", 0);
                int i3 = this.SP.getInt("ParamsIamgeHeight", 0);
                if (i2 == 0 || i3 == 0) {
                    return;
                }
                textView3.setText(new StringBuffer("Width=").append(i2).append("px,Height=").append(i3).append("px").toString());
            }
        }
    }

    private String ReadString(InputStream inputStream) {
        try {
            StringBuilder sb = new StringBuilder();
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, "UTF-8"));
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine != null) {
                    sb.append(readLine);
                    sb.append("\n");
                } else {
                    bufferedReader.close();
                    return sb.toString();
                }
            }
        } catch (Exception e) {
            return null;
        }
    }

    public void onClick(View view) {
        String stringBuffer;
        switch (view.getId()) {
            case R.id.row_theme_color /* 2131230733 */:
                this.algorithmLayout.ColorDialog();
                break;
            case R.id.row_function_sort /* 2131230734 */:
                this.algorithmLayout.FunctionDialog();
                break;
            case R.id.row_algorithm_sort /* 2131230735 */:
                this.algorithmLayout.ListDialog(1);
                break;
            case R.id.row_algorithm_hide /* 2131230736 */:
                this.algorithmLayout.ListDialog(2);
                break;
            case R.id.row_auto_night /* 2131230737 */:
                boolean z = this.SP.getBoolean("AutoNightMode", false);
                if (z) {
                    this.Switch3.setChecked(false);
                } else {
                    this.Switch3.setChecked(true);
                }
                this.SP2.putBoolean("AutoNightMode", !z).apply();
                recreate();
                MainActivity.activity.recreate();
                break;
            case R.id.row_night_mode /* 2131230739 */:
                boolean z2 = this.SP.getBoolean("NightMode", false);
                if (z2) {
                    this.Switch2.setChecked(false);
                } else {
                    this.Switch2.setChecked(true);
                }
                this.SP2.putBoolean("NightMode", !z2).apply();
                recreate();
                MainActivity.activity.recreate();
                break;
            case R.id.row_update_check /* 2131230741 */:
                boolean z3 = this.SP.getBoolean("UpDateCheck", true);
                if (z3) {
                    this.Switch4.setChecked(false);
                } else {
                    this.Switch4.setChecked(true);
                }
                this.SP2.putBoolean("UpDateCheck", !z3).apply();
                break;
            case R.id.row_debug_mode /* 2131230743 */:
                boolean z4 = this.SP.getBoolean("Debug", true);
                if (z4) {
                    this.Switch.setChecked(false);
                } else {
                    this.Switch.setChecked(true);
                }
                this.SP2.putBoolean("Debug", !z4).apply();
                break;
            case R.id.row_hello_world /* 2131230746 */:
                boolean z5 = this.SP.getBoolean("Hello", false);
                if (z5) {
                    this.Switch6.setChecked(false);
                } else {
                    this.Switch6.setChecked(true);
                }
                this.SP2.putBoolean("Hello", !z5).apply();
                ((LinearLayout) findViewById(R.id.row_diy_hello)).setVisibility(z5 ? 8 : 0);
                ((TextView) findViewById(R.id.tv_diy_hello)).setText(this.SP.getString("DiyHello", "ご主人様、お帰りなさいฅ(^•ω•^)ฅ"));
                break;
            case R.id.row_diy_hello /* 2131230748 */:
                this.algorithmLayout.DiyHelloDialog();
                break;
            case R.id.row_image_toast /* 2131230750 */:
                boolean z6 = this.SP.getBoolean("ICYToast", false);
                if (z6) {
                    this.Switch7.setChecked(false);
                } else {
                    this.Switch7.setChecked(true);
                }
                this.SP2.putBoolean("ICYToast", !z6).apply();
                PublicCode.Pro = !z6;
                ((LinearLayout) findViewById(R.id.row_select_image)).setVisibility(z6 ? 8 : 0);
                break;
            case R.id.row_select_image /* 2131230752 */:
                this.algorithmLayout.ICYDialog(0);
                break;
            case R.id.row_widget /* 2131230753 */:
                boolean z7 = this.SP.getBoolean("Pendant", false);
                if (z7) {
                    this.Switch8.setChecked(false);
                } else {
                    this.Switch8.setChecked(true);
                }
                this.SP2.putBoolean("Pendant", !z7).apply();
                ((LinearLayout) findViewById(R.id.row_widget_image)).setVisibility(z7 ? 8 : 0);
                ((LinearLayout) findViewById(R.id.row_widget_image_size)).setVisibility(z7 ? 8 : 0);
                if (!z7) {
                    TextView textView = (TextView) findViewById(R.id.tv_widget_image);
                    String string = this.SP.getString("ParamsIamge", null);
                    if (string == null) {
                        stringBuffer = " ( ꒪Д꒪)ノKemomimi";
                    } else {
                        stringBuffer = new StringBuffer().append(" ( ꒪Д꒪)ノ").append(string).toString();
                    }
                    textView.setText(stringBuffer);
                    TextView textView2 = (TextView) findViewById(R.id.tv_widget_image_size);
                    int i = this.SP.getInt("ParamsIamgeWidth", 0);
                    int i2 = this.SP.getInt("ParamsIamgeHeight", 0);
                    if (i != 0 && i2 != 0) {
                        textView2.setText(new StringBuffer("Width=").append(i).append("px,Height=").append(i2).append("px").toString());
                        break;
                    }
                }
                break;
            case R.id.row_widget_image /* 2131230755 */:
                this.algorithmLayout.ICYDialog(1);
                break;
            case R.id.row_widget_image_size /* 2131230757 */:
                this.algorithmLayout.PendantWHDialog();
                break;
            case R.id.row_nya /* 2131230759 */:
                boolean z8 = this.SP.getBoolean("Cat", false);
                if (z8) {
                    this.Switch5.setChecked(false);
                } else {
                    this.Switch5.setChecked(true);
                }
                this.SP2.putBoolean("Cat", !z8).apply();
                try {
                    TextView textView3 = (TextView) findViewById(R.id.tv_nya);
                    String[] split = ReadString(getAssets().open("Ciallo.txt")).split("\n");
                    textView3.setText(split[new Random().nextInt(split.length)]);
                    MediaPlayer mediaPlayer = Music;
                    if (mediaPlayer == null) {
                        MediaPlayer mediaPlayer2 = new MediaPlayer();
                        mediaPlayer2.setDataSource(getAssets().openFd("Cat.mp3"));
                        mediaPlayer2.setLooping(false);
                        mediaPlayer2.prepare();
                        mediaPlayer2.start();
                    } else {
                        mediaPlayer.start();
                    }
                    break;
                } catch (IOException e) {
                    return;
                }
            case R.id.row_edit_text_lines /* 2131230762 */:
                this.algorithmLayout.EditLength();
                break;
            case R.id.row_file_input_stream /* 2131230763 */:
                this.algorithmLayout.FileInputStreamDialog();
                break;
            case R.id.row_remove_sp /* 2131230765 */:
                this.algorithmLayout.RemoveSPDialog();
                break;
        }
    }

    public class AlgorithmLayout extends BaseAdapter implements AdapterView.OnItemClickListener, DialogInterface.OnClickListener {
        private String[] Algorithm;
        private String[] Color;
        private AlertDialog DiyHelloDialog;
        private EditText DiyHelloEditText;
        private AlertDialog DiyImageDialog;
        private int DiyImageDialogCode;
        private EditText DiyImageEditText;
        private AlertDialog EditHeightDialog;
        private EditText EditHeightEditText;
        private AlertDialog FileInputStreamDialog;
        private EditText FileInputStreamEditText;
        private String[] ICY;
        private int ICYDialogCode;
        private AlertDialog ICYdialog;
        private JSONObject Json;
        private String Key;
        private AlertDialog ListDialog;
        private AlertDialog PendantWHDialog;
        private EditText PendantWHEditText;
        private AlertDialog RemoveSPDialog;
        private EditText RemoveSPEditText;
        private AlertDialog SortDialog;
        private String[] VAlgorithm;
        private AlertDialog VisibilityDialog;
        private String[] array;
        private int code;
        private AlertDialog colordialog;
        private SettingsActivity context;
        private DragAdapter dragAdapter;
        private DragAdapter dragAdapter2;
        private AlertDialog functiondia;
        private AlertDialog functiondia2;
        private int functionindex;
        private int length;
        private final SettingsActivity this$0;

        public AlgorithmLayout(SettingsActivity settingsActivity, SettingsActivity settingsActivity2, String[] strArr, String str) {
            this.this$0 = settingsActivity;
            this.array = strArr;
            this.context = settingsActivity2;
            this.length = strArr.length;
            try {
                if (str == null) {
                    JSONObject jSONObject = new JSONObject();
                    for (String str2 : strArr) {
                        jSONObject.put(str2, true);
                    }
                    this.Json = jSONObject;
                    return;
                }
                this.Json = new JSONObject(str);
            } catch (Exception e) {
                this.Json = null;
            }
        }

        public AlgorithmLayout(SettingsActivity settingsActivity, SettingsActivity settingsActivity2) {
            this.this$0 = settingsActivity;
            this.context = settingsActivity2;
        }

        public AlgorithmLayout(SettingsActivity settingsActivity, String[] strArr, String str) {
            this.this$0 = settingsActivity;
            this.Algorithm = strArr;
            this.Key = str;
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return this.length;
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
                view = LayoutInflater.from(this.context).inflate(R.drawable.view_selectable_item, (ViewGroup) null);
            }
            String str = this.array[i];
            if (this.Json != null) {
                try {
                    ((ImageView) view.findViewById(R.id.iv_selectable_item_check)).setImageResource(this.Json.getBoolean(str) ? R.drawable.ic_visibility : R.drawable.ic_visibility_off);
                } catch (Exception e) {
                    PublicCode.Toast(this.context, "图像初始化失败");
                }
            } else {
                PublicCode.Toast(this.context, "jsonNull");
            }
            ((TextView) view.findViewById(R.id.tv_selectable_item_name)).setText(str);
            return view;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
            JSONObject jSONObject;
            int i2;
            try {
                SharedPreferences sharedPreferences = this.this$0.SP;
                String str = this.Algorithm[i];
                String stringBuffer = new StringBuffer().append(this.Key).append("AlgorithmVisibility").toString();
                String string = sharedPreferences.getString(stringBuffer, null);
                boolean z = true;
                if (string == null) {
                    jSONObject = new JSONObject();
                    for (String str2 : this.Algorithm) {
                        jSONObject.put(str2, true);
                    }
                } else {
                    jSONObject = new JSONObject(string);
                }
                boolean z2 = jSONObject.getBoolean(str);
                ImageView imageView = (ImageView) view.findViewById(R.id.iv_selectable_item_check);
                if (z2) {
                    i2 = R.drawable.ic_visibility_off;
                    z = false;
                } else {
                    i2 = R.drawable.ic_visibility;
                }
                imageView.setImageResource(i2);
                jSONObject.put(str, z);
                this.this$0.SP2.putString(stringBuffer, jSONObject.toString()).putString(new StringBuffer().append(this.Key).append("AlgorithmName").toString(), "").putInt(new StringBuffer().append(this.Key).append("AlgorithmIndex").toString(), -1).apply();
            } catch (Exception e) {
                PublicCode.Toast(this.context, "坏掉惹");
            }
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            String str;
            String[] split;
            if (dialogInterface == this.ListDialog) {
                String str2 = SettingsActivity.Map.get(SettingsActivity.AlgorithmList[i]);
                this.Key = str2;
                String string = this.this$0.SP.getString(new StringBuffer().append(str2).append("Algorithm2").toString(), "");
                if (string.length() == 0) {
                    string = this.this$0.SP.getString(new StringBuffer().append(str2).append("Algorithm").toString(), "");
                }
                if (string.length() == 0) {
                    PublicCode.Toast(this.context, "请先进入此算法页面后再操作");
                    return;
                }
                String[] split2 = string.split("-");
                this.Algorithm = split2;
                switch (this.code) {
                    case HandlerMessage.ToastShow /* 1 */:
                        SortDialog(split2);
                        break;
                    case 2:
                        VisibilityDialog(split2);
                        break;
                }
                return;
            }
            int i2 = 0;
            if (dialogInterface == this.SortDialog) {
                switch (i) {
                    case -3:
                        this.this$0.SP2.putString(new StringBuffer().append(this.Key).append("Algorithm2").toString(), "").apply();
                        PublicCode.Toast(this.context, "重置成功");
                        break;
                    case -1:
                        List<String> data = this.dragAdapter.getData();
                        StringBuilder sb = new StringBuilder();
                        Iterator<String> it = data.iterator();
                        while (it.hasNext()) {
                            sb.append(it.next());
                            sb.append("-");
                        }
                        String sb2 = sb.toString();
                        this.this$0.SP2.putString(new StringBuffer().append(this.Key).append("Algorithm2").toString(), sb2.substring(0, sb2.length() - 1)).putString(new StringBuffer().append(this.Key).append("AlgorithmName").toString(), "").putInt(new StringBuffer().append(this.Key).append("AlgorithmIndex").toString(), -1).apply();
                        PublicCode.Toast(this.context, "设置成功");
                        break;
                }
                return;
            }
            if (dialogInterface == this.functiondia) {
                this.functionindex = i;
                String string2 = this.this$0.SP.getString(new StringBuffer().append("FunctionList").append(this.functionindex).toString(), null);
                if (string2 == null) {
                    Object[] data2 = MainActivity.getData(i);
                    int length = data2.length / 4;
                    split = new String[length];
                    while (i2 < length) {
                        split[i2] = (String) data2[i2 == 0 ? 1 : (i2 * 4) + 1];
                        i2++;
                    }
                } else {
                    split = string2.split("-");
                }
                FunctionDialog(split);
                return;
            }
            if (dialogInterface == this.functiondia2) {
                switch (i) {
                    case -3:
                        this.this$0.SP2.putString(new StringBuffer().append("FunctionList").append(this.functionindex).toString(), null).apply();
                        PublicCode.Toast(this.context, "重置成功");
                        break;
                    case -1:
                        List<String> data3 = this.dragAdapter2.getData();
                        StringBuilder sb3 = new StringBuilder();
                        Iterator<String> it2 = data3.iterator();
                        while (it2.hasNext()) {
                            sb3.append(it2.next());
                            sb3.append("-");
                        }
                        String sb4 = sb3.toString();
                        this.this$0.SP2.putString(new StringBuffer().append("FunctionList").append(this.functionindex).toString(), sb4.substring(0, sb4.length() - 1)).apply();
                        PublicCode.Toast(this.context, "设置成功");
                        break;
                }
                return;
            }
            if (dialogInterface == this.colordialog) {
                this.this$0.SP2.putString("ThemeColor", this.Color[i]).apply();
                PublicCode.Theme(this.context);
                this.this$0.recreate();
                MainActivity.activity.recreate();
                return;
            }
            if (dialogInterface == this.EditHeightDialog) {
                String obj = this.EditHeightEditText.getText().toString();
                if (obj.length() == 0) {
                    obj = "12";
                }
                this.this$0.SP2.putInt("EditLines", Integer.valueOf(obj).intValue()).apply();
                PublicCode.Toast(this.context, "设置成功");
                return;
            }
            if (dialogInterface == this.RemoveSPDialog) {
                String obj2 = this.RemoveSPEditText.getText().toString();
                if (obj2.length() == 0) {
                    PublicCode.Pro = false;
                    obj2 = "Developer";
                }
                this.this$0.SP2.remove(obj2).apply();
                this.this$0.recreate();
                PublicCode.Toast(this.context, "移除");
                return;
            }
            if (dialogInterface == this.DiyHelloDialog) {
                String obj3 = this.DiyHelloEditText.getText().toString();
                if (obj3.length() == 0) {
                    obj3 = "ご主人様、お帰りなさいฅ(^•ω•^)ฅ";
                }
                this.this$0.SP2.putString("DiyHello", obj3).apply();
                ((TextView) this.context.findViewById(R.id.tv_diy_hello)).setText(obj3);
                PublicCode.Toast(this.context, "设置成功");
                return;
            }
            String str3 = "DiyIamgeToast";
            if (dialogInterface == this.ICYdialog) {
                if (this.ICYDialogCode == 0) {
                    String str4 = this.ICY[i];
                    if (!str4.equals("DIYImage")) {
                        this.this$0.SP2.putString("DiyIamgeToast", str4).apply();
                        PublicCode.ImageIndex = str4;
                        PublicCode.Toast(this.context, "Hello World");
                        return;
                    }
                    DiyImageDialog(0);
                    return;
                }
                String str5 = this.ICY[i];
                if (!str5.equals("DIYImage")) {
                    this.this$0.SP2.putString("ParamsIamge", str5).apply();
                    ((TextView) this.context.findViewById(R.id.tv_widget_image)).setText(new StringBuffer().append(" ( ꒪Д꒪)ノ").append(str5).toString());
                    return;
                } else {
                    DiyImageDialog(1);
                    return;
                }
            }
            if (dialogInterface == this.DiyImageDialog) {
                String obj4 = this.DiyImageEditText.getText().toString();
                if (obj4 == null || obj4.length() == 0) {
                    PublicCode.Toast(this.context, "路径为空");
                    DiyImageDialog(this.DiyImageDialogCode);
                    return;
                }
                File file = new File(obj4);
                if (!file.exists() || !file.isFile()) {
                    PublicCode.Toast(this.context, "路径不存在");
                    DiyImageDialog(this.DiyImageDialogCode);
                    return;
                }
                try {
                    byte[] ReadByte = ReadByte(file);
                    String replace = Base64.encodeToString(ReadByte, 0).replace("\n", "");
                    Bitmap decodeByteArray = BitmapFactory.decodeByteArray(ReadByte, 0, ReadByte.length);
                    if (this.DiyImageDialogCode == 0) {
                        str = "DiyIamgeData";
                        PublicCode.ImageIndex = "DIYImage";
                        PublicCode.ImageData = decodeByteArray;
                    } else {
                        str = "ParamsIamgeData";
                        UtilActivity.ImageData = decodeByteArray;
                        ((TextView) this.context.findViewById(R.id.tv_widget_image)).setText(" ( ꒪Д꒪)ノDIYImage");
                        str3 = "ParamsIamge";
                    }
                    this.this$0.SP2.putString(str3, "DIYImage").putString(str, replace).apply();
                    PublicCode.Toast(this.context, "设置成功");
                    return;
                } catch (IOException e) {
                    PublicCode.Toast(this.context, PublicCode.getBug(e));
                    return;
                }
            }
            if (dialogInterface == this.PendantWHDialog) {
                String obj5 = this.PendantWHEditText.getText().toString();
                if (obj5 == null || obj5.length() == 0) {
                    this.this$0.SP2.putInt("ParamsIamgeWidth", 0).putInt("ParamsIamgeHeight", 0).apply();
                    ((TextView) this.context.findViewById(R.id.tv_widget_image_size)).setText("width=50dp,height=50dp");
                    PublicCode.Toast(this.context, "重置成功");
                    return;
                }
                String[] split3 = obj5.split("\\&");
                if (split3.length != 2) {
                    PublicCode.Toast(this.context, "请用&分割开宽高值");
                    PendantWHDialog();
                    return;
                }
                try {
                    Integer valueOf = Integer.valueOf(split3[0]);
                    Integer num = valueOf;
                    int intValue = valueOf.intValue();
                    Integer valueOf2 = Integer.valueOf(split3[1]);
                    Integer num2 = valueOf2;
                    int intValue2 = valueOf2.intValue();
                    this.this$0.SP2.putInt("ParamsIamgeWidth", intValue).putInt("ParamsIamgeHeight", intValue2).apply();
                    ((TextView) this.context.findViewById(R.id.tv_widget_image_size)).setText(new StringBuffer("Width=").append(intValue).append("px,Height=").append(intValue2).append("px").toString());
                    PublicCode.Toast(this.context, "设置成功");
                    return;
                } catch (Exception e2) {
                    PublicCode.Toast(this.context, "失败了");
                    PendantWHDialog();
                    return;
                }
            }
            if (dialogInterface == this.FileInputStreamDialog) {
                String obj6 = this.FileInputStreamEditText.getText().toString();
                if (obj6 == null || obj6.length() == 0) {
                    obj6 = "1";
                }
                int intValue3 = Integer.valueOf(obj6).intValue();
                ((TextView) this.this$0.findViewById(R.id.tv_file_input_stream)).setText(new StringBuffer().append(obj6).append("kb").toString());
                this.this$0.SP2.putInt("InputStream", intValue3).apply();
                PublicCode.Toast(this.context, "设置成功");
            }
        }

        private void VisibilityDialog(String[] strArr) {
            int i;
            this.VAlgorithm = strArr;
            AlertDialog.Builder builder = new AlertDialog.Builder(this.context, R.style.theme_dialog_alert);
            ListView listView = new ListView(this.context);
            listView.setScrollBarSize(0);
            SettingsActivity settingsActivity = this.this$0;
            listView.setAdapter((ListAdapter) new AlgorithmLayout(settingsActivity, this.context, strArr, settingsActivity.SP.getString(new StringBuffer().append(this.Key).append("AlgorithmVisibility").toString(), null)));
            listView.setOnItemClickListener(new AlgorithmLayout(this.this$0, this.Algorithm, this.Key));
            LinearLayout linearLayout = new LinearLayout(this.context);
            linearLayout.setOrientation(1);
            if (strArr.length > 8) {
                i = this.this$0.getResources().getDisplayMetrics().heightPixels / 2;
            } else {
                i = -2;
            }
            listView.setLayoutParams(new LinearLayout.LayoutParams(-1, i));
            linearLayout.addView(listView);
            this.VisibilityDialog = builder.setTitle("隐藏算法").setView(linearLayout).setPositiveButton("确定", this).show();
        }

        public void ListDialog(int i) {
            this.code = i;
            AlertDialog.Builder builder = new AlertDialog.Builder(this.context, android.R.style.Theme_DeviceDefault_Light_Dialog_Alert);
            View inflate = LayoutInflater.from(this.context).inflate(R.drawable.dialog_list, (ViewGroup) null);
            ((TextView) inflate.findViewById(R.id.tv_dialog_title)).setText("算法");
            ListView listView = (ListView) inflate.findViewById(R.id.list_dialog);
            Adapter adapter = new Adapter(this, this, SettingsActivity.AlgorithmList);
            listView.setAdapter((ListAdapter) adapter);
            AlertDialog show = builder.setView(inflate).show();
            this.ListDialog = show;
            adapter.setDia(show);
        }

        private void SortDialog(String[] strArr) {
            int i;
            DragListView dragListView = new DragListView(this.context);
            dragListView.setScrollBarSize(0);
            dragListView.setDragViewId(R.id.iv_drag_handle);
            ArrayList<String> arrayList = new ArrayList<>();
            for (String str : strArr) {
                arrayList.add(str);
            }
            DragAdapter dragAdapter = new DragAdapter(this.context, arrayList);
            this.dragAdapter = dragAdapter;
            dragListView.setAdapter((ListAdapter) dragAdapter);
            LinearLayout linearLayout = new LinearLayout(this.context);
            linearLayout.setOrientation(1);
            if (strArr.length > 8) {
                i = this.this$0.getResources().getDisplayMetrics().heightPixels / 2;
            } else {
                i = -2;
            }
            dragListView.setLayoutParams(new LinearLayout.LayoutParams(-1, i));
            linearLayout.addView(dragListView);
            this.SortDialog = new AlertDialog.Builder(this.context, R.style.theme_dialog_alert).setTitle("排序").setView(linearLayout).setPositiveButton("确定", this).setNeutralButton("重置", this).show();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void FunctionDialog() {
            AlertDialog.Builder builder = new AlertDialog.Builder(this.context, android.R.style.Theme_DeviceDefault_Light_Dialog_Alert);
            View inflate = LayoutInflater.from(this.context).inflate(R.drawable.dialog_list, (ViewGroup) null);
            ((TextView) inflate.findViewById(R.id.tv_dialog_title)).setText("功能排序");
            ListView listView = (ListView) inflate.findViewById(R.id.list_dialog);
            Adapter adapter = new Adapter(this, this, new String[]{"算法", "数据", "文件"});
            listView.setAdapter((ListAdapter) adapter);
            AlertDialog show = builder.setView(inflate).show();
            this.functiondia = show;
            adapter.setDia(show);
        }

        private void FunctionDialog(String[] strArr) {
            int i;
            DragListView dragListView = new DragListView(this.context);
            dragListView.setScrollBarSize(0);
            dragListView.setDragViewId(R.id.iv_drag_handle);
            ArrayList<String> arrayList = new ArrayList<>();
            for (String str : strArr) {
                arrayList.add(str);
            }
            DragAdapter dragAdapter = new DragAdapter(this.context, arrayList);
            this.dragAdapter2 = dragAdapter;
            dragListView.setAdapter((ListAdapter) dragAdapter);
            LinearLayout linearLayout = new LinearLayout(this.context);
            linearLayout.setOrientation(1);
            if (strArr.length > 8) {
                i = this.this$0.getResources().getDisplayMetrics().heightPixels / 2;
            } else {
                i = -2;
            }
            dragListView.setLayoutParams(new LinearLayout.LayoutParams(-1, i));
            linearLayout.addView(dragListView);
            this.functiondia2 = new AlertDialog.Builder(this.context, R.style.theme_dialog_alert).setTitle("排序").setView(linearLayout).setPositiveButton("确定", this).setNeutralButton("重置", this).show();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void ColorDialog() {
            AlertDialog.Builder builder = new AlertDialog.Builder(this.context, android.R.style.Theme_DeviceDefault_Light_Dialog_Alert);
            this.Color = this.this$0.ColorName;
            View inflate = LayoutInflater.from(this.context).inflate(R.drawable.dialog_list, (ViewGroup) null);
            ((TextView) inflate.findViewById(R.id.tv_dialog_title)).setText("主题");
            ListView listView = (ListView) inflate.findViewById(R.id.list_dialog);
            Adapter adapter = new Adapter(this, this, this.Color);
            listView.setAdapter((ListAdapter) adapter);
            AlertDialog show = builder.setView(inflate).show();
            this.colordialog = show;
            adapter.setDia(show);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void EditLength() {
            int i;
            int i2;
            AlertDialog.Builder builder = new AlertDialog.Builder(this.context, R.style.theme_dialog_alert);
            if (this.this$0.NightMode) {
                i = -1;
                i2 = -7303024;
            } else {
                i = -16777216;
                i2 = -10066330;
            }
            EditText editText = new EditText(this.context);
            editText.setTextColor(i);
            editText.setInputType(2);
            editText.setFilters(new InputFilter[]{new InputFilter.LengthFilter(2)});
            editText.setHint("默认值：12");
            editText.setText(String.valueOf(this.context.SP.getInt("EditLines", 12)));
            editText.setHintTextColor(i2);
            this.EditHeightEditText = editText;
            this.EditHeightDialog = builder.setTitle("设置高度").setMessage("在部分机型中可能存在布局不适配问题，会因为输入框过高问题导致其它布局被压畸形，在此设置用户可以更改EditText的MinLength和MaxLength的值，根据自己的情况修改达到合适的值").setView(editText).setPositiveButton("确定", this).show();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void RemoveSPDialog() {
            int i;
            int i2;
            AlertDialog.Builder builder = new AlertDialog.Builder(this.context, R.style.theme_dialog_alert);
            if (this.this$0.NightMode) {
                i = -1;
                i2 = -7303024;
            } else {
                i = -16777216;
                i2 = -10066330;
            }
            EditText editText = new EditText(this.context);
            editText.setTextColor(i);
            editText.setHint("Key");
            editText.setHintTextColor(i2);
            this.RemoveSPEditText = editText;
            this.RemoveSPDialog = builder.setTitle("移除键值").setMessage("非开发人员请勿操作").setView(editText).setPositiveButton("移除", this).show();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void DiyHelloDialog() {
            int i;
            int i2;
            AlertDialog.Builder builder = new AlertDialog.Builder(this.context, R.style.theme_dialog_alert);
            if (this.this$0.NightMode) {
                i = -1;
                i2 = -7303024;
            } else {
                i = -16777216;
                i2 = -10066330;
            }
            EditText editText = new EditText(this.context);
            editText.setTextColor(i);
            editText.setHint(this.this$0.SP.getString("DiyHello", "ご主人様、お帰りなさいฅ(^•ω•^)ฅ"));
            editText.setHintTextColor(i2);
            this.DiyHelloEditText = editText;
            this.DiyHelloDialog = builder.setTitle("DIY").setMessage("自定义提示语").setView(editText).setPositiveButton("确认", this).show();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void ICYDialog(int i) {
            this.ICYDialogCode = i;
            AlertDialog.Builder builder = new AlertDialog.Builder(this.context, android.R.style.Theme_DeviceDefault_Light_Dialog_Alert);
            this.ICY = new String[]{"Kemomimi", "Kemomimi2", "Nachoneko", "NekohaShizuku", "MoLi", "Guai", "DIYImage"};
            View inflate = LayoutInflater.from(this.context).inflate(R.drawable.dialog_list, (ViewGroup) null);
            ((TextView) inflate.findViewById(R.id.tv_dialog_title)).setText("Image");
            ListView listView = (ListView) inflate.findViewById(R.id.list_dialog);
            Adapter adapter = new Adapter(this, this, this.ICY);
            listView.setAdapter((ListAdapter) adapter);
            AlertDialog show = builder.setView(inflate).show();
            this.ICYdialog = show;
            adapter.setDia(show);
        }

        private void DiyImageDialog(int i) {
            int i2;
            int i3;
            this.DiyImageDialogCode = i;
            AlertDialog.Builder builder = new AlertDialog.Builder(this.context, R.style.theme_dialog_alert);
            if (this.this$0.NightMode) {
                i2 = -1;
                i3 = -7303024;
            } else {
                i2 = -16777216;
                i3 = -10066330;
            }
            EditText editText = new EditText(this.context);
            editText.setTextColor(i2);
            editText.setHint("注：图片数据请勿过大!!!");
            editText.setHintTextColor(i3);
            this.DiyImageEditText = editText;
            this.DiyImageDialog = builder.setTitle("自定义图标").setMessage("请输入你的图片路径").setView(editText).setPositiveButton("设置", this).show();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void PendantWHDialog() {
            int i;
            int i2;
            AlertDialog.Builder builder = new AlertDialog.Builder(this.context, R.style.theme_dialog_alert);
            if (this.this$0.NightMode) {
                i = -1;
                i2 = -7303024;
            } else {
                i = -16777216;
                i2 = -10066330;
            }
            EditText editText = new EditText(this.context);
            editText.setTextColor(i);
            editText.setHint("留空则重置");
            editText.setHintTextColor(i2);
            this.PendantWHEditText = editText;
            this.PendantWHDialog = builder.setTitle("设置图标宽高度").setMessage("设置ImageView控件宽度和高度的单位是px，请根据自己的情况和图片尺寸进行调整，按此格式输入：which&height(用&分割)。例子：比如设置一个宽150px高100px的，则填写：150&100").setView(editText).setPositiveButton("设置", this).show();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void FileInputStreamDialog() {
            int i;
            int i2;
            AlertDialog.Builder builder = new AlertDialog.Builder(this.context, R.style.theme_dialog_alert);
            if (this.this$0.NightMode) {
                i = -1;
                i2 = -7303024;
            } else {
                i = -16777216;
                i2 = -10066330;
            }
            EditText editText = new EditText(this.context);
            editText.setTextColor(i);
            editText.setInputType(2);
            editText.setHint("默认值：1 单位(kb)");
            editText.setHintTextColor(i2);
            this.FileInputStreamEditText = editText;
            this.FileInputStreamDialog = builder.setTitle("FileInputStream").setMessage("该设置可以更改字节输入流的缓冲区大小，简单讲就是用来控制读取文件的速度，某种程度上缓冲区越大速度也就越快，但所消耗的内存也就越多，请根据自己设备的情况修改合适的值，以免造成内存溢满！").setView(editText).setPositiveButton("确定", this).show();
        }

        public byte[] ReadByte(String str) throws IOException {
            return ReadBytes(new FileInputStream(str));
        }

        public byte[] ReadByte(File file) throws IOException {
            return ReadBytes(new FileInputStream(file));
        }

        public byte[] ReadBytes(InputStream inputStream) throws IOException {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[1024];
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

        public class Adapter extends BaseAdapter implements View.OnClickListener {
            private String[] Str;
            private AlgorithmLayout context;
            private AlertDialog dia;
            private final AlgorithmLayout this$0;

            public Adapter(AlgorithmLayout algorithmLayout, AlgorithmLayout algorithmLayout2, String[] strArr) {
                this.this$0 = algorithmLayout;
                this.context = algorithmLayout2;
                this.Str = strArr;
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
                    view = LayoutInflater.from(this.context.context).inflate(R.drawable.view_text_item, (ViewGroup) null);
                }
                ((TextView) view.findViewById(R.id.tv_text_item)).setText(this.Str[i]);
                view.setOnClickListener(this);
                view.setId(i);
                return view;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.context.onClick(this.dia, view.getId());
                this.dia.dismiss();
            }
        }
    }
}
