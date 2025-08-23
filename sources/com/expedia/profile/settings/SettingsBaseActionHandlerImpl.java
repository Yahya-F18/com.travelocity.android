package com.expedia.profile.settings;

import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import com.expedia.bookings.androidcommon.Clearable;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.profile.C17494R;
import com.expedia.profile.common.NavEvent;
import com.expedia.profile.common.NoHistoryBuilder;
import com.expedia.profile.common.UniversalProfileDefaultRouteHandler;
import com.expedia.profile.common.UrlPathProvider;
import com.expedia.profile.legal.actionhandler.LegalLinksRouteHandler;
import com.expedia.profile.mobilenumberverification.MobileNumberVerificationFragment;
import com.expedia.profile.webview.WebviewBuilderSource;
import com.google.android.libraries.places.api.model.PlaceTypes;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.C41405k;
import md0.mk1;
import org.jetbrains.annotations.NotNull;
import rw1.InterfaceC66098b0;
import rw1.InterfaceC66100c0;

/* compiled from: SettingsBaseActionHandlerImpl.kt */
@Metadata(m122959d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 32\u00020\u0001:\u00013BA\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J!\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00122\b\b\u0002\u0010\u0018\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010 R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010!R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\"R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010#R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010$R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010%R\u001d\u0010(\u001a\b\u0012\u0004\u0012\u00020'0&8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u001d\u0010,\u001a\b\u0012\u0004\u0012\u00020'0&8\u0006¢\u0006\f\n\u0004\b,\u0010)\u001a\u0004\b-\u0010+R\u001d\u0010.\u001a\b\u0012\u0004\u0012\u00020'0&8\u0006¢\u0006\f\n\u0004\b.\u0010)\u001a\u0004\b/\u0010+R\u001f\u00101\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001000&8\u0006¢\u0006\f\n\u0004\b1\u0010)\u001a\u0004\b2\u0010+¨\u00064"}, m122960d2 = {"Lcom/expedia/profile/settings/SettingsBaseActionHandlerImpl;", "Lrw1/c0;", "Lcom/expedia/profile/webview/WebviewBuilderSource;", "webviewBuilderSource", "Lcom/expedia/bookings/server/EndpointProviderInterface;", "endPointProvider", "Lcom/expedia/bookings/androidcommon/Clearable;", "clearable", "Lcom/expedia/profile/common/NoHistoryBuilder;", "noHistoryBuilder", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "Lcom/expedia/profile/legal/actionhandler/LegalLinksRouteHandler;", "legalLinksRouteHandler", "Lcom/expedia/profile/common/UniversalProfileDefaultRouteHandler;", "defaultRouteHandler", "<init>", "(Lcom/expedia/profile/webview/WebviewBuilderSource;Lcom/expedia/bookings/server/EndpointProviderInterface;Lcom/expedia/bookings/androidcommon/Clearable;Lcom/expedia/profile/common/NoHistoryBuilder;Lcom/expedia/bookings/tnl/TnLEvaluator;Lcom/expedia/profile/legal/actionhandler/LegalLinksRouteHandler;Lcom/expedia/profile/common/UniversalProfileDefaultRouteHandler;)V", "", PlaceTypes.ROUTE, "", "handleRoute", "(Ljava/lang/String;)V", "url", "trackingName", "postWebviewIntent", "(Ljava/lang/String;Ljava/lang/String;)V", "Lrw1/b0;", "action", "handle", "(Lrw1/b0;)V", "Lcom/expedia/profile/webview/WebviewBuilderSource;", "Lcom/expedia/bookings/server/EndpointProviderInterface;", "Lcom/expedia/bookings/androidcommon/Clearable;", "Lcom/expedia/profile/common/NoHistoryBuilder;", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "Lcom/expedia/profile/legal/actionhandler/LegalLinksRouteHandler;", "Lcom/expedia/profile/common/UniversalProfileDefaultRouteHandler;", "Law3/e0;", "", "countrySelectFlow", "Law3/e0;", "getCountrySelectFlow", "()Law3/e0;", "languageSelectFlow", "getLanguageSelectFlow", "themeDialogState", "getThemeDialogState", "Lcom/expedia/profile/common/NavEvent;", "navState", "getNavState", "Companion", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class SettingsBaseActionHandlerImpl implements InterfaceC66100c0 {

    @Deprecated
    @NotNull
    public static final String COUNTRY = "COUNTRY";

    @Deprecated
    @NotNull
    public static final String CURRENCY = "CURRENCY";

    @Deprecated
    @NotNull
    public static final String ClEAR_SEARCH_AND_SAVED_DATA = "/clearSearchAndData";

    @Deprecated
    @NotNull
    public static final String DELETE_ACCOUNT = "/user/delete";

    @Deprecated
    @NotNull
    public static final String DELETE_ACCOUNT_WEB_VIEW_TRACKING_NAME = "DeleteAccount";

    @Deprecated
    @NotNull
    public static final String DISPLAY_APPEARANCE = "DISPLAY_APPEARANCE";

    @Deprecated
    @NotNull
    public static final String LANGUAGE = "LANGUAGE";

    @NotNull
    private final Clearable clearable;

    @NotNull
    private final InterfaceC5597e0<Boolean> countrySelectFlow;

    @NotNull
    private final UniversalProfileDefaultRouteHandler defaultRouteHandler;

    @NotNull
    private final EndpointProviderInterface endPointProvider;

    @NotNull
    private final InterfaceC5597e0<Boolean> languageSelectFlow;

    @NotNull
    private final LegalLinksRouteHandler legalLinksRouteHandler;

    @NotNull
    private final InterfaceC5597e0<NavEvent> navState;

    @NotNull
    private final NoHistoryBuilder noHistoryBuilder;

    @NotNull
    private final InterfaceC5597e0<Boolean> themeDialogState;

    @NotNull
    private final TnLEvaluator tnLEvaluator;

    @NotNull
    private final WebviewBuilderSource webviewBuilderSource;

    @NotNull
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: SettingsBaseActionHandlerImpl.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\f"}, m122960d2 = {"Lcom/expedia/profile/settings/SettingsBaseActionHandlerImpl$Companion;", "", "<init>", "()V", SettingsBaseActionHandlerImpl.COUNTRY, "", SettingsBaseActionHandlerImpl.LANGUAGE, SettingsBaseActionHandlerImpl.CURRENCY, SettingsBaseActionHandlerImpl.DISPLAY_APPEARANCE, "ClEAR_SEARCH_AND_SAVED_DATA", "DELETE_ACCOUNT", "DELETE_ACCOUNT_WEB_VIEW_TRACKING_NAME", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public SettingsBaseActionHandlerImpl(@NotNull WebviewBuilderSource webviewBuilderSource, @NotNull EndpointProviderInterface endPointProvider, @NotNull Clearable clearable, @NotNull NoHistoryBuilder noHistoryBuilder, @NotNull TnLEvaluator tnLEvaluator, @NotNull LegalLinksRouteHandler legalLinksRouteHandler, @NotNull UniversalProfileDefaultRouteHandler defaultRouteHandler) {
        Intrinsics.checkNotNullParameter(webviewBuilderSource, "webviewBuilderSource");
        Intrinsics.checkNotNullParameter(endPointProvider, "endPointProvider");
        Intrinsics.checkNotNullParameter(clearable, "clearable");
        Intrinsics.checkNotNullParameter(noHistoryBuilder, "noHistoryBuilder");
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        Intrinsics.checkNotNullParameter(legalLinksRouteHandler, "legalLinksRouteHandler");
        Intrinsics.checkNotNullParameter(defaultRouteHandler, "defaultRouteHandler");
        this.webviewBuilderSource = webviewBuilderSource;
        this.endPointProvider = endPointProvider;
        this.clearable = clearable;
        this.noHistoryBuilder = noHistoryBuilder;
        this.tnLEvaluator = tnLEvaluator;
        this.legalLinksRouteHandler = legalLinksRouteHandler;
        this.defaultRouteHandler = defaultRouteHandler;
        Boolean bool = Boolean.FALSE;
        this.countrySelectFlow = C5629u0.m25784a(bool);
        this.languageSelectFlow = C5629u0.m25784a(bool);
        this.themeDialogState = C5629u0.m25784a(bool);
        this.navState = C5629u0.m25784a(null);
    }

    private final void handleRoute(String route) {
        if (C41405k.m130413P(route, COUNTRY, false, 2, null)) {
            this.countrySelectFlow.setValue(Boolean.TRUE);
            return;
        }
        if (C41405k.m130413P(route, LANGUAGE, false, 2, null)) {
            this.languageSelectFlow.setValue(Boolean.TRUE);
            return;
        }
        if (C41405k.m130413P(route, CURRENCY, false, 2, null)) {
            return;
        }
        if (C41405k.m130413P(route, DISPLAY_APPEARANCE, false, 2, null)) {
            this.themeDialogState.setValue(Boolean.TRUE);
            return;
        }
        if (C41405k.m130413P(route, DELETE_ACCOUNT, false, 2, null)) {
            if (TnLEvaluator.DefaultImpls.isVariant$default(this.tnLEvaluator, TnLMVTValue.UNIVERSAL_PROFILE_DELETE_ACCOUNT_ANDROID_WEBVIEW, false, 2, null)) {
                postWebviewIntent(this.endPointProvider.getE3EndpointUrlWithPath(UrlPathProvider.INSTANCE.getPath(route)), DELETE_ACCOUNT_WEB_VIEW_TRACKING_NAME);
                return;
            } else {
                this.navState.setValue(new NavEvent.NavById(C17494R.id.action_settingsFragment_to_deleteAccountFragment, null, null, 6, null));
                return;
            }
        }
        if (C41405k.m130413P(route, ClEAR_SEARCH_AND_SAVED_DATA, false, 2, null)) {
            this.clearable.clear();
            return;
        }
        InterfaceC5597e0<NavEvent> interfaceC5597e0 = this.navState;
        NavEvent navEvent = this.legalLinksRouteHandler.getNavEvent(route);
        if (navEvent == null) {
            navEvent = this.defaultRouteHandler.getNavEvent(route);
        }
        interfaceC5597e0.setValue(navEvent);
    }

    private final void postWebviewIntent(String url, String trackingName) {
        this.navState.setValue(new NavEvent.NavByIntent(WebviewBuilderSource.DefaultImpls.provide$default(this.webviewBuilderSource, url, true, false, null, trackingName, 12, null)));
    }

    public static /* synthetic */ void postWebviewIntent$default(SettingsBaseActionHandlerImpl settingsBaseActionHandlerImpl, String str, String str2, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            str2 = "";
        }
        settingsBaseActionHandlerImpl.postWebviewIntent(str, str2);
    }

    @NotNull
    public final InterfaceC5597e0<Boolean> getCountrySelectFlow() {
        return this.countrySelectFlow;
    }

    @NotNull
    public final InterfaceC5597e0<Boolean> getLanguageSelectFlow() {
        return this.languageSelectFlow;
    }

    @NotNull
    public final InterfaceC5597e0<NavEvent> getNavState() {
        return this.navState;
    }

    @NotNull
    public final InterfaceC5597e0<Boolean> getThemeDialogState() {
        return this.themeDialogState;
    }

    @Override // rw1.InterfaceC66100c0
    public void handle(@NotNull InterfaceC66098b0 action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (Intrinsics.m123810e(action, InterfaceC66098b0.a.f265454a)) {
            this.navState.setValue(NavEvent.Back.INSTANCE);
            return;
        }
        if (action instanceof InterfaceC66098b0.Redirect) {
            handleRoute(((InterfaceC66098b0.Redirect) action).getRoute());
            return;
        }
        if (Intrinsics.m123810e(action, InterfaceC66098b0.d.f265457a)) {
            this.navState.setValue(new NavEvent.NavById(C17494R.id.action_settingsFragment_to_signInActivity, this.noHistoryBuilder.createBundle(), null, 4, null));
        } else if (action instanceof InterfaceC66098b0.b) {
            this.navState.setValue(new NavEvent.ShowDialog(MobileNumberVerificationFragment.INSTANCE.newInstance(mk1.f195779h), MobileNumberVerificationFragment.TAG));
        }
    }
}
