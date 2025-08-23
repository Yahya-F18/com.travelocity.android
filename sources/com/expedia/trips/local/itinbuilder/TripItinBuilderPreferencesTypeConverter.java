package com.expedia.trips.local.itinbuilder;

import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import sw3.AbstractC70099b;

/* compiled from: TripItinBuilderPreferencesEntity.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0005H\u0007¨\u0006\n"}, m122960d2 = {"Lcom/expedia/trips/local/itinbuilder/TripItinBuilderPreferencesTypeConverter;", "", "<init>", "()V", "fromTripItinBuilderPreferences", "", "value", "Lcom/expedia/trips/local/itinbuilder/TripItinBuilderPreferences;", "toTripItinBuilderPreferences", TypeaheadConstants.RESPONSE_FORMAT, "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class TripItinBuilderPreferencesTypeConverter {
    public static final int $stable = 0;

    @NotNull
    public static final TripItinBuilderPreferencesTypeConverter INSTANCE = new TripItinBuilderPreferencesTypeConverter();

    private TripItinBuilderPreferencesTypeConverter() {
    }

    @NotNull
    public final String fromTripItinBuilderPreferences(@NotNull TripItinBuilderPreferences value) {
        Intrinsics.checkNotNullParameter(value, "value");
        AbstractC70099b.Companion companion = AbstractC70099b.INSTANCE;
        companion.getSerializersModule();
        return companion.mo175549c(TripItinBuilderPreferences.INSTANCE.serializer(), value);
    }

    @NotNull
    public final TripItinBuilderPreferences toTripItinBuilderPreferences(@NotNull String json) {
        Intrinsics.checkNotNullParameter(json, "json");
        AbstractC70099b.Companion companion = AbstractC70099b.INSTANCE;
        companion.getSerializersModule();
        return (TripItinBuilderPreferences) companion.mo175548b(TripItinBuilderPreferences.INSTANCE.serializer(), json);
    }
}
