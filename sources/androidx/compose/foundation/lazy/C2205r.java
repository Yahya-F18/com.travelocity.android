package androidx.compose.foundation.lazy;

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
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import kotlin.ranges.IntProgression;
import org.jetbrains.annotations.NotNull;
import p396l2.EnumC42771t;
import p396l2.InterfaceC42755d;

/* compiled from: LazyListMeasure.kt */
@Metadata(m122959d1 = {"\u0000\u0088\u0001\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0013\u001a£\u0002\u00100\u001a\u00020/2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00000\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u00172\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\u0006\u0010\u001c\u001a\u00020\u00002\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00000\u00102\u0006\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020\u000e2\b\u0010!\u001a\u0004\u0018\u00010 2\u0006\u0010#\u001a\u00020\"2\u0006\u0010%\u001a\u00020$2\u0006\u0010'\u001a\u00020&2/\u0010.\u001a+\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u0000\u0012\u0015\u0012\u0013\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020+0)¢\u0006\u0002\b,\u0012\u0004\u0012\u00020-0(H\u0000ø\u0001\u0000¢\u0006\u0004\b0\u00101\u001ac\u00106\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00102\f\u00103\u001a\b\u0012\u0004\u0012\u00020\u001a022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u001c\u001a\u00020\u00002\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00000\u00102\u0006\u00104\u001a\u00020\n2\u0006\u0010\u001f\u001a\u00020\u000e2\b\u00105\u001a\u0004\u0018\u00010 H\u0002¢\u0006\u0004\b6\u00107\u001a;\u00109\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00102\u0006\u00108\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u00002\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00000\u0010H\u0002¢\u0006\u0004\b9\u0010:\u001a\u0093\u0001\u0010C\u001a\b\u0012\u0004\u0012\u00020\u001a022\f\u0010;\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00102\f\u0010<\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00102\f\u0010=\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00102\u0006\u0010>\u001a\u00020\u00002\u0006\u0010?\u001a\u00020\u00002\u0006\u0010@\u001a\u00020\u00002\u0006\u0010A\u001a\u00020\u00002\u0006\u0010B\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\bC\u0010D\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006E"}, m122960d2 = {"", "itemsCount", "Landroidx/compose/foundation/lazy/t;", "measuredItemProvider", "mainAxisAvailableSize", "beforeContentPadding", "afterContentPadding", "spaceBetweenItems", "firstVisibleItemIndex", "firstVisibleItemScrollOffset", "", "scrollToBeConsumed", "Ll2/b;", "constraints", "", "isVertical", "", "headerIndexes", "Landroidx/compose/foundation/layout/g$m;", "verticalArrangement", "Landroidx/compose/foundation/layout/g$e;", "horizontalArrangement", "reverseLayout", "Ll2/d;", "density", "Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator;", "Landroidx/compose/foundation/lazy/s;", "itemAnimator", "beyondBoundsItemCount", "pinnedItems", "hasLookaheadPassOccurred", "isLookingAhead", "Landroidx/compose/foundation/lazy/q;", "postLookaheadLayoutInfo", "Lxv3/o0;", "coroutineScope", "Landroidx/compose/foundation/lazy/layout/q0;", "placementScopeInvalidator", "Landroidx/compose/ui/graphics/x0;", "graphicsContext", "Lkotlin/Function3;", "Lkotlin/Function1;", "Landroidx/compose/ui/layout/c1$a;", "", "Lkotlin/ExtensionFunctionType;", "Landroidx/compose/ui/layout/l0;", "layout", "Landroidx/compose/foundation/lazy/LazyListMeasureResult;", "e", "(ILandroidx/compose/foundation/lazy/t;IIIIIIFJZLjava/util/List;Landroidx/compose/foundation/layout/g$m;Landroidx/compose/foundation/layout/g$e;ZLl2/d;Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator;ILjava/util/List;ZZLandroidx/compose/foundation/lazy/q;Lxv3/o0;Ln0/i1;Landroidx/compose/ui/graphics/x0;Lkotlin/jvm/functions/Function3;)Landroidx/compose/foundation/lazy/LazyListMeasureResult;", "", "visibleItems", "consumedScroll", "lastPostLookaheadLayoutInfo", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/util/List;Landroidx/compose/foundation/lazy/t;IILjava/util/List;FZLandroidx/compose/foundation/lazy/q;)Ljava/util/List;", "currentFirstItemIndex", "d", "(ILandroidx/compose/foundation/lazy/t;ILjava/util/List;)Ljava/util/List;", "items", "extraItemsBefore", "extraItemsAfter", "layoutWidth", "layoutHeight", "finalMainAxisOffset", "maxOffset", "itemsScrollOffset", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/List;Ljava/util/List;Ljava/util/List;IIIIIZLandroidx/compose/foundation/layout/g$m;Landroidx/compose/foundation/layout/g$e;ZLl2/d;)Ljava/util/List;", "foundation_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.lazy.r */
/* loaded from: classes.dex */
public final class C2205r {

    /* compiled from: LazyListMeasure.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/layout/c1$a;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/c1$a;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.lazy.r$b */
    public static final class b extends Lambda implements Function1<AbstractC3298c1.a, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<C2206s> f11058d;

        /* renamed from: e */
        public final /* synthetic */ C2206s f11059e;

        /* renamed from: f */
        public final /* synthetic */ boolean f11060f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC53449i1<Unit> f11061g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(List<C2206s> list, C2206s c2206s, boolean z14, InterfaceC53449i1<Unit> interfaceC53449i1) {
            super(1);
            this.f11058d = list;
            this.f11059e = c2206s;
            this.f11060f = z14;
            this.f11061g = interfaceC53449i1;
        }

        /* renamed from: a */
        public final void m8243a(@NotNull AbstractC3298c1.a aVar) {
            List<C2206s> list = this.f11058d;
            C2206s c2206s = this.f11059e;
            boolean z14 = this.f11060f;
            int size = list.size();
            for (int i14 = 0; i14 < size; i14++) {
                C2206s c2206s2 = list.get(i14);
                if (c2206s2 != c2206s) {
                    c2206s2.m8249p(aVar, z14);
                }
            }
            C2206s c2206s3 = this.f11059e;
            if (c2206s3 != null) {
                c2206s3.m8249p(aVar, this.f11060f);
            }
            C2182q0.m8179a(this.f11061g);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AbstractC3298c1.a aVar) {
            m8243a(aVar);
            return Unit.f159932a;
        }
    }

    /* renamed from: a */
    public static final List<C2206s> m8237a(List<C2206s> list, List<C2206s> list2, List<C2206s> list3, int i14, int i15, int i16, int i17, int i18, boolean z14, C2008g.m mVar, C2008g.e eVar, boolean z15, InterfaceC42755d interfaceC42755d) {
        int i19 = z14 ? i15 : i14;
        boolean z16 = i16 < Math.min(i19, i17);
        if (z16 && i18 != 0) {
            throw new IllegalStateException("non-zero itemsScrollOffset");
        }
        ArrayList arrayList = new ArrayList(list.size() + list2.size() + list3.size());
        if (!z16) {
            int size = list2.size();
            int mainAxisSizeWithSpacings = i18;
            for (int i24 = 0; i24 < size; i24++) {
                C2206s c2206s = list2.get(i24);
                mainAxisSizeWithSpacings -= c2206s.getMainAxisSizeWithSpacings();
                c2206s.m8250q(mainAxisSizeWithSpacings, i14, i15);
                arrayList.add(c2206s);
            }
            int size2 = list.size();
            int mainAxisSizeWithSpacings2 = i18;
            for (int i25 = 0; i25 < size2; i25++) {
                C2206s c2206s2 = list.get(i25);
                c2206s2.m8250q(mainAxisSizeWithSpacings2, i14, i15);
                arrayList.add(c2206s2);
                mainAxisSizeWithSpacings2 += c2206s2.getMainAxisSizeWithSpacings();
            }
            int size3 = list3.size();
            for (int i26 = 0; i26 < size3; i26++) {
                C2206s c2206s3 = list3.get(i26);
                c2206s3.m8250q(mainAxisSizeWithSpacings2, i14, i15);
                arrayList.add(c2206s3);
                mainAxisSizeWithSpacings2 += c2206s3.getMainAxisSizeWithSpacings();
            }
        } else {
            if (!list2.isEmpty() || !list3.isEmpty()) {
                throw new IllegalArgumentException("no extra items");
            }
            int size4 = list.size();
            int[] iArr = new int[size4];
            for (int i27 = 0; i27 < size4; i27++) {
                iArr[i27] = list.get(m8238b(i27, z15, size4)).getSize();
            }
            int[] iArr2 = new int[size4];
            for (int i28 = 0; i28 < size4; i28++) {
                iArr2[i28] = 0;
            }
            if (z14) {
                if (mVar == null) {
                    throw new IllegalArgumentException("null verticalArrangement when isVertical == true");
                }
                mVar.mo7443c(interfaceC42755d, i19, iArr, iArr2);
            } else {
                if (eVar == null) {
                    throw new IllegalArgumentException("null horizontalArrangement when isVertical == false");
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
                    int size5 = iArr2[first];
                    C2206s c2206s4 = list.get(m8238b(first, z15, size4));
                    if (z15) {
                        size5 = (i19 - size5) - c2206s4.getSize();
                    }
                    c2206s4.m8250q(size5, i14, i15);
                    arrayList.add(c2206s4);
                    if (first == last) {
                        break;
                    }
                    first += step;
                }
            }
        }
        return arrayList;
    }

    /* renamed from: b */
    public static final int m8238b(int i14, boolean z14, int i15) {
        return !z14 ? i14 : (i15 - i14) - 1;
    }

    /* renamed from: c */
    public static final List<C2206s> m8239c(List<C2206s> list, AbstractC2248t abstractC2248t, int i14, int i15, List<Integer> list2, float f14, boolean z14, InterfaceC2204q interfaceC2204q) {
        ArrayList arrayList;
        InterfaceC2135l interfaceC2135l;
        C2206s c2206s;
        C2206s c2206s2;
        int mainAxisSizeWithSpacings;
        C2206s c2206s3;
        int index;
        int iMin;
        C2206s c2206s4;
        C2206s c2206s5;
        int i16 = i14 - 1;
        int iMin2 = Math.min(((C2206s) CollectionsKt.m123304G0(list)).getIndex() + i15, i16);
        int index2 = ((C2206s) CollectionsKt.m123304G0(list)).getIndex() + 1;
        if (index2 <= iMin2) {
            int i17 = index2;
            arrayList = null;
            while (true) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(AbstractC2248t.m8437e(abstractC2248t, i17, 0L, 2, null));
                if (i17 == iMin2) {
                    break;
                }
                i17++;
            }
        } else {
            arrayList = null;
        }
        if (z14 && interfaceC2204q != null && !interfaceC2204q.mo7673h().isEmpty()) {
            List<InterfaceC2135l> listMo7673h = interfaceC2204q.mo7673h();
            int size = listMo7673h.size();
            while (true) {
                size--;
                if (-1 >= size) {
                    interfaceC2135l = null;
                    break;
                }
                if (listMo7673h.get(size).getIndex() > iMin2 && (size == 0 || listMo7673h.get(size - 1).getIndex() <= iMin2)) {
                    break;
                }
            }
            interfaceC2135l = listMo7673h.get(size);
            InterfaceC2135l interfaceC2135l2 = (InterfaceC2135l) CollectionsKt.m123304G0(interfaceC2204q.mo7673h());
            if (interfaceC2135l != null && (index = interfaceC2135l.getIndex()) <= (iMin = Math.min(interfaceC2135l2.getIndex(), i16))) {
                int i18 = index;
                while (true) {
                    if (arrayList != null) {
                        int size2 = arrayList.size();
                        int i19 = 0;
                        while (true) {
                            if (i19 >= size2) {
                                c2206s5 = null;
                                break;
                            }
                            c2206s5 = arrayList.get(i19);
                            if (c2206s5.getIndex() == i18) {
                                break;
                            }
                            i19++;
                        }
                        c2206s4 = c2206s5;
                    } else {
                        c2206s4 = null;
                    }
                    if (c2206s4 == null) {
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        arrayList.add(AbstractC2248t.m8437e(abstractC2248t, i18, 0L, 2, null));
                    }
                    if (i18 == iMin) {
                        break;
                    }
                    i18++;
                }
            }
            float viewportEndOffset = ((interfaceC2204q.getViewportEndOffset() - interfaceC2135l2.getOffset()) - interfaceC2135l2.getSize()) - f14;
            if (viewportEndOffset > 0.0f) {
                int index3 = interfaceC2135l2.getIndex() + 1;
                int i24 = 0;
                while (index3 < i14 && i24 < viewportEndOffset) {
                    if (index3 <= iMin2) {
                        int size3 = list.size();
                        int i25 = 0;
                        while (true) {
                            if (i25 >= size3) {
                                c2206s3 = null;
                                break;
                            }
                            c2206s3 = list.get(i25);
                            if (c2206s3.getIndex() == index3) {
                                break;
                            }
                            i25++;
                        }
                        c2206s = c2206s3;
                    } else if (arrayList != null) {
                        int size4 = arrayList.size();
                        int i26 = 0;
                        while (true) {
                            if (i26 >= size4) {
                                c2206s2 = null;
                                break;
                            }
                            c2206s2 = arrayList.get(i26);
                            if (c2206s2.getIndex() == index3) {
                                break;
                            }
                            i26++;
                        }
                        c2206s = c2206s2;
                    } else {
                        c2206s = null;
                    }
                    if (c2206s != null) {
                        index3++;
                        mainAxisSizeWithSpacings = c2206s.getMainAxisSizeWithSpacings();
                    } else {
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        arrayList.add(AbstractC2248t.m8437e(abstractC2248t, index3, 0L, 2, null));
                        index3++;
                        mainAxisSizeWithSpacings = ((C2206s) CollectionsKt.m123304G0(arrayList)).getMainAxisSizeWithSpacings();
                    }
                    i24 += mainAxisSizeWithSpacings;
                }
            }
        }
        if (arrayList != null && ((C2206s) CollectionsKt.m123304G0(arrayList)).getIndex() > iMin2) {
            iMin2 = ((C2206s) CollectionsKt.m123304G0(arrayList)).getIndex();
        }
        int size5 = list2.size();
        for (int i27 = 0; i27 < size5; i27++) {
            int iIntValue = list2.get(i27).intValue();
            if (iIntValue > iMin2) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(AbstractC2248t.m8437e(abstractC2248t, iIntValue, 0L, 2, null));
            }
        }
        return arrayList == null ? C41063f.m123527n() : arrayList;
    }

    /* renamed from: d */
    public static final List<C2206s> m8240d(int i14, AbstractC2248t abstractC2248t, int i15, List<Integer> list) {
        AbstractC2248t abstractC2248t2;
        int iMax = Math.max(0, i14 - i15);
        int i16 = i14 - 1;
        ArrayList arrayList = null;
        if (iMax <= i16) {
            int i17 = i16;
            while (true) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                abstractC2248t2 = abstractC2248t;
                arrayList.add(AbstractC2248t.m8437e(abstractC2248t2, i17, 0L, 2, null));
                if (i17 == iMax) {
                    break;
                }
                i17--;
                abstractC2248t = abstractC2248t2;
            }
        } else {
            abstractC2248t2 = abstractC2248t;
        }
        int size = list.size() - 1;
        if (size >= 0) {
            while (true) {
                int i18 = size - 1;
                int iIntValue = list.get(size).intValue();
                if (iIntValue < iMax) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(AbstractC2248t.m8437e(abstractC2248t2, iIntValue, 0L, 2, null));
                }
                if (i18 < 0) {
                    break;
                }
                size = i18;
            }
        }
        return arrayList == null ? C41063f.m123527n() : arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:133:0x0375  */
    @org.jetbrains.annotations.NotNull
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final androidx.compose.foundation.lazy.LazyListMeasureResult m8241e(int r39, @org.jetbrains.annotations.NotNull androidx.compose.foundation.lazy.AbstractC2248t r40, int r41, int r42, int r43, int r44, int r45, int r46, float r47, long r48, boolean r50, @org.jetbrains.annotations.NotNull java.util.List<java.lang.Integer> r51, androidx.compose.foundation.layout.C2008g.m r52, androidx.compose.foundation.layout.C2008g.e r53, boolean r54, @org.jetbrains.annotations.NotNull p396l2.InterfaceC42755d r55, @org.jetbrains.annotations.NotNull androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator<androidx.compose.foundation.lazy.C2206s> r56, int r57, @org.jetbrains.annotations.NotNull java.util.List<java.lang.Integer> r58, boolean r59, boolean r60, androidx.compose.foundation.lazy.InterfaceC2204q r61, @org.jetbrains.annotations.NotNull xv3.InterfaceC84103o0 r62, @org.jetbrains.annotations.NotNull kotlin.InterfaceC53449i1<kotlin.Unit> r63, @org.jetbrains.annotations.NotNull androidx.compose.p019ui.graphics.InterfaceC3241x0 r64, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function3<? super java.lang.Integer, ? super java.lang.Integer, ? super kotlin.jvm.functions.Function1<? super androidx.compose.p019ui.layout.AbstractC3298c1.a, kotlin.Unit>, ? extends androidx.compose.p019ui.layout.InterfaceC3324l0> r65) {
        /*
            Method dump skipped, instructions count: 1085
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.lazy.C2205r.m8241e(int, androidx.compose.foundation.lazy.t, int, int, int, int, int, int, float, long, boolean, java.util.List, androidx.compose.foundation.layout.g$m, androidx.compose.foundation.layout.g$e, boolean, l2.d, androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator, int, java.util.List, boolean, boolean, androidx.compose.foundation.lazy.q, xv3.o0, n0.i1, androidx.compose.ui.graphics.x0, kotlin.jvm.functions.Function3):androidx.compose.foundation.lazy.LazyListMeasureResult");
    }

    /* compiled from: LazyListMeasure.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/layout/c1$a;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/c1$a;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.lazy.r$a */
    public static final class a extends Lambda implements Function1<AbstractC3298c1.a, Unit> {

        /* renamed from: d */
        public static final a f11057d = new a();

        public a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AbstractC3298c1.a aVar) {
            m8242a(aVar);
            return Unit.f159932a;
        }

        /* renamed from: a */
        public final void m8242a(@NotNull AbstractC3298c1.a aVar) {
        }
    }
}
