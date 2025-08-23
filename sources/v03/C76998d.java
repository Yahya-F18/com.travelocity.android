package v03;

import aq0.SignInFailed;
import av0.AppOnboardingSigninSelected;
import b01.FormFailed;
import b11.FormSubmitted;
import bq0.SignInSubmitted;
import com.expedia.bookings.launch.profilecompleteness.ProfileCompletenessPayloadDataKt;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.template.domain.ProductTemplateFailureEventKeys;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ClickstreamPayload;
import com.p063eg.clickstream.schema_v4.Event;
import cq0.SignInSucceeded;
import cv0.AppOnboardingViewed;
import d11.FormSucceeded;
import dq0.SignUpFailed;
import eq0.SignUpSubmitted;
import fq0.SignUpSucceeded;
import java.util.Map;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.C41077t;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.C41405k;
import kotlin.text.StringsKt;
import o03.ClickstreamAnalyticsData;
import org.jetbrains.annotations.NotNull;
import t03.C71301c;
import t03.C71306h;
import x01.FormPresented;
import yu0.AppOnboardingAltSigninSelected;
import zu0.AppOnboardingDismissSelected;

/* compiled from: ClickStreamAnalyticsProvider.kt */
@Metadata(m122959d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010$\n\u0002\b\u0007\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0019\u0010\b\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t\u001aY\u0010\u0015\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\n2\b\u0010\u000f\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\b\u0002\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u0019\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u000f\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b \u0010!\u001a\u000f\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b#\u0010$\u001a\u000f\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\b&\u0010'\u001a\u000f\u0010)\u001a\u00020(H\u0002¢\u0006\u0004\b)\u0010*\u001a\u000f\u0010+\u001a\u00020\nH\u0002¢\u0006\u0004\b+\u0010,\u001a\u0019\u0010.\u001a\u00020\u00132\b\u0010-\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b.\u0010/\u001a\u001b\u00100\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b0\u0010\t\"#\u00105\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0019018\u0006¢\u0006\f\n\u0004\b#\u00102\u001a\u0004\b3\u00104\"#\u00107\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u001c018\u0006¢\u0006\f\n\u0004\b&\u00102\u001a\u0004\b6\u00104¨\u00068"}, m122960d2 = {"Lv03/c;", "Lt03/c;", "naverSignInClickStreamEvent", "", "m", "(Lv03/c;Lt03/c;)V", "Lt03/h;", "ulClickStreamEvent", "l", "(Lv03/c;Lt03/h;)V", "", "eventName", ClickstreamPayload.JSON_PROPERTY_EVENT_VERSION, ProductTemplateFailureEventKeys.EVENT_TYPE, "method", "pageName", "pageNameDetailed", "Lv03/j;", "error", "", "isFailure", "e", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lv03/j;Z)Ljava/lang/String;", "Lo03/p;", "clickStreamAnalyticsData", "Lcom/eg/clickstream/schema_v4/Event;", "h", "(Lo03/p;)Lcom/eg/clickstream/schema_v4/Event;", "Lcom/eg/clickstream/schema_v5/Event;", "i", "(Lo03/p;)Lcom/eg/clickstream/schema_v5/Event;", "Lav0/a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lav0/a;", "Lyu0/a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lyu0/a;", "Lzu0/a;", "b", "()Lzu0/a;", "Lcv0/a;", "d", "()Lcv0/a;", "g", "()Ljava/lang/String;", "event", "j", "(Ljava/lang/String;)Z", "k", "", "Ljava/util/Map;", "getEventV4Map", "()Ljava/util/Map;", "eventV4Map", "getEventV5Map", "eventV5Map", "networking_release"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: v03.d */
/* loaded from: classes3.dex */
public final class C76998d {

    /* renamed from: a */
    @NotNull
    public static final Map<String, Event> f312760a = C41077t.m123594n(TuplesKt.m122991a("sign_in.succeeded", new SignInSucceeded(new cq0.Event(null, null, null, 7, null))), TuplesKt.m122991a("sign_up.succeeded", new SignUpSucceeded(new fq0.Event(null, null, null, 7, null))), TuplesKt.m122991a("sign_in.failed", new SignInFailed(new aq0.Event(null, null, null, 7, null))), TuplesKt.m122991a("sign_up.failed", new SignUpFailed(new dq0.Event(null, null, null, 7, null))), TuplesKt.m122991a("sign_in.submitted", new SignInSubmitted(new bq0.Event(null, null, null, 7, null))), TuplesKt.m122991a("sign_up.submitted", new SignUpSubmitted(new eq0.Event(null, null, null, 7, null))));

    /* renamed from: b */
    @NotNull
    public static final Map<String, com.p063eg.clickstream.schema_v5.Event> f312761b = C41077t.m123594n(TuplesKt.m122991a("form.submitted", new FormSubmitted(new b11.Event(null, null, null, null, 15, null))), TuplesKt.m122991a("form.succeeded", new FormSucceeded(new d11.Event(null, null, null, null, 15, null))), TuplesKt.m122991a("form.failed", new FormFailed(new b01.Event(null, null, null, 7, null))), TuplesKt.m122991a("app_onboarding.viewed", m241369d()), TuplesKt.m122991a("app_onboarding_dismiss.selected", m241367b()), TuplesKt.m122991a("app_onboarding_alt_signin.selected", m241366a()), TuplesKt.m122991a("app_onboarding_signin.selected", m241368c()), TuplesKt.m122991a("form.presented", new FormPresented(new x01.Event(null, null, null, null, 15, null))));

    /* renamed from: a */
    public static final AppOnboardingAltSigninSelected m241366a() {
        return new AppOnboardingAltSigninSelected(new yu0.Event(null, null, null, null, 15, null));
    }

    /* renamed from: b */
    public static final AppOnboardingDismissSelected m241367b() {
        return new AppOnboardingDismissSelected(new zu0.Event(null, null, null, null, 15, null));
    }

    /* renamed from: c */
    public static final AppOnboardingSigninSelected m241368c() {
        return new AppOnboardingSigninSelected(new av0.Event(null, null, null, null, 15, null));
    }

    /* renamed from: d */
    public static final AppOnboardingViewed m241369d() {
        return new AppOnboardingViewed(new cv0.Event(null, null, null, null, 15, null));
    }

    @NotNull
    /* renamed from: e */
    public static final String m241370e(@NotNull String eventName, @NotNull String eventVersion, @NotNull String eventType, @NotNull String method, String str, String str2, ErrorData errorData, boolean z14) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(eventVersion, "eventVersion");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(method, "method");
        if (!z14) {
            return "{\"metadata\":{\"packer_version\":\"1.0.1\"},\"events\":{\"" + eventName + "\":{\"v1\":{\"event_data\":{\"event\":{\"event_type\":\"" + eventType + "\",\"event_name\":\"" + eventName + "\",\"event_category\":\"account\",\"event_version\":\"" + eventVersion + "\"},\"experience\":{\"page_name\":\"" + str + "\",\"page_name_detailed\":\"" + str2 + "\"},\"form\":{\"form_id\":\"" + m241372g() + "\",\"form_redirect_url\":\"/service\"},\"user\":{\"authentication_method\":\"" + method + "\",\"parallax_hashed_email_address\":\"\"}}}}}}";
        }
        return "{\"metadata\":{\"packer_version\":\"1.0.1\"},\"events\":{\"" + eventName + "\":{\"v1\":{\"event_data\":{\"event\":{\"event_type\":\"" + eventType + "\",\"event_name\":\"" + eventName + "\",\"event_category\":\"account\",\"event_version\":\"" + eventVersion + "\"},\"experience\":{\"page_name\":\"" + str + "\",\"page_name_detailed\":\"" + str2 + "\"},\"error_list\":[{\"error_name\":\"" + (errorData != null ? errorData.getErrorName() : null) + "\",\"error_description\":\"" + (errorData != null ? errorData.getErrorDescription() : null) + "\",\"error_code\":\"" + (errorData != null ? errorData.getErrorCode() : null) + "\"}],\"user\":{\"authentication_method\":\"" + method + "\",\"parallax_hashed_email_address\":\"\"}}}}}}";
    }

    /* renamed from: f */
    public static /* synthetic */ String m241371f(String str, String str2, String str3, String str4, String str5, String str6, ErrorData errorData, boolean z14, int i14, Object obj) {
        if ((i14 & 32) != 0) {
            str6 = "";
        }
        return m241370e(str, str2, str3, str4, str5, str6, (i14 & 64) != 0 ? null : errorData, (i14 & 128) != 0 ? false : z14);
    }

    /* renamed from: g */
    public static final String m241372g() {
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* renamed from: h */
    public static final Event m241373h(ClickstreamAnalyticsData clickstreamAnalyticsData) {
        return f312760a.get(clickstreamAnalyticsData.getEventName());
    }

    /* renamed from: i */
    public static final com.p063eg.clickstream.schema_v5.Event m241374i(ClickstreamAnalyticsData clickstreamAnalyticsData) {
        return f312761b.get(clickstreamAnalyticsData.getEventName());
    }

    /* renamed from: j */
    public static final boolean m241375j(String str) {
        if (str == null) {
            return false;
        }
        switch (str.hashCode()) {
            case 850320901:
                return str.equals("app_onboarding_dismiss.selected");
            case 1054284441:
                return str.equals("app_onboarding.viewed");
            case 1084015243:
                return str.equals("app_onboarding_alt_signin.selected");
            case 2035175969:
                return str.equals("app_onboarding_signin.selected");
            default:
                return false;
        }
    }

    /* renamed from: k */
    public static final void m241376k(InterfaceC76997c interfaceC76997c, C71306h c71306h) {
        interfaceC76997c.sendV5ClickStreamEventWithoutTNLCheck(m241374i(c71306h.getClickStreamAnalytics()), c71306h.getClickStreamAnalytics().getPayload().toString());
    }

    /* renamed from: l */
    public static final void m241377l(@NotNull InterfaceC76997c interfaceC76997c, @NotNull C71306h ulClickStreamEvent) {
        Intrinsics.checkNotNullParameter(interfaceC76997c, "<this>");
        Intrinsics.checkNotNullParameter(ulClickStreamEvent, "ulClickStreamEvent");
        String eventName = ulClickStreamEvent.getClickStreamAnalytics().getEventName();
        Object payload = ulClickStreamEvent.getClickStreamAnalytics().getPayload();
        if (C41405k.m130399B(eventName, "form.submitted", false, 2, null) || C41405k.m130399B(eventName, "form.succeeded", false, 2, null) || C41405k.m130399B(eventName, "form.failed", false, 2, null)) {
            interfaceC76997c.sendV5ClickStreamEvent(m241374i(ulClickStreamEvent.getClickStreamAnalytics()), ulClickStreamEvent.getClickStreamAnalytics().getPayload().toString());
            return;
        }
        if (C41405k.m130399B(eventName, "form.presented", false, 2, null)) {
            if (StringsKt.m130301U(payload.toString(), ProfileCompletenessPayloadDataKt.PAGE_NAME_DETAILED_TEXT, false, 2, null)) {
                m241376k(interfaceC76997c, ulClickStreamEvent);
                return;
            } else {
                interfaceC76997c.sendV4EmptyClickStreamEvent("form.presented", ulClickStreamEvent.getClickStreamAnalytics().getPayload().toString());
                return;
            }
        }
        if (m241375j(eventName)) {
            m241376k(interfaceC76997c, ulClickStreamEvent);
        } else {
            interfaceC76997c.sendV4ClickStreamEvent(m241373h(ulClickStreamEvent.getClickStreamAnalytics()), ulClickStreamEvent.getClickStreamAnalytics().getPayload().toString());
        }
    }

    /* renamed from: m */
    public static final void m241378m(@NotNull InterfaceC76997c interfaceC76997c, @NotNull C71301c naverSignInClickStreamEvent) {
        Intrinsics.checkNotNullParameter(interfaceC76997c, "<this>");
        Intrinsics.checkNotNullParameter(naverSignInClickStreamEvent, "naverSignInClickStreamEvent");
        if (C41405k.m130399B(naverSignInClickStreamEvent.getClickStreamAnalytics().getEventName(), "form.presented", false, 2, null)) {
            interfaceC76997c.sendV4FormPresented(naverSignInClickStreamEvent.getClickStreamAnalytics().getPayload().toString());
        } else {
            interfaceC76997c.sendV4ClickStreamEventWithoutTNLCheck(m241373h(naverSignInClickStreamEvent.getClickStreamAnalytics()), naverSignInClickStreamEvent.getClickStreamAnalytics().getPayload().toString());
        }
    }
}
