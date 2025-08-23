package pk;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.libraries.places.api.model.PlaceTypes;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductLocationAddress.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0019B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u000bR\u001f\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, m122960d2 = {"Lpk/b;", "Lma/m0;", "", "__typename", "", PlaceTypes.ADDRESS, "Lpk/b$a;", "coordinates", "<init>", "(Ljava/lang/String;Ljava/util/List;Lpk/b$a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "e", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", PhoneLaunchActivity.TAG, "Lpk/b$a;", "b", "()Lpk/b$a;", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: pk.b, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class ProductLocationAddress implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final List<String> address;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final Coordinates coordinates;

    /* compiled from: ProductLocationAddress.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lpk/b$a;", "", "", "__typename", "Lpk/m;", "productLocationCoordinates", "<init>", "(Ljava/lang/String;Lpk/m;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lpk/m;", "()Lpk/m;", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: pk.b$a, reason: from toString */
    public static final /* data */ class Coordinates {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ProductLocationCoordinates productLocationCoordinates;

        public Coordinates(@NotNull String __typename, @NotNull ProductLocationCoordinates productLocationCoordinates) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(productLocationCoordinates, "productLocationCoordinates");
            this.__typename = __typename;
            this.productLocationCoordinates = productLocationCoordinates;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ProductLocationCoordinates getProductLocationCoordinates() {
            return this.productLocationCoordinates;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Coordinates)) {
                return false;
            }
            Coordinates coordinates = (Coordinates) other;
            return Intrinsics.m123810e(this.__typename, coordinates.__typename) && Intrinsics.m123810e(this.productLocationCoordinates, coordinates.productLocationCoordinates);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.productLocationCoordinates.hashCode();
        }

        @NotNull
        public String toString() {
            return "Coordinates(__typename=" + this.__typename + ", productLocationCoordinates=" + this.productLocationCoordinates + ")";
        }
    }

    public ProductLocationAddress(@NotNull String __typename, List<String> list, Coordinates coordinates) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        this.__typename = __typename;
        this.address = list;
        this.coordinates = coordinates;
    }

    /* renamed from: a */
    public final List<String> m188644a() {
        return this.address;
    }

    /* renamed from: b, reason: from getter */
    public final Coordinates getCoordinates() {
        return this.coordinates;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProductLocationAddress)) {
            return false;
        }
        ProductLocationAddress productLocationAddress = (ProductLocationAddress) other;
        return Intrinsics.m123810e(this.__typename, productLocationAddress.__typename) && Intrinsics.m123810e(this.address, productLocationAddress.address) && Intrinsics.m123810e(this.coordinates, productLocationAddress.coordinates);
    }

    public int hashCode() {
        int iHashCode = this.__typename.hashCode() * 31;
        List<String> list = this.address;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        Coordinates coordinates = this.coordinates;
        return iHashCode2 + (coordinates != null ? coordinates.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ProductLocationAddress(__typename=" + this.__typename + ", address=" + this.address + ", coordinates=" + this.coordinates + ")";
    }
}
