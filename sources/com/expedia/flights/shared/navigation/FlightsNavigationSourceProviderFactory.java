package com.expedia.flights.shared.navigation;

import android.content.Context;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsNavigationSourceProviderFactory.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/flights/shared/navigation/FlightsNavigationSourceProviderFactory;", "", "<init>", "()V", "getFlightsNavSourceProvider", "Lcom/expedia/flights/shared/navigation/FlightsNavigationSource;", "context", "Landroid/content/Context;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class FlightsNavigationSourceProviderFactory {
    public static final int $stable = 0;

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public final FlightsNavigationSource getFlightsNavSourceProvider(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return ((FlightsNavigationSourceProvider) context).getNavigationSource();
    }
}
