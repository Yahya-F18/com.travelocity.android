package com.google.crypto.tink.shaded.protobuf;

import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* compiled from: UnmodifiableLazyStringList.java */
/* renamed from: com.google.crypto.tink.shaded.protobuf.o1 */
/* loaded from: classes10.dex */
public class C19261o1 extends AbstractList<String> implements InterfaceC19233f0, RandomAccess {

    /* renamed from: d */
    public final InterfaceC19233f0 f63583d;

    /* compiled from: UnmodifiableLazyStringList.java */
    /* renamed from: com.google.crypto.tink.shaded.protobuf.o1$a */
    public class a implements ListIterator<String> {

        /* renamed from: d */
        public ListIterator<String> f63584d;

        /* renamed from: e */
        public final /* synthetic */ int f63585e;

        public a(int i14) {
            this.f63585e = i14;
            this.f63584d = C19261o1.this.f63583d.listIterator(i14);
        }

        @Override // java.util.ListIterator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void add(String str) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public String next() {
            return this.f63584d.next();
        }

        @Override // java.util.ListIterator
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public String previous() {
            return this.f63584d.previous();
        }

        @Override // java.util.ListIterator
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void set(String str) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public boolean hasNext() {
            return this.f63584d.hasNext();
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            return this.f63584d.hasPrevious();
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return this.f63584d.nextIndex();
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return this.f63584d.previousIndex();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }
    }

    /* compiled from: UnmodifiableLazyStringList.java */
    /* renamed from: com.google.crypto.tink.shaded.protobuf.o1$b */
    public class b implements Iterator<String> {

        /* renamed from: d */
        public Iterator<String> f63587d;

        public b() {
            this.f63587d = C19261o1.this.f63583d.iterator();
        }

        @Override // java.util.Iterator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public String next() {
            return this.f63587d.next();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f63587d.hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }
    }

    public C19261o1(InterfaceC19233f0 interfaceC19233f0) {
        this.f63583d = interfaceC19233f0;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19233f0
    /* renamed from: I */
    public void mo52499I(AbstractC19241i abstractC19241i) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19233f0
    /* renamed from: e */
    public List<?> mo52501e() {
        return this.f63583d.mo52501e();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19233f0
    /* renamed from: h */
    public Object mo52502h(int i14) {
        return this.f63583d.mo52502h(i14);
    }

    @Override // java.util.AbstractList, java.util.List
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public String get(int i14) {
        return (String) this.f63583d.get(i14);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator<String> iterator() {
        return new b();
    }

    @Override // java.util.AbstractList, java.util.List
    public ListIterator<String> listIterator(int i14) {
        return new a(i14);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f63583d.size();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19233f0
    /* renamed from: d */
    public InterfaceC19233f0 mo52500d() {
        return this;
    }
}
