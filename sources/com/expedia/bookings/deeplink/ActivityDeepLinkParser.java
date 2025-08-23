package com.expedia.bookings.deeplink;

import com.expedia.bookings.C9869R;
import com.expedia.bookings.androidcommon.navigation.TripsAction;
import com.expedia.bookings.androidcommon.navigation.TripsViewArgs;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.extensions.StringExtensionsKt;
import com.expedia.bookings.sdui.deeplink.TripsDeepLink;
import com.expedia.bookings.utils.CityStrUtils;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookings.utils.ShoppingDeeplinkValues;
import com.expedia.bookings.utils.Strings;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import ma.AbstractC46506w0;
import md0.ActivityDestinationInput;
import md0.CoordinatesInput;
import okhttp3.HttpUrl;
import org.jetbrains.annotations.NotNull;

/* compiled from: ActivityDeepLinkParser.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J9\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\n\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\b2\b\u0010\f\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0017R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lcom/expedia/bookings/deeplink/ActivityDeepLinkParser;", "Lcom/expedia/bookings/deeplink/DeepLinkParser;", "Lcom/expedia/bookings/deeplink/PointOfSaleDateFormatSource;", "dateFormatter", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringSource", "<init>", "(Lcom/expedia/bookings/deeplink/PointOfSaleDateFormatSource;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;)V", "", ShoppingDeeplinkValues.PARAMS_COORDINATES, "rid", "regionId", "location", "Lmd0/e1;", "getDestinationInput", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lmd0/e1;", "Lokhttp3/HttpUrl;", "url", "", "isFromSEODeepLink", "Lcom/expedia/bookings/deeplink/DeepLink;", "parseDeepLink", "(Lokhttp3/HttpUrl;Z)Lcom/expedia/bookings/deeplink/DeepLink;", "Lcom/expedia/bookings/deeplink/PointOfSaleDateFormatSource;", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class ActivityDeepLinkParser implements DeepLinkParser {
    public static final int $stable = 8;

    @NotNull
    private final PointOfSaleDateFormatSource dateFormatter;

    @NotNull
    private final StringSource stringSource;

    public ActivityDeepLinkParser(@NotNull PointOfSaleDateFormatSource dateFormatter, @NotNull StringSource stringSource) {
        Intrinsics.checkNotNullParameter(dateFormatter, "dateFormatter");
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        this.dateFormatter = dateFormatter;
        this.stringSource = stringSource;
    }

    private final ActivityDestinationInput getDestinationInput(String latLong, String rid, String regionId, String location) {
        List listS0 = latLong != null ? StringsKt.m130298S0(latLong, new char[]{','}, false, 0, 6, null) : null;
        CoordinatesInput coordinatesInput = (listS0 == null || listS0.size() != 2) ? null : new CoordinatesInput(Double.parseDouble((String) listS0.get(0)), Double.parseDouble((String) listS0.get(1)));
        String str = Strings.isNotEmpty(rid) ? rid : Strings.isNotEmpty(regionId) ? regionId : null;
        String cityName = location != null ? CityStrUtils.formatCityName(location) : null;
        if (coordinatesInput == null && str == null && cityName == null) {
            return null;
        }
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        return new ActivityDestinationInput(companion.m146519c(coordinatesInput), null, null, companion.m146519c(str), companion.m146519c(cityName), null, 38, null);
    }

    @Override // com.expedia.bookings.deeplink.DeepLinkParser
    @NotNull
    public DeepLink parseDeepLink(@NotNull HttpUrl url, boolean isFromSEODeepLink) {
        String strQueryParameter;
        List<String> listMo130233c;
        Intrinsics.checkNotNullParameter(url, "url");
        if (url.pathSegments().contains("flight-add-ons")) {
            List<String> listPathSegments = url.pathSegments();
            ArrayList arrayList = new ArrayList();
            for (Object obj : listPathSegments) {
                if (!StringsKt.m130339n0((CharSequence) obj)) {
                    arrayList.add(obj);
                }
            }
            int size = arrayList.size() - 1;
            String str = (String) ((size < 0 || size >= arrayList.size()) ? "" : arrayList.get(size));
            String strQueryParameter2 = url.queryParameter("trip_vid");
            String str2 = strQueryParameter2 == null ? "" : strQueryParameter2;
            String strQueryParameter3 = url.queryParameter("pid");
            String str3 = strQueryParameter3 == null ? "" : strQueryParameter3;
            String strQueryParameter4 = url.queryParameter("ln");
            new TripsDeepLink(new TripsAction.DeepLinkAction(new TripsViewArgs.TripsModal(new TripsViewArgs.PostAncillary("", str, str2, str3, strQueryParameter4 != null ? StringsKt.toIntOrNull(strQueryParameter4) : null, url.queryParameter("ancillary")))));
        }
        if (url.pathSegments().contains("voucher")) {
            String strQueryParameter5 = url.queryParameter("id");
            String strQueryParameter6 = url.queryParameter("tripid");
            return (strQueryParameter5 == null || StringsKt.m130339n0(strQueryParameter5) || strQueryParameter6 == null || StringsKt.m130339n0(strQueryParameter6)) ? new WebDeepLink(url.getUrl(), this.stringSource.fetch(C9869R.string.itin_lx_redeem_voucher)) : new TripsDeepLink(new TripsAction.DeepLinkAction(new TripsViewArgs.ItemVoucher(strQueryParameter6, strQueryParameter5)));
        }
        ActivityDeepLink activityDeepLink = new ActivityDeepLink();
        Pattern patternCompile = Pattern.compile("/[^\\.]+\\.a(\\d+)\\.(aktiviteter-detaljer|activity-details|oplysninger-om-aktivitet|aktivitetsinfo)");
        String strEncodedPath = url.encodedPath();
        Locale ROOT = Locale.ROOT;
        Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
        String lowerCase = strEncodedPath.toLowerCase(ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        Matcher matcher = patternCompile.matcher(lowerCase);
        if (matcher.find()) {
            activityDeepLink.setActivityID(matcher.group(1));
        }
        String dateFormatForPOS = this.dateFormatter.getDateFormatForPOS(url.host());
        String strQueryParameter7 = url.queryParameter("startDate");
        activityDeepLink.setStartDate(strQueryParameter7 != null ? StringExtensionsKt.toLocalDate(strQueryParameter7, dateFormatForPOS) : null);
        String strQueryParameter8 = url.queryParameter("endDate");
        activityDeepLink.setEndDate(strQueryParameter8 != null ? StringExtensionsKt.toLocalDate(strQueryParameter8, dateFormatForPOS) : null);
        MatchResult matchResultM130247d = Regex.m130247d(new Regex("[?&]filter\\.categories=([^&]*)"), url.getUrl(), 0, 2, null);
        if (matchResultM130247d == null || (listMo130233c = matchResultM130247d.mo130233c()) == null || (strQueryParameter = listMo130233c.get(1)) == null) {
            strQueryParameter = url.queryParameter(Constants.DEEPLINK_CATEGORIES_KEY);
        }
        activityDeepLink.setFilters(strQueryParameter);
        activityDeepLink.setRfrr(url.queryParameter("rfrr"));
        activityDeepLink.setMcicid(url.queryParameter("MCICID"));
        activityDeepLink.setDestinationInput(getDestinationInput(url.queryParameter(ShoppingDeeplinkValues.PARAMS_COORDINATES), url.queryParameter("rid"), url.queryParameter("regionId"), url.queryParameter("location")));
        if (url.querySize() == 0) {
            activityDeepLink.setBaseURL(true);
        }
        return activityDeepLink;
    }
}
