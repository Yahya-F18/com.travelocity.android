package com.expedia.packages.network.save;

import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.packages.shared.data.TripSaveItemPrimer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.C46469e;
import org.jetbrains.annotations.NotNull;
import ws3.AbstractC80849q;
import x40.TripSaveItemQuery;

/* compiled from: TripSaveItemRepositoryImpl.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J5\u0010\u000e\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\u000b0\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/packages/network/save/TripSaveItemRepositoryImpl;", "Lcom/expedia/packages/network/save/TripSaveItemRepository;", "Lcom/expedia/packages/network/save/TripSaveItemNetworkDataSource;", "dataSource", "<init>", "(Lcom/expedia/packages/network/save/TripSaveItemNetworkDataSource;)V", "Lcom/expedia/packages/shared/data/TripSaveItemPrimer;", "tripSaveItemPrimer", "", "encodedString", "Lws3/q;", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "Lma/e;", "Lx40/a$b;", "tripSaveItem", "(Lcom/expedia/packages/shared/data/TripSaveItemPrimer;Ljava/lang/String;)Lws3/q;", "Lcom/expedia/packages/network/save/TripSaveItemNetworkDataSource;", "getDataSource", "()Lcom/expedia/packages/network/save/TripSaveItemNetworkDataSource;", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class TripSaveItemRepositoryImpl implements TripSaveItemRepository {
    public static final int $stable = 8;

    @NotNull
    private final TripSaveItemNetworkDataSource dataSource;

    public TripSaveItemRepositoryImpl(@NotNull TripSaveItemNetworkDataSource dataSource) {
        Intrinsics.checkNotNullParameter(dataSource, "dataSource");
        this.dataSource = dataSource;
    }

    @NotNull
    public final TripSaveItemNetworkDataSource getDataSource() {
        return this.dataSource;
    }

    @Override // com.expedia.packages.network.save.TripSaveItemRepository
    @NotNull
    public AbstractC80849q<EGResult<C46469e<TripSaveItemQuery.Data>>> tripSaveItem(TripSaveItemPrimer tripSaveItemPrimer, String encodedString) {
        return this.dataSource.tripSaveItem(tripSaveItemPrimer, encodedString);
    }
}
