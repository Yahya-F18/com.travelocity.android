package kotlin;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ModuleResponse;
import com.google.android.libraries.places.api.model.PlaceTypes;
import io.ably.lib.transport.Defaults;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.CollectionToArray;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.markers.KMappedMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: UShortArray.kt */
@SinceKotlin
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0017\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010(\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\n\b\u0087@\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001,B\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\u0011\b\u0001\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0003H\u0086\u0002ø\u0001\u0000¢\u0006\u0004\b\f\u0010\rJ \u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u0002H\u0086\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0016\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00020\u0012H\u0096\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0018\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u001a\u001a\u00020\u00162\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001f\u001a\u00020\u001eHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b!\u0010\"J\u001a\u0010%\u001a\u00020\u00162\b\u0010$\u001a\u0004\u0018\u00010#HÖ\u0003¢\u0006\u0004\b%\u0010&R\u001a\u0010\b\u001a\u00020\u00078\u0000X\u0081\u0004¢\u0006\f\n\u0004\b'\u0010(\u0012\u0004\b)\u0010*R\u0014\u0010\u0004\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b+\u0010\"\u0088\u0001\b\u0092\u0001\u00020\u0007\u0082\u0002\u0004\n\u0002\b!¨\u0006-"}, m122960d2 = {"Lkotlin/UShortArray;", "", "Lkotlin/UShort;", "", "size", "j", "(I)[S", "", PlaceTypes.STORAGE, "k", "([S)[S", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "s", "([SI)S", "value", "", "A", "([SIS)V", "", "y", "([S)Ljava/util/Iterator;", ModuleResponse.JSON_PROPERTY_ELEMENT, "", "o", "([SS)Z", "elements", "p", "([SLjava/util/Collection;)Z", "w", "([S)Z", "", "B", "([S)Ljava/lang/String;", Defaults.ABLY_VERSION_PARAM, "([S)I", "", "other", "q", "([SLjava/lang/Object;)Z", "d", "[S", "getStorage$annotations", "()V", "u", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "kotlin-stdlib"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
@ExperimentalUnsignedTypes
@JvmInline
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class UShortArray implements Collection<UShort>, KMappedMarker {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final short[] storage;

    /* compiled from: UShortArray.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010(\n\u0002\u0018\u0002\n\u0002\u0010\u0017\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007H\u0096\u0002¢\u0006\u0004\b\b\u0010\tJ\u0013\u0010\n\u001a\u00020\u0002H\u0096\u0002ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0016\u0010\u0011\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010\u0082\u0002\u0004\n\u0002\b!¨\u0006\u0012"}, m122960d2 = {"Lkotlin/UShortArray$a;", "", "Lkotlin/UShort;", "", "array", "<init>", "([S)V", "", "hasNext", "()Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()S", "d", "[S", "", "e", "I", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "kotlin-stdlib"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: kotlin.UShortArray$a */
    public static final class C41040a implements Iterator<UShort>, KMappedMarker {

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public final short[] array;

        /* renamed from: e, reason: from kotlin metadata */
        public int index;

        public C41040a(@NotNull short[] array) {
            Intrinsics.checkNotNullParameter(array, "array");
            this.array = array;
        }

        /* renamed from: a */
        public short m123084a() {
            int i14 = this.index;
            short[] sArr = this.array;
            if (i14 >= sArr.length) {
                throw new NoSuchElementException(String.valueOf(this.index));
            }
            this.index = i14 + 1;
            return UShort.m123063b(sArr[i14]);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.index < this.array.length;
        }

        @Override // java.util.Iterator
        public /* bridge */ /* synthetic */ UShort next() {
            return UShort.m123062a(m123084a());
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    @PublishedApi
    public /* synthetic */ UShortArray(short[] sArr) {
        this.storage = sArr;
    }

    /* renamed from: A */
    public static final void m123068A(short[] sArr, int i14, short s14) {
        sArr[i14] = s14;
    }

    /* renamed from: B */
    public static String m123069B(short[] sArr) {
        return "UShortArray(storage=" + Arrays.toString(sArr) + ')';
    }

    /* renamed from: b */
    public static final /* synthetic */ UShortArray m123070b(short[] sArr) {
        return new UShortArray(sArr);
    }

    @NotNull
    /* renamed from: j */
    public static short[] m123071j(int i14) {
        return m123072k(new short[i14]);
    }

    @PublishedApi
    @NotNull
    /* renamed from: k */
    public static short[] m123072k(@NotNull short[] storage) {
        Intrinsics.checkNotNullParameter(storage, "storage");
        return storage;
    }

    /* renamed from: o */
    public static boolean m123073o(short[] sArr, short s14) {
        return ArraysKt___ArraysKt.m123223P(sArr, s14);
    }

    /* renamed from: p */
    public static boolean m123074p(short[] sArr, @NotNull Collection<UShort> elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        Collection<UShort> collection = elements;
        if (collection.isEmpty()) {
            return true;
        }
        for (Object obj : collection) {
            if (!(obj instanceof UShort) || !ArraysKt___ArraysKt.m123223P(sArr, ((UShort) obj).getData())) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: q */
    public static boolean m123075q(short[] sArr, Object obj) {
        return (obj instanceof UShortArray) && Intrinsics.m123810e(sArr, ((UShortArray) obj).getStorage());
    }

    /* renamed from: s */
    public static final short m123076s(short[] sArr, int i14) {
        return UShort.m123063b(sArr[i14]);
    }

    /* renamed from: u */
    public static int m123077u(short[] sArr) {
        return sArr.length;
    }

    /* renamed from: v */
    public static int m123078v(short[] sArr) {
        return Arrays.hashCode(sArr);
    }

    /* renamed from: w */
    public static boolean m123079w(short[] sArr) {
        return sArr.length == 0;
    }

    @NotNull
    /* renamed from: y */
    public static Iterator<UShort> m123080y(short[] sArr) {
        return new C41040a(sArr);
    }

    /* renamed from: C, reason: from getter */
    public final /* synthetic */ short[] getStorage() {
        return this.storage;
    }

    @Override // java.util.Collection
    public /* bridge */ /* synthetic */ boolean add(UShort uShort) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean addAll(Collection<? extends UShort> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof UShort) {
            return m123082n(((UShort) obj).getData());
        }
        return false;
    }

    @Override // java.util.Collection
    public boolean containsAll(@NotNull Collection<? extends Object> elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        return m123074p(this.storage, elements);
    }

    @Override // java.util.Collection
    public boolean equals(Object obj) {
        return m123075q(this.storage, obj);
    }

    @Override // java.util.Collection
    public int hashCode() {
        return m123078v(this.storage);
    }

    @Override // java.util.Collection
    public boolean isEmpty() {
        return m123079w(this.storage);
    }

    @Override // java.util.Collection, java.lang.Iterable
    @NotNull
    public Iterator<UShort> iterator() {
        return m123080y(this.storage);
    }

    /* renamed from: n */
    public boolean m123082n(short s14) {
        return m123073o(this.storage, s14);
    }

    @Override // java.util.Collection
    public boolean remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean removeAll(Collection<? extends Object> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean retainAll(Collection<? extends Object> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    /* renamed from: t, reason: merged with bridge method [inline-methods] */
    public int size() {
        return m123077u(this.storage);
    }

    @Override // java.util.Collection
    public Object[] toArray() {
        return CollectionToArray.m123798a(this);
    }

    public String toString() {
        return m123069B(this.storage);
    }

    @Override // java.util.Collection
    public <T> T[] toArray(T[] array) {
        Intrinsics.checkNotNullParameter(array, "array");
        return (T[]) CollectionToArray.m123799b(this, array);
    }
}
