package com.expedia.bookings.androidcommon.utils.suggestion;

import com.expedia.bookings.data.SuggestionV4;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SearchSuggestion.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/utils/suggestion/SearchSuggestion;", "", "suggestionV4", "Lcom/expedia/bookings/data/SuggestionV4;", "<init>", "(Lcom/expedia/bookings/data/SuggestionV4;)V", "getSuggestionV4", "()Lcom/expedia/bookings/data/SuggestionV4;", "trackingData", "Lcom/expedia/bookings/androidcommon/utils/suggestion/SuggestionTrackingData;", "getTrackingData", "()Lcom/expedia/bookings/androidcommon/utils/suggestion/SuggestionTrackingData;", "setTrackingData", "(Lcom/expedia/bookings/androidcommon/utils/suggestion/SuggestionTrackingData;)V", "removed", "", "getRemoved", "()Z", "setRemoved", "(Z)V", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class SearchSuggestion {
    public static final int $stable = 8;
    private boolean removed;

    @NotNull
    private final SuggestionV4 suggestionV4;
    private SuggestionTrackingData trackingData;

    public SearchSuggestion(@NotNull SuggestionV4 suggestionV4) {
        Intrinsics.checkNotNullParameter(suggestionV4, "suggestionV4");
        this.suggestionV4 = suggestionV4;
    }

    public final boolean getRemoved() {
        return this.removed;
    }

    @NotNull
    public final SuggestionV4 getSuggestionV4() {
        return this.suggestionV4;
    }

    public final SuggestionTrackingData getTrackingData() {
        return this.trackingData;
    }

    public final void setRemoved(boolean z14) {
        this.removed = z14;
    }

    public final void setTrackingData(SuggestionTrackingData suggestionTrackingData) {
        this.trackingData = suggestionTrackingData;
    }
}
