package com.expedia.profile;

import com.expedia.bookings.services.repo.GraphDataParser;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p699wb.LoyaltyAccountSummaryQuery;

/* compiled from: WarmStartNameRemoteDataSource.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lcom/expedia/profile/LoyaltyAccountSummaryDataParser;", "Lcom/expedia/bookings/services/repo/GraphDataParser;", "Lwb/k0$d;", "Lwb/k0$e;", "<init>", "()V", "data", "parse", "(Lwb/k0$d;)Lwb/k0$e;", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class LoyaltyAccountSummaryDataParser implements GraphDataParser<LoyaltyAccountSummaryQuery.Data, LoyaltyAccountSummaryQuery.LoyaltyAccountSummary> {
    public static final int $stable = 0;

    @Override // com.expedia.bookings.services.repo.GraphDataParser
    public LoyaltyAccountSummaryQuery.LoyaltyAccountSummary parse(@NotNull LoyaltyAccountSummaryQuery.Data data) {
        Intrinsics.checkNotNullParameter(data, "data");
        return data.getLoyaltyAccountSummary();
    }
}
