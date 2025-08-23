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

/* compiled from: ULongArray.kt */
@SinceKotlin
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0016\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010(\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\n\b\u0087@\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001,B\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\u0011\b\u0001\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0003H\u0086\u0002ø\u0001\u0000¢\u0006\u0004\b\f\u0010\rJ \u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u0002H\u0086\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0016\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00020\u0012H\u0096\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0018\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u001a\u001a\u00020\u00162\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001f\u001a\u00020\u001eHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b!\u0010\"J\u001a\u0010%\u001a\u00020\u00162\b\u0010$\u001a\u0004\u0018\u00010#HÖ\u0003¢\u0006\u0004\b%\u0010&R\u001a\u0010\b\u001a\u00020\u00078\u0000X\u0081\u0004¢\u0006\f\n\u0004\b'\u0010(\u0012\u0004\b)\u0010*R\u0014\u0010\u0004\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b+\u0010\"\u0088\u0001\b\u0092\u0001\u00020\u0007\u0082\u0002\u0004\n\u0002\b!¨\u0006-"}, m122960d2 = {"Lkotlin/ULongArray;", "", "Lkotlin/ULong;", "", "size", "j", "(I)[J", "", PlaceTypes.STORAGE, "k", "([J)[J", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "s", "([JI)J", "value", "", "A", "([JIJ)V", "", "y", "([J)Ljava/util/Iterator;", ModuleResponse.JSON_PROPERTY_ELEMENT, "", "o", "([JJ)Z", "elements", "p", "([JLjava/util/Collection;)Z", "w", "([J)Z", "", "B", "([J)Ljava/lang/String;", Defaults.ABLY_VERSION_PARAM, "([J)I", "", "other", "q", "([JLjava/lang/Object;)Z", "d", "[J", "getStorage$annotations", "()V", "u", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "kotlin-stdlib"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
@ExperimentalUnsignedTypes
@JvmInline
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class ULongArray implements Collection<ULong>, KMappedMarker {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final long[] storage;

    /* compiled from: ULongArray.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010(\n\u0002\u0018\u0002\n\u0002\u0010\u0016\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007H\u0096\u0002¢\u0006\u0004\b\b\u0010\tJ\u0013\u0010\n\u001a\u00020\u0002H\u0096\u0002ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0016\u0010\u0011\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010\u0082\u0002\u0004\n\u0002\b!¨\u0006\u0012"}, m122960d2 = {"Lkotlin/ULongArray$a;", "", "Lkotlin/ULong;", "", "array", "<init>", "([J)V", "", "hasNext", "()Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()J", "d", "[J", "", "e", "I", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "kotlin-stdlib"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: kotlin.ULongArray$a */
    public static final class C41039a implements Iterator<ULong>, KMappedMarker {

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public final long[] array;

        /* renamed from: e, reason: from kotlin metadata */
        public int index;

        public C41039a(@NotNull long[] array) {
            Intrinsics.checkNotNullParameter(array, "array");
            this.array = array;
        }

        /* renamed from: a */
        public long m123061a() {
            int i14 = this.index;
            long[] jArr = this.array;
            if (i14 >= jArr.length) {
                throw new NoSuchElementException(String.valueOf(this.index));
            }
            this.index = i14 + 1;
            return ULong.m123039b(jArr[i14]);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.index < this.array.length;
        }

        @Override // java.util.Iterator
        public /* bridge */ /* synthetic */ ULong next() {
            return ULong.m123038a(m123061a());
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    @PublishedApi
    public /* synthetic */ ULongArray(long[] jArr) {
        this.storage = jArr;
    }

    /* renamed from: A */
    public static final void m123045A(long[] jArr, int i14, long j14) {
        jArr[i14] = j14;
    }

    /* renamed from: B */
    public static String m123046B(long[] jArr) {
        return "ULongArray(storage=" + Arrays.toString(jArr) + ')';
    }

    /* renamed from: b */
    public static final /* synthetic */ ULongArray m123047b(long[] jArr) {
        return new ULongArray(jArr);
    }

    @NotNull
    /* renamed from: j */
    public static long[] m123048j(int i14) {
        return m123049k(new long[i14]);
    }

    @PublishedApi
    @NotNull
    /* renamed from: k */
    public static long[] m123049k(@NotNull long[] storage) {
        Intrinsics.checkNotNullParameter(storage, "storage");
        return storage;
    }

    /* renamed from: o */
    public static boolean m123050o(long[] jArr, long j14) {
        return ArraysKt___ArraysKt.m123219N(jArr, j14);
    }

    /* renamed from: p */
    public static boolean m123051p(long[] jArr, @NotNull Collection<ULong> elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        Collection<ULong> collection = elements;
        if (collection.isEmpty()) {
            return true;
        }
        for (Object obj : collection) {
            if (!(obj instanceof ULong) || !ArraysKt___ArraysKt.m123219N(jArr, ((ULong) obj).getData())) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: q */
    public static boolean m123052q(long[] jArr, Object obj) {
        return (obj instanceof ULongArray) && Intrinsics.m123810e(jArr, ((ULongArray) obj).getStorage());
    }

    /* renamed from: s */
    public static final long m123053s(long[] jArr, int i14) {
        return ULong.m123039b(jArr[i14]);
    }

    /* renamed from: u */
    public static int m123054u(long[] jArr) {
        return jArr.length;
    }

    /* renamed from: v */
    public static int m123055v(long[] jArr) {
        return Arrays.hashCode(jArr);
    }

    /* renamed from: w */
    public static boolean m123056w(long[] jArr) {
        return jArr.length == 0;
    }

    @NotNull
    /* renamed from: y */
    public static Iterator<ULong> m123057y(long[] jArr) {
        return new C41039a(jArr);
    }

    /* renamed from: C, reason: from getter */
    public final /* synthetic */ long[] getStorage() {
        return this.storage;
    }

    @Override // java.util.Collection
    public /* bridge */ /* synthetic */ boolean add(ULong uLong) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean addAll(Collection<? extends ULong> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof ULong) {
            return m123059n(((ULong) obj).getData());
        }
        return false;
    }

    @Override // java.util.Collection
    public boolean containsAll(@NotNull Collection<? extends Object> elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        return m123051p(this.storage, elements);
    }

    @Override // java.util.Collection
    public boolean equals(Object obj) {
        return m123052q(this.storage, obj);
    }

    @Override // java.util.Collection
    public int hashCode() {
        return m123055v(this.storage);
    }

    @Override // java.util.Collection
    public boolean isEmpty() {
        return m123056w(this.storage);
    }

    @Override // java.util.Collection, java.lang.Iterable
    @NotNull
    public Iterator<ULong> iterator() {
        return m123057y(this.storage);
    }

    /* renamed from: n */
    public boolean m123059n(long j14) {
        return m123050o(this.storage, j14);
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
        return m123054u(this.storage);
    }

    @Override // java.util.Collection
    public Object[] toArray() {
        return CollectionToArray.m123798a(this);
    }

    public String toString() {
        return m123046B(this.storage);
    }

    @Override // java.util.Collection
    public <T> T[] toArray(T[] array) {
        Intrinsics.checkNotNullParameter(array, "array");
        return (T[]) CollectionToArray.m123799b(this, array);
    }
}
