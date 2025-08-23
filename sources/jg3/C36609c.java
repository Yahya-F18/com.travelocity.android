package jg3;

import ah1.C0878u;
import ah1.ChoreographyConfig;
import android.content.Context;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.androidcommon.utils.DeviceUtils;
import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.tokens.C18518c;
import du3.C23268a;
import gg3.EnumC29958c;
import gg3.InterfaceC29957b;
import jg3.C36609c;
import kg3.C40467a;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ly1.EnumC45615c;
import ly1.InterfaceC45644m0;
import me.DealsEntryPointQuery;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p474oe.DealsMessagingActionCard;
import p658v0.C76975c;
import p662v4.C77246a;
import pq1.C60875j;
import uz2.AbstractC76863d;
import vw1.C78476g;
import vw1.C78477h;
import vw1.DealsEntryCardData;
import xv3.InterfaceC84103o0;

/* compiled from: DealsEntryCardItem.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0017¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0019\u001a\u00020\u00148\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R'\u0010!\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u001b0\u001a8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 ¨\u0006\""}, m122960d2 = {"Ljg3/c;", "Lgg3/b;", "Lkg3/a;", "destinationDealsHandler", "Ljg3/a;", "dealsDataProvider", "<init>", "(Lkg3/a;Ljg3/a;)V", "Landroidx/compose/ui/Modifier;", "modifier", "Landroidx/compose/foundation/layout/f1;", "paddingValues", "", "enableChoreography", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/layout/f1;ZLandroidx/compose/runtime/a;I)V", "Lkg3/a;", "b", "Ljg3/a;", "Lgg3/c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lgg3/c;", "getId", "()Lgg3/c;", "id", "Law3/s0;", "Luz2/d;", "Lme/a$b;", "d", "Lkotlin/Lazy;", "e", "()Law3/s0;", CancelUrlParams.flow, "discover_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: jg3.c */
/* loaded from: classes6.dex */
public final class C36609c implements InterfaceC29957b {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C40467a destinationDealsHandler;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C36607a dealsDataProvider;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final EnumC29958c id;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Lazy flow;

