package com.google.android.material.badge;

import android.graphics.Rect;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;

/* compiled from: BadgeUtils.java */
/* renamed from: com.google.android.material.badge.a */
/* loaded from: classes10.dex */
public class C18847a {

    /* renamed from: a */
    public static final boolean f61474a = false;

    /* renamed from: a */
    public static void m49992a(@NonNull BadgeDrawable badgeDrawable, @NonNull View view, FrameLayout frameLayout) {
        m49994c(badgeDrawable, view, frameLayout);
        if (badgeDrawable.m49899g() != null) {
            badgeDrawable.m49899g().setForeground(badgeDrawable);
        } else {
            if (f61474a) {
                throw new IllegalArgumentException("Trying to reference null customBadgeParent");
            }
            view.getOverlay().add(badgeDrawable);
        }
    }

    /* renamed from: b */
    public static void m49993b(BadgeDrawable badgeDrawable, @NonNull View view) {
        if (badgeDrawable == null) {
            return;
        }
        if (f61474a || badgeDrawable.m49899g() != null) {
            badgeDrawable.m49899g().setForeground(null);
        } else {
            view.getOverlay().remove(badgeDrawable);
        }
    }

    /* renamed from: c */
    public static void m49994c(@NonNull BadgeDrawable badgeDrawable, @NonNull View view, FrameLayout frameLayout) {
        Rect rect = new Rect();
        view.getDrawingRect(rect);
        badgeDrawable.setBounds(rect);
        badgeDrawable.m49917z(view, frameLayout);
    }

    /* renamed from: d */
    public static void m49995d(@NonNull Rect rect, float f14, float f15, float f16, float f17) {
        rect.set((int) (f14 - f16), (int) (f15 - f17), (int) (f14 + f16), (int) (f15 + f17));
    }
}
