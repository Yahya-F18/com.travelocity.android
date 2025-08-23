package p632u5;

import androidx.media3.common.util.C4176a;
import androidx.media3.exoplayer.C4373k1;
import androidx.media3.exoplayer.source.InterfaceC4443u;
import java.util.List;
import nm3.AbstractC55507l0;

/* compiled from: CompositeSequenceableLoader.java */
/* renamed from: u5.c */
/* loaded from: classes.dex */
public final class C74775c implements InterfaceC4443u {

    /* renamed from: d */
    public final AbstractC55507l0<a> f302337d;

    /* renamed from: e */
    public long f302338e;

    /* compiled from: CompositeSequenceableLoader.java */
    /* renamed from: u5.c$a */
    public static final class a implements InterfaceC4443u {

        /* renamed from: d */
        public final InterfaceC4443u f302339d;

        /* renamed from: e */
        public final AbstractC55507l0<Integer> f302340e;

        public a(InterfaceC4443u interfaceC4443u, List<Integer> list) {
            this.f302339d = interfaceC4443u;
            this.f302340e = AbstractC55507l0.m172900u(list);
        }

        /* renamed from: a */
        public AbstractC55507l0<Integer> m235058a() {
            return this.f302340e;
        }

        @Override // androidx.media3.exoplayer.source.InterfaceC4443u
        /* renamed from: b */
        public long mo21065b() {
            return this.f302339d.mo21065b();
        }

        @Override // androidx.media3.exoplayer.source.InterfaceC4443u
        /* renamed from: c */
        public void mo21066c(long j14) {
            this.f302339d.mo21066c(j14);
        }

        @Override // androidx.media3.exoplayer.source.InterfaceC4443u
        /* renamed from: d */
        public boolean mo21067d(C4373k1 c4373k1) {
            return this.f302339d.mo21067d(c4373k1);
        }

        @Override // androidx.media3.exoplayer.source.InterfaceC4443u
        /* renamed from: e */
        public long mo21068e() {
            return this.f302339d.mo21068e();
        }

        @Override // androidx.media3.exoplayer.source.InterfaceC4443u
        public boolean isLoading() {
            return this.f302339d.isLoading();
        }
    }

    public C74775c(List<? extends InterfaceC4443u> list, List<List<Integer>> list2) {
        AbstractC55507l0.a aVarM172898s = AbstractC55507l0.m172898s();
        C4176a.m19070a(list.size() == list2.size());
        for (int i14 = 0; i14 < list.size(); i14++) {
            aVarM172898s.mo172869a(new a(list.get(i14), list2.get(i14)));
        }
        this.f302337d = aVarM172898s.m172910k();
        this.f302338e = -9223372036854775807L;
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4443u
    /* renamed from: b */
    public long mo21065b() {
        long jMin = Long.MAX_VALUE;
        long jMin2 = Long.MAX_VALUE;
        for (int i14 = 0; i14 < this.f302337d.size(); i14++) {
            a aVar = this.f302337d.get(i14);
            long jMo21065b = aVar.mo21065b();
            if ((aVar.m235058a().contains(1) || aVar.m235058a().contains(2) || aVar.m235058a().contains(4)) && jMo21065b != Long.MIN_VALUE) {
                jMin = Math.min(jMin, jMo21065b);
            }
            if (jMo21065b != Long.MIN_VALUE) {
                jMin2 = Math.min(jMin2, jMo21065b);
            }
        }
        if (jMin != Long.MAX_VALUE) {
            this.f302338e = jMin;
            return jMin;
        }
        if (jMin2 == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        long j14 = this.f302338e;
        return j14 != -9223372036854775807L ? j14 : jMin2;
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4443u
    /* renamed from: c */
    public void mo21066c(long j14) {
        for (int i14 = 0; i14 < this.f302337d.size(); i14++) {
            this.f302337d.get(i14).mo21066c(j14);
        }
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4443u
    /* renamed from: d */
    public boolean mo21067d(C4373k1 c4373k1) {
        boolean zMo21067d;
        boolean z14 = false;
        do {
            long jMo21068e = mo21068e();
            if (jMo21068e == Long.MIN_VALUE) {
                return z14;
            }
            zMo21067d = false;
            for (int i14 = 0; i14 < this.f302337d.size(); i14++) {
                long jMo21068e2 = this.f302337d.get(i14).mo21068e();
                boolean z15 = jMo21068e2 != Long.MIN_VALUE && jMo21068e2 <= c4373k1.f24173a;
                if (jMo21068e2 == jMo21068e || z15) {
                    zMo21067d |= this.f302337d.get(i14).mo21067d(c4373k1);
                }
            }
            z14 |= zMo21067d;
        } while (zMo21067d);
        return z14;
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4443u
    /* renamed from: e */
    public long mo21068e() {
        long jMin = Long.MAX_VALUE;
        for (int i14 = 0; i14 < this.f302337d.size(); i14++) {
            long jMo21068e = this.f302337d.get(i14).mo21068e();
            if (jMo21068e != Long.MIN_VALUE) {
                jMin = Math.min(jMin, jMo21068e);
            }
        }
        if (jMin == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        return jMin;
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4443u
    public boolean isLoading() {
        for (int i14 = 0; i14 < this.f302337d.size(); i14++) {
            if (this.f302337d.get(i14).isLoading()) {
                return true;
            }
        }
        return false;
    }
}
