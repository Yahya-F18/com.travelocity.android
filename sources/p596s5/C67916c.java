package p596s5;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.media3.common.C4165a;
import androidx.media3.common.Metadata;
import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4197k0;
import androidx.media3.exoplayer.AbstractC4310d;
import androidx.media3.exoplayer.C4350h1;
import androidx.media3.exoplayer.InterfaceC4370j2;
import androidx.media3.exoplayer.source.InterfaceC4434l;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import p337j6.C36163b;
import p337j6.InterfaceC36162a;

/* compiled from: MetadataRenderer.java */
/* renamed from: s5.c */
/* loaded from: classes.dex */
public final class C67916c extends AbstractC4310d implements Handler.Callback {

    /* renamed from: A */
    public boolean f271520A;

    /* renamed from: B */
    public boolean f271521B;

    /* renamed from: C */
    public long f271522C;

    /* renamed from: D */
    public Metadata f271523D;

    /* renamed from: E */
    public long f271524E;

    /* renamed from: u */
    public final InterfaceC67914a f271525u;

    /* renamed from: v */
    public final InterfaceC67915b f271526v;

    /* renamed from: w */
    public final Handler f271527w;

    /* renamed from: x */
    public final C36163b f271528x;

    /* renamed from: y */
    public final boolean f271529y;

    /* renamed from: z */
    public InterfaceC36162a f271530z;

    public C67916c(InterfaceC67915b interfaceC67915b, Looper looper) {
        this(interfaceC67915b, looper, InterfaceC67914a.f271519a);
    }

    @Override // androidx.media3.exoplayer.AbstractC4310d
    /* renamed from: Z */
    public void mo784Z() {
        this.f271523D = null;
        this.f271530z = null;
        this.f271524E = -9223372036854775807L;
    }

    @Override // androidx.media3.exoplayer.InterfaceC4370j2
    /* renamed from: a */
    public int mo785a(C4165a c4165a) {
        if (this.f271525u.mo213194a(c4165a)) {
            return InterfaceC4370j2.m20567h(c4165a.f22763H == 0 ? 4 : 2);
        }
        return InterfaceC4370j2.m20567h(0);
    }

    @Override // androidx.media3.exoplayer.InterfaceC4366i2
    /* renamed from: b */
    public boolean mo786b() {
        return this.f271521B;
    }

    @Override // androidx.media3.exoplayer.AbstractC4310d
    /* renamed from: c0 */
    public void mo787c0(long j14, boolean z14) {
        this.f271523D = null;
        this.f271520A = false;
        this.f271521B = false;
    }

    @Override // androidx.media3.exoplayer.InterfaceC4366i2
    /* renamed from: f */
    public void mo788f(long j14, long j15) {
        boolean zM213200r0 = true;
        while (zM213200r0) {
            m213201s0();
            zM213200r0 = m213200r0(j14);
        }
    }

    @Override // androidx.media3.exoplayer.InterfaceC4366i2, androidx.media3.exoplayer.InterfaceC4370j2
    public String getName() {
        return "MetadataRenderer";
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (message.what != 0) {
            throw new IllegalStateException();
        }
        m213199q0((Metadata) message.obj);
        return true;
    }

    @Override // androidx.media3.exoplayer.AbstractC4310d
    /* renamed from: i0 */
    public void mo789i0(C4165a[] c4165aArr, long j14, long j15, InterfaceC4434l.b bVar) {
        this.f271530z = this.f271525u.mo213195b(c4165aArr[0]);
        Metadata metadata = this.f271523D;
        if (metadata != null) {
            this.f271523D = metadata.m18843c((metadata.f22701e + this.f271524E) - j15);
        }
        this.f271524E = j15;
    }

    @Override // androidx.media3.exoplayer.InterfaceC4366i2
    public boolean isReady() {
        return true;
    }

