package p699wb;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import ma.C46463b;
import ma.C46466c0;
import ma.C46499t;
import ma.InterfaceC46460a;
import ma.InterfaceC46510y0;
import md0.ContextInput;
import md0.GraphQLPairInput;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import p706wj.C79515f1;
import p734xb.C82190ng;
import p734xb.C82230pg;
import qa.InterfaceC62145g;
import re.VoiceOfTheCustomerResponse;

/* compiled from: SharedUIAndroid_VoiceOfTheCustomerQuery.kt */
@Metadata(m122959d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\f\b\u0087\b\u0018\u0000 /2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003*-(B9\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005\u0012\u0016\b\u0002\u0010\n\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b0\u0005¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\u000eJ'\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b \u0010\u000eJ\u0010\u0010\"\u001a\u00020!HÖ\u0001¢\u0006\u0004\b\"\u0010#J\u001a\u0010&\u001a\u00020\u00152\b\u0010%\u001a\u0004\u0018\u00010$HÖ\u0003¢\u0006\u0004\b&\u0010'R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u001f\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00058\u0006¢\u0006\f\n\u0004\b*\u0010,\u001a\u0004\b-\u0010.R%\u0010\n\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b0\u00058\u0006¢\u0006\f\n\u0004\b-\u0010,\u001a\u0004\b(\u0010.¨\u00060"}, m122960d2 = {"Lwb/f1;", "Lma/y0;", "Lwb/f1$b;", "Lmd0/u40;", "context", "Lma/w0;", "", "surveyContext", "", "Lmd0/df1;", "additionalParams", "<init>", "(Lmd0/u40;Lma/w0;Lma/w0;)V", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "b", "()Lmd0/u40;", "Lma/w0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lma/w0;", "d", "customer_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wb.f1, reason: from toString */
/* loaded from: classes12.dex */
public final /* data */ class SharedUIAndroid_VoiceOfTheCustomerQuery implements InterfaceC46510y0<Data> {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: e */
    public static final int f324728e = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> surveyContext;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<GraphQLPairInput>> additionalParams;

    /* compiled from: SharedUIAndroid_VoiceOfTheCustomerQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lwb/f1$a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "customer_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.f1$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m248391a() {
            return "query SharedUIAndroid_VoiceOfTheCustomerQuery($context: ContextInput!, $surveyContext: String, $additionalParams: [GraphQLPairInput!]) { voiceOfTheCustomerOptional(context: $context, surveyContext: $surveyContext, additionalParams: $additionalParams) { __typename ...voiceOfTheCustomerResponse } }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment httpURI on HttpURI { value relativePath }  fragment voiceOfTheCustomerResponse on VoiceOfTheCustomer { accessibilityMessage analytics { __typename ...clientSideAnalytics } displayAction label relativeURI { __typename ...httpURI } }";
        }

        public Companion() {
        }
    }

    /* compiled from: SharedUIAndroid_VoiceOfTheCustomerQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lwb/f1$b;", "Lma/y0$a;", "Lwb/f1$c;", "voiceOfTheCustomerOptional", "<init>", "(Lwb/f1$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lwb/f1$c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lwb/f1$c;", "customer_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.f1$b, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final VoiceOfTheCustomerOptional voiceOfTheCustomerOptional;

        public Data(VoiceOfTheCustomerOptional voiceOfTheCustomerOptional) {
            this.voiceOfTheCustomerOptional = voiceOfTheCustomerOptional;
        }

        /* renamed from: a, reason: from getter */
        public final VoiceOfTheCustomerOptional getVoiceOfTheCustomerOptional() {
            return this.voiceOfTheCustomerOptional;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.voiceOfTheCustomerOptional, ((Data) other).voiceOfTheCustomerOptional);
        }

        public int hashCode() {
            VoiceOfTheCustomerOptional voiceOfTheCustomerOptional = this.voiceOfTheCustomerOptional;
            if (voiceOfTheCustomerOptional == null) {
                return 0;
            }
            return voiceOfTheCustomerOptional.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(voiceOfTheCustomerOptional=" + this.voiceOfTheCustomerOptional + ")";
        }
    }

    /* compiled from: SharedUIAndroid_VoiceOfTheCustomerQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwb/f1$c;", "", "", "__typename", "Lre/gh0;", "voiceOfTheCustomerResponse", "<init>", "(Ljava/lang/String;Lre/gh0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/gh0;", "()Lre/gh0;", "customer_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.f1$c, reason: from toString */
    public static final /* data */ class VoiceOfTheCustomerOptional {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final VoiceOfTheCustomerResponse voiceOfTheCustomerResponse;

        public VoiceOfTheCustomerOptional(@NotNull String __typename, @NotNull VoiceOfTheCustomerResponse voiceOfTheCustomerResponse) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(voiceOfTheCustomerResponse, "voiceOfTheCustomerResponse");
            this.__typename = __typename;
            this.voiceOfTheCustomerResponse = voiceOfTheCustomerResponse;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final VoiceOfTheCustomerResponse getVoiceOfTheCustomerResponse() {
            return this.voiceOfTheCustomerResponse;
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
            if (!(other instanceof VoiceOfTheCustomerOptional)) {
                return false;
            }
            VoiceOfTheCustomerOptional voiceOfTheCustomerOptional = (VoiceOfTheCustomerOptional) other;
            return Intrinsics.m123810e(this.__typename, voiceOfTheCustomerOptional.__typename) && Intrinsics.m123810e(this.voiceOfTheCustomerResponse, voiceOfTheCustomerOptional.voiceOfTheCustomerResponse);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.voiceOfTheCustomerResponse.hashCode();
        }

        @NotNull
        public String toString() {
            return "VoiceOfTheCustomerOptional(__typename=" + this.__typename + ", voiceOfTheCustomerResponse=" + this.voiceOfTheCustomerResponse + ")";
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SharedUIAndroid_VoiceOfTheCustomerQuery(@NotNull ContextInput context, @NotNull AbstractC46506w0<String> surveyContext, @NotNull AbstractC46506w0<? extends List<GraphQLPairInput>> additionalParams) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(surveyContext, "surveyContext");
        Intrinsics.checkNotNullParameter(additionalParams, "additionalParams");
        this.context = context;
        this.surveyContext = surveyContext;
        this.additionalParams = additionalParams;
    }

    @NotNull
    /* renamed from: a */
    public final AbstractC46506w0<List<GraphQLPairInput>> m248388a() {
        return this.additionalParams;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C82190ng.f339547a, false, 1, null);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<String> m248390c() {
        return this.surveyContext;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m248391a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SharedUIAndroid_VoiceOfTheCustomerQuery)) {
            return false;
        }
        SharedUIAndroid_VoiceOfTheCustomerQuery sharedUIAndroid_VoiceOfTheCustomerQuery = (SharedUIAndroid_VoiceOfTheCustomerQuery) other;
        return Intrinsics.m123810e(this.context, sharedUIAndroid_VoiceOfTheCustomerQuery.context) && Intrinsics.m123810e(this.surveyContext, sharedUIAndroid_VoiceOfTheCustomerQuery.surveyContext) && Intrinsics.m123810e(this.additionalParams, sharedUIAndroid_VoiceOfTheCustomerQuery.additionalParams);
    }

    public int hashCode() {
        return (((this.context.hashCode() * 31) + this.surveyContext.hashCode()) * 31) + this.additionalParams.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "7f09953c4ceb8e918aeaf4161cb30583d8ff56ea34d25e1ab770a42fbfb65b4c";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "SharedUIAndroid_VoiceOfTheCustomerQuery";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C79515f1.f327909a.m250691a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C82230pg.f339651a.m260003a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "SharedUIAndroid_VoiceOfTheCustomerQuery(context=" + this.context + ", surveyContext=" + this.surveyContext + ", additionalParams=" + this.additionalParams + ")";
    }
}
