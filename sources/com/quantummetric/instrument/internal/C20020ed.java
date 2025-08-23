package com.quantummetric.instrument.internal;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.StateListDrawable;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.appcompat.widget.ActionBarContainer;
import androidx.compose.p019ui.node.LayoutNode;
import com.expedia.bookings.utils.Constants;
import com.expedia.flights.shared.FlightsConstants;
import com.expedia.p125lx.common.MapConstants;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.shape.C19006a;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import com.quantummetric.instrument.BuildConfig;
import com.quantummetric.instrument.QuantumMetric;
import io.ably.lib.util.AgentHeaderCreator;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.net.URLEncoder;
import java.nio.charset.Charset;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.Deflater;
import java.util.zip.DeflaterOutputStream;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p005a3.C0149a;
import yl3.C85703a;
import yl3.C85710h;
import yl3.InterfaceC85705c;

/* renamed from: com.quantummetric.instrument.internal.ed */
/* loaded from: classes11.dex */
public final class C20020ed {

    /* renamed from: a */
    public static Charset f67766a = Charset.forName("UTF-8");

    /* renamed from: b */
    private static int f67767b = 2;

    /* renamed from: com.quantummetric.instrument.internal.ed$1, reason: invalid class name */
    public class AnonymousClass1 implements Runnable {

        /* renamed from: a */
        private /* synthetic */ String f67768a;

        /* renamed from: b */
        private /* synthetic */ String f67769b;

        /* renamed from: c */
        private /* synthetic */ Context f67770c;

        public AnonymousClass1(String str, String str2, Context context) {
            this.f67768a = str;
            this.f67769b = str2;
            this.f67770c = context;
        }

        @Override // java.lang.Runnable
        public final void run() throws IOException {
            C20020ed.m57228b(this.f67768a, this.f67769b, this.f67770c);
        }
    }

    /* renamed from: com.quantummetric.instrument.internal.ed$4, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass4 {

        /* renamed from: a */
        static final /* synthetic */ int[] f67776a;

