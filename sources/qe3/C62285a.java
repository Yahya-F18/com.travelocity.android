package qe3;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.pager.C2275a0;
import androidx.compose.foundation.pager.C2287l;
import androidx.compose.foundation.pager.InterfaceC2281f;
import androidx.compose.foundation.pager.InterfaceC2296u;
import androidx.compose.foundation.pager.PagerState;
import androidx.compose.material.C2733e2;
import androidx.compose.material.C2738f2;
import androidx.compose.material.EnumC2743g2;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.AbstractC4126q;
import androidx.view.InterfaceC4139u;
import androidx.view.InterfaceC4149x;
import aw3.C5608k;
import aw3.InterfaceC5604i;
import cd3.AbstractC7990d;
import com.expedia.bookings.launch.referral.ShortJourneyConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import hb3.C31810g;
import java.util.List;
import kotlin.C53423d0;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53473n2;
import kotlin.C53493s2;
import kotlin.C53498u;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.InterfaceC53418c0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53434f1;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import qe3.C62285a;
import se3.C68620a;
import ue3.C75572a;
import ve3.EGDSTeamVideoGestureAccessibilityData;
import ve3.InterfaceC77729e;
import xv3.C84086k;
import xv3.InterfaceC84103o0;
import za3.C87004d;

/* compiled from: EGDSTeamCarouselVerticalNavigation.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u001b\u001a¯\u0001\u0010\u0014\u001a\u00020\u00042@\u0010\u0006\u001a<\u00128\u00126\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\u00040\u00010\u00002\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f28\b\u0002\u0010\u0013\u001a2\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00020\u00040\u000eH\u0007¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u008f\u0001\u0010 \u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u00072\u000e\b\u0002\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0007¢\u0006\u0004\b \u0010!\u001aE\u0010$\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u00022\u000e\b\u0002\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0014\b\u0002\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00040\u0005H\u0007¢\u0006\u0004\b$\u0010%¨\u0006*²\u0006\u000e\u0010&\u001a\u00020\u00078\n@\nX\u008a\u008e\u0002²\u0006\f\u0010\u001a\u001a\u00020\u00078\nX\u008a\u0084\u0002²\u0006\f\u0010\u0016\u001a\u00020\u00028\nX\u008a\u0084\u0002²\u0006\u000e\u0010'\u001a\u00020\u00028\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010(\u001a\u00020\u00028\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010)\u001a\u00020\u00028\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"", "Lkotlin/Function4;", "", "Lkotlin/Function0;", "", "Lkotlin/Function1;", "items", "", "initialPageIndex", "isAccessibilityControlsEnabled", "Lve3/a;", "accessibilityData", "Lue3/a;", "viewModel", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "previousPageIndex", "currentIndex", "onPageChanged", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/util/List;IZLve3/a;Lue3/a;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "isAccessibilityEnabled", "videoState", "videoMuteState", "currentPage", "pageCount", "onToggleVideoState", "onToggleMuteState", "onNext", "onPrevious", "onToggleAccessibility", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(ZLve3/a;ZZIILkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;III)V", "onClosed", "onToggleAccessibilityMenu", "b", "(Lve3/a;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "previousPage", "isVideoPlaying", "isVideoMuted", "isVideoVisible", "one-graph_travelocityRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: qe3.a */
/* loaded from: classes9.dex */
public final class C62285a {

    /* compiled from: EGDSTeamCarouselVerticalNavigation.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: qe3.a$a */
    public static final class a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f247975d;

        /* renamed from: e */
        public final /* synthetic */ EGDSTeamVideoGestureAccessibilityData f247976e;

        /* renamed from: f */
        public final /* synthetic */ boolean f247977f;

        /* renamed from: g */
        public final /* synthetic */ boolean f247978g;

        /* renamed from: h */
        public final /* synthetic */ int f247979h;

        /* renamed from: i */
        public final /* synthetic */ int f247980i;

        /* renamed from: j */
        public final /* synthetic */ Function0<Unit> f247981j;

        /* renamed from: k */
        public final /* synthetic */ Function0<Unit> f247982k;

        /* renamed from: l */
        public final /* synthetic */ Function0<Unit> f247983l;

        /* renamed from: m */
        public final /* synthetic */ Function0<Unit> f247984m;

        /* renamed from: n */
        public final /* synthetic */ Function0<Unit> f247985n;

        /* renamed from: o */
        public final /* synthetic */ int f247986o;

        /* renamed from: p */
        public final /* synthetic */ int f247987p;

