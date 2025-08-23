package bw;

import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import cw.C20755i0;
import cw.C20761k0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46499t;
import ma.InterfaceC46460a;
import ma.InterfaceC46510y0;
import md0.ContextInput;
import md0.IdentityUserAuthenticatorsListRequestInput;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import p191dw.IdentityUserAuthenticatorsListNoActionResponse;
import p191dw.IdentityUserAuthenticatorsListSuccessResponse;
import p300hw.C33171l;
import qa.InterfaceC62145g;

/* compiled from: IdentityUserAuthenticatorsListQuery.kt */
@Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000b\b\u0087\b\u0018\u0000 +2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003(+%B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\u000bJ\u000f\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000bJ'\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u000bJ\u0010\u0010\u001f\u001a\u00020\u001eHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010#\u001a\u00020\u00122\b\u0010\"\u001a\u0004\u0018\u00010!HÖ\u0003¢\u0006\u0004\b#\u0010$R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b%\u0010'R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b(\u0010*¨\u0006,"}, m122960d2 = {"Lbw/l;", "Lma/y0;", "Lbw/l$b;", "Lmd0/u40;", "context", "Lmd0/zl1;", ReqResponseLog.KEY_REQUEST, "<init>", "(Lmd0/u40;Lmd0/zl1;)V", "", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", "Lmd0/zl1;", "()Lmd0/zl1;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: bw.l, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class IdentityUserAuthenticatorsListQuery implements InterfaceC46510y0<Data> {

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: d */
    public static final int f37066d = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final IdentityUserAuthenticatorsListRequestInput request;

    /* compiled from: IdentityUserAuthenticatorsListQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lbw/l$a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: bw.l$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m30224a() {
            return "query identityUserAuthenticatorsList($context: ContextInput!, $request: IdentityUserAuthenticatorsListRequestInput!) { identityUserAuthenticatorsList(context: $context, identityClientContext: { pageLocation: ENTRY } , request: $request) { __typename ...identityUserAuthenticatorsListSuccessResponse ...identityUserAuthenticatorsListNoActionResponse } }  fragment loginAnalyticsImpressionEvent on IdentityAnalyticsImpressionEvent { eventName eventVersion payload }  fragment loginAnalyticsInteractionEvent on IdentityAnalyticsInteractionEvent { eventName eventVersion payload }  fragment iconFragment on Icon { description id token size theme spotLight title withBackground }  fragment egdsButtonFragment on EGDSButton { accessibility disabled primary icon { __typename ...iconFragment } }  fragment uiTertiaryButtonFragment on UITertiaryButton { __typename egdsElementId ... on EGDSButton { __typename ...egdsButtonFragment } }  fragment UIToolbarActionsFragment on UIToolbarActions { __typename primary { __typename ...uiTertiaryButtonFragment } secondaries { __typename ...uiTertiaryButtonFragment } }  fragment uiToolbarFragment on UIToolbar { __typename primary secondaries actions { __typename ...UIToolbarActionsFragment } }  fragment identityToolbar on IdentityToolbar { analytics { __typename ...loginAnalyticsImpressionEvent ...loginAnalyticsInteractionEvent } toolbar { __typename ...uiToolbarFragment } }  fragment loginIcon on Icon { id token }  fragment loginUIPrimaryButton on UIPrimaryButton { __typename primary icon { __typename ...loginIcon } }  fragment identityCSRFAtoAction on IdentityCsrfWidgetAction { __typename type token inputKeys }  fragment identityCaptchaSafetyNetAndroidWidgetAction on IdentityCaptchaSafetyNetAndroidWidgetAction { __typename type siteKey inputKeys }  fragment identityCaptchaArkoseMobileAppWidgetAction on IdentityCaptchaArkoseMobileAppWidgetAction { __typename type publicKey inputKeys }  fragment identityTrustWidgetAction on IdentityTrustWidgetAction { __typename type inputKeys }  fragment identityDeviceCheckWidgetAction on IdentityDeviceCheckWidgetAction { __typename type inputKeys }  fragment identityAccountTakeOverWidgetAction on IdentityAccountTakeOverWidgetAction { __typename ...identityCSRFAtoAction ...identityCaptchaSafetyNetAndroidWidgetAction ...identityCaptchaArkoseMobileAppWidgetAction ...identityTrustWidgetAction ...identityDeviceCheckWidgetAction }  fragment identitySendSMSOTPAction on IdentitySendSMSOTPAction { __typename sendSMSOTPContext accountTakeOverWidgets { __typename ...identityAccountTakeOverWidgetAction } analytics { __typename ...loginAnalyticsImpressionEvent ...loginAnalyticsInteractionEvent } }  fragment identityPrimaryButton on IdentityPrimaryButton { __typename button { __typename ...loginUIPrimaryButton } action { __typename ...identitySendSMSOTPAction } }  fragment loginClientSideAnalytics on ClientSideAnalytics { __typename referrerId linkName }  fragment loginUITertiaryButton on UITertiaryButton { __typename primary accessibility egdsElementId disabled icon { __typename ...loginIcon } analytics { __typename ...loginClientSideAnalytics } }  fragment loginUISecondaryButton on UISecondaryButton { __typename primary icon { __typename ...loginIcon } }  fragment identitySendEmailOTPAction on IdentitySendEmailOTPAction { __typename sendEmailOTPContext accountTakeOverWidgets { __typename ...identityAccountTakeOverWidgetAction } analytics { __typename ...loginAnalyticsImpressionEvent ...loginAnalyticsInteractionEvent } }  fragment identityLoadVerifyPasswordAction on IdentityLoadVerifyPasswordAction { __typename loadVerifyPasswordContext analytics { __typename ...loginAnalyticsImpressionEvent ...loginAnalyticsInteractionEvent } }  fragment identitySecondaryButton on IdentitySecondaryButton { __typename button { __typename ...loginUISecondaryButton } action { __typename ...identitySendEmailOTPAction ...identityLoadVerifyPasswordAction ...identitySendSMSOTPAction } }  fragment loginEGDSSheetTypePerViewSize on EGDSSheetTypePerViewSize { __typename sheetType viewSize }  fragment loginEGDSSheet on EGDSSheet { __typename closeAccessibility closeText sheetTypes { __typename ...loginEGDSSheetTypePerViewSize } }  fragment identityButtonsSheet on IdentityButtonsSheet { __typename heading buttons { __typename ...identitySecondaryButton } sheet { __typename ...loginEGDSSheet } toolbar { __typename ...identityToolbar } }  fragment identityOpenSheetAction on IdentityOpenSheetAction { __typename sheet { __typename ...identityButtonsSheet } analytics { __typename ...loginAnalyticsImpressionEvent ...loginAnalyticsInteractionEvent } }  fragment identityOtherOptionsButton on IdentityOtherOptionsButton { __typename button { __typename ...loginUITertiaryButton } clickAction { __typename ...identityOpenSheetAction } }  fragment identityUserAuthenticatorsListSuccessResponse on IdentityUserAuthenticatorsListSuccessResponse { __typename heading description analytics { __typename ...loginAnalyticsImpressionEvent ...loginAnalyticsInteractionEvent } toolbar { __typename ...identityToolbar } sendCodeButton { __typename ...identityPrimaryButton } otherOptionsButton { __typename ...identityOtherOptionsButton } }  fragment identityUserAuthenticatorsListNoActionResponse on IdentityUserAuthenticatorsListNoActionResponse { __typename analytics { __typename ...loginAnalyticsImpressionEvent ...loginAnalyticsInteractionEvent } }";
        }

        public Companion() {
        }
    }

    /* compiled from: IdentityUserAuthenticatorsListQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lbw/l$b;", "Lma/y0$a;", "Lbw/l$c;", "identityUserAuthenticatorsList", "<init>", "(Lbw/l$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lbw/l$c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lbw/l$c;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: bw.l$b, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final IdentityUserAuthenticatorsList identityUserAuthenticatorsList;

        public Data(@NotNull IdentityUserAuthenticatorsList identityUserAuthenticatorsList) {
            Intrinsics.checkNotNullParameter(identityUserAuthenticatorsList, "identityUserAuthenticatorsList");
            this.identityUserAuthenticatorsList = identityUserAuthenticatorsList;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final IdentityUserAuthenticatorsList getIdentityUserAuthenticatorsList() {
            return this.identityUserAuthenticatorsList;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.identityUserAuthenticatorsList, ((Data) other).identityUserAuthenticatorsList);
        }

        public int hashCode() {
            return this.identityUserAuthenticatorsList.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(identityUserAuthenticatorsList=" + this.identityUserAuthenticatorsList + ")";
        }
    }

    /* compiled from: IdentityUserAuthenticatorsListQuery.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0013\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lbw/l$c;", "", "", "__typename", "Ldw/w4;", "identityUserAuthenticatorsListSuccessResponse", "Ldw/t4;", "identityUserAuthenticatorsListNoActionResponse", "<init>", "(Ljava/lang/String;Ldw/w4;Ldw/t4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Ldw/w4;", "()Ldw/w4;", "Ldw/t4;", "()Ldw/t4;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: bw.l$c, reason: from toString */
    public static final /* data */ class IdentityUserAuthenticatorsList {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final IdentityUserAuthenticatorsListSuccessResponse identityUserAuthenticatorsListSuccessResponse;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final IdentityUserAuthenticatorsListNoActionResponse identityUserAuthenticatorsListNoActionResponse;

        public IdentityUserAuthenticatorsList(@NotNull String __typename, IdentityUserAuthenticatorsListSuccessResponse c23541w4, IdentityUserAuthenticatorsListNoActionResponse identityUserAuthenticatorsListNoActionResponse) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.identityUserAuthenticatorsListSuccessResponse = c23541w4;
            this.identityUserAuthenticatorsListNoActionResponse = identityUserAuthenticatorsListNoActionResponse;
        }

        /* renamed from: a, reason: from getter */
        public final IdentityUserAuthenticatorsListNoActionResponse getIdentityUserAuthenticatorsListNoActionResponse() {
            return this.identityUserAuthenticatorsListNoActionResponse;
        }

        /* renamed from: b, reason: from getter */
        public final IdentityUserAuthenticatorsListSuccessResponse getIdentityUserAuthenticatorsListSuccessResponse() {
            return this.identityUserAuthenticatorsListSuccessResponse;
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
            if (!(other instanceof IdentityUserAuthenticatorsList)) {
                return false;
            }
            IdentityUserAuthenticatorsList identityUserAuthenticatorsList = (IdentityUserAuthenticatorsList) other;
            return Intrinsics.m123810e(this.__typename, identityUserAuthenticatorsList.__typename) && Intrinsics.m123810e(this.identityUserAuthenticatorsListSuccessResponse, identityUserAuthenticatorsList.identityUserAuthenticatorsListSuccessResponse) && Intrinsics.m123810e(this.identityUserAuthenticatorsListNoActionResponse, identityUserAuthenticatorsList.identityUserAuthenticatorsListNoActionResponse);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            IdentityUserAuthenticatorsListSuccessResponse c23541w4 = this.identityUserAuthenticatorsListSuccessResponse;
            int iHashCode2 = (iHashCode + (c23541w4 == null ? 0 : c23541w4.hashCode())) * 31;
            IdentityUserAuthenticatorsListNoActionResponse identityUserAuthenticatorsListNoActionResponse = this.identityUserAuthenticatorsListNoActionResponse;
            return iHashCode2 + (identityUserAuthenticatorsListNoActionResponse != null ? identityUserAuthenticatorsListNoActionResponse.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "IdentityUserAuthenticatorsList(__typename=" + this.__typename + ", identityUserAuthenticatorsListSuccessResponse=" + this.identityUserAuthenticatorsListSuccessResponse + ", identityUserAuthenticatorsListNoActionResponse=" + this.identityUserAuthenticatorsListNoActionResponse + ")";
        }
    }

    public IdentityUserAuthenticatorsListQuery(@NotNull ContextInput context, @NotNull IdentityUserAuthenticatorsListRequestInput request) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(request, "request");
        this.context = context;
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
        return C46463b.m146340d(C20755i0.f71549a, false, 1, null);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final IdentityUserAuthenticatorsListRequestInput getRequest() {
        return this.request;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m30224a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IdentityUserAuthenticatorsListQuery)) {
            return false;
        }
        IdentityUserAuthenticatorsListQuery identityUserAuthenticatorsListQuery = (IdentityUserAuthenticatorsListQuery) other;
        return Intrinsics.m123810e(this.context, identityUserAuthenticatorsListQuery.context) && Intrinsics.m123810e(this.request, identityUserAuthenticatorsListQuery.request);
    }

    public int hashCode() {
        return (this.context.hashCode() * 31) + this.request.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "607f831ea353326bfc7ebdec6f318f0b7a604297b2d2df6337a9d6a7df19b179";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "identityUserAuthenticatorsList";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C33171l.f124996a.m98300a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C20761k0.f71563a.m60761a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "IdentityUserAuthenticatorsListQuery(context=" + this.context + ", request=" + this.request + ")";
    }
}
