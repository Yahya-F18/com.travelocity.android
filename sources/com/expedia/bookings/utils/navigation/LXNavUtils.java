package com.expedia.bookings.utils.navigation;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.core.app.C3733c;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.filters.activity.FilterActivity;
import com.expedia.bookings.androidcommon.signin.AccountTab;
import com.expedia.bookings.androidcommon.signin.SignInLauncher;
import com.expedia.bookings.androidcommon.signin.SignInOptions;
import com.expedia.bookings.androidcommon.udsCommonActivity.UDSFullScreenDialogActivity;
import com.expedia.bookings.androidcommon.udsCommonActivity.UDSFullScreenDialogDisplayState;
import com.expedia.bookings.data.Codes;
import com.expedia.bookings.data.p075lx.LxSearchParams;
import com.expedia.bookings.reviews.view.ReviewsActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.cars.utils.Navigation;
import com.expedia.p125lx.common.LXNavigator;
import com.expedia.p125lx.common.LXSearchCardParams;
import com.expedia.p125lx.common.SearchParamsInfo;
import com.expedia.p125lx.common.SuggestionLocation;
import com.expedia.p125lx.infosite.data.LXInfositeParcelableParams;
import com.expedia.p125lx.infosite.view.LXInfositeActivity;
import com.expedia.p125lx.infosite.view.NewLXInfositeActivity;
import com.expedia.p125lx.main.LXActivity;
import com.expedia.p125lx.search.LXSearchActivity;
import com.expedia.p125lx.searchresults.LXCampaignManagerDetailsActivity;
import com.expedia.p125lx.searchresults.LXResultsActivity;
import com.expedia.search.utils.SearchFormHelper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.joda.time.DateTimeZone;
import org.joda.time.LocalDate;

