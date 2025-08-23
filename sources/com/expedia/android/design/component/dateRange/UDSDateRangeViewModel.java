package com.expedia.android.design.component.dateRange;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* compiled from: UDSDateRangeViewModel.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0011\u001a\u0004\u0018\u00010\u0003H&¢\u0006\u0002\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0003H&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u001e\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b0\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u001e\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\fX¦\u000e¢\u0006\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/android/design/component/dateRange/UDSDateRangeViewModel;", "", "count", "", "getCount", "()I", "dateSelected", "Lkotlin/Function1;", "", "getDateSelected", "()Lkotlin/jvm/functions/Function1;", "notifyAdapterOfChange", "Lkotlin/Function0;", "getNotifyAdapterOfChange", "()Lkotlin/jvm/functions/Function0;", "setNotifyAdapterOfChange", "(Lkotlin/jvm/functions/Function0;)V", "getSelectedCellPosition", "()Ljava/lang/Integer;", "getViewHolderViewModel", "Lcom/expedia/android/design/component/dateRange/UDSDateRangeViewHolderViewModel;", "position", "design_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface UDSDateRangeViewModel {
    int getCount();

    @NotNull
    Function1<Integer, Unit> getDateSelected();

    @NotNull
    Function0<Unit> getNotifyAdapterOfChange();

    Integer getSelectedCellPosition();

    @NotNull
    UDSDateRangeViewHolderViewModel getViewHolderViewModel(int position);

    void setNotifyAdapterOfChange(@NotNull Function0<Unit> function0);
}
