package p172d8;

import android.animation.ObjectAnimator;
import android.animation.TypeConverter;
import android.graphics.Path;
import android.graphics.PointF;
import android.util.Property;

/* compiled from: ObjectAnimatorUtils.java */
/* renamed from: d8.c */
/* loaded from: classes12.dex */
public class C21336c {
    /* renamed from: a */
    public static <T> ObjectAnimator m62708a(T t14, Property<T, PointF> property, Path path) {
        return ObjectAnimator.ofObject(t14, property, (TypeConverter) null, path);
    }
}
