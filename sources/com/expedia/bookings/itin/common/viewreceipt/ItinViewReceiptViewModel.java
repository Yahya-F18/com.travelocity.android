package com.expedia.bookings.itin.common.viewreceipt;

import com.expedia.bookings.itin.tripstore.data.Itin;
import kotlin.Metadata;
import kotlin.Unit;
import org.jetbrains.annotations.NotNull;
import vt3.C78331a;
import vt3.C78332b;

/* compiled from: ItinViewReceiptViewModel.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005R\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\t8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/bookings/itin/common/viewreceipt/ItinViewReceiptViewModel;", "", "Lvt3/b;", "", "getViewReceiptClickSubject", "()Lvt3/b;", "viewReceiptClickSubject", "getShowReceiptSubject", "showReceiptSubject", "Lvt3/a;", "Lcom/expedia/bookings/itin/tripstore/data/Itin;", "getViewReceiptLaunchParamsSubject", "()Lvt3/a;", "viewReceiptLaunchParamsSubject", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface ItinViewReceiptViewModel {
    @NotNull
    C78332b<Unit> getShowReceiptSubject();

    @NotNull
    C78332b<Unit> getViewReceiptClickSubject();

    @NotNull
    C78331a<Itin> getViewReceiptLaunchParamsSubject();
}
