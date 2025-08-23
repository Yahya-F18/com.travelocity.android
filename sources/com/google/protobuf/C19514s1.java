package com.google.protobuf;

import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* compiled from: UnmodifiableLazyStringList.java */
@Deprecated
/* renamed from: com.google.protobuf.s1 */
/* loaded from: classes11.dex */
public class C19514s1 extends AbstractList<String> implements InterfaceC19480h0, RandomAccess {

    /* renamed from: d */
    public final InterfaceC19480h0 f64560d;

    /* compiled from: UnmodifiableLazyStringList.java */
    /* renamed from: com.google.protobuf.s1$a */
    public class a implements ListIterator<String> {

        /* renamed from: d */
        public ListIterator<String> f64561d;

        /* renamed from: e */
        public final /* synthetic */ int f64562e;

        public a(int i14) {
            this.f64562e = i14;
            this.f64561d = C19514s1.this.f64560d.listIterator(i14);
        }

        @Override // java.util.ListIterator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void add(String str) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public String next() {
            return this.f64561d.next();
        }

        @Override // java.util.ListIterator
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public String previous() {
            return this.f64561d.previous();
        }

        @Override // java.util.ListIterator
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void set(String str) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public boolean hasNext() {
            return this.f64561d.hasNext();
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            return this.f64561d.hasPrevious();
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return this.f64561d.nextIndex();
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return this.f64561d.previousIndex();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }
    }

    /* compiled from: UnmodifiableLazyStringList.java */
    /* renamed from: com.google.protobuf.s1$b */
    public class b implements Iterator<String> {

        /* renamed from: d */
        public Iterator<String> f64564d;

        public b() {
            this.f64564d = C19514s1.this.f64560d.iterator();
        }

        @Override // java.util.Iterator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public String next() {
            return this.f64564d.next();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f64564d.hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }
    }

    public C19514s1(InterfaceC19480h0 interfaceC19480h0) {
        this.f64560d = interfaceC19480h0;
    }

    @Override // com.google.protobuf.InterfaceC19480h0
    /* renamed from: e */
    public List<?> mo54258e() {
        return this.f64560d.mo54258e();
    }

    @Override // com.google.protobuf.InterfaceC19480h0
    /* renamed from: h */
    public Object mo54259h(int i14) {
        return this.f64560d.mo54259h(i14);
    }

    @Override // java.util.AbstractList, java.util.List
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public String get(int i14) {
        return (String) this.f64560d.get(i14);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator<String> iterator() {
        return new b();
    }

    @Override // java.util.AbstractList, java.util.List
    public ListIterator<String> listIterator(int i14) {
        return new a(i14);
    }

    @Override // com.google.protobuf.InterfaceC19480h0
    /* renamed from: r */
    public void mo54265r(AbstractC19479h abstractC19479h) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f64560d.size();
    }

    @Override // com.google.protobuf.InterfaceC19480h0
    /* renamed from: d */
    public InterfaceC19480h0 mo54257d() {
        return this;
    }
}
