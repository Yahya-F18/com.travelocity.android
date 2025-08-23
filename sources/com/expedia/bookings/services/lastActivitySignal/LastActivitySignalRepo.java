package com.expedia.bookings.services.lastActivitySignal;

import aw3.InterfaceC5604i;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;

/* compiled from: LastActivitySignalRepo.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H¦@¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004H&¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\r\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H¦@¢\u0006\u0004\b\r\u0010\n¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/bookings/services/lastActivitySignal/LastActivitySignalRepo;", "", "", "expUserId", "Law3/i;", "Lcom/expedia/bookings/services/lastActivitySignal/LastActivitySignalData;", "load", "(Ljava/lang/String;)Law3/i;", "", "refreshSignal", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getNewSignalStream", "()Law3/i;", "refreshNewSignal", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface LastActivitySignalRepo {
    @NotNull
    InterfaceC5604i<LastActivitySignalData> getNewSignalStream();

    @NotNull
    InterfaceC5604i<LastActivitySignalData> load(@NotNull String expUserId);

    Object refreshNewSignal(@NotNull String str, @NotNull Continuation<? super Unit> continuation);

    Object refreshSignal(@NotNull String str, @NotNull Continuation<? super Unit> continuation);
}
