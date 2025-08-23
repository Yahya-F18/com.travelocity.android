package pa3;

import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2042r0;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.EnumC2048t0;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.foundation.layout.InterfaceC2021k;
import androidx.compose.foundation.lazy.C2079a0;
import androidx.compose.foundation.lazy.C2080b;
import androidx.compose.foundation.lazy.InterfaceC2082c;
import androidx.compose.foundation.lazy.InterfaceC2135l;
import androidx.compose.foundation.lazy.InterfaceC2252x;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.material.C2711a4;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.C3351x0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import aw3.C5608k;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import cb3.C7835a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.launch.referral.landing.IdentifiersLandingPage;
import com.expedia.flights.fdo.presentation.FlightDetailSideSheetViewModelImpl;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.C18376R;
import com.expediagroup.egds.components.core.composables.C18409b0;
import com.expediagroup.egds.components.core.composables.C18449p0;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import dd3.EnumC21639b;
import dd3.EnumC21643f;
import du3.C23268a;
import java.util.List;
import kc3.EGDSDateRangeAttributes;
import kc3.EnumC40110b;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53493s2;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C72522f;
import kotlin.C90423g0;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import ob3.C57260b;
import org.jetbrains.annotations.NotNull;
import p307i2.C33519j;
import p396l2.C42759h;
import p396l2.C42769r;
import p396l2.InterfaceC42755d;
import p607t1.C71330i;
import p658v0.C76975c;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p724x1.TextStyle;
import tc3.AbstractC72106j;
import tc3.EnumC72105i;
import xv3.InterfaceC84103o0;

