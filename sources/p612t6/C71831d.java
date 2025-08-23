package p612t6;

import androidx.media3.common.ParserException;
import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4212y;
import java.io.IOException;
import p037b6.C6076i0;
import p037b6.InterfaceC6086n0;
import p037b6.InterfaceC6091q;
import p037b6.InterfaceC6093r;
import p037b6.InterfaceC6095s;
import p037b6.InterfaceC6098v;

/* compiled from: OggExtractor.java */
/* renamed from: t6.d */
/* loaded from: classes12.dex */
public class C71831d implements InterfaceC6091q {

    /* renamed from: d */
    public static final InterfaceC6098v f287935d = new InterfaceC6098v() { // from class: t6.c
        @Override // p037b6.InterfaceC6098v
        /* renamed from: d */
        public final InterfaceC6091q[] mo27002d() {
            return C71831d.m224207c();
        }
    };

    /* renamed from: a */
    public InterfaceC6095s f287936a;

    /* renamed from: b */
    public AbstractC71836i f287937b;

    /* renamed from: c */
    public boolean f287938c;

    /* renamed from: c */
    public static /* synthetic */ InterfaceC6091q[] m224207c() {
        return new InterfaceC6091q[]{new C71831d()};
    }

    /* renamed from: f */
    public static C4212y m224208f(C4212y c4212y) {
        c4212y.m19401U(0);
        return c4212y;
    }

    @Override // p037b6.InterfaceC6091q
    /* renamed from: a */
    public void mo21118a(long j14, long j15) {
        AbstractC71836i abstractC71836i = this.f287937b;
        if (abstractC71836i != null) {
            abstractC71836i.m224231m(j14, j15);
        }
    }

    @Override // p037b6.InterfaceC6091q
    /* renamed from: b */
    public void mo21119b(InterfaceC6095s interfaceC6095s) {
        this.f287936a = interfaceC6095s;
    }

    @Override // p037b6.InterfaceC6091q
    /* renamed from: e */
    public int mo21120e(InterfaceC6093r interfaceC6093r, C6076i0 c6076i0) throws IOException {
        C4176a.m19078i(this.f287936a);
        if (this.f287937b == null) {
            if (!m224209h(interfaceC6093r)) {
                throw ParserException.m18851a("Failed to determine bitstream type", null);
            }
            interfaceC6093r.mo26885j();
        }
        if (!this.f287938c) {
            InterfaceC6086n0 interfaceC6086n0Mo21255m = this.f287936a.mo21255m(0, 1);
            this.f287936a.mo21254k();
            this.f287937b.m224225d(this.f287936a, interfaceC6086n0Mo21255m);
            this.f287938c = true;
        }
        return this.f287937b.m224227g(interfaceC6093r, c6076i0);
    }

    @Override // p037b6.InterfaceC6091q
    /* renamed from: g */
    public boolean mo21121g(InterfaceC6093r interfaceC6093r) throws IOException {
        try {
            return m224209h(interfaceC6093r);
        } catch (ParserException unused) {
            return false;
        }
    }

    /* renamed from: h */
    public final boolean m224209h(InterfaceC6093r interfaceC6093r) throws IOException {
        C71833f c71833f = new C71833f();
        if (c71833f.m224216a(interfaceC6093r, true) && (c71833f.f287945b & 2) == 2) {
            int iMin = Math.min(c71833f.f287952i, 8);
            C4212y c4212y = new C4212y(iMin);
            interfaceC6093r.mo26883h(c4212y.m19408e(), 0, iMin);
            if (C71829b.m224201p(m224208f(c4212y))) {
                this.f287937b = new C71829b();
            } else if (C71837j.m224235r(m224208f(c4212y))) {
                this.f287937b = new C71837j();
            } else if (C71835h.m224221o(m224208f(c4212y))) {
                this.f287937b = new C71835h();
            }
            return true;
        }
        return false;
    }

    @Override // p037b6.InterfaceC6091q
    public void release() {
    }
}
