package p725x2;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.View;
import androidx.constraintlayout.widget.C3712a;
import com.expedia.bookings.data.SuggestionResultType;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import p762y2.C84668a;

/* compiled from: CustomSupport.java */
/* renamed from: x2.a */
/* loaded from: classes.dex */
public class C81459a {

    /* compiled from: CustomSupport.java */
    /* renamed from: x2.a$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f336666a;

        static {
            int[] iArr = new int[C3712a.b.values().length];
            f336666a = iArr;
            try {
                iArr[C3712a.b.INT_TYPE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f336666a[C3712a.b.FLOAT_TYPE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f336666a[C3712a.b.COLOR_DRAWABLE_TYPE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f336666a[C3712a.b.COLOR_TYPE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f336666a[C3712a.b.STRING_TYPE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f336666a[C3712a.b.BOOLEAN_TYPE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f336666a[C3712a.b.DIMENSION_TYPE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* renamed from: a */
    public static int m257926a(int i14) {
        int i15 = (i14 & (~(i14 >> 31))) - 255;
        return (i15 & (i15 >> 31)) + SuggestionResultType.REGION;
    }

    /* renamed from: b */
    public static void m257927b(C3712a c3712a, View view, float[] fArr) {
        Class<?> cls = view.getClass();
        String str = "set" + c3712a.m16046c();
        try {
            int i14 = a.f336666a[c3712a.m16047d().ordinal()];
            Class cls2 = Integer.TYPE;
            Class cls3 = Float.TYPE;
            boolean z14 = true;
            switch (i14) {
                case 1:
                    cls.getMethod(str, cls2).invoke(view, Integer.valueOf((int) fArr[0]));
                    return;
                case 2:
                    cls.getMethod(str, cls3).invoke(view, Float.valueOf(fArr[0]));
                    return;
                case 3:
                    Method method = cls.getMethod(str, Drawable.class);
                    int iM257926a = (m257926a((int) (((float) Math.pow(fArr[0], 0.45454545454545453d)) * 255.0f)) << 16) | (m257926a((int) (fArr[3] * 255.0f)) << 24) | (m257926a((int) (((float) Math.pow(fArr[1], 0.45454545454545453d)) * 255.0f)) << 8) | m257926a((int) (((float) Math.pow(fArr[2], 0.45454545454545453d)) * 255.0f));
                    ColorDrawable colorDrawable = new ColorDrawable();
                    colorDrawable.setColor(iM257926a);
                    method.invoke(view, colorDrawable);
                    return;
                case 4:
                    cls.getMethod(str, cls2).invoke(view, Integer.valueOf((m257926a((int) (((float) Math.pow(fArr[0], 0.45454545454545453d)) * 255.0f)) << 16) | (m257926a((int) (fArr[3] * 255.0f)) << 24) | (m257926a((int) (((float) Math.pow(fArr[1], 0.45454545454545453d)) * 255.0f)) << 8) | m257926a((int) (((float) Math.pow(fArr[2], 0.45454545454545453d)) * 255.0f))));
                    return;
                case 5:
                    throw new RuntimeException("unable to interpolate strings " + c3712a.m16046c());
                case 6:
                    Method method2 = cls.getMethod(str, Boolean.TYPE);
                    if (fArr[0] <= 0.5f) {
                        z14 = false;
                    }
                    method2.invoke(view, Boolean.valueOf(z14));
                    return;
                case 7:
                    cls.getMethod(str, cls3).invoke(view, Float.valueOf(fArr[0]));
                    return;
                default:
                    return;
            }
        } catch (IllegalAccessException e14) {
            Log.e("CustomSupport", "cannot access method " + str + " on View \"" + C84668a.m266465c(view) + "\"");
            e14.printStackTrace();
        } catch (NoSuchMethodException e15) {
            Log.e("CustomSupport", "no method " + str + " on View \"" + C84668a.m266465c(view) + "\"");
            e15.printStackTrace();
        } catch (InvocationTargetException e16) {
            e16.printStackTrace();
        }
    }
}
