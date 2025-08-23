package tn;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import ge.EgdsErrorSummary;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46499t;
import ma.InterfaceC46460a;
import ma.InterfaceC46494q0;
import md0.ContextInput;
import md0.DirectFeedbackValuesInput;
import md0.sd2;
import org.jetbrains.annotations.NotNull;
import p216eo.C25297b;
import p647un.C76086g;
import p647un.C76090k;
import qa.InterfaceC62145g;

/* compiled from: DirectFeedbackSubmitMutation.kt */
@Metadata(m122959d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000e\b\u0087\b\u0018\u0000 .2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0005)+./&B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000e\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000e\u0010\fJ'\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u001e\u0010\fJ\u0010\u0010 \u001a\u00020\u001fHÖ\u0001¢\u0006\u0004\b \u0010!J\u001a\u0010$\u001a\u00020\u00132\b\u0010#\u001a\u0004\u0018\u00010\"HÖ\u0003¢\u0006\u0004\b$\u0010%R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b&\u0010(R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010\fR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b)\u0010-¨\u00060"}, m122960d2 = {"Ltn/b;", "Lma/q0;", "Ltn/b$b;", "Lmd0/u40;", "context", "", "promptId", "Lmd0/dh0;", "feedback", "<init>", "(Lmd0/u40;Ljava/lang/String;Lmd0/dh0;)V", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lmd0/dh0;", "()Lmd0/dh0;", "d", "e", "direct-feedback_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tn.b, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class DirectFeedbackSubmitMutation implements InterfaceC46494q0<Data> {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: e */
    public static final int f298083e = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String promptId;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final DirectFeedbackValuesInput feedback;

    /* compiled from: DirectFeedbackSubmitMutation.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Ltn/b$a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "direct-feedback_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tn.b$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m232606a() {
            return "mutation DirectFeedbackSubmit($context: ContextInput!, $promptId: ID!, $feedback: DirectFeedbackValuesInput!) { directFeedbackSubmit(context: $context, id: $promptId, feedback: $feedback) { errors { fieldId error } serviceError { __typename ...egdsErrorSummary } } }  fragment templateModel on TemplateModel { key source }  fragment egdsBasicLocalizedText on EGDSBasicLocalizedText { egdsElementId models { __typename ...templateModel } template text }  fragment cardinalTemplate on CardinalTemplate { category template }  fragment egdsCardinalLocalizedText on EGDSCardinalLocalizedText { egdsElementId models { __typename ...templateModel } templates { __typename ...cardinalTemplate } secondaryTemplates { __typename ...cardinalTemplate } accessibilityTemplates { __typename ...cardinalTemplate } text }  fragment compositeLocalizedTextModel on CompositeLocalizedTextModel { key localizedFragment { __typename ...egdsBasicLocalizedText ...egdsCardinalLocalizedText } }  fragment egdsCompositeLocalizedText on EGDSCompositeLocalizedText { egdsElementId models { __typename ...compositeLocalizedTextModel } template text }  fragment egdsLocalizedText on EGDSLocalizedText { __typename ...egdsBasicLocalizedText ...egdsCardinalLocalizedText ...egdsCompositeLocalizedText }  fragment clientSideImpressionEventAnalytics on ClientSideImpressionEventAnalytics { event referrerId linkName }  fragment egdsErrorSummary on EGDSErrorSummary { egdsElementId heading headingTemplate { __typename ...egdsLocalizedText } body { text } impressionAnalytics { __typename ...clientSideImpressionEventAnalytics } }";
        }

        public Companion() {
        }
    }

    /* compiled from: DirectFeedbackSubmitMutation.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Ltn/b$b;", "Lma/q0$a;", "Ltn/b$c;", "directFeedbackSubmit", "<init>", "(Ltn/b$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ltn/b$c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ltn/b$c;", "direct-feedback_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tn.b$b, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46494q0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final DirectFeedbackSubmit directFeedbackSubmit;

        public Data(@NotNull DirectFeedbackSubmit directFeedbackSubmit) {
            Intrinsics.checkNotNullParameter(directFeedbackSubmit, "directFeedbackSubmit");
            this.directFeedbackSubmit = directFeedbackSubmit;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final DirectFeedbackSubmit getDirectFeedbackSubmit() {
            return this.directFeedbackSubmit;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.directFeedbackSubmit, ((Data) other).directFeedbackSubmit);
        }

        public int hashCode() {
            return this.directFeedbackSubmit.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(directFeedbackSubmit=" + this.directFeedbackSubmit + ")";
        }
    }

    /* compiled from: DirectFeedbackSubmitMutation.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Ltn/b$c;", "", "", "Ltn/b$d;", "errors", "Ltn/b$e;", "serviceError", "<init>", "(Ljava/util/List;Ltn/b$e;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "b", "Ltn/b$e;", "()Ltn/b$e;", "direct-feedback_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tn.b$c, reason: from toString */
    public static final /* data */ class DirectFeedbackSubmit {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<Error> errors;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final ServiceError serviceError;

        public DirectFeedbackSubmit(@NotNull List<Error> errors, ServiceError serviceError) {
            Intrinsics.checkNotNullParameter(errors, "errors");
            this.errors = errors;
            this.serviceError = serviceError;
        }

        @NotNull
        /* renamed from: a */
        public final List<Error> m232608a() {
            return this.errors;
        }

        /* renamed from: b, reason: from getter */
        public final ServiceError getServiceError() {
            return this.serviceError;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DirectFeedbackSubmit)) {
                return false;
            }
            DirectFeedbackSubmit directFeedbackSubmit = (DirectFeedbackSubmit) other;
            return Intrinsics.m123810e(this.errors, directFeedbackSubmit.errors) && Intrinsics.m123810e(this.serviceError, directFeedbackSubmit.serviceError);
        }

        public int hashCode() {
            int iHashCode = this.errors.hashCode() * 31;
            ServiceError serviceError = this.serviceError;
            return iHashCode + (serviceError == null ? 0 : serviceError.hashCode());
        }

        @NotNull
        public String toString() {
            return "DirectFeedbackSubmit(errors=" + this.errors + ", serviceError=" + this.serviceError + ")";
        }
    }

    /* compiled from: DirectFeedbackSubmitMutation.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0010\u0010\b¨\u0006\u0013"}, m122960d2 = {"Ltn/b$d;", "", "", "fieldId", "error", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "direct-feedback_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tn.b$d, reason: from toString */
    public static final /* data */ class Error {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String fieldId;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String error;

        public Error(String str, @NotNull String error) {
            Intrinsics.checkNotNullParameter(error, "error");
            this.fieldId = str;
            this.error = error;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getError() {
            return this.error;
        }

        /* renamed from: b, reason: from getter */
        public final String getFieldId() {
            return this.fieldId;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Error)) {
                return false;
            }
            Error error = (Error) other;
            return Intrinsics.m123810e(this.fieldId, error.fieldId) && Intrinsics.m123810e(this.error, error.error);
        }

        public int hashCode() {
            String str = this.fieldId;
            return ((str == null ? 0 : str.hashCode()) * 31) + this.error.hashCode();
        }

        @NotNull
        public String toString() {
            return "Error(fieldId=" + this.fieldId + ", error=" + this.error + ")";
        }
    }

    /* compiled from: DirectFeedbackSubmitMutation.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ltn/b$e;", "", "", "__typename", "Lge/t2;", "egdsErrorSummary", "<init>", "(Ljava/lang/String;Lge/t2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/t2;", "()Lge/t2;", "direct-feedback_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tn.b$e, reason: from toString */
    public static final /* data */ class ServiceError {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsErrorSummary egdsErrorSummary;

        public ServiceError(@NotNull String __typename, @NotNull EgdsErrorSummary egdsErrorSummary) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsErrorSummary, "egdsErrorSummary");
            this.__typename = __typename;
            this.egdsErrorSummary = egdsErrorSummary;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsErrorSummary getEgdsErrorSummary() {
            return this.egdsErrorSummary;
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
            if (!(other instanceof ServiceError)) {
                return false;
            }
            ServiceError serviceError = (ServiceError) other;
            return Intrinsics.m123810e(this.__typename, serviceError.__typename) && Intrinsics.m123810e(this.egdsErrorSummary, serviceError.egdsErrorSummary);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsErrorSummary.hashCode();
        }

        @NotNull
        public String toString() {
            return "ServiceError(__typename=" + this.__typename + ", egdsErrorSummary=" + this.egdsErrorSummary + ")";
        }
    }

    public DirectFeedbackSubmitMutation(@NotNull ContextInput context, @NotNull String promptId, @NotNull DirectFeedbackValuesInput feedback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(promptId, "promptId");
        Intrinsics.checkNotNullParameter(feedback, "feedback");
        this.context = context;
        this.promptId = promptId;
        this.feedback = feedback;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C76086g.f308470a, false, 1, null);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final DirectFeedbackValuesInput getFeedback() {
        return this.feedback;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getPromptId() {
        return this.promptId;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m232606a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DirectFeedbackSubmitMutation)) {
            return false;
        }
        DirectFeedbackSubmitMutation directFeedbackSubmitMutation = (DirectFeedbackSubmitMutation) other;
        return Intrinsics.m123810e(this.context, directFeedbackSubmitMutation.context) && Intrinsics.m123810e(this.promptId, directFeedbackSubmitMutation.promptId) && Intrinsics.m123810e(this.feedback, directFeedbackSubmitMutation.feedback);
    }

    public int hashCode() {
        return (((this.context.hashCode() * 31) + this.promptId.hashCode()) * 31) + this.feedback.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "62c3ca9e805cfd68d589c71594babf4279d2459531aab05c0bcd735134faee6c";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "DirectFeedbackSubmit";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", sd2.INSTANCE.m157761a()).m146486e(C25297b.f91207a.m75071a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C76090k.f308482a.m238212a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "DirectFeedbackSubmitMutation(context=" + this.context + ", promptId=" + this.promptId + ", feedback=" + this.feedback + ")";
    }
}
