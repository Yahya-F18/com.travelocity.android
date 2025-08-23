package com.expedia.packages.common.udp.handler.flight;

import android.content.Context;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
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
import com.expedia.packages.common.udp.handler.flight.ChangeFareInteractionHandlerImpl;
import com.expedia.packages.common.udp.handler.flight.FlightCardCallbackEvents;
import com.expedia.packages.psr.common.sharedUI.modifier.DisableSpliMotionEventsKt;
import com.expediagroup.egds.components.core.composables.C18422e0;
import com.expediagroup.egds.tokens.C18518c;
import e52.AbstractC24049c;
import e52.C24064h;
import e52.FlightsActionAnalytics;
import e52.FlightsActionHandlerOnActionData;
import e52.InterfaceC24057e1;
import fw3.C28469j;
import h52.DnfFlightsFaresInformationData;
import h52.DnfFlightsMessagingCardData;
import h52.FlightsDetailsAndFaresContentData;
import hk2.AbstractC32327f;
import kotlin.C20520z;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.FullScreenDialogData;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import lk2.C44159b;
import nd3.EnumC54975x;
import org.jetbrains.annotations.NotNull;
import p415lq.FlightsDetailEGDSDialogToolbar;
import p415lq.FlightsDetailEGDSFullScreenDialog;
import p415lq.FlightsDetailsAndFaresDialog;
import p658v0.C76975c;
import p662v4.C77246a;
import p714wr.FlightsDetailsAndFaresPresentation;
import s72.C68042r;
import sb3.AbstractC68185j;
import tz2.InterfaceC74590v;
import vt3.C78332b;

