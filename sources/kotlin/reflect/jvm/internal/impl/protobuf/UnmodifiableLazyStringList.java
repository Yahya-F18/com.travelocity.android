package kotlin.reflect.jvm.internal.impl.protobuf;

import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* loaded from: classes11.dex */
public class UnmodifiableLazyStringList extends AbstractList<String> implements RandomAccess, LazyStringList {

    /* renamed from: d */
    public final LazyStringList f163054d;

    /* renamed from: kotlin.reflect.jvm.internal.impl.protobuf.UnmodifiableLazyStringList$a */
    public class C41262a implements ListIterator<String> {

        /* renamed from: d */
        public ListIterator<String> f163055d;

        /* renamed from: e */
        public final /* synthetic */ int f163056e;

        public C41262a(int i14) {
            this.f163056e = i14;
            this.f163055d = UnmodifiableLazyStringList.this.f163054d.listIterator(i14);
        }

        @Override // java.util.ListIterator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void add(String str) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public String next() {
            return this.f163055d.next();
        }

        @Override // java.util.ListIterator
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public String previous() {
            return this.f163055d.previous();
        }

        @Override // java.util.ListIterator
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void set(String str) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public boolean hasNext() {
            return this.f163055d.hasNext();
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            return this.f163055d.hasPrevious();
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return this.f163055d.nextIndex();
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return this.f163055d.previousIndex();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }
    }

    /* renamed from: kotlin.reflect.jvm.internal.impl.protobuf.UnmodifiableLazyStringList$b */
    public class C41263b implements Iterator<String> {

        /* renamed from: d */
        public Iterator<String> f163058d;

        public C41263b() {
            this.f163058d = UnmodifiableLazyStringList.this.f163054d.iterator();
        }

        @Override // java.util.Iterator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public String next() {
            return this.f163058d.next();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f163058d.hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }
    }

    public UnmodifiableLazyStringList(LazyStringList lazyStringList) {
        this.f163054d = lazyStringList;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.LazyStringList
    /* renamed from: e */
    public List<?> mo128192e() {
        return this.f163054d.mo128192e();
    }

    @Override // java.util.AbstractList, java.util.List
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public String get(int i14) {
        return this.f163054d.get(i14);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator<String> iterator() {
        return new C41263b();
    }

    @Override // java.util.AbstractList, java.util.List
    public ListIterator<String> listIterator(int i14) {
        return new C41262a(i14);
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.LazyStringList
    /* renamed from: o0 */
    public ByteString mo128196o0(int i14) {
        return this.f163054d.mo128196o0(i14);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f163054d.size();
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.LazyStringList
    /* renamed from: t0 */
    public void mo128197t0(ByteString byteString) {
        throw new UnsupportedOperationException();
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.LazyStringList
    /* renamed from: d */
    public LazyStringList mo128191d() {
        return this;
    }
}
