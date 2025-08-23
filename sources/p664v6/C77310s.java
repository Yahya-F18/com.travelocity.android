package p664v6;

import java.io.IOException;
import p037b6.C6076i0;
import p037b6.InterfaceC6091q;
import p037b6.InterfaceC6093r;
import p037b6.InterfaceC6095s;
import p664v6.InterfaceC77309r;

/* compiled from: SubtitleTranscodingExtractor.java */
/* renamed from: v6.s */
/* loaded from: classes12.dex */
public class C77310s implements InterfaceC6091q {

    /* renamed from: a */
    public final InterfaceC6091q f314115a;

    /* renamed from: b */
    public final InterfaceC77309r.a f314116b;

    /* renamed from: c */
    public C77311t f314117c;

    public C77310s(InterfaceC6091q interfaceC6091q, InterfaceC77309r.a aVar) {
        this.f314115a = interfaceC6091q;
        this.f314116b = aVar;
    }

    @Override // p037b6.InterfaceC6091q
    /* renamed from: a */
    public void mo21118a(long j14, long j15) {
        C77311t c77311t = this.f314117c;
        if (c77311t != null) {
            c77311t.m242611b();
        }
        this.f314115a.mo21118a(j14, j15);
    }

    @Override // p037b6.InterfaceC6091q
    /* renamed from: b */
    public void mo21119b(InterfaceC6095s interfaceC6095s) {
        C77311t c77311t = new C77311t(interfaceC6095s, this.f314116b);
        this.f314117c = c77311t;
        this.f314115a.mo21119b(c77311t);
    }

    @Override // p037b6.InterfaceC6091q
    /* renamed from: d */
    public InterfaceC6091q mo27036d() {
        return this.f314115a;
    }

    @Override // p037b6.InterfaceC6091q
    /* renamed from: e */
    public int mo21120e(InterfaceC6093r interfaceC6093r, C6076i0 c6076i0) throws IOException {
        return this.f314115a.mo21120e(interfaceC6093r, c6076i0);
    }

    @Override // p037b6.InterfaceC6091q
    /* renamed from: g */
    public boolean mo21121g(InterfaceC6093r interfaceC6093r) throws IOException {
        return this.f314115a.mo21121g(interfaceC6093r);
    }

    @Override // p037b6.InterfaceC6091q
    public void release() {
        this.f314115a.release();
    }
}