/* compiled from: ChangeFareInteractionHandler.kt */
@Metadata(m122959d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\b\u0001\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJC\u0010\u0013\u001a\u00020\u00112\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\r2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000fH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0015\u0010\u0016JC\u0010\u001c\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u000e\u001a\u00020\r2\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000fH\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001eR\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u001fR\u001c\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00110 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006#"}, m122960d2 = {"Lcom/expedia/packages/common/udp/handler/flight/ChangeFareInteractionHandlerImpl;", "Lcom/expedia/packages/common/udp/handler/flight/ChangeFareInteractionHandler;", "Le52/e1;", "flightsLinkLauncher", "Lvt3/b;", "", "changeFareLoaderSubject", "<init>", "(Le52/e1;Lvt3/b;)V", "Landroid/content/Context;", "context", "Lwr/k6;", "data", "Ltz2/v;", "tracking", "Lkotlin/Function1;", "Lcom/expedia/packages/common/udp/handler/flight/FlightCardCallbackEvents;", "", "callbackEvents", "updateChangeFareLauncher", "(Landroid/content/Context;Lwr/k6;Le52/e1;Ltz2/v;Lkotlin/jvm/functions/Function1;)V", "isNightMode", "(Landroid/content/Context;)Z", "Lhk2/f$a;", "interaction", "Lcq1/z;", "dialogHelper", "actionCallback", "handleInteraction", "(Lhk2/f$a;Landroid/content/Context;Lcq1/z;Ltz2/v;Lkotlin/jvm/functions/Function1;)V", "Le52/e1;", "Lvt3/b;", "Lkotlin/Function0;", "changeFareDialogLauncher", "Lkotlin/jvm/functions/Function2;", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class ChangeFareInteractionHandlerImpl implements ChangeFareInteractionHandler {
    public static final int $stable = 8;

    @NotNull
    private Function2<? super InterfaceC3048a, ? super Integer, Unit> changeFareDialogLauncher;

    @NotNull
    private final C78332b<Boolean> changeFareLoaderSubject;

    @NotNull
    private final InterfaceC24057e1 flightsLinkLauncher;

    /* compiled from: ChangeFareInteractionHandler.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expedia.packages.common.udp.handler.flight.ChangeFareInteractionHandlerImpl$updateChangeFareLauncher$1 */
    public static final class C164811 implements Function2<InterfaceC3048a, Integer, Unit> {
        final /* synthetic */ Context $context;
        final /* synthetic */ FlightsDetailsAndFaresPresentation $data;
        final /* synthetic */ C24064h $flightsActionHandler;
        final /* synthetic */ InterfaceC24057e1 $flightsLinkLauncher;

        public C164811(FlightsDetailsAndFaresPresentation flightsDetailsAndFaresPresentation, C24064h c24064h, InterfaceC24057e1 interfaceC24057e1, Context context) {
            this.$data = flightsDetailsAndFaresPresentation;
            this.$flightsActionHandler = c24064h;
            this.$flightsLinkLauncher = interfaceC24057e1;
            this.$context = context;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$4$lambda$3$lambda$2$lambda$1(InterfaceC24057e1 interfaceC24057e1, Context context, String str) {
            if (str != null && interfaceC24057e1 != null) {
                InterfaceC24057e1.a.m70876a(interfaceC24057e1, context, str, false, false, 4, null);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(584056350, i14, -1, "com.expedia.packages.common.udp.handler.flight.ChangeFareInteractionHandlerImpl.updateChangeFareLauncher.<anonymous> (ChangeFareInteractionHandler.kt:115)");
            }
            InterfaceC53426d3 interfaceC53426d3M242494b = C77246a.m242494b(C28469j.m84800b(ChangeFareInteractionHandlerImpl.this.changeFareLoaderSubject), Boolean.FALSE, null, null, null, interfaceC3048a, 48, 14);
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7571f = C2043r1.m7571f(companion, 0.0f, 1, null);
            Object value = interfaceC53426d3M242494b.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "<get-value>(...)");
            Modifier modifierGesturesDisabled = DisableSpliMotionEventsKt.gesturesDisabled(modifierM7571f, ((Boolean) value).booleanValue());
            FlightsDetailsAndFaresPresentation flightsDetailsAndFaresPresentation = this.$data;
            C24064h c24064h = this.$flightsActionHandler;
            final InterfaceC24057e1 interfaceC24057e1 = this.$flightsLinkLauncher;
            final Context context = this.$context;
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion2.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierGesturesDisabled);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.mo12169B()) {
                interfaceC3048a.mo12213V(function0M14357a);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.mo12169B() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2024l c2024l = C2024l.f10204a;
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            Modifier modifierM7352o = C1998d1.m7352o(companion, c18518c.m48112A5(interfaceC3048a, i15), 0.0f, 0.0f, 0.0f, 14, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), companion2.m12808k(), interfaceC3048a, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a, modifierM7352o);
            Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.mo12169B()) {
                interfaceC3048a.mo12213V(function0M14357a2);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.mo12169B() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            DnfFlightsFaresInformationData dnfFlightsFaresInformationData = new DnfFlightsFaresInformationData(c24064h, null, 2, null);
            interfaceC3048a.mo12271u(-1771328697);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(interfaceC24057e1) | interfaceC3048a.mo12203Q(context);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: com.expedia.packages.common.udp.handler.flight.e
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ChangeFareInteractionHandlerImpl.C164811.invoke$lambda$4$lambda$3$lambda$2$lambda$1(interfaceC24057e1, context, (String) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C44159b.m138995b(flightsDetailsAndFaresPresentation, c24064h, null, new FlightsDetailsAndFaresContentData(new DnfFlightsMessagingCardData((Function1) objMo12199O, c24064h, null, 4, null), null, dnfFlightsFaresInformationData, 2, null), null, null, interfaceC3048a, (C24064h.f84918e << 3) | 24576 | (FlightsDetailsAndFaresContentData.f117535c << 9), 36);
            interfaceC3048a.mo12244l();
            interfaceC3048a.mo12271u(542151977);
            if (((Boolean) interfaceC53426d3M242494b.getValue()).booleanValue()) {
                C18422e0.m45866b(AbstractC68185j.c.f272777i, C1998d1.m7352o(c2024l.mo7508d(C3519q2.m15206a(companion, "ChangeFareLoadingSpinner"), companion2.m12799b()), 0.0f, 0.0f, 0.0f, c18518c.m48144E5(interfaceC3048a, i15), 7, null), null, interfaceC3048a, AbstractC68185j.c.f272778j, 4);
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    public ChangeFareInteractionHandlerImpl(@NotNull InterfaceC24057e1 flightsLinkLauncher, @NotNull C78332b<Boolean> changeFareLoaderSubject) {
        Intrinsics.checkNotNullParameter(flightsLinkLauncher, "flightsLinkLauncher");
        Intrinsics.checkNotNullParameter(changeFareLoaderSubject, "changeFareLoaderSubject");
        this.flightsLinkLauncher = flightsLinkLauncher;
        this.changeFareLoaderSubject = changeFareLoaderSubject;
        this.changeFareDialogLauncher = ComposableSingletons$ChangeFareInteractionHandlerKt.INSTANCE.m280026getLambda1$packages_release();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handleInteraction$lambda$0(InterfaceC74590v interfaceC74590v, FlightsDetailsAndFaresPresentation flightsDetailsAndFaresPresentation) {
        FlightsDetailEGDSFullScreenDialog.CloseAnalytics closeAnalytics;
        FlightsDetailEGDSFullScreenDialog flightsDetailEGDSFullScreenDialog = ChangeFareInteractionHandlerKt.toDialogData(flightsDetailsAndFaresPresentation).getDialog().getOnEGDSDialog().getFlightsDetailEGDSFullScreenDialog();
        C68042r.m213549l(interfaceC74590v, (flightsDetailEGDSFullScreenDialog == null || (closeAnalytics = flightsDetailEGDSFullScreenDialog.getCloseAnalytics()) == null) ? null : closeAnalytics.getClientSideAnalytics());
        return Unit.f159932a;
    }

    private final boolean isNightMode(Context context) {
        return (context.getResources().getConfiguration().uiMode & 48) == 32;
    }

    private final void updateChangeFareLauncher(Context context, FlightsDetailsAndFaresPresentation data, InterfaceC24057e1 flightsLinkLauncher, final InterfaceC74590v tracking, final Function1<? super FlightCardCallbackEvents, Unit> callbackEvents) {
        this.changeFareDialogLauncher = C76975c.m241306c(584056350, true, new C164811(data, new C24064h(context, flightsLinkLauncher, tracking, new FlightsActionHandlerOnActionData(null, new Function2() { // from class: com.expedia.packages.common.udp.handler.flight.a
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ChangeFareInteractionHandlerImpl.updateChangeFareLauncher$lambda$1((AbstractC24049c.FlightsNavigateToDetails) obj, (Context) obj2);
            }
        }, null, new Function2() { // from class: com.expedia.packages.common.udp.handler.flight.b
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ChangeFareInteractionHandlerImpl.updateChangeFareLauncher$lambda$2((AbstractC24049c.FlightsBoundNavigation) obj, (Context) obj2);
            }
        }, new Function2() { // from class: com.expedia.packages.common.udp.handler.flight.c
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ChangeFareInteractionHandlerImpl.updateChangeFareLauncher$lambda$3(tracking, callbackEvents, (AbstractC24049c.FlightsSelectionAction) obj, (Context) obj2);
            }
        }, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048549, null)), flightsLinkLauncher, context));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit updateChangeFareLauncher$lambda$1(AbstractC24049c.FlightsNavigateToDetails flightsNavigateToDetails, Context context) {
        Intrinsics.checkNotNullParameter(flightsNavigateToDetails, "<unused var>");
        Intrinsics.checkNotNullParameter(context, "<unused var>");
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit updateChangeFareLauncher$lambda$2(AbstractC24049c.FlightsBoundNavigation flightsBoundNavigation, Context context) {
        Intrinsics.checkNotNullParameter(flightsBoundNavigation, "<unused var>");
        Intrinsics.checkNotNullParameter(context, "<unused var>");
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit updateChangeFareLauncher$lambda$3(InterfaceC74590v interfaceC74590v, Function1 function1, AbstractC24049c.FlightsSelectionAction flightsAction, Context context) {
        Intrinsics.checkNotNullParameter(flightsAction, "flightsAction");
        Intrinsics.checkNotNullParameter(context, "<unused var>");
        FlightsActionAnalytics analytics = flightsAction.getAnalytics();
        C68042r.m213549l(interfaceC74590v, analytics != null ? analytics.getAnalytics() : null);
        function1.invoke(new FlightCardCallbackEvents.ChangeFareSheetAction(flightsAction));
        return Unit.f159932a;
    }

    @Override // com.expedia.packages.common.udp.handler.flight.ChangeFareInteractionHandler
    public void handleInteraction(@NotNull AbstractC32327f.ChangeFareInteraction interaction, @NotNull Context context, @NotNull C20520z dialogHelper, @NotNull final InterfaceC74590v tracking, @NotNull Function1<? super FlightCardCallbackEvents, Unit> actionCallback) {
        FlightsDetailEGDSFullScreenDialog.Toolbar toolbar;
        FlightsDetailEGDSDialogToolbar flightsDetailEGDSDialogToolbar;
        Intrinsics.checkNotNullParameter(interaction, "interaction");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dialogHelper, "dialogHelper");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(actionCallback, "actionCallback");
        final FlightsDetailsAndFaresPresentation flightsAction = interaction.getFlightsAction();
        if (flightsAction == null) {
            return;
        }
        updateChangeFareLauncher(context, flightsAction, this.flightsLinkLauncher, tracking, actionCallback);
        FlightsDetailsAndFaresDialog.DisplayAnalytics displayAnalytics = ChangeFareInteractionHandlerKt.toDialogData(flightsAction).getDisplayAnalytics();
        String title = null;
        C68042r.m213549l(tracking, displayAnalytics != null ? displayAnalytics.getClientSideAnalytics() : null);
        FlightsDetailEGDSFullScreenDialog flightsDetailEGDSFullScreenDialog = ChangeFareInteractionHandlerKt.toDialogData(flightsAction).getDialog().getOnEGDSDialog().getFlightsDetailEGDSFullScreenDialog();
        if (flightsDetailEGDSFullScreenDialog != null && (toolbar = flightsDetailEGDSFullScreenDialog.getToolbar()) != null && (flightsDetailEGDSDialogToolbar = toolbar.getFlightsDetailEGDSDialogToolbar()) != null) {
            title = flightsDetailEGDSDialogToolbar.getTitle();
        }
        if (title == null) {
            title = "";
        }
        dialogHelper.m59848h(new FullScreenDialogData(title, null, null, isNightMode(context) ? EnumC54975x.f217497f : EnumC54975x.f217496e, null, new Function0() { // from class: com.expedia.packages.common.udp.handler.flight.d
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ChangeFareInteractionHandlerImpl.handleInteraction$lambda$0(tracking, flightsAction);
            }
        }, this.changeFareDialogLauncher, 0, null, 406, null));
    }
}
