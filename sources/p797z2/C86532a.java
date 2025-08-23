package p797z2;

import androidx.annotation.NonNull;
import androidx.collection.C1739a1;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import p397l3.C42824g;
import p397l3.InterfaceC42823f;

/* compiled from: DirectedAcyclicGraph.java */
/* renamed from: z2.a */
/* loaded from: classes.dex */
public final class C86532a<T> {

    /* renamed from: a */
    public final InterfaceC42823f<ArrayList<T>> f357013a = new C42824g(10);

    /* renamed from: b */
    public final C1739a1<T, ArrayList<T>> f357014b = new C1739a1<>();

    /* renamed from: c */
    public final ArrayList<T> f357015c = new ArrayList<>();

    /* renamed from: d */
    public final HashSet<T> f357016d = new HashSet<>();

    /* renamed from: a */
    public void m271559a(@NonNull T t14, @NonNull T t15) {
        if (!this.f357014b.containsKey(t14) || !this.f357014b.containsKey(t15)) {
            throw new IllegalArgumentException("All nodes must be present in the graph before being added as an edge");
        }
        ArrayList<T> arrayListM271564f = this.f357014b.get(t14);
        if (arrayListM271564f == null) {
            arrayListM271564f = m271564f();
            this.f357014b.put(t14, arrayListM271564f);
        }
        arrayListM271564f.add(t15);
    }

    /* renamed from: b */
    public void m271560b(@NonNull T t14) {
        if (this.f357014b.containsKey(t14)) {
            return;
        }
        this.f357014b.put(t14, null);
    }

    /* renamed from: c */
    public void m271561c() {
        int size = this.f357014b.getSize();
        for (int i14 = 0; i14 < size; i14++) {
            ArrayList<T> arrayListValueAt = this.f357014b.valueAt(i14);
            if (arrayListValueAt != null) {
                m271569k(arrayListValueAt);
            }
        }
        this.f357014b.clear();
    }

    /* renamed from: d */
    public boolean m271562d(@NonNull T t14) {
        return this.f357014b.containsKey(t14);
    }

    /* renamed from: e */
    public final void m271563e(T t14, ArrayList<T> arrayList, HashSet<T> hashSet) {
        if (arrayList.contains(t14)) {
            return;
        }
        if (hashSet.contains(t14)) {
            throw new RuntimeException("This graph contains cyclic dependencies");
        }
        hashSet.add(t14);
        ArrayList<T> arrayList2 = this.f357014b.get(t14);
        if (arrayList2 != null) {
            int size = arrayList2.size();
            for (int i14 = 0; i14 < size; i14++) {
                m271563e(arrayList2.get(i14), arrayList, hashSet);
            }
        }
        hashSet.remove(t14);
        arrayList.add(t14);
    }

    @NonNull
    /* renamed from: f */
    public final ArrayList<T> m271564f() {
        ArrayList<T> arrayListMo135051a = this.f357013a.mo135051a();
        return arrayListMo135051a == null ? new ArrayList<>() : arrayListMo135051a;
    }

    /* renamed from: g */
    public List m271565g(@NonNull T t14) {
        return this.f357014b.get(t14);
    }

    /* renamed from: h */
    public List<T> m271566h(@NonNull T t14) {
        int size = this.f357014b.getSize();
        ArrayList arrayList = null;
        for (int i14 = 0; i14 < size; i14++) {
            ArrayList<T> arrayListValueAt = this.f357014b.valueAt(i14);
            if (arrayListValueAt != null && arrayListValueAt.contains(t14)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(this.f357014b.keyAt(i14));
            }
        }
        return arrayList;
    }

    @NonNull
    /* renamed from: i */
    public ArrayList<T> m271567i() {
        this.f357015c.clear();
        this.f357016d.clear();
        int size = this.f357014b.getSize();
        for (int i14 = 0; i14 < size; i14++) {
            m271563e(this.f357014b.keyAt(i14), this.f357015c, this.f357016d);
        }
        return this.f357015c;
    }

    /* renamed from: j */
    public boolean m271568j(@NonNull T t14) {
        int size = this.f357014b.getSize();
        for (int i14 = 0; i14 < size; i14++) {
            ArrayList<T> arrayListValueAt = this.f357014b.valueAt(i14);
            if (arrayListValueAt != null && arrayListValueAt.contains(t14)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: k */
    public final void m271569k(@NonNull ArrayList<T> arrayList) {
        arrayList.clear();
        this.f357013a.mo135052b(arrayList);
    }
}
