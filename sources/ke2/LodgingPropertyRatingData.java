package ke2;

import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LodgingPropertyRatingData.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0010\u001a\u00020\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Lke2/a;", "", "", Constants.HOTEL_FILTER_ACCESSIBILITY, "Lke2/c;", "rating", "", "useAlternateIcon", "<init>", "(Ljava/lang/String;Lke2/c;Z)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke2/c;", "()Lke2/c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Z", "()Z", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ke2.a, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class LodgingPropertyRatingData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String accessibility;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC40281c rating;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final boolean useAlternateIcon;

    public LodgingPropertyRatingData(String str, @NotNull AbstractC40281c rating, boolean z14) {
        Intrinsics.checkNotNullParameter(rating, "rating");
        this.accessibility = str;
        this.rating = rating;
        this.useAlternateIcon = z14;
    }

    /* renamed from: a, reason: from getter */
    public final String getAccessibility() {
        return this.accessibility;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final AbstractC40281c getRating() {
        return this.rating;
    }

    /* renamed from: c, reason: from getter */
    public final boolean getUseAlternateIcon() {
        return this.useAlternateIcon;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LodgingPropertyRatingData)) {
            return false;
        }
        LodgingPropertyRatingData lodgingPropertyRatingData = (LodgingPropertyRatingData) other;
        return Intrinsics.m123810e(this.accessibility, lodgingPropertyRatingData.accessibility) && Intrinsics.m123810e(this.rating, lodgingPropertyRatingData.rating) && this.useAlternateIcon == lodgingPropertyRatingData.useAlternateIcon;
    }

    public int hashCode() {
        String str = this.accessibility;
        return ((((str == null ? 0 : str.hashCode()) * 31) + this.rating.hashCode()) * 31) + Boolean.hashCode(this.useAlternateIcon);
    }

    @NotNull
    public String toString() {
        return "LodgingPropertyRatingData(accessibility=" + this.accessibility + ", rating=" + this.rating + ", useAlternateIcon=" + this.useAlternateIcon + ")";
    }
}
