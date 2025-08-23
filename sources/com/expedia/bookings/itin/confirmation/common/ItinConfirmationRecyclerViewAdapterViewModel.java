package com.expedia.bookings.itin.confirmation.common;

import com.expedia.bookings.itin.common.recyclerview.IViewAdapterDelegate;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* compiled from: ItinConfirmationRecyclerViewAdapterViewModel.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH&J\u0010\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u0001H&J\b\u0010\u0010\u001a\u00020\rH&J\u0010\u0010\u0011\u001a\u00020\u00012\u0006\u0010\u0012\u001a\u00020\rH&J\u000e\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00010\u0004H&R*\u0010\u0002\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u0004\u0012\u0004\u0012\u00020\u00050\u0003X¦\u000e¢\u0006\f\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001e\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00050\u0014X¦\u000e¢\u0006\f\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, m122960d2 = {"Lcom/expedia/bookings/itin/confirmation/common/ItinConfirmationRecyclerViewAdapterViewModel;", "", "updateListItems", "Lkotlin/Function1;", "", "", "getUpdateListItems", "()Lkotlin/jvm/functions/Function1;", "setUpdateListItems", "(Lkotlin/jvm/functions/Function1;)V", "getDelegateForViewType", "Lcom/expedia/bookings/itin/common/recyclerview/IViewAdapterDelegate;", "itemViewType", "", "getDelegateForItem", "item", "getItemCount", "getItemAt", "position", "notifyAdapterOfChange", "Lkotlin/Function0;", "getNotifyAdapterOfChange", "()Lkotlin/jvm/functions/Function0;", "setNotifyAdapterOfChange", "(Lkotlin/jvm/functions/Function0;)V", "getList", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface ItinConfirmationRecyclerViewAdapterViewModel {
    @NotNull
    IViewAdapterDelegate getDelegateForItem(@NotNull Object item);

    @NotNull
    IViewAdapterDelegate getDelegateForViewType(int itemViewType);

    @NotNull
    Object getItemAt(int position);

    int getItemCount();

    @NotNull
    List<Object> getList();

    @NotNull
    Function0<Unit> getNotifyAdapterOfChange();

    @NotNull
    Function1<List<? extends Object>, Unit> getUpdateListItems();

    void setNotifyAdapterOfChange(@NotNull Function0<Unit> function0);

    void setUpdateListItems(@NotNull Function1<? super List<? extends Object>, Unit> function1);
}
