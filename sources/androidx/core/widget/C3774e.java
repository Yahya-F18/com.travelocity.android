package androidx.core.widget;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.widget.ImageView;
import androidx.annotation.NonNull;

/* compiled from: ImageViewCompat.java */
/* renamed from: androidx.core.widget.e */
/* loaded from: classes.dex */
public class C3774e {

    /* compiled from: ImageViewCompat.java */
    /* renamed from: androidx.core.widget.e$a */
    public static class a {
        /* renamed from: a */
        public static ColorStateList m16613a(ImageView imageView) {
            return imageView.getImageTintList();
        }

        /* renamed from: b */
        public static PorterDuff.Mode m16614b(ImageView imageView) {
            return imageView.getImageTintMode();
        }

        /* renamed from: c */
        public static void m16615c(ImageView imageView, ColorStateList colorStateList) {
            imageView.setImageTintList(colorStateList);
        }

        /* renamed from: d */
        public static void m16616d(ImageView imageView, PorterDuff.Mode mode) {
            imageView.setImageTintMode(mode);
        }
    }

    /* renamed from: a */
    public static ColorStateList m16609a(@NonNull ImageView imageView) {
        return a.m16613a(imageView);
    }

    /* renamed from: b */
    public static PorterDuff.Mode m16610b(@NonNull ImageView imageView) {
        return a.m16614b(imageView);
    }

    /* renamed from: c */
    public static void m16611c(@NonNull ImageView imageView, ColorStateList colorStateList) {
        a.m16615c(imageView, colorStateList);
    }

    /* renamed from: d */
    public static void m16612d(@NonNull ImageView imageView, PorterDuff.Mode mode) {
        a.m16616d(imageView, mode);
    }
}