/* compiled from: LXNavUtils.kt */
@Metadata(m122959d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ2\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J$\u0010\u0016\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0016J\u0018\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u001bH\u0016JF\u0010\u001c\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u000f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\"2\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J*\u0010#\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\"2\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J \u0010\u001c\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020 2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016J4\u0010$\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\u0010!\u001a\u0004\u0018\u00010\"2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J4\u0010%\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010&2\b\u0010!\u001a\u0004\u0018\u00010\"2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010'\u001a\u00020\u0012H\u0016J*\u0010(\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010)\u001a\u00020\u00182\b\u0010!\u001a\u0004\u0018\u00010\"2\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\u001a\u0010*\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\b\u0010!\u001a\u0004\u0018\u00010\"H\u0016J \u0010+\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010,\u001a\u00020\u00182\u0006\u0010-\u001a\u00020\u0018H\u0016J\u0018\u0010.\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010/\u001a\u00020\u0018H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u00060"}, m122960d2 = {"Lcom/expedia/bookings/utils/navigation/LXNavUtils;", "Lcom/expedia/lx/common/LXNavigator;", "Lcom/expedia/bookings/utils/navigation/BaseNavUtils;", "itinLauncher", "Lcom/expedia/bookings/utils/navigation/ItinLauncher;", "signInLauncher", "Lcom/expedia/bookings/androidcommon/signin/SignInLauncher;", "searchFormHelper", "Lcom/expedia/search/utils/SearchFormHelper;", "<init>", "(Lcom/expedia/bookings/utils/navigation/ItinLauncher;Lcom/expedia/bookings/androidcommon/signin/SignInLauncher;Lcom/expedia/search/utils/SearchFormHelper;)V", "goToActivities", "", "context", "Landroid/content/Context;", "searchParams", "Lcom/expedia/lx/common/SearchParamsInfo;", "shouldShowSearchForm", "", "lxToolbarCloseBtn", "expediaFlags", "", "openDetailsDialog", "title", "", "body", Navigation.CAR_SEARCH_PARAMS, "Lcom/expedia/lx/common/LXSearchCardParams;", "goToLXInfosite", "currentLocationSuggestion", "Lcom/expedia/lx/common/SuggestionLocation;", "selectedLocationSuggestion", "Lcom/expedia/lx/infosite/data/LXInfositeParcelableParams;", "animOptions", "Landroid/os/Bundle;", "goToNewLXInfosite", "goToLXResults", "goToSearch", "Lcom/expedia/bookings/data/lx/LxSearchParams;", "finishSourceWhenBack", "goToLXConfirmation", "bookedTripID", "goToLXFilters", "goToReviewsActivity", "activityId", "reviewIndex", "startActivityFromDeepLink", "link", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class LXNavUtils extends BaseNavUtils implements LXNavigator {
    public static final int $stable = 8;

    @NotNull
    private final ItinLauncher itinLauncher;

    @NotNull
    private final SearchFormHelper searchFormHelper;

    @NotNull
    private final SignInLauncher signInLauncher;

    public LXNavUtils(@NotNull ItinLauncher itinLauncher, @NotNull SignInLauncher signInLauncher, @NotNull SearchFormHelper searchFormHelper) {
        Intrinsics.checkNotNullParameter(itinLauncher, "itinLauncher");
        Intrinsics.checkNotNullParameter(signInLauncher, "signInLauncher");
        Intrinsics.checkNotNullParameter(searchFormHelper, "searchFormHelper");
        this.itinLauncher = itinLauncher;
        this.signInLauncher = signInLauncher;
        this.searchFormHelper = searchFormHelper;
    }

    @Override // com.expedia.p125lx.common.LXNavigator
    public void goToActivities(@NotNull Context context, SearchParamsInfo searchParams, boolean shouldShowSearchForm, boolean lxToolbarCloseBtn, int expediaFlags) {
        Intrinsics.checkNotNullParameter(context, "context");
        BaseNavUtils.sendKillActivityBroadcast(context);
        Intent intent = new Intent(context, (Class<?>) LXActivity.class);
        intent.putExtra(LXActivity.INSTANCE.getARG_SEARCH_PARAMS(), searchParams);
        if (expediaFlags == 1) {
            intent.addFlags(67108864);
            intent.putExtra(Constants.SHOULD_SHOW_LX_SEARCH_FORM, shouldShowSearchForm);
        }
        intent.putExtra(Constants.SHOW_CLOSE_BUTTON, lxToolbarCloseBtn);
        BaseNavUtils.startActivity(context, intent, null);
        BaseNavUtils.finishIfFlagged(context, expediaFlags);
    }

    @Override // com.expedia.p125lx.common.LXNavigator
    public void goToLXConfirmation(@NotNull Context context, @NotNull String bookedTripID, Bundle animOptions, int expediaFlags) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bookedTripID, "bookedTripID");
        this.itinLauncher.goToLXConfirmation(context, bookedTripID, animOptions, expediaFlags);
    }

    @Override // com.expedia.p125lx.common.LXNavigator
    public void goToLXFilters(@NotNull Context context, Bundle animOptions) {
        Intrinsics.checkNotNullParameter(context, "context");
        BaseNavUtils.startActivityForResult(context, new Intent(context, (Class<?>) FilterActivity.class), animOptions, 600);
    }

    @Override // com.expedia.p125lx.common.LXNavigator
    public void goToLXInfosite(@NotNull Context context, boolean lxToolbarCloseBtn, SuggestionLocation currentLocationSuggestion, SuggestionLocation selectedLocationSuggestion, @NotNull LXInfositeParcelableParams searchParams, Bundle animOptions, int expediaFlags) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(searchParams, "searchParams");
        BaseNavUtils.sendKillActivityBroadcast(context);
        Intent intent = new Intent(context, (Class<?>) LXInfositeActivity.class);
        intent.putExtra(LXInfositeActivity.ARG_CURRENT_LOCATION_SUGGESTION, currentLocationSuggestion);
        intent.putExtra(LXInfositeActivity.ARG_SELECTED_LOCATION_SUGGESTION, selectedLocationSuggestion);
        intent.putExtra(LXActivity.INSTANCE.getARG_SEARCH_PARAMS(), searchParams);
        intent.putExtra(Constants.SHOW_CLOSE_BUTTON, lxToolbarCloseBtn);
        if (lxToolbarCloseBtn) {
            BaseNavUtils.startActivityForResult(context, intent, C3733c.m16230a(context, C10001R.anim.slide_up_partially, 0).mo16232c(), 201);
        } else {
            BaseNavUtils.startActivityForResult(context, intent, animOptions, 201);
        }
        BaseNavUtils.finishIfFlagged(context, expediaFlags);
    }

    @Override // com.expedia.p125lx.common.LXNavigator
    public void goToLXResults(@NotNull Context context, SearchParamsInfo searchParams, Bundle animOptions, boolean lxToolbarCloseBtn, int expediaFlags) {
        Intrinsics.checkNotNullParameter(context, "context");
        BaseNavUtils.sendKillActivityBroadcast(context);
        Intent intent = new Intent(context, (Class<?>) LXResultsActivity.class);
        intent.putExtra(LXActivity.INSTANCE.getARG_SEARCH_PARAMS(), searchParams);
        intent.putExtra(Constants.SHOW_CLOSE_BUTTON, lxToolbarCloseBtn);
        if (lxToolbarCloseBtn) {
            BaseNavUtils.startActivityForResult(context, intent, C3733c.m16230a(context, C10001R.anim.slide_up_partially, 0).mo16232c(), 300);
        } else {
            BaseNavUtils.startActivityForResult(context, intent, animOptions, 300);
        }
        BaseNavUtils.finishIfFlagged(context, expediaFlags);
    }

    @Override // com.expedia.p125lx.common.LXNavigator
    public void goToNewLXInfosite(@NotNull Context context, @NotNull LXInfositeParcelableParams searchParams, Bundle animOptions, int expediaFlags) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(searchParams, "searchParams");
        BaseNavUtils.sendKillActivityBroadcast(context);
        Intent intent = new Intent(context, (Class<?>) NewLXInfositeActivity.class);
        intent.putExtra(LXActivity.INSTANCE.getARG_SEARCH_PARAMS(), searchParams);
        BaseNavUtils.startActivityForResult(context, intent, animOptions, 201);
        BaseNavUtils.finishIfFlagged(context, expediaFlags);
    }

    @Override // com.expedia.p125lx.common.LXNavigator
    public void goToReviewsActivity(@NotNull Context context, @NotNull String activityId, @NotNull String reviewIndex) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(activityId, "activityId");
        Intrinsics.checkNotNullParameter(reviewIndex, "reviewIndex");
        Intent intent = new Intent(context, (Class<?>) ReviewsActivity.class);
        intent.putExtra(Codes.ACTIVITY_ID, activityId);
        intent.putExtra(Codes.REVIEWS_SCREEN_TYPE, 3);
        intent.putExtra(Codes.REVIEW_POSITION, reviewIndex);
        context.startActivity(intent);
    }

    @Override // com.expedia.p125lx.common.LXNavigator
    public void goToSearch(@NotNull Context context, LxSearchParams searchParams, Bundle animOptions, int expediaFlags, boolean finishSourceWhenBack) {
        Intrinsics.checkNotNullParameter(context, "context");
        BaseNavUtils.sendKillActivityBroadcast(context);
        Intent intent = new Intent(context, (Class<?>) LXSearchActivity.class);
        intent.putExtra(Constants.FINISH_SOURCE_WHEN_BACK, finishSourceWhenBack);
        if (searchParams != null) {
            this.searchFormHelper.setActivitySearchParams(searchParams);
        }
        BaseNavUtils.startActivityForResult(context, intent, animOptions, 400);
        BaseNavUtils.finishIfFlagged(context, expediaFlags);
    }

    @Override // com.expedia.p125lx.common.LXNavigator
    public void openDetailsDialog(@NotNull Context context, String title, String body) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intent intent = new Intent(context, (Class<?>) LXCampaignManagerDetailsActivity.class);
        intent.setFlags(268435456);
        intent.putExtra(UDSFullScreenDialogActivity.DISPLAY_STATE, UDSFullScreenDialogDisplayState.LIGHT_WITH_TOOLBAR);
        intent.putExtra("TITLE", title);
        intent.putExtra("TEXT", body);
        context.startActivity(intent);
    }

    @Override // com.expedia.p125lx.common.LXNavigator
    public void startActivityFromDeepLink(@NotNull Context context, @NotNull String link) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(link, "link");
        if (StringsKt.m130301U(link, "/createaccount", false, 2, null) || StringsKt.m130301U(link, "/signup", false, 2, null)) {
            this.signInLauncher.goToSignIn(context, new SignInOptions(false, false, AccountTab.CREATE_ACCOUNT, false, null, null, 50, null));
        } else if (StringsKt.m130301U(link, "/login", false, 2, null) || StringsKt.m130301U(link, "/signin", false, 2, null)) {
            this.signInLauncher.goToSignIn(context, new SignInOptions(false, false, null, false, null, null, 54, null));
        }
    }

    @Override // com.expedia.p125lx.common.LXNavigator
    public void goToActivities(@NotNull Context context, @NotNull LXSearchCardParams params) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        String gaiaId = params.getGaiaId();
        String location = params.getLocation();
        long start = params.getStart();
        long end = params.getEnd();
        DateTimeZone dateTimeZone = DateTimeZone.UTC;
        LXNavigator.DefaultImpls.goToActivities$default(this, context, new SearchParamsInfo(gaiaId, location, new LocalDate(start, dateTimeZone), new LocalDate(end, dateTimeZone), false, null, false, null, null, null, 1008, null), false, false, 0, 24, null);
    }

    @Override // com.expedia.p125lx.common.LXNavigator
    public void goToLXInfosite(@NotNull Context context, @NotNull LXInfositeParcelableParams params, boolean lxToolbarCloseBtn) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        LXNavigator.DefaultImpls.goToLXInfosite$default(this, context, lxToolbarCloseBtn, null, new SuggestionLocation(params.getRegionId(), params.getLatitude(), params.getLongitude()), params, null, 0, 96, null);
    }
}
