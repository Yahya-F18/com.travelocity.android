package com.expedia.bookings.deeplink;

import com.expedia.bookings.data.usertoken.MatchUserTokenRequestParams;
import com.expedia.bookings.data.usertoken.MatchUserTokenResponse;
import com.expedia.bookings.deeplink.DeepLinkLogger;
import com.expedia.bookings.deeplink.DeepLinkParser;
import com.expedia.bookings.deeplink.RootDeepLinkParserImpl;
import com.expedia.bookings.deeplink.hob.HobDeeplinkParser;
import com.expedia.bookings.deeplink.usertoken.MatchUserTokenManager;
import com.expedia.bookings.features.FeatureSource;
import com.expedia.bookings.features.Features;
import com.expedia.bookings.platformfeatures.buildconfig.BuildConfigProvider;
import com.expedia.bookings.platformfeatures.user.UserState;
import com.expedia.bookings.utils.Constants;
import com.expedia.cars.utils.CarSearchUrlQueryParams;
import com.expedia.p125lx.common.MapConstants;
import java.net.URI;
import java.util.LinkedHashMap;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.collections.C41076s;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import okhttp3.HttpUrl;
import org.jetbrains.annotations.NotNull;
import ws3.AbstractC80849q;
import ws3.InterfaceC80854v;
import zs3.InterfaceC88525o;

