package com.expedia.bookings.server;

import kotlin.Metadata;
import okhttp3.HttpUrl;
import org.jetbrains.annotations.NotNull;

/* compiled from: EndpointProviderInterface.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\u0011\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u000e\u001a\u00020\u0007H&J\b\u0010\u000f\u001a\u00020\u0007H&J\u0010\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0007H&J\b\u0010\u0016\u001a\u00020\u0007H&J\b\u0010\u0019\u001a\u00020\u0007H&J\b\u0010\u001c\u001a\u00020\u0007H&J\b\u0010\u001d\u001a\u00020\u0007H&J\b\u0010\u001e\u001a\u00020\u0007H&J\b\u0010\u001f\u001a\u00020\u0007H&J\b\u0010 \u001a\u00020\u0007H&J\b\u0010#\u001a\u00020$H&J\b\u0010%\u001a\u00020\u0007H&J\b\u0010&\u001a\u00020\u0007H&J\b\u0010'\u001a\u00020\u0007H&J\b\u0010(\u001a\u00020\u0007H&J\b\u0010)\u001a\u00020\u0007H&J\b\u0010*\u001a\u00020\u0007H&J\b\u0010+\u001a\u00020\u0007H&J\b\u0010,\u001a\u00020\u0007H&J\b\u0010-\u001a\u00020\u0007H&J\b\u0010.\u001a\u00020\u0007H&J\b\u0010/\u001a\u00020\u0007H&J\u0013\u00100\u001a\b\u0012\u0004\u0012\u00020\u000701H&¢\u0006\u0002\u00102J\b\u00103\u001a\u00020\u0007H&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0012\u0010\n\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\tR\u0012\u0010\f\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\tR\u0012\u0010\u0012\u001a\u00020\u0013X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0012\u0010\u0017\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\tR\u0012\u0010\u001a\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\tR\u0012\u0010!\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010\t¨\u00064"}, m122960d2 = {"Lcom/expedia/bookings/server/EndpointProviderInterface;", "", "endPoint", "Lcom/expedia/bookings/server/EndPoint;", "getEndPoint", "()Lcom/expedia/bookings/server/EndPoint;", "e3EndpointUrl", "", "getE3EndpointUrl", "()Ljava/lang/String;", "domainUrl", "getDomainUrl", "deepLinkScheme", "getDeepLinkScheme", "getShortlyEndpointUrl", "getAbacusEndpointUrl", "getE3EndpointUrlWithPath", "path", "e3EndpointAsHttpUrl", "Lokhttp3/HttpUrl;", "getE3EndpointAsHttpUrl", "()Lokhttp3/HttpUrl;", "getKongEndpointUrl", "hotelShortlistEndpointUrl", "getHotelShortlistEndpointUrl", "getTNSEndpoint", "essEndpointUrl", "getEssEndpointUrl", "getGraphQLEndpointUrl", "getGaiaEndpointUrl", "getFacebookEndpointAppID", "getFacebookEndpointClientToken", "getCustomServerAddress", "endPointName", "getEndPointName", "requestRequiresSiteId", "", "getFlightStatsEndpoint", "getGooglePlacesEndPointUrl", "getChatBotWebViewEndPointUrl", "getCouponsAndCreditsUrl", "getCouponsUrl", "getCreditsUrl", "getAccountSettingsUrl", "getPaymentCardsUrl", "getReviewsUrl", "getVrboBaseUrl", "getBlacksmithUrl", "getValidEndpointsNames", "", "()[Ljava/lang/String;", "getSignInImageUrl", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface EndpointProviderInterface {
    @NotNull
    String getAbacusEndpointUrl();

    @NotNull
    String getAccountSettingsUrl();

    @NotNull
    String getBlacksmithUrl();

    @NotNull
    String getChatBotWebViewEndPointUrl();

    @NotNull
    String getCouponsAndCreditsUrl();

    @NotNull
    String getCouponsUrl();

    @NotNull
    String getCreditsUrl();

    @NotNull
    String getCustomServerAddress();

    @NotNull
    String getDeepLinkScheme();

    @NotNull
    String getDomainUrl();

    @NotNull
    HttpUrl getE3EndpointAsHttpUrl();

    @NotNull
    String getE3EndpointUrl();

    @NotNull
    String getE3EndpointUrlWithPath(@NotNull String path);

    @NotNull
    EndPoint getEndPoint();

    @NotNull
    String getEndPointName();

    @NotNull
    String getEssEndpointUrl();

    @NotNull
    String getFacebookEndpointAppID();

    @NotNull
    String getFacebookEndpointClientToken();

    @NotNull
    String getFlightStatsEndpoint();

    @NotNull
    String getGaiaEndpointUrl();

    @NotNull
    String getGooglePlacesEndPointUrl();

    @NotNull
    String getGraphQLEndpointUrl();

    @NotNull
    String getHotelShortlistEndpointUrl();

    @NotNull
    String getKongEndpointUrl();

    @NotNull
    String getPaymentCardsUrl();

    @NotNull
    String getReviewsUrl();

    @NotNull
    String getShortlyEndpointUrl();

    @NotNull
    String getSignInImageUrl();

    @NotNull
    String getTNSEndpoint();

    @NotNull
    String[] getValidEndpointsNames();

    @NotNull
    String getVrboBaseUrl();

    boolean requestRequiresSiteId();
}
