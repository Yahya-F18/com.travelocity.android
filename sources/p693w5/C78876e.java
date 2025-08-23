package p693w5;

import androidx.media3.common.util.C4176a;
import java.util.ArrayList;
import java.util.List;
import mm3.InterfaceC52600h;
import nm3.AbstractC55496h1;
import nm3.AbstractC55507l0;
import p261g5.C28880a;
import p664v6.C77296e;

/* compiled from: MergingCuesResolver.java */
/* renamed from: w5.e */
/* loaded from: classes.dex */
public final class C78876e implements InterfaceC78872a {

    /* renamed from: b */
    public static final AbstractC55496h1<C77296e> f323635b = AbstractC55496h1.m172848d().m172852f(new InterfaceC52600h() { // from class: w5.c
        @Override // mm3.InterfaceC52600h
        public final Object apply(Object obj) {
            return Long.valueOf(((C77296e) obj).f314085b);
        }
    }).m172849a(AbstractC55496h1.m172848d().mo172833g().m172852f(new InterfaceC52600h() { // from class: w5.d
        @Override // mm3.InterfaceC52600h
        public final Object apply(Object obj) {
            return Long.valueOf(((C77296e) obj).f314086c);
        }
    }));

    /* renamed from: a */
    public final List<C77296e> f323636a = new ArrayList();

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p693w5.InterfaceC78872a
    /* renamed from: a */
    public AbstractC55507l0<C28880a> mo247611a(long j14) {
        if (!this.f323636a.isEmpty()) {
            if (j14 >= this.f323636a.get(0).f314085b) {
                ArrayList arrayList = new ArrayList();
                for (int i14 = 0; i14 < this.f323636a.size(); i14++) {
                    C77296e c77296e = this.f323636a.get(i14);
                    if (j14 >= c77296e.f314085b && j14 < c77296e.f314087d) {
                        arrayList.add(c77296e);
                    }
                    if (j14 < c77296e.f314085b) {
                        break;
                    }
                }
                AbstractC55507l0 abstractC55507l0M172894H = AbstractC55507l0.m172894H(f323635b, arrayList);
                AbstractC55507l0.a aVarM172898s = AbstractC55507l0.m172898s();
                for (int i15 = 0; i15 < abstractC55507l0M172894H.size(); i15++) {
                    aVarM172898s.m172909j(((C77296e) abstractC55507l0M172894H.get(i15)).f314084a);
                }
                return aVarM172898s.m172910k();
            }
        }
        return AbstractC55507l0.m172888A();
    }

    @Override // p693w5.InterfaceC78872a
    /* renamed from: b */
    public long mo247612b(long j14) {
        int i14 = 0;
        long jMin = -9223372036854775807L;
        while (true) {
            if (i14 >= this.f323636a.size()) {
                break;
            }
            long j15 = this.f323636a.get(i14).f314085b;
            long j16 = this.f323636a.get(i14).f314087d;
            if (j14 < j15) {
                jMin = jMin == -9223372036854775807L ? j15 : Math.min(jMin, j15);
            } else {
                if (j14 < j16) {
                    jMin = jMin == -9223372036854775807L ? j16 : Math.min(jMin, j16);
                }
                i14++;
            }
        }
        if (jMin != -9223372036854775807L) {
            return jMin;
        }
        return Long.MIN_VALUE;
    }

    @Override // p693w5.InterfaceC78872a
    /* renamed from: c */
    public void mo247613c(long j14) {
        int i14 = 0;
        while (i14 < this.f323636a.size()) {
            long j15 = this.f323636a.get(i14).f314085b;
            if (j14 > j15 && j14 > this.f323636a.get(i14).f314087d) {
                this.f323636a.remove(i14);
                i14--;
            } else if (j14 < j15) {
                return;
            }
            i14++;
        }
    }

    @Override // p693w5.InterfaceC78872a
    public void clear() {
        this.f323636a.clear();
    }

    @Override // p693w5.InterfaceC78872a
    /* renamed from: d */
    public long mo247614d(long j14) {
        if (this.f323636a.isEmpty()) {
            return -9223372036854775807L;
        }
        if (j14 < this.f323636a.get(0).f314085b) {
            return -9223372036854775807L;
        }
        long jMax = this.f323636a.get(0).f314085b;
        for (int i14 = 0; i14 < this.f323636a.size(); i14++) {
            long j15 = this.f323636a.get(i14).f314085b;
            long j16 = this.f323636a.get(i14).f314087d;
            if (j16 > j14) {
                if (j15 > j14) {
                    break;
                }
                jMax = Math.max(jMax, j15);
            } else {
                jMax = Math.max(jMax, j16);
            }
        }
        return jMax;
    }

    @Override // p693w5.InterfaceC78872a
    /* renamed from: e */
    public boolean mo247615e(C77296e c77296e, long j14) {
        C4176a.m19070a(c77296e.f314085b != -9223372036854775807L);
        C4176a.m19070a(c77296e.f314086c != -9223372036854775807L);
        boolean z14 = c77296e.f314085b <= j14 && j14 < c77296e.f314087d;
        for (int size = this.f323636a.size() - 1; size >= 0; size--) {
            if (c77296e.f314085b >= this.f323636a.get(size).f314085b) {
                this.f323636a.add(size + 1, c77296e);
                return z14;
            }
        }
        this.f323636a.add(0, c77296e);
        return z14;
    }
}
