package androidx.compose.foundation.lazy.staggeredgrid;

import androidx.compose.foundation.lazy.layout.C2182q0;
import androidx.compose.foundation.lazy.layout.InterfaceC2195x;
import androidx.compose.p019ui.graphics.InterfaceC3241x0;
import androidx.compose.p019ui.layout.AbstractC3298c1;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import xv3.InterfaceC84103o0;

/* compiled from: LazyStaggeredGridMeasure.kt */
@Metadata(m122959d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\u001a\u008c\u0001\u0010\u001a\u001a\u00020\u0019*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0001ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u001b\u001a3\u0010\"\u001a\u00020\u0019*\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u001e2\u0006\u0010!\u001a\u00020\fH\u0003¢\u0006\u0004\b\"\u0010#\u001a=\u0010*\u001a\b\u0012\u0004\u0012\u00020&0\u0003*\u00020\u001c2\u0012\u0010'\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020&0%0$2\u0006\u0010(\u001a\u00020\u001e2\u0006\u0010)\u001a\u00020\u0004H\u0002¢\u0006\u0004\b*\u0010+\u001a\u001b\u0010.\u001a\u00020-*\u00020\u001e2\u0006\u0010,\u001a\u00020\u0004H\u0002¢\u0006\u0004\b.\u0010/\u001a\u001e\u00102\u001a\u00020\u0004*\u00020\u001e2\u0006\u00101\u001a\u000200H\u0002ø\u0001\u0000¢\u0006\u0004\b2\u00103\u001a\u001d\u00105\u001a\u00020\u0004*\u00020\u001e2\b\b\u0002\u00104\u001a\u00020\u0004H\u0000¢\u0006\u0004\b5\u00106\u001a\u0013\u00107\u001a\u00020\u0004*\u00020\u001eH\u0002¢\u0006\u0004\b7\u00108\u001a#\u0010;\u001a\u00020-*\u00020\u001c2\u0006\u00109\u001a\u00020\u001e2\u0006\u0010:\u001a\u00020\u0004H\u0002¢\u0006\u0004\b;\u0010<\u001a#\u0010?\u001a\u00020\u0004*\u00020\u001c2\u0006\u0010=\u001a\u00020\u00042\u0006\u0010>\u001a\u00020\u0004H\u0002¢\u0006\u0004\b?\u0010@\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006A"}, m122960d2 = {"Landroidx/compose/foundation/lazy/layout/x;", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridState;", "state", "", "", "pinnedItems", "Landroidx/compose/foundation/lazy/staggeredgrid/j;", "itemProvider", "Landroidx/compose/foundation/lazy/staggeredgrid/c0;", "resolvedSlots", "Ll2/b;", "constraints", "", "isVertical", "reverseLayout", "Ll2/n;", "contentOffset", "mainAxisAvailableSize", "mainAxisSpacing", "beforeContentPadding", "afterContentPadding", "Lxv3/o0;", "coroutineScope", "Landroidx/compose/ui/graphics/x0;", "graphicsContext", "Landroidx/compose/foundation/lazy/staggeredgrid/v;", "k", "(Landroidx/compose/foundation/lazy/layout/x;Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridState;Ljava/util/List;Landroidx/compose/foundation/lazy/staggeredgrid/j;Landroidx/compose/foundation/lazy/staggeredgrid/c0;JZZJIIIILxv3/o0;Landroidx/compose/ui/graphics/x0;)Landroidx/compose/foundation/lazy/staggeredgrid/v;", "Landroidx/compose/foundation/lazy/staggeredgrid/r;", "initialScrollDelta", "", "initialItemIndices", "initialItemOffsets", "canRestartMeasure", "h", "(Landroidx/compose/foundation/lazy/staggeredgrid/r;I[I[IZ)Landroidx/compose/foundation/lazy/staggeredgrid/v;", "", "Lkotlin/collections/ArrayDeque;", "Landroidx/compose/foundation/lazy/staggeredgrid/x;", "measuredItems", "itemScrollOffsets", "mainAxisLayoutSize", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/foundation/lazy/staggeredgrid/r;[Lkotlin/collections/ArrayDeque;[II)Ljava/util/List;", "delta", "", "l", "([II)V", "Landroidx/compose/foundation/lazy/staggeredgrid/f0;", "indexRange", "g", "([IJ)I", "minBound", "e", "([II)I", "d", "([I)I", "indices", "itemCount", "b", "(Landroidx/compose/foundation/lazy/staggeredgrid/r;[II)V", "item", "lane", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/foundation/lazy/staggeredgrid/r;II)I", "foundation_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.lazy.staggeredgrid.s */
/* loaded from: classes.dex */
public final class C2240s {

    /* compiled from: LazyStaggeredGridMeasure.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/layout/c1$a;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/c1$a;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.lazy.staggeredgrid.s$b */
    public static final class b extends Lambda implements Function1<AbstractC3298c1.a, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<C2245x> f11216d;

        /* renamed from: e */
        public final /* synthetic */ C2239r f11217e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(List<C2245x> list, C2239r c2239r) {
            super(1);
            this.f11216d = list;
            this.f11217e = c2239r;
        }

        /* renamed from: a */
        public final void m8386a(@NotNull AbstractC3298c1.a aVar) {
            List<C2245x> list = this.f11216d;
            C2239r c2239r = this.f11217e;
            int size = list.size();
            for (int i14 = 0; i14 < size; i14++) {
                list.get(i14).m8417r(aVar, c2239r);
            }
            C2182q0.m8179a(this.f11217e.getState().m8284w());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AbstractC3298c1.a aVar) {
            m8386a(aVar);
            return Unit.f159932a;
        }
    }

    /* renamed from: a */
    public static final List<C2245x> m8373a(C2239r c2239r, ArrayDeque<C2245x>[] arrayDequeArr, int[] iArr, int i14) {
        int size = 0;
        for (ArrayDeque<C2245x> arrayDeque : arrayDequeArr) {
            size += arrayDeque.size();
        }
        ArrayList arrayList = new ArrayList(size);
        while (true) {
            for (ArrayDeque<C2245x> arrayDeque2 : arrayDequeArr) {
                if (!arrayDeque2.isEmpty()) {
                    int length = arrayDequeArr.length;
                    int i15 = -1;
                    int i16 = Integer.MAX_VALUE;
                    for (int i17 = 0; i17 < length; i17++) {
                        C2245x c2245xM123131s = arrayDequeArr[i17].m123131s();
                        int index = c2245xM123131s != null ? c2245xM123131s.getIndex() : Integer.MAX_VALUE;
                        if (i16 > index) {
                            i15 = i17;
                            i16 = index;
                        }
                    }
                    C2245x c2245xRemoveFirst = arrayDequeArr[i15].removeFirst();
                    if (c2245xRemoveFirst.getLane() == i15) {
                        long jM8308a = C2225f0.m8308a(c2245xRemoveFirst.getLane(), c2245xRemoveFirst.getSpan());
                        int iM8379g = m8379g(iArr, jM8308a);
                        c2245xRemoveFirst.m8418s(iM8379g, c2239r.getResolvedSlots().getPositions()[i15], i14);
                        arrayList.add(c2245xRemoveFirst);
                        int i18 = (int) (jM8308a & 4294967295L);
                        for (int i19 = (int) (jM8308a >> 32); i19 < i18; i19++) {
                            iArr[i19] = c2245xRemoveFirst.getMainAxisSizeWithSpacings() + iM8379g;
                        }
                    }
                }
            }
            return arrayList;
        }
    }

    /* renamed from: b */
    public static final void m8374b(C2239r c2239r, int[] iArr, int i14) {
        int length = iArr.length - 1;
        if (length < 0) {
            return;
        }
        while (true) {
            int i15 = length - 1;
            while (true) {
                if (iArr[length] < i14 && c2239r.getLaneInfo().m8328a(iArr[length], length)) {
                    break;
                } else {
                    iArr[length] = m8375c(c2239r, iArr[length], length);
                }
            }
            if (iArr[length] >= 0 && !c2239r.m8370s(c2239r.getItemProvider(), iArr[length])) {
                c2239r.getLaneInfo().m8338l(iArr[length], length);
            }
            if (i15 < 0) {
                return;
            } else {
                length = i15;
            }
        }
    }

    /* renamed from: c */
    public static final int m8375c(C2239r c2239r, int i14, int i15) {
        return c2239r.getLaneInfo().m8332f(i14, i15);
    }

    /* renamed from: d */
    public static final int m8376d(int[] iArr) {
        int length = iArr.length;
        int i14 = -1;
        int i15 = Integer.MIN_VALUE;
        for (int i16 = 0; i16 < length; i16++) {
            int i17 = iArr[i16];
            if (i15 < i17) {
                i14 = i16;
                i15 = i17;
            }
        }
        return i14;
    }

    /* renamed from: e */
    public static final int m8377e(@NotNull int[] iArr, int i14) {
        int length = iArr.length;
        int i15 = -1;
        int i16 = Integer.MAX_VALUE;
        for (int i17 = 0; i17 < length; i17++) {
            int i18 = i14 + 1;
            int i19 = iArr[i17];
            if (i18 <= i19 && i19 < i16) {
                i15 = i17;
                i16 = i19;
            }
        }
        return i15;
    }

    /* renamed from: f */
    public static /* synthetic */ int m8378f(int[] iArr, int i14, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            i14 = Integer.MIN_VALUE;
        }
        return m8377e(iArr, i14);
    }

    /* renamed from: g */
    public static final int m8379g(int[] iArr, long j14) {
        int i14 = (int) (j14 & 4294967295L);
        int iMax = Integer.MIN_VALUE;
        for (int i15 = (int) (j14 >> 32); i15 < i14; i15++) {
            iMax = Math.max(iMax, iArr[i15]);
        }
        return iMax;
    }

    /* JADX WARN: Code restructure failed: missing block: B:145:0x02ec, code lost:
    
        r3 = m8378f(r8, 0, 1, null);
        r4 = m8376d(r29);
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x02f7, code lost:
    
        if (r3 == r4) goto L151;
     */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x02fd, code lost:
    
        if (r8[r3] != r8[r4]) goto L150;
     */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x02ff, code lost:
    
        r3 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x0301, code lost:
    
        r0 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:151:0x0302, code lost:
    
        r4 = r29[r3];
     */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x0305, code lost:
    
        if (r4 != (-1)) goto L154;
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x0307, code lost:
    
        r4 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x0308, code lost:
    
        r15 = r45;
        r4 = m8375c(r15, r4, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x030e, code lost:
    
        if (r4 >= 0) goto L173;
     */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x0310, code lost:
    
        r9 = r29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x0312, code lost:
    
        if (r0 != false) goto L162;
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x0318, code lost:
    
        if (m8382j(r9, r15, r8, r3) == false) goto L161;
     */
    /* JADX WARN: Code restructure failed: missing block: B:161:0x031b, code lost:
    
        r6 = r28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:162:0x031e, code lost:
    
        if (r49 == false) goto L161;
     */
    /* JADX WARN: Code restructure failed: missing block: B:163:0x0320, code lost:
    
        r15.getLaneInfo().m8336j();
        r0 = r9.length;
        r1 = new int[r0];
        r2 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:164:0x032b, code lost:
    
        if (r2 >= r0) goto L454;
     */
    /* JADX WARN: Code restructure failed: missing block: B:165:0x032d, code lost:
    
        r1[r2] = -1;
        r2 = r2 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:166:0x0334, code lost:
    
        r0 = r8.length;
        r2 = new int[r0];
        r4 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:167:0x0338, code lost:
    
        if (r4 >= r0) goto L455;
     */
    /* JADX WARN: Code restructure failed: missing block: B:168:0x033a, code lost:
    
        r2[r4] = r8[r3];
        r4 = r4 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:170:0x0348, code lost:
    
        return m8380h(r15, r28, r1, r2, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:171:0x0349, code lost:
    
        r47 = r1;
        r29 = r2;
        r25 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:173:0x0353, code lost:
    
        r6 = r28;
        r9 = r29;
        r14 = r0;
        r47 = r1;
        r0 = r15.m8368q(r15.getItemProvider(), r4, r3);
        r3 = r15.getLaneInfo();
        r25 = r11;
        r10 = (int) (r0 & 4294967295L);
        r28 = r12;
        r11 = (int) (r0 >> 32);
        r12 = r10 - r11;
        r29 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:174:0x0375, code lost:
    
        if (r12 == 1) goto L176;
     */
    /* JADX WARN: Code restructure failed: missing block: B:175:0x0377, code lost:
    
        r2 = -2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:176:0x0379, code lost:
    
        r2 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:177:0x037a, code lost:
    
        r3.m8338l(r4, r2);
        r2 = r15.getMeasuredItemProvider().m8397e(r4, r0);
        r0 = m8379g(r8, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:178:0x038a, code lost:
    
        if (r12 == 1) goto L180;
     */
    /* JADX WARN: Code restructure failed: missing block: B:179:0x038c, code lost:
    
        r1 = r15.getLaneInfo().m8333g(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:180:0x0395, code lost:
    
        r1 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:181:0x0396, code lost:
    
        if (r11 >= r10) goto L450;
     */
    /* JADX WARN: Code restructure failed: missing block: B:183:0x039a, code lost:
    
        if (r8[r11] == r0) goto L185;
     */
    /* JADX WARN: Code restructure failed: missing block: B:184:0x039c, code lost:
    
        r14 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:185:0x039d, code lost:
    
        r27[r11].addFirst(r2);
        r9[r11] = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:186:0x03a4, code lost:
    
        if (r1 != null) goto L188;
     */
    /* JADX WARN: Code restructure failed: missing block: B:187:0x03a6, code lost:
    
        r3 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:188:0x03a8, code lost:
    
        r3 = r1[r11];
     */
    /* JADX WARN: Code restructure failed: missing block: B:189:0x03aa, code lost:
    
        r8[r11] = (r2.getMainAxisSizeWithSpacings() + r0) + r3;
        r11 = r11 + 1;
     */
    /* JADX WARN: Removed duplicated region for block: B:301:0x060b  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x0639  */
    /* JADX WARN: Removed duplicated region for block: B:350:0x0748  */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final androidx.compose.foundation.lazy.staggeredgrid.C2243v m8380h(androidx.compose.foundation.lazy.staggeredgrid.C2239r r45, int r46, int[] r47, int[] r48, boolean r49) {
        /*
            Method dump skipped, instructions count: 2317
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.lazy.staggeredgrid.C2240s.m8380h(androidx.compose.foundation.lazy.staggeredgrid.r, int, int[], int[], boolean):androidx.compose.foundation.lazy.staggeredgrid.v");
    }

    /* renamed from: i */
    public static final boolean m8381i(int[] iArr, int[] iArr2, C2239r c2239r) {
        int length = iArr.length;
        for (int i14 = 0; i14 < length; i14++) {
            int i15 = iArr[i14];
            if (iArr2[i14] < Math.max(-c2239r.getMainAxisSpacing(), 0) && i15 > 0) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: j */
    public static final boolean m8382j(int[] iArr, C2239r c2239r, int[] iArr2, int i14) {
        int length = iArr.length;
        for (int i15 = 0; i15 < length; i15++) {
            if (m8375c(c2239r, iArr[i15], i15) == -1 && iArr2[i15] != iArr2[i14]) {
                return true;
            }
        }
        int length2 = iArr.length;
        for (int i16 = 0; i16 < length2; i16++) {
            if (m8375c(c2239r, iArr[i16], i16) != -1 && iArr2[i16] >= iArr2[i14]) {
                return true;
            }
        }
        int iM8334h = c2239r.getLaneInfo().m8334h(0);
        return (iM8334h == 0 || iM8334h == -1 || iM8334h == -2) ? false : true;
    }

    @NotNull
    /* renamed from: k */
    public static final C2243v m8383k(@NotNull InterfaceC2195x interfaceC2195x, @NotNull LazyStaggeredGridState lazyStaggeredGridState, @NotNull List<Integer> list, @NotNull InterfaceC2231j interfaceC2231j, @NotNull C2219c0 c2219c0, long j14, boolean z14, boolean z15, long j15, int i14, int i15, int i16, int i17, @NotNull InterfaceC84103o0 interfaceC84103o0, @NotNull InterfaceC3241x0 interfaceC3241x0) {
        int iM8379g;
        C2239r c2239r = new C2239r(lazyStaggeredGridState, list, interfaceC2231j, c2219c0, j14, z14, interfaceC2195x, i14, j15, i16, i17, z15, i15, interfaceC84103o0, interfaceC3241x0, null);
        int[] iArrM8267K = lazyStaggeredGridState.m8267K(interfaceC2231j, lazyStaggeredGridState.getScrollPosition().getIndices());
        int[] scrollOffsets = lazyStaggeredGridState.getScrollPosition().getScrollOffsets();
        if (iArrM8267K.length != c2239r.getLaneCount()) {
            c2239r.getLaneInfo().m8336j();
            int laneCount = c2239r.getLaneCount();
            int[] iArr = new int[laneCount];
            int i18 = 0;
            while (i18 < laneCount) {
                if (i18 >= iArrM8267K.length || (iM8379g = iArrM8267K[i18]) == -1) {
                    iM8379g = i18 == 0 ? 0 : m8379g(iArr, C2225f0.m8308a(0, i18)) + 1;
                }
                iArr[i18] = iM8379g;
                c2239r.getLaneInfo().m8338l(iArr[i18], i18);
                i18++;
            }
            iArrM8267K = iArr;
        }
        if (scrollOffsets.length != c2239r.getLaneCount()) {
            int laneCount2 = c2239r.getLaneCount();
            int[] iArr2 = new int[laneCount2];
            int i19 = 0;
            while (i19 < laneCount2) {
                iArr2[i19] = i19 < scrollOffsets.length ? scrollOffsets[i19] : i19 == 0 ? 0 : iArr2[i19 - 1];
                i19++;
            }
            scrollOffsets = iArr2;
        }
        return m8380h(c2239r, Math.round(lazyStaggeredGridState.getScrollToBeConsumed()), iArrM8267K, scrollOffsets, true);
    }

    /* renamed from: l */
    public static final void m8384l(int[] iArr, int i14) {
        int length = iArr.length;
        for (int i15 = 0; i15 < length; i15++) {
            iArr[i15] = iArr[i15] + i14;
        }
    }

    /* compiled from: LazyStaggeredGridMeasure.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/layout/c1$a;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/c1$a;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.lazy.staggeredgrid.s$a */
    public static final class a extends Lambda implements Function1<AbstractC3298c1.a, Unit> {

        /* renamed from: d */
        public static final a f11215d = new a();

        public a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AbstractC3298c1.a aVar) {
            m8385a(aVar);
            return Unit.f159932a;
        }

        /* renamed from: a */
        public final void m8385a(@NotNull AbstractC3298c1.a aVar) {
        }
    }
}
