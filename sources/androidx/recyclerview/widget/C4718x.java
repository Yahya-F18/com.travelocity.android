package androidx.recyclerview.widget;

import androidx.annotation.NonNull;
import androidx.collection.C1739a1;
import androidx.collection.C1789y;
import androidx.recyclerview.widget.RecyclerView;
import p397l3.C42824g;
import p397l3.InterfaceC42823f;

/* compiled from: ViewInfoStore.java */
/* renamed from: androidx.recyclerview.widget.x */
/* loaded from: classes12.dex */
public class C4718x {

    /* renamed from: a */
    public final C1739a1<RecyclerView.AbstractC4667e0, a> f26041a = new C1739a1<>();

    /* renamed from: b */
    public final C1789y<RecyclerView.AbstractC4667e0> f26042b = new C1789y<>();

    /* compiled from: ViewInfoStore.java */
    /* renamed from: androidx.recyclerview.widget.x$a */
    public static class a {

        /* renamed from: d */
        public static InterfaceC42823f<a> f26043d = new C42824g(20);

        /* renamed from: a */
        public int f26044a;

        /* renamed from: b */
        public RecyclerView.AbstractC4675m.c f26045b;

        /* renamed from: c */
        public RecyclerView.AbstractC4675m.c f26046c;

        /* renamed from: a */
        public static void m22636a() {
            while (f26043d.mo135051a() != null) {
            }
        }

        /* renamed from: b */
        public static a m22637b() {
            a aVarMo135051a = f26043d.mo135051a();
            return aVarMo135051a == null ? new a() : aVarMo135051a;
        }

        /* renamed from: c */
        public static void m22638c(a aVar) {
            aVar.f26044a = 0;
            aVar.f26045b = null;
            aVar.f26046c = null;
            f26043d.mo135052b(aVar);
        }
    }

    /* compiled from: ViewInfoStore.java */
    /* renamed from: androidx.recyclerview.widget.x$b */
    public interface b {
        /* renamed from: a */
        void mo22206a(RecyclerView.AbstractC4667e0 abstractC4667e0, RecyclerView.AbstractC4675m.c cVar, RecyclerView.AbstractC4675m.c cVar2);

        /* renamed from: b */
        void mo22207b(RecyclerView.AbstractC4667e0 abstractC4667e0);

        /* renamed from: c */
        void mo22208c(RecyclerView.AbstractC4667e0 abstractC4667e0, @NonNull RecyclerView.AbstractC4675m.c cVar, RecyclerView.AbstractC4675m.c cVar2);

        /* renamed from: d */
        void mo22209d(RecyclerView.AbstractC4667e0 abstractC4667e0, @NonNull RecyclerView.AbstractC4675m.c cVar, @NonNull RecyclerView.AbstractC4675m.c cVar2);
    }

    /* renamed from: a */
    public void m22619a(RecyclerView.AbstractC4667e0 abstractC4667e0, RecyclerView.AbstractC4675m.c cVar) {
        a aVarM22637b = this.f26041a.get(abstractC4667e0);
        if (aVarM22637b == null) {
            aVarM22637b = a.m22637b();
            this.f26041a.put(abstractC4667e0, aVarM22637b);
        }
        aVarM22637b.f26044a |= 2;
        aVarM22637b.f26045b = cVar;
    }

    /* renamed from: b */
    public void m22620b(RecyclerView.AbstractC4667e0 abstractC4667e0) {
        a aVarM22637b = this.f26041a.get(abstractC4667e0);
        if (aVarM22637b == null) {
            aVarM22637b = a.m22637b();
            this.f26041a.put(abstractC4667e0, aVarM22637b);
        }
        aVarM22637b.f26044a |= 1;
    }

    /* renamed from: c */
    public void m22621c(long j14, RecyclerView.AbstractC4667e0 abstractC4667e0) {
        this.f26042b.m6288i(j14, abstractC4667e0);
    }

    /* renamed from: d */
    public void m22622d(RecyclerView.AbstractC4667e0 abstractC4667e0, RecyclerView.AbstractC4675m.c cVar) {
        a aVarM22637b = this.f26041a.get(abstractC4667e0);
        if (aVarM22637b == null) {
            aVarM22637b = a.m22637b();
            this.f26041a.put(abstractC4667e0, aVarM22637b);
        }
        aVarM22637b.f26046c = cVar;
        aVarM22637b.f26044a |= 8;
    }

    /* renamed from: e */
    public void m22623e(RecyclerView.AbstractC4667e0 abstractC4667e0, RecyclerView.AbstractC4675m.c cVar) {
        a aVarM22637b = this.f26041a.get(abstractC4667e0);
        if (aVarM22637b == null) {
            aVarM22637b = a.m22637b();
            this.f26041a.put(abstractC4667e0, aVarM22637b);
        }
        aVarM22637b.f26045b = cVar;
        aVarM22637b.f26044a |= 4;
    }

    /* renamed from: f */
    public void m22624f() {
        this.f26041a.clear();
        this.f26042b.m6281a();
    }

