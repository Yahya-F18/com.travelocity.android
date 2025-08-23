package me0;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.data.InterfaceC8798e;
import java.nio.ByteBuffer;

/* compiled from: ByteBufferRewinder.java */
/* renamed from: me0.a */
/* loaded from: classes17.dex */
public class C52079a implements InterfaceC8798e<ByteBuffer> {

    /* renamed from: a */
    public final ByteBuffer f208393a;

    /* compiled from: ByteBufferRewinder.java */
    /* renamed from: me0.a$a */
    public static class a implements InterfaceC8798e.a<ByteBuffer> {
        @Override // com.bumptech.glide.load.data.InterfaceC8798e.a
        @NonNull
        /* renamed from: a */
        public Class<ByteBuffer> mo35256a() {
            return ByteBuffer.class;
        }

        @Override // com.bumptech.glide.load.data.InterfaceC8798e.a
        @NonNull
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public InterfaceC8798e<ByteBuffer> mo35257b(ByteBuffer byteBuffer) {
            return new C52079a(byteBuffer);
        }
    }

    public C52079a(ByteBuffer byteBuffer) {
        this.f208393a = byteBuffer;
    }

    @Override // com.bumptech.glide.load.data.InterfaceC8798e
    @NonNull
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public ByteBuffer mo35254a() {
        this.f208393a.position(0);
        return this.f208393a;
    }

    @Override // com.bumptech.glide.load.data.InterfaceC8798e
    public void cleanup() {
    }
}
