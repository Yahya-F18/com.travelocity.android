package pe0;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import be0.InterfaceC6428a;
import ce0.C8015g;
import ce0.InterfaceC8017i;
import ee0.InterfaceC24630u;
import fe0.InterfaceC27041d;
import le0.C43688e;

/* compiled from: GifFrameResourceDecoder.java */
/* renamed from: pe0.f */
/* loaded from: classes17.dex */
public final class C59961f implements InterfaceC8017i<InterfaceC6428a, Bitmap> {

    /* renamed from: a */
    public final InterfaceC27041d f238343a;

    public C59961f(InterfaceC27041d interfaceC27041d) {
        this.f238343a = interfaceC27041d;
    }

    @Override // ce0.InterfaceC8017i
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC24630u<Bitmap> mo33024a(@NonNull InterfaceC6428a interfaceC6428a, int i14, int i15, @NonNull C8015g c8015g) {
        return C43688e.m137147d(interfaceC6428a.mo27952e(), this.f238343a);
    }

    @Override // ce0.InterfaceC8017i
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean mo33025b(@NonNull InterfaceC6428a interfaceC6428a, @NonNull C8015g c8015g) {
        return true;
    }
}
