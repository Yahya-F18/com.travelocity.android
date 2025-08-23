package gu;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import hu.C33022a;
import hu.C33024c;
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
import md0.InsurtechBookingRequestInput;
import md0.InsurtechMetadataInput;
import md0.sd2;
import nu.InsurtechBookingResponse;
import org.jetbrains.annotations.NotNull;
import p823zu.C88554a;
import qa.InterfaceC62145g;

/* compiled from: InsurtechCompleteBookingMutation.kt */
@Metadata(m122959d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000e\b\u0087\b\u0018\u0000 12\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003+.(B)\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0010\u0010\u000eJ'\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\fHÖ\u0001¢\u0006\u0004\b \u0010\u000eJ\u0010\u0010\"\u001a\u00020!HÖ\u0001¢\u0006\u0004\b\"\u0010#J\u001a\u0010&\u001a\u00020\u00152\b\u0010%\u001a\u0004\u0018\u00010$HÖ\u0003¢\u0006\u0004\b&\u0010'R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b(\u0010*R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b+\u0010-R\u001f\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00078\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b.\u00100¨\u00062"}, m122960d2 = {"Lgu/a;", "Lma/q0;", "Lgu/a$b;", "Lmd0/u40;", "context", "Lmd0/mr1;", "insurtechBookingRequest", "Lma/w0;", "Lmd0/ht1;", "insurtechMetadata", "<init>", "(Lmd0/u40;Lmd0/mr1;Lma/w0;)V", "", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", "Lmd0/mr1;", "()Lmd0/mr1;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lma/w0;", "()Lma/w0;", "d", "insurtech_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: gu.a, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class InsurtechCompleteBookingMutation implements InterfaceC46494q0<Data> {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: e */
    public static final int f114712e = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final InsurtechBookingRequestInput insurtechBookingRequest;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<InsurtechMetadataInput> insurtechMetadata;

    /* compiled from: InsurtechCompleteBookingMutation.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lgu/a$a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "insurtech_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: gu.a$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m91574a() {
            return "mutation InsurtechCompleteBookingMutation($context: ContextInput!, $insurtechBookingRequest: InsurtechBookingRequestInput!, $insurtechMetadata: InsurtechMetadataInput) { insurtechCompleteBooking(context: $context, insurtechBookingRequest: $insurtechBookingRequest, insurtechMetadata: $insurtechMetadata) { __typename ...insurtechBookingResponse } }  fragment insurtechClickstreamAnalyticsData on InsurtechClickstreamAnalyticsData { referenceId eventName eventVersion payload }  fragment insurtechClickstreamAnalytics on InsurtechClickstreamAnalytics { egClickstreamAnalyticsData { __typename ...insurtechClickstreamAnalyticsData } }  fragment insurtechBookingResponse on InsurtechPostPurchaseBookingResponse { bookingDetails { tripId } message status errors { __typename ... on InsurtechBookingError { message type } } analytics { __typename ... on InsurtechAnalyticsData { __typename ...insurtechClickstreamAnalytics } } }";
        }

        public Companion() {
        }
    }

    /* compiled from: InsurtechCompleteBookingMutation.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lgu/a$b;", "Lma/q0$a;", "Lgu/a$c;", "insurtechCompleteBooking", "<init>", "(Lgu/a$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lgu/a$c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lgu/a$c;", "insurtech_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: gu.a$b, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46494q0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final InsurtechCompleteBooking insurtechCompleteBooking;

        public Data(InsurtechCompleteBooking insurtechCompleteBooking) {
            this.insurtechCompleteBooking = insurtechCompleteBooking;
        }

        /* renamed from: a, reason: from getter */
        public final InsurtechCompleteBooking getInsurtechCompleteBooking() {
            return this.insurtechCompleteBooking;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.insurtechCompleteBooking, ((Data) other).insurtechCompleteBooking);
        }

        public int hashCode() {
            InsurtechCompleteBooking insurtechCompleteBooking = this.insurtechCompleteBooking;
            if (insurtechCompleteBooking == null) {
                return 0;
            }
            return insurtechCompleteBooking.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(insurtechCompleteBooking=" + this.insurtechCompleteBooking + ")";
        }
    }

    /* compiled from: InsurtechCompleteBookingMutation.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lgu/a$c;", "", "", "__typename", "Lnu/j;", "insurtechBookingResponse", "<init>", "(Ljava/lang/String;Lnu/j;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lnu/j;", "()Lnu/j;", "insurtech_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: gu.a$c, reason: from toString */
    public static final /* data */ class InsurtechCompleteBooking {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final InsurtechBookingResponse insurtechBookingResponse;

        public InsurtechCompleteBooking(@NotNull String __typename, InsurtechBookingResponse insurtechBookingResponse) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.insurtechBookingResponse = insurtechBookingResponse;
        }

        /* renamed from: a, reason: from getter */
        public final InsurtechBookingResponse getInsurtechBookingResponse() {
            return this.insurtechBookingResponse;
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
            if (!(other instanceof InsurtechCompleteBooking)) {
                return false;
            }
            InsurtechCompleteBooking insurtechCompleteBooking = (InsurtechCompleteBooking) other;
            return Intrinsics.m123810e(this.__typename, insurtechCompleteBooking.__typename) && Intrinsics.m123810e(this.insurtechBookingResponse, insurtechCompleteBooking.insurtechBookingResponse);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            InsurtechBookingResponse insurtechBookingResponse = this.insurtechBookingResponse;
            return iHashCode + (insurtechBookingResponse == null ? 0 : insurtechBookingResponse.hashCode());
        }

        @NotNull
        public String toString() {
            return "InsurtechCompleteBooking(__typename=" + this.__typename + ", insurtechBookingResponse=" + this.insurtechBookingResponse + ")";
        }
    }

    public InsurtechCompleteBookingMutation(@NotNull ContextInput context, @NotNull InsurtechBookingRequestInput insurtechBookingRequest, @NotNull AbstractC46506w0<InsurtechMetadataInput> insurtechMetadata) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(insurtechBookingRequest, "insurtechBookingRequest");
        Intrinsics.checkNotNullParameter(insurtechMetadata, "insurtechMetadata");
        this.context = context;
        this.insurtechBookingRequest = insurtechBookingRequest;
        this.insurtechMetadata = insurtechMetadata;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C33022a.f124504a, false, 1, null);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final InsurtechBookingRequestInput getInsurtechBookingRequest() {
        return this.insurtechBookingRequest;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<InsurtechMetadataInput> m91573c() {
        return this.insurtechMetadata;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m91574a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InsurtechCompleteBookingMutation)) {
            return false;
        }
        InsurtechCompleteBookingMutation insurtechCompleteBookingMutation = (InsurtechCompleteBookingMutation) other;
        return Intrinsics.m123810e(this.context, insurtechCompleteBookingMutation.context) && Intrinsics.m123810e(this.insurtechBookingRequest, insurtechCompleteBookingMutation.insurtechBookingRequest) && Intrinsics.m123810e(this.insurtechMetadata, insurtechCompleteBookingMutation.insurtechMetadata);
    }

    public int hashCode() {
        return (((this.context.hashCode() * 31) + this.insurtechBookingRequest.hashCode()) * 31) + this.insurtechMetadata.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "f5289d5c6c1499dd6a12fe13e603557b01087902169de8443ca7b1bbbb6a7512";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "InsurtechCompleteBookingMutation";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", sd2.INSTANCE.m157761a()).m146486e(C88554a.f366465a.m278446a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C33024c.f124510a.m97944a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "InsurtechCompleteBookingMutation(context=" + this.context + ", insurtechBookingRequest=" + this.insurtechBookingRequest + ", insurtechMetadata=" + this.insurtechMetadata + ")";
    }
}
