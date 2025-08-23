package pe0;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import be0.InterfaceC6428a;
import fe0.InterfaceC27039b;
import fe0.InterfaceC27041d;

/* compiled from: GifBitmapProvider.java */
/* renamed from: pe0.b */
/* loaded from: classes17.dex */
public final class C59957b implements InterfaceC6428a.a {

    /* renamed from: a */
    public final InterfaceC27041d f238340a;

    /* renamed from: b */
    public final InterfaceC27039b f238341b;

    public C59957b(InterfaceC27041d interfaceC27041d, InterfaceC27039b interfaceC27039b) {
        this.f238340a = interfaceC27041d;
        this.f238341b = interfaceC27039b;
    }

    @Override // be0.InterfaceC6428a.a
    @NonNull
    /* renamed from: a */
    public byte[] mo27956a(int i14) {
        InterfaceC27039b interfaceC27039b = this.f238341b;
        return interfaceC27039b == null ? new byte[i14] : (byte[]) interfaceC27039b.mo80236c(i14, byte[].class);
    }

    @Override // be0.InterfaceC6428a.a
    @NonNull
    /* renamed from: b */
    public Bitmap mo27957b(int i14, int i15, @NonNull Bitmap.Config config) {
        return this.f238340a.mo80245e(i14, i15, config);
    }

    @Override // be0.InterfaceC6428a.a
    /* renamed from: c */
    public void mo27958c(@NonNull Bitmap bitmap) {
        this.f238340a.mo80243c(bitmap);
    }

    @Override // be0.InterfaceC6428a.a
    @NonNull
    /* renamed from: d */
    public int[] mo27959d(int i14) {
        InterfaceC27039b interfaceC27039b = this.f238341b;
        return interfaceC27039b == null ? new int[i14] : (int[]) interfaceC27039b.mo80236c(i14, int[].class);
    }

    @Override // be0.InterfaceC6428a.a
    /* renamed from: e */
    public void mo27960e(@NonNull byte[] bArr) {
        InterfaceC27039b interfaceC27039b = this.f238341b;
        if (interfaceC27039b == null) {
            return;
        }
        interfaceC27039b.put(bArr);
    }

    @Override // be0.InterfaceC6428a.a
    /* renamed from: f */
    public void mo27961f(@NonNull int[] iArr) {
        InterfaceC27039b interfaceC27039b = this.f238341b;
        if (interfaceC27039b == null) {
            return;
        }
        interfaceC27039b.put(iArr);
    }
}
