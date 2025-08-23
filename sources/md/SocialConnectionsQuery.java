package md;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46499t;
import ma.InterfaceC46460a;
import ma.InterfaceC46510y0;
import md0.ContextInput;
import md0.SocialConnectionsClientContextInput;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import p446nd.C53977x;
import p446nd.C53979z;
import p473od.SocialConnectionsHubFailureResponse;
import p473od.SocialConnectionsHubSuccessResponse;
import p535qd.C62210d;
import qa.InterfaceC62145g;

/* compiled from: SocialConnectionsQuery.kt */
@Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\f\b\u0087\b\u0018\u0000 +2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0004+,'%B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\u000bJ\u000f\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000bJ'\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u000bJ\u0010\u0010\u001f\u001a\u00020\u001eHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010#\u001a\u00020\u00122\b\u0010\"\u001a\u0004\u0018\u00010!HÖ\u0003¢\u0006\u0004\b#\u0010$R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b'\u0010)\u001a\u0004\b%\u0010*¨\u0006-"}, m122960d2 = {"Lmd/d;", "Lma/y0;", "Lmd/d$c;", "Lmd0/u40;", "context", "Lmd0/zh3;", "clientContex", "<init>", "(Lmd0/u40;Lmd0/zh3;)V", "", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "b", "()Lmd0/u40;", "Lmd0/zh3;", "()Lmd0/zh3;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "connections_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md.d, reason: from toString */
/* loaded from: classes12.dex */
public final /* data */ class SocialConnectionsQuery implements InterfaceC46510y0<Data> {

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: d */
    public static final int f187503d = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final SocialConnectionsClientContextInput clientContex;

    /* compiled from: SocialConnectionsQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lmd/d$a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "connections_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: md.d$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m146960a() {
            return "query SocialConnections($context: ContextInput!, $clientContex: SocialConnectionsClientContextInput!) { socialConnections(context: $context, clientContext: $clientContex) { connectionHub { __typename ...socialConnectionsHubFailureResponse ...socialConnectionsHubSuccessResponse } } }  fragment socialConnectionsHubFailureResponse on SocialConnectionsHubFailureResponse { error { icon { title token description id } message heading fullWidth egdsElementId } impressionAnalytics { eventName eventVersion payload } }  fragment socialConnectionsViewProfileAction on SocialConnectionsViewProfileAction { userToken analytics { eventName eventVersion __typename payload } }  fragment socialConnectionsHubAcceptedSection on SocialConnectionsHubAcceptedSection { heading items { action { __typename ...socialConnectionsViewProfileAction } __typename firstName egdsAvatar { image { description url altText aspectRatio } border icon { description id size withBackground title token } size text } } }  fragment acceptConnectionAction on SocialConnectionsAcceptConnectionRequestAction { userToken analytics { eventName eventVersion __typename payload } }  fragment declineConnectionAction on SocialConnectionsDeclineConnectionRequestAction { userToken analytics { eventName eventVersion __typename payload } }  fragment socialConnectionsHubPendingSection on SocialConnectionsHubPendingSection { heading __typename items { __typename requestedFrom { firstName __typename egdsAvatar { text icon { id token title withBackground size } border image { url aspectRatio description altText } } } acceptButton { __typename action { __typename ...acceptConnectionAction } pill { id primary icon { __typename } accessibility disabled } } denyButton { action { __typename ...declineConnectionAction } __typename pill { id primary icon { __typename } accessibility disabled } } } }  fragment sendRequestAction on SocialConnectionsSendConnectionRequestAction { userToken analytics { eventName eventVersion __typename payload } }  fragment socialConnectionsHubPotentialSection on SocialConnectionsHubPotentialSection { __typename heading items { __typename user { __typename firstName egdsAvatar { image { description aspectRatio url altText } border icon { description token title withBackground id spotLight } size text } } connectButton { action { __typename ...sendRequestAction } __typename pill { id primary icon { __typename } accessibility disabled } } } }  fragment SocialConnectionsHubSentSection on SocialConnectionsHubSentSection { __typename heading items { __typename pendingButton { __typename pill { id primary icon { __typename } accessibility disabled } } recipient { firstName __typename egdsAvatar { image { description url aspectRatio } border icon { description spotLight id title token size } size text } } } }  fragment socialConnectionsHubSuccessResponse on SocialConnectionsHubSuccessResponse { __typename impressionAnalytics { eventVersion eventName __typename payload } footer { inlineContent { text __typename } } navigationTitle backButton { __typename button { icon { token title id withBackground } primary __typename } } sections { __typename ...socialConnectionsHubAcceptedSection ...socialConnectionsHubPendingSection ...socialConnectionsHubPotentialSection ...SocialConnectionsHubSentSection } }";
        }

        public Companion() {
        }
    }

    /* compiled from: SocialConnectionsQuery.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0016\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lmd/d$b;", "", "", "__typename", "Lod/u;", "socialConnectionsHubFailureResponse", "Lod/j1;", "socialConnectionsHubSuccessResponse", "<init>", "(Ljava/lang/String;Lod/u;Lod/j1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lod/u;", "()Lod/u;", "Lod/j1;", "()Lod/j1;", "connections_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: md.d$b, reason: from toString */
    public static final /* data */ class ConnectionHub {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final SocialConnectionsHubFailureResponse socialConnectionsHubFailureResponse;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final SocialConnectionsHubSuccessResponse socialConnectionsHubSuccessResponse;

        public ConnectionHub(@NotNull String __typename, SocialConnectionsHubFailureResponse socialConnectionsHubFailureResponse, SocialConnectionsHubSuccessResponse socialConnectionsHubSuccessResponse) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.socialConnectionsHubFailureResponse = socialConnectionsHubFailureResponse;
            this.socialConnectionsHubSuccessResponse = socialConnectionsHubSuccessResponse;
        }

        /* renamed from: a, reason: from getter */
        public final SocialConnectionsHubFailureResponse getSocialConnectionsHubFailureResponse() {
            return this.socialConnectionsHubFailureResponse;
        }

        /* renamed from: b, reason: from getter */
        public final SocialConnectionsHubSuccessResponse getSocialConnectionsHubSuccessResponse() {
            return this.socialConnectionsHubSuccessResponse;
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
            if (!(other instanceof ConnectionHub)) {
                return false;
            }
            ConnectionHub connectionHub = (ConnectionHub) other;
            return Intrinsics.m123810e(this.__typename, connectionHub.__typename) && Intrinsics.m123810e(this.socialConnectionsHubFailureResponse, connectionHub.socialConnectionsHubFailureResponse) && Intrinsics.m123810e(this.socialConnectionsHubSuccessResponse, connectionHub.socialConnectionsHubSuccessResponse);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            SocialConnectionsHubFailureResponse socialConnectionsHubFailureResponse = this.socialConnectionsHubFailureResponse;
            int iHashCode2 = (iHashCode + (socialConnectionsHubFailureResponse == null ? 0 : socialConnectionsHubFailureResponse.hashCode())) * 31;
            SocialConnectionsHubSuccessResponse socialConnectionsHubSuccessResponse = this.socialConnectionsHubSuccessResponse;
            return iHashCode2 + (socialConnectionsHubSuccessResponse != null ? socialConnectionsHubSuccessResponse.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "ConnectionHub(__typename=" + this.__typename + ", socialConnectionsHubFailureResponse=" + this.socialConnectionsHubFailureResponse + ", socialConnectionsHubSuccessResponse=" + this.socialConnectionsHubSuccessResponse + ")";
        }
    }

    /* compiled from: SocialConnectionsQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lmd/d$c;", "Lma/y0$a;", "Lmd/d$d;", "socialConnections", "<init>", "(Lmd/d$d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lmd/d$d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lmd/d$d;", "connections_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: md.d$c, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final SocialConnections socialConnections;

        public Data(@NotNull SocialConnections socialConnections) {
            Intrinsics.checkNotNullParameter(socialConnections, "socialConnections");
            this.socialConnections = socialConnections;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final SocialConnections getSocialConnections() {
            return this.socialConnections;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.socialConnections, ((Data) other).socialConnections);
        }

        public int hashCode() {
            return this.socialConnections.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(socialConnections=" + this.socialConnections + ")";
        }
    }

    /* compiled from: SocialConnectionsQuery.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lmd/d$d;", "", "Lmd/d$b;", "connectionHub", "<init>", "(Lmd/d$b;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd/d$b;", "()Lmd/d$b;", "connections_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: md.d$d, reason: from toString */
    public static final /* data */ class SocialConnections {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final ConnectionHub connectionHub;

        public SocialConnections(@NotNull ConnectionHub connectionHub) {
            Intrinsics.checkNotNullParameter(connectionHub, "connectionHub");
            this.connectionHub = connectionHub;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ConnectionHub getConnectionHub() {
            return this.connectionHub;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SocialConnections) && Intrinsics.m123810e(this.connectionHub, ((SocialConnections) other).connectionHub);
        }

        public int hashCode() {
            return this.connectionHub.hashCode();
        }

        @NotNull
        public String toString() {
            return "SocialConnections(connectionHub=" + this.connectionHub + ")";
        }
    }

    public SocialConnectionsQuery(@NotNull ContextInput context, @NotNull SocialConnectionsClientContextInput clientContex) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(clientContex, "clientContex");
        this.context = context;
        this.clientContex = clientContex;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final SocialConnectionsClientContextInput getClientContex() {
        return this.clientContex;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C53977x.f216359a, false, 1, null);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m146960a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SocialConnectionsQuery)) {
            return false;
        }
        SocialConnectionsQuery socialConnectionsQuery = (SocialConnectionsQuery) other;
        return Intrinsics.m123810e(this.context, socialConnectionsQuery.context) && Intrinsics.m123810e(this.clientContex, socialConnectionsQuery.clientContex);
    }

    public int hashCode() {
        return (this.context.hashCode() * 31) + this.clientContex.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "8148b2b98f216fb44accb0d55082baf97b1b97218847d0b3bcdea2ccc809edc2";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "SocialConnections";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C62210d.f247648a.m193807a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C53979z.f216365a.m169047a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "SocialConnectionsQuery(context=" + this.context + ", clientContex=" + this.clientContex + ")";
    }
}
