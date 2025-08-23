package com.google.crypto.tink.shaded.protobuf;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* compiled from: LazyStringArrayList.java */
/* renamed from: com.google.crypto.tink.shaded.protobuf.e0 */
/* loaded from: classes10.dex */
public class C19230e0 extends AbstractC19223c<String> implements InterfaceC19233f0, RandomAccess {

    /* renamed from: f */
    public static final C19230e0 f63484f;

    /* renamed from: g */
    public static final InterfaceC19233f0 f63485g;

    /* renamed from: e */
    public final List<Object> f63486e;

    static {
        C19230e0 c19230e0 = new C19230e0();
        f63484f = c19230e0;
        c19230e0.mo52423f();
        f63485g = c19230e0;
    }

    public C19230e0() {
        this(10);
    }

    /* renamed from: j */
    public static String m52498j(Object obj) {
        return obj instanceof String ? (String) obj : obj instanceof AbstractC19241i ? ((AbstractC19241i) obj).m52686F() : C19218a0.m52421j((byte[]) obj);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19233f0
    /* renamed from: I */
    public void mo52499I(AbstractC19241i abstractC19241i) {
        m52436b();
        this.f63486e.add(abstractC19241i);
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC19223c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends String> collection) {
        return addAll(size(), collection);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC19223c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        m52436b();
        this.f63486e.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19233f0
    /* renamed from: d */
    public InterfaceC19233f0 mo52500d() {
        return mo52424g() ? new C19261o1(this) : this;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19233f0
    /* renamed from: e */
    public List<?> mo52501e() {
        return Collections.unmodifiableList(this.f63486e);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC19223c, java.util.AbstractList, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC19223c, com.google.crypto.tink.shaded.protobuf.C19218a0.i
    /* renamed from: g */
    public /* bridge */ /* synthetic */ boolean mo52424g() {
        return super.mo52424g();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19233f0
    /* renamed from: h */
    public Object mo52502h(int i14) {
        return this.f63486e.get(i14);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC19223c, java.util.AbstractList, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    @Override // java.util.AbstractList, java.util.List
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public void add(int i14, String str) {
        m52436b();
        this.f63486e.add(i14, str);
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public String get(int i14) {
        Object obj = this.f63486e.get(i14);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof AbstractC19241i) {
            AbstractC19241i abstractC19241i = (AbstractC19241i) obj;
            String strM52686F = abstractC19241i.m52686F();
            if (abstractC19241i.mo52692s()) {
                this.f63486e.set(i14, strM52686F);
            }
            return strM52686F;
        }
        byte[] bArr = (byte[]) obj;
        String strM52421j = C19218a0.m52421j(bArr);
        if (C19218a0.m52418g(bArr)) {
            this.f63486e.set(i14, strM52421j);
        }
        return strM52421j;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.C19218a0.i
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public C19230e0 mo52422a(int i14) {
        if (i14 < size()) {
            throw new IllegalArgumentException();
        }
        ArrayList arrayList = new ArrayList(i14);
        arrayList.addAll(this.f63486e);
        return new C19230e0((ArrayList<Object>) arrayList);
    }

    @Override // java.util.AbstractList, java.util.List
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public String remove(int i14) {
        m52436b();
        Object objRemove = this.f63486e.remove(i14);
        ((AbstractList) this).modCount++;
        return m52498j(objRemove);
    }

    @Override // java.util.AbstractList, java.util.List
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public String set(int i14, String str) {
        m52436b();
        return m52498j(this.f63486e.set(i14, str));
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC19223c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean removeAll(Collection collection) {
        return super.removeAll(collection);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC19223c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean retainAll(Collection collection) {
        return super.retainAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f63486e.size();
    }

    public C19230e0(int i14) {
        this((ArrayList<Object>) new ArrayList(i14));
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC19223c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean add(Object obj) {
        return super.add(obj);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC19223c, java.util.AbstractList, java.util.List
    public boolean addAll(int i14, Collection<? extends String> collection) {
        m52436b();
        if (collection instanceof InterfaceC19233f0) {
            collection = ((InterfaceC19233f0) collection).mo52501e();
        }
        boolean zAddAll = this.f63486e.addAll(i14, collection);
        ((AbstractList) this).modCount++;
        return zAddAll;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC19223c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean remove(Object obj) {
        return super.remove(obj);
    }

    public C19230e0(ArrayList<Object> arrayList) {
        this.f63486e = arrayList;
    }
}
