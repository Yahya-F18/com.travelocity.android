package com.expedia.profile.account;

import android.content.Context;
import android.content.Intent;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5625s0;
import com.expedia.account.user.IUserStateManager;
import com.expedia.bookings.androidcommon.featureconfig.SatelliteFeatureConfigManager;
import com.expedia.bookings.androidcommon.navigation.DeepLinkIntentFactory;
import com.expedia.bookings.androidcommon.utils.UriProvider;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.p076di.RAFProviderSource;
import com.expedia.bookings.platformfeatures.featureconfig.BaseFeatureConfigurationInterface;
import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.utils.intent.EGIntentFactory;
import com.expedia.profile.account.AccountNavigationAction;
import com.expedia.profile.affiliates.AffiliatesAccountDashboardActivity;
import com.expedia.profile.avatar.AvatarActivity;
import com.expedia.profile.communicationpref.CommunicationPrefBaseActivity;
import com.expedia.profile.connections.ConnectionsActivity;
import com.expedia.profile.helpfeedback.HelpFeedbackBaseActivity;
import com.expedia.profile.legal.LegalActivity;
import com.expedia.profile.mobilenumberverification.MobileNumberVerificationFragment;
import com.expedia.profile.profilebase.ProfileBasePageActivity;
import com.expedia.profile.rewards.RewardsBasePageActivity;
import com.expedia.profile.settings.SettingsActivity;
import com.expedia.profile.transformer.upComposeElements.CopyrightDataProvider;
import com.expedia.profile.transformer.upComposeElements.IcpInformation;
import com.expedia.profile.webview.WebviewBuilderSource;
import com.google.android.gms.common.Scopes;
import com.google.android.libraries.places.api.model.PlaceTypes;
import java.net.URL;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.C41405k;
import kotlin.text.C41407m;
import kotlin.text.StringsKt;
import md0.mk1;
import org.jetbrains.annotations.NotNull;
import yv1.AbstractC86171a;
import yv1.InterfaceC86173c;

