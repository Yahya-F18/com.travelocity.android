package com.expedia.bookings.services.graphql;

import java.util.List;
import kotlin.Metadata;
import md0.ContextInput;
import md0.ExposureInput;
import org.jetbrains.annotations.NotNull;

/* compiled from: BexApiContextInputProvider.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00052\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00020\u00058&X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "", "", "Lmd0/lw0;", "abtests", "Lmd0/u40;", "createContextInput", "(Ljava/util/List;)Lmd0/u40;", "getContextInput", "()Lmd0/u40;", "contextInput", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface BexApiContextInputProvider {
    @NotNull
    ContextInput createContextInput(List<ExposureInput> abtests);

    @NotNull
    ContextInput getContextInput();
}
