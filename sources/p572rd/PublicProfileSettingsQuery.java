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
import md0.v33;
import org.jetbrains.annotations.NotNull;
import p669vd.C77659a;
import qa.InterfaceC62145g;
import sd.C68246a;
import sd.C68249d;
import td.ProfileSettingsFailureFragment;
import td.SocialConnectionsProfileSettingsSuccessFragment;

/* compiled from: PublicProfileSettingsQuery.kt */
@Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\f\b\u0087\b\u0018\u0000 +2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0004',+%B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\u000bJ\u000f\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000bJ'\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u000bJ\u0010\u0010\u001f\u001a\u00020\u001eHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010#\u001a\u00020\u00122\b\u0010\"\u001a\u0004\u0018\u00010!HÖ\u0003¢\u0006\u0004\b#\u0010$R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b'\u0010)\u001a\u0004\b%\u0010*¨\u0006-"}, m122960d2 = {"Lrd/a;", "Lma/y0;", "Lrd/a$b;", "Lmd0/u40;", "context", "Lmd0/zh3;", "clientContext", "<init>", "(Lmd0/u40;Lmd0/zh3;)V", "", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "b", "()Lmd0/u40;", "Lmd0/zh3;", "()Lmd0/zh3;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "connections_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: rd.a, reason: from toString */
/* loaded from: classes12.dex */
public final /* data */ class PublicProfileSettingsQuery implements InterfaceC46510y0<Data> {

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: d */
    public static final int f255421d = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final SocialConnectionsClientContextInput clientContext;

    /* compiled from: PublicProfileSettingsQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lrd/a$a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "connections_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rd.a$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m199193a() {
            return "query PublicProfileSettings($context: ContextInput!, $clientContext: SocialConnectionsClientContextInput!) { socialConnections(context: $context, clientContext: $clientContext) { profileSettings(context: $context, clientContext: $clientContext) { __typename ...SocialConnectionsProfileSettingsSuccessFragment ...ProfileSettingsFailureFragment } } }  fragment icon on Icon { id description size token theme title spotLight }  fragment SocialConnectionButtonFragment on SocialConnectionsButton { __typename action { __typename ... on SocialConnectionsNavigateAction { destination } ... on SocialConnectionsRemoveConnectionAction { analytics { eventName eventVersion payload } userToken } } button { primary accessibility disabled icon { __typename ...icon } } }  fragment egdsBasicRadioGroups on EGDSBasicRadioGroup { errorMessage groupName label options { description disabled label labelSuffix value } selected }  fragment SocialConnectionsBasicRadioGroupFragment on SocialConnectionsBasicRadioGroup { basicRadioGroup { __typename ...egdsBasicRadioGroups } }  fragment SocialConnectionsProfileSettingsSuccessFragment on SocialConnectionsProfileSettingsSuccessResponse { navigationTitle saveButton { __typename ...SocialConnectionButtonFragment } sections { __typename ...SocialConnectionsBasicRadioGroupFragment } }  fragment httpURI on HttpURI { value relativePath }  fragment geoURI on GeoURI { latitude longitude uncertainty }  fragment mailToURI on MailToURI { emailAddress }  fragment telURI on TelURI { phoneNumber }  fragment uri on URI { __typename value ...httpURI ...geoURI ...mailToURI ...telURI }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment uiLinkAction on UILinkAction { accessibility resource { __typename ...uri } target analytics { __typename ...clientSideAnalytics } }  fragment uiBanner on UIBanner { actions { __typename ...uiLinkAction } egdsElementId heading fullWidth icon { __typename ...icon } message theme }  fragment ProfileSettingsFailureFragment on SocialConnectionsProfileSettingsFailureResponse { __typename error { __typename ...uiBanner } }";
        }

        public Companion() {
        }
    }

    /* compiled from: PublicProfileSettingsQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lrd/a$b;", "Lma/y0$a;", "Lrd/a$d;", "socialConnections", "<init>", "(Lrd/a$d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lrd/a$d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lrd/a$d;", "connections_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rd.a$b, reason: from toString */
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

    /* compiled from: PublicProfileSettingsQuery.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0013\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lrd/a$c;", "", "", "__typename", "Ltd/q1;", "socialConnectionsProfileSettingsSuccessFragment", "Ltd/k0;", "profileSettingsFailureFragment", "<init>", "(Ljava/lang/String;Ltd/q1;Ltd/k0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Ltd/q1;", "()Ltd/q1;", "Ltd/k0;", "()Ltd/k0;", "connections_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rd.a$c, reason: from toString */
    public static final /* data */ class ProfileSettings {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final SocialConnectionsProfileSettingsSuccessFragment socialConnectionsProfileSettingsSuccessFragment;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final ProfileSettingsFailureFragment profileSettingsFailureFragment;

        public ProfileSettings(@NotNull String __typename, SocialConnectionsProfileSettingsSuccessFragment socialConnectionsProfileSettingsSuccessFragment, ProfileSettingsFailureFragment profileSettingsFailureFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.socialConnectionsProfileSettingsSuccessFragment = socialConnectionsProfileSettingsSuccessFragment;
            this.profileSettingsFailureFragment = profileSettingsFailureFragment;
        }

        /* renamed from: a, reason: from getter */
        public final ProfileSettingsFailureFragment getProfileSettingsFailureFragment() {
            return this.profileSettingsFailureFragment;
        }

        /* renamed from: b, reason: from getter */
        public final SocialConnectionsProfileSettingsSuccessFragment getSocialConnectionsProfileSettingsSuccessFragment() {
            return this.socialConnectionsProfileSettingsSuccessFragment;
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
            if (!(other instanceof ProfileSettings)) {
                return false;
            }
            ProfileSettings profileSettings = (ProfileSettings) other;
            return Intrinsics.m123810e(this.__typename, profileSettings.__typename) && Intrinsics.m123810e(this.socialConnectionsProfileSettingsSuccessFragment, profileSettings.socialConnectionsProfileSettingsSuccessFragment) && Intrinsics.m123810e(this.profileSettingsFailureFragment, profileSettings.profileSettingsFailureFragment);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            SocialConnectionsProfileSettingsSuccessFragment socialConnectionsProfileSettingsSuccessFragment = this.socialConnectionsProfileSettingsSuccessFragment;
            int iHashCode2 = (iHashCode + (socialConnectionsProfileSettingsSuccessFragment == null ? 0 : socialConnectionsProfileSettingsSuccessFragment.hashCode())) * 31;
            ProfileSettingsFailureFragment profileSettingsFailureFragment = this.profileSettingsFailureFragment;
            return iHashCode2 + (profileSettingsFailureFragment != null ? profileSettingsFailureFragment.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "ProfileSettings(__typename=" + this.__typename + ", socialConnectionsProfileSettingsSuccessFragment=" + this.socialConnectionsProfileSettingsSuccessFragment + ", profileSettingsFailureFragment=" + this.profileSettingsFailureFragment + ")";
        }
    }

    /* compiled from: PublicProfileSettingsQuery.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lrd/a$d;", "", "Lrd/a$c;", "profileSettings", "<init>", "(Lrd/a$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lrd/a$c;", "()Lrd/a$c;", "connections_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rd.a$d, reason: from toString */
    public static final /* data */ class SocialConnections {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final ProfileSettings profileSettings;

        public SocialConnections(@NotNull ProfileSettings profileSettings) {
            Intrinsics.checkNotNullParameter(profileSettings, "profileSettings");
            this.profileSettings = profileSettings;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ProfileSettings getProfileSettings() {
            return this.profileSettings;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SocialConnections) && Intrinsics.m123810e(this.profileSettings, ((SocialConnections) other).profileSettings);
        }

        public int hashCode() {
            return this.profileSettings.hashCode();
        }

        @NotNull
        public String toString() {
            return "SocialConnections(profileSettings=" + this.profileSettings + ")";
        }
    }

    public PublicProfileSettingsQuery(@NotNull ContextInput context, @NotNull SocialConnectionsClientContextInput clientContext) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(clientContext, "clientContext");
        this.context = context;
        this.clientContext = clientContext;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final SocialConnectionsClientContextInput getClientContext() {
        return this.clientContext;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C68246a.f273114a, false, 1, null);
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
        return INSTANCE.m199193a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PublicProfileSettingsQuery)) {
            return false;
        }
        PublicProfileSettingsQuery publicProfileSettingsQuery = (PublicProfileSettingsQuery) other;
        return Intrinsics.m123810e(this.context, publicProfileSettingsQuery.context) && Intrinsics.m123810e(this.clientContext, publicProfileSettingsQuery.clientContext);
    }

    public int hashCode() {
        return (this.context.hashCode() * 31) + this.clientContext.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "5439e157bc8c35e97b11b0daa8643ec770ab502ae14d2d7f2d3f02fba34c421c";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "PublicProfileSettings";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C77659a.f316723a.m243598a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C68249d.f273123a.m214139a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "PublicProfileSettingsQuery(context=" + this.context + ", clientContext=" + this.clientContext + ")";
    }
}
