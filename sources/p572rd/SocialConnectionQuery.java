package p572rd;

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
import md0.SocialConnectionsProfileDetailsRequestInput;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import p669vd.C77661c;
import qa.InterfaceC62145g;
import sd.C68258m;
import sd.C68261p;
import td.ProfileDetailsFailureResponse;
import td.ProfileDetailsSuccessResponse;

/* compiled from: SocialConnectionQuery.kt */
@Metadata(m122959d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000e\b\u0087\b\u0018\u0000 02\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0004)0-'B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\rJ'\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\u001f\u0010\rJ\u0010\u0010!\u001a\u00020 HÖ\u0001¢\u0006\u0004\b!\u0010\"J\u001a\u0010%\u001a\u00020\u00142\b\u0010$\u001a\u0004\u0018\u00010#HÖ\u0003¢\u0006\u0004\b%\u0010&R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b)\u0010+\u001a\u0004\b'\u0010,R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b-\u0010/¨\u00061"}, m122960d2 = {"Lrd/c;", "Lma/y0;", "Lrd/c$b;", "Lmd0/u40;", "context", "Lmd0/zh3;", "clientContext", "Lmd0/dj3;", "requestInput", "<init>", "(Lmd0/u40;Lmd0/zh3;Lmd0/dj3;)V", "", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "b", "()Lmd0/u40;", "Lmd0/zh3;", "()Lmd0/zh3;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lmd0/dj3;", "()Lmd0/dj3;", "d", "connections_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: rd.c, reason: from toString */
/* loaded from: classes12.dex */
public final /* data */ class SocialConnectionQuery implements InterfaceC46510y0<Data> {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: e */
    public static final int f255445e = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final SocialConnectionsClientContextInput clientContext;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final SocialConnectionsProfileDetailsRequestInput requestInput;

    /* compiled from: SocialConnectionQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lrd/c$a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "connections_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rd.c$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m199216a() {
            return "query SocialConnection($context: ContextInput!, $clientContext: SocialConnectionsClientContextInput!, $requestInput: SocialConnectionsProfileDetailsRequestInput!) { socialConnections(context: $context, clientContext: $clientContext) { profileDetails(requestInput: $requestInput) { __typename ...profileDetailsSuccessResponse ...profileDetailsFailureResponse } } }  fragment SocialConnectionsHubEGDSAvatarFragment on EGDSAvatar { border text size image { url description } }  fragment SocialConnectionsUserFragment on SocialConnectionsAvatar { egdsAvatar { __typename ...SocialConnectionsHubEGDSAvatarFragment } firstName }  fragment icon on Icon { id description size token theme title spotLight }  fragment socialConnectionsCountry on SocialConnectionsCountry { __typename name icon { __typename ...icon } }  fragment analyticsFragment on SocialConnectionsAnalyticEvent { __typename eventName eventVersion payload }  fragment httpURI on HttpURI { value relativePath }  fragment mark on Mark { __typename description token url { __typename ...httpURI } markSize: size }  fragment clientSideImpressionEventAnalytics on ClientSideImpressionEventAnalytics { event referrerId linkName }  fragment egdsStandardBadge on EGDSStandardBadge { accessibility egdsElementId text theme size graphic { __typename ... on Icon { __typename ...icon } ... on Mark { __typename ...mark } } impressionAnalytics { __typename ...clientSideImpressionEventAnalytics } }  fragment egdsLoyaltyBadge on EGDSLoyaltyBadge { accessibility egdsElementId text theme size graphic { __typename ... on Icon { __typename ...icon } ... on Mark { __typename ...mark } } }  fragment egdsBadge on EGDSBadge { __typename ...egdsStandardBadge ...egdsLoyaltyBadge }  fragment travelerBio on SocialConnectionsSpannableText { __typename inlineContent { __typename text } }  fragment SocialConnectionButtonFragment on SocialConnectionsButton { __typename action { __typename ... on SocialConnectionsNavigateAction { destination } ... on SocialConnectionsRemoveConnectionAction { analytics { eventName eventVersion payload } userToken } } button { primary accessibility disabled icon { __typename ...icon } } }  fragment selfProfileDetailsCtas on SocialConnectionsSelfProfileDetailsCtas { __typename settingsButton { __typename ...SocialConnectionButtonFragment } }  fragment socialConnectionsDialog on SocialConnectionsDialog { __typename primaryButton { __typename ...SocialConnectionButtonFragment } secondaryButton { __typename ...SocialConnectionButtonFragment } dismissButton { __typename ...SocialConnectionButtonFragment } text { __typename ... on SocialConnectionsSpannableText { __typename inlineContent { __typename text } } } analytics { __typename eventName eventVersion } }  fragment otherProfileDetailsCtas on SocialConnectionsOtherProfileDetailsCtas { __typename chatButton { __typename ...SocialConnectionButtonFragment } chatDialog { __typename ...socialConnectionsDialog } removeButton { __typename ...SocialConnectionButtonFragment } removeDialog { __typename ...socialConnectionsDialog } }  fragment profileDetailsSuccessResponse on SocialConnectionsProfileDetailsSuccessResponse { __typename avatar { __typename ...SocialConnectionsUserFragment } country { __typename ...socialConnectionsCountry } fullName navigationTitle backButton { __typename action { __typename ... on SocialConnectionsBackAction { analytics { __typename ...analyticsFragment } } } button { icon { token size theme } } } loyaltyBadge { __typename badge { __typename ...egdsBadge } } interests { __typename heading items { __typename pill { __typename accessibility disabled id primary } } } visitedPlaces { __typename heading impressionAnalytics { __typename ...analyticsFragment } places { __typename egdsImageCard { __typename title image { __typename url description } } } } travelerBio { __typename ...travelerBio } ctas { __typename ...selfProfileDetailsCtas ...otherProfileDetailsCtas } }  fragment profileDetailsFailureResponse on SocialConnectionsProfileDetailsFailureResponse { __typename error { __typename egdsElementId fullWidth heading message icon { __typename ...icon } actions { __typename resource { __typename value } } } }";
        }

        public Companion() {
        }
    }

    /* compiled from: SocialConnectionQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lrd/c$b;", "Lma/y0$a;", "Lrd/c$d;", "socialConnections", "<init>", "(Lrd/c$d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lrd/c$d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lrd/c$d;", "connections_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rd.c$b, reason: from toString */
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

    /* compiled from: SocialConnectionQuery.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0013\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lrd/c$c;", "", "", "__typename", "Ltd/o;", "profileDetailsSuccessResponse", "Ltd/i;", "profileDetailsFailureResponse", "<init>", "(Ljava/lang/String;Ltd/o;Ltd/i;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Ltd/o;", "()Ltd/o;", "Ltd/i;", "()Ltd/i;", "connections_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rd.c$c, reason: from toString */
    public static final /* data */ class ProfileDetails {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final ProfileDetailsSuccessResponse profileDetailsSuccessResponse;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final ProfileDetailsFailureResponse profileDetailsFailureResponse;

        public ProfileDetails(@NotNull String __typename, ProfileDetailsSuccessResponse profileDetailsSuccessResponse, ProfileDetailsFailureResponse profileDetailsFailureResponse) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.profileDetailsSuccessResponse = profileDetailsSuccessResponse;
            this.profileDetailsFailureResponse = profileDetailsFailureResponse;
        }

        /* renamed from: a, reason: from getter */
        public final ProfileDetailsFailureResponse getProfileDetailsFailureResponse() {
            return this.profileDetailsFailureResponse;
        }

        /* renamed from: b, reason: from getter */
        public final ProfileDetailsSuccessResponse getProfileDetailsSuccessResponse() {
            return this.profileDetailsSuccessResponse;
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
            if (!(other instanceof ProfileDetails)) {
                return false;
            }
            ProfileDetails profileDetails = (ProfileDetails) other;
            return Intrinsics.m123810e(this.__typename, profileDetails.__typename) && Intrinsics.m123810e(this.profileDetailsSuccessResponse, profileDetails.profileDetailsSuccessResponse) && Intrinsics.m123810e(this.profileDetailsFailureResponse, profileDetails.profileDetailsFailureResponse);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            ProfileDetailsSuccessResponse profileDetailsSuccessResponse = this.profileDetailsSuccessResponse;
            int iHashCode2 = (iHashCode + (profileDetailsSuccessResponse == null ? 0 : profileDetailsSuccessResponse.hashCode())) * 31;
            ProfileDetailsFailureResponse profileDetailsFailureResponse = this.profileDetailsFailureResponse;
            return iHashCode2 + (profileDetailsFailureResponse != null ? profileDetailsFailureResponse.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "ProfileDetails(__typename=" + this.__typename + ", profileDetailsSuccessResponse=" + this.profileDetailsSuccessResponse + ", profileDetailsFailureResponse=" + this.profileDetailsFailureResponse + ")";
        }
    }

    /* compiled from: SocialConnectionQuery.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lrd/c$d;", "", "Lrd/c$c;", "profileDetails", "<init>", "(Lrd/c$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lrd/c$c;", "()Lrd/c$c;", "connections_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rd.c$d, reason: from toString */
    public static final /* data */ class SocialConnections {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final ProfileDetails profileDetails;

        public SocialConnections(@NotNull ProfileDetails profileDetails) {
            Intrinsics.checkNotNullParameter(profileDetails, "profileDetails");
            this.profileDetails = profileDetails;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ProfileDetails getProfileDetails() {
            return this.profileDetails;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SocialConnections) && Intrinsics.m123810e(this.profileDetails, ((SocialConnections) other).profileDetails);
        }

        public int hashCode() {
            return this.profileDetails.hashCode();
        }

        @NotNull
        public String toString() {
            return "SocialConnections(profileDetails=" + this.profileDetails + ")";
        }
    }

    public SocialConnectionQuery(@NotNull ContextInput context, @NotNull SocialConnectionsClientContextInput clientContext, @NotNull SocialConnectionsProfileDetailsRequestInput requestInput) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(clientContext, "clientContext");
        Intrinsics.checkNotNullParameter(requestInput, "requestInput");
        this.context = context;
        this.clientContext = clientContext;
        this.requestInput = requestInput;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final SocialConnectionsClientContextInput getClientContext() {
        return this.clientContext;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C68258m.f273146a, false, 1, null);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final SocialConnectionsProfileDetailsRequestInput getRequestInput() {
        return this.requestInput;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m199216a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SocialConnectionQuery)) {
            return false;
        }
        SocialConnectionQuery socialConnectionQuery = (SocialConnectionQuery) other;
        return Intrinsics.m123810e(this.context, socialConnectionQuery.context) && Intrinsics.m123810e(this.clientContext, socialConnectionQuery.clientContext) && Intrinsics.m123810e(this.requestInput, socialConnectionQuery.requestInput);
    }

    public int hashCode() {
        return (((this.context.hashCode() * 31) + this.clientContext.hashCode()) * 31) + this.requestInput.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "83820926a39eaf8c2a8a3fb117c415d19d59d813f2a129225ab7beb8fc14b0ea";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "SocialConnection";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C77661c.f316737a.m243600a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C68261p.f273155a.m214161a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "SocialConnectionQuery(context=" + this.context + ", clientContext=" + this.clientContext + ", requestInput=" + this.requestInput + ")";
    }
}