/* compiled from: AccountActionHandlerImpl.kt */
@Metadata(m122959d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u0000 V2\u00020\u0001:\u0001VBi\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010\"\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020!H\u0002¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u001eH\u0002¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u001eH\u0002¢\u0006\u0004\b&\u0010%J\u0017\u0010)\u001a\u00020'2\u0006\u0010(\u001a\u00020'H\u0002¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u001eH\u0002¢\u0006\u0004\b+\u0010%J!\u0010/\u001a\u00020\u001e2\u0006\u0010,\u001a\u00020'2\b\b\u0002\u0010.\u001a\u00020-H\u0002¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020\u001eH\u0002¢\u0006\u0004\b1\u0010%J\u000f\u00102\u001a\u00020\u001eH\u0002¢\u0006\u0004\b2\u0010%J!\u00103\u001a\u00020\u001e2\u0006\u0010(\u001a\u00020'2\b\b\u0002\u0010.\u001a\u00020-H\u0002¢\u0006\u0004\b3\u00100J\u0017\u00104\u001a\u00020\u001e2\u0006\u0010(\u001a\u00020'H\u0002¢\u0006\u0004\b4\u00105J\r\u00106\u001a\u00020\u001e¢\u0006\u0004\b6\u0010%J\u0017\u00108\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u000207H\u0016¢\u0006\u0004\b8\u00109J\r\u0010:\u001a\u00020\u001e¢\u0006\u0004\b:\u0010%R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010;R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010<R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010=R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010>R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010?R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010@R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010AR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010BR\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010CR\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010DR\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010ER\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010FR\u001c\u0010I\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010H0G8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010JR\u001f\u0010L\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010H0K8\u0006¢\u0006\f\n\u0004\bL\u0010M\u001a\u0004\bN\u0010OR\u001d\u0010P\u001a\b\u0012\u0004\u0012\u00020-0G8\u0006¢\u0006\f\n\u0004\bP\u0010J\u001a\u0004\bQ\u0010RR\u001a\u0010S\u001a\b\u0012\u0004\u0012\u00020-0G8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010JR\u0017\u0010U\u001a\b\u0012\u0004\u0012\u00020-0K8F¢\u0006\u0006\u001a\u0004\bT\u0010O¨\u0006W"}, m122960d2 = {"Lcom/expedia/profile/account/AccountActionHandlerImpl;", "Lyv1/c;", "Lcom/expedia/account/user/IUserStateManager;", "userStateManager", "Lcom/expedia/profile/webview/WebviewBuilderSource;", "webViewBuilderProvider", "Lcom/expedia/bookings/platformfeatures/featureconfig/BaseFeatureConfigurationInterface;", SatelliteFeatureConfigManager.PREFS_FILE_NAME, "Lcom/expedia/bookings/server/EndpointProviderInterface;", "endpointProvider", "Lcom/expedia/bookings/utils/intent/EGIntentFactory;", "intentFactory", "Landroid/content/Context;", "context", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "Lcom/expedia/profile/account/DebugActionHandler;", "debugActionHandler", "Lcom/expedia/bookings/di/RAFProviderSource;", "rafProviderSource", "Lcom/expedia/bookings/androidcommon/navigation/DeepLinkIntentFactory;", "deepLinkIntentFactory", "Lcom/expedia/bookings/androidcommon/utils/UriProvider;", "uriProvider", "Lcom/expedia/profile/transformer/upComposeElements/CopyrightDataProvider;", "copyrightDataProvider", "<init>", "(Lcom/expedia/account/user/IUserStateManager;Lcom/expedia/profile/webview/WebviewBuilderSource;Lcom/expedia/bookings/platformfeatures/featureconfig/BaseFeatureConfigurationInterface;Lcom/expedia/bookings/server/EndpointProviderInterface;Lcom/expedia/bookings/utils/intent/EGIntentFactory;Landroid/content/Context;Lcom/expedia/bookings/tnl/TnLEvaluator;Lcom/expedia/profile/account/DebugActionHandler;Lcom/expedia/bookings/di/RAFProviderSource;Lcom/expedia/bookings/androidcommon/navigation/DeepLinkIntentFactory;Lcom/expedia/bookings/androidcommon/utils/UriProvider;Lcom/expedia/profile/transformer/upComposeElements/CopyrightDataProvider;)V", "Lyv1/a$a;", "action", "", "handleDeeplinkAction", "(Lyv1/a$a;)V", "Lyv1/a$c;", "handleRedirectAction", "(Lyv1/a$c;)V", "handleMobileNumberVerificationAction", "()V", "handleRequestPostNotificationsPermissionAction", "", "url", "validate", "(Ljava/lang/String;)Ljava/lang/String;", "logoClick", "path", "", "hideHeader", "webViewClick", "(Ljava/lang/String;Z)V", "signIn", "signOut", "openWebView", "openExternalUrl", "(Ljava/lang/String;)V", "clearNavState", "Lyv1/a;", "handle", "(Lyv1/a;)V", "notificationsPermissionRequestConsumed", "Lcom/expedia/account/user/IUserStateManager;", "Lcom/expedia/profile/webview/WebviewBuilderSource;", "Lcom/expedia/bookings/platformfeatures/featureconfig/BaseFeatureConfigurationInterface;", "Lcom/expedia/bookings/server/EndpointProviderInterface;", "Lcom/expedia/bookings/utils/intent/EGIntentFactory;", "Landroid/content/Context;", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "Lcom/expedia/profile/account/DebugActionHandler;", "Lcom/expedia/bookings/di/RAFProviderSource;", "Lcom/expedia/bookings/androidcommon/navigation/DeepLinkIntentFactory;", "Lcom/expedia/bookings/androidcommon/utils/UriProvider;", "Lcom/expedia/profile/transformer/upComposeElements/CopyrightDataProvider;", "Law3/e0;", "Lcom/expedia/profile/account/AccountNavigationAction;", "_navigationState", "Law3/e0;", "Law3/s0;", "navigationState", "Law3/s0;", "getNavigationState", "()Law3/s0;", "clickStreamDebugState", "getClickStreamDebugState", "()Law3/e0;", "_shouldRequestPostNotificationsPermission", "getShouldRequestPostNotificationsPermission", "shouldRequestPostNotificationsPermission", "Companion", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class AccountActionHandlerImpl implements InterfaceC86173c {

    @Deprecated
    @NotNull
    public static final String affiliateAccount = "account/affiliate";

    @Deprecated
    @NotNull
    public static final String communications = "account/communications";

    @Deprecated
    @NotNull
    public static final String connections = "launch_connections";

    @Deprecated
    @NotNull
    public static final String help_feedback = "account/help";

    @Deprecated
    @NotNull
    public static final String legal = "account/legal";

    @Deprecated
    @NotNull
    public static final String logo = "LogoClick";

    @Deprecated
    @NotNull
    public static final String profile = "account/profile";

    @Deprecated
    @NotNull
    public static final String rewards = "account/rewards";

    @Deprecated
    @NotNull
    public static final String settings = "account/settings";

    @Deprecated
    @NotNull
    public static final String updateAvatarAction = "updateAvatarAction";

    @NotNull
    private final InterfaceC5597e0<AccountNavigationAction> _navigationState;

    @NotNull
    private final InterfaceC5597e0<Boolean> _shouldRequestPostNotificationsPermission;

    @NotNull
    private final InterfaceC5597e0<Boolean> clickStreamDebugState;

    @NotNull
    private final Context context;

    @NotNull
    private final CopyrightDataProvider copyrightDataProvider;

    @NotNull
    private final DebugActionHandler debugActionHandler;

    @NotNull
    private final DeepLinkIntentFactory deepLinkIntentFactory;

    @NotNull
    private final EndpointProviderInterface endpointProvider;

    @NotNull
    private final BaseFeatureConfigurationInterface featureConfig;

    @NotNull
    private final EGIntentFactory intentFactory;

    @NotNull
    private final InterfaceC5625s0<AccountNavigationAction> navigationState;

    @NotNull
    private final RAFProviderSource rafProviderSource;

    @NotNull
    private final TnLEvaluator tnLEvaluator;

    @NotNull
    private final UriProvider uriProvider;

    @NotNull
    private final IUserStateManager userStateManager;

    @NotNull
    private final WebviewBuilderSource webViewBuilderProvider;

    @NotNull
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: AccountActionHandlerImpl.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\n\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/profile/account/AccountActionHandlerImpl$Companion;", "", "<init>", "()V", Scopes.PROFILE, "", "settings", "logo", "rewards", "communications", "help_feedback", "legal", "affiliateAccount", AccountActionHandlerImpl.updateAvatarAction, "connections", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public AccountActionHandlerImpl(@NotNull IUserStateManager userStateManager, @NotNull WebviewBuilderSource webViewBuilderProvider, @NotNull BaseFeatureConfigurationInterface featureConfig, @NotNull EndpointProviderInterface endpointProvider, @NotNull EGIntentFactory intentFactory, @NotNull Context context, @NotNull TnLEvaluator tnLEvaluator, @NotNull DebugActionHandler debugActionHandler, @NotNull RAFProviderSource rafProviderSource, @NotNull DeepLinkIntentFactory deepLinkIntentFactory, @NotNull UriProvider uriProvider, @NotNull CopyrightDataProvider copyrightDataProvider) {
        Intrinsics.checkNotNullParameter(userStateManager, "userStateManager");
        Intrinsics.checkNotNullParameter(webViewBuilderProvider, "webViewBuilderProvider");
        Intrinsics.checkNotNullParameter(featureConfig, "featureConfig");
        Intrinsics.checkNotNullParameter(endpointProvider, "endpointProvider");
        Intrinsics.checkNotNullParameter(intentFactory, "intentFactory");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        Intrinsics.checkNotNullParameter(debugActionHandler, "debugActionHandler");
        Intrinsics.checkNotNullParameter(rafProviderSource, "rafProviderSource");
        Intrinsics.checkNotNullParameter(deepLinkIntentFactory, "deepLinkIntentFactory");
        Intrinsics.checkNotNullParameter(uriProvider, "uriProvider");
        Intrinsics.checkNotNullParameter(copyrightDataProvider, "copyrightDataProvider");
        this.userStateManager = userStateManager;
        this.webViewBuilderProvider = webViewBuilderProvider;
        this.featureConfig = featureConfig;
        this.endpointProvider = endpointProvider;
        this.intentFactory = intentFactory;
        this.context = context;
        this.tnLEvaluator = tnLEvaluator;
        this.debugActionHandler = debugActionHandler;
        this.rafProviderSource = rafProviderSource;
        this.deepLinkIntentFactory = deepLinkIntentFactory;
        this.uriProvider = uriProvider;
        this.copyrightDataProvider = copyrightDataProvider;
        InterfaceC5597e0<AccountNavigationAction> interfaceC5597e0M25784a = C5629u0.m25784a(null);
        this._navigationState = interfaceC5597e0M25784a;
        debugActionHandler.setNavigationStateFlow(interfaceC5597e0M25784a);
        this.navigationState = interfaceC5597e0M25784a;
        this.clickStreamDebugState = debugActionHandler.getClickstreamDebugState();
        this._shouldRequestPostNotificationsPermission = C5629u0.m25784a(Boolean.FALSE);
    }

    private final void handleDeeplinkAction(AbstractC86171a.Deeplink action) {
        this._navigationState.setValue(new AccountNavigationAction.IntentAction(DeepLinkIntentFactory.DefaultImpls.create$default(this.deepLinkIntentFactory, this.context, this.uriProvider.parse(action.getLink()), false, false, false, false, 56, null)));
    }

    private final void handleMobileNumberVerificationAction() {
        this._navigationState.setValue(new AccountNavigationAction.ShowDialog(MobileNumberVerificationFragment.INSTANCE.newInstance(mk1.f195778g), MobileNumberVerificationFragment.TAG));
    }

    private final void handleRedirectAction(AbstractC86171a.Redirect action) {
        if (StringsKt.m130339n0(action.getLink())) {
            return;
        }
        String strValidate = validate(action.getLink());
        if (Intrinsics.m123810e(strValidate, profile)) {
            this._navigationState.setValue(new AccountNavigationAction.IntentAction(this.intentFactory.create(this.context, ProfileBasePageActivity.class)));
            return;
        }
        if (C41405k.m130421z(strValidate, rewards, false, 2, null)) {
            this._navigationState.setValue(new AccountNavigationAction.IntentAction(this.intentFactory.create(this.context, RewardsBasePageActivity.class)));
            return;
        }
        if (Intrinsics.m123810e(strValidate, settings)) {
            this._navigationState.setValue(new AccountNavigationAction.IntentAction(this.intentFactory.create(this.context, SettingsActivity.class)));
            return;
        }
        if (Intrinsics.m123810e(strValidate, communications)) {
            this._navigationState.setValue(new AccountNavigationAction.IntentAction(this.intentFactory.create(this.context, CommunicationPrefBaseActivity.class)));
            return;
        }
        if (Intrinsics.m123810e(strValidate, legal)) {
            this._navigationState.setValue(new AccountNavigationAction.IntentAction(this.intentFactory.create(this.context, LegalActivity.class)));
            return;
        }
        if (C41405k.m130413P(strValidate, help_feedback, false, 2, null) && TnLEvaluator.DefaultImpls.isVariant$default(this.tnLEvaluator, TnLMVTValue.ENABLE_HELP_FEEDBACK_NATIVE, false, 2, null)) {
            this._navigationState.setValue(new AccountNavigationAction.IntentAction(this.intentFactory.create(this.context, HelpFeedbackBaseActivity.class)));
            return;
        }
        if (Intrinsics.m123810e(strValidate, logo)) {
            logoClick();
            return;
        }
        if (Intrinsics.m123810e(strValidate, affiliateAccount)) {
            this._navigationState.setValue(new AccountNavigationAction.IntentAction(this.intentFactory.create(this.context, AffiliatesAccountDashboardActivity.class)));
            return;
        }
        if (Intrinsics.m123810e(strValidate, updateAvatarAction)) {
            this._navigationState.setValue(new AccountNavigationAction.IntentAction(this.intentFactory.create(this.context, AvatarActivity.class)));
            return;
        }
        if (Intrinsics.m123810e(strValidate, connections)) {
            Intent intentCreate = this.intentFactory.create(this.context, ConnectionsActivity.class);
            intentCreate.putExtra(PlaceTypes.ROUTE, "connections");
            this._navigationState.setValue(new AccountNavigationAction.IntentAction(intentCreate));
        } else {
            if (Intrinsics.m123810e(strValidate, "account/connections")) {
                Intent intentCreate2 = this.intentFactory.create(this.context, ConnectionsActivity.class);
                intentCreate2.putExtra(PlaceTypes.ROUTE, "account_connections");
                this._navigationState.setValue(new AccountNavigationAction.IntentAction(intentCreate2));
                return;
            }
            IcpInformation icp = this.copyrightDataProvider.getIcp();
            if (Intrinsics.m123810e(icp != null ? icp.getUrl() : null, action.getLink())) {
                openExternalUrl(action.getLink());
            } else {
                if (this.debugActionHandler.handle(strValidate)) {
                    return;
                }
                webViewClick$default(this, strValidate, false, 2, null);
            }
        }
    }

    private final void handleRequestPostNotificationsPermissionAction() {
        this._shouldRequestPostNotificationsPermission.setValue(Boolean.TRUE);
    }

    private final void logoClick() {
        String copyrightLogoUrl = this.featureConfig.getCopyrightLogoUrl();
        if (copyrightLogoUrl != null) {
            openWebView$default(this, copyrightLogoUrl, false, 2, null);
        }
    }

    private final void openExternalUrl(String url) {
        this._navigationState.setValue(new AccountNavigationAction.IntentAction(this.intentFactory.create(url)));
    }

    private final void openWebView(String url, boolean hideHeader) {
        this._navigationState.setValue(new AccountNavigationAction.IntentAction(WebviewBuilderSource.DefaultImpls.provide$default(this.webViewBuilderProvider, url, hideHeader, false, null, null, 28, null)));
    }

    public static /* synthetic */ void openWebView$default(AccountActionHandlerImpl accountActionHandlerImpl, String str, boolean z14, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            z14 = false;
        }
        accountActionHandlerImpl.openWebView(str, z14);
    }

    private final void signIn() {
        this._navigationState.setValue(AccountNavigationAction.SignIn.INSTANCE);
    }

    private final void signOut() {
        this.userStateManager.signOut("AccountActionHandlerImpl signOut");
        this._navigationState.setValue(AccountNavigationAction.SignOut.INSTANCE);
        this.rafProviderSource.clearScenarioPref();
    }

    private final String validate(String url) {
        try {
            url = new URL(url).getPath();
        } catch (Exception unused) {
        }
        Intrinsics.m123812g(url);
        return StringsKt.m130308X0(url, '/', false, 2, null) ? C41407m.m130422A1(url, 1) : url;
    }

    private final void webViewClick(String path, boolean hideHeader) {
        openWebView(this.endpointProvider.getE3EndpointUrl() + path, hideHeader);
    }

    public static /* synthetic */ void webViewClick$default(AccountActionHandlerImpl accountActionHandlerImpl, String str, boolean z14, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            z14 = true;
        }
        accountActionHandlerImpl.webViewClick(str, z14);
    }

    public final void clearNavState() {
        this._navigationState.setValue(null);
    }

    @NotNull
    public final InterfaceC5597e0<Boolean> getClickStreamDebugState() {
        return this.clickStreamDebugState;
    }

    @NotNull
    public final InterfaceC5625s0<AccountNavigationAction> getNavigationState() {
        return this.navigationState;
    }

    @NotNull
    public final InterfaceC5625s0<Boolean> getShouldRequestPostNotificationsPermission() {
        return this._shouldRequestPostNotificationsPermission;
    }

    @Override // yv1.InterfaceC86173c
    public void handle(@NotNull AbstractC86171a action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (action instanceof AbstractC86171a.SignIn) {
            signIn();
            return;
        }
        if (action instanceof AbstractC86171a.SignOut) {
            signOut();
            return;
        }
        if (action instanceof AbstractC86171a.Redirect) {
            handleRedirectAction((AbstractC86171a.Redirect) action);
            return;
        }
        if (action instanceof AbstractC86171a.Deeplink) {
            handleDeeplinkAction((AbstractC86171a.Deeplink) action);
        } else if (Intrinsics.m123810e(action, AbstractC86171a.d.f355485a)) {
            handleRequestPostNotificationsPermissionAction();
        } else if (Intrinsics.m123810e(action, AbstractC86171a.b.f355483a)) {
            handleMobileNumberVerificationAction();
        }
    }

    public final void notificationsPermissionRequestConsumed() {
        this._shouldRequestPostNotificationsPermission.setValue(Boolean.FALSE);
    }
}
