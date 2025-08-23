package com.expedia.shopping.flights.search.multiDestSearch;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.SearchView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.expedia.android.design.component.UDSToolbar;
import com.expedia.bookings.C9869R;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.recycler.RecyclerDividerDecoration;
import com.expedia.bookings.androidcommon.search.suggestion.adapter.BaseSuggestionAdapter;
import com.expedia.bookings.androidcommon.utils.AccessibilityDelegateProvider;
import com.expedia.bookings.androidcommon.utils.C10637Ui;
import com.expedia.bookings.androidcommon.utils.FontProviderImpl;
import com.expedia.bookings.androidcommon.utils.FragmentBackPress;
import com.expedia.bookings.androidcommon.utils.suggestion.SearchSuggestion;
import com.expedia.bookings.androidcommon.utils.suggestion.SearchViewStyler;
import com.expedia.bookings.databinding.MultiDestSearchSuggestionBinding;
import com.expedia.bookings.utils.graphics.ArrowXDrawable;
import com.expedia.bookings.utils.graphics.ArrowXDrawableUtil;
import com.expedia.flights.search.FlightMultiDestSearchMapper;
import com.expedia.shopping.flights.search.p146vm.SuggestionFragmentViewModel;
import com.expedia.util.NotNullObservableProperty;
import kotlin.C33736j;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import p005a3.C0149a;
import vt3.C78332b;
import zs3.InterfaceC88517g;

