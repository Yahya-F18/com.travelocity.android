package com.expedia.bookings.launch.geosoftprompt;

import com.expedia.bookings.androidcommon.utils.PersistenceProvider;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: GeoSoftPromptFlags.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0013\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u0006\u0010\n\u001a\u00020\tJ\u0006\u0010\u000b\u001a\u00020\u0007J\u0006\u0010\f\u001a\u00020\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/bookings/launch/geosoftprompt/GeoSoftPromptFlags;", "", "persistenceProvider", "Lcom/expedia/bookings/androidcommon/utils/PersistenceProvider;", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/PersistenceProvider;)V", "setCountGeoSoftPrompt", "", "countGeoPromptAsNotSeen", "", "getCountGeoSoftPrompt", "incrementCountGeoSoftPrompt", "displaySoftPrompt", "", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class GeoSoftPromptFlags {
    public static final int $stable = 8;

    @NotNull
    private final PersistenceProvider persistenceProvider;

    public GeoSoftPromptFlags(@NotNull PersistenceProvider persistenceProvider) {
        Intrinsics.checkNotNullParameter(persistenceProvider, "persistenceProvider");
        this.persistenceProvider = persistenceProvider;
    }

    public final boolean displaySoftPrompt() {
        return getCountGeoSoftPrompt() % 5 == 0 || getCountGeoSoftPrompt() == 2 || getCountGeoSoftPrompt() == 1;
    }

    public final int getCountGeoSoftPrompt() {
        return this.persistenceProvider.getInt("countGeoPromptAsNotSeen", 1);
    }

    public final void incrementCountGeoSoftPrompt() {
        setCountGeoSoftPrompt(getCountGeoSoftPrompt() + 1);
    }

    public final void setCountGeoSoftPrompt(int countGeoPromptAsNotSeen) {
        this.persistenceProvider.putInt("countGeoPromptAsNotSeen", countGeoPromptAsNotSeen);
    }
}
