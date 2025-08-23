package ng2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: PropertyOffersConfigState.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ.\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0014\u001a\u0004\b\u0015\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0014\u001a\u0004\b\u001a\u0010\u000f¨\u0006\u001b"}, m122960d2 = {"Lng2/u;", "", "", "unitCategorizationHeight", "", "unitCategorizationYPosition", "imageCarouselHeight", "<init>", "(IFI)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(IFI)Lng2/u;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "getUnitCategorizationHeight", "b", "F", "getUnitCategorizationYPosition", "()F", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ng2.u, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class PropertyOffersConfigState {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final int unitCategorizationHeight;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final float unitCategorizationYPosition;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final int imageCarouselHeight;

    public PropertyOffersConfigState() {
        this(0, 0.0f, 0, 7, null);
    }

    /* renamed from: b */
    public static /* synthetic */ PropertyOffersConfigState m171388b(PropertyOffersConfigState propertyOffersConfigState, int i14, float f14, int i15, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            i14 = propertyOffersConfigState.unitCategorizationHeight;
        }
        if ((i16 & 2) != 0) {
            f14 = propertyOffersConfigState.unitCategorizationYPosition;
        }
        if ((i16 & 4) != 0) {
            i15 = propertyOffersConfigState.imageCarouselHeight;
        }
        return propertyOffersConfigState.m171389a(i14, f14, i15);
    }

    @NotNull
    /* renamed from: a */
    public final PropertyOffersConfigState m171389a(int unitCategorizationHeight, float unitCategorizationYPosition, int imageCarouselHeight) {
        return new PropertyOffersConfigState(unitCategorizationHeight, unitCategorizationYPosition, imageCarouselHeight);
    }

    /* renamed from: c, reason: from getter */
    public final int getImageCarouselHeight() {
        return this.imageCarouselHeight;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PropertyOffersConfigState)) {
            return false;
        }
        PropertyOffersConfigState propertyOffersConfigState = (PropertyOffersConfigState) other;
        return this.unitCategorizationHeight == propertyOffersConfigState.unitCategorizationHeight && Float.compare(this.unitCategorizationYPosition, propertyOffersConfigState.unitCategorizationYPosition) == 0 && this.imageCarouselHeight == propertyOffersConfigState.imageCarouselHeight;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.unitCategorizationHeight) * 31) + Float.hashCode(this.unitCategorizationYPosition)) * 31) + Integer.hashCode(this.imageCarouselHeight);
    }

    @NotNull
    public String toString() {
        return "PropertyOffersConfigState(unitCategorizationHeight=" + this.unitCategorizationHeight + ", unitCategorizationYPosition=" + this.unitCategorizationYPosition + ", imageCarouselHeight=" + this.imageCarouselHeight + ")";
    }

    public PropertyOffersConfigState(int i14, float f14, int i15) {
        this.unitCategorizationHeight = i14;
        this.unitCategorizationYPosition = f14;
        this.imageCarouselHeight = i15;
    }

    public /* synthetic */ PropertyOffersConfigState(int i14, float f14, int i15, int i16, DefaultConstructorMarker defaultConstructorMarker) {
        this((i16 & 1) != 0 ? 0 : i14, (i16 & 2) != 0 ? 0.0f : f14, (i16 & 4) != 0 ? 0 : i15);
    }
}
