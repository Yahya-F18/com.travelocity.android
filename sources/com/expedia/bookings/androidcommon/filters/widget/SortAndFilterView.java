package com.expedia.bookings.androidcommon.filters.widget;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewStub;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.view.C1525t;
import com.expedia.android.design.component.UDSButton;
import com.expedia.android.design.component.UDSToolbar;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.filters.viewmodel.ButtonDetails;
import com.expedia.bookings.androidcommon.filters.viewmodel.CompositeFilterOptions;
import com.expedia.bookings.androidcommon.filters.viewmodel.CompositeFilterSectionViewModel;
import com.expedia.bookings.androidcommon.filters.viewmodel.SortAndFilterViewModel;
import com.expedia.bookings.androidcommon.filters.viewmodel.ToolbarDetails;
import com.expedia.bookings.extensions.DisposableExtensionsKt;
import com.expedia.flights.pricedrop.dialog.PriceDropProtectionTermsFragment;
import com.expedia.util.NotNullObservableProperty;
import com.expedia.util.Optional;
import com.expediagroup.egds.tokens.C18515R;
import com.google.android.material.card.MaterialCardView;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;
import xs3.C83961b;
import xs3.InterfaceC83962c;
import zs3.InterfaceC88517g;

/* compiled from: SortAndFilterView.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000f\u001a\u00020\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0013\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\nH\u0014¢\u0006\u0004\b\u0014\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R+\u0010 \u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00188F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001f¨\u0006!"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/filters/widget/SortAndFilterView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/ToolbarDetails;", "toolbarDetails", "", "setupToolbar", "(Lcom/expedia/bookings/androidcommon/filters/viewmodel/ToolbarDetails;)V", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/ButtonDetails;", "buttonDetails", "setupDoneButton", "(Lcom/expedia/bookings/androidcommon/filters/viewmodel/ButtonDetails;)V", "updateButtonLayoutResource", "()V", PriceDropProtectionTermsFragment.KEY_EXIT_FULLY_ON_BACK, "onDetachedFromWindow", "Lxs3/b;", "compositeDisposable", "Lxs3/b;", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/SortAndFilterViewModel;", "<set-?>", "viewModel$delegate", "Lkotlin/properties/ReadWriteProperty;", "getViewModel", "()Lcom/expedia/bookings/androidcommon/filters/viewmodel/SortAndFilterViewModel;", "setViewModel", "(Lcom/expedia/bookings/androidcommon/filters/viewmodel/SortAndFilterViewModel;)V", "viewModel", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class SortAndFilterView extends FrameLayout {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123844h(new MutablePropertyReference1Impl(SortAndFilterView.class, "viewModel", "getViewModel()Lcom/expedia/bookings/androidcommon/filters/viewmodel/SortAndFilterViewModel;", 0))};
    public static final int $stable = 8;

    @NotNull
    private final C83961b compositeDisposable;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadWriteProperty viewModel;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SortAndFilterView(@NotNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        View.inflate(context, C10001R.layout.sort_and_filter, this);
        this.compositeDisposable = new C83961b();
        this.viewModel = new NotNullObservableProperty<SortAndFilterViewModel>() { // from class: com.expedia.bookings.androidcommon.filters.widget.SortAndFilterView$special$$inlined$notNullAndObservable$1
            @Override // com.expedia.util.NotNullObservableProperty
            public void afterChange(SortAndFilterViewModel newValue) {
                Intrinsics.checkNotNullParameter(newValue, "newValue");
                final SortAndFilterViewModel sortAndFilterViewModel = newValue;
                C78332b<CompositeFilterOptions> compositeFilterOptions = sortAndFilterViewModel.getCompositeFilterOptions();
                final SortAndFilterView sortAndFilterView = this.this$0;
                InterfaceC83962c interfaceC83962cSubscribe = compositeFilterOptions.subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.androidcommon.filters.widget.SortAndFilterView$viewModel$2$1
                    @Override // zs3.InterfaceC88517g
                    public final void accept(CompositeFilterOptions compositeFilterOptions2) throws Resources.NotFoundException {
                        sortAndFilterView.setupToolbar(compositeFilterOptions2.getToolbarDetails());
                        Intrinsics.m123812g(compositeFilterOptions2);
                        CompositeFilterSectionViewModel compositeFilterSectionViewModel = new CompositeFilterSectionViewModel(compositeFilterOptions2);
                        CompositeSortFilter compositeSortFilter = (CompositeSortFilter) sortAndFilterView.findViewById(C10001R.id.main_composite_filter);
                        compositeSortFilter.setViewModel(compositeFilterSectionViewModel);
                        compositeFilterSectionViewModel.getFilterSectionState().subscribe(sortAndFilterViewModel.getFilterSectionState());
                        compositeFilterSectionViewModel.getAnalyticsSubject().subscribe(sortAndFilterViewModel.getAnalyticsSubject());
                        compositeFilterSectionViewModel.getFilterStateChange().subscribe(sortAndFilterViewModel.getFilterStateChange());
                        compositeFilterSectionViewModel.getFilterFieldClick().subscribe(sortAndFilterViewModel.getFilterFieldClick());
                        sortAndFilterViewModel.getClearButtonClick().subscribe(compositeFilterSectionViewModel.getClearFilter());
                        compositeSortFilter.getViewModel().getSetSelections().onNext(Unit.f159932a);
                        sortAndFilterView.setupDoneButton(compositeFilterOptions2.getBottomButtonDetails());
                        sortAndFilterViewModel.getSuggestionSelectedSubject().subscribe(compositeFilterSectionViewModel.getSearchSuggestion());
                    }
                });
                Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
                DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, this.this$0.compositeDisposable);
            }
        };
    }

    private final void back() {
        C1525t onBackPressedDispatcher;
        Context context = getContext();
        AppCompatActivity appCompatActivity = context instanceof AppCompatActivity ? (AppCompatActivity) context : null;
        if (appCompatActivity == null || (onBackPressedDispatcher = appCompatActivity.getOnBackPressedDispatcher()) == null) {
            return;
        }
        onBackPressedDispatcher.m4808l();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setupDoneButton(final ButtonDetails buttonDetails) throws Resources.NotFoundException {
        String string;
        if (buttonDetails != null && buttonDetails.getSizeSmall()) {
            updateButtonLayoutResource();
        }
        View viewInflate = ((ViewStub) findViewById(C10001R.id.button_stub)).inflate();
        Intrinsics.m123813h(viewInflate, "null cannot be cast to non-null type com.expedia.android.design.component.UDSButton");
        UDSButton uDSButton = (UDSButton) viewInflate;
        if (buttonDetails == null || (string = buttonDetails.getLabel()) == null) {
            string = uDSButton.getContext().getString(C10001R.string.done);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        }
        uDSButton.setText(string);
        uDSButton.setOnClickListener(new View.OnClickListener() { // from class: com.expedia.bookings.androidcommon.filters.widget.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SortAndFilterView.setupDoneButton$lambda$4$lambda$3(buttonDetails, this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupDoneButton$lambda$4$lambda$3(ButtonDetails buttonDetails, SortAndFilterView sortAndFilterView, View view) {
        sortAndFilterView.getViewModel().getDoneButtonClick().onNext((buttonDetails != null ? buttonDetails.getFilterAnalytics() : null) != null ? new Optional<>(buttonDetails.getFilterAnalytics()) : new Optional<>(null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setupToolbar(final ToolbarDetails toolbarDetails) {
        final UDSToolbar uDSToolbar = (UDSToolbar) findViewById(C10001R.id.toolbar_sort_filter);
        uDSToolbar.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.expedia.bookings.androidcommon.filters.widget.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SortAndFilterView.setupToolbar$lambda$1(this.f47653d, toolbarDetails, view);
            }
        });
        uDSToolbar.setNavIconContentDescription(getViewModel().getNavIconContentDescription(toolbarDetails != null ? toolbarDetails.getTitle() : null));
        uDSToolbar.setRightActionClickListener(new View.OnClickListener() { // from class: com.expedia.bookings.androidcommon.filters.widget.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SortAndFilterView.setupToolbar$lambda$2(this.f47655d, toolbarDetails, view);
            }
        });
        if (toolbarDetails != null) {
            uDSToolbar.setToolbarTitle(toolbarDetails.getTitle());
            ButtonDetails clearButton = toolbarDetails.getClearButton();
            uDSToolbar.setRightActionText(clearButton != null ? clearButton.getLabel() : null);
            InterfaceC83962c interfaceC83962cSubscribe = getViewModel().isClearButtonEnabled().subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.androidcommon.filters.widget.SortAndFilterView.setupToolbar.3
                @Override // zs3.InterfaceC88517g
                public final void accept(Boolean bool) {
                    UDSToolbar uDSToolbar2 = uDSToolbar;
                    Intrinsics.m123812g(bool);
                    uDSToolbar2.setRightActionEnable(bool.booleanValue());
                }
            });
            Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
            DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, this.compositeDisposable);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupToolbar$lambda$1(SortAndFilterView sortAndFilterView, ToolbarDetails toolbarDetails, View view) {
        ButtonDetails cancelButton;
        sortAndFilterView.getViewModel().getCancelButtonClick().onNext(new Optional<>((toolbarDetails == null || (cancelButton = toolbarDetails.getCancelButton()) == null) ? null : cancelButton.getFilterAnalytics()));
        sortAndFilterView.back();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupToolbar$lambda$2(SortAndFilterView sortAndFilterView, ToolbarDetails toolbarDetails, View view) {
        ButtonDetails clearButton;
        sortAndFilterView.getViewModel().getClearButtonClick().onNext(new Optional<>((toolbarDetails == null || (clearButton = toolbarDetails.getClearButton()) == null) ? null : clearButton.getFilterAnalytics()));
    }

    private final void updateButtonLayoutResource() throws Resources.NotFoundException {
        ViewStub viewStub = (ViewStub) findViewById(C10001R.id.button_stub);
        if (viewStub != null) {
            viewStub.setLayoutResource(C10001R.layout.filter_bottom_primary_small_button);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2, MaterialCardView.CHECKED_ICON_GRAVITY_BOTTOM_END);
            int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(C18515R.dimen.spacing__4x);
            layoutParams.setMargins(dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize);
            viewStub.setLayoutParams(layoutParams);
        }
    }

    @NotNull
    public final SortAndFilterViewModel getViewModel() {
        return (SortAndFilterViewModel) this.viewModel.getValue(this, $$delegatedProperties[0]);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        this.compositeDisposable.dispose();
        getViewModel().dispose();
        super.onDetachedFromWindow();
    }

    public final void setViewModel(@NotNull SortAndFilterViewModel sortAndFilterViewModel) {
        Intrinsics.checkNotNullParameter(sortAndFilterViewModel, "<set-?>");
        this.viewModel.setValue(this, $$delegatedProperties[0], sortAndFilterViewModel);
    }
}
