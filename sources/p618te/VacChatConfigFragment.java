package p618te;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.f50;
import md0.m35;
import org.jetbrains.annotations.NotNull;

/* compiled from: VacChatConfigFragment.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001:\u0004\u0015\u0019\u001b\u0013B\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, m122960d2 = {"Lte/y1;", "Lma/m0;", "Lte/y1$b;", "chatCapabilities", "Lte/y1$a;", "channelOrigin", "<init>", "(Lte/y1$b;Lte/y1$a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lte/y1$b;", "b", "()Lte/y1$b;", "e", "Lte/y1$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lte/y1$a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: te.y1, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class VacChatConfigFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final ChatCapabilities chatCapabilities;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final ChannelOrigin channelOrigin;

    /* compiled from: VacChatConfigFragment.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Lte/y1$a;", "", "", "partnerGuid", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: te.y1$a, reason: from toString */
    public static final /* data */ class ChannelOrigin {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String partnerGuid;

        public ChannelOrigin(@NotNull String partnerGuid) {
            Intrinsics.checkNotNullParameter(partnerGuid, "partnerGuid");
            this.partnerGuid = partnerGuid;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getPartnerGuid() {
            return this.partnerGuid;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ChannelOrigin) && Intrinsics.m123810e(this.partnerGuid, ((ChannelOrigin) other).partnerGuid);
        }

        public int hashCode() {
            return this.partnerGuid.hashCode();
        }

        @NotNull
        public String toString() {
            return "ChannelOrigin(partnerGuid=" + this.partnerGuid + ")";
        }
    }

    /* compiled from: VacChatConfigFragment.kt */
    @Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0016\b\u0087\b\u0018\u00002\u00020\u0001B[\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0018\u001a\u00020\u00022\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\u001cR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001b\u001a\u0004\b\u001d\u0010\u001cR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001b\u001a\u0004\b\u001e\u0010\u001cR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001b\u001a\u0004\b \u0010\u001cR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\u001b\u001a\u0004\b\"\u0010\u001cR\u001f\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b!\u0010%R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b \u0010&\u001a\u0004\b\u001f\u0010'R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b\"\u0010(\u001a\u0004\b#\u0010)¨\u0006*"}, m122960d2 = {"Lte/y1$b;", "", "", "enableCoachmark", "enableHistory", "enableTagging", "showAvatar", "showParticipantEventMarker", "", "Lmd0/f50;", "participantTypesForEventMarkers", "Lte/y1$c;", "notificationConfig", "Lte/y1$d;", "presenceConfig", "<init>", "(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/util/List;Lte/y1$c;Lte/y1$d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "g", "e", "h", PhoneLaunchActivity.TAG, "Ljava/util/List;", "()Ljava/util/List;", "Lte/y1$c;", "()Lte/y1$c;", "Lte/y1$d;", "()Lte/y1$d;", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: te.y1$b, reason: from toString */
    public static final /* data */ class ChatCapabilities {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final Boolean enableCoachmark;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final Boolean enableHistory;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final Boolean enableTagging;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final Boolean showAvatar;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final Boolean showParticipantEventMarker;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final List<f50> participantTypesForEventMarkers;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        @NotNull
        public final NotificationConfig notificationConfig;

        /* renamed from: h, reason: from kotlin metadata and from toString */
        public final PresenceConfig presenceConfig;

        /* JADX WARN: Multi-variable type inference failed */
        public ChatCapabilities(Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, Boolean bool5, List<? extends f50> list, @NotNull NotificationConfig notificationConfig, PresenceConfig presenceConfig) {
            Intrinsics.checkNotNullParameter(notificationConfig, "notificationConfig");
            this.enableCoachmark = bool;
            this.enableHistory = bool2;
            this.enableTagging = bool3;
            this.showAvatar = bool4;
            this.showParticipantEventMarker = bool5;
            this.participantTypesForEventMarkers = list;
            this.notificationConfig = notificationConfig;
            this.presenceConfig = presenceConfig;
        }

        /* renamed from: a, reason: from getter */
        public final Boolean getEnableCoachmark() {
            return this.enableCoachmark;
        }

        /* renamed from: b, reason: from getter */
        public final Boolean getEnableHistory() {
            return this.enableHistory;
        }

        /* renamed from: c, reason: from getter */
        public final Boolean getEnableTagging() {
            return this.enableTagging;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final NotificationConfig getNotificationConfig() {
            return this.notificationConfig;
        }

        /* renamed from: e */
        public final List<f50> m226370e() {
            return this.participantTypesForEventMarkers;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ChatCapabilities)) {
                return false;
            }
            ChatCapabilities chatCapabilities = (ChatCapabilities) other;
            return Intrinsics.m123810e(this.enableCoachmark, chatCapabilities.enableCoachmark) && Intrinsics.m123810e(this.enableHistory, chatCapabilities.enableHistory) && Intrinsics.m123810e(this.enableTagging, chatCapabilities.enableTagging) && Intrinsics.m123810e(this.showAvatar, chatCapabilities.showAvatar) && Intrinsics.m123810e(this.showParticipantEventMarker, chatCapabilities.showParticipantEventMarker) && Intrinsics.m123810e(this.participantTypesForEventMarkers, chatCapabilities.participantTypesForEventMarkers) && Intrinsics.m123810e(this.notificationConfig, chatCapabilities.notificationConfig) && Intrinsics.m123810e(this.presenceConfig, chatCapabilities.presenceConfig);
        }

        /* renamed from: f, reason: from getter */
        public final PresenceConfig getPresenceConfig() {
            return this.presenceConfig;
        }

        /* renamed from: g, reason: from getter */
        public final Boolean getShowAvatar() {
            return this.showAvatar;
        }

        /* renamed from: h, reason: from getter */
        public final Boolean getShowParticipantEventMarker() {
            return this.showParticipantEventMarker;
        }

        public int hashCode() {
            Boolean bool = this.enableCoachmark;
            int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
            Boolean bool2 = this.enableHistory;
            int iHashCode2 = (iHashCode + (bool2 == null ? 0 : bool2.hashCode())) * 31;
            Boolean bool3 = this.enableTagging;
            int iHashCode3 = (iHashCode2 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
            Boolean bool4 = this.showAvatar;
            int iHashCode4 = (iHashCode3 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
            Boolean bool5 = this.showParticipantEventMarker;
            int iHashCode5 = (iHashCode4 + (bool5 == null ? 0 : bool5.hashCode())) * 31;
            List<f50> list = this.participantTypesForEventMarkers;
            int iHashCode6 = (((iHashCode5 + (list == null ? 0 : list.hashCode())) * 31) + this.notificationConfig.hashCode()) * 31;
            PresenceConfig presenceConfig = this.presenceConfig;
            return iHashCode6 + (presenceConfig != null ? presenceConfig.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "ChatCapabilities(enableCoachmark=" + this.enableCoachmark + ", enableHistory=" + this.enableHistory + ", enableTagging=" + this.enableTagging + ", showAvatar=" + this.showAvatar + ", showParticipantEventMarker=" + this.showParticipantEventMarker + ", participantTypesForEventMarkers=" + this.participantTypesForEventMarkers + ", notificationConfig=" + this.notificationConfig + ", presenceConfig=" + this.presenceConfig + ")";
        }
    }

    /* compiled from: VacChatConfigFragment.kt */
    @Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000e\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0014\u001a\u0004\b\u0010\u0010\t¨\u0006\u0015"}, m122960d2 = {"Lte/y1$c;", "", "", "enableSound", "", "audioUrl", "<init>", "(ZLjava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Z", "b", "()Z", "Ljava/lang/String;", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: te.y1$c, reason: from toString */
    public static final /* data */ class NotificationConfig {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final boolean enableSound;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String audioUrl;

        public NotificationConfig(boolean z14, String str) {
            this.enableSound = z14;
            this.audioUrl = str;
        }

        /* renamed from: a, reason: from getter */
        public final String getAudioUrl() {
            return this.audioUrl;
        }

        /* renamed from: b, reason: from getter */
        public final boolean getEnableSound() {
            return this.enableSound;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NotificationConfig)) {
                return false;
            }
            NotificationConfig notificationConfig = (NotificationConfig) other;
            return this.enableSound == notificationConfig.enableSound && Intrinsics.m123810e(this.audioUrl, notificationConfig.audioUrl);
        }

        public int hashCode() {
            int iHashCode = Boolean.hashCode(this.enableSound) * 31;
            String str = this.audioUrl;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        @NotNull
        public String toString() {
            return "NotificationConfig(enableSound=" + this.enableSound + ", audioUrl=" + this.audioUrl + ")";
        }
    }

    /* compiled from: VacChatConfigFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lte/y1$d;", "", "", "heartbeatIntervalInMillis", "Lmd0/m35;", "mode", "<init>", "(Ljava/lang/Integer;Lmd0/m35;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "b", "Lmd0/m35;", "()Lmd0/m35;", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: te.y1$d, reason: from toString */
    public static final /* data */ class PresenceConfig {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final Integer heartbeatIntervalInMillis;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final m35 mode;

        public PresenceConfig(Integer num, @NotNull m35 mode) {
            Intrinsics.checkNotNullParameter(mode, "mode");
            this.heartbeatIntervalInMillis = num;
            this.mode = mode;
        }

        /* renamed from: a, reason: from getter */
        public final Integer getHeartbeatIntervalInMillis() {
            return this.heartbeatIntervalInMillis;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final m35 getMode() {
            return this.mode;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PresenceConfig)) {
                return false;
            }
            PresenceConfig presenceConfig = (PresenceConfig) other;
            return Intrinsics.m123810e(this.heartbeatIntervalInMillis, presenceConfig.heartbeatIntervalInMillis) && this.mode == presenceConfig.mode;
        }

        public int hashCode() {
            Integer num = this.heartbeatIntervalInMillis;
            return ((num == null ? 0 : num.hashCode()) * 31) + this.mode.hashCode();
        }

        @NotNull
        public String toString() {
            return "PresenceConfig(heartbeatIntervalInMillis=" + this.heartbeatIntervalInMillis + ", mode=" + this.mode + ")";
        }
    }

    public VacChatConfigFragment(ChatCapabilities chatCapabilities, @NotNull ChannelOrigin channelOrigin) {
        Intrinsics.checkNotNullParameter(channelOrigin, "channelOrigin");
        this.chatCapabilities = chatCapabilities;
        this.channelOrigin = channelOrigin;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ChannelOrigin getChannelOrigin() {
        return this.channelOrigin;
    }

    /* renamed from: b, reason: from getter */
    public final ChatCapabilities getChatCapabilities() {
        return this.chatCapabilities;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VacChatConfigFragment)) {
            return false;
        }
        VacChatConfigFragment vacChatConfigFragment = (VacChatConfigFragment) other;
        return Intrinsics.m123810e(this.chatCapabilities, vacChatConfigFragment.chatCapabilities) && Intrinsics.m123810e(this.channelOrigin, vacChatConfigFragment.channelOrigin);
    }

    public int hashCode() {
        ChatCapabilities chatCapabilities = this.chatCapabilities;
        return ((chatCapabilities == null ? 0 : chatCapabilities.hashCode()) * 31) + this.channelOrigin.hashCode();
    }

    @NotNull
    public String toString() {
        return "VacChatConfigFragment(chatCapabilities=" + this.chatCapabilities + ", channelOrigin=" + this.channelOrigin + ")";
    }
}
