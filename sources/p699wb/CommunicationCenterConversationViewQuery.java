package p699wb;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.communications.navigation.CommunicationCenterScreenKt;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import java.util.List;
import ke.ClientSideImpressionEventAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46499t;
import ma.InterfaceC46460a;
import ma.InterfaceC46510y0;
import md0.ContextInput;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import p706wj.C79519h;
import p734xb.C81996e1;
import p734xb.C82407z0;
import qa.InterfaceC62145g;
import re.CommunicationCenterConversationMetadataFragment;
import re.CommunicationCenterMessageFragment;
import re.CommunicationCenterMessageInputFragment;

/* compiled from: CommunicationCenterConversationViewQuery.kt */
@Metadata(m122959d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0012\b\u0087\b\u0018\u0000 )2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u000b*')+,-.$/01B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\f\u0010\nJ'\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u001c\u0010\nJ\u0010\u0010\u001e\u001a\u00020\u001dHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u001a\u0010\"\u001a\u00020\u00112\b\u0010!\u001a\u0004\u0018\u00010 HÖ\u0003¢\u0006\u0004\b\"\u0010#R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b$\u0010&R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b'\u0010\n¨\u00062"}, m122960d2 = {"Lwb/h;", "Lma/y0;", "Lwb/h$g;", "Lmd0/u40;", "context", "", CommunicationCenterScreenKt.DEEPLINK_CONVERSATION_ARG, "<init>", "(Lmd0/u40;Ljava/lang/String;)V", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "g", "e", PhoneLaunchActivity.TAG, "h", "k", "j", "i", "d", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wb.h, reason: from toString */
/* loaded from: classes12.dex */
public final /* data */ class CommunicationCenterConversationViewQuery implements InterfaceC46510y0<Data> {

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: d */
    public static final int f324797d = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String conversationId;

    /* compiled from: CommunicationCenterConversationViewQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwb/h$a;", "", "", "__typename", "Llg1/h;", "banner", "<init>", "(Ljava/lang/String;Llg1/h;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Llg1/h;", "()Llg1/h;", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.h$a, reason: from toString */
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

    /* compiled from: CommunicationCenterConversationViewQuery.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lwb/h$b;", "", "Lwb/h$c;", "communicationCenterConversationView", "<init>", "(Lwb/h$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lwb/h$c;", "()Lwb/h$c;", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.h$b, reason: from toString */
    public static final /* data */ class CommunicationCenter {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final CommunicationCenterConversationView communicationCenterConversationView;

        public CommunicationCenter(@NotNull CommunicationCenterConversationView communicationCenterConversationView) {
            Intrinsics.checkNotNullParameter(communicationCenterConversationView, "communicationCenterConversationView");
            this.communicationCenterConversationView = communicationCenterConversationView;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CommunicationCenterConversationView getCommunicationCenterConversationView() {
            return this.communicationCenterConversationView;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof CommunicationCenter) && Intrinsics.m123810e(this.communicationCenterConversationView, ((CommunicationCenter) other).communicationCenterConversationView);
        }

        public int hashCode() {
            return this.communicationCenterConversationView.hashCode();
        }

        @NotNull
        public String toString() {
            return "CommunicationCenter(communicationCenterConversationView=" + this.communicationCenterConversationView + ")";
        }
    }

    /* compiled from: CommunicationCenterConversationViewQuery.kt */
    @Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u001a\b\u0087\b\u0018\u00002\u00020\u0001BU\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010\u0016R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b!\u0010#R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b$\u0010&R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b'\u0010)R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b\u001e\u00100R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b,\u00101\u001a\u0004\b.\u00102R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b \u00103\u001a\u0004\b*\u00104¨\u00065"}, m122960d2 = {"Lwb/h$c;", "", "", "__typename", "", "Lwb/h$e;", "conversation", "Lwb/h$f;", "conversationMetadata", "Lwb/h$h;", "emptyState", "Lwb/h$k;", "messageInput", "Lwb/h$a;", "banner", "Lwb/h$j;", "impressionAnalytics", "Lwb/h$i;", "fileUploadSection", "<init>", "(Ljava/lang/String;Ljava/util/List;Lwb/h$f;Lwb/h$h;Lwb/h$k;Lwb/h$a;Lwb/h$j;Lwb/h$i;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "h", "b", "Ljava/util/List;", "()Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lwb/h$f;", "()Lwb/h$f;", "d", "Lwb/h$h;", "()Lwb/h$h;", "e", "Lwb/h$k;", "g", "()Lwb/h$k;", PhoneLaunchActivity.TAG, "Lwb/h$a;", "()Lwb/h$a;", "Lwb/h$j;", "()Lwb/h$j;", "Lwb/h$i;", "()Lwb/h$i;", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.h$c, reason: from toString */
    public static final /* data */ class CommunicationCenterConversationView {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<Conversation> conversation;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final ConversationMetadata conversationMetadata;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final EmptyState emptyState;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public final MessageInput messageInput;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final Banner banner;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        public final ImpressionAnalytics impressionAnalytics;

        /* renamed from: h, reason: from kotlin metadata and from toString */
        public final FileUploadSection fileUploadSection;

        public CommunicationCenterConversationView(@NotNull String __typename, @NotNull List<Conversation> conversation, @NotNull ConversationMetadata conversationMetadata, EmptyState emptyState, @NotNull MessageInput messageInput, Banner banner, ImpressionAnalytics impressionAnalytics, FileUploadSection fileUploadSection) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(conversation, "conversation");
            Intrinsics.checkNotNullParameter(conversationMetadata, "conversationMetadata");
            Intrinsics.checkNotNullParameter(messageInput, "messageInput");
            this.__typename = __typename;
            this.conversation = conversation;
            this.conversationMetadata = conversationMetadata;
            this.emptyState = emptyState;
            this.messageInput = messageInput;
            this.banner = banner;
            this.impressionAnalytics = impressionAnalytics;
            this.fileUploadSection = fileUploadSection;
        }

        /* renamed from: a, reason: from getter */
        public final Banner getBanner() {
            return this.banner;
        }

        @NotNull
        /* renamed from: b */
        public final List<Conversation> m248459b() {
            return this.conversation;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final ConversationMetadata getConversationMetadata() {
            return this.conversationMetadata;
        }

        /* renamed from: d, reason: from getter */
        public final EmptyState getEmptyState() {
            return this.emptyState;
        }

        /* renamed from: e, reason: from getter */
        public final FileUploadSection getFileUploadSection() {
            return this.fileUploadSection;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CommunicationCenterConversationView)) {
                return false;
            }
            CommunicationCenterConversationView communicationCenterConversationView = (CommunicationCenterConversationView) other;
            return Intrinsics.m123810e(this.__typename, communicationCenterConversationView.__typename) && Intrinsics.m123810e(this.conversation, communicationCenterConversationView.conversation) && Intrinsics.m123810e(this.conversationMetadata, communicationCenterConversationView.conversationMetadata) && Intrinsics.m123810e(this.emptyState, communicationCenterConversationView.emptyState) && Intrinsics.m123810e(this.messageInput, communicationCenterConversationView.messageInput) && Intrinsics.m123810e(this.banner, communicationCenterConversationView.banner) && Intrinsics.m123810e(this.impressionAnalytics, communicationCenterConversationView.impressionAnalytics) && Intrinsics.m123810e(this.fileUploadSection, communicationCenterConversationView.fileUploadSection);
        }

        /* renamed from: f, reason: from getter */
        public final ImpressionAnalytics getImpressionAnalytics() {
            return this.impressionAnalytics;
        }

        @NotNull
        /* renamed from: g, reason: from getter */
        public final MessageInput getMessageInput() {
            return this.messageInput;
        }

        @NotNull
        /* renamed from: h, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public int hashCode() {
            int iHashCode = ((((this.__typename.hashCode() * 31) + this.conversation.hashCode()) * 31) + this.conversationMetadata.hashCode()) * 31;
            EmptyState emptyState = this.emptyState;
            int iHashCode2 = (((iHashCode + (emptyState == null ? 0 : emptyState.hashCode())) * 31) + this.messageInput.hashCode()) * 31;
            Banner banner = this.banner;
            int iHashCode3 = (iHashCode2 + (banner == null ? 0 : banner.hashCode())) * 31;
            ImpressionAnalytics impressionAnalytics = this.impressionAnalytics;
            int iHashCode4 = (iHashCode3 + (impressionAnalytics == null ? 0 : impressionAnalytics.hashCode())) * 31;
            FileUploadSection fileUploadSection = this.fileUploadSection;
            return iHashCode4 + (fileUploadSection != null ? fileUploadSection.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "CommunicationCenterConversationView(__typename=" + this.__typename + ", conversation=" + this.conversation + ", conversationMetadata=" + this.conversationMetadata + ", emptyState=" + this.emptyState + ", messageInput=" + this.messageInput + ", banner=" + this.banner + ", impressionAnalytics=" + this.impressionAnalytics + ", fileUploadSection=" + this.fileUploadSection + ")";
        }
    }

    /* compiled from: CommunicationCenterConversationViewQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lwb/h$d;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.h$d, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m248466a() {
            return "query communicationCenterConversationViewQuery($context: ContextInput!, $conversationId: String!) { communicationCenter(context: $context) { communicationCenterConversationView(conversationId: $conversationId) { __typename conversation { __typename ...communicationCenterMessageFragment } conversationMetadata { __typename ...communicationCenterConversationMetadataFragment } emptyState { __typename ...emptyState } messageInput { __typename ...communicationCenterMessageInputFragment } banner { __typename ...banner } impressionAnalytics { __typename ...clientSideImpressionEventAnalytics } fileUploadSection { __typename ...fileUploadSection } } } }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment communicationCenterUiLinkAction on UILinkAction { accessibility resource { value } target analytics { __typename ...clientSideAnalytics } }  fragment icon on Icon { id description size token theme title spotLight }  fragment egdsButton on EGDSButton { __typename accessibility disabled icon { __typename ...icon } primary analytics { __typename ...clientSideAnalytics } }  fragment communicationCenterButton on CommunicationCenterButton { action { __typename ...communicationCenterUiLinkAction } button { __typename ...egdsButton } }  fragment uiLinkActionFragment on UILinkAction { __typename accessibility resource { __typename value } target }  fragment iconFragment on Icon { description id token size theme spotLight title withBackground }  fragment egdsButtonFragment on EGDSButton { accessibility disabled primary icon { __typename ...iconFragment } }  fragment communicationCenterAttachmentMetadataFragment on CommunicationCenterAttachmentMetadata { name mediaType mediaUrl uniqueAttachmentId isDocument fileSize icon { __typename ...iconFragment } }  fragment communicationCenterAttachmentListFragment on CommunicationCenterAttachment { action { __typename ...uiLinkActionFragment } button { __typename ...egdsButtonFragment } metadata { __typename ...communicationCenterAttachmentMetadataFragment } }  fragment egdsStylizedText on EGDSStylizedText { text theme weight size }  fragment communicationCenterBookingUpdateFragment on BookingUpdate { attribute { __typename ...egdsStylizedText } updatedAttributeValue { __typename ...egdsStylizedText } existingAttributeValue { __typename ...egdsStylizedText } }  fragment egdsPlainText on EGDSPlainText { text accessibility }  fragment httpURI on HttpURI { value relativePath }  fragment geoURI on GeoURI { latitude longitude uncertainty }  fragment mailToURI on MailToURI { emailAddress }  fragment telURI on TelURI { phoneNumber }  fragment uri on URI { __typename value ...httpURI ...geoURI ...mailToURI ...telURI }  fragment uiLinkAction on UILinkAction { accessibility resource { __typename ...uri } target analytics { __typename ...clientSideAnalytics } }  fragment egdsInlineLink on EGDSInlineLink { text disabled linkTextSize: size linkAction: action { __typename ...uiLinkAction } }  fragment communicationCenterMessageDescriptionFragment on MessageDescription { text title { __typename ...egdsStylizedText } textList { __typename ...egdsPlainText ...egdsInlineLink } }  fragment communicationCenterMessageFragment on Message { alignment attachments { __typename ...communicationCenterButton } attachmentList { __typename ...communicationCenterAttachmentListFragment } bookingUpdates { __typename ...communicationCenterBookingUpdateFragment } callToActionButtons { __typename ...communicationCenterButton } description { __typename ...communicationCenterMessageDescriptionFragment } messageType senderName timeStamp title { __typename ...egdsStylizedText } icon { __typename ...iconFragment } }  fragment mark on Mark { __typename description token url { __typename ...httpURI } markSize: size }  fragment UIGraphicFragment on UIGraphic { __typename ... on Icon { __typename ...icon } ... on Illustration { description id link: url } ... on Mark { __typename ...mark } }  fragment egdsGraphicText on EGDSGraphicText { text graphic { __typename ...UIGraphicFragment } trailingGraphics { __typename ...UIGraphicFragment } }  fragment communicationCenterConversationMetadataFragment on ConversationMetadata { defaultMessageDeliveryText failedMessageText { __typename ...egdsGraphicText } loadingText retry { __typename ...communicationCenterButton } }  fragment egdsText on EGDSText { text }  fragment image on Image { aspectRatio description url thumbnailClickAnalytics { __typename ...clientSideAnalytics } }  fragment clientSideImpressionEventAnalytics on ClientSideImpressionEventAnalytics { event referrerId linkName }  fragment emptyState on CommunicationCenterEmptyState { actions { __typename ...communicationCenterButton } body { __typename ...egdsText } image { __typename ...image } title { __typename ...egdsStylizedText } emptyStateType impressionAnalytics { __typename ...clientSideImpressionEventAnalytics } }  fragment egdsMinLengthInputValidation on EGDSMinLengthInputValidation { minLength }  fragment egdsMaxLengthInputValidation on EGDSMaxLengthInputValidation { maxLength }  fragment egdsRegexInputValidationFragment on EGDSRegexInputValidation { pattern }  fragment egdsInputValidation on EGDSInputValidation { __typename errorMessage ...egdsMinLengthInputValidation ...egdsMaxLengthInputValidation ...egdsRegexInputValidationFragment }  fragment egdsTextAreaInputField on EGDSTextAreaInputField { isDisabled: disabled egdsElementId errorMessage instructions label leftIcon { __typename ...icon } minRows maxRows placeholder readOnly required rightIcon { __typename ...icon } value validations { __typename ...egdsInputValidation } }  fragment communicationCenterMessageInputFragment on MessageInput { input { __typename ...egdsTextAreaInputField } sendMessageButton { __typename ...communicationCenterButton } }  fragment banner on CommunicationCenterBanner { action { __typename ...communicationCenterButton } icon { __typename ...icon } theme title impressionAnalytics { __typename ...clientSideImpressionEventAnalytics } }  fragment uiSecondaryButton on UISecondaryButton { action { analytics { __typename ...clientSideAnalytics } } primary accessibility analytics { __typename ...clientSideAnalytics } icon { __typename ...icon } disabled }  fragment fileUploadValidation on ConversationViewFileUploadValidation { errorBody errorHeader maxSize type }  fragment fileUploadSection on ConversationViewFileUpload { uploadButton { __typename ...uiSecondaryButton } fileTypeAllowed maxUploads validations { __typename ...fileUploadValidation } impressionAnalytics { __typename ...clientSideImpressionEventAnalytics } clickAnalytics { __typename ...clientSideAnalytics } }";
        }

        public Companion() {
        }
    }

    /* compiled from: CommunicationCenterConversationViewQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwb/h$e;", "", "", "__typename", "Lre/dh;", "communicationCenterMessageFragment", "<init>", "(Ljava/lang/String;Lre/dh;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/dh;", "()Lre/dh;", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.h$e, reason: from toString */
    public static final /* data */ class Conversation {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CommunicationCenterMessageFragment communicationCenterMessageFragment;

        public Conversation(@NotNull String __typename, @NotNull CommunicationCenterMessageFragment communicationCenterMessageFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(communicationCenterMessageFragment, "communicationCenterMessageFragment");
            this.__typename = __typename;
            this.communicationCenterMessageFragment = communicationCenterMessageFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CommunicationCenterMessageFragment getCommunicationCenterMessageFragment() {
            return this.communicationCenterMessageFragment;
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
            return Intrinsics.m123810e(this.__typename, conversation.__typename) && Intrinsics.m123810e(this.communicationCenterMessageFragment, conversation.communicationCenterMessageFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.communicationCenterMessageFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Conversation(__typename=" + this.__typename + ", communicationCenterMessageFragment=" + this.communicationCenterMessageFragment + ")";
        }
    }

    /* compiled from: CommunicationCenterConversationViewQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwb/h$f;", "", "", "__typename", "Lre/vg;", "communicationCenterConversationMetadataFragment", "<init>", "(Ljava/lang/String;Lre/vg;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/vg;", "()Lre/vg;", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.h$f, reason: from toString */
    public static final /* data */ class ConversationMetadata {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CommunicationCenterConversationMetadataFragment communicationCenterConversationMetadataFragment;

        public ConversationMetadata(@NotNull String __typename, @NotNull CommunicationCenterConversationMetadataFragment communicationCenterConversationMetadataFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(communicationCenterConversationMetadataFragment, "communicationCenterConversationMetadataFragment");
            this.__typename = __typename;
            this.communicationCenterConversationMetadataFragment = communicationCenterConversationMetadataFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CommunicationCenterConversationMetadataFragment getCommunicationCenterConversationMetadataFragment() {
            return this.communicationCenterConversationMetadataFragment;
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
            if (!(other instanceof ConversationMetadata)) {
                return false;
            }
            ConversationMetadata conversationMetadata = (ConversationMetadata) other;
            return Intrinsics.m123810e(this.__typename, conversationMetadata.__typename) && Intrinsics.m123810e(this.communicationCenterConversationMetadataFragment, conversationMetadata.communicationCenterConversationMetadataFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.communicationCenterConversationMetadataFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "ConversationMetadata(__typename=" + this.__typename + ", communicationCenterConversationMetadataFragment=" + this.communicationCenterConversationMetadataFragment + ")";
        }
    }

    /* compiled from: CommunicationCenterConversationViewQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lwb/h$g;", "Lma/y0$a;", "Lwb/h$b;", "communicationCenter", "<init>", "(Lwb/h$b;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lwb/h$b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lwb/h$b;", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.h$g, reason: from toString */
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

    /* compiled from: CommunicationCenterConversationViewQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwb/h$h;", "", "", "__typename", "Llg1/s3;", "emptyState", "<init>", "(Ljava/lang/String;Llg1/s3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Llg1/s3;", "()Llg1/s3;", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.h$h, reason: from toString */
    public static final /* data */ class EmptyState {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final lg1.EmptyState emptyState;

        public EmptyState(@NotNull String __typename, @NotNull lg1.EmptyState emptyState) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(emptyState, "emptyState");
            this.__typename = __typename;
            this.emptyState = emptyState;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final lg1.EmptyState getEmptyState() {
            return this.emptyState;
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
            if (!(other instanceof EmptyState)) {
                return false;
            }
            EmptyState emptyState = (EmptyState) other;
            return Intrinsics.m123810e(this.__typename, emptyState.__typename) && Intrinsics.m123810e(this.emptyState, emptyState.emptyState);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.emptyState.hashCode();
        }

        @NotNull
        public String toString() {
            return "EmptyState(__typename=" + this.__typename + ", emptyState=" + this.emptyState + ")";
        }
    }

    /* compiled from: CommunicationCenterConversationViewQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwb/h$i;", "", "", "__typename", "Lre/av;", "fileUploadSection", "<init>", "(Ljava/lang/String;Lre/av;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/av;", "()Lre/av;", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.h$i, reason: from toString */
    public static final /* data */ class FileUploadSection {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final re.FileUploadSection fileUploadSection;

        public FileUploadSection(@NotNull String __typename, @NotNull re.FileUploadSection fileUploadSection) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(fileUploadSection, "fileUploadSection");
            this.__typename = __typename;
            this.fileUploadSection = fileUploadSection;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final re.FileUploadSection getFileUploadSection() {
            return this.fileUploadSection;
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
            if (!(other instanceof FileUploadSection)) {
                return false;
            }
            FileUploadSection fileUploadSection = (FileUploadSection) other;
            return Intrinsics.m123810e(this.__typename, fileUploadSection.__typename) && Intrinsics.m123810e(this.fileUploadSection, fileUploadSection.fileUploadSection);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.fileUploadSection.hashCode();
        }

        @NotNull
        public String toString() {
            return "FileUploadSection(__typename=" + this.__typename + ", fileUploadSection=" + this.fileUploadSection + ")";
        }
    }

    /* compiled from: CommunicationCenterConversationViewQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwb/h$j;", "", "", "__typename", "Lke/n;", "clientSideImpressionEventAnalytics", "<init>", "(Ljava/lang/String;Lke/n;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/n;", "()Lke/n;", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.h$j, reason: from toString */
    public static final /* data */ class ImpressionAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClientSideImpressionEventAnalytics clientSideImpressionEventAnalytics;

        public ImpressionAnalytics(@NotNull String __typename, @NotNull ClientSideImpressionEventAnalytics clientSideImpressionEventAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(clientSideImpressionEventAnalytics, "clientSideImpressionEventAnalytics");
            this.__typename = __typename;
            this.clientSideImpressionEventAnalytics = clientSideImpressionEventAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ClientSideImpressionEventAnalytics getClientSideImpressionEventAnalytics() {
            return this.clientSideImpressionEventAnalytics;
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
            if (!(other instanceof ImpressionAnalytics)) {
                return false;
            }
            ImpressionAnalytics impressionAnalytics = (ImpressionAnalytics) other;
            return Intrinsics.m123810e(this.__typename, impressionAnalytics.__typename) && Intrinsics.m123810e(this.clientSideImpressionEventAnalytics, impressionAnalytics.clientSideImpressionEventAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.clientSideImpressionEventAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "ImpressionAnalytics(__typename=" + this.__typename + ", clientSideImpressionEventAnalytics=" + this.clientSideImpressionEventAnalytics + ")";
        }
    }

    /* compiled from: CommunicationCenterConversationViewQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwb/h$k;", "", "", "__typename", "Lre/mh;", "communicationCenterMessageInputFragment", "<init>", "(Ljava/lang/String;Lre/mh;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/mh;", "()Lre/mh;", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.h$k, reason: from toString */
    public static final /* data */ class MessageInput {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CommunicationCenterMessageInputFragment communicationCenterMessageInputFragment;

        public MessageInput(@NotNull String __typename, @NotNull CommunicationCenterMessageInputFragment communicationCenterMessageInputFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(communicationCenterMessageInputFragment, "communicationCenterMessageInputFragment");
            this.__typename = __typename;
            this.communicationCenterMessageInputFragment = communicationCenterMessageInputFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CommunicationCenterMessageInputFragment getCommunicationCenterMessageInputFragment() {
            return this.communicationCenterMessageInputFragment;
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
            if (!(other instanceof MessageInput)) {
                return false;
            }
            MessageInput messageInput = (MessageInput) other;
            return Intrinsics.m123810e(this.__typename, messageInput.__typename) && Intrinsics.m123810e(this.communicationCenterMessageInputFragment, messageInput.communicationCenterMessageInputFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.communicationCenterMessageInputFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "MessageInput(__typename=" + this.__typename + ", communicationCenterMessageInputFragment=" + this.communicationCenterMessageInputFragment + ")";
        }
    }

    public CommunicationCenterConversationViewQuery(@NotNull ContextInput context, @NotNull String conversationId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        this.context = context;
        this.conversationId = conversationId;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C82407z0.f340132a, false, 1, null);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getConversationId() {
        return this.conversationId;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m248466a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CommunicationCenterConversationViewQuery)) {
            return false;
        }
        CommunicationCenterConversationViewQuery communicationCenterConversationViewQuery = (CommunicationCenterConversationViewQuery) other;
        return Intrinsics.m123810e(this.context, communicationCenterConversationViewQuery.context) && Intrinsics.m123810e(this.conversationId, communicationCenterConversationViewQuery.conversationId);
    }

    public int hashCode() {
        return (this.context.hashCode() * 31) + this.conversationId.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "7ca18a25066f210277f79285cb24fe1a20fe83d69a98000fc2384d747c145593";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "communicationCenterConversationViewQuery";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C79519h.f327940a.m250695a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C81996e1.f339009a.m259565a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "CommunicationCenterConversationViewQuery(context=" + this.context + ", conversationId=" + this.conversationId + ")";
    }
}