/* compiled from: RootDeepLinkParserImpl.kt */
@Metadata(m122959d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001BQ\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001e\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001f\u0010\u001dJ/\u0010&\u001a\b\u0012\u0004\u0012\u00020%0$2\u0006\u0010!\u001a\u00020 2\b\u0010\"\u001a\u0004\u0018\u00010\u00152\u0006\u0010#\u001a\u00020\u0017H\u0002¢\u0006\u0004\b&\u0010'J/\u0010(\u001a\b\u0012\u0004\u0012\u00020%0$2\u0006\u0010!\u001a\u00020 2\b\u0010\"\u001a\u0004\u0018\u00010\u00152\u0006\u0010#\u001a\u00020\u0017H\u0002¢\u0006\u0004\b(\u0010'J)\u0010+\u001a\u0004\u0018\u00010 2\u0006\u0010)\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010*\u001a\u00020\u0017H\u0002¢\u0006\u0004\b+\u0010,J)\u0010-\u001a\u00020%2\u0006\u0010\u001b\u001a\u00020\u001a2\b\u0010\"\u001a\u0004\u0018\u00010\u00152\u0006\u0010#\u001a\u00020\u0017H\u0002¢\u0006\u0004\b-\u0010.J7\u00100\u001a\b\u0012\u0004\u0012\u00020%0$2\u0006\u0010/\u001a\u00020\u00152\u0006\u0010!\u001a\u00020 2\u0006\u0010\u001b\u001a\u00020\u001a2\b\u0010\"\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b0\u00101J)\u00103\u001a\u0002022\u0006\u0010\u001b\u001a\u00020\u001a2\b\u0010\"\u001a\u0004\u0018\u00010\u00152\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b3\u00104J)\u00106\u001a\u0002052\u0006\u0010!\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\u001a2\b\u0010\"\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b6\u00107J\u0017\u00109\u001a\u0002082\u0006\u0010/\u001a\u00020\u0015H\u0002¢\u0006\u0004\b9\u0010:J'\u0010<\u001a\b\u0012\u0004\u0012\u00020%0$2\u0006\u0010;\u001a\u00020\u00152\b\u0010\"\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b<\u0010=J)\u0010@\u001a\u00020?2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010>\u001a\u00020\u00152\b\u0010\"\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b@\u0010AJ)\u0010B\u001a\u00020?2\u0006\u0010;\u001a\u00020\u00152\u0006\u0010>\u001a\u00020\u00152\b\u0010\"\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\bB\u0010CJ9\u0010D\u001a\b\u0012\u0004\u0012\u00020%0$2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010;\u001a\u00020\u00152\b\u0010\"\u001a\u0004\u0018\u00010\u00152\u0006\u0010#\u001a\u00020\u0017H\u0016¢\u0006\u0004\bD\u0010ER\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010FR\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010FR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010GR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010HR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010IR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010JR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010KR\u0016\u0010\u0010\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010LR\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010MR\u0014\u0010O\u001a\u00020N8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010PR\u0014\u0010/\u001a\u00020\u00158\u0002X\u0082D¢\u0006\u0006\n\u0004\b/\u0010QR\u001c\u0010T\u001a\n S*\u0004\u0018\u00010R0R8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010UR\u001c\u0010V\u001a\n S*\u0004\u0018\u00010R0R8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010UR\u0018\u0010W\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010QR\u001c\u0010X\u001a\n S*\u0004\u0018\u00010R0R8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010U¨\u0006Y"}, m122960d2 = {"Lcom/expedia/bookings/deeplink/RootDeepLinkParserImpl;", "Lcom/expedia/bookings/deeplink/RootDeepLinkParser;", "Lcom/expedia/bookings/deeplink/DeepLinkParser;", "customDeepLinkParser", "universalDeepLinkParser", "Lcom/expedia/bookings/deeplink/DeeplinkRedirectResolver;", "deeplinkRedirectResolver", "Lcom/expedia/bookings/deeplink/DeepLinkLogger;", "deepLinkLogger", "Lcom/expedia/bookings/platformfeatures/user/UserState;", "userState", "Lcom/expedia/bookings/deeplink/usertoken/MatchUserTokenManager;", "matchUserTokenManager", "Lcom/expedia/bookings/features/FeatureSource;", "featureSource", "Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;", "buildConfigProvider", "Lcom/expedia/bookings/deeplink/hob/HobDeeplinkParser;", "hobDeeplinkParser", "<init>", "(Lcom/expedia/bookings/deeplink/DeepLinkParser;Lcom/expedia/bookings/deeplink/DeepLinkParser;Lcom/expedia/bookings/deeplink/DeeplinkRedirectResolver;Lcom/expedia/bookings/deeplink/DeepLinkLogger;Lcom/expedia/bookings/platformfeatures/user/UserState;Lcom/expedia/bookings/deeplink/usertoken/MatchUserTokenManager;Lcom/expedia/bookings/features/FeatureSource;Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;Lcom/expedia/bookings/deeplink/hob/HobDeeplinkParser;)V", "", "scheme", "", "isUniversalLink", "(Ljava/lang/String;)Z", "Lcom/expedia/bookings/deeplink/DeepLinkRedirectResolveData;", "deepLinkRedirectData", "isTokenIEmailItinPath", "(Lcom/expedia/bookings/deeplink/DeepLinkRedirectResolveData;)Z", "isTokenInEmailItinParam", "isTokenInSMSDeepLinkParams", "Lokhttp3/HttpUrl;", "url", "deferredDeepLink", "isFromSEODeepLink", "Lws3/q;", "Lcom/expedia/bookings/deeplink/DeepLink;", "resolveUniversalLink", "(Lokhttp3/HttpUrl;Ljava/lang/String;Z)Lws3/q;", "processDeeplinkWithConstraints", "isItinEmailPath", "isItinSms", "tripsItinUrlForUse", "(ZLcom/expedia/bookings/deeplink/DeepLinkRedirectResolveData;Z)Lokhttp3/HttpUrl;", "parseUniversalDeepLink", "(Lcom/expedia/bookings/deeplink/DeepLinkRedirectResolveData;Ljava/lang/String;Z)Lcom/expedia/bookings/deeplink/DeepLink;", "userToken", "parseItinTripDeepLink", "(Ljava/lang/String;Lokhttp3/HttpUrl;Lcom/expedia/bookings/deeplink/DeepLinkRedirectResolveData;Ljava/lang/String;)Lws3/q;", "Lcom/expedia/bookings/deeplink/ItinTripNativeDeepLink;", "itinTripNativeDeepLink", "(Lcom/expedia/bookings/deeplink/DeepLinkRedirectResolveData;Ljava/lang/String;Lokhttp3/HttpUrl;)Lcom/expedia/bookings/deeplink/ItinTripNativeDeepLink;", "Lcom/expedia/bookings/deeplink/ItinTripWebDeepLink;", "itinTripWebDeepLink", "(Ljava/lang/String;Lcom/expedia/bookings/deeplink/DeepLinkRedirectResolveData;Ljava/lang/String;)Lcom/expedia/bookings/deeplink/ItinTripWebDeepLink;", "Lcom/expedia/bookings/data/usertoken/MatchUserTokenRequestParams;", "matchUserTokenRequestParams", "(Ljava/lang/String;)Lcom/expedia/bookings/data/usertoken/MatchUserTokenRequestParams;", "uriString", "getFallbackToHomeObservableAndTrack", "(Ljava/lang/String;Ljava/lang/String;)Lws3/q;", "deepLinkName", "", "trackRedirect", "(Lcom/expedia/bookings/deeplink/DeepLinkRedirectResolveData;Ljava/lang/String;Ljava/lang/String;)V", "trackDeepLinkUri", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "parseDeepLink", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)Lws3/q;", "Lcom/expedia/bookings/deeplink/DeepLinkParser;", "Lcom/expedia/bookings/deeplink/DeeplinkRedirectResolver;", "Lcom/expedia/bookings/deeplink/DeepLinkLogger;", "Lcom/expedia/bookings/platformfeatures/user/UserState;", "Lcom/expedia/bookings/deeplink/usertoken/MatchUserTokenManager;", "Lcom/expedia/bookings/features/FeatureSource;", "Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;", "Lcom/expedia/bookings/deeplink/hob/HobDeeplinkParser;", "Lkotlin/text/Regex;", "schemeRegex", "Lkotlin/text/Regex;", "Ljava/lang/String;", "Ljava/util/regex/Pattern;", "kotlin.jvm.PlatformType", "itinEmailTokenInPathRegex", "Ljava/util/regex/Pattern;", "itinEmailTokenInParamRegex", "token", "isItinSmsPathRegex", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class RootDeepLinkParserImpl implements RootDeepLinkParser {

    @NotNull
    private BuildConfigProvider buildConfigProvider;

    @NotNull
    private final DeepLinkParser customDeepLinkParser;

    @NotNull
    private final DeepLinkLogger deepLinkLogger;

    @NotNull
    private final DeeplinkRedirectResolver deeplinkRedirectResolver;

    @NotNull
    private final FeatureSource featureSource;

    @NotNull
    private final HobDeeplinkParser hobDeeplinkParser;
    private final Pattern isItinSmsPathRegex;
    private final Pattern itinEmailTokenInParamRegex;
    private final Pattern itinEmailTokenInPathRegex;

    @NotNull
    private final MatchUserTokenManager matchUserTokenManager;

    @NotNull
    private final Regex schemeRegex;
    private String token;

    @NotNull
    private final DeepLinkParser universalDeepLinkParser;

    @NotNull
    private final UserState userState;

    @NotNull
    private final String userToken;

    /* compiled from: RootDeepLinkParserImpl.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: com.expedia.bookings.deeplink.RootDeepLinkParserImpl$resolveUniversalLink$1 */
    public static final class C111481<T, R> implements InterfaceC88525o {
        final /* synthetic */ String $deferredDeepLink;
        final /* synthetic */ boolean $isFromSEODeepLink;

        public C111481(String str, boolean z14) {
            this.$deferredDeepLink = str;
            this.$isFromSEODeepLink = z14;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final DeepLink apply$lambda$0(RootDeepLinkParserImpl rootDeepLinkParserImpl, DeepLinkRedirectResolveData deepLinkRedirectResolveData, String str, boolean z14) {
            Intrinsics.m123812g(deepLinkRedirectResolveData);
            return rootDeepLinkParserImpl.parseUniversalDeepLink(deepLinkRedirectResolveData, str, z14);
        }

        @Override // zs3.InterfaceC88525o
        public final InterfaceC80854v<? extends DeepLink> apply(final DeepLinkRedirectResolveData deepLinkRedirectData) {
            Intrinsics.checkNotNullParameter(deepLinkRedirectData, "deepLinkRedirectData");
            boolean z14 = RootDeepLinkParserImpl.this.isTokenIEmailItinPath(deepLinkRedirectData) || RootDeepLinkParserImpl.this.isTokenInEmailItinParam(deepLinkRedirectData);
            boolean zIsTokenInSMSDeepLinkParams = RootDeepLinkParserImpl.this.isTokenInSMSDeepLinkParams(deepLinkRedirectData);
            if ((!zIsTokenInSMSDeepLinkParams && !z14) || RootDeepLinkParserImpl.this.token == null) {
                final RootDeepLinkParserImpl rootDeepLinkParserImpl = RootDeepLinkParserImpl.this;
                final String str = this.$deferredDeepLink;
                final boolean z15 = this.$isFromSEODeepLink;
                return AbstractC80849q.fromCallable(new Callable() { // from class: com.expedia.bookings.deeplink.g
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return RootDeepLinkParserImpl.C111481.apply$lambda$0(rootDeepLinkParserImpl, deepLinkRedirectData, str, z15);
                    }
                });
            }
            HttpUrl httpUrlTripsItinUrlForUse = RootDeepLinkParserImpl.this.tripsItinUrlForUse(z14, deepLinkRedirectData, zIsTokenInSMSDeepLinkParams);
            RootDeepLinkParserImpl rootDeepLinkParserImpl2 = RootDeepLinkParserImpl.this;
            String str2 = rootDeepLinkParserImpl2.token;
            Intrinsics.m123812g(str2);
            Intrinsics.m123812g(httpUrlTripsItinUrlForUse);
            return rootDeepLinkParserImpl2.parseItinTripDeepLink(str2, httpUrlTripsItinUrlForUse, deepLinkRedirectData, this.$deferredDeepLink);
        }
    }

    public RootDeepLinkParserImpl(@NotNull DeepLinkParser customDeepLinkParser, @NotNull DeepLinkParser universalDeepLinkParser, @NotNull DeeplinkRedirectResolver deeplinkRedirectResolver, @NotNull DeepLinkLogger deepLinkLogger, @NotNull UserState userState, @NotNull MatchUserTokenManager matchUserTokenManager, @NotNull FeatureSource featureSource, @NotNull BuildConfigProvider buildConfigProvider, @NotNull HobDeeplinkParser hobDeeplinkParser) {
        Intrinsics.checkNotNullParameter(customDeepLinkParser, "customDeepLinkParser");
        Intrinsics.checkNotNullParameter(universalDeepLinkParser, "universalDeepLinkParser");
        Intrinsics.checkNotNullParameter(deeplinkRedirectResolver, "deeplinkRedirectResolver");
        Intrinsics.checkNotNullParameter(deepLinkLogger, "deepLinkLogger");
        Intrinsics.checkNotNullParameter(userState, "userState");
        Intrinsics.checkNotNullParameter(matchUserTokenManager, "matchUserTokenManager");
        Intrinsics.checkNotNullParameter(featureSource, "featureSource");
        Intrinsics.checkNotNullParameter(buildConfigProvider, "buildConfigProvider");
        Intrinsics.checkNotNullParameter(hobDeeplinkParser, "hobDeeplinkParser");
        this.customDeepLinkParser = customDeepLinkParser;
        this.universalDeepLinkParser = universalDeepLinkParser;
        this.deeplinkRedirectResolver = deeplinkRedirectResolver;
        this.deepLinkLogger = deepLinkLogger;
        this.userState = userState;
        this.matchUserTokenManager = matchUserTokenManager;
        this.featureSource = featureSource;
        this.buildConfigProvider = buildConfigProvider;
        this.hobDeeplinkParser = hobDeeplinkParser;
        this.schemeRegex = new Regex("^[a-zA-Z]+://");
        this.userToken = "userToken";
        this.itinEmailTokenInPathRegex = Pattern.compile("^/(emailclick)/(.*)/(trips)+/[0-9]+$");
        this.itinEmailTokenInParamRegex = Pattern.compile("^/(user)/(emailclick)/(bex-ocs)/(.*)/(trips)/[0-9]+$");
        this.isItinSmsPathRegex = Pattern.compile("^/(trips)+/[0-9]+$");
    }

    private final AbstractC80849q<DeepLink> getFallbackToHomeObservableAndTrack(String uriString, String deferredDeepLink) {
        HomeDeepLink homeDeepLink = new HomeDeepLink(false, null, 3, null);
        String simpleName = HomeDeepLink.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        trackDeepLinkUri(uriString, simpleName, deferredDeepLink);
        AbstractC80849q<DeepLink> abstractC80849qJust = AbstractC80849q.just(homeDeepLink);
        Intrinsics.checkNotNullExpressionValue(abstractC80849qJust, "just(...)");
        return abstractC80849qJust;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isTokenIEmailItinPath(DeepLinkRedirectResolveData deepLinkRedirectData) {
        Matcher matcher = this.itinEmailTokenInPathRegex.matcher(deepLinkRedirectData.getOriginalUrl().encodedPath());
        boolean zFind = matcher.find();
        if (zFind) {
            this.token = matcher.group(2);
        }
        return zFind;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isTokenInEmailItinParam(DeepLinkRedirectResolveData deepLinkRedirectData) {
        boolean zFind = this.itinEmailTokenInParamRegex.matcher(deepLinkRedirectData.getOriginalUrl().encodedPath()).find();
        if (zFind) {
            this.token = deepLinkRedirectData.getOriginalUrl().queryParameter(this.userToken);
        }
        return zFind;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isTokenInSMSDeepLinkParams(DeepLinkRedirectResolveData deepLinkRedirectData) {
        boolean zFind = this.isItinSmsPathRegex.matcher(deepLinkRedirectData.getUrlToUse().encodedPath()).find();
        if (zFind) {
            this.token = deepLinkRedirectData.getUrlToUse().queryParameter(this.userToken);
        }
        return zFind;
    }

    private final boolean isUniversalLink(String scheme) {
        return Intrinsics.m123810e(scheme, CarSearchUrlQueryParams.SCHEME_HTTPS) || Intrinsics.m123810e(scheme, "http");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ItinTripNativeDeepLink itinTripNativeDeepLink(DeepLinkRedirectResolveData deepLinkRedirectData, String deferredDeepLink, HttpUrl url) {
        String strEncodedPath = url.encodedPath();
        String strSubstring = strEncodedPath.substring(StringsKt.m130347r0(strEncodedPath, '/', 0, false, 6, null) + 1);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        ItinTripNativeDeepLink itinTripNativeDeepLink = new ItinTripNativeDeepLink(strSubstring);
        String simpleName = ItinTripNativeDeepLink.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        trackRedirect(deepLinkRedirectData, simpleName, deferredDeepLink);
        return itinTripNativeDeepLink;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ItinTripWebDeepLink itinTripWebDeepLink(String url, DeepLinkRedirectResolveData deepLinkRedirectData, String deferredDeepLink) {
        ItinTripWebDeepLink itinTripWebDeepLink = new ItinTripWebDeepLink(url);
        String simpleName = ItinTripWebDeepLink.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        trackRedirect(deepLinkRedirectData, simpleName, deferredDeepLink);
        return itinTripWebDeepLink;
    }

    private final MatchUserTokenRequestParams matchUserTokenRequestParams(String userToken) {
        String userEmail = this.userState.getUserEmail();
        if (userEmail == null) {
            userEmail = "";
        }
        String expediaUserId = this.userState.getExpediaUserId();
        if (expediaUserId == null) {
            expediaUserId = "";
        }
        String tuidString = this.userState.getTuidString();
        return new MatchUserTokenRequestParams(userEmail, expediaUserId, userToken, tuidString != null ? tuidString : "");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AbstractC80849q<DeepLink> parseItinTripDeepLink(String userToken, final HttpUrl url, final DeepLinkRedirectResolveData deepLinkRedirectData, final String deferredDeepLink) {
        if (!this.userState.isUserAuthenticated()) {
            AbstractC80849q<DeepLink> abstractC80849qJust = AbstractC80849q.just(itinTripWebDeepLink(url.getUrl(), deepLinkRedirectData, deferredDeepLink));
            Intrinsics.m123812g(abstractC80849qJust);
            return abstractC80849qJust;
        }
        Set<String> setQueryParameterNames = url.queryParameterNames();
        LinkedHashMap linkedHashMap = new LinkedHashMap(C41123b.m123969g(C41076s.m123583e(C41064g.m123540y(setQueryParameterNames, 10)), 16));
        for (Object obj : setQueryParameterNames) {
            String strQueryParameter = url.queryParameter((String) obj);
            if (strQueryParameter == null) {
                strQueryParameter = "";
            }
            linkedHashMap.put(obj, strQueryParameter);
        }
        AbstractC80849q map = this.matchUserTokenManager.matchUserToken(matchUserTokenRequestParams(userToken), linkedHashMap).map(new InterfaceC88525o() { // from class: com.expedia.bookings.deeplink.RootDeepLinkParserImpl.parseItinTripDeepLink.1
            @Override // zs3.InterfaceC88525o
            public final DeepLink apply(MatchUserTokenResponse it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return it.getValidToken() ? RootDeepLinkParserImpl.this.itinTripNativeDeepLink(deepLinkRedirectData, deferredDeepLink, url) : RootDeepLinkParserImpl.this.itinTripWebDeepLink(url.getUrl(), deepLinkRedirectData, deferredDeepLink);
            }
        });
        Intrinsics.m123812g(map);
        return map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final DeepLink parseUniversalDeepLink(DeepLinkRedirectResolveData deepLinkRedirectData, String deferredDeepLink, boolean isFromSEODeepLink) {
        DeepLink deepLink = this.universalDeepLinkParser.parseDeepLink(deepLinkRedirectData.getUrlToUse(), isFromSEODeepLink);
        String simpleName = deepLink.getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        trackRedirect(deepLinkRedirectData, simpleName, deferredDeepLink);
        return deepLink;
    }

    private final AbstractC80849q<DeepLink> processDeeplinkWithConstraints(HttpUrl url, final String deferredDeepLink, final boolean isFromSEODeepLink) {
        if (this.featureSource.isFeatureEnabled(Features.INSTANCE.getAll().getProcessHOBDeepLinks())) {
            AbstractC80849q<DeepLink> map = this.deeplinkRedirectResolver.resolve(url).flatMap(new InterfaceC88525o() { // from class: com.expedia.bookings.deeplink.RootDeepLinkParserImpl.processDeeplinkWithConstraints.1
                @Override // zs3.InterfaceC88525o
                public final InterfaceC80854v<? extends DeepLinkRedirectResolveData> apply(DeepLinkRedirectResolveData deepLinkRedirectData) {
                    Intrinsics.checkNotNullParameter(deepLinkRedirectData, "deepLinkRedirectData");
                    AbstractC80849q<DeepLinkRedirectResolveData> abstractC80849qProcessHcomLinks = RootDeepLinkParserImpl.this.hobDeeplinkParser.processHcomLinks(deepLinkRedirectData);
                    return abstractC80849qProcessHcomLinks != null ? abstractC80849qProcessHcomLinks : AbstractC80849q.just(deepLinkRedirectData);
                }
            }).map(new InterfaceC88525o() { // from class: com.expedia.bookings.deeplink.RootDeepLinkParserImpl.processDeeplinkWithConstraints.2
                @Override // zs3.InterfaceC88525o
                public final DeepLink apply(DeepLinkRedirectResolveData deepLinkRedirectData) {
                    Intrinsics.checkNotNullParameter(deepLinkRedirectData, "deepLinkRedirectData");
                    return RootDeepLinkParserImpl.this.parseUniversalDeepLink(deepLinkRedirectData, deferredDeepLink, isFromSEODeepLink);
                }
            });
            Intrinsics.checkNotNullExpressionValue(map, "map(...)");
            return map;
        }
        AbstractC80849q map2 = this.deeplinkRedirectResolver.resolve(url).map(new InterfaceC88525o() { // from class: com.expedia.bookings.deeplink.RootDeepLinkParserImpl.processDeeplinkWithConstraints.3
            @Override // zs3.InterfaceC88525o
            public final DeepLink apply(DeepLinkRedirectResolveData deepLinkRedirectData) {
                Intrinsics.checkNotNullParameter(deepLinkRedirectData, "deepLinkRedirectData");
                return RootDeepLinkParserImpl.this.parseUniversalDeepLink(deepLinkRedirectData, deferredDeepLink, isFromSEODeepLink);
            }
        });
        Intrinsics.checkNotNullExpressionValue(map2, "map(...)");
        return map2;
    }

    private final AbstractC80849q<DeepLink> resolveUniversalLink(HttpUrl url, String deferredDeepLink, boolean isFromSEODeepLink) {
        if (!Intrinsics.m123810e(this.buildConfigProvider.getFlavor(), "expedia")) {
            return processDeeplinkWithConstraints(url, deferredDeepLink, isFromSEODeepLink);
        }
        AbstractC80849q abstractC80849qFlatMap = this.deeplinkRedirectResolver.resolve(url).flatMap(new C111481(deferredDeepLink, isFromSEODeepLink));
        Intrinsics.checkNotNullExpressionValue(abstractC80849qFlatMap, "flatMap(...)");
        return abstractC80849qFlatMap;
    }

    private final void trackDeepLinkUri(String uriString, String deepLinkName, String deferredDeepLink) {
        URI uriCreate;
        try {
            uriCreate = URI.create(uriString);
        } catch (Exception unused) {
            uriCreate = null;
        }
        this.deepLinkLogger.logDeepLink(deepLinkName, uriString, uriCreate != null ? uriCreate.getPath() : null, uriCreate != null ? uriCreate.getHost() : null, null, MapConstants.DEFAULT_COORDINATE, false, null, deferredDeepLink);
    }

    private final void trackRedirect(DeepLinkRedirectResolveData deepLinkRedirectData, String deepLinkName, String deferredDeepLink) {
        if (!deepLinkRedirectData.isRedirect()) {
            this.deepLinkLogger.logDeepLink(deepLinkName, deepLinkRedirectData.getOriginalUrl().getUrl(), deepLinkRedirectData.getUrlToUse().encodedPath(), deepLinkRedirectData.getUrlToUse().host(), null, MapConstants.DEFAULT_COORDINATE, false, null, deferredDeepLink);
            return;
        }
        DeepLinkLogger deepLinkLogger = this.deepLinkLogger;
        String url = deepLinkRedirectData.getOriginalUrl().getUrl();
        HttpUrl redirectedUrl = deepLinkRedirectData.getRedirectedUrl();
        String strEncodedPath = redirectedUrl != null ? redirectedUrl.encodedPath() : null;
        HttpUrl redirectedUrl2 = deepLinkRedirectData.getRedirectedUrl();
        String strHost = redirectedUrl2 != null ? redirectedUrl2.host() : null;
        HttpUrl redirectedUrl3 = deepLinkRedirectData.getRedirectedUrl();
        deepLinkLogger.logDeepLink(deepLinkName, url, strEncodedPath, strHost, redirectedUrl3 != null ? redirectedUrl3.getUrl() : null, deepLinkRedirectData.getRedirectionDuration(), deepLinkRedirectData.isTimeOut(), null, deferredDeepLink);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final HttpUrl tripsItinUrlForUse(boolean isItinEmailPath, DeepLinkRedirectResolveData deepLinkRedirectData, boolean isItinSms) {
        if (isItinEmailPath) {
            return deepLinkRedirectData.getOriginalUrl();
        }
        if (isItinSms) {
            return deepLinkRedirectData.getUrlToUse();
        }
        return null;
    }

    @Override // com.expedia.bookings.deeplink.RootDeepLinkParser
    @NotNull
    public AbstractC80849q<DeepLink> parseDeepLink(String scheme, @NotNull String uriString, String deferredDeepLink, boolean isFromSEODeepLink) {
        Intrinsics.checkNotNullParameter(uriString, "uriString");
        if (scheme == null || Intrinsics.m123810e(scheme, "market")) {
            if (scheme == null) {
                DeepLinkLogger.DefaultImpls.logDeepLinkFailure$default(this.deepLinkLogger, uriString, null, "deeplink schema is null", 2, null);
            }
            return getFallbackToHomeObservableAndTrack(uriString, deferredDeepLink);
        }
        if (isUniversalLink(scheme)) {
            HttpUrl httpUrl = HttpUrl.INSTANCE.parse(uriString);
            if (httpUrl != null) {
                return resolveUniversalLink(httpUrl, deferredDeepLink, isFromSEODeepLink);
            }
            DeepLinkLogger.DefaultImpls.logDeepLinkFailure$default(this.deepLinkLogger, uriString, null, "uriString.toHttpUrlOrNull() returned null", 2, null);
            return getFallbackToHomeObservableAndTrack(uriString, deferredDeepLink);
        }
        if (!this.hobDeeplinkParser.isHOBScheme(scheme) || !this.featureSource.isFeatureEnabled(Features.INSTANCE.getAll().getProcessHOBDeepLinks())) {
            HttpUrl httpUrl2 = HttpUrl.INSTANCE.parse(this.schemeRegex.replace(uriString, Constants.HTTPS_PREFIX));
            if (httpUrl2 == null) {
                DeepLinkLogger.DefaultImpls.logDeepLinkFailure$default(this.deepLinkLogger, uriString, null, "uriString.replace(schemeRegex, HTTPS_PREFIX).toHttpUrlOrNull() returned null", 2, null);
                return getFallbackToHomeObservableAndTrack(uriString, deferredDeepLink);
            }
            DeepLink deepLink$default = DeepLinkParser.DefaultImpls.parseDeepLink$default(this.customDeepLinkParser, httpUrl2, false, 2, null);
            String simpleName = deepLink$default.getClass().getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
            trackDeepLinkUri(uriString, simpleName, deferredDeepLink);
            AbstractC80849q<DeepLink> abstractC80849qJust = AbstractC80849q.just(deepLink$default);
            Intrinsics.m123812g(abstractC80849qJust);
            return abstractC80849qJust;
        }
        HttpUrl httpUrl3 = HttpUrl.INSTANCE.parse(this.schemeRegex.replace(uriString, Constants.HTTPS_PREFIX));
        if (httpUrl3 == null) {
            DeepLinkLogger.DefaultImpls.logDeepLinkFailure$default(this.deepLinkLogger, uriString, null, "uriString.replace(schemeRegex, HTTPS_PREFIX).toHttpUrlOrNull() returned null", 2, null);
            return getFallbackToHomeObservableAndTrack(uriString, deferredDeepLink);
        }
        DeepLink deepLink$default2 = DeepLinkParser.DefaultImpls.parseDeepLink$default(this.customDeepLinkParser, httpUrl3, false, 2, null);
        if (deepLink$default2 instanceof HobDeepLink) {
            return parseDeepLink(httpUrl3.scheme(), httpUrl3.getUrl(), deferredDeepLink, isFromSEODeepLink);
        }
        String simpleName2 = deepLink$default2.getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName2, "getSimpleName(...)");
        trackDeepLinkUri(uriString, simpleName2, deferredDeepLink);
        AbstractC80849q<DeepLink> abstractC80849qJust2 = AbstractC80849q.just(deepLink$default2);
        Intrinsics.m123812g(abstractC80849qJust2);
        return abstractC80849qJust2;
    }
}
