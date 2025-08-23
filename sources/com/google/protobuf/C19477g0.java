package com.google.protobuf;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* compiled from: LazyStringArrayList.java */
/* renamed from: com.google.protobuf.g0 */
/* loaded from: classes11.dex */
public class C19477g0 extends AbstractC19464c<String> implements InterfaceC19480h0, RandomAccess {

    /* renamed from: f */
    public static final C19477g0 f64403f;

    /* renamed from: g */
    @Deprecated
    public static final InterfaceC19480h0 f64404g;

    /* renamed from: e */
    public final List<Object> f64405e;

    static {
        C19477g0 c19477g0 = new C19477g0(false);
        f64403f = c19477g0;
        f64404g = c19477g0;
    }

    public C19477g0(boolean z14) {
        super(z14);
        this.f64405e = Collections.EMPTY_LIST;
    }

    /* renamed from: j */
    public static String m54256j(Object obj) {
        return obj instanceof String ? (String) obj : obj instanceof AbstractC19479h ? ((AbstractC19479h) obj).m54293S() : C19531z.m55068j((byte[]) obj);
    }

    @Override // com.google.protobuf.AbstractC19464c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends String> collection) {
        return addAll(size(), collection);
    }

    @Override // com.google.protobuf.AbstractC19464c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        m54174b();
        this.f64405e.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.protobuf.InterfaceC19480h0
    /* renamed from: d */
    public InterfaceC19480h0 mo54257d() {
        return mo54176g() ? new C19514s1(this) : this;
    }

    @Override // com.google.protobuf.InterfaceC19480h0
    /* renamed from: e */
    public List<?> mo54258e() {
        return Collections.unmodifiableList(this.f64405e);
    }

    @Override // com.google.protobuf.AbstractC19464c, java.util.AbstractList, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override // com.google.protobuf.AbstractC19464c, com.google.protobuf.C19531z.i
    /* renamed from: g */
    public /* bridge */ /* synthetic */ boolean mo54176g() {
        return super.mo54176g();
    }

    @Override // com.google.protobuf.InterfaceC19480h0
    /* renamed from: h */
    public Object mo54259h(int i14) {
        return this.f64405e.get(i14);
    }

    @Override // com.google.protobuf.AbstractC19464c, java.util.AbstractList, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    @Override // java.util.AbstractList, java.util.List
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public void add(int i14, String str) {
        m54174b();
        this.f64405e.add(i14, str);
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public String get(int i14) {
        Object obj = this.f64405e.get(i14);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof AbstractC19479h) {
            AbstractC19479h abstractC19479h = (AbstractC19479h) obj;
            String strM54293S = abstractC19479h.m54293S();
            if (abstractC19479h.mo54149D()) {
                this.f64405e.set(i14, strM54293S);
            }
            return strM54293S;
        }
        byte[] bArr = (byte[]) obj;
        String strM55068j = C19531z.m55068j(bArr);
        if (C19531z.m55065g(bArr)) {
            this.f64405e.set(i14, strM55068j);
        }
        return strM55068j;
    }

    @Override // com.google.protobuf.C19531z.i, com.google.protobuf.C19531z.a
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public C19477g0 mo54234a(int i14) {
        if (i14 < size()) {
            throw new IllegalArgumentException();
        }
        ArrayList arrayList = new ArrayList(i14);
        arrayList.addAll(this.f64405e);
        return new C19477g0((ArrayList<Object>) arrayList);
    }

    @Override // com.google.protobuf.AbstractC19464c, java.util.AbstractList, java.util.List
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public String remove(int i14) {
        m54174b();
        Object objRemove = this.f64405e.remove(i14);
        ((AbstractList) this).modCount++;
        return m54256j(objRemove);
    }

    @Override // java.util.AbstractList, java.util.List
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public String set(int i14, String str) {
        m54174b();
        return m54256j(this.f64405e.set(i14, str));
    }

    @Override // com.google.protobuf.InterfaceC19480h0
    /* renamed from: r */
    public void mo54265r(AbstractC19479h abstractC19479h) {
        m54174b();
        this.f64405e.add(abstractC19479h);
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.protobuf.AbstractC19464c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean removeAll(Collection collection) {
        return super.removeAll(collection);
    }

    @Override // com.google.protobuf.AbstractC19464c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean retainAll(Collection collection) {
        return super.retainAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f64405e.size();
    }

    @Override // com.google.protobuf.AbstractC19464c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean add(Object obj) {
        return super.add(obj);
    }

    @Override // com.google.protobuf.AbstractC19464c, java.util.AbstractList, java.util.List
    public boolean addAll(int i14, Collection<? extends String> collection) {
        m54174b();
        if (collection instanceof InterfaceC19480h0) {
            collection = ((InterfaceC19480h0) collection).mo54258e();
        }
        boolean zAddAll = this.f64405e.addAll(i14, collection);
        ((AbstractList) this).modCount++;
        return zAddAll;
    }

    @Override // com.google.protobuf.AbstractC19464c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean remove(Object obj) {
        return super.remove(obj);
    }

    public C19477g0(int i14) {
        this((ArrayList<Object>) new ArrayList(i14));
    }

    public C19477g0(ArrayList<Object> arrayList) {
        this.f64405e = arrayList;
    }
}
