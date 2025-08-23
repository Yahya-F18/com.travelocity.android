package r03;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import io.ably.lib.transport.Defaults;
import j03.IdentityFormSubmitMutation;
import j03.IdentityLayoutQuery;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import o03.ClickStreamAnalytics;
import o03.ClickstreamAnalyticsData;
import o03.ClientSideImpressionAnalytics;
import o03.ErrorFieldSummary;
import o03.IdentityAnalyticsImpressionEvent;
import o03.IdentityAnalyticsInteractionEvent;
import o03.IdentityComponentLayout;
import o03.IdentityErrorResponse;
import o03.IdentityImage;
import o03.IdentityOtherOptionsSignInAction;
import o03.IdentityResponse;
import o03.IdentityRetrieveATOResponse;
import o03.IdentitySingleColumnComponentLayout;
import o03.IdentitySuccessResponse;
import o03.Layout;
import o03.SessionAction;
import org.jetbrains.annotations.NotNull;
import v03.EventData;
import x03.EnumC81380x0;

/* compiled from: IdentityResponse.kt */
@Metadata(m122959d1 = {"\u0000¤\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0004*\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0015\u0010\b\u001a\u0004\u0018\u00010\u0007*\u0004\u0018\u00010\u0001¢\u0006\u0004\b\b\u0010\t\u001a\u0015\u0010\u000b\u001a\u0004\u0018\u00010\n*\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u000b\u0010\f\u001a\u001b\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r*\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0015\u0010\u0012\u001a\u0004\u0018\u00010\u0011*\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0015\u0010\u0015\u001a\u0004\u0018\u00010\u0014*\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0015\u0010\u0018\u001a\u0004\u0018\u00010\u0017*\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u0011\u0010\u001b\u001a\u00020\u0001*\u00020\u001a¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u0013\u0010\u001e\u001a\u0004\u0018\u00010\u001d*\u00020\u001a¢\u0006\u0004\b\u001e\u0010\u001f\u001a\u0013\u0010 \u001a\u0004\u0018\u00010\u0011*\u00020\u001a¢\u0006\u0004\b \u0010!\u001a\u0015\u0010\"\u001a\u0004\u0018\u00010\u0011*\u0004\u0018\u00010\u0007¢\u0006\u0004\b\"\u0010#\u001a\u001b\u0010$\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r*\u0004\u0018\u00010\u0007¢\u0006\u0004\b$\u0010%\u001a\u0015\u0010'\u001a\u0004\u0018\u00010&*\u0004\u0018\u00010\u0007¢\u0006\u0004\b'\u0010(\u001a\u0015\u0010)\u001a\u0004\u0018\u00010&*\u0004\u0018\u00010\n¢\u0006\u0004\b)\u0010*\u001a\u0017\u0010,\u001a\b\u0012\u0004\u0012\u00020+0\r*\u00020\n¢\u0006\u0004\b,\u0010-\u001a\u0019\u0010/\u001a\u0004\u0018\u00010.*\b\u0012\u0004\u0012\u00020+0\r¢\u0006\u0004\b/\u00100\u001a\u0015\u00102\u001a\u0004\u0018\u000101*\u0004\u0018\u00010\u0007¢\u0006\u0004\b2\u00103\u001a\u0015\u00105\u001a\u0004\u0018\u000104*\u0004\u0018\u00010\u001a¢\u0006\u0004\b5\u00106\u001a\u0013\u00108\u001a\u0004\u0018\u000104*\u000207¢\u0006\u0004\b8\u00109\u001a\u0013\u0010;\u001a\u0004\u0018\u000104*\u00020:¢\u0006\u0004\b;\u0010<\u001a\u0011\u0010?\u001a\u00020>*\u00020=¢\u0006\u0004\b?\u0010@\"\u0015\u0010D\u001a\u00020>*\u00020A8F¢\u0006\u0006\u001a\u0004\bB\u0010C¨\u0006E"}, m122960d2 = {"Lj03/b$c;", "Lo03/f4;", "h", "(Lj03/b$c;)Lo03/f4;", "Lo03/h4;", "j", "(Lo03/f4;)Lo03/h4;", "Lo03/e6;", "k", "(Lo03/f4;)Lo03/e6;", "Lo03/a2;", "g", "(Lo03/f4;)Lo03/a2;", "", "Lo03/x8$b;", "s", "(Lo03/f4;)Ljava/util/List;", "Lo03/c7;", "o", "(Lo03/f4;)Lo03/c7;", "Lo03/e6$h;", "r", "(Lo03/f4;)Lo03/e6$h;", "Lo03/e6$g;", "q", "(Lo03/f4;)Lo03/e6$g;", "Lj03/c$c;", "i", "(Lj03/c$c;)Lo03/f4;", "Lv03/l;", "u", "(Lj03/c$c;)Lv03/l;", "n", "(Lj03/c$c;)Lo03/c7;", "p", "(Lo03/e6;)Lo03/c7;", "t", "(Lo03/e6;)Ljava/util/List;", "Lo03/s;", "m", "(Lo03/e6;)Lo03/s;", "l", "(Lo03/a2;)Lo03/s;", "Lo03/a2$c;", PhoneLaunchActivity.TAG, "(Lo03/a2;)Ljava/util/List;", "Lo03/r0;", "e", "(Ljava/util/List;)Lo03/r0;", "", "d", "(Lo03/e6;)Ljava/lang/String;", "Lo03/p;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lj03/c$c;)Lo03/p;", "Lo03/t3;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lo03/t3;)Lo03/p;", "Lo03/g2;", "b", "(Lo03/g2;)Lo03/p;", "Lx03/x0;", "", "w", "(Lx03/x0;)Z", "Lj03/b$b;", Defaults.ABLY_VERSION_PARAM, "(Lj03/b$b;)Z", "isNumberCollectionEnabled", "networking_release"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: r03.c */
/* loaded from: classes3.dex */
public final class C63530c {
    /* renamed from: a */
    public static final ClickstreamAnalyticsData m197829a(IdentityLayoutQuery.IdentityLayout identityLayout) {
        EnumC81380x0 analyticsPayloadType;
        List<IdentitySuccessResponse.Analytic> listM176298a;
        IdentitySuccessResponse.Analytic analytic;
        ClickStreamAnalytics clickStreamAnalytics;
        IdentityAnalyticsImpressionEvent identityAnalyticsImpressionEvent;
        IdentitySuccessResponse identitySuccessResponseM197839k = m197839k(identityLayout != null ? m197837i(identityLayout) : null);
        if (identitySuccessResponseM197839k == null || (analyticsPayloadType = identitySuccessResponseM197839k.getAnalyticsPayloadType()) == null || !m197851w(analyticsPayloadType) || (listM176298a = identitySuccessResponseM197839k.m176298a()) == null || (analytic = (IdentitySuccessResponse.Analytic) CollectionsKt.firstOrNull(listM176298a)) == null || (clickStreamAnalytics = analytic.getClickStreamAnalytics()) == null || (identityAnalyticsImpressionEvent = clickStreamAnalytics.getIdentityAnalyticsImpressionEvent()) == null) {
            return null;
        }
        return new ClickstreamAnalyticsData(identityAnalyticsImpressionEvent.getEventName(), identityAnalyticsImpressionEvent.getEventVersion(), identityAnalyticsImpressionEvent.getPayload());
    }

    /* renamed from: b */
    public static final ClickstreamAnalyticsData m197830b(@NotNull IdentityImage identityImage) {
        ClickStreamAnalytics clickStreamAnalytics;
        IdentityAnalyticsInteractionEvent identityAnalyticsInteractionEvent;
        EnumC81380x0 analyticsPayloadType;
        Intrinsics.checkNotNullParameter(identityImage, "<this>");
        IdentityImage.OverlayToolbarAnalytic overlayToolbarAnalytic = (IdentityImage.OverlayToolbarAnalytic) CollectionsKt.firstOrNull(identityImage.m176388d());
        if (overlayToolbarAnalytic == null || (clickStreamAnalytics = overlayToolbarAnalytic.getClickStreamAnalytics()) == null || (identityAnalyticsInteractionEvent = clickStreamAnalytics.getIdentityAnalyticsInteractionEvent()) == null || (analyticsPayloadType = identityImage.getAnalyticsPayloadType()) == null || !m197851w(analyticsPayloadType)) {
            return null;
        }
        return new ClickstreamAnalyticsData(identityAnalyticsInteractionEvent.getEventName(), identityAnalyticsInteractionEvent.getEventVersion(), identityAnalyticsInteractionEvent.getPayload());
    }

    /* renamed from: c */
    public static final ClickstreamAnalyticsData m197831c(@NotNull IdentityOtherOptionsSignInAction identityOtherOptionsSignInAction) {
        IdentityOtherOptionsSignInAction.InteractionAnalytic interactionAnalytic;
        ClickStreamAnalytics clickStreamAnalytics;
        IdentityAnalyticsInteractionEvent identityAnalyticsInteractionEvent;
        EnumC81380x0 analyticsPayloadType;
        Intrinsics.checkNotNullParameter(identityOtherOptionsSignInAction, "<this>");
        List<IdentityOtherOptionsSignInAction.InteractionAnalytic> listM176924d = identityOtherOptionsSignInAction.m176924d();
        if (listM176924d == null || (interactionAnalytic = (IdentityOtherOptionsSignInAction.InteractionAnalytic) CollectionsKt.firstOrNull(listM176924d)) == null || (clickStreamAnalytics = interactionAnalytic.getClickStreamAnalytics()) == null || (identityAnalyticsInteractionEvent = clickStreamAnalytics.getIdentityAnalyticsInteractionEvent()) == null || (analyticsPayloadType = identityOtherOptionsSignInAction.getAnalyticsPayloadType()) == null || !m197851w(analyticsPayloadType)) {
            return null;
        }
        return new ClickstreamAnalyticsData(identityAnalyticsInteractionEvent.getEventName(), identityAnalyticsInteractionEvent.getEventVersion(), identityAnalyticsInteractionEvent.getPayload());
    }

    /* renamed from: d */
    public static final String m197832d(IdentitySuccessResponse identitySuccessResponse) {
        IdentitySingleColumnComponentLayout identitySingleColumnComponentLayout;
        Layout layoutM197844p = m197844p(identitySuccessResponse);
        if (layoutM197844p == null || (identitySingleColumnComponentLayout = layoutM197844p.getIdentitySingleColumnComponentLayout()) == null) {
            return null;
        }
        return identitySingleColumnComponentLayout.getEgdsElementId();
    }

    /* renamed from: e */
    public static final ErrorFieldSummary m197833e(@NotNull List<IdentityErrorResponse.ErrorField> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        if (list.isEmpty()) {
            return null;
        }
        return list.get(0).getErrorFieldSummary();
    }

    @NotNull
    /* renamed from: f */
    public static final List<IdentityErrorResponse.ErrorField> m197834f(@NotNull IdentityErrorResponse identityErrorResponse) {
        Intrinsics.checkNotNullParameter(identityErrorResponse, "<this>");
        return identityErrorResponse.m176066b();
    }

    /* renamed from: g */
    public static final IdentityErrorResponse m197835g(IdentityResponse identityResponse) {
        if (identityResponse != null) {
            return identityResponse.getIdentityErrorResponse();
        }
        return null;
    }

    /* renamed from: h */
    public static final IdentityResponse m197836h(IdentityFormSubmitMutation.IdentityFormSubmit identityFormSubmit) {
        if (identityFormSubmit != null) {
            return identityFormSubmit.getIdentityResponse();
        }
        return null;
    }

    @NotNull
    /* renamed from: i */
    public static final IdentityResponse m197837i(@NotNull IdentityLayoutQuery.IdentityLayout identityLayout) {
        Intrinsics.checkNotNullParameter(identityLayout, "<this>");
        return identityLayout.getIdentityResponse();
    }

    /* renamed from: j */
    public static final IdentityRetrieveATOResponse m197838j(IdentityResponse identityResponse) {
        if (identityResponse != null) {
            return identityResponse.getIdentityRetrieveATOResponse();
        }
        return null;
    }

    /* renamed from: k */
    public static final IdentitySuccessResponse m197839k(IdentityResponse identityResponse) {
        if (identityResponse != null) {
            return identityResponse.getIdentitySuccessResponse();
        }
        return null;
    }

    /* renamed from: l */
    public static final ClientSideImpressionAnalytics m197840l(IdentityErrorResponse identityErrorResponse) {
        IdentityErrorResponse.ClientSideImpressionEventAnalytics clientSideImpressionEventAnalytics;
        if (identityErrorResponse == null || (clientSideImpressionEventAnalytics = identityErrorResponse.getClientSideImpressionEventAnalytics()) == null) {
            return null;
        }
        return clientSideImpressionEventAnalytics.getClientSideImpressionAnalytics();
    }

    /* renamed from: m */
    public static final ClientSideImpressionAnalytics m197841m(IdentitySuccessResponse identitySuccessResponse) {
        IdentitySuccessResponse.ClientSideImpressionEventAnalytics clientSideImpressionEventAnalytics;
        if (identitySuccessResponse == null || (clientSideImpressionEventAnalytics = identitySuccessResponse.getClientSideImpressionEventAnalytics()) == null) {
            return null;
        }
        return clientSideImpressionEventAnalytics.getClientSideImpressionAnalytics();
    }

    /* renamed from: n */
    public static final Layout m197842n(@NotNull IdentityLayoutQuery.IdentityLayout identityLayout) {
        Intrinsics.checkNotNullParameter(identityLayout, "<this>");
        return m197843o(identityLayout.getIdentityResponse());
    }

    /* renamed from: o */
    public static final Layout m197843o(IdentityResponse identityResponse) {
        IdentitySuccessResponse identitySuccessResponse;
        if (identityResponse == null || (identitySuccessResponse = identityResponse.getIdentitySuccessResponse()) == null) {
            return null;
        }
        return m197844p(identitySuccessResponse);
    }

    /* renamed from: p */
    public static final Layout m197844p(IdentitySuccessResponse identitySuccessResponse) {
        IdentitySuccessResponse.IdentityComponentLayout identityComponentLayout;
        IdentityComponentLayout identityComponentLayout2;
        if (identitySuccessResponse == null || (identityComponentLayout = identitySuccessResponse.getIdentityComponentLayout()) == null || (identityComponentLayout2 = identityComponentLayout.getIdentityComponentLayout()) == null) {
            return null;
        }
        return identityComponentLayout2.getLayout();
    }

    /* renamed from: q */
    public static final IdentitySuccessResponse.LoyaltyMembershipInfo m197845q(IdentityResponse identityResponse) {
        IdentitySuccessResponse identitySuccessResponse;
        if (identityResponse == null || (identitySuccessResponse = identityResponse.getIdentitySuccessResponse()) == null) {
            return null;
        }
        return identitySuccessResponse.getLoyaltyMembershipInfo();
    }

    /* renamed from: r */
    public static final IdentitySuccessResponse.Profile m197846r(IdentityResponse identityResponse) {
        IdentitySuccessResponse identitySuccessResponse;
        if (identityResponse == null || (identitySuccessResponse = identityResponse.getIdentitySuccessResponse()) == null) {
            return null;
        }
        return identitySuccessResponse.getProfile();
    }

    /* renamed from: s */
    public static final List<SessionAction.Session> m197847s(IdentityResponse identityResponse) {
        IdentitySuccessResponse identitySuccessResponse;
        if (identityResponse == null || (identitySuccessResponse = identityResponse.getIdentitySuccessResponse()) == null) {
            return null;
        }
        return m197848t(identitySuccessResponse);
    }

    /* renamed from: t */
    public static final List<SessionAction.Session> m197848t(IdentitySuccessResponse identitySuccessResponse) {
        IdentitySuccessResponse.IdentitySessionAction identitySessionAction;
        SessionAction sessionAction;
        if (identitySuccessResponse == null || (identitySessionAction = identitySuccessResponse.getIdentitySessionAction()) == null || (sessionAction = identitySessionAction.getSessionAction()) == null) {
            return null;
        }
        return sessionAction.m177087c();
    }

    /* renamed from: u */
    public static final EventData m197849u(@NotNull IdentityLayoutQuery.IdentityLayout identityLayout) {
        Intrinsics.checkNotNullParameter(identityLayout, "<this>");
        ClientSideImpressionAnalytics clientSideImpressionAnalyticsM197841m = m197841m(m197839k(m197837i(identityLayout)));
        if (clientSideImpressionAnalyticsM197841m != null) {
            return C63528a.m197811b(clientSideImpressionAnalyticsM197841m);
        }
        return null;
    }

    /* renamed from: v */
    public static final boolean m197850v(@NotNull IdentityFormSubmitMutation.Data data) {
        IdentityResponse identityResponse;
        IdentitySuccessResponse identitySuccessResponse;
        Boolean isNumberCollectionEnabled;
        Intrinsics.checkNotNullParameter(data, "<this>");
        IdentityFormSubmitMutation.IdentityFormSubmit identityFormSubmit = data.getIdentityFormSubmit();
        if (identityFormSubmit == null || (identityResponse = identityFormSubmit.getIdentityResponse()) == null || (identitySuccessResponse = identityResponse.getIdentitySuccessResponse()) == null || (isNumberCollectionEnabled = identitySuccessResponse.getIsNumberCollectionEnabled()) == null) {
            return true;
        }
        return isNumberCollectionEnabled.booleanValue();
    }

    /* renamed from: w */
    public static final boolean m197851w(@NotNull EnumC81380x0 enumC81380x0) {
        Intrinsics.checkNotNullParameter(enumC81380x0, "<this>");
        return enumC81380x0 == EnumC81380x0.f336298g;
    }
}
