package com.expedia.bookings.androidcommon.filters.adapter;

import com.expedia.bookings.androidcommon.filters.viewmodel.FilterAction;
import kotlin.Metadata;
import md0.oe3;

/* compiled from: ShoppingCompositeFilterAdapter.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lmd0/oe3;", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/FilterAction;", "toFilterAction", "(Lmd0/oe3;)Lcom/expedia/bookings/androidcommon/filters/viewmodel/FilterAction;", "AndroidCommon_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class ShoppingCompositeFilterAdapterKt {
    public static final FilterAction toFilterAction(oe3 oe3Var) {
        if (oe3Var == oe3.f197023j) {
            return FilterAction.OPEN_MODAL;
        }
        return null;
    }
}
