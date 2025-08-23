package com.expedia.p125lx.searchresults;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import com.expedia.bookings.androidcommon.dialog.DialogFactory;
import com.expedia.bookings.androidcommon.p071ui.AbstractAppCompatActivity;
import com.expedia.bookings.data.p075lx.LxSearchParams;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookings.utils.KotterKnifeKt;
import com.expedia.bookings.utils.PermissionsUtils;
import com.expedia.p125lx.C16007R;
import com.expedia.p125lx.common.LXNavigator;
import com.expedia.p125lx.common.MapConstants;
import com.expedia.p125lx.common.SearchParamsInfo;
import com.expedia.p125lx.common.SuggestionLocation;
import com.expedia.p125lx.infosite.data.LXInfositeParcelableParams;
import com.expedia.p125lx.main.LXActivity;
import com.expedia.p125lx.searchresults.LXResultsActivity;
import com.expedia.p125lx.searchresults.view.LXResultsPresenter;
import com.expedia.p125lx.searchresults.viewmodel.LXResultsActivityViewModel;
import com.expedia.p125lx.searchresults.viewmodel.LXSearchResultsViewModel;
import com.expedia.search.utils.SearchFormHelper;
import com.expedia.util.Optional;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import ma.AbstractC46506w0;
import md0.ActivityDestinationInput;
import md0.CoordinatesInput;
import org.jetbrains.annotations.NotNull;
import p431mf.AndroidActivityResultsActivitySearchQuery;
import vt3.C78332b;
import xs3.C83961b;
import zs3.InterfaceC88513c;
import zs3.InterfaceC88517g;
import zs3.InterfaceC88518h;

