package androidx.compose.foundation.lazy.staggeredgrid;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import cu3.C20691b;
import kotlin.Metadata;
import kotlin.collections.ArrayDeque;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: LazyStaggeredGridLaneInfo.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\u0015\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 \u00182\u00020\u0001:\u0002\u000e\"B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\n\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\u0004¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\u0004¢\u0006\u0004\b\u0012\u0010\u0011J\r\u0010\u0013\u001a\u00020\u0007¢\u0006\u0004\b\u0013\u0010\u0003J\u001d\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0004¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0004¢\u0006\u0004\b\u0016\u0010\u0015J\u0015\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u0004¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u001e\u0010\u001fJ!\u0010\"\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\u00042\b\b\u0002\u0010!\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\"\u0010\tR\u0016\u0010$\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010#R\u0016\u0010&\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010%R\u001a\u0010+\u001a\b\u0012\u0004\u0012\u00020(0'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*¨\u0006,"}, m122960d2 = {"Landroidx/compose/foundation/lazy/staggeredgrid/p;", "", "<init>", "()V", "", "itemIndex", "lane", "", "l", "(II)V", "h", "(I)I", "targetLane", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(II)Z", "m", "()I", "i", "j", PhoneLaunchActivity.TAG, "(II)I", "e", "requestedIndex", "d", "(I)V", "", "gaps", "k", "(I[I)V", "g", "(I)[I", "capacity", "newOffset", "b", "I", "anchor", "[I", "lanes", "Lkotlin/collections/ArrayDeque;", "Landroidx/compose/foundation/lazy/staggeredgrid/p$b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lkotlin/collections/ArrayDeque;", "spannedItems", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.lazy.staggeredgrid.p */
/* loaded from: classes.dex */
public final class C2237p {

    /* renamed from: e */
    public static final int f11188e = 8;

    /* renamed from: a, reason: from kotlin metadata */
    public int anchor;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public int[] lanes = new int[16];

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final ArrayDeque<b> spannedItems = new ArrayDeque<>();

    /* compiled from: LazyStaggeredGridLaneInfo.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0015\n\u0002\b\f\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\f\u001a\u0004\b\b\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Landroidx/compose/foundation/lazy/staggeredgrid/p$b;", "", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", "gaps", "<init>", "(I[I)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "b", "()I", "[I", "()[I", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "([I)V", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.lazy.staggeredgrid.p$b */
    public static final class b {

        /* renamed from: a, reason: from kotlin metadata */
        public final int index;

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public int[] gaps;

        public b(int i14, @NotNull int[] iArr) {
            this.index = i14;
            this.gaps = iArr;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final int[] getGaps() {
            return this.gaps;
        }

        /* renamed from: b, reason: from getter */
        public final int getIndex() {
            return this.index;
        }

        /* renamed from: c */
        public final void m8342c(@NotNull int[] iArr) {
            this.gaps = iArr;
        }
    }

    /* compiled from: Collections.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u000f\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000\"\u000e\b\u0001\u0010\u0002*\b\u0012\u0004\u0012\u00028\u00010\u00012\u0006\u0010\u0003\u001a\u00028\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"T", "", "K", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/Object;)Ljava/lang/Integer;", "kotlin/collections/CollectionsKt__CollectionsKt$binarySearchBy$1"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.lazy.staggeredgrid.p$c */
    public static final class c extends Lambda implements Function1<b, Integer> {

        /* renamed from: d */
        public final /* synthetic */ Comparable f11194d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Comparable comparable) {
            super(1);
            this.f11194d = comparable;
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Integer invoke(b bVar) {
            return Integer.valueOf(C20691b.m60631d(Integer.valueOf(bVar.getIndex()), this.f11194d));
        }
    }

    /* compiled from: Collections.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u000f\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000\"\u000e\b\u0001\u0010\u0002*\b\u0012\u0004\u0012\u00028\u00010\u00012\u0006\u0010\u0003\u001a\u00028\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"T", "", "K", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/Object;)Ljava/lang/Integer;", "kotlin/collections/CollectionsKt__CollectionsKt$binarySearchBy$1"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.lazy.staggeredgrid.p$d */
    public static final class d extends Lambda implements Function1<b, Integer> {

        /* renamed from: d */
        public final /* synthetic */ Comparable f11195d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Comparable comparable) {
            super(1);
            this.f11195d = comparable;
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Integer invoke(b bVar) {
            return Integer.valueOf(C20691b.m60631d(Integer.valueOf(bVar.getIndex()), this.f11195d));
        }
    }

    /* renamed from: c */
    public static /* synthetic */ void m8327c(C2237p c2237p, int i14, int i15, int i16, Object obj) {
        if ((i16 & 2) != 0) {
            i15 = 0;
        }
        c2237p.m8329b(i14, i15);
    }

    /* renamed from: a */
    public final boolean m8328a(int itemIndex, int targetLane) {
        int iM8334h = m8334h(itemIndex);
        return iM8334h == targetLane || iM8334h == -1 || iM8334h == -2;
    }

    /* renamed from: b */
    public final void m8329b(int capacity, int newOffset) {
        if (capacity > 131072) {
            throw new IllegalArgumentException(("Requested item capacity " + capacity + " is larger than max supported: 131072!").toString());
        }
        int[] iArr = this.lanes;
        if (iArr.length < capacity) {
            int length = iArr.length;
            while (length < capacity) {
                length *= 2;
            }
            this.lanes = ArraysKt___ArraysJvmKt.m123157o(this.lanes, new int[length], newOffset, 0, 0, 12, null);
        }
    }

    /* renamed from: d */
    public final void m8330d(int requestedIndex) {
        int i14 = this.anchor;
        int i15 = requestedIndex - i14;
        if (i15 < 0 || i15 >= 131072) {
            int iMax = Math.max(requestedIndex - (this.lanes.length / 2), 0);
            this.anchor = iMax;
            int i16 = iMax - i14;
            if (i16 >= 0) {
                int[] iArr = this.lanes;
                if (i16 < iArr.length) {
                    ArraysKt___ArraysJvmKt.m123152j(iArr, iArr, 0, i16, iArr.length);
                }
                int[] iArr2 = this.lanes;
                ArraysKt___ArraysJvmKt.m123162t(iArr2, 0, Math.max(0, iArr2.length - i16), this.lanes.length);
            } else {
                int i17 = -i16;
                int[] iArr3 = this.lanes;
                if (iArr3.length + i17 < 131072) {
                    m8329b(iArr3.length + i17 + 1, i17);
                } else {
                    if (i17 < iArr3.length) {
                        ArraysKt___ArraysJvmKt.m123152j(iArr3, iArr3, i17, 0, iArr3.length - i17);
                    }
                    int[] iArr4 = this.lanes;
                    ArraysKt___ArraysJvmKt.m123162t(iArr4, 0, 0, Math.min(iArr4.length, i17));
                }
            }
        } else {
            m8327c(this, i15 + 1, 0, 2, null);
        }
        while (!this.spannedItems.isEmpty() && this.spannedItems.first().getIndex() < getAnchor()) {
            this.spannedItems.removeFirst();
        }
        while (!this.spannedItems.isEmpty() && this.spannedItems.last().getIndex() > m8339m()) {
            this.spannedItems.removeLast();
        }
    }

    /* renamed from: e */
    public final int m8331e(int itemIndex, int targetLane) {
        int iM8339m = m8339m();
        for (int i14 = itemIndex + 1; i14 < iM8339m; i14++) {
            if (m8328a(i14, targetLane)) {
                return i14;
            }
        }
        return m8339m();
    }

    /* renamed from: f */
    public final int m8332f(int itemIndex, int targetLane) {
        do {
            itemIndex--;
            if (-1 >= itemIndex) {
                return -1;
            }
        } while (!m8328a(itemIndex, targetLane));
        return itemIndex;
    }

    /* renamed from: g */
    public final int[] m8333g(int itemIndex) {
        ArrayDeque<b> arrayDeque = this.spannedItems;
        b bVar = (b) CollectionsKt.m123365x0(this.spannedItems, C41063f.m123523j(arrayDeque, 0, arrayDeque.size(), new c(Integer.valueOf(itemIndex))));
        if (bVar != null) {
            return bVar.getGaps();
        }
        return null;
    }

    /* renamed from: h */
    public final int m8334h(int itemIndex) {
        if (itemIndex < getAnchor() || itemIndex >= m8339m()) {
            return -1;
        }
        return this.lanes[itemIndex - this.anchor] - 1;
    }

    /* renamed from: i, reason: from getter */
    public final int getAnchor() {
        return this.anchor;
    }

    /* renamed from: j */
    public final void m8336j() {
        ArraysKt___ArraysJvmKt.m123166x(this.lanes, 0, 0, 0, 6, null);
        this.spannedItems.clear();
    }

    /* renamed from: k */
    public final void m8337k(int itemIndex, int[] gaps) {
        ArrayDeque<b> arrayDeque = this.spannedItems;
        int iM123523j = C41063f.m123523j(arrayDeque, 0, arrayDeque.size(), new d(Integer.valueOf(itemIndex)));
        if (iM123523j < 0) {
            if (gaps == null) {
                return;
            }
            this.spannedItems.add(-(iM123523j + 1), new b(itemIndex, gaps));
            return;
        }
        if (gaps == null) {
            this.spannedItems.remove(iM123523j);
        } else {
            this.spannedItems.get(iM123523j).m8342c(gaps);
        }
    }

    /* renamed from: l */
    public final void m8338l(int itemIndex, int lane) {
        if (itemIndex < 0) {
            throw new IllegalArgumentException("Negative lanes are not supported");
        }
        m8330d(itemIndex);
        this.lanes[itemIndex - this.anchor] = lane + 1;
    }

    /* renamed from: m */
    public final int m8339m() {
        return this.anchor + this.lanes.length;
    }
}
