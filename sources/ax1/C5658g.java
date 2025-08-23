package ax1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: DealListingFilters.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m122960d2 = {"Lax1/g;", "Lax1/h;", "Lax1/a;", "data", "<init>", "(Lax1/a;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lax1/a;", "()Lax1/a;", "deal-discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ax1.g */
/* loaded from: classes18.dex */
public final class C5658g extends AbstractC5659h {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final AllDestinationFilterPillData data;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5658g(@NotNull AllDestinationFilterPillData data) {
        super(null);
        Intrinsics.checkNotNullParameter(data, "data");
        this.data = data;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final AllDestinationFilterPillData getData() {
        return this.data;
    }
}
