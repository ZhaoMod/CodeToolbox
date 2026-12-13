package com.doubihuaji.Tool.util;

import android.os.Bundle;
import android.view.View;
import com.doubihuaji.Tool.R;
import dalvik.system.DexClassLoader;
import java.io.File;
import java.lang.reflect.Method;
import java.util.Arrays;

/* loaded from: classes.dex */
public class DexActivity extends UtilActivity {
    public DexActivity() {
        setActivity(this);
    }

    @Override // com.doubihuaji.Tool.util.UtilActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setTitle("Dex");
        setButton("", "", "执行", "");
        setTextUnrestricted(true);
        setEditHint("如方法有参数按此格式写，无参则不填(\ncontext\nstring=xxx\nint=xxx\nlong=xxx\n)");
        setKEYEditText("dexPath");
        setIVEditText("Lxxx/xxx;->xxx(xxx)Ljava/lang/String;");
        setRWModeClose(true);
        DialogShow("提示", "测试版功能，只支持执行静态方法且参数只能传String,Int");
        setAllAlgorithm(new String[]{"Dex"});
        setToolImage(true, false, true, false, false);
        setCopy(true);
    }

    @Override // com.doubihuaji.Tool.util.UtilActivity
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.btn_encode /* 2131230796 */:
                new Thread(this).start();
                break;
        }
        super.onClick(view);
    }

    @Override // com.doubihuaji.Tool.util.UtilActivity
    public Object MainAlgorithm(String str) throws Exception {
        Class<?>[] clsArr;
        Object[] objArr;
        Method declaredMethod;
        String text = getText();
        boolean z = text.length() == 0;
        String trim = new String(getKEYBytes()).trim();
        String trim2 = new String(getIVBytes()).trim();
        if (!new File(trim).isFile()) {
            return "dex路径不存在或不合法";
        }
        Class<?> loadClass = new DexClassLoader(trim, null, null, getClassLoader()).loadClass(trim2.split(";")[0].substring(1).replace("/", "."));
        String substring = trim2.substring(trim2.indexOf(">") + 1, trim2.lastIndexOf("("));
        if (z) {
            clsArr = null;
            objArr = null;
        } else {
            String[] split = text.split("\n");
            clsArr = new Class<?>[split.length];
            objArr = new Object[split.length];
            for (int i = 0; i < split.length; i++) {
                String str2 = split[i];
                String lowerCase = str2.toLowerCase();
                if (lowerCase.startsWith("context")) {
                    try {
                        clsArr[i] = Class.forName("android.content.Context");
                        objArr[i] = this;
                    } catch (ClassNotFoundException e) {
                        throw new NoClassDefFoundError(e.getMessage());
                    }
                } else {
                    String substring2 = str2.substring(str2.indexOf("=") + 1);
                    if (lowerCase.startsWith("string=")) {
                        try {
                            clsArr[i] = Class.forName("java.lang.String");
                            objArr[i] = substring2;
                        } catch (ClassNotFoundException e2) {
                            throw new NoClassDefFoundError(e2.getMessage());
                        }
                    } else if (lowerCase.startsWith("long=")) {
                        clsArr[i] = Long.TYPE;
                        objArr[i] = Long.valueOf(substring2);
                    } else if (lowerCase.startsWith("int=")) {
                        clsArr[i] = Integer.TYPE;
                        objArr[i] = Integer.valueOf(substring2);
                    } else if (lowerCase.startsWith("file=")) {
                        try {
                            clsArr[i] = Class.forName("java.io.File");
                            objArr[i] = new File(substring2);
                        } catch (ClassNotFoundException e3) {
                            throw new NoClassDefFoundError(e3.getMessage());
                        }
                    } else {
                        continue;
                    }
                }
            }
        }
        if (z) {
            declaredMethod = loadClass.getDeclaredMethod(substring, new Class<?>[0]);
        } else {
            declaredMethod = loadClass.getDeclaredMethod(substring, clsArr);
        }
        declaredMethod.setAccessible(true);
        if (z) {
            return Str(declaredMethod.invoke(null, new Object[0]));
        }
        return Str(declaredMethod.invoke(null, objArr));
    }

    private Object Str(Object obj) {
        if (obj == null) {
            return "null";
        }
        Class<?> cls = obj.getClass();
        try {
            if (cls == Class.forName("java.lang.Integer")) {
                return String.valueOf((Integer) obj);
            }
            try {
                if (cls == Class.forName("java.lang.Long")) {
                    return String.valueOf((Long) obj);
                }
                try {
                    if (cls == Class.forName("[B")) {
                        return Arrays.toString((byte[]) obj);
                    }
                    return obj;
                } catch (ClassNotFoundException e) {
                    throw new NoClassDefFoundError(e.getMessage());
                }
            } catch (ClassNotFoundException e2) {
                throw new NoClassDefFoundError(e2.getMessage());
            }
        } catch (ClassNotFoundException e3) {
            throw new NoClassDefFoundError(e3.getMessage());
        }
    }
}
