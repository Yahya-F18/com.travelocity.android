package kotlin.collections;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ModuleResponse;
import io.ably.lib.transport.Defaults;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import org.jetbrains.annotations.NotNull;

/* compiled from: ArrayDeque.kt */
@SinceKotlin
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u001e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b#\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0010\b\u0007\u0018\u0000 V*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002:\u0001WB\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\t\b\u0016¢\u0006\u0004\b\u0005\u0010\u0007J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\n\u0010\u0006J\u0017\u0010\f\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\f\u0010\u0006J\u0017\u0010\u000e\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0010\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0011\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0012\u0010\u000fJ%\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u00032\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u001a\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u0001\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0001\u0010\u001bJ\u001f\u0010\u001e\u001a\u00020\t2\u0006\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u001d\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u001e\u0010\u001bJ\u000f\u0010\u001f\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001f\u0010\u0007J\u000f\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b!\u0010\"J\r\u0010#\u001a\u00028\u0000¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b%\u0010$J\r\u0010&\u001a\u00028\u0000¢\u0006\u0004\b&\u0010$J\u000f\u0010'\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b'\u0010$J\u0015\u0010)\u001a\u00020\t2\u0006\u0010(\u001a\u00028\u0000¢\u0006\u0004\b)\u0010*J\u0015\u0010+\u001a\u00020\t2\u0006\u0010(\u001a\u00028\u0000¢\u0006\u0004\b+\u0010*J\r\u0010,\u001a\u00028\u0000¢\u0006\u0004\b,\u0010$J\u000f\u0010-\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b-\u0010$J\r\u0010.\u001a\u00028\u0000¢\u0006\u0004\b.\u0010$J\u000f\u0010/\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b/\u0010$J\u0017\u00100\u001a\u00020 2\u0006\u0010(\u001a\u00028\u0000H\u0016¢\u0006\u0004\b0\u00101J\u001f\u00100\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u00032\u0006\u0010(\u001a\u00028\u0000H\u0016¢\u0006\u0004\b0\u00102J\u001d\u00103\u001a\u00020 2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u0014H\u0016¢\u0006\u0004\b3\u00104J%\u00103\u001a\u00020 2\u0006\u0010\r\u001a\u00020\u00032\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u0014H\u0016¢\u0006\u0004\b3\u00105J\u0018\u00106\u001a\u00028\u00002\u0006\u0010\r\u001a\u00020\u0003H\u0096\u0002¢\u0006\u0004\b6\u00107J \u00108\u001a\u00028\u00002\u0006\u0010\r\u001a\u00020\u00032\u0006\u0010(\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b8\u00109J\u0018\u0010:\u001a\u00020 2\u0006\u0010(\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b:\u00101J\u0017\u0010;\u001a\u00020\u00032\u0006\u0010(\u001a\u00028\u0000H\u0016¢\u0006\u0004\b;\u0010<J\u0017\u0010=\u001a\u00020\u00032\u0006\u0010(\u001a\u00028\u0000H\u0016¢\u0006\u0004\b=\u0010<J\u0017\u0010>\u001a\u00020 2\u0006\u0010(\u001a\u00028\u0000H\u0016¢\u0006\u0004\b>\u00101J\u0017\u0010?\u001a\u00028\u00002\u0006\u0010\r\u001a\u00020\u0003H\u0016¢\u0006\u0004\b?\u00107J\u001d\u0010@\u001a\u00020 2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u0014H\u0016¢\u0006\u0004\b@\u00104J\u001d\u0010A\u001a\u00020 2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u0014H\u0016¢\u0006\u0004\bA\u00104J\u000f\u0010B\u001a\u00020\tH\u0016¢\u0006\u0004\bB\u0010\u0007J)\u0010F\u001a\b\u0012\u0004\u0012\u00028\u00010D\"\u0004\b\u0001\u0010C2\f\u0010E\u001a\b\u0012\u0004\u0012\u00028\u00010DH\u0016¢\u0006\u0004\bF\u0010GJ\u0017\u0010F\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010H0DH\u0016¢\u0006\u0004\bF\u0010IJ\u001f\u0010J\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u0003H\u0014¢\u0006\u0004\bJ\u0010\u001bR\u0016\u0010M\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010LR\u001e\u0010P\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010H0D8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010OR$\u0010U\u001a\u00020\u00032\u0006\u0010Q\u001a\u00020\u00038\u0016@RX\u0096\u000e¢\u0006\f\n\u0004\bR\u0010L\u001a\u0004\bS\u0010T¨\u0006X"}, m122960d2 = {"Lkotlin/collections/ArrayDeque;", "E", "Lkotlin/collections/AbstractMutableList;", "", "initialCapacity", "<init>", "(I)V", "()V", "minCapacity", "", "q", "newCapacity", "o", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "y", "(I)I", Defaults.ABLY_VERSION_PARAM, "t", "p", "internalIndex", "", "elements", "n", "(ILjava/util/Collection;)V", "fromIndex", "toIndex", "D", "(II)V", "internalFromIndex", "internalToIndex", "w", "A", "", "isEmpty", "()Z", "first", "()Ljava/lang/Object;", "s", "last", "u", ModuleResponse.JSON_PROPERTY_ELEMENT, "addFirst", "(Ljava/lang/Object;)V", "addLast", "removeFirst", "B", "removeLast", "C", "add", "(Ljava/lang/Object;)Z", "(ILjava/lang/Object;)V", "addAll", "(Ljava/util/Collection;)Z", "(ILjava/util/Collection;)Z", "get", "(I)Ljava/lang/Object;", "set", "(ILjava/lang/Object;)Ljava/lang/Object;", "contains", "indexOf", "(Ljava/lang/Object;)I", "lastIndexOf", "remove", "j", "removeAll", "retainAll", "clear", "T", "", "array", "toArray", "([Ljava/lang/Object;)[Ljava/lang/Object;", "", "()[Ljava/lang/Object;", "removeRange", "d", "I", "head", "e", "[Ljava/lang/Object;", "elementData", "<set-?>", PhoneLaunchActivity.TAG, "b", "()I", "size", "g", "Companion", "kotlin-stdlib"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class ArrayDeque<E> extends AbstractMutableList<E> {

    /* renamed from: h */
    @NotNull
    public static final Object[] f159977h = new Object[0];

    /* renamed from: d, reason: from kotlin metadata */
    public int head;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public Object[] elementData;

    /* renamed from: f, reason: from kotlin metadata */
    public int size;

    public ArrayDeque(int i14) {
        Object[] objArr;
        if (i14 == 0) {
            objArr = f159977h;
        } else {
            if (i14 <= 0) {
                throw new IllegalArgumentException("Illegal Capacity: " + i14);
            }
            objArr = new Object[i14];
        }
        this.elementData = objArr;
    }

    /* renamed from: q */
    private final void m123122q(int minCapacity) {
        if (minCapacity < 0) {
            throw new IllegalStateException("Deque is too big.");
        }
        Object[] objArr = this.elementData;
        if (minCapacity <= objArr.length) {
            return;
        }
        if (objArr == f159977h) {
            this.elementData = new Object[C41123b.m123969g(minCapacity, 10)];
        } else {
            m123129o(AbstractList.INSTANCE.m123101e(objArr.length, minCapacity));
        }
    }

    /* renamed from: A */
    public final void m123123A() {
        ((java.util.AbstractList) this).modCount++;
    }

    /* renamed from: B */
    public final E m123124B() {
        if (isEmpty()) {
            return null;
        }
        return removeFirst();
    }

    /* renamed from: C */
    public final E m123125C() {
        if (isEmpty()) {
            return null;
        }
        return removeLast();
    }

    /* renamed from: D */
    public final void m123126D(int fromIndex, int toIndex) {
        int iM123136y = m123136y(this.head + (fromIndex - 1));
        int iM123136y2 = m123136y(this.head + (toIndex - 1));
        while (fromIndex > 0) {
            int i14 = iM123136y + 1;
            int iMin = Math.min(fromIndex, Math.min(i14, iM123136y2 + 1));
            Object[] objArr = this.elementData;
            int i15 = iM123136y2 - iMin;
            int i16 = iM123136y - iMin;
            ArraysKt___ArraysJvmKt.m123154l(objArr, objArr, i15 + 1, i16 + 1, i14);
            iM123136y = m123134v(i16);
            iM123136y2 = m123134v(i15);
            fromIndex -= iMin;
        }
    }

    /* renamed from: E */
    public final void m123127E(int fromIndex, int toIndex) {
        int iM123136y = m123136y(this.head + toIndex);
        int iM123136y2 = m123136y(this.head + fromIndex);
        int size = size();
        while (true) {
            size -= toIndex;
            if (size <= 0) {
                return;
            }
            Object[] objArr = this.elementData;
            toIndex = Math.min(size, Math.min(objArr.length - iM123136y, objArr.length - iM123136y2));
            Object[] objArr2 = this.elementData;
            int i14 = iM123136y + toIndex;
            ArraysKt___ArraysJvmKt.m123154l(objArr2, objArr2, iM123136y2, iM123136y, i14);
            iM123136y = m123136y(i14);
            iM123136y2 = m123136y(iM123136y2 + toIndex);
        }
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(E element) {
        addLast(element);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(@NotNull Collection<? extends E> elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        if (elements.isEmpty()) {
            return false;
        }
        m123123A();
        m123122q(size() + elements.size());
        m123128n(m123136y(this.head + size()), elements);
        return true;
    }

    public final void addFirst(E element) {
        m123123A();
        m123122q(size() + 1);
        int iM123130p = m123130p(this.head);
        this.head = iM123130p;
        this.elementData[iM123130p] = element;
        this.size = size() + 1;
    }

    public final void addLast(E element) {
        m123123A();
        m123122q(size() + 1);
        this.elementData[m123136y(this.head + size())] = element;
        this.size = size() + 1;
    }

    @Override // kotlin.collections.AbstractMutableList
    /* renamed from: b, reason: from getter */
    public int getLength() {
        return this.size;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        if (!isEmpty()) {
            m123123A();
            m123135w(this.head, m123136y(this.head + size()));
        }
        this.head = 0;
        this.size = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object element) {
        return indexOf(element) != -1;
    }

    public final E first() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        return (E) this.elementData[this.head];
    }

    @Override // java.util.AbstractList, java.util.List
    public E get(int index) {
        AbstractList.INSTANCE.m123098b(index, size());
        return (E) this.elementData[m123136y(this.head + index)];
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object element) {
        int i14;
        int iM123136y = m123136y(this.head + size());
        int length = this.head;
        if (length < iM123136y) {
            while (length < iM123136y) {
                if (Intrinsics.m123810e(element, this.elementData[length])) {
                    i14 = this.head;
                } else {
                    length++;
                }
            }
            return -1;
        }
        if (length < iM123136y) {
            return -1;
        }
        int length2 = this.elementData.length;
        while (true) {
            if (length >= length2) {
                for (int i15 = 0; i15 < iM123136y; i15++) {
                    if (Intrinsics.m123810e(element, this.elementData[i15])) {
                        length = i15 + this.elementData.length;
                        i14 = this.head;
                    }
                }
                return -1;
            }
            if (Intrinsics.m123810e(element, this.elementData[length])) {
                i14 = this.head;
                break;
            }
            length++;
        }
        return length - i14;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        return size() == 0;
    }

    @Override // kotlin.collections.AbstractMutableList
    /* renamed from: j */
    public E mo123118j(int index) {
        AbstractList.INSTANCE.m123098b(index, size());
        if (index == C41063f.m123529p(this)) {
            return removeLast();
        }
        if (index == 0) {
            return removeFirst();
        }
        m123123A();
        int iM123136y = m123136y(this.head + index);
        E e14 = (E) this.elementData[iM123136y];
        if (index < (size() >> 1)) {
            int i14 = this.head;
            if (iM123136y >= i14) {
                Object[] objArr = this.elementData;
                ArraysKt___ArraysJvmKt.m123154l(objArr, objArr, i14 + 1, i14, iM123136y);
            } else {
                Object[] objArr2 = this.elementData;
                ArraysKt___ArraysJvmKt.m123154l(objArr2, objArr2, 1, 0, iM123136y);
                Object[] objArr3 = this.elementData;
                objArr3[0] = objArr3[objArr3.length - 1];
                int i15 = this.head;
                ArraysKt___ArraysJvmKt.m123154l(objArr3, objArr3, i15 + 1, i15, objArr3.length - 1);
            }
            Object[] objArr4 = this.elementData;
            int i16 = this.head;
            objArr4[i16] = null;
            this.head = m123132t(i16);
        } else {
            int iM123136y2 = m123136y(this.head + C41063f.m123529p(this));
            if (iM123136y <= iM123136y2) {
                Object[] objArr5 = this.elementData;
                ArraysKt___ArraysJvmKt.m123154l(objArr5, objArr5, iM123136y, iM123136y + 1, iM123136y2 + 1);
            } else {
                Object[] objArr6 = this.elementData;
                ArraysKt___ArraysJvmKt.m123154l(objArr6, objArr6, iM123136y, iM123136y + 1, objArr6.length);
                Object[] objArr7 = this.elementData;
                objArr7[objArr7.length - 1] = objArr7[0];
                ArraysKt___ArraysJvmKt.m123154l(objArr7, objArr7, 0, 1, iM123136y2 + 1);
            }
            this.elementData[iM123136y2] = null;
        }
        this.size = size() - 1;
        return e14;
    }

    public final E last() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        return (E) this.elementData[m123136y(this.head + C41063f.m123529p(this))];
    }

    @Override // java.util.AbstractList, java.util.List
    public int lastIndexOf(Object element) {
        int iM123251d0;
        int i14;
        int iM123136y = m123136y(this.head + size());
        int i15 = this.head;
        if (i15 < iM123136y) {
            iM123251d0 = iM123136y - 1;
            if (i15 <= iM123251d0) {
                while (!Intrinsics.m123810e(element, this.elementData[iM123251d0])) {
                    if (iM123251d0 != i15) {
                        iM123251d0--;
                    }
                }
                i14 = this.head;
                return iM123251d0 - i14;
            }
            return -1;
        }
        if (i15 > iM123136y) {
            int i16 = iM123136y - 1;
            while (true) {
                if (-1 >= i16) {
                    iM123251d0 = ArraysKt___ArraysKt.m123251d0(this.elementData);
                    int i17 = this.head;
                    if (i17 <= iM123251d0) {
                        while (!Intrinsics.m123810e(element, this.elementData[iM123251d0])) {
                            if (iM123251d0 != i17) {
                                iM123251d0--;
                            }
                        }
                        i14 = this.head;
                    }
                } else {
                    if (Intrinsics.m123810e(element, this.elementData[i16])) {
                        iM123251d0 = i16 + this.elementData.length;
                        i14 = this.head;
                        break;
                    }
                    i16--;
                }
            }
        }
        return -1;
    }

    /* renamed from: n */
    public final void m123128n(int internalIndex, Collection<? extends E> elements) {
        Iterator<? extends E> it = elements.iterator();
        int length = this.elementData.length;
        while (internalIndex < length && it.hasNext()) {
            this.elementData[internalIndex] = it.next();
            internalIndex++;
        }
        int i14 = this.head;
        for (int i15 = 0; i15 < i14 && it.hasNext(); i15++) {
            this.elementData[i15] = it.next();
        }
        this.size = size() + elements.size();
    }

    /* renamed from: o */
    public final void m123129o(int newCapacity) {
        Object[] objArr = new Object[newCapacity];
        Object[] objArr2 = this.elementData;
        ArraysKt___ArraysJvmKt.m123154l(objArr2, objArr, 0, this.head, objArr2.length);
        Object[] objArr3 = this.elementData;
        int length = objArr3.length;
        int i14 = this.head;
        ArraysKt___ArraysJvmKt.m123154l(objArr3, objArr, length - i14, 0, i14);
        this.head = 0;
        this.elementData = objArr;
    }

    /* renamed from: p */
    public final int m123130p(int index) {
        return index == 0 ? ArraysKt___ArraysKt.m123251d0(this.elementData) : index - 1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(Object element) {
        int iIndexOf = indexOf(element);
        if (iIndexOf == -1) {
            return false;
        }
        remove(iIndexOf);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean removeAll(@NotNull Collection<? extends Object> elements) {
        int iM123136y;
        Intrinsics.checkNotNullParameter(elements, "elements");
        boolean z14 = false;
        z14 = false;
        z14 = false;
        if (!isEmpty() && this.elementData.length != 0) {
            int iM123136y2 = m123136y(this.head + size());
            int i14 = this.head;
            if (i14 < iM123136y2) {
                iM123136y = i14;
                while (i14 < iM123136y2) {
                    Object obj = this.elementData[i14];
                    if (elements.contains(obj)) {
                        z14 = true;
                    } else {
                        this.elementData[iM123136y] = obj;
                        iM123136y++;
                    }
                    i14++;
                }
                ArraysKt___ArraysJvmKt.m123164v(this.elementData, null, iM123136y, iM123136y2);
            } else {
                int length = this.elementData.length;
                boolean z15 = false;
                int i15 = i14;
                while (i14 < length) {
                    Object[] objArr = this.elementData;
                    Object obj2 = objArr[i14];
                    objArr[i14] = null;
                    if (elements.contains(obj2)) {
                        z15 = true;
                    } else {
                        this.elementData[i15] = obj2;
                        i15++;
                    }
                    i14++;
                }
                iM123136y = m123136y(i15);
                for (int i16 = 0; i16 < iM123136y2; i16++) {
                    Object[] objArr2 = this.elementData;
                    Object obj3 = objArr2[i16];
                    objArr2[i16] = null;
                    if (elements.contains(obj3)) {
                        z15 = true;
                    } else {
                        this.elementData[iM123136y] = obj3;
                        iM123136y = m123132t(iM123136y);
                    }
                }
                z14 = z15;
            }
            if (z14) {
                m123123A();
                this.size = m123134v(iM123136y - this.head);
            }
        }
        return z14;
    }

    public final E removeFirst() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        m123123A();
        Object[] objArr = this.elementData;
        int i14 = this.head;
        E e14 = (E) objArr[i14];
        objArr[i14] = null;
        this.head = m123132t(i14);
        this.size = size() - 1;
        return e14;
    }

    public final E removeLast() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        m123123A();
        int iM123136y = m123136y(this.head + C41063f.m123529p(this));
        Object[] objArr = this.elementData;
        E e14 = (E) objArr[iM123136y];
        objArr[iM123136y] = null;
        this.size = size() - 1;
        return e14;
    }

    @Override // java.util.AbstractList
    public void removeRange(int fromIndex, int toIndex) {
        AbstractList.INSTANCE.m123100d(fromIndex, toIndex, size());
        int i14 = toIndex - fromIndex;
        if (i14 == 0) {
            return;
        }
        if (i14 == size()) {
            clear();
            return;
        }
        if (i14 == 1) {
            remove(fromIndex);
            return;
        }
        m123123A();
        if (fromIndex < size() - toIndex) {
            m123126D(fromIndex, toIndex);
            int iM123136y = m123136y(this.head + i14);
            m123135w(this.head, iM123136y);
            this.head = iM123136y;
        } else {
            m123127E(fromIndex, toIndex);
            int iM123136y2 = m123136y(this.head + size());
            m123135w(m123134v(iM123136y2 - i14), iM123136y2);
        }
        this.size = size() - i14;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean retainAll(@NotNull Collection<? extends Object> elements) {
        int iM123136y;
        Intrinsics.checkNotNullParameter(elements, "elements");
        boolean z14 = false;
        z14 = false;
        z14 = false;
        if (!isEmpty() && this.elementData.length != 0) {
            int iM123136y2 = m123136y(this.head + size());
            int i14 = this.head;
            if (i14 < iM123136y2) {
                iM123136y = i14;
                while (i14 < iM123136y2) {
                    Object obj = this.elementData[i14];
                    if (elements.contains(obj)) {
                        this.elementData[iM123136y] = obj;
                        iM123136y++;
                    } else {
                        z14 = true;
                    }
                    i14++;
                }
                ArraysKt___ArraysJvmKt.m123164v(this.elementData, null, iM123136y, iM123136y2);
            } else {
                int length = this.elementData.length;
                boolean z15 = false;
                int i15 = i14;
                while (i14 < length) {
                    Object[] objArr = this.elementData;
                    Object obj2 = objArr[i14];
                    objArr[i14] = null;
                    if (elements.contains(obj2)) {
                        this.elementData[i15] = obj2;
                        i15++;
                    } else {
                        z15 = true;
                    }
                    i14++;
                }
                iM123136y = m123136y(i15);
                for (int i16 = 0; i16 < iM123136y2; i16++) {
                    Object[] objArr2 = this.elementData;
                    Object obj3 = objArr2[i16];
                    objArr2[i16] = null;
                    if (elements.contains(obj3)) {
                        this.elementData[iM123136y] = obj3;
                        iM123136y = m123132t(iM123136y);
                    } else {
                        z15 = true;
                    }
                }
                z14 = z15;
            }
            if (z14) {
                m123123A();
                this.size = m123134v(iM123136y - this.head);
            }
        }
        return z14;
    }

    /* renamed from: s */
    public final E m123131s() {
        if (isEmpty()) {
            return null;
        }
        return (E) this.elementData[this.head];
    }

    @Override // java.util.AbstractList, java.util.List
    public E set(int index, E element) {
        AbstractList.INSTANCE.m123098b(index, size());
        int iM123136y = m123136y(this.head + index);
        Object[] objArr = this.elementData;
        E e14 = (E) objArr[iM123136y];
        objArr[iM123136y] = element;
        return e14;
    }

    /* renamed from: t */
    public final int m123132t(int index) {
        if (index == ArraysKt___ArraysKt.m123251d0(this.elementData)) {
            return 0;
        }
        return index + 1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    @NotNull
    public <T> T[] toArray(@NotNull T[] array) {
        Intrinsics.checkNotNullParameter(array, "array");
        if (array.length < size()) {
            array = (T[]) C41055b.m123401a(array, size());
        }
        T[] tArr = array;
        int iM123136y = m123136y(this.head + size());
        int i14 = this.head;
        if (i14 < iM123136y) {
            ArraysKt___ArraysJvmKt.m123158p(this.elementData, tArr, 0, i14, iM123136y, 2, null);
        } else if (!isEmpty()) {
            Object[] objArr = this.elementData;
            ArraysKt___ArraysJvmKt.m123154l(objArr, tArr, 0, this.head, objArr.length);
            Object[] objArr2 = this.elementData;
            ArraysKt___ArraysJvmKt.m123154l(objArr2, tArr, objArr2.length - this.head, 0, iM123136y);
        }
        return (T[]) C41062e.m123520g(size(), tArr);
    }

    /* renamed from: u */
    public final E m123133u() {
        if (isEmpty()) {
            return null;
        }
        return (E) this.elementData[m123136y(this.head + C41063f.m123529p(this))];
    }

    /* renamed from: v */
    public final int m123134v(int index) {
        return index < 0 ? index + this.elementData.length : index;
    }

    /* renamed from: w */
    public final void m123135w(int internalFromIndex, int internalToIndex) {
        if (internalFromIndex < internalToIndex) {
            ArraysKt___ArraysJvmKt.m123164v(this.elementData, null, internalFromIndex, internalToIndex);
            return;
        }
        Object[] objArr = this.elementData;
        ArraysKt___ArraysJvmKt.m123164v(objArr, null, internalFromIndex, objArr.length);
        ArraysKt___ArraysJvmKt.m123164v(this.elementData, null, 0, internalToIndex);
    }

    /* renamed from: y */
    public final int m123136y(int index) {
        Object[] objArr = this.elementData;
        return index >= objArr.length ? index - objArr.length : index;
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int index, E element) {
        AbstractList.INSTANCE.m123099c(index, size());
        if (index == size()) {
            addLast(element);
            return;
        }
        if (index == 0) {
            addFirst(element);
            return;
        }
        m123123A();
        m123122q(size() + 1);
        int iM123136y = m123136y(this.head + index);
        if (index < ((size() + 1) >> 1)) {
            int iM123130p = m123130p(iM123136y);
            int iM123130p2 = m123130p(this.head);
            int i14 = this.head;
            if (iM123130p >= i14) {
                Object[] objArr = this.elementData;
                objArr[iM123130p2] = objArr[i14];
                ArraysKt___ArraysJvmKt.m123154l(objArr, objArr, i14, i14 + 1, iM123130p + 1);
            } else {
                Object[] objArr2 = this.elementData;
                ArraysKt___ArraysJvmKt.m123154l(objArr2, objArr2, i14 - 1, i14, objArr2.length);
                Object[] objArr3 = this.elementData;
                objArr3[objArr3.length - 1] = objArr3[0];
                ArraysKt___ArraysJvmKt.m123154l(objArr3, objArr3, 0, 1, iM123130p + 1);
            }
            this.elementData[iM123130p] = element;
            this.head = iM123130p2;
        } else {
            int iM123136y2 = m123136y(this.head + size());
            if (iM123136y < iM123136y2) {
                Object[] objArr4 = this.elementData;
                ArraysKt___ArraysJvmKt.m123154l(objArr4, objArr4, iM123136y + 1, iM123136y, iM123136y2);
            } else {
                Object[] objArr5 = this.elementData;
                ArraysKt___ArraysJvmKt.m123154l(objArr5, objArr5, 1, 0, iM123136y2);
                Object[] objArr6 = this.elementData;
                objArr6[0] = objArr6[objArr6.length - 1];
                ArraysKt___ArraysJvmKt.m123154l(objArr6, objArr6, iM123136y + 1, iM123136y, objArr6.length - 1);
            }
            this.elementData[iM123136y] = element;
        }
        this.size = size() + 1;
    }

    @Override // java.util.AbstractList, java.util.List
    public boolean addAll(int index, @NotNull Collection<? extends E> elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        AbstractList.INSTANCE.m123099c(index, size());
        if (elements.isEmpty()) {
            return false;
        }
        if (index == size()) {
            return addAll(elements);
        }
        m123123A();
        m123122q(size() + elements.size());
        int iM123136y = m123136y(this.head + size());
        int iM123136y2 = m123136y(this.head + index);
        int size = elements.size();
        if (index < ((size() + 1) >> 1)) {
            int i14 = this.head;
            int length = i14 - size;
            if (iM123136y2 < i14) {
                Object[] objArr = this.elementData;
                ArraysKt___ArraysJvmKt.m123154l(objArr, objArr, length, i14, objArr.length);
                if (size >= iM123136y2) {
                    Object[] objArr2 = this.elementData;
                    ArraysKt___ArraysJvmKt.m123154l(objArr2, objArr2, objArr2.length - size, 0, iM123136y2);
                } else {
                    Object[] objArr3 = this.elementData;
                    ArraysKt___ArraysJvmKt.m123154l(objArr3, objArr3, objArr3.length - size, 0, size);
                    Object[] objArr4 = this.elementData;
                    ArraysKt___ArraysJvmKt.m123154l(objArr4, objArr4, 0, size, iM123136y2);
                }
            } else if (length >= 0) {
                Object[] objArr5 = this.elementData;
                ArraysKt___ArraysJvmKt.m123154l(objArr5, objArr5, length, i14, iM123136y2);
            } else {
                Object[] objArr6 = this.elementData;
                length += objArr6.length;
                int i15 = iM123136y2 - i14;
                int length2 = objArr6.length - length;
                if (length2 >= i15) {
                    ArraysKt___ArraysJvmKt.m123154l(objArr6, objArr6, length, i14, iM123136y2);
                } else {
                    ArraysKt___ArraysJvmKt.m123154l(objArr6, objArr6, length, i14, i14 + length2);
                    Object[] objArr7 = this.elementData;
                    ArraysKt___ArraysJvmKt.m123154l(objArr7, objArr7, 0, this.head + length2, iM123136y2);
                }
            }
            this.head = length;
            m123128n(m123134v(iM123136y2 - size), elements);
        } else {
            int i16 = iM123136y2 + size;
            if (iM123136y2 < iM123136y) {
                int i17 = size + iM123136y;
                Object[] objArr8 = this.elementData;
                if (i17 <= objArr8.length) {
                    ArraysKt___ArraysJvmKt.m123154l(objArr8, objArr8, i16, iM123136y2, iM123136y);
                } else if (i16 >= objArr8.length) {
                    ArraysKt___ArraysJvmKt.m123154l(objArr8, objArr8, i16 - objArr8.length, iM123136y2, iM123136y);
                } else {
                    int length3 = iM123136y - (i17 - objArr8.length);
                    ArraysKt___ArraysJvmKt.m123154l(objArr8, objArr8, 0, length3, iM123136y);
                    Object[] objArr9 = this.elementData;
                    ArraysKt___ArraysJvmKt.m123154l(objArr9, objArr9, i16, iM123136y2, length3);
                }
            } else {
                Object[] objArr10 = this.elementData;
                ArraysKt___ArraysJvmKt.m123154l(objArr10, objArr10, size, 0, iM123136y);
                Object[] objArr11 = this.elementData;
                if (i16 >= objArr11.length) {
                    ArraysKt___ArraysJvmKt.m123154l(objArr11, objArr11, i16 - objArr11.length, iM123136y2, objArr11.length);
                } else {
                    ArraysKt___ArraysJvmKt.m123154l(objArr11, objArr11, 0, objArr11.length - size, objArr11.length);
                    Object[] objArr12 = this.elementData;
                    ArraysKt___ArraysJvmKt.m123154l(objArr12, objArr12, i16, iM123136y2, objArr12.length - size);
                }
            }
            m123128n(iM123136y2, elements);
        }
        return true;
    }

    public ArrayDeque() {
        this.elementData = f159977h;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    @NotNull
    public Object[] toArray() {
        return toArray(new Object[size()]);
    }
}
