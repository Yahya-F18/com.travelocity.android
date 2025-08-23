package androidx.datastore.preferences.protobuf;

import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* compiled from: UnmodifiableLazyStringList.java */
/* renamed from: androidx.datastore.preferences.protobuf.n1 */
/* loaded from: classes.dex */
public class C3906n1 extends AbstractList<String> implements InterfaceC3878e0, RandomAccess {

    /* renamed from: d */
    public final InterfaceC3878e0 f21623d;

    /* compiled from: UnmodifiableLazyStringList.java */
    /* renamed from: androidx.datastore.preferences.protobuf.n1$a */
    public class a implements ListIterator<String> {

        /* renamed from: d */
        public ListIterator<String> f21624d;

        /* renamed from: e */
        public final /* synthetic */ int f21625e;

        public a(int i14) {
            this.f21625e = i14;
            this.f21624d = C3906n1.this.f21623d.listIterator(i14);
        }

        @Override // java.util.ListIterator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void add(String str) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public String next() {
            return this.f21624d.next();
        }

        @Override // java.util.ListIterator
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public String previous() {
            return this.f21624d.previous();
        }

        @Override // java.util.ListIterator
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void set(String str) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public boolean hasNext() {
            return this.f21624d.hasNext();
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            return this.f21624d.hasPrevious();
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return this.f21624d.nextIndex();
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return this.f21624d.previousIndex();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }
    }

    /* compiled from: UnmodifiableLazyStringList.java */
    /* renamed from: androidx.datastore.preferences.protobuf.n1$b */
    public class b implements Iterator<String> {

        /* renamed from: d */
        public Iterator<String> f21627d;

        public b() {
            this.f21627d = C3906n1.this.f21623d.iterator();
        }

        @Override // java.util.Iterator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public String next() {
            return this.f21627d.next();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f21627d.hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }
    }

    public C3906n1(InterfaceC3878e0 interfaceC3878e0) {
        this.f21623d = interfaceC3878e0;
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3878e0
    /* renamed from: e */
    public List<?> mo17118e() {
        return this.f21623d.mo17118e();
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3878e0
    /* renamed from: h */
    public Object mo17119h(int i14) {
        return this.f21623d.mo17119h(i14);
    }

    @Override // java.util.AbstractList, java.util.List
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public String get(int i14) {
        return (String) this.f21623d.get(i14);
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
        return this.f21623d.size();
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3878e0
    /* renamed from: x */
    public void mo17125x(AbstractC3886h abstractC3886h) {
        throw new UnsupportedOperationException();
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3878e0
    /* renamed from: d */
    public InterfaceC3878e0 mo17117d() {
        return this;
    }
}
