package vx2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p618te.VirtualAgentControlInboundTextMessageFragment;

/* compiled from: VacChatModels.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u0001BG\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJR\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u000b\u001a\u00020\nHÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00022\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u001d\u001a\u0004\b\u0019\u0010\u0011R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001d\u001a\u0004\b\u001f\u0010\u0011R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b \u0010\u001d\u001a\u0004\b \u0010\u0011R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b!\u0010#R\u001a\u0010\u000b\u001a\u00020\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001b\u0010$\u001a\u0004\b%\u0010&¨\u0006'"}, m122960d2 = {"Lvx2/b;", "Lvx2/y;", "", "isActivityIndicatorMessage", "", "participantId", "messageId", "activityIndicatorMessage", "Lte/n8$a;", "avatar", "Lvx2/z;", "indicatorType", "<init>", "(ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lte/n8$a;Lvx2/z;)V", "b", "(ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lte/n8$a;Lvx2/z;)Lvx2/b;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Z", PhoneLaunchActivity.TAG, "()Z", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "getMessageId", "d", "e", "Lte/n8$a;", "()Lte/n8$a;", "Lvx2/z;", "getIndicatorType", "()Lvx2/z;", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: vx2.b, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class ActivityIndicatorEvent extends AbstractC78544y {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final boolean isActivityIndicatorMessage;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String participantId;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String messageId;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String activityIndicatorMessage;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final VirtualAgentControlInboundTextMessageFragment.Avatar avatar;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC78545z indicatorType;

    public /* synthetic */ ActivityIndicatorEvent(boolean z14, String str, String str2, String str3, VirtualAgentControlInboundTextMessageFragment.Avatar avatar, EnumC78545z enumC78545z, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? false : z14, (i14 & 2) != 0 ? null : str, str2, (i14 & 8) != 0 ? null : str3, (i14 & 16) != 0 ? null : avatar, (i14 & 32) != 0 ? EnumC78545z.f321814g : enumC78545z);
    }

    /* renamed from: c */
    public static /* synthetic */ ActivityIndicatorEvent m246444c(ActivityIndicatorEvent activityIndicatorEvent, boolean z14, String str, String str2, String str3, VirtualAgentControlInboundTextMessageFragment.Avatar avatar, EnumC78545z enumC78545z, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            z14 = activityIndicatorEvent.isActivityIndicatorMessage;
        }
        if ((i14 & 2) != 0) {
            str = activityIndicatorEvent.participantId;
        }
        if ((i14 & 4) != 0) {
            str2 = activityIndicatorEvent.messageId;
        }
        if ((i14 & 8) != 0) {
            str3 = activityIndicatorEvent.activityIndicatorMessage;
        }
        if ((i14 & 16) != 0) {
            avatar = activityIndicatorEvent.avatar;
        }
        if ((i14 & 32) != 0) {
            enumC78545z = activityIndicatorEvent.indicatorType;
        }
        VirtualAgentControlInboundTextMessageFragment.Avatar avatar2 = avatar;
        EnumC78545z enumC78545z2 = enumC78545z;
        return activityIndicatorEvent.m246446b(z14, str, str2, str3, avatar2, enumC78545z2);
    }

    @Override // vx2.AbstractC78544y
    /* renamed from: a, reason: from getter */
    public String getParticipantId() {
        return this.participantId;
    }

    @NotNull
    /* renamed from: b */
    public final ActivityIndicatorEvent m246446b(boolean isActivityIndicatorMessage, String participantId, @NotNull String messageId, String activityIndicatorMessage, VirtualAgentControlInboundTextMessageFragment.Avatar avatar, @NotNull EnumC78545z indicatorType) {
        Intrinsics.checkNotNullParameter(messageId, "messageId");
        Intrinsics.checkNotNullParameter(indicatorType, "indicatorType");
        return new ActivityIndicatorEvent(isActivityIndicatorMessage, participantId, messageId, activityIndicatorMessage, avatar, indicatorType);
    }

    /* renamed from: d, reason: from getter */
    public final String getActivityIndicatorMessage() {
        return this.activityIndicatorMessage;
    }

    /* renamed from: e, reason: from getter */
    public final VirtualAgentControlInboundTextMessageFragment.Avatar getAvatar() {
        return this.avatar;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ActivityIndicatorEvent)) {
            return false;
        }
        ActivityIndicatorEvent activityIndicatorEvent = (ActivityIndicatorEvent) other;
        return this.isActivityIndicatorMessage == activityIndicatorEvent.isActivityIndicatorMessage && Intrinsics.m123810e(this.participantId, activityIndicatorEvent.participantId) && Intrinsics.m123810e(this.messageId, activityIndicatorEvent.messageId) && Intrinsics.m123810e(this.activityIndicatorMessage, activityIndicatorEvent.activityIndicatorMessage) && Intrinsics.m123810e(this.avatar, activityIndicatorEvent.avatar) && this.indicatorType == activityIndicatorEvent.indicatorType;
    }

    /* renamed from: f, reason: from getter */
    public final boolean getIsActivityIndicatorMessage() {
        return this.isActivityIndicatorMessage;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.isActivityIndicatorMessage) * 31;
        String str = this.participantId;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.messageId.hashCode()) * 31;
        String str2 = this.activityIndicatorMessage;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        VirtualAgentControlInboundTextMessageFragment.Avatar avatar = this.avatar;
        return ((iHashCode3 + (avatar != null ? avatar.hashCode() : 0)) * 31) + this.indicatorType.hashCode();
    }

    @NotNull
    public String toString() {
        return "ActivityIndicatorEvent(isActivityIndicatorMessage=" + this.isActivityIndicatorMessage + ", participantId=" + this.participantId + ", messageId=" + this.messageId + ", activityIndicatorMessage=" + this.activityIndicatorMessage + ", avatar=" + this.avatar + ", indicatorType=" + this.indicatorType + ")";
    }

    public ActivityIndicatorEvent(boolean z14, String str, @NotNull String messageId, String str2, VirtualAgentControlInboundTextMessageFragment.Avatar avatar, @NotNull EnumC78545z indicatorType) {
        Intrinsics.checkNotNullParameter(messageId, "messageId");
        Intrinsics.checkNotNullParameter(indicatorType, "indicatorType");
        this.isActivityIndicatorMessage = z14;
        this.participantId = str;
        this.messageId = messageId;
        this.activityIndicatorMessage = str2;
        this.avatar = avatar;
        this.indicatorType = indicatorType;
    }
}