    /* renamed from: n0 */
    public final void m213196n0(Metadata metadata, List<Metadata.Entry> list) {
        for (int i14 = 0; i14 < metadata.m18845e(); i14++) {
            C4165a c4165aMo18848Z = metadata.m18844d(i14).mo18848Z();
            if (c4165aMo18848Z == null || !this.f271525u.mo213194a(c4165aMo18848Z)) {
                list.add(metadata.m18844d(i14));
            } else {
                InterfaceC36162a interfaceC36162aMo213195b = this.f271525u.mo213195b(c4165aMo18848Z);
                byte[] bArr = (byte[]) C4176a.m19074e(metadata.m18844d(i14).mo18847J());
                this.f271528x.mo19539m();
                this.f271528x.m19541z(bArr.length);
                ((ByteBuffer) C4197k0.m19260i(this.f271528x.f23225g)).put(bArr);
                this.f271528x.m19536A();
                Metadata metadataMo108224a = interfaceC36162aMo213195b.mo108224a(this.f271528x);
                if (metadataMo108224a != null) {
                    m213196n0(metadataMo108224a, list);
                }
            }
        }
    }

    /* renamed from: o0 */
    public final long m213197o0(long j14) {
        C4176a.m19076g(j14 != -9223372036854775807L);
        C4176a.m19076g(this.f271524E != -9223372036854775807L);
        return j14 - this.f271524E;
    }

    /* renamed from: p0 */
    public final void m213198p0(Metadata metadata) {
        Handler handler = this.f271527w;
        if (handler != null) {
            handler.obtainMessage(0, metadata).sendToTarget();
        } else {
            m213199q0(metadata);
        }
    }

    /* renamed from: q0 */
    public final void m213199q0(Metadata metadata) {
        this.f271526v.onMetadata(metadata);
    }

    /* renamed from: r0 */
    public final boolean m213200r0(long j14) {
        boolean z14;
        Metadata metadata = this.f271523D;
        if (metadata == null || (!this.f271529y && metadata.f22701e > m213197o0(j14))) {
            z14 = false;
        } else {
            m213198p0(this.f271523D);
            this.f271523D = null;
            z14 = true;
        }
        if (this.f271520A && this.f271523D == null) {
            this.f271521B = true;
        }
        return z14;
    }

    /* renamed from: s0 */
    public final void m213201s0() {
        if (this.f271520A || this.f271523D != null) {
            return;
        }
        this.f271528x.mo19539m();
        C4350h1 c4350h1M19954T = m19954T();
        int iM19967k0 = m19967k0(c4350h1M19954T, this.f271528x, 0);
        if (iM19967k0 != -4) {
            if (iM19967k0 == -5) {
                this.f271522C = ((C4165a) C4176a.m19074e(c4350h1M19954T.f23928b)).f22780p;
                return;
            }
            return;
        }
        if (this.f271528x.m135584t()) {
            this.f271520A = true;
            return;
        }
        if (this.f271528x.f23227i >= m19956V()) {
            C36163b c36163b = this.f271528x;
            c36163b.f138768m = this.f271522C;
            c36163b.m19536A();
            Metadata metadataMo108224a = ((InterfaceC36162a) C4197k0.m19260i(this.f271530z)).mo108224a(this.f271528x);
            if (metadataMo108224a != null) {
                ArrayList arrayList = new ArrayList(metadataMo108224a.m18845e());
                m213196n0(metadataMo108224a, arrayList);
                if (arrayList.isEmpty()) {
                    return;
                }
                this.f271523D = new Metadata(m213197o0(this.f271528x.f23227i), arrayList);
            }
        }
    }

    public C67916c(InterfaceC67915b interfaceC67915b, Looper looper, InterfaceC67914a interfaceC67914a) {
        this(interfaceC67915b, looper, interfaceC67914a, false);
    }

    public C67916c(InterfaceC67915b interfaceC67915b, Looper looper, InterfaceC67914a interfaceC67914a, boolean z14) {
        super(5);
        this.f271526v = (InterfaceC67915b) C4176a.m19074e(interfaceC67915b);
        this.f271527w = looper == null ? null : C4197k0.m19311z(looper, this);
        this.f271525u = (InterfaceC67914a) C4176a.m19074e(interfaceC67914a);
        this.f271529y = z14;
        this.f271528x = new C36163b();
        this.f271524E = -9223372036854775807L;
    }
}
