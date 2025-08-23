package p317ic;

import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46499t;
import ma.InterfaceC46460a;
import ma.InterfaceC46494q0;
import mc.C46617u;
import md0.AffiliatesClientContextInput;
import md0.AffiliatesValidateTextFieldRequestInput;
import md0.ContextInput;
import md0.sd2;
import org.jetbrains.annotations.NotNull;
import p345jc.C36418m1;
import p345jc.C36424o1;
import p378kc.AffiliatesValidateTextFieldsFailureResponse;
import p378kc.AffiliatesValidateTextFieldsSuccessResponse;
import qa.InterfaceC62145g;

/* compiled from: InitiateAddOrRemoveCollectionItemValidationMutation.kt */
@Metadata(m122959d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000e\b\u0087\b\u0018\u0000 02\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003*-'B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\rJ'\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\u001f\u0010\rJ\u0010\u0010!\u001a\u00020 HÖ\u0001¢\u0006\u0004\b!\u0010\"J\u001a\u0010%\u001a\u00020\u00142\b\u0010$\u001a\u0004\u0018\u00010#HÖ\u0003¢\u0006\u0004\b%\u0010&R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b'\u0010)R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b*\u0010,R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b-\u0010/¨\u00061"}, m122960d2 = {"Lic/u;", "Lma/q0;", "Lic/u$b;", "Lmd0/s7;", "clientContext", "Lmd0/u40;", "context", "Lmd0/bj;", ReqResponseLog.KEY_REQUEST, "<init>", "(Lmd0/s7;Lmd0/u40;Lmd0/bj;)V", "", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/s7;", "()Lmd0/s7;", "b", "Lmd0/u40;", "()Lmd0/u40;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lmd0/bj;", "()Lmd0/bj;", "d", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ic.u, reason: from toString */
/* loaded from: classes12.dex */
public final /* data */ class InitiateAddOrRemoveCollectionItemValidationMutation implements InterfaceC46494q0<Data> {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: e */
    public static final int f129208e = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AffiliatesClientContextInput clientContext;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AffiliatesValidateTextFieldRequestInput request;

    /* compiled from: InitiateAddOrRemoveCollectionItemValidationMutation.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lic/u$a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ic.u$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m101335a() {
            return "mutation InitiateAddOrRemoveCollectionItemValidation($clientContext: AffiliatesClientContextInput!, $context: ContextInput!, $request: AffiliatesValidateTextFieldRequestInput!) { initiateAddOrRemoveCollectionItemValidation(clientContext: $clientContext, context: $context, request: $request) { __typename ...affiliatesValidateTextFieldsFailureResponse ...affiliatesValidateTextFieldsSuccessResponse } }  fragment affiliatesText on AffiliatesText { text }  fragment affiliatesInteractionAnalyticEvent on AffiliatesInteractionAnalyticEvent { eventName eventVersion payload }  fragment affiliatesImpressionAnalyticEvent on AffiliatesImpressionAnalyticEvent { eventName eventVersion payload }  fragment affiliatesOutwardLinkAction on AffiliatesOutwardLinkAction { url openLinkInExternalView analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment affiliatesNavigateAction on AffiliatesNavigateAction { destination analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment icon on Icon { id description size token theme title spotLight }  fragment affiliatesInlineLink on AffiliatesInlineLink { text disabled action { __typename ...affiliatesOutwardLinkAction ...affiliatesNavigateAction } trailingIcons { __typename ...icon } }  fragment affiliatesSpannableText on AffiliatesSpannableText { inlineContent { __typename ...affiliatesText ...affiliatesInlineLink } }  fragment affiliatesFieldError on AffiliatesFieldError { identifier errorMessage { __typename ...affiliatesSpannableText } }  fragment affiliatesFormError on AffiliatesFormError { errorMessage { __typename ...affiliatesSpannableText } fieldErrors { __typename ...affiliatesFieldError } }  fragment affiliatesAnalyticEvent on AffiliatesAnalyticEvent { __typename eventVersion __typename eventName __typename payload }  fragment affiliatesValidateTextFieldsFailureResponse on AffiliatesValidateTextFieldsFailureResponse { formError { __typename ...affiliatesFormError } impressionAnalytics { __typename ...affiliatesAnalyticEvent } }  fragment affiliatesValidateTextFieldsSuccessResponse on AffiliatesValidateTextFieldsSuccessResponse { impressionAnalytics { __typename ...affiliatesAnalyticEvent } }";
        }

        public Companion() {
        }
    }

    /* compiled from: InitiateAddOrRemoveCollectionItemValidationMutation.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lic/u$b;", "Lma/q0$a;", "Lic/u$c;", "initiateAddOrRemoveCollectionItemValidation", "<init>", "(Lic/u$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lic/u$c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lic/u$c;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ic.u$b, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46494q0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final InitiateAddOrRemoveCollectionItemValidation initiateAddOrRemoveCollectionItemValidation;

        public Data(@NotNull InitiateAddOrRemoveCollectionItemValidation initiateAddOrRemoveCollectionItemValidation) {
            Intrinsics.checkNotNullParameter(initiateAddOrRemoveCollectionItemValidation, "initiateAddOrRemoveCollectionItemValidation");
            this.initiateAddOrRemoveCollectionItemValidation = initiateAddOrRemoveCollectionItemValidation;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final InitiateAddOrRemoveCollectionItemValidation getInitiateAddOrRemoveCollectionItemValidation() {
            return this.initiateAddOrRemoveCollectionItemValidation;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.initiateAddOrRemoveCollectionItemValidation, ((Data) other).initiateAddOrRemoveCollectionItemValidation);
        }

        public int hashCode() {
            return this.initiateAddOrRemoveCollectionItemValidation.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(initiateAddOrRemoveCollectionItemValidation=" + this.initiateAddOrRemoveCollectionItemValidation + ")";
        }
    }

    /* compiled from: InitiateAddOrRemoveCollectionItemValidationMutation.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0016\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lic/u$c;", "", "", "__typename", "Lkc/mu;", "affiliatesValidateTextFieldsFailureResponse", "Lkc/qu;", "affiliatesValidateTextFieldsSuccessResponse", "<init>", "(Ljava/lang/String;Lkc/mu;Lkc/qu;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lkc/mu;", "()Lkc/mu;", "Lkc/qu;", "()Lkc/qu;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ic.u$c, reason: from toString */
    public static final /* data */ class InitiateAddOrRemoveCollectionItemValidation {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final AffiliatesValidateTextFieldsFailureResponse affiliatesValidateTextFieldsFailureResponse;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final AffiliatesValidateTextFieldsSuccessResponse affiliatesValidateTextFieldsSuccessResponse;

        public InitiateAddOrRemoveCollectionItemValidation(@NotNull String __typename, AffiliatesValidateTextFieldsFailureResponse affiliatesValidateTextFieldsFailureResponse, AffiliatesValidateTextFieldsSuccessResponse affiliatesValidateTextFieldsSuccessResponse) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.affiliatesValidateTextFieldsFailureResponse = affiliatesValidateTextFieldsFailureResponse;
            this.affiliatesValidateTextFieldsSuccessResponse = affiliatesValidateTextFieldsSuccessResponse;
        }

        /* renamed from: a, reason: from getter */
        public final AffiliatesValidateTextFieldsFailureResponse getAffiliatesValidateTextFieldsFailureResponse() {
            return this.affiliatesValidateTextFieldsFailureResponse;
        }

        /* renamed from: b, reason: from getter */
        public final AffiliatesValidateTextFieldsSuccessResponse getAffiliatesValidateTextFieldsSuccessResponse() {
            return this.affiliatesValidateTextFieldsSuccessResponse;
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
            if (!(other instanceof InitiateAddOrRemoveCollectionItemValidation)) {
                return false;
            }
            InitiateAddOrRemoveCollectionItemValidation initiateAddOrRemoveCollectionItemValidation = (InitiateAddOrRemoveCollectionItemValidation) other;
            return Intrinsics.m123810e(this.__typename, initiateAddOrRemoveCollectionItemValidation.__typename) && Intrinsics.m123810e(this.affiliatesValidateTextFieldsFailureResponse, initiateAddOrRemoveCollectionItemValidation.affiliatesValidateTextFieldsFailureResponse) && Intrinsics.m123810e(this.affiliatesValidateTextFieldsSuccessResponse, initiateAddOrRemoveCollectionItemValidation.affiliatesValidateTextFieldsSuccessResponse);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            AffiliatesValidateTextFieldsFailureResponse affiliatesValidateTextFieldsFailureResponse = this.affiliatesValidateTextFieldsFailureResponse;
            int iHashCode2 = (iHashCode + (affiliatesValidateTextFieldsFailureResponse == null ? 0 : affiliatesValidateTextFieldsFailureResponse.hashCode())) * 31;
            AffiliatesValidateTextFieldsSuccessResponse affiliatesValidateTextFieldsSuccessResponse = this.affiliatesValidateTextFieldsSuccessResponse;
            return iHashCode2 + (affiliatesValidateTextFieldsSuccessResponse != null ? affiliatesValidateTextFieldsSuccessResponse.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "InitiateAddOrRemoveCollectionItemValidation(__typename=" + this.__typename + ", affiliatesValidateTextFieldsFailureResponse=" + this.affiliatesValidateTextFieldsFailureResponse + ", affiliatesValidateTextFieldsSuccessResponse=" + this.affiliatesValidateTextFieldsSuccessResponse + ")";
        }
    }

    public InitiateAddOrRemoveCollectionItemValidationMutation(@NotNull AffiliatesClientContextInput clientContext, @NotNull ContextInput context, @NotNull AffiliatesValidateTextFieldRequestInput request) {
        Intrinsics.checkNotNullParameter(clientContext, "clientContext");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(request, "request");
        this.clientContext = clientContext;
        this.context = context;
        this.request = request;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final AffiliatesClientContextInput getClientContext() {
        return this.clientContext;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C36418m1.f139758a, false, 1, null);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final AffiliatesValidateTextFieldRequestInput getRequest() {
        return this.request;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m101335a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InitiateAddOrRemoveCollectionItemValidationMutation)) {
            return false;
        }
        InitiateAddOrRemoveCollectionItemValidationMutation initiateAddOrRemoveCollectionItemValidationMutation = (InitiateAddOrRemoveCollectionItemValidationMutation) other;
        return Intrinsics.m123810e(this.clientContext, initiateAddOrRemoveCollectionItemValidationMutation.clientContext) && Intrinsics.m123810e(this.context, initiateAddOrRemoveCollectionItemValidationMutation.context) && Intrinsics.m123810e(this.request, initiateAddOrRemoveCollectionItemValidationMutation.request);
    }

    public int hashCode() {
        return (((this.clientContext.hashCode() * 31) + this.context.hashCode()) * 31) + this.request.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "305621d2e107009a52b3e851731d9b55141d3430afc7598b76d61cc1c3e3456e";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "InitiateAddOrRemoveCollectionItemValidation";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", sd2.INSTANCE.m157761a()).m146486e(C46617u.f187352a.m146852a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C36424o1.f139774a.m108856a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "InitiateAddOrRemoveCollectionItemValidationMutation(clientContext=" + this.clientContext + ", context=" + this.context + ", request=" + this.request + ")";
    }
}
