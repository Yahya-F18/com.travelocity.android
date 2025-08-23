package be;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import de.CouponRedemption;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import ma.C46463b;
import ma.C46466c0;
import ma.C46499t;
import ma.InterfaceC46460a;
import ma.InterfaceC46494q0;
import md0.ContextInput;
import md0.CouponIdentifierInput;
import md0.sd2;
import org.jetbrains.annotations.NotNull;
import p060ce.C8006k;
import p060ce.C8008m;
import p239fe.C27037c;
import qa.InterfaceC62145g;

/* compiled from: RemoveCouponMutation.kt */
@Metadata(m122959d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0011\b\u0087\b\u0018\u0000 62\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003-0*B?\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0010\u000b\u001a\u00020\u0004\u0012\u0006\u0010\f\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0011\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0012\u0010\u0010J'\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\"\u0010\u0010J\u0010\u0010$\u001a\u00020#HÖ\u0001¢\u0006\u0004\b$\u0010%J\u001a\u0010(\u001a\u00020\u00172\b\u0010'\u001a\u0004\u0018\u00010&HÖ\u0003¢\u0006\u0004\b(\u0010)R\u001f\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00038\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b*\u0010,R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b-\u0010/R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b0\u00102R\u0017\u0010\u000b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b3\u0010\u0010R\u0017\u0010\f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b5\u00104\u001a\u0004\b5\u0010\u0010¨\u00067"}, m122960d2 = {"Lbe/c;", "Lma/q0;", "Lbe/c$b;", "Lma/w0;", "", "checkoutURL", "Lmd0/u40;", "context", "", "Lmd0/y50;", "coupons", "sessionId", "sessionToken", "<init>", "(Lma/w0;Lmd0/u40;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lma/w0;", "()Lma/w0;", "b", "Lmd0/u40;", "()Lmd0/u40;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "d", "Ljava/lang/String;", "e", PhoneLaunchActivity.TAG, "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: be.c, reason: from toString */
/* loaded from: classes12.dex */
public final /* data */ class RemoveCouponMutation implements InterfaceC46494q0<Data> {

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: g */
    public static final int f33463g = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> checkoutURL;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<CouponIdentifierInput> coupons;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String sessionId;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String sessionToken;

    /* compiled from: RemoveCouponMutation.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lbe/c$a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: be.c$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m27944a() {
            return "mutation RemoveCoupon($checkoutURL: String, $context: ContextInput!, $coupons: [CouponIdentifierInput!]!, $sessionId: String!, $sessionToken: String!) { removeCoupon(checkoutURL: $checkoutURL, context: $context, coupons: $coupons, sessionId: $sessionId, sessionToken: $sessionToken) { __typename ...couponRedemption } }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment egdsDismissAction on EGDSDismissAction { accessibility analytics { __typename ...clientSideAnalytics } label }  fragment icon on Icon { id description size token theme title spotLight }  fragment httpURI on HttpURI { value relativePath }  fragment illustration on Illustration { url id description egdsElementId }  fragment egdsStandardMessagingCard on EGDSStandardMessagingCard { message heading dismiss { __typename ...egdsDismissAction } graphic { __typename ... on Icon { __typename ...icon } ... on Mark { id description token markUrl: url { __typename ...httpURI } } ... on Illustration { __typename ...illustration } } rightIcon { __typename ...icon } links { text disabled size action { target resource { value } } } buttons { __typename ... on UIPrimaryButton { buttonAction: action { __typename ... on UILinkAction { target buttonLinkResource: resource { value } analytics { __typename ...clientSideAnalytics } } } primary accessibility } } background impressionTracking { __typename ...clientSideAnalytics } themes }  fragment appliedCouponCard on AppliedCouponDetail { displayInfo { __typename ...egdsStandardMessagingCard } instanceId code }  fragment egdsDialogToolbar on EGDSDialogToolbar { closeText title }  fragment applyV2Button on UIPrimaryButton { accessibility primary }  fragment egdsRegexInputValidation on EGDSRegexInputValidation { errorMessage pattern }  fragment iconFragment on Icon { description id token size theme spotLight title withBackground }  fragment egdsTextInputField on EGDSTextInputField { autofill egdsElementId errorMessage instructions label validations { __typename ...egdsRegexInputValidation } leftIcon { __typename ...iconFragment } placeholder readOnly required rightIcon { __typename ...iconFragment } value }  fragment geoURI on GeoURI { latitude longitude uncertainty }  fragment mailToURI on MailToURI { emailAddress }  fragment telURI on TelURI { phoneNumber }  fragment uri on URI { __typename value ...httpURI ...geoURI ...mailToURI ...telURI }  fragment uiLinkAction on UILinkAction { accessibility resource { __typename ...uri } target analytics { __typename ...clientSideAnalytics } }  fragment egdsStandardLink on EGDSStandardLink { text disabled linkTextSize: size iconPosition linkIcon: icon { __typename ...icon } linkAction: action { __typename ...uiLinkAction } }  fragment couponRedemptionView on CouponRedemptionView { toolbar { __typename ...egdsDialogToolbar } couponEntryTypeSelection { selectedTabId tabs { tabId label } } accountCoupons { tabId applyV2 { __typename ...applyV2Button } coupons { name instanceId value } text noCouponSelectedMessage } codeEntry { tabId applyV2 { __typename ...applyV2Button } couponCodeInput { __typename ...egdsTextInputField } signIn { __typename ...egdsStandardLink } noCouponCodeEnteredMessage } }  fragment couponSignal on CouponSignal { id signal urn domainInfoList { name refId } }  fragment graphQLPair on GraphQLPair { key value }  fragment uISignalSummary on UISignalSummary { description reasonUrn summary }  fragment uISignalPayloadSharedType on UISignalPayloadSharedType { metadata { __typename ...graphQLPair } publisherModule signalDetails { __typename ...uISignalSummary } signalUrn }  fragment uISignalSharedType on UISignalSharedType { topic payload { __typename ...uISignalPayloadSharedType } }  fragment fallBack on FallBack { type operation message moduleName signals { __typename ...couponSignal } serverSignals { __typename ...uISignalSharedType } }  fragment couponRedemption on CouponRedemption { appliedCoupon { __typename ...appliedCouponCard } callToAction { __typename ...egdsStandardMessagingCard } dialog { __typename ...couponRedemptionView } signals { __typename ...couponSignal } fallBack { __typename ...fallBack } serverSignals { __typename ...uISignalSharedType } isModuleApplicable toastMessage success }";
        }

        public Companion() {
        }
    }

    /* compiled from: RemoveCouponMutation.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lbe/c$b;", "Lma/q0$a;", "Lbe/c$c;", "removeCoupon", "<init>", "(Lbe/c$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lbe/c$c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lbe/c$c;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: be.c$b, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46494q0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final RemoveCoupon removeCoupon;

        public Data(@NotNull RemoveCoupon removeCoupon) {
            Intrinsics.checkNotNullParameter(removeCoupon, "removeCoupon");
            this.removeCoupon = removeCoupon;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final RemoveCoupon getRemoveCoupon() {
            return this.removeCoupon;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.removeCoupon, ((Data) other).removeCoupon);
        }

        public int hashCode() {
            return this.removeCoupon.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(removeCoupon=" + this.removeCoupon + ")";
        }
    }

    /* compiled from: RemoveCouponMutation.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lbe/c$c;", "", "", "__typename", "Lde/f;", "couponRedemption", "<init>", "(Ljava/lang/String;Lde/f;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lde/f;", "()Lde/f;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: be.c$c, reason: from toString */
    public static final /* data */ class RemoveCoupon {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CouponRedemption couponRedemption;

        public RemoveCoupon(@NotNull String __typename, @NotNull CouponRedemption couponRedemption) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(couponRedemption, "couponRedemption");
            this.__typename = __typename;
            this.couponRedemption = couponRedemption;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CouponRedemption getCouponRedemption() {
            return this.couponRedemption;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RemoveCoupon)) {
                return false;
            }
            RemoveCoupon removeCoupon = (RemoveCoupon) other;
            return Intrinsics.m123810e(this.__typename, removeCoupon.__typename) && Intrinsics.m123810e(this.couponRedemption, removeCoupon.couponRedemption);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.couponRedemption.hashCode();
        }

        @NotNull
        public String toString() {
            return "RemoveCoupon(__typename=" + this.__typename + ", couponRedemption=" + this.couponRedemption + ")";
        }
    }

    public RemoveCouponMutation(@NotNull AbstractC46506w0<String> checkoutURL, @NotNull ContextInput context, @NotNull List<CouponIdentifierInput> coupons, @NotNull String sessionId, @NotNull String sessionToken) {
        Intrinsics.checkNotNullParameter(checkoutURL, "checkoutURL");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(coupons, "coupons");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(sessionToken, "sessionToken");
        this.checkoutURL = checkoutURL;
        this.context = context;
        this.coupons = coupons;
        this.sessionId = sessionId;
        this.sessionToken = sessionToken;
    }

    @NotNull
    /* renamed from: a */
    public final AbstractC46506w0<String> m27939a() {
        return this.checkoutURL;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C8006k.f41246a, false, 1, null);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @NotNull
    /* renamed from: c */
    public final List<CouponIdentifierInput> m27941c() {
        return this.coupons;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getSessionId() {
        return this.sessionId;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m27944a();
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String getSessionToken() {
        return this.sessionToken;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RemoveCouponMutation)) {
            return false;
        }
        RemoveCouponMutation removeCouponMutation = (RemoveCouponMutation) other;
        return Intrinsics.m123810e(this.checkoutURL, removeCouponMutation.checkoutURL) && Intrinsics.m123810e(this.context, removeCouponMutation.context) && Intrinsics.m123810e(this.coupons, removeCouponMutation.coupons) && Intrinsics.m123810e(this.sessionId, removeCouponMutation.sessionId) && Intrinsics.m123810e(this.sessionToken, removeCouponMutation.sessionToken);
    }

    public int hashCode() {
        return (((((((this.checkoutURL.hashCode() * 31) + this.context.hashCode()) * 31) + this.coupons.hashCode()) * 31) + this.sessionId.hashCode()) * 31) + this.sessionToken.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "98a92bbec72ee72ac7e6cfcefb6ed6fd800d69105e0a490d1e93943c5db971ee";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "RemoveCoupon";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", sd2.INSTANCE.m157761a()).m146486e(C27037c.f99135a.m80231a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C8008m.f41252a.m33008a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "RemoveCouponMutation(checkoutURL=" + this.checkoutURL + ", context=" + this.context + ", coupons=" + this.coupons + ", sessionId=" + this.sessionId + ", sessionToken=" + this.sessionToken + ")";
    }

    public /* synthetic */ RemoveCouponMutation(AbstractC46506w0 abstractC46506w0, ContextInput contextInput, List list, String str, String str2, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0, contextInput, list, str, str2);
    }
}
