package pt3;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: VolatileSizeArrayList.java */
/* renamed from: pt3.r */
/* loaded from: classes11.dex */
public final class C60994r<T> extends AtomicInteger implements List<T>, RandomAccess {
    private static final long serialVersionUID = 3972397474470203923L;

    /* renamed from: d */
    public final ArrayList<T> f242655d = new ArrayList<>();

    @Override // java.util.List, java.util.Collection
    public boolean add(T t14) {
        boolean zAdd = this.f242655d.add(t14);
        lazySet(this.f242655d.size());
        return zAdd;
    }

    @Override // java.util.List, java.util.Collection
    public boolean addAll(Collection<? extends T> collection) {
        boolean zAddAll = this.f242655d.addAll(collection);
        lazySet(this.f242655d.size());
        return zAddAll;
    }

    @Override // java.util.List, java.util.Collection
    public void clear() {
        this.f242655d.clear();
        lazySet(0);
    }

    @Override // java.util.List, java.util.Collection
    public boolean contains(Object obj) {
        return this.f242655d.contains(obj);
    }

    @Override // java.util.List, java.util.Collection
    public boolean containsAll(Collection<?> collection) {
        return this.f242655d.containsAll(collection);
    }

    @Override // java.util.List, java.util.Collection
    public boolean equals(Object obj) {
        return obj instanceof C60994r ? this.f242655d.equals(((C60994r) obj).f242655d) : this.f242655d.equals(obj);
    }

    @Override // java.util.List
    public T get(int i14) {
        return this.f242655d.get(i14);
    }

    @Override // java.util.List, java.util.Collection
    public int hashCode() {
        return this.f242655d.hashCode();
    }

    @Override // java.util.List
    public int indexOf(Object obj) {
        return this.f242655d.indexOf(obj);
    }

    @Override // java.util.List, java.util.Collection
    public boolean isEmpty() {
        return get() == 0;
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public Iterator<T> iterator() {
        return this.f242655d.iterator();
    }

    @Override // java.util.List
    public int lastIndexOf(Object obj) {
        return this.f242655d.lastIndexOf(obj);
    }

    @Override // java.util.List
    public ListIterator<T> listIterator() {
        return this.f242655d.listIterator();
    }

    @Override // java.util.List, java.util.Collection
    public boolean remove(Object obj) {
        boolean zRemove = this.f242655d.remove(obj);
        lazySet(this.f242655d.size());
        return zRemove;
    }

    @Override // java.util.List, java.util.Collection
    public boolean removeAll(Collection<?> collection) {
        boolean zRemoveAll = this.f242655d.removeAll(collection);
        lazySet(this.f242655d.size());
        return zRemoveAll;
    }

    @Override // java.util.List, java.util.Collection
    public boolean retainAll(Collection<?> collection) {
        boolean zRetainAll = this.f242655d.retainAll(collection);
        lazySet(this.f242655d.size());
        return zRetainAll;
    }

    @Override // java.util.List
    public T set(int i14, T t14) {
        return this.f242655d.set(i14, t14);
    }

    @Override // java.util.List, java.util.Collection
    public int size() {
        return get();
    }

    @Override // java.util.List
    public List<T> subList(int i14, int i15) {
        return this.f242655d.subList(i14, i15);
    }

    @Override // java.util.List, java.util.Collection
    public Object[] toArray() {
        return this.f242655d.toArray();
    }

    @Override // java.util.concurrent.atomic.AtomicInteger
    public String toString() {
        return this.f242655d.toString();
    }

    @Override // java.util.List
    public ListIterator<T> listIterator(int i14) {
        return this.f242655d.listIterator(i14);
    }

    @Override // java.util.List, java.util.Collection
    public <E> E[] toArray(E[] eArr) {
        return (E[]) this.f242655d.toArray(eArr);
    }

    @Override // java.util.List
    public void add(int i14, T t14) {
        this.f242655d.add(i14, t14);
        lazySet(this.f242655d.size());
    }

    @Override // java.util.List
    public boolean addAll(int i14, Collection<? extends T> collection) {
        boolean zAddAll = this.f242655d.addAll(i14, collection);
        lazySet(this.f242655d.size());
        return zAddAll;
    }

    @Override // java.util.List
    public T remove(int i14) {
        T tRemove = this.f242655d.remove(i14);
        lazySet(this.f242655d.size());
        return tRemove;
    }
}
