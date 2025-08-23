package fz2;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ImageElement;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: VirtualAgentJsonToGraphQlConvertor.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0015\u001a\u0004\b\u0017\u0010\fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0015\u001a\u0004\b\u0018\u0010\fR$\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u0015\u001a\u0004\b\u001a\u0010\f\"\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0015\u001a\u0004\b\u0014\u0010\fR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0015\u001a\u0004\b\u0019\u0010\f¨\u0006\u001d"}, m122960d2 = {"Lfz2/v;", "", "", GrowthMobileProviderImpl.MESSAGE, "messageId", "timeStamp", "status", ImageElement.JSON_PROPERTY_ACCESSIBILITY_LABEL, "newMessageAccessibilityAnnouncement", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, PhoneLaunchActivity.TAG, "d", "e", "setStatus", "(Ljava/lang/String;)V", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: fz2.v, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class VacOutboundMessageElementTextData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String message;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String messageId;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final String timeStamp;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public String status;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String accessibilityLabel;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final String newMessageAccessibilityAnnouncement;

    public VacOutboundMessageElementTextData(@NotNull String message, @NotNull String messageId, String str, String str2, @NotNull String accessibilityLabel, String str3) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(messageId, "messageId");
        Intrinsics.checkNotNullParameter(accessibilityLabel, "accessibilityLabel");
        this.message = message;
        this.messageId = messageId;
        this.timeStamp = str;
        this.status = str2;
        this.accessibilityLabel = accessibilityLabel;
        this.newMessageAccessibilityAnnouncement = str3;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getAccessibilityLabel() {
        return this.accessibilityLabel;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getMessageId() {
        return this.messageId;
    }

    /* renamed from: d, reason: from getter */
    public final String getNewMessageAccessibilityAnnouncement() {
        return this.newMessageAccessibilityAnnouncement;
    }

    /* renamed from: e, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VacOutboundMessageElementTextData)) {
            return false;
        }
        VacOutboundMessageElementTextData vacOutboundMessageElementTextData = (VacOutboundMessageElementTextData) other;
        return Intrinsics.m123810e(this.message, vacOutboundMessageElementTextData.message) && Intrinsics.m123810e(this.messageId, vacOutboundMessageElementTextData.messageId) && Intrinsics.m123810e(this.timeStamp, vacOutboundMessageElementTextData.timeStamp) && Intrinsics.m123810e(this.status, vacOutboundMessageElementTextData.status) && Intrinsics.m123810e(this.accessibilityLabel, vacOutboundMessageElementTextData.accessibilityLabel) && Intrinsics.m123810e(this.newMessageAccessibilityAnnouncement, vacOutboundMessageElementTextData.newMessageAccessibilityAnnouncement);
    }

    /* renamed from: f, reason: from getter */
    public final String getTimeStamp() {
        return this.timeStamp;
    }

    public int hashCode() {
        int iHashCode = ((this.message.hashCode() * 31) + this.messageId.hashCode()) * 31;
        String str = this.timeStamp;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.status;
        int iHashCode3 = (((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.accessibilityLabel.hashCode()) * 31;
        String str3 = this.newMessageAccessibilityAnnouncement;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "VacOutboundMessageElementTextData(message=" + this.message + ", messageId=" + this.messageId + ", timeStamp=" + this.timeStamp + ", status=" + this.status + ", accessibilityLabel=" + this.accessibilityLabel + ", newMessageAccessibilityAnnouncement=" + this.newMessageAccessibilityAnnouncement + ")";
    }

    public /* synthetic */ VacOutboundMessageElementTextData(String str, String str2, String str3, String str4, String str5, String str6, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, str5, (i14 & 32) != 0 ? null : str6);
    }
}
