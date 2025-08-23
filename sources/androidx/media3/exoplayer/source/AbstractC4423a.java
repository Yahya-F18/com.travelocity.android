package androidx.media3.exoplayer.source;

import android.os.Handler;
import android.os.Looper;
import androidx.media3.common.util.C4176a;
import androidx.media3.exoplayer.drm.InterfaceC4327b;
import androidx.media3.exoplayer.source.InterfaceC4434l;
import androidx.media3.exoplayer.source.InterfaceC4435m;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import p200e5.AbstractC23998b0;
import p336j5.InterfaceC36146o;
import p425m5.C46288v3;

/* compiled from: BaseMediaSource.java */
/* renamed from: androidx.media3.exoplayer.source.a */
/* loaded from: classes.dex */
public abstract class AbstractC4423a implements InterfaceC4434l {

    /* renamed from: a */
    public final ArrayList<InterfaceC4434l.c> f24504a = new ArrayList<>(1);

    /* renamed from: b */
    public final HashSet<InterfaceC4434l.c> f24505b = new HashSet<>(1);

    /* renamed from: c */
    public final InterfaceC4435m.a f24506c = new InterfaceC4435m.a();

    /* renamed from: d */
    public final InterfaceC4327b.a f24507d = new InterfaceC4327b.a();

    /* renamed from: e */
    public Looper f24508e;

    /* renamed from: f */
    public AbstractC23998b0 f24509f;

    /* renamed from: g */
    public C46288v3 f24510g;

    /* renamed from: A */
    public final void m21047A(AbstractC23998b0 abstractC23998b0) {
        this.f24509f = abstractC23998b0;
        Iterator<InterfaceC4434l.c> it = this.f24504a.iterator();
        while (it.hasNext()) {
            it.next().mo20867a(this, abstractC23998b0);
        }
    }

    /* renamed from: B */
    public abstract void mo20398B();

    @Override // androidx.media3.exoplayer.source.InterfaceC4434l
    /* renamed from: a */
    public final void mo21048a(Handler handler, InterfaceC4435m interfaceC4435m) {
        C4176a.m19074e(handler);
        C4176a.m19074e(interfaceC4435m);
        this.f24506c.m21162g(handler, interfaceC4435m);
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4434l
    /* renamed from: c */
    public final void mo21049c(Handler handler, InterfaceC4327b interfaceC4327b) {
        C4176a.m19074e(handler);
        C4176a.m19074e(interfaceC4327b);
        this.f24507d.m20078g(handler, interfaceC4327b);
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4434l
    /* renamed from: e */
    public final void mo21050e(InterfaceC4434l.c cVar) {
        this.f24504a.remove(cVar);
        if (!this.f24504a.isEmpty()) {
            mo21055n(cVar);
            return;
        }
        this.f24508e = null;
        this.f24509f = null;
        this.f24510g = null;
        this.f24505b.clear();
        mo20398B();
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4434l
    /* renamed from: h */
    public final void mo21051h(InterfaceC4434l.c cVar, InterfaceC36146o interfaceC36146o, C46288v3 c46288v3) {
        Looper looperMyLooper = Looper.myLooper();
        Looper looper = this.f24508e;
        C4176a.m19070a(looper == null || looper == looperMyLooper);
        this.f24510g = c46288v3;
        AbstractC23998b0 abstractC23998b0 = this.f24509f;
        this.f24504a.add(cVar);
        if (this.f24508e == null) {
            this.f24508e = looperMyLooper;
            this.f24505b.add(cVar);
            mo20410z(interfaceC36146o);
        } else if (abstractC23998b0 != null) {
            mo21054m(cVar);
            cVar.mo20867a(this, abstractC23998b0);
        }
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4434l
    /* renamed from: i */
    public final void mo21052i(InterfaceC4435m interfaceC4435m) {
        this.f24506c.m21177v(interfaceC4435m);
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4434l
    /* renamed from: l */
    public final void mo21053l(InterfaceC4327b interfaceC4327b) {
        this.f24507d.m20085n(interfaceC4327b);
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4434l
    /* renamed from: m */
    public final void mo21054m(InterfaceC4434l.c cVar) {
        C4176a.m19074e(this.f24508e);
        boolean zIsEmpty = this.f24505b.isEmpty();
        this.f24505b.add(cVar);
        if (zIsEmpty) {
            mo21061w();
        }
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4434l
    /* renamed from: n */
    public final void mo21055n(InterfaceC4434l.c cVar) {
        boolean zIsEmpty = this.f24505b.isEmpty();
        this.f24505b.remove(cVar);
        if (zIsEmpty || !this.f24505b.isEmpty()) {
            return;
        }
        mo21060v();
    }

    /* renamed from: r */
    public final InterfaceC4327b.a m21056r(int i14, InterfaceC4434l.b bVar) {
        return this.f24507d.m20086o(i14, bVar);
    }

    /* renamed from: s */
    public final InterfaceC4327b.a m21057s(InterfaceC4434l.b bVar) {
        return this.f24507d.m20086o(0, bVar);
    }

    /* renamed from: t */
    public final InterfaceC4435m.a m21058t(int i14, InterfaceC4434l.b bVar) {
        return this.f24506c.m21180y(i14, bVar);
    }

    /* renamed from: u */
    public final InterfaceC4435m.a m21059u(InterfaceC4434l.b bVar) {
        return this.f24506c.m21180y(0, bVar);
    }

    /* renamed from: x */
    public final C46288v3 m21062x() {
        return (C46288v3) C4176a.m19078i(this.f24510g);
    }

    /* renamed from: y */
    public final boolean m21063y() {
        return !this.f24505b.isEmpty();
    }

    /* renamed from: z */
    public abstract void mo20410z(InterfaceC36146o interfaceC36146o);

    /* renamed from: v */
    public void mo21060v() {
    }

    /* renamed from: w */
    public void mo21061w() {
    }
}
