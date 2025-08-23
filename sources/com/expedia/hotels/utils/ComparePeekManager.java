package com.expedia.hotels.utils;

import com.expedia.bookings.androidcommon.utils.PersistenceProvider;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ComparePeekManager.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0013\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u0007H\u0086@¢\u0006\u0002\u0010\bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, m122960d2 = {"Lcom/expedia/hotels/utils/ComparePeekManager;", "", "propertyComparePersistence", "Lcom/expedia/bookings/androidcommon/utils/PersistenceProvider;", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/PersistenceProvider;)V", "showPropertyComparePeek", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class ComparePeekManager {
    public static final int $stable = 8;

    @NotNull
    private final PersistenceProvider propertyComparePersistence;

    public ComparePeekManager(@NotNull PersistenceProvider propertyComparePersistence) {
        Intrinsics.checkNotNullParameter(propertyComparePersistence, "propertyComparePersistence");
        this.propertyComparePersistence = propertyComparePersistence;
    }

    public final Object showPropertyComparePeek(@NotNull Continuation<? super Unit> continuation) {
        this.propertyComparePersistence.putBoolean("peekEnabled", true);
        return Unit.f159932a;
    }
}
