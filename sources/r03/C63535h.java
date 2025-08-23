package r03;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import java.net.URI;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.C41405k;
import kotlin.text.StringsKt;
import o03.SessionAction;
import o03.TierMaintenanceAndProgressCriteria;
import o03.TravelerLoyaltyAmount;
import o03.TravelerLoyaltyMembershipInfo;
import o03.TravelerProfile;
import okhttp3.Cookie;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import t03.ULLoyaltyMembershipInfo;
import t03.ULLoyaltyMonetaryValue;
import t03.ULLoyaltyTierCreditsInfo;
import t03.ULProfile;
import t03.ULUserSession;

/* compiled from: ULUserSessionExtensions.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0015\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0011\u0010\u0005\u001a\u00020\u0000*\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0019\u0010\t\u001a\u00020\u0000*\b\u0012\u0004\u0012\u00020\b0\u0007H\u0002¢\u0006\u0004\b\t\u0010\n\u001a\u0019\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\u0007*\u00020\u0000H\u0002¢\u0006\u0004\b\u000b\u0010\f\u001a\u0011\u0010\r\u001a\u00020\u0000*\u00020\b¢\u0006\u0004\b\r\u0010\u000e\u001a)\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u0007*\b\u0012\u0004\u0012\u00020\b0\u00072\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u001f\u0010\u0013\u001a\u0004\u0018\u00010\u0010*\u00020\b2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u0000*\u00020\u0000¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u0011\u0010\u001d\u001a\u00020\u001c*\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u0011\u0010!\u001a\u00020 *\u00020\u001f¢\u0006\u0004\b!\u0010\"¨\u0006#"}, m122960d2 = {"", "userSessionString", "Lt03/w;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Lt03/w;", "i", "(Lt03/w;)Ljava/lang/String;", "", "Lo03/x8$b;", "g", "(Ljava/util/List;)Ljava/lang/String;", "j", "(Ljava/lang/String;)Ljava/util/List;", "h", "(Lo03/x8$b;)Ljava/lang/String;", "domainURL", "Lokhttp3/Cookie;", "e", "(Ljava/util/List;Ljava/lang/String;)Ljava/util/List;", "b", "(Lo03/x8$b;Ljava/lang/String;)Lokhttp3/Cookie;", "expires", "", "d", "(Ljava/lang/String;)Ljava/lang/Long;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/String;)Ljava/lang/String;", "Lo03/na;", "Lt03/p;", "l", "(Lo03/na;)Lt03/p;", "Lo03/ia;", "Lt03/l;", "k", "(Lo03/ia;)Lt03/l;", "networking_release"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: r03.h */
/* loaded from: classes3.dex */
public final class C63535h {
    @NotNull
    /* renamed from: a */
    public static final ULUserSession m197860a(@NotNull String userSessionString) throws JSONException {
        Intrinsics.checkNotNullParameter(userSessionString, "userSessionString");
        String string = new JSONObject(userSessionString).getString("sessionCookies");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return new ULUserSession(m197869j(string), null, 2, null);
    }

