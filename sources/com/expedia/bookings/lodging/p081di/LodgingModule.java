package com.expedia.bookings.lodging.p081di;

import com.expedia.bookings.lodging.LodgingPriceAlertsActionHandlerImpl;
import com.expedia.bookings.lodging.LodgingPriceAlertsDataPersistence;
import com.expedia.bookings.lodging.LodgingPriceAlertsDataPersistenceImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vb2.InterfaceC77553f;

/* compiled from: LodgingModule.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Lcom/expedia/bookings/lodging/di/LodgingModule;", "", "<init>", "()V", "Lcom/expedia/bookings/lodging/LodgingPriceAlertsActionHandlerImpl;", "impl", "Lvb2/f;", "providesLodgingPriceAlertsActionHandler", "(Lcom/expedia/bookings/lodging/LodgingPriceAlertsActionHandlerImpl;)Lvb2/f;", "Lcom/expedia/bookings/lodging/LodgingPriceAlertsDataPersistenceImpl;", "Lcom/expedia/bookings/lodging/LodgingPriceAlertsDataPersistence;", "providesLodgingPriceAlertsDataPersistence", "(Lcom/expedia/bookings/lodging/LodgingPriceAlertsDataPersistenceImpl;)Lcom/expedia/bookings/lodging/LodgingPriceAlertsDataPersistence;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class LodgingModule {
    public static final int $stable = 0;

    @NotNull
    public final InterfaceC77553f providesLodgingPriceAlertsActionHandler(@NotNull LodgingPriceAlertsActionHandlerImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final LodgingPriceAlertsDataPersistence providesLodgingPriceAlertsDataPersistence(@NotNull LodgingPriceAlertsDataPersistenceImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }
}
