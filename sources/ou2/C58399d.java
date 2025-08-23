package ou2;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ClickstreamPayload;
import com.p063eg.clickstream.Event;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import ke.ClientSideAnalytics;
import ke.UisPrimeClientSideAnalytics;
import kotlin.C20520z;
import kotlin.Deprecated;
import kotlin.FullScreenDialogData;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.vr0;
import org.jetbrains.annotations.NotNull;
import ou2.C58399d;
import p658v0.C76975c;
import s72.C68042r;
import st2.C69680f0;
import tz2.AbstractC74583o;
import tz2.InterfaceC74590v;
import w12.EnumC78671a;
import wt2.InterfaceC80868c;
import y40.TripsVAInitAction;
import yx2.C86343j;

/* compiled from: ManageTripsVAInitAction.kt */
@Metadata(m122959d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u001ac\u0010\u0011\u001a\u00020\f*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\t2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\f0\u000e¢\u0006\u0004\b\u0011\u0010\u0012\u001aQ\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\t2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\f0\u000eH\u0007¢\u0006\u0004\b\u0014\u0010\u0015\u001aI\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\f0\u000e2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0017\u0010\u0018\u001a1\u0010\u001c\u001a\u00020\f2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\f0\u000e2\u000e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0019¢\u0006\u0004\b\u001c\u0010\u001d\u001a%\u0010 \u001a\u00020\u001f2\u0006\u0010\n\u001a\u00020\t2\u000e\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0019¢\u0006\u0004\b \u0010!\u001a-\u0010\"\u001a\u00020\f2\u0006\u0010\u0002\u001a\u00020\u00012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u0013\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\"\u0010#\u001a\u001f\u0010&\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b&\u0010'¨\u0006("}, m122960d2 = {"Ly40/k0;", "Lcq1/z;", "dialogHelper", "Ltz2/v;", "tracking", "Lcom/eg/clickstream/Event;", "event", "", ClickstreamPayload.JSON_PROPERTY_SERVER_PAYLOAD, "Ltz2/o;", "localExperimentProvider", "Lkotlin/Function0;", "", "onDismiss", "Lkotlin/Function1;", "Lwt2/c;", "navAction", "g", "(Ly40/k0;Lcq1/z;Ltz2/v;Lcom/eg/clickstream/Event;Ljava/lang/String;Ltz2/o;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V", "tripsVAInitAction", "i", "(Ly40/k0;Lcq1/z;Ltz2/v;Ltz2/o;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V", "action", "b", "(Ly40/k0;Lcq1/z;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Ltz2/o;)V", "", "Ly40/k0$e;", "actionArgument", "e", "(Lkotlin/jvm/functions/Function1;Ljava/util/List;)V", "intentLauncher", "", PhoneLaunchActivity.TAG, "(Ltz2/o;Ljava/util/List;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lcq1/z;Lkotlin/jvm/functions/Function0;Ly40/k0;)V", "Lke/m4;", "uisPrimeClientSideAnalytics", "j", "(Ltz2/v;Lke/m4;)V", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ou2.d */
/* loaded from: classes2.dex */
public final class C58399d {

    /* compiled from: ManageTripsVAInitAction.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ou2.d$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ TripsVAInitAction f232368d;

        /* renamed from: e */
        public final /* synthetic */ Function0<Unit> f232369e;

        public a(TripsVAInitAction tripsVAInitAction, Function0<Unit> function0) {
            this.f232368d = tripsVAInitAction;
            this.f232369e = function0;
        }

        /* renamed from: h */
        public static final Unit m182677h(Function0 function0) {
            function0.invoke();
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m182678g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1923985201, i14, -1, "com.eg.shareduicomponents.trips.itemdetails.actions.invokeChatBothMessaging.<anonymous> (ManageTripsVAInitAction.kt:122)");
            }
            String applicationName = this.f232368d.getApplicationName();
            if (applicationName != null) {
                TripsVAInitAction tripsVAInitAction = this.f232368d;
                final Function0<Unit> function0 = this.f232369e;
                TripsVAInitAction.ClientOverrides clientOverrides = tripsVAInitAction.getClientOverrides();
                AbstractC46506w0.Present present = new AbstractC46506w0.Present(C69680f0.m217561A0(clientOverrides != null ? clientOverrides.m266887d() : null));
                Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "ChatBotMessagingComponent");
                interfaceC3048a.mo12271u(-1484244048);
                boolean zMo12268t = interfaceC3048a.mo12268t(function0);
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: ou2.c
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C58399d.a.m182677h(function0);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                C86343j.m271003b(null, applicationName, present, null, null, null, false, null, null, null, modifierM15206a, (Function0) objMo12199O, interfaceC3048a, 0, 6, 1017);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m182678g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: b */
    public static final void m182667b(TripsVAInitAction tripsVAInitAction, C20520z c20520z, Function0<Unit> function0, Function1<? super InterfaceC80868c, Unit> function1, AbstractC74583o abstractC74583o) {
        TripsVAInitAction.ClientOverrides clientOverrides = tripsVAInitAction.getClientOverrides();
        List<TripsVAInitAction.IntentArgument> listM266887d = clientOverrides != null ? clientOverrides.m266887d() : null;
        if (listM266887d == null || !m182671f(abstractC74583o, listM266887d)) {
            m182668c(c20520z, function0, tripsVAInitAction);
        } else {
            m182670e(function1, listM266887d);
        }
    }

    /* renamed from: c */
    public static final void m182668c(final C20520z c20520z, Function0<Unit> function0, TripsVAInitAction tripsVAInitAction) {
        c20520z.m59848h(new FullScreenDialogData(tripsVAInitAction.getText(), null, null, null, null, new Function0() { // from class: ou2.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C58399d.m182669d(c20520z);
            }
        }, C76975c.m241306c(1923985201, true, new a(tripsVAInitAction, function0)), 0, null, 414, null));
    }

    /* renamed from: d */
    public static final Unit m182669d(C20520z c20520z) {
        c20520z.m59847g();
        return Unit.f159932a;
    }

    /* renamed from: e */
    public static final void m182670e(@NotNull Function1<? super InterfaceC80868c, Unit> navAction, List<TripsVAInitAction.IntentArgument> list) {
        Object next;
        Object next2;
        Object next3;
        Intrinsics.checkNotNullParameter(navAction, "navAction");
        if (list != null) {
            List<TripsVAInitAction.IntentArgument> list2 = list;
            Iterator<T> it = list2.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it.next();
                    if (Intrinsics.m123810e(((TripsVAInitAction.IntentArgument) next).getId(), "itineraryNumber")) {
                        break;
                    }
                }
            }
            TripsVAInitAction.IntentArgument intentArgument = (TripsVAInitAction.IntentArgument) next;
            String value = intentArgument != null ? intentArgument.getValue() : null;
            if (value != null) {
                Iterator<T> it4 = list2.iterator();
                while (true) {
                    if (!it4.hasNext()) {
                        next2 = null;
                        break;
                    } else {
                        next2 = it4.next();
                        if (Intrinsics.m123810e(((TripsVAInitAction.IntentArgument) next2).getId(), CancelUrlParams.orderNumber)) {
                            break;
                        }
                    }
                }
                TripsVAInitAction.IntentArgument intentArgument2 = (TripsVAInitAction.IntentArgument) next2;
                String value2 = intentArgument2 != null ? intentArgument2.getValue() : null;
                Iterator<T> it5 = list2.iterator();
                while (true) {
                    if (!it5.hasNext()) {
                        next3 = null;
                        break;
                    } else {
                        next3 = it5.next();
                        if (Intrinsics.m123810e(((TripsVAInitAction.IntentArgument) next3).getId(), "orderLineId")) {
                            break;
                        }
                    }
                }
                TripsVAInitAction.IntentArgument intentArgument3 = (TripsVAInitAction.IntentArgument) next3;
                navAction.invoke(new InterfaceC80868c.c(value, value2, intentArgument3 != null ? intentArgument3.getValue() : null));
            }
        }
    }

    /* renamed from: f */
    public static final boolean m182671f(@NotNull AbstractC74583o localExperimentProvider, List<TripsVAInitAction.IntentArgument> list) {
        Intrinsics.checkNotNullParameter(localExperimentProvider, "localExperimentProvider");
        boolean zIsVariant1 = localExperimentProvider.resolveExperiment(EnumC78671a.f322576u2.getId()).isVariant1();
        boolean zIsVariant12 = localExperimentProvider.resolveExperiment(EnumC78671a.f322581v2.getId()).isVariant1();
        if ((!zIsVariant1 && !zIsVariant12) || list == null) {
            return false;
        }
        List<TripsVAInitAction.IntentArgument> list2 = list;
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            return false;
        }
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            if (Intrinsics.m123810e(((TripsVAInitAction.IntentArgument) it.next()).getValue(), "MESSAGE_HOTEL")) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: g */
    public static final void m182672g(@NotNull TripsVAInitAction tripsVAInitAction, @NotNull C20520z dialogHelper, @NotNull InterfaceC74590v tracking, Event event, String str, @NotNull AbstractC74583o localExperimentProvider, @NotNull Function0<Unit> onDismiss, @NotNull Function1<? super InterfaceC80868c, Unit> navAction) {
        Intrinsics.checkNotNullParameter(tripsVAInitAction, "<this>");
        Intrinsics.checkNotNullParameter(dialogHelper, "dialogHelper");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(localExperimentProvider, "localExperimentProvider");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        Intrinsics.checkNotNullParameter(navAction, "navAction");
        m182667b(tripsVAInitAction, dialogHelper, onDismiss, navAction, localExperimentProvider);
        if (event != null) {
            tracking.track(event, str);
        }
    }

    /* renamed from: h */
    public static /* synthetic */ void m182673h(TripsVAInitAction tripsVAInitAction, C20520z c20520z, InterfaceC74590v interfaceC74590v, Event event, String str, AbstractC74583o abstractC74583o, Function0 function0, Function1 function1, int i14, Object obj) {
        if ((i14 & 4) != 0) {
            event = null;
        }
        if ((i14 & 8) != 0) {
            str = null;
        }
        m182672g(tripsVAInitAction, c20520z, interfaceC74590v, event, str, abstractC74583o, function0, function1);
    }

    @Deprecated
    /* renamed from: i */
    public static final void m182674i(@NotNull TripsVAInitAction tripsVAInitAction, @NotNull C20520z dialogHelper, @NotNull InterfaceC74590v tracking, @NotNull AbstractC74583o localExperimentProvider, @NotNull Function0<Unit> onDismiss, @NotNull Function1<? super InterfaceC80868c, Unit> navAction) {
        Intrinsics.checkNotNullParameter(tripsVAInitAction, "tripsVAInitAction");
        Intrinsics.checkNotNullParameter(dialogHelper, "dialogHelper");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(localExperimentProvider, "localExperimentProvider");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        Intrinsics.checkNotNullParameter(navAction, "navAction");
        m182667b(tripsVAInitAction, dialogHelper, onDismiss, navAction, localExperimentProvider);
        m182675j(tracking, tripsVAInitAction.getAnalytics().getUisPrimeClientSideAnalytics());
    }

    /* renamed from: j */
    public static final void m182675j(InterfaceC74590v interfaceC74590v, UisPrimeClientSideAnalytics uisPrimeClientSideAnalytics) {
        C68042r.m213549l(interfaceC74590v, new ClientSideAnalytics(uisPrimeClientSideAnalytics.getLinkName(), uisPrimeClientSideAnalytics.getReferrerId(), vr0.f205001h));
    }
}