        /* renamed from: q */
        public final /* synthetic */ int f247988q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(boolean z14, EGDSTeamVideoGestureAccessibilityData eGDSTeamVideoGestureAccessibilityData, boolean z15, boolean z16, int i14, int i15, Function0<Unit> function0, Function0<Unit> function02, Function0<Unit> function03, Function0<Unit> function04, Function0<Unit> function05, int i16, int i17, int i18) {
            super(2);
            this.f247975d = z14;
            this.f247976e = eGDSTeamVideoGestureAccessibilityData;
            this.f247977f = z15;
            this.f247978g = z16;
            this.f247979h = i14;
            this.f247980i = i15;
            this.f247981j = function0;
            this.f247982k = function02;
            this.f247983l = function03;
            this.f247984m = function04;
            this.f247985n = function05;
            this.f247986o = i16;
            this.f247987p = i17;
            this.f247988q = i18;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C62285a.m194034a(this.f247975d, this.f247976e, this.f247977f, this.f247978g, this.f247979h, this.f247980i, this.f247981j, this.f247982k, this.f247983l, this.f247984m, this.f247985n, interfaceC3048a, C53512x1.m167679a(this.f247986o | 1), C53512x1.m167679a(this.f247987p), this.f247988q);
        }
    }

    /* compiled from: EGDSTeamCarouselVerticalNavigation.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: qe3.a$a0 */
    public static final class a0 extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function0<Unit> f247989d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a0(Function0<Unit> function0) {
            super(0);
            this.f247989d = function0;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.f247989d.invoke();
        }
    }

    /* compiled from: EGDSTeamCarouselVerticalNavigation.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: qe3.a$b */
    public static final class b extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public static final b f247990d = new b();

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

    /* compiled from: EGDSTeamCarouselVerticalNavigation.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: qe3.a$b0 */
    public static final class b0 extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f247991d;

        /* renamed from: e */
        public final /* synthetic */ EGDSTeamVideoGestureAccessibilityData f247992e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b0(boolean z14, EGDSTeamVideoGestureAccessibilityData eGDSTeamVideoGestureAccessibilityData) {
            super(1);
            this.f247991d = z14;
            this.f247992e = eGDSTeamVideoGestureAccessibilityData;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            if (this.f247991d) {
                this.f247992e.getMoreOptionControls().getHideAccessibility();
            } else {
                this.f247992e.getMoreOptionControls().getShowAccessibility();
            }
        }
    }

    /* compiled from: EGDSTeamCarouselVerticalNavigation.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: qe3.a$c */
    public static final class c extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public static final c f247993d = new c();

        public c() {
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

    /* compiled from: EGDSTeamCarouselVerticalNavigation.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: qe3.a$c0 */
    public static final class c0 extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function1<Boolean, Unit> f247994d;

        /* renamed from: e */
        public final /* synthetic */ boolean f247995e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c0(Function1<? super Boolean, Unit> function1, boolean z14) {
            super(0);
            this.f247994d = function1;
            this.f247995e = z14;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.f247994d.invoke(Boolean.valueOf(!this.f247995e));
        }
    }

    /* compiled from: EGDSTeamCarouselVerticalNavigation.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: qe3.a$d */
    public static final class d extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public static final d f247996d = new d();

        public d() {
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

    /* compiled from: EGDSTeamCarouselVerticalNavigation.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: qe3.a$d0 */
    public static final class d0 extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EGDSTeamVideoGestureAccessibilityData f247997d;

        /* renamed from: e */
        public final /* synthetic */ boolean f247998e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f247999f;

        /* renamed from: g */
        public final /* synthetic */ Function1<Boolean, Unit> f248000g;

        /* renamed from: h */
        public final /* synthetic */ int f248001h;

        /* renamed from: i */
        public final /* synthetic */ int f248002i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public d0(EGDSTeamVideoGestureAccessibilityData eGDSTeamVideoGestureAccessibilityData, boolean z14, Function0<Unit> function0, Function1<? super Boolean, Unit> function1, int i14, int i15) {
            super(2);
            this.f247997d = eGDSTeamVideoGestureAccessibilityData;
            this.f247998e = z14;
            this.f247999f = function0;
            this.f248000g = function1;
            this.f248001h = i14;
            this.f248002i = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C62285a.m194035b(this.f247997d, this.f247998e, this.f247999f, this.f248000g, interfaceC3048a, C53512x1.m167679a(this.f248001h | 1), this.f248002i);
        }
    }

    /* compiled from: EGDSTeamCarouselVerticalNavigation.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: qe3.a$e */
    public static final class e extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public static final e f248003d = new e();

        public e() {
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

    /* compiled from: EGDSTeamCarouselVerticalNavigation.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: qe3.a$f */
    public static final class f extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public static final f f248005d = new f();

        public f() {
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

    /* compiled from: EGDSTeamCarouselVerticalNavigation.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: qe3.a$f0 */
    public static final class f0 extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EGDSTeamVideoGestureAccessibilityData f248006d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53426d3<Boolean> f248007e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC84103o0 f248008f;

        /* renamed from: g */
        public final /* synthetic */ C2738f2 f248009g;

        /* renamed from: h */
        public final /* synthetic */ C75572a f248010h;

        /* renamed from: i */
        public final /* synthetic */ SharedPreferences f248011i;

        /* compiled from: EGDSTeamCarouselVerticalNavigation.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
        /* renamed from: qe3.a$f0$a */
        public static final class a extends Lambda implements Function0<Unit> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC84103o0 f248012d;

            /* renamed from: e */
            public final /* synthetic */ C2738f2 f248013e;

            /* compiled from: EGDSTeamCarouselVerticalNavigation.kt */
            @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
            @DebugMetadata(m123674c = "com.expediagroup.egds.components.one_graph.composables.carousel.EGDSTeamCarouselVerticalNavigationKt$EGDSTeamCarouselVerticalNavigation$2$1$1", m123675f = "EGDSTeamCarouselVerticalNavigation.kt", m123676l = {123}, m123677m = "invokeSuspend")
            /* renamed from: qe3.a$f0$a$a, reason: collision with other inner class name */
            public static final class C90062a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

                /* renamed from: d */
                public int f248014d;

                /* renamed from: e */
                public final /* synthetic */ C2738f2 f248015e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C90062a(C2738f2 c2738f2, Continuation<? super C90062a> continuation) {
                    super(2, continuation);
                    this.f248015e = c2738f2;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @NotNull
                public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                    return new C90062a(this.f248015e, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(@NotNull Object obj) {
                    Object objM68194g = C23268a.m68194g();
                    int i14 = this.f248014d;
                    if (i14 == 0) {
                        ResultKt.m122984b(obj);
                        C2738f2 c2738f2 = this.f248015e;
                        this.f248014d = 1;
                        if (c2738f2.m10810j(this) == objM68194g) {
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
                    return ((C90062a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(InterfaceC84103o0 interfaceC84103o0, C2738f2 c2738f2) {
                super(0);
                this.f248012d = interfaceC84103o0;
                this.f248013e = c2738f2;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                C84086k.m264625d(this.f248012d, null, null, new C90062a(this.f248013e, null), 3, null);
            }
        }

        /* compiled from: EGDSTeamCarouselVerticalNavigation.kt */
        @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Z)V"}, m122961k = 3, m122962mv = {1, 9, 0})
        /* renamed from: qe3.a$f0$b */
        public static final class b extends Lambda implements Function1<Boolean, Unit> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC84103o0 f248016d;

            /* renamed from: e */
            public final /* synthetic */ C75572a f248017e;

            /* renamed from: f */
            public final /* synthetic */ SharedPreferences f248018f;

            /* renamed from: g */
            public final /* synthetic */ C2738f2 f248019g;

            /* compiled from: EGDSTeamCarouselVerticalNavigation.kt */
            @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
            @DebugMetadata(m123674c = "com.expediagroup.egds.components.one_graph.composables.carousel.EGDSTeamCarouselVerticalNavigationKt$EGDSTeamCarouselVerticalNavigation$2$2$1", m123675f = "EGDSTeamCarouselVerticalNavigation.kt", m123676l = {128}, m123677m = "invokeSuspend")
            /* renamed from: qe3.a$f0$b$a */
            public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

                /* renamed from: d */
                public int f248020d;

                /* renamed from: e */
                public final /* synthetic */ C2738f2 f248021e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(C2738f2 c2738f2, Continuation<? super a> continuation) {
                    super(2, continuation);
                    this.f248021e = c2738f2;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @NotNull
                public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                    return new a(this.f248021e, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(@NotNull Object obj) {
                    Object objM68194g = C23268a.m68194g();
                    int i14 = this.f248020d;
                    if (i14 == 0) {
                        ResultKt.m122984b(obj);
                        C2738f2 c2738f2 = this.f248021e;
                        this.f248020d = 1;
                        if (c2738f2.m10810j(this) == objM68194g) {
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
                    return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(InterfaceC84103o0 interfaceC84103o0, C75572a c75572a, SharedPreferences sharedPreferences, C2738f2 c2738f2) {
                super(1);
                this.f248016d = interfaceC84103o0;
                this.f248017e = c75572a;
                this.f248018f = sharedPreferences;
                this.f248019g = c2738f2;
            }

            /* renamed from: a */
            public final void m194054a(boolean z14) {
                C84086k.m264625d(this.f248016d, null, null, new a(this.f248019g, null), 3, null);
                this.f248017e.m236831q3(z14);
                SharedPreferences.Editor editorEdit = this.f248018f.edit();
                editorEdit.putBoolean("isAccessibilityEnabled", z14);
                editorEdit.apply();
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                m194054a(bool.booleanValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f0(EGDSTeamVideoGestureAccessibilityData eGDSTeamVideoGestureAccessibilityData, InterfaceC53426d3<Boolean> interfaceC53426d3, InterfaceC84103o0 interfaceC84103o0, C2738f2 c2738f2, C75572a c75572a, SharedPreferences sharedPreferences) {
            super(2);
            this.f248006d = eGDSTeamVideoGestureAccessibilityData;
            this.f248007e = interfaceC53426d3;
            this.f248008f = interfaceC84103o0;
            this.f248009g = c2738f2;
            this.f248010h = c75572a;
            this.f248011i = sharedPreferences;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 11) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(2067452469, i14, -1, "com.expediagroup.egds.components.one_graph.composables.carousel.EGDSTeamCarouselVerticalNavigation.<anonymous> (EGDSTeamCarouselVerticalNavigation.kt:117)");
            }
            C62285a.m194035b(this.f248006d, C62285a.m194042i(this.f248007e), new a(this.f248008f, this.f248009g), new b(this.f248008f, this.f248010h, this.f248011i, this.f248009g), interfaceC3048a, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: EGDSTeamCarouselVerticalNavigation.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: qe3.a$g */
    public static final class g extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EGDSTeamVideoGestureAccessibilityData f248022d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(EGDSTeamVideoGestureAccessibilityData eGDSTeamVideoGestureAccessibilityData) {
            super(1);
            this.f248022d = eGDSTeamVideoGestureAccessibilityData;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241632d0(semantics, this.f248022d.getVideoControls().getAccessibility());
            C77035t.m241598D0(semantics, true);
            C77035t.m241600E0(semantics, -1.0f);
        }
    }

    /* compiled from: EGDSTeamCarouselVerticalNavigation.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: qe3.a$g0 */
    public static final class g0 extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f248023d;

        /* renamed from: e */
        public final /* synthetic */ EGDSTeamVideoGestureAccessibilityData f248024e;

        /* renamed from: f */
        public final /* synthetic */ PagerState f248025f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC53426d3<Boolean> f248026g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f248027h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f248028i;

        /* renamed from: j */
        public final /* synthetic */ InterfaceC53434f1 f248029j;

        /* renamed from: k */
        public final /* synthetic */ InterfaceC84103o0 f248030k;

        /* renamed from: l */
        public final /* synthetic */ C2738f2 f248031l;

        /* renamed from: m */
        public final /* synthetic */ Function2<Integer, Integer, Unit> f248032m;

        /* renamed from: n */
        public final /* synthetic */ List<Function6<Boolean, Boolean, Function0<Unit>, Function1<? super Boolean, Unit>, InterfaceC3048a, Integer, Unit>> f248033n;

        /* renamed from: o */
        public final /* synthetic */ InterfaceC53434f1 f248034o;

        /* compiled from: EGDSTeamCarouselVerticalNavigation.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
        /* renamed from: qe3.a$g0$a */
        public static final class a extends Lambda implements Function0<Unit> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC53449i1<Boolean> f248035d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(InterfaceC53449i1<Boolean> interfaceC53449i1) {
                super(0);
                this.f248035d = interfaceC53449i1;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                C62285a.m194044k(this.f248035d, !C62285a.m194043j(r0));
                if (C62285a.m194043j(this.f248035d)) {
                    InterfaceC77729e interfaceC77729eM214562a = C68620a.f275025a.m214562a();
                    if (interfaceC77729eM214562a != null) {
                        interfaceC77729eM214562a.mo138627h();
                        return;
                    }
                    return;
                }
                InterfaceC77729e interfaceC77729eM214562a2 = C68620a.f275025a.m214562a();
                if (interfaceC77729eM214562a2 != null) {
                    interfaceC77729eM214562a2.mo138626g();
                }
            }
        }

        /* compiled from: EGDSTeamCarouselVerticalNavigation.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
        /* renamed from: qe3.a$g0$b */
        public static final class b extends Lambda implements Function0<Unit> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC53449i1<Boolean> f248036d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(InterfaceC53449i1<Boolean> interfaceC53449i1) {
                super(0);
                this.f248036d = interfaceC53449i1;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                C62285a.m194039f(this.f248036d, !C62285a.m194038e(r0));
                if (C62285a.m194038e(this.f248036d)) {
                    InterfaceC77729e interfaceC77729eM214562a = C68620a.f275025a.m214562a();
                    if (interfaceC77729eM214562a != null) {
                        interfaceC77729eM214562a.mo138620a();
                        return;
                    }
                    return;
                }
                InterfaceC77729e interfaceC77729eM214562a2 = C68620a.f275025a.m214562a();
                if (interfaceC77729eM214562a2 != null) {
                    interfaceC77729eM214562a2.mo138631l();
                }
            }
        }

        /* compiled from: EGDSTeamCarouselVerticalNavigation.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
        /* renamed from: qe3.a$g0$c */
        public static final class c extends Lambda implements Function0<Unit> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC84103o0 f248037d;

            /* renamed from: e */
            public final /* synthetic */ PagerState f248038e;

            /* compiled from: EGDSTeamCarouselVerticalNavigation.kt */
            @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
            @DebugMetadata(m123674c = "com.expediagroup.egds.components.one_graph.composables.carousel.EGDSTeamCarouselVerticalNavigationKt$EGDSTeamCarouselVerticalNavigation$3$3$1", m123675f = "EGDSTeamCarouselVerticalNavigation.kt", m123676l = {171}, m123677m = "invokeSuspend")
            /* renamed from: qe3.a$g0$c$a */
            public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

                /* renamed from: d */
                public int f248039d;

                /* renamed from: e */
                public final /* synthetic */ PagerState f248040e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(PagerState pagerState, Continuation<? super a> continuation) {
                    super(2, continuation);
                    this.f248040e = pagerState;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @NotNull
                public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                    return new a(this.f248040e, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(@NotNull Object obj) {
                    Object objM68194g = C23268a.m68194g();
                    int i14 = this.f248039d;
                    if (i14 == 0) {
                        ResultKt.m122984b(obj);
                        PagerState pagerState = this.f248040e;
                        int currentPage = pagerState.getCurrentPage() + 1;
                        this.f248039d = 1;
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
                    return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(InterfaceC84103o0 interfaceC84103o0, PagerState pagerState) {
                super(0);
                this.f248037d = interfaceC84103o0;
                this.f248038e = pagerState;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                C84086k.m264625d(this.f248037d, null, null, new a(this.f248038e, null), 3, null);
                InterfaceC77729e interfaceC77729eM214562a = C68620a.f275025a.m214562a();
                if (interfaceC77729eM214562a != null) {
                    interfaceC77729eM214562a.mo138624e();
                }
            }
        }

        /* compiled from: EGDSTeamCarouselVerticalNavigation.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
        /* renamed from: qe3.a$g0$d */
        public static final class d extends Lambda implements Function0<Unit> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC84103o0 f248041d;

            /* renamed from: e */
            public final /* synthetic */ PagerState f248042e;

            /* compiled from: EGDSTeamCarouselVerticalNavigation.kt */
            @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
            @DebugMetadata(m123674c = "com.expediagroup.egds.components.one_graph.composables.carousel.EGDSTeamCarouselVerticalNavigationKt$EGDSTeamCarouselVerticalNavigation$3$4$1", m123675f = "EGDSTeamCarouselVerticalNavigation.kt", m123676l = {177}, m123677m = "invokeSuspend")
            /* renamed from: qe3.a$g0$d$a */
            public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

                /* renamed from: d */
                public int f248043d;

                /* renamed from: e */
                public final /* synthetic */ PagerState f248044e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(PagerState pagerState, Continuation<? super a> continuation) {
                    super(2, continuation);
                    this.f248044e = pagerState;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @NotNull
                public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                    return new a(this.f248044e, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(@NotNull Object obj) {
                    Object objM68194g = C23268a.m68194g();
                    int i14 = this.f248043d;
                    if (i14 == 0) {
                        ResultKt.m122984b(obj);
                        PagerState pagerState = this.f248044e;
                        int currentPage = pagerState.getCurrentPage() - 1;
                        this.f248043d = 1;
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
                    return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(InterfaceC84103o0 interfaceC84103o0, PagerState pagerState) {
                super(0);
                this.f248041d = interfaceC84103o0;
                this.f248042e = pagerState;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                C84086k.m264625d(this.f248041d, null, null, new a(this.f248042e, null), 3, null);
                InterfaceC77729e interfaceC77729eM214562a = C68620a.f275025a.m214562a();
                if (interfaceC77729eM214562a != null) {
                    interfaceC77729eM214562a.mo138630k();
                }
            }
        }

        /* compiled from: EGDSTeamCarouselVerticalNavigation.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
        /* renamed from: qe3.a$g0$e */
        public static final class e extends Lambda implements Function0<Unit> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC84103o0 f248045d;

            /* renamed from: e */
            public final /* synthetic */ C2738f2 f248046e;

            /* compiled from: EGDSTeamCarouselVerticalNavigation.kt */
            @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
            @DebugMetadata(m123674c = "com.expediagroup.egds.components.one_graph.composables.carousel.EGDSTeamCarouselVerticalNavigationKt$EGDSTeamCarouselVerticalNavigation$3$5$1", m123675f = "EGDSTeamCarouselVerticalNavigation.kt", m123676l = {183}, m123677m = "invokeSuspend")
            /* renamed from: qe3.a$g0$e$a */
            public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

                /* renamed from: d */
                public int f248047d;

                /* renamed from: e */
                public final /* synthetic */ C2738f2 f248048e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(C2738f2 c2738f2, Continuation<? super a> continuation) {
                    super(2, continuation);
                    this.f248048e = c2738f2;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @NotNull
                public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                    return new a(this.f248048e, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(@NotNull Object obj) {
                    Object objM68194g = C23268a.m68194g();
                    int i14 = this.f248047d;
                    if (i14 == 0) {
                        ResultKt.m122984b(obj);
                        C2738f2 c2738f2 = this.f248048e;
                        this.f248047d = 1;
                        if (c2738f2.m10814n(this) == objM68194g) {
                            return objM68194g;
                        }
                    } else {
                        if (i14 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.m122984b(obj);
                    }
                    InterfaceC77729e interfaceC77729eM214562a = C68620a.f275025a.m214562a();
                    if (interfaceC77729eM214562a != null) {
                        interfaceC77729eM214562a.mo138625f();
                    }
                    return Unit.f159932a;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                    return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public e(InterfaceC84103o0 interfaceC84103o0, C2738f2 c2738f2) {
                super(0);
                this.f248045d = interfaceC84103o0;
                this.f248046e = c2738f2;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                C84086k.m264625d(this.f248045d, null, null, new a(this.f248046e, null), 3, null);
            }
        }

        /* compiled from: EGDSTeamCarouselVerticalNavigation.kt */
        @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u000b¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Landroidx/compose/foundation/pager/u;", "", "pageIndex", "", "g", "(Landroidx/compose/foundation/pager/u;ILandroidx/compose/runtime/a;I)V"}, m122961k = 3, m122962mv = {1, 9, 0})
        @SourceDebugExtension
        /* renamed from: qe3.a$g0$f */
        public static final class f extends Lambda implements Function4<InterfaceC2296u, Integer, InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ PagerState f248049d;

            /* renamed from: e */
            public final /* synthetic */ List<Function6<Boolean, Boolean, Function0<Unit>, Function1<? super Boolean, Unit>, InterfaceC3048a, Integer, Unit>> f248050e;

            /* renamed from: f */
            public final /* synthetic */ InterfaceC53449i1<Boolean> f248051f;

            /* renamed from: g */
            public final /* synthetic */ InterfaceC53449i1<Boolean> f248052g;

            /* compiled from: EGDSTeamCarouselVerticalNavigation.kt */
            @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
            @DebugMetadata(m123674c = "com.expediagroup.egds.components.one_graph.composables.carousel.EGDSTeamCarouselVerticalNavigationKt$EGDSTeamCarouselVerticalNavigation$3$6$1$1$1", m123675f = "EGDSTeamCarouselVerticalNavigation.kt", m123676l = {}, m123677m = "invokeSuspend")
            /* renamed from: qe3.a$g0$f$a */
            public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

                /* renamed from: d */
                public int f248053d;

                /* renamed from: e */
                public final /* synthetic */ PagerState f248054e;

                /* renamed from: f */
                public final /* synthetic */ int f248055f;

                /* renamed from: g */
                public final /* synthetic */ InterfaceC53449i1<Boolean> f248056g;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(PagerState pagerState, int i14, InterfaceC53449i1<Boolean> interfaceC53449i1, Continuation<? super a> continuation) {
                    super(2, continuation);
                    this.f248054e = pagerState;
                    this.f248055f = i14;
                    this.f248056g = interfaceC53449i1;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @NotNull
                public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                    return new a(this.f248054e, this.f248055f, this.f248056g, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(@NotNull Object obj) {
                    C23268a.m68194g();
                    if (this.f248053d != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m122984b(obj);
                    f.m194057i(this.f248056g, this.f248054e.getCurrentPage() == this.f248055f);
                    return Unit.f159932a;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                    return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
                }
            }

            /* compiled from: EGDSTeamCarouselVerticalNavigation.kt */
            @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Ln0/d0;", "Ln0/c0;", "g", "(Ln0/d0;)Ln0/c0;"}, m122961k = 3, m122962mv = {1, 9, 0})
            @SourceDebugExtension
            /* renamed from: qe3.a$g0$f$b */
            public static final class b extends Lambda implements Function1<C53423d0, InterfaceC53418c0> {

                /* renamed from: d */
                public final /* synthetic */ InterfaceC4149x f248057d;

                /* renamed from: e */
                public final /* synthetic */ PagerState f248058e;

                /* renamed from: f */
                public final /* synthetic */ int f248059f;

                /* renamed from: g */
                public final /* synthetic */ InterfaceC53449i1<Boolean> f248060g;

                /* compiled from: EGDSTeamCarouselVerticalNavigation.kt */
                @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
                /* renamed from: qe3.a$g0$f$b$a */
                public /* synthetic */ class a {

                    /* renamed from: a */
                    public static final /* synthetic */ int[] f248061a;

                    static {
                        int[] iArr = new int[AbstractC4126q.a.values().length];
                        try {
                            iArr[AbstractC4126q.a.ON_RESUME.ordinal()] = 1;
                        } catch (NoSuchFieldError unused) {
                        }
                        try {
                            iArr[AbstractC4126q.a.ON_PAUSE.ordinal()] = 2;
                        } catch (NoSuchFieldError unused2) {
                        }
                        f248061a = iArr;
                    }
                }

                /* compiled from: Effects.kt */
                @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"qe3/a$g0$f$b$b", "Ln0/c0;", "", "dispose", "()V", "runtime_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
                @SourceDebugExtension
                /* renamed from: qe3.a$g0$f$b$b, reason: collision with other inner class name */
                public static final class C90063b implements InterfaceC53418c0 {

                    /* renamed from: a */
                    public final /* synthetic */ InterfaceC4149x f248062a;

                    /* renamed from: b */
                    public final /* synthetic */ InterfaceC4139u f248063b;

                    public C90063b(InterfaceC4149x interfaceC4149x, InterfaceC4139u interfaceC4139u) {
                        this.f248062a = interfaceC4149x;
                        this.f248063b = interfaceC4139u;
                    }

                    @Override // kotlin.InterfaceC53418c0
                    public void dispose() {
                        this.f248062a.getLifecycle().mo18746d(this.f248063b);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public b(InterfaceC4149x interfaceC4149x, PagerState pagerState, int i14, InterfaceC53449i1<Boolean> interfaceC53449i1) {
                    super(1);
                    this.f248057d = interfaceC4149x;
                    this.f248058e = pagerState;
                    this.f248059f = i14;
                    this.f248060g = interfaceC53449i1;
                }

                /* renamed from: h */
                public static final void m194060h(PagerState pagerState, int i14, InterfaceC53449i1 isVideoVisible$delegate, InterfaceC4149x interfaceC4149x, AbstractC4126q.a event) {
                    Intrinsics.checkNotNullParameter(pagerState, "$pagerState");
                    Intrinsics.checkNotNullParameter(isVideoVisible$delegate, "$isVideoVisible$delegate");
                    Intrinsics.checkNotNullParameter(interfaceC4149x, "<anonymous parameter 0>");
                    Intrinsics.checkNotNullParameter(event, "event");
                    int i15 = a.f248061a[event.ordinal()];
                    if (i15 != 1) {
                        if (i15 != 2) {
                            return;
                        }
                        f.m194057i(isVideoVisible$delegate, false);
                    } else if (pagerState.getCurrentPage() == i14) {
                        f.m194057i(isVideoVisible$delegate, true);
                    }
                }

                @Override // kotlin.jvm.functions.Function1
                @NotNull
                /* renamed from: g, reason: merged with bridge method [inline-methods] */
                public final InterfaceC53418c0 invoke(@NotNull C53423d0 DisposableEffect) {
                    Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
                    final PagerState pagerState = this.f248058e;
                    final int i14 = this.f248059f;
                    final InterfaceC53449i1<Boolean> interfaceC53449i1 = this.f248060g;
                    InterfaceC4139u interfaceC4139u = new InterfaceC4139u() { // from class: qe3.b
                        @Override // androidx.view.InterfaceC4139u
                        public final void onStateChanged(InterfaceC4149x interfaceC4149x, AbstractC4126q.a aVar) {
                            C62285a.g0.f.b.m194060h(pagerState, i14, interfaceC53449i1, interfaceC4149x, aVar);
                        }
                    };
                    this.f248057d.getLifecycle().mo18743a(interfaceC4139u);
                    return new C90063b(this.f248057d, interfaceC4139u);
                }
            }

            /* compiled from: EGDSTeamCarouselVerticalNavigation.kt */
            @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
            /* renamed from: qe3.a$g0$f$c */
            public static final class c extends Lambda implements Function0<Unit> {

                /* renamed from: d */
                public final /* synthetic */ InterfaceC53449i1<Boolean> f248064d;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public c(InterfaceC53449i1<Boolean> interfaceC53449i1) {
                    super(0);
                    this.f248064d = interfaceC53449i1;
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.f159932a;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    C62285a.m194039f(this.f248064d, !C62285a.m194038e(r1));
                }
            }

            /* compiled from: EGDSTeamCarouselVerticalNavigation.kt */
            @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"", "videoState", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Z)V"}, m122961k = 3, m122962mv = {1, 9, 0})
            /* renamed from: qe3.a$g0$f$d */
            public static final class d extends Lambda implements Function1<Boolean, Unit> {

                /* renamed from: d */
                public final /* synthetic */ InterfaceC53449i1<Boolean> f248065d;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public d(InterfaceC53449i1<Boolean> interfaceC53449i1) {
                    super(1);
                    this.f248065d = interfaceC53449i1;
                }

                /* renamed from: a */
                public final void m194062a(boolean z14) {
                    C62285a.m194044k(this.f248065d, z14);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                    m194062a(bool.booleanValue());
                    return Unit.f159932a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public f(PagerState pagerState, List<? extends Function6<? super Boolean, ? super Boolean, ? super Function0<Unit>, ? super Function1<? super Boolean, Unit>, ? super InterfaceC3048a, ? super Integer, Unit>> list, InterfaceC53449i1<Boolean> interfaceC53449i1, InterfaceC53449i1<Boolean> interfaceC53449i12) {
                super(4);
                this.f248049d = pagerState;
                this.f248050e = list;
                this.f248051f = interfaceC53449i1;
                this.f248052g = interfaceC53449i12;
            }

            /* renamed from: h */
            private static final boolean m194056h(InterfaceC53449i1<Boolean> interfaceC53449i1) {
                return interfaceC53449i1.getValue().booleanValue();
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* renamed from: i */
            public static final void m194057i(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
                interfaceC53449i1.setValue(Boolean.valueOf(z14));
            }

            /* renamed from: g */
            public final void m194058g(@NotNull InterfaceC2296u VerticalPager, int i14, InterfaceC3048a interfaceC3048a, int i15) {
                Intrinsics.checkNotNullParameter(VerticalPager, "$this$VerticalPager");
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-871752665, i15, -1, "com.expediagroup.egds.components.one_graph.composables.carousel.EGDSTeamCarouselVerticalNavigation.<anonymous>.<anonymous>.<anonymous> (EGDSTeamCarouselVerticalNavigation.kt:199)");
                }
                interfaceC3048a.mo12271u(632453297);
                PagerState pagerState = this.f248049d;
                Object objMo12199O = interfaceC3048a.mo12199O();
                InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
                if (objMo12199O == companion.m12453a()) {
                    objMo12199O = C53513x2.m167685f(Boolean.valueOf(pagerState.getCurrentPage() == i14), null, 2, null);
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
                interfaceC3048a.mo12262r();
                Integer numValueOf = Integer.valueOf(this.f248049d.getCurrentPage());
                interfaceC3048a.mo12271u(632457333);
                boolean zMo12268t = ((((i15 & 112) ^ 48) > 32 && interfaceC3048a.mo12283y(i14)) || (i15 & 48) == 32) | interfaceC3048a.mo12268t(this.f248049d);
                PagerState pagerState2 = this.f248049d;
                Object objMo12199O2 = interfaceC3048a.mo12199O();
                if (zMo12268t || objMo12199O2 == companion.m12453a()) {
                    objMo12199O2 = new a(pagerState2, i14, interfaceC53449i1, null);
                    interfaceC3048a.mo12187I(objMo12199O2);
                }
                interfaceC3048a.mo12262r();
                C90423g0.m167427g(numValueOf, (Function2) objMo12199O2, interfaceC3048a, 64);
                InterfaceC4149x interfaceC4149x = (InterfaceC4149x) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.getLocalLifecycleOwner());
                C90423g0.m167423c(interfaceC4149x, new b(interfaceC4149x, this.f248049d, i14, interfaceC53449i1), interfaceC3048a, 8);
                Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "item_" + i14);
                List<Function6<Boolean, Boolean, Function0<Unit>, Function1<? super Boolean, Unit>, InterfaceC3048a, Integer, Unit>> list = this.f248050e;
                InterfaceC53449i1<Boolean> interfaceC53449i12 = this.f248051f;
                InterfaceC53449i1<Boolean> interfaceC53449i13 = this.f248052g;
                InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
                int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM15206a);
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
                boolean z14 = C62285a.m194043j(interfaceC53449i12) && m194056h(interfaceC53449i1);
                Function6<Boolean, Boolean, Function0<Unit>, Function1<? super Boolean, Unit>, InterfaceC3048a, Integer, Unit> function6 = list.get(i14);
                Boolean boolValueOf = Boolean.valueOf(z14);
                Boolean boolValueOf2 = Boolean.valueOf(C62285a.m194038e(interfaceC53449i13));
                interfaceC3048a.mo12271u(-569666192);
                Object objMo12199O3 = interfaceC3048a.mo12199O();
                if (objMo12199O3 == companion.m12453a()) {
                    objMo12199O3 = new c(interfaceC53449i13);
                    interfaceC3048a.mo12187I(objMo12199O3);
                }
                Function0<Unit> function0 = (Function0) objMo12199O3;
                interfaceC3048a.mo12262r();
                interfaceC3048a.mo12271u(-569664239);
                Object objMo12199O4 = interfaceC3048a.mo12199O();
                if (objMo12199O4 == companion.m12453a()) {
                    objMo12199O4 = new d(interfaceC53449i12);
                    interfaceC3048a.mo12187I(objMo12199O4);
                }
                interfaceC3048a.mo12262r();
                function6.mo10115p(boolValueOf, boolValueOf2, function0, (Function1) objMo12199O4, interfaceC3048a, 3456);
                interfaceC3048a.mo12244l();
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2296u interfaceC2296u, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
                m194058g(interfaceC2296u, num.intValue(), interfaceC3048a, num2.intValue());
                return Unit.f159932a;
            }
        }

        /* compiled from: EGDSTeamCarouselVerticalNavigation.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
        @DebugMetadata(m123674c = "com.expediagroup.egds.components.one_graph.composables.carousel.EGDSTeamCarouselVerticalNavigationKt$EGDSTeamCarouselVerticalNavigation$3$6$2$1", m123675f = "EGDSTeamCarouselVerticalNavigation.kt", m123676l = {251}, m123677m = "invokeSuspend")
        /* renamed from: qe3.a$g0$g */
        public static final class g extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f248066d;

            /* renamed from: e */
            public final /* synthetic */ PagerState f248067e;

            /* renamed from: f */
            public final /* synthetic */ Function2<Integer, Integer, Unit> f248068f;

            /* renamed from: g */
            public final /* synthetic */ InterfaceC53449i1<Boolean> f248069g;

            /* renamed from: h */
            public final /* synthetic */ InterfaceC53434f1 f248070h;

            /* compiled from: EGDSTeamCarouselVerticalNavigation.kt */
            @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "g", "()Ljava/lang/Integer;"}, m122961k = 3, m122962mv = {1, 9, 0})
            /* renamed from: qe3.a$g0$g$a */
            public static final class a extends Lambda implements Function0<Integer> {

                /* renamed from: d */
                public final /* synthetic */ PagerState f248071d;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(PagerState pagerState) {
                    super(0);
                    this.f248071d = pagerState;
                }

                @Override // kotlin.jvm.functions.Function0
                @NotNull
                /* renamed from: g, reason: merged with bridge method [inline-methods] */
                public final Integer invoke() {
                    return Integer.valueOf(this.f248071d.getCurrentPage());
                }
            }

            /* compiled from: EGDSTeamCarouselVerticalNavigation.kt */
            @Metadata(m122959d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@"}, m122960d2 = {"<anonymous>", "", ShortJourneyConstants.SHORT_JOURNEY_PAGE_TITLE, ""}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
            @DebugMetadata(m123674c = "com.expediagroup.egds.components.one_graph.composables.carousel.EGDSTeamCarouselVerticalNavigationKt$EGDSTeamCarouselVerticalNavigation$3$6$2$1$2", m123675f = "EGDSTeamCarouselVerticalNavigation.kt", m123676l = {}, m123677m = "invokeSuspend")
            /* renamed from: qe3.a$g0$g$b */
            public static final class b extends SuspendLambda implements Function2<Integer, Continuation<? super Unit>, Object> {

                /* renamed from: d */
                public int f248072d;

                /* renamed from: e */
                public /* synthetic */ int f248073e;

                /* renamed from: f */
                public final /* synthetic */ Function2<Integer, Integer, Unit> f248074f;

                /* renamed from: g */
                public final /* synthetic */ InterfaceC53449i1<Boolean> f248075g;

                /* renamed from: h */
                public final /* synthetic */ InterfaceC53434f1 f248076h;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public b(Function2<? super Integer, ? super Integer, Unit> function2, InterfaceC53449i1<Boolean> interfaceC53449i1, InterfaceC53434f1 interfaceC53434f1, Continuation<? super b> continuation) {
                    super(2, continuation);
                    this.f248074f = function2;
                    this.f248075g = interfaceC53449i1;
                    this.f248076h = interfaceC53434f1;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @NotNull
                public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                    b bVar = new b(this.f248074f, this.f248075g, this.f248076h, continuation);
                    bVar.f248073e = ((Number) obj).intValue();
                    return bVar;
                }

                public final Object invoke(int i14, Continuation<? super Unit> continuation) {
                    return ((b) create(Integer.valueOf(i14), continuation)).invokeSuspend(Unit.f159932a);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(@NotNull Object obj) {
                    C23268a.m68194g();
                    if (this.f248072d != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m122984b(obj);
                    int i14 = this.f248073e;
                    C62285a.m194044k(this.f248075g, true);
                    this.f248074f.invoke(Boxing.m123672d(C62285a.m194037d(this.f248076h)), Boxing.m123672d(i14));
                    C62285a.m194040g(this.f248076h, i14);
                    return Unit.f159932a;
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Integer num, Continuation<? super Unit> continuation) {
                    return invoke(num.intValue(), continuation);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public g(PagerState pagerState, Function2<? super Integer, ? super Integer, Unit> function2, InterfaceC53449i1<Boolean> interfaceC53449i1, InterfaceC53434f1 interfaceC53434f1, Continuation<? super g> continuation) {
                super(2, continuation);
                this.f248067e = pagerState;
                this.f248068f = function2;
                this.f248069g = interfaceC53449i1;
                this.f248070h = interfaceC53434f1;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                return new g(this.f248067e, this.f248068f, this.f248069g, this.f248070h, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(@NotNull Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f248066d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    InterfaceC5604i interfaceC5604iM25707t = C5608k.m25707t(C53493s2.m167632s(new a(this.f248067e)));
                    b bVar = new b(this.f248068f, this.f248069g, this.f248070h, null);
                    this.f248066d = 1;
                    if (C5608k.m25696k(interfaceC5604iM25707t, bVar, this) == objM68194g) {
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
                return ((g) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public g0(boolean z14, EGDSTeamVideoGestureAccessibilityData eGDSTeamVideoGestureAccessibilityData, PagerState pagerState, InterfaceC53426d3<Boolean> interfaceC53426d3, InterfaceC53449i1<Boolean> interfaceC53449i1, InterfaceC53449i1<Boolean> interfaceC53449i12, InterfaceC53434f1 interfaceC53434f1, InterfaceC84103o0 interfaceC84103o0, C2738f2 c2738f2, Function2<? super Integer, ? super Integer, Unit> function2, List<? extends Function6<? super Boolean, ? super Boolean, ? super Function0<Unit>, ? super Function1<? super Boolean, Unit>, ? super InterfaceC3048a, ? super Integer, Unit>> list, InterfaceC53434f1 interfaceC53434f12) {
            super(2);
            this.f248023d = z14;
            this.f248024e = eGDSTeamVideoGestureAccessibilityData;
            this.f248025f = pagerState;
            this.f248026g = interfaceC53426d3;
            this.f248027h = interfaceC53449i1;
            this.f248028i = interfaceC53449i12;
            this.f248029j = interfaceC53434f1;
            this.f248030k = interfaceC84103o0;
            this.f248031l = c2738f2;
            this.f248032m = function2;
            this.f248033n = list;
            this.f248034o = interfaceC53434f12;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            InterfaceC3048a interfaceC3048a2 = interfaceC3048a;
            if ((i14 & 11) == 2 && interfaceC3048a2.mo12229d()) {
                interfaceC3048a2.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1602953347, i14, -1, "com.expediagroup.egds.components.one_graph.composables.carousel.EGDSTeamCarouselVerticalNavigation.<anonymous> (EGDSTeamCarouselVerticalNavigation.kt:144)");
            }
            interfaceC3048a2.mo12271u(32143242);
            if (this.f248023d) {
                boolean zM194042i = C62285a.m194042i(this.f248026g);
                EGDSTeamVideoGestureAccessibilityData eGDSTeamVideoGestureAccessibilityData = this.f248024e;
                boolean zM194043j = C62285a.m194043j(this.f248027h);
                boolean zM194038e = C62285a.m194038e(this.f248028i);
                int currentPage = this.f248025f.getCurrentPage();
                int iM194041h = C62285a.m194041h(this.f248029j);
                interfaceC3048a2.mo12271u(32154765);
                InterfaceC53449i1<Boolean> interfaceC53449i1 = this.f248027h;
                Object objMo12199O = interfaceC3048a2.mo12199O();
                InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
                if (objMo12199O == companion.m12453a()) {
                    objMo12199O = new a(interfaceC53449i1);
                    interfaceC3048a2.mo12187I(objMo12199O);
                }
                Function0 function0 = (Function0) objMo12199O;
                interfaceC3048a2.mo12262r();
                interfaceC3048a2.mo12271u(32167051);
                InterfaceC53449i1<Boolean> interfaceC53449i12 = this.f248028i;
                Object objMo12199O2 = interfaceC3048a2.mo12199O();
                if (objMo12199O2 == companion.m12453a()) {
                    objMo12199O2 = new b(interfaceC53449i12);
                    interfaceC3048a2.mo12187I(objMo12199O2);
                }
                interfaceC3048a2.mo12262r();
                C62285a.m194034a(zM194042i, eGDSTeamVideoGestureAccessibilityData, zM194043j, zM194038e, currentPage, iM194041h, function0, (Function0) objMo12199O2, new c(this.f248030k, this.f248025f), new d(this.f248030k, this.f248025f), new e(this.f248030k, this.f248031l), interfaceC3048a, 14155776, 0, 0);
                interfaceC3048a2 = interfaceC3048a;
            }
            interfaceC3048a2.mo12262r();
            InterfaceC53426d3<Boolean> interfaceC53426d3M94419b = C31810g.m94419b(interfaceC3048a2, 0);
            boolean z14 = this.f248023d;
            PagerState pagerState = this.f248025f;
            Function2<Integer, Integer, Unit> function2 = this.f248032m;
            List<Function6<Boolean, Boolean, Function0<Unit>, Function1<? super Boolean, Unit>, InterfaceC3048a, Integer, Unit>> list = this.f248033n;
            InterfaceC53449i1<Boolean> interfaceC53449i13 = this.f248027h;
            InterfaceC53449i1<Boolean> interfaceC53449i14 = this.f248028i;
            InterfaceC53434f1 interfaceC53434f1 = this.f248034o;
            Modifier.Companion companion2 = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048a2, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a2.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a2, companion2);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
            if (interfaceC3048a2.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a2.mo12250n();
            if (interfaceC3048a2.getInserting()) {
                interfaceC3048a2.mo12213V(function0M14357a);
            } else {
                interfaceC3048a2.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a2);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2024l c2024l = C2024l.f10204a;
            C2287l.m8567b(pagerState, C3519q2.m15206a(C2043r1.m7571f(companion2, 0.0f, 1, null), "VerticalNavigationCarousel"), null, InterfaceC2281f.a.f11483a, 0, 0.0f, null, null, (interfaceC53426d3M94419b.getValue().booleanValue() && z14) ? false : true, false, null, null, null, C76975c.m241308e(-871752665, true, new f(pagerState, list, interfaceC53449i13, interfaceC53449i14), interfaceC3048a2, 54), interfaceC3048a2, 3120, 3072, 7924);
            interfaceC3048a2.mo12271u(1298509411);
            boolean zMo12268t = interfaceC3048a2.mo12268t(pagerState) | interfaceC3048a2.mo12268t(function2);
            Object objMo12199O3 = interfaceC3048a2.mo12199O();
            if (zMo12268t || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                g gVar = new g(pagerState, function2, interfaceC53449i13, interfaceC53434f1, null);
                interfaceC3048a2.mo12187I(gVar);
                objMo12199O3 = gVar;
            }
            interfaceC3048a2.mo12262r();
            C90423g0.m167427g(pagerState, (Function2) objMo12199O3, interfaceC3048a2, 64);
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: EGDSTeamCarouselVerticalNavigation.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: qe3.a$h */
    public static final class h extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f248077d;

        /* renamed from: e */
        public final /* synthetic */ EGDSTeamVideoGestureAccessibilityData f248078e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(boolean z14, EGDSTeamVideoGestureAccessibilityData eGDSTeamVideoGestureAccessibilityData) {
            super(1);
            this.f248077d = z14;
            this.f248078e = eGDSTeamVideoGestureAccessibilityData;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241632d0(semantics, this.f248077d ? this.f248078e.getVideoControls().getVideoPausedAccessibility() : this.f248078e.getVideoControls().getVideoPlayingAccessibility());
        }
    }

    /* compiled from: EGDSTeamCarouselVerticalNavigation.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: qe3.a$h0 */
    public static final class h0 extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<Function6<Boolean, Boolean, Function0<Unit>, Function1<? super Boolean, Unit>, InterfaceC3048a, Integer, Unit>> f248079d;

        /* renamed from: e */
        public final /* synthetic */ int f248080e;

        /* renamed from: f */
        public final /* synthetic */ boolean f248081f;

        /* renamed from: g */
        public final /* synthetic */ EGDSTeamVideoGestureAccessibilityData f248082g;

        /* renamed from: h */
        public final /* synthetic */ C75572a f248083h;

        /* renamed from: i */
        public final /* synthetic */ Function2<Integer, Integer, Unit> f248084i;

        /* renamed from: j */
        public final /* synthetic */ int f248085j;

        /* renamed from: k */
        public final /* synthetic */ int f248086k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public h0(List<? extends Function6<? super Boolean, ? super Boolean, ? super Function0<Unit>, ? super Function1<? super Boolean, Unit>, ? super InterfaceC3048a, ? super Integer, Unit>> list, int i14, boolean z14, EGDSTeamVideoGestureAccessibilityData eGDSTeamVideoGestureAccessibilityData, C75572a c75572a, Function2<? super Integer, ? super Integer, Unit> function2, int i15, int i16) {
            super(2);
            this.f248079d = list;
            this.f248080e = i14;
            this.f248081f = z14;
            this.f248082g = eGDSTeamVideoGestureAccessibilityData;
            this.f248083h = c75572a;
            this.f248084i = function2;
            this.f248085j = i15;
            this.f248086k = i16;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C62285a.m194036c(this.f248079d, this.f248080e, this.f248081f, this.f248082g, this.f248083h, this.f248084i, interfaceC3048a, C53512x1.m167679a(this.f248085j | 1), this.f248086k);
        }
    }

    /* compiled from: EGDSTeamCarouselVerticalNavigation.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: qe3.a$i */
    public static final class i extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function0<Unit> f248087d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(Function0<Unit> function0) {
            super(0);
            this.f248087d = function0;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.f248087d.invoke();
        }
    }

    /* compiled from: EGDSTeamCarouselVerticalNavigation.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "g", "()Ljava/lang/Integer;"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: qe3.a$i0 */
    public static final class i0 extends Lambda implements Function0<Integer> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53434f1 f248088d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i0(InterfaceC53434f1 interfaceC53434f1) {
            super(0);
            this.f248088d = interfaceC53434f1;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final Integer invoke() {
            return Integer.valueOf(C62285a.m194041h(this.f248088d));
        }
    }

    /* compiled from: EGDSTeamCarouselVerticalNavigation.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: qe3.a$j */
    public static final class j extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public static final j f248089d = new j();

        public j() {
            super(1);
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w clearAndSetSemantics) {
            Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSTeamCarouselVerticalNavigation.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: qe3.a$k */
    public static final class k extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f248090d;

        /* renamed from: e */
        public final /* synthetic */ EGDSTeamVideoGestureAccessibilityData f248091e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(boolean z14, EGDSTeamVideoGestureAccessibilityData eGDSTeamVideoGestureAccessibilityData) {
            super(1);
            this.f248090d = z14;
            this.f248091e = eGDSTeamVideoGestureAccessibilityData;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241632d0(semantics, this.f248090d ? this.f248091e.getVideoControls().getSoundOffAccessibility() : this.f248091e.getVideoControls().getSoundOnAccessibility());
        }
    }

    /* compiled from: EGDSTeamCarouselVerticalNavigation.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: qe3.a$l */
    public static final class l extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function0<Unit> f248092d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(Function0<Unit> function0) {
            super(0);
            this.f248092d = function0;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.f248092d.invoke();
        }
    }

    /* compiled from: EGDSTeamCarouselVerticalNavigation.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: qe3.a$m */
    public static final class m extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public static final m f248093d = new m();

        public m() {
            super(1);
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w clearAndSetSemantics) {
            Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSTeamCarouselVerticalNavigation.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: qe3.a$n */
    public static final class n extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EGDSTeamVideoGestureAccessibilityData f248094d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n(EGDSTeamVideoGestureAccessibilityData eGDSTeamVideoGestureAccessibilityData) {
            super(1);
            this.f248094d = eGDSTeamVideoGestureAccessibilityData;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241632d0(semantics, this.f248094d.getVideoControls().getMoreOptionsAccessibility());
        }
    }

    /* compiled from: EGDSTeamCarouselVerticalNavigation.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: qe3.a$o */
    public static final class o extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function0<Unit> f248095d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o(Function0<Unit> function0) {
            super(0);
            this.f248095d = function0;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.f248095d.invoke();
        }
    }

    /* compiled from: EGDSTeamCarouselVerticalNavigation.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: qe3.a$p */
    public static final class p extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public static final p f248096d = new p();

        public p() {
            super(1);
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w clearAndSetSemantics) {
            Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSTeamCarouselVerticalNavigation.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: qe3.a$q */
    public static final class q extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EGDSTeamVideoGestureAccessibilityData f248097d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public q(EGDSTeamVideoGestureAccessibilityData eGDSTeamVideoGestureAccessibilityData) {
            super(1);
            this.f248097d = eGDSTeamVideoGestureAccessibilityData;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241632d0(semantics, this.f248097d.getPagingControls().getAccessibility());
            C77035t.m241598D0(semantics, true);
            C77035t.m241600E0(semantics, 0.0f);
        }
    }

    /* compiled from: EGDSTeamCarouselVerticalNavigation.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: qe3.a$r */
    public static final class r extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f248098d;

        /* renamed from: e */
        public final /* synthetic */ EGDSTeamVideoGestureAccessibilityData f248099e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public r(boolean z14, EGDSTeamVideoGestureAccessibilityData eGDSTeamVideoGestureAccessibilityData) {
            super(1);
            this.f248098d = z14;
            this.f248099e = eGDSTeamVideoGestureAccessibilityData;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241632d0(semantics, this.f248098d ? this.f248099e.getPagingControls().getPreviousAccessibility() : this.f248099e.getPagingControls().getPreviousDisabledAccessibility());
        }
    }

    /* compiled from: EGDSTeamCarouselVerticalNavigation.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: qe3.a$s */
    public static final class s extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function0<Unit> f248100d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public s(Function0<Unit> function0) {
            super(0);
            this.f248100d = function0;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.f248100d.invoke();
        }
    }

    /* compiled from: EGDSTeamCarouselVerticalNavigation.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: qe3.a$t */
    public static final class t extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public static final t f248101d = new t();

        public t() {
            super(1);
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w clearAndSetSemantics) {
            Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSTeamCarouselVerticalNavigation.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: qe3.a$u */
    public static final class u extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f248102d;

        /* renamed from: e */
        public final /* synthetic */ EGDSTeamVideoGestureAccessibilityData f248103e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public u(boolean z14, EGDSTeamVideoGestureAccessibilityData eGDSTeamVideoGestureAccessibilityData) {
            super(1);
            this.f248102d = z14;
            this.f248103e = eGDSTeamVideoGestureAccessibilityData;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241632d0(semantics, this.f248102d ? this.f248103e.getPagingControls().getNextAccessibility() : this.f248103e.getPagingControls().getNextDisabledAccessibility());
        }
    }

    /* compiled from: EGDSTeamCarouselVerticalNavigation.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: qe3.a$v */
    public static final class v extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function0<Unit> f248104d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public v(Function0<Unit> function0) {
            super(0);
            this.f248104d = function0;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.f248104d.invoke();
        }
    }

    /* compiled from: EGDSTeamCarouselVerticalNavigation.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: qe3.a$w */
    public static final class w extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public static final w f248105d = new w();

        public w() {
            super(1);
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w clearAndSetSemantics) {
            Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSTeamCarouselVerticalNavigation.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: qe3.a$x */
    public static final class x extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public static final x f248106d = new x();

        public x() {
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

    /* compiled from: EGDSTeamCarouselVerticalNavigation.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: qe3.a$z */
    public static final class z extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EGDSTeamVideoGestureAccessibilityData f248108d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public z(EGDSTeamVideoGestureAccessibilityData eGDSTeamVideoGestureAccessibilityData) {
            super(1);
            this.f248108d = eGDSTeamVideoGestureAccessibilityData;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241632d0(semantics, this.f248108d.getMoreOptionControls().getCloseAccessibility());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x024c  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x029e  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x0584  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x05c4  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x05c6  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x05d5  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x05f4  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x05f6  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x0609  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x0647  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x0653  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x0657  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x0686  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x06d5  */
    /* JADX WARN: Removed duplicated region for block: B:379:0x0a6a  */
    /* JADX WARN: Removed duplicated region for block: B:382:0x0a76  */
    /* JADX WARN: Removed duplicated region for block: B:386:0x0a88  */
    /* JADX WARN: Removed duplicated region for block: B:388:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x011d  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m194034a(boolean r48, @org.jetbrains.annotations.NotNull ve3.EGDSTeamVideoGestureAccessibilityData r49, boolean r50, boolean r51, int r52, int r53, kotlin.jvm.functions.Function0<kotlin.Unit> r54, kotlin.jvm.functions.Function0<kotlin.Unit> r55, kotlin.jvm.functions.Function0<kotlin.Unit> r56, kotlin.jvm.functions.Function0<kotlin.Unit> r57, kotlin.jvm.functions.Function0<kotlin.Unit> r58, androidx.compose.runtime.InterfaceC3048a r59, int r60, int r61, int r62) {
        /*
            Method dump skipped, instructions count: 2721
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: qe3.C62285a.m194034a(boolean, ve3.a, boolean, boolean, int, int, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0273  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0277  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x027b  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x027d  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0291  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x02d9  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x02e5  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x02e9  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0316  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0379  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0385  */
    /* JADX WARN: Removed duplicated region for block: B:141:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0242  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m194035b(@org.jetbrains.annotations.NotNull ve3.EGDSTeamVideoGestureAccessibilityData r30, boolean r31, kotlin.jvm.functions.Function0<kotlin.Unit> r32, kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r33, androidx.compose.runtime.InterfaceC3048a r34, int r35, int r36) {
        /*
            Method dump skipped, instructions count: 914
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: qe3.C62285a.m194035b(ve3.a, boolean, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: c */
    public static final void m194036c(@NotNull List<? extends Function6<? super Boolean, ? super Boolean, ? super Function0<Unit>, ? super Function1<? super Boolean, Unit>, ? super InterfaceC3048a, ? super Integer, Unit>> items, int i14, boolean z14, @NotNull EGDSTeamVideoGestureAccessibilityData accessibilityData, C75572a c75572a, Function2<? super Integer, ? super Integer, Unit> function2, InterfaceC3048a interfaceC3048a, int i15, int i16) {
        C75572a c75572a2;
        int i17;
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(accessibilityData, "accessibilityData");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1338733493);
        boolean z15 = (i16 & 4) != 0 ? false : z14;
        if ((i16 & 16) != 0) {
            c75572a2 = new C75572a();
            i17 = i15 & (-57345);
        } else {
            c75572a2 = c75572a;
            i17 = i15;
        }
        Function2<? super Integer, ? super Integer, Unit> function22 = (i16 & 32) != 0 ? e0.f248004d : function2;
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1338733493, i17, -1, "com.expediagroup.egds.components.one_graph.composables.carousel.EGDSTeamCarouselVerticalNavigation (EGDSTeamCarouselVerticalNavigation.kt:89)");
        }
        interfaceC3048aMo12172C.mo12271u(493831332);
        Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
        InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
        if (objMo12199O == companion.m12453a()) {
            objMo12199O = C53473n2.m167575a(i14);
            interfaceC3048aMo12172C.mo12187I(objMo12199O);
        }
        InterfaceC53434f1 interfaceC53434f1 = (InterfaceC53434f1) objMo12199O;
        interfaceC3048aMo12172C.mo12262r();
        interfaceC3048aMo12172C.mo12271u(493833566);
        Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
        if (objMo12199O2 == companion.m12453a()) {
            objMo12199O2 = C53473n2.m167575a(items.size());
            interfaceC3048aMo12172C.mo12187I(objMo12199O2);
        }
        InterfaceC53434f1 interfaceC53434f12 = (InterfaceC53434f1) objMo12199O2;
        interfaceC3048aMo12172C.mo12262r();
        interfaceC3048aMo12172C.mo12271u(493838989);
        Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
        if (objMo12199O3 == companion.m12453a()) {
            objMo12199O3 = new i0(interfaceC53434f12);
            interfaceC3048aMo12172C.mo12187I(objMo12199O3);
        }
        interfaceC3048aMo12172C.mo12262r();
        PagerState pagerStateM8532k = C2275a0.m8532k(i14, 0.0f, (Function0) objMo12199O3, interfaceC3048aMo12172C, ((i17 >> 3) & 14) | 432, 0);
        C2738f2 c2738f2M10779j = C2733e2.m10779j(EnumC2743g2.Hidden, null, null, true, interfaceC3048aMo12172C, 3078, 6);
        Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
        if (objMo12199O4 == companion.m12453a()) {
            C53498u c53498u = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048aMo12172C));
            interfaceC3048aMo12172C.mo12187I(c53498u);
            objMo12199O4 = c53498u;
        }
        InterfaceC84103o0 coroutineScope = ((C53498u) objMo12199O4).getCoroutineScope();
        SharedPreferences sharedPreferences = ((Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g())).getSharedPreferences("accessibilityPreference", 0);
        c75572a2.m236829o3(sharedPreferences.getBoolean("isAccessibilityEnabled", false));
        InterfaceC53426d3 interfaceC53426d3M167615b = C53493s2.m167615b(c75572a2.m236830p3(), null, interfaceC3048aMo12172C, 8, 1);
        interfaceC3048aMo12172C.mo12271u(493860789);
        Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
        if (objMo12199O5 == companion.m12453a()) {
            objMo12199O5 = C53513x2.m167685f(Boolean.TRUE, null, 2, null);
            interfaceC3048aMo12172C.mo12187I(objMo12199O5);
        }
        InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O5;
        interfaceC3048aMo12172C.mo12262r();
        interfaceC3048aMo12172C.mo12271u(493862646);
        Object objMo12199O6 = interfaceC3048aMo12172C.mo12199O();
        if (objMo12199O6 == companion.m12453a()) {
            objMo12199O6 = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
            interfaceC3048aMo12172C.mo12187I(objMo12199O6);
        }
        interfaceC3048aMo12172C.mo12262r();
        C75572a c75572a3 = c75572a2;
        boolean z16 = z15;
        Function2<? super Integer, ? super Integer, Unit> function23 = function22;
        C87004d.m273024e(new AbstractC7990d.c(false, C76975c.m241308e(2067452469, true, new f0(accessibilityData, interfaceC53426d3M167615b, coroutineScope, c2738f2M10779j, c75572a3, sharedPreferences), interfaceC3048aMo12172C, 54)), null, c2738f2M10779j, true, true, true, C76975c.m241308e(-1602953347, true, new g0(z16, accessibilityData, pagerStateM8532k, interfaceC53426d3M167615b, interfaceC53449i1, (InterfaceC53449i1) objMo12199O6, interfaceC53434f12, coroutineScope, c2738f2M10779j, function23, items, interfaceC53434f1), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 1797120 | AbstractC7990d.c.f41033d | (C2738f2.f14586e << 6), 2);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new h0(items, i14, z16, accessibilityData, c75572a3, function23, i15, i16));
        }
    }

    /* renamed from: d */
    public static final int m194037d(InterfaceC53434f1 interfaceC53434f1) {
        return interfaceC53434f1.getIntValue();
    }

    /* renamed from: e */
    public static final boolean m194038e(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: f */
    public static final void m194039f(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: g */
    public static final void m194040g(InterfaceC53434f1 interfaceC53434f1, int i14) {
        interfaceC53434f1.setIntValue(i14);
    }

    /* renamed from: h */
    public static final int m194041h(InterfaceC53434f1 interfaceC53434f1) {
        return interfaceC53434f1.getIntValue();
    }

    /* renamed from: i */
    public static final boolean m194042i(InterfaceC53426d3<Boolean> interfaceC53426d3) {
        return interfaceC53426d3.getValue().booleanValue();
    }

    /* renamed from: j */
    public static final boolean m194043j(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: k */
    public static final void m194044k(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* compiled from: EGDSTeamCarouselVerticalNavigation.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: qe3.a$y */
    public static final class y extends Lambda implements Function1<Boolean, Unit> {

        /* renamed from: d */
        public static final y f248107d = new y();

        public y() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            m194065a(bool.booleanValue());
            return Unit.f159932a;
        }

        /* renamed from: a */
        public final void m194065a(boolean z14) {
        }
    }

    /* compiled from: EGDSTeamCarouselVerticalNavigation.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: qe3.a$e0 */
    public static final class e0 extends Lambda implements Function2<Integer, Integer, Unit> {

        /* renamed from: d */
        public static final e0 f248004d = new e0();

        public e0() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Integer num, Integer num2) {
            m194053a(num.intValue(), num2.intValue());
            return Unit.f159932a;
        }

        /* renamed from: a */
        public final void m194053a(int i14, int i15) {
        }
    }
}
