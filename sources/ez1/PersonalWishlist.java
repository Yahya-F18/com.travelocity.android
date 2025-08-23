package ez1;

import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: WishListEntryPointData.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0014\u001a\u0004\b\u0016\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0014\u001a\u0004\b\u0017\u0010\u000bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0013\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lez1/e;", "", "", "title", "subTitle", Constants.HOTEL_FILTER_ACCESSIBILITY, "Lez1/g;", "personalLink", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lez1/g;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "getAccessibility", "d", "Lez1/g;", "()Lez1/g;", "destination_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ez1.e, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class PersonalWishlist {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String title;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String subTitle;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final String accessibility;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final PersonalWishlistLink personalLink;

    public PersonalWishlist(@NotNull String title, @NotNull String subTitle, String str, PersonalWishlistLink personalWishlistLink) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subTitle, "subTitle");
        this.title = title;
        this.subTitle = subTitle;
        this.accessibility = str;
        this.personalLink = personalWishlistLink;
    }

    /* renamed from: a, reason: from getter */
    public final PersonalWishlistLink getPersonalLink() {
        return this.personalLink;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getSubTitle() {
        return this.subTitle;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PersonalWishlist)) {
            return false;
        }
        PersonalWishlist personalWishlist = (PersonalWishlist) other;
        return Intrinsics.m123810e(this.title, personalWishlist.title) && Intrinsics.m123810e(this.subTitle, personalWishlist.subTitle) && Intrinsics.m123810e(this.accessibility, personalWishlist.accessibility) && Intrinsics.m123810e(this.personalLink, personalWishlist.personalLink);
    }

    public int hashCode() {
        int iHashCode = ((this.title.hashCode() * 31) + this.subTitle.hashCode()) * 31;
        String str = this.accessibility;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        PersonalWishlistLink personalWishlistLink = this.personalLink;
        return iHashCode2 + (personalWishlistLink != null ? personalWishlistLink.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PersonalWishlist(title=" + this.title + ", subTitle=" + this.subTitle + ", accessibility=" + this.accessibility + ", personalLink=" + this.personalLink + ")";
    }
}
