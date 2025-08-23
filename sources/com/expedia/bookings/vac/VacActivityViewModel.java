package com.expedia.bookings.vac;

import android.content.Context;
import androidx.view.AbstractC4086d1;
import androidx.view.AbstractC4088e0;
import androidx.view.C4103j0;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import com.expedia.bookings.androidcommon.action.NavigateToTripOverviewAction;
import com.expedia.bookings.androidcommon.navigation.TripsAction;
import com.expedia.bookings.androidcommon.navigation.TripsViewArgs;
import com.expedia.bookings.androidcommon.uilistitem.AIAgentType;
import com.expedia.bookings.androidcommon.utils.Event;
import com.expedia.bookings.data.sdui.SDUIAnalytics;
import com.expedia.bookings.data.sdui.SDUIClickstreamAnalytics;
import com.expedia.bookings.data.sdui.SDUIEventType;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.deeplink.ChatGPTDeepLink;
import com.expedia.bookings.platformfeatures.pos.IPOSInfoProvider;
import com.expedia.bookings.server.EndPoint;
import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.bookings.storefront.trips.NavigateToTripsScreenHandler;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.utils.navigation.BaseNavUtils;
import com.expedia.bookings.vac.VacUiState;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.C41405k;
import kotlin.text.StringsKt;
import ma.AbstractC46506w0;
import md0.ConversationContextInput;
import md0.VirtualAgentControlAttributeInput;
import md0.d50;
import md0.g50;
import md0.zy4;
import org.jetbrains.annotations.NotNull;
import vx2.ChatConfigs;
import vx2.ChatOptions;

