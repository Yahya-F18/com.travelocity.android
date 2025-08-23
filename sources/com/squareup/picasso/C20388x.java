package com.squareup.picasso;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.squareup.picasso.AbstractC20387w;
import com.squareup.picasso.C20383s;
import java.io.IOException;

/* compiled from: ResourceRequestHandler.java */
/* renamed from: com.squareup.picasso.x */
/* loaded from: classes11.dex */
public class C20388x extends AbstractC20387w {

    /* renamed from: a */
    public final Context f69916a;

    public C20388x(Context context) {
        this.f69916a = context;
    }

    /* renamed from: j */
    public static Bitmap m59296j(Resources resources, int i14, C20385u c20385u) {
        BitmapFactory.Options optionsM59290d = AbstractC20387w.m59290d(c20385u);
        if (AbstractC20387w.m59291g(optionsM59290d)) {
            BitmapFactory.decodeResource(resources, i14, optionsM59290d);
            AbstractC20387w.m59289b(c20385u.f69873h, c20385u.f69874i, optionsM59290d, c20385u);
        }
        return BitmapFactory.decodeResource(resources, i14, optionsM59290d);
    }

    @Override // com.squareup.picasso.AbstractC20387w
    /* renamed from: c */
    public boolean mo59140c(C20385u c20385u) {
        if (c20385u.f69870e != 0) {
            return true;
        }
        return "android.resource".equals(c20385u.f69869d.getScheme());
    }

    @Override // com.squareup.picasso.AbstractC20387w
    /* renamed from: f */
    public AbstractC20387w.a mo59141f(C20385u c20385u, int i14) throws IOException {
        Resources resourcesM59189p = C20369e0.m59189p(this.f69916a, c20385u);
        return new AbstractC20387w.a(m59296j(resourcesM59189p, C20369e0.m59188o(resourcesM59189p, c20385u), c20385u), C20383s.e.DISK);
    }
}
