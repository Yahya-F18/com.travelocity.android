package ax2;

import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import ax2.AbstractC5677c;
import ax2.C5697w;
import cc0.SharedUIAndroid_TripsPageHeaderQuery;
import com.expediagroup.egds.components.core.composables.C18400a1;
import com.expediagroup.egds.components.core.composables.C18409b0;
import com.expediagroup.egds.components.core.composables.C18450q;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.EGDSTypographyAttributes;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import cx2.C20939u;
import du3.C23268a;
import ec0.TripsLoyaltyOverviewMoreInfoDialog;
import ec0.TripsMoreInfoTrigger;
import ec0.TripsUIAddDescription;
import ec0.TripsUIEditTripFormSheet;
import ec0.TripsUILinkTrigger;
import ec0.TripsUILoyaltyOverview;
import ec0.TripsUIPageHeaderResponse;
import ge.EgdsLoyaltyBadge;
import iz2.InterfaceC35841c;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import ke.UiLinkAction;
import ke.UisPrimeClientSideAnalytics;
import kotlin.C20482l0;
import kotlin.C20520z;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53498u;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.FullScreenDialogData;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import mc3.EGDSDialogButtonAttributes;
import mc3.EnumC46643c;
import md0.ContextInput;
import md0.z04;
import md3.AbstractC52073a;
import md3.AbstractC52077e;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import p659v1.C77024i;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import rz2.C66892f0;
import rz2.C66903q;
import s72.C68042r;
import t50.TripsUIButton;
import t50.TripsUILinkButton;
import tc3.AbstractC72106j;
import tc3.EnumC72105i;
import tv2.AbstractC74249l0;
import tv2.C74273y;
import tv2.InterfaceC74271w0;
import tz2.C74592x;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import uz2.EnumC76865f;
import vj0.InterfaceC77835d;
import vz2.AbstractC78634e;
import wt2.C80871f;
import wt2.InterfaceC80867b;
import wz2.EnumC81214a;
import xv2.C84037a;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: TripsUIPageHeaderView.kt */
@Metadata(m122959d1 = {"\u0000®\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\u001aM\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bH\u0007¢\u0006\u0004\b\f\u0010\r\u001a!\u0010\u000f\u001a\u00020\n2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0017\u0010\u0012\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u0011H\u0003¢\u0006\u0004\b\u0012\u0010\u0013\u001a+\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0017\u001a\u00020\u0016H\u0003¢\u0006\u0004\b\u0018\u0010\u0019\u001a5\u0010\u001e\u001a\u00020\n2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u0017\u001a\u00020\u00162\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\n0\bH\u0003¢\u0006\u0004\b\u001e\u0010\u001f\u001a9\u0010'\u001a\b\u0012\u0004\u0012\u00020&0%2\u0006\u0010!\u001a\u00020 2\u0006\u0010#\u001a\u00020\"2\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\n0\bH\u0002¢\u0006\u0004\b'\u0010(\u001a;\u0010.\u001a\u00020\n2\b\u0010*\u001a\u0004\u0018\u00010)2\u0006\u0010,\u001a\u00020+2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u000e\b\u0002\u0010$\u001a\b\u0012\u0004\u0012\u00020\n0-H\u0003¢\u0006\u0004\b.\u0010/\u001aG\u0010:\u001a\u00020\n2\b\u00100\u001a\u0004\u0018\u00010+2\b\u00101\u001a\u0004\u0018\u00010+2\u0006\u00103\u001a\u0002022\b\b\u0002\u00105\u001a\u0002042\b\b\u0002\u00107\u001a\u0002062\b\b\u0002\u00109\u001a\u000208¢\u0006\u0004\b:\u0010;\"\u0018\u0010>\u001a\u00020+*\u00020\u00048BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b<\u0010=\"\u001e\u0010B\u001a\b\u0012\u0004\u0012\u00020+0?*\u00020\u00048BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b@\u0010A\"\u001a\u0010\u0015\u001a\u0004\u0018\u00010\u0014*\u00020\u00048BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bC\u0010D\"\u001a\u0010G\u001a\u0004\u0018\u00010\u0011*\u00020\u00048BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bE\u0010F\"\u0018\u0010K\u001a\u00020H*\u00020\u00148BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bI\u0010J\"\u0018\u0010N\u001a\u00020+*\u00020\u00148BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bL\u0010M\"\u001a\u0010Q\u001a\u0004\u0018\u00010)*\u00020\u00148BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bO\u0010P\"\u001a\u0010\u001b\u001a\u0004\u0018\u00010\u001a*\u00020\u00148BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bR\u0010S¨\u0006X²\u0006\f\u0010T\u001a\u00020\u00068\nX\u008a\u0084\u0002²\u0006\u000e\u0010V\u001a\u00020U8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010W\u001a\u00020U8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Ln0/d3;", "Luz2/d;", "Lcc0/a$b;", "state", "Liz2/c;", "forceRefresh", "Lkotlin/Function1;", "", "", "onError", "P", "(Landroidx/compose/ui/Modifier;Ln0/d3;Liz2/c;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;II)V", "data", "N", "(Landroidx/compose/ui/Modifier;Lcc0/a$b;Landroidx/compose/runtime/a;II)V", "Lec0/o;", "s", "(Lec0/o;Landroidx/compose/runtime/a;I)V", "Lec0/b1$c;", "loyaltyOverview", "Ltz2/v;", "tracking", "D", "(Lec0/b1$c;Landroidx/compose/ui/Modifier;Ltz2/v;Landroidx/compose/runtime/a;II)V", "Lec0/a;", "dialog", "Lax2/c;", "onDismiss", "J", "(Lec0/a;Ltz2/v;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lt50/c1;", OTUXParamsKeys.OT_UX_CLOSE_BUTTON, "Lt50/j3;", "primaryButton", "onClick", "", "Lmc3/b;", "T", "(Lt50/c1;Lt50/j3;Lkotlin/jvm/functions/Function1;)[Lmc3/b;", "Lec0/j;", "trigger", "", "fallbackText", "Lkotlin/Function0;", "y", "(Lec0/j;Ljava/lang/String;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "tripId", "tripItemId", "Lmd0/z04;", "tripsScreen", "Lwz2/a;", "cacheStrategy", "Luz2/f;", "fetchStrategy", "Lvz2/e;", "batching", "W", "(Ljava/lang/String;Ljava/lang/String;Lmd0/z04;Lwz2/a;Luz2/f;Lvz2/e;)V", "d0", "(Lcc0/a$b;)Ljava/lang/String;", "primary", "", "e0", "(Lcc0/a$b;)Ljava/util/List;", "secondaries", "b0", "(Lcc0/a$b;)Lec0/b1$c;", "Y", "(Lcc0/a$b;)Lec0/o;", "addDescription", "Lge/d5;", "Z", "(Lec0/b1$c;)Lge/d5;", "badge", "f0", "(Lec0/b1$c;)Ljava/lang/String;", TextNodeElement.JSON_PROPERTY_TEXT, "c0", "(Lec0/b1$c;)Lec0/j;", "moreInfoTrigger", "a0", "(Lec0/b1$c;)Lec0/a;", "currentOnRefresh", "", "displayLoader", "dialogShown", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ax2.w */
/* loaded from: classes2.dex */
public final class C5697w {

    /* compiled from: TripsUIPageHeaderView.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.trips.tripsPageHeader.TripsUIPageHeaderViewKt$AddDescription$1$1$1", m123675f = "TripsUIPageHeaderView.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: ax2.w$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f30275d;

        /* renamed from: e */
        public final /* synthetic */ C20520z f30276e;

        /* renamed from: f */
        public final /* synthetic */ TripsUIAddDescription f30277f;

        /* renamed from: g */
        public final /* synthetic */ Function1<List<? extends AbstractC74249l0<?>>, Unit> f30278g;

        /* compiled from: TripsUIPageHeaderView.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: ax2.w$a$a, reason: collision with other inner class name */
        public static final class C89308a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ TripsUIAddDescription f30279d;

            /* renamed from: e */
            public final /* synthetic */ C20520z f30280e;

            /* renamed from: f */
            public final /* synthetic */ Function1<List<? extends AbstractC74249l0<?>>, Unit> f30281f;

            /* JADX WARN: Multi-variable type inference failed */
            public C89308a(TripsUIAddDescription tripsUIAddDescription, C20520z c20520z, Function1<? super List<? extends AbstractC74249l0<?>>, Unit> function1) {
                this.f30279d = tripsUIAddDescription;
                this.f30280e = c20520z;
                this.f30281f = function1;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* renamed from: h */
            public static final Unit m25964h(C20520z c20520z) {
                c20520z.m59847g();
                return Unit.f159932a;
            }

            /* renamed from: g */
            public final void m25965g(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-1540804197, i14, -1, "com.eg.shareduicomponents.trips.tripsPageHeader.AddDescription.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TripsUIPageHeaderView.kt:179)");
                }
                TripsUIEditTripFormSheet tripsUIEditTripFormSheet = this.f30279d.getAction().getTripsUIEditTripFormSheet();
                interfaceC3048a.mo12271u(-1923016810);
                boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f30280e);
                final C20520z c20520z = this.f30280e;
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: ax2.v
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C5697w.a.C89308a.m25964h(c20520z);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                C20939u.m61245E(tripsUIEditTripFormSheet, (Function0) objMo12199O, this.f30281f, interfaceC3048a, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m25965g(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(C20520z c20520z, TripsUIAddDescription tripsUIAddDescription, Function1<? super List<? extends AbstractC74249l0<?>>, Unit> function1, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f30276e = c20520z;
            this.f30277f = tripsUIAddDescription;
            this.f30278g = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f30276e, this.f30277f, this.f30278g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f30275d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f30276e.m59848h(new FullScreenDialogData(null, null, null, null, null, null, C76975c.m241306c(-1540804197, true, new C89308a(this.f30277f, this.f30276e, this.f30278g)), 0, null, 439, null));
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: TripsUIPageHeaderView.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.trips.tripsPageHeader.TripsUIPageHeaderViewKt$OneKeyCashMoreInfoDialog$1$1", m123675f = "TripsUIPageHeaderView.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: ax2.w$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f30282d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74590v f30283e;

        /* renamed from: f */
        public final /* synthetic */ TripsLoyaltyOverviewMoreInfoDialog f30284f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC74590v interfaceC74590v, TripsLoyaltyOverviewMoreInfoDialog tripsLoyaltyOverviewMoreInfoDialog, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f30283e = interfaceC74590v;
            this.f30284f = tripsLoyaltyOverviewMoreInfoDialog;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f30283e, this.f30284f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            TripsLoyaltyOverviewMoreInfoDialog.Analytics analytics;
            C23268a.m68194g();
            if (this.f30282d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC74590v interfaceC74590v = this.f30283e;
            TripsLoyaltyOverviewMoreInfoDialog tripsLoyaltyOverviewMoreInfoDialog = this.f30284f;
            C84037a.m264406c(interfaceC74590v, (tripsLoyaltyOverviewMoreInfoDialog == null || (analytics = tripsLoyaltyOverviewMoreInfoDialog.getAnalytics()) == null) ? null : analytics.getClientSideImpressionEventAnalytics(), null, 2, null);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: A */
    public static final Unit m25905A(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: B */
    public static final Unit m25906B(TripsMoreInfoTrigger tripsMoreInfoTrigger, InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        C77035t.m241632d0(clearAndSetSemantics, tripsMoreInfoTrigger.getText());
        C77035t.m241654o0(clearAndSetSemantics, C77024i.INSTANCE.m241445a());
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final Unit m25907C(TripsMoreInfoTrigger tripsMoreInfoTrigger, String str, Modifier modifier, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m25961y(tripsMoreInfoTrigger, str, modifier, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:97:? A[RETURN, SYNTHETIC] */
    /* renamed from: D */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m25908D(final ec0.TripsUIPageHeaderResponse.LoyaltyOverview r19, androidx.compose.p019ui.Modifier r20, tz2.InterfaceC74590v r21, androidx.compose.runtime.InterfaceC3048a r22, final int r23, final int r24) {
        /*
            Method dump skipped, instructions count: 540
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ax2.C5697w.m25908D(ec0.b1$c, androidx.compose.ui.Modifier, tz2.v, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: E */
    public static final boolean m25909E(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: F */
    public static final void m25910F(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: G */
    public static final Unit m25911G(InterfaceC74590v interfaceC74590v, TripsUIPageHeaderResponse.LoyaltyOverview loyaltyOverview, InterfaceC53449i1 interfaceC53449i1) {
        TripsMoreInfoTrigger.Analytics analytics;
        TripsMoreInfoTrigger tripsMoreInfoTriggerM25936c0 = m25936c0(loyaltyOverview);
        C68042r.m213549l(interfaceC74590v, (tripsMoreInfoTriggerM25936c0 == null || (analytics = tripsMoreInfoTriggerM25936c0.getAnalytics()) == null) ? null : analytics.getClientSideAnalytics());
        m25910F(interfaceC53449i1, true);
        return Unit.f159932a;
    }

    /* renamed from: H */
    public static final Unit m25912H(InterfaceC80867b interfaceC80867b, InterfaceC53449i1 interfaceC53449i1, AbstractC5677c action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (action instanceof AbstractC5677c.Dismiss) {
            m25910F(interfaceC53449i1, false);
        } else {
            if (!(action instanceof AbstractC5677c.ViewRewards)) {
                throw new NoWhenBranchMatchedException();
            }
            interfaceC80867b.navigate(C80871f.m255877h(((AbstractC5677c.ViewRewards) action).getUiLinkAction()));
            m25910F(interfaceC53449i1, false);
        }
        return Unit.f159932a;
    }

    /* renamed from: I */
    public static final Unit m25913I(TripsUIPageHeaderResponse.LoyaltyOverview loyaltyOverview, Modifier modifier, InterfaceC74590v interfaceC74590v, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m25908D(loyaltyOverview, modifier, interfaceC74590v, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: J */
    public static final void m25914J(final TripsLoyaltyOverviewMoreInfoDialog tripsLoyaltyOverviewMoreInfoDialog, final InterfaceC74590v interfaceC74590v, final Function1<? super AbstractC5677c, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(590356460);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(tripsLoyaltyOverviewMoreInfoDialog) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(interfaceC74590v) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(590356460, i15, -1, "com.eg.shareduicomponents.trips.tripsPageHeader.OneKeyCashMoreInfoDialog (TripsUIPageHeaderView.kt:238)");
            }
            interfaceC3048aMo12172C.mo12271u(341455792);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(interfaceC74590v) | interfaceC3048aMo12172C.mo12203Q(tripsLoyaltyOverviewMoreInfoDialog);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new b(interfaceC74590v, tripsLoyaltyOverviewMoreInfoDialog, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(tripsLoyaltyOverviewMoreInfoDialog, (Function2) objMo12199O, interfaceC3048aMo12172C, i15 & 14);
            interfaceC3048aMo12172C.mo12271u(341460495);
            boolean zMo12203Q2 = ((i15 & 896) == 256) | interfaceC3048aMo12172C.mo12203Q(interfaceC74590v);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function1() { // from class: ax2.u
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C5697w.m25915K(function1, interfaceC74590v, (AbstractC5677c) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            final Function1 function12 = (Function1) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            if (tripsLoyaltyOverviewMoreInfoDialog != null) {
                String primary = tripsLoyaltyOverviewMoreInfoDialog.getPrimary();
                List<String> listM72314d = tripsLoyaltyOverviewMoreInfoDialog.m72314d();
                String str = listM72314d != null ? (String) CollectionsKt.m123361v0(listM72314d) : null;
                if (str == null) {
                    str = "";
                }
                String str2 = str;
                EnumC46643c enumC46643c = EnumC46643c.f187443d;
                EGDSDialogButtonAttributes[] eGDSDialogButtonAttributesArrM25924T = m25924T(tripsLoyaltyOverviewMoreInfoDialog.getCloseButton().getTripsUIButton(), tripsLoyaltyOverviewMoreInfoDialog.getViewRewardsActivityAction().getTripsUILinkButton(), function12);
                EGDSDialogButtonAttributes[] eGDSDialogButtonAttributesArr = (EGDSDialogButtonAttributes[]) Arrays.copyOf(eGDSDialogButtonAttributesArrM25924T, eGDSDialogButtonAttributesArrM25924T.length);
                interfaceC3048aMo12172C.mo12271u(-1646886094);
                boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(function12);
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12268t || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O3 = new Function0() { // from class: ax2.e
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C5697w.m25916L(function12);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                }
                interfaceC3048aMo12172C.mo12262r();
                C18450q.m46267d(primary, str2, enumC46643c, eGDSDialogButtonAttributesArr, (Function0) objMo12199O3, interfaceC3048aMo12172C, (EGDSDialogButtonAttributes.f187439d << 9) | 384);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ax2.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C5697w.m25917M(tripsLoyaltyOverviewMoreInfoDialog, interfaceC74590v, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: K */
    public static final Unit m25915K(Function1 function1, InterfaceC74590v interfaceC74590v, AbstractC5677c action) {
        Intrinsics.checkNotNullParameter(action, "action");
        UisPrimeClientSideAnalytics analytics = action.getAnalytics();
        if (analytics != null) {
            C84037a.m264407d(interfaceC74590v, analytics, null, null, 6, null);
        }
        function1.invoke(action);
        return Unit.f159932a;
    }

    /* renamed from: L */
    public static final Unit m25916L(Function1 function1) {
        function1.invoke(new AbstractC5677c.Dismiss(null));
        return Unit.f159932a;
    }

    /* renamed from: M */
    public static final Unit m25917M(TripsLoyaltyOverviewMoreInfoDialog tripsLoyaltyOverviewMoreInfoDialog, InterfaceC74590v interfaceC74590v, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m25914J(tripsLoyaltyOverviewMoreInfoDialog, interfaceC74590v, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: N */
    public static final void m25918N(Modifier modifier, final SharedUIAndroid_TripsPageHeaderQuery.Data data, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        final Modifier modifier3;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-205338410);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
            modifier2 = modifier;
        } else if ((i14 & 6) == 0) {
            modifier2 = modifier;
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier2) ? 4 : 2) | i14;
        } else {
            modifier2 = modifier;
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(data) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier2;
        } else {
            modifier3 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-205338410, i16, -1, "com.eg.shareduicomponents.trips.tripsPageHeader.TripsUIPageHeader (TripsUIPageHeaderView.kt:126)");
            }
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7434o(C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b)), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifier3);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2044s c2044s = C2044s.f10280a;
            TripsUIPageHeaderResponse.LoyaltyOverview loyaltyOverviewM25934b0 = m25934b0(data);
            interfaceC3048aMo12172C.mo12271u(-1885657542);
            if (loyaltyOverviewM25934b0 != null) {
                m25908D(loyaltyOverviewM25934b0, null, null, interfaceC3048aMo12172C, 0, 6);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18400a1.m45685a(null, new EGDSTypographyAttributes(m25938d0(data), null, false, null, null, 0, 62, null), AbstractC52077e.f.f208203b, interfaceC3048aMo12172C, (EGDSTypographyAttributes.f58720g << 3) | (AbstractC52077e.f.f208212k << 6), 1);
            interfaceC3048aMo12172C.mo12271u(-1885648855);
            Iterator<T> it = m25940e0(data).iterator();
            while (it.hasNext()) {
                InterfaceC3048a interfaceC3048a2 = interfaceC3048aMo12172C;
                C18465v0.m46468a((String) it.next(), new AbstractC52073a.c(null, null, 0, null, 15, null), null, 0, 0, null, interfaceC3048a2, AbstractC52073a.c.f208127f << 3, 60);
                interfaceC3048aMo12172C = interfaceC3048a2;
            }
            interfaceC3048aMo12172C.mo12262r();
            TripsUIAddDescription tripsUIAddDescriptionM25929Y = m25929Y(data);
            interfaceC3048aMo12172C.mo12271u(-1885644347);
            if (tripsUIAddDescriptionM25929Y != null) {
                m25955s(tripsUIAddDescriptionM25929Y, interfaceC3048aMo12172C, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ax2.n
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C5697w.m25919O(modifier3, data, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: O */
    public static final Unit m25919O(Modifier modifier, SharedUIAndroid_TripsPageHeaderQuery.Data data, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m25918N(modifier, data, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:92:? A[RETURN, SYNTHETIC] */
    /* renamed from: P */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m25920P(androidx.compose.p019ui.Modifier r18, @org.jetbrains.annotations.NotNull final kotlin.InterfaceC53426d3<? extends uz2.AbstractC76863d<cc0.SharedUIAndroid_TripsPageHeaderQuery.Data>> r19, iz2.InterfaceC35841c r20, kotlin.jvm.functions.Function3<? super java.lang.Throwable, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r21, androidx.compose.runtime.InterfaceC3048a r22, final int r23, final int r24) {
        /*
            Method dump skipped, instructions count: 459
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ax2.C5697w.m25920P(androidx.compose.ui.Modifier, n0.d3, iz2.c, kotlin.jvm.functions.Function3, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: Q */
    public static final InterfaceC35841c m25921Q(InterfaceC53426d3<? extends InterfaceC35841c> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* renamed from: R */
    public static final Unit m25922R(InterfaceC53426d3 interfaceC53426d3, AbstractC74249l0 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        m25921Q(interfaceC53426d3).invoke();
        return Unit.f159932a;
    }

    /* renamed from: S */
    public static final Unit m25923S(Modifier modifier, InterfaceC53426d3 interfaceC53426d3, InterfaceC35841c interfaceC35841c, Function3 function3, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m25920P(modifier, interfaceC53426d3, interfaceC35841c, function3, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: T */
    public static final EGDSDialogButtonAttributes[] m25924T(final TripsUIButton tripsUIButton, TripsUILinkButton tripsUILinkButton, final Function1<? super AbstractC5677c, Unit> function1) {
        final TripsUIButton tripsUIButton2 = tripsUILinkButton.getButton().getTripsUIButton();
        final UiLinkAction uiLinkAction = tripsUILinkButton.getAction().getUiLinkAction();
        String primary = tripsUIButton2.getPrimary();
        if (primary == null) {
            primary = "";
        }
        EGDSDialogButtonAttributes eGDSDialogButtonAttributes = new EGDSDialogButtonAttributes(primary, false, new Function0() { // from class: ax2.k
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C5697w.m25925U(function1, uiLinkAction, tripsUIButton2);
            }
        }, 2, null);
        String primary2 = tripsUIButton.getPrimary();
        return new EGDSDialogButtonAttributes[]{eGDSDialogButtonAttributes, new EGDSDialogButtonAttributes(primary2 == null ? "" : primary2, false, new Function0() { // from class: ax2.l
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C5697w.m25926V(function1, tripsUIButton);
            }
        }, 2, null)};
    }

    /* renamed from: U */
    public static final Unit m25925U(Function1 function1, UiLinkAction uiLinkAction, TripsUIButton tripsUIButton) {
        TripsUIButton.ClickAnalytics clickAnalytics = tripsUIButton.getClickAnalytics();
        function1.invoke(new AbstractC5677c.ViewRewards(uiLinkAction, clickAnalytics != null ? clickAnalytics.getUisPrimeClientSideAnalytics() : null));
        return Unit.f159932a;
    }

    /* renamed from: V */
    public static final Unit m25926V(Function1 function1, TripsUIButton tripsUIButton) {
        TripsUIButton.ClickAnalytics clickAnalytics = tripsUIButton.getClickAnalytics();
        function1.invoke(new AbstractC5677c.Dismiss(clickAnalytics != null ? clickAnalytics.getUisPrimeClientSideAnalytics() : null));
        return Unit.f159932a;
    }

    /* renamed from: W */
    public static final void m25927W(String str, String str2, @NotNull z04 tripsScreen, @NotNull EnumC81214a cacheStrategy, @NotNull EnumC76865f fetchStrategy, @NotNull AbstractC78634e batching) {
        Intrinsics.checkNotNullParameter(tripsScreen, "tripsScreen");
        Intrinsics.checkNotNullParameter(cacheStrategy, "cacheStrategy");
        Intrinsics.checkNotNullParameter(fetchStrategy, "fetchStrategy");
        Intrinsics.checkNotNullParameter(batching, "batching");
        ContextInput contextInput = C66892f0.m209689n().contextInput();
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        C66892f0.m209688m(batching, false, false, 6, null).mo241L2(new SharedUIAndroid_TripsPageHeaderQuery(contextInput, companion.m146519c(str), companion.m146519c(str2), tripsScreen), cacheStrategy, fetchStrategy, true);
    }

    /* renamed from: X */
    public static /* synthetic */ void m25928X(String str, String str2, z04 z04Var, EnumC81214a enumC81214a, EnumC76865f enumC76865f, AbstractC78634e abstractC78634e, int i14, Object obj) {
        if ((i14 & 8) != 0) {
            enumC81214a = EnumC81214a.f335356f;
        }
        EnumC81214a enumC81214a2 = enumC81214a;
        if ((i14 & 16) != 0) {
            enumC76865f = EnumC76865f.f311913e;
        }
        EnumC76865f enumC76865f2 = enumC76865f;
        if ((i14 & 32) != 0) {
            abstractC78634e = AbstractC78634e.b.f322201b;
        }
        m25927W(str, str2, z04Var, enumC81214a2, enumC76865f2, abstractC78634e);
    }

    /* renamed from: Y */
    public static final TripsUIAddDescription m25929Y(SharedUIAndroid_TripsPageHeaderQuery.Data data) {
        TripsUIPageHeaderResponse.AddDescription addDescription = data.getTripsPageHeader().getTripsUIPageHeaderResponse().getAddDescription();
        if (addDescription != null) {
            return addDescription.getTripsUIAddDescription();
        }
        return null;
    }

    /* renamed from: Z */
    public static final EgdsLoyaltyBadge m25930Z(TripsUIPageHeaderResponse.LoyaltyOverview loyaltyOverview) {
        return loyaltyOverview.getTripsUILoyaltyOverview().getBadge().getEgdsLoyaltyBadge();
    }

    /* renamed from: a0 */
    public static final TripsLoyaltyOverviewMoreInfoDialog m25932a0(TripsUIPageHeaderResponse.LoyaltyOverview loyaltyOverview) {
        TripsUILoyaltyOverview.MoreInfoTrigger moreInfoTrigger = loyaltyOverview.getTripsUILoyaltyOverview().getMoreInfoTrigger();
        if (moreInfoTrigger != null) {
            return moreInfoTrigger.getTripsLoyaltyOverviewMoreInfoTrigger().getDialog().getTripsLoyaltyOverviewMoreInfoDialog();
        }
        return null;
    }

    /* renamed from: b0 */
    public static final TripsUIPageHeaderResponse.LoyaltyOverview m25934b0(SharedUIAndroid_TripsPageHeaderQuery.Data data) {
        return data.getTripsPageHeader().getTripsUIPageHeaderResponse().getLoyaltyOverview();
    }

    /* renamed from: c0 */
    public static final TripsMoreInfoTrigger m25936c0(TripsUIPageHeaderResponse.LoyaltyOverview loyaltyOverview) {
        TripsUILoyaltyOverview.MoreInfoTrigger moreInfoTrigger = loyaltyOverview.getTripsUILoyaltyOverview().getMoreInfoTrigger();
        if (moreInfoTrigger != null) {
            return moreInfoTrigger.getTripsLoyaltyOverviewMoreInfoTrigger().getTrigger().getTripsMoreInfoTrigger();
        }
        return null;
    }

    /* renamed from: d0 */
    public static final String m25938d0(SharedUIAndroid_TripsPageHeaderQuery.Data data) {
        return data.getTripsPageHeader().getTripsUIPageHeaderResponse().getHeader().getTripsUIPageHeader().getPrimary();
    }

    /* renamed from: e0 */
    public static final List<String> m25940e0(SharedUIAndroid_TripsPageHeaderQuery.Data data) {
        List<String> listM72591b = data.getTripsPageHeader().getTripsUIPageHeaderResponse().getHeader().getTripsUIPageHeader().m72591b();
        return listM72591b == null ? C41063f.m123527n() : listM72591b;
    }

    /* renamed from: f0 */
    public static final String m25942f0(TripsUIPageHeaderResponse.LoyaltyOverview loyaltyOverview) {
        return loyaltyOverview.getTripsUILoyaltyOverview().getText();
    }

    /* renamed from: s */
    public static final void m25955s(final TripsUIAddDescription tripsUIAddDescription, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-504107041);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(tripsUIAddDescription) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-504107041, i15, -1, "com.eg.shareduicomponents.trips.tripsPageHeader.AddDescription (TripsUIPageHeaderView.kt:150)");
            }
            interfaceC3048aMo12172C.mo12271u(-436670767);
            final C20520z c20520z = new C20520z();
            c20520z.m59846d(interfaceC3048aMo12172C, C20520z.f70476c);
            interfaceC3048aMo12172C.mo12262r();
            final InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U()));
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                Object c53498u = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048aMo12172C));
                interfaceC3048aMo12172C.mo12187I(c53498u);
                objMo12199O = c53498u;
            }
            final InterfaceC84103o0 coroutineScope = ((C53498u) objMo12199O).getCoroutineScope();
            interfaceC3048aMo12172C.mo12271u(-436666143);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            final InterfaceC77835d interfaceC77835d = (InterfaceC77835d) interfaceC3048aMo12172C.mo12231e(C66903q.m209713L());
            interfaceC3048aMo12172C.mo12271u(-436662286);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(interfaceC77835d);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new Function1() { // from class: ax2.r
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C5697w.m25958v(interfaceC77835d, interfaceC53449i1, (List) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            final Function1 function1 = (Function1) objMo12199O3;
            interfaceC3048aMo12172C.mo12262r();
            AbstractC72106j.c cVar = new AbstractC72106j.c(tripsUIAddDescription.getTrigger().getTripsUILinkTrigger().getText(), EnumC72105i.f289076g, false, false, 0.0f, 0, tripsUIAddDescription.getTrigger().getTripsUILinkTrigger().getAccessibility(), 60, null);
            interfaceC3048aMo12172C.mo12271u(-436643716);
            boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(interfaceC74590vM234673a) | interfaceC3048aMo12172C.mo12203Q(tripsUIAddDescription) | interfaceC3048aMo12172C.mo12203Q(coroutineScope) | interfaceC3048aMo12172C.mo12203Q(c20520z) | interfaceC3048aMo12172C.mo12268t(function1);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O4 == companion.m12453a()) {
                Object obj = new Function0() { // from class: ax2.s
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C5697w.m25959w(interfaceC74590vM234673a, tripsUIAddDescription, coroutineScope, c20520z, function1);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(obj);
                objMo12199O4 = obj;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C18409b0.m45711a(cVar, null, (Function0) objMo12199O4, false, interfaceC3048a2, AbstractC72106j.c.f289105k, 10);
            if (m25956t(interfaceC53449i1)) {
                C20482l0.m59713d(null, null, null, interfaceC3048a2, 0, 7);
                interfaceC3048a2 = interfaceC3048a2;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ax2.t
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return C5697w.m25960x(tripsUIAddDescription, i14, (InterfaceC3048a) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* renamed from: t */
    public static final boolean m25956t(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: u */
    public static final void m25957u(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: v */
    public static final Unit m25958v(InterfaceC77835d interfaceC77835d, InterfaceC53449i1 interfaceC53449i1, List signals) {
        Intrinsics.checkNotNullParameter(signals, "signals");
        Iterator it = signals.iterator();
        while (it.hasNext()) {
            AbstractC74249l0 abstractC74249l0 = (AbstractC74249l0) it.next();
            if (abstractC74249l0 instanceof C74273y) {
                m25957u(interfaceC53449i1, ((C74273y) abstractC74249l0).getPayload() instanceof InterfaceC74271w0.c);
            } else {
                interfaceC77835d.publish(abstractC74249l0);
            }
        }
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final Unit m25959w(InterfaceC74590v interfaceC74590v, TripsUIAddDescription tripsUIAddDescription, InterfaceC84103o0 interfaceC84103o0, C20520z c20520z, Function1 function1) {
        TripsUILinkTrigger.Analytics analytics = tripsUIAddDescription.getTrigger().getTripsUILinkTrigger().getAnalytics();
        C68042r.m213549l(interfaceC74590v, analytics != null ? analytics.getClientSideAnalytics() : null);
        C84086k.m264625d(interfaceC84103o0, null, null, new a(c20520z, tripsUIAddDescription, function1, null), 3, null);
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final Unit m25960x(TripsUIAddDescription tripsUIAddDescription, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m25955s(tripsUIAddDescription, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x026f  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:106:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0228  */
    /* renamed from: y */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m25961y(final ec0.TripsMoreInfoTrigger r23, final java.lang.String r24, androidx.compose.p019ui.Modifier r25, kotlin.jvm.functions.Function0<kotlin.Unit> r26, androidx.compose.runtime.InterfaceC3048a r27, final int r28, final int r29) {
        /*
            Method dump skipped, instructions count: 647
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ax2.C5697w.m25961y(ec0.j, java.lang.String, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: z */
    public static final Unit m25962z() {
        return Unit.f159932a;
    }
}
