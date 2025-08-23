package yl3;

import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.annotation.NonNull;
import com.google.android.material.internal.C18977o;
import com.google.android.material.shape.MaterialShapeDrawable;

/* compiled from: MaterialShapeUtils.java */
/* renamed from: yl3.g */
/* loaded from: classes10.dex */
public class C85709g {
    @NonNull
    /* renamed from: a */
    public static C85706d m269163a(int i14) {
        return i14 != 0 ? i14 != 1 ? m269164b() : new C85707e() : new C85711i();
    }

    @NonNull
    /* renamed from: b */
    public static C85706d m269164b() {
        return new C85711i();
    }

    @NonNull
    /* renamed from: c */
    public static C85708f m269165c() {
        return new C85708f();
    }

    /* renamed from: d */
    public static void m269166d(@NonNull View view, float f14) {
        Drawable background = view.getBackground();
        if (background instanceof MaterialShapeDrawable) {
            ((MaterialShapeDrawable) background).m51284a0(f14);
        }
    }

    /* renamed from: e */
    public static void m269167e(@NonNull View view) {
        Drawable background = view.getBackground();
        if (background instanceof MaterialShapeDrawable) {
            m269168f(view, (MaterialShapeDrawable) background);
        }
    }

    /* renamed from: f */
    public static void m269168f(@NonNull View view, @NonNull MaterialShapeDrawable materialShapeDrawable) {
        if (materialShapeDrawable.m51277S()) {
            materialShapeDrawable.m51288e0(C18977o.m51122f(view));
        }
    }
}
