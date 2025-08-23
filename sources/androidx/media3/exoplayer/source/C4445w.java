package androidx.media3.exoplayer.source;

import android.net.Uri;
import androidx.media3.common.C4165a;
import androidx.media3.common.util.C4176a;
import androidx.media3.datasource.InterfaceC4223a;
import androidx.media3.exoplayer.source.InterfaceC4434l;
import androidx.media3.exoplayer.upstream.C4461a;
import androidx.media3.exoplayer.upstream.InterfaceC4462b;
import mm3.C52603k;
import nm3.AbstractC55507l0;
import p200e5.AbstractC23998b0;
import p200e5.C24023t;
import p336j5.C36137f;
import p336j5.InterfaceC36146o;
import p632u5.C74780e0;
import p765y5.InterfaceC84841b;

/* compiled from: SingleSampleMediaSource.java */
/* renamed from: androidx.media3.exoplayer.source.w */
/* loaded from: classes.dex */
public final class C4445w extends AbstractC4423a {

    /* renamed from: h */
    public final C36137f f24770h;

    /* renamed from: i */
    public final InterfaceC4223a.a f24771i;

    /* renamed from: j */
    public final C4165a f24772j;

    /* renamed from: k */
    public final long f24773k;

    /* renamed from: l */
    public final InterfaceC4462b f24774l;

    /* renamed from: m */
    public final boolean f24775m;

    /* renamed from: n */
    public final AbstractC23998b0 f24776n;

    /* renamed from: o */
    public final C24023t f24777o;

    /* renamed from: p */
    public InterfaceC36146o f24778p;

    /* compiled from: SingleSampleMediaSource.java */
    /* renamed from: androidx.media3.exoplayer.source.w$b */
    public static final class b {

        /* renamed from: a */
        public final InterfaceC4223a.a f24779a;

        /* renamed from: b */
        public InterfaceC4462b f24780b = new C4461a();

        /* renamed from: c */
        public boolean f24781c = true;

        /* renamed from: d */
        public Object f24782d;

        /* renamed from: e */
        public String f24783e;

        public b(InterfaceC4223a.a aVar) {
            this.f24779a = (InterfaceC4223a.a) C4176a.m19074e(aVar);
        }

        /* renamed from: a */
        public C4445w m21358a(C24023t.k kVar, long j14) {
            return new C4445w(this.f24783e, kVar, this.f24779a, j14, this.f24780b, this.f24781c, this.f24782d);
        }

        /* renamed from: b */
        public b m21359b(InterfaceC4462b interfaceC4462b) {
            if (interfaceC4462b == null) {
                interfaceC4462b = new C4461a();
            }
            this.f24780b = interfaceC4462b;
            return this;
        }
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4434l
    /* renamed from: b */
    public C24023t mo20404b() {
        return this.f24777o;
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4434l
    /* renamed from: d */
    public void mo20405d(InterfaceC4433k interfaceC4433k) {
        ((C4444v) interfaceC4433k).m21353o();
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4434l
    /* renamed from: q */
    public InterfaceC4433k mo20409q(InterfaceC4434l.b bVar, InterfaceC84841b interfaceC84841b, long j14) {
        return new C4444v(this.f24770h, this.f24771i, this.f24778p, this.f24772j, this.f24773k, this.f24774l, m21059u(bVar), this.f24775m);
    }

    @Override // androidx.media3.exoplayer.source.AbstractC4423a
    /* renamed from: z */
    public void mo20410z(InterfaceC36146o interfaceC36146o) {
        this.f24778p = interfaceC36146o;
        m21047A(this.f24776n);
    }

    public C4445w(String str, C24023t.k kVar, InterfaceC4223a.a aVar, long j14, InterfaceC4462b interfaceC4462b, boolean z14, Object obj) {
        this.f24771i = aVar;
        this.f24773k = j14;
        this.f24774l = interfaceC4462b;
        this.f24775m = z14;
        C24023t c24023tM70689a = new C24023t.c().m70695g(Uri.EMPTY).m70692d(kVar.f84689a.toString()).m70693e(AbstractC55507l0.m172889B(kVar)).m70694f(obj).m70689a();
        this.f24777o = c24023tM70689a;
        C4165a.b bVarM18921Y = new C4165a.b().m18931i0((String) C52603k.m165254a(kVar.f84690b, "text/x-unknown")).m18922Z(kVar.f84691c).m18933k0(kVar.f84692d).m18929g0(kVar.f84693e).m18921Y(kVar.f84694f);
        String str2 = kVar.f84695g;
        this.f24772j = bVarM18921Y.m18919W(str2 != null ? str2 : str).m18904H();
        this.f24770h = new C36137f.b().m108199i(kVar.f84689a).m108192b(1).m108191a();
        this.f24776n = new C74780e0(j14, true, false, false, null, c24023tM70689a);
    }

    @Override // androidx.media3.exoplayer.source.AbstractC4423a
    /* renamed from: B */
    public void mo20398B() {
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4434l
    /* renamed from: f */
    public void mo20406f() {
    }
}