/* compiled from: EGDSDateRange.kt */
@Metadata(m122959d1 = {"\u0000d\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0003\u001ay\u0010\u0012\u001a\u00020\u00102\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\n2\u0014\b\u0002\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00100\u000fH\u0007¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0083\u0001\u0010\u0016\u001a\u00020\u00102\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\n2\b\b\u0002\u0010\u0015\u001a\u00020\u00142\u0014\b\u0002\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00100\u000fH\u0007¢\u0006\u0004\b\u0016\u0010\u0017\u001a \u0010\u0018\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0082@¢\u0006\u0004\b\u0018\u0010\u0019\u001a5\u0010\u001d\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u00032\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u001cH\u0003¢\u0006\u0004\b\u001d\u0010\u001e\u001a7\u0010\u001f\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u00032\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u001cH\u0003¢\u0006\u0004\b\u001f\u0010 \u001a7\u0010!\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u00032\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u001cH\u0003¢\u0006\u0004\b!\u0010 \u001aP\u0010&\u001a\u00020\u00102\u0006\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020\b2\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u001c2\u0017\u0010%\u001a\u0013\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020\u00100\u000f¢\u0006\u0002\b$H\u0003¢\u0006\u0004\b&\u0010'\u001a\u001f\u0010)\u001a\u00020\u00102\u0006\u0010(\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\u0003H\u0003¢\u0006\u0004\b)\u0010*\u001a\u001f\u0010-\u001a\u00020,2\u0006\u0010\u001b\u001a\u00020\u00032\u0006\u0010+\u001a\u00020\u0003H\u0001¢\u0006\u0004\b-\u0010.\u001a)\u00101\u001a\u00020\u00102\b\u0010/\u001a\u0004\u0018\u00010\b2\u0006\u0010\u001b\u001a\u00020\u00032\u0006\u00100\u001a\u00020\u0003H\u0003¢\u0006\u0004\b1\u00102¨\u00066²\u0006\u000e\u00104\u001a\u0002038\n@\nX\u008a\u008e\u0002²\u0006\u000e\u00105\u001a\u0002038\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"", "Lkc3/a;", "items", "", IdentifiersLandingPage.TEST_TAG_LOADING, "Landroidx/compose/ui/Modifier;", "modifier", "buttonModifier", "", "loadingContentDescription", "", FlightDetailSideSheetViewModelImpl.FLIGHT_DETAIL_SELECTED_INDEX, "Landroidx/compose/foundation/lazy/LazyListState;", "state", "loadingItemCount", "Lkotlin/Function1;", "", "onClick", "e", "(Ljava/util/List;ZLandroidx/compose/ui/Modifier;Landroidx/compose/ui/Modifier;Ljava/lang/String;ILandroidx/compose/foundation/lazy/LazyListState;ILkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Landroidx/compose/foundation/layout/f1;", "contentPadding", "d", "(Ljava/util/List;ZLandroidx/compose/ui/Modifier;Landroidx/compose/ui/Modifier;Ljava/lang/String;ILandroidx/compose/foundation/lazy/LazyListState;ILandroidx/compose/foundation/layout/f1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "p", "(Landroidx/compose/foundation/lazy/LazyListState;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", C20314k.a.f69536h, "selected", "Lkotlin/Function0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lkc3/a;Landroidx/compose/ui/Modifier;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "h", "(Lkc3/a;Landroidx/compose/ui/Modifier;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", PhoneLaunchActivity.TAG, "contentDescription", "Landroidx/compose/foundation/layout/k;", "Lkotlin/ExtensionFunctionType;", "content", "b", "(ZLandroidx/compose/ui/Modifier;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;II)V", "dateText", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/String;ZLandroidx/compose/runtime/a;I)V", "focused", "Ll2/h;", "q", "(ZZLandroidx/compose/runtime/a;I)F", "priceText", "pricePositive", "g", "(Ljava/lang/String;ZZLandroidx/compose/runtime/a;I)V", "", "minContainerHeight", "minSkeletonWidth", "core_travelocityRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: pa3.b */
/* loaded from: classes7.dex */
public final class C59820b {

    /* compiled from: EGDSDateRange.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: pa3.b$a */
    public static final class a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EGDSDateRangeAttributes f237692d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f237693e;

        /* renamed from: f */
        public final /* synthetic */ boolean f237694f;

        /* renamed from: g */
        public final /* synthetic */ Function0<Unit> f237695g;

        /* renamed from: h */
        public final /* synthetic */ int f237696h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(EGDSDateRangeAttributes eGDSDateRangeAttributes, Modifier modifier, boolean z14, Function0<Unit> function0, int i14) {
            super(2);
            this.f237692d = eGDSDateRangeAttributes;
            this.f237693e = modifier;
            this.f237694f = z14;
            this.f237695g = function0;
            this.f237696h = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C59820b.m186994a(this.f237692d, this.f237693e, this.f237694f, this.f237695g, interfaceC3048a, C53512x1.m167679a(this.f237696h | 1));
        }
    }

    /* compiled from: EGDSDateRange.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: pa3.b$b */
    public static final class b extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public static final b f237697d = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
        }
    }

    /* compiled from: EGDSDateRange.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: pa3.b$c */
    public static final class c extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public static final c f237698d = new c();

        public c() {
            super(1);
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSDateRange.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: pa3.b$d */
    public static final class d extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f237699d;

        /* renamed from: e */
        public final /* synthetic */ boolean f237700e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(String str, boolean z14) {
            super(1);
            this.f237699d = str;
            this.f237700e = z14;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w clearAndSetSemantics) {
            Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
            C77035t.m241632d0(clearAndSetSemantics, this.f237699d);
            C77035t.m241656p0(clearAndSetSemantics, this.f237700e);
        }
    }

    /* compiled from: EGDSDateRange.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: pa3.b$e */
    public static final class e extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f237701d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f237702e;

        /* renamed from: f */
        public final /* synthetic */ String f237703f;

        /* renamed from: g */
        public final /* synthetic */ Function0<Unit> f237704g;

        /* renamed from: h */
        public final /* synthetic */ Function3<InterfaceC2021k, InterfaceC3048a, Integer, Unit> f237705h;

        /* renamed from: i */
        public final /* synthetic */ int f237706i;

        /* renamed from: j */
        public final /* synthetic */ int f237707j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public e(boolean z14, Modifier modifier, String str, Function0<Unit> function0, Function3<? super InterfaceC2021k, ? super InterfaceC3048a, ? super Integer, Unit> function3, int i14, int i15) {
            super(2);
            this.f237701d = z14;
            this.f237702e = modifier;
            this.f237703f = str;
            this.f237704g = function0;
            this.f237705h = function3;
            this.f237706i = i14;
            this.f237707j = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C59820b.m186995b(this.f237701d, this.f237702e, this.f237703f, this.f237704g, this.f237705h, interfaceC3048a, C53512x1.m167679a(this.f237706i | 1), this.f237707j);
        }
    }

    /* compiled from: EGDSDateRange.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: pa3.b$f */
    public static final class f extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f237708d;

        /* renamed from: e */
        public final /* synthetic */ boolean f237709e;

        /* renamed from: f */
        public final /* synthetic */ int f237710f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(String str, boolean z14, int i14) {
            super(2);
            this.f237708d = str;
            this.f237709e = z14;
            this.f237710f = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C59820b.m186996c(this.f237708d, this.f237709e, interfaceC3048a, C53512x1.m167679a(this.f237710f | 1));
        }
    }

    /* compiled from: EGDSDateRange.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: pa3.b$g */
    public static final class g extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<EGDSDateRangeAttributes> f237711d;

        /* renamed from: e */
        public final /* synthetic */ boolean f237712e;

        /* renamed from: f */
        public final /* synthetic */ Modifier f237713f;

        /* renamed from: g */
        public final /* synthetic */ Modifier f237714g;

        /* renamed from: h */
        public final /* synthetic */ String f237715h;

        /* renamed from: i */
        public final /* synthetic */ int f237716i;

        /* renamed from: j */
        public final /* synthetic */ LazyListState f237717j;

        /* renamed from: k */
        public final /* synthetic */ int f237718k;

        /* renamed from: l */
        public final /* synthetic */ InterfaceC2006f1 f237719l;

        /* renamed from: m */
        public final /* synthetic */ Function1<Integer, Unit> f237720m;

        /* renamed from: n */
        public final /* synthetic */ int f237721n;

        /* renamed from: o */
        public final /* synthetic */ int f237722o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public g(List<EGDSDateRangeAttributes> list, boolean z14, Modifier modifier, Modifier modifier2, String str, int i14, LazyListState lazyListState, int i15, InterfaceC2006f1 interfaceC2006f1, Function1<? super Integer, Unit> function1, int i16, int i17) {
            super(2);
            this.f237711d = list;
            this.f237712e = z14;
            this.f237713f = modifier;
            this.f237714g = modifier2;
            this.f237715h = str;
            this.f237716i = i14;
            this.f237717j = lazyListState;
            this.f237718k = i15;
            this.f237719l = interfaceC2006f1;
            this.f237720m = function1;
            this.f237721n = i16;
            this.f237722o = i17;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C59820b.m186997d(this.f237711d, this.f237712e, this.f237713f, this.f237714g, this.f237715h, this.f237716i, this.f237717j, this.f237718k, this.f237719l, this.f237720m, interfaceC3048a, C53512x1.m167679a(this.f237721n | 1), this.f237722o);
        }
    }

    /* compiled from: EGDSDateRange.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: pa3.b$i */
    public static final class i extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<EGDSDateRangeAttributes> f237724d;

        /* renamed from: e */
        public final /* synthetic */ boolean f237725e;

        /* renamed from: f */
        public final /* synthetic */ Modifier f237726f;

        /* renamed from: g */
        public final /* synthetic */ Modifier f237727g;

        /* renamed from: h */
        public final /* synthetic */ String f237728h;

        /* renamed from: i */
        public final /* synthetic */ int f237729i;

        /* renamed from: j */
        public final /* synthetic */ LazyListState f237730j;

        /* renamed from: k */
        public final /* synthetic */ int f237731k;

        /* renamed from: l */
        public final /* synthetic */ Function1<Integer, Unit> f237732l;

        /* renamed from: m */
        public final /* synthetic */ int f237733m;

        /* renamed from: n */
        public final /* synthetic */ int f237734n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public i(List<EGDSDateRangeAttributes> list, boolean z14, Modifier modifier, Modifier modifier2, String str, int i14, LazyListState lazyListState, int i15, Function1<? super Integer, Unit> function1, int i16, int i17) {
            super(2);
            this.f237724d = list;
            this.f237725e = z14;
            this.f237726f = modifier;
            this.f237727g = modifier2;
            this.f237728h = str;
            this.f237729i = i14;
            this.f237730j = lazyListState;
            this.f237731k = i15;
            this.f237732l = function1;
            this.f237733m = i16;
            this.f237734n = i17;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C59820b.m186998e(this.f237724d, this.f237725e, this.f237726f, this.f237727g, this.f237728h, this.f237729i, this.f237730j, this.f237731k, this.f237732l, interfaceC3048a, C53512x1.m167679a(this.f237733m | 1), this.f237734n);
        }
    }

    /* compiled from: EGDSDateRange.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/foundation/lazy/x;", "", "invoke", "(Landroidx/compose/foundation/lazy/x;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: pa3.b$k */
    public static final class k extends Lambda implements Function1<InterfaceC2252x, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f237736d;

        /* renamed from: e */
        public final /* synthetic */ int f237737e;

        /* renamed from: f */
        public final /* synthetic */ List<EGDSDateRangeAttributes> f237738f;

        /* renamed from: g */
        public final /* synthetic */ Modifier f237739g;

        /* renamed from: h */
        public final /* synthetic */ String f237740h;

        /* renamed from: i */
        public final /* synthetic */ int f237741i;

        /* renamed from: j */
        public final /* synthetic */ Function1<Integer, Unit> f237742j;

        /* compiled from: EGDSDateRange.kt */
        @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u000b¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Landroidx/compose/foundation/lazy/c;", "", "it", "", "invoke", "(Landroidx/compose/foundation/lazy/c;ILandroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
        /* renamed from: pa3.b$k$a */
        public static final class a extends Lambda implements Function4<InterfaceC2082c, Integer, InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ Modifier f237743d;

            /* renamed from: e */
            public final /* synthetic */ String f237744e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Modifier modifier, String str) {
                super(4);
                this.f237743d = modifier;
                this.f237744e = str;
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
                invoke(interfaceC2082c, num.intValue(), interfaceC3048a, num2.intValue());
                return Unit.f159932a;
            }

            public final void invoke(@NotNull InterfaceC2082c items, int i14, InterfaceC3048a interfaceC3048a, int i15) {
                Intrinsics.checkNotNullParameter(items, "$this$items");
                if ((i15 & 641) == 128 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(18630351, i15, -1, "com.expediagroup.egds.components.core.composables.dateRange.EGDSDateRange.<anonymous>.<anonymous> (EGDSDateRange.kt:203)");
                }
                C59821c.m187027b(this.f237743d, this.f237744e, interfaceC3048a, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }

        /* compiled from: EGDSDateRange.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
        /* renamed from: pa3.b$k$b */
        public static final class b extends Lambda implements Function0<Unit> {

            /* renamed from: d */
            public final /* synthetic */ Function1<Integer, Unit> f237745d;

            /* renamed from: e */
            public final /* synthetic */ int f237746e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public b(Function1<? super Integer, Unit> function1, int i14) {
                super(0);
                this.f237745d = function1;
                this.f237746e = i14;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.f237745d.invoke(Integer.valueOf(this.f237746e));
            }
        }

        /* compiled from: LazyDsl.kt */
        @Metadata(m122959d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"T", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", "invoke", "(I)Ljava/lang/Object;", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
        @SourceDebugExtension
        /* renamed from: pa3.b$k$c */
        public static final class c extends Lambda implements Function1<Integer, Object> {

            /* renamed from: d */
            public final /* synthetic */ List f237747d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(List list) {
                super(1);
                this.f237747d = list;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Object invoke(int i14) {
                this.f237747d.get(i14);
                return null;
            }
        }

        /* compiled from: LazyDsl.kt */
        @Metadata(m122959d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u000b¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"T", "Landroidx/compose/foundation/lazy/c;", "", "it", "", "invoke", "(Landroidx/compose/foundation/lazy/c;ILandroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
        @SourceDebugExtension
        /* renamed from: pa3.b$k$d */
        public static final class d extends Lambda implements Function4<InterfaceC2082c, Integer, InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ List f237748d;

            /* renamed from: e */
            public final /* synthetic */ Modifier f237749e;

            /* renamed from: f */
            public final /* synthetic */ int f237750f;

            /* renamed from: g */
            public final /* synthetic */ Function1 f237751g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(List list, Modifier modifier, int i14, Function1 function1) {
                super(4);
                this.f237748d = list;
                this.f237749e = modifier;
                this.f237750f = i14;
                this.f237751g = function1;
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
                invoke(interfaceC2082c, num.intValue(), interfaceC3048a, num2.intValue());
                return Unit.f159932a;
            }

            public final void invoke(@NotNull InterfaceC2082c interfaceC2082c, int i14, InterfaceC3048a interfaceC3048a, int i15) {
                int i16;
                boolean z14;
                if ((i15 & 6) == 0) {
                    i16 = (interfaceC3048a.mo12268t(interfaceC2082c) ? 4 : 2) | i15;
                } else {
                    i16 = i15;
                }
                if ((i15 & 48) == 0) {
                    i16 |= interfaceC3048a.mo12283y(i14) ? 32 : 16;
                }
                if ((i16 & 147) == 146 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-1091073711, i16, -1, "androidx.compose.foundation.lazy.itemsIndexed.<anonymous> (LazyDsl.kt:188)");
                }
                EGDSDateRangeAttributes eGDSDateRangeAttributes = (EGDSDateRangeAttributes) this.f237748d.get(i14);
                interfaceC3048a.mo12271u(2008228314);
                Modifier modifier = this.f237749e;
                boolean z15 = false;
                if (i14 == this.f237750f) {
                    z14 = false;
                    z15 = true;
                } else {
                    z14 = false;
                }
                interfaceC3048a.mo12271u(-1459233099);
                boolean zMo12268t = interfaceC3048a.mo12268t(this.f237751g);
                if ((((i16 & 112) ^ 48) > 32 && interfaceC3048a.mo12283y(i14)) || (i16 & 48) == 32) {
                    z14 = true;
                }
                boolean z16 = zMo12268t | z14;
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (z16 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new b(this.f237751g, i14);
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                C59820b.m186994a(eGDSDateRangeAttributes, modifier, z15, (Function0) objMo12199O, interfaceC3048a, 0);
                interfaceC3048a.mo12262r();
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public k(boolean z14, int i14, List<EGDSDateRangeAttributes> list, Modifier modifier, String str, int i15, Function1<? super Integer, Unit> function1) {
            super(1);
            this.f237736d = z14;
            this.f237737e = i14;
            this.f237738f = list;
            this.f237739g = modifier;
            this.f237740h = str;
            this.f237741i = i15;
            this.f237742j = function1;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2252x interfaceC2252x) {
            invoke2(interfaceC2252x);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC2252x LazyRow) {
            Intrinsics.checkNotNullParameter(LazyRow, "$this$LazyRow");
            if (this.f237736d) {
                InterfaceC2252x.m8446e(LazyRow, this.f237737e, null, null, C76975c.m241306c(18630351, true, new a(this.f237739g, this.f237740h)), 6, null);
                return;
            }
            List<EGDSDateRangeAttributes> list = this.f237738f;
            LazyRow.mo7967j(list.size(), null, new c(list), C76975c.m241306c(-1091073711, true, new d(list, this.f237739g, this.f237741i, this.f237742j)));
        }
    }

    /* compiled from: EGDSDateRange.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    @DebugMetadata(m123674c = "com.expediagroup.egds.components.core.composables.dateRange.EGDSDateRangeKt$EGDSDateRange$9$1", m123675f = "EGDSDateRange.kt", m123676l = {224}, m123677m = "invokeSuspend")
    /* renamed from: pa3.b$l */
    public static final class l extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f237752d;

        /* renamed from: e */
        public final /* synthetic */ LazyListState f237753e;

        /* renamed from: f */
        public final /* synthetic */ int f237754f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(LazyListState lazyListState, int i14, Continuation<? super l> continuation) {
            super(2, continuation);
            this.f237753e = lazyListState;
            this.f237754f = i14;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return new l(this.f237753e, this.f237754f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f237752d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                LazyListState lazyListState = this.f237753e;
                int i15 = this.f237754f;
                this.f237752d = 1;
                if (C59820b.m187009p(lazyListState, i15, this) == objM68194g) {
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
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((l) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: EGDSDateRange.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: pa3.b$m */
    public static final class m extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public static final m f237755d = new m();

        public m() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
        }
    }

    /* compiled from: EGDSDateRange.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u000b¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/foundation/layout/k;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/foundation/layout/k;Landroidx/compose/runtime/a;I)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: pa3.b$n */
    public static final class n extends Lambda implements Function3<InterfaceC2021k, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EGDSDateRangeAttributes f237756d;

        /* renamed from: e */
        public final /* synthetic */ boolean f237757e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n(EGDSDateRangeAttributes eGDSDateRangeAttributes, boolean z14) {
            super(3);
            this.f237756d = eGDSDateRangeAttributes;
            this.f237757e = z14;
        }

        /* renamed from: a */
        public final void m187013a(@NotNull InterfaceC2021k DateRangeButtonContainer, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(DateRangeButtonContainer, "$this$DateRangeButtonContainer");
            if ((i14 & 81) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(999821125, i14, -1, "com.expediagroup.egds.components.core.composables.dateRange.PriceAndDate.<anonymous> (EGDSDateRange.kt:378)");
            }
            Modifier modifierM7350m = C1998d1.m7350m(Modifier.INSTANCE, C18518c.f60317a.m48112A5(interfaceC3048a, C18518c.f60318b), 0.0f, 2, null);
            InterfaceC3070c.b bVarM12804g = InterfaceC3070c.INSTANCE.m12804g();
            EGDSDateRangeAttributes eGDSDateRangeAttributes = this.f237756d;
            boolean z14 = this.f237757e;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), bVarM12804g, interfaceC3048a, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7350m);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2044s c2044s = C2044s.f10280a;
            C59820b.m186996c(eGDSDateRangeAttributes.getDateText(), z14, interfaceC3048a, 0);
            C59820b.m187000g(eGDSDateRangeAttributes.getLabel(), z14, eGDSDateRangeAttributes.getTheme() == EnumC40110b.f156052e, interfaceC3048a, 0);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2021k interfaceC2021k, InterfaceC3048a interfaceC3048a, Integer num) {
            m187013a(interfaceC2021k, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSDateRange.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: pa3.b$o */
    public static final class o extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EGDSDateRangeAttributes f237758d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f237759e;

        /* renamed from: f */
        public final /* synthetic */ boolean f237760f;

        /* renamed from: g */
        public final /* synthetic */ Function0<Unit> f237761g;

        /* renamed from: h */
        public final /* synthetic */ int f237762h;

        /* renamed from: i */
        public final /* synthetic */ int f237763i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o(EGDSDateRangeAttributes eGDSDateRangeAttributes, Modifier modifier, boolean z14, Function0<Unit> function0, int i14, int i15) {
            super(2);
            this.f237758d = eGDSDateRangeAttributes;
            this.f237759e = modifier;
            this.f237760f = z14;
            this.f237761g = function0;
            this.f237762h = i14;
            this.f237763i = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C59820b.m186999f(this.f237758d, this.f237759e, this.f237760f, this.f237761g, interfaceC3048a, C53512x1.m167679a(this.f237762h | 1), this.f237763i);
        }
    }

    /* compiled from: EGDSDateRange.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: pa3.b$p */
    public static final class p extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f237764d;

        /* renamed from: e */
        public final /* synthetic */ boolean f237765e;

        /* renamed from: f */
        public final /* synthetic */ boolean f237766f;

        /* renamed from: g */
        public final /* synthetic */ int f237767g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public p(String str, boolean z14, boolean z15, int i14) {
            super(2);
            this.f237764d = str;
            this.f237765e = z14;
            this.f237766f = z15;
            this.f237767g = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C59820b.m187000g(this.f237764d, this.f237765e, this.f237766f, interfaceC3048a, C53512x1.m167679a(this.f237767g | 1));
        }
    }

    /* compiled from: EGDSDateRange.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: pa3.b$q */
    public static final class q extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public static final q f237768d = new q();

        public q() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
        }
    }

    /* compiled from: EGDSDateRange.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u000b¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/foundation/layout/k;", "", "m", "(Landroidx/compose/foundation/layout/k;Landroidx/compose/runtime/a;I)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: pa3.b$r */
    public static final class r extends Lambda implements Function3<InterfaceC2021k, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EGDSDateRangeAttributes f237769d;

        /* renamed from: e */
        public final /* synthetic */ boolean f237770e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f237771f;

        /* compiled from: EGDSDateRange.kt */
        @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Ll2/r;", "changedSize", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(J)V"}, m122961k = 3, m122962mv = {1, 9, 0})
        /* renamed from: pa3.b$r$a */
        public static final class a extends Lambda implements Function1<C42769r, Unit> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC53449i1<Float> f237772d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(InterfaceC53449i1<Float> interfaceC53449i1) {
                super(1);
                this.f237772d = interfaceC53449i1;
            }

            /* renamed from: a */
            public final void m187023a(long j14) {
                r.m187019r(this.f237772d, Float.max(C42769r.m134845f(j14), r.m187018n(this.f237772d)));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C42769r c42769r) {
                m187023a(c42769r.getPackedValue());
                return Unit.f159932a;
            }
        }

        /* compiled from: EGDSDateRange.kt */
        @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Ll2/r;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(J)V"}, m122961k = 3, m122962mv = {1, 9, 0})
        /* renamed from: pa3.b$r$b */
        public static final class b extends Lambda implements Function1<C42769r, Unit> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC53449i1<Float> f237773d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(InterfaceC53449i1<Float> interfaceC53449i1) {
                super(1);
                this.f237773d = interfaceC53449i1;
            }

            /* renamed from: a */
            public final void m187024a(long j14) {
                r.m187021w(this.f237773d, Float.max(C42769r.m134846g(j14), r.m187020v(this.f237773d)));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C42769r c42769r) {
                m187024a(c42769r.getPackedValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public r(EGDSDateRangeAttributes eGDSDateRangeAttributes, boolean z14, Function0<Unit> function0) {
            super(3);
            this.f237769d = eGDSDateRangeAttributes;
            this.f237770e = z14;
            this.f237771f = function0;
        }

        /* renamed from: n */
        public static final float m187018n(InterfaceC53449i1<Float> interfaceC53449i1) {
            return interfaceC53449i1.getValue().floatValue();
        }

        /* renamed from: r */
        public static final void m187019r(InterfaceC53449i1<Float> interfaceC53449i1, float f14) {
            interfaceC53449i1.setValue(Float.valueOf(f14));
        }

        /* renamed from: v */
        public static final float m187020v(InterfaceC53449i1<Float> interfaceC53449i1) {
            return interfaceC53449i1.getValue().floatValue();
        }

        /* renamed from: w */
        public static final void m187021w(InterfaceC53449i1<Float> interfaceC53449i1, float f14) {
            interfaceC53449i1.setValue(Float.valueOf(f14));
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2021k interfaceC2021k, InterfaceC3048a interfaceC3048a, Integer num) {
            m187022m(interfaceC2021k, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        /* renamed from: m */
        public final void m187022m(@NotNull InterfaceC2021k DateRangeButtonContainer, InterfaceC3048a interfaceC3048a, int i14) {
            Float fValueOf = Float.valueOf(0.0f);
            Intrinsics.checkNotNullParameter(DateRangeButtonContainer, "$this$DateRangeButtonContainer");
            if ((i14 & 81) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(987220100, i14, -1, "com.expediagroup.egds.components.core.composables.dateRange.SearchDateRange.<anonymous> (EGDSDateRange.kt:306)");
            }
            interfaceC3048a.mo12271u(325658496);
            Object objMo12199O = interfaceC3048a.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(fValueOf, null, 2, null);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(325660544);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = C53513x2.m167685f(fValueOf, null, 2, null);
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            InterfaceC53449i1 interfaceC53449i12 = (InterfaceC53449i1) objMo12199O2;
            interfaceC3048a.mo12262r();
            Modifier.Companion companion2 = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            Modifier modifierM7591z = C2043r1.m7591z(C1998d1.m7350m(companion2, c18518c.m48112A5(interfaceC3048a, i15), 0.0f, 2, null), 0.0f, ((InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g())).mo6766x(m187018n(interfaceC53449i1)), 0.0f, 0.0f, 13, null);
            interfaceC3048a.mo12271u(325672930);
            Object objMo12199O3 = interfaceC3048a.mo12199O();
            if (objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new a(interfaceC53449i1);
                interfaceC3048a.mo12187I(objMo12199O3);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM14163a = C3351x0.m14163a(modifierM7591z, (Function1) objMo12199O3);
            InterfaceC3070c.Companion companion3 = InterfaceC3070c.INSTANCE;
            InterfaceC3070c.b bVarM12804g = companion3.m12804g();
            EGDSDateRangeAttributes eGDSDateRangeAttributes = this.f237769d;
            boolean z14 = this.f237770e;
            Function0<Unit> function0 = this.f237771f;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), bVarM12804g, interfaceC3048a, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM14163a);
            InterfaceC3377c.Companion companion4 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion4.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion4.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion4.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion4.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion4.m14362f());
            C2044s c2044s = C2044s.f10280a;
            C59820b.m186996c(eGDSDateRangeAttributes.getDateText(), z14, interfaceC3048a, 0);
            if (z14) {
                interfaceC3048a.mo12271u(1707617411);
                Modifier modifierM7352o = C1998d1.m7352o(companion2, 0.0f, c18518c.m48111A4(interfaceC3048a, i15), 0.0f, c18518c.m48120B5(interfaceC3048a, i15), 5, null);
                interfaceC3048a.mo12271u(-1607471264);
                float fM134769v = C42759h.m134760k(((C42759h) C41123b.m123971i(C42759h.m134760k(((InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g())).mo6766x(m187020v(interfaceC53449i12))), C42759h.m134760k(c18518c.m48444q4(interfaceC3048a, i15)))).m134769v()).m134769v();
                interfaceC3048a.mo12262r();
                Modifier modifierM7574i = C2043r1.m7574i(C2043r1.m7557A(modifierM7352o, fM134769v), C42759h.m134762p(c18518c.m48183J4(interfaceC3048a, i15) * C57260b.m178530c(interfaceC3048a, 0)));
                InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion3.m12802e(), false);
                int iM167445a2 = C53447i.m167445a(interfaceC3048a, 0);
                InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a.mo12239i();
                Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a, modifierM7574i);
                Function0<InterfaceC3377c> function0M14357a2 = companion4.m14357a();
                if (interfaceC3048a.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048a.mo12250n();
                if (interfaceC3048a.getInserting()) {
                    interfaceC3048a.mo12213V(function0M14357a2);
                } else {
                    interfaceC3048a.mo12241j();
                }
                InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048a);
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7207h, companion4.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion4.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion4.m14358b();
                if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                    interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                    interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                }
                C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion4.m14362f());
                C2024l c2024l = C2024l.f10204a;
                C18449p0.m46231a(EnumC21643f.f74848f, EnumC21639b.f74831e, null, interfaceC3048a, 54, 4);
                interfaceC3048a.mo12244l();
                interfaceC3048a.mo12262r();
            } else {
                interfaceC3048a.mo12271u(1708631855);
                if (eGDSDateRangeAttributes.getLabel() != null) {
                    Modifier modifierM7556b = C2042r0.m7556b(C2043r1.m7576k(C1998d1.m7352o(companion2, 0.0f, 0.0f, 0.0f, c18518c.m48120B5(interfaceC3048a, i15), 7, null), C42759h.m134762p(c18518c.m48417n1(interfaceC3048a, i15) * C57260b.m178530c(interfaceC3048a, 0)), 0.0f, 2, null), EnumC2048t0.Max);
                    interfaceC3048a.mo12271u(-1607438500);
                    Object objMo12199O4 = interfaceC3048a.mo12199O();
                    if (objMo12199O4 == companion.m12453a()) {
                        objMo12199O4 = new b(interfaceC53449i12);
                        interfaceC3048a.mo12187I(objMo12199O4);
                    }
                    interfaceC3048a.mo12262r();
                    C18409b0.m45711a(new AbstractC72106j.c(eGDSDateRangeAttributes.getLabel(), EnumC72105i.f289076g, false, false, 0.0f, 0, null, 124, null), C3351x0.m14163a(modifierM7556b, (Function1) objMo12199O4), function0, false, interfaceC3048a, 0, 8);
                }
                interfaceC3048a.mo12262r();
            }
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: EGDSDateRange.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: pa3.b$s */
    public static final class s extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EGDSDateRangeAttributes f237774d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f237775e;

        /* renamed from: f */
        public final /* synthetic */ boolean f237776f;

        /* renamed from: g */
        public final /* synthetic */ Function0<Unit> f237777g;

        /* renamed from: h */
        public final /* synthetic */ int f237778h;

        /* renamed from: i */
        public final /* synthetic */ int f237779i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public s(EGDSDateRangeAttributes eGDSDateRangeAttributes, Modifier modifier, boolean z14, Function0<Unit> function0, int i14, int i15) {
            super(2);
            this.f237774d = eGDSDateRangeAttributes;
            this.f237775e = modifier;
            this.f237776f = z14;
            this.f237777g = function0;
            this.f237778h = i14;
            this.f237779i = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C59820b.m187001h(this.f237774d, this.f237775e, this.f237776f, this.f237777g, interfaceC3048a, C53512x1.m167679a(this.f237778h | 1), this.f237779i);
        }
    }

    /* compiled from: SafeCollector.common.kt */
    @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J!\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0007"}, m122960d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Law3/i;", "Law3/j;", "collector", "", "collect", "(Law3/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: pa3.b$t */
    public static final class t implements InterfaceC5604i<Integer> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC5604i f237780d;

        /* compiled from: Emitters.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"T", "R", "value", "", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
        @SourceDebugExtension
        /* renamed from: pa3.b$t$a */
        public static final class a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC5606j f237781d;

            /* compiled from: Emitters.kt */
            @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
            @DebugMetadata(m123674c = "com.expediagroup.egds.components.core.composables.dateRange.EGDSDateRangeKt$animateScrollSelectedItemToCenter$$inlined$filter$1$2", m123675f = "EGDSDateRange.kt", m123676l = {223}, m123677m = "emit")
            @SourceDebugExtension
            /* renamed from: pa3.b$t$a$a, reason: collision with other inner class name */
            public static final class C90041a extends ContinuationImpl {

                /* renamed from: d */
                public /* synthetic */ Object f237782d;

                /* renamed from: e */
                public int f237783e;

                public C90041a(Continuation continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(@NotNull Object obj) {
                    this.f237782d = obj;
                    this.f237783e |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(InterfaceC5606j interfaceC5606j) {
                this.f237781d = interfaceC5606j;
            }

            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            @Override // aw3.InterfaceC5606j
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(java.lang.Object r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation r6) {
                /*
                    r4 = this;
                    boolean r0 = r6 instanceof pa3.C59820b.t.a.C90041a
                    if (r0 == 0) goto L13
                    r0 = r6
                    pa3.b$t$a$a r0 = (pa3.C59820b.t.a.C90041a) r0
                    int r1 = r0.f237783e
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.f237783e = r1
                    goto L18
                L13:
                    pa3.b$t$a$a r0 = new pa3.b$t$a$a
                    r0.<init>(r6)
                L18:
                    java.lang.Object r6 = r0.f237782d
                    java.lang.Object r1 = du3.C23268a.m68194g()
                    int r2 = r0.f237783e
                    r3 = 1
                    if (r2 == 0) goto L31
                    if (r2 != r3) goto L29
                    kotlin.ResultKt.m122984b(r6)
                    goto L48
                L29:
                    java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                    java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                    r4.<init>(r5)
                    throw r4
                L31:
                    kotlin.ResultKt.m122984b(r6)
                    aw3.j r4 = r4.f237781d
                    r6 = r5
                    java.lang.Number r6 = (java.lang.Number) r6
                    int r6 = r6.intValue()
                    if (r6 <= 0) goto L48
                    r0.f237783e = r3
                    java.lang.Object r4 = r4.emit(r5, r0)
                    if (r4 != r1) goto L48
                    return r1
                L48:
                    kotlin.Unit r4 = kotlin.Unit.f159932a
                    return r4
                */
                throw new UnsupportedOperationException("Method not decompiled: pa3.C59820b.t.a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public t(InterfaceC5604i interfaceC5604i) {
            this.f237780d = interfaceC5604i;
        }

        @Override // aw3.InterfaceC5604i
        public Object collect(@NotNull InterfaceC5606j<? super Integer> interfaceC5606j, @NotNull Continuation continuation) {
            Object objCollect = this.f237780d.collect(new a(interfaceC5606j), continuation);
            return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
        }
    }

    /* compiled from: EGDSDateRange.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "g", "()Ljava/lang/Integer;"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: pa3.b$u */
    public static final class u extends Lambda implements Function0<Integer> {

        /* renamed from: d */
        public final /* synthetic */ LazyListState f237785d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public u(LazyListState lazyListState) {
            super(0);
            this.f237785d = lazyListState;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final Integer invoke() {
            return Integer.valueOf(C42769r.m134846g(this.f237785d.m7718t().mo7667b()));
        }
    }

    /* compiled from: EGDSDateRange.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@"}, m122960d2 = {"<anonymous>", "", "viewportWidth", ""}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.expediagroup.egds.components.core.composables.dateRange.EGDSDateRangeKt$animateScrollSelectedItemToCenter$4", m123675f = "EGDSDateRange.kt", m123676l = {238}, m123677m = "invokeSuspend")
    /* renamed from: pa3.b$v */
    public static final class v extends SuspendLambda implements Function2<Integer, Continuation<? super Boolean>, Object> {

        /* renamed from: d */
        public int f237786d;

        /* renamed from: e */
        public /* synthetic */ int f237787e;

        /* renamed from: f */
        public final /* synthetic */ LazyListState f237788f;

        /* renamed from: g */
        public final /* synthetic */ int f237789g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public v(LazyListState lazyListState, int i14, Continuation<? super v> continuation) {
            super(2, continuation);
            this.f237788f = lazyListState;
            this.f237789g = i14;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            v vVar = new v(this.f237788f, this.f237789g, continuation);
            vVar.f237787e = ((Number) obj).intValue();
            return vVar;
        }

        public final Object invoke(int i14, Continuation<? super Boolean> continuation) {
            return ((v) create(Integer.valueOf(i14), continuation)).invokeSuspend(Unit.f159932a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f237786d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                float size = (this.f237787e / 2.0f) - (((InterfaceC2135l) CollectionsKt.m123361v0(this.f237788f.m7718t().mo7673h())).getSize() / 2.0f);
                this.f237786d = 1;
                if (this.f237788f.m7707g(this.f237789g, -((int) size), this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Boxing.m123669a(true);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Integer num, Continuation<? super Boolean> continuation) {
            return invoke(num.intValue(), continuation);
        }
    }

    /* renamed from: a */
    public static final void m186994a(EGDSDateRangeAttributes eGDSDateRangeAttributes, Modifier modifier, boolean z14, Function0<Unit> function0, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        EGDSDateRangeAttributes eGDSDateRangeAttributes2;
        Modifier modifier2;
        boolean z15;
        Function0<Unit> function02;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-984734986);
        if ((i14 & 14) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(eGDSDateRangeAttributes) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 112) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i14 & 896) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 256 : 128;
        }
        if ((i14 & 7168) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 2048 : 1024;
        }
        if ((i15 & 5851) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            eGDSDateRangeAttributes2 = eGDSDateRangeAttributes;
            modifier2 = modifier;
            z15 = z14;
            function02 = function0;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-984734986, i15, -1, "com.expediagroup.egds.components.core.composables.dateRange.DateRangeButton (EGDSDateRange.kt:248)");
            }
            if (eGDSDateRangeAttributes.getTheme() == EnumC40110b.f156051d) {
                interfaceC3048aMo12172C.mo12271u(-1154218249);
                eGDSDateRangeAttributes2 = eGDSDateRangeAttributes;
                modifier2 = modifier;
                z15 = z14;
                function02 = function0;
                m187001h(eGDSDateRangeAttributes2, modifier2, z15, function02, interfaceC3048aMo12172C, i15 & 8190, 0);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                eGDSDateRangeAttributes2 = eGDSDateRangeAttributes;
                modifier2 = modifier;
                z15 = z14;
                function02 = function0;
                interfaceC3048aMo12172C.mo12271u(-1154038790);
                m186999f(eGDSDateRangeAttributes2, modifier2, z15, function02, interfaceC3048aMo12172C, i15 & 8190, 0);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new a(eGDSDateRangeAttributes2, modifier2, z15, function02, i14));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0249  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m186995b(boolean r27, androidx.compose.p019ui.Modifier r28, java.lang.String r29, kotlin.jvm.functions.Function0<kotlin.Unit> r30, kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.InterfaceC2021k, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r31, androidx.compose.runtime.InterfaceC3048a r32, int r33, int r34) {
        /*
            Method dump skipped, instructions count: 602
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: pa3.C59820b.m186995b(boolean, androidx.compose.ui.Modifier, java.lang.String, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function3, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: c */
    public static final void m186996c(String str, boolean z14, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-266086251);
        if ((i14 & 14) == 0) {
            i15 = i14 | (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2);
        } else {
            i15 = i14;
        }
        if ((i14 & 112) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 32 : 16;
        }
        if ((i15 & 91) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-266086251, i15, -1, "com.expediagroup.egds.components.core.composables.dateRange.DateText (EGDSDateRange.kt:454)");
            }
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C2711a4.m10603b(str, C3519q2.m15206a(C1998d1.m7352o(Modifier.INSTANCE, 0.0f, C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null), "DateText"), C59819a.f237691a.m186992c(z14, interfaceC3048aMo12172C, ((i15 >> 3) & 14) | 48), 0L, null, null, null, 0L, null, C33519j.m99518h(C33519j.INSTANCE.m99525a()), 0L, 0, false, 0, 0, null, C7835a.m32277c(C72522f.f292892a.m228528w(interfaceC3048aMo12172C, C72522f.f292893b), interfaceC3048aMo12172C, 0), interfaceC3048a2, i15 & 14, 0, 65016);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new f(str, z14, i14));
        }
    }

    /* renamed from: d */
    public static final void m186997d(@NotNull List<EGDSDateRangeAttributes> items, boolean z14, Modifier modifier, Modifier modifier2, String str, int i14, LazyListState lazyListState, int i15, InterfaceC2006f1 interfaceC2006f1, Function1<? super Integer, Unit> function1, InterfaceC3048a interfaceC3048a, int i16, int i17) {
        LazyListState lazyListStateM7737c;
        int i18;
        Intrinsics.checkNotNullParameter(items, "items");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(10647369);
        Modifier modifier3 = (i17 & 4) != 0 ? Modifier.INSTANCE : modifier;
        Modifier modifier4 = (i17 & 8) != 0 ? Modifier.INSTANCE : modifier2;
        String str2 = (i17 & 16) != 0 ? null : str;
        int i19 = (i17 & 32) != 0 ? 0 : i14;
        if ((i17 & 64) != 0) {
            i18 = i16 & (-3670017);
            lazyListStateM7737c = C2079a0.m7737c(i19, 0, interfaceC3048aMo12172C, (i16 >> 15) & 14, 2);
        } else {
            lazyListStateM7737c = lazyListState;
            i18 = i16;
        }
        int i24 = (i17 & 128) != 0 ? 16 : i15;
        InterfaceC2006f1 interfaceC2006f1M7338a = (i17 & 256) != 0 ? C1998d1.m7338a(C42759h.m134762p(0)) : interfaceC2006f1;
        Function1<? super Integer, Unit> function12 = (i17 & 512) != 0 ? j.f237735d : function1;
        if (C3049b.m12463J()) {
            C3049b.m12472S(10647369, i18, -1, "com.expediagroup.egds.components.core.composables.dateRange.EGDSDateRange (EGDSDateRange.kt:196)");
        }
        int i25 = i19;
        Function1<? super Integer, Unit> function13 = function12;
        int i26 = i18;
        C2080b.m7740b(C3519q2.m15206a(modifier3, "EGDSDateRange"), lazyListStateM7737c, interfaceC2006f1M7338a, false, null, null, null, false, new k(z14, i24, items, modifier4, str2, i25, function13), interfaceC3048aMo12172C, ((i26 >> 15) & 112) | ((i26 >> 18) & 896), 248);
        LazyListState lazyListState2 = lazyListStateM7737c;
        if (!items.isEmpty()) {
            Boolean bool = Boolean.TRUE;
            interfaceC3048aMo12172C.mo12271u(-649105016);
            boolean z15 = ((((i16 & 3670016) ^ 1572864) > 1048576 && interfaceC3048aMo12172C.mo12268t(lazyListState2)) || (i16 & 1572864) == 1048576) | ((((i16 & 458752) ^ 196608) > 131072 && interfaceC3048aMo12172C.mo12283y(i25)) || (i16 & 196608) == 131072);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z15 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new l(lazyListState2, i25, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(bool, (Function2) objMo12199O, interfaceC3048aMo12172C, 70);
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new g(items, z14, modifier3, modifier4, str2, i25, lazyListState2, i24, interfaceC2006f1M7338a, function13, i16, i17));
        }
    }

    /* renamed from: e */
    public static final void m186998e(@NotNull List<EGDSDateRangeAttributes> items, boolean z14, Modifier modifier, Modifier modifier2, String str, int i14, LazyListState lazyListState, int i15, Function1<? super Integer, Unit> function1, InterfaceC3048a interfaceC3048a, int i16, int i17) {
        LazyListState lazyListStateM7737c;
        int i18;
        Intrinsics.checkNotNullParameter(items, "items");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1191967664);
        Modifier modifier3 = (i17 & 4) != 0 ? Modifier.INSTANCE : modifier;
        Modifier modifier4 = (i17 & 8) != 0 ? Modifier.INSTANCE : modifier2;
        String str2 = (i17 & 16) != 0 ? null : str;
        int i19 = (i17 & 32) != 0 ? 0 : i14;
        if ((i17 & 64) != 0) {
            lazyListStateM7737c = C2079a0.m7737c(i19, 0, interfaceC3048aMo12172C, (i16 >> 15) & 14, 2);
            i18 = i16 & (-3670017);
        } else {
            lazyListStateM7737c = lazyListState;
            i18 = i16;
        }
        int i24 = (i17 & 128) != 0 ? 16 : i15;
        Function1<? super Integer, Unit> function12 = (i17 & 256) != 0 ? h.f237723d : function1;
        if (C3049b.m12463J()) {
            C3049b.m12472S(1191967664, i18, -1, "com.expediagroup.egds.components.core.composables.dateRange.EGDSDateRange (EGDSDateRange.kt:150)");
        }
        m186997d(items, z14, modifier3, modifier4, str2, i19, lazyListStateM7737c, i24, C1998d1.m7338a(C42759h.m134762p(0)), function12, interfaceC3048aMo12172C, (i18 & 112) | 100663304 | (i18 & 896) | (i18 & 7168) | (57344 & i18) | (458752 & i18) | (3670016 & i18) | (29360128 & i18) | ((i18 << 3) & 1879048192), 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new i(items, z14, modifier3, modifier4, str2, i19, lazyListStateM7737c, i24, function12, i16, i17));
        }
    }

    /* renamed from: f */
    public static final void m186999f(EGDSDateRangeAttributes eGDSDateRangeAttributes, Modifier modifier, boolean z14, Function0<Unit> function0, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        int i16;
        boolean z15;
        Modifier modifier2;
        Function0<Unit> function02;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-815135955);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 14) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(eGDSDateRangeAttributes) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 112) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 896) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12274v(z14) ? 256 : 128;
        }
        int i17 = i15 & 8;
        if (i17 != 0) {
            i16 |= 3072;
        } else if ((i14 & 7168) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 2048 : 1024;
        }
        if ((i16 & 5851) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            function02 = function0;
            z15 = z14;
            modifier2 = modifier;
        } else {
            if (i17 != 0) {
                function0 = m.f237755d;
            }
            Function0<Unit> function03 = function0;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-815135955, i16, -1, "com.expediagroup.egds.components.core.composables.dateRange.PriceAndDate (EGDSDateRange.kt:371)");
            }
            m186995b(z14, modifier, eGDSDateRangeAttributes.getContentDescription(), function03, C76975c.m241308e(999821125, true, new n(eGDSDateRangeAttributes, z14), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, ((i16 >> 6) & 14) | 24576 | (i16 & 112) | (i16 & 7168), 0);
            z15 = z14;
            modifier2 = modifier;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            function02 = function03;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new o(eGDSDateRangeAttributes, modifier2, z15, function02, i14, i15));
        }
    }

    /* renamed from: g */
    public static final void m187000g(String str, boolean z14, boolean z15, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        TextStyle textStyleM228532y;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-831308936);
        if ((i14 & 14) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 112) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 32 : 16;
        }
        if ((i14 & 896) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z15) ? 256 : 128;
        }
        if ((i15 & 731) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-831308936, i15, -1, "com.expediagroup.egds.components.core.composables.dateRange.PriceText (EGDSDateRange.kt:480)");
            }
            int i16 = i15 >> 3;
            long jM186993d = C59819a.f237691a.m186993d(z14, z15, interfaceC3048aMo12172C, (i16 & 112) | (i16 & 14) | 384);
            if (z15) {
                interfaceC3048aMo12172C.mo12271u(-1200159413);
                textStyleM228532y = C72522f.f292892a.m228530x(interfaceC3048aMo12172C, C72522f.f292893b);
            } else {
                interfaceC3048aMo12172C.mo12271u(-1200157917);
                textStyleM228532y = C72522f.f292892a.m228532y(interfaceC3048aMo12172C, C72522f.f292893b);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-1200156467);
            String strM223057b = str == null ? C71330i.m223057b(C18376R.string.date_range_empty_price, interfaceC3048aMo12172C, 0) : str;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C2711a4.m10603b(strM223057b, C3519q2.m15206a(C1998d1.m7352o(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b), 7, null), "PriceText"), jM186993d, 0L, null, null, null, 0L, null, C33519j.m99518h(C33519j.INSTANCE.m99525a()), 0L, 0, false, 0, 0, null, C7835a.m32277c(textStyleM228532y, interfaceC3048aMo12172C, 0), interfaceC3048a2, 0, 0, 65016);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new p(str, z14, z15, i14));
        }
    }

    /* renamed from: h */
    public static final void m187001h(EGDSDateRangeAttributes eGDSDateRangeAttributes, Modifier modifier, boolean z14, Function0<Unit> function0, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        int i16;
        boolean z15;
        Modifier modifier2;
        Function0<Unit> function02;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(944139164);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 14) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(eGDSDateRangeAttributes) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 112) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 896) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12274v(z14) ? 256 : 128;
        }
        int i17 = i15 & 8;
        if (i17 != 0) {
            i16 |= 3072;
        } else if ((i14 & 7168) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 2048 : 1024;
        }
        if ((i16 & 5851) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            function02 = function0;
            z15 = z14;
            modifier2 = modifier;
        } else {
            if (i17 != 0) {
                function0 = q.f237768d;
            }
            Function0<Unit> function03 = function0;
            if (C3049b.m12463J()) {
                C3049b.m12472S(944139164, i16, -1, "com.expediagroup.egds.components.core.composables.dateRange.SearchDateRange (EGDSDateRange.kt:299)");
            }
            m186995b(z14, modifier, eGDSDateRangeAttributes.getContentDescription(), function03, C76975c.m241308e(987220100, true, new r(eGDSDateRangeAttributes, z14, function03), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, ((i16 >> 6) & 14) | 24576 | (i16 & 112) | (i16 & 7168), 0);
            z15 = z14;
            modifier2 = modifier;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            function02 = function03;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new s(eGDSDateRangeAttributes, modifier2, z15, function02, i14, i15));
        }
    }

    /* renamed from: p */
    public static final Object m187009p(LazyListState lazyListState, int i14, Continuation<? super Unit> continuation) {
        Object objM25654E = C5608k.m25654E(new t(C53493s2.m167632s(new u(lazyListState))), new v(lazyListState, i14, null), continuation);
        return objM25654E == C23268a.m68194g() ? objM25654E : Unit.f159932a;
    }

    /* renamed from: q */
    public static final float m187010q(boolean z14, boolean z15, InterfaceC3048a interfaceC3048a, int i14) {
        float fM48433p1;
        interfaceC3048a.mo12271u(-1625336301);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1625336301, i14, -1, "com.expediagroup.egds.components.core.composables.dateRange.dateRangeContainerBorderWidth (EGDSDateRange.kt:467)");
        }
        if (z14) {
            interfaceC3048a.mo12271u(-1775268257);
            fM48433p1 = C18518c.f60317a.m48425o1(interfaceC3048a, C18518c.f60318b);
            interfaceC3048a.mo12262r();
        } else if (z15) {
            interfaceC3048a.mo12271u(-1775266372);
            fM48433p1 = C18518c.f60317a.m48409m1(interfaceC3048a, C18518c.f60318b);
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(-1775264671);
            fM48433p1 = C18518c.f60317a.m48433p1(interfaceC3048a, C18518c.f60318b);
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return fM48433p1;
    }

    /* compiled from: EGDSDateRange.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: pa3.b$h */
    public static final class h extends Lambda implements Function1<Integer, Unit> {

        /* renamed from: d */
        public static final h f237723d = new h();

        public h() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            m187011a(num.intValue());
            return Unit.f159932a;
        }

        /* renamed from: a */
        public final void m187011a(int i14) {
        }
    }

    /* compiled from: EGDSDateRange.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: pa3.b$j */
    public static final class j extends Lambda implements Function1<Integer, Unit> {

        /* renamed from: d */
        public static final j f237735d = new j();

        public j() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            m187012a(num.intValue());
            return Unit.f159932a;
        }

        /* renamed from: a */
        public final void m187012a(int i14) {
        }
    }
}
