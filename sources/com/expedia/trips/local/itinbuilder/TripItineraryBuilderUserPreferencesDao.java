package com.expedia.trips.local.itinbuilder;

import aw3.InterfaceC5604i;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripItineraryBuilderUserPreferencesDao.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0007\bg\u0018\u00002\u00020\u0001J'\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H'¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\t\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H'¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0006H§@¢\u0006\u0004\b\r\u0010\u000eJ \u0010\u000f\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H§@¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\fH§@¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/trips/local/itinbuilder/TripItineraryBuilderUserPreferencesDao;", "", "", "userId", "tripId", "Law3/i;", "Lcom/expedia/trips/local/itinbuilder/TripItinBuilderPreferencesEntity;", "tripItinBuilderPreferences", "(Ljava/lang/String;Ljava/lang/String;)Law3/i;", "fetchTripItinBuilderPreferences", "(Ljava/lang/String;Ljava/lang/String;)Lcom/expedia/trips/local/itinbuilder/TripItinBuilderPreferencesEntity;", "preferences", "", "saveItinBuilderPreference", "(Lcom/expedia/trips/local/itinbuilder/TripItinBuilderPreferencesEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "unsaveItinBuilderPreference", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clearItinBuilderPreferences", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public interface TripItineraryBuilderUserPreferencesDao {
    Object clearItinBuilderPreferences(@NotNull Continuation<? super Unit> continuation);

    TripItinBuilderPreferencesEntity fetchTripItinBuilderPreferences(@NotNull String userId, @NotNull String tripId);

    Object saveItinBuilderPreference(@NotNull TripItinBuilderPreferencesEntity tripItinBuilderPreferencesEntity, @NotNull Continuation<? super Unit> continuation);

    @NotNull
    InterfaceC5604i<TripItinBuilderPreferencesEntity> tripItinBuilderPreferences(@NotNull String userId, @NotNull String tripId);

    Object unsaveItinBuilderPreference(@NotNull String str, @NotNull String str2, @NotNull Continuation<? super Unit> continuation);
}
