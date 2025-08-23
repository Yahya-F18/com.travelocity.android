package le2;

import com.expedia.cars.utils.CarConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md0.xx1;
import org.jetbrains.annotations.NotNull;

/* compiled from: PropertiesQuickFilter.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0010\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0016\u001a\u0004\b\u0015\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lle2/n;", "", "Lmd0/xx1;", CarConstants.KEY_LINE_OF_BUSINESS, "", "isFromMap", "shouldShowAllFilterButtonOnly", "<init>", "(Lmd0/xx1;ZZ)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/xx1;", "()Lmd0/xx1;", "b", "Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Z", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: le2.n, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class SearchResultsQuickFiltersConfig {

    /* renamed from: d */
    public static final int f175071d = 0;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final xx1 lineOfBusiness;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final boolean isFromMap;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final boolean shouldShowAllFilterButtonOnly;

    public SearchResultsQuickFiltersConfig(@NotNull xx1 lineOfBusiness, boolean z14, boolean z15) {
        Intrinsics.checkNotNullParameter(lineOfBusiness, "lineOfBusiness");
        this.lineOfBusiness = lineOfBusiness;
        this.isFromMap = z14;
        this.shouldShowAllFilterButtonOnly = z15;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final xx1 getLineOfBusiness() {
        return this.lineOfBusiness;
    }

    /* renamed from: b, reason: from getter */
    public final boolean getShouldShowAllFilterButtonOnly() {
        return this.shouldShowAllFilterButtonOnly;
    }

    /* renamed from: c, reason: from getter */
    public final boolean getIsFromMap() {
        return this.isFromMap;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SearchResultsQuickFiltersConfig)) {
            return false;
        }
        SearchResultsQuickFiltersConfig searchResultsQuickFiltersConfig = (SearchResultsQuickFiltersConfig) other;
        return this.lineOfBusiness == searchResultsQuickFiltersConfig.lineOfBusiness && this.isFromMap == searchResultsQuickFiltersConfig.isFromMap && this.shouldShowAllFilterButtonOnly == searchResultsQuickFiltersConfig.shouldShowAllFilterButtonOnly;
    }

    public int hashCode() {
        return (((this.lineOfBusiness.hashCode() * 31) + Boolean.hashCode(this.isFromMap)) * 31) + Boolean.hashCode(this.shouldShowAllFilterButtonOnly);
    }

    @NotNull
    public String toString() {
        return "SearchResultsQuickFiltersConfig(lineOfBusiness=" + this.lineOfBusiness + ", isFromMap=" + this.isFromMap + ", shouldShowAllFilterButtonOnly=" + this.shouldShowAllFilterButtonOnly + ")";
    }

    public /* synthetic */ SearchResultsQuickFiltersConfig(xx1 xx1Var, boolean z14, boolean z15, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(xx1Var, (i14 & 2) != 0 ? false : z14, (i14 & 4) != 0 ? false : z15);
    }
}
