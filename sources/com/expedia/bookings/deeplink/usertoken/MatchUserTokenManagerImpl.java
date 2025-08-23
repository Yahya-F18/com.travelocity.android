package com.expedia.bookings.deeplink.usertoken;

import com.expedia.bookings.data.usertoken.MatchUserTokenRequestParams;
import com.expedia.bookings.data.usertoken.MatchUserTokenResponse;
import com.expedia.bookings.services.usertoken.MatchUserTokenService;
import com.expedia.cars.utils.Navigation;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ws3.AbstractC80849q;
import zs3.InterfaceC88525o;

/* compiled from: MatchUserTokenManagerImpl.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J3\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t\u0018\u00010\bH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/bookings/deeplink/usertoken/MatchUserTokenManagerImpl;", "Lcom/expedia/bookings/deeplink/usertoken/MatchUserTokenManager;", "Lcom/expedia/bookings/services/usertoken/MatchUserTokenService;", "matchUserTokenService", "<init>", "(Lcom/expedia/bookings/services/usertoken/MatchUserTokenService;)V", "Lcom/expedia/bookings/data/usertoken/MatchUserTokenRequestParams;", Navigation.CAR_SEARCH_PARAMS, "", "", "deepLinkQueryParams", "Lws3/q;", "Lcom/expedia/bookings/data/usertoken/MatchUserTokenResponse;", "matchUserToken", "(Lcom/expedia/bookings/data/usertoken/MatchUserTokenRequestParams;Ljava/util/Map;)Lws3/q;", "Lcom/expedia/bookings/services/usertoken/MatchUserTokenService;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class MatchUserTokenManagerImpl implements MatchUserTokenManager {

    @NotNull
    private final MatchUserTokenService matchUserTokenService;

    public MatchUserTokenManagerImpl(@NotNull MatchUserTokenService matchUserTokenService) {
        Intrinsics.checkNotNullParameter(matchUserTokenService, "matchUserTokenService");
        this.matchUserTokenService = matchUserTokenService;
    }

    @Override // com.expedia.bookings.deeplink.usertoken.MatchUserTokenManager
    @NotNull
    public AbstractC80849q<MatchUserTokenResponse> matchUserToken(@NotNull MatchUserTokenRequestParams params, Map<String, String> deepLinkQueryParams) {
        Intrinsics.checkNotNullParameter(params, "params");
        AbstractC80849q<MatchUserTokenResponse> abstractC80849qOnErrorReturn = this.matchUserTokenService.matchUserToken(params, deepLinkQueryParams).onErrorReturn(new InterfaceC88525o() { // from class: com.expedia.bookings.deeplink.usertoken.MatchUserTokenManagerImpl.matchUserToken.1
            @Override // zs3.InterfaceC88525o
            public final MatchUserTokenResponse apply(Throwable it) {
                Intrinsics.checkNotNullParameter(it, "it");
                String message = it.getMessage();
                if (message == null) {
                    message = "";
                }
                return new MatchUserTokenResponse(false, true, message);
            }
        });
        Intrinsics.checkNotNullExpressionValue(abstractC80849qOnErrorReturn, "onErrorReturn(...)");
        return abstractC80849qOnErrorReturn;
    }
}
