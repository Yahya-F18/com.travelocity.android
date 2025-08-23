package kotlin.reflect.jvm.internal.impl.utils;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.lang.reflect.Array;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes11.dex */
public class SmartList<E> extends AbstractList<E> implements RandomAccess {

    /* renamed from: d */
    public int f164183d;

    /* renamed from: e */
    public Object f164184e;

    /* renamed from: kotlin.reflect.jvm.internal.impl.utils.SmartList$b */
    public static class C41344b<T> implements Iterator<T> {

        /* renamed from: d */
        public static final C41344b f164185d = new C41344b();

        /* renamed from: a */
        public static <T> C41344b<T> m130061a() {
            return f164185d;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return false;
        }

        @Override // java.util.Iterator
        public T next() {
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new IllegalStateException();
        }
    }

    /* renamed from: kotlin.reflect.jvm.internal.impl.utils.SmartList$c */
    public class C41345c extends AbstractC41346d<E> {

        /* renamed from: e */
        public final int f164186e;

        public C41345c() {
            super();
            this.f164186e = ((AbstractList) SmartList.this).modCount;
        }

        @Override // kotlin.reflect.jvm.internal.impl.utils.SmartList.AbstractC41346d
        /* renamed from: a */
        public void mo130062a() {
            if (((AbstractList) SmartList.this).modCount == this.f164186e) {
                return;
            }
            throw new ConcurrentModificationException("ModCount: " + ((AbstractList) SmartList.this).modCount + "; expected: " + this.f164186e);
        }

        @Override // kotlin.reflect.jvm.internal.impl.utils.SmartList.AbstractC41346d
        /* renamed from: c */
        public E mo130063c() {
            return (E) SmartList.this.f164184e;
        }

        @Override // java.util.Iterator
        public void remove() {
            mo130062a();
            SmartList.this.clear();
        }
    }

    /* renamed from: kotlin.reflect.jvm.internal.impl.utils.SmartList$d */
    public static abstract class AbstractC41346d<T> implements Iterator<T> {

        /* renamed from: d */
        public boolean f164188d;

        public AbstractC41346d() {
        }

        /* renamed from: a */
        public abstract void mo130062a();

        /* renamed from: c */
        public abstract T mo130063c();

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return !this.f164188d;
        }

