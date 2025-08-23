package com.expedia.bookings.androidcommon.takeover;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;

/* compiled from: TakeOverDataStore.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\u0016\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H¦@¢\u0006\u0002\u0010\bJ\u0016\u0010\t\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u0007H¦@¢\u0006\u0002\u0010\b¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/takeover/TakeOverDataStore;", "", "isEnabledShowTakeOverComponent", "", "isEnabledPushAndShare", "isEGTripIdAndIsNotRegister", "tripId", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "registerTrip", "", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface TakeOverDataStore {
    Object isEGTripIdAndIsNotRegister(@NotNull String str, @NotNull Continuation<? super Boolean> continuation);

    boolean isEnabledPushAndShare();

    boolean isEnabledShowTakeOverComponent();

    Object registerTrip(@NotNull String str, @NotNull Continuation<? super Unit> continuation);
}
