package md;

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
import md0.ContextInput;
import md0.SocialConnectionsClientContextInput;
import md0.SocialConnectionsManageConnectionRequestInput;
import md0.sd2;
import org.jetbrains.annotations.NotNull;
import p446nd.C53973t;
import p446nd.C53975v;
import p473od.SocialConnectionsManageConnectionFailureResponse;
import p473od.SocialConnectionsManageConnectionSuccessResponse;
import p535qd.C62209c;
import qa.InterfaceC62145g;

/* compiled from: ManageSocialConnectionsMutation.kt */
@Metadata(m122959d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000e\b\u0087\b\u0018\u0000 02\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003)-'B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\rJ'\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\u001f\u0010\rJ\u0010\u0010!\u001a\u00020 HÖ\u0001¢\u0006\u0004\b!\u0010\"J\u001a\u0010%\u001a\u00020\u00142\b\u0010$\u001a\u0004\u0018\u00010#HÖ\u0003¢\u0006\u0004\b%\u0010&R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b)\u0010+\u001a\u0004\b'\u0010,R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b-\u0010/¨\u00061"}, m122960d2 = {"Lmd/c;", "Lma/q0;", "Lmd/c$b;", "Lmd0/u40;", "context", "Lmd0/zh3;", "clientContex", "Lmd0/si3;", ReqResponseLog.KEY_REQUEST, "<init>", "(Lmd0/u40;Lmd0/zh3;Lmd0/si3;)V", "", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "b", "()Lmd0/u40;", "Lmd0/zh3;", "()Lmd0/zh3;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lmd0/si3;", "()Lmd0/si3;", "d", "connections_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md.c, reason: from toString */
/* loaded from: classes12.dex */
public final /* data */ class ManageSocialConnectionsMutation implements InterfaceC46494q0<Data> {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: e */
    public static final int f187494e = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final SocialConnectionsClientContextInput clientContex;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final SocialConnectionsManageConnectionRequestInput request;

    /* compiled from: ManageSocialConnectionsMutation.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lmd/c$a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "connections_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: md.c$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m146953a() {
            return "mutation ManageSocialConnections($context: ContextInput!, $clientContex: SocialConnectionsClientContextInput!, $request: SocialConnectionsManageConnectionRequestInput!) { manageSocialConnections(context: $context, clientContext: $clientContex, request: $request) { __typename ...socialConnectionsManageConnectionFailureResponse ...socialConnectionsManageConnectionSuccessResponse } }  fragment socialConnectionsManageConnectionFailureResponse on SocialConnectionsManageConnectionFailureResponse { error { icon { token title } heading fullWidth message theme } __typename }  fragment socialConnectionsViewProfileAction on SocialConnectionsViewProfileAction { userToken analytics { eventName eventVersion __typename payload } }  fragment socialConnectionsHubAcceptedSection on SocialConnectionsHubAcceptedSection { heading items { action { __typename ...socialConnectionsViewProfileAction } __typename firstName egdsAvatar { image { description url altText aspectRatio } border icon { description id size withBackground title token } size text } } }  fragment acceptConnectionAction on SocialConnectionsAcceptConnectionRequestAction { userToken analytics { eventName eventVersion __typename payload } }  fragment declineConnectionAction on SocialConnectionsDeclineConnectionRequestAction { userToken analytics { eventName eventVersion __typename payload } }  fragment socialConnectionsHubPendingSection on SocialConnectionsHubPendingSection { heading __typename items { __typename requestedFrom { firstName __typename egdsAvatar { text icon { id token title withBackground size } border image { url aspectRatio description altText } } } acceptButton { __typename action { __typename ...acceptConnectionAction } pill { id primary icon { __typename } accessibility disabled } } denyButton { action { __typename ...declineConnectionAction } __typename pill { id primary icon { __typename } accessibility disabled } } } }  fragment sendRequestAction on SocialConnectionsSendConnectionRequestAction { userToken analytics { eventName eventVersion __typename payload } }  fragment socialConnectionsHubPotentialSection on SocialConnectionsHubPotentialSection { __typename heading items { __typename user { __typename firstName egdsAvatar { image { description aspectRatio url altText } border icon { description token title withBackground id spotLight } size text } } connectButton { action { __typename ...sendRequestAction } __typename pill { id primary icon { __typename } accessibility disabled } } } }  fragment SocialConnectionsHubSentSection on SocialConnectionsHubSentSection { __typename heading items { __typename pendingButton { __typename pill { id primary icon { __typename } accessibility disabled } } recipient { firstName __typename egdsAvatar { image { description url aspectRatio } border icon { description spotLight id title token size } size text } } } }  fragment socialConnectionsManageConnectionSuccessResponse on SocialConnectionsManageConnectionSuccessResponse { action { toast { actionText text } } updatedSections { __typename ...socialConnectionsHubAcceptedSection ...socialConnectionsHubPendingSection ...socialConnectionsHubPotentialSection ...SocialConnectionsHubSentSection } }";
        }

        public Companion() {
        }
    }

    /* compiled from: ManageSocialConnectionsMutation.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lmd/c$b;", "Lma/q0$a;", "Lmd/c$c;", "manageSocialConnections", "<init>", "(Lmd/c$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lmd/c$c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lmd/c$c;", "connections_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: md.c$b, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46494q0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final ManageSocialConnections manageSocialConnections;

        public Data(@NotNull ManageSocialConnections manageSocialConnections) {
            Intrinsics.checkNotNullParameter(manageSocialConnections, "manageSocialConnections");
            this.manageSocialConnections = manageSocialConnections;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ManageSocialConnections getManageSocialConnections() {
            return this.manageSocialConnections;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.manageSocialConnections, ((Data) other).manageSocialConnections);
        }

        public int hashCode() {
            return this.manageSocialConnections.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(manageSocialConnections=" + this.manageSocialConnections + ")";
        }
    }

    /* compiled from: ManageSocialConnectionsMutation.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0016\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lmd/c$c;", "", "", "__typename", "Lod/s1;", "socialConnectionsManageConnectionFailureResponse", "Lod/w1;", "socialConnectionsManageConnectionSuccessResponse", "<init>", "(Ljava/lang/String;Lod/s1;Lod/w1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lod/s1;", "()Lod/s1;", "Lod/w1;", "()Lod/w1;", "connections_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: md.c$c, reason: from toString */
    public static final /* data */ class ManageSocialConnections {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final SocialConnectionsManageConnectionFailureResponse socialConnectionsManageConnectionFailureResponse;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final SocialConnectionsManageConnectionSuccessResponse socialConnectionsManageConnectionSuccessResponse;

        public ManageSocialConnections(@NotNull String __typename, SocialConnectionsManageConnectionFailureResponse socialConnectionsManageConnectionFailureResponse, SocialConnectionsManageConnectionSuccessResponse socialConnectionsManageConnectionSuccessResponse) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.socialConnectionsManageConnectionFailureResponse = socialConnectionsManageConnectionFailureResponse;
            this.socialConnectionsManageConnectionSuccessResponse = socialConnectionsManageConnectionSuccessResponse;
        }

        /* renamed from: a, reason: from getter */
        public final SocialConnectionsManageConnectionFailureResponse getSocialConnectionsManageConnectionFailureResponse() {
            return this.socialConnectionsManageConnectionFailureResponse;
        }

        /* renamed from: b, reason: from getter */
        public final SocialConnectionsManageConnectionSuccessResponse getSocialConnectionsManageConnectionSuccessResponse() {
            return this.socialConnectionsManageConnectionSuccessResponse;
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
            if (!(other instanceof ManageSocialConnections)) {
                return false;
            }
            ManageSocialConnections manageSocialConnections = (ManageSocialConnections) other;
            return Intrinsics.m123810e(this.__typename, manageSocialConnections.__typename) && Intrinsics.m123810e(this.socialConnectionsManageConnectionFailureResponse, manageSocialConnections.socialConnectionsManageConnectionFailureResponse) && Intrinsics.m123810e(this.socialConnectionsManageConnectionSuccessResponse, manageSocialConnections.socialConnectionsManageConnectionSuccessResponse);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            SocialConnectionsManageConnectionFailureResponse socialConnectionsManageConnectionFailureResponse = this.socialConnectionsManageConnectionFailureResponse;
            int iHashCode2 = (iHashCode + (socialConnectionsManageConnectionFailureResponse == null ? 0 : socialConnectionsManageConnectionFailureResponse.hashCode())) * 31;
            SocialConnectionsManageConnectionSuccessResponse socialConnectionsManageConnectionSuccessResponse = this.socialConnectionsManageConnectionSuccessResponse;
            return iHashCode2 + (socialConnectionsManageConnectionSuccessResponse != null ? socialConnectionsManageConnectionSuccessResponse.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "ManageSocialConnections(__typename=" + this.__typename + ", socialConnectionsManageConnectionFailureResponse=" + this.socialConnectionsManageConnectionFailureResponse + ", socialConnectionsManageConnectionSuccessResponse=" + this.socialConnectionsManageConnectionSuccessResponse + ")";
        }
    }

    public ManageSocialConnectionsMutation(@NotNull ContextInput context, @NotNull SocialConnectionsClientContextInput clientContex, @NotNull SocialConnectionsManageConnectionRequestInput request) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(clientContex, "clientContex");
        Intrinsics.checkNotNullParameter(request, "request");
        this.context = context;
        this.clientContex = clientContex;
        this.request = request;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final SocialConnectionsClientContextInput getClientContex() {
        return this.clientContex;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C53973t.f216349a, false, 1, null);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final SocialConnectionsManageConnectionRequestInput getRequest() {
        return this.request;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m146953a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ManageSocialConnectionsMutation)) {
            return false;
        }
        ManageSocialConnectionsMutation manageSocialConnectionsMutation = (ManageSocialConnectionsMutation) other;
        return Intrinsics.m123810e(this.context, manageSocialConnectionsMutation.context) && Intrinsics.m123810e(this.clientContex, manageSocialConnectionsMutation.clientContex) && Intrinsics.m123810e(this.request, manageSocialConnectionsMutation.request);
    }

    public int hashCode() {
        return (((this.context.hashCode() * 31) + this.clientContex.hashCode()) * 31) + this.request.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "e18a4d91c7c1bf59b27770ee393fb412e61835644dbddad281333dbccc89f8a1";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "ManageSocialConnections";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", sd2.INSTANCE.m157761a()).m146486e(C62209c.f247644a.m193806a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C53975v.f216355a.m169040a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "ManageSocialConnectionsMutation(context=" + this.context + ", clientContex=" + this.clientContex + ", request=" + this.request + ")";
    }
}
