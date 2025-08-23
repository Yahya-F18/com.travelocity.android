package androidx.collection;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ModuleResponse;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.markers.KMutableCollection;
import kotlin.jvm.internal.markers.KMutableSet;
import org.jetbrains.annotations.NotNull;
import p626u.C74594a;

/* compiled from: ArraySet.jvm.kt */
@Metadata(m122959d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001f\n\u0002\u0010#\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000b\n\u0002\u0010\u0011\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010)\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\b\u0006\n\u0002\u0010\u0015\n\u0002\b\u0015\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003:\u0001HB\u0013\b\u0007\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\f\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\u0007J\u0018\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00042\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0016\u001a\u00028\u00002\u0006\u0010\u0015\u001a\u00020\u0004¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u001a\u0010\u0010J\u0017\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u001b\u0010\u0010J\u0015\u0010\u001c\u001a\u00028\u00002\u0006\u0010\u0015\u001a\u00020\u0004¢\u0006\u0004\b\u001c\u0010\u0017J\u0015\u0010\u001e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u001d¢\u0006\u0004\b\u001e\u0010\u001fJ'\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00010\u001d\"\u0004\b\u0001\u0010 2\f\u0010!\u001a\b\u0012\u0004\u0012\u00028\u00010\u001d¢\u0006\u0004\b\u001e\u0010\"J\u001a\u0010$\u001a\u00020\u000e2\b\u0010#\u001a\u0004\u0018\u00010\u0011H\u0096\u0002¢\u0006\u0004\b$\u0010\u0010J\u000f\u0010%\u001a\u00020\u0004H\u0016¢\u0006\u0004\b%\u0010&J\u000f\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b(\u0010)J\u0016\u0010+\u001a\b\u0012\u0004\u0012\u00028\u00000*H\u0096\u0002¢\u0006\u0004\b+\u0010,J\u001d\u0010/\u001a\u00020\u000e2\f\u0010.\u001a\b\u0012\u0004\u0012\u00028\u00000-H\u0016¢\u0006\u0004\b/\u00100J\u001d\u00101\u001a\u00020\u000e2\f\u0010.\u001a\b\u0012\u0004\u0012\u00028\u00000-H\u0016¢\u0006\u0004\b1\u00100J\u001d\u00102\u001a\u00020\u000e2\f\u0010.\u001a\b\u0012\u0004\u0012\u00028\u00000-H\u0016¢\u0006\u0004\b2\u00100J\u001d\u00103\u001a\u00020\u000e2\f\u0010.\u001a\b\u0012\u0004\u0012\u00028\u00000-H\u0016¢\u0006\u0004\b3\u00100R\"\u0010;\u001a\u0002048\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R*\u0010!\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u001d8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b>\u0010\u001f\"\u0004\b?\u0010@R\"\u0010E\u001a\u00020\u00048\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bA\u0010B\u001a\u0004\bC\u0010&\"\u0004\bD\u0010\u0007R\u0014\u0010G\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bF\u0010&¨\u0006I"}, m122960d2 = {"Landroidx/collection/b;", "E", "", "", "", "capacity", "<init>", "(I)V", "", "clear", "()V", "minimumCapacity", "b", ModuleResponse.JSON_PROPERTY_ELEMENT, "", "contains", "(Ljava/lang/Object;)Z", "", Element.JSON_PROPERTY_KEY, "indexOf", "(Ljava/lang/Object;)I", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "u", "(I)Ljava/lang/Object;", "isEmpty", "()Z", "add", "remove", "p", "", "toArray", "()[Ljava/lang/Object;", "T", "array", "([Ljava/lang/Object;)[Ljava/lang/Object;", "other", "equals", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "", "iterator", "()Ljava/util/Iterator;", "", "elements", "containsAll", "(Ljava/util/Collection;)Z", "addAll", "removeAll", "retainAll", "", "d", "[I", "k", "()[I", "s", "([I)V", "hashes", "e", "[Ljava/lang/Object;", "j", "q", "([Ljava/lang/Object;)V", PhoneLaunchActivity.TAG, "I", "o", "t", "_size", "n", "size", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "collection"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.collection.b */
/* loaded from: classes.dex */
public final class C1740b<E> implements Collection<E>, Set<E>, KMutableCollection, KMutableSet {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public int[] hashes;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public Object[] array;

    /* renamed from: f, reason: from kotlin metadata */
    public int _size;

    /* compiled from: ArraySet.jvm.kt */
    @Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00028\u00002\u0006\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Landroidx/collection/b$a;", "Landroidx/collection/j;", "<init>", "(Landroidx/collection/b;)V", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(I)Ljava/lang/Object;", "", "d", "(I)V", "collection"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.collection.b$a */
    public final class a extends AbstractC1759j<E> {
        public a() {
            super(C1740b.this.m5980o());
        }

        @Override // androidx.collection.AbstractC1759j
        /* renamed from: a */
        public E mo5973a(int index) {
            return C1740b.this.m5985u(index);
        }

        @Override // androidx.collection.AbstractC1759j
        /* renamed from: d */
        public void mo5974d(int index) {
            C1740b.this.m5981p(index);
        }
    }

    @JvmOverloads
    public C1740b() {
        this(0, 1, null);
    }

    @Override // java.util.Collection, java.util.Set
    public boolean add(E element) {
        int i14;
        int iM6021c;
        int iM5980o = m5980o();
        if (element == null) {
            iM6021c = C1746d.m6022d(this);
            i14 = 0;
        } else {
            int iHashCode = element.hashCode();
            i14 = iHashCode;
            iM6021c = C1746d.m6021c(this, element, iHashCode);
        }
        if (iM6021c >= 0) {
            return false;
        }
        int i15 = ~iM6021c;
        if (iM5980o >= getHashes().length) {
            int i16 = 8;
            if (iM5980o >= 8) {
                i16 = (iM5980o >> 1) + iM5980o;
            } else if (iM5980o < 4) {
                i16 = 4;
            }
            int[] hashes = getHashes();
            Object[] array = getArray();
            C1746d.m6019a(this, i16);
            if (iM5980o != m5980o()) {
                throw new ConcurrentModificationException();
            }
            if (!(getHashes().length == 0)) {
                ArraysKt___ArraysJvmKt.m123157o(hashes, getHashes(), 0, 0, hashes.length, 6, null);
                ArraysKt___ArraysJvmKt.m123158p(array, getArray(), 0, 0, array.length, 6, null);
            }
        }
        if (i15 < iM5980o) {
            int i17 = i15 + 1;
            ArraysKt___ArraysJvmKt.m123152j(getHashes(), getHashes(), i17, i15, iM5980o);
            ArraysKt___ArraysJvmKt.m123154l(getArray(), getArray(), i17, i15, iM5980o);
        }
        if (iM5980o != m5980o() || i15 >= getHashes().length) {
            throw new ConcurrentModificationException();
        }
        getHashes()[i15] = i14;
        getArray()[i15] = element;
        m5984t(m5980o() + 1);
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean addAll(@NotNull Collection<? extends E> elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        m5976b(m5980o() + elements.size());
        Iterator<? extends E> it = elements.iterator();
        boolean zAdd = false;
        while (it.hasNext()) {
            zAdd |= add(it.next());
        }
        return zAdd;
    }

    /* renamed from: b */
    public final void m5976b(int minimumCapacity) {
        int iM5980o = m5980o();
        if (getHashes().length < minimumCapacity) {
            int[] hashes = getHashes();
            Object[] array = getArray();
            C1746d.m6019a(this, minimumCapacity);
            if (m5980o() > 0) {
                ArraysKt___ArraysJvmKt.m123157o(hashes, getHashes(), 0, 0, m5980o(), 6, null);
                ArraysKt___ArraysJvmKt.m123158p(array, getArray(), 0, 0, m5980o(), 6, null);
            }
        }
        if (m5980o() != iM5980o) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.Collection, java.util.Set
    public void clear() {
        if (m5980o() != 0) {
            m5983s(C74594a.f301646a);
            m5982q(C74594a.f301648c);
            m5984t(0);
        }
        if (m5980o() != 0) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.Collection, java.util.Set
    public boolean contains(Object element) {
        return indexOf(element) >= 0;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean containsAll(@NotNull Collection<? extends Object> elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        Iterator<? extends Object> it = elements.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Set) || size() != ((Set) other).size()) {
            return false;
        }
        try {
            int iM5980o = m5980o();
            for (int i14 = 0; i14 < iM5980o; i14++) {
                if (!((Set) other).contains(m5985u(i14))) {
                    return false;
                }
            }
            return true;
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        int[] hashes = getHashes();
        int iM5980o = m5980o();
        int i14 = 0;
        for (int i15 = 0; i15 < iM5980o; i15++) {
            i14 += hashes[i15];
        }
        return i14;
    }

    public final int indexOf(Object key) {
        return key == null ? C1746d.m6022d(this) : C1746d.m6021c(this, key, key.hashCode());
    }

    @Override // java.util.Collection, java.util.Set
    public boolean isEmpty() {
        return m5980o() <= 0;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    @NotNull
    public Iterator<E> iterator() {
        return new a();
    }

    @NotNull
    /* renamed from: j, reason: from getter */
    public final Object[] getArray() {
        return this.array;
    }

    @NotNull
    /* renamed from: k, reason: from getter */
    public final int[] getHashes() {
        return this.hashes;
    }

    /* renamed from: n, reason: from getter */
    public int get_size() {
        return this._size;
    }

    /* renamed from: o */
    public final int m5980o() {
        return this._size;
    }

    /* renamed from: p */
    public final E m5981p(int index) {
        int i14;
        Object[] objArr;
        int iM5980o = m5980o();
        E e14 = (E) getArray()[index];
        if (iM5980o <= 1) {
            clear();
            return e14;
        }
        int i15 = iM5980o - 1;
        if (getHashes().length <= 8 || m5980o() >= getHashes().length / 3) {
            if (index < i15) {
                int i16 = index + 1;
                ArraysKt___ArraysJvmKt.m123152j(getHashes(), getHashes(), index, i16, iM5980o);
                ArraysKt___ArraysJvmKt.m123154l(getArray(), getArray(), index, i16, iM5980o);
            }
            getArray()[i15] = null;
        } else {
            int iM5980o2 = m5980o() > 8 ? m5980o() + (m5980o() >> 1) : 8;
            int[] hashes = getHashes();
            Object[] array = getArray();
            C1746d.m6019a(this, iM5980o2);
            if (index > 0) {
                ArraysKt___ArraysJvmKt.m123157o(hashes, getHashes(), 0, 0, index, 6, null);
                objArr = array;
                ArraysKt___ArraysJvmKt.m123158p(objArr, getArray(), 0, 0, index, 6, null);
                i14 = index;
            } else {
                i14 = index;
                objArr = array;
            }
            if (i14 < i15) {
                int i17 = i14 + 1;
                ArraysKt___ArraysJvmKt.m123152j(hashes, getHashes(), i14, i17, iM5980o);
                ArraysKt___ArraysJvmKt.m123154l(objArr, getArray(), i14, i17, iM5980o);
            }
        }
        if (iM5980o != m5980o()) {
            throw new ConcurrentModificationException();
        }
        m5984t(i15);
        return e14;
    }

    /* renamed from: q */
    public final void m5982q(@NotNull Object[] objArr) {
        Intrinsics.checkNotNullParameter(objArr, "<set-?>");
        this.array = objArr;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean remove(Object element) {
        int iIndexOf = indexOf(element);
        if (iIndexOf < 0) {
            return false;
        }
        m5981p(iIndexOf);
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean removeAll(@NotNull Collection<? extends Object> elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        Iterator<? extends Object> it = elements.iterator();
        boolean zRemove = false;
        while (it.hasNext()) {
            zRemove |= remove(it.next());
        }
        return zRemove;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean retainAll(@NotNull Collection<? extends Object> elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        boolean z14 = false;
        for (int iM5980o = m5980o() - 1; -1 < iM5980o; iM5980o--) {
            if (!CollectionsKt.m123339k0(elements, getArray()[iM5980o])) {
                m5981p(iM5980o);
                z14 = true;
            }
        }
        return z14;
    }

    /* renamed from: s */
    public final void m5983s(@NotNull int[] iArr) {
        Intrinsics.checkNotNullParameter(iArr, "<set-?>");
        this.hashes = iArr;
    }

    @Override // java.util.Collection, java.util.Set
    public final /* bridge */ int size() {
        return get_size();
    }

    /* renamed from: t */
    public final void m5984t(int i14) {
        this._size = i14;
    }

    @Override // java.util.Collection, java.util.Set
    @NotNull
    public final Object[] toArray() {
        return ArraysKt___ArraysJvmKt.m123160r(this.array, 0, this._size);
    }

    @NotNull
    public String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb4 = new StringBuilder(m5980o() * 14);
        sb4.append('{');
        int iM5980o = m5980o();
        for (int i14 = 0; i14 < iM5980o; i14++) {
            if (i14 > 0) {
                sb4.append(", ");
            }
            E eM5985u = m5985u(i14);
            if (eM5985u != this) {
                sb4.append(eM5985u);
            } else {
                sb4.append("(this Set)");
            }
        }
        sb4.append('}');
        String string = sb4.toString();
        Intrinsics.checkNotNullExpressionValue(string, "StringBuilder(capacity).…builderAction).toString()");
        return string;
    }

    /* renamed from: u */
    public final E m5985u(int index) {
        return (E) getArray()[index];
    }

    @JvmOverloads
    public C1740b(int i14) {
        this.hashes = C74594a.f301646a;
        this.array = C74594a.f301648c;
        if (i14 > 0) {
            C1746d.m6019a(this, i14);
        }
    }

    @Override // java.util.Collection, java.util.Set
    @NotNull
    public final <T> T[] toArray(@NotNull T[] array) {
        Intrinsics.checkNotNullParameter(array, "array");
        T[] result = (T[]) C1743c.m6004a(array, this._size);
        ArraysKt___ArraysJvmKt.m123154l(this.array, result, 0, 0, this._size);
        Intrinsics.checkNotNullExpressionValue(result, "result");
        return result;
    }

    public /* synthetic */ C1740b(int i14, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this((i15 & 1) != 0 ? 0 : i14);
    }
}
