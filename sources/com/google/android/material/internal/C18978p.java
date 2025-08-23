package com.google.android.material.internal;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.view.Display;
import android.view.WindowManager;
import androidx.annotation.NonNull;

/* compiled from: WindowUtils.java */
/* renamed from: com.google.android.material.internal.p */
/* loaded from: classes10.dex */
public class C18978p {

    /* compiled from: WindowUtils.java */
    /* renamed from: com.google.android.material.internal.p$a */
    public static class a {
        @NonNull
        /* renamed from: a */
        public static Rect m51132a(@NonNull WindowManager windowManager) {
            Display defaultDisplay = windowManager.getDefaultDisplay();
            Point point = new Point();
            defaultDisplay.getRealSize(point);
            Rect rect = new Rect();
            rect.right = point.x;
            rect.bottom = point.y;
            return rect;
        }
    }

    /* compiled from: WindowUtils.java */
    /* renamed from: com.google.android.material.internal.p$b */
    public static class b {
        @NonNull
        /* renamed from: a */
        public static Rect m51133a(@NonNull WindowManager windowManager) {
            return windowManager.getCurrentWindowMetrics().getBounds();
        }
    }

    @NonNull
    /* renamed from: a */
    public static Rect m51131a(@NonNull Context context) {
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        return Build.VERSION.SDK_INT >= 30 ? b.m51133a(windowManager) : a.m51132a(windowManager);
    }
}
