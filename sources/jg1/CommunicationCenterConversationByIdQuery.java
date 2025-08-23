package jg1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.communications.navigation.CommunicationCenterScreenKt;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import ge.EgdsStylizedText;
import kg1.C40428e;
import kg1.C40434h;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import lg1.CommunicationCenterConversationCard;
import lg1.CommunicationCenterTripCollaborationConversationCard;
import ma.AbstractC46506w0;
import ma.C46463b;
import ma.C46466c0;
import ma.C46499t;
import ma.InterfaceC46460a;
import ma.InterfaceC46510y0;
import md0.ContextInput;
import md0.OptionalContextInput;
import md0.v33;
import ng1.C55058a;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62145g;

/* compiled from: CommunicationCenterConversationByIdQuery.kt */
@Metadata(m122959d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0011\b\u0087\b\u0018\u0000 /2\b\u0012\u0004\u0012\u00020\u00020\u0001:\b0*,'123/B)\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000f\u0010\rJ'\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u001f\u0010\rJ\u0010\u0010!\u001a\u00020 HÖ\u0001¢\u0006\u0004\b!\u0010\"J\u001a\u0010%\u001a\u00020\u00142\b\u0010$\u001a\u0004\u0018\u00010#HÖ\u0003¢\u0006\u0004\b%\u0010&R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b'\u0010)R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b*\u0010\rR\u001f\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00078\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b,\u0010.¨\u00064"}, m122960d2 = {"Ljg1/a;", "Lma/y0;", "Ljg1/a$f;", "Lmd0/u40;", "contextInput", "", CommunicationCenterScreenKt.DEEPLINK_CONVERSATION_ARG, "Lma/w0;", "Lmd0/cj2;", "optionalContextInput", "<init>", "(Lmd0/u40;Ljava/lang/String;Lma/w0;)V", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lma/w0;", "()Lma/w0;", "d", PhoneLaunchActivity.TAG, "h", "e", "g", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: jg1.a, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class CommunicationCenterConversationByIdQuery implements InterfaceC46510y0<Data> {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: e */
    public static final int f140406e = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput contextInput;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String conversationId;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<OptionalContextInput> optionalContextInput;

    /* compiled from: CommunicationCenterConversationByIdQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ljg1/a$a;", "", "", "__typename", "Llg1/h;", "banner", "<init>", "(Ljava/lang/String;Llg1/h;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Llg1/h;", "()Llg1/h;", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jg1.a$a, reason: from toString */
    public static final /* data */ class Banner {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final lg1.Banner banner;

        public Banner(@NotNull String __typename, @NotNull lg1.Banner banner) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(banner, "banner");
            this.__typename = __typename;
            this.banner = banner;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final lg1.Banner getBanner() {
            return this.banner;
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
            if (!(other instanceof Banner)) {
                return false;
            }
            Banner banner = (Banner) other;
            return Intrinsics.m123810e(this.__typename, banner.__typename) && Intrinsics.m123810e(this.banner, banner.banner);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.banner.hashCode();
        }

        @NotNull
        public String toString() {
            return "Banner(__typename=" + this.__typename + ", banner=" + this.banner + ")";
        }
    }

    /* compiled from: CommunicationCenterConversationByIdQuery.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Ljg1/a$b;", "", "Ljg1/a$c;", "communicationCenterConversationById", "<init>", "(Ljg1/a$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljg1/a$c;", "()Ljg1/a$c;", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jg1.a$b, reason: from toString */
    public static final /* data */ class CommunicationCenter {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final CommunicationCenterConversationById communicationCenterConversationById;

        public CommunicationCenter(@NotNull CommunicationCenterConversationById communicationCenterConversationById) {
            Intrinsics.checkNotNullParameter(communicationCenterConversationById, "communicationCenterConversationById");
            this.communicationCenterConversationById = communicationCenterConversationById;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CommunicationCenterConversationById getCommunicationCenterConversationById() {
            return this.communicationCenterConversationById;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof CommunicationCenter) && Intrinsics.m123810e(this.communicationCenterConversationById, ((CommunicationCenter) other).communicationCenterConversationById);
        }

        public int hashCode() {
            return this.communicationCenterConversationById.hashCode();
        }

        @NotNull
        public String toString() {
            return "CommunicationCenter(communicationCenterConversationById=" + this.communicationCenterConversationById + ")";
        }
    }

    /* compiled from: CommunicationCenterConversationByIdQuery.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u0019\u0010\u001fR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u001b\u0010 \u001a\u0004\b\u001d\u0010!¨\u0006\""}, m122960d2 = {"Ljg1/a$c;", "", "Ljg1/a$a;", "banner", "Ljg1/a$h;", "heading", "Ljg1/a$e;", "conversation", "Ljg1/a$g;", "genericConversation", "<init>", "(Ljg1/a$a;Ljg1/a$h;Ljg1/a$e;Ljg1/a$g;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljg1/a$a;", "()Ljg1/a$a;", "b", "Ljg1/a$h;", "d", "()Ljg1/a$h;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljg1/a$e;", "()Ljg1/a$e;", "Ljg1/a$g;", "()Ljg1/a$g;", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jg1.a$c, reason: from toString */
    public static final /* data */ class CommunicationCenterConversationById {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final Banner banner;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final Heading heading;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final Conversation conversation;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final GenericConversation genericConversation;

        public CommunicationCenterConversationById(Banner banner, Heading heading, Conversation conversation, GenericConversation genericConversation) {
            this.banner = banner;
            this.heading = heading;
            this.conversation = conversation;
            this.genericConversation = genericConversation;
        }

        /* renamed from: a, reason: from getter */
        public final Banner getBanner() {
            return this.banner;
        }

        /* renamed from: b, reason: from getter */
        public final Conversation getConversation() {
            return this.conversation;
        }

        /* renamed from: c, reason: from getter */
        public final GenericConversation getGenericConversation() {
            return this.genericConversation;
        }

        /* renamed from: d, reason: from getter */
        public final Heading getHeading() {
            return this.heading;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CommunicationCenterConversationById)) {
                return false;
            }
            CommunicationCenterConversationById communicationCenterConversationById = (CommunicationCenterConversationById) other;
            return Intrinsics.m123810e(this.banner, communicationCenterConversationById.banner) && Intrinsics.m123810e(this.heading, communicationCenterConversationById.heading) && Intrinsics.m123810e(this.conversation, communicationCenterConversationById.conversation) && Intrinsics.m123810e(this.genericConversation, communicationCenterConversationById.genericConversation);
        }

        public int hashCode() {
            Banner banner = this.banner;
            int iHashCode = (banner == null ? 0 : banner.hashCode()) * 31;
            Heading heading = this.heading;
            int iHashCode2 = (iHashCode + (heading == null ? 0 : heading.hashCode())) * 31;
            Conversation conversation = this.conversation;
            int iHashCode3 = (iHashCode2 + (conversation == null ? 0 : conversation.hashCode())) * 31;
            GenericConversation genericConversation = this.genericConversation;
            return iHashCode3 + (genericConversation != null ? genericConversation.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "CommunicationCenterConversationById(banner=" + this.banner + ", heading=" + this.heading + ", conversation=" + this.conversation + ", genericConversation=" + this.genericConversation + ")";
        }
    }

    /* compiled from: CommunicationCenterConversationByIdQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Ljg1/a$d;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jg1.a$d, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m109307a() {
            return "query CommunicationCenterConversationByIdQuery($contextInput: ContextInput!, $conversationId: String!, $optionalContextInput: OptionalContextInput) { communicationCenter(context: $contextInput) { communicationCenterConversationById(conversationId: $conversationId, optionalContext: $optionalContextInput) { banner { __typename ...banner } heading { __typename ...egdsStylizedText } conversation { __typename ...communicationCenterConversationCard } genericConversation { __typename ...communicationCenterConversationCard ...communicationCenterTripCollaborationConversationCard } } } }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment communicationCenterUiLinkAction on UILinkAction { accessibility resource { value } target analytics { __typename ...clientSideAnalytics } }  fragment icon on Icon { id description size token theme title spotLight }  fragment egdsButton on EGDSButton { __typename accessibility disabled icon { __typename ...icon } primary analytics { __typename ...clientSideAnalytics } }  fragment communicationCenterButton on CommunicationCenterButton { action { __typename ...communicationCenterUiLinkAction } button { __typename ...egdsButton } }  fragment clientSideImpressionEventAnalytics on ClientSideImpressionEventAnalytics { event referrerId linkName }  fragment banner on CommunicationCenterBanner { action { __typename ...communicationCenterButton } icon { __typename ...icon } theme title impressionAnalytics { __typename ...clientSideImpressionEventAnalytics } }  fragment egdsStylizedText on EGDSStylizedText { text theme weight size }  fragment image on Image { aspectRatio description url thumbnailClickAnalytics { __typename ...clientSideAnalytics } }  fragment httpURI on HttpURI { value relativePath }  fragment mark on Mark { __typename description token url { __typename ...httpURI } markSize: size }  fragment egdsStandardBadge on EGDSStandardBadge { accessibility egdsElementId text theme size graphic { __typename ... on Icon { __typename ...icon } ... on Mark { __typename ...mark } } impressionAnalytics { __typename ...clientSideImpressionEventAnalytics } }  fragment communicationCenterConversationEntity on CommunicationCenterConversationEntity { banner { __typename ...banner } status { __typename ...egdsStandardBadge } entityName { __typename ...egdsStylizedText } tripDate { __typename ...egdsStylizedText } viewDetailButton { __typename ...communicationCenterButton } navigationIcon { __typename ...icon } impressionAnalytics { __typename ...clientSideImpressionEventAnalytics } clickAnalytics { __typename ...clientSideAnalytics } }  fragment communicationCenterConversationCard on CommunicationCenterConversationCard { author authorChannel cardId title { __typename ...egdsStylizedText } body { __typename ...egdsStylizedText } icon { __typename ...icon } image { __typename ...image } clickAnalytics { __typename ...clientSideAnalytics } conversationType impressionAnalytics { __typename ...clientSideImpressionEventAnalytics } timeStamp { __typename ...egdsStylizedText } state entityDetail { __typename ...communicationCenterConversationEntity } location { __typename ...egdsStylizedText } participantId sentDateTime }  fragment communicationCenterIcon on CommunicationCenterIcon { icon { __typename ...icon } action { __typename ...communicationCenterUiLinkAction } }  fragment communicationCenterConversationTrip on CommunicationCenterConversationTrip { tripId tripName { __typename ...egdsStylizedText } participantsName { __typename ...egdsStylizedText } inviteIcon { __typename ...icon } navigationIcon { __typename ...icon } clickAnalytics { __typename ...clientSideAnalytics } impressionAnalytics { __typename ...clientSideImpressionEventAnalytics } tripBoardNavigationIconButton { __typename ...communicationCenterIcon } }  fragment communicationCenterTripCollaborationConversationCard on CommunicationCenterTripCollaborationConversationCard { author authorChannel cardId title { __typename ...egdsStylizedText } body { __typename ...egdsStylizedText } icon { __typename ...icon } image { __typename ...image } clickAnalytics { __typename ...clientSideAnalytics } conversationType impressionAnalytics { __typename ...clientSideImpressionEventAnalytics } timeStamp { __typename ...egdsStylizedText } state participantId sentDateTime tripDetail { __typename ...communicationCenterConversationTrip } }";
        }

        public Companion() {
        }
    }

    /* compiled from: CommunicationCenterConversationByIdQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ljg1/a$e;", "", "", "__typename", "Llg1/e0;", "communicationCenterConversationCard", "<init>", "(Ljava/lang/String;Llg1/e0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Llg1/e0;", "()Llg1/e0;", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jg1.a$e, reason: from toString */
    public static final /* data */ class Conversation {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CommunicationCenterConversationCard communicationCenterConversationCard;

        public Conversation(@NotNull String __typename, @NotNull CommunicationCenterConversationCard communicationCenterConversationCard) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(communicationCenterConversationCard, "communicationCenterConversationCard");
            this.__typename = __typename;
            this.communicationCenterConversationCard = communicationCenterConversationCard;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CommunicationCenterConversationCard getCommunicationCenterConversationCard() {
            return this.communicationCenterConversationCard;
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
            if (!(other instanceof Conversation)) {
                return false;
            }
            Conversation conversation = (Conversation) other;
            return Intrinsics.m123810e(this.__typename, conversation.__typename) && Intrinsics.m123810e(this.communicationCenterConversationCard, conversation.communicationCenterConversationCard);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.communicationCenterConversationCard.hashCode();
        }

        @NotNull
        public String toString() {
            return "Conversation(__typename=" + this.__typename + ", communicationCenterConversationCard=" + this.communicationCenterConversationCard + ")";
        }
    }

    /* compiled from: CommunicationCenterConversationByIdQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Ljg1/a$f;", "Lma/y0$a;", "Ljg1/a$b;", "communicationCenter", "<init>", "(Ljg1/a$b;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljg1/a$b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljg1/a$b;", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jg1.a$f, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final CommunicationCenter communicationCenter;

        public Data(@NotNull CommunicationCenter communicationCenter) {
            Intrinsics.checkNotNullParameter(communicationCenter, "communicationCenter");
            this.communicationCenter = communicationCenter;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CommunicationCenter getCommunicationCenter() {
            return this.communicationCenter;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.communicationCenter, ((Data) other).communicationCenter);
        }

        public int hashCode() {
            return this.communicationCenter.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(communicationCenter=" + this.communicationCenter + ")";
        }
    }

    /* compiled from: CommunicationCenterConversationByIdQuery.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0016\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Ljg1/a$g;", "", "", "__typename", "Llg1/e0;", "communicationCenterConversationCard", "Llg1/i3;", "communicationCenterTripCollaborationConversationCard", "<init>", "(Ljava/lang/String;Llg1/e0;Llg1/i3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Llg1/e0;", "()Llg1/e0;", "Llg1/i3;", "()Llg1/i3;", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jg1.a$g, reason: from toString */
    public static final /* data */ class GenericConversation {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final CommunicationCenterConversationCard communicationCenterConversationCard;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final CommunicationCenterTripCollaborationConversationCard communicationCenterTripCollaborationConversationCard;

        public GenericConversation(@NotNull String __typename, CommunicationCenterConversationCard c43866e0, CommunicationCenterTripCollaborationConversationCard c43889i3) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.communicationCenterConversationCard = c43866e0;
            this.communicationCenterTripCollaborationConversationCard = c43889i3;
        }

        /* renamed from: a, reason: from getter */
        public final CommunicationCenterConversationCard getCommunicationCenterConversationCard() {
            return this.communicationCenterConversationCard;
        }

        /* renamed from: b, reason: from getter */
        public final CommunicationCenterTripCollaborationConversationCard getCommunicationCenterTripCollaborationConversationCard() {
            return this.communicationCenterTripCollaborationConversationCard;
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
            if (!(other instanceof GenericConversation)) {
                return false;
            }
            GenericConversation genericConversation = (GenericConversation) other;
            return Intrinsics.m123810e(this.__typename, genericConversation.__typename) && Intrinsics.m123810e(this.communicationCenterConversationCard, genericConversation.communicationCenterConversationCard) && Intrinsics.m123810e(this.communicationCenterTripCollaborationConversationCard, genericConversation.communicationCenterTripCollaborationConversationCard);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            CommunicationCenterConversationCard c43866e0 = this.communicationCenterConversationCard;
            int iHashCode2 = (iHashCode + (c43866e0 == null ? 0 : c43866e0.hashCode())) * 31;
            CommunicationCenterTripCollaborationConversationCard c43889i3 = this.communicationCenterTripCollaborationConversationCard;
            return iHashCode2 + (c43889i3 != null ? c43889i3.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "GenericConversation(__typename=" + this.__typename + ", communicationCenterConversationCard=" + this.communicationCenterConversationCard + ", communicationCenterTripCollaborationConversationCard=" + this.communicationCenterTripCollaborationConversationCard + ")";
        }
    }

    /* compiled from: CommunicationCenterConversationByIdQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ljg1/a$h;", "", "", "__typename", "Lge/c9;", "egdsStylizedText", "<init>", "(Ljava/lang/String;Lge/c9;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/c9;", "()Lge/c9;", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jg1.a$h, reason: from toString */
    public static final /* data */ class Heading {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsStylizedText egdsStylizedText;

        public Heading(@NotNull String __typename, @NotNull EgdsStylizedText egdsStylizedText) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsStylizedText, "egdsStylizedText");
            this.__typename = __typename;
            this.egdsStylizedText = egdsStylizedText;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsStylizedText getEgdsStylizedText() {
            return this.egdsStylizedText;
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
            if (!(other instanceof Heading)) {
                return false;
            }
            Heading heading = (Heading) other;
            return Intrinsics.m123810e(this.__typename, heading.__typename) && Intrinsics.m123810e(this.egdsStylizedText, heading.egdsStylizedText);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsStylizedText.hashCode();
        }

        @NotNull
        public String toString() {
            return "Heading(__typename=" + this.__typename + ", egdsStylizedText=" + this.egdsStylizedText + ")";
        }
    }

    public CommunicationCenterConversationByIdQuery(@NotNull ContextInput contextInput, @NotNull String conversationId, @NotNull AbstractC46506w0<OptionalContextInput> optionalContextInput) {
        Intrinsics.checkNotNullParameter(contextInput, "contextInput");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(optionalContextInput, "optionalContextInput");
        this.contextInput = contextInput;
        this.conversationId = conversationId;
        this.optionalContextInput = optionalContextInput;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ContextInput getContextInput() {
        return this.contextInput;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C40428e.f157285a, false, 1, null);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getConversationId() {
        return this.conversationId;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<OptionalContextInput> m109299c() {
        return this.optionalContextInput;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m109307a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CommunicationCenterConversationByIdQuery)) {
            return false;
        }
        CommunicationCenterConversationByIdQuery communicationCenterConversationByIdQuery = (CommunicationCenterConversationByIdQuery) other;
        return Intrinsics.m123810e(this.contextInput, communicationCenterConversationByIdQuery.contextInput) && Intrinsics.m123810e(this.conversationId, communicationCenterConversationByIdQuery.conversationId) && Intrinsics.m123810e(this.optionalContextInput, communicationCenterConversationByIdQuery.optionalContextInput);
    }

    public int hashCode() {
        return (((this.contextInput.hashCode() * 31) + this.conversationId.hashCode()) * 31) + this.optionalContextInput.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "57710e847f30daae41bd0a231d7215783c4f95d37d62d84a59778fc03eff338b";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "CommunicationCenterConversationByIdQuery";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C55058a.f217836a.m171303a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C40434h.f157301a.m121428a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "CommunicationCenterConversationByIdQuery(contextInput=" + this.contextInput + ", conversationId=" + this.conversationId + ", optionalContextInput=" + this.optionalContextInput + ")";
    }

    public /* synthetic */ CommunicationCenterConversationByIdQuery(ContextInput contextInput, String str, AbstractC46506w0 abstractC46506w0, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(contextInput, str, (i14 & 4) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0);
    }
}
