package com.squareup.picasso;

import android.content.Context;
import android.content.res.AssetManager;
import android.net.Uri;
import com.squareup.picasso.AbstractC20387w;
import com.squareup.picasso.C20383s;
import java.io.IOException;

/* compiled from: AssetRequestHandler.java */
/* renamed from: com.squareup.picasso.b */
/* loaded from: classes11.dex */
public class C20362b extends AbstractC20387w {

    /* renamed from: b */
    public static final int f69753b = 22;

    /* renamed from: a */
    public final AssetManager f69754a;

    public C20362b(Context context) {
        this.f69754a = context.getAssets();
    }

    /* renamed from: j */
    public static String m59139j(C20385u c20385u) {
        return c20385u.f69869d.toString().substring(f69753b);
    }

    @Override // com.squareup.picasso.AbstractC20387w
    /* renamed from: c */
    public boolean mo59140c(C20385u c20385u) {
        Uri uri = c20385u.f69869d;
        return "file".equals(uri.getScheme()) && !uri.getPathSegments().isEmpty() && "android_asset".equals(uri.getPathSegments().get(0));
    }

    @Override // com.squareup.picasso.AbstractC20387w
    /* renamed from: f */
    public AbstractC20387w.a mo59141f(C20385u c20385u, int i14) throws IOException {
        return new AbstractC20387w.a(this.f69754a.open(m59139j(c20385u)), C20383s.e.DISK);
    }
}
