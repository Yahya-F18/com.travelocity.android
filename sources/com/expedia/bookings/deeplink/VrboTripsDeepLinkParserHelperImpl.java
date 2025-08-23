package com.expedia.bookings.deeplink;

import com.expedia.bookings.utils.Constants;
import com.expedia.bookings.webview.WebViewConstants;
import java.net.URL;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import okhttp3.HttpUrl;
import org.jetbrains.annotations.NotNull;

/* compiled from: VrboDeepLinkParserHelper.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016J\u0010\u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\t\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\n\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J4\u0010\f\u001a&\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\rj\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000e`\u000f2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0010¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/bookings/deeplink/VrboTripsDeepLinkParserHelperImpl;", "Lcom/expedia/bookings/deeplink/VrboDeepLinkParserHelper;", "<init>", "()V", "isVrboDeeplink", "", "url", "Lokhttp3/HttpUrl;", "isVrboSearchDeeplink", "isVrboPdpDeeplink", "convertVrboDeeplink", "isStayBotDeepLink", "getTripViewIdItemId", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "Ljava/net/URL;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class VrboTripsDeepLinkParserHelperImpl implements VrboDeepLinkParserHelper {
    @Override // com.expedia.bookings.deeplink.VrboDeepLinkParserHelper
    @NotNull
    public HttpUrl convertVrboDeeplink(@NotNull HttpUrl url) {
        Intrinsics.checkNotNullParameter(url, "url");
        String strEncodedPath = url.encodedPath();
        String str = (String) StringsKt.split$default(url.getUrl(), new String[]{url.host()}, false, 0, 6, null).get(1);
        HashMap<String, String> tripViewIdItemId = getTripViewIdItemId(url.url());
        HttpUrl.Companion companion = HttpUrl.INSTANCE;
        HttpUrl httpUrl = companion.get(Constants.HTTPS_PREFIX + url.host() + "/trips/list/1");
        String str2 = tripViewIdItemId.get("tripViewId");
        if (str2 == null) {
            str2 = "";
        }
        String str3 = tripViewIdItemId.get("tripItemId");
        String str4 = str3 != null ? str3 : "";
        if (str2.length() > 0 && str4.length() > 0) {
            if (StringsKt.m130301U(strEncodedPath, "details", false, 2, null) && StringsKt.m130301U(strEncodedPath, "guests", false, 2, null)) {
                return companion.get(Constants.HTTPS_PREFIX + url.host() + WebViewConstants.ITIN_URL + str2);
            }
            if (StringsKt.m130301U(strEncodedPath, "details", false, 2, null) && StringsKt.m130301U(str, "tripItemId", false, 2, null)) {
                return companion.get(Constants.HTTPS_PREFIX + url.host() + WebViewConstants.ITIN_URL + str2 + "/details/" + str4);
            }
            if (StringsKt.m130301U(strEncodedPath, "payments", false, 2, null) && StringsKt.m130301U(str, "tripItemId", false, 2, null)) {
                return companion.get(Constants.HTTPS_PREFIX + url.host() + WebViewConstants.ITIN_URL + str2 + "/details/" + str4 + "/pricing-and-rewards");
            }
        }
        return httpUrl;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public final HashMap<String, String> getTripViewIdItemId(URL url) {
        String query;
        List listSplit$default;
        HashMap<String, String> map = new HashMap<>();
        if (url == null || (query = url.getQuery()) == null) {
            query = "";
        }
        String str = query;
        String str2 = (String) CollectionsKt.m123365x0(StringsKt.split$default(str, new String[]{"tripViewId="}, false, 0, 6, null), 1);
        map.put("tripViewId", (str2 == null || (listSplit$default = StringsKt.split$default(str2, new String[]{"&"}, false, 0, 6, null)) == null) ? null : (String) CollectionsKt.m123365x0(listSplit$default, 0));
        if (new Regex(Constants.TRIP_URL_QUERY_REGEX1).m130253h(str)) {
            map.put("tripItemId", CollectionsKt.m123365x0(StringsKt.split$default((CharSequence) StringsKt.split$default(str, new String[]{"tripItemId="}, false, 0, 6, null).get(1), new String[]{"&"}, false, 0, 6, null), 0));
            return map;
        }
        if (new Regex(Constants.TRIP_URL_QUERY_REGEX2).m130253h(str)) {
            map.put("tripItemId", !StringsKt.m130298S0((CharSequence) StringsKt.split$default(str, new String[]{"tripItemId="}, false, 0, 6, null).get(1), new char[]{'&'}, false, 0, 6, null).isEmpty() ? (String) StringsKt.m130298S0((CharSequence) StringsKt.split$default(str, new String[]{"tripItemId="}, false, 0, 6, null).get(1), new char[]{'&'}, false, 0, 6, null).get(0) : (String) StringsKt.split$default(str, new String[]{"tripItemId="}, false, 0, 6, null).get(1));
        }
        return map;
    }

    @Override // com.expedia.bookings.deeplink.VrboDeepLinkParserHelper
    public boolean isStayBotDeepLink(@NotNull HttpUrl url) {
        Intrinsics.checkNotNullParameter(url, "url");
        String strEncodedPath = url.encodedPath();
        String strQuery = url.query();
        if (new Regex(Constants.PUSH_STAYBOT_DEEPLINK_REGEX).m130253h("/push" + strEncodedPath + "?" + strQuery)) {
            return true;
        }
        StringBuilder sb4 = new StringBuilder();
        sb4.append(strEncodedPath);
        sb4.append("?");
        sb4.append(strQuery);
        return new Regex(Constants.PUSH_STAYBOT_DEEPLINK_REGEX_LOCALE).m130253h(sb4.toString());
    }

    @Override // com.expedia.bookings.deeplink.VrboDeepLinkParserHelper
    public boolean isVrboDeeplink(HttpUrl url) {
        String strEncodedPath = url != null ? url.encodedPath() : null;
        if ((strEncodedPath != null && new Regex(Constants.CONVERSATION_PAYMENTS).m130253h(strEncodedPath)) || (strEncodedPath != null && new Regex(Constants.CONVERSATION_PAYMENTS_LOCALE).m130253h(strEncodedPath))) {
            return true;
        }
        if ((strEncodedPath != null && new Regex(Constants.CONVERSATION_DETAILS).m130253h(strEncodedPath)) || (strEncodedPath != null && new Regex(Constants.CONVERSATION_DETAILS_LOCALE).m130253h(strEncodedPath))) {
            return true;
        }
        if ((strEncodedPath != null && new Regex(Constants.CONVERSATION_BOOKINGS).m130253h(strEncodedPath)) || (strEncodedPath != null && new Regex(Constants.CONVERSATION_BOOKINGS_LOCALE).m130253h(strEncodedPath))) {
            return true;
        }
        if ((strEncodedPath == null || !new Regex(Constants.CONVERSATION_TRAVELER).m130253h(strEncodedPath)) && (strEncodedPath == null || !new Regex(Constants.CONVERSATION_TRAVELER_LOCALE).m130253h(strEncodedPath))) {
            return (strEncodedPath != null && new Regex(Constants.TRIPS_OVERVIEW).m130253h(strEncodedPath)) || (strEncodedPath != null && new Regex(Constants.TRIPS_OVERVIEW_LOCALE).m130253h(strEncodedPath));
        }
        return true;
    }

    @Override // com.expedia.bookings.deeplink.VrboDeepLinkParserHelper
    public boolean isVrboPdpDeeplink(@NotNull HttpUrl url) {
        Intrinsics.checkNotNullParameter(url, "url");
        boolean zMatches = Constants.PDP_PATTERN.matcher(url.encodedPath()).matches();
        boolean zMatches2 = Constants.PDP_MUVR_PATTERN.matcher(url.encodedPath()).matches();
        if (Constants.VR_HOST_PATTERN.matcher(url.host()).matches()) {
            return zMatches || zMatches2;
        }
        return false;
    }

    @Override // com.expedia.bookings.deeplink.VrboDeepLinkParserHelper
    public boolean isVrboSearchDeeplink(@NotNull HttpUrl url) {
        Intrinsics.checkNotNullParameter(url, "url");
        String strEncodedPath = url.encodedPath();
        return new Regex(Constants.VRBO_SEARCH_WITH_QUERY_PARAM_PATH_PATTERN).m130253h(strEncodedPath) || Constants.VRBO_SEARCH_WITH_PATH_PARAM_PATH_PREFIX.matcher(strEncodedPath).find();
    }
}
