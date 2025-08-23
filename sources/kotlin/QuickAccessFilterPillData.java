package kotlin;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: QuickAccessFilterPillData.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lhr2/s0;", "", "", "Lhr2/r0;", "quickFilters", "<init>", "(Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "sort-and-filter_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: hr2.s0, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class QuickAccessFilterPillData {

    /* renamed from: b */
    public static final int f123822b = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<AbstractC32855r0> quickFilters;

    /* JADX WARN: Multi-variable type inference failed */
    public QuickAccessFilterPillData(@NotNull List<? extends AbstractC32855r0> quickFilters) {
        Intrinsics.checkNotNullParameter(quickFilters, "quickFilters");
        this.quickFilters = quickFilters;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC32855r0> m97514a() {
        return this.quickFilters;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof QuickAccessFilterPillData) && Intrinsics.m123810e(this.quickFilters, ((QuickAccessFilterPillData) other).quickFilters);
    }

    public int hashCode() {
        return this.quickFilters.hashCode();
    }

    @NotNull
    public String toString() {
        return "QuickAccessFilterPillData(quickFilters=" + this.quickFilters + ")";
    }
}
