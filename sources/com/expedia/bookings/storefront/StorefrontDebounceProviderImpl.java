package com.expedia.bookings.storefront;

import com.expedia.bookings.androidcommon.uilistitem.StorefrontItem;
import com.expedia.cars.utils.Navigation;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: StorefrontDebounceProvider.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0016¨\u0006\t"}, m122960d2 = {"Lcom/expedia/bookings/storefront/StorefrontDebounceProviderImpl;", "Lcom/expedia/bookings/storefront/StorefrontDebounceProvider;", "<init>", "()V", "debounceTime", "", Navigation.CAR_SEARCH_PARAMS, "", "Lcom/expedia/bookings/androidcommon/uilistitem/StorefrontItem;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class StorefrontDebounceProviderImpl implements StorefrontDebounceProvider {
    public static final int $stable = 0;

    @Override // com.expedia.bookings.androidcommon.util.DebounceProvider
    public long debounceTime(@NotNull List<? extends StorefrontItem> params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return 100L;
    }
}