/* compiled from: SuggestionFragment.kt */
@Metadata(m122959d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0017\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u0004J\u000f\u0010\u000b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000b\u0010\u0004J\u000f\u0010\f\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\f\u0010\u0004J\u000f\u0010\r\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\r\u0010\u0004J\u0017\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J-\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001e\u0010\u0004J\u000f\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b \u0010!R\"\u0010#\u001a\u00020\"8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\"\u0010*\u001a\u00020)8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\"\u00101\u001a\u0002008\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\"\u0010\u000f\u001a\u00020\u000e8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u000f\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010\u0011R\u001b\u0010@\u001a\u00020;8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?R\u001b\u0010F\u001a\u00020A8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bB\u0010C\u001a\u0004\bD\u0010ER+\u0010O\u001a\u00020G2\u0006\u0010H\u001a\u00020G8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bI\u0010J\u001a\u0004\bK\u0010L\"\u0004\bM\u0010NR\u0018\u0010Q\u001a\u0004\u0018\u00010P8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010RR\u0014\u0010U\u001a\u00020P8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bS\u0010T¨\u0006V"}, m122960d2 = {"Lcom/expedia/shopping/flights/search/multiDestSearch/SuggestionFragment;", "Landroidx/fragment/app/Fragment;", "Lcom/expedia/bookings/androidcommon/utils/FragmentBackPress;", "<init>", "()V", "Lcom/expedia/bookings/androidcommon/utils/suggestion/SearchSuggestion;", "suggestion", "", "updateMultiDestMapper", "(Lcom/expedia/bookings/androidcommon/utils/suggestion/SearchSuggestion;)V", "setupSuggestionRecyclerView", "setStylerToEditSearchLocation", "toolbarSetup", "clearAllSuggestions", "Lcom/expedia/android/design/component/UDSToolbar;", "toolbar", "setToolBarMarginTop", "(Lcom/expedia/android/design/component/UDSToolbar;)V", "", "getStatusBarHeight", "()I", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onDestroyView", "", "onBackPressed", "()Z", "Landroidx/recyclerview/widget/RecyclerView;", "suggestionRecyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "getSuggestionRecyclerView", "()Landroidx/recyclerview/widget/RecyclerView;", "setSuggestionRecyclerView", "(Landroidx/recyclerview/widget/RecyclerView;)V", "Lcom/expedia/shopping/flights/search/vm/SuggestionFragmentViewModel;", "suggestionFragmentViewModel", "Lcom/expedia/shopping/flights/search/vm/SuggestionFragmentViewModel;", "getSuggestionFragmentViewModel", "()Lcom/expedia/shopping/flights/search/vm/SuggestionFragmentViewModel;", "setSuggestionFragmentViewModel", "(Lcom/expedia/shopping/flights/search/vm/SuggestionFragmentViewModel;)V", "Landroidx/appcompat/widget/SearchView;", "searchLocationEditText", "Landroidx/appcompat/widget/SearchView;", "getSearchLocationEditText", "()Landroidx/appcompat/widget/SearchView;", "setSearchLocationEditText", "(Landroidx/appcompat/widget/SearchView;)V", "Lcom/expedia/android/design/component/UDSToolbar;", "getToolbar", "()Lcom/expedia/android/design/component/UDSToolbar;", "setToolbar", "Lcom/expedia/shopping/flights/search/multiDestSearch/SuggestionFragmentArgs;", "args$delegate", "Li7/j;", "getArgs", "()Lcom/expedia/shopping/flights/search/multiDestSearch/SuggestionFragmentArgs;", "args", "Lcom/expedia/bookings/utils/graphics/ArrowXDrawable;", "navIcon$delegate", "Lkotlin/Lazy;", "getNavIcon", "()Lcom/expedia/bookings/utils/graphics/ArrowXDrawable;", "navIcon", "Lcom/expedia/bookings/androidcommon/search/suggestion/adapter/BaseSuggestionAdapter;", "<set-?>", "suggestionAdapter$delegate", "Lkotlin/properties/ReadWriteProperty;", "getSuggestionAdapter", "()Lcom/expedia/bookings/androidcommon/search/suggestion/adapter/BaseSuggestionAdapter;", "setSuggestionAdapter", "(Lcom/expedia/bookings/androidcommon/search/suggestion/adapter/BaseSuggestionAdapter;)V", "suggestionAdapter", "Lcom/expedia/bookings/databinding/MultiDestSearchSuggestionBinding;", "_binding", "Lcom/expedia/bookings/databinding/MultiDestSearchSuggestionBinding;", "getBinding", "()Lcom/expedia/bookings/databinding/MultiDestSearchSuggestionBinding;", "binding", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public class SuggestionFragment extends Fragment implements FragmentBackPress {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123844h(new MutablePropertyReference1Impl(SuggestionFragment.class, "suggestionAdapter", "getSuggestionAdapter()Lcom/expedia/bookings/androidcommon/search/suggestion/adapter/BaseSuggestionAdapter;", 0))};
    public static final int $stable = 8;
    private MultiDestSearchSuggestionBinding _binding;
    public SearchView searchLocationEditText;
    public SuggestionFragmentViewModel suggestionFragmentViewModel;
    public RecyclerView suggestionRecyclerView;
    public UDSToolbar toolbar;

    /* renamed from: args$delegate, reason: from kotlin metadata */
    @NotNull
    private final C33736j args = new C33736j(Reflection.m123839c(SuggestionFragmentArgs.class), new Function0<Bundle>() { // from class: com.expedia.shopping.flights.search.multiDestSearch.SuggestionFragment$special$$inlined$navArgs$1
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final Bundle invoke() {
            Bundle arguments = this.getArguments();
            if (arguments != null) {
                return arguments;
            }
            throw new IllegalStateException("Fragment " + this + " has null arguments");
        }
    });

    /* renamed from: navIcon$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy navIcon = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.shopping.flights.search.multiDestSearch.c
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SuggestionFragment.navIcon_delegate$lambda$0(this.f55022d);
        }
    });

    /* renamed from: suggestionAdapter$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadWriteProperty suggestionAdapter = new NotNullObservableProperty<BaseSuggestionAdapter>() { // from class: com.expedia.shopping.flights.search.multiDestSearch.SuggestionFragment$special$$inlined$notNullAndObservable$1
        @Override // com.expedia.util.NotNullObservableProperty
        public void afterChange(BaseSuggestionAdapter newValue) {
            Intrinsics.checkNotNullParameter(newValue, "newValue");
            BaseSuggestionAdapter baseSuggestionAdapter = newValue;
            SearchView searchLocationEditText = this.this$0.getSearchLocationEditText();
            final SuggestionFragment suggestionFragment = this.this$0;
            searchLocationEditText.setOnQueryTextListener(new SearchView.InterfaceC1662m() { // from class: com.expedia.shopping.flights.search.multiDestSearch.SuggestionFragment$suggestionAdapter$2$1
                @Override // androidx.appcompat.widget.SearchView.InterfaceC1662m
                public boolean onQueryTextChange(String query) {
                    Intrinsics.checkNotNullParameter(query, "query");
                    suggestionFragment.getSuggestionAdapter().getViewModel().getQueryObserver().onNext(query);
                    return false;
                }

                @Override // androidx.appcompat.widget.SearchView.InterfaceC1662m
                public boolean onQueryTextSubmit(String query) {
                    return false;
                }
            });
            this.this$0.getSuggestionRecyclerView().setAdapter(baseSuggestionAdapter);
            C78332b<SearchSuggestion> suggestionSelectedSubject = baseSuggestionAdapter.getViewModel().getSuggestionSelectedSubject();
            final SuggestionFragment suggestionFragment2 = this.this$0;
            suggestionSelectedSubject.subscribe(new InterfaceC88517g() { // from class: com.expedia.shopping.flights.search.multiDestSearch.SuggestionFragment$suggestionAdapter$2$2
                @Override // zs3.InterfaceC88517g
                public final void accept(SearchSuggestion searchSuggestion) {
                    SuggestionFragment suggestionFragment3 = suggestionFragment2;
                    Intrinsics.m123812g(searchSuggestion);
                    suggestionFragment3.updateMultiDestMapper(searchSuggestion);
                    suggestionFragment2.onBackPressed();
                }
            });
            this.this$0.clearAllSuggestions();
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public final void clearAllSuggestions() {
        getSearchLocationEditText().m5537b0("", true);
    }

    private final MultiDestSearchSuggestionBinding getBinding() {
        MultiDestSearchSuggestionBinding multiDestSearchSuggestionBinding = this._binding;
        Intrinsics.m123812g(multiDestSearchSuggestionBinding);
        return multiDestSearchSuggestionBinding;
    }

    private final int getStatusBarHeight() {
        int identifier = requireContext().getResources().getIdentifier("status_bar_height", "dimen", "android");
        if (identifier > 0) {
            return requireContext().getResources().getDimensionPixelSize(identifier);
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ArrowXDrawable navIcon_delegate$lambda$0(SuggestionFragment suggestionFragment) {
        ArrowXDrawable navigationIconDrawable = ArrowXDrawableUtil.getNavigationIconDrawable(suggestionFragment.getContext(), ArrowXDrawableUtil.ArrowDrawableType.BACK);
        navigationIconDrawable.setColorFilter(new PorterDuffColorFilter(C0149a.getColor(suggestionFragment.requireContext(), C9869R.color.search_suggestion_v2), PorterDuff.Mode.SRC_IN));
        return navigationIconDrawable;
    }

    private final void setStylerToEditSearchLocation() {
        TextView.OnEditorActionListener onEditorActionListener = new TextView.OnEditorActionListener() { // from class: com.expedia.shopping.flights.search.multiDestSearch.a
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i14, KeyEvent keyEvent) {
                return SuggestionFragment.setStylerToEditSearchLocation$lambda$3(this.f55020a, textView, i14, keyEvent);
            }
        };
        int i14 = C9869R.color.search_suggestion_v2;
        SearchViewStyler.SearchViewStylerColors searchViewStylerColors = new SearchViewStyler.SearchViewStylerColors(i14, C9869R.color.search_suggestion_hint_v2, i14);
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        new SearchViewStyler(new FontProviderImpl(contextRequireContext), getSuggestionFragmentViewModel().getDependencySource().getFetchResources(), AccessibilityDelegateProvider.INSTANCE).styleSearchView(getSearchLocationEditText(), onEditorActionListener, searchViewStylerColors);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean setStylerToEditSearchLocation$lambda$3(SuggestionFragment suggestionFragment, TextView textView, int i14, KeyEvent keyEvent) {
        if (i14 != 3) {
            return false;
        }
        C10637Ui.hideKeyboard(suggestionFragment.getView());
        return true;
    }

    private final void setToolBarMarginTop(UDSToolbar toolbar) {
        ViewGroup.LayoutParams layoutParams = toolbar.getLayoutParams();
        Intrinsics.m123813h(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.topMargin = getStatusBarHeight();
        toolbar.setLayoutParams(marginLayoutParams);
    }

    private final void setupSuggestionRecyclerView() {
        setSuggestionRecyclerView(getBinding().suggestionList);
        getSuggestionRecyclerView().setLayoutManager(new LinearLayoutManager(getContext()));
        getSuggestionRecyclerView().addItemDecoration(new RecyclerDividerDecoration(getContext(), 0, 0, 0, 0, 0, (int) TypedValue.applyDimension(1, 25.0f, getResources().getDisplayMetrics()), false));
    }

    private final void toolbarSetup() {
        setToolbar(getBinding().searchSuggestionToolbar);
        setToolBarMarginTop(getToolbar());
        getToolbar().setNavIcon(getNavIcon());
        getToolbar().setOnScrollChangeElevationListener(getSuggestionRecyclerView());
        getToolbar().setNavigationContentDescription(C10001R.string.toolbar_back_to_search_cont_desc);
        getToolbar().setNavigationOnClickListener(new View.OnClickListener() { // from class: com.expedia.shopping.flights.search.multiDestSearch.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f55021d.onBackPressed();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateMultiDestMapper(SearchSuggestion suggestion) {
        FlightMultiDestSearchMapper multiDestSearchMapper = getSuggestionFragmentViewModel().getDependencySource().getMultiDestSearchMapper();
        if (getArgs().isOrigin()) {
            multiDestSearchMapper.getArrayOfOrigins()[getArgs().getPosition()] = suggestion.getSuggestionV4();
        } else {
            multiDestSearchMapper.getArrayOfDestinations()[getArgs().getPosition()] = suggestion.getSuggestionV4();
            if (getArgs().getPosition() < multiDestSearchMapper.getArrayOfOrigins().length - 1) {
                multiDestSearchMapper.getArrayOfOrigins()[getArgs().getPosition() + 1] = suggestion.getSuggestionV4();
                multiDestSearchMapper.getRefreshCards().onNext(new Pair<>(Integer.valueOf(getArgs().getPosition() + 1), Boolean.TRUE));
            }
        }
        multiDestSearchMapper.getRefreshCards().onNext(new Pair<>(Integer.valueOf(getArgs().getPosition()), Boolean.valueOf(getArgs().isOrigin())));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public SuggestionFragmentArgs getArgs() {
        return (SuggestionFragmentArgs) this.args.getValue();
    }

    @NotNull
    public final ArrowXDrawable getNavIcon() {
        Object value = this.navIcon.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ArrowXDrawable) value;
    }

    @NotNull
    public final SearchView getSearchLocationEditText() {
        SearchView searchView = this.searchLocationEditText;
        if (searchView != null) {
            return searchView;
        }
        Intrinsics.m123828w("searchLocationEditText");
        return null;
    }

    @NotNull
    public final BaseSuggestionAdapter getSuggestionAdapter() {
        return (BaseSuggestionAdapter) this.suggestionAdapter.getValue(this, $$delegatedProperties[0]);
    }

    @NotNull
    public final SuggestionFragmentViewModel getSuggestionFragmentViewModel() {
        SuggestionFragmentViewModel suggestionFragmentViewModel = this.suggestionFragmentViewModel;
        if (suggestionFragmentViewModel != null) {
            return suggestionFragmentViewModel;
        }
        Intrinsics.m123828w("suggestionFragmentViewModel");
        return null;
    }

    @NotNull
    public final RecyclerView getSuggestionRecyclerView() {
        RecyclerView recyclerView = this.suggestionRecyclerView;
        if (recyclerView != null) {
            return recyclerView;
        }
        Intrinsics.m123828w("suggestionRecyclerView");
        return null;
    }

    @NotNull
    public final UDSToolbar getToolbar() {
        UDSToolbar uDSToolbar = this.toolbar;
        if (uDSToolbar != null) {
            return uDSToolbar;
        }
        Intrinsics.m123828w("toolbar");
        return null;
    }

    @Override // com.expedia.bookings.androidcommon.utils.FragmentBackPress
    public boolean onBackPressed() {
        C10637Ui.hideKeyboard(getView());
        return !getSuggestionFragmentViewModel().getDependencySource().getNavHostFragment().findNavController(this).m100281d0();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(@NotNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this._binding = MultiDestSearchSuggestionBinding.inflate(inflater, container, false);
        setupSuggestionRecyclerView();
        setSearchLocationEditText(getBinding().toolbarSearchView);
        getSearchLocationEditText().setQueryHint(getSuggestionFragmentViewModel().getSearchBoxLabelText(getArgs().isOrigin()));
        setSuggestionAdapter(getSuggestionFragmentViewModel().getSearchSuggestionAdapter(getArgs().isOrigin()));
        toolbarSetup();
        setStylerToEditSearchLocation();
        return getBinding().getRoot();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this._binding = null;
    }

    public final void setSearchLocationEditText(@NotNull SearchView searchView) {
        Intrinsics.checkNotNullParameter(searchView, "<set-?>");
        this.searchLocationEditText = searchView;
    }

    public final void setSuggestionAdapter(@NotNull BaseSuggestionAdapter baseSuggestionAdapter) {
        Intrinsics.checkNotNullParameter(baseSuggestionAdapter, "<set-?>");
        this.suggestionAdapter.setValue(this, $$delegatedProperties[0], baseSuggestionAdapter);
    }

    public final void setSuggestionFragmentViewModel(@NotNull SuggestionFragmentViewModel suggestionFragmentViewModel) {
        Intrinsics.checkNotNullParameter(suggestionFragmentViewModel, "<set-?>");
        this.suggestionFragmentViewModel = suggestionFragmentViewModel;
    }

    public final void setSuggestionRecyclerView(@NotNull RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "<set-?>");
        this.suggestionRecyclerView = recyclerView;
    }

    public final void setToolbar(@NotNull UDSToolbar uDSToolbar) {
        Intrinsics.checkNotNullParameter(uDSToolbar, "<set-?>");
        this.toolbar = uDSToolbar;
    }
}
