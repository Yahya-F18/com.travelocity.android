package bg3;

import android.net.UrlQuerySanitizer;
import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: UrlUtils.kt */
@Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0015\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"", "url", "Lbg3/c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Lbg3/c;", "common_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: bg3.e */
/* loaded from: classes6.dex */
public final class C6524e {
    @NotNull
    /* renamed from: a */
    public static final ReshopTripData m28375a(@NotNull String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        UrlQuerySanitizer urlQuerySanitizer = new UrlQuerySanitizer();
        urlQuerySanitizer.registerParameter("tripId", UrlQuerySanitizer.getUrlLegal());
        urlQuerySanitizer.registerParameter("tripViewId", UrlQuerySanitizer.getUrlLegal());
        urlQuerySanitizer.registerParameter("tripItemId", UrlQuerySanitizer.getUrlLegal());
        urlQuerySanitizer.registerParameter(CancelUrlParams.airRecordLocatorParam, UrlQuerySanitizer.getUrlLegal());
        urlQuerySanitizer.registerParameter("origin", UrlQuerySanitizer.getUrlLegal());
        urlQuerySanitizer.registerParameter("destination", UrlQuerySanitizer.getUrlLegal());
        urlQuerySanitizer.registerParameter("departure", UrlQuerySanitizer.getUrlLegal());
        urlQuerySanitizer.registerParameter(CancelUrlParams.cancelTypeParam, UrlQuerySanitizer.getUrlLegal());
        urlQuerySanitizer.registerParameter(CancelUrlParams.obid, UrlQuerySanitizer.getUrlLegal());
        urlQuerySanitizer.registerParameter("product", UrlQuerySanitizer.getUrlLegal());
        urlQuerySanitizer.registerParameter(CancelUrlParams.flow, UrlQuerySanitizer.getUrlLegal());
        urlQuerySanitizer.registerParameter("path", UrlQuerySanitizer.getUrlLegal());
        urlQuerySanitizer.registerParameter(CancelUrlParams.intent, UrlQuerySanitizer.getUrlLegal());
        urlQuerySanitizer.registerParameter(CancelUrlParams.orderNumber, UrlQuerySanitizer.getUrlLegal());
        urlQuerySanitizer.registerParameter(CancelUrlParams.orderLineGuid, UrlQuerySanitizer.getUrlLegal());
        urlQuerySanitizer.parseUrl(url);
        return new ReshopTripData(urlQuerySanitizer.getValue("tripId"), urlQuerySanitizer.getValue("tripViewId"), urlQuerySanitizer.getValue("tripItemId"), urlQuerySanitizer.getValue(CancelUrlParams.airRecordLocatorParam), urlQuerySanitizer.getValue("origin"), urlQuerySanitizer.getValue("destination"), urlQuerySanitizer.getValue("departure"), urlQuerySanitizer.getValue(CancelUrlParams.cancelTypeParam), urlQuerySanitizer.getValue(CancelUrlParams.obid), urlQuerySanitizer.getValue("product"), new ReshopStrategyData(urlQuerySanitizer.getValue(CancelUrlParams.flow), urlQuerySanitizer.getValue(CancelUrlParams.intent)), urlQuerySanitizer.getValue(CancelUrlParams.orderNumber), urlQuerySanitizer.getValue(CancelUrlParams.orderLineGuid));
    }
}
