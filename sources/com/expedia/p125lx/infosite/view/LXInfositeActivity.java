package com.expedia.p125lx.infosite.view;

import android.annotation.SuppressLint;
import android.content.ComponentName;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.ViewGroup;
import com.expedia.android.design.component.UDSToolbar;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.utils.C10637Ui;
import com.expedia.bookings.androidcommon.utils.fetchresource.IFetchResources;
import com.expedia.bookings.data.p075lx.LXInfositeParams;
import com.expedia.bookings.extensions.DisposableExtensionsKt;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookings.utils.KotterKnifeKt;
import com.expedia.bookings.widget.UDSAlertDialogBuilder;
import com.expedia.p125lx.C16007R;
import com.expedia.p125lx.common.LXNavigator;
import com.expedia.p125lx.common.LXUtils;
import com.expedia.p125lx.common.SuggestionLocation;
import com.expedia.p125lx.infosite.data.LXInfositeParcelableParams;
import com.expedia.p125lx.infosite.viewmodel.LXInfositeActivityViewModel;
import com.expedia.p125lx.searchresults.LXResultsActivity;
import com.expedia.util.Optional;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.Delegates;
import kotlin.properties.ReadOnlyProperty;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import md0.ActivityDestinationInput;
import org.jetbrains.annotations.NotNull;
import org.joda.time.LocalDate;
import vt3.C78332b;
import xs3.C83961b;
import xs3.InterfaceC83962c;
import zs3.InterfaceC88517g;

