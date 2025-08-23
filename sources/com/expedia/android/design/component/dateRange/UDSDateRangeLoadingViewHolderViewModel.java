package com.expedia.android.design.component.dateRange;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: UDSDateRangeViewHolderViewModel.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016J\b\u0010\u0006\u001a\u00020\u0005H\u0016J\b\u0010\u0007\u001a\u00020\bH\u0016J\b\u0010\t\u001a\u00020\nH\u0016J\b\u0010\u000b\u001a\u00020\nH\u0016J\b\u0010\f\u001a\u00020\nH\u0016J\n\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016J\b\u0010\u000f\u001a\u00020\bH\u0016¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/android/design/component/dateRange/UDSDateRangeLoadingViewHolderViewModel;", "Lcom/expedia/android/design/component/dateRange/UDSDateRangeViewHolderViewModel;", "<init>", "()V", "getDateText", "", "getPriceText", "isSelected", "", "getDateTextColor", "", "getPriceTextColor", "getPriceTextFont", "getContentDesc", "", "isLoading", "design_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class UDSDateRangeLoadingViewHolderViewModel implements UDSDateRangeViewHolderViewModel {
    @Override // com.expedia.android.design.component.dateRange.UDSDateRangeViewHolderViewModel
    public CharSequence getContentDesc() {
        return null;
    }

    @Override // com.expedia.android.design.component.dateRange.UDSDateRangeViewHolderViewModel
    @NotNull
    public String getDateText() {
        return "";
    }

    @Override // com.expedia.android.design.component.dateRange.UDSDateRangeViewHolderViewModel
    public int getDateTextColor() {
        return 0;
    }

    @Override // com.expedia.android.design.component.dateRange.UDSDateRangeViewHolderViewModel
    @NotNull
    public String getPriceText() {
        return "";
    }

    @Override // com.expedia.android.design.component.dateRange.UDSDateRangeViewHolderViewModel
    public int getPriceTextColor() {
        return 0;
    }

    @Override // com.expedia.android.design.component.dateRange.UDSDateRangeViewHolderViewModel
    public int getPriceTextFont() {
        return 0;
    }

    @Override // com.expedia.android.design.component.dateRange.UDSDateRangeViewHolderViewModel
    public boolean isLoading() {
        return true;
    }

    @Override // com.expedia.android.design.component.dateRange.UDSDateRangeViewHolderViewModel
    public boolean isSelected() {
        return false;
    }
}