    /* renamed from: g */
    public RecyclerView.AbstractC4667e0 m22625g(long j14) {
        return this.f26042b.m6284e(j14);
    }

    /* renamed from: h */
    public boolean m22626h(RecyclerView.AbstractC4667e0 abstractC4667e0) {
        a aVar = this.f26041a.get(abstractC4667e0);
        return (aVar == null || (aVar.f26044a & 1) == 0) ? false : true;
    }

    /* renamed from: i */
    public boolean m22627i(RecyclerView.AbstractC4667e0 abstractC4667e0) {
        a aVar = this.f26041a.get(abstractC4667e0);
        return (aVar == null || (aVar.f26044a & 4) == 0) ? false : true;
    }

    /* renamed from: j */
    public void m22628j() {
        a.m22636a();
    }

    /* renamed from: k */
    public void m22629k(RecyclerView.AbstractC4667e0 abstractC4667e0) {
        m22634p(abstractC4667e0);
    }

    /* renamed from: l */
    public final RecyclerView.AbstractC4675m.c m22630l(RecyclerView.AbstractC4667e0 abstractC4667e0, int i14) {
        a aVarValueAt;
        RecyclerView.AbstractC4675m.c cVar;
        int iIndexOfKey = this.f26041a.indexOfKey(abstractC4667e0);
        if (iIndexOfKey >= 0 && (aVarValueAt = this.f26041a.valueAt(iIndexOfKey)) != null) {
            int i15 = aVarValueAt.f26044a;
            if ((i15 & i14) != 0) {
                int i16 = (~i14) & i15;
                aVarValueAt.f26044a = i16;
                if (i14 == 4) {
                    cVar = aVarValueAt.f26045b;
                } else {
                    if (i14 != 8) {
                        throw new IllegalArgumentException("Must provide flag PRE or POST");
                    }
                    cVar = aVarValueAt.f26046c;
                }
                if ((i16 & 12) == 0) {
                    this.f26041a.removeAt(iIndexOfKey);
                    a.m22638c(aVarValueAt);
                }
                return cVar;
            }
        }
        return null;
    }

    /* renamed from: m */
    public RecyclerView.AbstractC4675m.c m22631m(RecyclerView.AbstractC4667e0 abstractC4667e0) {
        return m22630l(abstractC4667e0, 8);
    }

    /* renamed from: n */
    public RecyclerView.AbstractC4675m.c m22632n(RecyclerView.AbstractC4667e0 abstractC4667e0) {
        return m22630l(abstractC4667e0, 4);
    }

    /* renamed from: o */
    public void m22633o(b bVar) {
        for (int size = this.f26041a.getSize() - 1; size >= 0; size--) {
            RecyclerView.AbstractC4667e0 abstractC4667e0KeyAt = this.f26041a.keyAt(size);
            a aVarRemoveAt = this.f26041a.removeAt(size);
            int i14 = aVarRemoveAt.f26044a;
            if ((i14 & 3) == 3) {
                bVar.mo22207b(abstractC4667e0KeyAt);
            } else if ((i14 & 1) != 0) {
                RecyclerView.AbstractC4675m.c cVar = aVarRemoveAt.f26045b;
                if (cVar == null) {
                    bVar.mo22207b(abstractC4667e0KeyAt);
                } else {
                    bVar.mo22208c(abstractC4667e0KeyAt, cVar, aVarRemoveAt.f26046c);
                }
            } else if ((i14 & 14) == 14) {
                bVar.mo22206a(abstractC4667e0KeyAt, aVarRemoveAt.f26045b, aVarRemoveAt.f26046c);
            } else if ((i14 & 12) == 12) {
                bVar.mo22209d(abstractC4667e0KeyAt, aVarRemoveAt.f26045b, aVarRemoveAt.f26046c);
            } else if ((i14 & 4) != 0) {
                bVar.mo22208c(abstractC4667e0KeyAt, aVarRemoveAt.f26045b, null);
            } else if ((i14 & 8) != 0) {
                bVar.mo22206a(abstractC4667e0KeyAt, aVarRemoveAt.f26045b, aVarRemoveAt.f26046c);
            }
            a.m22638c(aVarRemoveAt);
        }
    }

    /* renamed from: p */
    public void m22634p(RecyclerView.AbstractC4667e0 abstractC4667e0) {
        a aVar = this.f26041a.get(abstractC4667e0);
        if (aVar == null) {
            return;
        }
        aVar.f26044a &= -2;
    }

    /* renamed from: q */
    public void m22635q(RecyclerView.AbstractC4667e0 abstractC4667e0) {
        int iM6291l = this.f26042b.m6291l() - 1;
        while (true) {
            if (iM6291l < 0) {
                break;
            }
            if (abstractC4667e0 == this.f26042b.m6292m(iM6291l)) {
                this.f26042b.m6290k(iM6291l);
                break;
            }
            iM6291l--;
        }
        a aVarRemove = this.f26041a.remove(abstractC4667e0);
        if (aVarRemove != null) {
            a.m22638c(aVarRemove);
        }
    }
}
