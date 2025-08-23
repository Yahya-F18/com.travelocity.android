package i93;

import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2042r0;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.EnumC2048t0;
import androidx.compose.foundation.layout.InterfaceC2021k;
import androidx.compose.foundation.lazy.C2079a0;
import androidx.compose.foundation.lazy.C2080b;
import androidx.compose.foundation.lazy.InterfaceC2082c;
import androidx.compose.foundation.lazy.InterfaceC2135l;
import androidx.compose.foundation.lazy.InterfaceC2252x;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.material.C2809s0;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3080h;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import aw3.C5608k;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.flights.fdo.presentation.FlightDetailSideSheetViewModelImpl;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.air_app_excellence.C18373R;
import com.expediagroup.egds.components.core.composables.C18449p0;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import db3.C21585p;
import db3.EGDSColorTheme;
import dd3.EnumC21643f;
import du3.C23268a;
import j93.EGDSTeamFlexGridAttributes;
import j93.EGDSTeamLoadingGridAttributes;
import j93.EnumC36307d;
import java.util.List;
import k93.C38979a;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53493s2;
import kotlin.C53512x1;
import kotlin.C90423g0;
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
import md3.AbstractC52073a;
import md3.EnumC52075c;
import md3.EnumC52076d;
import org.jetbrains.annotations.NotNull;
import p307i2.C33519j;
import p396l2.C42759h;
import p396l2.C42769r;
import p607t1.C71330i;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p724x1.C81400d;
import p724x1.SpanStyle;
import xv3.InterfaceC84103o0;

