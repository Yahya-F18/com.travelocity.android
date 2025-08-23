package com.expedia.bookings.tripplanning.directword;

import com.expedia.bookings.C9869R;
import com.expedia.bookings.androidcommon.utils.LaunchDataItem;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.launch.directword.DirectWordLauncher;
import com.expedia.bookings.tripplanning.TripPlanningFoldersTracking;
import com.expediagroup.egds.tokens.C18515R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripPlanningDirectWordDataItemFactory.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\n\u001a\u0004\u0018\u00010\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/tripplanning/directword/TripPlanningDirectWordDataItemFactory;", "", "stringSource", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "directWordLauncher", "Lcom/expedia/bookings/launch/directword/DirectWordLauncher;", "tripPlanningFoldersTracking", "Lcom/expedia/bookings/tripplanning/TripPlanningFoldersTracking;", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/bookings/launch/directword/DirectWordLauncher;Lcom/expedia/bookings/tripplanning/TripPlanningFoldersTracking;)V", "create", "Lcom/expedia/bookings/androidcommon/utils/LaunchDataItem;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class TripPlanningDirectWordDataItemFactory {
    public static final int $stable = 8;

    @NotNull
    private final DirectWordLauncher directWordLauncher;

    @NotNull
    private final StringSource stringSource;

    @NotNull
    private final TripPlanningFoldersTracking tripPlanningFoldersTracking;

    public TripPlanningDirectWordDataItemFactory(@NotNull StringSource stringSource, @NotNull DirectWordLauncher directWordLauncher, @NotNull TripPlanningFoldersTracking tripPlanningFoldersTracking) {
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        Intrinsics.checkNotNullParameter(directWordLauncher, "directWordLauncher");
        Intrinsics.checkNotNullParameter(tripPlanningFoldersTracking, "tripPlanningFoldersTracking");
        this.stringSource = stringSource;
        this.directWordLauncher = directWordLauncher;
        this.tripPlanningFoldersTracking = tripPlanningFoldersTracking;
    }

    public final LaunchDataItem create() {
        String string = this.stringSource.template(C9869R.string.direct_word_provide_feedback_TEMPLATE).putOptional("brand", this.stringSource.fetch(C9869R.string.brand_name)).format().toString();
        if (this.directWordLauncher.directWordAvailable()) {
            return new TripPlanningDirectWordDataItem(new TripPlanningDirectWordViewModel(string, C18515R.drawable.icon__email, this.directWordLauncher, this.tripPlanningFoldersTracking));
        }
        return null;
    }
}
