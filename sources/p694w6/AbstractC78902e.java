package p694w6;

import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4197k0;
import androidx.media3.extractor.text.SubtitleDecoderException;
import java.util.ArrayDeque;
import java.util.PriorityQueue;
import p399l5.AbstractC42993e;
import p664v6.AbstractC77307p;
import p664v6.C77306o;
import p664v6.InterfaceC77302k;
import p664v6.InterfaceC77303l;
import p694w6.AbstractC78902e;

/* compiled from: CeaDecoder.java */
/* renamed from: w6.e */
/* loaded from: classes12.dex */
public abstract class AbstractC78902e implements InterfaceC77303l {

    /* renamed from: a */
    public final ArrayDeque<b> f323811a = new ArrayDeque<>();

    /* renamed from: b */
    public final ArrayDeque<AbstractC77307p> f323812b;

    /* renamed from: c */
    public final PriorityQueue<b> f323813c;

    /* renamed from: d */
    public b f323814d;

    /* renamed from: e */
    public long f323815e;

    /* renamed from: f */
    public long f323816f;

    /* compiled from: CeaDecoder.java */
    /* renamed from: w6.e$b */
    public static final class b extends C77306o implements Comparable<b> {

        /* renamed from: n */
        public long f323817n;

        public b() {
        }

        @Override // java.lang.Comparable
        /* renamed from: F, reason: merged with bridge method [inline-methods] */
        public int compareTo(b bVar) {
            if (m135584t() != bVar.m135584t()) {
                return m135584t() ? 1 : -1;
            }
            long j14 = this.f23227i - bVar.f23227i;
            if (j14 == 0) {
                j14 = this.f323817n - bVar.f323817n;
                if (j14 == 0) {
                    return 0;
                }
            }
            return j14 > 0 ? 1 : -1;
        }
    }

    /* compiled from: CeaDecoder.java */
    /* renamed from: w6.e$c */
    public static final class c extends AbstractC77307p {

        /* renamed from: j */
        public AbstractC42993e.a<c> f323818j;

        public c(AbstractC42993e.a<c> aVar) {
            this.f323818j = aVar;
        }

        @Override // p399l5.AbstractC42993e
        /* renamed from: y */
        public final void mo135597y() {
            this.f323818j.mo135598a(this);
        }
    }

    public AbstractC78902e() {
        for (int i14 = 0; i14 < 10; i14++) {
            this.f323811a.add(new b());
        }
        this.f323812b = new ArrayDeque<>();
        for (int i15 = 0; i15 < 2; i15++) {
            this.f323812b.add(new c(new AbstractC42993e.a() { // from class: w6.d
                @Override // p399l5.AbstractC42993e.a
                /* renamed from: a */
                public final void mo135598a(AbstractC42993e abstractC42993e) {
                    this.f323810a.m247739o((AbstractC78902e.c) abstractC42993e);
                }
            }));
        }
        this.f323813c = new PriorityQueue<>();
    }

    @Override // p664v6.InterfaceC77303l
    /* renamed from: d */
    public void mo242593d(long j14) {
        this.f323815e = j14;
    }

    /* renamed from: f */
    public abstract InterfaceC77302k mo247673f();

    @Override // p399l5.InterfaceC42992d
    public void flush() {
        this.f323816f = 0L;
        this.f323815e = 0L;
        while (!this.f323813c.isEmpty()) {
            m247738n((b) C4197k0.m19260i(this.f323813c.poll()));
        }
        b bVar = this.f323814d;
        if (bVar != null) {
            m247738n(bVar);
            this.f323814d = null;
        }
    }

    /* renamed from: g */
    public abstract void mo247674g(C77306o c77306o);

    @Override // p399l5.InterfaceC42992d
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public C77306o mo135595b() throws SubtitleDecoderException {
        C4176a.m19076g(this.f323814d == null);
        if (this.f323811a.isEmpty()) {
            return null;
        }
        b bVarPollFirst = this.f323811a.pollFirst();
        this.f323814d = bVarPollFirst;
        return bVarPollFirst;
    }

    @Override // p399l5.InterfaceC42992d
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public AbstractC77307p mo135594a() throws SubtitleDecoderException {
        if (this.f323812b.isEmpty()) {
            return null;
        }
        while (!this.f323813c.isEmpty() && ((b) C4197k0.m19260i(this.f323813c.peek())).f23227i <= this.f323815e) {
            b bVar = (b) C4197k0.m19260i(this.f323813c.poll());
            if (bVar.m135584t()) {
                AbstractC77307p abstractC77307p = (AbstractC77307p) C4197k0.m19260i(this.f323812b.pollFirst());
                abstractC77307p.m135579l(4);
                m247738n(bVar);
                return abstractC77307p;
            }
            mo247674g(bVar);
            if (mo247677l()) {
                InterfaceC77302k interfaceC77302kMo247673f = mo247673f();
                AbstractC77307p abstractC77307p2 = (AbstractC77307p) C4197k0.m19260i(this.f323812b.pollFirst());
                abstractC77307p2.m242606z(bVar.f23227i, interfaceC77302kMo247673f, Long.MAX_VALUE);
                m247738n(bVar);
                return abstractC77307p2;
            }
            m247738n(bVar);
        }
        return null;
    }

    /* renamed from: j */
    public final AbstractC77307p m247736j() {
        return this.f323812b.pollFirst();
    }

    /* renamed from: k */
    public final long m247737k() {
        return this.f323815e;
    }

    /* renamed from: l */
    public abstract boolean mo247677l();

    @Override // p399l5.InterfaceC42992d
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public void mo135596e(C77306o c77306o) throws SubtitleDecoderException {
        C4176a.m19070a(c77306o == this.f323814d);
        b bVar = (b) c77306o;
        if (bVar.m135583s()) {
            m247738n(bVar);
        } else {
            long j14 = this.f323816f;
            this.f323816f = 1 + j14;
            bVar.f323817n = j14;
            this.f323813c.add(bVar);
        }
        this.f323814d = null;
    }

    /* renamed from: n */
    public final void m247738n(b bVar) {
        bVar.mo19539m();
        this.f323811a.add(bVar);
    }

    /* renamed from: o */
    public void m247739o(AbstractC77307p abstractC77307p) {
        abstractC77307p.mo19539m();
        this.f323812b.add(abstractC77307p);
    }

    @Override // p399l5.InterfaceC42992d
    public void release() {
    }
}
