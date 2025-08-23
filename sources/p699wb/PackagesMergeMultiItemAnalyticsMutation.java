package p699wb;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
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
import md0.sd2;
import org.jetbrains.annotations.NotNull;
import p706wj.C79559w0;
import p734xb.C81990df;
import p734xb.C82050gf;
import qa.InterfaceC62145g;

/* compiled from: PackagesMergeMultiItemAnalyticsMutation.kt */
@Metadata(m122959d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\r\b\u0087\b\u0018\u0000 .2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0004)+.&B%\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000e\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000e\u0010\fJ'\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u001e\u0010\fJ\u0010\u0010 \u001a\u00020\u001fHÖ\u0001¢\u0006\u0004\b \u0010!J\u001a\u0010$\u001a\u00020\u00132\b\u0010#\u001a\u0004\u0018\u00010\"HÖ\u0003¢\u0006\u0004\b$\u0010%R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b&\u0010(R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b)\u0010\fR\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00078\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b+\u0010-¨\u0006/"}, m122960d2 = {"Lwb/w0;", "Lma/q0;", "Lwb/w0$b;", "Lmd0/u40;", "context", "", "messageType", "", "traceIds", "<init>", "(Lmd0/u40;Ljava/lang/String;Ljava/util/List;)V", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "d", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wb.w0, reason: from toString */
/* loaded from: classes12.dex */
public final /* data */ class PackagesMergeMultiItemAnalyticsMutation implements InterfaceC46494q0<Data> {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: e */
    public static final int f325727e = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String messageType;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<String> traceIds;

    /* compiled from: PackagesMergeMultiItemAnalyticsMutation.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lwb/w0$a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.w0$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m249347a() {
            return "mutation packagesMergeMultiItemAnalytics($context: ContextInput!, $messageType: String!, $traceIds: [String!]!) { mergeMultiItemAnalytics(context: $context, messageType: $messageType, traceIds: $traceIds) { __typename ... on MultiItemAnalyticsMutationResponse { success } } }";
        }

        public Companion() {
        }
    }

    /* compiled from: PackagesMergeMultiItemAnalyticsMutation.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u0012\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0017"}, m122960d2 = {"Lwb/w0$b;", "Lma/q0$a;", "Lwb/w0$c;", "mergeMultiItemAnalytics", "<init>", "(Lwb/w0$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lwb/w0$c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lwb/w0$c;", "getMergeMultiItemAnalytics$annotations", "()V", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.w0$b, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46494q0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final MergeMultiItemAnalytics mergeMultiItemAnalytics;

        public Data(@NotNull MergeMultiItemAnalytics mergeMultiItemAnalytics) {
            Intrinsics.checkNotNullParameter(mergeMultiItemAnalytics, "mergeMultiItemAnalytics");
            this.mergeMultiItemAnalytics = mergeMultiItemAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final MergeMultiItemAnalytics getMergeMultiItemAnalytics() {
            return this.mergeMultiItemAnalytics;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.mergeMultiItemAnalytics, ((Data) other).mergeMultiItemAnalytics);
        }

        public int hashCode() {
            return this.mergeMultiItemAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(mergeMultiItemAnalytics=" + this.mergeMultiItemAnalytics + ")";
        }
    }

    /* compiled from: PackagesMergeMultiItemAnalyticsMutation.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwb/w0$c;", "", "", "__typename", "Lwb/w0$d;", "onMultiItemAnalyticsMutationResponse", "<init>", "(Ljava/lang/String;Lwb/w0$d;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lwb/w0$d;", "()Lwb/w0$d;", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.w0$c, reason: from toString */
    public static final /* data */ class MergeMultiItemAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final OnMultiItemAnalyticsMutationResponse onMultiItemAnalyticsMutationResponse;

        public MergeMultiItemAnalytics(@NotNull String __typename, @NotNull OnMultiItemAnalyticsMutationResponse onMultiItemAnalyticsMutationResponse) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(onMultiItemAnalyticsMutationResponse, "onMultiItemAnalyticsMutationResponse");
            this.__typename = __typename;
            this.onMultiItemAnalyticsMutationResponse = onMultiItemAnalyticsMutationResponse;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final OnMultiItemAnalyticsMutationResponse getOnMultiItemAnalyticsMutationResponse() {
            return this.onMultiItemAnalyticsMutationResponse;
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
            if (!(other instanceof MergeMultiItemAnalytics)) {
                return false;
            }
            MergeMultiItemAnalytics mergeMultiItemAnalytics = (MergeMultiItemAnalytics) other;
            return Intrinsics.m123810e(this.__typename, mergeMultiItemAnalytics.__typename) && Intrinsics.m123810e(this.onMultiItemAnalyticsMutationResponse, mergeMultiItemAnalytics.onMultiItemAnalyticsMutationResponse);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.onMultiItemAnalyticsMutationResponse.hashCode();
        }

        @NotNull
        public String toString() {
            return "MergeMultiItemAnalytics(__typename=" + this.__typename + ", onMultiItemAnalyticsMutationResponse=" + this.onMultiItemAnalyticsMutationResponse + ")";
        }
    }

    /* compiled from: PackagesMergeMultiItemAnalyticsMutation.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\r\u001a\u00020\u00022\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Lwb/w0$d;", "", "", "success", "<init>", "(Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Z", "()Z", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.w0$d, reason: from toString */
    public static final /* data */ class OnMultiItemAnalyticsMutationResponse {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final boolean success;

        public OnMultiItemAnalyticsMutationResponse(boolean z14) {
            this.success = z14;
        }

        /* renamed from: a, reason: from getter */
        public final boolean getSuccess() {
            return this.success;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OnMultiItemAnalyticsMutationResponse) && this.success == ((OnMultiItemAnalyticsMutationResponse) other).success;
        }

        public int hashCode() {
            return Boolean.hashCode(this.success);
        }

        @NotNull
        public String toString() {
            return "OnMultiItemAnalyticsMutationResponse(success=" + this.success + ")";
        }
    }

    public PackagesMergeMultiItemAnalyticsMutation(@NotNull ContextInput context, @NotNull String messageType, @NotNull List<String> traceIds) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(messageType, "messageType");
        Intrinsics.checkNotNullParameter(traceIds, "traceIds");
        this.context = context;
        this.messageType = messageType;
        this.traceIds = traceIds;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C81990df.f338993a, false, 1, null);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getMessageType() {
        return this.messageType;
    }

    @NotNull
    /* renamed from: c */
    public final List<String> m249346c() {
        return this.traceIds;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m249347a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PackagesMergeMultiItemAnalyticsMutation)) {
            return false;
        }
        PackagesMergeMultiItemAnalyticsMutation packagesMergeMultiItemAnalyticsMutation = (PackagesMergeMultiItemAnalyticsMutation) other;
        return Intrinsics.m123810e(this.context, packagesMergeMultiItemAnalyticsMutation.context) && Intrinsics.m123810e(this.messageType, packagesMergeMultiItemAnalyticsMutation.messageType) && Intrinsics.m123810e(this.traceIds, packagesMergeMultiItemAnalyticsMutation.traceIds);
    }

    public int hashCode() {
        return (((this.context.hashCode() * 31) + this.messageType.hashCode()) * 31) + this.traceIds.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "7856e947deb9aaf6742f1db3aa13cbc865cd8cd1ebfde18994de4d5faaa8da0b";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "packagesMergeMultiItemAnalytics";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", sd2.INSTANCE.m157761a()).m146486e(C79559w0.f328339a.m250735a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C82050gf.f339161a.m259668a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "PackagesMergeMultiItemAnalyticsMutation(context=" + this.context + ", messageType=" + this.messageType + ", traceIds=" + this.traceIds + ")";
    }
}
