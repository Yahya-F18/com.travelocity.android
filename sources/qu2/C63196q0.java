package qu2;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18518c;
import ge.EgdsHeading;
import io.ably.lib.transport.Defaults;
import java.util.List;
import k50.TripsUIClickstreamAnalytics;
import k50.TripsUIEGClickstreamEvent;
import kb3.EnumC39133a;
import kotlin.C20475j;
import kotlin.C20520z;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C66040k;
import kotlin.C90423g0;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.um0;
import md3.AbstractC52073a;
import md3.EnumC52075c;
import md3.EnumC52076d;
import org.jetbrains.annotations.NotNull;
import ou2.C58399d;
import ou2.C58400e;
import p307i2.C33529t;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import pn0.CancellationPolicyViewed;
import pn0.Event;
import qq1.C62931l;
import qr1.C62963h;
import r70.TripCancellationPolicySuccessResponse;
import r70.TripsUICancellationPolicyContent;
import r70.TripsUICancellationPolicyDetailsButton;
import r70.TripsUICancellationPolicyDetailsSheet;
import r70.TripsUIManageBookingButton;
import r70.TripsUIStepIndicator;
import r70.TripsUITrackRefundButton;
import re.EgdsStylizedTextFragment;
import rz2.C66903q;
import t50.TripsUIButton;
import t50.TripsUISecondaryButton;
import tz2.AbstractC74583o;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import wt2.InterfaceC80868c;
import xb3.AbstractC82436f;
import xb3.AbstractC82441k;
import xb3.EnumC82438h;
import y40.TripsVAInitAction;

/* compiled from: TripsCancellationPolicySuccessComponent.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a5\u0010\b\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0007¢\u0006\u0004\b\b\u0010\t\u001a!\u0010\n\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\n\u0010\u000b\u001a\u0019\u0010\f\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0003¢\u0006\u0004\b\f\u0010\r\u001a+\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001a-\u0010\u0014\u001a\u00020\u00062\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0007¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0019\u0010\u0018\u001a\u00020\u00062\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0007¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u001f\u0010\u001d\u001a\u00020\u00062\u000e\u0010\u001c\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\u001aH\u0007¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u0013\u0010!\u001a\u00020 *\u0004\u0018\u00010\u001f¢\u0006\u0004\b!\u0010\"¨\u0006#"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lr70/e;", "tripCancellationPolicySuccessResponse", "Lkotlin/Function1;", "Lwt2/c;", "", "navAction", "G", "(Landroidx/compose/ui/Modifier;Lr70/e;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "p", "(Lr70/e;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)V", "z", "(Lr70/e;Landroidx/compose/runtime/a;I)V", "Lr70/e$d;", "trackRefundButton", "C", "(Lr70/e$d;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lr70/z;", "tripsUIManageBookingButton", Defaults.ABLY_VERSION_PARAM, "(Lr70/z;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lr70/e$e;", "viewPolicyDetailsButton", "I", "(Lr70/e$e;Landroidx/compose/runtime/a;I)V", "", "Lr70/l$a;", "secondaryInfo", "s", "(Ljava/util/List;Landroidx/compose/runtime/a;I)V", "Lk50/g;", "Lpn0/a;", "L", "(Lk50/g;)Lpn0/a;", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: qu2.q0 */
/* loaded from: classes2.dex */
public final class C63196q0 {

