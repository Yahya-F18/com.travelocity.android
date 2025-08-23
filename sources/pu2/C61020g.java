package pu2;

import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import java.util.List;
import k50.TripsUIClickstreamAnalytics;
import ke.ClientSideAnalytics;
import ke.UiLinkAction;
import kotlin.C20475j;
import kotlin.C20520z;
import kotlin.C53512x1;
import kotlin.C66045p;
import kotlin.C90423g0;
import kotlin.C90439w;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.C41405k;
import m70.TripsUIBookingSummaryActionCardFragment;
import m70.TripsUIBookingSummaryCTAFragment;
import m70.TripsUICopyTextButtonFragment;
import m70.TripsUIOpenSheetActionFragment;
import md0.vr0;
import org.jetbrains.annotations.NotNull;
import ou2.C58396a;
import ou2.C58399d;
import ou2.C58400e;
import ou2.C58402g;
import p658v0.C76975c;
import pu2.C61020g;
import rz2.C66903q;
import s72.C68042r;
import t50.TripsUIOpenMenuItemFragment;
import t50.TripsUIToast;
import tz2.AbstractC74583o;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import wt2.InterfaceC80868c;
import y40.TripsUICopyActionFragment;
import y40.TripsUIMapDirectionsActionFragment;
import y40.TripsVAInitAction;

