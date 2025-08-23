package p037b6;

import androidx.media3.common.C4165a;
import androidx.media3.common.util.C4212y;
import java.io.EOFException;
import java.io.IOException;
import p037b6.InterfaceC6086n0;
import p200e5.InterfaceC24014k;

/* compiled from: DummyTrackOutput.java */
/* renamed from: b6.p */
/* loaded from: classes12.dex */
public final class C6089p implements InterfaceC6086n0 {

    /* renamed from: a */
    public final byte[] f31889a = new byte[4096];

    @Override // p037b6.InterfaceC6086n0
    /* renamed from: a */
    public void mo21324a(C4212y c4212y, int i14, int i15) {
        c4212y.m19402V(i14);
    }

    @Override // p037b6.InterfaceC6086n0
    /* renamed from: c */
    public int mo21327c(InterfaceC24014k interfaceC24014k, int i14, boolean z14, int i15) throws IOException {
        int i16 = interfaceC24014k.read(this.f31889a, 0, Math.min(this.f31889a.length, i14));
        if (i16 != -1) {
            return i16;
        }
        if (z14) {
            return -1;
        }
        throw new EOFException();
    }

    @Override // p037b6.InterfaceC6086n0
    /* renamed from: f */
    public void mo21330f(C4165a c4165a) {
    }

    @Override // p037b6.InterfaceC6086n0
    /* renamed from: e */
    public void mo21329e(long j14, int i14, int i15, int i16, InterfaceC6086n0.a aVar) {
    }
}
