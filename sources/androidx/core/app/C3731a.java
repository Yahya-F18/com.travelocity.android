package androidx.core.app;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.SharedElementCallback;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.content.pm.PackageManager;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.core.app.AbstractC3754x;
import androidx.core.app.C3731a;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import p005a3.C0149a;

/* compiled from: ActivityCompat.java */
/* renamed from: androidx.core.app.a */
/* loaded from: classes.dex */
public class C3731a extends C0149a {

    /* compiled from: ActivityCompat.java */
    /* renamed from: androidx.core.app.a$a */
    public static class a {
        /* renamed from: a */
        public static void m16216a(Activity activity) {
            activity.finishAfterTransition();
        }

        /* renamed from: b */
        public static void m16217b(Activity activity) {
            activity.postponeEnterTransition();
        }

        /* renamed from: c */
        public static void m16218c(Activity activity, SharedElementCallback sharedElementCallback) {
            activity.setEnterSharedElementCallback(sharedElementCallback);
        }

        /* renamed from: d */
        public static void m16219d(Activity activity, SharedElementCallback sharedElementCallback) {
            activity.setExitSharedElementCallback(sharedElementCallback);
        }

        /* renamed from: e */
        public static void m16220e(Activity activity) {
            activity.startPostponedEnterTransition();
        }
    }

    /* compiled from: ActivityCompat.java */
    /* renamed from: androidx.core.app.a$b */
    public static class b {
        /* renamed from: a */
        public static Uri m16221a(Activity activity) {
            return activity.getReferrer();
        }
    }

    /* compiled from: ActivityCompat.java */
    /* renamed from: androidx.core.app.a$c */
    public static class c {
        /* renamed from: a */
        public static void m16222a(Object obj) {
            ((SharedElementCallback.OnSharedElementsReadyListener) obj).onSharedElementsReady();
        }

        /* renamed from: b */
        public static void m16223b(Activity activity, String[] strArr, int i14) {
            activity.requestPermissions(strArr, i14);
        }

        /* renamed from: c */
        public static boolean m16224c(Activity activity, String str) {
            return activity.shouldShowRequestPermissionRationale(str);
        }
    }

    /* compiled from: ActivityCompat.java */
    /* renamed from: androidx.core.app.a$d */
    public static class d {
        /* renamed from: a */
        public static <T> T m16225a(Activity activity, int i14) {
            return (T) activity.requireViewById(i14);
        }
    }

    /* compiled from: ActivityCompat.java */
    /* renamed from: androidx.core.app.a$e */
    public static class e {
        /* renamed from: a */
        public static boolean m16226a(@NonNull Activity activity) {
            return activity.isLaunchedFromBubble();
        }

        @SuppressLint({"BanUncheckedReflection"})
        /* renamed from: b */
        public static boolean m16227b(Activity activity, String str) {
            try {
                return ((Boolean) PackageManager.class.getMethod("shouldShowRequestPermissionRationale", String.class).invoke(activity.getApplication().getPackageManager(), str)).booleanValue();
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
                return activity.shouldShowRequestPermissionRationale(str);
            }
        }
    }

    /* compiled from: ActivityCompat.java */
    /* renamed from: androidx.core.app.a$f */
    public static class f {
        /* renamed from: a */
        public static boolean m16228a(Activity activity, String str) {
            return activity.shouldShowRequestPermissionRationale(str);
        }
    }

    /* compiled from: ActivityCompat.java */
    /* renamed from: androidx.core.app.a$g */
    public interface g {
        void validateRequestPermissionsRequestCode(int i14);
    }

    /* compiled from: ActivityCompat.java */
    /* renamed from: androidx.core.app.a$h */
    public static class h extends SharedElementCallback {

        /* renamed from: a */
        public final AbstractC3754x f21024a;

        public h(AbstractC3754x abstractC3754x) {
            this.f21024a = abstractC3754x;
        }

        @Override // android.app.SharedElementCallback
        public Parcelable onCaptureSharedElementSnapshot(View view, Matrix matrix, RectF rectF) {
            return this.f21024a.m16477b(view, matrix, rectF);
        }

        @Override // android.app.SharedElementCallback
        public View onCreateSnapshotView(Context context, Parcelable parcelable) {
            return this.f21024a.m16478c(context, parcelable);
        }

        @Override // android.app.SharedElementCallback
        public void onMapSharedElements(List<String> list, Map<String, View> map) {
            this.f21024a.m16479d(list, map);
        }

        @Override // android.app.SharedElementCallback
        public void onRejectSharedElements(List<View> list) {
            this.f21024a.m16480e(list);
        }

