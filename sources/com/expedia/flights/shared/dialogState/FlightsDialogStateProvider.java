package com.expedia.flights.shared.dialogState;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import p760y0.SnapshotStateMap;

/* compiled from: FlightsDialogStateProvider.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001R \u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\b"}, m122960d2 = {"Lcom/expedia/flights/shared/dialogState/FlightsDialogStateProvider;", "", "Ly0/x;", "", "", "getDialogState", "()Ly0/x;", "dialogState", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface FlightsDialogStateProvider {
    @NotNull
    SnapshotStateMap<String, Boolean> getDialogState();
}
