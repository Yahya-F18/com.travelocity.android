package p762y2;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.util.Log;
import android.view.View;
import androidx.constraintlayout.motion.widget.MotionLayout;
import java.nio.CharBuffer;

/* compiled from: Debug.java */
@SuppressLint({"LogConditional"})
/* renamed from: y2.a */
/* loaded from: classes.dex */
public class C84668a {
    /* renamed from: a */
    public static String m266463a() {
        StackTraceElement stackTraceElement = new Throwable().getStackTrace()[1];
        return ".(" + stackTraceElement.getFileName() + ":" + stackTraceElement.getLineNumber() + ") " + stackTraceElement.getMethodName() + "()";
    }

    /* renamed from: b */
    public static String m266464b(Context context, int i14) {
        if (i14 == -1) {
            return "UNKNOWN";
        }
        try {
            return context.getResources().getResourceEntryName(i14);
        } catch (Exception unused) {
            return "?" + i14;
        }
    }

    /* renamed from: c */
    public static String m266465c(View view) {
        try {
            return view.getContext().getResources().getResourceEntryName(view.getId());
        } catch (Exception unused) {
            return "UNKNOWN";
        }
    }

    /* renamed from: d */
    public static String m266466d(MotionLayout motionLayout, int i14) {
        return m266467e(motionLayout, i14, -1);
    }

    /* renamed from: e */
    public static String m266467e(MotionLayout motionLayout, int i14, int i15) throws Resources.NotFoundException {
        int length;
        if (i14 == -1) {
            return "UNDEFINED";
        }
        String resourceEntryName = motionLayout.getContext().getResources().getResourceEntryName(i14);
        if (i15 == -1) {
            return resourceEntryName;
        }
        if (resourceEntryName.length() > i15) {
            resourceEntryName = resourceEntryName.replaceAll("([^_])[aeiou]+", "$1");
        }
        if (resourceEntryName.length() <= i15 || (length = resourceEntryName.replaceAll("[^_]", "").length()) <= 0) {
            return resourceEntryName;
        }
        return resourceEntryName.replaceAll(CharBuffer.allocate((resourceEntryName.length() - i15) / length).toString().replace((char) 0, '.') + "_", "_");
    }

    /* renamed from: f */
    public static void m266468f(String str, String str2, int i14) {
        StackTraceElement[] stackTrace = new Throwable().getStackTrace();
        int iMin = Math.min(i14, stackTrace.length - 1);
        String str3 = " ";
        for (int i15 = 1; i15 <= iMin; i15++) {
            StackTraceElement stackTraceElement = stackTrace[i15];
            str3 = str3 + " ";
            Log.v(str, str2 + str3 + (".(" + stackTrace[i15].getFileName() + ":" + stackTrace[i15].getLineNumber() + ") " + stackTrace[i15].getMethodName()) + str3);
        }
    }
}
