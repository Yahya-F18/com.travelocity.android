package com.squareup.picasso;

import android.content.Context;
import com.squareup.picasso.AbstractC20387w;
import com.squareup.picasso.C20383s;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: ContentStreamRequestHandler.java */
/* renamed from: com.squareup.picasso.g */
/* loaded from: classes11.dex */
public class C20371g extends AbstractC20387w {

    /* renamed from: a */
    public final Context f69790a;

    public C20371g(Context context) {
        this.f69790a = context;
    }

    @Override // com.squareup.picasso.AbstractC20387w
    /* renamed from: c */
    public boolean mo59140c(C20385u c20385u) {
        return "content".equals(c20385u.f69869d.getScheme());
    }

    @Override // com.squareup.picasso.AbstractC20387w
    /* renamed from: f */
    public AbstractC20387w.a mo59141f(C20385u c20385u, int i14) throws IOException {
        return new AbstractC20387w.a(m59204j(c20385u), C20383s.e.DISK);
    }

    /* renamed from: j */
    public InputStream m59204j(C20385u c20385u) throws FileNotFoundException {
        return this.f69790a.getContentResolver().openInputStream(c20385u.f69869d);
    }
}
