package com.squareup.picasso;

import android.content.Context;
import android.media.ExifInterface;
import android.net.Uri;
import com.squareup.picasso.AbstractC20387w;
import com.squareup.picasso.C20383s;
import java.io.IOException;

/* compiled from: FileRequestHandler.java */
/* renamed from: com.squareup.picasso.i */
/* loaded from: classes11.dex */
public class C20373i extends C20371g {
    public C20373i(Context context) {
        super(context);
    }

    /* renamed from: k */
    public static int m59206k(Uri uri) throws IOException {
        int attributeInt = new ExifInterface(uri.getPath()).getAttributeInt("Orientation", 1);
        if (attributeInt == 3) {
            return 180;
        }
        if (attributeInt != 6) {
            return attributeInt != 8 ? 0 : 270;
        }
        return 90;
    }

    @Override // com.squareup.picasso.C20371g, com.squareup.picasso.AbstractC20387w
    /* renamed from: c */
    public boolean mo59140c(C20385u c20385u) {
        return "file".equals(c20385u.f69869d.getScheme());
    }

    @Override // com.squareup.picasso.C20371g, com.squareup.picasso.AbstractC20387w
    /* renamed from: f */
    public AbstractC20387w.a mo59141f(C20385u c20385u, int i14) throws IOException {
        return new AbstractC20387w.a(null, m59204j(c20385u), C20383s.e.DISK, m59206k(c20385u.f69869d));
    }
}
