package cp2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: DateSelectorFeatures.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\b\u0081\b\u0018\u00002\u00020\u0001B9\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0011\u001a\u00020\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0017\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0014\u001a\u0004\b\u0018\u0010\u0016R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0014\u001a\u0004\b\u0019\u0010\u0016R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0014\u001a\u0004\b\u0013\u0010\u0016¨\u0006\u001a"}, m122960d2 = {"Lcp2/d;", "", "", "isSingle", "flexibleCalendarDatesEnabled", "flexibleDatesEnabled", "monthlyPriceInsightsEnabled", "allowSameDateSelection", "<init>", "(ZZZZZ)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Z", "e", "()Z", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: cp2.d, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class DateSelectorFeatures {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final boolean isSingle;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final boolean flexibleCalendarDatesEnabled;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final boolean flexibleDatesEnabled;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final boolean monthlyPriceInsightsEnabled;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final boolean allowSameDateSelection;

    public DateSelectorFeatures() {
        this(false, false, false, false, false, 31, null);
    }

    /* renamed from: a, reason: from getter */
    public final boolean getAllowSameDateSelection() {
        return this.allowSameDateSelection;
    }

    /* renamed from: b, reason: from getter */
    public final boolean getFlexibleCalendarDatesEnabled() {
        return this.flexibleCalendarDatesEnabled;
    }

    /* renamed from: c, reason: from getter */
    public final boolean getFlexibleDatesEnabled() {
        return this.flexibleDatesEnabled;
    }

    /* renamed from: d, reason: from getter */
    public final boolean getMonthlyPriceInsightsEnabled() {
        return this.monthlyPriceInsightsEnabled;
    }

    /* renamed from: e, reason: from getter */
    public final boolean getIsSingle() {
        return this.isSingle;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DateSelectorFeatures)) {
            return false;
        }
        DateSelectorFeatures dateSelectorFeatures = (DateSelectorFeatures) other;
        return this.isSingle == dateSelectorFeatures.isSingle && this.flexibleCalendarDatesEnabled == dateSelectorFeatures.flexibleCalendarDatesEnabled && this.flexibleDatesEnabled == dateSelectorFeatures.flexibleDatesEnabled && this.monthlyPriceInsightsEnabled == dateSelectorFeatures.monthlyPriceInsightsEnabled && this.allowSameDateSelection == dateSelectorFeatures.allowSameDateSelection;
    }

    public int hashCode() {
        return (((((((Boolean.hashCode(this.isSingle) * 31) + Boolean.hashCode(this.flexibleCalendarDatesEnabled)) * 31) + Boolean.hashCode(this.flexibleDatesEnabled)) * 31) + Boolean.hashCode(this.monthlyPriceInsightsEnabled)) * 31) + Boolean.hashCode(this.allowSameDateSelection);
    }

    @NotNull
    public String toString() {
        return "DateSelectorFeatures(isSingle=" + this.isSingle + ", flexibleCalendarDatesEnabled=" + this.flexibleCalendarDatesEnabled + ", flexibleDatesEnabled=" + this.flexibleDatesEnabled + ", monthlyPriceInsightsEnabled=" + this.monthlyPriceInsightsEnabled + ", allowSameDateSelection=" + this.allowSameDateSelection + ")";
    }

    public DateSelectorFeatures(boolean z14, boolean z15, boolean z16, boolean z17, boolean z18) {
        this.isSingle = z14;
        this.flexibleCalendarDatesEnabled = z15;
        this.flexibleDatesEnabled = z16;
        this.monthlyPriceInsightsEnabled = z17;
        this.allowSameDateSelection = z18;
    }

    public /* synthetic */ DateSelectorFeatures(boolean z14, boolean z15, boolean z16, boolean z17, boolean z18, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? false : z14, (i14 & 2) != 0 ? false : z15, (i14 & 4) != 0 ? false : z16, (i14 & 8) != 0 ? false : z17, (i14 & 16) != 0 ? false : z18);
    }
}
