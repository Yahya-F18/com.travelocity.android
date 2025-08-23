package p172d8;

import android.animation.PropertyValuesHolder;
import android.animation.TypeConverter;
import android.graphics.Path;
import android.graphics.PointF;
import android.util.Property;

/* compiled from: PropertyValuesHolderUtils.java */
/* renamed from: d8.e */
/* loaded from: classes12.dex */
public class C21338e {
    /* renamed from: a */
    public static PropertyValuesHolder m62709a(Property<?, PointF> property, Path path) {
        return PropertyValuesHolder.ofObject(property, (TypeConverter) null, path);
    }
}
