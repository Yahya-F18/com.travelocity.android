package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import java.lang.ref.WeakReference;

/* compiled from: TintResources.java */
/* renamed from: androidx.appcompat.widget.e0 */
/* loaded from: classes.dex */
public class C1687e0 extends C1715x {

    /* renamed from: b */
    public final WeakReference<Context> f8289b;

    public C1687e0(@NonNull Context context, @NonNull Resources resources) {
        super(resources);
        this.f8289b = new WeakReference<>(context);
    }

    @Override // android.content.res.Resources
    public Drawable getDrawable(int i14) throws Resources.NotFoundException {
        Drawable drawableM5900a = m5900a(i14);
        Context context = this.f8289b.get();
        if (drawableM5900a != null && context != null) {
            C1714w.m5875g().m5895w(context, i14, drawableM5900a);
        }
        return drawableM5900a;
    }
}
