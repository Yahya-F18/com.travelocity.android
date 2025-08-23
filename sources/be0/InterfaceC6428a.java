package be0;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import java.nio.ByteBuffer;

/* compiled from: GifDecoder.java */
/* renamed from: be0.a */
/* loaded from: classes17.dex */
public interface InterfaceC6428a {

    /* compiled from: GifDecoder.java */
    /* renamed from: be0.a$a */
    public interface a {
        @NonNull
        /* renamed from: a */
        byte[] mo27956a(int i14);

        @NonNull
        /* renamed from: b */
        Bitmap mo27957b(int i14, int i15, @NonNull Bitmap.Config config);

        /* renamed from: c */
        void mo27958c(@NonNull Bitmap bitmap);

        @NonNull
        /* renamed from: d */
        int[] mo27959d(int i14);

        /* renamed from: e */
        void mo27960e(@NonNull byte[] bArr);

        /* renamed from: f */
        void mo27961f(@NonNull int[] iArr);
    }

    /* renamed from: a */
    void mo27948a(@NonNull Bitmap.Config config);

    /* renamed from: b */
    void mo27949b();

    /* renamed from: c */
    int mo27950c();

    void clear();

    /* renamed from: d */
    int mo27951d();

    /* renamed from: e */
    Bitmap mo27952e();

    /* renamed from: f */
    void mo27953f();

    /* renamed from: g */
    int mo27954g();

    @NonNull
    ByteBuffer getData();

    /* renamed from: h */
    int mo27955h();
}