/* compiled from: VacActivityViewModel.kt */
@Metadata(m122959d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0011\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\u000b\u001a\u0004\u0018\u00010\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J;\u0010\u001e\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u001a\u001a\u00020\t2\b\b\u0002\u0010\u001c\u001a\u00020\u001b2\b\b\u0002\u0010\u001d\u001a\u00020\u001b¢\u0006\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010 \u001a\u0004\b!\u0010\"R\"\u0010$\u001a\u00020#8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\"\u0010+\u001a\u00020*8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\u0014\u00101\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u001e\u00105\u001a\n\u0012\u0004\u0012\u000204\u0018\u0001038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R \u0010:\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020908078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R#\u0010=\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u000209080<8\u0006¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@R\"\u0010B\u001a\u0010\u0012\f\u0012\n A*\u0004\u0018\u00010\u001b0\u001b078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010;R\u001d\u0010C\u001a\b\u0012\u0004\u0012\u00020\u001b0<8\u0006¢\u0006\f\n\u0004\bC\u0010>\u001a\u0004\bD\u0010@R\u0019\u0010G\u001a\n\u0012\u0004\u0012\u000204\u0018\u0001038F¢\u0006\u0006\u001a\u0004\bE\u0010F¨\u0006H"}, m122960d2 = {"Lcom/expedia/bookings/vac/VacActivityViewModel;", "Landroidx/lifecycle/d1;", "Lcom/expedia/bookings/server/EndpointProviderInterface;", "endpointProviderInterface", "<init>", "(Lcom/expedia/bookings/server/EndpointProviderInterface;)V", "Lmd0/g50;", "romieEnabled", "()Lmd0/g50;", "", "aiAgent", "getConversationType", "(Ljava/lang/String;)Lmd0/g50;", "Lcom/expedia/bookings/deeplink/ChatGPTDeepLink;", "chatGPTDeepLink", "", "setUiState", "(Lcom/expedia/bookings/deeplink/ChatGPTDeepLink;)V", "", "t", "onError", "(Ljava/lang/Throwable;)V", "Lcom/expedia/bookings/storefront/trips/NavigateToTripsScreenHandler;", "tripsActionHandler", "Landroid/content/Context;", "context", "tripId", "", "landBackToChat", "launchedOutNavGraph", "deepLinkToTripsIfTripCreated", "(Lcom/expedia/bookings/storefront/trips/NavigateToTripsScreenHandler;Landroid/content/Context;Ljava/lang/String;ZZ)V", "Lcom/expedia/bookings/server/EndpointProviderInterface;", "getEndpointProviderInterface", "()Lcom/expedia/bookings/server/EndpointProviderInterface;", "Lcom/expedia/bookings/platformfeatures/pos/IPOSInfoProvider;", "posInfoProvider", "Lcom/expedia/bookings/platformfeatures/pos/IPOSInfoProvider;", "getPosInfoProvider", "()Lcom/expedia/bookings/platformfeatures/pos/IPOSInfoProvider;", "setPosInfoProvider", "(Lcom/expedia/bookings/platformfeatures/pos/IPOSInfoProvider;)V", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnlEvaluator", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "getTnlEvaluator", "()Lcom/expedia/bookings/tnl/TnLEvaluator;", "setTnlEvaluator", "(Lcom/expedia/bookings/tnl/TnLEvaluator;)V", "coid", "Ljava/lang/String;", "Law3/e0;", "Lcom/expedia/bookings/vac/VacUiState;", "_uiState", "Law3/e0;", "Landroidx/lifecycle/j0;", "Lcom/expedia/bookings/androidcommon/utils/Event;", "Lcom/expedia/bookings/androidcommon/navigation/TripsAction;", "_singletonNavigateToTrips", "Landroidx/lifecycle/j0;", "Landroidx/lifecycle/e0;", "singletonNavigateToTrips", "Landroidx/lifecycle/e0;", "getSingletonNavigateToTrips", "()Landroidx/lifecycle/e0;", "kotlin.jvm.PlatformType", "_dismissVacActivity", "dismissVacActivity", "getDismissVacActivity", "getUiState", "()Law3/e0;", "uiState", "vac_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class VacActivityViewModel extends AbstractC4086d1 {
    public static final int $stable = 8;

    @NotNull
    private final C4103j0<Boolean> _dismissVacActivity;

    @NotNull
    private final C4103j0<Event<TripsAction>> _singletonNavigateToTrips;
    private InterfaceC5597e0<VacUiState> _uiState;

    @NotNull
    private final String coid;

    @NotNull
    private final AbstractC4088e0<Boolean> dismissVacActivity;

    @NotNull
    private final EndpointProviderInterface endpointProviderInterface;
    public IPOSInfoProvider posInfoProvider;

    @NotNull
    private final AbstractC4088e0<Event<TripsAction>> singletonNavigateToTrips;
    public TnLEvaluator tnlEvaluator;

    public VacActivityViewModel(@NotNull EndpointProviderInterface endpointProviderInterface) {
        Intrinsics.checkNotNullParameter(endpointProviderInterface, "endpointProviderInterface");
        this.endpointProviderInterface = endpointProviderInterface;
        this.coid = endpointProviderInterface.getEndPoint() == EndPoint.PRODUCTION ? VacConfigsKt.CHATGPT_CONVERSATION_PLATFORM_PROD_COID : VacConfigsKt.CHATGPT_CONVERSATION_PLATFORM_DEMO_COID;
        C4103j0<Event<TripsAction>> c4103j0 = new C4103j0<>();
        this._singletonNavigateToTrips = c4103j0;
        this.singletonNavigateToTrips = c4103j0;
        C4103j0<Boolean> c4103j02 = new C4103j0<>(Boolean.FALSE);
        this._dismissVacActivity = c4103j02;
        this.dismissVacActivity = c4103j02;
    }

    public static /* synthetic */ void deepLinkToTripsIfTripCreated$default(VacActivityViewModel vacActivityViewModel, NavigateToTripsScreenHandler navigateToTripsScreenHandler, Context context, String str, boolean z14, boolean z15, int i14, Object obj) {
        if ((i14 & 4) != 0) {
            str = "";
        }
        vacActivityViewModel.deepLinkToTripsIfTripCreated(navigateToTripsScreenHandler, context, str, (i14 & 8) != 0 ? false : z14, (i14 & 16) != 0 ? false : z15);
    }

    private final g50 getConversationType(String aiAgent) {
        if (C41405k.m130399B(aiAgent, AIAgentType.AI_AGENT.toString(), false, 2, null)) {
            return g50.f191500l;
        }
        if (C41405k.m130399B(aiAgent, AIAgentType.ROMIE.toString(), false, 2, null)) {
            return romieEnabled();
        }
        return null;
    }

    private final g50 romieEnabled() {
        getTnlEvaluator().evaluateAndLog(TnLMVTValue.ROMIE_EXPERIENCE_AA_TEST.getExperimentId());
        if (TnLEvaluator.DefaultImpls.isVariant$default(getTnlEvaluator(), TnLMVTValue.ROMIE_BANNER_VARIANTS, false, 2, null)) {
            TnLEvaluator tnlEvaluator = getTnlEvaluator();
            TnLMVTValue tnLMVTValue = TnLMVTValue.ROMIE_V1_EXPERIMENTAL;
            if (TnLEvaluator.DefaultImpls.isVariantOne$default(tnlEvaluator, tnLMVTValue, false, 2, null)) {
                return g50.f191500l;
            }
            if (TnLEvaluator.DefaultImpls.isVariantTwo$default(getTnlEvaluator(), tnLMVTValue, false, 2, null)) {
                return g50.f191501m;
            }
        }
        return null;
    }

    public final void deepLinkToTripsIfTripCreated(@NotNull NavigateToTripsScreenHandler tripsActionHandler, @NotNull Context context, @NotNull String tripId, boolean landBackToChat, boolean launchedOutNavGraph) {
        Intrinsics.checkNotNullParameter(tripsActionHandler, "tripsActionHandler");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(tripId, "tripId");
        if (StringsKt.m130339n0(tripId)) {
            this._dismissVacActivity.mo18675p(Boolean.TRUE);
            return;
        }
        if (landBackToChat) {
            boolean z14 = false;
            zy4 zy4Var = null;
            this._singletonNavigateToTrips.mo18675p(new Event<>(new TripsAction.TripsViewAction(new TripsViewArgs.Overview(tripId, (String) null, (List) null, false, (Map) null, 30, (DefaultConstructorMarker) null), C41063f.m123527n(), z14, zy4Var, 12, (DefaultConstructorMarker) null)));
            return;
        }
        NavigateToTripOverviewAction navigateToTripOverviewAction = new NavigateToTripOverviewAction(tripId, new SDUIAnalytics("", "", (SDUIEventType) null, (String) null, (List) null, (SDUIClickstreamAnalytics) null, 60, (DefaultConstructorMarker) null));
        if (launchedOutNavGraph) {
            BaseNavUtils.sendKillActivityBroadcast(context);
        }
        tripsActionHandler.handleTripsAction(navigateToTripOverviewAction, context);
        this._dismissVacActivity.mo18675p(Boolean.TRUE);
    }

    @NotNull
    public final AbstractC4088e0<Boolean> getDismissVacActivity() {
        return this.dismissVacActivity;
    }

    @NotNull
    public final EndpointProviderInterface getEndpointProviderInterface() {
        return this.endpointProviderInterface;
    }

    @NotNull
    public final IPOSInfoProvider getPosInfoProvider() {
        IPOSInfoProvider iPOSInfoProvider = this.posInfoProvider;
        if (iPOSInfoProvider != null) {
            return iPOSInfoProvider;
        }
        Intrinsics.m123828w("posInfoProvider");
        return null;
    }

    @NotNull
    public final AbstractC4088e0<Event<TripsAction>> getSingletonNavigateToTrips() {
        return this.singletonNavigateToTrips;
    }

    @NotNull
    public final TnLEvaluator getTnlEvaluator() {
        TnLEvaluator tnLEvaluator = this.tnlEvaluator;
        if (tnLEvaluator != null) {
            return tnLEvaluator;
        }
        Intrinsics.m123828w("tnlEvaluator");
        return null;
    }

    public final InterfaceC5597e0<VacUiState> getUiState() {
        return this._uiState;
    }

    public final void onError(@NotNull Throwable t14) {
        Intrinsics.checkNotNullParameter(t14, "t");
        this._uiState = C5629u0.m25784a(VacUiState.Error.INSTANCE);
    }

    public final void setPosInfoProvider(@NotNull IPOSInfoProvider iPOSInfoProvider) {
        Intrinsics.checkNotNullParameter(iPOSInfoProvider, "<set-?>");
        this.posInfoProvider = iPOSInfoProvider;
    }

    public final void setTnlEvaluator(@NotNull TnLEvaluator tnLEvaluator) {
        Intrinsics.checkNotNullParameter(tnLEvaluator, "<set-?>");
        this.tnlEvaluator = tnLEvaluator;
    }

    public final void setUiState(ChatGPTDeepLink chatGPTDeepLink) {
        String initialPrompt;
        String tripId;
        String conversationId;
        g50 conversationType = getConversationType(chatGPTDeepLink != null ? chatGPTDeepLink.getAiAgentType() : null);
        if (conversationType == null) {
            conversationType = romieEnabled();
        }
        if (conversationType == null) {
            this._uiState = C5629u0.m25784a(VacUiState.Error.INSTANCE);
            return;
        }
        String str = this.coid;
        if (chatGPTDeepLink == null || (initialPrompt = chatGPTDeepLink.getInitialPrompt()) == null) {
            initialPrompt = "";
        }
        if (chatGPTDeepLink == null || (tripId = chatGPTDeepLink.getTripId()) == null) {
            tripId = "";
        }
        if (chatGPTDeepLink == null || (conversationId = chatGPTDeepLink.getConversationId()) == null) {
            conversationId = "";
        }
        ChatConfigs c78509e = new ChatConfigs(str, "", initialPrompt, tripId, conversationId);
        AbstractC46506w0.Companion bVar = AbstractC46506w0.INSTANCE;
        this._uiState = C5629u0.m25784a(new VacUiState.Chat(c78509e, new ChatOptions(new ConversationContextInput(bVar.m146517a(), null, bVar.m146518b(chatGPTDeepLink != null ? chatGPTDeepLink.getConversationId() : null), bVar.m146518b(conversationType), null, bVar.m146517a(), null, 82, null), d50.f189635g, false, C41062e.m123518e(new VirtualAgentControlAttributeInput("siteId", String.valueOf(getPosInfoProvider().getSiteId()))), null, chatGPTDeepLink != null ? chatGPTDeepLink.getPageName() : null, null, 84, null)));
    }
}
