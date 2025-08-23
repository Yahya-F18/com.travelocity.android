package com.bumptech.glide.load.data;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.data.InterfaceC8798e;
import fe0.InterfaceC27039b;
import java.io.IOException;
import java.io.InputStream;
import le0.C43705v;

/* compiled from: InputStreamRewinder.java */
/* renamed from: com.bumptech.glide.load.data.k */
/* loaded from: classes17.dex */
public final class C8804k implements InterfaceC8798e<InputStream> {

    /* renamed from: a */
    public final C43705v f44097a;

    /* compiled from: InputStreamRewinder.java */
    /* renamed from: com.bumptech.glide.load.data.k$a */
    public static final class a implements InterfaceC8798e.a<InputStream> {

        /* renamed from: a */
        public final InterfaceC27039b f44098a;

        public a(InterfaceC27039b interfaceC27039b) {
            this.f44098a = interfaceC27039b;
        }

        @Override // com.bumptech.glide.load.data.InterfaceC8798e.a
        @NonNull
        /* renamed from: a */
        public Class<InputStream> mo35256a() {
            return InputStream.class;
        }

        @Override // com.bumptech.glide.load.data.InterfaceC8798e.a
        @NonNull
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public InterfaceC8798e<InputStream> mo35257b(InputStream inputStream) {
            return new C8804k(inputStream, this.f44098a);
        }
    }

    public C8804k(InputStream inputStream, InterfaceC27039b interfaceC27039b) {
        C43705v c43705v = new C43705v(inputStream, interfaceC27039b);
        this.f44097a = c43705v;
        c43705v.mark(5242880);
    }

    /* renamed from: b */
    public void m35285b() {
        this.f44097a.m137211b();
    }

    @Override // com.bumptech.glide.load.data.InterfaceC8798e
    @NonNull
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public InputStream mo35254a() throws IOException {
        this.f44097a.reset();
        return this.f44097a;
    }

    @Override // com.bumptech.glide.load.data.InterfaceC8798e
    public void cleanup() {
        this.f44097a.release();
    }
}
