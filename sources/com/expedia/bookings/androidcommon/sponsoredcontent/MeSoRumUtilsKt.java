package com.expedia.bookings.androidcommon.sponsoredcontent;

import com.expedia.bookings.deeplink.DeeplinkSourceInfo;
import com.expedia.bookings.deeplink.DeeplinkSourceInfoKt;
import com.expedia.cars.utils.ReqResponseLog;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.google.gson.C19427e;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41076s;
import kotlin.collections.C41077t;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import qr2.EnumC62979e;
import tj0.EnumC72665t;
import tj0.EnumC72667v;
import tj0.Error;
import tj0.InterfaceC72640c0;
import tj0.InterfaceC72669x;
import tj0.SingleAction;
import vr2.SponsoredContentAdData;

/* compiled from: MeSoRumUtils.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u001d\u001a!\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001*\u00020\u0000H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0019\u0010\b\u001a\u00020\u0002*\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t\u001a\u0011\u0010\n\u001a\u00020\u0002*\u00020\u0006¢\u0006\u0004\b\n\u0010\u000b\u001a5\u0010\u000e\u001a\u00020\r*\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00012\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000e\u0010\u000f\u001a¥\u0001\u0010\u001a\u001a\u00020\u0002*\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u00022D\u0010\u0017\u001a@\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014\u0012!\u0012\u001f\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0015¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0016\u0012\u0004\u0012\u00020\r0\u00112D\u0010\u0019\u001a@\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0018\u0012!\u0012\u001f\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0016\u0012\u0004\u0012\u00020\r0\u0011¢\u0006\u0004\b\u001a\u0010\u001b\u001aç\u0001\u0010$\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u00022\b\u0010\u001c\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u00022D\u0010\u0017\u001a@\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014\u0012!\u0012\u001f\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0015¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0016\u0012\u0004\u0012\u00020\r0\u00112D\u0010\u0019\u001a@\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(#\u0012!\u0012\u001f\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0016\u0012\u0004\u0012\u00020\r0\u0011¢\u0006\u0004\b$\u0010%\u001a=\u0010\u0019\u001a\"\u0012\u0004\u0012\u00020\u0002\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0015\u0012\u0004\u0012\u00020\r0\u00112\u0006\u0010'\u001a\u00020&2\u0006\u0010\u0010\u001a\u00020\u0002¢\u0006\u0004\b\u0019\u0010(\u001a=\u0010\u0017\u001a\"\u0012\u0004\u0012\u00020\u0002\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0015\u0012\u0004\u0012\u00020\r0\u00112\u0006\u0010'\u001a\u00020&2\u0006\u0010\u0010\u001a\u00020\u0002¢\u0006\u0004\b\u0017\u0010(\u001a\u001d\u0010+\u001a\u00020\u00022\u0006\u0010*\u001a\u00020)2\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b+\u0010,\"\u0014\u0010-\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b-\u0010.\"\u0014\u0010/\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b/\u0010.\"\u0014\u00100\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b0\u0010.\"\u001a\u00101\u001a\u00020\u00028\u0006X\u0087T¢\u0006\f\n\u0004\b1\u0010.\u0012\u0004\b2\u00103\"\u001a\u00104\u001a\u00020\u00028\u0006X\u0087T¢\u0006\f\n\u0004\b4\u0010.\u0012\u0004\b5\u00103\"\u001a\u00106\u001a\u00020\u00028\u0006X\u0087T¢\u0006\f\n\u0004\b6\u0010.\u0012\u0004\b7\u00103\"\u001a\u00108\u001a\u00020\u00028\u0006X\u0087T¢\u0006\f\n\u0004\b8\u0010.\u0012\u0004\b9\u00103\"\u001a\u0010:\u001a\u00020\u00028\u0006X\u0087T¢\u0006\f\n\u0004\b:\u0010.\u0012\u0004\b;\u00103\"\u001a\u0010<\u001a\u00020\u00028\u0006X\u0087T¢\u0006\f\n\u0004\b<\u0010.\u0012\u0004\b=\u00103\"\u001a\u0010>\u001a\u00020\u00028\u0006X\u0087T¢\u0006\f\n\u0004\b>\u0010.\u0012\u0004\b?\u00103\"\u0014\u0010@\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b@\u0010.\"\u0014\u0010A\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\bA\u0010.\"\u0014\u0010B\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\bB\u0010.\"\u0014\u0010C\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\bC\u0010.\"\u0014\u0010D\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\bD\u0010.\"\u0014\u0010E\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\bE\u0010.¨\u0006F"}, m122960d2 = {"Lvr2/a;", "", "", "", "toRumAttributes", "(Lvr2/a;)Ljava/util/Map;", "Lcom/expedia/bookings/deeplink/DeeplinkSourceInfo;", DeeplinkSourceInfoKt.DEEPLINK_SOURCE_INFO, "appendMeSoDeeplinkSourceInfoJson", "(Ljava/lang/String;Lcom/expedia/bookings/deeplink/DeeplinkSourceInfo;)Ljava/lang/String;", "getMeSoErrorMessage", "(Lcom/expedia/bookings/deeplink/DeeplinkSourceInfo;)Ljava/lang/String;", "targetScreenId", "", "addMeSoRumAttributes", "(Ljava/util/Map;Lcom/expedia/bookings/deeplink/DeeplinkSourceInfo;Ljava/lang/String;)V", "screenId", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "actionName", "", "ddAttributes", "sendCustomActionToRum", "errorCode", "sendErrorToRum", "getAdjustedSponsoredClickUrl", "(Lvr2/a;Ljava/lang/String;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;)Ljava/lang/String;", "componentId", "title", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "url", "adUrl", ReqResponseLog.KEY_TRACE_ID, "errorMessage", "getAdUrlWithSourceInfoForTracking", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;)Ljava/lang/String;", "Ltj0/c0;", "rumTrackable", "(Ltj0/c0;Ljava/lang/String;)Lkotlin/jvm/functions/Function2;", "", "isFromPackages", "getFlightsSrpBrlComponentId", "(ZI)Ljava/lang/String;", "PREFIX_", "Ljava/lang/String;", "MESO_AD_CLICKED", "ERROR_INVALID_CLICK_THROUGH_URL", "MESO_HEADING_TEXT", "getMESO_HEADING_TEXT$annotations", "()V", "MESO_CLICK_THROUGH_URL", "getMESO_CLICK_THROUGH_URL$annotations", "MESO_SCREEN", "getMESO_SCREEN$annotations", "MESO_AD_TYPE", "getMESO_AD_TYPE$annotations", "MESO_TRACE_ID", "getMESO_TRACE_ID$annotations", "MESO_TARGET_SCREEN", "getMESO_TARGET_SCREEN$annotations", "MESO_INDEX", "getMESO_INDEX$annotations", "URL", "ERROR_CODE", "ERROR_DESCRIPTION", "FLIGHTS_SRP_SCREEN_ID_FOR_ADS", "FLIGHTS_SRP_BRL_COMPONENT_ID", "PACKAGES_FLIGHT_SRP_BRL_COMPONENT_ID", "AndroidCommon_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class MeSoRumUtilsKt {

    @NotNull
    public static final String ERROR_CODE = "error_code";

    @NotNull
    public static final String ERROR_DESCRIPTION = "error_description";

    @NotNull
    public static final String ERROR_INVALID_CLICK_THROUGH_URL = "invalid_click_through_url";

    @NotNull
    private static final String FLIGHTS_SRP_BRL_COMPONENT_ID = "flights_srp_brl_";

    @NotNull
    public static final String FLIGHTS_SRP_SCREEN_ID_FOR_ADS = "flights_srp";

    @NotNull
    public static final String MESO_AD_CLICKED = "meso_ad_clicked";

    @NotNull
    public static final String MESO_AD_TYPE = "meso_ad_type";

    @NotNull
    public static final String MESO_CLICK_THROUGH_URL = "meso_click_through_url";

    @NotNull
    public static final String MESO_HEADING_TEXT = "meso_heading_text";

    @NotNull
    public static final String MESO_INDEX = "meso_index";

    @NotNull
    public static final String MESO_SCREEN = "meso_screen";

    @NotNull
    public static final String MESO_TARGET_SCREEN = "meso_target_screen";

    @NotNull
    public static final String MESO_TRACE_ID = "meso_trace_id";

    @NotNull
    private static final String PACKAGES_FLIGHT_SRP_BRL_COMPONENT_ID = "packages_flight_srp_brl_";

    @NotNull
    private static final String PREFIX_ = "meso_";

    @NotNull
    public static final String URL = "url";

    public static final void addMeSoRumAttributes(@NotNull Map<String, Object> map, DeeplinkSourceInfo deeplinkSourceInfo, String str) {
        String screenId;
        String componentId;
        Integer index;
        String traceId;
        Intrinsics.checkNotNullParameter(map, "<this>");
        String str2 = "";
        if (deeplinkSourceInfo == null || (screenId = deeplinkSourceInfo.getScreenId()) == null) {
            screenId = "";
        }
        map.put(MESO_SCREEN, screenId);
        if (deeplinkSourceInfo == null || (componentId = deeplinkSourceInfo.getComponentId()) == null) {
            componentId = "";
        }
        map.put(MESO_AD_TYPE, componentId);
        if (deeplinkSourceInfo != null && (traceId = deeplinkSourceInfo.getTraceId()) != null) {
            str2 = traceId;
        }
        map.put(MESO_TRACE_ID, str2);
        if (str != null) {
            map.put(MESO_TARGET_SCREEN, str);
        }
        map.put(MESO_INDEX, Integer.valueOf((deeplinkSourceInfo == null || (index = deeplinkSourceInfo.getIndex()) == null) ? -1 : index.intValue()));
    }

    public static /* synthetic */ void addMeSoRumAttributes$default(Map map, DeeplinkSourceInfo deeplinkSourceInfo, String str, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            str = null;
        }
        addMeSoRumAttributes(map, deeplinkSourceInfo, str);
    }

    @NotNull
    public static final String appendMeSoDeeplinkSourceInfoJson(@NotNull String str, @NotNull DeeplinkSourceInfo deeplinkSourceInfo) throws UnsupportedEncodingException {
        StringBuilder sb4;
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(deeplinkSourceInfo, "deeplinkSourceInfo");
        String strM53917x = new C19427e().m53917x(deeplinkSourceInfo);
        if (StringsKt.m130301U(str, "?", false, 2, null)) {
            sb4 = new StringBuilder();
            sb4.append(str);
            sb4.append("&");
        } else {
            sb4 = new StringBuilder();
            sb4.append(str);
            sb4.append("?");
        }
        return sb4.toString() + "deeplinkSourceInfo=" + URLEncoder.encode(strM53917x, Charsets.UTF_8.name());
    }

    @NotNull
    public static final String getAdUrlWithSourceInfoForTracking(@NotNull String screenId, String str, String str2, Integer num, String str3, String str4, String str5, @NotNull Function2<? super String, ? super Map<String, ? extends Object>, Unit> sendCustomActionToRum, @NotNull Function2<? super String, ? super Map<String, Object>, Unit> sendErrorToRum) {
        Intrinsics.checkNotNullParameter(screenId, "screenId");
        Intrinsics.checkNotNullParameter(sendCustomActionToRum, "sendCustomActionToRum");
        Intrinsics.checkNotNullParameter(sendErrorToRum, "sendErrorToRum");
        Map mapM123595o = C41077t.m123595o(TuplesKt.m122991a(MESO_HEADING_TEXT, str2), TuplesKt.m122991a(MESO_CLICK_THROUGH_URL, str4));
        DeeplinkSourceInfo deeplinkSourceInfo = new DeeplinkSourceInfo(screenId, str, str5, true, num);
        addMeSoRumAttributes$default(mapM123595o, deeplinkSourceInfo, null, 2, null);
        sendCustomActionToRum.invoke(MESO_AD_CLICKED, mapM123595o);
        if (str4 != null && !StringsKt.m130339n0(str4)) {
            return appendMeSoDeeplinkSourceInfoJson(str4, deeplinkSourceInfo);
        }
        if (str3 == null) {
            str3 = "";
        }
        mapM123595o.put("url", str3);
        sendErrorToRum.invoke(ERROR_INVALID_CLICK_THROUGH_URL, mapM123595o);
        return "";
    }

    public static /* synthetic */ String getAdUrlWithSourceInfoForTracking$default(String str, String str2, String str3, Integer num, String str4, String str5, String str6, Function2 function2, Function2 function22, int i14, Object obj) {
        if ((i14 & 4) != 0) {
            str3 = null;
        }
        if ((i14 & 8) != 0) {
            num = null;
        }
        if ((i14 & 16) != 0) {
            str4 = null;
        }
        if ((i14 & 32) != 0) {
            str5 = str4 != null ? StringsKt.m130330i1(str4, "adurl=", null, 2, null) : null;
        }
        if ((i14 & 64) != 0) {
            str6 = null;
        }
        return getAdUrlWithSourceInfoForTracking(str, str2, str3, num, str4, str5, str6, function2, function22);
    }

    @NotNull
    public static final String getAdjustedSponsoredClickUrl(@NotNull SponsoredContentAdData c78272a, @NotNull String screenId, @NotNull Function2<? super String, ? super Map<String, ? extends Object>, Unit> sendCustomActionToRum, @NotNull Function2<? super String, ? super Map<String, Object>, Unit> sendErrorToRum) {
        Intrinsics.checkNotNullParameter(c78272a, "<this>");
        Intrinsics.checkNotNullParameter(screenId, "screenId");
        Intrinsics.checkNotNullParameter(sendCustomActionToRum, "sendCustomActionToRum");
        Intrinsics.checkNotNullParameter(sendErrorToRum, "sendErrorToRum");
        EnumC62979e enumC62979eM245925d = c78272a.getSponsoredContentRumAdType();
        return getAdUrlWithSourceInfoForTracking(screenId, enumC62979eM245925d != null ? enumC62979eM245925d.name() : null, c78272a.getTitle(), c78272a.getIndex(), c78272a.getUrl(), c78272a.getActionUrl(), c78272a.getTraceId(), sendCustomActionToRum, sendErrorToRum);
    }

    @NotNull
    public static final String getFlightsSrpBrlComponentId(boolean z14, int i14) {
        if (z14) {
            return PACKAGES_FLIGHT_SRP_BRL_COMPONENT_ID + i14;
        }
        return FLIGHTS_SRP_BRL_COMPONENT_ID + i14;
    }

    @NotNull
    public static final String getMeSoErrorMessage(@NotNull DeeplinkSourceInfo deeplinkSourceInfo) {
        Intrinsics.checkNotNullParameter(deeplinkSourceInfo, "<this>");
        return deeplinkSourceInfo.getScreenId() + "_" + deeplinkSourceInfo.getComponentId() + "_click_error";
    }

    @NotNull
    public static final Function2<String, Map<String, ? extends Object>, Unit> sendCustomActionToRum(@NotNull final InterfaceC72640c0 rumTrackable, @NotNull final String screenId) {
        Intrinsics.checkNotNullParameter(rumTrackable, "rumTrackable");
        Intrinsics.checkNotNullParameter(screenId, "screenId");
        return new Function2() { // from class: com.expedia.bookings.androidcommon.sponsoredcontent.b
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return MeSoRumUtilsKt.sendCustomActionToRum$lambda$2(rumTrackable, screenId, (String) obj, (Map) obj2);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit sendCustomActionToRum$lambda$2(InterfaceC72640c0 interfaceC72640c0, String str, String actionName, Map ddAttributes) {
        Intrinsics.checkNotNullParameter(actionName, "actionName");
        Intrinsics.checkNotNullParameter(ddAttributes, "ddAttributes");
        interfaceC72640c0.trackEvent(new SingleAction(str, EnumC72665t.f293440i, actionName, C41076s.m123584f(TuplesKt.m122991a(InterfaceC72669x.a.f293467g, ddAttributes))));
        return Unit.f159932a;
    }

    @NotNull
    public static final Function2<String, Map<String, ? extends Object>, Unit> sendErrorToRum(@NotNull final InterfaceC72640c0 rumTrackable, @NotNull final String screenId) {
        Intrinsics.checkNotNullParameter(rumTrackable, "rumTrackable");
        Intrinsics.checkNotNullParameter(screenId, "screenId");
        return new Function2() { // from class: com.expedia.bookings.androidcommon.sponsoredcontent.a
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return MeSoRumUtilsKt.sendErrorToRum$lambda$1(rumTrackable, screenId, (String) obj, (Map) obj2);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit sendErrorToRum$lambda$1(InterfaceC72640c0 interfaceC72640c0, String str, String errorMessage, Map ddAttributes) {
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        Intrinsics.checkNotNullParameter(ddAttributes, "ddAttributes");
        interfaceC72640c0.trackEvent(new Error(str, C41076s.m123584f(TuplesKt.m122991a(InterfaceC72669x.a.f293467g, ddAttributes)), errorMessage, EnumC72667v.f293448d, null));
        return Unit.f159932a;
    }

    @Deprecated
    @NotNull
    public static final Map<String, Object> toRumAttributes(@NotNull SponsoredContentAdData c78272a) {
        Intrinsics.checkNotNullParameter(c78272a, "<this>");
        return C41077t.m123595o(TuplesKt.m122991a(MESO_HEADING_TEXT, c78272a.getTitle()), TuplesKt.m122991a(MESO_CLICK_THROUGH_URL, c78272a.getActionUrl()), TuplesKt.m122991a(MESO_TRACE_ID, c78272a.getTraceId()), TuplesKt.m122991a(MESO_INDEX, c78272a.getIndex()));
    }

    public static /* synthetic */ void getMESO_AD_TYPE$annotations() {
    }

    public static /* synthetic */ void getMESO_CLICK_THROUGH_URL$annotations() {
    }

    public static /* synthetic */ void getMESO_HEADING_TEXT$annotations() {
    }

    public static /* synthetic */ void getMESO_INDEX$annotations() {
    }

    public static /* synthetic */ void getMESO_SCREEN$annotations() {
    }

    public static /* synthetic */ void getMESO_TARGET_SCREEN$annotations() {
    }

    public static /* synthetic */ void getMESO_TRACE_ID$annotations() {
    }
}
