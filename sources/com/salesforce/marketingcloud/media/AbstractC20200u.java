package com.salesforce.marketingcloud.media;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.Drawable;
import com.salesforce.marketingcloud.media.C20194o;
import com.salesforce.marketingcloud.util.C20349e;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;

@SuppressLint({"UnknownNullness"})
/* renamed from: com.salesforce.marketingcloud.media.u */
/* loaded from: classes11.dex */
public abstract class AbstractC20200u {

    /* renamed from: com.salesforce.marketingcloud.media.u$a */
    public interface a {
        /* renamed from: a */
        void mo58285a(b bVar);

        /* renamed from: a */
        void mo58286a(Throwable th4);
    }

    /* renamed from: com.salesforce.marketingcloud.media.u$b */
    public static final class b {

        /* renamed from: a */
        private final C20194o.b f69017a;

        /* renamed from: b */
        private final Bitmap f69018b;

        /* renamed from: c */
        private final Drawable f69019c;

        private b(Bitmap bitmap, Drawable drawable, C20194o.b bVar) {
            this.f69018b = bitmap;
            this.f69019c = drawable;
            this.f69017a = bVar;
        }

        /* renamed from: a */
        public Bitmap m58344a() {
            return this.f69018b;
        }

        /* renamed from: b */
        public Drawable m58345b() {
            return this.f69019c;
        }

        /* renamed from: c */
        public C20194o.b m58346c() {
            return this.f69017a;
        }

        /* renamed from: d */
        public boolean m58347d() {
            return this.f69018b != null;
        }

        /* renamed from: e */
        public boolean m58348e() {
            return this.f69019c != null;
        }

        public b(Bitmap bitmap, C20194o.b bVar) {
            this(bitmap, null, bVar);
        }

        public b(Drawable drawable, C20194o.b bVar) {
            this(null, drawable, bVar);
        }
    }

    /* renamed from: a */
    public static void m58340a(int i14, int i15, int i16, int i17, BitmapFactory.Options options) {
        int iMin;
        double d14;
        if (i17 > i15 || i16 > i14) {
            if (i15 == 0) {
                d14 = i16 / i14;
            } else if (i14 == 0) {
                d14 = i17 / i15;
            } else {
                iMin = Math.min((int) Math.floor(i17 / i15), (int) Math.floor(i16 / i14));
            }
            iMin = (int) Math.floor(d14);
        } else {
            iMin = 1;
        }
        options.inSampleSize = iMin;
        options.inJustDecodeBounds = false;
    }

    /* renamed from: b */
    public static BitmapFactory.Options m58343b(C20198s c20198s) {
        if (!c20198s.m58312d()) {
            return null;
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        return options;
    }

    /* renamed from: a */
    public abstract void mo58263a(C20194o c20194o, C20198s c20198s, a aVar) throws IOException;

    /* renamed from: a */
    public abstract boolean mo58264a(C20198s c20198s);

    /* renamed from: a */
    private static void m58341a(int i14, int i15, BitmapFactory.Options options) {
        m58340a(i14, i15, options.outWidth, options.outHeight, options);
    }

    /* renamed from: a */
    public static Bitmap m58339a(InputStream inputStream, C20198s c20198s) throws IOException {
        BitmapFactory.Options optionsM58343b = m58343b(c20198s);
        boolean zM58342a = m58342a(optionsM58343b);
        byte[] bArrM59052a = C20349e.m59052a(inputStream);
        if (zM58342a) {
            BitmapFactory.decodeStream(new ByteArrayInputStream(bArrM59052a), null, optionsM58343b);
            m58341a(c20198s.f68991e, c20198s.f68992f, optionsM58343b);
        }
        Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(new ByteArrayInputStream(bArrM59052a), null, optionsM58343b);
        if (bitmapDecodeStream != null) {
            return bitmapDecodeStream;
        }
        throw new IOException("Failed to decode bitmap");
    }

    /* renamed from: a */
    public static boolean m58342a(BitmapFactory.Options options) {
        return options != null && options.inJustDecodeBounds;
    }
}
