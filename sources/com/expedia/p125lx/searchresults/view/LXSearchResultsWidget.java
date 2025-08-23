package com.expedia.p125lx.searchresults.view;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import androidx.compose.p019ui.platform.ComposeView;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.view.AbstractC4088e0;
import androidx.view.InterfaceC4106k0;
import androidx.view.InterfaceC4149x;
import com.expedia.android.design.component.UDSFloatingLoader;
import com.expedia.bookings.androidcommon.navigation.TripsAction;
import com.expedia.bookings.androidcommon.recycler.RecyclerDividerDecoration;
import com.expedia.bookings.androidcommon.trips.TripsViewDataHandler;
import com.expedia.bookings.androidcommon.utils.C10637Ui;
import com.expedia.bookings.androidcommon.utils.Event;
import com.expedia.bookings.androidcommon.utils.chromestab.ChromeTabsHelper;
import com.expedia.bookings.data.p075lx.LxSearchParams;
import com.expedia.bookings.extensions.LocalDateGraphQLExtensionKt;
import com.expedia.bookings.platformfeatures.buildconfig.BuildConfigProvider;
import com.expedia.bookings.platformfeatures.user.UserState;
import com.expedia.bookings.survey.QualtricsProperty;
import com.expedia.bookings.survey.QualtricsSurvey;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookings.utils.KotterKnifeKt;
import com.expedia.p125lx.C16007R;
import com.expedia.p125lx.common.LXNavigator;
import com.expedia.p125lx.searchresults.LXAdapterItem;
import com.expedia.p125lx.searchresults.LXResultsRecyclerAdapter;
import com.expedia.p125lx.searchresults.filterfloatingbutton.FilterButtonWithCountWidget;
import com.expedia.p125lx.searchresults.view.LXSearchResultsWidget;
import com.expedia.p125lx.searchresults.viewmodel.LXCompactCardViewModel;
import com.expedia.p125lx.searchresults.viewmodel.LXSearchResultsViewModel;
import com.expedia.p125lx.survey.LXQualtricsConstants;
import com.expedia.util.NotNullObservableProperty;
import db3.C21575f;
import dj1.C22119d;
import ej1.C24952a;
import fj1.C27351k;
import fj1.LXSearchResultDataHelper;
import gj1.AbstractC30192a;
import hj1.C32224p0;
import hj1.C32228s;
import hz2.C33416e;
import iz2.AbstractC35842d;
import iz2.InterfaceC35840b;
import java.util.ArrayList;
import java.util.List;
import kb2.TripsViewData;
import kotlin.AbstractC7552q;
import kotlin.C53493s2;
import kotlin.InterfaceC53426d3;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadOnlyProperty;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import kotlin.text.C41405k;
import kotlin.text.StringsKt;
import ma.AbstractC46506w0;
import md0.ActivityDateRangeInput;
import md0.ActivityDestinationInput;
import md0.ActivitySearchFiltersInput;
import md0.EnumC49377n4;
import md0.EnumC50008q4;
import md0.EnumC50603t1;
import md0.PaginationInput;
import org.jetbrains.annotations.NotNull;
import oz2.InterfaceC59117a;
import p475of.ActivityMessagingCard;
import p658v0.C76975c;
import p707wk.ActivityPopupClickAction;
import rz2.C66903q;
import vt3.C78332b;
import zs3.InterfaceC88517g;

