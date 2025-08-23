package com.expedia.bookings.utils;

import android.content.Context;
import com.expedia.bookings.androidcommon.utils.AppLifecycleMutator;
import com.expedia.bookings.data.pos.PointOfSale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PointOfSaleHelperImpl.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\b\u001a\u00020\tH\u0016J\b\u0010\n\u001a\u00020\u000bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/utils/PointOfSaleHelperImpl;", "Lcom/expedia/bookings/utils/PointOfSaleHelper;", "context", "Landroid/content/Context;", "appLifecycleMutator", "Lcom/expedia/bookings/androidcommon/utils/AppLifecycleMutator;", "<init>", "(Landroid/content/Context;Lcom/expedia/bookings/androidcommon/utils/AppLifecycleMutator;)V", "onPointOfSaleChanged", "", "hasMultiplePointOfSales", "", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class PointOfSaleHelperImpl implements PointOfSaleHelper {
    public static final int $stable = 8;

    @NotNull
    private final AppLifecycleMutator appLifecycleMutator;

    @NotNull
    private final Context context;

    public PointOfSaleHelperImpl(@NotNull Context context, @NotNull AppLifecycleMutator appLifecycleMutator) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appLifecycleMutator, "appLifecycleMutator");
        this.context = context;
        this.appLifecycleMutator = appLifecycleMutator;
    }

    @Override // com.expedia.bookings.utils.PointOfSaleHelper
    public boolean hasMultiplePointOfSales() {
        return PointOfSale.getAllPointsOfSale(this.context).size() > 1;
    }

    @Override // com.expedia.bookings.utils.PointOfSaleHelper
    public void onPointOfSaleChanged() {
        PointOfSale.onPointOfSaleChanged(this.context, this.appLifecycleMutator);
    }
}