/* compiled from: BookingSummaryActionManager.kt */
@Metadata(m122959d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aE\u0010\f\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\r\u001aM\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000e2\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013\u001a3\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0002¢\u0006\u0004\b\u0016\u0010\u0017\u001aM\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u00182\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0019\u0010\u001a\u001aQ\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u001b2\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 \u001a3\u0010\"\u001a\u00020\u00042\b\u0010!\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0004\b\"\u0010\u0017\u001a3\u0010)\u001a\u00020\u00042\b\u0010$\u001a\u0004\u0018\u00010#2\b\u0010%\u001a\u0004\u0018\u00010#2\u0006\u0010'\u001a\u00020&2\u0006\u0010\u000f\u001a\u00020(H\u0007¢\u0006\u0004\b)\u0010*\u001a5\u0010-\u001a\u00020\u00042\b\u0010,\u001a\u0004\u0018\u00010+2\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0002¢\u0006\u0004\b-\u0010.¨\u0006/"}, m122960d2 = {"Lt50/s3$a;", "menuAction", "Lkotlin/Function1;", "Lwt2/c;", "", "navAction", "Ltz2/v;", "tracking", "Ltz2/o;", "localExperimentProvider", "Lcq1/z;", "dialogHelper", "q", "(Lt50/s3$a;Lkotlin/jvm/functions/Function1;Ltz2/v;Ltz2/o;Lcq1/z;)V", "Lm70/j$a;", "action", "Lcq1/j;", "bottomSheetDialogHelper", "p", "(Lm70/j$a;Lkotlin/jvm/functions/Function1;Ltz2/v;Ltz2/o;Lcq1/z;Lcq1/j;)V", "Ly40/z;", "tripsUIMapDirectionsActionFragment", "h", "(Ly40/z;Ltz2/v;Lkotlin/jvm/functions/Function1;)V", "Lm70/n$a;", "n", "(Lm70/n$a;Lkotlin/jvm/functions/Function1;Ltz2/v;Lcq1/j;Ltz2/o;Lcq1/z;)V", "Ly40/k0;", "tripsVAInitAction", "", "useClickstreamAnalytics", "i", "(Ly40/k0;Lkotlin/jvm/functions/Function1;Ltz2/v;Ltz2/o;Lcq1/z;Z)V", "tripsUImapFragment", "s", "", "copyTextButtonText", "textLabel", "Lt50/r4;", "tripsUIToast", "Lm70/m0$a;", PhoneLaunchActivity.TAG, "(Ljava/lang/String;Ljava/lang/String;Lt50/r4;Lm70/m0$a;Landroidx/compose/runtime/a;I)V", "Lke/s3;", "uiLinkAction", "m", "(Lke/s3;Ltz2/v;Lkotlin/jvm/functions/Function1;)V", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: pu2.g */
/* loaded from: classes2.dex */
public final class C61020g {

    /* compiled from: BookingSummaryActionManager.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: pu2.g$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ TripsUIBookingSummaryCTAFragment.Action f242793d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74590v f242794e;

        public a(TripsUIBookingSummaryCTAFragment.Action action, InterfaceC74590v interfaceC74590v) {
            this.f242793d = action;
            this.f242794e = interfaceC74590v;
        }

        /* renamed from: h */
        public static final Unit m190672h(InterfaceC74590v interfaceC74590v, ClientSideAnalytics clientSideAnalytics) {
            C68042r.m213549l(interfaceC74590v, clientSideAnalytics);
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m190673g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(2006053593, i14, -1, "com.eg.shareduicomponents.trips.itemdetails.bookingsummary.manageBookingSummaryCTActions.<anonymous>.<anonymous> (BookingSummaryActionManager.kt:173)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            String primary = this.f242793d.getTripsUIOpenSheetActionFragment().getPrimary();
            List<String> listM146119e = this.f242793d.getTripsUIOpenSheetActionFragment().m146119e();
            String accessibility = this.f242793d.getTripsUIOpenSheetActionFragment().getAccessibility();
            TripsUIOpenSheetActionFragment.ImpressionAnalytics impressionAnalytics = this.f242793d.getTripsUIOpenSheetActionFragment().getImpressionAnalytics();
            C61030l.m190678e(companion, primary, listM146119e, accessibility, impressionAnalytics != null ? impressionAnalytics.getClientSideImpressionEventAnalytics() : null, interfaceC3048a, 6);
            TripsUIOpenSheetActionFragment.OpenSheetAnalytics openSheetAnalytics = this.f242793d.getTripsUIOpenSheetActionFragment().getOpenSheetAnalytics();
            final ClientSideAnalytics clientSideAnalytics = openSheetAnalytics != null ? openSheetAnalytics.getClientSideAnalytics() : null;
            final InterfaceC74590v interfaceC74590v = this.f242794e;
            interfaceC3048a.mo12271u(587105511);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(interfaceC74590v) | interfaceC3048a.mo12203Q(clientSideAnalytics);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: pu2.f
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C61020g.a.m190672h(interfaceC74590v, clientSideAnalytics);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C90423g0.m167429i((Function0) objMo12199O, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m190673g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: f */
    public static final void m190657f(final String str, String str2, @NotNull TripsUIToast tripsUIToast, @NotNull final TripsUICopyTextButtonFragment.Action action, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        TripsUIToast tripsUIToast2;
        final String str3;
        String linkName;
        Intrinsics.checkNotNullParameter(tripsUIToast, "tripsUIToast");
        Intrinsics.checkNotNullParameter(action, "action");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1349279980);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str2) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(tripsUIToast) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(action) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            tripsUIToast2 = tripsUIToast;
            str3 = str2;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1349279980, i15, -1, "com.eg.shareduicomponents.trips.itemdetails.bookingsummary.ManageCopyToClipBoarAndToast (BookingSummaryActionManager.kt:276)");
            }
            tripsUIToast2 = tripsUIToast;
            C58402g.m182684b(str == null ? "" : str, str2, tripsUIToast2, interfaceC3048aMo12172C, i15 & 1008, 0);
            str3 = str2;
            TripsUICopyActionFragment.Analytics analytics = action.getTripsUICopyActionFragment().getAnalytics();
            ClientSideAnalytics clientSideAnalytics = null;
            ClientSideAnalytics clientSideAnalytics2 = analytics != null ? analytics.getClientSideAnalytics() : null;
            InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            if (clientSideAnalytics2 != null && (linkName = clientSideAnalytics2.getLinkName()) != null) {
                clientSideAnalytics = new ClientSideAnalytics(linkName, clientSideAnalytics2.getReferrerId(), vr0.f205001h);
            }
            C68042r.m213549l(tracking, clientSideAnalytics);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            final TripsUIToast tripsUIToast3 = tripsUIToast2;
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: pu2.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C61020g.m190658g(str, str3, tripsUIToast3, action, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: g */
    public static final Unit m190658g(String str, String str2, TripsUIToast tripsUIToast, TripsUICopyTextButtonFragment.Action action, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m190657f(str, str2, tripsUIToast, action, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final void m190659h(TripsUIMapDirectionsActionFragment tripsUIMapDirectionsActionFragment, InterfaceC74590v interfaceC74590v, Function1<? super InterfaceC80868c, Unit> function1) {
        m190670s(tripsUIMapDirectionsActionFragment, interfaceC74590v, function1);
    }

    /* renamed from: i */
    public static final void m190660i(TripsVAInitAction tripsVAInitAction, Function1<? super InterfaceC80868c, Unit> function1, InterfaceC74590v interfaceC74590v, AbstractC74583o abstractC74583o, C20520z c20520z, boolean z14) {
        if (abstractC74583o == null || c20520z == null) {
            return;
        }
        if (!z14) {
            C58399d.m182674i(tripsVAInitAction, c20520z, interfaceC74590v, abstractC74583o, new Function0() { // from class: pu2.e
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C61020g.m190663l();
                }
            }, function1);
        } else {
            TripsUIClickstreamAnalytics tripsUIClickstreamAnalytics = tripsVAInitAction.getClickstreamAnalytics().getTripsUIClickstreamAnalytics();
            C58399d.m182672g(tripsVAInitAction, c20520z, interfaceC74590v, C61032m.m190685c(tripsUIClickstreamAnalytics.getClickstreamEvent().getTripsUIEGClickstreamEvent()), tripsUIClickstreamAnalytics.getPayload(), abstractC74583o, new Function0() { // from class: pu2.d
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C61020g.m190662k();
                }
            }, function1);
        }
    }

    /* renamed from: j */
    public static /* synthetic */ void m190661j(TripsVAInitAction tripsVAInitAction, Function1 function1, InterfaceC74590v interfaceC74590v, AbstractC74583o abstractC74583o, C20520z c20520z, boolean z14, int i14, Object obj) {
        if ((i14 & 32) != 0) {
            z14 = false;
        }
        m190660i(tripsVAInitAction, function1, interfaceC74590v, abstractC74583o, c20520z, z14);
    }

    /* renamed from: k */
    public static final Unit m190662k() {
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m190663l() {
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final void m190664m(UiLinkAction uiLinkAction, InterfaceC74590v interfaceC74590v, Function1<? super InterfaceC80868c, Unit> function1) {
        if (uiLinkAction != null) {
            if (C41405k.m130413P(uiLinkAction.getResource().getUri().getValue(), "tel:", false, 2, null)) {
                C58396a.m182665a(uiLinkAction, interfaceC74590v, function1);
            } else {
                C58400e.m182679a(uiLinkAction, interfaceC74590v, function1);
            }
        }
    }

    /* renamed from: n */
    public static final void m190665n(@NotNull TripsUIBookingSummaryCTAFragment.Action action, @NotNull final Function1<? super InterfaceC80868c, Unit> navAction, @NotNull final InterfaceC74590v tracking, @NotNull C20475j bottomSheetDialogHelper, final AbstractC74583o abstractC74583o, final C20520z c20520z) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(navAction, "navAction");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(bottomSheetDialogHelper, "bottomSheetDialogHelper");
        if (action.getUiLinkAction() != null) {
            C58400e.m182679a(action.getUiLinkAction(), tracking, navAction);
            return;
        }
        if (action.getTripsUIOpenSheetActionFragment() != null) {
            if (action.getTripsUIOpenSheetActionFragment().getPrimary() != null) {
                C90439w.m207211k(action.getTripsUIOpenSheetActionFragment(), tracking, bottomSheetDialogHelper, C76975c.m241306c(2006053593, true, new a(action, tracking)));
            }
        } else if (action.getTripsUIOpenMenuFragment() != null) {
            C66045p.m207193g(bottomSheetDialogHelper, action.getTripsUIOpenMenuFragment(), new Function1() { // from class: pu2.a
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C61020g.m190666o(navAction, tracking, abstractC74583o, c20520z, (TripsUIOpenMenuItemFragment.Action) obj);
                }
            });
        }
    }

    /* renamed from: o */
    public static final Unit m190666o(Function1 function1, InterfaceC74590v interfaceC74590v, AbstractC74583o abstractC74583o, C20520z c20520z, TripsUIOpenMenuItemFragment.Action menuAction) {
        Intrinsics.checkNotNullParameter(menuAction, "menuAction");
        m190668q(menuAction, function1, interfaceC74590v, abstractC74583o, c20520z);
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final void m190667p(@NotNull TripsUIBookingSummaryActionCardFragment.Action action, @NotNull final Function1<? super InterfaceC80868c, Unit> navAction, @NotNull final InterfaceC74590v tracking, final AbstractC74583o abstractC74583o, final C20520z c20520z, @NotNull C20475j bottomSheetDialogHelper) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(navAction, "navAction");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(bottomSheetDialogHelper, "bottomSheetDialogHelper");
        if (action.getTripsVAInitAction() != null) {
            m190660i(action.getTripsVAInitAction(), navAction, tracking, abstractC74583o, c20520z, true);
            return;
        }
        if (action.getUiLinkAction() != null) {
            C58400e.m182679a(action.getUiLinkAction(), tracking, navAction);
            return;
        }
        if (action.getTripsUiLinkAction() != null) {
            C58400e.m182681c(action.getTripsUiLinkAction(), tracking, C61032m.m190685c(action.getTripsUiLinkAction().getAnalytics().getTripsUIClickstreamAnalytics().getClickstreamEvent().getTripsUIEGClickstreamEvent()), action.getTripsUiLinkAction().getAnalytics().getTripsUIClickstreamAnalytics().getPayload(), navAction);
        } else if (action.getTripsUIMapDirectionsActionFragment() != null) {
            m190659h(action.getTripsUIMapDirectionsActionFragment(), tracking, navAction);
        } else if (action.getTripsUIOpenMenuFragment() != null) {
            C66045p.m207193g(bottomSheetDialogHelper, action.getTripsUIOpenMenuFragment(), new Function1() { // from class: pu2.b
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C61020g.m190669r(navAction, tracking, abstractC74583o, c20520z, (TripsUIOpenMenuItemFragment.Action) obj);
                }
            });
        }
    }

    /* renamed from: q */
    public static final void m190668q(@NotNull TripsUIOpenMenuItemFragment.Action menuAction, @NotNull Function1<? super InterfaceC80868c, Unit> navAction, @NotNull InterfaceC74590v tracking, AbstractC74583o abstractC74583o, C20520z c20520z) {
        Intrinsics.checkNotNullParameter(menuAction, "menuAction");
        Intrinsics.checkNotNullParameter(navAction, "navAction");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        if (menuAction.getTripsVAInitAction() != null) {
            m190661j(menuAction.getTripsVAInitAction(), navAction, tracking, abstractC74583o, c20520z, false, 32, null);
        } else if (menuAction.getUiLinkAction() != null) {
            m190664m(menuAction.getUiLinkAction(), tracking, navAction);
        }
    }

    /* renamed from: r */
    public static final Unit m190669r(Function1 function1, InterfaceC74590v interfaceC74590v, AbstractC74583o abstractC74583o, C20520z c20520z, TripsUIOpenMenuItemFragment.Action action) {
        Intrinsics.checkNotNullParameter(action, "action");
        m190668q(action, function1, interfaceC74590v, abstractC74583o, c20520z);
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final void m190670s(TripsUIMapDirectionsActionFragment tripsUIMapDirectionsActionFragment, @NotNull InterfaceC74590v tracking, @NotNull Function1<? super InterfaceC80868c, Unit> navAction) {
        String url;
        ClientSideAnalytics clientSideAnalytics;
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(navAction, "navAction");
        if (tripsUIMapDirectionsActionFragment == null || (url = tripsUIMapDirectionsActionFragment.getUrl()) == null) {
            return;
        }
        navAction.invoke(new InterfaceC80868c.e(url, true, false, false, false, 28, null));
        TripsUIMapDirectionsActionFragment.MapAnalytics mapAnalytics = tripsUIMapDirectionsActionFragment.getMapAnalytics();
        if (mapAnalytics == null || (clientSideAnalytics = mapAnalytics.getClientSideAnalytics()) == null) {
            return;
        }
        C68042r.m213549l(tracking, new ClientSideAnalytics(clientSideAnalytics.getLinkName(), clientSideAnalytics.getReferrerId(), vr0.f205001h));
    }
}
