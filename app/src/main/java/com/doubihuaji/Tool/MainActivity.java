package com.doubihuaji.Tool;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.BitmapFactory;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Base64;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.TranslateAnimation;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.doubihuaji.Tool.util.HandlerMessage;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class MainActivity extends Activity implements AdapterView.OnItemClickListener, Runnable, DialogInterface.OnClickListener, View.OnTouchListener {
    public static Object[][] List = null;
    private static MediaPlayer Music = null;
    private static final boolean NoUpDate = true;
    public static String Version;
    public static Activity activity;
    private static Object[] list = {"B", "BASE", "Base算法系列编码", "com.doubihuaji.Tool.util.BaseActivity", "C", "Code", "Byte,Url,Unicode转码", "com.doubihuaji.Tool.util.CodeActivity", "A", "AES", "AES算法加解密", "com.doubihuaji.Tool.util.AesActivity", "D", "DES", "DES算法加解密", "com.doubihuaji.Tool.util.DesActivity", "R", "RC4", "RC4算法加解密", "com.doubihuaji.Tool.util.Rc4Activity", "R", "RSA", "RSA算法加解密", "com.doubihuaji.Tool.util.RsaActivity", "H", "Hash", "Hash算法系列加密", "com.doubihuaji.Tool.util.HashActivity"};
    private static Object[] list2 = {Integer.valueOf(R.drawable.ic_jian_fan), "简繁体转换", "简体与繁体互转", "com.doubihuaji.Tool.util.JfActivity", Integer.valueOf(R.drawable.ic_case_convert), "大小写转换", "大写与小写互转", "com.doubihuaji.Tool.util.DxxActivity", Integer.valueOf(R.drawable.ic_reverse), "Reverse", "字符串反转", "com.doubihuaji.Tool.util.FzActivity", Integer.valueOf(R.drawable.ic_replace), "Replace", "替换文本内容", "com.doubihuaji.Tool.util.ReplaceActivity", Integer.valueOf(R.drawable.ic_time_date), "TimeToDate", "时间戳与日期互转", "com.doubihuaji.Tool.util.TimeActivity", "φ", "StrToAscii", "字符串与ASCII互转", "com.doubihuaji.Tool.util.AsciiActivity", Integer.valueOf(R.drawable.ic_regex), "SmaliToRegex", "Smali转正则表达", "com.doubihuaji.Tool.util.RegexActivity", "d.f", "FloatToHex", "浮点数与进制互转", "com.doubihuaji.Tool.util.FloatActivity", "Str.", "StrToHex", "字符串与进制互转", "com.doubihuaji.Tool.util.HexStrActivity", Integer.valueOf(R.drawable.ic_hex), "HEX", "进制互转", "com.doubihuaji.Tool.util.HexActivity", Integer.valueOf(R.drawable.ic_arm_hex), "ArmHextoHex", "Arm十六进制与反十六进制互转", "com.doubihuaji.Tool.util.ArmHexActivity"};
    private static Object[] list3;
    private static MainHandler mHandler;
    private int Code;
    private AlertDialog Diydialog;
    private boolean Night;
    private SharedPreferences SP;
    private SharedPreferences.Editor SP2;

    private float X;
    private int direction = 1;
    private ImageView image;
    private ImageView image2;
    private ImageView image3;

    private long onKeyDown;
    private int position;
    private int slide;

    static {
        Object[] objArr = {Integer.valueOf(R.drawable.ic_crc32), "CRC32", "篡改文件CRC", "com.doubihuaji.Tool.util.CrcActivity", Integer.valueOf(R.drawable.ic_file_byte), "FileByte", "文件字节对比", "com.doubihuaji.Tool.util.FileByteActivity", Integer.valueOf(R.drawable.ic_dex_loader), "DexLoader", "动态加载dex代码", "com.doubihuaji.Tool.util.DexActivity", Integer.valueOf(R.drawable.ic_apk_encrypt), "APK Encryption", "Dex完整性加固", "com.doubihuaji.Tool.util.StubActivity", Integer.valueOf(R.drawable.ic_apk_decrypt), "APK Decryption", "SuiFeng与Arm加固静态脱壳", "com.doubihuaji.Tool.util.JgActivity", Integer.valueOf(R.drawable.ic_dex_fix), "Dex Fix", "修理dex文件", "com.doubihuaji.Tool.util.FixActivity"};
        list3 = objArr;
        List = new Object[][]{list, list2, objArr};
    }

    public MainActivity() {
        mHandler = new MainHandler(this, this);
    }

    public MainActivity(int i) {
        this.Code = i;
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        activity = this;
        SharedPreferences sharedPreferences = getSharedPreferences("Util", 0);
        this.SP = sharedPreferences;
        this.SP2 = sharedPreferences.edit();
        requestWindowFeature(1);
        Theme();
        setContentView(R.layout.activity_main);
        checkCrashLog();
        this.image = (ImageView) findViewById(R.id.iv_tab_algorithm);
        this.image2 = (ImageView) findViewById(R.id.iv_tab_data);
        this.image3 = (ImageView) findViewById(R.id.iv_tab_file);
        setimage(NoUpDate, false, false);
        setView(list);
        UpDate();
        PublicCode.Pro = this.SP.getBoolean("ICYToast", false);
        String string = this.SP.getString("DiyIamgeToast", "Kemomimi");
        PublicCode.ImageIndex = string;
        if (PublicCode.ImageData == null && string.equals("DIYImage")) {
            byte[] decode = Base64.decode(this.SP.getString("DiyIamgeData", null), 0);
            PublicCode.ImageData = BitmapFactory.decodeByteArray(decode, 0, decode.length);
        }
        if (this.SP.getBoolean("Cat", false)) {
            try {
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
            } catch (IOException e) {
            }
        }
        if (this.SP.getBoolean("Hello", false)) {
            PublicCode.Toast(this, this.SP.getString("DiyHello", "ご主人様、お帰りなさいฅ(^•ω•^)ฅ"));
        }
    }

    public void UpDate() {
    }

    private void checkCrashLog() {
        final java.io.File crashFile = new java.io.File(getFilesDir(), "crash.log");
        if (!crashFile.exists()) {
            return;
        }
        try {
            java.io.FileInputStream fileInputStream = new java.io.FileInputStream(crashFile);
            byte[] buffer = new byte[(int) crashFile.length()];
            fileInputStream.read(buffer);
            fileInputStream.close();
            crashFile.delete();
            final String crashLog = new String(buffer, "UTF-8");
            TextView textView = new TextView(this);
            textView.setText(crashLog);
            textView.setTextIsSelectable(true);
            textView.setTextSize(10.0f);
            int padding = (int) (16.0f * getResources().getDisplayMetrics().density);
            textView.setPadding(padding, padding, padding, padding);
            android.widget.ScrollView scrollView = new android.widget.ScrollView(this);
            scrollView.addView(textView);
            new AlertDialog.Builder(this, R.style.theme_dialog_alert).setTitle("上次崩溃日志").setView(scrollView).setPositiveButton("复制", new DialogInterface.OnClickListener() {
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i) {
                    ((ClipboardManager) getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText(null, crashLog));
                    PublicCode.Toast(MainActivity.this, "已复制崩溃日志");
                }
            }).setNegativeButton("关闭", (DialogInterface.OnClickListener) null).show();
        } catch (Exception e) {
        }
    }

    private void Theme() {
        this.Night = PublicCode.Theme(this);
    }

    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.iv_settings /* 2131230720 */:
                try {
                    Jump(Class.forName("com.doubihuaji.Tool.SettingsActivity"));
                    return;
                } catch (ClassNotFoundException e) {
                    throw new NoClassDefFoundError(e.getMessage());
                }
            case R.id.iv_about /* 2131230721 */:
                try {
                    Jump(Class.forName("com.doubihuaji.Tool.WeiActivity"));
                    return;
                } catch (ClassNotFoundException e2) {
                    throw new NoClassDefFoundError(e2.getMessage());
                }
            case R.id.layout_tab_algorithm /* 2131230723 */:
                if (this.position != 0) {
                    TabDirection(0);
                    setimage(NoUpDate, false, false);
                    this.position = 0;
                    setView(getData(0));
                    return;
                }
                return;
            case R.id.layout_tab_data /* 2131230725 */:
                if (this.position != 1) {
                    TabDirection(1);
                    setimage(false, NoUpDate, false);
                    this.position = 1;
                    setView(getData(1));
                    return;
                }
                return;
            case R.id.layout_tab_file /* 2131230727 */:
                if (this.position != 2) {
                    TabDirection(2);
                    setimage(false, false, NoUpDate);
                    this.position = 2;
                    setView(getData(2));
                    return;
                }
                return;
            case R.id.row_permission_storage /* 2131230853 */:
                requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 1);
                return;
            default:
                return;
        }
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i == 4) {
            long currentTimeMillis = System.currentTimeMillis();
            if (currentTimeMillis - this.onKeyDown < 500) {
                finish();
                return NoUpDate;
            }
            this.onKeyDown = currentTimeMillis;
            PublicCode.Toast(this, "再按一下退出");
        }
        return NoUpDate;
    }

    private void TabDirection(int i) {
        int i2 = this.position;
        if (i == i2) {
            return;
        }
        if (i > i2) {
            this.direction = 0;
        } else {
            this.direction = 1;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00b4, code lost:
    
        return false;
     */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouch(View view, MotionEvent motionEvent) {
        switch (motionEvent.getAction()) {
            case 0:
                this.X = motionEvent.getX();
                this.slide = 0;
                break;
            case HandlerMessage.ToastShow /* 1 */:
                float f = 250;
                float x = motionEvent.getX() - f;
                float x2 = motionEvent.getX() + f;
                float f2 = this.X;
                if ((f2 < x || f2 > x2) && this.slide >= 4) {
                    int i = this.position;
                    if (f2 > x) {
                        if (i != 2) {
                            this.position = i + 1;
                        }
                        this.direction = 0;
                    } else {
                        if (i != 0) {
                            this.position = i - 1;
                        }
                        this.direction = 1;
                    }
                    if (i != this.position) {
                        Boolean[] boolArr = new Boolean[3];
                        boolArr[0] = Boolean.valueOf(false);
                        boolArr[1] = Boolean.valueOf(false);
                        boolArr[2] = Boolean.valueOf(false);
                        boolArr[this.position] = Boolean.valueOf(NoUpDate);
                        setimage(boolArr[0].booleanValue(), boolArr[1].booleanValue(), boolArr[2].booleanValue());
                        setView(getData(this.position));
                        break;
                    }
                }
                break;
            case 2:
                int round = Math.round(this.X - motionEvent.getX());
                if ((round > 0 && round > 50) || (round < 0 && round < -50)) {
                    this.slide++;
                    break;
                }
                break;
        }
        return false;
    }

    @Override // android.app.Activity
    protected void onRestart() {
        super.onRestart();
    }

    @Override // java.lang.Runnable
    @SuppressWarnings("deprecation")
    public void run() {
        Message obtainMessage = mHandler.obtainMessage();
        try {
            if (this.Code == 1) {
                String str = activity.getPackageManager().getPackageInfo(activity.getPackageName(), 64).versionName;
                Version = str;
                if (((MainActivity) activity).SP.getBoolean(new StringBuffer().append("UpDate").append(str).toString(), false)) {
                    return;
                }
                Matcher matcher = Pattern.compile("【.*】").matcher(new Http("https://sharechain.qq.com/08ca4ec94bcca3bd7673e66be501e58a").get().Connection().Response().getResponseText());
                if (matcher.find()) {
                    String group = matcher.group();
                    String substring = group.substring(1, group.length() - 1);
                    String[] split = substring.split("【");
                    if (split.length != 1) {
                        substring = split[1];
                    }
                    JSONObject jSONObject = new JSONObject(new String(Base64.decode(substring, 0)));
                    if (jSONObject.getString("Version").equals(str)) {
                        return;
                    }
                    Object[] objArr = {jSONObject.getString("Title"), jSONObject.getString("Content"), jSONObject.getString("Button"), jSONObject.getString("Button2"), jSONObject.getString("Button3"), Boolean.valueOf(jSONObject.getBoolean("Force")), jSONObject.getString("Url"), Boolean.valueOf(jSONObject.getBoolean("Show"))};
                    obtainMessage.what = 0;
                    obtainMessage.obj = objArr;
                    mHandler.sendMessage(obtainMessage);
                }
            }
        } catch (Exception e) {
            obtainMessage.what = 1;
            obtainMessage.obj = "致命错误";
            mHandler.sendMessage(obtainMessage);
        }
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        if (mHandler.UpDateDialog == dialogInterface) {
            switch (i) {
                case -3:
                    this.SP2.putBoolean(new StringBuffer().append("UpDate").append(Version).toString(), NoUpDate).apply();
                    break;
                case -1:
                    Uri parse = Uri.parse(mHandler.getUrl());
                    Intent intent = new Intent();
                    intent.setAction("android.intent.action.VIEW");
                    intent.setData(parse);
                    startActivity(intent);
                    break;
            }
        }
    }

    @Override // android.app.Activity
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i, strArr, iArr);
        if (i == 1) {
            switch (iArr[0]) {
                case -1:
                    PublicCode.Toast(this, "授权失败");
                    break;
                case 0:
                    PublicCode.Toast(this, "授权成功,正在退出...");
                    this.Diydialog.dismiss();
                    activity.finish();
                    break;
            }
        }
    }

    public class MainHandler extends Handler {
        public AlertDialog UpDateDialog;
        private Context context;
        private final MainActivity this$0;
        private String url;

        public MainHandler(MainActivity mainActivity, Context context) {
            super(Looper.getMainLooper());
            this.this$0 = mainActivity;
            this.context = context;
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            switch (message.what) {
                case 0:
                    Object[] objArr = (Object[]) message.obj;
                    if (((Boolean) objArr[7]).booleanValue()) {
                        DialogInterface.OnClickListener onClickListener = (DialogInterface.OnClickListener) this.context;
                        AlertDialog.Builder builder = new AlertDialog.Builder(this.context, R.style.theme_dialog_alert);
                        builder.setTitle((String) objArr[0]).setMessage((String) objArr[1]).setCancelable(false).setPositiveButton((String) objArr[4], onClickListener);
                        if (!((Boolean) objArr[5]).booleanValue()) {
                            builder.setNeutralButton((String) objArr[2], onClickListener).setNegativeButton((String) objArr[3], onClickListener);
                        }
                        this.UpDateDialog = builder.show();
                        setUrl((String) objArr[6]);
                        break;
                    }
                    break;
                case HandlerMessage.ToastShow /* 1 */:
                    PublicCode.Toast(this.context, (String) message.obj);
                    break;
            }
        }

        public String getUrl() {
            return this.url;
        }

        private void setUrl(String str) {
            this.url = str;
        }
    }

    private void DiyDialog(int i) {
        this.Diydialog = new AlertDialog.Builder(this, R.style.theme_dialog_alert).setView(i).show();
    }

    private void setView(Object[] objArr) {
        String string = this.SP.getString(new StringBuffer().append("FunctionList").append(this.position).toString(), null);
        if (string != null) {
            try {
                StringBuffer stringBuffer = new StringBuffer(string);
                StringBuffer stringBuffer2 = new StringBuffer();
                String[] split = string.split("-");
                List<String> asList = Arrays.asList(split);
                List<Object> asList2 = Arrays.asList(objArr);
                if (split.length > objArr.length / 4) {
                    for (String str : split) {
                        if (asList2.indexOf(str) != -1) {
                            stringBuffer2.append(str).append("-");
                        }
                    }
                    String stringBuffer3 = stringBuffer2.toString();
                    String substring = stringBuffer3.substring(0, stringBuffer3.length() - 1);
                    String[] split2 = substring.split("-");
                    StringBuffer stringBuffer4 = new StringBuffer(substring);
                    this.SP2.putString(new StringBuffer().append("FunctionList").append(this.position).toString(), substring).apply();
                    split = split2;
                    stringBuffer = stringBuffer4;
                }
                if (split.length < objArr.length / 4) {
                    for (int i = 0; i < objArr.length / 4; i++) {
                        int i2 = i * 4;
                        String str2 = (String) objArr[i2 == 0 ? 1 : i2 + 1];
                        if (asList.indexOf(str2) == -1) {
                            stringBuffer.append("-").append(str2);
                        }
                    }
                    split = stringBuffer.toString().split("-");
                    this.SP2.putString(new StringBuffer().append("FunctionList").append(this.position).toString(), stringBuffer.toString()).apply();
                }
                int length = objArr.length;
                Object[] objArr2 = new Object[length];
                int i3 = 0;
                for (int i4 = 0; i4 < length / 4; i4++) {
                    int indexOf = asList2.indexOf(split[i4]) - 1;
                    for (int i5 = indexOf; i5 < indexOf + 4; i5++) {
                        objArr2[i3] = objArr[i5];
                        i3++;
                    }
                }
                try {
                    List[this.position] = objArr2;
                    objArr = objArr2;
                } catch (Exception e) {
                    objArr = objArr2;
                }
            } catch (Exception e2) {
            }
        }
        ListView listView = (ListView) findViewById(R.id.list_function);
        listView.setAdapter((ListAdapter) new Listview(this, this, objArr));
        listView.setOnItemClickListener(this);
        listView.setOnTouchListener(this);
    }

    private void setimage(boolean z, boolean z2, boolean z3) {
        this.image.setImageResource(!z ? R.drawable.ic_tab_algorithm : R.drawable.ic_tab_algorithm_selected);
        this.image2.setImageResource(!z2 ? R.drawable.ic_tab_data : R.drawable.ic_tab_data_selected);
        this.image3.setImageResource(!z3 ? R.drawable.ic_tab_file : R.drawable.ic_tab_file_selected);
    }

    public static Object[] getData(int i) {
        if (i == 0) {
            return list;
        }
        if (i == 1) {
            return list2;
        }
        if (i == 2) {
            return list3;
        }
        return null;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
        Object[][] objArr = List;
        int i2 = this.position;
        Object[] objArr2 = objArr[i2];
        int i3 = i * 4;
        int i4 = i3 != 0 ? 4 + i3 : 4;
        if (i2 == 2) {
            try {
                if (activity.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                    DiyDialog(R.drawable.view_permission_panel);
                    return;
                }
            } catch (Exception e) {
                PublicCode.Toast(this, "失败了");
                return;
            }
        }
        try {
            startActivity(new Intent(this, Class.forName((String) objArr2[i4 - 1])));
        } catch (Exception e) {
            PublicCode.Toast(this, "失败了");
        }
    }

    private void Jump(Class<?> cls) {
        startActivity(new Intent(this, cls));
    }

    public class Listview extends BaseAdapter {
        private Object[] array;
        private Context context;
        private int length;
        private final MainActivity this$0;

        public Listview(MainActivity mainActivity, Context context, Object[] objArr) {
            this.this$0 = mainActivity;
            this.context = context;
            this.array = objArr;
            this.length = objArr.length / 4;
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
            TextView textView;
            TextView textView2;
            ImageView imageView;
            TextView textView3;
            if (view == null) {
                view = LayoutInflater.from(this.context).inflate(R.layout.item_function, (ViewGroup) null);
                textView3 = (TextView) view.findViewById(R.id.tv_function_icon_text);
                imageView = (ImageView) view.findViewById(R.id.iv_function_icon);
                textView = (TextView) view.findViewById(R.id.tv_function_name);
                textView2 = (TextView) view.findViewById(R.id.tv_function_desc);
                ViewHolder viewHolder = new ViewHolder(this);
                viewHolder.Name = textView;
                viewHolder.Name2 = textView2;
                viewHolder.Icon = textView3;
                viewHolder.Icon2 = imageView;
                view.setTag(viewHolder);
            } else {
                ViewHolder viewHolder2 = (ViewHolder) view.getTag();
                textView = viewHolder2.Name;
                textView2 = viewHolder2.Name2;
                TextView textView4 = viewHolder2.Icon;
                imageView = viewHolder2.Icon2;
                textView3 = textView4;
            }
            Object[] objArr = this.array;
            int i2 = i * 4;
            int i3 = ((i2 != 0 ? 4 + i2 : 4) - 1) - 1;
            String str = (String) objArr[i3];
            int i4 = i3 - 1;
            String str2 = (String) objArr[i4];
            Object obj = objArr[i4 - 1];
            try {
                if (obj.getClass() == Class.forName("java.lang.String")) {
                    textView3.setVisibility(0);
                    textView3.setText((String) obj);
                    imageView.setVisibility(8);
                } else {
                    imageView.setVisibility(0);
                    imageView.setImageResource(((Integer) obj).intValue());
                    textView3.setVisibility(8);
                }
                textView.setText(str2);
                textView2.setText(str);
                if (this.this$0.direction == 1) {
                    ViewMove(view, -1000, 0, 500);
                } else {
                    ViewMove(view, 1000, 0, 500);
                }
                return view;
            } catch (ClassNotFoundException e) {
                throw new NoClassDefFoundError(e.getMessage());
            }
        }

        class ViewHolder {
            TextView Icon;
            ImageView Icon2;
            TextView Name;
            TextView Name2;
            private final Listview this$0;

            public ViewHolder(Listview listview) {
                this.this$0 = listview;
            }
        }

        private void ViewMove(View view, float f, float f2, long j) {
            TranslateAnimation translateAnimation = new TranslateAnimation(f, f2, 0.0f, 0.0f);
            translateAnimation.setDuration(j);
            view.startAnimation(translateAnimation);
        }
    }
}
