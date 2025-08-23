package androidx.compose.foundation.lazy.grid;

import androidx.compose.foundation.lazy.layout.InterfaceC2153c;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: LazyGridSpanLayoutProvider.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010!\n\u0002\b\u000b\b\u0000\u0018\u00002\u00020\u0001:\u0003\u0019\u0014\tB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\u0011\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR$\u0010\u001f\u001a\u0012\u0012\u0004\u0012\u00020\u001c0\u001bj\b\u0012\u0004\u0012\u00020\u001c`\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u001eR\u0016\u0010!\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010 R\u0016\u0010\"\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010 R\u0016\u0010$\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010 R\u0016\u0010&\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010 R\u001a\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00060'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010(R\u001c\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010(R*\u0010/\u001a\u00020\u00062\u0006\u0010,\u001a\u00020\u00068\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010 \u001a\u0004\b#\u0010-\"\u0004\b*\u0010.R\u0011\u00100\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b%\u0010-R\u0014\u00101\u001a\u00020\u00068BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010-¨\u00062"}, m122960d2 = {"Landroidx/compose/foundation/lazy/grid/h0;", "", "Landroidx/compose/foundation/lazy/grid/j;", "gridContent", "<init>", "(Landroidx/compose/foundation/lazy/grid/j;)V", "", "lineIndex", "Landroidx/compose/foundation/lazy/grid/h0$c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(I)Landroidx/compose/foundation/lazy/grid/h0$c;", "itemIndex", "d", "(I)I", "maxSpan", "i", "(II)I", "currentSlotsPerLine", "", "Landroidx/compose/foundation/lazy/grid/c;", "b", "(I)Ljava/util/List;", "", "g", "()V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroidx/compose/foundation/lazy/grid/j;", "Ljava/util/ArrayList;", "Landroidx/compose/foundation/lazy/grid/h0$a;", "Lkotlin/collections/ArrayList;", "Ljava/util/ArrayList;", "buckets", "I", "lastLineIndex", "lastLineStartItemIndex", "e", "lastLineStartKnownSpan", PhoneLaunchActivity.TAG, "cachedBucketIndex", "", "Ljava/util/List;", "cachedBucket", "h", "previousDefaultSpans", "value", "()I", "(I)V", "slotsPerLine", "totalSize", "bucketSize", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.lazy.grid.h0 */
/* loaded from: classes.dex */
public final class C2110h0 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C2113j gridContent;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final ArrayList<a> buckets;

    /* renamed from: c, reason: from kotlin metadata */
    public int lastLineIndex;

    /* renamed from: d, reason: from kotlin metadata */
    public int lastLineStartItemIndex;

    /* renamed from: e, reason: from kotlin metadata */
    public int lastLineStartKnownSpan;

    /* renamed from: f, reason: from kotlin metadata */
    public int cachedBucketIndex;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final List<Integer> cachedBucket;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public List<C2099c> previousDefaultSpans;

    /* renamed from: i, reason: from kotlin metadata */
    public int slotsPerLine;

    /* compiled from: LazyGridSpanLayoutProvider.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\"\u0010\n\u001a\u00020\u00048\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\u0005\u0010\tR\"\u0010\r\u001a\u00020\u00048\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\b\"\u0004\b\u000b\u0010\t¨\u0006\u000e"}, m122960d2 = {"Landroidx/compose/foundation/lazy/grid/h0$b;", "Landroidx/compose/foundation/lazy/grid/q;", "<init>", "()V", "", "b", "I", "getMaxCurrentLineSpan", "()I", "(I)V", "maxCurrentLineSpan", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "maxLineSpan", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.lazy.grid.h0$b */
    public static final class b implements InterfaceC2121q {

        /* renamed from: a */
        @NotNull
        public static final b f10564a = new b();

        /* renamed from: b, reason: from kotlin metadata */
        public static int maxCurrentLineSpan;

        /* renamed from: c, reason: from kotlin metadata */
        public static int maxLineSpan;

        @Override // androidx.compose.foundation.lazy.grid.InterfaceC2121q
        /* renamed from: a */
        public int mo7866a() {
            return maxLineSpan;
        }

        /* renamed from: b */
        public void m7867b(int i14) {
            maxCurrentLineSpan = i14;
        }

        /* renamed from: c */
        public void m7868c(int i14) {
            maxLineSpan = i14;
        }
    }

    /* compiled from: LazyGridSpanLayoutProvider.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\t\u0010\u000bR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Landroidx/compose/foundation/lazy/grid/h0$c;", "", "", "firstItemIndex", "", "Landroidx/compose/foundation/lazy/grid/c;", "spans", "<init>", "(ILjava/util/List;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "()I", "b", "Ljava/util/List;", "()Ljava/util/List;", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.lazy.grid.h0$c */
    public static final class c {

        /* renamed from: a, reason: from kotlin metadata */
        public final int firstItemIndex;

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final List<C2099c> spans;

        public c(int i14, @NotNull List<C2099c> list) {
            this.firstItemIndex = i14;
            this.spans = list;
        }

        /* renamed from: a, reason: from getter */
        public final int getFirstItemIndex() {
            return this.firstItemIndex;
        }

        @NotNull
        /* renamed from: b */
        public final List<C2099c> m7870b() {
            return this.spans;
        }
    }

    /* compiled from: LazyGridSpanLayoutProvider.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/compose/foundation/lazy/grid/h0$a;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/foundation/lazy/grid/h0$a;)Ljava/lang/Integer;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.lazy.grid.h0$d */
    public static final class d extends Lambda implements Function1<a, Integer> {

        /* renamed from: d */
        public final /* synthetic */ int f10569d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(int i14) {
            super(1);
            this.f10569d = i14;
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Integer invoke(@NotNull a aVar) {
            return Integer.valueOf(aVar.getFirstItemIndex() - this.f10569d);
        }
    }

    public C2110h0(@NotNull C2113j c2113j) {
        this.gridContent = c2113j;
        ArrayList<a> arrayList = new ArrayList<>();
        int i14 = 0;
        arrayList.add(new a(i14, i14, 2, null));
        this.buckets = arrayList;
        this.cachedBucketIndex = -1;
        this.cachedBucket = new ArrayList();
        this.previousDefaultSpans = C41063f.m123527n();
    }

    /* renamed from: a */
    public final int m7855a() {
        return ((int) Math.sqrt((m7860f() * 1.0d) / this.slotsPerLine)) + 1;
    }

    /* renamed from: b */
    public final List<C2099c> m7856b(int currentSlotsPerLine) {
        if (currentSlotsPerLine == this.previousDefaultSpans.size()) {
            return this.previousDefaultSpans;
        }
        ArrayList arrayList = new ArrayList(currentSlotsPerLine);
        for (int i14 = 0; i14 < currentSlotsPerLine; i14++) {
            arrayList.add(C2099c.m7817a(C2108g0.m7849a(1)));
        }
        this.previousDefaultSpans = arrayList;
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0090  */
    @org.jetbrains.annotations.NotNull
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final androidx.compose.foundation.lazy.grid.C2110h0.c m7857c(int r11) {
        /*
            Method dump skipped, instructions count: 330
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.lazy.grid.C2110h0.m7857c(int):androidx.compose.foundation.lazy.grid.h0$c");
    }

    /* renamed from: d */
    public final int m7858d(int itemIndex) {
        int i14 = 0;
        if (m7860f() <= 0) {
            return 0;
        }
        if (itemIndex >= m7860f()) {
            throw new IllegalArgumentException("ItemIndex > total count");
        }
        if (!this.gridContent.getHasCustomSpans()) {
            return itemIndex / this.slotsPerLine;
        }
        int iM123525l = C41063f.m123525l(this.buckets, 0, 0, new d(itemIndex), 3, null);
        int i15 = 2;
        if (iM123525l < 0) {
            iM123525l = (-iM123525l) - 2;
        }
        int iM7855a = m7855a() * iM123525l;
        int firstItemIndex = this.buckets.get(iM123525l).getFirstItemIndex();
        if (firstItemIndex > itemIndex) {
            throw new IllegalArgumentException("currentItemIndex > itemIndex");
        }
        int i16 = 0;
        while (true) {
            if (firstItemIndex >= itemIndex) {
                break;
            }
            int i17 = firstItemIndex + 1;
            int iM7863i = m7863i(firstItemIndex, this.slotsPerLine - i16);
            i16 += iM7863i;
            int i18 = this.slotsPerLine;
            if (i16 >= i18) {
                if (i16 == i18) {
                    iM7855a++;
                    i16 = 0;
                } else {
                    iM7855a++;
                    i16 = iM7863i;
                }
            }
            if (iM7855a % m7855a() == 0 && iM7855a / m7855a() >= this.buckets.size()) {
                this.buckets.add(new a(i17 - (i16 <= 0 ? 0 : 1), i14, i15, null));
            }
            firstItemIndex = i17;
        }
        return i16 + m7863i(itemIndex, this.slotsPerLine - i16) > this.slotsPerLine ? iM7855a + 1 : iM7855a;
    }

    /* renamed from: e, reason: from getter */
    public final int getSlotsPerLine() {
        return this.slotsPerLine;
    }

    /* renamed from: f */
    public final int m7860f() {
        return this.gridContent.mo7878n().getSize();
    }

    /* renamed from: g */
    public final void m7861g() {
        this.buckets.clear();
        int i14 = 0;
        this.buckets.add(new a(i14, i14, 2, null));
        this.lastLineIndex = 0;
        this.lastLineStartItemIndex = 0;
        this.lastLineStartKnownSpan = 0;
        this.cachedBucketIndex = -1;
        this.cachedBucket.clear();
    }

    /* renamed from: h */
    public final void m7862h(int i14) {
        if (i14 != this.slotsPerLine) {
            this.slotsPerLine = i14;
            m7861g();
        }
    }

    /* renamed from: i */
    public final int m7863i(int itemIndex, int maxSpan) {
        b bVar = b.f10564a;
        bVar.m7867b(maxSpan);
        bVar.m7868c(this.slotsPerLine);
        InterfaceC2153c.a<C2111i> aVar = this.gridContent.mo7878n().get(itemIndex);
        return C2099c.m7820d(aVar.m8020c().m7873b().invoke(bVar, Integer.valueOf(itemIndex - aVar.getStartIndex())).getPackedValue());
    }

    /* compiled from: LazyGridSpanLayoutProvider.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0007\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\b\u001a\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Landroidx/compose/foundation/lazy/grid/h0$a;", "", "", "firstItemIndex", "firstItemKnownSpan", "<init>", "(II)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "()I", "b", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.lazy.grid.h0$a */
    public static final class a {

        /* renamed from: a, reason: from kotlin metadata */
        public final int firstItemIndex;

        /* renamed from: b, reason: from kotlin metadata */
        public final int firstItemKnownSpan;

        public a(int i14, int i15) {
            this.firstItemIndex = i14;
            this.firstItemKnownSpan = i15;
        }

        /* renamed from: a, reason: from getter */
        public final int getFirstItemIndex() {
            return this.firstItemIndex;
        }

        /* renamed from: b, reason: from getter */
        public final int getFirstItemKnownSpan() {
            return this.firstItemKnownSpan;
        }

        public /* synthetic */ a(int i14, int i15, int i16, DefaultConstructorMarker defaultConstructorMarker) {
            this(i14, (i16 & 2) != 0 ? 0 : i15);
        }
    }
}