/* compiled from: EGDSTeamFlexGrid.kt */
@Metadata(m122959d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\u001a)\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a]\u0010\u0014\u001a\u00020\u00032\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0002\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\u0014\b\u0002\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00030\u0012H\u0007¢\u0006\u0004\b\u0014\u0010\u0015\u001a \u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u000eH\u0080@¢\u0006\u0004\b\u0017\u0010\u0018\u001a-\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\u001a2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u001d\u0010\u001e\u001a[\u0010%\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\r\u001a\u00020\f2\u000e\b\u0002\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!2\u0017\u0010\u0004\u001a\u0013\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020\u00030\u0012¢\u0006\u0002\b$H\u0003ø\u0001\u0000¢\u0006\u0004\b%\u0010&\u001a\u001f\u0010(\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010'\u001a\u00020\bH\u0007¢\u0006\u0004\b(\u0010)\u001a\u001f\u0010*\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010'\u001a\u00020\bH\u0007¢\u0006\u0004\b*\u0010)\u001a\u0015\u0010-\u001a\u00020,2\u0006\u0010+\u001a\u00020\u001f¢\u0006\u0004\b-\u0010.\u001a\u000f\u00100\u001a\u00020/H\u0001¢\u0006\u0004\b0\u00101\u001a\u000f\u00102\u001a\u00020\u0003H\u0003¢\u0006\u0004\b2\u00103\u001a\u0017\u00105\u001a\u0002042\u0006\u0010'\u001a\u00020\bH\u0003¢\u0006\u0004\b5\u00106\u001a\u0017\u00108\u001a\u0002042\u0006\u00107\u001a\u00020\fH\u0003¢\u0006\u0004\b8\u00109\u001a\u000f\u0010:\u001a\u00020\u0003H\u0003¢\u0006\u0004\b:\u00103\u001a\u001a\u0010<\u001a\u00020\u00032\u0006\u0010;\u001a\u00020!H\u0003ø\u0001\u0000¢\u0006\u0004\b<\u0010=\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006>"}, m122960d2 = {"Lj93/b;", "loadingGridAttributes", "Lkotlin/Function0;", "", "content", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lj93/b;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "", "Lj93/a;", "tabs", "Landroidx/compose/ui/Modifier;", "modifier", "", "contentDescription", "", "selectedTabIndex", "Landroidx/compose/foundation/lazy/LazyListState;", "state", "Lkotlin/Function1;", "onSelectedTab", "b", "(Ljava/util/List;Landroidx/compose/ui/Modifier;Ljava/lang/String;ILandroidx/compose/foundation/lazy/LazyListState;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", FlightDetailSideSheetViewModelImpl.FLIGHT_DETAIL_SELECTED_INDEX, "n", "(Landroidx/compose/foundation/lazy/LazyListState;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "flexGridAttributes", "", "selected", "onClick", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lj93/a;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Lj93/d;", "gridType", "Ll2/h;", OTUXParamsKeys.OT_UX_WIDTH, "Landroidx/compose/foundation/layout/k;", "Lkotlin/ExtensionFunctionType;", "e", "(ZLjava/lang/String;Lkotlin/jvm/functions/Function0;Lj93/d;FLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;II)V", "item", "i", "(ZLj93/a;Landroidx/compose/runtime/a;I)V", "h", "tabButtonType", "Lmd3/c;", "q", "(Lj93/d;)Lmd3/c;", "Landroidx/compose/ui/graphics/Color;", "r", "(Landroidx/compose/runtime/a;I)J", "d", "(Landroidx/compose/runtime/a;I)V", "Lx1/d;", "p", "(Lj93/a;Landroidx/compose/runtime/a;I)Lx1/d;", "labelText", "o", "(Ljava/lang/String;Landroidx/compose/runtime/a;I)Lx1/d;", "g", "indicatorWidth", PhoneLaunchActivity.TAG, "(FLandroidx/compose/runtime/a;I)V", "air-app-excellence_travelocityRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: i93.d */
/* loaded from: classes7.dex */
public final class C33930d {

    /* compiled from: EGDSTeamFlexGrid.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/foundation/lazy/x;", "", "invoke", "(Landroidx/compose/foundation/lazy/x;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: i93.d$a */
    public static final class a extends Lambda implements Function1<InterfaceC2252x, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EGDSTeamLoadingGridAttributes f128576d;

        /* renamed from: e */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f128577e;

        /* compiled from: EGDSTeamFlexGrid.kt */
        @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u000b¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Landroidx/compose/foundation/lazy/c;", "", "it", "", "invoke", "(Landroidx/compose/foundation/lazy/c;ILandroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
        /* renamed from: i93.d$a$a, reason: collision with other inner class name */
        public static final class C89791a extends Lambda implements Function4<InterfaceC2082c, Integer, InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ EGDSTeamLoadingGridAttributes f128578d;

            /* renamed from: e */
            public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f128579e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C89791a(EGDSTeamLoadingGridAttributes eGDSTeamLoadingGridAttributes, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2) {
                super(4);
                this.f128578d = eGDSTeamLoadingGridAttributes;
                this.f128579e = function2;
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
                invoke(interfaceC2082c, num.intValue(), interfaceC3048a, num2.intValue());
                return Unit.f159932a;
            }

            public final void invoke(@NotNull InterfaceC2082c items, int i14, InterfaceC3048a interfaceC3048a, int i15) {
                Intrinsics.checkNotNullParameter(items, "$this$items");
                if ((i15 & 112) == 0) {
                    i15 |= interfaceC3048a.mo12283y(i14) ? 32 : 16;
                }
                if ((i15 & 721) == 144 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-2104582994, i15, -1, "com.expediagroup.egds.components.air_app_excellence.composables.EGDSTeamFlexGrid.<anonymous>.<anonymous>.<anonymous>.<anonymous> (EGDSTeamFlexGrid.kt:88)");
                }
                C33931e.m100919a(this.f128578d.getLoadingContentDescription(), i14, this.f128579e, interfaceC3048a, i15 & 112);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(EGDSTeamLoadingGridAttributes eGDSTeamLoadingGridAttributes, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2) {
            super(1);
            this.f128576d = eGDSTeamLoadingGridAttributes;
            this.f128577e = function2;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2252x interfaceC2252x) {
            invoke2(interfaceC2252x);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC2252x LazyRow) {
            Intrinsics.checkNotNullParameter(LazyRow, "$this$LazyRow");
            InterfaceC2252x.m8446e(LazyRow, this.f128576d.getLoadingItemCount(), null, null, C76975c.m241306c(-2104582994, true, new C89791a(this.f128576d, this.f128577e)), 6, null);
        }
    }

    /* compiled from: EGDSTeamFlexGrid.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    @DebugMetadata(m123674c = "com.expediagroup.egds.components.air_app_excellence.composables.EGDSTeamFlexGridKt$EGDSTeamFlexGrid$2$1", m123675f = "EGDSTeamFlexGrid.kt", m123676l = {100}, m123677m = "invokeSuspend")
    /* renamed from: i93.d$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f128580d;

        /* renamed from: e */
        public final /* synthetic */ LazyListState f128581e;

        /* renamed from: f */
        public final /* synthetic */ int f128582f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(LazyListState lazyListState, int i14, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f128581e = lazyListState;
            this.f128582f = i14;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return new b(this.f128581e, this.f128582f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f128580d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                LazyListState lazyListState = this.f128581e;
                int i15 = this.f128582f;
                this.f128580d = 1;
                if (C33930d.m100911n(lazyListState, i15, this) == objM68194g) {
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
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: EGDSTeamFlexGrid.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: i93.d$c */
    public static final class c extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EGDSTeamLoadingGridAttributes f128583d;

        /* renamed from: e */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f128584e;

        /* renamed from: f */
        public final /* synthetic */ int f128585f;

        /* renamed from: g */
        public final /* synthetic */ int f128586g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(EGDSTeamLoadingGridAttributes eGDSTeamLoadingGridAttributes, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, int i14, int i15) {
            super(2);
            this.f128583d = eGDSTeamLoadingGridAttributes;
            this.f128584e = function2;
            this.f128585f = i14;
            this.f128586g = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C33930d.m100898a(this.f128583d, this.f128584e, interfaceC3048a, C53512x1.m167679a(this.f128585f | 1), this.f128586g);
        }
    }

    /* compiled from: EGDSTeamFlexGrid.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: i93.d$e */
    public static final class e extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f128588d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(String str) {
            super(1);
            this.f128588d = str;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            String str = this.f128588d;
            if (str != null) {
                C77035t.m241632d0(semantics, str);
            }
        }
    }

    /* compiled from: EGDSTeamFlexGrid.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/foundation/lazy/x;", "", "invoke", "(Landroidx/compose/foundation/lazy/x;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: i93.d$f */
    public static final class f extends Lambda implements Function1<InterfaceC2252x, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<EGDSTeamFlexGridAttributes> f128589d;

        /* renamed from: e */
        public final /* synthetic */ int f128590e;

        /* renamed from: f */
        public final /* synthetic */ Function1<Integer, Unit> f128591f;

        /* compiled from: EGDSTeamFlexGrid.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
        /* renamed from: i93.d$f$a */
        public static final class a extends Lambda implements Function0<Unit> {

            /* renamed from: d */
            public final /* synthetic */ Function1<Integer, Unit> f128592d;

            /* renamed from: e */
            public final /* synthetic */ int f128593e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(Function1<? super Integer, Unit> function1, int i14) {
                super(0);
                this.f128592d = function1;
                this.f128593e = i14;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.f128592d.invoke(Integer.valueOf(this.f128593e));
            }
        }

        /* compiled from: LazyDsl.kt */
        @Metadata(m122959d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"T", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", "invoke", "(I)Ljava/lang/Object;", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
        @SourceDebugExtension
        /* renamed from: i93.d$f$b */
        public static final class b extends Lambda implements Function1<Integer, Object> {

            /* renamed from: d */
            public final /* synthetic */ List f128594d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(List list) {
                super(1);
                this.f128594d = list;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Object invoke(int i14) {
                this.f128594d.get(i14);
                return null;
            }
        }

        /* compiled from: LazyDsl.kt */
        @Metadata(m122959d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u000b¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"T", "Landroidx/compose/foundation/lazy/c;", "", "it", "", "invoke", "(Landroidx/compose/foundation/lazy/c;ILandroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
        @SourceDebugExtension
        /* renamed from: i93.d$f$c */
        public static final class c extends Lambda implements Function4<InterfaceC2082c, Integer, InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ List f128595d;

            /* renamed from: e */
            public final /* synthetic */ int f128596e;

            /* renamed from: f */
            public final /* synthetic */ Function1 f128597f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(List list, int i14, Function1 function1) {
                super(4);
                this.f128595d = list;
                this.f128596e = i14;
                this.f128597f = function1;
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
                invoke(interfaceC2082c, num.intValue(), interfaceC3048a, num2.intValue());
                return Unit.f159932a;
            }

            public final void invoke(@NotNull InterfaceC2082c interfaceC2082c, int i14, InterfaceC3048a interfaceC3048a, int i15) {
                int i16;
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
                EGDSTeamFlexGridAttributes eGDSTeamFlexGridAttributes = (EGDSTeamFlexGridAttributes) this.f128595d.get(i14);
                interfaceC3048a.mo12271u(-1419451833);
                boolean z14 = true;
                boolean z15 = i14 == this.f128596e;
                interfaceC3048a.mo12271u(924046816);
                boolean zMo12268t = interfaceC3048a.mo12268t(this.f128597f);
                if ((((i16 & 112) ^ 48) <= 32 || !interfaceC3048a.mo12283y(i14)) && (i16 & 48) != 32) {
                    z14 = false;
                }
                boolean z16 = zMo12268t | z14;
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (z16 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new a(this.f128597f, i14);
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                C33930d.m100900c(eGDSTeamFlexGridAttributes, z15, (Function0) objMo12199O, interfaceC3048a, 0);
                interfaceC3048a.mo12262r();
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public f(List<EGDSTeamFlexGridAttributes> list, int i14, Function1<? super Integer, Unit> function1) {
            super(1);
            this.f128589d = list;
            this.f128590e = i14;
            this.f128591f = function1;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2252x interfaceC2252x) {
            invoke2(interfaceC2252x);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC2252x LazyRow) {
            Intrinsics.checkNotNullParameter(LazyRow, "$this$LazyRow");
            List<EGDSTeamFlexGridAttributes> list = this.f128589d;
            LazyRow.mo7967j(list.size(), null, new b(list), C76975c.m241306c(-1091073711, true, new c(list, this.f128590e, this.f128591f)));
        }
    }

    /* compiled from: EGDSTeamFlexGrid.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    @DebugMetadata(m123674c = "com.expediagroup.egds.components.air_app_excellence.composables.EGDSTeamFlexGridKt$EGDSTeamFlexGrid$7$1", m123675f = "EGDSTeamFlexGrid.kt", m123676l = {148}, m123677m = "invokeSuspend")
    /* renamed from: i93.d$g */
    public static final class g extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f128598d;

        /* renamed from: e */
        public final /* synthetic */ LazyListState f128599e;

        /* renamed from: f */
        public final /* synthetic */ int f128600f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(LazyListState lazyListState, int i14, Continuation<? super g> continuation) {
            super(2, continuation);
            this.f128599e = lazyListState;
            this.f128600f = i14;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return new g(this.f128599e, this.f128600f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f128598d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                LazyListState lazyListState = this.f128599e;
                int i15 = this.f128600f;
                this.f128598d = 1;
                if (C33930d.m100911n(lazyListState, i15, this) == objM68194g) {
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

    /* compiled from: EGDSTeamFlexGrid.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: i93.d$h */
    public static final class h extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<EGDSTeamFlexGridAttributes> f128601d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f128602e;

        /* renamed from: f */
        public final /* synthetic */ String f128603f;

        /* renamed from: g */
        public final /* synthetic */ int f128604g;

        /* renamed from: h */
        public final /* synthetic */ LazyListState f128605h;

        /* renamed from: i */
        public final /* synthetic */ Function1<Integer, Unit> f128606i;

        /* renamed from: j */
        public final /* synthetic */ int f128607j;

        /* renamed from: k */
        public final /* synthetic */ int f128608k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public h(List<EGDSTeamFlexGridAttributes> list, Modifier modifier, String str, int i14, LazyListState lazyListState, Function1<? super Integer, Unit> function1, int i15, int i16) {
            super(2);
            this.f128601d = list;
            this.f128602e = modifier;
            this.f128603f = str;
            this.f128604g = i14;
            this.f128605h = lazyListState;
            this.f128606i = function1;
            this.f128607j = i15;
            this.f128608k = i16;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C33930d.m100899b(this.f128601d, this.f128602e, this.f128603f, this.f128604g, this.f128605h, this.f128606i, interfaceC3048a, C53512x1.m167679a(this.f128607j | 1), this.f128608k);
        }
    }

    /* compiled from: EGDSTeamFlexGrid.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u000b¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/foundation/layout/k;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/foundation/layout/k;Landroidx/compose/runtime/a;I)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: i93.d$i */
    public static final class i extends Lambda implements Function3<InterfaceC2021k, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f128609d;

        /* renamed from: e */
        public final /* synthetic */ EGDSTeamFlexGridAttributes f128610e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(boolean z14, EGDSTeamFlexGridAttributes eGDSTeamFlexGridAttributes) {
            super(3);
            this.f128609d = z14;
            this.f128610e = eGDSTeamFlexGridAttributes;
        }

        /* renamed from: a */
        public final void m100917a(@NotNull InterfaceC2021k FlexTileContainer, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(FlexTileContainer, "$this$FlexTileContainer");
            if ((i14 & 81) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1551917745, i14, -1, "com.expediagroup.egds.components.air_app_excellence.composables.FlexGrid.<anonymous>.<anonymous> (EGDSTeamFlexGrid.kt:184)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            Modifier modifierM7573h = C2043r1.m7573h(C1998d1.m7351n(companion, c18518c.m48128C5(interfaceC3048a, i15), c18518c.m48112A5(interfaceC3048a, i15), c18518c.m48128C5(interfaceC3048a, i15), c18518c.m48112A5(interfaceC3048a, i15)), 0.0f, 1, null);
            InterfaceC3070c.b bVarM12804g = InterfaceC3070c.INSTANCE.m12804g();
            boolean z14 = this.f128609d;
            EGDSTeamFlexGridAttributes eGDSTeamFlexGridAttributes = this.f128610e;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), bVarM12804g, interfaceC3048a, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7573h);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            C33930d.m100905h(z14, eGDSTeamFlexGridAttributes, interfaceC3048a, 0);
            C33930d.m100906i(z14, eGDSTeamFlexGridAttributes, interfaceC3048a, 0);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2021k interfaceC2021k, InterfaceC3048a interfaceC3048a, Integer num) {
            m100917a(interfaceC2021k, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSTeamFlexGrid.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: i93.d$j */
    public static final class j extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EGDSTeamFlexGridAttributes f128611d;

        /* renamed from: e */
        public final /* synthetic */ boolean f128612e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f128613f;

        /* renamed from: g */
        public final /* synthetic */ int f128614g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(EGDSTeamFlexGridAttributes eGDSTeamFlexGridAttributes, boolean z14, Function0<Unit> function0, int i14) {
            super(2);
            this.f128611d = eGDSTeamFlexGridAttributes;
            this.f128612e = z14;
            this.f128613f = function0;
            this.f128614g = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C33930d.m100900c(this.f128611d, this.f128612e, this.f128613f, interfaceC3048a, C53512x1.m167679a(this.f128614g | 1));
        }
    }

    /* compiled from: EGDSTeamFlexGrid.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: i93.d$k */
    public static final class k extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f128615d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(int i14) {
            super(2);
            this.f128615d = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C33930d.m100901d(interfaceC3048a, C53512x1.m167679a(this.f128615d | 1));
        }
    }

    /* compiled from: EGDSTeamFlexGrid.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: i93.d$l */
    public static final class l extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public static final l f128616d = new l();

        public l() {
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

    /* compiled from: EGDSTeamFlexGrid.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: i93.d$m */
    public static final class m extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f128617d;

        /* renamed from: e */
        public final /* synthetic */ boolean f128618e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(String str, boolean z14) {
            super(1);
            this.f128617d = str;
            this.f128618e = z14;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w clearAndSetSemantics) {
            Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
            C77035t.m241632d0(clearAndSetSemantics, this.f128617d);
            C77035t.m241656p0(clearAndSetSemantics, this.f128618e);
        }
    }

    /* compiled from: EGDSTeamFlexGrid.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: i93.d$n */
    public static final class n extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f128619d;

        /* renamed from: e */
        public final /* synthetic */ String f128620e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f128621f;

        /* renamed from: g */
        public final /* synthetic */ EnumC36307d f128622g;

        /* renamed from: h */
        public final /* synthetic */ float f128623h;

        /* renamed from: i */
        public final /* synthetic */ Function3<InterfaceC2021k, InterfaceC3048a, Integer, Unit> f128624i;

        /* renamed from: j */
        public final /* synthetic */ int f128625j;

        /* renamed from: k */
        public final /* synthetic */ int f128626k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public n(boolean z14, String str, Function0<Unit> function0, EnumC36307d enumC36307d, float f14, Function3<? super InterfaceC2021k, ? super InterfaceC3048a, ? super Integer, Unit> function3, int i14, int i15) {
            super(2);
            this.f128619d = z14;
            this.f128620e = str;
            this.f128621f = function0;
            this.f128622g = enumC36307d;
            this.f128623h = f14;
            this.f128624i = function3;
            this.f128625j = i14;
            this.f128626k = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C33930d.m100902e(this.f128619d, this.f128620e, this.f128621f, this.f128622g, this.f128623h, this.f128624i, interfaceC3048a, C53512x1.m167679a(this.f128625j | 1), this.f128626k);
        }
    }

    /* compiled from: EGDSTeamFlexGrid.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: i93.d$o */
    public static final class o extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ float f128627d;

        /* renamed from: e */
        public final /* synthetic */ int f128628e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o(float f14, int i14) {
            super(2);
            this.f128627d = f14;
            this.f128628e = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C33930d.m100903f(this.f128627d, interfaceC3048a, C53512x1.m167679a(this.f128628e | 1));
        }
    }

    /* compiled from: EGDSTeamFlexGrid.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: i93.d$p */
    public static final class p extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f128629d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public p(int i14) {
            super(2);
            this.f128629d = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C33930d.m100904g(interfaceC3048a, C53512x1.m167679a(this.f128629d | 1));
        }
    }

    /* compiled from: EGDSTeamFlexGrid.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: i93.d$q */
    public static final class q extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f128630d;

        /* renamed from: e */
        public final /* synthetic */ EGDSTeamFlexGridAttributes f128631e;

        /* renamed from: f */
        public final /* synthetic */ int f128632f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public q(boolean z14, EGDSTeamFlexGridAttributes eGDSTeamFlexGridAttributes, int i14) {
            super(2);
            this.f128630d = z14;
            this.f128631e = eGDSTeamFlexGridAttributes;
            this.f128632f = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C33930d.m100905h(this.f128630d, this.f128631e, interfaceC3048a, C53512x1.m167679a(this.f128632f | 1));
        }
    }

    /* compiled from: EGDSTeamFlexGrid.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: i93.d$r */
    public static final class r extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f128633d;

        /* renamed from: e */
        public final /* synthetic */ EGDSTeamFlexGridAttributes f128634e;

        /* renamed from: f */
        public final /* synthetic */ int f128635f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public r(boolean z14, EGDSTeamFlexGridAttributes eGDSTeamFlexGridAttributes, int i14) {
            super(2);
            this.f128633d = z14;
            this.f128634e = eGDSTeamFlexGridAttributes;
            this.f128635f = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C33930d.m100906i(this.f128633d, this.f128634e, interfaceC3048a, C53512x1.m167679a(this.f128635f | 1));
        }
    }

    /* compiled from: EGDSTeamFlexGrid.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: i93.d$s */
    public /* synthetic */ class s {

        /* renamed from: a */
        public static final /* synthetic */ int[] f128636a;

        static {
            int[] iArr = new int[EnumC36307d.values().length];
            try {
                iArr[EnumC36307d.f139351g.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC36307d.f139352h.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f128636a = iArr;
        }
    }

    /* compiled from: SafeCollector.common.kt */
    @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J!\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0007"}, m122960d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Law3/i;", "Law3/j;", "collector", "", "collect", "(Law3/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: i93.d$t */
    public static final class t implements InterfaceC5604i<Integer> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC5604i f128637d;

        /* compiled from: Emitters.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"T", "R", "value", "", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
        @SourceDebugExtension
        /* renamed from: i93.d$t$a */
        public static final class a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC5606j f128638d;

            /* compiled from: Emitters.kt */
            @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
            @DebugMetadata(m123674c = "com.expediagroup.egds.components.air_app_excellence.composables.EGDSTeamFlexGridKt$animateScrollSelectedItemToCenter$$inlined$filter$1$2", m123675f = "EGDSTeamFlexGrid.kt", m123676l = {223}, m123677m = "emit")
            @SourceDebugExtension
            /* renamed from: i93.d$t$a$a, reason: collision with other inner class name */
            public static final class C89792a extends ContinuationImpl {

                /* renamed from: d */
                public /* synthetic */ Object f128639d;

                /* renamed from: e */
                public int f128640e;

                public C89792a(Continuation continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(@NotNull Object obj) {
                    this.f128639d = obj;
                    this.f128640e |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(InterfaceC5606j interfaceC5606j) {
                this.f128638d = interfaceC5606j;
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
                    boolean r0 = r6 instanceof i93.C33930d.t.a.C89792a
                    if (r0 == 0) goto L13
                    r0 = r6
                    i93.d$t$a$a r0 = (i93.C33930d.t.a.C89792a) r0
                    int r1 = r0.f128640e
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.f128640e = r1
                    goto L18
                L13:
                    i93.d$t$a$a r0 = new i93.d$t$a$a
                    r0.<init>(r6)
                L18:
                    java.lang.Object r6 = r0.f128639d
                    java.lang.Object r1 = du3.C23268a.m68194g()
                    int r2 = r0.f128640e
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
                    aw3.j r4 = r4.f128638d
                    r6 = r5
                    java.lang.Number r6 = (java.lang.Number) r6
                    int r6 = r6.intValue()
                    if (r6 <= 0) goto L48
                    r0.f128640e = r3
                    java.lang.Object r4 = r4.emit(r5, r0)
                    if (r4 != r1) goto L48
                    return r1
                L48:
                    kotlin.Unit r4 = kotlin.Unit.f159932a
                    return r4
                */
                throw new UnsupportedOperationException("Method not decompiled: i93.C33930d.t.a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public t(InterfaceC5604i interfaceC5604i) {
            this.f128637d = interfaceC5604i;
        }

        @Override // aw3.InterfaceC5604i
        public Object collect(@NotNull InterfaceC5606j<? super Integer> interfaceC5606j, @NotNull Continuation continuation) {
            Object objCollect = this.f128637d.collect(new a(interfaceC5606j), continuation);
            return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
        }
    }

    /* compiled from: EGDSTeamFlexGrid.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "g", "()Ljava/lang/Integer;"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: i93.d$u */
    public static final class u extends Lambda implements Function0<Integer> {

        /* renamed from: d */
        public final /* synthetic */ LazyListState f128642d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public u(LazyListState lazyListState) {
            super(0);
            this.f128642d = lazyListState;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final Integer invoke() {
            return Integer.valueOf(C42769r.m134846g(this.f128642d.m7718t().mo7667b()));
        }
    }

    /* compiled from: EGDSTeamFlexGrid.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@"}, m122960d2 = {"<anonymous>", "", "viewportWidth", ""}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.expediagroup.egds.components.air_app_excellence.composables.EGDSTeamFlexGridKt$animateScrollSelectedItemToCenter$4", m123675f = "EGDSTeamFlexGrid.kt", m123676l = {162}, m123677m = "invokeSuspend")
    /* renamed from: i93.d$v */
    public static final class v extends SuspendLambda implements Function2<Integer, Continuation<? super Boolean>, Object> {

        /* renamed from: d */
        public int f128643d;

        /* renamed from: e */
        public /* synthetic */ int f128644e;

        /* renamed from: f */
        public final /* synthetic */ LazyListState f128645f;

        /* renamed from: g */
        public final /* synthetic */ int f128646g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public v(LazyListState lazyListState, int i14, Continuation<? super v> continuation) {
            super(2, continuation);
            this.f128645f = lazyListState;
            this.f128646g = i14;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            v vVar = new v(this.f128645f, this.f128646g, continuation);
            vVar.f128644e = ((Number) obj).intValue();
            return vVar;
        }

        public final Object invoke(int i14, Continuation<? super Boolean> continuation) {
            return ((v) create(Integer.valueOf(i14), continuation)).invokeSuspend(Unit.f159932a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f128643d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                float size = (this.f128644e / 2.0f) - (((InterfaceC2135l) CollectionsKt.m123361v0(this.f128645f.m7718t().mo7673h())).getSize() / 2.0f);
                this.f128643d = 1;
                if (this.f128645f.m7707g(this.f128646g, -((int) size), this) == objM68194g) {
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

    /* JADX WARN: Removed duplicated region for block: B:30:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:98:? A[RETURN, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m100898a(j93.EGDSTeamLoadingGridAttributes r25, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r26, androidx.compose.runtime.InterfaceC3048a r27, int r28, int r29) {
        /*
            Method dump skipped, instructions count: 542
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: i93.C33930d.m100898a(j93.b, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: b */
    public static final void m100899b(@NotNull List<EGDSTeamFlexGridAttributes> tabs, Modifier modifier, String str, int i14, LazyListState lazyListState, Function1<? super Integer, Unit> function1, InterfaceC3048a interfaceC3048a, int i15, int i16) {
        LazyListState lazyListStateM7737c;
        int i17;
        Intrinsics.checkNotNullParameter(tabs, "tabs");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-624388521);
        Modifier modifier2 = (i16 & 2) != 0 ? Modifier.INSTANCE : modifier;
        String str2 = (i16 & 4) != 0 ? null : str;
        int i18 = (i16 & 8) != 0 ? 0 : i14;
        if ((i16 & 16) != 0) {
            lazyListStateM7737c = C2079a0.m7737c(i18, 0, interfaceC3048aMo12172C, (i15 >> 9) & 14, 2);
            i17 = (-57345) & i15;
        } else {
            lazyListStateM7737c = lazyListState;
            i17 = i15;
        }
        Function1<? super Integer, Unit> function12 = (i16 & 32) != 0 ? d.f128587d : function1;
        if (C3049b.m12463J()) {
            C3049b.m12472S(-624388521, i17, -1, "com.expediagroup.egds.components.air_app_excellence.composables.EGDSTeamFlexGrid (EGDSTeamFlexGrid.kt:112)");
        }
        Modifier.Companion companion = Modifier.INSTANCE;
        interfaceC3048aMo12172C.mo12271u(952322587);
        boolean z14 = (((i15 & 896) ^ 384) > 256 && interfaceC3048aMo12172C.mo12268t(str2)) || (i15 & 384) == 256;
        Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
        if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new e(str2);
            interfaceC3048aMo12172C.mo12187I(objMo12199O);
        }
        interfaceC3048aMo12172C.mo12262r();
        Modifier modifierM6657c = FocusableKt.m6657c(C3519q2.m15206a(C77028m.m241498f(companion, false, (Function1) objMo12199O, 1, null), "EGDSTeamFlexGridLoaded"), false, null, 3, null);
        InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
        int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
        InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
        Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM6657c);
        InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
        Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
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
        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
        Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
        if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
            interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
            interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
        }
        C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
        C2044s c2044s = C2044s.f10280a;
        Modifier modifierM7573h = C2043r1.m7573h(modifier2, 0.0f, 1, null);
        EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048aMo12172C.mo12231e(C21585p.m63423d());
        Color colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getSurface()) : null;
        interfaceC3048aMo12172C.mo12271u(585752980);
        long jM47991vo = colorM13116j == null ? C18516a.f60310a.m47991vo(interfaceC3048aMo12172C, C18516a.f60311b) : colorM13116j.getValue();
        interfaceC3048aMo12172C.mo12262r();
        Function1<? super Integer, Unit> function13 = function12;
        C2080b.m7740b(C1882e.m6778d(modifierM7573h, jM47991vo, null, 2, null), lazyListStateM7737c, null, false, null, null, null, false, new f(tabs, i18, function12), interfaceC3048aMo12172C, (i17 >> 9) & 112, 252);
        m100901d(interfaceC3048aMo12172C, 0);
        interfaceC3048aMo12172C.mo12244l();
        if (!tabs.isEmpty()) {
            Boolean bool = Boolean.TRUE;
            interfaceC3048aMo12172C.mo12271u(952352817);
            boolean z15 = ((((i15 & 7168) ^ 3072) > 2048 && interfaceC3048aMo12172C.mo12283y(i18)) || (i15 & 3072) == 2048) | ((((57344 & i15) ^ 24576) > 16384 && interfaceC3048aMo12172C.mo12268t(lazyListStateM7737c)) || (i15 & 24576) == 16384);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (z15 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new g(lazyListStateM7737c, i18, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(bool, (Function2) objMo12199O2, interfaceC3048aMo12172C, 70);
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new h(tabs, modifier2, str2, i18, lazyListStateM7737c, function13, i15, i16));
        }
    }

    /* renamed from: c */
    public static final void m100900c(@NotNull EGDSTeamFlexGridAttributes flexGridAttributes, boolean z14, @NotNull Function0<Unit> onClick, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        boolean z15;
        Function0<Unit> function0;
        Intrinsics.checkNotNullParameter(flexGridAttributes, "flexGridAttributes");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1361235094);
        if ((i14 & 14) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(flexGridAttributes) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 112) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 32 : 16;
        }
        if ((i14 & 896) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onClick) ? 256 : 128;
        }
        if ((i15 & 731) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            z15 = z14;
            function0 = onClick;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1361235094, i15, -1, "com.expediagroup.egds.components.air_app_excellence.composables.FlexGrid (EGDSTeamFlexGrid.kt:171)");
            }
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            float fM134762p = C42759h.m134762p(c18518c.m48509y5(interfaceC3048aMo12172C, i16) + c18518c.m48152F5(interfaceC3048aMo12172C, i16));
            InterfaceC3070c interfaceC3070cM12801d = InterfaceC3070c.INSTANCE.m12801d();
            Modifier modifierM7556b = C2042r0.m7556b(Modifier.INSTANCE, EnumC2048t0.Max);
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(interfaceC3070cM12801d, false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7556b);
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
            z15 = z14;
            function0 = onClick;
            m100902e(z15, flexGridAttributes.getContentDescription(), function0, flexGridAttributes.getTabButtonType(), fM134762p, C76975c.m241308e(-1551917745, true, new i(z14, flexGridAttributes), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, ((i15 >> 3) & 14) | 196608 | (i15 & 896), 0);
            interfaceC3048aMo12172C.mo12271u(138254815);
            if (z15) {
                m100903f(fM134762p, interfaceC3048aMo12172C, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new j(flexGridAttributes, z15, function0, i14));
        }
    }

    /* renamed from: d */
    public static final void m100901d(InterfaceC3048a interfaceC3048a, int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-720879445);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-720879445, i14, -1, "com.expediagroup.egds.components.air_app_excellence.composables.FlexGridDivider (EGDSTeamFlexGrid.kt:319)");
            }
            C2809s0.m11172a(C3519q2.m15206a(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), "EGDSTeamFlexGridDivider"), m100915r(interfaceC3048aMo12172C, 0), C18518c.f60317a.m48438p6(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, interfaceC3048aMo12172C, 6, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new k(i14));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x020e  */
    /* JADX WARN: Removed duplicated region for block: B:112:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01aa  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m100902e(boolean r24, java.lang.String r25, kotlin.jvm.functions.Function0<kotlin.Unit> r26, j93.EnumC36307d r27, float r28, kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.InterfaceC2021k, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r29, androidx.compose.runtime.InterfaceC3048a r30, int r31, int r32) {
        /*
            Method dump skipped, instructions count: 542
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: i93.C33930d.m100902e(boolean, java.lang.String, kotlin.jvm.functions.Function0, j93.d, float, kotlin.jvm.functions.Function3, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: f */
    public static final void m100903f(float f14, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-125520862);
        if ((i14 & 14) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12277w(f14) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 11) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-125520862, i15, -1, "com.expediagroup.egds.components.air_app_excellence.composables.Indicator (EGDSTeamFlexGrid.kt:364)");
            }
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            float fM134762p = C42759h.m134762p(c18518c.m48325b5(interfaceC3048aMo12172C, i16) * C38979a.m116451a(interfaceC3048aMo12172C, 0));
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM6778d = C1882e.m6778d(C3080h.m12843a(C2043r1.m7577l(C2043r1.m7573h(C2043r1.m7567b(companion, f14, 0.0f, 2, null), 0.0f, 1, null), c18518c.m48469t5(interfaceC3048aMo12172C, i16)), C2329e.m8720d(fM134762p)), C18516a.f60310a.m47616hh(interfaceC3048aMo12172C, C18516a.f60311b), null, 2, null);
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM6778d);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            BoxKt.m7200a(C2024l.f10204a.mo7509j(companion), interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new o(f14, i14));
        }
    }

    /* renamed from: g */
    public static final void m100904g(InterfaceC3048a interfaceC3048a, int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1504575820);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1504575820, i14, -1, "com.expediagroup.egds.components.air_app_excellence.composables.LoadingContent (EGDSTeamFlexGrid.kt:352)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "EGDSTeamFlexGridLoadingCell");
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
            C18449p0.m46231a(EnumC21643f.f74847e, null, null, interfaceC3048aMo12172C, 6, 6);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new p(i14));
        }
    }

    /* renamed from: h */
    public static final void m100905h(boolean z14, @NotNull EGDSTeamFlexGridAttributes item, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(item, "item");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(182902265);
        if ((i14 & 14) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12274v(z14) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 112) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(item) ? 32 : 16;
        }
        if ((i15 & 91) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(182902265, i15, -1, "com.expediagroup.egds.components.air_app_excellence.composables.ShowDateText (EGDSTeamFlexGrid.kt:278)");
            }
            if (z14) {
                interfaceC3048aMo12172C.mo12271u(461957670);
                C18465v0.m46469b(m100912o(item.getLabelText(), interfaceC3048aMo12172C, 0), new AbstractC52073a.b(EnumC52076d.f208148e, null, C33519j.INSTANCE.m99525a(), null, 10, null), C3519q2.m15206a(Modifier.INSTANCE, "DateText"), 0, 0, null, interfaceC3048aMo12172C, (AbstractC52073a.b.f208126f << 3) | 384, 56);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(462299724);
                C18465v0.m46468a(item.getLabelText(), new AbstractC52073a.b(EnumC52076d.f208148e, EnumC52075c.f208134e, C33519j.INSTANCE.m99525a(), null, 8, null), C3519q2.m15206a(Modifier.INSTANCE, "DateText"), 0, 0, null, interfaceC3048aMo12172C, (AbstractC52073a.b.f208126f << 3) | 384, 56);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new q(z14, item, i14));
        }
    }

    /* renamed from: i */
    public static final void m100906i(boolean z14, @NotNull EGDSTeamFlexGridAttributes item, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(item, "item");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-629856460);
        if ((i14 & 14) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12274v(z14) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 112) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(item) ? 32 : 16;
        }
        if ((i15 & 91) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-629856460, i15, -1, "com.expediagroup.egds.components.air_app_excellence.composables.ShowPriceText (EGDSTeamFlexGrid.kt:242)");
            }
            String valueText = item.getValueText();
            if (valueText == null || valueText.length() == 0) {
                interfaceC3048aMo12172C.mo12271u(495657884);
                C18465v0.m46468a(C71330i.m223057b(C18373R.string.date_range_empty_price, interfaceC3048aMo12172C, 0), new AbstractC52073a.c(EnumC52076d.f208149f, null, C33519j.INSTANCE.m99525a(), null, 10, null), C3519q2.m15206a(Modifier.INSTANCE, "PriceText"), 0, 0, null, interfaceC3048aMo12172C, (AbstractC52073a.c.f208127f << 3) | 384, 56);
                interfaceC3048aMo12172C.mo12262r();
            } else if (z14) {
                interfaceC3048aMo12172C.mo12271u(496025265);
                C18465v0.m46469b(m100913p(item, interfaceC3048aMo12172C, (i15 >> 3) & 14), new AbstractC52073a.c(EnumC52076d.f208149f, null, C33519j.INSTANCE.m99525a(), null, 10, null), C3519q2.m15206a(Modifier.INSTANCE, "PriceText"), 0, 0, null, interfaceC3048aMo12172C, (AbstractC52073a.c.f208127f << 3) | 384, 56);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(496360003);
                C18465v0.m46468a(item.getValueText(), new AbstractC52073a.c(EnumC52076d.f208149f, m100914q(item.getTabButtonType()), C33519j.INSTANCE.m99525a(), null, 8, null), C3519q2.m15206a(Modifier.INSTANCE, "PriceText"), 0, 0, null, interfaceC3048aMo12172C, (AbstractC52073a.c.f208127f << 3) | 384, 56);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new r(z14, item, i14));
        }
    }

    /* renamed from: n */
    public static final Object m100911n(@NotNull LazyListState lazyListState, int i14, @NotNull Continuation<? super Unit> continuation) {
        Object objM25654E = C5608k.m25654E(new t(C53493s2.m167632s(new u(lazyListState))), new v(lazyListState, i14, null), continuation);
        return objM25654E == C23268a.m68194g() ? objM25654E : Unit.f159932a;
    }

    /* renamed from: o */
    public static final C81400d m100912o(String str, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-1490383167);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1490383167, i14, -1, "com.expediagroup.egds.components.air_app_excellence.composables.getSelectedDateText (EGDSTeamFlexGrid.kt:342)");
        }
        EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
        C81400d.a aVar = new C81400d.a(0, 1, null);
        Color colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getOnSurface()) : null;
        int iM257456o = aVar.m257456o(new SpanStyle(colorM13116j == null ? C18516a.f60310a.m47616hh(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue(), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, null, 65534, null));
        try {
            aVar.m257448g(str);
            Unit unit = Unit.f159932a;
            aVar.m257453l(iM257456o);
            C81400d c81400dM257458q = aVar.m257458q();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return c81400dM257458q;
        } catch (Throwable th4) {
            aVar.m257453l(iM257456o);
            throw th4;
        }
    }

    /* renamed from: p */
    public static final C81400d m100913p(EGDSTeamFlexGridAttributes eGDSTeamFlexGridAttributes, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-1172485725);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1172485725, i14, -1, "com.expediagroup.egds.components.air_app_excellence.composables.getSelectedPriceText (EGDSTeamFlexGrid.kt:331)");
        }
        EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
        C81400d.a aVar = new C81400d.a(0, 1, null);
        Color colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getOnSurface()) : null;
        int iM257456o = aVar.m257456o(new SpanStyle(colorM13116j == null ? C18516a.f60310a.m47616hh(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue(), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, null, 65534, null));
        try {
            aVar.append(eGDSTeamFlexGridAttributes.getValueText());
            Unit unit = Unit.f159932a;
            aVar.m257453l(iM257456o);
            C81400d c81400dM257458q = aVar.m257458q();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return c81400dM257458q;
        } catch (Throwable th4) {
            aVar.m257453l(iM257456o);
            throw th4;
        }
    }

    @NotNull
    /* renamed from: q */
    public static final EnumC52075c m100914q(@NotNull EnumC36307d tabButtonType) {
        Intrinsics.checkNotNullParameter(tabButtonType, "tabButtonType");
        int i14 = s.f128636a[tabButtonType.ordinal()];
        return i14 != 1 ? i14 != 2 ? EnumC52075c.f208134e : EnumC52075c.f208136g : EnumC52075c.f208137h;
    }

    /* renamed from: r */
    public static final long m100915r(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-1184409264);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1184409264, i14, -1, "com.expediagroup.egds.components.air_app_excellence.composables.tabsDividerColor (EGDSTeamFlexGrid.kt:316)");
        }
        EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
        Color colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getOnSurface()) : null;
        long jM46943I0 = colorM13116j == null ? C18516a.f60310a.m46943I0(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM46943I0;
    }

    /* compiled from: EGDSTeamFlexGrid.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: i93.d$d */
    public static final class d extends Lambda implements Function1<Integer, Unit> {

        /* renamed from: d */
        public static final d f128587d = new d();

        public d() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            m100916a(num.intValue());
            return Unit.f159932a;
        }

        /* renamed from: a */
        public final void m100916a(int i14) {
        }
    }
}
