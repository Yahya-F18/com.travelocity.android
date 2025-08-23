package androidx.core.widget;

import android.view.View;
import android.widget.PopupWindow;
import androidx.annotation.NonNull;

/* compiled from: PopupWindowCompat.java */
/* renamed from: androidx.core.widget.h */
/* loaded from: classes.dex */
public final class C3777h {

    /* compiled from: PopupWindowCompat.java */
    /* renamed from: androidx.core.widget.h$a */
    public static class a {
        /* renamed from: a */
        public static boolean m16621a(PopupWindow popupWindow) {
            return popupWindow.getOverlapAnchor();
        }

        /* renamed from: b */
        public static int m16622b(PopupWindow popupWindow) {
            return popupWindow.getWindowLayoutType();
        }

        /* renamed from: c */
        public static void m16623c(PopupWindow popupWindow, boolean z14) {
            popupWindow.setOverlapAnchor(z14);
        }

        /* renamed from: d */
        public static void m16624d(PopupWindow popupWindow, int i14) {
            popupWindow.setWindowLayoutType(i14);
        }
    }

    /* renamed from: a */
    public static void m16618a(@NonNull PopupWindow popupWindow, boolean z14) {
        a.m16623c(popupWindow, z14);
    }

    /* renamed from: b */
    public static void m16619b(@NonNull PopupWindow popupWindow, int i14) {
        a.m16624d(popupWindow, i14);
    }

    /* renamed from: c */
    public static void m16620c(@NonNull PopupWindow popupWindow, @NonNull View view, int i14, int i15, int i16) {
        popupWindow.showAsDropDown(view, i14, i15, i16);
    }
}
