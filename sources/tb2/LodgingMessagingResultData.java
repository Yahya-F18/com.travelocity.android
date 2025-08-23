package tb2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.salesforce.marketingcloud.notifications.NotificationMessage;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import qr1.C62959d;
import qr1.C62965j;
import qr1.C62970o;

/* compiled from: LodgingMessagingResultData.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u001b\b\u0087\b\u0018\u00002\u00020\u0001B[\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u0019\u001a\u00020\u00102\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001c\u001a\u0004\b \u0010\u001eR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b\u001f\u0010#R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b \u0010\"\u001a\u0004\b!\u0010#R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u001d\u0010$\u001a\u0004\b%\u0010&R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u0013\u0010'\u001a\u0004\b(\u0010)R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\u0011\u0010*\u001a\u0004\b\u001b\u0010\u0015¨\u0006+"}, m122960d2 = {"Ltb2/e;", "", "Ltb2/z;", "title", NotificationMessage.NOTIF_KEY_SUB_TITLE, "Ltb2/g;", "primaryAction", "secondaryAction", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "Ltb2/y;", "featuredImage", "", "footerText", "<init>", "(Ltb2/z;Ltb2/z;Ltb2/g;Ltb2/g;Ljava/lang/Integer;Ltb2/y;Ljava/lang/String;)V", "", "g", "()Z", PhoneLaunchActivity.TAG, "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ltb2/z;", "e", "()Ltb2/z;", "b", "d", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ltb2/g;", "()Ltb2/g;", "Ljava/lang/Integer;", "getIndex", "()Ljava/lang/Integer;", "Ltb2/y;", "getFeaturedImage", "()Ltb2/y;", "Ljava/lang/String;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tb2.e, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class LodgingMessagingResultData {

    /* renamed from: h */
    public static final int f288891h;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final MessagingResultTitle title;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final MessagingResultTitle subtitle;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final MessagingAction primaryAction;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final MessagingAction secondaryAction;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final Integer index;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final MessagingImage featuredImage;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final String footerText;

    static {
        int i14 = C62965j.f251167c;
        int i15 = C62959d.f251130g;
        int i16 = C62970o.f251191d;
        f288891h = i14 | i14 | i15 | i16 | i15 | i16;
    }

    public LodgingMessagingResultData() {
        this(null, null, null, null, null, null, null, 127, null);
    }

    /* renamed from: a, reason: from getter */
    public final String getFooterText() {
        return this.footerText;
    }

    /* renamed from: b, reason: from getter */
    public final MessagingAction getPrimaryAction() {
        return this.primaryAction;
    }

    /* renamed from: c, reason: from getter */
    public final MessagingAction getSecondaryAction() {
        return this.secondaryAction;
    }

    /* renamed from: d, reason: from getter */
    public final MessagingResultTitle getSubtitle() {
        return this.subtitle;
    }

    /* renamed from: e, reason: from getter */
    public final MessagingResultTitle getTitle() {
        return this.title;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LodgingMessagingResultData)) {
            return false;
        }
        LodgingMessagingResultData lodgingMessagingResultData = (LodgingMessagingResultData) other;
        return Intrinsics.m123810e(this.title, lodgingMessagingResultData.title) && Intrinsics.m123810e(this.subtitle, lodgingMessagingResultData.subtitle) && Intrinsics.m123810e(this.primaryAction, lodgingMessagingResultData.primaryAction) && Intrinsics.m123810e(this.secondaryAction, lodgingMessagingResultData.secondaryAction) && Intrinsics.m123810e(this.index, lodgingMessagingResultData.index) && Intrinsics.m123810e(this.featuredImage, lodgingMessagingResultData.featuredImage) && Intrinsics.m123810e(this.footerText, lodgingMessagingResultData.footerText);
    }

    /* renamed from: f */
    public final boolean m224881f() {
        return (this.primaryAction == null && this.secondaryAction == null) ? false : true;
    }

    /* renamed from: g */
    public final boolean m224882g() {
        MessagingResultTitle messagingResultTitle = this.title;
        if (messagingResultTitle != null ? messagingResultTitle.m224940e() : false) {
            return true;
        }
        MessagingResultTitle messagingResultTitle2 = this.subtitle;
        return messagingResultTitle2 != null ? messagingResultTitle2.m224940e() : false;
    }

    public int hashCode() {
        MessagingResultTitle messagingResultTitle = this.title;
        int iHashCode = (messagingResultTitle == null ? 0 : messagingResultTitle.hashCode()) * 31;
        MessagingResultTitle messagingResultTitle2 = this.subtitle;
        int iHashCode2 = (iHashCode + (messagingResultTitle2 == null ? 0 : messagingResultTitle2.hashCode())) * 31;
        MessagingAction messagingAction = this.primaryAction;
        int iHashCode3 = (iHashCode2 + (messagingAction == null ? 0 : messagingAction.hashCode())) * 31;
        MessagingAction messagingAction2 = this.secondaryAction;
        int iHashCode4 = (iHashCode3 + (messagingAction2 == null ? 0 : messagingAction2.hashCode())) * 31;
        Integer num = this.index;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        MessagingImage messagingImage = this.featuredImage;
        int iHashCode6 = (iHashCode5 + (messagingImage == null ? 0 : messagingImage.hashCode())) * 31;
        String str = this.footerText;
        return iHashCode6 + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "LodgingMessagingResultData(title=" + this.title + ", subtitle=" + this.subtitle + ", primaryAction=" + this.primaryAction + ", secondaryAction=" + this.secondaryAction + ", index=" + this.index + ", featuredImage=" + this.featuredImage + ", footerText=" + this.footerText + ")";
    }

    public LodgingMessagingResultData(MessagingResultTitle messagingResultTitle, MessagingResultTitle messagingResultTitle2, MessagingAction messagingAction, MessagingAction messagingAction2, Integer num, MessagingImage messagingImage, String str) {
        this.title = messagingResultTitle;
        this.subtitle = messagingResultTitle2;
        this.primaryAction = messagingAction;
        this.secondaryAction = messagingAction2;
        this.index = num;
        this.featuredImage = messagingImage;
        this.footerText = str;
    }

    public /* synthetic */ LodgingMessagingResultData(MessagingResultTitle messagingResultTitle, MessagingResultTitle messagingResultTitle2, MessagingAction messagingAction, MessagingAction messagingAction2, Integer num, MessagingImage messagingImage, String str, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : messagingResultTitle, (i14 & 2) != 0 ? null : messagingResultTitle2, (i14 & 4) != 0 ? null : messagingAction, (i14 & 8) != 0 ? null : messagingAction2, (i14 & 16) != 0 ? null : num, (i14 & 32) != 0 ? null : messagingImage, (i14 & 64) != 0 ? null : str);
    }
}
