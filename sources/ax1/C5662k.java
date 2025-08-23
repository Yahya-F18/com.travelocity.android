package ax1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.QuickAccessFilterPillData;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md0.ShoppingSearchCriteriaInput;
import org.jetbrains.annotations.NotNull;

/* compiled from: DealListingFilters.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\r\u0010\u000fR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lax1/k;", "Lax1/h;", "Lhr2/s0;", "data", "Lmd0/ge3;", "searchCriteriaInput", "", "shouldPersistFilter", "<init>", "(Lhr2/s0;Lmd0/ge3;Z)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lhr2/s0;", "()Lhr2/s0;", "b", "Lmd0/ge3;", "()Lmd0/ge3;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Z", "()Z", "deal-discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ax1.k */
/* loaded from: classes18.dex */
public final class C5662k extends AbstractC5659h {

    /* renamed from: d */
    public static final int f30163d = QuickAccessFilterPillData.f123822b;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final QuickAccessFilterPillData data;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final ShoppingSearchCriteriaInput searchCriteriaInput;

    /* renamed from: c, reason: from kotlin metadata */
    public final boolean shouldPersistFilter;

    public /* synthetic */ C5662k(QuickAccessFilterPillData quickAccessFilterPillData, ShoppingSearchCriteriaInput shoppingSearchCriteriaInput, boolean z14, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(quickAccessFilterPillData, shoppingSearchCriteriaInput, (i14 & 4) != 0 ? false : z14);
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final QuickAccessFilterPillData getData() {
        return this.data;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final ShoppingSearchCriteriaInput getSearchCriteriaInput() {
        return this.searchCriteriaInput;
    }

    /* renamed from: c, reason: from getter */
    public final boolean getShouldPersistFilter() {
        return this.shouldPersistFilter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5662k(@NotNull QuickAccessFilterPillData data, @NotNull ShoppingSearchCriteriaInput searchCriteriaInput, boolean z14) {
        super(null);
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(searchCriteriaInput, "searchCriteriaInput");
        this.data = data;
        this.searchCriteriaInput = searchCriteriaInput;
        this.shouldPersistFilter = z14;
    }
}