    /* compiled from: DealsEntryCardItem.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.experiences.discover.item.deals.DealsEntryCardItem$Composable$1$1", m123675f = "DealsEntryCardItem.kt", m123676l = {48}, m123677m = "invokeSuspend")
    /* renamed from: jg3.c$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f140537d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC5597e0<AbstractC76863d<DealsEntryPointQuery.Data>> f140538e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53426d3<AbstractC76863d<DealsEntryPointQuery.Data>> f140539f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC5597e0<AbstractC76863d<DealsEntryPointQuery.Data>> interfaceC5597e0, InterfaceC53426d3<? extends AbstractC76863d<DealsEntryPointQuery.Data>> interfaceC53426d3, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f140538e = interfaceC5597e0;
            this.f140539f = interfaceC53426d3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f140538e, this.f140539f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f140537d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5597e0<AbstractC76863d<DealsEntryPointQuery.Data>> interfaceC5597e0 = this.f140538e;
                AbstractC76863d<DealsEntryPointQuery.Data> value = this.f140539f.getValue();
                this.f140537d = 1;
                if (interfaceC5597e0.emit(value, this) == objM68194g) {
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

    /* compiled from: DealsEntryCardItem.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jg3.c$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, InterfaceC5625s0<? extends AbstractC76863d<? extends DealsEntryPointQuery.Data>>> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC5597e0<AbstractC76863d<DealsEntryPointQuery.Data>> f140540d;

        public b(InterfaceC5597e0<AbstractC76863d<DealsEntryPointQuery.Data>> interfaceC5597e0) {
            this.f140540d = interfaceC5597e0;
        }

        /* renamed from: a */
        public final InterfaceC5625s0<AbstractC76863d<DealsEntryPointQuery.Data>> m109408a(InterfaceC3048a interfaceC3048a, int i14) {
            interfaceC3048a.mo12271u(-1450923860);
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1450923860, i14, -1, "com.experiences.discover.item.deals.DealsEntryCardItem.Composable.<anonymous> (DealsEntryCardItem.kt:51)");
            }
            InterfaceC5597e0<AbstractC76863d<DealsEntryPointQuery.Data>> interfaceC5597e0 = this.f140540d;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return interfaceC5597e0;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ InterfaceC5625s0<? extends AbstractC76863d<? extends DealsEntryPointQuery.Data>> invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            return m109408a(interfaceC3048a, num.intValue());
        }
    }

    /* compiled from: DealsEntryCardItem.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: jg3.c$c */
    public static final class c implements Function3<AbstractC76863d<? extends DealsEntryPointQuery.Data>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: e */
        public final /* synthetic */ boolean f140542e;

        public c(boolean z14) {
            this.f140542e = z14;
        }

        /* renamed from: h */
        public static final Unit m109410h(InterfaceC45644m0 interfaceC45644m0, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            interfaceC45644m0.onLinkClicked(EnumC45615c.f183200e, it);
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m109411g(AbstractC76863d<DealsEntryPointQuery.Data> state, InterfaceC3048a interfaceC3048a, int i14) {
            int i15;
            DealsMessagingActionCard dealsMessagingActionCard;
            float fM48135D4;
            Intrinsics.checkNotNullParameter(state, "state");
            if ((i14 & 6) == 0) {
                i15 = ((i14 & 8) == 0 ? interfaceC3048a.mo12268t(state) : interfaceC3048a.mo12203Q(state) ? 4 : 2) | i14;
            } else {
                i15 = i14;
            }
            if ((i15 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(455860776, i15, -1, "com.experiences.discover.item.deals.DealsEntryCardItem.Composable.<anonymous> (DealsEntryCardItem.kt:54)");
            }
            final InterfaceC45644m0 interfaceC45644m0M121497b = C36609c.this.destinationDealsHandler.m121497b((Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g()));
            if (state instanceof AbstractC76863d.Loading) {
                interfaceC3048a.mo12271u(1576811984);
                if (this.f140542e) {
                    if (DeviceUtils.isTablet((Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g()))) {
                        interfaceC3048a.mo12271u(1576904395);
                        C18518c c18518c = C18518c.f60317a;
                        int i16 = C18518c.f60318b;
                        fM48135D4 = C42759h.m134762p(c18518c.m48508y4(interfaceC3048a, i16) + c18518c.m48143E4(interfaceC3048a, i16));
                        interfaceC3048a.mo12262r();
                    } else {
                        interfaceC3048a.mo12271u(-641865434);
                        fM48135D4 = C18518c.f60317a.m48135D4(interfaceC3048a, C18518c.f60318b);
                        interfaceC3048a.mo12262r();
                    }
                    Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "Skeleton Loading");
                    C18518c c18518c2 = C18518c.f60317a;
                    int i17 = C18518c.f60318b;
                    C60875j.m190233i(C2043r1.m7574i(C1998d1.m7352o(modifierM15206a, c18518c2.m48128C5(interfaceC3048a, i17), 0.0f, c18518c2.m48128C5(interfaceC3048a, i17), C42759h.m134762p(c18518c2.m48152F5(interfaceC3048a, i17) + c18518c2.m48517z5(interfaceC3048a, i17)), 2, null), fM48135D4), null, 0.0f, 0.0f, 0.0f, null, true, null, interfaceC3048a, 1572864, 190);
                }
                interfaceC3048a.mo12262r();
            } else if (state instanceof AbstractC76863d.Error) {
                interfaceC3048a.mo12271u(-641846079);
                interfaceC3048a.mo12262r();
            } else {
                if (!(state instanceof AbstractC76863d.Success)) {
                    interfaceC3048a.mo12271u(-641872659);
                    interfaceC3048a.mo12262r();
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC3048a.mo12271u(1577810928);
                DealsEntryPointQuery.DealsMessagingCard dealsMessagingCard = ((DealsEntryPointQuery.Data) ((AbstractC76863d.Success) state).mo240752a()).getDealsMessagingCard();
                DealsEntryCardData dealsEntryCardDataM246370b = (dealsMessagingCard == null || (dealsMessagingActionCard = dealsMessagingCard.getDealsMessagingActionCard()) == null) ? null : C78477h.m246370b(dealsMessagingActionCard);
                if (dealsEntryCardDataM246370b != null) {
                    Modifier.Companion companion = Modifier.INSTANCE;
                    C18518c c18518c3 = C18518c.f60317a;
                    int i18 = C18518c.f60318b;
                    Modifier modifierM7352o = C1998d1.m7352o(companion, c18518c3.m48128C5(interfaceC3048a, i18), 0.0f, c18518c3.m48128C5(interfaceC3048a, i18), c18518c3.m48144E5(interfaceC3048a, i18), 2, null);
                    interfaceC3048a.mo12271u(124750930);
                    boolean zMo12203Q = interfaceC3048a.mo12203Q(interfaceC45644m0M121497b);
                    Object objMo12199O = interfaceC3048a.mo12199O();
                    if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = new Function1() { // from class: jg3.d
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return C36609c.c.m109410h(interfaceC45644m0M121497b, (String) obj);
                            }
                        };
                        interfaceC3048a.mo12187I(objMo12199O);
                    }
                    interfaceC3048a.mo12262r();
                    C78476g.m246366l(dealsEntryCardDataM246370b, modifierM7352o, (Function1) objMo12199O, interfaceC3048a, 0, 0);
                    Unit unit = Unit.f159932a;
                }
                interfaceC3048a.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(AbstractC76863d<? extends DealsEntryPointQuery.Data> abstractC76863d, InterfaceC3048a interfaceC3048a, Integer num) {
            m109411g(abstractC76863d, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    public C36609c(@NotNull C40467a destinationDealsHandler, @NotNull C36607a dealsDataProvider) {
        Intrinsics.checkNotNullParameter(destinationDealsHandler, "destinationDealsHandler");
        Intrinsics.checkNotNullParameter(dealsDataProvider, "dealsDataProvider");
        this.destinationDealsHandler = destinationDealsHandler;
        this.dealsDataProvider = dealsDataProvider;
        this.id = EnumC29958c.f111777j;
        this.flow = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: jg3.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C36609c.m109406d(this.f140532d);
            }
        });
    }

    /* renamed from: d */
    public static final InterfaceC5625s0 m109406d(C36609c c36609c) {
        return c36609c.dealsDataProvider.m109403o3();
    }

    @Override // gg3.InterfaceC29957b
    /* renamed from: a */
    public void mo89374a(@NotNull Modifier modifier, @NotNull InterfaceC2006f1 paddingValues, boolean z14, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(paddingValues, "paddingValues");
        interfaceC3048a.mo12271u(-1764329748);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1764329748, i14, -1, "com.experiences.discover.item.deals.DealsEntryCardItem.Composable (DealsEntryCardItem.kt:42)");
        }
        InterfaceC53426d3 interfaceC53426d3M242495c = C77246a.m242495c(getFlow(), null, null, null, interfaceC3048a, 0, 7);
        interfaceC3048a.mo12271u(2010246872);
        Object objMo12199O = interfaceC3048a.mo12199O();
        InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
        if (objMo12199O == companion.m12453a()) {
            objMo12199O = C5629u0.m25784a(new AbstractC76863d.Loading(null, null, 2, null));
            interfaceC3048a.mo12187I(objMo12199O);
        }
        InterfaceC5597e0 interfaceC5597e0 = (InterfaceC5597e0) objMo12199O;
        interfaceC3048a.mo12262r();
        Object value = interfaceC53426d3M242495c.getValue();
        interfaceC3048a.mo12271u(2010251165);
        boolean zMo12203Q = interfaceC3048a.mo12203Q(interfaceC5597e0) | interfaceC3048a.mo12268t(interfaceC53426d3M242495c);
        Object objMo12199O2 = interfaceC3048a.mo12199O();
        if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
            objMo12199O2 = new a(interfaceC5597e0, interfaceC53426d3M242495c, null);
            interfaceC3048a.mo12187I(objMo12199O2);
        }
        interfaceC3048a.mo12262r();
        C90423g0.m167427g(value, (Function2) objMo12199O2, interfaceC3048a, AbstractC76863d.f311893d);
        C0878u.m2776b(new ChoreographyConfig(z14, false, null, null, 14, null), new b(interfaceC5597e0), "DealsEntryCard", C76975c.m241308e(455860776, true, new c(z14), interfaceC3048a, 54), interfaceC3048a, ChoreographyConfig.f4220e | 3456, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }

    @Override // gg3.InterfaceC29957b
    @NotNull
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public InterfaceC5625s0<AbstractC76863d<DealsEntryPointQuery.Data>> getFlow() {
        return (InterfaceC5625s0) this.flow.getValue();
    }
}
