package ax1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: DealListingFilters.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0018\u001a\u00020\u00078\u0016X\u0096D¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0017\u0010\tR\u001a\u0010\u001d\u001a\u00020\u00198\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0012\u0010\u001c¨\u0006\u001e"}, m122960d2 = {"Lax1/i;", "Lax1/l;", "", "Lax1/h;", OTUXParamsKeys.OT_UX_FILTER_LIST, "<init>", "(Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "b", "()Ljava/util/List;", "Ljava/lang/String;", "getId", "id", "Lax1/m;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lax1/m;", "()Lax1/m;", "itemType", "deal-discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ax1.i, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class DealListingFiltersData implements InterfaceC5663l {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<AbstractC5659h> filterList;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final String id;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final EnumC5664m itemType;

    /* JADX WARN: Multi-variable type inference failed */
    public DealListingFiltersData(@NotNull List<? extends AbstractC5659h> filterList) {
        Intrinsics.checkNotNullParameter(filterList, "filterList");
        this.filterList = filterList;
        this.id = "deal_all_destination_filter";
        this.itemType = EnumC5664m.f30172i;
    }

    @Override // ax1.InterfaceC5666o
    @NotNull
    /* renamed from: a, reason: from getter */
    public EnumC5664m getItemType() {
        return this.itemType;
    }

    @NotNull
    /* renamed from: b */
    public final List<AbstractC5659h> m25861b() {
        return this.filterList;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof DealListingFiltersData) && Intrinsics.m123810e(this.filterList, ((DealListingFiltersData) other).filterList);
    }

    public int hashCode() {
        return this.filterList.hashCode();
    }

    @NotNull
    public String toString() {
        return "DealListingFiltersData(filterList=" + this.filterList + ")";
    }
}
