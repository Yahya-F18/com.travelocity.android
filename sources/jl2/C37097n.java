package jl2;

import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.foundation.layout.InterfaceC2021k;
import androidx.compose.foundation.lazy.InterfaceC2135l;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.CarouselElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import du3.C23268a;
import ey1.C26107c;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import jl2.AbstractC37071a;
import jl2.C37097n;
import kotlin.C53493s2;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.collections.C41076s;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import lu3.C45420c;
import ma3.EnumC46542e;
import p396l2.C42759h;
import tz2.InterfaceC74590v;
import wx1.DealsClickStreamEvent;
import xv3.InterfaceC84103o0;

/* compiled from: PriceInsightCardCarouselContainer.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0012\u001a¢\u0001\u0010\u0013\u001a\u00020\u000e2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072!\u0010\u000f\u001a\u001d\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u000e0\t2!\u0010\u0011\u001a\u001d\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u000e0\t2!\u0010\u0012\u001a\u001d\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u000e0\tH\u0007¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u0087\u0001\u0010\u001c\u001a\u00020\u000e2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0015\u001a\u00020\u00032\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00030\u00162\u0006\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u0010\b\u001a\u00020\u00072\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000e0\t2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000e0\t2\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000e0\tH\u0003¢\u0006\u0004\b\u001c\u0010\u001d\u001ae\u0010\u001f\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\n2\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00030\u00162\b\b\u0002\u0010\b\u001a\u00020\u00072\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000e0\t2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000e0\tH\u0003¢\u0006\u0004\b\u001f\u0010 \u001a\u0017\u0010\"\u001a\u00020!2\u0006\u0010\u0004\u001a\u00020\u0003H\u0003¢\u0006\u0004\b\"\u0010#\u001a\u0017\u0010%\u001a\u00020\u00172\u0006\u0010$\u001a\u00020\u0001H\u0002¢\u0006\u0004\b%\u0010&\u001a\u001f\u0010)\u001a\u00020\n2\u0006\u0010'\u001a\u00020\u00172\u0006\u0010(\u001a\u00020!H\u0002¢\u0006\u0004\b)\u0010*\u001a?\u0010/\u001a\u00020\u00032\u0006\u0010+\u001a\u00020\u00032\u0006\u0010,\u001a\u00020\u00032\u0006\u0010-\u001a\u00020\u00032\u0006\u0010.\u001a\u00020\u00032\u0006\u0010'\u001a\u00020\u00172\u0006\u0010(\u001a\u00020!H\u0002¢\u0006\u0004\b/\u00100\u001aC\u00101\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00030\u00162\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u00032\u0006\u0010.\u001a\u00020\u00032\u0006\u0010,\u001a\u00020\u00032\u0006\u0010(\u001a\u00020!H\u0002¢\u0006\u0004\b1\u00102¨\u00063²\u0006'\u0010\u001b\u001a\u001d\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u000e0\t8\nX\u008a\u0084\u0002"}, m122960d2 = {"", "Ljl2/a;", "cardList", "Ll2/h;", "carouselWindowWidthInDp", "Landroidx/compose/foundation/layout/f1;", "paddingValues", "", "isFnfVersion", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", "onClick", "pageIndex", "onCardLoad", "onSwiped", PhoneLaunchActivity.TAG, "(Ljava/util/List;FLandroidx/compose/foundation/layout/f1;ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "innerPadding", "", "Ljl2/o;", "carouselWidthsMap", "Landroidx/compose/ui/Modifier;", "modifier", "mostRecentOnSwiped", "i", "(Ljava/util/List;FLjava/util/Map;Landroidx/compose/ui/Modifier;ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "trackingCard", "j", "(Ljl2/a;ILjava/util/Map;ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Lma3/e;", "q", "(FLandroidx/compose/runtime/a;I)Lma3/e;", "it", "r", "(Ljl2/a;)Ljl2/o;", "cardType", "carouselWindowSize", "s", "(Ljl2/o;Lma3/e;)I", "carouselWindowWidth", CarouselElement.JSON_PROPERTY_ITEM_SPACING, "leadingInnerPadding", "peekWidth", "p", "(FFFFLjl2/o;Lma3/e;)F", "t", "(FFFFLma3/e;)Ljava/util/Map;", "pricing_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: jl2.n */
/* loaded from: classes2.dex */
public final class C37097n {

