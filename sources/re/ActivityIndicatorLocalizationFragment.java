package re;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: ActivityIndicatorLocalizationFragment.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0015\u001a\u0004\b\u0018\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0015\u001a\u0004\b\u001a\u0010\u000bR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0015\u001a\u0004\b\u0017\u0010\u000bR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0015\u001a\u0004\b\u0014\u0010\u000b¨\u0006\u001d"}, m122960d2 = {"Lre/j;", "Lma/m0;", "", "activityIndicatorMessage", "humanTyping", "multipleParticipantsTyping", "virtualAgentTyping", "typingIndicatorAccessibilityAnnouncementTemplate", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "e", "b", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "g", "h", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: re.j, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class ActivityIndicatorLocalizationFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String activityIndicatorMessage;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String humanTyping;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final String multipleParticipantsTyping;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final String virtualAgentTyping;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final String typingIndicatorAccessibilityAnnouncementTemplate;

    public ActivityIndicatorLocalizationFragment(@NotNull String activityIndicatorMessage, @NotNull String humanTyping, @NotNull String multipleParticipantsTyping, @NotNull String virtualAgentTyping, @NotNull String typingIndicatorAccessibilityAnnouncementTemplate) {
        Intrinsics.checkNotNullParameter(activityIndicatorMessage, "activityIndicatorMessage");
        Intrinsics.checkNotNullParameter(humanTyping, "humanTyping");
        Intrinsics.checkNotNullParameter(multipleParticipantsTyping, "multipleParticipantsTyping");
        Intrinsics.checkNotNullParameter(virtualAgentTyping, "virtualAgentTyping");
        Intrinsics.checkNotNullParameter(typingIndicatorAccessibilityAnnouncementTemplate, "typingIndicatorAccessibilityAnnouncementTemplate");
        this.activityIndicatorMessage = activityIndicatorMessage;
        this.humanTyping = humanTyping;
        this.multipleParticipantsTyping = multipleParticipantsTyping;
        this.virtualAgentTyping = virtualAgentTyping;
        this.typingIndicatorAccessibilityAnnouncementTemplate = typingIndicatorAccessibilityAnnouncementTemplate;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getActivityIndicatorMessage() {
        return this.activityIndicatorMessage;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getHumanTyping() {
        return this.humanTyping;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getMultipleParticipantsTyping() {
        return this.multipleParticipantsTyping;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getTypingIndicatorAccessibilityAnnouncementTemplate() {
        return this.typingIndicatorAccessibilityAnnouncementTemplate;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String getVirtualAgentTyping() {
        return this.virtualAgentTyping;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ActivityIndicatorLocalizationFragment)) {
            return false;
        }
        ActivityIndicatorLocalizationFragment activityIndicatorLocalizationFragment = (ActivityIndicatorLocalizationFragment) other;
        return Intrinsics.m123810e(this.activityIndicatorMessage, activityIndicatorLocalizationFragment.activityIndicatorMessage) && Intrinsics.m123810e(this.humanTyping, activityIndicatorLocalizationFragment.humanTyping) && Intrinsics.m123810e(this.multipleParticipantsTyping, activityIndicatorLocalizationFragment.multipleParticipantsTyping) && Intrinsics.m123810e(this.virtualAgentTyping, activityIndicatorLocalizationFragment.virtualAgentTyping) && Intrinsics.m123810e(this.typingIndicatorAccessibilityAnnouncementTemplate, activityIndicatorLocalizationFragment.typingIndicatorAccessibilityAnnouncementTemplate);
    }

    public int hashCode() {
        return (((((((this.activityIndicatorMessage.hashCode() * 31) + this.humanTyping.hashCode()) * 31) + this.multipleParticipantsTyping.hashCode()) * 31) + this.virtualAgentTyping.hashCode()) * 31) + this.typingIndicatorAccessibilityAnnouncementTemplate.hashCode();
    }

    @NotNull
    public String toString() {
        return "ActivityIndicatorLocalizationFragment(activityIndicatorMessage=" + this.activityIndicatorMessage + ", humanTyping=" + this.humanTyping + ", multipleParticipantsTyping=" + this.multipleParticipantsTyping + ", virtualAgentTyping=" + this.virtualAgentTyping + ", typingIndicatorAccessibilityAnnouncementTemplate=" + this.typingIndicatorAccessibilityAnnouncementTemplate + ")";
    }
}
