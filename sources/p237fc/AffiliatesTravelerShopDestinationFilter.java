package p237fc;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: AffiliatesTravelerShopDestinationFilter.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0013B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lfc/x3;", "Lma/m0;", "Lfc/x3$a;", "destinationSearchField", "<init>", "(Lfc/x3$a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lfc/x3$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lfc/x3$a;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: fc.x3, reason: from toString */
/* loaded from: classes12.dex */
public final /* data */ class AffiliatesTravelerShopDestinationFilter implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final DestinationSearchField destinationSearchField;

    /* compiled from: AffiliatesTravelerShopDestinationFilter.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lfc/x3$a;", "", "", "__typename", "Lfc/l4;", "affiliatesTypeaheadInputField", "<init>", "(Ljava/lang/String;Lfc/l4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lfc/l4;", "()Lfc/l4;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fc.x3$a, reason: from toString */
    public static final /* data */ class DestinationSearchField {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final AffiliatesTypeaheadInputField affiliatesTypeaheadInputField;

        public DestinationSearchField(@NotNull String __typename, @NotNull AffiliatesTypeaheadInputField affiliatesTypeaheadInputField) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(affiliatesTypeaheadInputField, "affiliatesTypeaheadInputField");
            this.__typename = __typename;
            this.affiliatesTypeaheadInputField = affiliatesTypeaheadInputField;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AffiliatesTypeaheadInputField getAffiliatesTypeaheadInputField() {
            return this.affiliatesTypeaheadInputField;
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
            if (!(other instanceof DestinationSearchField)) {
                return false;
            }
            DestinationSearchField destinationSearchField = (DestinationSearchField) other;
            return Intrinsics.m123810e(this.__typename, destinationSearchField.__typename) && Intrinsics.m123810e(this.affiliatesTypeaheadInputField, destinationSearchField.affiliatesTypeaheadInputField);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.affiliatesTypeaheadInputField.hashCode();
        }

        @NotNull
        public String toString() {
            return "DestinationSearchField(__typename=" + this.__typename + ", affiliatesTypeaheadInputField=" + this.affiliatesTypeaheadInputField + ")";
        }
    }

    public AffiliatesTravelerShopDestinationFilter(@NotNull DestinationSearchField destinationSearchField) {
        Intrinsics.checkNotNullParameter(destinationSearchField, "destinationSearchField");
        this.destinationSearchField = destinationSearchField;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final DestinationSearchField getDestinationSearchField() {
        return this.destinationSearchField;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof AffiliatesTravelerShopDestinationFilter) && Intrinsics.m123810e(this.destinationSearchField, ((AffiliatesTravelerShopDestinationFilter) other).destinationSearchField);
    }

    public int hashCode() {
        return this.destinationSearchField.hashCode();
    }

    @NotNull
    public String toString() {
        return "AffiliatesTravelerShopDestinationFilter(destinationSearchField=" + this.destinationSearchField + ")";
    }
}
