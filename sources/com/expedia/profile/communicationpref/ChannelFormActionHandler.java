package com.expedia.profile.communicationpref;

import bw1.InterfaceC7127a;
import bw1.InterfaceC7128b;
import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.profile.common.UrlPathProvider;
import com.expedia.profile.navigation.navigationgraph.Screen;
import com.expedia.profile.utils.UrlUtil;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import md0.ey4;
import md0.u30;
import org.jetbrains.annotations.NotNull;

/* compiled from: ChannelFormActionHandler.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\rR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000eR\"\u0010\u0010\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/profile/communicationpref/ChannelFormActionHandler;", "Lbw1/b;", "Lcom/expedia/bookings/server/EndpointProviderInterface;", "endPointProvider", "Lcom/expedia/profile/utils/UrlUtil;", "urlUtil", "<init>", "(Lcom/expedia/bookings/server/EndpointProviderInterface;Lcom/expedia/profile/utils/UrlUtil;)V", "Lbw1/a;", "action", "", "handle", "(Lbw1/a;)V", "Lcom/expedia/bookings/server/EndpointProviderInterface;", "Lcom/expedia/profile/utils/UrlUtil;", "Lcom/expedia/profile/communicationpref/CommunicationPrefDataHandler;", "communicationPrefDataHandler", "Lcom/expedia/profile/communicationpref/CommunicationPrefDataHandler;", "getCommunicationPrefDataHandler", "()Lcom/expedia/profile/communicationpref/CommunicationPrefDataHandler;", "setCommunicationPrefDataHandler", "(Lcom/expedia/profile/communicationpref/CommunicationPrefDataHandler;)V", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class ChannelFormActionHandler implements InterfaceC7128b {
    public static final int $stable = 8;

    @NotNull
    private CommunicationPrefDataHandler communicationPrefDataHandler;

    @NotNull
    private final EndpointProviderInterface endPointProvider;

    @NotNull
    private final UrlUtil urlUtil;

    public ChannelFormActionHandler(@NotNull EndpointProviderInterface endPointProvider, @NotNull UrlUtil urlUtil) {
        Intrinsics.checkNotNullParameter(endPointProvider, "endPointProvider");
        Intrinsics.checkNotNullParameter(urlUtil, "urlUtil");
        this.endPointProvider = endPointProvider;
        this.urlUtil = urlUtil;
        this.communicationPrefDataHandler = new CommunicationPrefDataHandler(null, null, null, null, null, 31, null);
    }

    @NotNull
    public final CommunicationPrefDataHandler getCommunicationPrefDataHandler() {
        return this.communicationPrefDataHandler;
    }

    @Override // bw1.InterfaceC7128b
    public void handle(@NotNull InterfaceC7127a action) {
        String rawValue;
        String rawValue2;
        Intrinsics.checkNotNullParameter(action, "action");
        if (!(action instanceof InterfaceC7127a.RoutingAction)) {
            if (action instanceof InterfaceC7127a.a) {
                this.communicationPrefDataHandler.getBackCallback().invoke();
                return;
            }
            if (action instanceof InterfaceC7127a.OpenWebView) {
                InterfaceC7127a.OpenWebView openWebView = (InterfaceC7127a.OpenWebView) action;
                if (this.urlUtil.isNetworkUrl(openWebView.getUrl())) {
                    this.communicationPrefDataHandler.getOpenUrlInWebView().invoke(openWebView.getUrl());
                    return;
                } else {
                    this.communicationPrefDataHandler.getOpenUrlInWebView().invoke(this.endPointProvider.getE3EndpointUrlWithPath(UrlPathProvider.INSTANCE.getPath(openWebView.getUrl())));
                    return;
                }
            }
            return;
        }
        InterfaceC7127a.RoutingAction routingAction = (InterfaceC7127a.RoutingAction) action;
        if (StringsKt.m130339n0(routingAction.getRoute())) {
            return;
        }
        Function1<String, Unit> navigateRoute = this.communicationPrefDataHandler.getNavigateRoute();
        Screen.ChannelCategoryForm channelCategoryForm = Screen.ChannelCategoryForm.INSTANCE;
        u30 communicationPreferencesOptionsType = routingAction.getCommunicationPreferencesOptionsType();
        String str = "";
        if (communicationPreferencesOptionsType == null || (rawValue = communicationPreferencesOptionsType.getRawValue()) == null) {
            rawValue = "";
        }
        ey4 subExperienceType = routingAction.getSubExperienceType();
        if (subExperienceType != null && (rawValue2 = subExperienceType.getRawValue()) != null) {
            str = rawValue2;
        }
        navigateRoute.invoke(channelCategoryForm.withArguments$profile_release(rawValue, str));
    }

    public final void setCommunicationPrefDataHandler(@NotNull CommunicationPrefDataHandler communicationPrefDataHandler) {
        Intrinsics.checkNotNullParameter(communicationPrefDataHandler, "<set-?>");
        this.communicationPrefDataHandler = communicationPrefDataHandler;
    }
}
