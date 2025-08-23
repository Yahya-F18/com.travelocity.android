package com.expedia.analytics.legacy.facebook;

import android.os.Bundle;
import java.math.BigDecimal;
import java.util.Currency;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: IFacebookTracking.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\b\u0010\b\u001a\u00020\tH&J\b\u0010\n\u001a\u00020\tH&J\u0018\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J \u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/analytics/legacy/facebook/IFacebookTracking;", "", "track", "", "event", "", "parameters", "Landroid/os/Bundle;", "isFacebookTrackingEnabled", "", "isGBVMultiplierEnabled", "logEvent", "logPurchase", "purchaseAmount", "Ljava/math/BigDecimal;", "currency", "Ljava/util/Currency;", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface IFacebookTracking {
    boolean isFacebookTrackingEnabled();

    boolean isGBVMultiplierEnabled();

    void logEvent(@NotNull String event, @NotNull Bundle parameters);

    void logPurchase(@NotNull BigDecimal purchaseAmount, @NotNull Currency currency, @NotNull Bundle parameters);

    void track(@NotNull String event, @NotNull Bundle parameters);
}
