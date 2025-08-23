package com.expedia.bookings.sdui.navigation;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import by2.C7209a;
import com.expedia.android.trips.C9867R;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.navigation.TripsAction;
import com.expedia.bookings.androidcommon.navigation.TripsViewArgs;
import com.expedia.bookings.androidcommon.navigation.TripsViewArgsKt;
import com.expedia.bookings.data.sdui.SDUIIntentArgument;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.sdui.TripsFragmentArgs;
import com.expedia.bookings.sdui.dialog.TripsShareDialogFragmentArgs;
import com.expedia.bookings.sdui.factory.TripsIntentFactory;
import com.expedia.bookings.sdui.factory.TripsViewArgsDeepLinkStackFactory;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.utils.navigation.INavUtilsWrapper;
import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.C33724d;
import kotlin.C33727e0;
import kotlin.C33732h;
import kotlin.C33743m0;
import kotlin.C33744n;
import kotlin.C33747p;
import kotlin.C33752u;
import kotlin.C33755x;
import kotlin.C90413f0;
import kotlin.InterfaceC33754w;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.ChatbotIntentValueInput;
import md0.zy4;
import okhttp3.HttpUrl;
import org.jetbrains.annotations.NotNull;
import sw3.AbstractC70099b;
import wt2.C80866a;

