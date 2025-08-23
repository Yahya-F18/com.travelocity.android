package androidx.compose.foundation.pager;

import androidx.compose.foundation.gestures.EnumC1906c0;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.lazy.layout.C2182q0;
import androidx.compose.foundation.lazy.layout.InterfaceC2195x;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.layout.AbstractC3298c1;
import androidx.compose.p019ui.layout.InterfaceC3324l0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ListElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import java.util.ArrayList;
import java.util.List;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import kotlin.ranges.IntProgression;
import org.jetbrains.annotations.NotNull;
import p396l2.C42753b;
import p396l2.C42754c;
import p396l2.EnumC42771t;
import p396l2.InterfaceC42755d;
import p794z.C86421l;
import p794z.InterfaceC86420k;
import xv3.InterfaceC84103o0;

/* compiled from: PagerMeasure.kt */
@Metadata(m122959d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0003\u001añ\u0001\u0010)\u001a\u00020(*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00012\u0006\u0010\u0018\u001a\u00020\u00012\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00010\u00192\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001f2/\u0010'\u001a+\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0001\u0012\u0015\u0012\u0013\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020$0\"¢\u0006\u0002\b%\u0012\u0004\u0012\u00020&0!H\u0000ø\u0001\u0000¢\u0006\u0004\b)\u0010*\u001aO\u0010/\u001a\b\u0012\u0004\u0012\u00020-0\u00192\u0006\u0010+\u001a\u00020\u00012\u0006\u0010,\u001a\u00020\u00012\u0006\u0010\u0018\u001a\u00020\u00012\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00010\u00192\u0012\u0010.\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020-0\"H\u0002¢\u0006\u0004\b/\u00100\u001aG\u00102\u001a\b\u0012\u0004\u0012\u00020-0\u00192\u0006\u00101\u001a\u00020\u00012\u0006\u0010\u0018\u001a\u00020\u00012\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00010\u00192\u0012\u0010.\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020-0\"H\u0002¢\u0006\u0004\b2\u00103\u001aO\u00107\u001a\u0004\u0018\u00010-2\u0006\u00104\u001a\u00020\u00012\f\u00105\u001a\b\u0012\u0004\u0012\u00020-0\u00192\u0006\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u00012\u0006\u00106\u001a\u00020\u00012\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b7\u00108\u001aj\u0010=\u001a\u00020-*\u00020\u00002\u0006\u00109\u001a\u00020\u00012\u0006\u0010:\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010<\u001a\u00020;2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u0001H\u0002ø\u0001\u0000¢\u0006\u0004\b=\u0010>\u001a\u0093\u0001\u0010J\u001a\b\u0012\u0004\u0012\u00020-0I*\u00020\u00002\f\u0010?\u001a\b\u0012\u0004\u0012\u00020-0\u00192\f\u0010@\u001a\b\u0012\u0004\u0012\u00020-0\u00192\f\u0010A\u001a\b\u0012\u0004\u0012\u00020-0\u00192\u0006\u0010B\u001a\u00020\u00012\u0006\u0010C\u001a\u00020\u00012\u0006\u0010D\u001a\u00020\u00012\u0006\u0010E\u001a\u00020\u00012\u0006\u0010F\u001a\u00020\u00012\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010H\u001a\u00020G2\u0006\u0010\b\u001a\u00020\u00012\u0006\u0010\u0017\u001a\u00020\u0001H\u0002¢\u0006\u0004\bJ\u0010K\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006L"}, m122960d2 = {"Landroidx/compose/foundation/lazy/layout/x;", "", "pageCount", "Landroidx/compose/foundation/pager/q;", "pagerItemProvider", "mainAxisAvailableSize", "beforeContentPadding", "afterContentPadding", "spaceBetweenPages", "currentPage", "currentPageOffset", "Ll2/b;", "constraints", "Landroidx/compose/foundation/gestures/c0;", ListElement.JSON_PROPERTY_ORIENTATION, "Landroidx/compose/ui/c$c;", "verticalAlignment", "Landroidx/compose/ui/c$b;", "horizontalAlignment", "", "reverseLayout", "Ll2/n;", "visualPageOffset", "pageAvailableSize", "beyondViewportPageCount", "", "pinnedPages", "Lz/k;", "snapPosition", "Landroidx/compose/foundation/lazy/layout/q0;", "placementScopeInvalidator", "Lxv3/o0;", "coroutineScope", "Lkotlin/Function3;", "Lkotlin/Function1;", "Landroidx/compose/ui/layout/c1$a;", "", "Lkotlin/ExtensionFunctionType;", "Landroidx/compose/ui/layout/l0;", "layout", "Landroidx/compose/foundation/pager/t;", "h", "(Landroidx/compose/foundation/lazy/layout/x;ILandroidx/compose/foundation/pager/q;IIIIIIJLandroidx/compose/foundation/gestures/c0;Landroidx/compose/ui/c$c;Landroidx/compose/ui/c$b;ZJIILjava/util/List;Lz/k;Ln0/i1;Lxv3/o0;Lkotlin/jvm/functions/Function3;)Landroidx/compose/foundation/pager/t;", "currentLastPage", "pagesCount", "Landroidx/compose/foundation/pager/d;", "getAndMeasure", "e", "(IIILjava/util/List;Lkotlin/jvm/functions/Function1;)Ljava/util/List;", "currentFirstPage", PhoneLaunchActivity.TAG, "(IILjava/util/List;Lkotlin/jvm/functions/Function1;)Ljava/util/List;", "viewportSize", "visiblePagesInfo", "itemSize", "b", "(ILjava/util/List;IIILz/k;I)Landroidx/compose/foundation/pager/d;", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "childConstraints", "Ll2/t;", "layoutDirection", "g", "(Landroidx/compose/foundation/lazy/layout/x;IJLandroidx/compose/foundation/pager/q;JLandroidx/compose/foundation/gestures/c0;Landroidx/compose/ui/c$b;Landroidx/compose/ui/c$c;Ll2/t;ZI)Landroidx/compose/foundation/pager/d;", "pages", "extraPagesBefore", "extraPagesAfter", "layoutWidth", "layoutHeight", "finalMainAxisOffset", "maxOffset", "pagesScrollOffset", "Ll2/d;", "density", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/foundation/lazy/layout/x;Ljava/util/List;Ljava/util/List;Ljava/util/List;IIIIILandroidx/compose/foundation/gestures/c0;ZLl2/d;II)Ljava/util/List;", "foundation_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.pager.r */
/* loaded from: classes.dex */
public final class C2293r {

    /* compiled from: PagerMeasure.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/layout/c1$a;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/c1$a;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.pager.r$a */
    public static final class a extends Lambda implements Function1<AbstractC3298c1.a, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<C2279d> f11561d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<Unit> f11562e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(List<C2279d> list, InterfaceC53449i1<Unit> interfaceC53449i1) {
            super(1);
            this.f11561d = list;
            this.f11562e = interfaceC53449i1;
        }

        /* renamed from: a */
        public final void m8599a(@NotNull AbstractC3298c1.a aVar) {
            List<C2279d> list = this.f11561d;
            int size = list.size();
            for (int i14 = 0; i14 < size; i14++) {
                list.get(i14).m8557g(aVar);
            }
            C2182q0.m8179a(this.f11562e);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AbstractC3298c1.a aVar) {
            m8599a(aVar);
            return Unit.f159932a;
        }
    }

    /* compiled from: PagerMeasure.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"", "it", "Landroidx/compose/foundation/pager/d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(I)Landroidx/compose/foundation/pager/d;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.pager.r$c */
    public static final class c extends Lambda implements Function1<Integer, C2279d> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC2195x f11564d;

        /* renamed from: e */
        public final /* synthetic */ long f11565e;

        /* renamed from: f */
        public final /* synthetic */ C2292q f11566f;

        /* renamed from: g */
        public final /* synthetic */ long f11567g;

        /* renamed from: h */
        public final /* synthetic */ EnumC1906c0 f11568h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC3070c.b f11569i;

        /* renamed from: j */
        public final /* synthetic */ InterfaceC3070c.c f11570j;

        /* renamed from: k */
        public final /* synthetic */ boolean f11571k;

        /* renamed from: l */
        public final /* synthetic */ int f11572l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(InterfaceC2195x interfaceC2195x, long j14, C2292q c2292q, long j15, EnumC1906c0 enumC1906c0, InterfaceC3070c.b bVar, InterfaceC3070c.c cVar, boolean z14, int i14) {
            super(1);
            this.f11564d = interfaceC2195x;
            this.f11565e = j14;
            this.f11566f = c2292q;
            this.f11567g = j15;
            this.f11568h = enumC1906c0;
            this.f11569i = bVar;
            this.f11570j = cVar;
            this.f11571k = z14;
            this.f11572l = i14;
        }

        @NotNull
        /* renamed from: a */
        public final C2279d m8601a(int i14) {
            InterfaceC2195x interfaceC2195x = this.f11564d;
            return C2293r.m8597g(interfaceC2195x, i14, this.f11565e, this.f11566f, this.f11567g, this.f11568h, this.f11569i, this.f11570j, interfaceC2195x.getLayoutDirection(), this.f11571k, this.f11572l);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ C2279d invoke(Integer num) {
            return m8601a(num.intValue());
        }
    }

    /* compiled from: PagerMeasure.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"", "it", "Landroidx/compose/foundation/pager/d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(I)Landroidx/compose/foundation/pager/d;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.pager.r$d */
    public static final class d extends Lambda implements Function1<Integer, C2279d> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC2195x f11573d;

        /* renamed from: e */
        public final /* synthetic */ long f11574e;

        /* renamed from: f */
        public final /* synthetic */ C2292q f11575f;

        /* renamed from: g */
        public final /* synthetic */ long f11576g;

        /* renamed from: h */
        public final /* synthetic */ EnumC1906c0 f11577h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC3070c.b f11578i;

        /* renamed from: j */
        public final /* synthetic */ InterfaceC3070c.c f11579j;

        /* renamed from: k */
        public final /* synthetic */ boolean f11580k;

        /* renamed from: l */
        public final /* synthetic */ int f11581l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(InterfaceC2195x interfaceC2195x, long j14, C2292q c2292q, long j15, EnumC1906c0 enumC1906c0, InterfaceC3070c.b bVar, InterfaceC3070c.c cVar, boolean z14, int i14) {
            super(1);
            this.f11573d = interfaceC2195x;
            this.f11574e = j14;
            this.f11575f = c2292q;
            this.f11576g = j15;
            this.f11577h = enumC1906c0;
            this.f11578i = bVar;
            this.f11579j = cVar;
            this.f11580k = z14;
            this.f11581l = i14;
        }

        @NotNull
        /* renamed from: a */
        public final C2279d m8602a(int i14) {
            InterfaceC2195x interfaceC2195x = this.f11573d;
            return C2293r.m8597g(interfaceC2195x, i14, this.f11574e, this.f11575f, this.f11576g, this.f11577h, this.f11578i, this.f11579j, interfaceC2195x.getLayoutDirection(), this.f11580k, this.f11581l);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ C2279d invoke(Integer num) {
            return m8602a(num.intValue());
        }
    }

    /* renamed from: b */
    public static final C2279d m8592b(int i14, List<C2279d> list, int i15, int i16, int i17, InterfaceC86420k interfaceC86420k, int i18) {
        C2279d c2279d;
        if (list.isEmpty()) {
            c2279d = null;
        } else {
            C2279d c2279d2 = list.get(0);
            C2279d c2279d3 = c2279d2;
            float f14 = -Math.abs(C86421l.m271209a(i14, i15, i16, i17, c2279d3.getOffset(), c2279d3.getIndex(), interfaceC86420k, i18));
            int iM123529p = C41063f.m123529p(list);
            if (1 <= iM123529p) {
                int i19 = 1;
                while (true) {
                    C2279d c2279d4 = list.get(i19);
                    C2279d c2279d5 = c2279d4;
                    float f15 = -Math.abs(C86421l.m271209a(i14, i15, i16, i17, c2279d5.getOffset(), c2279d5.getIndex(), interfaceC86420k, i18));
                    if (Float.compare(f14, f15) < 0) {
                        f14 = f15;
                        c2279d2 = c2279d4;
                    }
                    if (i19 == iM123529p) {
                        break;
                    }
                    i19++;
                }
            }
            c2279d = c2279d2;
        }
        return c2279d;
    }

    /* renamed from: c */
    public static final List<C2279d> m8593c(InterfaceC2195x interfaceC2195x, List<C2279d> list, List<C2279d> list2, List<C2279d> list3, int i14, int i15, int i16, int i17, int i18, EnumC1906c0 enumC1906c0, boolean z14, InterfaceC42755d interfaceC42755d, int i19, int i24) {
        int i25 = i18;
        int i26 = i24 + i19;
        int i27 = enumC1906c0 == EnumC1906c0.Vertical ? i15 : i14;
        boolean z15 = i16 < Math.min(i27, i17);
        if (z15 && i25 != 0) {
            throw new IllegalStateException(("non-zero pagesScrollOffset=" + i25).toString());
        }
        ArrayList arrayList = new ArrayList(list.size() + list2.size() + list3.size());
        if (!z15) {
            int size = list2.size();
            int i28 = i25;
            for (int i29 = 0; i29 < size; i29++) {
                C2279d c2279d = list2.get(i29);
                i28 -= i26;
                c2279d.m8558h(i28, i14, i15);
                arrayList.add(c2279d);
            }
            int size2 = list.size();
            for (int i34 = 0; i34 < size2; i34++) {
                C2279d c2279d2 = list.get(i34);
                c2279d2.m8558h(i25, i14, i15);
                arrayList.add(c2279d2);
                i25 += i26;
            }
            int size3 = list3.size();
            for (int i35 = 0; i35 < size3; i35++) {
                C2279d c2279d3 = list3.get(i35);
                c2279d3.m8558h(i25, i14, i15);
                arrayList.add(c2279d3);
                i25 += i26;
            }
        } else {
            if (!list2.isEmpty() || !list3.isEmpty()) {
                throw new IllegalArgumentException("No extra pages");
            }
            int size4 = list.size();
            int[] iArr = new int[size4];
            for (int i36 = 0; i36 < size4; i36++) {
                iArr[i36] = i24;
            }
            int[] iArr2 = new int[size4];
            for (int i37 = 0; i37 < size4; i37++) {
                iArr2[i37] = 0;
            }
            C2008g.f fVarM7441e = C2008g.a.f10122a.m7441e(interfaceC2195x.mo6764w(i19));
            if (enumC1906c0 == EnumC1906c0.Vertical) {
                fVarM7441e.mo7443c(interfaceC42755d, i27, iArr, iArr2);
            } else {
                fVarM7441e.mo7442b(interfaceC42755d, i27, iArr, EnumC42771t.Ltr, iArr2);
            }
            IntProgression intProgressionM123241Y = ArraysKt___ArraysKt.m123241Y(iArr2);
            if (z14) {
                intProgressionM123241Y = C41123b.m123963A(intProgressionM123241Y);
            }
            int first = intProgressionM123241Y.getFirst();
            int last = intProgressionM123241Y.getLast();
            int step = intProgressionM123241Y.getStep();
            if ((step > 0 && first <= last) || (step < 0 && last <= first)) {
                while (true) {
                    int size5 = iArr2[first];
                    C2279d c2279d4 = list.get(m8594d(first, z14, size4));
                    if (z14) {
                        size5 = (i27 - size5) - c2279d4.getSize();
                    }
                    c2279d4.m8558h(size5, i14, i15);
                    arrayList.add(c2279d4);
                    if (first == last) {
                        break;
                    }
                    first += step;
                }
            }
        }
        return arrayList;
    }

    /* renamed from: d */
    public static final int m8594d(int i14, boolean z14, int i15) {
        return !z14 ? i14 : (i15 - i14) - 1;
    }

    /* renamed from: e */
    public static final List<C2279d> m8595e(int i14, int i15, int i16, List<Integer> list, Function1<? super Integer, C2279d> function1) {
        int iMin = Math.min(i16 + i14, i15 - 1);
        int i17 = i14 + 1;
        ArrayList arrayList = null;
        if (i17 <= iMin) {
            while (true) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(function1.invoke(Integer.valueOf(i17)));
                if (i17 == iMin) {
                    break;
                }
                i17++;
            }
        }
        int size = list.size();
        for (int i18 = 0; i18 < size; i18++) {
            int iIntValue = list.get(i18).intValue();
            if (iMin + 1 <= iIntValue && iIntValue < i15) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(function1.invoke(Integer.valueOf(iIntValue)));
            }
        }
        return arrayList == null ? C41063f.m123527n() : arrayList;
    }

    /* renamed from: f */
    public static final List<C2279d> m8596f(int i14, int i15, List<Integer> list, Function1<? super Integer, C2279d> function1) {
        int iMax = Math.max(0, i14 - i15);
        int i16 = i14 - 1;
        ArrayList arrayList = null;
        if (iMax <= i16) {
            while (true) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(function1.invoke(Integer.valueOf(i16)));
                if (i16 == iMax) {
                    break;
                }
                i16--;
            }
        }
        int size = list.size();
        for (int i17 = 0; i17 < size; i17++) {
            int iIntValue = list.get(i17).intValue();
            if (iIntValue < iMax) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(function1.invoke(Integer.valueOf(iIntValue)));
            }
        }
        return arrayList == null ? C41063f.m123527n() : arrayList;
    }

    /* renamed from: g */
    public static final C2279d m8597g(InterfaceC2195x interfaceC2195x, int i14, long j14, C2292q c2292q, long j15, EnumC1906c0 enumC1906c0, InterfaceC3070c.b bVar, InterfaceC3070c.c cVar, EnumC42771t enumC42771t, boolean z14, int i15) {
        return new C2279d(i14, i15, interfaceC2195x.mo8217S(i14, j14), j15, c2292q.mo7894c(i14), enumC1906c0, bVar, cVar, enumC42771t, z14, null);
    }

    @NotNull
    /* renamed from: h */
    public static final C2295t m8598h(@NotNull InterfaceC2195x interfaceC2195x, int i14, @NotNull C2292q c2292q, int i15, int i16, int i17, int i18, int i19, int i24, long j14, @NotNull EnumC1906c0 enumC1906c0, InterfaceC3070c.c cVar, InterfaceC3070c.b bVar, boolean z14, long j15, int i25, int i26, @NotNull List<Integer> list, @NotNull InterfaceC86420k interfaceC86420k, @NotNull InterfaceC53449i1<Unit> interfaceC53449i1, @NotNull InterfaceC84103o0 interfaceC84103o0, @NotNull Function3<? super Integer, ? super Integer, ? super Function1<? super AbstractC3298c1.a, Unit>, ? extends InterfaceC3324l0> function3) {
        int i27;
        int iMax;
        int i28;
        int i29;
        int i34;
        List<C2279d> arrayList;
        List arrayList2;
        List arrayList3;
        int index;
        int i35;
        int i36;
        int i37;
        int i38;
        InterfaceC86420k interfaceC86420k2;
        int i39;
        int i44;
        int i45;
        if (i16 < 0) {
            throw new IllegalArgumentException("negative beforeContentPadding");
        }
        if (i17 < 0) {
            throw new IllegalArgumentException("negative afterContentPadding");
        }
        int iM123969g = C41123b.m123969g(i25 + i18, 0);
        if (i14 <= 0) {
            return new C2295t(C41063f.m123527n(), i25, i18, i17, enumC1906c0, -i16, i15 + i17, false, i26, null, null, 0.0f, 0, false, interfaceC86420k, function3.invoke(Integer.valueOf(C42753b.m134729n(j14)), Integer.valueOf(C42753b.m134728m(j14)), b.f11563d), false, null, null, interfaceC84103o0, 393216, null);
        }
        EnumC1906c0 enumC1906c02 = enumC1906c0;
        EnumC1906c0 enumC1906c03 = EnumC1906c0.Vertical;
        long jM134740b = C42754c.m134740b(0, enumC1906c02 == enumC1906c03 ? C42753b.m134727l(j14) : i25, 0, enumC1906c02 != enumC1906c03 ? C42753b.m134726k(j14) : i25, 5, null);
        int i46 = i19;
        int i47 = i24;
        while (i46 > 0 && i47 > 0) {
            i46--;
            i47 -= iM123969g;
        }
        int i48 = i47 * (-1);
        if (i46 >= i14) {
            i46 = i14 - 1;
            i48 = 0;
        }
        ArrayDeque arrayDeque = new ArrayDeque();
        int i49 = -i16;
        int i54 = (i18 < 0 ? i18 : 0) + i49;
        int i55 = i48 + i54;
        int iMax2 = 0;
        while (i55 < 0 && i46 > 0) {
            int i56 = i46 - 1;
            C2279d c2279dM8597g = m8597g(interfaceC2195x, i56, jM134740b, c2292q, j15, enumC1906c02, bVar, cVar, interfaceC2195x.getLayoutDirection(), z14, i25);
            arrayDeque.add(0, c2279dM8597g);
            iMax2 = Math.max(iMax2, c2279dM8597g.getCrossAxisSize());
            i55 += iM123969g;
            i54 = i54;
            i46 = i56;
            enumC1906c02 = enumC1906c0;
        }
        int i57 = i54;
        int i58 = iMax2;
        if (i55 < i57) {
            i55 = i57;
        }
        int i59 = i55 - i57;
        int i64 = i15 + i17;
        int i65 = i46;
        int iM123969g2 = C41123b.m123969g(i64, 0);
        int i66 = -i59;
        int i67 = i65;
        int i68 = 0;
        boolean z15 = false;
        while (i68 < arrayDeque.size()) {
            if (i66 >= iM123969g2) {
                arrayDeque.remove(i68);
                z15 = true;
            } else {
                i67++;
                i66 += iM123969g;
                i68++;
            }
        }
        int iMax3 = i58;
        int i69 = i67;
        boolean z16 = z15;
        int i74 = i59;
        while (i69 < i14 && (i66 < iM123969g2 || i66 <= 0 || arrayDeque.isEmpty())) {
            int i75 = iM123969g2;
            int i76 = i69;
            C2279d c2279dM8597g2 = m8597g(interfaceC2195x, i76, jM134740b, c2292q, j15, enumC1906c0, bVar, cVar, interfaceC2195x.getLayoutDirection(), z14, i25);
            int i77 = i74;
            int i78 = i14 - 1;
            i66 += i76 == i78 ? i25 : iM123969g;
            if (i66 > i57 || i76 == i78) {
                iMax3 = Math.max(iMax3, c2279dM8597g2.getCrossAxisSize());
                arrayDeque.add(c2279dM8597g2);
                i45 = i65;
                i74 = i77;
            } else {
                i45 = i76 + 1;
                i74 = i77 - iM123969g;
                z16 = true;
            }
            i69 = i76 + 1;
            i65 = i45;
            iM123969g2 = i75;
        }
        int i79 = i74;
        if (i66 < i15) {
            int i84 = i15 - i66;
            i28 = i79 - i84;
            i66 += i84;
            iMax = iMax3;
            i29 = i65;
            while (i28 < i16 && i29 > 0) {
                int i85 = i29 - 1;
                C2279d c2279dM8597g3 = m8597g(interfaceC2195x, i85, jM134740b, c2292q, j15, enumC1906c0, bVar, cVar, interfaceC2195x.getLayoutDirection(), z14, i25);
                arrayDeque.add(0, c2279dM8597g3);
                iMax = Math.max(iMax, c2279dM8597g3.getCrossAxisSize());
                i28 += iM123969g;
                i69 = i69;
                i29 = i85;
            }
            i27 = i69;
            if (i28 < 0) {
                i66 += i28;
                i28 = 0;
            }
        } else {
            i27 = i69;
            iMax = iMax3;
            i28 = i79;
            i29 = i65;
        }
        if (i28 < 0) {
            throw new IllegalArgumentException("invalid currentFirstPageScrollOffset");
        }
        int i86 = iMax;
        int i87 = -i28;
        C2279d c2279d = (C2279d) arrayDeque.first();
        if (i16 > 0 || i18 < 0) {
            int size = arrayDeque.size();
            i34 = i87;
            int i88 = 0;
            while (i88 < size && i28 != 0 && iM123969g <= i28 && i88 != C41063f.m123529p(arrayDeque)) {
                i28 -= iM123969g;
                i88++;
                c2279d = (C2279d) arrayDeque.get(i88);
            }
        } else {
            i34 = i87;
        }
        int i89 = i28;
        C2279d c2279d2 = c2279d;
        List<C2279d> listM8596f = m8596f(i29, i26, list, new d(interfaceC2195x, jM134740b, c2292q, j15, enumC1906c0, bVar, cVar, z14, i25));
        int size2 = listM8596f.size();
        int iMax4 = i86;
        int i94 = 0;
        while (i94 < size2) {
            iMax4 = Math.max(iMax4, listM8596f.get(i94).getCrossAxisSize());
            i94++;
            listM8596f = listM8596f;
        }
        List<C2279d> list2 = listM8596f;
        List<C2279d> listM8595e = m8595e(((C2279d) arrayDeque.last()).getIndex(), i14, i26, list, new c(interfaceC2195x, jM134740b, c2292q, j15, enumC1906c0, bVar, cVar, z14, i25));
        int size3 = listM8595e.size();
        for (int i95 = 0; i95 < size3; i95++) {
            iMax4 = Math.max(iMax4, listM8595e.get(i95).getCrossAxisSize());
        }
        boolean z17 = Intrinsics.m123810e(c2279d2, arrayDeque.first()) && list2.isEmpty() && listM8595e.isEmpty();
        EnumC1906c0 enumC1906c04 = EnumC1906c0.Vertical;
        int iM134747i = C42754c.m134747i(j14, enumC1906c0 == enumC1906c04 ? iMax4 : i66);
        if (enumC1906c0 == enumC1906c04) {
            iMax4 = i66;
        }
        int iM134746h = C42754c.m134746h(j14, iMax4);
        int i96 = i27;
        int i97 = i66;
        List<C2279d> listM8593c = m8593c(interfaceC2195x, arrayDeque, list2, listM8595e, iM134747i, iM134746h, i97, i15, i34, enumC1906c0, z14, interfaceC2195x, i18, i25);
        if (z17) {
            arrayList = listM8593c;
        } else {
            arrayList = new ArrayList<>(listM8593c.size());
            int size4 = listM8593c.size();
            int i98 = 0;
            while (i98 < size4) {
                C2279d c2279d3 = listM8593c.get(i98);
                C2279d c2279d4 = c2279d3;
                C2279d c2279d5 = c2279d2;
                int i99 = i96;
                if (c2279d4.getIndex() >= ((C2279d) arrayDeque.first()).getIndex() && c2279d4.getIndex() <= ((C2279d) arrayDeque.last()).getIndex()) {
                    arrayList.add(c2279d3);
                }
                i98++;
                i96 = i99;
                c2279d2 = c2279d5;
            }
        }
        C2279d c2279d6 = c2279d2;
        int i100 = i96;
        if (list2.isEmpty()) {
            arrayList2 = C41063f.m123527n();
        } else {
            arrayList2 = new ArrayList(listM8593c.size());
            int size5 = listM8593c.size();
            for (int i101 = 0; i101 < size5; i101++) {
                C2279d c2279d7 = listM8593c.get(i101);
                if (c2279d7.getIndex() < ((C2279d) arrayDeque.first()).getIndex()) {
                    arrayList2.add(c2279d7);
                }
            }
        }
        List list3 = arrayList2;
        if (listM8595e.isEmpty()) {
            arrayList3 = C41063f.m123527n();
        } else {
            arrayList3 = new ArrayList(listM8593c.size());
            int size6 = listM8593c.size();
            for (int i102 = 0; i102 < size6; i102++) {
                C2279d c2279d8 = listM8593c.get(i102);
                if (c2279d8.getIndex() > ((C2279d) arrayDeque.last()).getIndex()) {
                    arrayList3.add(c2279d8);
                }
            }
        }
        List list4 = arrayList3;
        C2279d c2279dM8592b = m8592b(enumC1906c0 == EnumC1906c0.Vertical ? iM134746h : iM134747i, arrayList, i16, i17, iM123969g, interfaceC86420k, i14);
        List<C2279d> list5 = arrayList;
        if (c2279dM8592b != null) {
            index = c2279dM8592b.getIndex();
            i35 = i14;
            i36 = i15;
            i37 = i16;
            i38 = i25;
            i39 = iM123969g;
            i44 = i17;
            interfaceC86420k2 = interfaceC86420k;
        } else {
            index = 0;
            i35 = i14;
            i36 = i15;
            i37 = i16;
            i38 = i25;
            interfaceC86420k2 = interfaceC86420k;
            i39 = iM123969g;
            i44 = i17;
        }
        return new C2295t(list5, i25, i18, i17, enumC1906c0, i49, i64, z14, i26, c2279d6, c2279dM8592b, i39 == 0 ? 0.0f : C41123b.m123978p((interfaceC86420k2.mo198563a(i36, i38, i37, i44, index, i35) - (c2279dM8592b != null ? c2279dM8592b.getOffset() : 0)) / i39, -0.5f, 0.5f), i89, i100 < i35 || i97 > i36, interfaceC86420k, function3.invoke(Integer.valueOf(iM134747i), Integer.valueOf(iM134746h), new a(listM8593c, interfaceC53449i1)), z16, list3, list4, interfaceC84103o0);
    }

    /* compiled from: PagerMeasure.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/layout/c1$a;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/c1$a;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.pager.r$b */
    public static final class b extends Lambda implements Function1<AbstractC3298c1.a, Unit> {

        /* renamed from: d */
        public static final b f11563d = new b();

        public b() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AbstractC3298c1.a aVar) {
            m8600a(aVar);
            return Unit.f159932a;
        }

        /* renamed from: a */
        public final void m8600a(@NotNull AbstractC3298c1.a aVar) {
        }
    }
}
