package md0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: PropertyShopOptionsInput.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001BO\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0002\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0002\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001f\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017R\u001f\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u0018\u0010\u0017R\u001f\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0016\u001a\u0004\b\u0019\u0010\u0017R\u001f\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0016\u001a\u0004\b\u001a\u0010\u0017¨\u0006\u001b"}, m122960d2 = {"Lmd0/h33;", "", "Lma/w0;", "Lmd0/yx1;", "listings", "", "paandiRedirection", "Lmd0/lr2;", "points", "", "typeaheadRegionType", "<init>", "(Lma/w0;Lma/w0;Lma/w0;Lma/w0;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lma/w0;", "()Lma/w0;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.h33, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class PropertyShopOptionsInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<yx1> listings;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> paandiRedirection;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<lr2> points;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<Integer> typeaheadRegionType;

    public PropertyShopOptionsInput() {
        this(null, null, null, null, 15, null);
    }

    @NotNull
    /* renamed from: a */
    public final AbstractC46506w0<yx1> m150881a() {
        return this.listings;
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<String> m150882b() {
        return this.paandiRedirection;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<lr2> m150883c() {
        return this.points;
    }

    @NotNull
    /* renamed from: d */
    public final AbstractC46506w0<Integer> m150884d() {
        return this.typeaheadRegionType;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PropertyShopOptionsInput)) {
            return false;
        }
        PropertyShopOptionsInput propertyShopOptionsInput = (PropertyShopOptionsInput) other;
        return Intrinsics.m123810e(this.listings, propertyShopOptionsInput.listings) && Intrinsics.m123810e(this.paandiRedirection, propertyShopOptionsInput.paandiRedirection) && Intrinsics.m123810e(this.points, propertyShopOptionsInput.points) && Intrinsics.m123810e(this.typeaheadRegionType, propertyShopOptionsInput.typeaheadRegionType);
    }

    public int hashCode() {
        return (((((this.listings.hashCode() * 31) + this.paandiRedirection.hashCode()) * 31) + this.points.hashCode()) * 31) + this.typeaheadRegionType.hashCode();
    }

    @NotNull
    public String toString() {
        return "PropertyShopOptionsInput(listings=" + this.listings + ", paandiRedirection=" + this.paandiRedirection + ", points=" + this.points + ", typeaheadRegionType=" + this.typeaheadRegionType + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PropertyShopOptionsInput(@NotNull AbstractC46506w0<? extends yx1> listings, @NotNull AbstractC46506w0<String> paandiRedirection, @NotNull AbstractC46506w0<? extends lr2> points, @NotNull AbstractC46506w0<Integer> typeaheadRegionType) {
        Intrinsics.checkNotNullParameter(listings, "listings");
        Intrinsics.checkNotNullParameter(paandiRedirection, "paandiRedirection");
        Intrinsics.checkNotNullParameter(points, "points");
        Intrinsics.checkNotNullParameter(typeaheadRegionType, "typeaheadRegionType");
        this.listings = listings;
        this.paandiRedirection = paandiRedirection;
        this.points = points;
        this.typeaheadRegionType = typeaheadRegionType;
    }

    public /* synthetic */ PropertyShopOptionsInput(AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, AbstractC46506w0 abstractC46506w03, AbstractC46506w0 abstractC46506w04, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0, (i14 & 2) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w02, (i14 & 4) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w03, (i14 & 8) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w04);
    }
}
