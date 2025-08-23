package p664v6;

import androidx.media3.common.C4165a;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4197k0;
import androidx.media3.common.util.C4212y;
import androidx.media3.common.util.InterfaceC4190h;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import p037b6.C6070f0;
import p037b6.C6076i0;
import p037b6.InterfaceC6086n0;
import p037b6.InterfaceC6091q;
import p037b6.InterfaceC6093r;
import p037b6.InterfaceC6095s;
import p664v6.InterfaceC77309r;
import qm3.C62655e;

/* compiled from: SubtitleExtractor.java */
/* renamed from: v6.n */
/* loaded from: classes12.dex */
public class C77305n implements InterfaceC6091q {

    /* renamed from: a */
    public final InterfaceC77309r f314094a;

    /* renamed from: c */
    public final C4165a f314096c;

    /* renamed from: g */
    public InterfaceC6086n0 f314100g;

    /* renamed from: h */
    public int f314101h;

    /* renamed from: b */
    public final C77295d f314095b = new C77295d();

    /* renamed from: f */
    public byte[] f314099f = C4197k0.f23025f;

    /* renamed from: e */
    public final C4212y f314098e = new C4212y();

    /* renamed from: d */
    public final List<b> f314097d = new ArrayList();

    /* renamed from: i */
    public int f314102i = 0;

    /* renamed from: j */
    public long[] f314103j = C4197k0.f23026g;

    /* renamed from: k */
    public long f314104k = -9223372036854775807L;

    /* compiled from: SubtitleExtractor.java */
    /* renamed from: v6.n$b */
    public static class b implements Comparable<b> {

        /* renamed from: d */
        public final long f314105d;

        /* renamed from: e */
        public final byte[] f314106e;

        @Override // java.lang.Comparable
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public int compareTo(b bVar) {
            return Long.compare(this.f314105d, bVar.f314105d);
        }

        public b(long j14, byte[] bArr) {
            this.f314105d = j14;
            this.f314106e = bArr;
        }
    }

    public C77305n(InterfaceC77309r interfaceC77309r, C4165a c4165a) {
        this.f314094a = interfaceC77309r;
        this.f314096c = c4165a.m18866a().m18931i0("application/x-media3-cues").m18908L(c4165a.f22776l).m18912P(interfaceC77309r.mo882b()).m18904H();
    }

    /* renamed from: c */
    public static /* synthetic */ void m242597c(C77305n c77305n, C77296e c77296e) {
        c77305n.getClass();
        b bVar = new b(c77296e.f314085b, c77305n.f314095b.m242580a(c77296e.f314084a, c77296e.f314086c));
        c77305n.f314097d.add(bVar);
        long j14 = c77305n.f314104k;
        if (j14 == -9223372036854775807L || c77296e.f314085b >= j14) {
            c77305n.m242602k(bVar);
        }
    }

    @Override // p037b6.InterfaceC6091q
    /* renamed from: a */
    public void mo21118a(long j14, long j15) {
        int i14 = this.f314102i;
        C4176a.m19076g((i14 == 0 || i14 == 5) ? false : true);
        this.f314104k = j15;
        if (this.f314102i == 2) {
            this.f314102i = 1;
        }
        if (this.f314102i == 4) {
            this.f314102i = 3;
        }
    }

    @Override // p037b6.InterfaceC6091q
    /* renamed from: b */
    public void mo21119b(InterfaceC6095s interfaceC6095s) {
        C4176a.m19076g(this.f314102i == 0);
        InterfaceC6086n0 interfaceC6086n0Mo21255m = interfaceC6095s.mo21255m(0, 3);
        this.f314100g = interfaceC6086n0Mo21255m;
        interfaceC6086n0Mo21255m.mo21330f(this.f314096c);
        interfaceC6095s.mo21254k();
        interfaceC6095s.mo21244a(new C6070f0(new long[]{0}, new long[]{0}, -9223372036854775807L));
        this.f314102i = 1;
    }

