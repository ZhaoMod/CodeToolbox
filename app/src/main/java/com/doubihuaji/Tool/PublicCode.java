package com.doubihuaji.Tool;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.Calendar;
import java.util.HashMap;

/* loaded from: classes.dex */
public class PublicCode {
    private static HashMap<String, Integer> Image;
    public static Bitmap ImageData;
    public static String ImageIndex;
    public static boolean Pro;

    static {
        HashMap<String, Integer> hashMap = new HashMap<>();
        hashMap.put("Kemomimi", Integer.valueOf(R.drawable.img_avatar_kemomimi));
        hashMap.put("Kemomimi2", Integer.valueOf(R.drawable.img_avatar_kemomimi_2));
        hashMap.put("Nachoneko", Integer.valueOf(R.drawable.img_avatar_nachoneko));
        hashMap.put("NekohaShizuku", Integer.valueOf(R.drawable.img_avatar_nekoha_shizuku));
        hashMap.put("MoLi", Integer.valueOf(R.drawable.img_avatar_moli));
        hashMap.put("Guai", Integer.valueOf(R.drawable.img_avatar_guai));
        hashMap.put("DIYImage", Integer.valueOf(-2));
        Image = hashMap;
    }

    @SuppressWarnings("deprecation")
    public static void Toast(Context context, String str) {
        Toast toast = new Toast(context);
        View inflate = LayoutInflater.from(context).inflate(R.drawable.view_custom_toast, (ViewGroup) null);
        if (Pro) {
            ImageView imageView = (ImageView) inflate.findViewById(R.id.iv_toast_avatar);
            int intValue = Image.get(ImageIndex).intValue();
            if (intValue != -2) {
                imageView.setImageResource(intValue);
            } else {
                imageView.setImageBitmap(ImageData);
            }
        }
        ((TextView) inflate.findViewById(R.id.tv_toast_message)).setText(str);
        toast.setView(inflate);
        toast.setDuration(0);
        toast.setGravity(80, 0, 100);
        toast.show();
    }

    public static String getBug(Exception exc) {
        StringWriter stringWriter = new StringWriter();
        exc.printStackTrace(new PrintWriter(stringWriter));
        return stringWriter.getBuffer().toString();
    }

    public static boolean Theme(Activity activity) {
        boolean z = false;
        SharedPreferences sharedPreferences = activity.getSharedPreferences("Util", 0);
        if (sharedPreferences.getBoolean("AutoNightMode", false)) {
            int i = Calendar.getInstance().get(11);
            if (i < 7 || i > 18) {
                z = true;
            }
        } else {
            z = sharedPreferences.getBoolean("NightMode", false);
        }
        String string = sharedPreferences.getString("ThemeColor", "默认");
        boolean equals = string.equals("默认");
        int i2 = R.style.theme_default;
        if (!equals) {
            if (!string.equals("橙色")) {
                if (!string.equals("淡蓝色")) {
                    if (!string.equals("粉色")) {
                        if (!string.equals("蓝色")) {
                            if (!string.equals("绿色")) {
                                if (string.equals("远峰蓝(Pro Max)")) {
                                    i2 = !z ? R.style.theme_far_peak_blue : R.style.theme_far_peak_blue_night;
                                }
                            } else {
                                i2 = !z ? R.style.theme_green : R.style.theme_green_night;
                            }
                        } else {
                            i2 = !z ? R.style.theme_blue : R.style.theme_blue_night;
                        }
                    } else {
                        i2 = !z ? R.style.theme_pink : R.style.theme_pink_night;
                    }
                } else {
                    i2 = !z ? R.style.theme_light_blue : R.style.theme_light_blue_night;
                }
            } else {
                i2 = !z ? R.style.theme_orange : R.style.theme_orange_night;
            }
        } else if (z) {
            i2 = R.style.theme_default_night;
        }
        activity.setTheme(i2);
        return z;
    }
}
