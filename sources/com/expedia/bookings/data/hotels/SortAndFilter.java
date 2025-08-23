package com.expedia.bookings.data.hotels;

import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: HotelReviewsScreenResponse.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0006HÆ\u0003J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003J9\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00062\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001e"}, m122960d2 = {"Lcom/expedia/bookings/data/hotels/SortAndFilter;", "Lcom/expedia/bookings/data/hotels/ViewHolderData;", PillElement.JSON_PROPERTY_LABEL, "", "name", "selected", "", UrlParamsAndKeys.optionsParam, "", "Lcom/expedia/bookings/data/hotels/FilterOption;", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZLjava/util/List;)V", "getLabel", "()Ljava/lang/String;", "getName", "getSelected", "()Z", "getOptions", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "copy", "equals", "other", "", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class SortAndFilter implements ViewHolderData {
    private final String label;

    @NotNull
    private final String name;

    @NotNull
    private final List<FilterOption> options;
    private final boolean selected;

    public SortAndFilter(String str, @NotNull String name, boolean z14, @NotNull List<FilterOption> options) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(options, "options");
        this.label = str;
        this.name = name;
        this.selected = z14;
        this.options = options;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SortAndFilter copy$default(SortAndFilter sortAndFilter, String str, String str2, boolean z14, List list, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = sortAndFilter.label;
        }
        if ((i14 & 2) != 0) {
            str2 = sortAndFilter.name;
        }
        if ((i14 & 4) != 0) {
            z14 = sortAndFilter.selected;
        }
        if ((i14 & 8) != 0) {
            list = sortAndFilter.options;
        }
        return sortAndFilter.copy(str, str2, z14, list);
    }

    /* renamed from: component1, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* renamed from: component3, reason: from getter */
    public final boolean getSelected() {
        return this.selected;
    }

    @NotNull
    public final List<FilterOption> component4() {
        return this.options;
    }

    @NotNull
    public final SortAndFilter copy(String label, @NotNull String name, boolean selected, @NotNull List<FilterOption> options) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(options, "options");
        return new SortAndFilter(label, name, selected, options);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SortAndFilter)) {
            return false;
        }
        SortAndFilter sortAndFilter = (SortAndFilter) other;
        return Intrinsics.m123810e(this.label, sortAndFilter.label) && Intrinsics.m123810e(this.name, sortAndFilter.name) && this.selected == sortAndFilter.selected && Intrinsics.m123810e(this.options, sortAndFilter.options);
    }

    public final String getLabel() {
        return this.label;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @NotNull
    public final List<FilterOption> getOptions() {
        return this.options;
    }

    public final boolean getSelected() {
        return this.selected;
    }

    public int hashCode() {
        String str = this.label;
        return ((((((str == null ? 0 : str.hashCode()) * 31) + this.name.hashCode()) * 31) + Boolean.hashCode(this.selected)) * 31) + this.options.hashCode();
    }

    @NotNull
    public String toString() {
        return "SortAndFilter(label=" + this.label + ", name=" + this.name + ", selected=" + this.selected + ", options=" + this.options + ")";
    }
}