    /* compiled from: PriceInsightCardCarouselContainer.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.priceinsight.PriceInsightCardCarouselContainerKt$PriceInsightsCardCarousel$1$1", m123675f = "PriceInsightCardCarouselContainer.kt", m123676l = {113}, m123677m = "invokeSuspend")
    /* renamed from: jl2.n$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f142500d;

        /* renamed from: e */
        public final /* synthetic */ LazyListState f142501e;

        /* renamed from: f */
        public final /* synthetic */ Set<Integer> f142502f;

        /* renamed from: g */
        public final /* synthetic */ List<AbstractC37071a> f142503g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC74590v f142504h;

        /* compiled from: PriceInsightCardCarouselContainer.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: jl2.n$a$a, reason: collision with other inner class name */
        public static final class C89846a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ Set<Integer> f142505d;

            /* renamed from: e */
            public final /* synthetic */ List<AbstractC37071a> f142506e;

            /* renamed from: f */
            public final /* synthetic */ InterfaceC74590v f142507f;

            /* JADX WARN: Multi-variable type inference failed */
            public C89846a(Set<Integer> set, List<? extends AbstractC37071a> list, InterfaceC74590v interfaceC74590v) {
                this.f142505d = set;
                this.f142506e = list;
                this.f142507f = interfaceC74590v;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(List<? extends InterfaceC2135l> list, Continuation<? super Unit> continuation) {
                DealsClickStreamEvent displayEgcsAnalytics;
                Set<Integer> set = this.f142505d;
                List<AbstractC37071a> list2 = this.f142506e;
                InterfaceC74590v interfaceC74590v = this.f142507f;
                for (InterfaceC2135l interfaceC2135l : list) {
                    if (!set.contains(Boxing.m123672d(interfaceC2135l.getIndex()))) {
                        set.add(Boxing.m123672d(interfaceC2135l.getIndex()));
                        AbstractC37071a abstractC37071a = (AbstractC37071a) CollectionsKt.m123365x0(list2, interfaceC2135l.getIndex());
                        AbstractC37071a.DealsInsightsCardContent dealsInsightsCardContent = abstractC37071a instanceof AbstractC37071a.DealsInsightsCardContent ? (AbstractC37071a.DealsInsightsCardContent) abstractC37071a : null;
                        if (dealsInsightsCardContent != null && (displayEgcsAnalytics = dealsInsightsCardContent.getDisplayEgcsAnalytics()) != null) {
                            C26107c.m77409d(interfaceC74590v, displayEgcsAnalytics);
                        }
                    }
                }
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(LazyListState lazyListState, Set<Integer> set, List<? extends AbstractC37071a> list, InterfaceC74590v interfaceC74590v, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f142501e = lazyListState;
            this.f142502f = set;
            this.f142503g = list;
            this.f142504h = interfaceC74590v;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: n */
        public static final List m111009n(LazyListState lazyListState) {
            return lazyListState.m7718t().mo7673h();
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f142501e, this.f142502f, this.f142503g, this.f142504h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f142500d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                final LazyListState lazyListState = this.f142501e;
                InterfaceC5604i interfaceC5604iM167632s = C53493s2.m167632s(new Function0() { // from class: jl2.m
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C37097n.a.m111009n(lazyListState);
                    }
                });
                C89846a c89846a = new C89846a(this.f142502f, this.f142503g, this.f142504h);
                this.f142500d = 1;
                if (interfaceC5604iM167632s.collect(c89846a, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PriceInsightCardCarouselContainer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jl2.n$b */
    public static final class b implements Function4<InterfaceC2021k, Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<AbstractC37071a> f142508d;

        /* renamed from: e */
        public final /* synthetic */ Map<EnumC37099o, C42759h> f142509e;

        /* renamed from: f */
        public final /* synthetic */ boolean f142510f;

        /* renamed from: g */
        public final /* synthetic */ Function1<Integer, Unit> f142511g;

        /* renamed from: h */
        public final /* synthetic */ Function1<Integer, Unit> f142512h;

        /* JADX WARN: Multi-variable type inference failed */
        public b(List<? extends AbstractC37071a> list, Map<EnumC37099o, C42759h> map, boolean z14, Function1<? super Integer, Unit> function1, Function1<? super Integer, Unit> function12) {
            this.f142508d = list;
            this.f142509e = map;
            this.f142510f = z14;
            this.f142511g = function1;
            this.f142512h = function12;
        }

        /* renamed from: a */
        public final void m111011a(InterfaceC2021k EGDSCarousel, int i14, InterfaceC3048a interfaceC3048a, int i15) {
            Intrinsics.checkNotNullParameter(EGDSCarousel, "$this$EGDSCarousel");
            if ((i15 & 48) == 0) {
                i15 |= interfaceC3048a.mo12283y(i14) ? 32 : 16;
            }
            if ((i15 & 145) == 144 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1863270174, i15, -1, "com.eg.shareduicomponents.priceinsight.PriceInsightsCardCarousel.<anonymous> (PriceInsightCardCarouselContainer.kt:136)");
            }
            AbstractC37071a abstractC37071a = (AbstractC37071a) CollectionsKt.m123365x0(this.f142508d, i14);
            if (abstractC37071a != null) {
                C37097n.m110997j(abstractC37071a, i14, this.f142509e, this.f142510f, this.f142511g, this.f142512h, interfaceC3048a, i15 & 112, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2021k interfaceC2021k, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
            m111011a(interfaceC2021k, num.intValue(), interfaceC3048a, num2.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: PriceInsightCardCarouselContainer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jl2.n$c */
    public /* synthetic */ class c {

        /* renamed from: a */
        public static final /* synthetic */ int[] f142513a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f142514b;

        static {
            int[] iArr = new int[EnumC46542e.values().length];
            try {
                iArr[EnumC46542e.f187004e.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC46542e.f187005f.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f142513a = iArr;
            int[] iArr2 = new int[EnumC37099o.values().length];
            try {
                iArr2[EnumC37099o.f142523d.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[EnumC37099o.f142524e.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            f142514b = iArr2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:119:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0122  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m110993f(@org.jetbrains.annotations.NotNull final java.util.List<? extends jl2.AbstractC37071a> r25, final float r26, androidx.compose.foundation.layout.InterfaceC2006f1 r27, boolean r28, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> r29, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> r30, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> r31, androidx.compose.runtime.InterfaceC3048a r32, final int r33, final int r34) {
        /*
            Method dump skipped, instructions count: 536
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: jl2.C37097n.m110993f(java.util.List, float, androidx.compose.foundation.layout.f1, boolean, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: g */
    public static final Function1<Integer, Unit> m110994g(InterfaceC53426d3<? extends Function1<? super Integer, Unit>> interfaceC53426d3) {
        return (Function1) interfaceC53426d3.getValue();
    }

    /* renamed from: h */
    public static final Unit m110995h(List list, float f14, InterfaceC2006f1 interfaceC2006f1, boolean z14, Function1 function1, Function1 function12, Function1 function13, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m110993f(list, f14, interfaceC2006f1, z14, function1, function12, function13, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:126:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x010c  */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m110996i(final java.util.List<? extends jl2.AbstractC37071a> r26, final float r27, final java.util.Map<jl2.EnumC37099o, p396l2.C42759h> r28, final androidx.compose.p019ui.Modifier r29, boolean r30, final kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> r31, final kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> r32, final kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> r33, androidx.compose.runtime.InterfaceC3048a r34, final int r35, final int r36) {
        /*
            Method dump skipped, instructions count: 559
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: jl2.C37097n.m110996i(java.util.List, float, java.util.Map, androidx.compose.ui.Modifier, boolean, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:95:? A[RETURN, SYNTHETIC] */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m110997j(final jl2.AbstractC37071a r18, final int r19, final java.util.Map<jl2.EnumC37099o, p396l2.C42759h> r20, boolean r21, final kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> r22, final kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> r23, androidx.compose.runtime.InterfaceC3048a r24, final int r25, final int r26) {
        /*
            Method dump skipped, instructions count: 368
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: jl2.C37097n.m110997j(jl2.a, int, java.util.Map, boolean, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: k */
    public static final Unit m110998k(AbstractC37071a abstractC37071a, int i14, Map map, boolean z14, Function1 function1, Function1 function12, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m110997j(abstractC37071a, i14, map, z14, function1, function12, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Set m110999l() {
        return new LinkedHashSet();
    }

    /* renamed from: m */
    public static final Unit m111000m(Function1 function1, List it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Integer num = (Integer) CollectionsKt.firstOrNull(it);
        if (num != null) {
            function1.invoke(Integer.valueOf(num.intValue()));
        }
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m111001n(List list, float f14, Map map, Modifier modifier, boolean z14, Function1 function1, Function1 function12, Function1 function13, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m110996i(list, f14, map, modifier, z14, function1, function12, function13, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final float m111003p(float f14, float f15, float f16, float f17, EnumC37099o enumC37099o, EnumC46542e enumC46542e) {
        int iM111006s = m111006s(enumC37099o, enumC46542e);
        if (iM111006s <= 1) {
            f15 = C42759h.m134762p(f15 * 2);
        }
        float f18 = iM111006s;
        return C42759h.m134762p(C42759h.m134762p(C42759h.m134762p(C42759h.m134762p(f14 - f17) - f16) - C42759h.m134762p(f15 * f18)) / f18);
    }

    /* renamed from: q */
    public static final EnumC46542e m111004q(float f14, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-1646928440);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1646928440, i14, -1, "com.eg.shareduicomponents.priceinsight.findCarouselWindowSize (PriceInsightCardCarouselContainer.kt:188)");
        }
        C42759h c42759hM134760k = C42759h.m134760k(C18518c.f60317a.m48469t5(interfaceC3048a, C18518c.f60318b));
        EnumC46542e enumC46542e = EnumC46542e.f187004e;
        if (!C45420c.m143231d(c42759hM134760k, C42759h.m134760k(enumC46542e.getCom.expediagroup.ui.platform.mojo.protocol.model.LayoutFlexItemElement.JSON_PROPERTY_MAX_WIDTH java.lang.String())).mo123922b(C42759h.m134760k(f14))) {
            C42759h c42759hM134760k2 = C42759h.m134760k(enumC46542e.getCom.expediagroup.ui.platform.mojo.protocol.model.LayoutFlexItemElement.JSON_PROPERTY_MAX_WIDTH java.lang.String());
            enumC46542e = EnumC46542e.f187005f;
            if (!C45420c.m143231d(c42759hM134760k2, C42759h.m134760k(enumC46542e.getCom.expediagroup.ui.platform.mojo.protocol.model.LayoutFlexItemElement.JSON_PROPERTY_MAX_WIDTH java.lang.String())).mo123922b(C42759h.m134760k(f14))) {
                enumC46542e = EnumC46542e.f187006g;
            }
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return enumC46542e;
    }

    /* renamed from: r */
    public static final EnumC37099o m111005r(AbstractC37071a abstractC37071a) {
        if (abstractC37071a instanceof AbstractC37071a.DealsInsightsCardContent) {
            return EnumC37099o.f142524e;
        }
        if (abstractC37071a instanceof AbstractC37071a.PriceInsightsCardContent) {
            return EnumC37099o.f142523d;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* renamed from: s */
    public static final int m111006s(EnumC37099o enumC37099o, EnumC46542e enumC46542e) {
        int i14 = c.f142514b[enumC37099o.ordinal()];
        if (i14 == 1) {
            int i15 = c.f142513a[enumC46542e.ordinal()];
            if (i15 != 1) {
                return i15 != 2 ? 3 : 2;
            }
            return 1;
        }
        if (i14 != 2) {
            throw new NoWhenBranchMatchedException();
        }
        int i16 = c.f142513a[enumC46542e.ordinal()];
        if (i16 != 1) {
            return i16 != 2 ? 6 : 4;
        }
        return 2;
    }

    /* renamed from: t */
    public static final Map<EnumC37099o, C42759h> m111007t(float f14, float f15, float f16, float f17, EnumC46542e enumC46542e) {
        EnumEntries<EnumC37099o> enumEntriesM111013b = EnumC37099o.m111013b();
        LinkedHashMap linkedHashMap = new LinkedHashMap(C41123b.m123969g(C41076s.m123583e(C41064g.m123540y(enumEntriesM111013b, 10)), 16));
        for (EnumC37099o enumC37099o : enumEntriesM111013b) {
            float f18 = f14;
            linkedHashMap.put(enumC37099o, C42759h.m134760k(m111003p(f18, f17, f15, f16, enumC37099o, enumC46542e)));
            f14 = f18;
        }
        return linkedHashMap;
    }
}
