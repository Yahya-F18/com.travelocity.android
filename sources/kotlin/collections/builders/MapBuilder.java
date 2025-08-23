package kotlin.collections.builders;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ModuleResponse;
import com.salesforce.marketingcloud.storage.p158db.C20312i;
import io.ably.lib.transport.Defaults;
import java.io.NotSerializableException;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.AbstractList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.markers.KMutableIterator;
import kotlin.jvm.internal.markers.KMutableMap;
import kotlin.ranges.C41123b;
import org.jetbrains.annotations.NotNull;

/* compiled from: MapBuilder.kt */
@Metadata(m122959d1 = {"\u0000ª\u0001\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0017\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0010&\n\u0002\b\u0003\n\u0002\u0010\u001e\n\u0002\b\u0014\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010#\n\u0002\b\u0003\n\u0002\u0010\u001f\n\u0002\b\u0003\n\u0002\u0010'\n\u0002\b\u000b\b\u0000\u0018\u0000 T*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00032\u00060\u0004j\u0002`\u0005:\f\u008e\u0001\u008f\u0001\u0090\u0001\u0091\u0001\u0092\u0001\u0093\u0001BG\b\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000e\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010B\t\b\u0016¢\u0006\u0004\b\u000f\u0010\u0011B\u0011\b\u0016\u0012\u0006\u0010\u0012\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0018\u0010\u0011J\u0017\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001a\u0010\u0013J\u0017\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010 \u001a\u00020\u00172\u0006\u0010\u001f\u001a\u00020\fH\u0002¢\u0006\u0004\b \u0010\u0013J\u0015\u0010!\u001a\b\u0012\u0004\u0012\u00028\u00010\u0006H\u0002¢\u0006\u0004\b!\u0010\"J\u0017\u0010$\u001a\u00020\f2\u0006\u0010#\u001a\u00028\u0000H\u0002¢\u0006\u0004\b$\u0010%J\u0017\u0010'\u001a\u00020\u00172\u0006\u0010&\u001a\u00020\u001cH\u0002¢\u0006\u0004\b'\u0010(J\u0017\u0010*\u001a\u00020\u00172\u0006\u0010)\u001a\u00020\fH\u0002¢\u0006\u0004\b*\u0010\u0013J\u0017\u0010,\u001a\u00020\u001c2\u0006\u0010+\u001a\u00020\fH\u0002¢\u0006\u0004\b,\u0010\u001eJ\u0017\u0010-\u001a\u00020\f2\u0006\u0010#\u001a\u00028\u0000H\u0002¢\u0006\u0004\b-\u0010%J\u0017\u0010/\u001a\u00020\f2\u0006\u0010.\u001a\u00028\u0001H\u0002¢\u0006\u0004\b/\u0010%J\u0017\u00101\u001a\u00020\u00172\u0006\u00100\u001a\u00020\fH\u0002¢\u0006\u0004\b1\u0010\u0013J\u0017\u00103\u001a\u00020\u00172\u0006\u00102\u001a\u00020\fH\u0002¢\u0006\u0004\b3\u0010\u0013J\u001f\u00106\u001a\u00020\u001c2\u000e\u00105\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u000304H\u0002¢\u0006\u0004\b6\u00107J#\u0010:\u001a\u00020\u001c2\u0012\u00109\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u000108H\u0002¢\u0006\u0004\b:\u0010;J)\u0010\u0001\u001a\u00020\u001c2\u0018\u0010=\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001080<H\u0002¢\u0006\u0004\b\u0001\u0010>J\u0019\u0010?\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u000104¢\u0006\u0004\b?\u0010@J\u000f\u0010A\u001a\u00020\u001cH\u0016¢\u0006\u0004\bA\u0010BJ\u0017\u0010C\u001a\u00020\u001c2\u0006\u0010#\u001a\u00028\u0000H\u0016¢\u0006\u0004\bC\u0010DJ\u0017\u0010E\u001a\u00020\u001c2\u0006\u0010.\u001a\u00028\u0001H\u0016¢\u0006\u0004\bE\u0010DJ\u001a\u0010F\u001a\u0004\u0018\u00018\u00012\u0006\u0010#\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\bF\u0010GJ!\u0010H\u001a\u0004\u0018\u00018\u00012\u0006\u0010#\u001a\u00028\u00002\u0006\u0010.\u001a\u00028\u0001H\u0016¢\u0006\u0004\bH\u0010IJ%\u0010J\u001a\u00020\u00172\u0014\u0010=\u001a\u0010\u0012\u0006\b\u0001\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u000104H\u0016¢\u0006\u0004\bJ\u0010KJ\u0019\u0010L\u001a\u0004\u0018\u00018\u00012\u0006\u0010#\u001a\u00028\u0000H\u0016¢\u0006\u0004\bL\u0010GJ\u000f\u0010M\u001a\u00020\u0017H\u0016¢\u0006\u0004\bM\u0010\u0011J\u001a\u0010N\u001a\u00020\u001c2\b\u00105\u001a\u0004\u0018\u00010\u0014H\u0096\u0002¢\u0006\u0004\bN\u0010DJ\u000f\u0010O\u001a\u00020\fH\u0016¢\u0006\u0004\bO\u0010PJ\u000f\u0010R\u001a\u00020QH\u0016¢\u0006\u0004\bR\u0010SJ\u000f\u0010T\u001a\u00020\u0017H\u0000¢\u0006\u0004\bT\u0010\u0011J\u0017\u0010\u0019\u001a\u00020\f2\u0006\u0010#\u001a\u00028\u0000H\u0000¢\u0006\u0004\b\u0019\u0010%J\u0017\u0010U\u001a\u00020\u001c2\u0006\u0010#\u001a\u00028\u0000H\u0000¢\u0006\u0004\bU\u0010DJ#\u0010V\u001a\u00020\u001c2\u0012\u00109\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u000108H\u0000¢\u0006\u0004\bV\u0010;J\u001b\u0010X\u001a\u00020\u001c2\n\u0010W\u001a\u0006\u0012\u0002\b\u00030<H\u0000¢\u0006\u0004\bX\u0010>J#\u0010Y\u001a\u00020\u001c2\u0012\u00109\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u000108H\u0000¢\u0006\u0004\bY\u0010;J\u0017\u0010[\u001a\u00020\u001c2\u0006\u0010Z\u001a\u00028\u0001H\u0000¢\u0006\u0004\b[\u0010DJ\u001b\u0010]\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\\H\u0000¢\u0006\u0004\b]\u0010^J\u001b\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010_H\u0000¢\u0006\u0004\b\u0002\u0010`J\u001b\u0010b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010aH\u0000¢\u0006\u0004\bb\u0010cR\u001c\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u0010eR\u001e\u0010\b\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bf\u0010eR\u0016\u0010\n\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bg\u0010hR\u0016\u0010\u000b\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bi\u0010hR\u0016\u0010\r\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bj\u0010kR\u0016\u0010\u000e\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010kR\u0016\u0010m\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bl\u0010kR\u0016\u0010o\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bn\u0010kR$\u0010s\u001a\u00020\f2\u0006\u0010p\u001a\u00020\f8\u0016@RX\u0096\u000e¢\u0006\f\n\u0004\bq\u0010k\u001a\u0004\br\u0010PR\u001e\u0010v\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010uR\u001e\u0010y\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010w8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010xR$\u0010|\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010z8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010{R$\u0010~\u001a\u00020\u001c2\u0006\u0010p\u001a\u00020\u001c8\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b?\u0010}\u001a\u0004\bk\u0010BR\u0015\u0010\u0080\u0001\u001a\u00020\f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u007f\u0010PR\u001e\u0010\u0084\u0001\u001a\t\u0012\u0004\u0012\u00028\u00000\u0081\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u0082\u0001\u0010\u0083\u0001R\u001e\u0010\u0088\u0001\u001a\t\u0012\u0004\u0012\u00028\u00010\u0085\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u0086\u0001\u0010\u0087\u0001R+\u0010\u008b\u0001\u001a\u0016\u0012\u0011\u0012\u000f\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0089\u00010\u0081\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u008a\u0001\u0010\u0083\u0001R\u0016\u0010\u008d\u0001\u001a\u00020\f8@X\u0080\u0004¢\u0006\u0007\u001a\u0005\b\u008c\u0001\u0010P¨\u0006\u0094\u0001"}, m122960d2 = {"Lkotlin/collections/builders/MapBuilder;", "K", "V", "", "Ljava/io/Serializable;", "Lkotlin/io/Serializable;", "", "keysArray", "valuesArray", "", "presenceArray", "hashArray", "", "maxProbeDistance", "length", "<init>", "([Ljava/lang/Object;[Ljava/lang/Object;[I[III)V", "()V", "initialCapacity", "(I)V", "", "writeReplace", "()Ljava/lang/Object;", "", "N", "n", "w", "extraCapacity", "", "U", "(I)Z", "minCapacity", Defaults.ABLY_VERSION_PARAM, "o", "()[Ljava/lang/Object;", Element.JSON_PROPERTY_KEY, "H", "(Ljava/lang/Object;)I", "updateHashArray", "r", "(Z)V", "newHashSize", "O", "i", "M", "y", "value", "A", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "Q", "removedHash", "R", "", "other", "u", "(Ljava/util/Map;)Z", "", "entry", "L", "(Ljava/util/Map$Entry;)Z", "", UrlParamsAndKeys.originKey, "(Ljava/util/Collection;)Z", "p", "()Ljava/util/Map;", "isEmpty", "()Z", "containsKey", "(Ljava/lang/Object;)Z", "containsValue", "get", "(Ljava/lang/Object;)Ljava/lang/Object;", "put", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "putAll", "(Ljava/util/Map;)V", "remove", "clear", "equals", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "q", "S", "t", "m", "s", "P", ModuleResponse.JSON_PROPERTY_ELEMENT, "T", "Lkotlin/collections/builders/MapBuilder$KeysItr;", "J", "()Lkotlin/collections/builders/MapBuilder$KeysItr;", "Lkotlin/collections/builders/MapBuilder$ValuesItr;", "()Lkotlin/collections/builders/MapBuilder$ValuesItr;", "Lkotlin/collections/builders/MapBuilder$EntriesItr;", "x", "()Lkotlin/collections/builders/MapBuilder$EntriesItr;", "d", "[Ljava/lang/Object;", "e", PhoneLaunchActivity.TAG, "[I", "g", "h", "I", "j", "hashShift", "k", "modCount", "<set-?>", "l", "F", "size", "Lkotlin/collections/builders/MapBuilderKeys;", "Lkotlin/collections/builders/MapBuilderKeys;", "keysView", "Lkotlin/collections/builders/MapBuilderValues;", "Lkotlin/collections/builders/MapBuilderValues;", "valuesView", "Lkotlin/collections/builders/MapBuilderEntries;", "Lkotlin/collections/builders/MapBuilderEntries;", "entriesView", "Z", "isReadOnly", "D", "hashSize", "", "E", "()Ljava/util/Set;", C20312i.a.f69511n, "", "G", "()Ljava/util/Collection;", "values", "", "C", "entries", "B", "capacity", "Companion", "EntriesItr", "EntryRef", "Itr", "KeysItr", "ValuesItr", "kotlin-stdlib"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class MapBuilder<K, V> implements Map<K, V>, Serializable, KMutableMap {

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: r */
    @NotNull
    public static final MapBuilder f160079r;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public K[] keysArray;

    /* renamed from: e, reason: from kotlin metadata */
    public V[] valuesArray;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public int[] presenceArray;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public int[] hashArray;

    /* renamed from: h, reason: from kotlin metadata */
    public int maxProbeDistance;

    /* renamed from: i, reason: from kotlin metadata */
    public int length;

    /* renamed from: j, reason: from kotlin metadata */
    public int hashShift;

    /* renamed from: k, reason: from kotlin metadata */
    public int modCount;

    /* renamed from: l, reason: from kotlin metadata */
    public int size;

    /* renamed from: m, reason: from kotlin metadata */
    public MapBuilderKeys<K> keysView;

    /* renamed from: n, reason: from kotlin metadata */
    public MapBuilderValues<V> valuesView;

    /* renamed from: o, reason: from kotlin metadata */
    public MapBuilderEntries<K, V> entriesView;

    /* renamed from: p, reason: from kotlin metadata */
    public boolean isReadOnly;

    /* compiled from: MapBuilder.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\b\n\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\u0007R&\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\n8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0011¨\u0006\u0015"}, m122960d2 = {"Lkotlin/collections/builders/MapBuilder$Companion;", "", "<init>", "()V", "", "capacity", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(I)I", "hashSize", "d", "Lkotlin/collections/builders/MapBuilder;", "", "Empty", "Lkotlin/collections/builders/MapBuilder;", "e", "()Lkotlin/collections/builders/MapBuilder;", "INITIAL_CAPACITY", "I", "INITIAL_MAX_PROBE_DISTANCE", "MAGIC", "TOMBSTONE", "kotlin-stdlib"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: c */
        public final int m123498c(int capacity) {
            return Integer.highestOneBit(C41123b.m123969g(capacity, 1) * 3);
        }

        /* renamed from: d */
        public final int m123499d(int hashSize) {
            return Integer.numberOfLeadingZeros(hashSize) + 1;
        }

        @NotNull
        /* renamed from: e */
        public final MapBuilder m123500e() {
            return MapBuilder.f160079r;
        }

        private Companion() {
        }
    }

    /* compiled from: MapBuilder.kt */
    @Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010)\n\u0002\u0010'\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000*\u0004\b\u0002\u0010\u0001*\u0004\b\u0003\u0010\u00022\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u00032\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u00050\u0004B\u001b\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0006¢\u0006\u0004\b\b\u0010\tJ\u001c\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\nH\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0014\u001a\u00020\u00132\n\u0010\u0012\u001a\u00060\u0010j\u0002`\u0011¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lkotlin/collections/builders/MapBuilder$EntriesItr;", "K", "V", "Lkotlin/collections/builders/MapBuilder$Itr;", "", "", "Lkotlin/collections/builders/MapBuilder;", "map", "<init>", "(Lkotlin/collections/builders/MapBuilder;)V", "Lkotlin/collections/builders/MapBuilder$EntryRef;", "k", "()Lkotlin/collections/builders/MapBuilder$EntryRef;", "", "o", "()I", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "sb", "", "n", "(Ljava/lang/StringBuilder;)V", "kotlin-stdlib"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    public static final class EntriesItr<K, V> extends Itr<K, V> implements Iterator<Map.Entry<K, V>>, KMutableIterator {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public EntriesItr(@NotNull MapBuilder<K, V> map) {
            super(map);
            Intrinsics.checkNotNullParameter(map, "map");
        }

        @Override // java.util.Iterator
        @NotNull
        /* renamed from: k, reason: merged with bridge method [inline-methods] */
        public EntryRef<K, V> next() {
            m123504a();
            if (getIndex() >= m123507f().length) {
                throw new NoSuchElementException();
            }
            int index = getIndex();
            m123509h(index + 1);
            m123510j(index);
            EntryRef<K, V> entryRef = new EntryRef<>(m123507f(), getLastIndex());
            m123508g();
            return entryRef;
        }

        /* renamed from: n */
        public final void m123502n(@NotNull StringBuilder sb4) {
            Intrinsics.checkNotNullParameter(sb4, "sb");
            if (getIndex() >= m123507f().length) {
                throw new NoSuchElementException();
            }
            int index = getIndex();
            m123509h(index + 1);
            m123510j(index);
            Object obj = m123507f().keysArray[getLastIndex()];
            if (obj == m123507f()) {
                sb4.append("(this Map)");
            } else {
                sb4.append(obj);
            }
            sb4.append('=');
            Object[] objArr = m123507f().valuesArray;
            Intrinsics.m123812g(objArr);
            Object obj2 = objArr[getLastIndex()];
            if (obj2 == m123507f()) {
                sb4.append("(this Map)");
            } else {
                sb4.append(obj2);
            }
            m123508g();
        }

        /* renamed from: o */
        public final int m123503o() {
            if (getIndex() >= m123507f().length) {
                throw new NoSuchElementException();
            }
            int index = getIndex();
            m123509h(index + 1);
            m123510j(index);
            Object obj = m123507f().keysArray[getLastIndex()];
            int iHashCode = obj != null ? obj.hashCode() : 0;
            Object[] objArr = m123507f().valuesArray;
            Intrinsics.m123812g(objArr);
            Object obj2 = objArr[getLastIndex()];
            int iHashCode2 = iHashCode ^ (obj2 != null ? obj2.hashCode() : 0);
            m123508g();
            return iHashCode2;
        }
    }

    /* compiled from: MapBuilder.kt */
    @Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010'\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\f\b\u0000\u0018\u0000*\u0004\b\u0002\u0010\u0001*\u0004\b\u0003\u0010\u00022\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0003B#\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00028\u00032\u0006\u0010\n\u001a\u00028\u0003H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0096\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R \u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001d\u001a\u00028\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001f\u001a\u00028\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001c¨\u0006 "}, m122960d2 = {"Lkotlin/collections/builders/MapBuilder$EntryRef;", "K", "V", "", "Lkotlin/collections/builders/MapBuilder;", "map", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "<init>", "(Lkotlin/collections/builders/MapBuilder;I)V", "newValue", "setValue", "(Ljava/lang/Object;)Ljava/lang/Object;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "d", "Lkotlin/collections/builders/MapBuilder;", "e", "I", "getKey", "()Ljava/lang/Object;", Element.JSON_PROPERTY_KEY, "getValue", "value", "kotlin-stdlib"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    public static final class EntryRef<K, V> implements Map.Entry<K, V>, KMutableMap.Entry {

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public final MapBuilder<K, V> map;

        /* renamed from: e, reason: from kotlin metadata */
        public final int index;

        public EntryRef(@NotNull MapBuilder<K, V> map, int i14) {
            Intrinsics.checkNotNullParameter(map, "map");
            this.map = map;
            this.index = i14;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object other) {
            if (!(other instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) other;
            return Intrinsics.m123810e(entry.getKey(), getKey()) && Intrinsics.m123810e(entry.getValue(), getValue());
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            return (K) this.map.keysArray[this.index];
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            Object[] objArr = this.map.valuesArray;
            Intrinsics.m123812g(objArr);
            return (V) objArr[this.index];
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            K key = getKey();
            int iHashCode = key != null ? key.hashCode() : 0;
            V value = getValue();
            return iHashCode ^ (value != null ? value.hashCode() : 0);
        }

        @Override // java.util.Map.Entry
        public V setValue(V newValue) {
            this.map.m123489q();
            Object[] objArrM123487o = this.map.m123487o();
            int i14 = this.index;
            V v14 = (V) objArrM123487o[i14];
            objArrM123487o[i14] = newValue;
            return v14;
        }

        @NotNull
        public String toString() {
            StringBuilder sb4 = new StringBuilder();
            sb4.append(getKey());
            sb4.append('=');
            sb4.append(getValue());
            return sb4.toString();
        }
    }

    /* compiled from: MapBuilder.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\n\b\u0010\u0018\u0000*\u0004\b\u0002\u0010\u0001*\u0004\b\u0003\u0010\u00022\u00020\u0003B\u001b\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0000¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\b¢\u0006\u0004\b\u000e\u0010\nJ\u000f\u0010\u000f\u001a\u00020\bH\u0000¢\u0006\u0004\b\u000f\u0010\nR&\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\"\u0010\u001a\u001a\u00020\u00148\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0010\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\"\u0010\u001c\u001a\u00020\u00148\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017\"\u0004\b\u001b\u0010\u0019R\u0016\u0010\u001d\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u0016¨\u0006\u001e"}, m122960d2 = {"Lkotlin/collections/builders/MapBuilder$Itr;", "K", "V", "", "Lkotlin/collections/builders/MapBuilder;", "map", "<init>", "(Lkotlin/collections/builders/MapBuilder;)V", "", "g", "()V", "", "hasNext", "()Z", "remove", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "d", "Lkotlin/collections/builders/MapBuilder;", PhoneLaunchActivity.TAG, "()Lkotlin/collections/builders/MapBuilder;", "", "e", "I", "()I", "h", "(I)V", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "j", "lastIndex", "expectedModCount", "kotlin-stdlib"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    @SourceDebugExtension
    public static class Itr<K, V> {

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public final MapBuilder<K, V> map;

        /* renamed from: e, reason: from kotlin metadata */
        public int index;

        /* renamed from: f, reason: from kotlin metadata */
        public int lastIndex;

        /* renamed from: g, reason: from kotlin metadata */
        public int expectedModCount;

        public Itr(@NotNull MapBuilder<K, V> map) {
            Intrinsics.checkNotNullParameter(map, "map");
            this.map = map;
            this.lastIndex = -1;
            this.expectedModCount = map.modCount;
            m123508g();
        }

        /* renamed from: a */
        public final void m123504a() {
            if (this.map.modCount != this.expectedModCount) {
                throw new ConcurrentModificationException();
            }
        }

        /* renamed from: d, reason: from getter */
        public final int getIndex() {
            return this.index;
        }

        /* renamed from: e, reason: from getter */
        public final int getLastIndex() {
            return this.lastIndex;
        }

        @NotNull
        /* renamed from: f */
        public final MapBuilder<K, V> m123507f() {
            return this.map;
        }

        /* renamed from: g */
        public final void m123508g() {
            while (this.index < this.map.length) {
                int[] iArr = this.map.presenceArray;
                int i14 = this.index;
                if (iArr[i14] >= 0) {
                    return;
                } else {
                    this.index = i14 + 1;
                }
            }
        }

        /* renamed from: h */
        public final void m123509h(int i14) {
            this.index = i14;
        }

        public final boolean hasNext() {
            return this.index < this.map.length;
        }

        /* renamed from: j */
        public final void m123510j(int i14) {
            this.lastIndex = i14;
        }

        public final void remove() {
            m123504a();
            if (this.lastIndex == -1) {
                throw new IllegalStateException("Call next() before removing element from the iterator.");
            }
            this.map.m123489q();
            this.map.m123480Q(this.lastIndex);
            this.lastIndex = -1;
            this.expectedModCount = this.map.modCount;
        }
    }

    /* compiled from: MapBuilder.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010)\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000*\u0004\b\u0002\u0010\u0001*\u0004\b\u0003\u0010\u00022\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00020\u00032\b\u0012\u0004\u0012\u0002H\u00010\u0004B\u0019\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0006¢\u0006\u0002\u0010\u0007J\u000e\u0010\b\u001a\u00028\u0002H\u0096\u0002¢\u0006\u0002\u0010\t¨\u0006\n"}, m122960d2 = {"Lkotlin/collections/builders/MapBuilder$KeysItr;", "K", "V", "Lkotlin/collections/builders/MapBuilder$Itr;", "", "map", "Lkotlin/collections/builders/MapBuilder;", "(Lkotlin/collections/builders/MapBuilder;)V", "next", "()Ljava/lang/Object;", "kotlin-stdlib"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    public static final class KeysItr<K, V> extends Itr<K, V> implements Iterator<K>, KMutableIterator {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public KeysItr(@NotNull MapBuilder<K, V> map) {
            super(map);
            Intrinsics.checkNotNullParameter(map, "map");
        }

        @Override // java.util.Iterator
        public K next() {
            m123504a();
            if (getIndex() >= m123507f().length) {
                throw new NoSuchElementException();
            }
            int index = getIndex();
            m123509h(index + 1);
            m123510j(index);
            K k14 = (K) m123507f().keysArray[getLastIndex()];
            m123508g();
            return k14;
        }
    }

    /* compiled from: MapBuilder.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010)\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000*\u0004\b\u0002\u0010\u0001*\u0004\b\u0003\u0010\u00022\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00020\u00032\b\u0012\u0004\u0012\u0002H\u00020\u0004B\u0019\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0006¢\u0006\u0002\u0010\u0007J\u000e\u0010\b\u001a\u00028\u0003H\u0096\u0002¢\u0006\u0002\u0010\t¨\u0006\n"}, m122960d2 = {"Lkotlin/collections/builders/MapBuilder$ValuesItr;", "K", "V", "Lkotlin/collections/builders/MapBuilder$Itr;", "", "map", "Lkotlin/collections/builders/MapBuilder;", "(Lkotlin/collections/builders/MapBuilder;)V", "next", "()Ljava/lang/Object;", "kotlin-stdlib"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    public static final class ValuesItr<K, V> extends Itr<K, V> implements Iterator<V>, KMutableIterator {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ValuesItr(@NotNull MapBuilder<K, V> map) {
            super(map);
            Intrinsics.checkNotNullParameter(map, "map");
        }

        @Override // java.util.Iterator
        public V next() {
            m123504a();
            if (getIndex() >= m123507f().length) {
                throw new NoSuchElementException();
            }
            int index = getIndex();
            m123509h(index + 1);
            m123510j(index);
            Object[] objArr = m123507f().valuesArray;
            Intrinsics.m123812g(objArr);
            V v14 = (V) objArr[getLastIndex()];
            m123508g();
            return v14;
        }
    }

    static {
        MapBuilder mapBuilder = new MapBuilder(0);
        mapBuilder.isReadOnly = true;
        f160079r = mapBuilder;
    }

    public MapBuilder(K[] kArr, V[] vArr, int[] iArr, int[] iArr2, int i14, int i15) {
        this.keysArray = kArr;
        this.valuesArray = vArr;
        this.presenceArray = iArr;
        this.hashArray = iArr2;
        this.maxProbeDistance = i14;
        this.length = i15;
        this.hashShift = INSTANCE.m123499d(m123468D());
    }

    /* renamed from: N */
    private final void m123454N() {
        this.modCount++;
    }

    /* renamed from: v */
    private final void m123463v(int minCapacity) {
        if (minCapacity < 0) {
            throw new OutOfMemoryError();
        }
        if (minCapacity > m123466B()) {
            int iM123101e = AbstractList.INSTANCE.m123101e(m123466B(), minCapacity);
            this.keysArray = (K[]) ListBuilderKt.m123448e(this.keysArray, iM123101e);
            V[] vArr = this.valuesArray;
            this.valuesArray = vArr != null ? (V[]) ListBuilderKt.m123448e(vArr, iM123101e) : null;
            int[] iArrCopyOf = Arrays.copyOf(this.presenceArray, iM123101e);
            Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(...)");
            this.presenceArray = iArrCopyOf;
            int iM123498c = INSTANCE.m123498c(iM123101e);
            if (iM123498c > m123468D()) {
                m123478O(iM123498c);
            }
        }
    }

    /* renamed from: w */
    private final void m123464w(int n14) {
        if (m123484U(n14)) {
            m123490r(true);
        } else {
            m123463v(this.length + n14);
        }
    }

    private final Object writeReplace() throws NotSerializableException {
        if (this.isReadOnly) {
            return new SerializedMap(this);
        }
        throw new NotSerializableException("The map cannot be serialized while it is being built.");
    }

    /* renamed from: A */
    public final int m123465A(V value) {
        int i14 = this.length;
        while (true) {
            i14--;
            if (i14 < 0) {
                return -1;
            }
            if (this.presenceArray[i14] >= 0) {
                V[] vArr = this.valuesArray;
                Intrinsics.m123812g(vArr);
                if (Intrinsics.m123810e(vArr[i14], value)) {
                    return i14;
                }
            }
        }
    }

    /* renamed from: B */
    public final int m123466B() {
        return this.keysArray.length;
    }

    @NotNull
    /* renamed from: C */
    public Set<Map.Entry<K, V>> m123467C() {
        MapBuilderEntries<K, V> mapBuilderEntries = this.entriesView;
        if (mapBuilderEntries != null) {
            return mapBuilderEntries;
        }
        MapBuilderEntries<K, V> mapBuilderEntries2 = new MapBuilderEntries<>(this);
        this.entriesView = mapBuilderEntries2;
        return mapBuilderEntries2;
    }

    /* renamed from: D */
    public final int m123468D() {
        return this.hashArray.length;
    }

    @NotNull
    /* renamed from: E */
    public Set<K> m123469E() {
        MapBuilderKeys<K> mapBuilderKeys = this.keysView;
        if (mapBuilderKeys != null) {
            return mapBuilderKeys;
        }
        MapBuilderKeys<K> mapBuilderKeys2 = new MapBuilderKeys<>(this);
        this.keysView = mapBuilderKeys2;
        return mapBuilderKeys2;
    }

    /* renamed from: F, reason: from getter */
    public int getSize() {
        return this.size;
    }

    @NotNull
    /* renamed from: G */
    public Collection<V> m123471G() {
        MapBuilderValues<V> mapBuilderValues = this.valuesView;
        if (mapBuilderValues != null) {
            return mapBuilderValues;
        }
        MapBuilderValues<V> mapBuilderValues2 = new MapBuilderValues<>(this);
        this.valuesView = mapBuilderValues2;
        return mapBuilderValues2;
    }

    /* renamed from: H */
    public final int m123472H(K key) {
        return ((key != null ? key.hashCode() : 0) * (-1640531527)) >>> this.hashShift;
    }

    /* renamed from: I, reason: from getter */
    public final boolean getIsReadOnly() {
        return this.isReadOnly;
    }

    @NotNull
    /* renamed from: J */
    public final KeysItr<K, V> m123474J() {
        return new KeysItr<>(this);
    }

    /* renamed from: K */
    public final boolean m123475K(Collection<? extends Map.Entry<? extends K, ? extends V>> from) {
        boolean z14 = false;
        if (from.isEmpty()) {
            return false;
        }
        m123464w(from.size());
        Iterator<? extends Map.Entry<? extends K, ? extends V>> it = from.iterator();
        while (it.hasNext()) {
            if (m123476L(it.next())) {
                z14 = true;
            }
        }
        return z14;
    }

    /* renamed from: L */
    public final boolean m123476L(Map.Entry<? extends K, ? extends V> entry) {
        int iM123486n = m123486n(entry.getKey());
        V[] vArrM123487o = m123487o();
        if (iM123486n >= 0) {
            vArrM123487o[iM123486n] = entry.getValue();
            return true;
        }
        int i14 = (-iM123486n) - 1;
        if (Intrinsics.m123810e(entry.getValue(), vArrM123487o[i14])) {
            return false;
        }
        vArrM123487o[i14] = entry.getValue();
        return true;
    }

    /* renamed from: M */
    public final boolean m123477M(int i14) {
        int iM123472H = m123472H(this.keysArray[i14]);
        int i15 = this.maxProbeDistance;
        while (true) {
            int[] iArr = this.hashArray;
            if (iArr[iM123472H] == 0) {
                iArr[iM123472H] = i14 + 1;
                this.presenceArray[i14] = iM123472H;
                return true;
            }
            i15--;
            if (i15 < 0) {
                return false;
            }
            iM123472H = iM123472H == 0 ? m123468D() - 1 : iM123472H - 1;
        }
    }

    /* renamed from: O */
    public final void m123478O(int newHashSize) {
        m123454N();
        int i14 = 0;
        if (this.length > size()) {
            m123490r(false);
        }
        this.hashArray = new int[newHashSize];
        this.hashShift = INSTANCE.m123499d(newHashSize);
        while (i14 < this.length) {
            int i15 = i14 + 1;
            if (!m123477M(i14)) {
                throw new IllegalStateException("This cannot happen with fixed magic multiplier and grow-only hash array. Have object hashCodes changed?");
            }
            i14 = i15;
        }
    }

    /* renamed from: P */
    public final boolean m123479P(@NotNull Map.Entry<? extends K, ? extends V> entry) {
        Intrinsics.checkNotNullParameter(entry, "entry");
        m123489q();
        int iM123495y = m123495y(entry.getKey());
        if (iM123495y < 0) {
            return false;
        }
        V[] vArr = this.valuesArray;
        Intrinsics.m123812g(vArr);
        if (!Intrinsics.m123810e(vArr[iM123495y], entry.getValue())) {
            return false;
        }
        m123480Q(iM123495y);
        return true;
    }

    /* renamed from: Q */
    public final void m123480Q(int index) {
        ListBuilderKt.m123449f(this.keysArray, index);
        V[] vArr = this.valuesArray;
        if (vArr != null) {
            ListBuilderKt.m123449f(vArr, index);
        }
        m123481R(this.presenceArray[index]);
        this.presenceArray[index] = -1;
        this.size = size() - 1;
        m123454N();
    }

    /* renamed from: R */
    public final void m123481R(int removedHash) {
        int iM123974l = C41123b.m123974l(this.maxProbeDistance * 2, m123468D() / 2);
        int i14 = 0;
        int i15 = removedHash;
        do {
            removedHash = removedHash == 0 ? m123468D() - 1 : removedHash - 1;
            i14++;
            if (i14 > this.maxProbeDistance) {
                this.hashArray[i15] = 0;
                return;
            }
            int[] iArr = this.hashArray;
            int i16 = iArr[removedHash];
            if (i16 == 0) {
                iArr[i15] = 0;
                return;
            }
            if (i16 < 0) {
                iArr[i15] = -1;
            } else {
                int i17 = i16 - 1;
                if (((m123472H(this.keysArray[i17]) - removedHash) & (m123468D() - 1)) >= i14) {
                    this.hashArray[i15] = i16;
                    this.presenceArray[i17] = i15;
                }
                iM123974l--;
            }
            i15 = removedHash;
            i14 = 0;
            iM123974l--;
        } while (iM123974l >= 0);
        this.hashArray[i15] = -1;
    }

    /* renamed from: S */
    public final boolean m123482S(K key) {
        m123489q();
        int iM123495y = m123495y(key);
        if (iM123495y < 0) {
            return false;
        }
        m123480Q(iM123495y);
        return true;
    }

    /* renamed from: T */
    public final boolean m123483T(V element) {
        m123489q();
        int iM123465A = m123465A(element);
        if (iM123465A < 0) {
            return false;
        }
        m123480Q(iM123465A);
        return true;
    }

    /* renamed from: U */
    public final boolean m123484U(int extraCapacity) {
        int iM123466B = m123466B();
        int i14 = this.length;
        int i15 = iM123466B - i14;
        int size = i14 - size();
        return i15 < extraCapacity && i15 + size >= extraCapacity && size >= m123466B() / 4;
    }

    @NotNull
    /* renamed from: V */
    public final ValuesItr<K, V> m123485V() {
        return new ValuesItr<>(this);
    }

    @Override // java.util.Map
    public void clear() {
        m123489q();
        int i14 = this.length - 1;
        if (i14 >= 0) {
            int i15 = 0;
            while (true) {
                int[] iArr = this.presenceArray;
                int i16 = iArr[i15];
                if (i16 >= 0) {
                    this.hashArray[i16] = 0;
                    iArr[i15] = -1;
                }
                if (i15 == i14) {
                    break;
                } else {
                    i15++;
                }
            }
        }
        ListBuilderKt.m123450g(this.keysArray, 0, this.length);
        V[] vArr = this.valuesArray;
        if (vArr != null) {
            ListBuilderKt.m123450g(vArr, 0, this.length);
        }
        this.size = 0;
        this.length = 0;
        m123454N();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Map
    public boolean containsKey(Object key) {
        return m123495y(key) >= 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Map
    public boolean containsValue(Object value) {
        return m123465A(value) >= 0;
    }

    @Override // java.util.Map
    public final /* bridge */ Set<Map.Entry<K, V>> entrySet() {
        return m123467C();
    }

    @Override // java.util.Map
    public boolean equals(Object other) {
        if (other != this) {
            return (other instanceof Map) && m123493u((Map) other);
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Map
    public V get(Object key) {
        int iM123495y = m123495y(key);
        if (iM123495y < 0) {
            return null;
        }
        V[] vArr = this.valuesArray;
        Intrinsics.m123812g(vArr);
        return vArr[iM123495y];
    }

    @Override // java.util.Map
    public int hashCode() {
        EntriesItr<K, V> entriesItrM123494x = m123494x();
        int iM123503o = 0;
        while (entriesItrM123494x.hasNext()) {
            iM123503o += entriesItrM123494x.m123503o();
        }
        return iM123503o;
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.Map
    public final /* bridge */ Set<K> keySet() {
        return m123469E();
    }

    /* renamed from: n */
    public final int m123486n(K key) {
        m123489q();
        while (true) {
            int iM123472H = m123472H(key);
            int iM123974l = C41123b.m123974l(this.maxProbeDistance * 2, m123468D() / 2);
            int i14 = 0;
            while (true) {
                int i15 = this.hashArray[iM123472H];
                if (i15 <= 0) {
                    if (this.length < m123466B()) {
                        int i16 = this.length;
                        int i17 = i16 + 1;
                        this.length = i17;
                        this.keysArray[i16] = key;
                        this.presenceArray[i16] = iM123472H;
                        this.hashArray[iM123472H] = i17;
                        this.size = size() + 1;
                        m123454N();
                        if (i14 > this.maxProbeDistance) {
                            this.maxProbeDistance = i14;
                        }
                        return i16;
                    }
                    m123464w(1);
                } else {
                    if (Intrinsics.m123810e(this.keysArray[i15 - 1], key)) {
                        return -i15;
                    }
                    i14++;
                    if (i14 > iM123974l) {
                        m123478O(m123468D() * 2);
                        break;
                    }
                    iM123472H = iM123472H == 0 ? m123468D() - 1 : iM123472H - 1;
                }
            }
        }
    }

    /* renamed from: o */
    public final V[] m123487o() {
        V[] vArr = this.valuesArray;
        if (vArr != null) {
            return vArr;
        }
        V[] vArr2 = (V[]) ListBuilderKt.m123447d(m123466B());
        this.valuesArray = vArr2;
        return vArr2;
    }

    @NotNull
    /* renamed from: p */
    public final Map<K, V> m123488p() {
        m123489q();
        this.isReadOnly = true;
        if (size() > 0) {
            return this;
        }
        MapBuilder mapBuilder = f160079r;
        Intrinsics.m123813h(mapBuilder, "null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.builders.MapBuilder, V of kotlin.collections.builders.MapBuilder>");
        return mapBuilder;
    }

    @Override // java.util.Map
    public V put(K key, V value) {
        m123489q();
        int iM123486n = m123486n(key);
        V[] vArrM123487o = m123487o();
        if (iM123486n >= 0) {
            vArrM123487o[iM123486n] = value;
            return null;
        }
        int i14 = (-iM123486n) - 1;
        V v14 = vArrM123487o[i14];
        vArrM123487o[i14] = value;
        return v14;
    }

    @Override // java.util.Map
    public void putAll(@NotNull Map<? extends K, ? extends V> from) {
        Intrinsics.checkNotNullParameter(from, "from");
        m123489q();
        m123475K(from.entrySet());
    }

    /* renamed from: q */
    public final void m123489q() {
        if (this.isReadOnly) {
            throw new UnsupportedOperationException();
        }
    }

    /* renamed from: r */
    public final void m123490r(boolean updateHashArray) {
        int i14;
        V[] vArr = this.valuesArray;
        int i15 = 0;
        int i16 = 0;
        while (true) {
            i14 = this.length;
            if (i15 >= i14) {
                break;
            }
            int[] iArr = this.presenceArray;
            int i17 = iArr[i15];
            if (i17 >= 0) {
                K[] kArr = this.keysArray;
                kArr[i16] = kArr[i15];
                if (vArr != null) {
                    vArr[i16] = vArr[i15];
                }
                if (updateHashArray) {
                    iArr[i16] = i17;
                    this.hashArray[i17] = i16 + 1;
                }
                i16++;
            }
            i15++;
        }
        ListBuilderKt.m123450g(this.keysArray, i16, i14);
        if (vArr != null) {
            ListBuilderKt.m123450g(vArr, i16, this.length);
        }
        this.length = i16;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Map
    public V remove(Object key) {
        m123489q();
        int iM123495y = m123495y(key);
        if (iM123495y < 0) {
            return null;
        }
        V[] vArr = this.valuesArray;
        Intrinsics.m123812g(vArr);
        V v14 = vArr[iM123495y];
        m123480Q(iM123495y);
        return v14;
    }

    /* renamed from: s */
    public final boolean m123491s(@NotNull Collection<?> m14) {
        Intrinsics.checkNotNullParameter(m14, "m");
        for (Object obj : m14) {
            if (obj != null) {
                try {
                    if (!m123492t((Map.Entry) obj)) {
                    }
                } catch (ClassCastException unused) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // java.util.Map
    public final /* bridge */ int size() {
        return getSize();
    }

    /* renamed from: t */
    public final boolean m123492t(@NotNull Map.Entry<? extends K, ? extends V> entry) {
        Intrinsics.checkNotNullParameter(entry, "entry");
        int iM123495y = m123495y(entry.getKey());
        if (iM123495y < 0) {
            return false;
        }
        V[] vArr = this.valuesArray;
        Intrinsics.m123812g(vArr);
        return Intrinsics.m123810e(vArr[iM123495y], entry.getValue());
    }

    @NotNull
    public String toString() {
        StringBuilder sb4 = new StringBuilder((size() * 3) + 2);
        sb4.append("{");
        EntriesItr<K, V> entriesItrM123494x = m123494x();
        int i14 = 0;
        while (entriesItrM123494x.hasNext()) {
            if (i14 > 0) {
                sb4.append(", ");
            }
            entriesItrM123494x.m123502n(sb4);
            i14++;
        }
        sb4.append("}");
        String string = sb4.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* renamed from: u */
    public final boolean m123493u(Map<?, ?> other) {
        return size() == other.size() && m123491s(other.entrySet());
    }

    @Override // java.util.Map
    public final /* bridge */ Collection<V> values() {
        return m123471G();
    }

    @NotNull
    /* renamed from: x */
    public final EntriesItr<K, V> m123494x() {
        return new EntriesItr<>(this);
    }

    /* renamed from: y */
    public final int m123495y(K key) {
        int iM123472H = m123472H(key);
        int i14 = this.maxProbeDistance;
        while (true) {
            int i15 = this.hashArray[iM123472H];
            if (i15 == 0) {
                return -1;
            }
            if (i15 > 0) {
                int i16 = i15 - 1;
                if (Intrinsics.m123810e(this.keysArray[i16], key)) {
                    return i16;
                }
            }
            i14--;
            if (i14 < 0) {
                return -1;
            }
            iM123472H = iM123472H == 0 ? m123468D() - 1 : iM123472H - 1;
        }
    }

    public MapBuilder() {
        this(8);
    }

    public MapBuilder(int i14) {
        this(ListBuilderKt.m123447d(i14), null, new int[i14], new int[INSTANCE.m123498c(i14)], 2, 0);
    }
}
