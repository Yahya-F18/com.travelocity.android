package bw;

import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import cw.C20778t;
import cw.C20782v;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46499t;
import ma.InterfaceC46460a;
import ma.InterfaceC46494q0;
import md0.ContextInput;
import md0.IdentityAddPhoneVerifyOTPSubmitRequestInput;
import md0.IdentityClientInfoInput;
import md0.sd2;
import org.jetbrains.annotations.NotNull;
import p191dw.IdentityAddPhoneVerifyOTPSubmitFailureResponse;
import p191dw.IdentityAddPhoneVerifyOTPSubmitSuccessResponse;
import p300hw.C33166g;
import qa.InterfaceC62145g;

/* compiled from: IdentityAddPhoneVerifyOTPSubmitMutation.kt */
@Metadata(m122959d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000e\b\u0087\b\u0018\u0000 02\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003*-'B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\rJ'\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\u001f\u0010\rJ\u0010\u0010!\u001a\u00020 HÖ\u0001¢\u0006\u0004\b!\u0010\"J\u001a\u0010%\u001a\u00020\u00142\b\u0010$\u001a\u0004\u0018\u00010#HÖ\u0003¢\u0006\u0004\b%\u0010&R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b'\u0010)R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b*\u0010,R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b-\u0010/¨\u00061"}, m122960d2 = {"Lbw/g;", "Lma/q0;", "Lbw/g$b;", "Lmd0/u40;", "context", "Lmd0/sj1;", "identityClientInfo", "Lmd0/ui1;", ReqResponseLog.KEY_REQUEST, "<init>", "(Lmd0/u40;Lmd0/sj1;Lmd0/ui1;)V", "", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", "Lmd0/sj1;", "()Lmd0/sj1;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lmd0/ui1;", "()Lmd0/ui1;", "d", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: bw.g, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class IdentityAddPhoneVerifyOTPSubmitMutation implements InterfaceC46494q0<Data> {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: e */
    public static final int f37027e = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final IdentityClientInfoInput identityClientInfo;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final IdentityAddPhoneVerifyOTPSubmitRequestInput request;

    /* compiled from: IdentityAddPhoneVerifyOTPSubmitMutation.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lbw/g$a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: bw.g$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m30191a() {
            return "mutation identityAddPhoneVerifyOTPSubmit($context: ContextInput!, $identityClientInfo: IdentityClientInfoInput!, $request: IdentityAddPhoneVerifyOTPSubmitRequestInput!) { identityAddPhoneVerifyOTPSubmit(context: $context, identityClientInfo: $identityClientInfo, request: $request) { __typename ...identityAddPhoneVerifyOTPSubmitSuccessResponse ...identityAddPhoneVerifyOTPSubmitFailureResponse } }  fragment identityAnalyticsOutcomeEvent on IdentityAnalyticsOutcomeEvent { eventName eventVersion payload }  fragment egdsToast on EGDSToast { text }  fragment identityAddPhoneVerifyOTPSubmitSuccessResponse on IdentityAddPhoneVerifyOTPSubmitSuccessResponse { analytics { __typename ...identityAnalyticsOutcomeEvent } redirectionContext success toast { __typename ...egdsToast } }  fragment identityCSRFAtoAction on IdentityCsrfWidgetAction { __typename type token inputKeys }  fragment identityCaptchaSafetyNetAndroidWidgetAction on IdentityCaptchaSafetyNetAndroidWidgetAction { __typename type siteKey inputKeys }  fragment identityCaptchaArkoseMobileAppWidgetAction on IdentityCaptchaArkoseMobileAppWidgetAction { __typename type publicKey inputKeys }  fragment identityTrustWidgetAction on IdentityTrustWidgetAction { __typename type inputKeys }  fragment identityDeviceCheckWidgetAction on IdentityDeviceCheckWidgetAction { __typename type inputKeys }  fragment identityAccountTakeOverWidgetAction on IdentityAccountTakeOverWidgetAction { __typename ...identityCSRFAtoAction ...identityCaptchaSafetyNetAndroidWidgetAction ...identityCaptchaArkoseMobileAppWidgetAction ...identityTrustWidgetAction ...identityDeviceCheckWidgetAction }  fragment httpURI on HttpURI { value relativePath }  fragment geoURI on GeoURI { latitude longitude uncertainty }  fragment mailToURI on MailToURI { emailAddress }  fragment telURI on TelURI { phoneNumber }  fragment uri on URI { __typename value ...httpURI ...geoURI ...mailToURI ...telURI }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment uiLinkAction on UILinkAction { accessibility resource { __typename ...uri } target analytics { __typename ...clientSideAnalytics } }  fragment icon on Icon { id description size token theme title spotLight }  fragment uiBanner on UIBanner { actions { __typename ...uiLinkAction } egdsElementId heading fullWidth icon { __typename ...icon } message theme }  fragment identityErrorSummaryBannerFragment on IdentityErrorSummaryBanner { __typename summary { __typename ...uiBanner } }  fragment identityAddPhoneVerifyOTPSubmitFailureResponse on IdentityAddPhoneVerifyOTPSubmitFailureResponse { accountTakeOverWidgets { __typename ...identityAccountTakeOverWidgetAction } analytics { __typename ...identityAnalyticsOutcomeEvent } banner { __typename ...identityErrorSummaryBannerFragment } }";
        }

        public Companion() {
        }
    }

    /* compiled from: IdentityAddPhoneVerifyOTPSubmitMutation.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lbw/g$b;", "Lma/q0$a;", "Lbw/g$c;", "identityAddPhoneVerifyOTPSubmit", "<init>", "(Lbw/g$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lbw/g$c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lbw/g$c;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: bw.g$b, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46494q0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final IdentityAddPhoneVerifyOTPSubmit identityAddPhoneVerifyOTPSubmit;

        public Data(IdentityAddPhoneVerifyOTPSubmit identityAddPhoneVerifyOTPSubmit) {
            this.identityAddPhoneVerifyOTPSubmit = identityAddPhoneVerifyOTPSubmit;
        }

        /* renamed from: a, reason: from getter */
        public final IdentityAddPhoneVerifyOTPSubmit getIdentityAddPhoneVerifyOTPSubmit() {
            return this.identityAddPhoneVerifyOTPSubmit;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.identityAddPhoneVerifyOTPSubmit, ((Data) other).identityAddPhoneVerifyOTPSubmit);
        }

        public int hashCode() {
            IdentityAddPhoneVerifyOTPSubmit identityAddPhoneVerifyOTPSubmit = this.identityAddPhoneVerifyOTPSubmit;
            if (identityAddPhoneVerifyOTPSubmit == null) {
                return 0;
            }
            return identityAddPhoneVerifyOTPSubmit.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(identityAddPhoneVerifyOTPSubmit=" + this.identityAddPhoneVerifyOTPSubmit + ")";
        }
    }

    /* compiled from: IdentityAddPhoneVerifyOTPSubmitMutation.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0013\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lbw/g$c;", "", "", "__typename", "Ldw/p1;", "identityAddPhoneVerifyOTPSubmitSuccessResponse", "Ldw/k1;", "identityAddPhoneVerifyOTPSubmitFailureResponse", "<init>", "(Ljava/lang/String;Ldw/p1;Ldw/k1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Ldw/p1;", "()Ldw/p1;", "Ldw/k1;", "()Ldw/k1;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: bw.g$c, reason: from toString */
    public static final /* data */ class IdentityAddPhoneVerifyOTPSubmit {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final IdentityAddPhoneVerifyOTPSubmitSuccessResponse identityAddPhoneVerifyOTPSubmitSuccessResponse;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final IdentityAddPhoneVerifyOTPSubmitFailureResponse identityAddPhoneVerifyOTPSubmitFailureResponse;

        public IdentityAddPhoneVerifyOTPSubmit(@NotNull String __typename, IdentityAddPhoneVerifyOTPSubmitSuccessResponse identityAddPhoneVerifyOTPSubmitSuccessResponse, IdentityAddPhoneVerifyOTPSubmitFailureResponse identityAddPhoneVerifyOTPSubmitFailureResponse) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.identityAddPhoneVerifyOTPSubmitSuccessResponse = identityAddPhoneVerifyOTPSubmitSuccessResponse;
            this.identityAddPhoneVerifyOTPSubmitFailureResponse = identityAddPhoneVerifyOTPSubmitFailureResponse;
        }

        /* renamed from: a, reason: from getter */
        public final IdentityAddPhoneVerifyOTPSubmitFailureResponse getIdentityAddPhoneVerifyOTPSubmitFailureResponse() {
            return this.identityAddPhoneVerifyOTPSubmitFailureResponse;
        }

        /* renamed from: b, reason: from getter */
        public final IdentityAddPhoneVerifyOTPSubmitSuccessResponse getIdentityAddPhoneVerifyOTPSubmitSuccessResponse() {
            return this.identityAddPhoneVerifyOTPSubmitSuccessResponse;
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
            if (!(other instanceof IdentityAddPhoneVerifyOTPSubmit)) {
                return false;
            }
            IdentityAddPhoneVerifyOTPSubmit identityAddPhoneVerifyOTPSubmit = (IdentityAddPhoneVerifyOTPSubmit) other;
            return Intrinsics.m123810e(this.__typename, identityAddPhoneVerifyOTPSubmit.__typename) && Intrinsics.m123810e(this.identityAddPhoneVerifyOTPSubmitSuccessResponse, identityAddPhoneVerifyOTPSubmit.identityAddPhoneVerifyOTPSubmitSuccessResponse) && Intrinsics.m123810e(this.identityAddPhoneVerifyOTPSubmitFailureResponse, identityAddPhoneVerifyOTPSubmit.identityAddPhoneVerifyOTPSubmitFailureResponse);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            IdentityAddPhoneVerifyOTPSubmitSuccessResponse identityAddPhoneVerifyOTPSubmitSuccessResponse = this.identityAddPhoneVerifyOTPSubmitSuccessResponse;
            int iHashCode2 = (iHashCode + (identityAddPhoneVerifyOTPSubmitSuccessResponse == null ? 0 : identityAddPhoneVerifyOTPSubmitSuccessResponse.hashCode())) * 31;
            IdentityAddPhoneVerifyOTPSubmitFailureResponse identityAddPhoneVerifyOTPSubmitFailureResponse = this.identityAddPhoneVerifyOTPSubmitFailureResponse;
            return iHashCode2 + (identityAddPhoneVerifyOTPSubmitFailureResponse != null ? identityAddPhoneVerifyOTPSubmitFailureResponse.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "IdentityAddPhoneVerifyOTPSubmit(__typename=" + this.__typename + ", identityAddPhoneVerifyOTPSubmitSuccessResponse=" + this.identityAddPhoneVerifyOTPSubmitSuccessResponse + ", identityAddPhoneVerifyOTPSubmitFailureResponse=" + this.identityAddPhoneVerifyOTPSubmitFailureResponse + ")";
        }
    }

    public IdentityAddPhoneVerifyOTPSubmitMutation(@NotNull ContextInput context, @NotNull IdentityClientInfoInput identityClientInfo, @NotNull IdentityAddPhoneVerifyOTPSubmitRequestInput request) {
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
        return C46463b.m146340d(C20778t.f71602a, false, 1, null);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final IdentityClientInfoInput getIdentityClientInfo() {
        return this.identityClientInfo;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final IdentityAddPhoneVerifyOTPSubmitRequestInput getRequest() {
        return this.request;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m30191a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IdentityAddPhoneVerifyOTPSubmitMutation)) {
            return false;
        }
        IdentityAddPhoneVerifyOTPSubmitMutation identityAddPhoneVerifyOTPSubmitMutation = (IdentityAddPhoneVerifyOTPSubmitMutation) other;
        return Intrinsics.m123810e(this.context, identityAddPhoneVerifyOTPSubmitMutation.context) && Intrinsics.m123810e(this.identityClientInfo, identityAddPhoneVerifyOTPSubmitMutation.identityClientInfo) && Intrinsics.m123810e(this.request, identityAddPhoneVerifyOTPSubmitMutation.request);
    }

    public int hashCode() {
        return (((this.context.hashCode() * 31) + this.identityClientInfo.hashCode()) * 31) + this.request.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "55f8e71fb65db0e9e2b85cbb5d377e4da610ef0735aec4a9c9d2a99e11d63d2c";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "identityAddPhoneVerifyOTPSubmit";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", sd2.INSTANCE.m157761a()).m146486e(C33166g.f124976a.m98295a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C20782v.f71612a.m60796a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "IdentityAddPhoneVerifyOTPSubmitMutation(context=" + this.context + ", identityClientInfo=" + this.identityClientInfo + ", request=" + this.request + ")";
    }
}
