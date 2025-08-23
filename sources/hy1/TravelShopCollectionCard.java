package hy1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TravelShopResponse.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u000fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0018\u001a\u0004\b\u001b\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0018\u001a\u0004\b\u001a\u0010\u000fR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0018\u001a\u0004\b\u001c\u0010\u000fR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0018\u001a\u0004\b\u0017\u0010\u000fR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001e\u001a\u0004\b\u001d\u0010\u001fR\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u0018\u001a\u0004\b \u0010\u000fR\u0019\u0010\u000b\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b!\u0010\u001e\u001a\u0004\b!\u0010\u001f¨\u0006\""}, m122960d2 = {"Lhy1/a;", "", "", "travelShopCardTitle", "travelShopCardSubtitle", "travelShopCardDescription", "travelShopCardImage", "travelShopCardAvatar", "Lke/l;", "travelShopCardImpression", "travelShopDeepLink", "travelShopDeepLinkAnalytics", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lke/l;Ljava/lang/String;Lke/l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PhoneLaunchActivity.TAG, "b", "e", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "Lke/l;", "()Lke/l;", "g", "h", "destination_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: hy1.a, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class TravelShopCollectionCard {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String travelShopCardTitle;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String travelShopCardSubtitle;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String travelShopCardDescription;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String travelShopCardImage;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String travelShopCardAvatar;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final ClientSideAnalytics travelShopCardImpression;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final String travelShopDeepLink;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final ClientSideAnalytics travelShopDeepLinkAnalytics;

    public TravelShopCollectionCard(@NotNull String travelShopCardTitle, @NotNull String travelShopCardSubtitle, @NotNull String travelShopCardDescription, @NotNull String travelShopCardImage, @NotNull String travelShopCardAvatar, ClientSideAnalytics clientSideAnalytics, @NotNull String travelShopDeepLink, ClientSideAnalytics clientSideAnalytics2) {
        Intrinsics.checkNotNullParameter(travelShopCardTitle, "travelShopCardTitle");
        Intrinsics.checkNotNullParameter(travelShopCardSubtitle, "travelShopCardSubtitle");
        Intrinsics.checkNotNullParameter(travelShopCardDescription, "travelShopCardDescription");
        Intrinsics.checkNotNullParameter(travelShopCardImage, "travelShopCardImage");
        Intrinsics.checkNotNullParameter(travelShopCardAvatar, "travelShopCardAvatar");
        Intrinsics.checkNotNullParameter(travelShopDeepLink, "travelShopDeepLink");
        this.travelShopCardTitle = travelShopCardTitle;
        this.travelShopCardSubtitle = travelShopCardSubtitle;
        this.travelShopCardDescription = travelShopCardDescription;
        this.travelShopCardImage = travelShopCardImage;
        this.travelShopCardAvatar = travelShopCardAvatar;
        this.travelShopCardImpression = clientSideAnalytics;
        this.travelShopDeepLink = travelShopDeepLink;
        this.travelShopDeepLinkAnalytics = clientSideAnalytics2;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getTravelShopCardAvatar() {
        return this.travelShopCardAvatar;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getTravelShopCardDescription() {
        return this.travelShopCardDescription;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getTravelShopCardImage() {
        return this.travelShopCardImage;
    }

    /* renamed from: d, reason: from getter */
    public final ClientSideAnalytics getTravelShopCardImpression() {
        return this.travelShopCardImpression;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String getTravelShopCardSubtitle() {
        return this.travelShopCardSubtitle;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TravelShopCollectionCard)) {
            return false;
        }
        TravelShopCollectionCard travelShopCollectionCard = (TravelShopCollectionCard) other;
        return Intrinsics.m123810e(this.travelShopCardTitle, travelShopCollectionCard.travelShopCardTitle) && Intrinsics.m123810e(this.travelShopCardSubtitle, travelShopCollectionCard.travelShopCardSubtitle) && Intrinsics.m123810e(this.travelShopCardDescription, travelShopCollectionCard.travelShopCardDescription) && Intrinsics.m123810e(this.travelShopCardImage, travelShopCollectionCard.travelShopCardImage) && Intrinsics.m123810e(this.travelShopCardAvatar, travelShopCollectionCard.travelShopCardAvatar) && Intrinsics.m123810e(this.travelShopCardImpression, travelShopCollectionCard.travelShopCardImpression) && Intrinsics.m123810e(this.travelShopDeepLink, travelShopCollectionCard.travelShopDeepLink) && Intrinsics.m123810e(this.travelShopDeepLinkAnalytics, travelShopCollectionCard.travelShopDeepLinkAnalytics);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final String getTravelShopCardTitle() {
        return this.travelShopCardTitle;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final String getTravelShopDeepLink() {
        return this.travelShopDeepLink;
    }

    /* renamed from: h, reason: from getter */
    public final ClientSideAnalytics getTravelShopDeepLinkAnalytics() {
        return this.travelShopDeepLinkAnalytics;
    }

    public int hashCode() {
        int iHashCode = ((((((((this.travelShopCardTitle.hashCode() * 31) + this.travelShopCardSubtitle.hashCode()) * 31) + this.travelShopCardDescription.hashCode()) * 31) + this.travelShopCardImage.hashCode()) * 31) + this.travelShopCardAvatar.hashCode()) * 31;
        ClientSideAnalytics clientSideAnalytics = this.travelShopCardImpression;
        int iHashCode2 = (((iHashCode + (clientSideAnalytics == null ? 0 : clientSideAnalytics.hashCode())) * 31) + this.travelShopDeepLink.hashCode()) * 31;
        ClientSideAnalytics clientSideAnalytics2 = this.travelShopDeepLinkAnalytics;
        return iHashCode2 + (clientSideAnalytics2 != null ? clientSideAnalytics2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "TravelShopCollectionCard(travelShopCardTitle=" + this.travelShopCardTitle + ", travelShopCardSubtitle=" + this.travelShopCardSubtitle + ", travelShopCardDescription=" + this.travelShopCardDescription + ", travelShopCardImage=" + this.travelShopCardImage + ", travelShopCardAvatar=" + this.travelShopCardAvatar + ", travelShopCardImpression=" + this.travelShopCardImpression + ", travelShopDeepLink=" + this.travelShopDeepLink + ", travelShopDeepLinkAnalytics=" + this.travelShopDeepLinkAnalytics + ")";
    }
}
