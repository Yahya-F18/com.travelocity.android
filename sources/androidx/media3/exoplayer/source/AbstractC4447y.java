package androidx.media3.exoplayer.source;

import androidx.media3.exoplayer.source.InterfaceC4434l;
import p200e5.AbstractC23998b0;
import p200e5.C24023t;
import p336j5.InterfaceC36146o;

/* compiled from: WrappingMediaSource.java */
/* renamed from: androidx.media3.exoplayer.source.y */
/* loaded from: classes.dex */
public abstract class AbstractC4447y extends AbstractC4425c<Void> {

    /* renamed from: l */
    public static final Void f24789l = null;

    /* renamed from: k */
    public final InterfaceC4434l f24790k;

    public AbstractC4447y(InterfaceC4434l interfaceC4434l) {
        this.f24790k = interfaceC4434l;
    }

    @Override // androidx.media3.exoplayer.source.AbstractC4425c
    /* renamed from: J, reason: merged with bridge method [inline-methods] */
    public final InterfaceC4434l.b mo21041D(Void r14, InterfaceC4434l.b bVar) {
        return mo21141I(bVar);
    }

    @Override // androidx.media3.exoplayer.source.AbstractC4425c
    /* renamed from: L, reason: merged with bridge method [inline-methods] */
    public final long mo21087E(Void r14, long j14, InterfaceC4434l.b bVar) {
        return m21364K(j14, bVar);
    }

    @Override // androidx.media3.exoplayer.source.AbstractC4425c
    /* renamed from: N, reason: merged with bridge method [inline-methods] */
    public final int mo21088F(Void r14, int i14) {
        return m21366M(i14);
    }

    /* renamed from: O */
    public abstract void mo21038O(AbstractC23998b0 abstractC23998b0);

    @Override // androidx.media3.exoplayer.source.AbstractC4425c
    /* renamed from: P, reason: merged with bridge method [inline-methods] */
    public final void mo21042G(Void r14, InterfaceC4434l interfaceC4434l, AbstractC23998b0 abstractC23998b0) {
        mo21038O(abstractC23998b0);
    }

    /* renamed from: Q */
    public final void m21369Q() {
        m21089H(f24789l, this.f24790k);
    }

    /* renamed from: R */
    public void mo21142R() {
        m21369Q();
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4434l
    /* renamed from: b */
    public C24023t mo20404b() {
        return this.f24790k.mo20404b();
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4434l
    /* renamed from: g */
    public AbstractC23998b0 mo21152g() {
        return this.f24790k.mo21152g();
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4434l
    /* renamed from: k */
    public void mo20408k(C24023t c24023t) {
        this.f24790k.mo20408k(c24023t);
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4434l
    /* renamed from: p */
    public boolean mo21153p() {
        return this.f24790k.mo21153p();
    }

    @Override // androidx.media3.exoplayer.source.AbstractC4425c, androidx.media3.exoplayer.source.AbstractC4423a
    /* renamed from: z */
    public final void mo20410z(InterfaceC36146o interfaceC36146o) {
        super.mo20410z(interfaceC36146o);
        mo21142R();
    }

    /* renamed from: I */
    public InterfaceC4434l.b mo21141I(InterfaceC4434l.b bVar) {
        return bVar;
    }

    /* renamed from: M */
    public int m21366M(int i14) {
        return i14;
    }

    /* renamed from: K */
    public long m21364K(long j14, InterfaceC4434l.b bVar) {
        return j14;
    }
}