/* compiled from: LXInfositeActivity.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 52\u00020\u0001:\u00015B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\u0003J\u000f\u0010\b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\u0003J\u0019\u0010\u000b\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\r\u0010\u0003J\u0019\u0010\u0010\u001a\u00020\u00042\b\b\u0001\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0004H\u0017¢\u0006\u0004\b\u0012\u0010\u0003J\u000f\u0010\u0013\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0013\u0010\u0003J\u0017\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u001b\u0010\u001d\u001a\u00020\u00188FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR+\u0010&\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u001e8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R$\u0010(\u001a\u0004\u0018\u00010'8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\"\u0010/\u001a\u00020.8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104¨\u00066"}, m122960d2 = {"Lcom/expedia/lx/infosite/view/LXInfositeActivity;", "Lcom/expedia/bookings/androidcommon/ui/AbstractAppCompatActivity;", "<init>", "()V", "", "setup", "setupFullScreenMapView", "performBackPressedAction", "navigateToSRP", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "fetchActivityDetails", "", GrowthMobileProviderImpl.MESSAGE, "showActivityFetchErrorDialog", "(I)V", "onBackPressed", "onDestroy", "Landroid/content/res/Configuration;", "newConfig", "onConfigurationChanged", "(Landroid/content/res/Configuration;)V", "Lcom/expedia/lx/infosite/view/LXInfositePresenter;", "lxInfositePresenter$delegate", "Lkotlin/properties/ReadOnlyProperty;", "getLxInfositePresenter", "()Lcom/expedia/lx/infosite/view/LXInfositePresenter;", "lxInfositePresenter", "Lcom/expedia/lx/infosite/viewmodel/LXInfositeActivityViewModel;", "<set-?>", "viewModel$delegate", "Lkotlin/properties/ReadWriteProperty;", "getViewModel", "()Lcom/expedia/lx/infosite/viewmodel/LXInfositeActivityViewModel;", "setViewModel", "(Lcom/expedia/lx/infosite/viewmodel/LXInfositeActivityViewModel;)V", "viewModel", "Lcom/expedia/lx/infosite/data/LXInfositeParcelableParams;", "searchParams", "Lcom/expedia/lx/infosite/data/LXInfositeParcelableParams;", "getSearchParams", "()Lcom/expedia/lx/infosite/data/LXInfositeParcelableParams;", "setSearchParams", "(Lcom/expedia/lx/infosite/data/LXInfositeParcelableParams;)V", "Lxs3/b;", "disposables", "Lxs3/b;", "getDisposables", "()Lxs3/b;", "setDisposables", "(Lxs3/b;)V", "Companion", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class LXInfositeActivity extends Hilt_LXInfositeActivity {

    @NotNull
    public static final String ARG_CURRENT_LOCATION_SUGGESTION = "ARG_CURRENT_LOCATION_SUGGESTION";

    @NotNull
    public static final String ARG_SELECTED_LOCATION_SUGGESTION = "ARG_SELECTED_LOCATION_SUGGESTION";
    private LXInfositeParcelableParams searchParams;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(LXInfositeActivity.class, "lxInfositePresenter", "getLxInfositePresenter()Lcom/expedia/lx/infosite/view/LXInfositePresenter;", 0)), Reflection.m123844h(new MutablePropertyReference1Impl(LXInfositeActivity.class, "viewModel", "getViewModel()Lcom/expedia/lx/infosite/viewmodel/LXInfositeActivityViewModel;", 0))};
    public static final int $stable = 8;

    /* renamed from: lxInfositePresenter$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty lxInfositePresenter = KotterKnifeKt.bindView(this, C16007R.id.lx_infosite_presenter);

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadWriteProperty viewModel = Delegates.f160366a.m123904a();

    @NotNull
    private C83961b disposables = new C83961b();

    private final void navigateToSRP() {
        LXInfositeParams searchParams;
        String className;
        ComponentName callingActivity = getCallingActivity();
        if (callingActivity != null && (className = callingActivity.getClassName()) != null && className.equals(LXResultsActivity.class.getSimpleName())) {
            performBackPressedAction();
            return;
        }
        LXNavigator navigator = getViewModel().getLxDependencySource().getNavigator();
        LXUtils lXUtils = LXUtils.INSTANCE;
        IFetchResources fetchResources = getViewModel().getLxDependencySource().getFetchResources();
        LXInfositeParcelableParams lXInfositeParcelableParams = this.searchParams;
        ActivityDestinationInput activityDestinationInput = null;
        LocalDate startDate = lXInfositeParcelableParams != null ? lXInfositeParcelableParams.getStartDate() : null;
        LXInfositeParcelableParams lXInfositeParcelableParams2 = this.searchParams;
        LocalDate endDate = lXInfositeParcelableParams2 != null ? lXInfositeParcelableParams2.getEndDate() : null;
        LXInfositeParcelableParams lXInfositeParcelableParams3 = this.searchParams;
        if (lXInfositeParcelableParams3 != null && (searchParams = lXInfositeParcelableParams3.getSearchParams()) != null) {
            activityDestinationInput = searchParams.getActivityDestinationInput();
        }
        LXNavigator.DefaultImpls.goToLXResults$default(navigator, this, LXUtils.createExternalSearchParamsInfo$default(lXUtils, fetchResources, startDate, endDate, activityDestinationInput, false, null, 48, null), null, false, 0, 28, null);
        finish();
    }

    private final void performBackPressedAction() {
        if (getLxInfositePresenter().back()) {
            return;
        }
        setResult(Constants.LX_BACK_RESULT_CODE);
        getOnBackPressedDispatcher().m4808l();
    }

    private final void setup() {
        Object obj;
        Object obj2;
        getViewModel().trackAppBucketing();
        getLxInfositePresenter().setViewModel(getViewModel().getInfositePresenterViewModel());
        getLxInfositePresenter().getViewModel().getLxToolbarCloseBtn().onNext(Boolean.valueOf(getIntent().getBooleanExtra(Constants.SHOW_CLOSE_BUTTON, false)));
        C78332b<Optional<SuggestionLocation>> currentLocationSuggestionStream = getViewModel().getCurrentLocationSuggestionStream();
        Intent intent = getIntent();
        Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
        int i14 = Build.VERSION.SDK_INT;
        if (i14 >= 33) {
            obj = (Parcelable) intent.getParcelableExtra(ARG_CURRENT_LOCATION_SUGGESTION, SuggestionLocation.class);
        } else {
            Parcelable parcelableExtra = intent.getParcelableExtra(ARG_CURRENT_LOCATION_SUGGESTION);
            if (!(parcelableExtra instanceof SuggestionLocation)) {
                parcelableExtra = null;
            }
            obj = (SuggestionLocation) parcelableExtra;
        }
        currentLocationSuggestionStream.onNext(new Optional<>(obj));
        C78332b<Optional<SuggestionLocation>> selectedLocationSuggestionStream = getViewModel().getSelectedLocationSuggestionStream();
        Intent intent2 = getIntent();
        Intrinsics.checkNotNullExpressionValue(intent2, "getIntent(...)");
        if (i14 >= 33) {
            obj2 = (Parcelable) intent2.getParcelableExtra(ARG_SELECTED_LOCATION_SUGGESTION, SuggestionLocation.class);
        } else {
            Parcelable parcelableExtra2 = intent2.getParcelableExtra(ARG_SELECTED_LOCATION_SUGGESTION);
            obj2 = (SuggestionLocation) (parcelableExtra2 instanceof SuggestionLocation ? parcelableExtra2 : null);
        }
        selectedLocationSuggestionStream.onNext(new Optional<>(obj2));
        InterfaceC83962c interfaceC83962cSubscribe = getViewModel().getErrorMessageStream().subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.infosite.view.LXInfositeActivity.setup.1
            @Override // zs3.InterfaceC88517g
            public final void accept(Integer num) {
                LXInfositeActivity lXInfositeActivity = LXInfositeActivity.this;
                Intrinsics.m123812g(num);
                lXInfositeActivity.showActivityFetchErrorDialog(num.intValue());
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, this.disposables);
        InterfaceC83962c interfaceC83962cSubscribe2 = getViewModel().getSetupFullscreenMapStream().subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.infosite.view.LXInfositeActivity.setup.2
            @Override // zs3.InterfaceC88517g
            public final void accept(Unit unit) {
                LXInfositeActivity.this.setupFullScreenMapView();
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe2, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe2, this.disposables);
        InterfaceC83962c interfaceC83962cSubscribe3 = getViewModel().getInfositePresenterViewModel().getShowSearchFormStream().subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.infosite.view.LXInfositeActivity.setup.3
            @Override // zs3.InterfaceC88517g
            public final void accept(Unit unit) {
                LXInfositeActivity.this.setResult(202);
                LXInfositeActivity.this.getOnBackPressedDispatcher().m4808l();
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe3, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe3, this.disposables);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setupFullScreenMapView() {
        getLxInfositePresenter().getFullScreenMap().setEgMap(getLxInfositePresenter().getFullScreenMap().getEgMapView().getEGMap());
        getLxInfositePresenter().getFullScreenMap().setupEGMap();
        getLxInfositePresenter().getFullScreenMap().getEgMapView().setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showActivityFetchErrorDialog$lambda$1(LXInfositeActivity lXInfositeActivity, DialogInterface dialogInterface, int i14) {
        dialogInterface.dismiss();
        lXInfositeActivity.getViewModel().getFetchActivityDetailsStream().onNext(Unit.f159932a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showActivityFetchErrorDialog$lambda$2(LXInfositeActivity lXInfositeActivity, DialogInterface dialogInterface, int i14) {
        dialogInterface.dismiss();
        lXInfositeActivity.getOnBackPressedDispatcher().m4808l();
    }

    public final void fetchActivityDetails() {
        Parcelable parcelable;
        Intent intent = getIntent();
        Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
        if (Build.VERSION.SDK_INT >= 33) {
            parcelable = (Parcelable) intent.getParcelableExtra(com.expedia.p125lx.common.Constants.ARG_SEARCH_PARAMS, LXInfositeParcelableParams.class);
        } else {
            Parcelable parcelableExtra = intent.getParcelableExtra(com.expedia.p125lx.common.Constants.ARG_SEARCH_PARAMS);
            if (!(parcelableExtra instanceof LXInfositeParcelableParams)) {
                parcelableExtra = null;
            }
            parcelable = (LXInfositeParcelableParams) parcelableExtra;
        }
        LXInfositeParcelableParams lXInfositeParcelableParams = (LXInfositeParcelableParams) parcelable;
        this.searchParams = lXInfositeParcelableParams;
        if (lXInfositeParcelableParams != null) {
            getViewModel().getSearchParamsStream().onNext(lXInfositeParcelableParams);
            getLxInfositePresenter().getViewModel().getSearchParamStream().onNext(lXInfositeParcelableParams);
        }
        getViewModel().getFetchActivityDetailsStream().onNext(Unit.f159932a);
    }

    @NotNull
    public final C83961b getDisposables() {
        return this.disposables;
    }

    @NotNull
    public final LXInfositePresenter getLxInfositePresenter() {
        return (LXInfositePresenter) this.lxInfositePresenter.getValue(this, $$delegatedProperties[0]);
    }

    public final LXInfositeParcelableParams getSearchParams() {
        return this.searchParams;
    }

    @NotNull
    public final LXInfositeActivityViewModel getViewModel() {
        return (LXInfositeActivityViewModel) this.viewModel.getValue(this, $$delegatedProperties[1]);
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    @Deprecated
    @SuppressLint({"MissingSuperCall"})
    public void onBackPressed() {
        if (getViewModel().shouldShowLXMapBackButtonForDeeplinkOnPDPtoSRP()) {
            navigateToSRP();
        } else {
            performBackPressedAction();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.view.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(@NotNull Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        if (newConfig.orientation == 1) {
            UDSToolbar toolbar = getLxInfositePresenter().getToolbar();
            getLxInfositePresenter().getInfositeContentWidget().setPadding(0, toolbar.getHeight(), 0, 0);
            ViewGroup.LayoutParams layoutParams = toolbar.getLayoutParams();
            Intrinsics.m123813h(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.topMargin = 0;
            toolbar.setLayoutParams(marginLayoutParams);
        }
    }

    @Override // com.expedia.p125lx.infosite.view.Hilt_LXInfositeActivity, com.expedia.bookings.androidcommon.p071ui.AbstractAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(C16007R.layout.lx_infosite_activity);
        C10637Ui.showTransparentStatusBar(this);
        setup();
        fetchActivityDetails();
    }

    @Override // com.expedia.p125lx.infosite.view.Hilt_LXInfositeActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        this.disposables.m264282e();
        getViewModel().cleanup();
        getLxInfositePresenter().cleanUp();
        super.onDestroy();
    }

    public final void setDisposables(@NotNull C83961b c83961b) {
        Intrinsics.checkNotNullParameter(c83961b, "<set-?>");
        this.disposables = c83961b;
    }

    public final void setSearchParams(LXInfositeParcelableParams lXInfositeParcelableParams) {
        this.searchParams = lXInfositeParcelableParams;
    }

    public final void setViewModel(@NotNull LXInfositeActivityViewModel lXInfositeActivityViewModel) {
        Intrinsics.checkNotNullParameter(lXInfositeActivityViewModel, "<set-?>");
        this.viewModel.setValue(this, $$delegatedProperties[1], lXInfositeActivityViewModel);
    }

    public final void showActivityFetchErrorDialog(int message) {
        new UDSAlertDialogBuilder(this).setMessage((CharSequence) getResources().getString(message)).setPositiveButton((CharSequence) getResources().getString(C10001R.string.retry), new DialogInterface.OnClickListener() { // from class: com.expedia.lx.infosite.view.a
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i14) {
                LXInfositeActivity.showActivityFetchErrorDialog$lambda$1(this.f53227d, dialogInterface, i14);
            }
        }).setNegativeButton((CharSequence) getResources().getString(C10001R.string.cancel_button_text), new DialogInterface.OnClickListener() { // from class: com.expedia.lx.infosite.view.b
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i14) {
                LXInfositeActivity.showActivityFetchErrorDialog$lambda$2(this.f53228d, dialogInterface, i14);
            }
        }).setCancelable(false).show();
    }
}
