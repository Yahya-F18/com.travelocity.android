package com.expedia.android.design.component.dateRange;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: UDSDateRangeViewModel.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0014\u001a\u00020\u0005H\u0016¢\u0006\u0002\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0005H\u0016R\u0014\u0010\u0004\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R \u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\n0\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR0\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\n0\u000e2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\u000e8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u0019"}, m122960d2 = {"Lcom/expedia/android/design/component/dateRange/UDSDateRangeLoadingViewModel;", "Lcom/expedia/android/design/component/dateRange/UDSDateRangeViewModel;", "<init>", "()V", "count", "", "getCount", "()I", "dateSelected", "Lkotlin/Function1;", "", "getDateSelected", "()Lkotlin/jvm/functions/Function1;", "_", "Lkotlin/Function0;", "notifyAdapterOfChange", "getNotifyAdapterOfChange", "()Lkotlin/jvm/functions/Function0;", "setNotifyAdapterOfChange", "(Lkotlin/jvm/functions/Function0;)V", "getSelectedCellPosition", "()Ljava/lang/Integer;", "getViewHolderViewModel", "Lcom/expedia/android/design/component/dateRange/UDSDateRangeViewHolderViewModel;", "position", "design_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class UDSDateRangeLoadingViewModel implements UDSDateRangeViewModel {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _get_dateSelected_$lambda$0(int i14) {
        return Unit.f159932a;
    }

    @Override // com.expedia.android.design.component.dateRange.UDSDateRangeViewModel
    public int getCount() {
        return 10;
    }

    @Override // com.expedia.android.design.component.dateRange.UDSDateRangeViewModel
    @NotNull
    public Function1<Integer, Unit> getDateSelected() {
        return new Function1() { // from class: com.expedia.android.design.component.dateRange.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return UDSDateRangeLoadingViewModel._get_dateSelected_$lambda$0(((Integer) obj).intValue());
            }
        };
    }

    @Override // com.expedia.android.design.component.dateRange.UDSDateRangeViewModel
    @NotNull
    public Function0<Unit> getNotifyAdapterOfChange() {
        return new Function0() { // from class: com.expedia.android.design.component.dateRange.d
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Unit.f159932a;
            }
        };
    }

    @Override // com.expedia.android.design.component.dateRange.UDSDateRangeViewModel
    @NotNull
    public Integer getSelectedCellPosition() {
        return Integer.valueOf(getCount() / 2);
    }

    @Override // com.expedia.android.design.component.dateRange.UDSDateRangeViewModel
    @NotNull
    public UDSDateRangeViewHolderViewModel getViewHolderViewModel(int position) {
        return new UDSDateRangeLoadingViewHolderViewModel();
    }

    @Override // com.expedia.android.design.component.dateRange.UDSDateRangeViewModel
    public void setNotifyAdapterOfChange(@NotNull Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "_");
    }
}