        static {
            int[] iArr = new int[GradientDrawable.Orientation.values().length];
            f67776a = iArr;
            try {
                iArr[GradientDrawable.Orientation.LEFT_RIGHT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f67776a[GradientDrawable.Orientation.BL_TR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f67776a[GradientDrawable.Orientation.BOTTOM_TOP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f67776a[GradientDrawable.Orientation.BR_TL.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f67776a[GradientDrawable.Orientation.RIGHT_LEFT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f67776a[GradientDrawable.Orientation.TR_BL.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f67776a[GradientDrawable.Orientation.TOP_BOTTOM.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f67776a[GradientDrawable.Orientation.TL_BR.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    /* renamed from: a */
    public static double m57182a(double d14) {
        return d14 * (Resources.getSystem().getDisplayMetrics().densityDpi / 160.0d);
    }

    /* renamed from: b */
    public static int m57221b() {
        try {
            return Resources.getSystem().getDisplayMetrics().heightPixels + (C19985cy.m56806a().m56829o().m56462h() ? C19994df.f67418z : 0);
        } catch (Exception unused) {
            return 1;
        }
    }

    /* renamed from: c */
    private static int m57235c(Drawable drawable, C20001dm c20001dm, C19965ce c19965ce) {
        float fFloatValue;
        int iIntValue = 0;
        try {
            Class<?> cls = drawable.getClass();
            Object objInvoke = cls.getDeclaredMethod("getColor", null).invoke(drawable, null);
            int iIntValue2 = objInvoke instanceof Integer ? ((Integer) objInvoke).intValue() : 0;
            try {
                Method declaredMethod = cls.getDeclaredMethod("getFullBorderRadius", null);
                declaredMethod.setAccessible(true);
                Object objInvoke2 = declaredMethod.invoke(drawable, null);
                if (m57231b(objInvoke2)) {
                    c19965ce.mo56318a(((Float) objInvoke2).floatValue());
                }
                try {
                    Method declaredMethod2 = cls.getDeclaredMethod("getFullBorderWidth", null);
                    declaredMethod2.setAccessible(true);
                    if (m57231b(declaredMethod2.invoke(drawable, null))) {
                        fFloatValue = (int) (((Float) r3).floatValue() / (Resources.getSystem().getDisplayMetrics().densityDpi / 160.0d));
                        if (fFloatValue == 0.0f) {
                            fFloatValue = 1.0f;
                        }
                    } else {
                        fFloatValue = 0.0f;
                    }
                    if (fFloatValue > 0.0f) {
                        try {
                            Method declaredMethod3 = cls.getDeclaredMethod("getBorderColor", Integer.TYPE);
                            declaredMethod3.setAccessible(true);
                            Object objInvoke3 = declaredMethod3.invoke(drawable, 0);
                            if (objInvoke3 instanceof Integer) {
                                iIntValue = ((Integer) objInvoke3).intValue();
                            }
                        } catch (Throwable unused) {
                        }
                    }
                } catch (Throwable unused2) {
                    fFloatValue = 0.0f;
                }
                if (fFloatValue <= 0.0f || iIntValue == 0) {
                    return iIntValue2;
                }
                c20001dm.m57010a("border", (String) Float.valueOf(fFloatValue), "px solid " + m57225b(iIntValue));
                return iIntValue2;
            } catch (Throwable unused3) {
                iIntValue = iIntValue2;
                return iIntValue;
            }
        } catch (Throwable unused4) {
        }
    }

    /* renamed from: d */
    public static float m57242d() {
        return (new SecureRandom().nextFloat() * 100.0f) + 0.0f;
    }

    /* renamed from: e */
    public static float m57247e() {
        return 160.0f / Resources.getSystem().getDisplayMetrics().densityDpi;
    }

    /* renamed from: f */
    public static int m57250f(View view) {
        if (view != null) {
            while (view.getParent() instanceof View) {
                view = (View) view.getParent();
            }
        } else {
            view = null;
        }
        if (view != null) {
            return view.hashCode();
        }
        return -1;
    }

    /* renamed from: g */
    public static String m57253g(String str) {
        return m57243d(str, C19985cy.m56806a().m56826l());
    }

    /* renamed from: h */
    public static int m57256h(View view) {
        if (view == null) {
            return -1;
        }
        ViewParent parent = view.getParent();
        if (!(parent instanceof ViewGroup) || parent.getParent() == null) {
            return -1;
        }
        return ((ViewGroup) parent).indexOfChild(view);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0032, code lost:
    
        r3.setAccessible(true);
        r6 = (android.graphics.drawable.Drawable) r3.get(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x003c, code lost:
    
        if (r6 == null) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x003e, code lost:
    
        return r6;
     */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static android.graphics.drawable.Drawable m57258i(android.view.View r6) {
        /*
            android.graphics.drawable.Drawable r0 = r6.getBackground()
            java.util.List<java.lang.String> r1 = com.quantummetric.instrument.internal.C19973cm.f67154j     // Catch: java.lang.Throwable -> L42
            int r1 = r1.size()     // Catch: java.lang.Throwable -> L42
            if (r1 <= 0) goto L42
            java.util.List<java.lang.String> r1 = com.quantummetric.instrument.internal.C19973cm.f67154j     // Catch: java.lang.Throwable -> L42
            java.lang.Class r6 = r6.getClass()     // Catch: java.lang.Throwable -> L42
            java.lang.String r6 = r6.getSimpleName()     // Catch: java.lang.Throwable -> L42
            boolean r6 = r1.contains(r6)     // Catch: java.lang.Throwable -> L42
            if (r6 == 0) goto L42
            java.lang.Class r6 = r0.getClass()     // Catch: java.lang.Throwable -> L42
            java.lang.reflect.Field[] r6 = r6.getDeclaredFields()     // Catch: java.lang.Throwable -> L42
            int r1 = r6.length     // Catch: java.lang.Throwable -> L42
            r2 = 0
        L26:
            if (r2 >= r1) goto L42
            r3 = r6[r2]     // Catch: java.lang.Throwable -> L42
            java.lang.Class r4 = r3.getType()     // Catch: java.lang.Throwable -> L42
            java.lang.Class<android.graphics.drawable.Drawable> r5 = android.graphics.drawable.Drawable.class
            if (r4 != r5) goto L3f
            r6 = 1
            r3.setAccessible(r6)     // Catch: java.lang.Throwable -> L42
            java.lang.Object r6 = r3.get(r0)     // Catch: java.lang.Throwable -> L42
            android.graphics.drawable.Drawable r6 = (android.graphics.drawable.Drawable) r6     // Catch: java.lang.Throwable -> L42
            if (r6 == 0) goto L42
            return r6
        L3f:
            int r2 = r2 + 1
            goto L26
        L42:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.quantummetric.instrument.internal.C20020ed.m57258i(android.view.View):android.graphics.drawable.Drawable");
    }

    /* renamed from: j */
    public static String m57260j(String str) {
        return (Constants.HTTPS_PREFIX + C19985cy.m56806a().m56827m().m56881m() + AgentHeaderCreator.AGENT_DIVIDER + str).replace("!", "");
    }

    /* renamed from: k */
    public static String m57261k(String str) {
        if (str == null) {
            return str;
        }
        int length = str.length() - 1;
        return (str.length() > 1 && str.charAt(0) == '[' && str.charAt(length) == ']') ? str.substring(1, length) : str;
    }

    /* renamed from: a */
    public static double m57183a(double d14, double d15, double d16) {
        return (d16 / d15) * d14;
    }

    /* renamed from: b */
    public static int m57222b(double d14) {
        return (int) (d14 / (Resources.getSystem().getDisplayMetrics().densityDpi / 160.0d));
    }

    /* renamed from: c */
    public static Activity m57236c(View view) {
        for (Context context = view.getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
            if (context instanceof Activity) {
                return (Activity) context;
            }
        }
        return null;
    }

    /* renamed from: d */
    private static String m57243d(String str, Context context) {
        if (context != null && str != null) {
            try {
                if (str.trim().length() != 0) {
                    return m57197a(context.getFileStreamPath(str));
                }
            } catch (Exception unused) {
            }
        }
        return "";
    }

    /* renamed from: e */
    public static View m57248e(View view) {
        if (view == null) {
            return null;
        }
        while (view.getParent() instanceof View) {
            view = (View) view.getParent();
        }
        return view;
    }

    /* renamed from: f */
    public static String m57251f() {
        return UUID.randomUUID().toString().replace(FlightsConstants.MINUS_OPERATOR, "");
    }

    /* renamed from: g */
    public static boolean m57254g() {
        ConnectivityManager connectivityManager;
        NetworkInfo activeNetworkInfo;
        try {
            Context contextM56826l = C19985cy.m56806a().m56826l();
            if (contextM56826l == null || !m57210a(contextM56826l, "android.permission.ACCESS_NETWORK_STATE") || (connectivityManager = (ConnectivityManager) contextM56826l.getSystemService("connectivity")) == null || (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) == null) {
                return true;
            }
            return activeNetworkInfo.getType() == 1;
        } catch (Throwable unused) {
            return true;
        }
    }

    /* renamed from: h */
    public static String m57257h(String str) {
        if (str == null || str.trim().length() == 0) {
            return "";
        }
        String[] strArrSplit = str.split("[ \n]");
        StringBuilder sb4 = new StringBuilder();
        for (int i14 = 0; i14 < strArrSplit.length; i14++) {
            if (i14 > 0) {
                sb4.append(str.charAt(sb4.length()));
            }
            char[] cArr = new char[strArrSplit[i14].length()];
            Arrays.fill(cArr, '*');
            sb4.append(new String(cArr));
        }
        return sb4.toString();
    }

    /* renamed from: i */
    public static int[] m57259i(String str) {
        int[] iArr = new int[0];
        if (str != null) {
            try {
                if (str.trim().length() != 0) {
                    String[] strArrSplit = str.split(Pattern.quote(TypeaheadConstants.DOT_VALUE));
                    iArr = new int[strArrSplit.length];
                    for (int i14 = 0; i14 < strArrSplit.length; i14++) {
                        iArr[i14] = Integer.parseInt(strArrSplit[i14]);
                    }
                }
            } catch (Exception unused) {
            }
        }
        return iArr;
    }

    /* renamed from: a */
    public static float m57184a(float f14) {
        return f14 * Resources.getSystem().getDisplayMetrics().scaledDensity;
    }

    /* renamed from: b */
    private static int m57223b(Drawable drawable, C20001dm c20001dm, C19965ce c19965ce) {
        float height;
        ColorStateList strokeColor;
        int colorForState;
        try {
            MaterialShapeDrawable materialShapeDrawable = (MaterialShapeDrawable) drawable;
            ColorStateList colorStateListM51315x = materialShapeDrawable.m51315x();
            defaultColor = colorStateListM51315x != null ? colorStateListM51315x.getDefaultColor() : 0;
            View view = c19965ce.f67128E.get();
            if (C20029j.m57359o(view)) {
                MaterialButton materialButton = (MaterialButton) view;
                int strokeWidth = (int) (materialButton.getStrokeWidth() / (Resources.getSystem().getDisplayMetrics().densityDpi / 160.0d));
                if (strokeWidth > 0 && (strokeColor = materialButton.getStrokeColor()) != null && (colorForState = strokeColor.getColorForState(new int[]{R.attr.state_enabled}, strokeColor.getDefaultColor())) != 0) {
                    c20001dm.m57010a("border", (String) Integer.valueOf(strokeWidth), "px solid " + m57225b(colorForState));
                }
                height = materialButton.getCornerRadius();
            } else {
                height = 0.0f;
            }
            C19006a c19006aM51263E = materialShapeDrawable.m51263E();
            if (height <= 0.0f && c19006aM51263E != null) {
                InterfaceC85705c interfaceC85705cM51331j = c19006aM51263E.m51331j();
                if (interfaceC85705cM51331j instanceof C85703a) {
                    height = ((C85703a) interfaceC85705cM51331j).m269159b();
                } else if (interfaceC85705cM51331j instanceof C85710h) {
                    height = view.getHeight() * ((C85710h) c19006aM51263E.m51331j()).m269170c();
                }
            }
            if (height > 0.0f) {
                c19965ce.mo56318a(height);
            }
        } catch (Throwable unused) {
        }
        return defaultColor;
    }

    /* renamed from: c */
    private static Drawable m57237c(Drawable drawable) {
        Drawable current;
        if (drawable instanceof InsetDrawable) {
            return drawable;
        }
        if (drawable instanceof LayerDrawable) {
            current = m57191a((LayerDrawable) drawable);
        } else {
            if (!(drawable instanceof StateListDrawable)) {
                return null;
            }
            current = drawable.getCurrent();
        }
        return m57237c(current);
    }

    /* renamed from: d */
    public static void m57244d(String str, String str2) throws IOException {
        Context contextM56826l = C19985cy.m56806a().m56826l();
        if (C19911ag.m56197a()) {
            C19911ag.m56199b(new AnonymousClass1(str, str2, contextM56826l));
        } else {
            m57208a(str, str2, false, contextM56826l);
        }
    }

    /* renamed from: e */
    public static boolean m57249e(String str) throws NumberFormatException {
        try {
            Integer.parseInt(str);
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    /* renamed from: f */
    public static byte[] m57252f(String str) throws IOException {
        byte[] bArr = new byte[0];
        try {
            byte[] bytes = str.getBytes("UTF-8");
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            Deflater deflater = new Deflater(9);
            DeflaterOutputStream deflaterOutputStream = new DeflaterOutputStream(byteArrayOutputStream, deflater);
            deflaterOutputStream.write(bytes);
            deflaterOutputStream.close();
            deflater.end();
            return byteArrayOutputStream.toByteArray();
        } catch (IOException unused) {
            return bArr;
        }
    }

    /* renamed from: g */
    public static boolean m57255g(View view) {
        int[] drawableState;
        if (view != null && (drawableState = view.getDrawableState()) != null) {
            for (int i14 : drawableState) {
                if (i14 == 16842913) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: a */
    public static int m57185a() {
        try {
            return Resources.getSystem().getDisplayMetrics().widthPixels + (C19985cy.m56806a().m56829o().m56462h() ? 0 : C19994df.f67418z);
        } catch (Exception unused) {
            return 1;
        }
    }

    /* renamed from: b */
    public static Rect m57224b(Drawable drawable) {
        try {
            Drawable drawableM57237c = m57237c(drawable);
            if (!C20029j.f67878a || !(drawableM57237c instanceof InsetDrawable)) {
                return null;
            }
            InsetDrawable insetDrawable = (InsetDrawable) drawableM57237c;
            if (insetDrawable.getDrawable() == null) {
                return null;
            }
            Rect rect = new Rect();
            Rect rect2 = new Rect();
            insetDrawable.getPadding(rect);
            insetDrawable.getDrawable().getPadding(rect2);
            rect.set((int) ((rect.left - rect2.left) / (Resources.getSystem().getDisplayMetrics().densityDpi / 160.0d)), (int) ((rect.top - rect2.top) / (Resources.getSystem().getDisplayMetrics().densityDpi / 160.0d)), (int) ((rect.right - rect2.right) / (Resources.getSystem().getDisplayMetrics().densityDpi / 160.0d)), (int) ((rect.bottom - rect2.bottom) / (Resources.getSystem().getDisplayMetrics().densityDpi / 160.0d)));
            return rect;
        } catch (Exception unused) {
            C20029j.f67878a = false;
            return null;
        }
    }

    /* renamed from: c */
    public static String m57238c() {
        try {
            ArrayList arrayList = new ArrayList();
            String str = Build.MANUFACTURER;
            if (str != null && str.trim().length() != 0) {
                arrayList.add(str);
            }
            String str2 = Build.MODEL;
            if (str2 != null && str2.trim().length() != 0) {
                arrayList.add(str2);
            }
            return TextUtils.join(" ", arrayList);
        } catch (Exception unused) {
            return "";
        }
    }

    /* renamed from: d */
    public static boolean m57245d(View view) {
        Object parent;
        while (view != null) {
            if (view.getVisibility() != 0 || view.getAlpha() <= 0.0f || view.getWidth() <= 0 || view.getHeight() <= 0 || (parent = view.getParent()) == null) {
                return false;
            }
            if (!(parent instanceof View)) {
                return true;
            }
            view = (View) parent;
        }
        return true;
    }

    /* renamed from: a */
    private static int m57186a(Drawable drawable, int i14, ColorStateList colorStateList) {
        if (colorStateList == null) {
            return i14;
        }
        Paint paint = (Paint) C19905aa.m56169b(drawable, "mFillPaint");
        return (paint == null || paint.getColorFilter() == null) ? colorStateList.getDefaultColor() : C19994df.f67417y;
    }

    /* renamed from: b */
    public static String m57225b(int i14) {
        int iAlpha = Color.alpha(i14);
        StringBuilder sb4 = new StringBuilder(20);
        sb4.append(iAlpha != 255 ? "rgba(" : "rgb(");
        sb4.append(Color.red(i14));
        sb4.append(",");
        sb4.append(Color.green(i14));
        sb4.append(",");
        sb4.append(Color.blue(i14));
        if (iAlpha != 255) {
            sb4.append(",");
            sb4.append(((int) (iAlpha / 2.55d)) / 100.0f);
        }
        sb4.append(")");
        return sb4.toString();
    }

    /* renamed from: c */
    public static List<String> m57239c(String str, String str2) {
        ArrayList arrayList = new ArrayList();
        try {
            Matcher matcher = Pattern.compile(str2, 2).matcher(str);
            if (matcher.find()) {
                for (int i14 = 1; i14 <= matcher.groupCount(); i14++) {
                    arrayList.add(matcher.group(i14));
                }
            }
        } catch (Exception unused) {
        }
        return arrayList;
    }

    /* renamed from: d */
    public static boolean m57246d(String str) throws NumberFormatException {
        try {
            Double.parseDouble(str);
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    /* renamed from: a */
    public static int m57187a(Drawable drawable, C20001dm c20001dm, C19965ce c19965ce) {
        int iM57223b;
        int strokeWidth;
        int color;
        int i14;
        String simpleName = drawable.getClass().getSimpleName();
        if (drawable instanceof ColorDrawable) {
            return ((ColorDrawable) drawable).getColor();
        }
        if (C20029j.m57335b(simpleName)) {
            return m57235c(drawable, c20001dm, c19965ce);
        }
        try {
            if (!(drawable instanceof GradientDrawable)) {
                if (drawable instanceof StateListDrawable) {
                    Drawable current = drawable.getCurrent();
                    if (current != null) {
                        return m57187a(current, c20001dm, c19965ce);
                    }
                } else {
                    if (simpleName.contains("ActionBarBackgroundDrawable")) {
                        try {
                            Drawable drawableM57192a = m57192a(drawable.getClass().getDeclaredField("mContainer"), drawable);
                            if (drawableM57192a != null) {
                                return m57187a(drawableM57192a, c20001dm, c19965ce);
                            }
                        } catch (Exception unused) {
                        }
                        return m57187a(m57192a(drawable.getClass().getSuperclass().getDeclaredField("mContainer"), drawable), c20001dm, c19965ce);
                    }
                    if (drawable instanceof LayerDrawable) {
                        Drawable drawableM57191a = m57191a((LayerDrawable) drawable);
                        if (drawableM57191a != null) {
                            return m57187a(drawableM57191a, c20001dm, c19965ce);
                        }
                    } else if (drawable instanceof InsetDrawable) {
                        Drawable drawable2 = ((InsetDrawable) drawable).getDrawable();
                        if (drawable2 != null) {
                            return m57187a(drawable2, c20001dm, c19965ce);
                        }
                    } else {
                        if (!(drawable instanceof ShapeDrawable)) {
                            if (!C20029j.m57342d(drawable) || (iM57223b = m57223b(drawable, c20001dm, c19965ce)) == 0) {
                                return 0;
                            }
                            return iM57223b;
                        }
                        Paint paint = ((ShapeDrawable) drawable).getPaint();
                        if (paint != null) {
                            return paint.getColor();
                        }
                    }
                }
                return 0;
            }
            GradientDrawable gradientDrawable = (GradientDrawable) drawable;
            Drawable.ConstantState constantState = gradientDrawable.getConstantState();
            if (constantState != null) {
                gradientDrawable.getConstantState().getClass();
            }
            if (constantState != null) {
                try {
                    Paint paint2 = (Paint) C19905aa.m56169b(gradientDrawable, "mStrokePaint");
                    if (paint2 != null && (strokeWidth = (int) (paint2.getStrokeWidth() / (Resources.getSystem().getDisplayMetrics().densityDpi / 160.0d))) > 0 && (color = paint2.getColor()) != 0) {
                        c20001dm.m57010a("border", (String) Integer.valueOf(strokeWidth), "px solid " + m57225b(color));
                    }
                    int shape = gradientDrawable.getShape();
                    if (shape == 2) {
                        c20001dm.m57009a("text-decoration", "line-through " + m57225b(0));
                    } else if (shape != 0) {
                        c20001dm.m57009a("border-radius", "50%");
                    } else if (gradientDrawable.getCornerRadius() <= MapConstants.DEFAULT_COORDINATE) {
                        float[] cornerRadii = gradientDrawable.getCornerRadii();
                        c19965ce.mo56333h().m57021a(new Float[]{Float.valueOf(cornerRadii[0]), Float.valueOf(cornerRadii[2]), Float.valueOf(cornerRadii[4]), Float.valueOf(cornerRadii[6])}, c19965ce);
                    }
                    c19965ce.mo56318a(gradientDrawable.getCornerRadius());
                } catch (Exception unused2) {
                }
            }
            int[] colors = gradientDrawable.getColors();
            if (colors == null) {
                return m57186a(gradientDrawable, 0, gradientDrawable.getColor());
            }
            switch (AnonymousClass4.f67776a[gradientDrawable.getOrientation().ordinal()]) {
                case 1:
                    i14 = 0;
                    break;
                case 2:
                    i14 = 45;
                    break;
                case 3:
                default:
                    i14 = 90;
                    break;
                case 4:
                    i14 = BuildConfig.VERSION_CODE;
                    break;
                case 5:
                    i14 = 180;
                    break;
                case 6:
                    i14 = 225;
                    break;
                case 7:
                    i14 = 270;
                    break;
                case 8:
                    i14 = 315;
                    break;
            }
            c20001dm.m57017a(90 - i14, colors);
            return 0;
        } catch (Exception unused3) {
            return 0;
        }
    }

    /* renamed from: b */
    public static <K, V> String m57226b(Map<K, V> map) {
        ArrayList arrayList = new ArrayList();
        try {
            for (K k14 : map.keySet()) {
                arrayList.add(k14 + ": " + map.get(k14));
            }
        } catch (Exception unused) {
        }
        return TextUtils.join("\r\n", arrayList);
    }

    /* renamed from: c */
    public static Pattern m57240c(String str) {
        try {
            return Pattern.compile(str, 2);
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:58:? A[RETURN, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int m57188a(android.view.View r11, com.quantummetric.instrument.internal.C20001dm r12, com.quantummetric.instrument.internal.C19965ce r13) {
        /*
            Method dump skipped, instructions count: 277
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.quantummetric.instrument.internal.C20020ed.m57188a(android.view.View, com.quantummetric.instrument.internal.dm, com.quantummetric.instrument.internal.ce):int");
    }

    /* renamed from: b */
    public static String m57227b(String str, String str2) {
        try {
            Matcher matcher = Pattern.compile(str2, 2).matcher(str);
            if (matcher.find()) {
                return matcher.group(matcher.groupCount());
            }
        } catch (Exception unused) {
        }
        return "";
    }

    /* renamed from: c */
    public static /* synthetic */ void m57241c(String str, Context context) {
        try {
            context.deleteFile(str);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    public static int m57189a(CharSequence charSequence) {
        if (charSequence == null || charSequence.length() == 0) {
            return 0;
        }
        String string = charSequence.toString();
        if (C19994df.f67413u) {
            string = string.toLowerCase();
        }
        int length = string.length();
        int iMin = Math.min(length, 10);
        int iCharAt = 7;
        for (int i14 = 0; i14 < iMin; i14++) {
            iCharAt = (iCharAt * 31) + string.charAt(i14);
        }
        if (length > 10) {
            iCharAt = (iCharAt * 31) + string.charAt(length - 1);
        }
        return iCharAt * length;
    }

    /* renamed from: b */
    public static void m57228b(String str, String str2, Context context) throws IOException {
        m57208a(str, str2, false, context);
    }

    /* renamed from: a */
    public static int m57190a(Pattern pattern, String str) {
        Matcher matcher = pattern.matcher(str);
        if (matcher.find()) {
            return matcher.start();
        }
        return -1;
    }

    /* renamed from: b */
    public static boolean m57229b(Rect rect) {
        int i14;
        if (rect == null) {
            return false;
        }
        int i15 = rect.right;
        int i16 = rect.top;
        return i15 == i16 && i16 == (i14 = rect.left) && i14 == rect.bottom;
    }

    /* renamed from: a */
    public static Drawable m57191a(LayerDrawable layerDrawable) {
        int numberOfLayers = layerDrawable.getNumberOfLayers();
        if (numberOfLayers <= 0) {
            return null;
        }
        Drawable drawable = layerDrawable.getDrawable(numberOfLayers - 1);
        if (drawable == null || (drawable != layerDrawable.findDrawableByLayerId(R.id.mask) && (!(drawable instanceof RippleDrawable) || numberOfLayers <= 1))) {
            return drawable;
        }
        if (numberOfLayers > 1) {
            return layerDrawable.getDrawable(numberOfLayers - 2);
        }
        return null;
    }

    /* renamed from: b */
    public static boolean m57230b(View view) {
        return view != null && view.getClass().getName().contains("com.facebook.react");
    }

    /* renamed from: a */
    private static Drawable m57192a(Field field, Drawable drawable) throws Exception {
        Drawable drawable2;
        Drawable drawable3;
        Drawable drawable4;
        if (field != null) {
            field.setAccessible(true);
            ActionBarContainer actionBarContainer = (ActionBarContainer) field.get(drawable);
            if (actionBarContainer != null) {
                Field declaredField = actionBarContainer.getClass().getDeclaredField("mBackground");
                if (declaredField != null) {
                    declaredField.setAccessible(true);
                    drawable2 = (Drawable) declaredField.get(actionBarContainer);
                } else {
                    drawable2 = null;
                }
                if (drawable2 != null) {
                    return drawable2;
                }
                Field declaredField2 = actionBarContainer.getClass().getDeclaredField("mSplitBackground");
                if (declaredField2 != null) {
                    declaredField2.setAccessible(true);
                    drawable3 = (Drawable) declaredField2.get(actionBarContainer);
                } else {
                    drawable3 = null;
                }
                if (drawable3 != null) {
                    return drawable3;
                }
                Field declaredField3 = actionBarContainer.getClass().getDeclaredField("mStackedBackground");
                if (declaredField3 != null) {
                    declaredField3.setAccessible(true);
                    drawable4 = (Drawable) declaredField3.get(actionBarContainer);
                } else {
                    drawable4 = null;
                }
                if (drawable4 != null) {
                    return drawable4;
                }
            }
        }
        return null;
    }

    /* renamed from: b */
    private static boolean m57231b(Object obj) {
        if (obj instanceof Float) {
            float fFloatValue = ((Float) obj).floatValue();
            if (!Float.isNaN(fFloatValue) && !Float.isInfinite(fFloatValue) && fFloatValue > 0.0f) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    public static View m57193a(View view, int[] iArr) {
        View childAt;
        if (iArr != null && iArr.length > 0) {
            childAt = view;
            for (int i14 : iArr) {
                if (i14 < 0) {
                    for (int i15 = 0; i14 != i15; i15--) {
                        if (childAt == null || !(childAt.getParent() instanceof View)) {
                            return null;
                        }
                        childAt = (View) childAt.getParent();
                    }
                } else if (childAt instanceof ViewGroup) {
                    childAt = ((ViewGroup) childAt).getChildAt(i14);
                }
                if (childAt == null) {
                    break;
                }
            }
        } else {
            childAt = view;
        }
        if (childAt != view) {
            return childAt;
        }
        return null;
    }

    /* renamed from: b */
    public static boolean m57232b(String str) {
        return str == null || str.trim().length() == 0;
    }

    /* renamed from: a */
    public static Object m57194a(Object obj, int[] iArr) {
        LayoutNode layoutNodeM14301q0;
        if (obj instanceof View) {
            return m57193a((View) obj, iArr);
        }
        if (C20029j.f67881d && (obj instanceof LayoutNode) && C19985cy.m56806a().m56838x()) {
            LayoutNode layoutNode = (LayoutNode) obj;
            if (iArr != null && iArr.length > 0) {
                layoutNodeM14301q0 = layoutNode;
                for (int i14 : iArr) {
                    if (i14 < 0) {
                        for (int i15 = 0; i14 != i15; i15--) {
                            C19985cy.m56806a().m56837w();
                            layoutNodeM14301q0 = layoutNodeM14301q0.m14301q0();
                            if (layoutNodeM14301q0 == null) {
                                return null;
                            }
                        }
                    } else {
                        List<LayoutNode> listM185072j = layoutNodeM14301q0.m14317x0().m185072j();
                        if (listM185072j.size() > 0) {
                            layoutNodeM14301q0 = listM185072j.get(i14);
                        }
                    }
                    if (layoutNodeM14301q0 == null) {
                        break;
                    }
                }
            } else {
                layoutNodeM14301q0 = layoutNode;
            }
            if (layoutNodeM14301q0 != layoutNode) {
                return layoutNodeM14301q0;
            }
        }
        return null;
    }

    /* renamed from: b */
    public static boolean m57233b(String str, Context context) {
        return context != null && new File(context.getFilesDir(), str).exists();
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0031  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String m57195a(android.view.View r3) throws android.content.res.Resources.NotFoundException {
        /*
            java.lang.String r0 = ""
            if (r3 == 0) goto L8a
            int r1 = r3.getId()     // Catch: java.lang.Exception -> L8a
            r2 = -1
            if (r1 == r2) goto L32
            android.content.res.Resources r1 = r3.getResources()     // Catch: java.lang.Exception -> L32
            if (r1 == 0) goto L32
            int r2 = r3.getId()     // Catch: java.lang.Exception -> L32
            java.lang.String r1 = r1.getResourceEntryName(r2)     // Catch: java.lang.Exception -> L32
            boolean r2 = com.quantummetric.instrument.internal.C19994df.f67409q     // Catch: java.lang.Exception -> L31
            if (r2 == 0) goto L31
            if (r1 == 0) goto L31
            java.lang.String r2 = r1.trim()     // Catch: java.lang.Exception -> L31
            int r2 = r2.length()     // Catch: java.lang.Exception -> L31
            if (r2 != 0) goto L2a
            goto L31
        L2a:
            boolean r2 = m57246d(r1)     // Catch: java.lang.Exception -> L31
            if (r2 == 0) goto L31
            goto L32
        L31:
            r0 = r1
        L32:
            boolean r1 = com.quantummetric.instrument.internal.C19994df.f67402j     // Catch: java.lang.Exception -> L8a
            if (r1 == 0) goto L60
            if (r0 == 0) goto L42
            java.lang.String r1 = r0.trim()     // Catch: java.lang.Exception -> L8a
            int r1 = r1.length()     // Catch: java.lang.Exception -> L8a
            if (r1 != 0) goto L60
        L42:
            java.lang.CharSequence r1 = r3.getContentDescription()     // Catch: java.lang.Exception -> L8a
            if (r1 == 0) goto L60
            int r2 = r1.length()     // Catch: java.lang.Exception -> L8a
            if (r2 <= 0) goto L60
            com.quantummetric.instrument.internal.cy r2 = com.quantummetric.instrument.internal.C19985cy.m56806a()     // Catch: java.lang.Exception -> L8a
            com.quantummetric.instrument.internal.dq r2 = r2.m56834t()     // Catch: java.lang.Exception -> L8a
            boolean r2 = r2.m57074c(r3)     // Catch: java.lang.Exception -> L8a
            if (r2 != 0) goto L60
            java.lang.String r0 = r1.toString()     // Catch: java.lang.Exception -> L8a
        L60:
            boolean r1 = com.quantummetric.instrument.internal.C19994df.f67400h     // Catch: java.lang.Exception -> L8a
            if (r1 == 0) goto L7a
            if (r0 == 0) goto L70
            java.lang.String r1 = r0.trim()     // Catch: java.lang.Exception -> L8a
            int r1 = r1.length()     // Catch: java.lang.Exception -> L8a
            if (r1 != 0) goto L7a
        L70:
            boolean r1 = com.quantummetric.instrument.internal.C20029j.m57350g(r3)     // Catch: java.lang.Exception -> L8a
            if (r1 == 0) goto L7a
            java.lang.String r0 = com.quantummetric.instrument.internal.C19956bx.m56562b(r3)     // Catch: java.lang.Exception -> L8a
        L7a:
            if (r0 == 0) goto L86
            java.lang.String r1 = r0.trim()     // Catch: java.lang.Exception -> L8a
            int r1 = r1.length()     // Catch: java.lang.Exception -> L8a
            if (r1 != 0) goto L8a
        L86:
            java.lang.String r0 = com.quantummetric.instrument.internal.C20015e.m57173b(r3)     // Catch: java.lang.Exception -> L8a
        L8a:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.quantummetric.instrument.internal.C20020ed.m57195a(android.view.View):java.lang.String");
    }

    /* renamed from: b */
    public static boolean m57234b(String str, String... strArr) {
        return m57218a(str, false, strArr);
    }

    /* renamed from: a */
    public static <K, V> String m57196a(Map<K, V> map) throws UnsupportedEncodingException {
        ArrayList arrayList = new ArrayList();
        try {
            for (K k14 : map.keySet()) {
                Object objEncode = map.get(k14);
                if (objEncode instanceof String) {
                    try {
                        objEncode = URLEncoder.encode((String) objEncode, "UTF-8");
                    } catch (UnsupportedEncodingException unused) {
                    }
                }
                arrayList.add(k14 + "=" + objEncode);
            }
        } catch (Exception unused2) {
        }
        return TextUtils.join("&", arrayList);
    }

    /* renamed from: a */
    public static String m57197a(File file) throws Throwable {
        BufferedReader bufferedReader;
        BufferedReader bufferedReader2 = null;
        try {
            bufferedReader = new BufferedReader(new FileReader(file));
        } catch (Exception unused) {
        } catch (Throwable th4) {
            th = th4;
        }
        try {
            StringBuilder sb4 = new StringBuilder();
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    String string = sb4.toString();
                    try {
                        bufferedReader.close();
                        return string;
                    } catch (Exception unused2) {
                        return string;
                    }
                }
                sb4.append(line);
            }
        } catch (Exception unused3) {
            bufferedReader2 = bufferedReader;
            if (bufferedReader2 != null) {
                try {
                    bufferedReader2.close();
                } catch (Exception unused4) {
                }
            }
            return "";
        } catch (Throwable th5) {
            th = th5;
            bufferedReader2 = bufferedReader;
            if (bufferedReader2 != null) {
                try {
                    bufferedReader2.close();
                } catch (Exception unused5) {
                }
            }
            throw th;
        }
    }

    /* renamed from: a */
    public static String m57198a(InputStream inputStream, int i14) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            try {
                byte[] bArr = new byte[i14];
                while (true) {
                    int i15 = inputStream.read(bArr);
                    if (i15 == -1) {
                        String string = byteArrayOutputStream.toString("UTF-8");
                        try {
                            inputStream.close();
                            return string;
                        } catch (Exception unused) {
                            return string;
                        }
                    }
                    byteArrayOutputStream.write(bArr, 0, i15);
                }
            } catch (Exception unused2) {
                return "";
            }
        } catch (Exception unused3) {
            inputStream.close();
            return "";
        } catch (Throwable th4) {
            try {
                inputStream.close();
            } catch (Exception unused4) {
            }
            throw th4;
        }
    }

    /* renamed from: a */
    public static String m57199a(Pattern pattern, String str, String str2) {
        try {
            Matcher matcher = pattern.matcher(str);
            while (matcher.find()) {
                String strGroup = matcher.group(matcher.groupCount());
                if (strGroup != null && strGroup.trim().length() != 0) {
                    str = str.replace(strGroup, str2);
                }
            }
        } catch (Exception unused) {
        }
        return str;
    }

    /* renamed from: a */
    public static String m57200a(StackTraceElement[] stackTraceElementArr) {
        StringBuilder sb4 = new StringBuilder();
        for (StackTraceElement stackTraceElement : stackTraceElementArr) {
            sb4.append(stackTraceElement);
            sb4.append("\n");
        }
        return sb4.toString();
    }

    /* renamed from: a */
    public static JSONObject m57201a(Map<String, ?> map) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            for (String str : map.keySet()) {
                Object objM57078c = map.get(str);
                if (objM57078c instanceof C20007ds) {
                    objM57078c = ((C20007ds) objM57078c).m57078c();
                } else if (objM57078c instanceof C20006dr) {
                    objM57078c = m57201a((Map<String, ?>) objM57078c);
                } else if (objM57078c instanceof HashMap) {
                    objM57078c = m57201a((Map<String, ?>) new C20006dr((HashMap) objM57078c));
                } else if (objM57078c instanceof ArrayList) {
                    jSONObject.put(str, new JSONArray((Collection) objM57078c));
                }
                jSONObject.put(str, objM57078c);
            }
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    /* renamed from: a */
    public static void m57202a(int i14) {
        if (i14 > 3) {
            f67767b = 3;
        } else {
            f67767b = Math.max(i14, 1);
        }
    }

    /* renamed from: a */
    public static void m57203a(String str) {
        if (f67767b >= 3) {
            String[] strArr = {"QM: ".concat(String.valueOf(str))};
            int i14 = f67767b;
            if (i14 < 2 || i14 < 2 || i14 < 2) {
                return;
            }
            String strJoin = TextUtils.join(" ", strArr);
            int i15 = f67767b;
            if (i15 < 2 || i15 < 2) {
                return;
            }
            Log.v("Quantum Metric", strJoin + " | t=" + Thread.currentThread().getName() + "@" + Thread.currentThread().getId(), null);
        }
    }

    /* renamed from: a */
    public static void m57204a(final String str, final Context context) {
        if (context != null) {
            if (C19911ag.m56197a()) {
                C19911ag.m56199b(new Runnable() { // from class: com.quantummetric.instrument.internal.ed.2
                    @Override // java.lang.Runnable
                    public final void run() {
                        C20020ed.m57241c(str, context);
                    }
                });
            } else {
                try {
                    context.deleteFile(str);
                } catch (Throwable unused) {
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static void m57205a(final String str, final Context context, final InterfaceC19990db<Boolean> interfaceC19990db) {
        C19911ag.m56199b(new Runnable() { // from class: com.quantummetric.instrument.internal.ed.3
            @Override // java.lang.Runnable
            public final void run() {
                boolean zM57233b = C20020ed.m57233b(str, context);
                QuantumMetric.C198981 c198981 = interfaceC19990db;
                if (c198981 != null) {
                    c198981.mo56149a(Boolean.valueOf(zM57233b));
                }
            }
        });
    }

    /* renamed from: a */
    public static void m57206a(String str, String str2, Context context) {
        if (C19911ag.m56197a()) {
            C19911ag.m56199b(new AnonymousClass1(str, str2, context));
        } else {
            m57208a(str, str2, false, context);
        }
    }

    /* renamed from: a */
    public static void m57207a(String str, String str2, String str3) throws Throwable {
        FileOutputStream fileOutputStream;
        Context contextM56826l = C19985cy.m56806a().m56826l();
        if (contextM56826l != null) {
            FileOutputStream fileOutputStream2 = null;
            try {
                try {
                    String str4 = contextM56826l.getFilesDir() + AgentHeaderCreator.AGENT_DIVIDER + str2;
                    File file = new File(str4);
                    if (!file.exists()) {
                        file.mkdir();
                    }
                    fileOutputStream = new FileOutputStream(new File(str4 + AgentHeaderCreator.AGENT_DIVIDER + str));
                } catch (IOException unused) {
                    return;
                }
            } catch (Exception unused2) {
            } catch (Throwable th4) {
                th = th4;
            }
            try {
                fileOutputStream.write(str3.getBytes());
                fileOutputStream.close();
                fileOutputStream.flush();
                fileOutputStream.close();
            } catch (Exception unused3) {
                fileOutputStream2 = fileOutputStream;
                if (fileOutputStream2 != null) {
                    fileOutputStream2.flush();
                    fileOutputStream2.close();
                }
            } catch (Throwable th5) {
                fileOutputStream2 = fileOutputStream;
                th = th5;
                if (fileOutputStream2 != null) {
                    try {
                        fileOutputStream2.flush();
                        fileOutputStream2.close();
                    } catch (IOException unused4) {
                    }
                }
                throw th;
            }
        }
    }

    /* renamed from: a */
    public static void m57208a(String str, String str2, boolean z14, Context context) throws IOException {
        if (context != null) {
            FileOutputStream fileOutputStreamOpenFileOutput = null;
            try {
                try {
                    fileOutputStreamOpenFileOutput = context.openFileOutput(str, z14 ? 32768 : 0);
                    fileOutputStreamOpenFileOutput.write(str2.getBytes());
                    fileOutputStreamOpenFileOutput.close();
                    fileOutputStreamOpenFileOutput.flush();
                    fileOutputStreamOpenFileOutput.close();
                } catch (Exception unused) {
                    if (fileOutputStreamOpenFileOutput != null) {
                        fileOutputStreamOpenFileOutput.flush();
                        fileOutputStreamOpenFileOutput.close();
                    }
                } catch (Throwable th4) {
                    if (fileOutputStreamOpenFileOutput != null) {
                        try {
                            fileOutputStreamOpenFileOutput.flush();
                            fileOutputStreamOpenFileOutput.close();
                        } catch (IOException unused2) {
                        }
                    }
                    throw th4;
                }
            } catch (IOException unused3) {
            }
        }
    }

    /* renamed from: a */
    public static void m57209a(List<?>... listArr) {
        for (List<?> list : listArr) {
            if (list != null) {
                list.clear();
            }
        }
    }

    /* renamed from: a */
    public static boolean m57210a(Context context, String str) {
        return C0149a.checkSelfPermission(context, str) == 0;
    }

    /* renamed from: a */
    public static boolean m57211a(Rect rect) {
        return (rect == null || ((rect.top * rect.right) * rect.bottom) * rect.left == 0) ? false : true;
    }

    /* renamed from: a */
    public static boolean m57212a(Drawable drawable) {
        if (drawable instanceof LayerDrawable) {
            LayerDrawable layerDrawable = (LayerDrawable) drawable;
            if (layerDrawable.getNumberOfLayers() == 2) {
                Drawable drawable2 = layerDrawable.getDrawable(0);
                Drawable drawable3 = layerDrawable.getDrawable(1);
                if ((drawable2 instanceof ColorDrawable) || (drawable2 instanceof GradientDrawable)) {
                    if (!(drawable3 instanceof BitmapDrawable)) {
                        C19984cx.m56770d();
                        if (C19984cx.m56751a(drawable3)) {
                        }
                    }
                    return true;
                }
                return false;
            }
        }
        return false;
    }

    /* renamed from: a */
    public static boolean m57213a(Object obj) {
        return obj != null && obj.getClass().getName().contains("quantum");
    }

    /* renamed from: a */
    public static boolean m57214a(String str, String str2) {
        return m57217a(str, m57240c(str2));
    }

    /* renamed from: a */
    public static boolean m57215a(String str, String str2, boolean z14) {
        if (str != null) {
            try {
                if (str.trim().length() != 0 && str2 != null && str2.trim().length() != 0) {
                    String[] strArrSplit = str.split("\\.");
                    String[] strArrSplit2 = str2.split("\\.");
                    int i14 = 0;
                    while (i14 < strArrSplit.length && i14 < strArrSplit2.length && strArrSplit[i14].equals(strArrSplit2[i14])) {
                        i14++;
                    }
                    return (i14 >= strArrSplit.length || i14 >= strArrSplit2.length) ? strArrSplit.length >= strArrSplit2.length : Integer.valueOf(strArrSplit[i14]).compareTo(Integer.valueOf(strArrSplit2[i14])) >= 0;
                }
            } catch (Exception unused) {
                return z14;
            }
        }
        return true;
    }

    /* renamed from: a */
    public static boolean m57216a(String str, Collection<String> collection) {
        if (collection == null) {
            return false;
        }
        Iterator<String> it = collection.iterator();
        while (it.hasNext()) {
            if (m57217a(str, m57240c(it.next()))) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    public static boolean m57217a(String str, Pattern pattern) {
        if (pattern == null) {
            return false;
        }
        try {
            return pattern.matcher(str).find();
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: a */
    private static boolean m57218a(String str, boolean z14, String... strArr) {
        boolean zEquals = false;
        for (String str2 : strArr) {
            zEquals = z14 ? str.equals(str2) : str.contains(str2);
            if (zEquals) {
                break;
            }
        }
        return zEquals;
    }

    /* renamed from: a */
    public static boolean m57219a(String str, String... strArr) {
        return m57218a(str, true, strArr);
    }

    /* renamed from: a */
    public static boolean m57220a(String... strArr) {
        for (String str : strArr) {
            if (str == null || str.trim().length() == 0) {
                return true;
            }
        }
        return false;
    }
}
