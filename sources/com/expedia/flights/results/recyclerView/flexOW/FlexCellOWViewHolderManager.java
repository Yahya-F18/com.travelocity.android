package com.expedia.flights.results.recyclerView.flexOW;

import com.expedia.android.design.component.dateRange.UDSDateRangeViewHolderViewModel;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.flights.C14424R;
import com.expedia.flights.network.extensions.FlightsSearchGraphQLExtensionsKt;
import com.expediagroup.egds.tokens.C18515R;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.l41;
import org.jetbrains.annotations.NotNull;
import p714wr.FlightsFlexibleSearchResultCell;

/* compiled from: FlexCellOWViewHolderManager.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\r\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u000f\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\nJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0014\u0010\u0012J\u0011\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0018R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Lcom/expedia/flights/results/recyclerView/flexOW/FlexCellOWViewHolderManager;", "Lcom/expedia/android/design/component/dateRange/UDSDateRangeViewHolderViewModel;", "Lwr/m8;", "flexCellResult", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringSource", "<init>", "(Lwr/m8;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;)V", "", "isCheapest", "()Z", "", "getDateText", "()Ljava/lang/String;", "getPriceText", "isSelected", "", "getDateTextColor", "()I", "getPriceTextColor", "getPriceTextFont", "", "getContentDesc", "()Ljava/lang/CharSequence;", "Lwr/m8;", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class FlexCellOWViewHolderManager implements UDSDateRangeViewHolderViewModel {
    public static final int $stable = 8;
    private final FlightsFlexibleSearchResultCell flexCellResult;

    @NotNull
    private final StringSource stringSource;

    public FlexCellOWViewHolderManager(FlightsFlexibleSearchResultCell flightsFlexibleSearchResultCell, @NotNull StringSource stringSource) {
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        this.flexCellResult = flightsFlexibleSearchResultCell;
        this.stringSource = stringSource;
    }

    private final boolean isCheapest() {
        FlightsFlexibleSearchResultCell flightsFlexibleSearchResultCell = this.flexCellResult;
        return flightsFlexibleSearchResultCell != null && FlightsSearchGraphQLExtensionsKt.isCheapestResult(flightsFlexibleSearchResultCell);
    }

    @Override // com.expedia.android.design.component.dateRange.UDSDateRangeViewHolderViewModel
    public CharSequence getContentDesc() {
        if (this.flexCellResult == null) {
            return null;
        }
        StringBuilder sb4 = new StringBuilder();
        sb4.append(this.flexCellResult.getAccessibility().getDepartureDate() + TypeaheadConstants.DOT_VALUE);
        sb4.append(" " + this.flexCellResult.getAccessibility().getPrice() + TypeaheadConstants.DOT_VALUE);
        if (FlightsSearchGraphQLExtensionsKt.isCheapestResult(this.flexCellResult)) {
            sb4.append(" " + this.stringSource.fetch(C14424R.string.flex_selected_cheapest_content_desc) + TypeaheadConstants.DOT_VALUE);
        }
        if (FlightsSearchGraphQLExtensionsKt.isSelected(this.flexCellResult)) {
            sb4.append(" " + this.stringSource.fetch(C14424R.string.flex_selected_cell_content_desc) + TypeaheadConstants.DOT_VALUE);
        }
        if (this.flexCellResult.getTheme() != l41.f194806o && !FlightsSearchGraphQLExtensionsKt.isSelected(this.flexCellResult)) {
            sb4.append(" " + this.stringSource.fetch(C10001R.string.accessibility_cont_desc_role_button) + TypeaheadConstants.DOT_VALUE);
        }
        return sb4.toString();
    }

    @Override // com.expedia.android.design.component.dateRange.UDSDateRangeViewHolderViewModel
    @NotNull
    public String getDateText() {
        String labelText;
        FlightsFlexibleSearchResultCell flightsFlexibleSearchResultCell = this.flexCellResult;
        return (flightsFlexibleSearchResultCell == null || (labelText = flightsFlexibleSearchResultCell.getLabelText()) == null) ? "" : labelText;
    }

    @Override // com.expedia.android.design.component.dateRange.UDSDateRangeViewHolderViewModel
    public int getDateTextColor() {
        return isSelected() ? C18515R.color.text_emphasis : C18515R.color.text_default;
    }

    @Override // com.expedia.android.design.component.dateRange.UDSDateRangeViewHolderViewModel
    @NotNull
    public String getPriceText() {
        String valueText;
        FlightsFlexibleSearchResultCell flightsFlexibleSearchResultCell = this.flexCellResult;
        return (flightsFlexibleSearchResultCell == null || (valueText = flightsFlexibleSearchResultCell.getValueText()) == null) ? "" : valueText;
    }

    @Override // com.expedia.android.design.component.dateRange.UDSDateRangeViewHolderViewModel
    public int getPriceTextColor() {
        FlightsFlexibleSearchResultCell flightsFlexibleSearchResultCell = this.flexCellResult;
        return (flightsFlexibleSearchResultCell == null || !FlightsSearchGraphQLExtensionsKt.isPriceUnavailable(flightsFlexibleSearchResultCell)) ? isCheapest() ? C18515R.color.text_positive : isSelected() ? C18515R.color.text_emphasis : C18515R.color.text_default : C18515R.color.text_action__default;
    }

    @Override // com.expedia.android.design.component.dateRange.UDSDateRangeViewHolderViewModel
    public int getPriceTextFont() {
        return isCheapest() ? C18515R.style.TextTypographyHeading7 : C18515R.style.TextTypographyParagraph2;
    }

    @Override // com.expedia.android.design.component.dateRange.UDSDateRangeViewHolderViewModel
    public boolean isLoading() {
        return UDSDateRangeViewHolderViewModel.DefaultImpls.isLoading(this);
    }

    @Override // com.expedia.android.design.component.dateRange.UDSDateRangeViewHolderViewModel
    public boolean isSelected() {
        FlightsFlexibleSearchResultCell flightsFlexibleSearchResultCell = this.flexCellResult;
        if (flightsFlexibleSearchResultCell != null) {
            return FlightsSearchGraphQLExtensionsKt.isSelected(flightsFlexibleSearchResultCell);
        }
        return false;
    }
}
