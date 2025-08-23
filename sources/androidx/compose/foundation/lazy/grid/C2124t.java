package androidx.compose.foundation.lazy.grid;

import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.lazy.layout.C2182q0;
import androidx.compose.p019ui.layout.AbstractC3298c1;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import kotlin.ranges.IntProgression;
import org.jetbrains.annotations.NotNull;
import p396l2.EnumC42771t;
import p396l2.InterfaceC42755d;

/* compiled from: LazyGridMeasure.kt */
@Metadata(m122959d1 = {"\u0000¦\u0001\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0004\u001a¸\u0002\u00102\u001a\u0002012\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u00172\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\u0006\u0010\u001c\u001a\u00020\u00002\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00000\u001d2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#23\u0010*\u001a/\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b&\u0012\b\b'\u0012\u0004\b\b((\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u000e0)0\u001d0%2/\u00100\u001a+\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u0000\u0012\u0015\u0012\u0013\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020-0%¢\u0006\u0002\b.\u0012\u0004\u0012\u00020/0+H\u0000ø\u0001\u0000¢\u0006\u0004\b2\u00103\u001a\u0093\u0001\u0010>\u001a\b\u0012\u0004\u0012\u00020\u001a0=2\f\u00105\u001a\b\u0012\u0004\u0012\u0002040\u001d2\f\u00106\u001a\b\u0012\u0004\u0012\u00020\u001a0\u001d2\f\u00107\u001a\b\u0012\u0004\u0012\u00020\u001a0\u001d2\u0006\u00108\u001a\u00020\u00002\u0006\u00109\u001a\u00020\u00002\u0006\u0010:\u001a\u00020\u00002\u0006\u0010;\u001a\u00020\u00002\u0006\u0010<\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b>\u0010?\u001a-\u0010C\u001a\u00020-\"\u0004\b\u0000\u0010@*\b\u0012\u0004\u0012\u00028\u00000=2\f\u0010B\u001a\b\u0012\u0004\u0012\u00028\u00000AH\u0002¢\u0006\u0004\bC\u0010D\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006E"}, m122960d2 = {"", "itemsCount", "Landroidx/compose/foundation/lazy/grid/y;", "measuredLineProvider", "Landroidx/compose/foundation/lazy/grid/w;", "measuredItemProvider", "mainAxisAvailableSize", "beforeContentPadding", "afterContentPadding", "spaceBetweenLines", "firstVisibleLineIndex", "firstVisibleLineScrollOffset", "", "scrollToBeConsumed", "Ll2/b;", "constraints", "", "isVertical", "Landroidx/compose/foundation/layout/g$m;", "verticalArrangement", "Landroidx/compose/foundation/layout/g$e;", "horizontalArrangement", "reverseLayout", "Ll2/d;", "density", "Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator;", "Landroidx/compose/foundation/lazy/grid/v;", "itemAnimator", "slotsPerLine", "", "pinnedItems", "Lxv3/o0;", "coroutineScope", "Landroidx/compose/foundation/lazy/layout/q0;", "placementScopeInvalidator", "Landroidx/compose/ui/graphics/x0;", "graphicsContext", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "line", "Lkotlin/Pair;", "prefetchInfoRetriever", "Lkotlin/Function3;", "Landroidx/compose/ui/layout/c1$a;", "", "Lkotlin/ExtensionFunctionType;", "Landroidx/compose/ui/layout/l0;", "layout", "Landroidx/compose/foundation/lazy/grid/u;", "d", "(ILandroidx/compose/foundation/lazy/grid/y;Landroidx/compose/foundation/lazy/grid/w;IIIIIIFJZLandroidx/compose/foundation/layout/g$m;Landroidx/compose/foundation/layout/g$e;ZLl2/d;Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator;ILjava/util/List;Lxv3/o0;Ln0/i1;Landroidx/compose/ui/graphics/x0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;)Landroidx/compose/foundation/lazy/grid/u;", "Landroidx/compose/foundation/lazy/grid/x;", "lines", "itemsBefore", "itemsAfter", "layoutWidth", "layoutHeight", "finalMainAxisOffset", "maxOffset", "firstLineScrollOffset", "", "b", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;IIIIIZLandroidx/compose/foundation/layout/g$m;Landroidx/compose/foundation/layout/g$e;ZLl2/d;)Ljava/util/List;", "T", "", "arr", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/List;[Ljava/lang/Object;)V", "foundation_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.lazy.grid.t */
/* loaded from: classes.dex */
public final class C2124t {

    /* compiled from: LazyGridMeasure.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/layout/c1$a;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/c1$a;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.lazy.grid.t$b */
    public static final class b extends Lambda implements Function1<AbstractC3298c1.a, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<C2126v> f10641d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<Unit> f10642e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(List<C2126v> list, InterfaceC53449i1<Unit> interfaceC53449i1) {
            super(1);
            this.f10641d = list;
            this.f10642e = interfaceC53449i1;
        }

        /* renamed from: a */
        public final void m7923a(@NotNull AbstractC3298c1.a aVar) {
            List<C2126v> list = this.f10641d;
            int size = list.size();
            for (int i14 = 0; i14 < size; i14++) {
                list.get(i14).m7948t(aVar);
            }
            C2182q0.m8179a(this.f10642e);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AbstractC3298c1.a aVar) {
            m7923a(aVar);
            return Unit.f159932a;
        }
    }

    /* renamed from: a */
    public static final <T> void m7918a(List<T> list, T[] tArr) {
        for (T t14 : tArr) {
            list.add(t14);
        }
    }

    /* renamed from: b */
    public static final List<C2126v> m7919b(List<C2128x> list, List<C2126v> list2, List<C2126v> list3, int i14, int i15, int i16, int i17, int i18, boolean z14, C2008g.m mVar, C2008g.e eVar, boolean z15, InterfaceC42755d interfaceC42755d) {
        int i19 = z14 ? i15 : i14;
        boolean z16 = i16 < Math.min(i19, i17);
        if (z16 && i18 != 0) {
            throw new IllegalStateException("non-zero firstLineScrollOffset");
        }
        int size = list.size();
        int length = 0;
        for (int i24 = 0; i24 < size; i24++) {
            length += list.get(i24).getItems().length;
        }
        ArrayList arrayList = new ArrayList(length);
        if (!z16) {
            int size2 = list2.size() - 1;
            if (size2 >= 0) {
                int mainAxisSizeWithSpacings = i18;
                while (true) {
                    int i25 = size2 - 1;
                    C2126v c2126v = list2.get(size2);
                    mainAxisSizeWithSpacings -= c2126v.getMainAxisSizeWithSpacings();
                    c2126v.mo7940i(mainAxisSizeWithSpacings, 0, i14, i15);
                    arrayList.add(c2126v);
                    if (i25 < 0) {
                        break;
                    }
                    size2 = i25;
                }
            }
            int size3 = list.size();
            int mainAxisSizeWithSpacings2 = i18;
            for (int i26 = 0; i26 < size3; i26++) {
                C2128x c2128x = list.get(i26);
                m7918a(arrayList, c2128x.m7960f(mainAxisSizeWithSpacings2, i14, i15));
                mainAxisSizeWithSpacings2 += c2128x.getMainAxisSizeWithSpacings();
            }
            int size4 = list3.size();
            for (int i27 = 0; i27 < size4; i27++) {
                C2126v c2126v2 = list3.get(i27);
                c2126v2.mo7940i(mainAxisSizeWithSpacings2, 0, i14, i15);
                arrayList.add(c2126v2);
                mainAxisSizeWithSpacings2 += c2126v2.getMainAxisSizeWithSpacings();
            }
        } else {
            if (!list2.isEmpty() || !list3.isEmpty()) {
                throw new IllegalArgumentException("no items");
            }
            int size5 = list.size();
            int[] iArr = new int[size5];
            for (int i28 = 0; i28 < size5; i28++) {
                iArr[i28] = list.get(m7920c(i28, z15, size5)).getMainAxisSize();
            }
            int[] iArr2 = new int[size5];
            for (int i29 = 0; i29 < size5; i29++) {
                iArr2[i29] = 0;
            }
            if (z14) {
                if (mVar == null) {
                    throw new IllegalArgumentException("null verticalArrangement");
                }
                mVar.mo7443c(interfaceC42755d, i19, iArr, iArr2);
            } else {
                if (eVar == null) {
                    throw new IllegalArgumentException("null horizontalArrangement");
                }
                eVar.mo7442b(interfaceC42755d, i19, iArr, EnumC42771t.Ltr, iArr2);
            }
            IntProgression intProgressionM123241Y = ArraysKt___ArraysKt.m123241Y(iArr2);
            if (z15) {
                intProgressionM123241Y = C41123b.m123963A(intProgressionM123241Y);
            }
            int first = intProgressionM123241Y.getFirst();
            int last = intProgressionM123241Y.getLast();
            int step = intProgressionM123241Y.getStep();
            if ((step > 0 && first <= last) || (step < 0 && last <= first)) {
                while (true) {
                    int mainAxisSize = iArr2[first];
                    C2128x c2128x2 = list.get(m7920c(first, z15, size5));
                    if (z15) {
                        mainAxisSize = (i19 - mainAxisSize) - c2128x2.getMainAxisSize();
                    }
                    m7918a(arrayList, c2128x2.m7960f(mainAxisSize, i14, i15));
                    if (first == last) {
                        break;
                    }
                    first += step;
                }
            }
        }
        return arrayList;
    }

    /* renamed from: c */
    public static final int m7920c(int i14, boolean z14, int i15) {
        return !z14 ? i14 : (i15 - i14) - 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:171:0x0422  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01a9  */
    @org.jetbrains.annotations.NotNull
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final androidx.compose.foundation.lazy.grid.C2125u m7921d(int r40, @org.jetbrains.annotations.NotNull androidx.compose.foundation.lazy.grid.AbstractC2129y r41, @org.jetbrains.annotations.NotNull androidx.compose.foundation.lazy.grid.AbstractC2127w r42, int r43, int r44, int r45, int r46, int r47, int r48, float r49, long r50, boolean r52, androidx.compose.foundation.layout.C2008g.m r53, androidx.compose.foundation.layout.C2008g.e r54, boolean r55, @org.jetbrains.annotations.NotNull p396l2.InterfaceC42755d r56, @org.jetbrains.annotations.NotNull androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator<androidx.compose.foundation.lazy.grid.C2126v> r57, int r58, @org.jetbrains.annotations.NotNull java.util.List<java.lang.Integer> r59, @org.jetbrains.annotations.NotNull xv3.InterfaceC84103o0 r60, @org.jetbrains.annotations.NotNull kotlin.InterfaceC53449i1<kotlin.Unit> r61, @org.jetbrains.annotations.NotNull androidx.compose.p019ui.graphics.InterfaceC3241x0 r62, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super java.lang.Integer, ? extends java.util.List<kotlin.Pair<java.lang.Integer, p396l2.C42753b>>> r63, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function3<? super java.lang.Integer, ? super java.lang.Integer, ? super kotlin.jvm.functions.Function1<? super androidx.compose.p019ui.layout.AbstractC3298c1.a, kotlin.Unit>, ? extends androidx.compose.p019ui.layout.InterfaceC3324l0> r64) {
        /*
            Method dump skipped, instructions count: 1082
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.lazy.grid.C2124t.m7921d(int, androidx.compose.foundation.lazy.grid.y, androidx.compose.foundation.lazy.grid.w, int, int, int, int, int, int, float, long, boolean, androidx.compose.foundation.layout.g$m, androidx.compose.foundation.layout.g$e, boolean, l2.d, androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator, int, java.util.List, xv3.o0, n0.i1, androidx.compose.ui.graphics.x0, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function3):androidx.compose.foundation.lazy.grid.u");
    }

    /* compiled from: LazyGridMeasure.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/layout/c1$a;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/c1$a;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.lazy.grid.t$a */
    public static final class a extends Lambda implements Function1<AbstractC3298c1.a, Unit> {

        /* renamed from: d */
        public static final a f10640d = new a();

        public a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AbstractC3298c1.a aVar) {
            m7922a(aVar);
            return Unit.f159932a;
        }

        /* renamed from: a */
        public final void m7922a(@NotNull AbstractC3298c1.a aVar) {
        }
    }
}
