package com.expedia.profile.account;

import androidx.view.AbstractC4086d1;
import com.expedia.account.user.IUserStateManager;
import com.expedia.bookings.androidcommon.checkout.WebViewHeaderProvider;
import com.expedia.bookings.server.EndpointProviderInterface;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: VrbexProfileViewModel.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u001b\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\r¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lcom/expedia/profile/account/VrbexProfileViewModel;", "Landroidx/lifecycle/d1;", "Lcom/expedia/bookings/server/EndpointProviderInterface;", "provider", "Lcom/expedia/account/user/IUserStateManager;", "userStateManager", "Lcom/expedia/bookings/androidcommon/checkout/WebViewHeaderProvider;", "webViewHeaderProvider", "<init>", "(Lcom/expedia/bookings/server/EndpointProviderInterface;Lcom/expedia/account/user/IUserStateManager;Lcom/expedia/bookings/androidcommon/checkout/WebViewHeaderProvider;)V", "", "getEndpointUrl", "()Ljava/lang/String;", "", "getHeaders", "()Ljava/util/Map;", "Lcom/expedia/bookings/server/EndpointProviderInterface;", "getProvider", "()Lcom/expedia/bookings/server/EndpointProviderInterface;", "Lcom/expedia/account/user/IUserStateManager;", "getUserStateManager", "()Lcom/expedia/account/user/IUserStateManager;", "Lcom/expedia/bookings/androidcommon/checkout/WebViewHeaderProvider;", "getWebViewHeaderProvider", "()Lcom/expedia/bookings/androidcommon/checkout/WebViewHeaderProvider;", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class VrbexProfileViewModel extends AbstractC4086d1 {
    public static final int $stable = 8;

    @NotNull
    private final EndpointProviderInterface provider;

    @NotNull
    private final IUserStateManager userStateManager;

    @NotNull
    private final WebViewHeaderProvider webViewHeaderProvider;

    public VrbexProfileViewModel(@NotNull EndpointProviderInterface provider, @NotNull IUserStateManager userStateManager, @NotNull WebViewHeaderProvider webViewHeaderProvider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(userStateManager, "userStateManager");
        Intrinsics.checkNotNullParameter(webViewHeaderProvider, "webViewHeaderProvider");
        this.provider = provider;
        this.userStateManager = userStateManager;
        this.webViewHeaderProvider = webViewHeaderProvider;
    }

    @NotNull
    public final String getEndpointUrl() {
        return this.provider.getVrboBaseUrl();
    }

    @NotNull
    public final Map<String, String> getHeaders() {
        return this.webViewHeaderProvider.headers();
    }

    @NotNull
    public final EndpointProviderInterface getProvider() {
        return this.provider;
    }

    @NotNull
    public final IUserStateManager getUserStateManager() {
        return this.userStateManager;
    }

    @NotNull
    public final WebViewHeaderProvider getWebViewHeaderProvider() {
        return this.webViewHeaderProvider;
    }
}
