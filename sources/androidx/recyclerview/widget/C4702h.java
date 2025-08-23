package androidx.recyclerview.widget;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/* compiled from: DiffUtil.java */
/* renamed from: androidx.recyclerview.widget.h */
/* loaded from: classes12.dex */
public class C4702h {

    /* renamed from: a */
    public static final Comparator<d> f25932a = new a();

    /* compiled from: DiffUtil.java */
    /* renamed from: androidx.recyclerview.widget.h$a */
    public class a implements Comparator<d> {
        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(d dVar, d dVar2) {
            return dVar.f25935a - dVar2.f25935a;
        }
    }

    /* compiled from: DiffUtil.java */
    /* renamed from: androidx.recyclerview.widget.h$b */
    public static abstract class b {
        public abstract boolean areContentsTheSame(int i14, int i15);

        public abstract boolean areItemsTheSame(int i14, int i15);

        public Object getChangePayload(int i14, int i15) {
            return null;
        }

        public abstract int getNewListSize();

        public abstract int getOldListSize();
    }

    /* compiled from: DiffUtil.java */
    /* renamed from: androidx.recyclerview.widget.h$c */
    public static class c {

        /* renamed from: a */
        public final int[] f25933a;

        /* renamed from: b */
        public final int f25934b;

        public c(int i14) {
            int[] iArr = new int[i14];
            this.f25933a = iArr;
            this.f25934b = iArr.length / 2;
        }

        /* renamed from: a */
        public int[] m22508a() {
            return this.f25933a;
        }

        /* renamed from: b */
        public int m22509b(int i14) {
            return this.f25933a[i14 + this.f25934b];
        }

        /* renamed from: c */
        public void m22510c(int i14, int i15) {
            this.f25933a[i14 + this.f25934b] = i15;
        }
    }

    /* compiled from: DiffUtil.java */
    /* renamed from: androidx.recyclerview.widget.h$d */
    public static class d {

        /* renamed from: a */
        public final int f25935a;

        /* renamed from: b */
        public final int f25936b;

        /* renamed from: c */
        public final int f25937c;

        public d(int i14, int i15, int i16) {
            this.f25935a = i14;
            this.f25936b = i15;
            this.f25937c = i16;
        }

        /* renamed from: a */
        public int m22511a() {
            return this.f25935a + this.f25937c;
        }

        /* renamed from: b */
        public int m22512b() {
            return this.f25936b + this.f25937c;
        }
    }

    /* compiled from: DiffUtil.java */
    /* renamed from: androidx.recyclerview.widget.h$e */
    public static class e {

        /* renamed from: a */
        public final List<d> f25938a;

        /* renamed from: b */
        public final int[] f25939b;

        /* renamed from: c */
        public final int[] f25940c;

        /* renamed from: d */
        public final b f25941d;

        /* renamed from: e */
        public final int f25942e;

        /* renamed from: f */
        public final int f25943f;

        /* renamed from: g */
        public final boolean f25944g;

        public e(b bVar, List<d> list, int[] iArr, int[] iArr2, boolean z14) {
            this.f25938a = list;
            this.f25939b = iArr;
            this.f25940c = iArr2;
            Arrays.fill(iArr, 0);
            Arrays.fill(iArr2, 0);
            this.f25941d = bVar;
            this.f25942e = bVar.getOldListSize();
            this.f25943f = bVar.getNewListSize();
            this.f25944g = z14;
            m22514a();
            m22518e();
        }

        /* renamed from: g */
        public static g m22513g(Collection<g> collection, int i14, boolean z14) {
            g next;
            Iterator<g> it = collection.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (next.f25945a == i14 && next.f25947c == z14) {
                    it.remove();
                    break;
                }
            }
            while (it.hasNext()) {
                g next2 = it.next();
                if (z14) {
                    next2.f25946b--;
                } else {
                    next2.f25946b++;
                }
            }
            return next;
        }

        /* renamed from: a */
        public final void m22514a() {
            d dVar = this.f25938a.isEmpty() ? null : this.f25938a.get(0);
            if (dVar == null || dVar.f25935a != 0 || dVar.f25936b != 0) {
                this.f25938a.add(0, new d(0, 0, 0));
            }
            this.f25938a.add(new d(this.f25942e, this.f25943f, 0));
        }

