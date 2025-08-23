package uy1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.salesforce.marketingcloud.notifications.NotificationMessage;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: DestinationHeroData.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0087\b\u0018\u00002\u00020\u0001B[\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u0011R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001a\u001a\u0004\b\u001c\u0010\u0011R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001a\u001a\u0004\b\u001d\u0010\u0011R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001a\u001a\u0004\b\u001f\u0010\u0011R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001a\u001a\u0004\b \u0010\u0011R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\u001a\u001a\u0004\b\"\u0010\u0011R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u001a\u001a\u0004\b\u001e\u0010\u0011R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001a\u001a\u0004\b#\u0010\u0011R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\"\u0010$\u001a\u0004\b!\u0010%R\u0019\u0010\r\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b\u001b\u0010%¨\u0006&"}, m122960d2 = {"Luy1/e;", "", "", "backgroundImage", "contentDescription", "iconContentDescription", "superTitle", NotificationMessage.NOTIF_KEY_SUB_TITLE, "title", IconElement.JSON_PROPERTY_ICON, "travelGuideUrl", "Lke/l;", "impressionAnalytics", "clickAnalytics", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lke/l;Lke/l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "e", "d", "h", "g", PhoneLaunchActivity.TAG, "i", "j", "Lke/l;", "()Lke/l;", "destination_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: uy1.e, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class DestinationHeroData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String backgroundImage;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String contentDescription;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String iconContentDescription;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String superTitle;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String subtitle;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final String title;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final String icon;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final String travelGuideUrl;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final ClientSideAnalytics impressionAnalytics;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final ClientSideAnalytics clickAnalytics;

    public DestinationHeroData(@NotNull String backgroundImage, @NotNull String contentDescription, @NotNull String iconContentDescription, @NotNull String superTitle, @NotNull String subtitle, @NotNull String title, @NotNull String icon, @NotNull String travelGuideUrl, ClientSideAnalytics clientSideAnalytics, ClientSideAnalytics clientSideAnalytics2) {
        Intrinsics.checkNotNullParameter(backgroundImage, "backgroundImage");
        Intrinsics.checkNotNullParameter(contentDescription, "contentDescription");
        Intrinsics.checkNotNullParameter(iconContentDescription, "iconContentDescription");
        Intrinsics.checkNotNullParameter(superTitle, "superTitle");
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(travelGuideUrl, "travelGuideUrl");
        this.backgroundImage = backgroundImage;
        this.contentDescription = contentDescription;
        this.iconContentDescription = iconContentDescription;
        this.superTitle = superTitle;
        this.subtitle = subtitle;
        this.title = title;
        this.icon = icon;
        this.travelGuideUrl = travelGuideUrl;
        this.impressionAnalytics = clientSideAnalytics;
        this.clickAnalytics = clientSideAnalytics2;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getBackgroundImage() {
        return this.backgroundImage;
    }

    /* renamed from: b, reason: from getter */
    public final ClientSideAnalytics getClickAnalytics() {
        return this.clickAnalytics;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getContentDescription() {
        return this.contentDescription;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getIcon() {
        return this.icon;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String getIconContentDescription() {
        return this.iconContentDescription;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DestinationHeroData)) {
            return false;
        }
        DestinationHeroData destinationHeroData = (DestinationHeroData) other;
        return Intrinsics.m123810e(this.backgroundImage, destinationHeroData.backgroundImage) && Intrinsics.m123810e(this.contentDescription, destinationHeroData.contentDescription) && Intrinsics.m123810e(this.iconContentDescription, destinationHeroData.iconContentDescription) && Intrinsics.m123810e(this.superTitle, destinationHeroData.superTitle) && Intrinsics.m123810e(this.subtitle, destinationHeroData.subtitle) && Intrinsics.m123810e(this.title, destinationHeroData.title) && Intrinsics.m123810e(this.icon, destinationHeroData.icon) && Intrinsics.m123810e(this.travelGuideUrl, destinationHeroData.travelGuideUrl) && Intrinsics.m123810e(this.impressionAnalytics, destinationHeroData.impressionAnalytics) && Intrinsics.m123810e(this.clickAnalytics, destinationHeroData.clickAnalytics);
    }

    /* renamed from: f, reason: from getter */
    public final ClientSideAnalytics getImpressionAnalytics() {
        return this.impressionAnalytics;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    @NotNull
    /* renamed from: h, reason: from getter */
    public final String getSuperTitle() {
        return this.superTitle;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((this.backgroundImage.hashCode() * 31) + this.contentDescription.hashCode()) * 31) + this.iconContentDescription.hashCode()) * 31) + this.superTitle.hashCode()) * 31) + this.subtitle.hashCode()) * 31) + this.title.hashCode()) * 31) + this.icon.hashCode()) * 31) + this.travelGuideUrl.hashCode()) * 31;
        ClientSideAnalytics clientSideAnalytics = this.impressionAnalytics;
        int iHashCode2 = (iHashCode + (clientSideAnalytics == null ? 0 : clientSideAnalytics.hashCode())) * 31;
        ClientSideAnalytics clientSideAnalytics2 = this.clickAnalytics;
        return iHashCode2 + (clientSideAnalytics2 != null ? clientSideAnalytics2.hashCode() : 0);
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    /* renamed from: j, reason: from getter */
    public final String getTravelGuideUrl() {
        return this.travelGuideUrl;
    }

    @NotNull
    public String toString() {
        return "DestinationHeroData(backgroundImage=" + this.backgroundImage + ", contentDescription=" + this.contentDescription + ", iconContentDescription=" + this.iconContentDescription + ", superTitle=" + this.superTitle + ", subtitle=" + this.subtitle + ", title=" + this.title + ", icon=" + this.icon + ", travelGuideUrl=" + this.travelGuideUrl + ", impressionAnalytics=" + this.impressionAnalytics + ", clickAnalytics=" + this.clickAnalytics + ")";
    }
}
