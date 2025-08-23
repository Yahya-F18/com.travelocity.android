package com.expedia.bookings.sdui.lodgingupgrades;

import androidx.collection.C1738a0;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import o33.InterfaceC56960g;
import org.jetbrains.annotations.NotNull;

/* compiled from: LodgingTripUpgradesCacheImpl.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0006\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\u000bR'\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000e0\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/bookings/sdui/lodgingupgrades/LodgingTripUpgradesCacheImpl;", "Lo33/g;", "", "<init>", "()V", "item", "", "isCached", "(Ljava/lang/String;)Z", "", "setCache", "(Ljava/lang/String;)V", "remove", "Landroidx/collection/a0;", "", "cache$delegate", "Lkotlin/Lazy;", "getCache", "()Landroidx/collection/a0;", "cache", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class LodgingTripUpgradesCacheImpl implements InterfaceC56960g<String> {
    public static final int $stable = 8;

    /* renamed from: cache$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy cache = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.bookings.sdui.lodgingupgrades.a
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LodgingTripUpgradesCacheImpl.cache_delegate$lambda$0();
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final C1738a0 cache_delegate$lambda$0() {
        return new C1738a0(10);
    }

    private final C1738a0<String, Long> getCache() {
        return (C1738a0) this.cache.getValue();
    }

    public final void setCache(@NotNull String item) {
        Intrinsics.checkNotNullParameter(item, "item");
        getCache().put(item, Long.valueOf(System.currentTimeMillis()));
    }

    @Override // o33.InterfaceC56960g
    public boolean isCached(@NotNull String item) {
        Intrinsics.checkNotNullParameter(item, "item");
        return getCache().get(item) != null;
    }

    @Override // o33.InterfaceC56960g
    public void remove(@NotNull String item) {
        Intrinsics.checkNotNullParameter(item, "item");
        getCache().remove(item);
    }
}