        /* renamed from: b */
        public void m22515b(@NonNull InterfaceC4709o interfaceC4709o) {
            int i14;
            C4699e c4699e = interfaceC4709o instanceof C4699e ? (C4699e) interfaceC4709o : new C4699e(interfaceC4709o);
            int i15 = this.f25942e;
            ArrayDeque arrayDeque = new ArrayDeque();
            int i16 = this.f25942e;
            int i17 = this.f25943f;
            for (int size = this.f25938a.size() - 1; size >= 0; size--) {
                d dVar = this.f25938a.get(size);
                int iM22511a = dVar.m22511a();
                int iM22512b = dVar.m22512b();
                while (true) {
                    if (i16 <= iM22511a) {
                        break;
                    }
                    i16--;
                    int i18 = this.f25939b[i16];
                    if ((i18 & 12) != 0) {
                        int i19 = i18 >> 4;
                        g gVarM22513g = m22513g(arrayDeque, i19, false);
                        if (gVarM22513g != null) {
                            int i24 = (i15 - gVarM22513g.f25946b) - 1;
                            c4699e.mo22460d(i16, i24);
                            if ((i18 & 4) != 0) {
                                c4699e.mo22459c(i24, 1, this.f25941d.getChangePayload(i16, i19));
                            }
                        } else {
                            arrayDeque.add(new g(i16, (i15 - i16) - 1, true));
                        }
                    } else {
                        c4699e.mo22458b(i16, 1);
                        i15--;
                    }
                }
                while (i17 > iM22512b) {
                    i17--;
                    int i25 = this.f25940c[i17];
                    if ((i25 & 12) != 0) {
                        int i26 = i25 >> 4;
                        g gVarM22513g2 = m22513g(arrayDeque, i26, true);
                        if (gVarM22513g2 == null) {
                            arrayDeque.add(new g(i17, i15 - i16, false));
                        } else {
                            c4699e.mo22460d((i15 - gVarM22513g2.f25946b) - 1, i16);
                            if ((i25 & 4) != 0) {
                                c4699e.mo22459c(i16, 1, this.f25941d.getChangePayload(i26, i17));
                            }
                        }
                    } else {
                        c4699e.mo22457a(i16, 1);
                        i15++;
                    }
                }
                int i27 = dVar.f25935a;
                int i28 = dVar.f25936b;
                for (i14 = 0; i14 < dVar.f25937c; i14++) {
                    if ((this.f25939b[i27] & 15) == 2) {
                        c4699e.mo22459c(i27, 1, this.f25941d.getChangePayload(i27, i28));
                    }
                    i27++;
                    i28++;
                }
                i16 = dVar.f25935a;
                i17 = dVar.f25936b;
            }
            c4699e.m22473e();
        }

        /* renamed from: c */
        public void m22516c(@NonNull RecyclerView.AbstractC4670h abstractC4670h) {
            m22515b(new C4696b(abstractC4670h));
        }

        /* renamed from: d */
        public final void m22517d(int i14) {
            int size = this.f25938a.size();
            int iM22512b = 0;
            for (int i15 = 0; i15 < size; i15++) {
                d dVar = this.f25938a.get(i15);
                while (iM22512b < dVar.f25936b) {
                    if (this.f25940c[iM22512b] == 0 && this.f25941d.areItemsTheSame(i14, iM22512b)) {
                        int i16 = this.f25941d.areContentsTheSame(i14, iM22512b) ? 8 : 4;
                        this.f25939b[i14] = (iM22512b << 4) | i16;
                        this.f25940c[iM22512b] = (i14 << 4) | i16;
                        return;
                    }
                    iM22512b++;
                }
                iM22512b = dVar.m22512b();
            }
        }

        /* renamed from: e */
        public final void m22518e() {
            for (d dVar : this.f25938a) {
                for (int i14 = 0; i14 < dVar.f25937c; i14++) {
                    int i15 = dVar.f25935a + i14;
                    int i16 = dVar.f25936b + i14;
                    int i17 = this.f25941d.areContentsTheSame(i15, i16) ? 1 : 2;
                    this.f25939b[i15] = (i16 << 4) | i17;
                    this.f25940c[i16] = (i15 << 4) | i17;
                }
            }
            if (this.f25944g) {
                m22519f();
            }
        }

