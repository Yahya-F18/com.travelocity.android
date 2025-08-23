package androidx.core.widget;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.widget.CheckedTextView;
import androidx.annotation.NonNull;

/* compiled from: CheckedTextViewCompat.java */
/* renamed from: androidx.core.widget.b */
/* loaded from: classes.dex */
public final class C3771b {

    /* compiled from: CheckedTextViewCompat.java */
    /* renamed from: androidx.core.widget.b$a */
    public static class a {
        /* renamed from: a */
        public static void m16589a(@NonNull CheckedTextView checkedTextView, ColorStateList colorStateList) {
            checkedTextView.setCheckMarkTintList(colorStateList);
        }

        /* renamed from: b */
        public static void m16590b(@NonNull CheckedTextView checkedTextView, PorterDuff.Mode mode) {
            checkedTextView.setCheckMarkTintMode(mode);
        }
    }

    /* renamed from: a */
    public static Drawable m16586a(@NonNull CheckedTextView checkedTextView) {
        return checkedTextView.getCheckMarkDrawable();
    }

    /* renamed from: b */
    public static void m16587b(@NonNull CheckedTextView checkedTextView, ColorStateList colorStateList) {
        a.m16589a(checkedTextView, colorStateList);
    }

    /* renamed from: c */
    public static void m16588c(@NonNull CheckedTextView checkedTextView, PorterDuff.Mode mode) {
        a.m16590b(checkedTextView, mode);
    }
}