/* compiled from: LXResultsActivity.kt */
@Metadata(m122959d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0019\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000f\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J)\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\nH\u0015¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0004H\u0017¢\u0006\u0004\b\u0017\u0010\u0003J\u000f\u0010\u0018\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0018\u0010\u0003R\"\u0010\u001a\u001a\u00020\u00198\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001b\u0010%\u001a\u00020 8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\"\u0010'\u001a\u00020&8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u0016\u0010.\u001a\u00020-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/¨\u00060"}, m122960d2 = {"Lcom/expedia/lx/searchresults/LXResultsActivity;", "Lcom/expedia/bookings/androidcommon/ui/AbstractAppCompatActivity;", "<init>", "()V", "", "setup", "", "forceFinishSourceWhenBack", "showDefaultSearchWidget", "(Z)V", "Landroid/content/Intent;", "getResultIntent", "()Landroid/content/Intent;", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "", "requestCode", "resultCode", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "onBackPressed", "onDestroy", "Lcom/expedia/lx/searchresults/viewmodel/LXResultsActivityViewModel;", "viewModel", "Lcom/expedia/lx/searchresults/viewmodel/LXResultsActivityViewModel;", "getViewModel", "()Lcom/expedia/lx/searchresults/viewmodel/LXResultsActivityViewModel;", "setViewModel", "(Lcom/expedia/lx/searchresults/viewmodel/LXResultsActivityViewModel;)V", "Lcom/expedia/lx/searchresults/view/LXResultsPresenter;", "resultsPresenter$delegate", "Lkotlin/properties/ReadOnlyProperty;", "getResultsPresenter", "()Lcom/expedia/lx/searchresults/view/LXResultsPresenter;", "resultsPresenter", "Lcom/expedia/search/utils/SearchFormHelper;", "searchFormHelper", "Lcom/expedia/search/utils/SearchFormHelper;", "getSearchFormHelper", "()Lcom/expedia/search/utils/SearchFormHelper;", "setSearchFormHelper", "(Lcom/expedia/search/utils/SearchFormHelper;)V", "Lxs3/b;", "disposable", "Lxs3/b;", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class LXResultsActivity extends AbstractAppCompatActivity {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(LXResultsActivity.class, "resultsPresenter", "getResultsPresenter()Lcom/expedia/lx/searchresults/view/LXResultsPresenter;", 0))};
    public static final int $stable = 8;
    public SearchFormHelper searchFormHelper;
    public LXResultsActivityViewModel viewModel;

    /* renamed from: resultsPresenter$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty resultsPresenter = KotterKnifeKt.bindView(this, C16007R.id.lx_results_presenter);

    @NotNull
    private C83961b disposable = new C83961b();

    /* compiled from: LXResultsActivity.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: com.expedia.lx.searchresults.LXResultsActivity$setup$2 */
    public static final class C162272<T> implements InterfaceC88517g {
        public C162272() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit accept$lambda$0(LXResultsActivity lXResultsActivity) {
            lXResultsActivity.showDefaultSearchWidget(true);
            return Unit.f159932a;
        }

        @Override // zs3.InterfaceC88517g
        public final void accept(Optional<Function0<Unit>> optional) throws Resources.NotFoundException {
            DialogFactory.Companion companion = DialogFactory.INSTANCE;
            LXResultsActivity lXResultsActivity = LXResultsActivity.this;
            Function0<Unit> value = optional.getValue();
            final LXResultsActivity lXResultsActivity2 = LXResultsActivity.this;
            companion.showNoInternetRetryDialog(lXResultsActivity, value, new Function0() { // from class: com.expedia.lx.searchresults.g
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return LXResultsActivity.C162272.accept$lambda$0(lXResultsActivity2);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Intent getResultIntent() {
        return new Intent();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LXResultsPresenter getResultsPresenter() {
        return (LXResultsPresenter) this.resultsPresenter.getValue(this, $$delegatedProperties[0]);
    }

    private final void setup() {
        Object obj;
        final LXSearchResultsViewModel lxSearchResultsViewModel = getViewModel().getResultsPresenterViewModel().getLxSearchResultsViewModel();
        getResultsPresenter().getViewModel().getLxToolbarCloseBtn().onNext(Boolean.valueOf(getIntent().getBooleanExtra(Constants.SHOW_CLOSE_BUTTON, false)));
        getViewModel().getLocationPermissionStream().onNext(Boolean.valueOf(PermissionsUtils.INSTANCE.havePermissionToAccessLocation(this)));
        this.disposable.m264281d(getViewModel().getShowDefaultSearchWidgetStream().subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.searchresults.LXResultsActivity.setup.1
            @Override // zs3.InterfaceC88517g
            public final void accept(Unit unit) {
                LXResultsActivity.showDefaultSearchWidget$default(LXResultsActivity.this, false, 1, null);
            }
        }), getViewModel().getShowNoInternetMessageStream().subscribe(new C162272()), getViewModel().getUpdateSearchParamsOnSearchFormStream().withLatestFrom(getViewModel().getLxSearchParamsStream(), getViewModel().getResultsPresenterViewModel().getLxSearchResultsViewModel().getSearchResponseStream(), new InterfaceC88518h() { // from class: com.expedia.lx.searchresults.LXResultsActivity.setup.3
            @Override // zs3.InterfaceC88518h
            public /* bridge */ /* synthetic */ Object apply(Object obj2, Object obj3, Object obj4) {
                apply((Unit) obj2, (LxSearchParams) obj3, (AndroidActivityResultsActivitySearchQuery.ActivitySearch) obj4);
                return Unit.f159932a;
            }

            public final void apply(Unit unit, LxSearchParams lxSearchParams, AndroidActivityResultsActivitySearchQuery.ActivitySearch activitySearch) {
                Intent resultIntent = LXResultsActivity.this.getResultIntent();
                LXResultsActivityViewModel viewModel = LXResultsActivity.this.getViewModel();
                AndroidActivityResultsActivitySearchQuery.SearchSummary searchSummary = activitySearch.getSearchSummary();
                ActivityDestinationInput destinationInput = viewModel.getDestinationInput(searchSummary != null ? searchSummary.getResolvedRegion() : null);
                String arg_search_params = LXActivity.INSTANCE.getARG_SEARCH_PARAMS();
                LXResultsActivityViewModel viewModel2 = LXResultsActivity.this.getViewModel();
                Intrinsics.m123812g(lxSearchParams);
                resultIntent.putExtra(arg_search_params, viewModel2.prepareSearchParamsInfo(lxSearchParams, destinationInput));
                LXResultsActivity.this.setResult(Constants.LX_SET_SEARCH_PARAMS_RESULT_CODE, resultIntent);
                LXResultsActivity.this.finish();
            }
        }).subscribe(), getViewModel().getNavigateBackStream().withLatestFrom(getViewModel().getTriggerCurrentLocationSuggestionsStream(), new InterfaceC88513c() { // from class: com.expedia.lx.searchresults.LXResultsActivity.setup.4
            @Override // zs3.InterfaceC88513c
            public /* bridge */ /* synthetic */ Object apply(Object obj2, Object obj3) {
                apply((Unit) obj2, (Unit) obj3);
                return Unit.f159932a;
            }

            public final void apply(Unit unit, Unit unit2) {
                LXResultsActivity.this.setResult(Constants.LX_EXIT_LOB_RESULT_CODE);
                LXResultsActivity.this.finish();
            }
        }).subscribe(), getViewModel().getShowModifySearchStream().withLatestFrom(getViewModel().getLxSearchParamsStream(), getViewModel().getResultsPresenterViewModel().getLxSearchResultsViewModel().getSearchResponseStream().startWithItem(new AndroidActivityResultsActivitySearchQuery.ActivitySearch(C41063f.m123527n(), null, null)), new InterfaceC88518h() { // from class: com.expedia.lx.searchresults.LXResultsActivity.setup.5
            @Override // zs3.InterfaceC88518h
            public /* bridge */ /* synthetic */ Object apply(Object obj2, Object obj3, Object obj4) {
                apply((Unit) obj2, (LxSearchParams) obj3, (AndroidActivityResultsActivitySearchQuery.ActivitySearch) obj4);
                return Unit.f159932a;
            }

            public final void apply(Unit unit, LxSearchParams lxSearchParams, AndroidActivityResultsActivitySearchQuery.ActivitySearch activitySearch) {
                ActivityDestinationInput activityDestinationInput;
                if ((activitySearch != null ? activitySearch.getSearchSummary() : null) != null) {
                    LXResultsActivityViewModel viewModel = LXResultsActivity.this.getViewModel();
                    AndroidActivityResultsActivitySearchQuery.SearchSummary searchSummary = activitySearch.getSearchSummary();
                    activityDestinationInput = viewModel.getDestinationInput(searchSummary != null ? searchSummary.getResolvedRegion() : null);
                } else {
                    activityDestinationInput = lxSearchParams.getActivityDestinationInput();
                }
                LXResultsActivityViewModel viewModel2 = LXResultsActivity.this.getViewModel();
                Intrinsics.m123812g(lxSearchParams);
                if (activityDestinationInput == null) {
                    AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
                    activityDestinationInput = new ActivityDestinationInput(companion.m146519c(new CoordinatesInput(MapConstants.DEFAULT_COORDINATE, MapConstants.DEFAULT_COORDINATE)), companion.m146517a(), companion.m146517a(), companion.m146517a(), companion.m146517a(), companion.m146517a());
                }
                LXNavigator.DefaultImpls.goToSearch$default(LXResultsActivity.this.getResultsPresenter().getViewModel().getLxDependencySource().getNavigator(), LXResultsActivity.this, viewModel2.updateDestination(lxSearchParams, activityDestinationInput), null, 0, false, 16, null);
            }
        }).subscribe(), lxSearchResultsViewModel.getShowInfositeStream().withLatestFrom(lxSearchResultsViewModel.getCurrentLocationSuggestionStream(), lxSearchResultsViewModel.getSelectedLocationSuggestionStream(), new InterfaceC88518h() { // from class: com.expedia.lx.searchresults.LXResultsActivity.setup.6
            @Override // zs3.InterfaceC88518h
            public /* bridge */ /* synthetic */ Object apply(Object obj2, Object obj3, Object obj4) {
                apply((LXInfositeParcelableParams) obj2, (Optional<SuggestionLocation>) obj3, (Optional<SuggestionLocation>) obj4);
                return Unit.f159932a;
            }

            public final void apply(LXInfositeParcelableParams lXInfositeParcelableParams, Optional<SuggestionLocation> optional, Optional<SuggestionLocation> optional2) {
                if (lxSearchResultsViewModel.shouldShowPDPSharedUIMigrationVariantEGTnL()) {
                    LXNavigator navigator = this.getResultsPresenter().getViewModel().getLxDependencySource().getNavigator();
                    LXResultsActivity lXResultsActivity = this;
                    Intrinsics.m123812g(lXInfositeParcelableParams);
                    navigator.goToNewLXInfosite(lXResultsActivity, lXInfositeParcelableParams, null, 0);
                    return;
                }
                LXNavigator navigator2 = this.getResultsPresenter().getViewModel().getLxDependencySource().getNavigator();
                LXResultsActivity lXResultsActivity2 = this;
                SuggestionLocation value = optional.getValue();
                SuggestionLocation value2 = optional2.getValue();
                Intrinsics.m123812g(lXInfositeParcelableParams);
                LXNavigator.DefaultImpls.goToLXInfosite$default(navigator2, lXResultsActivity2, false, value, value2, lXInfositeParcelableParams, null, 0, 2, null);
            }
        }).subscribe());
        C78332b<Optional<SearchParamsInfo>> searchParamsInfoStream = getViewModel().getSearchParamsInfoStream();
        Intent intent = getIntent();
        Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
        String arg_search_params = LXActivity.INSTANCE.getARG_SEARCH_PARAMS();
        if (Build.VERSION.SDK_INT >= 33) {
            obj = (Parcelable) intent.getParcelableExtra(arg_search_params, SearchParamsInfo.class);
        } else {
            Parcelable parcelableExtra = intent.getParcelableExtra(arg_search_params);
            obj = (SearchParamsInfo) (parcelableExtra instanceof SearchParamsInfo ? parcelableExtra : null);
        }
        searchParamsInfoStream.onNext(new Optional<>(obj));
        getViewModel().getFiltersApplied().subscribe(getResultsPresenter().getViewModel().getApplyServerFiltersStream());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showDefaultSearchWidget(boolean forceFinishSourceWhenBack) {
        getResultsPresenter().getViewModel().getLxDependencySource().getNavigator().goToSearch(this, null, null, 0, forceFinishSourceWhenBack);
    }

    public static /* synthetic */ void showDefaultSearchWidget$default(LXResultsActivity lXResultsActivity, boolean z14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            z14 = false;
        }
        lXResultsActivity.showDefaultSearchWidget(z14);
    }

    @NotNull
    public final SearchFormHelper getSearchFormHelper() {
        SearchFormHelper searchFormHelper = this.searchFormHelper;
        if (searchFormHelper != null) {
            return searchFormHelper;
        }
        Intrinsics.m123828w("searchFormHelper");
        return null;
    }

    @NotNull
    public final LXResultsActivityViewModel getViewModel() {
        LXResultsActivityViewModel lXResultsActivityViewModel = this.viewModel;
        if (lXResultsActivityViewModel != null) {
            return lXResultsActivityViewModel;
        }
        Intrinsics.m123828w("viewModel");
        return null;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    @Deprecated
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        Parcelable parcelable;
        Parcelable parcelable2;
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 201) {
            if (resultCode == 202) {
                setResult(202, getResultIntent());
                finish();
                return;
            } else {
                if (resultCode != 303) {
                    return;
                }
                getViewModel().handleBackReturnFromActivityDetails();
                return;
            }
        }
        if (requestCode != 400) {
            if (requestCode == 600 && resultCode == -1) {
                getViewModel().getFiltersApplied().onNext(Unit.f159932a);
                return;
            }
            return;
        }
        if (resultCode != 303) {
            if (resultCode == 401 && data != null) {
                String arg_search_params = LXActivity.INSTANCE.getARG_SEARCH_PARAMS();
                if (Build.VERSION.SDK_INT >= 33) {
                    parcelable2 = (Parcelable) data.getParcelableExtra(arg_search_params, SearchParamsInfo.class);
                } else {
                    Parcelable parcelableExtra = data.getParcelableExtra(arg_search_params);
                    parcelable2 = (SearchParamsInfo) (parcelableExtra instanceof SearchParamsInfo ? parcelableExtra : null);
                }
                SearchParamsInfo searchParamsInfo = (SearchParamsInfo) parcelable2;
                if (searchParamsInfo != null) {
                    getViewModel().getSearchParamsInfoStream().onNext(new Optional<>(searchParamsInfo));
                    return;
                }
                return;
            }
            return;
        }
        getViewModel().trackLXSearch();
        if (data != null) {
            String arg_search_params2 = LXActivity.INSTANCE.getARG_SEARCH_PARAMS();
            if (Build.VERSION.SDK_INT >= 33) {
                parcelable = (Parcelable) data.getParcelableExtra(arg_search_params2, SearchParamsInfo.class);
            } else {
                Parcelable parcelableExtra2 = data.getParcelableExtra(arg_search_params2);
                parcelable = (SearchParamsInfo) (parcelableExtra2 instanceof SearchParamsInfo ? parcelableExtra2 : null);
            }
            SearchParamsInfo searchParamsInfo2 = (SearchParamsInfo) parcelable;
            if (searchParamsInfo2 != null && StringsKt.m130339n0(searchParamsInfo2.getLocation())) {
                onBackPressed();
            }
            if (data.getBooleanExtra(Constants.FINISH_SOURCE_WHEN_BACK, false)) {
                onBackPressed();
            }
        }
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    @Deprecated
    @SuppressLint({"MissingSuperCall"})
    public void onBackPressed() {
        if (getResultsPresenter().back()) {
            return;
        }
        C78332b<Unit> navigateBackStream = getViewModel().getNavigateBackStream();
        Unit unit = Unit.f159932a;
        navigateBackStream.onNext(unit);
        getViewModel().getUpdateSearchParamsOnSearchFormStream().onNext(unit);
        getOnBackPressedDispatcher().m4808l();
    }

    @Override // com.expedia.bookings.androidcommon.p071ui.AbstractAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(C16007R.layout.lx_results_activity);
        getResultsPresenter().setViewModel(getViewModel().getResultsPresenterViewModel());
        setSearchFormHelper(getViewModel().getSearchFormHelper());
        setup();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        this.disposable.m264282e();
        getResultsPresenter().cleanup();
        getViewModel().cleanup();
        super.onDestroy();
    }

    public final void setSearchFormHelper(@NotNull SearchFormHelper searchFormHelper) {
        Intrinsics.checkNotNullParameter(searchFormHelper, "<set-?>");
        this.searchFormHelper = searchFormHelper;
    }

    public final void setViewModel(@NotNull LXResultsActivityViewModel lXResultsActivityViewModel) {
        Intrinsics.checkNotNullParameter(lXResultsActivityViewModel, "<set-?>");
        this.viewModel = lXResultsActivityViewModel;
    }
}
