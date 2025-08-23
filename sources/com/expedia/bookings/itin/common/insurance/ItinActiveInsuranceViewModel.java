package com.expedia.bookings.itin.common.insurance;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;
import xs3.C83961b;

/* compiled from: ItinActiveInsuranceViewModel.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\u0005R\u0014\u0010\r\u001a\u00020\n8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/bookings/itin/common/insurance/ItinActiveInsuranceViewModel;", "", "Lvt3/b;", "", "getShowActiveInsuranceViewSubject", "()Lvt3/b;", "showActiveInsuranceViewSubject", "", "getActiveInsuranceTextSubject", "activeInsuranceTextSubject", "Lxs3/b;", "getCompositeDisposable", "()Lxs3/b;", "compositeDisposable", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface ItinActiveInsuranceViewModel {
    @NotNull
    C78332b<String> getActiveInsuranceTextSubject();

    @NotNull
    C83961b getCompositeDisposable();

    @NotNull
    C78332b<Boolean> getShowActiveInsuranceViewSubject();
}