        /* renamed from: f */
        public final void m22519f() {
            int iM22511a = 0;
            for (d dVar : this.f25938a) {
                while (iM22511a < dVar.f25935a) {
                    if (this.f25939b[iM22511a] == 0) {
                        m22517d(iM22511a);
                    }
                    iM22511a++;
                }
                iM22511a = dVar.m22511a();
            }
        }
    }

    /* compiled from: DiffUtil.java */
    /* renamed from: androidx.recyclerview.widget.h$f */
    public static abstract class f<T> {
        public abstract boolean areContentsTheSame(@NonNull T t14, @NonNull T t15);

        public abstract boolean areItemsTheSame(@NonNull T t14, @NonNull T t15);

        public Object getChangePayload(@NonNull T t14, @NonNull T t15) {
            return null;
        }
    }

    /* compiled from: DiffUtil.java */
    /* renamed from: androidx.recyclerview.widget.h$g */
    public static class g {

        /* renamed from: a */
        public int f25945a;

        /* renamed from: b */
        public int f25946b;

        /* renamed from: c */
        public boolean f25947c;

        public g(int i14, int i15, boolean z14) {
            this.f25945a = i14;
            this.f25946b = i15;
            this.f25947c = z14;
        }
    }

    /* compiled from: DiffUtil.java */
    /* renamed from: androidx.recyclerview.widget.h$h */
    public static class h {

        /* renamed from: a */
        public int f25948a;

        /* renamed from: b */
        public int f25949b;

        /* renamed from: c */
        public int f25950c;

        /* renamed from: d */
        public int f25951d;

        public h() {
        }

        /* renamed from: a */
        public int m22520a() {
            return this.f25951d - this.f25950c;
        }

        /* renamed from: b */
        public int m22521b() {
            return this.f25949b - this.f25948a;
        }

        public h(int i14, int i15, int i16, int i17) {
            this.f25948a = i14;
            this.f25949b = i15;
            this.f25950c = i16;
            this.f25951d = i17;
        }
    }

    /* compiled from: DiffUtil.java */
    /* renamed from: androidx.recyclerview.widget.h$i */
    public static class i {

        /* renamed from: a */
        public int f25952a;

        /* renamed from: b */
        public int f25953b;

        /* renamed from: c */
        public int f25954c;

        /* renamed from: d */
        public int f25955d;

        /* renamed from: e */
        public boolean f25956e;

        /* renamed from: a */
        public int m22522a() {
            return Math.min(this.f25954c - this.f25952a, this.f25955d - this.f25953b);
        }

        /* renamed from: b */
        public boolean m22523b() {
            return this.f25955d - this.f25953b != this.f25954c - this.f25952a;
        }

        /* renamed from: c */
        public boolean m22524c() {
            return this.f25955d - this.f25953b > this.f25954c - this.f25952a;
        }

        @NonNull
        /* renamed from: d */
        public d m22525d() {
            if (m22523b()) {
                return this.f25956e ? new d(this.f25952a, this.f25953b, m22522a()) : m22524c() ? new d(this.f25952a, this.f25953b + 1, m22522a()) : new d(this.f25952a + 1, this.f25953b, m22522a());
            }
            int i14 = this.f25952a;
            return new d(i14, this.f25953b, this.f25954c - i14);
        }
    }

    /* renamed from: a */
    public static i m22502a(h hVar, b bVar, c cVar, c cVar2, int i14) {
        int iM22509b;
        int i15;
        int i16;
        boolean z14 = (hVar.m22521b() - hVar.m22520a()) % 2 == 0;
        int iM22521b = hVar.m22521b() - hVar.m22520a();
        int i17 = -i14;
        for (int i18 = i17; i18 <= i14; i18 += 2) {
            if (i18 == i17 || (i18 != i14 && cVar2.m22509b(i18 + 1) < cVar2.m22509b(i18 - 1))) {
                iM22509b = cVar2.m22509b(i18 + 1);
                i15 = iM22509b;
            } else {
                iM22509b = cVar2.m22509b(i18 - 1);
                i15 = iM22509b - 1;
            }
            int i19 = hVar.f25951d - ((hVar.f25949b - i15) - i18);
            int i24 = (i14 == 0 || i15 != iM22509b) ? i19 : i19 + 1;
            while (i15 > hVar.f25948a && i19 > hVar.f25950c && bVar.areItemsTheSame(i15 - 1, i19 - 1)) {
                i15--;
                i19--;
            }
            cVar2.m22510c(i18, i15);
            if (z14 && (i16 = iM22521b - i18) >= i17 && i16 <= i14 && cVar.m22509b(i16) >= i15) {
                i iVar = new i();
                iVar.f25952a = i15;
                iVar.f25953b = i19;
                iVar.f25954c = iM22509b;
                iVar.f25955d = i24;
                iVar.f25956e = true;
                return iVar;
            }
        }
        return null;
    }

    @NonNull
    /* renamed from: b */
    public static e m22503b(@NonNull b bVar) {
        return m22504c(bVar, true);
    }

    @NonNull
    /* renamed from: c */
    public static e m22504c(@NonNull b bVar, boolean z14) {
        int oldListSize = bVar.getOldListSize();
        int newListSize = bVar.getNewListSize();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(new h(0, oldListSize, 0, newListSize));
        int i14 = ((((oldListSize + newListSize) + 1) / 2) * 2) + 1;
        c cVar = new c(i14);
        c cVar2 = new c(i14);
        ArrayList arrayList3 = new ArrayList();
        while (!arrayList2.isEmpty()) {
            h hVar = (h) arrayList2.remove(arrayList2.size() - 1);
            i iVarM22506e = m22506e(hVar, bVar, cVar, cVar2);
            if (iVarM22506e != null) {
                if (iVarM22506e.m22522a() > 0) {
                    arrayList.add(iVarM22506e.m22525d());
                }
                h hVar2 = arrayList3.isEmpty() ? new h() : (h) arrayList3.remove(arrayList3.size() - 1);
                hVar2.f25948a = hVar.f25948a;
                hVar2.f25950c = hVar.f25950c;
                hVar2.f25949b = iVarM22506e.f25952a;
                hVar2.f25951d = iVarM22506e.f25953b;
                arrayList2.add(hVar2);
                hVar.f25949b = hVar.f25949b;
                hVar.f25951d = hVar.f25951d;
                hVar.f25948a = iVarM22506e.f25954c;
                hVar.f25950c = iVarM22506e.f25955d;
                arrayList2.add(hVar);
            } else {
                arrayList3.add(hVar);
            }
        }
        Collections.sort(arrayList, f25932a);
        return new e(bVar, arrayList, cVar.m22508a(), cVar2.m22508a(), z14);
    }

    /* renamed from: d */
    public static i m22505d(h hVar, b bVar, c cVar, c cVar2, int i14) {
        int iM22509b;
        int i15;
        int i16;
        boolean z14 = Math.abs(hVar.m22521b() - hVar.m22520a()) % 2 == 1;
        int iM22521b = hVar.m22521b() - hVar.m22520a();
        int i17 = -i14;
        for (int i18 = i17; i18 <= i14; i18 += 2) {
            if (i18 == i17 || (i18 != i14 && cVar.m22509b(i18 + 1) > cVar.m22509b(i18 - 1))) {
                iM22509b = cVar.m22509b(i18 + 1);
                i15 = iM22509b;
            } else {
                iM22509b = cVar.m22509b(i18 - 1);
                i15 = iM22509b + 1;
            }
            int i19 = (hVar.f25950c + (i15 - hVar.f25948a)) - i18;
            int i24 = (i14 == 0 || i15 != iM22509b) ? i19 : i19 - 1;
            while (i15 < hVar.f25949b && i19 < hVar.f25951d && bVar.areItemsTheSame(i15, i19)) {
                i15++;
                i19++;
            }
            cVar.m22510c(i18, i15);
            if (z14 && (i16 = iM22521b - i18) >= i17 + 1 && i16 <= i14 - 1 && cVar2.m22509b(i16) <= i15) {
                i iVar = new i();
                iVar.f25952a = iM22509b;
                iVar.f25953b = i24;
                iVar.f25954c = i15;
                iVar.f25955d = i19;
                iVar.f25956e = false;
                return iVar;
            }
        }
        return null;
    }

    /* renamed from: e */
    public static i m22506e(h hVar, b bVar, c cVar, c cVar2) {
        if (hVar.m22521b() >= 1 && hVar.m22520a() >= 1) {
            int iM22521b = ((hVar.m22521b() + hVar.m22520a()) + 1) / 2;
            cVar.m22510c(1, hVar.f25948a);
            cVar2.m22510c(1, hVar.f25949b);
            for (int i14 = 0; i14 < iM22521b; i14++) {
                i iVarM22505d = m22505d(hVar, bVar, cVar, cVar2, i14);
                if (iVarM22505d != null) {
                    return iVarM22505d;
                }
                i iVarM22502a = m22502a(hVar, bVar, cVar, cVar2, i14);
                if (iVarM22502a != null) {
                    return iVarM22502a;
                }
            }
        }
        return null;
    }
}