/* compiled from: LXSearchResultsWidget.kt */
@Metadata(m122959d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\f\u001a\u00020\bH\u0003¢\u0006\u0004\b\f\u0010\nJ\u000f\u0010\r\u001a\u00020\bH\u0002¢\u0006\u0004\b\r\u0010\nJ\u0017\u0010\u0010\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0017\u001a\u00020\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001b\u0010\u001d\u001a\u00020\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001b\u0010\"\u001a\u00020\u001e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010\u0014\u001a\u0004\b \u0010!R\u001b\u0010'\u001a\u00020#8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b$\u0010\u0014\u001a\u0004\b%\u0010&R\u001b\u0010,\u001a\u00020(8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b)\u0010\u0014\u001a\u0004\b*\u0010+R\u001b\u0010/\u001a\u00020(8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b-\u0010\u0014\u001a\u0004\b.\u0010+R\"\u00101\u001a\u0002008\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\"\u00108\u001a\u0002078\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\"\u0010?\u001a\u00020>8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR+\u0010M\u001a\u00020E2\u0006\u0010F\u001a\u00020E8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bG\u0010H\u001a\u0004\bI\u0010J\"\u0004\bK\u0010LR!\u0010S\u001a\u00020N8FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\bO\u0010\u001a\u0012\u0004\bR\u0010\n\u001a\u0004\bP\u0010Q¨\u0006T"}, m122960d2 = {"Lcom/expedia/lx/searchresults/view/LXSearchResultsWidget;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "addQualtricsProperties", "()V", "setupRecyclerView", "showCompactSrpGridView", "launchTrips", "", "link", "navigateToDeepLink", "(Ljava/lang/String;)V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView$delegate", "Lkotlin/properties/ReadOnlyProperty;", "getRecyclerView", "()Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "Lcom/expedia/lx/searchresults/LXResultsRecyclerAdapter;", "adapter$delegate", "Lkotlin/Lazy;", "getAdapter", "()Lcom/expedia/lx/searchresults/LXResultsRecyclerAdapter;", "adapter", "Lcom/expedia/android/design/component/UDSFloatingLoader;", "searchLoader$delegate", "getSearchLoader", "()Lcom/expedia/android/design/component/UDSFloatingLoader;", "searchLoader", "Lcom/expedia/lx/searchresults/filterfloatingbutton/FilterButtonWithCountWidget;", "floatingPill$delegate", "getFloatingPill", "()Lcom/expedia/lx/searchresults/filterfloatingbutton/FilterButtonWithCountWidget;", "floatingPill", "Landroidx/compose/ui/platform/ComposeView;", "sortFilterWithMapButton$delegate", "getSortFilterWithMapButton", "()Landroidx/compose/ui/platform/ComposeView;", "sortFilterWithMapButton", "srpGridView$delegate", "getSrpGridView", "srpGridView", "Lcom/expedia/bookings/survey/QualtricsSurvey;", "qualtricsSurvey", "Lcom/expedia/bookings/survey/QualtricsSurvey;", "getQualtricsSurvey", "()Lcom/expedia/bookings/survey/QualtricsSurvey;", "setQualtricsSurvey", "(Lcom/expedia/bookings/survey/QualtricsSurvey;)V", "Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;", "buildConfigProvider", "Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;", "getBuildConfigProvider", "()Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;", "setBuildConfigProvider", "(Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;)V", "Lcom/expedia/bookings/platformfeatures/user/UserState;", "userState", "Lcom/expedia/bookings/platformfeatures/user/UserState;", "getUserState", "()Lcom/expedia/bookings/platformfeatures/user/UserState;", "setUserState", "(Lcom/expedia/bookings/platformfeatures/user/UserState;)V", "Lcom/expedia/lx/searchresults/viewmodel/LXSearchResultsViewModel;", "<set-?>", "viewModel$delegate", "Lkotlin/properties/ReadWriteProperty;", "getViewModel", "()Lcom/expedia/lx/searchresults/viewmodel/LXSearchResultsViewModel;", "setViewModel", "(Lcom/expedia/lx/searchresults/viewmodel/LXSearchResultsViewModel;)V", "viewModel", "Lc53/q;", "endlessScrollListener$delegate", "getEndlessScrollListener", "()Lc53/q;", "getEndlessScrollListener$annotations", "endlessScrollListener", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class LXSearchResultsWidget extends FrameLayout {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(LXSearchResultsWidget.class, "recyclerView", "getRecyclerView()Landroidx/recyclerview/widget/RecyclerView;", 0)), Reflection.m123848l(new PropertyReference1Impl(LXSearchResultsWidget.class, "searchLoader", "getSearchLoader()Lcom/expedia/android/design/component/UDSFloatingLoader;", 0)), Reflection.m123848l(new PropertyReference1Impl(LXSearchResultsWidget.class, "floatingPill", "getFloatingPill()Lcom/expedia/lx/searchresults/filterfloatingbutton/FilterButtonWithCountWidget;", 0)), Reflection.m123848l(new PropertyReference1Impl(LXSearchResultsWidget.class, "sortFilterWithMapButton", "getSortFilterWithMapButton()Landroidx/compose/ui/platform/ComposeView;", 0)), Reflection.m123848l(new PropertyReference1Impl(LXSearchResultsWidget.class, "srpGridView", "getSrpGridView()Landroidx/compose/ui/platform/ComposeView;", 0)), Reflection.m123844h(new MutablePropertyReference1Impl(LXSearchResultsWidget.class, "viewModel", "getViewModel()Lcom/expedia/lx/searchresults/viewmodel/LXSearchResultsViewModel;", 0))};
    public static final int $stable = 8;

    /* renamed from: adapter$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy adapter;
    public BuildConfigProvider buildConfigProvider;

    /* renamed from: endlessScrollListener$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy endlessScrollListener;

    /* renamed from: floatingPill$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty floatingPill;
    public QualtricsSurvey qualtricsSurvey;

    /* renamed from: recyclerView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty recyclerView;

    /* renamed from: searchLoader$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty searchLoader;

    /* renamed from: sortFilterWithMapButton$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty sortFilterWithMapButton;

    /* renamed from: srpGridView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty srpGridView;
    public UserState userState;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadWriteProperty viewModel;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LXSearchResultsWidget(@NotNull final Context context, @NotNull AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attributeSet, "attributeSet");
        this.recyclerView = KotterKnifeKt.bindView(this, C16007R.id.lx_search_results_list);
        this.adapter = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.lx.searchresults.view.h
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LXSearchResultsWidget.adapter_delegate$lambda$0();
            }
        });
        this.searchLoader = KotterKnifeKt.bindView(this, C16007R.id.lx_search_progress_view);
        this.floatingPill = KotterKnifeKt.bindView(this, C16007R.id.sort_filter_button_container);
        this.sortFilterWithMapButton = KotterKnifeKt.bindView(this, C16007R.id.sort_and_filter_with_map_button_container);
        this.srpGridView = KotterKnifeKt.bindView(this, C16007R.id.compact_srp_gridView);
        View.inflate(context, C16007R.layout.lx_search_results_widget, this);
        this.viewModel = new NotNullObservableProperty<LXSearchResultsViewModel>() { // from class: com.expedia.lx.searchresults.view.LXSearchResultsWidget$special$$inlined$notNullAndObservable$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.expedia.util.NotNullObservableProperty
            public void afterChange(LXSearchResultsViewModel newValue) {
                Intrinsics.checkNotNullParameter(newValue, "newValue");
                final LXSearchResultsViewModel lXSearchResultsViewModel = newValue;
                if (lXSearchResultsViewModel.shouldShowLXSRPSlimCard()) {
                    this.this$0.showCompactSrpGridView();
                    return;
                }
                AbstractC4088e0<Event<TripsAction>> navigateToTrips = lXSearchResultsViewModel.getTripsNavigationEventProducer().getNavigateToTrips();
                this.this$0.getAdapter().setViewModel(lXSearchResultsViewModel.getLxResultsRecyclerAdapterViewModel());
                this.this$0.setQualtricsSurvey(lXSearchResultsViewModel.getLxDependencySource().getQualtricsSurvey());
                this.this$0.setBuildConfigProvider(lXSearchResultsViewModel.getLxDependencySource().getBuildConfigProvider());
                this.this$0.setUserState(lXSearchResultsViewModel.getLxDependencySource().getUserStateManager());
                if (lXSearchResultsViewModel.getLxResultsRecyclerAdapterViewModel().shouldShowQualtricsSurveyEGTnL()) {
                    this.this$0.addQualtricsProperties();
                }
                C78332b<Unit> resetAdapterItems = lXSearchResultsViewModel.getResetAdapterItems();
                final LXSearchResultsWidget lXSearchResultsWidget = this.this$0;
                resetAdapterItems.subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.searchresults.view.LXSearchResultsWidget$viewModel$2$1
                    @Override // zs3.InterfaceC88517g
                    public final void accept(Unit unit) {
                        lXSearchResultsWidget.getEndlessScrollListener().resetState();
                        lXSearchResultsViewModel.getLxResultsRecyclerAdapterViewModel().getAdapterItems().clear();
                        RecyclerView.AbstractC4678p layoutManager = lXSearchResultsWidget.getRecyclerView().getLayoutManager();
                        if (layoutManager != null) {
                            layoutManager.scrollToPosition(0);
                        }
                    }
                });
                C78332b<Integer> updateAdditionalLoadingTileCountStream = lXSearchResultsViewModel.getLxResultsRecyclerAdapterViewModel().getUpdateAdditionalLoadingTileCountStream();
                final LXSearchResultsWidget lXSearchResultsWidget2 = this.this$0;
                updateAdditionalLoadingTileCountStream.subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.searchresults.view.LXSearchResultsWidget$viewModel$2$2
                    @Override // zs3.InterfaceC88517g
                    public final void accept(Integer num) {
                        lXSearchResultsWidget2.getEndlessScrollListener().setAdditionalItemsAddedCount(num.intValue());
                    }
                });
                lXSearchResultsViewModel.getLxResultsAdapterStream().subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.searchresults.view.LXSearchResultsWidget$viewModel$2$3
                    @Override // zs3.InterfaceC88517g
                    public final void accept(List<? extends LXAdapterItem> list) {
                        lXSearchResultsViewModel.getLxResultsRecyclerAdapterViewModel().getSetAdapterItemsStream().onNext(list);
                    }
                });
                C78332b<Integer> handlePaginationError = lXSearchResultsViewModel.getHandlePaginationError();
                final LXSearchResultsWidget lXSearchResultsWidget3 = this.this$0;
                handlePaginationError.subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.searchresults.view.LXSearchResultsWidget$viewModel$2$4
                    @Override // zs3.InterfaceC88517g
                    public final void accept(Integer num) {
                        int iIntValue = num.intValue() - 1;
                        lXSearchResultsWidget3.getAdapter().getViewModel().removeInfiniteLoadingCell();
                        lXSearchResultsWidget3.getEndlessScrollListener().restoreState(iIntValue, lXSearchResultsWidget3.getAdapter().getItemCount());
                    }
                });
                C78332b<ActivityMessagingCard.ClickAction> handlePopupAction = lXSearchResultsViewModel.getHandlePopupAction();
                final Context context2 = context;
                handlePopupAction.subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.searchresults.view.LXSearchResultsWidget$viewModel$2$5
                    @Override // zs3.InterfaceC88517g
                    public final void accept(ActivityMessagingCard.ClickAction clickAction) {
                        ActivityPopupClickAction activityPopupClickAction = clickAction.getActivityPopupClickAction();
                        String text = activityPopupClickAction != null ? activityPopupClickAction.getText() : null;
                        ActivityPopupClickAction activityPopupClickAction2 = clickAction.getActivityPopupClickAction();
                        lXSearchResultsViewModel.getLxDependencySource().getNavigator().openDetailsDialog(context2, activityPopupClickAction2 != null ? activityPopupClickAction2.getTitle() : null, text);
                    }
                });
                C78332b<Boolean> showLoaderSubject = this.this$0.getAdapter().getViewModel().getShowLoaderSubject();
                final LXSearchResultsWidget lXSearchResultsWidget4 = this.this$0;
                showLoaderSubject.subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.searchresults.view.LXSearchResultsWidget$viewModel$2$6
                    @Override // zs3.InterfaceC88517g
                    public final void accept(Boolean bool) {
                        lXSearchResultsWidget4.getSearchLoader().setTranslationY(-(lXSearchResultsWidget4.getSortFilterWithMapButton().getVisibility() == 0 ? lXSearchResultsWidget4.getSortFilterWithMapButton() : lXSearchResultsWidget4.getFloatingPill()).getHeight());
                        lXSearchResultsWidget4.getSearchLoader().setVisibility(bool.booleanValue() ? 0 : 8);
                    }
                });
                C78332b<TripsViewData> showSnackbarSubject = this.this$0.getAdapter().getViewModel().getShowSnackbarSubject();
                final LXSearchResultsWidget lXSearchResultsWidget5 = this.this$0;
                showSnackbarSubject.subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.searchresults.view.LXSearchResultsWidget$viewModel$2$7
                    @Override // zs3.InterfaceC88517g
                    public final void accept(TripsViewData tripsViewData) {
                        TripsViewDataHandler tripsViewDataHandler = lXSearchResultsViewModel.getTripsViewDataHandler();
                        View rootView = lXSearchResultsWidget5.getRootView();
                        Intrinsics.m123812g(rootView);
                        Intrinsics.m123812g(tripsViewData);
                        tripsViewDataHandler.handle(rootView, lXSearchResultsWidget5.getSortFilterWithMapButton().getVisibility() == 0 ? lXSearchResultsWidget5.getSortFilterWithMapButton() : lXSearchResultsWidget5.getFloatingPill(), tripsViewData);
                    }
                });
                final Context context3 = context;
                if (context3 instanceof InterfaceC4149x) {
                    navigateToTrips.m18669j((InterfaceC4149x) context3, new InterfaceC4106k0() { // from class: com.expedia.lx.searchresults.view.LXSearchResultsWidget$viewModel_delegate$lambda$2$$inlined$observeEvent$1
                        @Override // androidx.view.InterfaceC4106k0
                        public final void onChanged(Event<? extends T> event) {
                            Intrinsics.checkNotNullParameter(event, "event");
                            T contentIfNotHandled = event.getContentIfNotHandled();
                            if (contentIfNotHandled != null) {
                                TripsAction tripsAction = (TripsAction) contentIfNotHandled;
                                if (context3 instanceof Activity) {
                                    lXSearchResultsViewModel.getTripsNavUtils().launchTripsInModalScreen((Activity) context3, tripsAction);
                                }
                            }
                        }
                    });
                }
                this.this$0.setupRecyclerView();
            }
        };
        this.endlessScrollListener = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.lx.searchresults.view.i
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LXSearchResultsWidget.endlessScrollListener_delegate$lambda$3(this.f53363d);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LXResultsRecyclerAdapter adapter_delegate$lambda$0() {
        return new LXResultsRecyclerAdapter();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void addQualtricsProperties() {
        Context context = getContext();
        if (context != null) {
            QualtricsSurvey qualtricsSurvey = getQualtricsSurvey();
            Pair pair = new Pair(QualtricsProperty.SURVEY.getKey(), C41405k.m130405H(LXQualtricsConstants.VALUE_SURVEY, "{brand}", getBuildConfigProvider().getFlavor(), true));
            Pair pair2 = new Pair(QualtricsProperty.VIEW.getKey(), LXQualtricsConstants.VALUE_VIEW);
            Pair pair3 = new Pair(QualtricsProperty.APP.getKey(), getBuildConfigProvider().getFlavor());
            String key = QualtricsProperty.LOYALTY.getKey();
            String loyaltyTierApiValue = getUserState().getLoyaltyTierApiValue();
            if (loyaltyTierApiValue == null) {
                loyaltyTierApiValue = "";
            }
            qualtricsSurvey.addQualtricsProperties(context, C41063f.m123530q(pair, pair2, pair3, new Pair(key, loyaltyTierApiValue)));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r1v0, types: [com.expedia.lx.searchresults.view.LXSearchResultsWidget$endlessScrollListener$2$1] */
    public static final LXSearchResultsWidget$endlessScrollListener$2$1 endlessScrollListener_delegate$lambda$3(final LXSearchResultsWidget lXSearchResultsWidget) {
        final RecyclerView.AbstractC4678p layoutManager = lXSearchResultsWidget.getRecyclerView().getLayoutManager();
        return new AbstractC7552q(layoutManager) { // from class: com.expedia.lx.searchresults.view.LXSearchResultsWidget$endlessScrollListener$2$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super((LinearLayoutManager) layoutManager, 0, 2, null);
                Intrinsics.m123813h(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
            }

            @Override // kotlin.AbstractC7552q
            public int getTotalPages() {
                int pageNumber = this.this$0.getViewModel().getPageNumber();
                if (pageNumber == -1) {
                    return Constants.LX_LAST_PAGE_INDEX;
                }
                if (pageNumber == 0) {
                    return 50;
                }
                LXSearchResultsViewModel viewModel = this.this$0.getViewModel();
                int pageNumber2 = viewModel.getPageNumber();
                viewModel.setPageNumber(pageNumber2 + 1);
                return pageNumber2;
            }

            @Override // kotlin.AbstractC7552q
            public void onLoadMore(int page, int totalItemsCount, RecyclerView view) {
                if (getAdditionalItemsAddedCount() != 10000) {
                    this.this$0.getAdapter().getViewModel().getShouldLoadNextPageStream().onNext(Integer.valueOf(page));
                }
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LXResultsRecyclerAdapter getAdapter() {
        return (LXResultsRecyclerAdapter) this.adapter.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final FilterButtonWithCountWidget getFloatingPill() {
        return (FilterButtonWithCountWidget) this.floatingPill.getValue(this, $$delegatedProperties[2]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final RecyclerView getRecyclerView() {
        return (RecyclerView) this.recyclerView.getValue(this, $$delegatedProperties[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final UDSFloatingLoader getSearchLoader() {
        return (UDSFloatingLoader) this.searchLoader.getValue(this, $$delegatedProperties[1]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ComposeView getSortFilterWithMapButton() {
        return (ComposeView) this.sortFilterWithMapButton.getValue(this, $$delegatedProperties[3]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ComposeView getSrpGridView() {
        return (ComposeView) this.srpGridView.getValue(this, $$delegatedProperties[4]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void launchTrips() {
        Object context = getContext();
        InterfaceC4149x interfaceC4149x = context instanceof InterfaceC4149x ? (InterfaceC4149x) context : null;
        if (interfaceC4149x != null) {
            getViewModel().getTripsNavigationEventProducer().getNavigateToTrips().m18669j(interfaceC4149x, new InterfaceC4106k0() { // from class: com.expedia.lx.searchresults.view.LXSearchResultsWidget$launchTrips$lambda$7$$inlined$observeEvent$1
                @Override // androidx.view.InterfaceC4106k0
                public final void onChanged(Event<? extends T> event) {
                    Intrinsics.checkNotNullParameter(event, "event");
                    T contentIfNotHandled = event.getContentIfNotHandled();
                    if (contentIfNotHandled != null) {
                        TripsAction tripsAction = (TripsAction) contentIfNotHandled;
                        Context context2 = this.this$0.getContext();
                        Activity activity = context2 instanceof Activity ? (Activity) context2 : null;
                        if (activity != null) {
                            this.this$0.getViewModel().getTripsNavUtils().launchTripsInModalScreen(activity, tripsAction);
                        }
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void navigateToDeepLink(String link) {
        LXNavigator navigator = getViewModel().getLxDependencySource().getNavigator();
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        navigator.startActivityFromDeepLink(context, link);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setupRecyclerView() {
        getRecyclerView().addItemDecoration(new RecyclerDividerDecoration(getContext(), 0, 0, 0, 0, 0, (int) getResources().getDimension(C10637Ui.obtainThemeResID(getContext(), C16007R.attr.skin_lxResultsBottomPadding)), false));
        getRecyclerView().setHasFixedSize(true);
        getRecyclerView().setItemAnimator(null);
        getRecyclerView().addOnScrollListener(getEndlessScrollListener());
        getRecyclerView().setAdapter(getAdapter());
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"CheckResult"})
    public final void showCompactSrpGridView() {
        getViewModel().getLxSearchParamsStream().subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.searchresults.view.LXSearchResultsWidget.showCompactSrpGridView.1
            @Override // zs3.InterfaceC88517g
            public final void accept(final LxSearchParams lxSearchParams) {
                LXSearchResultsWidget.this.getViewModel().updateOneKeyState();
                LXSearchResultsWidget.this.getSrpGridView().disposeComposition();
                ComposeView srpGridView = LXSearchResultsWidget.this.getSrpGridView();
                final LXSearchResultsWidget lXSearchResultsWidget = LXSearchResultsWidget.this;
                srpGridView.setContent(C76975c.m241306c(-1017270247, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.lx.searchresults.view.LXSearchResultsWidget.showCompactSrpGridView.1.1
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                        invoke(interfaceC3048a, num.intValue());
                        return Unit.f159932a;
                    }

                    public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
                        if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                            interfaceC3048a.mo12256p();
                            return;
                        }
                        if (C3049b.m12463J()) {
                            C3049b.m12472S(-1017270247, i14, -1, "com.expedia.lx.searchresults.view.LXSearchResultsWidget.showCompactSrpGridView.<anonymous>.<anonymous> (LXSearchResultsWidget.kt:191)");
                        }
                        final LxSearchParams lxSearchParams2 = lxSearchParams;
                        final LXSearchResultsWidget lXSearchResultsWidget2 = lXSearchResultsWidget;
                        C21575f.m63402a(0, 0, C76975c.m241308e(-497351900, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.lx.searchresults.view.LXSearchResultsWidget.showCompactSrpGridView.1.1.1

                            /* compiled from: LXSearchResultsWidget.kt */
                            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                            @SourceDebugExtension
                            /* renamed from: com.expedia.lx.searchresults.view.LXSearchResultsWidget$showCompactSrpGridView$1$1$1$1, reason: invalid class name and collision with other inner class name */
                            public static final class C895231 implements Function2<InterfaceC3048a, Integer, Unit> {
                                final /* synthetic */ LxSearchParams $lxSearchParams;
                                final /* synthetic */ LXSearchResultsWidget this$0;

                                public C895231(LxSearchParams lxSearchParams, LXSearchResultsWidget lXSearchResultsWidget) {
                                    this.$lxSearchParams = lxSearchParams;
                                    this.this$0 = lXSearchResultsWidget;
                                }

                                /* JADX INFO: Access modifiers changed from: private */
                                public static final Unit invoke$lambda$3$lambda$2(LXSearchResultsWidget lXSearchResultsWidget, LxSearchParams lxSearchParams, AbstractC30192a compactCardInteraction) {
                                    String webUrl;
                                    AbstractC35842d resource;
                                    String value;
                                    Uri uri;
                                    float f14;
                                    Intrinsics.checkNotNullParameter(compactCardInteraction, "compactCardInteraction");
                                    if (compactCardInteraction instanceof AbstractC30192a.g) {
                                        UDSFloatingLoader searchLoader = lXSearchResultsWidget.getSearchLoader();
                                        AbstractC30192a.g gVar = (AbstractC30192a.g) compactCardInteraction;
                                        boolean isLoading = gVar.getIsLoading();
                                        if (isLoading) {
                                            f14 = -lXSearchResultsWidget.getFloatingPill().getHeight();
                                        } else {
                                            if (isLoading) {
                                                throw new NoWhenBranchMatchedException();
                                            }
                                            f14 = 0.0f;
                                        }
                                        searchLoader.setTranslationY(f14);
                                        lXSearchResultsWidget.getSearchLoader().setVisibility(gVar.getIsLoading() ? 0 : 8);
                                    } else if (compactCardInteraction instanceof AbstractC30192a.h) {
                                        lXSearchResultsWidget.getViewModel().getTripsViewDataHandler().handle(lXSearchResultsWidget, null, ((AbstractC30192a.h) compactCardInteraction).getTripsViewData());
                                        lXSearchResultsWidget.launchTrips();
                                    } else if (compactCardInteraction instanceof AbstractC30192a.a) {
                                        InterfaceC35840b buttonAction = ((AbstractC30192a.a) compactCardInteraction).getButtonAction();
                                        if (buttonAction != null && (resource = buttonAction.getResource()) != null && (value = resource.getValue()) != null && (uri = Uri.parse(value)) != null) {
                                            lXSearchResultsWidget.navigateToDeepLink(String.valueOf(uri.getPath()));
                                        }
                                    } else if (compactCardInteraction instanceof AbstractC30192a.d) {
                                        String value2 = ((AbstractC30192a.d) compactCardInteraction).getLinkAction().getResource().getValue();
                                        if (StringsKt.m130301U(value2, "/signin", false, 2, null) || StringsKt.m130301U(value2, "/login", false, 2, null)) {
                                            lXSearchResultsWidget.navigateToDeepLink(value2);
                                        }
                                    } else if (compactCardInteraction instanceof AbstractC30192a.i) {
                                        lXSearchResultsWidget.getViewModel().getLxResultsRecyclerAdapterViewModel().getOneKeySwpChanged().onNext(Unit.f159932a);
                                    } else if (compactCardInteraction instanceof AbstractC30192a.b) {
                                        LXCompactCardViewModel lxCompactCardViewModel = lXSearchResultsWidget.getViewModel().getLxCompactCardViewModel();
                                        String activityId = ((AbstractC30192a.b) compactCardInteraction).getActivityId();
                                        Intrinsics.m123812g(lxSearchParams);
                                        lxCompactCardViewModel.performCompactCardClick$lx_release(activityId, lxSearchParams, lXSearchResultsWidget.getViewModel().getShowInfositeStream());
                                    } else if (compactCardInteraction instanceof AbstractC30192a.f) {
                                        lXSearchResultsWidget.getViewModel().getLxResultsRecyclerAdapterViewModel().getHeaderViewHolderViewModel().getSwpToggleStream().onNext(Unit.f159932a);
                                    } else if (compactCardInteraction instanceof AbstractC30192a.c) {
                                        lXSearchResultsWidget.getViewModel().compactCardClearFilter(((AbstractC30192a.c) compactCardInteraction).getClearFilter());
                                    } else if ((compactCardInteraction instanceof AbstractC30192a.e) && (webUrl = ((AbstractC30192a.e) compactCardInteraction).getWebUrl()) != null) {
                                        lXSearchResultsWidget.navigateToDeepLink(webUrl);
                                        ChromeTabsHelper chromeTabsHelper = new ChromeTabsHelper(webUrl);
                                        Context context = lXSearchResultsWidget.getContext();
                                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                                        chromeTabsHelper.showInfoInChromeTab(context);
                                    }
                                    return Unit.f159932a;
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                                    invoke(interfaceC3048a, num.intValue());
                                    return Unit.f159932a;
                                }

                                public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
                                    if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                                        interfaceC3048a.mo12256p();
                                        return;
                                    }
                                    if (C3049b.m12463J()) {
                                        C3049b.m12472S(-836574516, i14, -1, "com.expedia.lx.searchresults.view.LXSearchResultsWidget.showCompactSrpGridView.<anonymous>.<anonymous>.<anonymous>.<anonymous> (LXSearchResultsWidget.kt:193)");
                                    }
                                    C32224p0 c32224p0 = new C32224p0(new C27351k(new C22119d(((InterfaceC59117a.a) interfaceC3048a.mo12231e(C66903q.m209711J())).create().mo184982c(), new C24952a())));
                                    ActivitySearchFiltersInput activitySearchFiltersInput = new ActivitySearchFiltersInput(null, null, null, null, null, AbstractC46506w0.INSTANCE.m146518b(this.$lxSearchParams.getSelections()), 31, null);
                                    ArrayList arrayList = new ArrayList();
                                    arrayList.add(EnumC49377n4.f196165h);
                                    if (this.$lxSearchParams.getShopWithPoints()) {
                                        arrayList.add(EnumC49377n4.f196170m);
                                    }
                                    PaginationInput paginationInput = new PaginationInput(new AbstractC46506w0.Present(50), new AbstractC46506w0.Present(Integer.valueOf(this.$lxSearchParams.getStartIndex())));
                                    ActivityDateRangeInput activityDateRangeInput = new ActivityDateRangeInput(LocalDateGraphQLExtensionKt.toDateInput(this.$lxSearchParams.getActivityEndDate()), LocalDateGraphQLExtensionKt.toDateInput(this.$lxSearchParams.getActivityStartDate()));
                                    ActivityDestinationInput activityDestinationInput = this.$lxSearchParams.getActivityDestinationInput();
                                    List listM123530q = C41063f.m123530q(EnumC50603t1.f201208v, EnumC50603t1.f201193g);
                                    List listM123518e = C41062e.m123518e(EnumC50008q4.f198168l);
                                    interfaceC3048a.mo12271u(181778042);
                                    InterfaceC53426d3 interfaceC53426d3M167615b = this.this$0.getViewModel().getIsOneKeySRPEnabled() ? C53493s2.m167615b(this.this$0.getViewModel().getOneKeyState(), null, interfaceC3048a, 0, 1) : null;
                                    interfaceC3048a.mo12262r();
                                    interfaceC3048a.mo12271u(181630392);
                                    boolean zMo12203Q = interfaceC3048a.mo12203Q(this.this$0) | interfaceC3048a.mo12203Q(this.$lxSearchParams);
                                    final LXSearchResultsWidget lXSearchResultsWidget = this.this$0;
                                    final LxSearchParams lxSearchParams = this.$lxSearchParams;
                                    Object objMo12199O = interfaceC3048a.mo12199O();
                                    if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                                        objMo12199O = new Function1() { // from class: com.expedia.lx.searchresults.view.j
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj) {
                                                return LXSearchResultsWidget.C162901.AnonymousClass1.C895221.C895231.invoke$lambda$3$lambda$2(lXSearchResultsWidget, lxSearchParams, (AbstractC30192a) obj);
                                            }
                                        };
                                        interfaceC3048a.mo12187I(objMo12199O);
                                    }
                                    interfaceC3048a.mo12262r();
                                    C32228s.m95464o(new LXSearchResultDataHelper(activityDateRangeInput, activitySearchFiltersInput, paginationInput, activityDestinationInput, null, arrayList, listM123530q, listM123518e, (Function1) objMo12199O, interfaceC53426d3M167615b), c32224p0, null, interfaceC3048a, (C32224p0.f121145f << 3) | LXSearchResultDataHelper.f100575k, 4);
                                    if (C3049b.m12463J()) {
                                        C3049b.m12471R();
                                    }
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a2, Integer num) {
                                invoke(interfaceC3048a2, num.intValue());
                                return Unit.f159932a;
                            }

                            public final void invoke(InterfaceC3048a interfaceC3048a2, int i15) {
                                if ((i15 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                                    interfaceC3048a2.mo12256p();
                                    return;
                                }
                                if (C3049b.m12463J()) {
                                    C3049b.m12472S(-497351900, i15, -1, "com.expedia.lx.searchresults.view.LXSearchResultsWidget.showCompactSrpGridView.<anonymous>.<anonymous>.<anonymous> (LXSearchResultsWidget.kt:192)");
                                }
                                C33416e.f126056a.m99020b(C76975c.m241308e(-836574516, true, new C895231(lxSearchParams2, lXSearchResultsWidget2), interfaceC3048a2, 54), interfaceC3048a2, (C33416e.f126058c << 3) | 6);
                                if (C3049b.m12463J()) {
                                    C3049b.m12471R();
                                }
                            }
                        }, interfaceC3048a, 54), interfaceC3048a, 384, 3);
                        if (C3049b.m12463J()) {
                            C3049b.m12471R();
                        }
                    }
                }));
            }
        });
    }

    @NotNull
    public final BuildConfigProvider getBuildConfigProvider() {
        BuildConfigProvider buildConfigProvider = this.buildConfigProvider;
        if (buildConfigProvider != null) {
            return buildConfigProvider;
        }
        Intrinsics.m123828w("buildConfigProvider");
        return null;
    }

    @NotNull
    public final AbstractC7552q getEndlessScrollListener() {
        return (AbstractC7552q) this.endlessScrollListener.getValue();
    }

    @NotNull
    public final QualtricsSurvey getQualtricsSurvey() {
        QualtricsSurvey qualtricsSurvey = this.qualtricsSurvey;
        if (qualtricsSurvey != null) {
            return qualtricsSurvey;
        }
        Intrinsics.m123828w("qualtricsSurvey");
        return null;
    }

    @NotNull
    public final UserState getUserState() {
        UserState userState = this.userState;
        if (userState != null) {
            return userState;
        }
        Intrinsics.m123828w("userState");
        return null;
    }

    @NotNull
    public final LXSearchResultsViewModel getViewModel() {
        return (LXSearchResultsViewModel) this.viewModel.getValue(this, $$delegatedProperties[5]);
    }

    public final void setBuildConfigProvider(@NotNull BuildConfigProvider buildConfigProvider) {
        Intrinsics.checkNotNullParameter(buildConfigProvider, "<set-?>");
        this.buildConfigProvider = buildConfigProvider;
    }

    public final void setQualtricsSurvey(@NotNull QualtricsSurvey qualtricsSurvey) {
        Intrinsics.checkNotNullParameter(qualtricsSurvey, "<set-?>");
        this.qualtricsSurvey = qualtricsSurvey;
    }

    public final void setUserState(@NotNull UserState userState) {
        Intrinsics.checkNotNullParameter(userState, "<set-?>");
        this.userState = userState;
    }

    public final void setViewModel(@NotNull LXSearchResultsViewModel lXSearchResultsViewModel) {
        Intrinsics.checkNotNullParameter(lXSearchResultsViewModel, "<set-?>");
        this.viewModel.setValue(this, $$delegatedProperties[5], lXSearchResultsViewModel);
    }

    public static /* synthetic */ void getEndlessScrollListener$annotations() {
    }
}
