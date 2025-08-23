package com.expedia.bookings.services.lastActivitySignal;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.lz4;
import org.jetbrains.annotations.NotNull;
import p550qs.LatestActivitySignalQuery;

/* compiled from: LastActivitySignalDataParser.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\b¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/services/lastActivitySignal/LastActivitySignalDataParserImpl;", "Lcom/expedia/bookings/services/lastActivitySignal/LastActivitySignalDataParser;", "<init>", "()V", "Lqs/a$b;", "data", "Lcom/expedia/bookings/services/lastActivitySignal/LastActivitySignalDataModel;", "parse", "(Lqs/a$b;)Lcom/expedia/bookings/services/lastActivitySignal/LastActivitySignalDataModel;", "parseNewSignal", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class LastActivitySignalDataParserImpl implements LastActivitySignalDataParser {
    @Override // com.expedia.bookings.services.lastActivitySignal.LastActivitySignalDataParser
    @NotNull
    public LastActivitySignalDataModel parseNewSignal(@NotNull LatestActivitySignalQuery.Data data) {
        String strName;
        lz4 userStateSignal;
        Intrinsics.checkNotNullParameter(data, "data");
        LatestActivitySignalQuery.LatestActivitySignal latestActivitySignal = data.getLatestActivitySignal();
        if (latestActivitySignal == null || (userStateSignal = latestActivitySignal.getUserStateSignal()) == null || (strName = userStateSignal.name()) == null) {
            strName = "UNKNOWN__";
        }
        return new LastActivitySignalDataModel(null, strName, null, 1, null);
    }

    @Override // com.expedia.bookings.services.repo.GraphDataParser
    @NotNull
    public LastActivitySignalDataModel parse(@NotNull LatestActivitySignalQuery.Data data) {
        String strName;
        lz4 signal;
        Intrinsics.checkNotNullParameter(data, "data");
        LatestActivitySignalQuery.LatestActivitySignal latestActivitySignal = data.getLatestActivitySignal();
        if (latestActivitySignal == null || (signal = latestActivitySignal.getSignal()) == null || (strName = signal.name()) == null) {
            strName = "UNKNOWN__";
        }
        String str = strName;
        LatestActivitySignalQuery.LatestActivitySignal latestActivitySignal2 = data.getLatestActivitySignal();
        return new LastActivitySignalDataModel(null, str, latestActivitySignal2 != null ? latestActivitySignal2.getEpochMilliSeconds() : null, 1, null);
    }
}
