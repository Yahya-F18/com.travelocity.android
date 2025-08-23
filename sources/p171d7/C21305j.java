package p171d7;

import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4197k0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import p261g5.C28880a;
import p664v6.InterfaceC77302k;

/* compiled from: WebvttSubtitle.java */
/* renamed from: d7.j */
/* loaded from: classes12.dex */
public final class C21305j implements InterfaceC77302k {

    /* renamed from: d */
    public final List<C21299d> f73466d;

    /* renamed from: e */
    public final long[] f73467e;

    /* renamed from: f */
    public final long[] f73468f;

    public C21305j(List<C21299d> list) {
        this.f73466d = Collections.unmodifiableList(new ArrayList(list));
        this.f73467e = new long[list.size() * 2];
        for (int i14 = 0; i14 < list.size(); i14++) {
            C21299d c21299d = list.get(i14);
            int i15 = i14 * 2;
            long[] jArr = this.f73467e;
            jArr[i15] = c21299d.f73437b;
            jArr[i15 + 1] = c21299d.f73438c;
        }
        long[] jArr2 = this.f73467e;
        long[] jArrCopyOf = Arrays.copyOf(jArr2, jArr2.length);
        this.f73468f = jArrCopyOf;
        Arrays.sort(jArrCopyOf);
    }

    @Override // p664v6.InterfaceC77302k
    /* renamed from: a */
    public long mo27188a(int i14) {
        C4176a.m19070a(i14 >= 0);
        C4176a.m19070a(i14 < this.f73468f.length);
        return this.f73468f[i14];
    }

    @Override // p664v6.InterfaceC77302k
    /* renamed from: b */
    public int mo27189b() {
        return this.f73468f.length;
    }

    @Override // p664v6.InterfaceC77302k
    /* renamed from: i */
    public int mo27190i(long j14) {
        int iM19245d = C4197k0.m19245d(this.f73468f, j14, false, false);
        if (iM19245d < this.f73468f.length) {
            return iM19245d;
        }
        return -1;
    }

    @Override // p664v6.InterfaceC77302k
    /* renamed from: k */
    public List<C28880a> mo27191k(long j14) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i14 = 0; i14 < this.f73466d.size(); i14++) {
            long[] jArr = this.f73467e;
            int i15 = i14 * 2;
            if (jArr[i15] <= j14 && j14 < jArr[i15 + 1]) {
                C21299d c21299d = this.f73466d.get(i14);
                C28880a c28880a = c21299d.f73436a;
                if (c28880a.f107118e == -3.4028235E38f) {
                    arrayList2.add(c21299d);
                } else {
                    arrayList.add(c28880a);
                }
            }
        }
        Collections.sort(arrayList2, new Comparator() { // from class: d7.i
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return Long.compare(((C21299d) obj).f73437b, ((C21299d) obj2).f73437b);
            }
        });
        for (int i16 = 0; i16 < arrayList2.size(); i16++) {
            arrayList.add(((C21299d) arrayList2.get(i16)).f73436a.m86014a().m86024h((-1) - i16, 1).m86017a());
        }
        return arrayList;
    }
}
