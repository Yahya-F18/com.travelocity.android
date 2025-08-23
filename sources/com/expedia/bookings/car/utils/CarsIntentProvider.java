package com.expedia.bookings.car.utils;

import android.content.Context;
import android.content.Intent;
import com.expedia.bookings.car.activity.CarWebViewActivity;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.cars.shared.CarResultsActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CarsIntentProvider.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rJ\u0016\u0010\u000e\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/bookings/car/utils/CarsIntentProvider;", "", "tnLEvaluator", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "<init>", "(Lcom/expedia/bookings/tnl/TnLEvaluator;)V", "getTnLEvaluator", "()Lcom/expedia/bookings/tnl/TnLEvaluator;", "getSearchResultIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "url", "", "getDetailPageIntent", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class CarsIntentProvider {
    public static final int $stable = 8;

    @NotNull
    private final TnLEvaluator tnLEvaluator;

    public CarsIntentProvider(@NotNull TnLEvaluator tnLEvaluator) {
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        this.tnLEvaluator = tnLEvaluator;
    }

    @NotNull
    public final Intent getDetailPageIntent(@NotNull Context context, @NotNull String url) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        return (this.tnLEvaluator.isVariant(TnLMVTValue.CAR_NATIVE_SRP_CIS_TEST, true) || this.tnLEvaluator.isVariant(TnLMVTValue.CAR_NATIVE_ROW, true)) ? CarResultsActivity.INSTANCE.createIntent(context, url) : CarWebViewActivity.INSTANCE.createIntent(context, url);
    }

    @NotNull
    public final Intent getSearchResultIntent(@NotNull Context context, @NotNull String url) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        return (this.tnLEvaluator.isVariant(TnLMVTValue.CAR_NATIVE_SRP_CIS_TEST, true) || this.tnLEvaluator.isVariant(TnLMVTValue.CAR_NATIVE_ROW, true)) ? CarResultsActivity.INSTANCE.createIntent(context, url) : CarWebViewActivity.INSTANCE.createIntent(context, url);
    }

    @NotNull
    public final TnLEvaluator getTnLEvaluator() {
        return this.tnLEvaluator;
    }
}