        @Override // android.app.SharedElementCallback
        public void onSharedElementEnd(List<String> list, List<View> list2, List<View> list3) {
            this.f21024a.m16481f(list, list2, list3);
        }

        @Override // android.app.SharedElementCallback
        public void onSharedElementStart(List<String> list, List<View> list2, List<View> list3) {
            this.f21024a.m16482g(list, list2, list3);
        }

        @Override // android.app.SharedElementCallback
        public void onSharedElementsArrived(List<String> list, List<View> list2, final SharedElementCallback.OnSharedElementsReadyListener onSharedElementsReadyListener) {
            this.f21024a.m16483h(list, list2, new AbstractC3754x.a() { // from class: androidx.core.app.b
                @Override // androidx.core.app.AbstractC3754x.a
                public final void onSharedElementsReady() {
                    C3731a.c.m16222a(onSharedElementsReadyListener);
                }
            });
        }
    }

    /* renamed from: a */
    public static void m16203a(@NonNull Activity activity) {
        activity.finishAffinity();
    }

    /* renamed from: b */
    public static void m16204b(@NonNull Activity activity) {
        a.m16216a(activity);
    }

    /* renamed from: c */
    public static Uri m16205c(@NonNull Activity activity) {
        return b.m16221a(activity);
    }

    /* renamed from: d */
    public static void m16206d(@NonNull Activity activity) {
        a.m16217b(activity);
    }

    /* renamed from: e */
    public static void m16207e(@NonNull Activity activity) {
        activity.recreate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: f */
    public static void m16208f(@NonNull Activity activity, @NonNull String[] strArr, int i14) {
        HashSet hashSet = new HashSet();
        for (int i15 = 0; i15 < strArr.length; i15++) {
            if (TextUtils.isEmpty(strArr[i15])) {
                throw new IllegalArgumentException("Permission request for permissions " + Arrays.toString(strArr) + " must not contain null or empty values");
            }
            if (Build.VERSION.SDK_INT < 33 && TextUtils.equals(strArr[i15], "android.permission.POST_NOTIFICATIONS")) {
                hashSet.add(Integer.valueOf(i15));
            }
        }
        int size = hashSet.size();
        String[] strArr2 = size > 0 ? new String[strArr.length - size] : strArr;
        if (size > 0) {
            if (size == strArr.length) {
                return;
            }
            int i16 = 0;
            for (int i17 = 0; i17 < strArr.length; i17++) {
                if (!hashSet.contains(Integer.valueOf(i17))) {
                    strArr2[i16] = strArr[i17];
                    i16++;
                }
            }
        }
        if (activity instanceof g) {
            ((g) activity).validateRequestPermissionsRequestCode(i14);
        }
        c.m16223b(activity, strArr, i14);
    }

    @NonNull
    /* renamed from: g */
    public static <T extends View> T m16209g(@NonNull Activity activity, int i14) {
        return (T) d.m16225a(activity, i14);
    }

    /* renamed from: h */
    public static void m16210h(@NonNull Activity activity, AbstractC3754x abstractC3754x) {
        a.m16218c(activity, abstractC3754x != null ? new h(abstractC3754x) : null);
    }

    /* renamed from: i */
    public static void m16211i(@NonNull Activity activity, AbstractC3754x abstractC3754x) {
        a.m16219d(activity, abstractC3754x != null ? new h(abstractC3754x) : null);
    }

    /* renamed from: j */
    public static boolean m16212j(@NonNull Activity activity, @NonNull String str) {
        int i14 = Build.VERSION.SDK_INT;
        if (i14 >= 33 || !TextUtils.equals("android.permission.POST_NOTIFICATIONS", str)) {
            return i14 >= 32 ? f.m16228a(activity, str) : i14 == 31 ? e.m16227b(activity, str) : c.m16224c(activity, str);
        }
        return false;
    }

    /* renamed from: k */
    public static void m16213k(@NonNull Activity activity, @NonNull Intent intent, int i14, Bundle bundle) {
        activity.startActivityForResult(intent, i14, bundle);
    }

    /* renamed from: l */
    public static void m16214l(@NonNull Activity activity, @NonNull IntentSender intentSender, int i14, Intent intent, int i15, int i16, int i17, Bundle bundle) throws IntentSender.SendIntentException {
        activity.startIntentSenderForResult(intentSender, i14, intent, i15, i16, i17, bundle);
    }

    /* renamed from: m */
    public static void m16215m(@NonNull Activity activity) {
        a.m16220e(activity);
    }
}
