package com.expedia.bookings.services.lastActivitySignal;

import com.expedia.bookings.services.repo.GraphDataParser;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import p550qs.LatestActivitySignalQuery;

/* compiled from: LastActivitySignalDataParser.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001J\u0017\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/bookings/services/lastActivitySignal/LastActivitySignalDataParser;", "Lcom/expedia/bookings/services/repo/GraphDataParser;", "Lqs/a$b;", "Lcom/expedia/bookings/services/lastActivitySignal/LastActivitySignalDataModel;", "data", "parseNewSignal", "(Lqs/a$b;)Lcom/expedia/bookings/services/lastActivitySignal/LastActivitySignalDataModel;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface LastActivitySignalDataParser extends GraphDataParser<LatestActivitySignalQuery.Data, LastActivitySignalDataModel> {
    @NotNull
    LastActivitySignalDataModel parseNewSignal(@NotNull LatestActivitySignalQuery.Data data);
}
