package com.expedia.bookings.shared.data;

import com.expedia.bookings.androidcommon.shared.data.DrawableProvider;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import com.salesforce.marketingcloud.notifications.NotificationMessage;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CarouselDataItem.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0013\n\u0002\u0010\b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001BW\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u0013\u0010 \u001a\u00020\r2\b\u0010!\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\"\u001a\u00020#H\u0016J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010*\u001a\u00020\rHÆ\u0003J\t\u0010+\u001a\u00020\u000fHÆ\u0003Ja\u0010,\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000fHÆ\u0001J\t\u0010-\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0013R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001f¨\u0006."}, m122960d2 = {"Lcom/expedia/bookings/shared/data/CarouselDataItem;", "", "id", "", "title", NotificationMessage.NOTIF_KEY_SUB_TITLE, "", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "Lcom/expedia/bookings/androidcommon/shared/data/DrawableProvider;", "badge", "Lcom/expedia/bookings/shared/data/BadgeDataItem;", "contentDescription", "hasImageBorder", "", "interactionEpochMillis", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/CharSequence;Lcom/expedia/bookings/androidcommon/shared/data/DrawableProvider;Lcom/expedia/bookings/shared/data/BadgeDataItem;Ljava/lang/String;ZJ)V", "getId", "()Ljava/lang/String;", "getTitle", "getSubtitle", "()Ljava/lang/CharSequence;", "getImage", "()Lcom/expedia/bookings/androidcommon/shared/data/DrawableProvider;", "getBadge", "()Lcom/expedia/bookings/shared/data/BadgeDataItem;", "getContentDescription", "getHasImageBorder", "()Z", "getInteractionEpochMillis", "()J", "equals", "other", "hashCode", "", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "toString", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class CarouselDataItem {
    public static final int $stable = 8;
    private final BadgeDataItem badge;
    private final String contentDescription;
    private final boolean hasImageBorder;

    @NotNull
    private final String id;
    private final DrawableProvider image;
    private final long interactionEpochMillis;
    private final CharSequence subtitle;

    @NotNull
    private final String title;

    public CarouselDataItem(@NotNull String id4, @NotNull String title, CharSequence charSequence, DrawableProvider drawableProvider, BadgeDataItem badgeDataItem, String str, boolean z14, long j14) {
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(title, "title");
        this.id = id4;
        this.title = title;
        this.subtitle = charSequence;
        this.image = drawableProvider;
        this.badge = badgeDataItem;
        this.contentDescription = str;
        this.hasImageBorder = z14;
        this.interactionEpochMillis = j14;
    }

    public static /* synthetic */ CarouselDataItem copy$default(CarouselDataItem carouselDataItem, String str, String str2, CharSequence charSequence, DrawableProvider drawableProvider, BadgeDataItem badgeDataItem, String str3, boolean z14, long j14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = carouselDataItem.id;
        }
        if ((i14 & 2) != 0) {
            str2 = carouselDataItem.title;
        }
        if ((i14 & 4) != 0) {
            charSequence = carouselDataItem.subtitle;
        }
        if ((i14 & 8) != 0) {
            drawableProvider = carouselDataItem.image;
        }
        if ((i14 & 16) != 0) {
            badgeDataItem = carouselDataItem.badge;
        }
        if ((i14 & 32) != 0) {
            str3 = carouselDataItem.contentDescription;
        }
        if ((i14 & 64) != 0) {
            z14 = carouselDataItem.hasImageBorder;
        }
        if ((i14 & 128) != 0) {
            j14 = carouselDataItem.interactionEpochMillis;
        }
        long j15 = j14;
        String str4 = str3;
        boolean z15 = z14;
        BadgeDataItem badgeDataItem2 = badgeDataItem;
        CharSequence charSequence2 = charSequence;
        return carouselDataItem.copy(str, str2, charSequence2, drawableProvider, badgeDataItem2, str4, z15, j15);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* renamed from: component3, reason: from getter */
    public final CharSequence getSubtitle() {
        return this.subtitle;
    }

    /* renamed from: component4, reason: from getter */
    public final DrawableProvider getImage() {
        return this.image;
    }

    /* renamed from: component5, reason: from getter */
    public final BadgeDataItem getBadge() {
        return this.badge;
    }

    /* renamed from: component6, reason: from getter */
    public final String getContentDescription() {
        return this.contentDescription;
    }

    /* renamed from: component7, reason: from getter */
    public final boolean getHasImageBorder() {
        return this.hasImageBorder;
    }

    /* renamed from: component8, reason: from getter */
    public final long getInteractionEpochMillis() {
        return this.interactionEpochMillis;
    }

    @NotNull
    public final CarouselDataItem copy(@NotNull String id4, @NotNull String title, CharSequence subtitle, DrawableProvider image, BadgeDataItem badge, String contentDescription, boolean hasImageBorder, long interactionEpochMillis) {
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(title, "title");
        return new CarouselDataItem(id4, title, subtitle, image, badge, contentDescription, hasImageBorder, interactionEpochMillis);
    }

    public boolean equals(Object other) {
        if (!(other instanceof CarouselDataItem)) {
            return false;
        }
        CarouselDataItem carouselDataItem = (CarouselDataItem) other;
        if (!Intrinsics.m123810e(this.id, carouselDataItem.id) || !Intrinsics.m123810e(this.title, carouselDataItem.title)) {
            return false;
        }
        CharSequence charSequence = this.subtitle;
        String string = charSequence != null ? charSequence.toString() : null;
        CharSequence charSequence2 = carouselDataItem.subtitle;
        return Intrinsics.m123810e(string, charSequence2 != null ? charSequence2.toString() : null) && Intrinsics.m123810e(this.image, carouselDataItem.image) && Intrinsics.m123810e(this.badge, carouselDataItem.badge) && Intrinsics.m123810e(this.contentDescription, carouselDataItem.contentDescription) && this.hasImageBorder == carouselDataItem.hasImageBorder && this.interactionEpochMillis == carouselDataItem.interactionEpochMillis;
    }

    public final BadgeDataItem getBadge() {
        return this.badge;
    }

    public final String getContentDescription() {
        return this.contentDescription;
    }

    public final boolean getHasImageBorder() {
        return this.hasImageBorder;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    public final DrawableProvider getImage() {
        return this.image;
    }

    public final long getInteractionEpochMillis() {
        return this.interactionEpochMillis;
    }

    public final CharSequence getSubtitle() {
        return this.subtitle;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        String string;
        int iHashCode = ((this.id.hashCode() * 31) + this.title.hashCode()) * 31;
        CharSequence charSequence = this.subtitle;
        int iHashCode2 = (iHashCode + ((charSequence == null || (string = charSequence.toString()) == null) ? 0 : string.hashCode())) * 31;
        DrawableProvider drawableProvider = this.image;
        int iHashCode3 = (iHashCode2 + (drawableProvider != null ? drawableProvider.hashCode() : 0)) * 31;
        BadgeDataItem badgeDataItem = this.badge;
        int iHashCode4 = (iHashCode3 + (badgeDataItem != null ? badgeDataItem.hashCode() : 0)) * 31;
        String str = this.contentDescription;
        return ((((iHashCode4 + (str != null ? str.hashCode() : 0)) * 31) + Boolean.hashCode(this.hasImageBorder)) * 31) + String.valueOf(this.interactionEpochMillis).hashCode();
    }

    @NotNull
    public String toString() {
        String str = this.id;
        String str2 = this.title;
        CharSequence charSequence = this.subtitle;
        return "CarouselDataItem(id=" + str + ", title=" + str2 + ", subtitle=" + ((Object) charSequence) + ", image=" + this.image + ", badge=" + this.badge + ", contentDescription=" + this.contentDescription + ", hasImageBorder=" + this.hasImageBorder + ", interactionEpochMillis=" + this.interactionEpochMillis + ")";
    }

    public /* synthetic */ CarouselDataItem(String str, String str2, CharSequence charSequence, DrawableProvider drawableProvider, BadgeDataItem badgeDataItem, String str3, boolean z14, long j14, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, charSequence, drawableProvider, (i14 & 16) != 0 ? null : badgeDataItem, (i14 & 32) != 0 ? null : str3, (i14 & 64) != 0 ? false : z14, (i14 & 128) != 0 ? 0L : j14);
    }
}