        @Override // java.util.Iterator
        public final T next() {
            if (this.f164188d) {
                throw new NoSuchElementException();
            }
            this.f164188d = true;
            mo130062a();
            return mo130063c();
        }
    }

    /* renamed from: b */
    public static /* synthetic */ void m130056b(int i14) {
        String str = (i14 == 2 || i14 == 3 || i14 == 5 || i14 == 6 || i14 == 7) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i14 == 2 || i14 == 3 || i14 == 5 || i14 == 6 || i14 == 7) ? 2 : 3];
        switch (i14) {
            case 2:
            case 3:
            case 5:
            case 6:
            case 7:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/utils/SmartList";
                break;
            case 4:
                objArr[0] = PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX;
                break;
            default:
                objArr[0] = "elements";
                break;
        }
        if (i14 == 2 || i14 == 3) {
            objArr[1] = "iterator";
        } else if (i14 == 5 || i14 == 6 || i14 == 7) {
            objArr[1] = "toArray";
        } else {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/utils/SmartList";
        }
        switch (i14) {
            case 2:
            case 3:
            case 5:
            case 6:
            case 7:
                break;
            case 4:
                objArr[2] = "toArray";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i14 != 2 && i14 != 3 && i14 != 5 && i14 != 6 && i14 != 7) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(E e14) {
        int i14 = this.f164183d;
        if (i14 == 0) {
            this.f164184e = e14;
        } else if (i14 == 1) {
            this.f164184e = new Object[]{this.f164184e, e14};
        } else {
            Object[] objArr = (Object[]) this.f164184e;
            int length = objArr.length;
            if (i14 >= length) {
                int i15 = ((length * 3) / 2) + 1;
                int i16 = i14 + 1;
                if (i15 < i16) {
                    i15 = i16;
                }
                Object[] objArr2 = new Object[i15];
                this.f164184e = objArr2;
                System.arraycopy(objArr, 0, objArr2, 0, length);
                objArr = objArr2;
            }
            objArr[this.f164183d] = e14;
        }
        this.f164183d++;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        this.f164184e = null;
        this.f164183d = 0;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public E get(int i14) {
        int i15;
        if (i14 >= 0 && i14 < (i15 = this.f164183d)) {
            return i15 == 1 ? (E) this.f164184e : (E) ((Object[]) this.f164184e)[i14];
        }
        throw new IndexOutOfBoundsException("Index: " + i14 + ", Size: " + this.f164183d);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    @NotNull
    public Iterator<E> iterator() {
        int i14 = this.f164183d;
        if (i14 == 0) {
            C41344b c41344bM130061a = C41344b.m130061a();
            if (c41344bM130061a == null) {
                m130056b(2);
            }
            return c41344bM130061a;
        }
        if (i14 == 1) {
            return new C41345c();
        }
        Iterator<E> it = super.iterator();
        if (it == null) {
            m130056b(3);
        }
        return it;
    }

    @Override // java.util.AbstractList, java.util.List
    public E remove(int i14) {
        int i15;
        E e14;
        if (i14 < 0 || i14 >= (i15 = this.f164183d)) {
            throw new IndexOutOfBoundsException("Index: " + i14 + ", Size: " + this.f164183d);
        }
        if (i15 == 1) {
            e14 = (E) this.f164184e;
            this.f164184e = null;
        } else {
            Object[] objArr = (Object[]) this.f164184e;
            Object obj = objArr[i14];
            if (i15 == 2) {
                this.f164184e = objArr[1 - i14];
            } else {
                int i16 = (i15 - i14) - 1;
                if (i16 > 0) {
                    System.arraycopy(objArr, i14 + 1, objArr, i14, i16);
                }
                objArr[this.f164183d - 1] = null;
            }
            e14 = (E) obj;
        }
        this.f164183d--;
        ((AbstractList) this).modCount++;
        return e14;
    }

    @Override // java.util.AbstractList, java.util.List
    public E set(int i14, E e14) {
        int i15;
        if (i14 < 0 || i14 >= (i15 = this.f164183d)) {
            throw new IndexOutOfBoundsException("Index: " + i14 + ", Size: " + this.f164183d);
        }
        if (i15 == 1) {
            E e15 = (E) this.f164184e;
            this.f164184e = e14;
            return e15;
        }
        Object[] objArr = (Object[]) this.f164184e;
        E e16 = (E) objArr[i14];
        objArr[i14] = e14;
        return e16;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f164183d;
    }

    @Override // java.util.List
    public void sort(Comparator<? super E> comparator) {
        int i14 = this.f164183d;
        if (i14 >= 2) {
            Arrays.sort((Object[]) this.f164184e, 0, i14, comparator);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    @NotNull
    public <T> T[] toArray(@NotNull T[] tArr) {
        if (tArr == 0) {
            m130056b(4);
        }
        int length = tArr.length;
        int i14 = this.f164183d;
        if (i14 == 1) {
            if (length == 0) {
                T[] tArr2 = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), 1));
                tArr2[0] = this.f164184e;
                return tArr2;
            }
            tArr[0] = this.f164184e;
        } else {
            if (length < i14) {
                T[] tArr3 = (T[]) Arrays.copyOf((Object[]) this.f164184e, i14, tArr.getClass());
                if (tArr3 == null) {
                    m130056b(6);
                }
                return tArr3;
            }
            if (i14 != 0) {
                System.arraycopy(this.f164184e, 0, tArr, 0, i14);
            }
        }
        int i15 = this.f164183d;
        if (length > i15) {
            tArr[i15] = 0;
        }
        return tArr;
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i14, E e14) {
        int i15;
        if (i14 >= 0 && i14 <= (i15 = this.f164183d)) {
            if (i15 == 0) {
                this.f164184e = e14;
            } else if (i15 == 1 && i14 == 0) {
                this.f164184e = new Object[]{e14, this.f164184e};
            } else {
                Object[] objArr = new Object[i15 + 1];
                if (i15 == 1) {
                    objArr[0] = this.f164184e;
                } else {
                    Object[] objArr2 = (Object[]) this.f164184e;
                    System.arraycopy(objArr2, 0, objArr, 0, i14);
                    System.arraycopy(objArr2, i14, objArr, i14 + 1, this.f164183d - i14);
                }
                objArr[i14] = e14;
                this.f164184e = objArr;
            }
            this.f164183d++;
            ((AbstractList) this).modCount++;
            return;
        }
        throw new IndexOutOfBoundsException("Index: " + i14 + ", Size: " + this.f164183d);
    }
}
