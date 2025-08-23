package ez1;

import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: WishListEntryPointData.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u0019\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0016\u001a\u0004\b\u001a\u0010\rR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001b\u001a\u0004\b\u0018\u0010\u001cR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u0015\u0010\u001f¨\u0006 "}, m122960d2 = {"Lez1/c;", "", "", Constants.HOTEL_FILTER_ACCESSIBILITY, "title", "subTitle", "Lez1/j;", "buttonContent", "Lez1/l;", "badgeContent", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lez1/j;Lez1/l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "getAccessibility", "b", "d", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lez1/j;", "()Lez1/j;", "e", "Lez1/l;", "()Lez1/l;", "destination_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ez1.c, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class InfoWishListHeading {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String accessibility;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String title;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String subTitle;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final WishListButton buttonContent;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final WishlistBadge badgeContent;

    public InfoWishListHeading(String str, @NotNull String title, @NotNull String subTitle, WishListButton wishListButton, WishlistBadge wishlistBadge) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subTitle, "subTitle");
        this.accessibility = str;
        this.title = title;
        this.subTitle = subTitle;
        this.buttonContent = wishListButton;
        this.badgeContent = wishlistBadge;
    }

    /* renamed from: a, reason: from getter */
    public final WishlistBadge getBadgeContent() {
        return this.badgeContent;
    }

    /* renamed from: b, reason: from getter */
    public final WishListButton getButtonContent() {
        return this.buttonContent;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getSubTitle() {
        return this.subTitle;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InfoWishListHeading)) {
            return false;
        }
        InfoWishListHeading infoWishListHeading = (InfoWishListHeading) other;
        return Intrinsics.m123810e(this.accessibility, infoWishListHeading.accessibility) && Intrinsics.m123810e(this.title, infoWishListHeading.title) && Intrinsics.m123810e(this.subTitle, infoWishListHeading.subTitle) && Intrinsics.m123810e(this.buttonContent, infoWishListHeading.buttonContent) && Intrinsics.m123810e(this.badgeContent, infoWishListHeading.badgeContent);
    }

    public int hashCode() {
        String str = this.accessibility;
        int iHashCode = (((((str == null ? 0 : str.hashCode()) * 31) + this.title.hashCode()) * 31) + this.subTitle.hashCode()) * 31;
        WishListButton wishListButton = this.buttonContent;
        int iHashCode2 = (iHashCode + (wishListButton == null ? 0 : wishListButton.hashCode())) * 31;
        WishlistBadge wishlistBadge = this.badgeContent;
        return iHashCode2 + (wishlistBadge != null ? wishlistBadge.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "InfoWishListHeading(accessibility=" + this.accessibility + ", title=" + this.title + ", subTitle=" + this.subTitle + ", buttonContent=" + this.buttonContent + ", badgeContent=" + this.badgeContent + ")";
    }
}
