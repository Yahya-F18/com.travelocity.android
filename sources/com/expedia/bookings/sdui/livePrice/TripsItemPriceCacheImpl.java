package com.expedia.bookings.sdui.livePrice;

import androidx.collection.C1738a0;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import md0.TripItemInput;
import o33.InterfaceC56960g;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsItemPriceCache.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0007\b\u0007\u0018\u0000 \u00132\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0013B\t\b\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bR'\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\r0\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/bookings/sdui/livePrice/TripsItemPriceCacheImpl;", "Lo33/g;", "Lmd0/ir3;", "<init>", "()V", "item", "", "isCached", "(Lmd0/ir3;)Z", "", "remove", "(Lmd0/ir3;)V", "Landroidx/collection/a0;", "", "cache$delegate", "Lkotlin/Lazy;", "getCache", "()Landroidx/collection/a0;", "cache", "Companion", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class TripsItemPriceCacheImpl implements InterfaceC56960g<TripItemInput> {
    public static final int EXPIRATION_DURATION = 60000;

    /* renamed from: cache$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy cache = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.bookings.sdui.livePrice.a
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return TripsItemPriceCacheImpl.cache_delegate$lambda$0();
        }
    });
    public static final int $stable = 8;

    /* JADX INFO: Access modifiers changed from: private */
    public static final C1738a0 cache_delegate$lambda$0() {
        return new C1738a0(100);
    }

    private final C1738a0<TripItemInput, Long> getCache() {
        return (C1738a0) this.cache.getValue();
    }

    @Override // o33.InterfaceC56960g
    public boolean isCached(@NotNull TripItemInput item) {
        Intrinsics.checkNotNullParameter(item, "item");
        Long l14 = getCache().get(item);
        if (l14 != null && l14.longValue() > System.currentTimeMillis()) {
            return true;
        }
        getCache().put(item, Long.valueOf(System.currentTimeMillis() + 60000));
        return false;
    }

    @Override // o33.InterfaceC56960g
    public void remove(@NotNull TripItemInput item) {
        Intrinsics.checkNotNullParameter(item, "item");
        getCache().remove(item);
    }
}
