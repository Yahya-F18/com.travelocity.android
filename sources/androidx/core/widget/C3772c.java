package androidx.core.widget;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.widget.CompoundButton;
import androidx.annotation.NonNull;

/* compiled from: CompoundButtonCompat.java */
/* renamed from: androidx.core.widget.c */
/* loaded from: classes.dex */
public final class C3772c {

    /* compiled from: CompoundButtonCompat.java */
    /* renamed from: androidx.core.widget.c$a */
    public static class a {
        /* renamed from: a */
        public static ColorStateList m16596a(CompoundButton compoundButton) {
            return compoundButton.getButtonTintList();
        }

        /* renamed from: b */
        public static PorterDuff.Mode m16597b(CompoundButton compoundButton) {
            return compoundButton.getButtonTintMode();
        }

        /* renamed from: c */
        public static void m16598c(CompoundButton compoundButton, ColorStateList colorStateList) {
            compoundButton.setButtonTintList(colorStateList);
        }

        /* renamed from: d */
        public static void m16599d(CompoundButton compoundButton, PorterDuff.Mode mode) {
            compoundButton.setButtonTintMode(mode);
        }
    }

    /* compiled from: CompoundButtonCompat.java */
    /* renamed from: androidx.core.widget.c$b */
    public static class b {
        /* renamed from: a */
        public static Drawable m16600a(CompoundButton compoundButton) {
            return compoundButton.getButtonDrawable();
        }
    }

    /* renamed from: a */
    public static Drawable m16591a(@NonNull CompoundButton compoundButton) {
        return b.m16600a(compoundButton);
    }

    /* renamed from: b */
    public static ColorStateList m16592b(@NonNull CompoundButton compoundButton) {
        return a.m16596a(compoundButton);
    }

    /* renamed from: c */
    public static PorterDuff.Mode m16593c(@NonNull CompoundButton compoundButton) {
        return a.m16597b(compoundButton);
    }

    /* renamed from: d */
    public static void m16594d(@NonNull CompoundButton compoundButton, ColorStateList colorStateList) {
        a.m16598c(compoundButton, colorStateList);
    }

    /* renamed from: e */
    public static void m16595e(@NonNull CompoundButton compoundButton, PorterDuff.Mode mode) {
        a.m16599d(compoundButton, mode);
    }
}
