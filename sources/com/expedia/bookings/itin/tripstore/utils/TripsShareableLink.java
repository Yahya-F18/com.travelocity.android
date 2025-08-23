package com.expedia.bookings.itin.tripstore.utils;

import android.content.Context;
import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.androidcommon.socialshare.data.GrowthConstants;
import com.expedia.bookings.itin.tripstore.InviteToTripResponse;
import com.expedia.bookings.platformfeatures.duaid.DeviceUserAgentIdProvider;
import com.expedia.bookings.platformfeatures.p085di.AppString;
import com.expedia.bookings.platformfeatures.p085di.AppStrings;
import com.expedia.bookings.utils.BranchConstants;
import com.expedia.bookings.utils.Constants;
import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.flights.shared.FlightsConstants;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import io.branch.indexing.BranchUniversalObject;
import io.branch.referral.C35122c;
import io.branch.referral.util.LinkProperties;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import xt3.InterfaceC83974a;

/* compiled from: TripsShareableLink.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\t\b\u0007\u0018\u0000 )2\u00020\u0001:\u0001)BG\b\u0007\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\b\u0001\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0015\u0010\u0013J\u0017\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0017\u0010\u0013J\u0017\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0018\u0010\u0013J\u0017\u0010\u0019\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0019\u0010\u0013J\u0017\u0010\u001a\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001a\u0010\u0013J1\u0010\"\u001a\u00020!2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001d2\b\b\u0002\u0010\u001f\u001a\u00020\r2\b\b\u0002\u0010 \u001a\u00020\r¢\u0006\u0004\b\"\u0010#R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010$R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010$R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010%R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010&R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010'R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010(¨\u0006*"}, m122960d2 = {"Lcom/expedia/bookings/itin/tripstore/utils/TripsShareableLink;", "", "Lxt3/a;", "Lio/branch/referral/util/LinkProperties;", "linkPropertiesProvider", "Lio/branch/indexing/BranchUniversalObject;", "branchUniversalObjectProvider", "Landroid/content/Context;", "context", "Lcom/expedia/bookings/platformfeatures/duaid/DeviceUserAgentIdProvider;", "deviceUserAgentIdProvider", "Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "pointOfSaleSource", "", "brand", "<init>", "(Lxt3/a;Lxt3/a;Landroid/content/Context;Lcom/expedia/bookings/platformfeatures/duaid/DeviceUserAgentIdProvider;Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;Ljava/lang/String;)V", "inviteUrl", "parseInviteId", "(Ljava/lang/String;)Ljava/lang/String;", "imageUrl", "compressedImageUrl", "brandName", "createAdName", "customerAdSetName", "getBrandNameForCustomerAdName", "getBrandNameForCustomerAdSetName", "Lcom/expedia/bookings/itin/tripstore/InviteToTripResponse;", ReqResponseLog.KEY_RESPONSE, "Lio/branch/referral/c$d;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "customerPlacement", "pageName", "", "generateShortUrl", "(Lcom/expedia/bookings/itin/tripstore/InviteToTripResponse;Lio/branch/referral/c$d;Ljava/lang/String;Ljava/lang/String;)V", "Lxt3/a;", "Landroid/content/Context;", "Lcom/expedia/bookings/platformfeatures/duaid/DeviceUserAgentIdProvider;", "Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "Ljava/lang/String;", "Companion", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class TripsShareableLink {

    @NotNull
    public static final String BRAND_NAME_HCOM = "Hotels.com";

    @NotNull
    public static final String CONTROL_PARAM_INVITE_ID = "inviteId";

    @NotNull
    public static final String CUSTOMER_AD_NAME_HCOM = "Hcom";

    @NotNull
    public static final String CUSTOMER_AD_SET_NAME_HCOM = "Hotels";

    @NotNull
    public static final String PAGE_NAME_TL = "TL";

    @NotNull
    public static final String PAGE_NAME_TO = "TO";

    @NotNull
    private final InterfaceC83974a<BranchUniversalObject> branchUniversalObjectProvider;

    @NotNull
    private final String brand;

    @NotNull
    private final Context context;

    @NotNull
    private final DeviceUserAgentIdProvider deviceUserAgentIdProvider;

    @NotNull
    private final InterfaceC83974a<LinkProperties> linkPropertiesProvider;

    @NotNull
    private final PointOfSaleSource pointOfSaleSource;
    public static final int $stable = 8;

    public TripsShareableLink(@NotNull InterfaceC83974a<LinkProperties> linkPropertiesProvider, @NotNull InterfaceC83974a<BranchUniversalObject> branchUniversalObjectProvider, @NotNull Context context, @NotNull DeviceUserAgentIdProvider deviceUserAgentIdProvider, @NotNull PointOfSaleSource pointOfSaleSource, @AppString(AppStrings.BRAND) @NotNull String brand) {
        Intrinsics.checkNotNullParameter(linkPropertiesProvider, "linkPropertiesProvider");
        Intrinsics.checkNotNullParameter(branchUniversalObjectProvider, "branchUniversalObjectProvider");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(deviceUserAgentIdProvider, "deviceUserAgentIdProvider");
        Intrinsics.checkNotNullParameter(pointOfSaleSource, "pointOfSaleSource");
        Intrinsics.checkNotNullParameter(brand, "brand");
        this.linkPropertiesProvider = linkPropertiesProvider;
        this.branchUniversalObjectProvider = branchUniversalObjectProvider;
        this.context = context;
        this.deviceUserAgentIdProvider = deviceUserAgentIdProvider;
        this.pointOfSaleSource = pointOfSaleSource;
        this.brand = brand;
    }

    private final String compressedImageUrl(String imageUrl) {
        return imageUrl + "?impolicy=resizecrop&rw=1000&ra=fit";
    }

    private final String createAdName(String brandName) {
        String upperCase = brandName.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        return BranchConstants.BRAND_PREFIX + upperCase + ".OWNED.BRANCH.DEFAULT.APP-SHARELINK";
    }

    private final String customerAdSetName(String brandName) {
        Locale locale = Locale.ROOT;
        String upperCase = brandName.toUpperCase(locale);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        String twoLetterCountryCode = this.pointOfSaleSource.getPointOfSale().getTwoLetterCountryCode();
        Intrinsics.checkNotNullExpressionValue(twoLetterCountryCode, "getTwoLetterCountryCode(...)");
        String upperCase2 = twoLetterCountryCode.toUpperCase(locale);
        Intrinsics.checkNotNullExpressionValue(upperCase2, "toUpperCase(...)");
        return upperCase + FlightsConstants.MINUS_OPERATOR + upperCase2;
    }

    public static /* synthetic */ void generateShortUrl$default(TripsShareableLink tripsShareableLink, InviteToTripResponse inviteToTripResponse, C35122c.d dVar, String str, String str2, int i14, Object obj) {
        if ((i14 & 4) != 0) {
            str = "";
        }
        if ((i14 & 8) != 0) {
            str2 = "";
        }
        tripsShareableLink.generateShortUrl(inviteToTripResponse, dVar, str, str2);
    }

    private final String getBrandNameForCustomerAdName(String brand) {
        return Intrinsics.m123810e(brand, "Hotels.com") ? "Hcom" : brand;
    }

    private final String getBrandNameForCustomerAdSetName(String brand) {
        return Intrinsics.m123810e(brand, "Hotels.com") ? "Hotels" : brand;
    }

    private final String parseInviteId(String inviteUrl) {
        int iL0 = StringsKt.m130335l0(inviteUrl, "inviteId=", 0, false, 6, null);
        if (iL0 == -1) {
            return "";
        }
        String strSubstring = inviteUrl.substring(iL0 + 9);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    public final void generateShortUrl(@NotNull InviteToTripResponse response, @NotNull C35122c.d listener, @NotNull String customerPlacement, @NotNull String pageName) {
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(customerPlacement, "customerPlacement");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        BranchUniversalObject branchUniversalObject = this.branchUniversalObjectProvider.get();
        branchUniversalObject.m104766k(response.getInviteURL());
        String imageURL = response.getImageURL();
        if (imageURL != null) {
            branchUniversalObject.m104767n(compressedImageUrl(imageURL));
        }
        String message = response.getMessage();
        if (message != null) {
            branchUniversalObject.m104768o(message);
        }
        LinkProperties linkProperties = this.linkPropertiesProvider.get();
        String brandNameForCustomerAdSetName = getBrandNameForCustomerAdSetName(this.brand);
        String brandNameForCustomerAdName = getBrandNameForCustomerAdName(this.brand);
        linkProperties.m105239a("inviteId", parseInviteId(response.getInviteURL()));
        linkProperties.m105239a("~customer_ad_set_name", customerAdSetName(brandNameForCustomerAdSetName));
        linkProperties.m105239a("~customer_ad_name", createAdName(brandNameForCustomerAdName));
        linkProperties.m105239a(BranchConstants.CUSTOMER_CAMPAIGN_LABEL, BranchConstants.BRAND_KEYWORD);
        linkProperties.m105239a("$canonical_url", response.getInviteURL());
        linkProperties.m105239a("$desktop_url", response.getInviteURL());
        linkProperties.m105239a(BranchConstants.CUSTOM_WEB_ATTRIBUTE_LABEL, this.deviceUserAgentIdProvider.getGuid());
        if (customerPlacement.length() > 0) {
            linkProperties.m105239a("~customer_placement", customerPlacement);
        } else {
            int iHashCode = pageName.hashCode();
            if (iHashCode != 2680) {
                if (iHashCode != 2683) {
                    if (iHashCode == 83055 && pageName.equals(Constants.PAGE_NAME_TRIP_ITEM_DETAILS)) {
                        linkProperties.m105239a("~customer_placement", GrowthConstants.PAGE_NAME_TRIPS_ITEM_DETAILS);
                    }
                } else if (pageName.equals("TO")) {
                    linkProperties.m105239a("~customer_placement", GrowthConstants.PAGE_NAME_TRIPS_OVERVIEW);
                }
            } else if (pageName.equals("TL")) {
                linkProperties.m105239a("~customer_placement", GrowthConstants.PAGE_NAME_TRIPS_LIST);
            }
        }
        branchUniversalObject.m104757b(this.context, linkProperties, listener);
    }
}