/* compiled from: TripsRouter.kt */
@Metadata(m122959d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B+\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J/\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0013\u0010\u001d\u001a\u00020\u001c*\u00020\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ/\u0010\u001f\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001f\u0010\u001aJ+\u0010%\u001a\b\u0012\u0004\u0012\u00020!0$2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0 2\u0006\u0010#\u001a\u00020\u001bH\u0002¢\u0006\u0004\b%\u0010&J\u001b\u0010)\u001a\u00020\u0010*\u00020\u00132\u0006\u0010(\u001a\u00020'H\u0002¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u0017H\u0002¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\u0017H\u0002¢\u0006\u0004\b-\u0010,J\u000f\u0010.\u001a\u00020\u0017H\u0002¢\u0006\u0004\b.\u0010,J'\u00100\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020/2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b0\u00101J\u001f\u00102\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020/H\u0002¢\u0006\u0004\b2\u00103J/\u00105\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u0002042\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b5\u00106J\u0017\u00107\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b7\u00108J\u0017\u00109\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b9\u00108R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010:R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010;R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010<R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010=¨\u0006>"}, m122960d2 = {"Lcom/expedia/bookings/sdui/navigation/TripsRouterImpl;", "Lcom/expedia/bookings/sdui/navigation/TripsRouter;", "Lcom/expedia/bookings/sdui/factory/TripsIntentFactory;", "tripsIntentFactory", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "testEvaluator", "Lcom/expedia/bookings/utils/navigation/INavUtilsWrapper;", "navUtils", "Lcom/expedia/bookings/sdui/factory/TripsViewArgsDeepLinkStackFactory;", "tripsViewArgsDeepLinkStackFactory", "<init>", "(Lcom/expedia/bookings/sdui/factory/TripsIntentFactory;Lcom/expedia/bookings/tnl/TnLEvaluator;Lcom/expedia/bookings/utils/navigation/INavUtilsWrapper;Lcom/expedia/bookings/sdui/factory/TripsViewArgsDeepLinkStackFactory;)V", "Landroid/content/Context;", "context", "Landroid/content/Intent;", CancelUrlParams.intent, "", "launchUriIntent", "(Landroid/content/Context;Landroid/content/Intent;)V", "Li7/p;", "navController", "Lcom/expedia/bookings/androidcommon/navigation/TripsAction$TripsViewAction;", "action", "", "animateTransition", "navigateToTripsView", "(Li7/p;Lcom/expedia/bookings/androidcommon/navigation/TripsAction$TripsViewAction;ZLandroid/content/Context;)V", "Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs;", "", "viewId", "(Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs;)I", "manageHistoryUpdateRemove", "Lkotlin/collections/ArrayDeque;", "Li7/n;", "backQueue", "args", "", "getMatchingEntry", "(Lkotlin/collections/ArrayDeque;Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs;)Ljava/util/List;", "Li7/w;", "directions", "safeNavigate", "(Li7/p;Li7/w;)V", "isEnhancedInboxEnabled", "()Z", "isInboxTnlEnabled", "isEnhancedTnlInboxEnabled", "Lcom/expedia/bookings/androidcommon/navigation/TripsAction$VirtualAgentAction;", "handleInboxNavigation", "(Landroid/content/Context;Lcom/expedia/bookings/androidcommon/navigation/TripsAction$VirtualAgentAction;Li7/p;)V", "handleNavigationToVirtualAgent", "(Landroid/content/Context;Lcom/expedia/bookings/androidcommon/navigation/TripsAction$VirtualAgentAction;)V", "Lcom/expedia/bookings/androidcommon/navigation/TripsAction;", "navigate", "(Lcom/expedia/bookings/androidcommon/navigation/TripsAction;Li7/p;Landroid/content/Context;Z)V", "closeBottomMenuIfOpen", "(Li7/p;)V", "closeTripsDialogIfOpen", "Lcom/expedia/bookings/sdui/factory/TripsIntentFactory;", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "Lcom/expedia/bookings/utils/navigation/INavUtilsWrapper;", "Lcom/expedia/bookings/sdui/factory/TripsViewArgsDeepLinkStackFactory;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class TripsRouterImpl implements TripsRouter {
    public static final int $stable = 8;

    @NotNull
    private final INavUtilsWrapper navUtils;

    @NotNull
    private final TnLEvaluator testEvaluator;

    @NotNull
    private final TripsIntentFactory tripsIntentFactory;

    @NotNull
    private final TripsViewArgsDeepLinkStackFactory tripsViewArgsDeepLinkStackFactory;

    /* compiled from: TripsRouter.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[zy4.values().length];
            try {
                iArr[zy4.f207976g.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public TripsRouterImpl(@NotNull TripsIntentFactory tripsIntentFactory, @NotNull TnLEvaluator testEvaluator, @NotNull INavUtilsWrapper navUtils, @NotNull TripsViewArgsDeepLinkStackFactory tripsViewArgsDeepLinkStackFactory) {
        Intrinsics.checkNotNullParameter(tripsIntentFactory, "tripsIntentFactory");
        Intrinsics.checkNotNullParameter(testEvaluator, "testEvaluator");
        Intrinsics.checkNotNullParameter(navUtils, "navUtils");
        Intrinsics.checkNotNullParameter(tripsViewArgsDeepLinkStackFactory, "tripsViewArgsDeepLinkStackFactory");
        this.tripsIntentFactory = tripsIntentFactory;
        this.testEvaluator = testEvaluator;
        this.navUtils = navUtils;
        this.tripsViewArgsDeepLinkStackFactory = tripsViewArgsDeepLinkStackFactory;
    }

    private final List<C33744n> getMatchingEntry(ArrayDeque<C33744n> backQueue, TripsViewArgs args) {
        boolean zM123810e;
        String string;
        ArrayList arrayList = new ArrayList();
        for (C33744n c33744n : backQueue) {
            Bundle arguments = c33744n.getArguments();
            if (arguments == null || (string = arguments.getString("actionJson")) == null) {
                zM123810e = false;
            } else {
                AbstractC70099b.Companion companion = AbstractC70099b.INSTANCE;
                companion.getSerializersModule();
                zM123810e = Intrinsics.m123810e(((TripsAction.TripsViewAction) companion.mo175548b(TripsAction.TripsViewAction.INSTANCE.serializer(), string)).getArgs(), args);
            }
            if (zM123810e) {
                arrayList.add(c33744n);
            }
        }
        return arrayList;
    }

    private final void handleInboxNavigation(Context context, TripsAction.VirtualAgentAction action, C33747p navController) {
        Object next;
        String value;
        Object next2;
        Object next3;
        Iterator<T> it = action.getIntentArguments().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (Intrinsics.m123810e(((SDUIIntentArgument) next).getId(), "itineraryNumber")) {
                    break;
                }
            }
        }
        SDUIIntentArgument sDUIIntentArgument = (SDUIIntentArgument) next;
        if (sDUIIntentArgument == null || (value = sDUIIntentArgument.getValue()) == null) {
            handleNavigationToVirtualAgent(context, action);
            return;
        }
        Iterator<T> it4 = action.getIntentArguments().iterator();
        while (true) {
            if (!it4.hasNext()) {
                next2 = null;
                break;
            } else {
                next2 = it4.next();
                if (Intrinsics.m123810e(((SDUIIntentArgument) next2).getId(), CancelUrlParams.orderNumber)) {
                    break;
                }
            }
        }
        SDUIIntentArgument sDUIIntentArgument2 = (SDUIIntentArgument) next2;
        String value2 = sDUIIntentArgument2 != null ? sDUIIntentArgument2.getValue() : null;
        Iterator<T> it5 = action.getIntentArguments().iterator();
        while (true) {
            if (!it5.hasNext()) {
                next3 = null;
                break;
            } else {
                next3 = it5.next();
                if (Intrinsics.m123810e(((SDUIIntentArgument) next3).getId(), "orderLineId")) {
                    break;
                }
            }
        }
        SDUIIntentArgument sDUIIntentArgument3 = (SDUIIntentArgument) next3;
        this.navUtils.goToCommunicationCenterScreenFullTakeOver(context, value, value2, sDUIIntentArgument3 != null ? sDUIIntentArgument3.getValue() : null);
    }

    private final void handleNavigationToVirtualAgent(Context context, TripsAction.VirtualAgentAction action) {
        C7209a c7209aM30519d = new C7209a(context).m30518c(action.getPageName()).m30519d(action.getTitle());
        List<SDUIIntentArgument> intentArguments = action.getIntentArguments();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(intentArguments, 10));
        for (SDUIIntentArgument sDUIIntentArgument : intentArguments) {
            arrayList.add(new ChatbotIntentValueInput(sDUIIntentArgument.getId(), sDUIIntentArgument.getValue()));
        }
        c7209aM30519d.m30517b(arrayList).m30520e();
    }

    private final boolean isEnhancedInboxEnabled() {
        return isInboxTnlEnabled() && isEnhancedTnlInboxEnabled();
    }

    private final boolean isEnhancedTnlInboxEnabled() {
        return this.testEvaluator.isVariant(TnLMVTValue.ENHANCED_INBOX_CONVERSATIONS, true) || this.testEvaluator.isVariant(TnLMVTValue.ENHANCED_INBOX_CONVERSATIONS_HCOM, true);
    }

    private final boolean isInboxTnlEnabled() {
        return TnLEvaluator.DefaultImpls.isVariant$default(this.testEvaluator, TnLMVTValue.COMMUNICATION_CENTER_INBOX_BEX, false, 2, null) || TnLEvaluator.DefaultImpls.isVariant$default(this.testEvaluator, TnLMVTValue.COMMUNICATION_CENTER_INBOX_HCOM, false, 2, null) || TnLEvaluator.DefaultImpls.isVariant$default(this.testEvaluator, TnLMVTValue.COMMUNICATION_CENTER_INBOX_VRBO, false, 2, null);
    }

    private final void launchUriIntent(Context context, Intent intent) {
        if (intent.resolveActivity(context.getPackageManager()) != null) {
            context.startActivity(intent);
        }
    }

    private final void manageHistoryUpdateRemove(C33747p navController, TripsAction.TripsViewAction action, boolean animateTransition, Context context) {
        closeTripsDialogIfOpen(navController);
        if (navController.m100262I() != null) {
            navController.m100281d0();
        }
        List<C33744n> matchingEntry = getMatchingEntry(navController.m100304w(), action.getArgs());
        if (matchingEntry.isEmpty()) {
            navigateToTripsView(navController, action, animateTransition, context);
        } else {
            if (Intrinsics.m123810e(navController.m100249A(), CollectionsKt.m123361v0(matchingEntry))) {
                return;
            }
            navController.m100284g0(((C33744n) CollectionsKt.m123361v0(matchingEntry)).getDestination().getId(), true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit navigate$lambda$3(C33727e0 navOptions) {
        Intrinsics.checkNotNullParameter(navOptions, "$this$navOptions");
        navOptions.m100084c(C9867R.id.trips_home_fragment, new Function1() { // from class: com.expedia.bookings.sdui.navigation.b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TripsRouterImpl.navigate$lambda$3$lambda$2((C33743m0) obj);
            }
        });
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit navigate$lambda$3$lambda$2(C33743m0 popUpTo) {
        Intrinsics.checkNotNullParameter(popUpTo, "$this$popUpTo");
        popUpTo.m100208c(true);
        return Unit.f159932a;
    }

    private final void navigateToTripsView(C33747p navController, TripsAction.TripsViewAction action, boolean animateTransition, Context context) {
        Bundle arguments;
        if (action.getArgs() instanceof TripsViewArgs.TripAssist) {
            HttpUrl.Companion companion = HttpUrl.INSTANCE;
            TripsViewArgs args = action.getArgs();
            Intrinsics.m123813h(args, "null cannot be cast to non-null type com.expedia.bookings.androidcommon.navigation.TripsViewArgs.TripAssist");
            C80866a.m255859d(C80866a.f334067a, context, companion.get(((TripsViewArgs.TripAssist) args).getUrl()).getUrl(), false, true, true, false, 32, null);
            return;
        }
        if (action.getArgs() instanceof TripsViewArgs.TripInviteDrawer) {
            TripsViewArgs args2 = action.getArgs();
            Intrinsics.m123813h(args2, "null cannot be cast to non-null type com.expedia.bookings.androidcommon.navigation.TripsViewArgs.TripInviteDrawer");
            TripsAction.OpenInviteDrawerAction openInviteDrawerAction = new TripsAction.OpenInviteDrawerAction(((TripsViewArgs.TripInviteDrawer) args2).getTripViewId(), null, null);
            AbstractC70099b.Companion companion2 = AbstractC70099b.INSTANCE;
            companion2.getSerializersModule();
            navController.m100268P(C9867R.id.trips_share_dialog, new TripsShareDialogFragmentArgs(companion2.mo175549c(TripsAction.OpenInviteDrawerAction.INSTANCE.serializer(), openInviteDrawerAction)).toBundle());
            return;
        }
        AbstractC70099b.Companion companion3 = AbstractC70099b.INSTANCE;
        companion3.getSerializersModule();
        String strMo175549c = companion3.mo175549c(TripsAction.TripsViewAction.INSTANCE.serializer(), action);
        C33744n c33744nM100249A = navController.m100249A();
        boolean z14 = (c33744nM100249A == null || (arguments = c33744nM100249A.getArguments()) == null) ? false : arguments.getBoolean("isInModalActivity");
        navController.m100269Q(viewId(TripsViewArgsKt.copyIsInModalActivity(action.getArgs(), z14)), new TripsFragmentArgs(strMo175549c, z14).toBundle(), animateTransition ? C90413f0.m100093a(new Function1() { // from class: com.expedia.bookings.sdui.navigation.d
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TripsRouterImpl.navigateToTripsView$lambda$6((C33727e0) obj);
            }
        }) : null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit navigateToTripsView$lambda$6(C33727e0 navOptions) {
        Intrinsics.checkNotNullParameter(navOptions, "$this$navOptions");
        navOptions.m100082a(new Function1() { // from class: com.expedia.bookings.sdui.navigation.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TripsRouterImpl.navigateToTripsView$lambda$6$lambda$5((C33724d) obj);
            }
        });
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit navigateToTripsView$lambda$6$lambda$5(C33724d anim) {
        Intrinsics.checkNotNullParameter(anim, "$this$anim");
        anim.m100057e(C10001R.anim.app_shell_slide_in_right);
        anim.m100058f(C10001R.anim.app_shell_slide_out_left);
        anim.m100059g(C10001R.anim.app_shell_slide_in_left);
        anim.m100060h(C10001R.anim.app_shell_slide_out_right);
        return Unit.f159932a;
    }

    private final void safeNavigate(C33747p c33747p, InterfaceC33754w interfaceC33754w) {
        C33732h c33732hM100392q;
        C33752u c33752uM100252C = c33747p.m100252C();
        if (c33752uM100252C == null || (c33732hM100392q = c33752uM100252C.m100392q(interfaceC33754w.getActionId())) == null) {
            return;
        }
        C33755x c33755x = c33752uM100252C instanceof C33755x ? c33752uM100252C : null;
        C33755x c33755x2 = c33755x != null ? c33755x : c33752uM100252C.getCom.expediagroup.ui.platform.mojo.protocol.model.LocalState.JSON_PROPERTY_PARENT java.lang.String();
        if (c33732hM100392q.getDestinationId() != 0) {
            if ((c33755x2 != null ? c33755x2.m100410M(c33732hM100392q.getDestinationId()) : null) != null) {
                c33747p.m100277Y(interfaceC33754w);
            }
        }
    }

    private final int viewId(TripsViewArgs tripsViewArgs) {
        return tripsViewArgs instanceof TripsViewArgs.Invite ? this.testEvaluator.isVariant(TnLMVTValue.SHAREDUI_TRIP_INVITE_LANDING_ANDROID, true) ? C9867R.id.trips_template_view_fragment_v2 : C9867R.id.trips_fragment : ((tripsViewArgs instanceof TripsViewArgs.Overview) || (tripsViewArgs instanceof TripsViewArgs.ItemDetails) || (tripsViewArgs instanceof TripsViewArgs.RideShare)) ? C9867R.id.trips_template_view_fragment_v2 : tripsViewArgs instanceof TripsViewArgs.TripItineary ? C9867R.id.trips_itineary_fragment : C9867R.id.trips_fragment;
    }

    @Override // com.expedia.bookings.sdui.navigation.TripsRouter
    public void closeBottomMenuIfOpen(@NotNull C33747p navController) {
        Intrinsics.checkNotNullParameter(navController, "navController");
        C33752u c33752uM100252C = navController.m100252C();
        if (c33752uM100252C == null || c33752uM100252C.getId() != C9867R.id.bottom_sheet) {
            return;
        }
        navController.m100281d0();
    }

    @Override // com.expedia.bookings.sdui.navigation.TripsRouter
    public void closeTripsDialogIfOpen(@NotNull C33747p navController) {
        Intrinsics.checkNotNullParameter(navController, "navController");
        C33752u c33752uM100252C = navController.m100252C();
        if (c33752uM100252C != null && c33752uM100252C.getId() == C9867R.id.trips_dialog) {
            navController.m100281d0();
        }
        C33752u c33752uM100252C2 = navController.m100252C();
        if (c33752uM100252C2 == null || c33752uM100252C2.getId() != C9867R.id.loader_dialog) {
            return;
        }
        navController.m100281d0();
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x010e  */
    @Override // com.expedia.bookings.sdui.navigation.TripsRouter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void navigate(@org.jetbrains.annotations.NotNull com.expedia.bookings.androidcommon.navigation.TripsAction r11, @org.jetbrains.annotations.NotNull kotlin.C33747p r12, @org.jetbrains.annotations.NotNull android.content.Context r13, boolean r14) {
        /*
            Method dump skipped, instructions count: 1075
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.sdui.navigation.TripsRouterImpl.navigate(com.expedia.bookings.androidcommon.navigation.TripsAction, i7.p, android.content.Context, boolean):void");
    }
}
