package p465o5;

import androidx.media3.common.C4165a;
import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4185e0;
import java.io.IOException;
import p037b6.C6076i0;
import p037b6.InterfaceC6091q;
import p037b6.InterfaceC6093r;
import p037b6.InterfaceC6095s;
import p202e7.C24255b;
import p202e7.C24261e;
import p202e7.C24267h;
import p202e7.C24268h0;
import p565r6.C63714f;
import p597s6.C67937g;
import p664v6.InterfaceC77309r;

/* compiled from: BundledHlsMediaChunkExtractor.java */
/* renamed from: o5.b */
/* loaded from: classes.dex */
public final class C56985b implements InterfaceC56994k {

    /* renamed from: f */
    public static final C6076i0 f225761f = new C6076i0();

    /* renamed from: a */
    public final InterfaceC6091q f225762a;

    /* renamed from: b */
    public final C4165a f225763b;

    /* renamed from: c */
    public final C4185e0 f225764c;

    /* renamed from: d */
    public final InterfaceC77309r.a f225765d;

    /* renamed from: e */
    public final boolean f225766e;

    public C56985b(InterfaceC6091q interfaceC6091q, C4165a c4165a, C4185e0 c4185e0, InterfaceC77309r.a aVar, boolean z14) {
        this.f225762a = interfaceC6091q;
        this.f225763b = c4165a;
        this.f225764c = c4185e0;
        this.f225765d = aVar;
        this.f225766e = z14;
    }

    @Override // p465o5.InterfaceC56994k
    /* renamed from: a */
    public boolean mo177654a(InterfaceC6093r interfaceC6093r) throws IOException {
        return this.f225762a.mo21120e(interfaceC6093r, f225761f) == 0;
    }

    @Override // p465o5.InterfaceC56994k
    /* renamed from: b */
    public void mo177655b(InterfaceC6095s interfaceC6095s) {
        this.f225762a.mo21119b(interfaceC6095s);
    }

    @Override // p465o5.InterfaceC56994k
    /* renamed from: c */
    public void mo177656c() {
        this.f225762a.mo21118a(0L, 0L);
    }

    @Override // p465o5.InterfaceC56994k
    /* renamed from: d */
    public boolean mo177657d() {
        InterfaceC6091q interfaceC6091qMo27036d = this.f225762a.mo27036d();
        return (interfaceC6091qMo27036d instanceof C24268h0) || (interfaceC6091qMo27036d instanceof C67937g);
    }

    @Override // p465o5.InterfaceC56994k
    /* renamed from: e */
    public boolean mo177658e() {
        InterfaceC6091q interfaceC6091qMo27036d = this.f225762a.mo27036d();
        return (interfaceC6091qMo27036d instanceof C24267h) || (interfaceC6091qMo27036d instanceof C24255b) || (interfaceC6091qMo27036d instanceof C24261e) || (interfaceC6091qMo27036d instanceof C63714f);
    }

    @Override // p465o5.InterfaceC56994k
    /* renamed from: f */
    public InterfaceC56994k mo177659f() {
        InterfaceC6091q c63714f;
        C4176a.m19076g(!mo177657d());
        C4176a.m19077h(this.f225762a.mo27036d() == this.f225762a, "Can't recreate wrapped extractors. Outer type: " + this.f225762a.getClass());
        InterfaceC6091q interfaceC6091q = this.f225762a;
        if (interfaceC6091q instanceof C57003t) {
            c63714f = new C57003t(this.f225763b.f22767c, this.f225764c, this.f225765d, this.f225766e);
        } else if (interfaceC6091q instanceof C24267h) {
            c63714f = new C24267h();
        } else if (interfaceC6091q instanceof C24255b) {
            c63714f = new C24255b();
        } else if (interfaceC6091q instanceof C24261e) {
            c63714f = new C24261e();
        } else {
            if (!(interfaceC6091q instanceof C63714f)) {
                throw new IllegalStateException("Unexpected extractor type for recreation: " + this.f225762a.getClass().getSimpleName());
            }
            c63714f = new C63714f();
        }
        return new C56985b(c63714f, this.f225763b, this.f225764c, this.f225765d, this.f225766e);
    }
}
