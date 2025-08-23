package mo2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.SuggestionV4;
import java.time.LocalDate;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ActivitySearchParams.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0017\u001a\u0004\b\u0013\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Lmo2/k;", "", "Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionV4;", "location", "Ljava/time/LocalDate;", "startDate", "endDate", "<init>", "(Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionV4;Ljava/time/LocalDate;Ljava/time/LocalDate;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionV4;", "b", "()Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionV4;", "Ljava/time/LocalDate;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/time/LocalDate;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: mo2.k, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class ActivitySearchParams {

    /* renamed from: d */
    public static final int f210880d = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final SuggestionV4 location;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final LocalDate startDate;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final LocalDate endDate;

    public ActivitySearchParams(SuggestionV4 suggestionV4, LocalDate localDate, LocalDate localDate2) {
        this.location = suggestionV4;
        this.startDate = localDate;
        this.endDate = localDate2;
    }

    /* renamed from: a, reason: from getter */
    public final LocalDate getEndDate() {
        return this.endDate;
    }

    /* renamed from: b, reason: from getter */
    public final SuggestionV4 getLocation() {
        return this.location;
    }

    /* renamed from: c, reason: from getter */
    public final LocalDate getStartDate() {
        return this.startDate;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ActivitySearchParams)) {
            return false;
        }
        ActivitySearchParams activitySearchParams = (ActivitySearchParams) other;
        return Intrinsics.m123810e(this.location, activitySearchParams.location) && Intrinsics.m123810e(this.startDate, activitySearchParams.startDate) && Intrinsics.m123810e(this.endDate, activitySearchParams.endDate);
    }

    public int hashCode() {
        SuggestionV4 suggestionV4 = this.location;
        int iHashCode = (suggestionV4 == null ? 0 : suggestionV4.hashCode()) * 31;
        LocalDate localDate = this.startDate;
        int iHashCode2 = (iHashCode + (localDate == null ? 0 : localDate.hashCode())) * 31;
        LocalDate localDate2 = this.endDate;
        return iHashCode2 + (localDate2 != null ? localDate2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ActivitySearchParams(location=" + this.location + ", startDate=" + this.startDate + ", endDate=" + this.endDate + ")";
    }
}
