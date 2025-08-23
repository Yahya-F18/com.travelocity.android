package androidx.media3.exoplayer.mediacodec;

import androidx.media3.common.util.C4197k0;
import androidx.media3.common.util.C4203p;
import androidx.media3.exoplayer.mediacodec.C4391a;
import androidx.media3.exoplayer.mediacodec.C4396f;
import androidx.media3.exoplayer.mediacodec.InterfaceC4393c;
import java.io.IOException;
import p200e5.C24025v;

/* compiled from: DefaultMediaCodecAdapterFactory.java */
/* renamed from: androidx.media3.exoplayer.mediacodec.b */
/* loaded from: classes.dex */
public final class C4392b implements InterfaceC4393c.b {

    /* renamed from: a */
    public int f24303a = 0;

    /* renamed from: b */
    public boolean f24304b = true;

    @Override // androidx.media3.exoplayer.mediacodec.InterfaceC4393c.b
    /* renamed from: a */
    public InterfaceC4393c mo20775a(InterfaceC4393c.a aVar) throws IOException {
        int i14;
        int i15 = C4197k0.f23020a;
        if (i15 < 23 || ((i14 = this.f24303a) != 1 && (i14 != 0 || i15 < 31))) {
            return new C4396f.b().mo20775a(aVar);
        }
        int iM70759k = C24025v.m70759k(aVar.f24307c.f22776l);
        C4203p.m19340f("DMCodecAdapterFactory", "Creating an asynchronous MediaCodec adapter for track type " + C4197k0.m19300v0(iM70759k));
        C4391a.b bVar = new C4391a.b(iM70759k);
        bVar.m20777e(this.f24304b);
        return bVar.mo20775a(aVar);
    }

    /* renamed from: b */
    public C4392b m20778b() {
        this.f24303a = 1;
        return this;
    }
}
