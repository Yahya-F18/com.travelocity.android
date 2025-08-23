package oa3;

import android.content.Context;
import android.content.res.Resources;
import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.C2258n;
import androidx.compose.foundation.gestures.C1931p;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.lazy.InterfaceC2082c;
import androidx.compose.foundation.lazy.InterfaceC2252x;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.pager.PagerState;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3080h;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.graphics.InterfaceC3172f2;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.C18376R;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.CarouselElement;
import db3.EGDSColorTheme;
import du3.C23268a;
import io.ably.lib.transport.Defaults;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53429e1;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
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
import ma3.C46538a;
import ob3.C57260b;
import org.jetbrains.annotations.NotNull;
import p165d1.C21061g;
import p367k1.C38596b;
import p367k1.InterfaceC38595a;
import p396l2.C42759h;
import p396l2.C42769r;
import p396l2.InterfaceC42755d;
import p421m1.InterfaceC45853e0;
import p421m1.PointerInputChange;
import p607t1.C71330i;
import p658v0.C76975c;
import p659v1.C77024i;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: PaginationDots.kt */
@Metadata(m122959d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a+\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\b\u001aD\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0003ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u000eH\u0003¢\u0006\u0004\b\u0014\u0010\u0015\u001a=\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u00172\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00060\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u0013\u0010\u001d\u001a\u00020\u000e*\u00020\u0000H\u0002¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u0019\u0010\"\u001a\u00020!2\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0003¢\u0006\u0004\b\"\u0010#\u001a!\u0010%\u001a\u00020!2\b\u0010 \u001a\u0004\u0018\u00010\u001f2\u0006\u0010$\u001a\u00020\u0004H\u0003¢\u0006\u0004\b%\u0010&\u001ah\u0010-\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010'\u001a\u00020\u000e2\u0006\u0010(\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010*\u001a\u00020)2\u0006\u0010+\u001a\u00020)2\n\b\u0002\u0010,\u001a\u0004\u0018\u00010)2\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0003ø\u0001\u0000¢\u0006\u0004\b-\u0010.\u001ad\u00103\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010'\u001a\u00020\u000e2\u0006\u0010/\u001a\u00020\u00042\u0006\u00100\u001a\u00020)2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u00101\u001a\u00020)2\u0006\u00102\u001a\u00020)2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0003ø\u0001\u0000¢\u0006\u0004\b3\u00104\u001a.\u00107\u001a\u00020\u0002*\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010'\u001a\u00020\u000e2\u0006\u00106\u001a\u000205H\u0002ø\u0001\u0000¢\u0006\u0004\b7\u00108\u001a\u0017\u00109\u001a\u00020)2\u0006\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b9\u0010:\u001a\u0017\u0010;\u001a\u00020)2\u0006\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b;\u0010:\u001a\u001f\u0010<\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b<\u0010=\u001a\u001f\u0010>\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b>\u0010=\u001a/\u0010A\u001a\u00020\u00042\u0006\u0010?\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010@\u001a\u00020\u000eH\u0002¢\u0006\u0004\bA\u0010B\u001a/\u0010C\u001a\u00020\u00042\u0006\u0010?\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010@\u001a\u00020\u000eH\u0002¢\u0006\u0004\bC\u0010B\u001a\u000f\u0010D\u001a\u00020\u0013H\u0003¢\u0006\u0004\bD\u0010E\u001a\u000f\u0010G\u001a\u00020FH\u0003¢\u0006\u0004\bG\u0010H\u001a\u000f\u0010I\u001a\u00020FH\u0003¢\u0006\u0004\bI\u0010H\u001a\u000f\u0010J\u001a\u00020FH\u0003¢\u0006\u0004\bJ\u0010H\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006L²\u0006\f\u0010\u000f\u001a\u00020\u000e8\nX\u008a\u0084\u0002²\u0006\u000e\u0010K\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Landroidx/compose/foundation/pager/PagerState;", "pagerState", "Landroidx/compose/ui/Modifier;", "modifier", "", "visible", "", PhoneLaunchActivity.TAG, "(Landroidx/compose/foundation/pager/PagerState;Landroidx/compose/ui/Modifier;ZLandroidx/compose/runtime/a;II)V", "Landroidx/compose/foundation/lazy/LazyListState;", "dotListState", "Ll2/h;", "dotTouchTargetWidthInDp", "dotTouchTargetHeightInDp", "", "currentIndexInPager", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/foundation/pager/PagerState;Landroidx/compose/foundation/lazy/LazyListState;FFILandroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "itemCountInPager", "", "y", "(ILandroidx/compose/runtime/a;I)F", "accumulatedDragAmount", "Lxv3/o0;", "coroutineScope", "Lkotlin/Function0;", "performHaptic", "u", "(FLandroidx/compose/foundation/pager/PagerState;ILxv3/o0;Lkotlin/jvm/functions/Function0;)V", "J", "(Landroidx/compose/foundation/pager/PagerState;)I", "Ldb3/c;", "theme", "Landroidx/compose/ui/graphics/Color;", "x", "(Ldb3/c;Landroidx/compose/runtime/a;I)J", "isFocused", "w", "(Ldb3/c;ZLandroidx/compose/runtime/a;I)J", "visibleDotCount", "isLastItemFocused", "", CarouselElement.JSON_PROPERTY_NEXT_BUTTON_LABEL, "nextButtonStateDescription", "nextButtonOnClickLabel", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(FLandroidx/compose/foundation/pager/PagerState;ZIZLxv3/o0;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "isFirstItemFocused", "prevButtonOnClickLabel", "prevButtonLabel", "prevButtonStateDescription", "b", "(FIZLjava/lang/String;Landroidx/compose/foundation/pager/PagerState;Lxv3/o0;Ljava/lang/String;Ljava/lang/String;ZLandroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "Landroidx/compose/ui/graphics/f2;", "clipShape", "I", "(Landroidx/compose/ui/Modifier;FILandroidx/compose/ui/graphics/f2;)Landroidx/compose/ui/Modifier;", "D", "(Landroidx/compose/foundation/pager/PagerState;Landroidx/compose/runtime/a;I)Ljava/lang/String;", "H", "C", "(Landroidx/compose/foundation/pager/PagerState;Lxv3/o0;)V", "B", "indexOfThisDot", "centerDotIndexInWindow", "z", "(IIII)Z", "A", Defaults.ABLY_VERSION_PARAM, "(Landroidx/compose/runtime/a;I)F", "Landroidx/compose/foundation/shape/d;", "G", "(Landroidx/compose/runtime/a;I)Landroidx/compose/foundation/shape/d;", "E", "F", "enableDrag", "core_travelocityRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: oa3.a */
/* loaded from: classes7.dex */
public final class C57242a {

    /* compiled from: PaginationDots.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: oa3.a$a */
    public static final class a extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f227095d;

        /* renamed from: e */
        public final /* synthetic */ String f227096e;

        /* renamed from: f */
        public final /* synthetic */ String f227097f;

        /* renamed from: g */
        public final /* synthetic */ String f227098g;

        /* renamed from: h */
        public final /* synthetic */ PagerState f227099h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC84103o0 f227100i;

        /* compiled from: PaginationDots.kt */
        @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
        /* renamed from: oa3.a$a$a, reason: collision with other inner class name */
        public static final class C90027a extends Lambda implements Function0<Boolean> {

            /* renamed from: d */
            public final /* synthetic */ PagerState f227101d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC84103o0 f227102e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C90027a(PagerState pagerState, InterfaceC84103o0 interfaceC84103o0) {
                super(0);
                this.f227101d = pagerState;
                this.f227102e = interfaceC84103o0;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Boolean invoke() {
                C57242a.m178464C(this.f227101d, this.f227102e);
                return Boolean.TRUE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(boolean z14, String str, String str2, String str3, PagerState pagerState, InterfaceC84103o0 interfaceC84103o0) {
            super(1);
            this.f227095d = z14;
            this.f227096e = str;
            this.f227097f = str2;
            this.f227098g = str3;
            this.f227099h = pagerState;
            this.f227100i = interfaceC84103o0;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            if (this.f227095d) {
                C77035t.m241647l(semantics);
            }
            C77035t.m241591A(semantics, this.f227096e, new C90027a(this.f227099h, this.f227100i));
            C77035t.m241632d0(semantics, this.f227097f);
            C77035t.m241664t0(semantics, this.f227098g);
        }
    }

    /* compiled from: PaginationDots.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: oa3.a$b */
    public static final class b extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f227103d;

        /* renamed from: e */
        public final /* synthetic */ PagerState f227104e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC84103o0 f227105f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(boolean z14, PagerState pagerState, InterfaceC84103o0 interfaceC84103o0) {
            super(0);
            this.f227103d = z14;
            this.f227104e = pagerState;
            this.f227105f = interfaceC84103o0;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            if (this.f227103d) {
                C57242a.m178464C(this.f227104e, this.f227105f);
            }
        }
    }

    /* compiled from: PaginationDots.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: oa3.a$c */
    public static final class c extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ float f227106d;

        /* renamed from: e */
        public final /* synthetic */ PagerState f227107e;

        /* renamed from: f */
        public final /* synthetic */ boolean f227108f;

        /* renamed from: g */
        public final /* synthetic */ int f227109g;

        /* renamed from: h */
        public final /* synthetic */ boolean f227110h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC84103o0 f227111i;

        /* renamed from: j */
        public final /* synthetic */ String f227112j;

        /* renamed from: k */
        public final /* synthetic */ String f227113k;

        /* renamed from: l */
        public final /* synthetic */ String f227114l;

        /* renamed from: m */
        public final /* synthetic */ Modifier f227115m;

        /* renamed from: n */
        public final /* synthetic */ int f227116n;

        /* renamed from: o */
        public final /* synthetic */ int f227117o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(float f14, PagerState pagerState, boolean z14, int i14, boolean z15, InterfaceC84103o0 interfaceC84103o0, String str, String str2, String str3, Modifier modifier, int i15, int i16) {
            super(2);
            this.f227106d = f14;
            this.f227107e = pagerState;
            this.f227108f = z14;
            this.f227109g = i14;
            this.f227110h = z15;
            this.f227111i = interfaceC84103o0;
            this.f227112j = str;
            this.f227113k = str2;
            this.f227114l = str3;
            this.f227115m = modifier;
            this.f227116n = i15;
            this.f227117o = i16;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C57242a.m178472a(this.f227106d, this.f227107e, this.f227108f, this.f227109g, this.f227110h, this.f227111i, this.f227112j, this.f227113k, this.f227114l, this.f227115m, interfaceC3048a, C53512x1.m167679a(this.f227116n | 1), this.f227117o);
        }
    }

    /* compiled from: PaginationDots.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: oa3.a$d */
    public static final class d extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f227118d;

        /* renamed from: e */
        public final /* synthetic */ String f227119e;

        /* renamed from: f */
        public final /* synthetic */ String f227120f;

        /* renamed from: g */
        public final /* synthetic */ String f227121g;

        /* renamed from: h */
        public final /* synthetic */ PagerState f227122h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC84103o0 f227123i;

        /* compiled from: PaginationDots.kt */
        @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
        /* renamed from: oa3.a$d$a */
        public static final class a extends Lambda implements Function0<Boolean> {

            /* renamed from: d */
            public final /* synthetic */ PagerState f227124d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC84103o0 f227125e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(PagerState pagerState, InterfaceC84103o0 interfaceC84103o0) {
                super(0);
                this.f227124d = pagerState;
                this.f227125e = interfaceC84103o0;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Boolean invoke() {
                C57242a.m178463B(this.f227124d, this.f227125e);
                return Boolean.TRUE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(boolean z14, String str, String str2, String str3, PagerState pagerState, InterfaceC84103o0 interfaceC84103o0) {
            super(1);
            this.f227118d = z14;
            this.f227119e = str;
            this.f227120f = str2;
            this.f227121g = str3;
            this.f227122h = pagerState;
            this.f227123i = interfaceC84103o0;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            if (this.f227118d) {
                C77035t.m241647l(semantics);
            }
            C77035t.m241591A(semantics, this.f227119e, new a(this.f227122h, this.f227123i));
            C77035t.m241632d0(semantics, this.f227120f);
            C77035t.m241664t0(semantics, this.f227121g);
        }
    }

    /* compiled from: PaginationDots.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: oa3.a$e */
    public static final class e extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f227126d;

        /* renamed from: e */
        public final /* synthetic */ PagerState f227127e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC84103o0 f227128f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(boolean z14, PagerState pagerState, InterfaceC84103o0 interfaceC84103o0) {
            super(0);
            this.f227126d = z14;
            this.f227127e = pagerState;
            this.f227128f = interfaceC84103o0;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            if (this.f227126d) {
                C57242a.m178463B(this.f227127e, this.f227128f);
            }
        }
    }

    /* compiled from: PaginationDots.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: oa3.a$f */
    public static final class f extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ float f227129d;

        /* renamed from: e */
        public final /* synthetic */ int f227130e;

        /* renamed from: f */
        public final /* synthetic */ boolean f227131f;

        /* renamed from: g */
        public final /* synthetic */ String f227132g;

        /* renamed from: h */
        public final /* synthetic */ PagerState f227133h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC84103o0 f227134i;

        /* renamed from: j */
        public final /* synthetic */ String f227135j;

        /* renamed from: k */
        public final /* synthetic */ String f227136k;

        /* renamed from: l */
        public final /* synthetic */ boolean f227137l;

        /* renamed from: m */
        public final /* synthetic */ Modifier f227138m;

        /* renamed from: n */
        public final /* synthetic */ int f227139n;

        /* renamed from: o */
        public final /* synthetic */ int f227140o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(float f14, int i14, boolean z14, String str, PagerState pagerState, InterfaceC84103o0 interfaceC84103o0, String str2, String str3, boolean z15, Modifier modifier, int i15, int i16) {
            super(2);
            this.f227129d = f14;
            this.f227130e = i14;
            this.f227131f = z14;
            this.f227132g = str;
            this.f227133h = pagerState;
            this.f227134i = interfaceC84103o0;
            this.f227135j = str2;
            this.f227136k = str3;
            this.f227137l = z15;
            this.f227138m = modifier;
            this.f227139n = i15;
            this.f227140o = i16;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C57242a.m178473b(this.f227129d, this.f227130e, this.f227131f, this.f227132g, this.f227133h, this.f227134i, this.f227135j, this.f227136k, this.f227137l, this.f227138m, interfaceC3048a, C53512x1.m167679a(this.f227139n | 1), this.f227140o);
        }
    }

    /* compiled from: PaginationDots.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lm1/e0;", "", "<anonymous>", "(Lm1/e0;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    @DebugMetadata(m123674c = "com.expediagroup.egds.components.core.composables.carousel.paging.PaginationDotsKt$Dots$1", m123675f = "PaginationDots.kt", m123676l = {193}, m123677m = "invokeSuspend")
    /* renamed from: oa3.a$g */
    public static final class g extends SuspendLambda implements Function2<InterfaceC45853e0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f227141d;

        /* renamed from: e */
        public /* synthetic */ Object f227142e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC38595a f227143f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC53429e1 f227144g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f227145h;

        /* renamed from: i */
        public final /* synthetic */ float f227146i;

        /* renamed from: j */
        public final /* synthetic */ PagerState f227147j;

        /* renamed from: k */
        public final /* synthetic */ int f227148k;

        /* renamed from: l */
        public final /* synthetic */ InterfaceC84103o0 f227149l;

        /* compiled from: PaginationDots.kt */
        @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Ld1/g;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(J)V"}, m122961k = 3, m122962mv = {1, 9, 0})
        /* renamed from: oa3.a$g$a */
        public static final class a extends Lambda implements Function1<C21061g, Unit> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC38595a f227150d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC53429e1 f227151e;

            /* renamed from: f */
            public final /* synthetic */ InterfaceC53449i1<Boolean> f227152f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(InterfaceC38595a interfaceC38595a, InterfaceC53429e1 interfaceC53429e1, InterfaceC53449i1<Boolean> interfaceC53449i1) {
                super(1);
                this.f227150d = interfaceC38595a;
                this.f227151e = interfaceC53429e1;
                this.f227152f = interfaceC53449i1;
            }

            /* renamed from: a */
            public final void m178498a(long j14) {
                this.f227150d.mo115458a(C38596b.INSTANCE.m115461a());
                this.f227151e.mo12772k(0.0f);
                C57242a.m178476e(this.f227152f, true);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C21061g c21061g) {
                m178498a(c21061g.getPackedValue());
                return Unit.f159932a;
            }
        }

        /* compiled from: PaginationDots.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
        /* renamed from: oa3.a$g$b */
        public static final class b extends Lambda implements Function0<Unit> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC53429e1 f227153d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC53449i1<Boolean> f227154e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(InterfaceC53429e1 interfaceC53429e1, InterfaceC53449i1<Boolean> interfaceC53449i1) {
                super(0);
                this.f227153d = interfaceC53429e1;
                this.f227154e = interfaceC53449i1;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                C57242a.m178476e(this.f227154e, false);
                this.f227153d.mo12772k(0.0f);
            }
        }

        /* compiled from: PaginationDots.kt */
        @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"Lm1/x;", "change", "Ld1/g;", "dragAmount", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lm1/x;J)V"}, m122961k = 3, m122962mv = {1, 9, 0})
        /* renamed from: oa3.a$g$c */
        public static final class c extends Lambda implements Function2<PointerInputChange, C21061g, Unit> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC53429e1 f227155d;

            /* renamed from: e */
            public final /* synthetic */ float f227156e;

            /* renamed from: f */
            public final /* synthetic */ PagerState f227157f;

            /* renamed from: g */
            public final /* synthetic */ int f227158g;

            /* renamed from: h */
            public final /* synthetic */ InterfaceC84103o0 f227159h;

            /* renamed from: i */
            public final /* synthetic */ InterfaceC53449i1<Boolean> f227160i;

            /* renamed from: j */
            public final /* synthetic */ InterfaceC38595a f227161j;

            /* compiled from: PaginationDots.kt */
            @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
            /* renamed from: oa3.a$g$c$a */
            public static final class a extends Lambda implements Function0<Unit> {

                /* renamed from: d */
                public final /* synthetic */ InterfaceC38595a f227162d;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(InterfaceC38595a interfaceC38595a) {
                    super(0);
                    this.f227162d = interfaceC38595a;
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.f159932a;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    this.f227162d.mo115458a(C38596b.INSTANCE.m115462b());
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(InterfaceC53429e1 interfaceC53429e1, float f14, PagerState pagerState, int i14, InterfaceC84103o0 interfaceC84103o0, InterfaceC53449i1<Boolean> interfaceC53449i1, InterfaceC38595a interfaceC38595a) {
                super(2);
                this.f227155d = interfaceC53429e1;
                this.f227156e = f14;
                this.f227157f = pagerState;
                this.f227158g = i14;
                this.f227159h = interfaceC84103o0;
                this.f227160i = interfaceC53449i1;
                this.f227161j = interfaceC38595a;
            }

            /* renamed from: a */
            public final void m178499a(@NotNull PointerInputChange change, long j14) {
                Intrinsics.checkNotNullParameter(change, "change");
                if (C57242a.m178475d(this.f227160i)) {
                    change.m144570a();
                    InterfaceC53429e1 interfaceC53429e1 = this.f227155d;
                    interfaceC53429e1.mo12772k(interfaceC53429e1.mo12771a() + C21061g.m61896m(j14));
                    if (Math.abs(this.f227155d.mo12771a()) >= this.f227156e) {
                        C57242a.m178492u(this.f227155d.mo12771a(), this.f227157f, this.f227158g, this.f227159h, new a(this.f227161j));
                        this.f227155d.mo12772k(0.0f);
                    }
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(PointerInputChange pointerInputChange, C21061g c21061g) {
                m178499a(pointerInputChange, c21061g.getPackedValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(InterfaceC38595a interfaceC38595a, InterfaceC53429e1 interfaceC53429e1, InterfaceC53449i1<Boolean> interfaceC53449i1, float f14, PagerState pagerState, int i14, InterfaceC84103o0 interfaceC84103o0, Continuation<? super g> continuation) {
            super(2, continuation);
            this.f227143f = interfaceC38595a;
            this.f227144g = interfaceC53429e1;
            this.f227145h = interfaceC53449i1;
            this.f227146i = f14;
            this.f227147j = pagerState;
            this.f227148k = i14;
            this.f227149l = interfaceC84103o0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            g gVar = new g(this.f227143f, this.f227144g, this.f227145h, this.f227146i, this.f227147j, this.f227148k, this.f227149l, continuation);
            gVar.f227142e = obj;
            return gVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f227141d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC45853e0 interfaceC45853e0 = (InterfaceC45853e0) this.f227142e;
                a aVar = new a(this.f227143f, this.f227144g, this.f227145h);
                b bVar = new b(this.f227144g, this.f227145h);
                c cVar = new c(this.f227144g, this.f227146i, this.f227147j, this.f227148k, this.f227149l, this.f227145h, this.f227143f);
                this.f227141d = 1;
                if (C1931p.m6988j(interfaceC45853e0, aVar, bVar, null, cVar, this, 4, null) == objM68194g) {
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
        public final Object invoke(@NotNull InterfaceC45853e0 interfaceC45853e0, Continuation<? super Unit> continuation) {
            return ((g) create(interfaceC45853e0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PaginationDots.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/foundation/lazy/x;", "", "invoke", "(Landroidx/compose/foundation/lazy/x;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: oa3.a$h */
    public static final class h extends Lambda implements Function1<InterfaceC2252x, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f227163d;

        /* renamed from: e */
        public final /* synthetic */ int f227164e;

        /* renamed from: f */
        public final /* synthetic */ int f227165f;

        /* renamed from: g */
        public final /* synthetic */ float f227166g;

        /* renamed from: h */
        public final /* synthetic */ float f227167h;

        /* renamed from: i */
        public final /* synthetic */ EGDSColorTheme f227168i;

        /* compiled from: PaginationDots.kt */
        @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u000b¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Landroidx/compose/foundation/lazy/c;", "", "indexOfThisDot", "", "invoke", "(Landroidx/compose/foundation/lazy/c;ILandroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
        @SourceDebugExtension
        /* renamed from: oa3.a$h$a */
        public static final class a extends Lambda implements Function4<InterfaceC2082c, Integer, InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ int f227169d;

            /* renamed from: e */
            public final /* synthetic */ int f227170e;

            /* renamed from: f */
            public final /* synthetic */ int f227171f;

            /* renamed from: g */
            public final /* synthetic */ float f227172g;

            /* renamed from: h */
            public final /* synthetic */ float f227173h;

            /* renamed from: i */
            public final /* synthetic */ EGDSColorTheme f227174i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(int i14, int i15, int i16, float f14, float f15, EGDSColorTheme eGDSColorTheme) {
                super(4);
                this.f227169d = i14;
                this.f227170e = i15;
                this.f227171f = i16;
                this.f227172g = f14;
                this.f227173h = f15;
                this.f227174i = eGDSColorTheme;
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
                invoke(interfaceC2082c, num.intValue(), interfaceC3048a, num2.intValue());
                return Unit.f159932a;
            }

            public final void invoke(@NotNull InterfaceC2082c items, int i14, InterfaceC3048a interfaceC3048a, int i15) {
                float fM48243R0;
                float fM134762p;
                Intrinsics.checkNotNullParameter(items, "$this$items");
                if ((i15 & 112) == 0) {
                    i15 |= interfaceC3048a.mo12283y(i14) ? 32 : 16;
                }
                if ((i15 & 721) == 144 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(1044989850, i15, -1, "com.expediagroup.egds.components.core.composables.carousel.paging.Dots.<anonymous>.<anonymous>.<anonymous> (PaginationDots.kt:228)");
                }
                int i16 = this.f227169d;
                boolean z14 = i14 == i16;
                int i17 = this.f227170e / 2;
                boolean zM178462A = C57242a.m178462A(i14, this.f227171f, i16, i17);
                boolean zM178497z = C57242a.m178497z(i14, this.f227171f, this.f227169d, i17);
                if (z14) {
                    interfaceC3048a.mo12271u(-1105922219);
                    fM134762p = C18518c.f60317a.m48211N0(interfaceC3048a, C18518c.f60318b);
                    interfaceC3048a.mo12262r();
                } else {
                    interfaceC3048a.mo12271u(-728408786);
                    if (zM178497z || zM178462A) {
                        interfaceC3048a.mo12271u(-1105794158);
                        fM48243R0 = C18518c.f60317a.m48243R0(interfaceC3048a, C18518c.f60318b);
                        interfaceC3048a.mo12262r();
                    } else {
                        interfaceC3048a.mo12271u(-1105709869);
                        fM48243R0 = C18518c.f60317a.m48203M0(interfaceC3048a, C18518c.f60318b);
                        interfaceC3048a.mo12262r();
                    }
                    fM134762p = C42759h.m134762p(fM48243R0 * C57242a.m178493v(interfaceC3048a, 0));
                    interfaceC3048a.mo12262r();
                }
                Modifier.Companion companion = Modifier.INSTANCE;
                Modifier modifierM7574i = C2043r1.m7574i(C2043r1.m7557A(companion, this.f227172g), this.f227173h);
                InterfaceC3070c interfaceC3070cM12802e = InterfaceC3070c.INSTANCE.m12802e();
                EGDSColorTheme eGDSColorTheme = this.f227174i;
                InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(interfaceC3070cM12802e, false);
                int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7574i);
                InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
                Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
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
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion2.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
                if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
                C2024l c2024l = C2024l.f10204a;
                BoxKt.m7200a(C1882e.m6778d(C2043r1.m7587v(C3080h.m12843a(companion, C2329e.m8723g()), fM134762p), C57242a.m178494w(eGDSColorTheme, z14, interfaceC3048a, 0), null, 2, null), interfaceC3048a, 0);
                interfaceC3048a.mo12244l();
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(int i14, int i15, int i16, float f14, float f15, EGDSColorTheme eGDSColorTheme) {
            super(1);
            this.f227163d = i14;
            this.f227164e = i15;
            this.f227165f = i16;
            this.f227166g = f14;
            this.f227167h = f15;
            this.f227168i = eGDSColorTheme;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2252x interfaceC2252x) {
            invoke2(interfaceC2252x);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC2252x LazyRow) {
            Intrinsics.checkNotNullParameter(LazyRow, "$this$LazyRow");
            int i14 = this.f227163d;
            InterfaceC2252x.m8446e(LazyRow, i14, null, null, C76975c.m241306c(1044989850, true, new a(this.f227164e, this.f227165f, i14, this.f227166g, this.f227167h, this.f227168i)), 6, null);
        }
    }

    /* compiled from: PaginationDots.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: oa3.a$i */
    public static final class i extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ PagerState f227175d;

        /* renamed from: e */
        public final /* synthetic */ LazyListState f227176e;

        /* renamed from: f */
        public final /* synthetic */ float f227177f;

        /* renamed from: g */
        public final /* synthetic */ float f227178g;

        /* renamed from: h */
        public final /* synthetic */ int f227179h;

        /* renamed from: i */
        public final /* synthetic */ Modifier f227180i;

        /* renamed from: j */
        public final /* synthetic */ int f227181j;

        /* renamed from: k */
        public final /* synthetic */ int f227182k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(PagerState pagerState, LazyListState lazyListState, float f14, float f15, int i14, Modifier modifier, int i15, int i16) {
            super(2);
            this.f227175d = pagerState;
            this.f227176e = lazyListState;
            this.f227177f = f14;
            this.f227178g = f15;
            this.f227179h = i14;
            this.f227180i = modifier;
            this.f227181j = i15;
            this.f227182k = i16;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C57242a.m178474c(this.f227175d, this.f227176e, this.f227177f, this.f227178g, this.f227179h, this.f227180i, interfaceC3048a, C53512x1.m167679a(this.f227181j | 1), this.f227182k);
        }
    }

    /* compiled from: PaginationDots.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: oa3.a$j */
    public static final class j extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ PagerState f227183d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f227184e;

        /* renamed from: f */
        public final /* synthetic */ boolean f227185f;

        /* renamed from: g */
        public final /* synthetic */ int f227186g;

        /* renamed from: h */
        public final /* synthetic */ int f227187h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(PagerState pagerState, Modifier modifier, boolean z14, int i14, int i15) {
            super(2);
            this.f227183d = pagerState;
            this.f227184e = modifier;
            this.f227185f = z14;
            this.f227186g = i14;
            this.f227187h = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C57242a.m178477f(this.f227183d, this.f227184e, this.f227185f, interfaceC3048a, C53512x1.m167679a(this.f227186g | 1), this.f227187h);
        }
    }

    /* compiled from: PaginationDots.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    @DebugMetadata(m123674c = "com.expediagroup.egds.components.core.composables.carousel.paging.PaginationDotsKt$PaginationDots$2$1", m123675f = "PaginationDots.kt", m123676l = {90}, m123677m = "invokeSuspend")
    /* renamed from: oa3.a$k */
    public static final class k extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f227188d;

        /* renamed from: e */
        public final /* synthetic */ LazyListState f227189e;

        /* renamed from: f */
        public final /* synthetic */ float f227190f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC53426d3<Integer> f227191g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(LazyListState lazyListState, float f14, InterfaceC53426d3<Integer> interfaceC53426d3, Continuation<? super k> continuation) {
            super(2, continuation);
            this.f227189e = lazyListState;
            this.f227190f = f14;
            this.f227191g = interfaceC53426d3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return new k(this.f227189e, this.f227190f, this.f227191g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f227188d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                long jMo7667b = this.f227189e.m7718t().mo7667b();
                LazyListState lazyListState = this.f227189e;
                int iM178478g = C57242a.m178478g(this.f227191g);
                int iM134846g = (int) ((this.f227190f / 2) - (C42769r.m134846g(jMo7667b) / 2));
                this.f227188d = 1;
                if (lazyListState.m7707g(iM178478g, iM134846g, this) == objM68194g) {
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
            return ((k) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PaginationDots.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: oa3.a$l */
    public static final class l extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ PagerState f227192d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f227193e;

        /* renamed from: f */
        public final /* synthetic */ boolean f227194f;

        /* renamed from: g */
        public final /* synthetic */ int f227195g;

        /* renamed from: h */
        public final /* synthetic */ int f227196h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(PagerState pagerState, Modifier modifier, boolean z14, int i14, int i15) {
            super(2);
            this.f227192d = pagerState;
            this.f227193e = modifier;
            this.f227194f = z14;
            this.f227195g = i14;
            this.f227196h = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C57242a.m178477f(this.f227192d, this.f227193e, this.f227194f, interfaceC3048a, C53512x1.m167679a(this.f227195g | 1), this.f227196h);
        }
    }

    /* compiled from: PaginationDots.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "g", "()Ljava/lang/Integer;"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: oa3.a$m */
    public static final class m extends Lambda implements Function0<Integer> {

        /* renamed from: d */
        public final /* synthetic */ PagerState f227197d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(PagerState pagerState) {
            super(0);
            this.f227197d = pagerState;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final Integer invoke() {
            return Integer.valueOf(this.f227197d.getCurrentPage());
        }
    }

    /* compiled from: PaginationDots.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    @DebugMetadata(m123674c = "com.expediagroup.egds.components.core.composables.carousel.paging.PaginationDotsKt$moveCarouselBackward$1", m123675f = "PaginationDots.kt", m123676l = {484}, m123677m = "invokeSuspend")
    /* renamed from: oa3.a$n */
    public static final class n extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f227198d;

        /* renamed from: e */
        public final /* synthetic */ PagerState f227199e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n(PagerState pagerState, Continuation<? super n> continuation) {
            super(2, continuation);
            this.f227199e = pagerState;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return new n(this.f227199e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f227198d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                PagerState pagerState = this.f227199e;
                int currentPage = pagerState.getCurrentPage() - 1;
                this.f227198d = 1;
                if (PagerState.animateScrollToPage$default(pagerState, currentPage, 0.0f, null, this, 6, null) == objM68194g) {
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
            return ((n) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PaginationDots.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    @DebugMetadata(m123674c = "com.expediagroup.egds.components.core.composables.carousel.paging.PaginationDotsKt$moveCarouselForward$1", m123675f = "PaginationDots.kt", m123676l = {475}, m123677m = "invokeSuspend")
    /* renamed from: oa3.a$o */
    public static final class o extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f227200d;

        /* renamed from: e */
        public final /* synthetic */ PagerState f227201e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o(PagerState pagerState, Continuation<? super o> continuation) {
            super(2, continuation);
            this.f227201e = pagerState;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return new o(this.f227201e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f227200d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                PagerState pagerState = this.f227201e;
                int currentPage = pagerState.getCurrentPage() + 1;
                this.f227200d = 1;
                if (PagerState.animateScrollToPage$default(pagerState, currentPage, 0.0f, null, this, 6, null) == objM68194g) {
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
            return ((o) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PaginationDots.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)Landroidx/compose/ui/Modifier;"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: oa3.a$p */
    public static final class p extends Lambda implements Function3<Modifier, InterfaceC3048a, Integer, Modifier> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC3172f2 f227202d;

        /* renamed from: e */
        public final /* synthetic */ float f227203e;

        /* renamed from: f */
        public final /* synthetic */ int f227204f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public p(InterfaceC3172f2 interfaceC3172f2, float f14, int i14) {
            super(3);
            this.f227202d = interfaceC3172f2;
            this.f227203e = f14;
            this.f227204f = i14;
        }

        @NotNull
        /* renamed from: a */
        public final Modifier m178501a(@NotNull Modifier composed, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(composed, "$this$composed");
            interfaceC3048a.mo12271u(1202762119);
            if (C3049b.m12463J()) {
                C3049b.m12472S(1202762119, i14, -1, "com.expediagroup.egds.components.core.composables.carousel.paging.touchTargetShape.<anonymous> (PaginationDots.kt:426)");
            }
            Modifier modifierM12843a = C3080h.m12843a(composed, this.f227202d);
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            Modifier modifierM7589x = C2043r1.m7589x(modifierM12843a, C42759h.m134762p(C42759h.m134762p(C42759h.m134762p(C42759h.m134762p(this.f227203e * this.f227204f) / 2) + c18518c.m48128C5(interfaceC3048a, i15)) + c18518c.m48469t5(interfaceC3048a, i15)), c18518c.m48428o4(interfaceC3048a, i15));
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return modifierM7589x;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Modifier invoke(Modifier modifier, InterfaceC3048a interfaceC3048a, Integer num) {
            return m178501a(modifier, interfaceC3048a, num.intValue());
        }
    }

    /* renamed from: A */
    public static final boolean m178462A(int i14, int i15, int i16, int i17) {
        return i15 > 5 && i16 < (i15 - i17) - 1 && i14 >= Math.max(i16 + i17, 4);
    }

    /* renamed from: B */
    public static final void m178463B(PagerState pagerState, InterfaceC84103o0 interfaceC84103o0) {
        C84086k.m264625d(interfaceC84103o0, null, null, new n(pagerState, null), 3, null);
    }

    /* renamed from: C */
    public static final void m178464C(PagerState pagerState, InterfaceC84103o0 interfaceC84103o0) {
        C84086k.m264625d(interfaceC84103o0, null, null, new o(pagerState, null), 3, null);
    }

    /* renamed from: D */
    public static final String m178465D(PagerState pagerState, InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
        interfaceC3048a.mo12271u(-1723655541);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1723655541, i14, -1, "com.expediagroup.egds.components.core.composables.carousel.paging.nextButtonStateDescription (PaginationDots.kt:440)");
        }
        Context context = (Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
        boolean z14 = pagerState.getCurrentPage() == pagerState.getPageCount() - 1;
        String strM146563a = C46538a.m146563a(context, pagerState.getCurrentPage(), pagerState.getPageCount());
        String strM223057b = C71330i.m223057b(C18376R.string.accessibility_pagination_dots_carousel_end_announcement_label, interfaceC3048a, 0);
        if (!z14) {
            strM223057b = "";
        }
        String str = strM146563a + " " + strM223057b;
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return str;
    }

    /* renamed from: E */
    public static final RoundedCornerShape m178466E(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-1358896389);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1358896389, i14, -1, "com.expediagroup.egds.components.core.composables.carousel.paging.pillLeftHalfTouchTargetShape (PaginationDots.kt:526)");
        }
        C18518c c18518c = C18518c.f60317a;
        int i15 = C18518c.f60318b;
        RoundedCornerShape roundedCornerShapeM8722f = C2329e.m8722f(c18518c.m48379i3(interfaceC3048a, i15), 0.0f, 0.0f, c18518c.m48379i3(interfaceC3048a, i15), 6, null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return roundedCornerShapeM8722f;
    }

    /* renamed from: F */
    public static final RoundedCornerShape m178467F(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(1972031284);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1972031284, i14, -1, "com.expediagroup.egds.components.core.composables.carousel.paging.pillRightHalfTouchTargetShape (PaginationDots.kt:532)");
        }
        C18518c c18518c = C18518c.f60317a;
        int i15 = C18518c.f60318b;
        RoundedCornerShape roundedCornerShapeM8722f = C2329e.m8722f(0.0f, c18518c.m48379i3(interfaceC3048a, i15), c18518c.m48379i3(interfaceC3048a, i15), 0.0f, 9, null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return roundedCornerShapeM8722f;
    }

    /* renamed from: G */
    public static final RoundedCornerShape m178468G(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-1875732077);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1875732077, i14, -1, "com.expediagroup.egds.components.core.composables.carousel.paging.pillShape (PaginationDots.kt:523)");
        }
        RoundedCornerShape roundedCornerShapeM8720d = C2329e.m8720d(C18518c.f60317a.m48379i3(interfaceC3048a, C18518c.f60318b));
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return roundedCornerShapeM8720d;
    }

    /* renamed from: H */
    public static final String m178469H(PagerState pagerState, InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
        interfaceC3048a.mo12271u(-960328885);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-960328885, i14, -1, "com.expediagroup.egds.components.core.composables.carousel.paging.prevButtonStateDescription (PaginationDots.kt:456)");
        }
        Context context = (Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
        boolean z14 = pagerState.getCurrentPage() == 0;
        String strM146563a = C46538a.m146563a(context, pagerState.getCurrentPage(), pagerState.getPageCount());
        String strM223057b = C71330i.m223057b(C18376R.string.accessibility_pagination_dots_carousel_start_announcement_label, interfaceC3048a, 0);
        if (!z14) {
            strM223057b = "";
        }
        String str = strM146563a + " " + strM223057b;
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return str;
    }

    /* renamed from: I */
    public static final Modifier m178470I(Modifier modifier, float f14, int i14, InterfaceC3172f2 interfaceC3172f2) {
        return C3093f.m12880c(modifier, null, new p(interfaceC3172f2, f14, i14), 1, null);
    }

    /* renamed from: J */
    public static final int m178471J(PagerState pagerState) {
        return C41123b.m123974l(pagerState.getPageCount(), 5);
    }

    /* renamed from: a */
    public static final void m178472a(float f14, PagerState pagerState, boolean z14, int i14, boolean z15, InterfaceC84103o0 interfaceC84103o0, String str, String str2, String str3, Modifier modifier, InterfaceC3048a interfaceC3048a, int i15, int i16) {
        int i17;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(278558317);
        String str4 = (i16 & 256) != 0 ? null : str3;
        Modifier modifier2 = (i16 & 512) != 0 ? Modifier.INSTANCE : modifier;
        if (C3049b.m12463J()) {
            i17 = i15;
            C3049b.m12472S(278558317, i17, -1, "com.expediagroup.egds.components.core.composables.carousel.paging.DotButtonNext (PaginationDots.kt:335)");
        } else {
            i17 = i15;
        }
        Modifier modifierM15206a = C3519q2.m15206a(C2258n.m8470c(C77028m.m241498f(m178470I(modifier2, f14, i14, m178467F(interfaceC3048aMo12172C, 0)), false, new a(z15, str4, str, str2, pagerState, interfaceC84103o0), 1, null), !z15, str4, C77024i.m241438h(C77024i.INSTANCE.m241445a()), new b(z14, pagerState, interfaceC84103o0)), "pagingDotNextTouchTarget");
        InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
        int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
        InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
        Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
        InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
        Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
        if (interfaceC3048aMo12172C.mo12178E() == null) {
            C53447i.m167447c();
        }
        interfaceC3048aMo12172C.mo12250n();
        if (interfaceC3048aMo12172C.getInserting()) {
            interfaceC3048aMo12172C.mo12213V(function0M14357a);
        } else {
            interfaceC3048aMo12172C.mo12241j();
        }
        InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion.m14361e());
        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
        Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
        if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
            interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
            interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
        }
        C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
        C2024l c2024l = C2024l.f10204a;
        interfaceC3048aMo12172C.mo12244l();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new c(f14, pagerState, z14, i14, z15, interfaceC84103o0, str, str2, str4, modifier2, i17, i16));
        }
    }

    /* renamed from: b */
    public static final void m178473b(float f14, int i14, boolean z14, String str, PagerState pagerState, InterfaceC84103o0 interfaceC84103o0, String str2, String str3, boolean z15, Modifier modifier, InterfaceC3048a interfaceC3048a, int i15, int i16) {
        int i17;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-145410709);
        Modifier modifier2 = (i16 & 512) != 0 ? Modifier.INSTANCE : modifier;
        if (C3049b.m12463J()) {
            i17 = i15;
            C3049b.m12472S(-145410709, i17, -1, "com.expediagroup.egds.components.core.composables.carousel.paging.DotButtonPrevious (PaginationDots.kt:384)");
        } else {
            i17 = i15;
        }
        Modifier modifierM15206a = C3519q2.m15206a(C2258n.m8470c(C77028m.m241498f(m178470I(modifier2, f14, i14, m178466E(interfaceC3048aMo12172C, 0)), false, new d(z14, str, str2, str3, pagerState, interfaceC84103o0), 1, null), !z14, str, C77024i.m241438h(C77024i.INSTANCE.m241445a()), new e(z15, pagerState, interfaceC84103o0)), "pagingDotPreviousTouchTarget");
        InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
        int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
        InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
        Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
        InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
        Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
        if (interfaceC3048aMo12172C.mo12178E() == null) {
            C53447i.m167447c();
        }
        interfaceC3048aMo12172C.mo12250n();
        if (interfaceC3048aMo12172C.getInserting()) {
            interfaceC3048aMo12172C.mo12213V(function0M14357a);
        } else {
            interfaceC3048aMo12172C.mo12241j();
        }
        InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion.m14361e());
        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
        Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
        if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
            interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
            interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
        }
        C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
        C2024l c2024l = C2024l.f10204a;
        interfaceC3048aMo12172C.mo12244l();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new f(f14, i14, z14, str, pagerState, interfaceC84103o0, str2, str3, z15, modifier2, i17, i16));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:115:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01f5  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m178474c(androidx.compose.foundation.pager.PagerState r24, androidx.compose.foundation.lazy.LazyListState r25, float r26, float r27, int r28, androidx.compose.p019ui.Modifier r29, androidx.compose.runtime.InterfaceC3048a r30, int r31, int r32) {
        /*
            Method dump skipped, instructions count: 606
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: oa3.C57242a.m178474c(androidx.compose.foundation.pager.PagerState, androidx.compose.foundation.lazy.LazyListState, float, float, int, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: d */
    public static final boolean m178475d(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: e */
    public static final void m178476e(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* JADX WARN: Removed duplicated region for block: B:120:0x036c  */
    /* JADX WARN: Removed duplicated region for block: B:123:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00af  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m178477f(@org.jetbrains.annotations.NotNull androidx.compose.foundation.pager.PagerState r28, androidx.compose.p019ui.Modifier r29, boolean r30, androidx.compose.runtime.InterfaceC3048a r31, int r32, int r33) {
        /*
            Method dump skipped, instructions count: 891
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: oa3.C57242a.m178477f(androidx.compose.foundation.pager.PagerState, androidx.compose.ui.Modifier, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: g */
    public static final int m178478g(InterfaceC53426d3<Integer> interfaceC53426d3) {
        return interfaceC53426d3.getValue().intValue();
    }

    /* renamed from: u */
    public static final void m178492u(float f14, PagerState pagerState, int i14, InterfaceC84103o0 interfaceC84103o0, Function0<Unit> function0) {
        int currentPage = pagerState.getCurrentPage();
        int iM123979q = C41123b.m123979q(f14 > 0.0f ? currentPage + 1 : currentPage - 1, 0, i14 - 1);
        if (iM123979q > currentPage) {
            function0.invoke();
            m178464C(pagerState, interfaceC84103o0);
        } else if (iM123979q < currentPage) {
            function0.invoke();
            m178463B(pagerState, interfaceC84103o0);
        }
    }

    /* renamed from: v */
    public static final float m178493v(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(1369324629);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1369324629, i14, -1, "com.expediagroup.egds.components.core.composables.carousel.paging.cappedFontScaleForDots (PaginationDots.kt:520)");
        }
        float fM123973k = C41123b.m123973k(C57260b.m178530c(interfaceC3048a, 0), 1.5f);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return fM123973k;
    }

    /* renamed from: w */
    public static final long m178494w(EGDSColorTheme eGDSColorTheme, boolean z14, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-583515584);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-583515584, i14, -1, "com.expediagroup.egds.components.core.composables.carousel.paging.dotColor (PaginationDots.kt:314)");
        }
        Color colorM13116j = eGDSColorTheme != null ? Color.m13116j(Color.m13120n(eGDSColorTheme.getOnOverlay(), 0.75f, 0.0f, 0.0f, 0.0f, 14, null)) : null;
        interfaceC3048a.mo12271u(742953529);
        long jM47576g4 = colorM13116j == null ? C18516a.f60310a.m47576g4(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
        interfaceC3048a.mo12262r();
        Color colorM13116j2 = eGDSColorTheme != null ? Color.m13116j(Color.m13120n(eGDSColorTheme.getOverlay(), 0.75f, 0.0f, 0.0f, 0.0f, 14, null)) : null;
        long jM47549f4 = colorM13116j2 == null ? C18516a.f60310a.m47549f4(interfaceC3048a, C18516a.f60311b) : colorM13116j2.getValue();
        if (!z14) {
            jM47576g4 = jM47549f4;
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM47576g4;
    }

    /* renamed from: x */
    public static final long m178495x(EGDSColorTheme eGDSColorTheme, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-788134568);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-788134568, i14, -1, "com.expediagroup.egds.components.core.composables.carousel.paging.dotsPillBackgroundColor (PaginationDots.kt:306)");
        }
        Color colorM13116j = eGDSColorTheme != null ? Color.m13116j(Color.m13120n(eGDSColorTheme.getOverlay(), 0.64f, 0.0f, 0.0f, 0.0f, 14, null)) : null;
        long jM47995w2 = colorM13116j == null ? C18516a.f60310a.m47995w2(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM47995w2;
    }

    /* renamed from: y */
    public static final float m178496y(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        interfaceC3048a.mo12271u(1443247338);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1443247338, i15, -1, "com.expediagroup.egds.components.core.composables.carousel.paging.dragThreshold (PaginationDots.kt:272)");
        }
        InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g());
        interfaceC3048a.mo12271u(31496211);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = Float.valueOf(interfaceC42755d.mo6765w1(C42759h.m134762p(C42759h.m134762p(C42759h.m134762p(80) / C41123b.m123969g(i14, 1)) + C42759h.m134762p(10))));
            interfaceC3048a.mo12187I(objMo12199O);
        }
        float fFloatValue = ((Number) objMo12199O).floatValue();
        interfaceC3048a.mo12262r();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return fFloatValue;
    }

    /* renamed from: z */
    public static final boolean m178497z(int i14, int i15, int i16, int i17) {
        return i15 > 5 && i16 > i17 && i14 <= Math.min(i16 - i17, i15 - 5);
    }
}
