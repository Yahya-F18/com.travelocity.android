package com.squareup.picasso;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.NetworkInfo;
import com.squareup.picasso.C20383s;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: RequestHandler.java */
/* renamed from: com.squareup.picasso.w */
/* loaded from: classes11.dex */
public abstract class AbstractC20387w {

    /* compiled from: RequestHandler.java */
    /* renamed from: com.squareup.picasso.w$a */
    public static final class a {

        /* renamed from: a */
        public final C20383s.e f69912a;

        /* renamed from: b */
        public final Bitmap f69913b;

        /* renamed from: c */
        public final InputStream f69914c;

        /* renamed from: d */
        public final int f69915d;

        public a(Bitmap bitmap, C20383s.e eVar) {
            this((Bitmap) C20369e0.m59178e(bitmap, "bitmap == null"), null, eVar, 0);
        }

        /* renamed from: a */
        public Bitmap m59292a() {
            return this.f69913b;
        }

        /* renamed from: b */
        public int m59293b() {
            return this.f69915d;
        }

        /* renamed from: c */
        public C20383s.e m59294c() {
            return this.f69912a;
        }

        /* renamed from: d */
        public InputStream m59295d() {
            return this.f69914c;
        }

        public a(InputStream inputStream, C20383s.e eVar) {
            this(null, (InputStream) C20369e0.m59178e(inputStream, "stream == null"), eVar, 0);
        }

        public a(Bitmap bitmap, InputStream inputStream, C20383s.e eVar, int i14) {
            if ((inputStream != null) ^ (bitmap != null)) {
                this.f69913b = bitmap;
                this.f69914c = inputStream;
                this.f69912a = (C20383s.e) C20369e0.m59178e(eVar, "loadedFrom == null");
                this.f69915d = i14;
                return;
            }
            throw new AssertionError();
        }
    }

    /* renamed from: a */
    public static void m59288a(int i14, int i15, int i16, int i17, BitmapFactory.Options options, C20385u c20385u) {
        int iMax;
        double dFloor;
        if (i17 > i15 || i16 > i14) {
            if (i15 == 0) {
                dFloor = Math.floor(i16 / i14);
            } else if (i14 == 0) {
                dFloor = Math.floor(i17 / i15);
            } else {
                int iFloor = (int) Math.floor(i17 / i15);
                int iFloor2 = (int) Math.floor(i16 / i14);
                iMax = c20385u.f69876k ? Math.max(iFloor, iFloor2) : Math.min(iFloor, iFloor2);
            }
            iMax = (int) dFloor;
        } else {
            iMax = 1;
        }
        options.inSampleSize = iMax;
        options.inJustDecodeBounds = false;
    }

    /* renamed from: b */
    public static void m59289b(int i14, int i15, BitmapFactory.Options options, C20385u c20385u) {
        m59288a(i14, i15, options.outWidth, options.outHeight, options, c20385u);
    }

    /* renamed from: d */
    public static BitmapFactory.Options m59290d(C20385u c20385u) {
        boolean zM59259c = c20385u.m59259c();
        boolean z14 = c20385u.f69882q != null;
        if (!zM59259c && !z14) {
            return null;
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = zM59259c;
        if (z14) {
            options.inPreferredConfig = c20385u.f69882q;
        }
        return options;
    }

    /* renamed from: g */
    public static boolean m59291g(BitmapFactory.Options options) {
        return options != null && options.inJustDecodeBounds;
    }

    /* renamed from: c */
    public abstract boolean mo59140c(C20385u c20385u);

    /* renamed from: e */
    public int mo59221e() {
        return 0;
    }

    /* renamed from: f */
    public abstract a mo59141f(C20385u c20385u, int i14) throws IOException;

    /* renamed from: h */
    public boolean mo59222h(boolean z14, NetworkInfo networkInfo) {
        return false;
    }

    /* renamed from: i */
    public boolean mo59223i() {
        return false;
    }
}