    @Override // p037b6.InterfaceC6091q
    /* renamed from: e */
    public int mo21120e(InterfaceC6093r interfaceC6093r, C6076i0 c6076i0) throws IOException {
        int i14 = this.f314102i;
        C4176a.m19076g((i14 == 0 || i14 == 5) ? false : true);
        if (this.f314102i == 1) {
            int iM194980d = interfaceC6093r.getLength() != -1 ? C62655e.m194980d(interfaceC6093r.getLength()) : 1024;
            if (iM194980d > this.f314099f.length) {
                this.f314099f = new byte[iM194980d];
            }
            this.f314101h = 0;
            this.f314102i = 2;
        }
        if (this.f314102i == 2 && m242599h(interfaceC6093r)) {
            m242598f();
            this.f314102i = 4;
        }
        if (this.f314102i == 3 && m242600i(interfaceC6093r)) {
            m242601j();
            this.f314102i = 4;
        }
        return this.f314102i == 4 ? -1 : 0;
    }

    /* renamed from: f */
    public final void m242598f() throws IOException {
        try {
            long j14 = this.f314104k;
            this.f314094a.m242607d(this.f314099f, j14 != -9223372036854775807L ? InterfaceC77309r.b.m242610c(j14) : InterfaceC77309r.b.m242609b(), new InterfaceC4190h() { // from class: v6.m
                @Override // androidx.media3.common.util.InterfaceC4190h
                public final void accept(Object obj) {
                    C77305n.m242597c(this.f314093a, (C77296e) obj);
                }
            });
            Collections.sort(this.f314097d);
            this.f314103j = new long[this.f314097d.size()];
            for (int i14 = 0; i14 < this.f314097d.size(); i14++) {
                this.f314103j[i14] = this.f314097d.get(i14).f314105d;
            }
            this.f314099f = C4197k0.f23025f;
        } catch (RuntimeException e14) {
            throw ParserException.m18851a("SubtitleParser failed.", e14);
        }
    }

    @Override // p037b6.InterfaceC6091q
    /* renamed from: g */
    public boolean mo21121g(InterfaceC6093r interfaceC6093r) throws IOException {
        return true;
    }

    /* renamed from: h */
    public final boolean m242599h(InterfaceC6093r interfaceC6093r) throws IOException {
        byte[] bArr = this.f314099f;
        if (bArr.length == this.f314101h) {
            this.f314099f = Arrays.copyOf(bArr, bArr.length + 1024);
        }
        byte[] bArr2 = this.f314099f;
        int i14 = this.f314101h;
        int i15 = interfaceC6093r.read(bArr2, i14, bArr2.length - i14);
        if (i15 != -1) {
            this.f314101h += i15;
        }
        long length = interfaceC6093r.getLength();
        return (length != -1 && ((long) this.f314101h) == length) || i15 == -1;
    }

    /* renamed from: i */
    public final boolean m242600i(InterfaceC6093r interfaceC6093r) throws IOException {
        return interfaceC6093r.mo26880b((interfaceC6093r.getLength() > (-1L) ? 1 : (interfaceC6093r.getLength() == (-1L) ? 0 : -1)) != 0 ? C62655e.m194980d(interfaceC6093r.getLength()) : 1024) == -1;
    }

    /* renamed from: j */
    public final void m242601j() {
        long j14 = this.f314104k;
        for (int iM19257h = j14 == -9223372036854775807L ? 0 : C4197k0.m19257h(this.f314103j, j14, true, true); iM19257h < this.f314097d.size(); iM19257h++) {
            m242602k(this.f314097d.get(iM19257h));
        }
    }

    /* renamed from: k */
    public final void m242602k(b bVar) {
        C4176a.m19078i(this.f314100g);
        int length = bVar.f314106e.length;
        this.f314098e.m19398R(bVar.f314106e);
        this.f314100g.m27025b(this.f314098e, length);
        this.f314100g.mo21329e(bVar.f314105d, 1, length, 0, null);
    }

    @Override // p037b6.InterfaceC6091q
    public void release() {
        if (this.f314102i == 5) {
            return;
        }
        this.f314094a.reset();
        this.f314102i = 5;
    }
}
