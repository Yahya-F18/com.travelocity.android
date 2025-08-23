package com.squareup.picasso;

import android.graphics.Bitmap;
import android.net.Uri;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes11.dex */
public interface Downloader {

    public static class ResponseException extends IOException {

        /* renamed from: d */
        public final boolean f69726d;

        /* renamed from: e */
        public final int f69727e;

        public ResponseException(String str, int i14, int i15) {
            super(str);
            this.f69726d = EnumC20380p.m59218a(i14);
            this.f69727e = i15;
        }
    }

    /* renamed from: com.squareup.picasso.Downloader$a */
    public static class C20359a {

        /* renamed from: a */
        public final InputStream f69728a;

        /* renamed from: b */
        public final Bitmap f69729b;

        /* renamed from: c */
        public final boolean f69730c;

        /* renamed from: d */
        public final long f69731d;

        public C20359a(InputStream inputStream, boolean z14, long j14) {
            if (inputStream == null) {
                throw new IllegalArgumentException("Stream may not be null.");
            }
            this.f69728a = inputStream;
            this.f69729b = null;
            this.f69730c = z14;
            this.f69731d = j14;
        }

        @Deprecated
        /* renamed from: a */
        public Bitmap m59119a() {
            return this.f69729b;
        }

        /* renamed from: b */
        public long m59120b() {
            return this.f69731d;
        }

        /* renamed from: c */
        public InputStream m59121c() {
            return this.f69728a;
        }
    }

    /* renamed from: a */
    C20359a mo59118a(Uri uri, int i14) throws IOException;
}
