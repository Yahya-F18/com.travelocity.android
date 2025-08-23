package com.expedia.profile.helpfeedback.actionhandler;

import android.content.Intent;
import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.profile.utils.UrlUtil;
import com.expedia.profile.webview.WebviewBuilderSource;
import com.google.android.libraries.places.api.model.PlaceTypes;
import kotlin.C33747p;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import l72.InterfaceC43219h;
import org.jetbrains.annotations.NotNull;

/* compiled from: HelpCenterExpediaActionHandler.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0015R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0016R$\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR*\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u001e8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R0\u0010'\u001a\u0010\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020\f\u0018\u00010%8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,¨\u0006-"}, m122960d2 = {"Lcom/expedia/profile/helpfeedback/actionhandler/HelpCenterExpediaActionHandlerImpl;", "Lcom/expedia/profile/helpfeedback/actionhandler/HelpCenterExpediaActionHandler;", "Lcom/expedia/profile/utils/UrlUtil;", "urlUtil", "Lcom/expedia/bookings/server/EndpointProviderInterface;", "endPointProvider", "Lcom/expedia/profile/webview/WebviewBuilderSource;", "webViewBuilderSource", "<init>", "(Lcom/expedia/profile/utils/UrlUtil;Lcom/expedia/bookings/server/EndpointProviderInterface;Lcom/expedia/profile/webview/WebviewBuilderSource;)V", "", PlaceTypes.ROUTE, "", "handleRoute", "(Ljava/lang/String;)V", "openWebView", "Ll72/h;", "action", "handle", "(Ll72/h;)V", "Lcom/expedia/profile/utils/UrlUtil;", "Lcom/expedia/bookings/server/EndpointProviderInterface;", "Lcom/expedia/profile/webview/WebviewBuilderSource;", "Li7/p;", "navController", "Li7/p;", "getNavController", "()Li7/p;", "setNavController", "(Li7/p;)V", "Lkotlin/Function0;", "backCallback", "Lkotlin/jvm/functions/Function0;", "getBackCallback", "()Lkotlin/jvm/functions/Function0;", "setBackCallback", "(Lkotlin/jvm/functions/Function0;)V", "Lkotlin/Function1;", "Landroid/content/Intent;", "openIntent", "Lkotlin/jvm/functions/Function1;", "getOpenIntent", "()Lkotlin/jvm/functions/Function1;", "setOpenIntent", "(Lkotlin/jvm/functions/Function1;)V", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class HelpCenterExpediaActionHandlerImpl implements HelpCenterExpediaActionHandler {
    public static final int $stable = 8;
    private Function0<Unit> backCallback;

    @NotNull
    private final EndpointProviderInterface endPointProvider;
    private C33747p navController;
    private Function1<? super Intent, Unit> openIntent;

    @NotNull
    private final UrlUtil urlUtil;

    @NotNull
    private final WebviewBuilderSource webViewBuilderSource;

    public HelpCenterExpediaActionHandlerImpl(@NotNull UrlUtil urlUtil, @NotNull EndpointProviderInterface endPointProvider, @NotNull WebviewBuilderSource webViewBuilderSource) {
        Intrinsics.checkNotNullParameter(urlUtil, "urlUtil");
        Intrinsics.checkNotNullParameter(endPointProvider, "endPointProvider");
        Intrinsics.checkNotNullParameter(webViewBuilderSource, "webViewBuilderSource");
        this.urlUtil = urlUtil;
        this.endPointProvider = endPointProvider;
        this.webViewBuilderSource = webViewBuilderSource;
    }

    private final void handleRoute(String route) {
        if (getNavController() == null || route == null) {
            return;
        }
        openWebView(route);
    }

    private final void openWebView(String route) {
        if (!this.urlUtil.isNetworkUrl(route)) {
            route = this.endPointProvider.getE3EndpointUrlWithPath(route);
        }
        Intent intentProvide$default = WebviewBuilderSource.DefaultImpls.provide$default(this.webViewBuilderSource, route, false, true, null, null, 26, null);
        Function1<Intent, Unit> openIntent = getOpenIntent();
        if (openIntent != null) {
            openIntent.invoke(intentProvide$default);
        }
    }

    @Override // com.expedia.profile.helpfeedback.actionhandler.HelpCenterExpediaActionHandler
    public Function0<Unit> getBackCallback() {
        return this.backCallback;
    }

    @Override // com.expedia.profile.helpfeedback.actionhandler.HelpCenterExpediaActionHandler
    public C33747p getNavController() {
        return this.navController;
    }

    @Override // com.expedia.profile.helpfeedback.actionhandler.HelpCenterExpediaActionHandler
    public Function1<Intent, Unit> getOpenIntent() {
        return this.openIntent;
    }

    @Override // com.expedia.profile.helpfeedback.actionhandler.HelpCenterExpediaActionHandler, l72.InterfaceC43220i
    public void handle(@NotNull InterfaceC43219h action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (!Intrinsics.m123810e(action, InterfaceC43219h.a.f172788a)) {
            if (action instanceof InterfaceC43219h.Redirect) {
                handleRoute(((InterfaceC43219h.Redirect) action).getRoute());
            }
        } else {
            Function0<Unit> backCallback = getBackCallback();
            if (backCallback != null) {
                backCallback.invoke();
            }
        }
    }

    @Override // com.expedia.profile.helpfeedback.actionhandler.HelpCenterExpediaActionHandler
    public void setBackCallback(Function0<Unit> function0) {
        this.backCallback = function0;
    }

    @Override // com.expedia.profile.helpfeedback.actionhandler.HelpCenterExpediaActionHandler
    public void setNavController(C33747p c33747p) {
        this.navController = c33747p;
    }

    @Override // com.expedia.profile.helpfeedback.actionhandler.HelpCenterExpediaActionHandler
    public void setOpenIntent(Function1<? super Intent, Unit> function1) {
        this.openIntent = function1;
    }
}
