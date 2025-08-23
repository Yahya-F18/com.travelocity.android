package bw;

import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import cw.C20766n;
import cw.C20770p;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46499t;
import ma.InterfaceC46460a;
import ma.InterfaceC46494q0;
import md0.ContextInput;
import md0.IdentityAddPhoneResendOTPSubmitRequestInput;
import md0.IdentityClientInfoInput;
import md0.sd2;
import org.jetbrains.annotations.NotNull;
import p191dw.IdentityAddPhoneResendOTPSubmitFailureResponse;
import p191dw.IdentityAddPhoneResendOTPSubmitSuccessResponse;
import p300hw.C33164e;
import qa.InterfaceC62145g;

/* compiled from: IdentityAddPhoneResendOTPSubmitMutation.kt */
@Metadata(m122959d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000e\b\u0087\b\u0018\u0000 02\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003*-'B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\rJ'\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\u001f\u0010\rJ\u0010\u0010!\u001a\u00020 HÖ\u0001¢\u0006\u0004\b!\u0010\"J\u001a\u0010%\u001a\u00020\u00142\b\u0010$\u001a\u0004\u0018\u00010#HÖ\u0003¢\u0006\u0004\b%\u0010&R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b'\u0010)R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b*\u0010,R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b-\u0010/¨\u00061"}, m122960d2 = {"Lbw/e;", "Lma/q0;", "Lbw/e$b;", "Lmd0/u40;", "context", "Lmd0/sj1;", "identityClientInfo", "Lmd0/li1;", ReqResponseLog.KEY_REQUEST, "<init>", "(Lmd0/u40;Lmd0/sj1;Lmd0/li1;)V", "", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", "Lmd0/sj1;", "()Lmd0/sj1;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lmd0/li1;", "()Lmd0/li1;", "d", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: bw.e, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class IdentityAddPhoneResendOTPSubmitMutation implements InterfaceC46494q0<Data> {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: e */
    public static final int f37010e = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final IdentityClientInfoInput identityClientInfo;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final IdentityAddPhoneResendOTPSubmitRequestInput request;

    /* compiled from: IdentityAddPhoneResendOTPSubmitMutation.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lbw/e$a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: bw.e$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m30176a() {
            return "mutation identityAddPhoneResendOTPSubmit($context: ContextInput!, $identityClientInfo: IdentityClientInfoInput!, $request: IdentityAddPhoneResendOTPSubmitRequestInput!) { identityAddPhoneResendOTPSubmit(context: $context, identityClientInfo: $identityClientInfo, request: $request) { __typename ...identityAddPhoneResendOTPSubmitSuccessResponse ...identityAddPhoneResendOTPSubmitFailureResponse } }  fragment identityAnalyticsOutcomeEvent on IdentityAnalyticsOutcomeEvent { eventName eventVersion payload }  fragment identityCSRFAtoAction on IdentityCsrfWidgetAction { __typename type token inputKeys }  fragment identityCaptchaSafetyNetAndroidWidgetAction on IdentityCaptchaSafetyNetAndroidWidgetAction { __typename type siteKey inputKeys }  fragment identityCaptchaArkoseMobileAppWidgetAction on IdentityCaptchaArkoseMobileAppWidgetAction { __typename type publicKey inputKeys }  fragment identityTrustWidgetAction on IdentityTrustWidgetAction { __typename type inputKeys }  fragment identityDeviceCheckWidgetAction on IdentityDeviceCheckWidgetAction { __typename type inputKeys }  fragment identityAccountTakeOverWidgetAction on IdentityAccountTakeOverWidgetAction { __typename ...identityCSRFAtoAction ...identityCaptchaSafetyNetAndroidWidgetAction ...identityCaptchaArkoseMobileAppWidgetAction ...identityTrustWidgetAction ...identityDeviceCheckWidgetAction }  fragment identityAddPhoneResendOTPSubmitSuccessResponse on IdentityAddPhoneResendOTPSubmitSuccessResponse { analytics { __typename ...identityAnalyticsOutcomeEvent } accountTakeOverWidgets { __typename ...identityAccountTakeOverWidgetAction } resendOTPContext }  fragment httpURI on HttpURI { value relativePath }  fragment geoURI on GeoURI { latitude longitude uncertainty }  fragment mailToURI on MailToURI { emailAddress }  fragment telURI on TelURI { phoneNumber }  fragment uri on URI { __typename value ...httpURI ...geoURI ...mailToURI ...telURI }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment uiLinkAction on UILinkAction { accessibility resource { __typename ...uri } target analytics { __typename ...clientSideAnalytics } }  fragment icon on Icon { id description size token theme title spotLight }  fragment uiBanner on UIBanner { actions { __typename ...uiLinkAction } egdsElementId heading fullWidth icon { __typename ...icon } message theme }  fragment identityErrorSummaryBannerFragment on IdentityErrorSummaryBanner { __typename summary { __typename ...uiBanner } }  fragment identityAddPhoneResendOTPSubmitFailureResponse on IdentityAddPhoneResendOTPSubmitFailureResponse { accountTakeOverWidgets { __typename ...identityAccountTakeOverWidgetAction } analytics { __typename ...identityAnalyticsOutcomeEvent } banner { __typename ...identityErrorSummaryBannerFragment } }";
        }

        public Companion() {
        }
    }

    /* compiled from: IdentityAddPhoneResendOTPSubmitMutation.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lbw/e$b;", "Lma/q0$a;", "Lbw/e$c;", "identityAddPhoneResendOTPSubmit", "<init>", "(Lbw/e$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lbw/e$c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lbw/e$c;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: bw.e$b, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46494q0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final IdentityAddPhoneResendOTPSubmit identityAddPhoneResendOTPSubmit;

        public Data(IdentityAddPhoneResendOTPSubmit identityAddPhoneResendOTPSubmit) {
            this.identityAddPhoneResendOTPSubmit = identityAddPhoneResendOTPSubmit;
        }

        /* renamed from: a, reason: from getter */
        public final IdentityAddPhoneResendOTPSubmit getIdentityAddPhoneResendOTPSubmit() {
            return this.identityAddPhoneResendOTPSubmit;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.identityAddPhoneResendOTPSubmit, ((Data) other).identityAddPhoneResendOTPSubmit);
        }

        public int hashCode() {
            IdentityAddPhoneResendOTPSubmit identityAddPhoneResendOTPSubmit = this.identityAddPhoneResendOTPSubmit;
            if (identityAddPhoneResendOTPSubmit == null) {
                return 0;
            }
            return identityAddPhoneResendOTPSubmit.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(identityAddPhoneResendOTPSubmit=" + this.identityAddPhoneResendOTPSubmit + ")";
        }
    }

    /* compiled from: IdentityAddPhoneResendOTPSubmitMutation.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0013\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lbw/e$c;", "", "", "__typename", "Ldw/v0;", "identityAddPhoneResendOTPSubmitSuccessResponse", "Ldw/q0;", "identityAddPhoneResendOTPSubmitFailureResponse", "<init>", "(Ljava/lang/String;Ldw/v0;Ldw/q0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Ldw/v0;", "()Ldw/v0;", "Ldw/q0;", "()Ldw/q0;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: bw.e$c, reason: from toString */
    public static final /* data */ class IdentityAddPhoneResendOTPSubmit {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final IdentityAddPhoneResendOTPSubmitSuccessResponse identityAddPhoneResendOTPSubmitSuccessResponse;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final IdentityAddPhoneResendOTPSubmitFailureResponse identityAddPhoneResendOTPSubmitFailureResponse;

        public IdentityAddPhoneResendOTPSubmit(@NotNull String __typename, IdentityAddPhoneResendOTPSubmitSuccessResponse identityAddPhoneResendOTPSubmitSuccessResponse, IdentityAddPhoneResendOTPSubmitFailureResponse identityAddPhoneResendOTPSubmitFailureResponse) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.identityAddPhoneResendOTPSubmitSuccessResponse = identityAddPhoneResendOTPSubmitSuccessResponse;
            this.identityAddPhoneResendOTPSubmitFailureResponse = identityAddPhoneResendOTPSubmitFailureResponse;
        }

        /* renamed from: a, reason: from getter */
        public final IdentityAddPhoneResendOTPSubmitFailureResponse getIdentityAddPhoneResendOTPSubmitFailureResponse() {
            return this.identityAddPhoneResendOTPSubmitFailureResponse;
        }

        /* renamed from: b, reason: from getter */
        public final IdentityAddPhoneResendOTPSubmitSuccessResponse getIdentityAddPhoneResendOTPSubmitSuccessResponse() {
            return this.identityAddPhoneResendOTPSubmitSuccessResponse;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof IdentityAddPhoneResendOTPSubmit)) {
                return false;
            }
            IdentityAddPhoneResendOTPSubmit identityAddPhoneResendOTPSubmit = (IdentityAddPhoneResendOTPSubmit) other;
            return Intrinsics.m123810e(this.__typename, identityAddPhoneResendOTPSubmit.__typename) && Intrinsics.m123810e(this.identityAddPhoneResendOTPSubmitSuccessResponse, identityAddPhoneResendOTPSubmit.identityAddPhoneResendOTPSubmitSuccessResponse) && Intrinsics.m123810e(this.identityAddPhoneResendOTPSubmitFailureResponse, identityAddPhoneResendOTPSubmit.identityAddPhoneResendOTPSubmitFailureResponse);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            IdentityAddPhoneResendOTPSubmitSuccessResponse identityAddPhoneResendOTPSubmitSuccessResponse = this.identityAddPhoneResendOTPSubmitSuccessResponse;
            int iHashCode2 = (iHashCode + (identityAddPhoneResendOTPSubmitSuccessResponse == null ? 0 : identityAddPhoneResendOTPSubmitSuccessResponse.hashCode())) * 31;
            IdentityAddPhoneResendOTPSubmitFailureResponse identityAddPhoneResendOTPSubmitFailureResponse = this.identityAddPhoneResendOTPSubmitFailureResponse;
            return iHashCode2 + (identityAddPhoneResendOTPSubmitFailureResponse != null ? identityAddPhoneResendOTPSubmitFailureResponse.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "IdentityAddPhoneResendOTPSubmit(__typename=" + this.__typename + ", identityAddPhoneResendOTPSubmitSuccessResponse=" + this.identityAddPhoneResendOTPSubmitSuccessResponse + ", identityAddPhoneResendOTPSubmitFailureResponse=" + this.identityAddPhoneResendOTPSubmitFailureResponse + ")";
        }
    }

    public IdentityAddPhoneResendOTPSubmitMutation(@NotNull ContextInput context, @NotNull IdentityClientInfoInput identityClientInfo, @NotNull IdentityAddPhoneResendOTPSubmitRequestInput request) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(identityClientInfo, "identityClientInfo");
        Intrinsics.checkNotNullParameter(request, "request");
        this.context = context;
        this.identityClientInfo = identityClientInfo;
        this.request = request;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C20766n.f71574a, false, 1, null);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final IdentityClientInfoInput getIdentityClientInfo() {
        return this.identityClientInfo;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final IdentityAddPhoneResendOTPSubmitRequestInput getRequest() {
        return this.request;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m30176a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IdentityAddPhoneResendOTPSubmitMutation)) {
            return false;
        }
        IdentityAddPhoneResendOTPSubmitMutation identityAddPhoneResendOTPSubmitMutation = (IdentityAddPhoneResendOTPSubmitMutation) other;
        return Intrinsics.m123810e(this.context, identityAddPhoneResendOTPSubmitMutation.context) && Intrinsics.m123810e(this.identityClientInfo, identityAddPhoneResendOTPSubmitMutation.identityClientInfo) && Intrinsics.m123810e(this.request, identityAddPhoneResendOTPSubmitMutation.request);
    }

    public int hashCode() {
        return (((this.context.hashCode() * 31) + this.identityClientInfo.hashCode()) * 31) + this.request.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "847526596a0fe75a3994d9c65225f1ad585f20f26f1fe509b482dc9e04af2f8c";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "identityAddPhoneResendOTPSubmit";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", sd2.INSTANCE.m157761a()).m146486e(C33164e.f124968a.m98293a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C20770p.f71584a.m60776a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "IdentityAddPhoneResendOTPSubmitMutation(context=" + this.context + ", identityClientInfo=" + this.identityClientInfo + ", request=" + this.request + ")";
    }
}
