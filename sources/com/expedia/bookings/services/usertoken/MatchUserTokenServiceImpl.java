package com.expedia.bookings.services.usertoken;

import com.expedia.bookings.data.usertoken.MatchUserTokenRequestParams;
import com.expedia.bookings.data.usertoken.MatchUserTokenResponse;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ws3.AbstractC80849q;
import ws3.AbstractC80857y;

/* compiled from: MatchUserTokenServiceImpl.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ3\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\n\u001a\u00020\t2\u0014\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0013R\u0014\u0010\u0006\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/bookings/services/usertoken/MatchUserTokenServiceImpl;", "Lcom/expedia/bookings/services/usertoken/MatchUserTokenService;", "Lcom/expedia/bookings/services/usertoken/MatchUserTokenApi;", "matchUserTokenApi", "Lws3/y;", "observeOn", "subscribeOn", "<init>", "(Lcom/expedia/bookings/services/usertoken/MatchUserTokenApi;Lws3/y;Lws3/y;)V", "Lcom/expedia/bookings/data/usertoken/MatchUserTokenRequestParams;", "matchUserTokenRequestParams", "", "", "deepLinkQueryParams", "Lws3/q;", "Lcom/expedia/bookings/data/usertoken/MatchUserTokenResponse;", "matchUserToken", "(Lcom/expedia/bookings/data/usertoken/MatchUserTokenRequestParams;Ljava/util/Map;)Lws3/q;", "Lcom/expedia/bookings/services/usertoken/MatchUserTokenApi;", "Lws3/y;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class MatchUserTokenServiceImpl implements MatchUserTokenService {

    @NotNull
    private final MatchUserTokenApi matchUserTokenApi;

    @NotNull
    private final AbstractC80857y observeOn;

    @NotNull
    private final AbstractC80857y subscribeOn;

    public MatchUserTokenServiceImpl(@NotNull MatchUserTokenApi matchUserTokenApi, @NotNull AbstractC80857y observeOn, @NotNull AbstractC80857y subscribeOn) {
        Intrinsics.checkNotNullParameter(matchUserTokenApi, "matchUserTokenApi");
        Intrinsics.checkNotNullParameter(observeOn, "observeOn");
        Intrinsics.checkNotNullParameter(subscribeOn, "subscribeOn");
        this.matchUserTokenApi = matchUserTokenApi;
        this.observeOn = observeOn;
        this.subscribeOn = subscribeOn;
    }

    @Override // com.expedia.bookings.services.usertoken.MatchUserTokenService
    @NotNull
    public AbstractC80849q<MatchUserTokenResponse> matchUserToken(@NotNull MatchUserTokenRequestParams matchUserTokenRequestParams, Map<String, String> deepLinkQueryParams) {
        Intrinsics.checkNotNullParameter(matchUserTokenRequestParams, "matchUserTokenRequestParams");
        AbstractC80849q<MatchUserTokenResponse> abstractC80849qSubscribeOn = this.matchUserTokenApi.matchUserToken(matchUserTokenRequestParams, deepLinkQueryParams).observeOn(this.observeOn).subscribeOn(this.subscribeOn);
        Intrinsics.checkNotNullExpressionValue(abstractC80849qSubscribeOn, "subscribeOn(...)");
        return abstractC80849qSubscribeOn;
    }
}
