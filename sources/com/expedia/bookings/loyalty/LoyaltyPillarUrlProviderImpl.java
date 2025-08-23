package com.expedia.bookings.loyalty;

import com.expedia.bookings.platformfeatures.buildconfig.BuildConfigProvider;
import com.expedia.bookings.platformfeatures.user.UserState;
import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.bookings.utils.Constants;
import io.ably.lib.util.AgentHeaderCreator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.C41405k;
import org.jetbrains.annotations.NotNull;

/* compiled from: LoyaltyPillarUrlProviderImpl.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\u0014\u001a\u00020\u0015H\u0016J\b\u0010\u0016\u001a\u00020\u000bH\u0016J\u0010\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u000bH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R&\u0010\n\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u000e\u0010\u0012\u001a\u00020\u000bX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u000bX\u0082D¢\u0006\u0002\n\u0000¨\u0006\u0019"}, m122960d2 = {"Lcom/expedia/bookings/loyalty/LoyaltyPillarUrlProviderImpl;", "Lcom/expedia/bookings/loyalty/LoyaltyPillarUrlProvider;", "endpointProvider", "Lcom/expedia/bookings/server/EndpointProviderInterface;", "userStateSource", "Lcom/expedia/bookings/platformfeatures/user/UserState;", "buildConfigProvider", "Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;", "<init>", "(Lcom/expedia/bookings/server/EndpointProviderInterface;Lcom/expedia/bookings/platformfeatures/user/UserState;Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;)V", "signedInUserId", "", "getSignedInUserId$annotations", "()V", "getSignedInUserId", "()Ljava/lang/String;", "setSignedInUserId", "(Ljava/lang/String;)V", "signedOutRewardsUrl", "signedInRewardsUrl", "shouldRefreshRewardsPage", "", "rewardsUrl", "concatenateWWWSubdomainForHCOM", "domainUrl", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class LoyaltyPillarUrlProviderImpl implements LoyaltyPillarUrlProvider {
    public static final int $stable = 8;

    @NotNull
    private final BuildConfigProvider buildConfigProvider;

    @NotNull
    private final EndpointProviderInterface endpointProvider;

    @NotNull
    private final String signedInRewardsUrl;
    private String signedInUserId;

    @NotNull
    private final String signedOutRewardsUrl;

    @NotNull
    private final UserState userStateSource;

    public LoyaltyPillarUrlProviderImpl(@NotNull EndpointProviderInterface endpointProvider, @NotNull UserState userStateSource, @NotNull BuildConfigProvider buildConfigProvider) {
        Intrinsics.checkNotNullParameter(endpointProvider, "endpointProvider");
        Intrinsics.checkNotNullParameter(userStateSource, "userStateSource");
        Intrinsics.checkNotNullParameter(buildConfigProvider, "buildConfigProvider");
        this.endpointProvider = endpointProvider;
        this.userStateSource = userStateSource;
        this.buildConfigProvider = buildConfigProvider;
        this.signedInUserId = userStateSource.getExpediaUserId();
        this.signedOutRewardsUrl = "hotel-rewards-pillar/hotelscomrewards.html";
        this.signedInRewardsUrl = "account/hotelscomrewards.html";
    }

    private final String concatenateWWWSubdomainForHCOM(String domainUrl) {
        if ((!C41405k.m130411N(domainUrl, "hote", true) && !C41405k.m130411N(domainUrl, "staging", true)) || !Intrinsics.m123810e(this.buildConfigProvider.getFlavor(), "hcom")) {
            return domainUrl;
        }
        return "www." + domainUrl;
    }

    public final String getSignedInUserId() {
        return this.signedInUserId;
    }

    @Override // com.expedia.bookings.loyalty.LoyaltyPillarUrlProvider
    @NotNull
    public String rewardsUrl() {
        return Constants.HTTPS_PREFIX + concatenateWWWSubdomainForHCOM(this.endpointProvider.getDomainUrl()) + AgentHeaderCreator.AGENT_DIVIDER + (this.userStateSource.isUserAuthenticated() ? this.signedInRewardsUrl : this.signedOutRewardsUrl);
    }

    public final void setSignedInUserId(String str) {
        this.signedInUserId = str;
    }

    @Override // com.expedia.bookings.loyalty.LoyaltyPillarUrlProvider
    public boolean shouldRefreshRewardsPage() {
        String expediaUserId = this.userStateSource.getExpediaUserId();
        boolean z14 = !Intrinsics.m123810e(this.signedInUserId, expediaUserId);
        this.signedInUserId = expediaUserId;
        return z14;
    }

    public static /* synthetic */ void getSignedInUserId$annotations() {
    }
}
