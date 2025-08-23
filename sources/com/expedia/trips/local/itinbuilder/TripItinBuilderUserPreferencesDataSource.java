package com.expedia.trips.local.itinbuilder;

import aw3.InterfaceC5604i;
import com.expedia.bookings.androidcommon.Clearable;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripItinBuilderUserPreferencesDataSource.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J(\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H¦@¢\u0006\u0004\b\b\u0010\tJ \u0010\n\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H¦@¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H&¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u000f\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H&¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/trips/local/itinbuilder/TripItinBuilderUserPreferencesDataSource;", "Lcom/expedia/bookings/androidcommon/Clearable;", "", "userId", "tripId", "Lcom/expedia/trips/local/itinbuilder/TripItinBuilderPreferences;", "preferences", "", "saveItinPreferences", "(Ljava/lang/String;Ljava/lang/String;Lcom/expedia/trips/local/itinbuilder/TripItinBuilderPreferences;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "unsaveItinPreferences", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Law3/i;", "tripItinBuilderUserPreferences", "(Ljava/lang/String;Ljava/lang/String;)Law3/i;", "fetchTripItinBuilderPreferences", "(Ljava/lang/String;Ljava/lang/String;)Lcom/expedia/trips/local/itinbuilder/TripItinBuilderPreferences;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public interface TripItinBuilderUserPreferencesDataSource extends Clearable {
    TripItinBuilderPreferences fetchTripItinBuilderPreferences(@NotNull String userId, @NotNull String tripId);

    Object saveItinPreferences(@NotNull String str, @NotNull String str2, @NotNull TripItinBuilderPreferences tripItinBuilderPreferences, @NotNull Continuation<? super Unit> continuation);

    @NotNull
    InterfaceC5604i<TripItinBuilderPreferences> tripItinBuilderUserPreferences(@NotNull String userId, @NotNull String tripId);

    Object unsaveItinPreferences(@NotNull String str, @NotNull String str2, @NotNull Continuation<? super Unit> continuation);
}
