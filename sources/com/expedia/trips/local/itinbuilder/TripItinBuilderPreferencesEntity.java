package com.expedia.trips.local.itinbuilder;

import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import nw3.InterfaceC56343d;
import nw3.InterfaceC56355p;
import org.jetbrains.annotations.NotNull;
import pw3.InterfaceC61517f;
import qw3.InterfaceC63334d;
import rw3.C66206d2;
import rw3.C66281s2;

/* compiled from: TripItinBuilderPreferencesEntity.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u0000 *2\u00020\u0001:\u0002+*B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bB9\b\u0010\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0007\u0010\rJ'\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ.\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u0018J\u0010\u0010\u001f\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010#\u001a\u00020\"2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b#\u0010$R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010%\u001a\u0004\b&\u0010\u0018R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010%\u001a\u0004\b'\u0010\u0018R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010(\u001a\u0004\b)\u0010\u001b¨\u0006,"}, m122960d2 = {"Lcom/expedia/trips/local/itinbuilder/TripItinBuilderPreferencesEntity;", "", "", "userId", "tripId", "Lcom/expedia/trips/local/itinbuilder/TripItinBuilderPreferences;", "preferences", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/expedia/trips/local/itinbuilder/TripItinBuilderPreferences;)V", "", "seen0", "Lrw3/s2;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Lcom/expedia/trips/local/itinbuilder/TripItinBuilderPreferences;Lrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self$trips_release", "(Lcom/expedia/trips/local/itinbuilder/TripItinBuilderPreferencesEntity;Lqw3/d;Lpw3/f;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "component3", "()Lcom/expedia/trips/local/itinbuilder/TripItinBuilderPreferences;", "copy", "(Ljava/lang/String;Ljava/lang/String;Lcom/expedia/trips/local/itinbuilder/TripItinBuilderPreferences;)Lcom/expedia/trips/local/itinbuilder/TripItinBuilderPreferencesEntity;", "toString", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getUserId", "getTripId", "Lcom/expedia/trips/local/itinbuilder/TripItinBuilderPreferences;", "getPreferences", "Companion", "$serializer", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@InterfaceC56355p
/* loaded from: classes6.dex */
public final /* data */ class TripItinBuilderPreferencesEntity {
    public static final int $stable = 0;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private final TripItinBuilderPreferences preferences;

    @NotNull
    private final String tripId;

    @NotNull
    private final String userId;

    /* compiled from: TripItinBuilderPreferencesEntity.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/trips/local/itinbuilder/TripItinBuilderPreferencesEntity$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/trips/local/itinbuilder/TripItinBuilderPreferencesEntity;", "serializer", "()Lnw3/d;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final InterfaceC56343d<TripItinBuilderPreferencesEntity> serializer() {
            return TripItinBuilderPreferencesEntity$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ TripItinBuilderPreferencesEntity(int i14, String str, String str2, TripItinBuilderPreferences tripItinBuilderPreferences, C66281s2 c66281s2) {
        if (7 != (i14 & 7)) {
            C66206d2.m207664a(i14, 7, TripItinBuilderPreferencesEntity$$serializer.INSTANCE.getDescriptor());
        }
        this.userId = str;
        this.tripId = str2;
        this.preferences = tripItinBuilderPreferences;
    }

    public static /* synthetic */ TripItinBuilderPreferencesEntity copy$default(TripItinBuilderPreferencesEntity tripItinBuilderPreferencesEntity, String str, String str2, TripItinBuilderPreferences tripItinBuilderPreferences, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = tripItinBuilderPreferencesEntity.userId;
        }
        if ((i14 & 2) != 0) {
            str2 = tripItinBuilderPreferencesEntity.tripId;
        }
        if ((i14 & 4) != 0) {
            tripItinBuilderPreferences = tripItinBuilderPreferencesEntity.preferences;
        }
        return tripItinBuilderPreferencesEntity.copy(str, str2, tripItinBuilderPreferences);
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$trips_release(TripItinBuilderPreferencesEntity self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
        output.mo196984w(serialDesc, 0, self.userId);
        output.mo196984w(serialDesc, 1, self.tripId);
        output.mo196976o(serialDesc, 2, TripItinBuilderPreferences$$serializer.INSTANCE, self.preferences);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getUserId() {
        return this.userId;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getTripId() {
        return this.tripId;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final TripItinBuilderPreferences getPreferences() {
        return this.preferences;
    }

    @NotNull
    public final TripItinBuilderPreferencesEntity copy(@NotNull String userId, @NotNull String tripId, @NotNull TripItinBuilderPreferences preferences) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(tripId, "tripId");
        Intrinsics.checkNotNullParameter(preferences, "preferences");
        return new TripItinBuilderPreferencesEntity(userId, tripId, preferences);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripItinBuilderPreferencesEntity)) {
            return false;
        }
        TripItinBuilderPreferencesEntity tripItinBuilderPreferencesEntity = (TripItinBuilderPreferencesEntity) other;
        return Intrinsics.m123810e(this.userId, tripItinBuilderPreferencesEntity.userId) && Intrinsics.m123810e(this.tripId, tripItinBuilderPreferencesEntity.tripId) && Intrinsics.m123810e(this.preferences, tripItinBuilderPreferencesEntity.preferences);
    }

    @NotNull
    public final TripItinBuilderPreferences getPreferences() {
        return this.preferences;
    }

    @NotNull
    public final String getTripId() {
        return this.tripId;
    }

    @NotNull
    public final String getUserId() {
        return this.userId;
    }

    public int hashCode() {
        return (((this.userId.hashCode() * 31) + this.tripId.hashCode()) * 31) + this.preferences.hashCode();
    }

    @NotNull
    public String toString() {
        return "TripItinBuilderPreferencesEntity(userId=" + this.userId + ", tripId=" + this.tripId + ", preferences=" + this.preferences + ")";
    }

    public TripItinBuilderPreferencesEntity(@NotNull String userId, @NotNull String tripId, @NotNull TripItinBuilderPreferences preferences) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(tripId, "tripId");
        Intrinsics.checkNotNullParameter(preferences, "preferences");
        this.userId = userId;
        this.tripId = tripId;
        this.preferences = preferences;
    }
}
