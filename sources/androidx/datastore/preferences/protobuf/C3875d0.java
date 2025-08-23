package androidx.datastore.preferences.protobuf;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* compiled from: LazyStringArrayList.java */
/* renamed from: androidx.datastore.preferences.protobuf.d0 */
/* loaded from: classes.dex */
public class C3875d0 extends AbstractC3871c<String> implements InterfaceC3878e0, RandomAccess {

    /* renamed from: f */
    public static final C3875d0 f21507f;

    /* renamed from: g */
    public static final InterfaceC3878e0 f21508g;

    /* renamed from: e */
    public final List<Object> f21509e;

    static {
        C3875d0 c3875d0 = new C3875d0();
        f21507f = c3875d0;
        c3875d0.mo17101f();
        f21508g = c3875d0;
    }

    public C3875d0() {
        this(10);
    }

    /* renamed from: j */
    public static String m17116j(Object obj) {
        return obj instanceof String ? (String) obj : obj instanceof AbstractC3886h ? ((AbstractC3886h) obj).m17304F() : C3933z.m17886j((byte[]) obj);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC3871c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends String> collection) {
        return addAll(size(), collection);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC3871c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        m17100b();
        this.f21509e.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3878e0
    /* renamed from: d */
    public InterfaceC3878e0 mo17117d() {
        return mo17102g() ? new C3906n1(this) : this;
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3878e0
    /* renamed from: e */
    public List<?> mo17118e() {
        return Collections.unmodifiableList(this.f21509e);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC3871c, java.util.AbstractList, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC3871c, androidx.datastore.preferences.protobuf.C3933z.i
    /* renamed from: g */
    public /* bridge */ /* synthetic */ boolean mo17102g() {
        return super.mo17102g();
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3878e0
    /* renamed from: h */
    public Object mo17119h(int i14) {
        return this.f21509e.get(i14);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC3871c, java.util.AbstractList, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    @Override // java.util.AbstractList, java.util.List
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public void add(int i14, String str) {
        m17100b();
        this.f21509e.add(i14, str);
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public String get(int i14) {
        Object obj = this.f21509e.get(i14);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof AbstractC3886h) {
            AbstractC3886h abstractC3886h = (AbstractC3886h) obj;
            String strM17304F = abstractC3886h.m17304F();
            if (abstractC3886h.mo17309s()) {
                this.f21509e.set(i14, strM17304F);
            }
            return strM17304F;
        }
        byte[] bArr = (byte[]) obj;
        String strM17886j = C3933z.m17886j(bArr);
        if (C3933z.m17883g(bArr)) {
            this.f21509e.set(i14, strM17886j);
        }
        return strM17886j;
    }

    @Override // androidx.datastore.preferences.protobuf.C3933z.i
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public C3875d0 mo17098a(int i14) {
        if (i14 < size()) {
            throw new IllegalArgumentException();
        }
        ArrayList arrayList = new ArrayList(i14);
        arrayList.addAll(this.f21509e);
        return new C3875d0((ArrayList<Object>) arrayList);
    }

    @Override // java.util.AbstractList, java.util.List
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public String remove(int i14) {
        m17100b();
        Object objRemove = this.f21509e.remove(i14);
        ((AbstractList) this).modCount++;
        return m17116j(objRemove);
    }

    @Override // java.util.AbstractList, java.util.List
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public String set(int i14, String str) {
        m17100b();
        return m17116j(this.f21509e.set(i14, str));
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC3871c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean removeAll(Collection collection) {
        return super.removeAll(collection);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC3871c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean retainAll(Collection collection) {
        return super.retainAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f21509e.size();
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3878e0
    /* renamed from: x */
    public void mo17125x(AbstractC3886h abstractC3886h) {
        m17100b();
        this.f21509e.add(abstractC3886h);
        ((AbstractList) this).modCount++;
    }

    public C3875d0(int i14) {
        this((ArrayList<Object>) new ArrayList(i14));
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC3871c, java.util.AbstractList, java.util.List
    public boolean addAll(int i14, Collection<? extends String> collection) {
        m17100b();
        if (collection instanceof InterfaceC3878e0) {
            collection = ((InterfaceC3878e0) collection).mo17118e();
        }
        boolean zAddAll = this.f21509e.addAll(i14, collection);
        ((AbstractList) this).modCount++;
        return zAddAll;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC3871c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean remove(Object obj) {
        return super.remove(obj);
    }

    public C3875d0(ArrayList<Object> arrayList) {
        this.f21509e = arrayList;
    }
}
