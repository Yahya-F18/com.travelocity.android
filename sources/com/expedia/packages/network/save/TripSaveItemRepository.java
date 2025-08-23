package com.expedia.packages.network.save;

import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.packages.shared.data.TripSaveItemPrimer;
import kotlin.Metadata;
import ma.C46469e;
import org.jetbrains.annotations.NotNull;
import ws3.AbstractC80849q;
import x40.TripSaveItemQuery;

/* compiled from: TripSaveItemRepository.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J5\u0010\n\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00070\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H&¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lcom/expedia/packages/network/save/TripSaveItemRepository;", "", "Lcom/expedia/packages/shared/data/TripSaveItemPrimer;", "tripSaveItemPrimer", "", "encodedString", "Lws3/q;", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "Lma/e;", "Lx40/a$b;", "tripSaveItem", "(Lcom/expedia/packages/shared/data/TripSaveItemPrimer;Ljava/lang/String;)Lws3/q;", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public interface TripSaveItemRepository {
    @NotNull
    AbstractC80849q<EGResult<C46469e<TripSaveItemQuery.Data>>> tripSaveItem(TripSaveItemPrimer tripSaveItemPrimer, String encodedString);
}