    /* renamed from: b */
    public static final Cookie m197861b(@NotNull SessionAction.Session session, String str) {
        Intrinsics.checkNotNullParameter(session, "<this>");
        try {
            Cookie.Builder builder = new Cookie.Builder();
            builder.value(session.getValue());
            builder.name(session.getName());
            if (str == null) {
                str = StringsKt.m130280D0(session.getDomain(), TypeaheadConstants.DOT_VALUE);
            }
            builder.domain(str);
            builder.path(session.getPath());
            Long lM197863d = m197863d(session.getExpires());
            if (lM197863d != null) {
                builder.expiresAt(lM197863d.longValue());
            }
            if (session.getHttpOnly()) {
                builder.httpOnly();
            }
            if (session.getSecure()) {
                builder.secure();
            }
            return builder.build();
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: c */
    public static final String m197862c(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        URI uri = new URI(str);
        try {
            String host = uri.getHost();
            String host2 = uri.getHost();
            Intrinsics.checkNotNullExpressionValue(host2, "getHost(...)");
            if (!C41405k.m130413P(host2, "www.", false, 2, null)) {
                return host;
            }
            Intrinsics.m123812g(host);
            String strSubstring = host.substring(4);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            return strSubstring;
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: d */
    public static final Long m197863d(String str) {
        if (str != null) {
            try {
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("dd MMM yyyy HH:mm:ss ZZZ", Locale.getDefault());
                simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
                Date date = simpleDateFormat.parse(str, new ParsePosition(4));
                if (date != null) {
                    return Long.valueOf(date.getTime());
                }
            } catch (Exception unused) {
            }
        }
        return null;
    }

    @NotNull
    /* renamed from: e */
    public static final List<Cookie> m197864e(@NotNull List<SessionAction.Session> list, String str) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            Cookie cookieM197861b = m197861b((SessionAction.Session) it.next(), str);
            if (cookieM197861b != null) {
                arrayList.add(cookieM197861b);
            }
        }
        return arrayList;
    }

    /* renamed from: f */
    public static /* synthetic */ List m197865f(List list, String str, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = null;
        }
        return m197864e(list, str);
    }

    /* renamed from: g */
    public static final String m197866g(List<SessionAction.Session> list) {
        JSONArray jSONArray = new JSONArray();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            jSONArray.put(m197867h((SessionAction.Session) it.next()));
        }
        String string = jSONArray.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @NotNull
    /* renamed from: h */
    public static final String m197867h(@NotNull SessionAction.Session session) throws JSONException {
        Intrinsics.checkNotNullParameter(session, "<this>");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("name", session.getName());
        jSONObject.put("value", session.getValue());
        jSONObject.put("domain", session.getDomain());
        jSONObject.put("expires", session.getExpires());
        jSONObject.put("httpOnly", session.getHttpOnly());
        jSONObject.put("maxAge", session.getMaxAge());
        jSONObject.put("path", session.getPath());
        jSONObject.put("secure", session.getSecure());
        String string = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @NotNull
    /* renamed from: i */
    public static final String m197868i(@NotNull ULUserSession uLUserSession) throws JSONException {
        Intrinsics.checkNotNullParameter(uLUserSession, "<this>");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("sessionCookies", m197866g(uLUserSession.m223036a()));
        String string = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* renamed from: j */
    public static final List<SessionAction.Session> m197869j(String str) throws JSONException {
        String str2;
        ArrayList arrayList = new ArrayList();
        JSONArray jSONArray = new JSONArray(str);
        int length = jSONArray.length();
        for (int i14 = 0; i14 < length; i14++) {
            Object obj = jSONArray.get(i14);
            Intrinsics.m123813h(obj, "null cannot be cast to non-null type kotlin.String");
            JSONObject jSONObject = new JSONObject((String) obj);
            try {
                str2 = (String) jSONObject.get("expires");
            } catch (JSONException unused) {
                str2 = null;
            }
            String str3 = str2;
            Object obj2 = jSONObject.get("name");
            Intrinsics.m123813h(obj2, "null cannot be cast to non-null type kotlin.String");
            String str4 = (String) obj2;
            Object obj3 = jSONObject.get("value");
            Intrinsics.m123813h(obj3, "null cannot be cast to non-null type kotlin.String");
            String str5 = (String) obj3;
            Object obj4 = jSONObject.get("domain");
            Intrinsics.m123813h(obj4, "null cannot be cast to non-null type kotlin.String");
            String str6 = (String) obj4;
            Object obj5 = jSONObject.get("httpOnly");
            Intrinsics.m123813h(obj5, "null cannot be cast to non-null type kotlin.Boolean");
            boolean zBooleanValue = ((Boolean) obj5).booleanValue();
            Object obj6 = jSONObject.get("maxAge");
            Intrinsics.m123813h(obj6, "null cannot be cast to non-null type kotlin.String");
            Object obj7 = jSONObject.get("path");
            Intrinsics.m123813h(obj7, "null cannot be cast to non-null type kotlin.String");
            Object obj8 = jSONObject.get("secure");
            Intrinsics.m123813h(obj8, "null cannot be cast to non-null type kotlin.Boolean");
            arrayList.add(new SessionAction.Session(str4, str5, str6, str3, zBooleanValue, (String) obj6, (String) obj7, ((Boolean) obj8).booleanValue()));
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: k */
    public static final ULLoyaltyMembershipInfo m197870k(@NotNull TravelerLoyaltyMembershipInfo travelerLoyaltyMembershipInfo) {
        TierMaintenanceAndProgressCriteria tierMaintenanceAndProgressCriteria;
        TierMaintenanceAndProgressCriteria tierMaintenanceAndProgressCriteria2;
        TravelerLoyaltyAmount travelerLoyaltyAmount;
        TravelerLoyaltyAmount travelerLoyaltyAmount2;
        TravelerLoyaltyAmount travelerLoyaltyAmount3;
        TierMaintenanceAndProgressCriteria tierMaintenanceAndProgressCriteria3;
        TierMaintenanceAndProgressCriteria tierMaintenanceAndProgressCriteria4;
        Intrinsics.checkNotNullParameter(travelerLoyaltyMembershipInfo, "<this>");
        String bookingCurrency = travelerLoyaltyMembershipInfo.getBookingCurrency();
        TravelerLoyaltyMembershipInfo.CurrentLoyaltyTierCredits currentLoyaltyTierCredits = travelerLoyaltyMembershipInfo.getCurrentLoyaltyTierCredits();
        Integer hotelNights = (currentLoyaltyTierCredits == null || (tierMaintenanceAndProgressCriteria4 = currentLoyaltyTierCredits.getTierMaintenanceAndProgressCriteria()) == null) ? null : tierMaintenanceAndProgressCriteria4.getHotelNights();
        TravelerLoyaltyMembershipInfo.CurrentLoyaltyTierCredits currentLoyaltyTierCredits2 = travelerLoyaltyMembershipInfo.getCurrentLoyaltyTierCredits();
        ULLoyaltyTierCreditsInfo uLLoyaltyTierCreditsInfo = new ULLoyaltyTierCreditsInfo(hotelNights, (currentLoyaltyTierCredits2 == null || (tierMaintenanceAndProgressCriteria3 = currentLoyaltyTierCredits2.getTierMaintenanceAndProgressCriteria()) == null) ? null : tierMaintenanceAndProgressCriteria3.getTierName());
        String tierName = null;
        String enrolledInRewardsDate = travelerLoyaltyMembershipInfo.getEnrolledInRewardsDate();
        Boolean isAllowedToShopWithPoints = travelerLoyaltyMembershipInfo.getIsAllowedToShopWithPoints();
        boolean loyaltyMembershipActive = travelerLoyaltyMembershipInfo.getLoyaltyMembershipActive();
        TravelerLoyaltyMembershipInfo.LoyaltyMonetaryValue loyaltyMonetaryValue = travelerLoyaltyMembershipInfo.getLoyaltyMonetaryValue();
        String amount = (loyaltyMonetaryValue == null || (travelerLoyaltyAmount3 = loyaltyMonetaryValue.getTravelerLoyaltyAmount()) == null) ? null : travelerLoyaltyAmount3.getAmount();
        TravelerLoyaltyMembershipInfo.LoyaltyMonetaryValue loyaltyMonetaryValue2 = travelerLoyaltyMembershipInfo.getLoyaltyMonetaryValue();
        String currencyCode = (loyaltyMonetaryValue2 == null || (travelerLoyaltyAmount2 = loyaltyMonetaryValue2.getTravelerLoyaltyAmount()) == null) ? null : travelerLoyaltyAmount2.getCurrencyCode();
        TravelerLoyaltyMembershipInfo.LoyaltyMonetaryValue loyaltyMonetaryValue3 = travelerLoyaltyMembershipInfo.getLoyaltyMonetaryValue();
        ULLoyaltyMonetaryValue uLLoyaltyMonetaryValue = new ULLoyaltyMonetaryValue(amount, currencyCode, (loyaltyMonetaryValue3 == null || (travelerLoyaltyAmount = loyaltyMonetaryValue3.getTravelerLoyaltyAmount()) == null) ? null : travelerLoyaltyAmount.getFormattedPrice());
        Double loyaltyPointsAvailable = travelerLoyaltyMembershipInfo.getLoyaltyPointsAvailable();
        Double loyaltyPointsPending = travelerLoyaltyMembershipInfo.getLoyaltyPointsPending();
        String membershipTierName = travelerLoyaltyMembershipInfo.getMembershipTierName();
        TravelerLoyaltyMembershipInfo.TierProgressionCredit tierProgressionCredit = travelerLoyaltyMembershipInfo.getTierProgressionCredit();
        Integer hotelNights2 = (tierProgressionCredit == null || (tierMaintenanceAndProgressCriteria2 = tierProgressionCredit.getTierMaintenanceAndProgressCriteria()) == null) ? null : tierMaintenanceAndProgressCriteria2.getHotelNights();
        TravelerLoyaltyMembershipInfo.TierProgressionCredit tierProgressionCredit2 = travelerLoyaltyMembershipInfo.getTierProgressionCredit();
        if (tierProgressionCredit2 != null && (tierMaintenanceAndProgressCriteria = tierProgressionCredit2.getTierMaintenanceAndProgressCriteria()) != null) {
            tierName = tierMaintenanceAndProgressCriteria.getTierName();
        }
        return new ULLoyaltyMembershipInfo(bookingCurrency, uLLoyaltyTierCreditsInfo, enrolledInRewardsDate, isAllowedToShopWithPoints, loyaltyMembershipActive, uLLoyaltyMonetaryValue, loyaltyPointsAvailable, loyaltyPointsPending, membershipTierName, new ULLoyaltyTierCreditsInfo(hotelNights2, tierName), travelerLoyaltyMembershipInfo.getIsUserOneKey());
    }

    @NotNull
    /* renamed from: l */
    public static final ULProfile m197871l(@NotNull TravelerProfile travelerProfile) {
        Intrinsics.checkNotNullParameter(travelerProfile, "<this>");
        return new ULProfile(travelerProfile.getTuid(), travelerProfile.getExpUserId(), travelerProfile.getFirstName(), travelerProfile.getMiddleName(), travelerProfile.getLastName(), travelerProfile.getEmailAddress());
    }
}