    /* compiled from: TripsCancellationPolicySuccessComponent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: qu2.q0$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ TripsUICancellationPolicyContent f252038d;

        public a(TripsUICancellationPolicyContent tripsUICancellationPolicyContent) {
            this.f252038d = tripsUICancellationPolicyContent;
        }

        /* renamed from: a */
        public final void m196602a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-666975292, i14, -1, "com.eg.shareduicomponents.trips.itemdetails.cancellationpolicy.ViewCancellationPolicyDetailsButton.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TripsCancellationPolicySuccessComponent.kt:220)");
            }
            C63195q.m196556i(Modifier.INSTANCE, this.f252038d, interfaceC3048a, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m196602a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final Unit m196564A(InterfaceC74590v interfaceC74590v, TripsUIClickstreamAnalytics tripsUIClickstreamAnalytics) {
        InterfaceC74590v.a.m234668b(interfaceC74590v, m196575L(tripsUIClickstreamAnalytics.getClickstreamEvent().getTripsUIEGClickstreamEvent()), null, 2, null);
        return Unit.f159932a;
    }

    /* renamed from: B */
    public static final Unit m196565B(TripCancellationPolicySuccessResponse tripCancellationPolicySuccessResponse, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m196601z(tripCancellationPolicySuccessResponse, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final void m196566C(@NotNull final TripCancellationPolicySuccessResponse.TrackRefundButton trackRefundButton, @NotNull final Function1<? super InterfaceC80868c, Unit> navAction, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        TripsUIButton tripsUIButton;
        Intrinsics.checkNotNullParameter(trackRefundButton, "trackRefundButton");
        Intrinsics.checkNotNullParameter(navAction, "navAction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1171142188);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(trackRefundButton) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(navAction) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1171142188, i15, -1, "com.eg.shareduicomponents.trips.itemdetails.cancellationpolicy.TrackRefundButton (TripsCancellationPolicySuccessComponent.kt:131)");
            }
            int i16 = i15;
            final TripsUITrackRefundButton tripsUITrackRefundButton = trackRefundButton.getTripsUITrackRefundButton();
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            final AbstractC74583o abstractC74583o = (AbstractC74583o) interfaceC3048aMo12172C.mo12231e(C66903q.m209714M());
            interfaceC3048aMo12172C.mo12271u(1441395661);
            final C20520z c20520z = new C20520z();
            c20520z.m59846d(interfaceC3048aMo12172C, C20520z.f70476c);
            interfaceC3048aMo12172C.mo12262r();
            String primary = null;
            Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7352o(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, C18518c.f60317a.m48184J5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null), "TripsCancellationTrackRefundButton");
            TripsUITrackRefundButton.Button button = tripsUITrackRefundButton.getButton();
            if (button != null && (tripsUIButton = button.getTripsUIButton()) != null) {
                primary = tripsUIButton.getPrimary();
            }
            AbstractC82441k.Primary primary2 = new AbstractC82441k.Primary(EnumC82438h.f340253g);
            interfaceC3048aMo12172C.mo12271u(42703739);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(tripsUITrackRefundButton) | interfaceC3048aMo12172C.mo12203Q(c20520z) | interfaceC3048aMo12172C.mo12203Q(tracking) | interfaceC3048aMo12172C.mo12203Q(abstractC74583o) | ((i16 & 112) == 32);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                Object obj = new Function0() { // from class: qu2.p0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C63196q0.m196567D(tripsUITrackRefundButton, c20520z, tracking, abstractC74583o, navAction);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(obj);
                objMo12199O = obj;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            EGDSButtonKt.m45618g(primary2, (Function0) objMo12199O, modifierM15206a, null, primary, null, false, false, false, null, interfaceC3048a2, 6, 1000);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: qu2.c0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return C63196q0.m196569F(trackRefundButton, navAction, i14, (InterfaceC3048a) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* renamed from: D */
    public static final Unit m196567D(TripsUITrackRefundButton tripsUITrackRefundButton, C20520z c20520z, InterfaceC74590v interfaceC74590v, AbstractC74583o abstractC74583o, Function1 function1) {
        TripsVAInitAction tripsVAInitAction;
        TripsUITrackRefundButton.Action action = tripsUITrackRefundButton.getAction();
        if (action != null && (tripsVAInitAction = action.getTripsVAInitAction()) != null) {
            C58399d.m182673h(tripsVAInitAction, c20520z, interfaceC74590v, null, null, abstractC74583o, new Function0() { // from class: qu2.f0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C63196q0.m196568E();
                }
            }, function1, 12, null);
        }
        return Unit.f159932a;
    }

    /* renamed from: E */
    public static final Unit m196568E() {
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final Unit m196569F(TripCancellationPolicySuccessResponse.TrackRefundButton trackRefundButton, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m196566C(trackRefundButton, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: G */
    public static final void m196570G(@NotNull final Modifier modifier, final TripCancellationPolicySuccessResponse tripCancellationPolicySuccessResponse, @NotNull final Function1<? super InterfaceC80868c, Unit> navAction, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        TripCancellationPolicySuccessResponse.ManageBookingButton manageBookingButton;
        TripCancellationPolicySuccessResponse.Content content;
        TripsUICancellationPolicyContent tripsUICancellationPolicyContent;
        TripCancellationPolicySuccessResponse.Content content2;
        TripsUICancellationPolicyContent tripsUICancellationPolicyContent2;
        TripsUICancellationPolicyContent.StepIndicator stepIndicator;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(navAction, "navAction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1497213550);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(tripCancellationPolicySuccessResponse) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(navAction) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1497213550, i15, -1, "com.eg.shareduicomponents.trips.itemdetails.cancellationpolicy.TripsCancellationPolicySuccessComponent (TripsCancellationPolicySuccessComponent.kt:58)");
            }
            int i16 = i15 >> 3;
            int i17 = i16 & 14;
            m196601z(tripCancellationPolicySuccessResponse, interfaceC3048aMo12172C, i17);
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7573h(C2043r1.m7561E(modifier, null, false, 3, null), 0.0f, 1, null), "TripsCancellationPolicySuccessComponent");
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2044s c2044s = C2044s.f10280a;
            m196591p(tripCancellationPolicySuccessResponse, modifier, interfaceC3048aMo12172C, ((i15 << 3) & 112) | i17);
            TripsUIStepIndicator tripsUIStepIndicator = (tripCancellationPolicySuccessResponse == null || (content2 = tripCancellationPolicySuccessResponse.getContent()) == null || (tripsUICancellationPolicyContent2 = content2.getTripsUICancellationPolicyContent()) == null || (stepIndicator = tripsUICancellationPolicyContent2.getStepIndicator()) == null) ? null : stepIndicator.getTripsUIStepIndicator();
            interfaceC3048aMo12172C.mo12271u(522469198);
            if (tripsUIStepIndicator != null) {
                C63164a0.m196515i(tripsUIStepIndicator, interfaceC3048aMo12172C, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            List<TripsUICancellationPolicyContent.Secondary> listM198467b = (tripCancellationPolicySuccessResponse == null || (content = tripCancellationPolicySuccessResponse.getContent()) == null || (tripsUICancellationPolicyContent = content.getTripsUICancellationPolicyContent()) == null) ? null : tripsUICancellationPolicyContent.m198467b();
            interfaceC3048aMo12172C.mo12271u(522474950);
            if (listM198467b != null) {
                m196594s(listM198467b, interfaceC3048aMo12172C, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            TripCancellationPolicySuccessResponse.TrackRefundButton trackRefundButton = tripCancellationPolicySuccessResponse != null ? tripCancellationPolicySuccessResponse.getTrackRefundButton() : null;
            interfaceC3048aMo12172C.mo12271u(522479262);
            if (trackRefundButton != null) {
                m196566C(trackRefundButton, navAction, interfaceC3048aMo12172C, i16 & 112);
            }
            interfaceC3048aMo12172C.mo12262r();
            m196597v((tripCancellationPolicySuccessResponse == null || (manageBookingButton = tripCancellationPolicySuccessResponse.getManageBookingButton()) == null) ? null : manageBookingButton.getTripsUIManageBookingButton(), navAction, interfaceC3048aMo12172C, i16 & 112);
            m196572I(tripCancellationPolicySuccessResponse != null ? tripCancellationPolicySuccessResponse.getViewPolicyDetailsButton() : null, interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: qu2.b0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C63196q0.m196571H(modifier, tripCancellationPolicySuccessResponse, navAction, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: H */
    public static final Unit m196571H(Modifier modifier, TripCancellationPolicySuccessResponse tripCancellationPolicySuccessResponse, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m196570G(modifier, tripCancellationPolicySuccessResponse, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: I */
    public static final void m196572I(final TripCancellationPolicySuccessResponse.ViewPolicyDetailsButton viewPolicyDetailsButton, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        TripsUICancellationPolicyDetailsButton tripsUICancellationPolicyDetailsButton;
        TripsUICancellationPolicyDetailsButton tripsUICancellationPolicyDetailsButton2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1038643244);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(viewPolicyDetailsButton) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1038643244, i15, -1, "com.eg.shareduicomponents.trips.itemdetails.cancellationpolicy.ViewCancellationPolicyDetailsButton (TripsCancellationPolicySuccessComponent.kt:195)");
            }
            interfaceC3048aMo12172C.mo12271u(1697800210);
            final C20475j c20475j = new C20475j();
            c20475j.m59707d(interfaceC3048aMo12172C, C20475j.f70343e);
            interfaceC3048aMo12172C.mo12262r();
            final TripsUICancellationPolicyDetailsButton.Action action = (viewPolicyDetailsButton == null || (tripsUICancellationPolicyDetailsButton2 = viewPolicyDetailsButton.getTripsUICancellationPolicyDetailsButton()) == null) ? null : tripsUICancellationPolicyDetailsButton2.getAction();
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            TripsUICancellationPolicyDetailsButton.Button button = (viewPolicyDetailsButton == null || (tripsUICancellationPolicyDetailsButton = viewPolicyDetailsButton.getTripsUICancellationPolicyDetailsButton()) == null) ? null : tripsUICancellationPolicyDetailsButton.getButton();
            if (button != null) {
                TripsUIButton.Icon icon = button.getTripsUIButton().getIcon();
                Icon icon2 = icon != null ? icon.getIcon() : null;
                String id4 = icon2 != null ? icon2.getId() : null;
                interfaceC3048aMo12172C.mo12271u(1697811033);
                Integer numM195972m = id4 == null ? null : C62963h.m195972m(id4, "icon__", interfaceC3048aMo12172C, 48, 0);
                interfaceC3048aMo12172C.mo12262r();
                AbstractC82436f trailing = numM195972m != null ? new AbstractC82436f.Trailing(numM195972m.intValue(), icon2.getDescription()) : AbstractC82436f.d.f340245d;
                Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7352o(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, C18518c.f60317a.m48240Q5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null), "TripsCancellationPolicyViewPolicyDetailButton");
                String primary = button.getTripsUIButton().getPrimary();
                AbstractC82441k.Tertiary tertiary = new AbstractC82441k.Tertiary(EnumC82438h.f340253g, null, 2, null);
                interfaceC3048aMo12172C.mo12271u(-2017639737);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(action) | interfaceC3048aMo12172C.mo12203Q(tracking) | interfaceC3048aMo12172C.mo12203Q(c20475j);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: qu2.j0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C63196q0.m196573J(action, tracking, c20475j);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                EGDSButtonKt.m45618g(tertiary, (Function0) objMo12199O, modifierM15206a, trailing, primary, null, false, false, false, null, interfaceC3048aMo12172C, 6, 992);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: qu2.k0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C63196q0.m196574K(viewPolicyDetailsButton, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: J */
    public static final Unit m196573J(TripsUICancellationPolicyDetailsButton.Action action, InterfaceC74590v interfaceC74590v, C20475j c20475j) {
        TripsUICancellationPolicyDetailsSheet tripsUICancellationPolicyDetailsSheet;
        TripsUICancellationPolicyDetailsSheet.Content content;
        TripsUICancellationPolicyContent tripsUICancellationPolicyContent;
        if (action != null && (tripsUICancellationPolicyDetailsSheet = action.getTripsUICancellationPolicyDetailsSheet()) != null && (content = tripsUICancellationPolicyDetailsSheet.getContent()) != null && (tripsUICancellationPolicyContent = content.getTripsUICancellationPolicyContent()) != null) {
            C63169d.m196524b(action.getTripsUICancellationPolicyDetailsSheet(), interfaceC74590v, c20475j, C76975c.m241306c(-666975292, true, new a(tripsUICancellationPolicyContent)));
        }
        return Unit.f159932a;
    }

    /* renamed from: K */
    public static final Unit m196574K(TripCancellationPolicySuccessResponse.ViewPolicyDetailsButton viewPolicyDetailsButton, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m196572I(viewPolicyDetailsButton, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: L */
    public static final CancellationPolicyViewed m196575L(TripsUIEGClickstreamEvent tripsUIEGClickstreamEvent) {
        String eventType = tripsUIEGClickstreamEvent != null ? tripsUIEGClickstreamEvent.getEventType() : null;
        String str = eventType == null ? "" : eventType;
        String eventName = tripsUIEGClickstreamEvent != null ? tripsUIEGClickstreamEvent.getEventName() : null;
        String str2 = eventName == null ? "" : eventName;
        String eventVersion = tripsUIEGClickstreamEvent != null ? tripsUIEGClickstreamEvent.getEventVersion() : null;
        String str3 = eventVersion == null ? "" : eventVersion;
        String eventCategory = tripsUIEGClickstreamEvent != null ? tripsUIEGClickstreamEvent.getEventCategory() : null;
        String str4 = eventCategory == null ? "" : eventCategory;
        String actionLocation = tripsUIEGClickstreamEvent != null ? tripsUIEGClickstreamEvent.getActionLocation() : null;
        return new CancellationPolicyViewed(new Event(str, str4, str2, str3, actionLocation == null ? "" : actionLocation, null, null, null, 224, null));
    }

    /* renamed from: p */
    public static final void m196591p(final TripCancellationPolicySuccessResponse tripCancellationPolicySuccessResponse, final Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        TripCancellationPolicySuccessResponse.Content content;
        TripsUICancellationPolicyContent tripsUICancellationPolicyContent;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-335269771);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(tripCancellationPolicySuccessResponse) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-335269771, i15, -1, "com.eg.shareduicomponents.trips.itemdetails.cancellationpolicy.CancellationPolicyHeading (TripsCancellationPolicySuccessComponent.kt:94)");
            }
            final String primary = (tripCancellationPolicySuccessResponse == null || (content = tripCancellationPolicySuccessResponse.getContent()) == null || (tripsUICancellationPolicyContent = content.getTripsUICancellationPolicyContent()) == null) ? null : tripsUICancellationPolicyContent.getPrimary();
            if (primary != null) {
                EgdsHeading egdsHeading = new EgdsHeading(primary, um0.f202304k);
                EnumC39133a enumC39133a = EnumC39133a.f151749g;
                interfaceC3048aMo12172C.mo12271u(533604654);
                boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(primary);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: qu2.d0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C63196q0.m196592q(primary, (InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                C62931l.m195906b(C3519q2.m15206a(C77028m.m241498f(modifier, false, (Function1) objMo12199O, 1, null), "TripsCancellationPolicyHeading"), egdsHeading, enumC39133a, null, 0, interfaceC3048aMo12172C, 384, 24);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: qu2.e0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C63196q0.m196593r(tripCancellationPolicySuccessResponse, modifier, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: q */
    public static final Unit m196592q(String str, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, C66040k.f265250a.m207186a(str, str));
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final Unit m196593r(TripCancellationPolicySuccessResponse tripCancellationPolicySuccessResponse, Modifier modifier, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m196591p(tripCancellationPolicySuccessResponse, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final void m196594s(@NotNull final List<TripsUICancellationPolicyContent.Secondary> secondaryInfo, InterfaceC3048a interfaceC3048a, final int i14) {
        EgdsStylizedTextFragment egdsStylizedTextFragment;
        Intrinsics.checkNotNullParameter(secondaryInfo, "secondaryInfo");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-842479187);
        int i15 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(secondaryInfo) ? 4 : 2) | i14 : i14;
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-842479187, i15, -1, "com.eg.shareduicomponents.trips.itemdetails.cancellationpolicy.CancellationPolicySecondaryComponent (TripsCancellationPolicySuccessComponent.kt:236)");
            }
            for (final TripsUICancellationPolicyContent.Secondary secondary : secondaryInfo) {
                final String text = (secondary == null || (egdsStylizedTextFragment = secondary.getEgdsStylizedTextFragment()) == null) ? null : egdsStylizedTextFragment.getText();
                interfaceC3048aMo12172C.mo12271u(1415735730);
                if (text != null) {
                    AbstractC52073a.d dVar = new AbstractC52073a.d(EnumC52076d.f208148e, EnumC52075c.f208143n, 0, null, 12, null);
                    int iM99605c = C33529t.INSTANCE.m99605c();
                    Modifier.Companion companion = Modifier.INSTANCE;
                    interfaceC3048aMo12172C.mo12271u(-300833056);
                    boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(secondary) | interfaceC3048aMo12172C.mo12268t(text);
                    Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                    if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = new Function1() { // from class: qu2.h0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return C63196q0.m196595t(secondary, text, (InterfaceC77038w) obj);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    C18465v0.m46468a(text, dVar, C3519q2.m15206a(C1998d1.m7352o(C77028m.m241498f(companion, false, (Function1) objMo12199O, 1, null), 0.0f, C18518c.f60317a.m48264T5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null), "TripsCancellationPolicyDescription"), iM99605c, 0, null, interfaceC3048aMo12172C, (AbstractC52073a.d.f208128f << 3) | 3072, 48);
                }
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: qu2.i0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C63196q0.m196596u(secondaryInfo, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: t */
    public static final Unit m196595t(TripsUICancellationPolicyContent.Secondary secondary, String str, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, C66040k.f265250a.m207186a(secondary.getEgdsStylizedTextFragment().getAccessibility(), str));
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final Unit m196596u(List list, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m196594s(list, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final void m196597v(final TripsUIManageBookingButton tripsUIManageBookingButton, @NotNull final Function1<? super InterfaceC80868c, Unit> navAction, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        TripsUIButton tripsUIButton;
        Intrinsics.checkNotNullParameter(navAction, "navAction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(628646836);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(tripsUIManageBookingButton) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(navAction) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(628646836, i15, -1, "com.eg.shareduicomponents.trips.itemdetails.cancellationpolicy.ManageBookingButton (TripsCancellationPolicySuccessComponent.kt:162)");
            }
            if (tripsUIManageBookingButton == null) {
                interfaceC3048a2 = interfaceC3048aMo12172C;
            } else {
                final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
                final AbstractC74583o abstractC74583o = (AbstractC74583o) interfaceC3048aMo12172C.mo12231e(C66903q.m209714M());
                interfaceC3048aMo12172C.mo12271u(-671442626);
                int i16 = i15;
                final C20520z c20520z = new C20520z();
                c20520z.m59846d(interfaceC3048aMo12172C, C20520z.f70476c);
                interfaceC3048aMo12172C.mo12262r();
                String primary = null;
                Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7352o(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, C18518c.f60317a.m48240Q5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null), "TripsCancellationPolicyManageBookingButton");
                TripsUISecondaryButton tripsUISecondaryButton = tripsUIManageBookingButton.getButton().getTripsUISecondaryButton();
                if (tripsUISecondaryButton != null && (tripsUIButton = tripsUISecondaryButton.getTripsUIButton()) != null) {
                    primary = tripsUIButton.getPrimary();
                }
                AbstractC82441k.Secondary secondary = new AbstractC82441k.Secondary(EnumC82438h.f340253g);
                interfaceC3048aMo12172C.mo12271u(-409095318);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(tripsUIManageBookingButton) | interfaceC3048aMo12172C.mo12203Q(c20520z) | interfaceC3048aMo12172C.mo12203Q(tracking) | interfaceC3048aMo12172C.mo12203Q(abstractC74583o) | ((i16 & 112) == 32);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    Object obj = new Function0() { // from class: qu2.l0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C63196q0.m196598w(tripsUIManageBookingButton, c20520z, tracking, abstractC74583o, navAction);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(obj);
                    objMo12199O = obj;
                }
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048a2 = interfaceC3048aMo12172C;
                EGDSButtonKt.m45618g(secondary, (Function0) objMo12199O, modifierM15206a, null, primary, null, false, false, false, null, interfaceC3048a2, 6, 1000);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: qu2.m0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return C63196q0.m196600y(tripsUIManageBookingButton, navAction, i14, (InterfaceC3048a) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* renamed from: w */
    public static final Unit m196598w(TripsUIManageBookingButton tripsUIManageBookingButton, C20520z c20520z, InterfaceC74590v interfaceC74590v, AbstractC74583o abstractC74583o, Function1 function1) {
        InterfaceC74590v interfaceC74590v2;
        Function1 function12;
        TripsVAInitAction tripsVAInitAction = tripsUIManageBookingButton.getAction().getTripsVAInitAction();
        if (tripsVAInitAction != null) {
            interfaceC74590v2 = interfaceC74590v;
            function12 = function1;
            C58399d.m182673h(tripsVAInitAction, c20520z, interfaceC74590v2, null, null, abstractC74583o, new Function0() { // from class: qu2.g0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C63196q0.m196599x();
                }
            }, function12, 12, null);
        } else {
            interfaceC74590v2 = interfaceC74590v;
            function12 = function1;
        }
        C58400e.m182679a(tripsUIManageBookingButton.getAction().getUiLinkAction(), interfaceC74590v2, function12);
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final Unit m196599x() {
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final Unit m196600y(TripsUIManageBookingButton tripsUIManageBookingButton, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m196597v(tripsUIManageBookingButton, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final void m196601z(final TripCancellationPolicySuccessResponse tripCancellationPolicySuccessResponse, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        TripCancellationPolicySuccessResponse.ImpressionAnalytics impressionAnalytics;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1607814126);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(tripCancellationPolicySuccessResponse) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1607814126, i15, -1, "com.eg.shareduicomponents.trips.itemdetails.cancellationpolicy.Track (TripsCancellationPolicySuccessComponent.kt:116)");
            }
            final TripsUIClickstreamAnalytics tripsUIClickstreamAnalytics = (tripCancellationPolicySuccessResponse == null || (impressionAnalytics = tripCancellationPolicySuccessResponse.getImpressionAnalytics()) == null) ? null : impressionAnalytics.getTripsUIClickstreamAnalytics();
            if (tripsUIClickstreamAnalytics != null) {
                final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
                interfaceC3048aMo12172C.mo12271u(-2018528267);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(tracking) | interfaceC3048aMo12172C.mo12268t(tripsUIClickstreamAnalytics);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: qu2.n0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C63196q0.m196564A(tracking, tripsUIClickstreamAnalytics);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                C90423g0.m167429i((Function0) objMo12199O, interfaceC3048aMo12172C, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: qu2.o0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C63196q0.m196565B(tripCancellationPolicySuccessResponse, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
