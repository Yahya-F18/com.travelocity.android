package com.expedia.p125lx.common;

import android.content.Context;
import android.os.Bundle;
import com.expedia.bookings.data.p075lx.LxSearchParams;
import com.expedia.cars.utils.Navigation;
import com.expedia.p125lx.infosite.data.LXInfositeParcelableParams;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: LXNavigator.kt */
@Metadata(m122959d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\bf\u0018\u00002\u00020\u0001J6\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\fH&J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000eH&J$\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H&J\"\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u00142\b\b\u0002\u0010\n\u001a\u00020\tH&JP\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0006\u001a\u00020\u00142\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00192\b\b\u0002\u0010\u000b\u001a\u00020\fH&J.\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00142\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00192\b\b\u0002\u0010\u000b\u001a\u00020\fH&J:\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00192\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\fH&J:\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u001d2\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00192\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\u001e\u001a\u00020\tH&J.\u0010\u001f\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\u00112\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00192\b\b\u0002\u0010\u000b\u001a\u00020\fH&J\u001c\u0010!\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0019H&J \u0010\"\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010#\u001a\u00020\u00112\u0006\u0010$\u001a\u00020\u0011H&J\u0018\u0010%\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010&\u001a\u00020\u0011H&¨\u0006'"}, m122960d2 = {"Lcom/expedia/lx/common/LXNavigator;", "", "goToActivities", "", "context", "Landroid/content/Context;", "searchParams", "Lcom/expedia/lx/common/SearchParamsInfo;", "shouldShowSearchForm", "", "lxToolbarCloseBtn", "expediaFlags", "", Navigation.CAR_SEARCH_PARAMS, "Lcom/expedia/lx/common/LXSearchCardParams;", "openDetailsDialog", "title", "", "body", "goToLXInfosite", "Lcom/expedia/lx/infosite/data/LXInfositeParcelableParams;", "currentLocationSuggestion", "Lcom/expedia/lx/common/SuggestionLocation;", "selectedLocationSuggestion", "animOptions", "Landroid/os/Bundle;", "goToNewLXInfosite", "goToLXResults", "goToSearch", "Lcom/expedia/bookings/data/lx/LxSearchParams;", "finishSourceWhenBack", "goToLXConfirmation", "bookedTripID", "goToLXFilters", "goToReviewsActivity", "activityId", "reviewIndex", "startActivityFromDeepLink", "link", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes2.dex */
public interface LXNavigator {

    /* compiled from: LXNavigator.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ void goToActivities$default(LXNavigator lXNavigator, Context context, SearchParamsInfo searchParamsInfo, boolean z14, boolean z15, int i14, int i15, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: goToActivities");
            }
            if ((i15 & 8) != 0) {
                z15 = false;
            }
            if ((i15 & 16) != 0) {
                i14 = 0;
            }
            lXNavigator.goToActivities(context, searchParamsInfo, z14, z15, i14);
        }

        public static /* synthetic */ void goToLXConfirmation$default(LXNavigator lXNavigator, Context context, String str, Bundle bundle, int i14, int i15, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: goToLXConfirmation");
            }
            if ((i15 & 4) != 0) {
                bundle = null;
            }
            if ((i15 & 8) != 0) {
                i14 = 0;
            }
            lXNavigator.goToLXConfirmation(context, str, bundle, i14);
        }

        public static /* synthetic */ void goToLXFilters$default(LXNavigator lXNavigator, Context context, Bundle bundle, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: goToLXFilters");
            }
            if ((i14 & 2) != 0) {
                bundle = null;
            }
            lXNavigator.goToLXFilters(context, bundle);
        }

        public static /* synthetic */ void goToLXInfosite$default(LXNavigator lXNavigator, Context context, LXInfositeParcelableParams lXInfositeParcelableParams, boolean z14, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: goToLXInfosite");
            }
            if ((i14 & 4) != 0) {
                z14 = false;
            }
            lXNavigator.goToLXInfosite(context, lXInfositeParcelableParams, z14);
        }

        public static /* synthetic */ void goToLXResults$default(LXNavigator lXNavigator, Context context, SearchParamsInfo searchParamsInfo, Bundle bundle, boolean z14, int i14, int i15, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: goToLXResults");
            }
            if ((i15 & 4) != 0) {
                bundle = null;
            }
            lXNavigator.goToLXResults(context, searchParamsInfo, bundle, (i15 & 8) != 0 ? false : z14, (i15 & 16) != 0 ? 0 : i14);
        }

        public static /* synthetic */ void goToNewLXInfosite$default(LXNavigator lXNavigator, Context context, LXInfositeParcelableParams lXInfositeParcelableParams, Bundle bundle, int i14, int i15, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: goToNewLXInfosite");
            }
            if ((i15 & 4) != 0) {
                bundle = null;
            }
            if ((i15 & 8) != 0) {
                i14 = 0;
            }
            lXNavigator.goToNewLXInfosite(context, lXInfositeParcelableParams, bundle, i14);
        }

        public static /* synthetic */ void goToSearch$default(LXNavigator lXNavigator, Context context, LxSearchParams lxSearchParams, Bundle bundle, int i14, boolean z14, int i15, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: goToSearch");
            }
            if ((i15 & 4) != 0) {
                bundle = null;
            }
            lXNavigator.goToSearch(context, lxSearchParams, bundle, (i15 & 8) != 0 ? 0 : i14, (i15 & 16) != 0 ? false : z14);
        }

        public static /* synthetic */ void goToLXInfosite$default(LXNavigator lXNavigator, Context context, boolean z14, SuggestionLocation suggestionLocation, SuggestionLocation suggestionLocation2, LXInfositeParcelableParams lXInfositeParcelableParams, Bundle bundle, int i14, int i15, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: goToLXInfosite");
            }
            if ((i15 & 2) != 0) {
                z14 = false;
            }
            if ((i15 & 4) != 0) {
                suggestionLocation = null;
            }
            if ((i15 & 8) != 0) {
                suggestionLocation2 = null;
            }
            if ((i15 & 32) != 0) {
                bundle = null;
            }
            if ((i15 & 64) != 0) {
                i14 = 0;
            }
            lXNavigator.goToLXInfosite(context, z14, suggestionLocation, suggestionLocation2, lXInfositeParcelableParams, bundle, i14);
        }
    }

    void goToActivities(@NotNull Context context, @NotNull LXSearchCardParams params);

    void goToActivities(@NotNull Context context, SearchParamsInfo searchParams, boolean shouldShowSearchForm, boolean lxToolbarCloseBtn, int expediaFlags);

    void goToLXConfirmation(@NotNull Context context, @NotNull String bookedTripID, Bundle animOptions, int expediaFlags);

    void goToLXFilters(@NotNull Context context, Bundle animOptions);

    void goToLXInfosite(@NotNull Context context, @NotNull LXInfositeParcelableParams params, boolean lxToolbarCloseBtn);

    void goToLXInfosite(@NotNull Context context, boolean lxToolbarCloseBtn, SuggestionLocation currentLocationSuggestion, SuggestionLocation selectedLocationSuggestion, @NotNull LXInfositeParcelableParams searchParams, Bundle animOptions, int expediaFlags);

    void goToLXResults(@NotNull Context context, SearchParamsInfo searchParams, Bundle animOptions, boolean lxToolbarCloseBtn, int expediaFlags);

    void goToNewLXInfosite(@NotNull Context context, @NotNull LXInfositeParcelableParams searchParams, Bundle animOptions, int expediaFlags);

    void goToReviewsActivity(@NotNull Context context, @NotNull String activityId, @NotNull String reviewIndex);

    void goToSearch(@NotNull Context context, LxSearchParams searchParams, Bundle animOptions, int expediaFlags, boolean finishSourceWhenBack);

    void openDetailsDialog(@NotNull Context context, String title, String body);

    void startActivityFromDeepLink(@NotNull Context context, @NotNull String link);
}
