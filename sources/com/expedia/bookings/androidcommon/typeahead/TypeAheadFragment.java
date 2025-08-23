package com.expedia.bookings.androidcommon.typeahead;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.AbstractC4020m0;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.search.suggestion.SearchSuggestionPresenter;
import com.expedia.bookings.androidcommon.utils.C10637Ui;
import com.expedia.bookings.utils.KotterKnifeKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;

/* compiled from: TypeAheadFragment.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016J\u001a\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00112\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016J\b\u0010\u001b\u001a\u00020\u0019H\u0002J\b\u0010\u001c\u001a\u00020\u0019H\u0002J\b\u0010\u001d\u001a\u00020\u0019H\u0016R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001e\u0010\n\u001a\u00020\u000b8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u001f"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/typeahead/TypeAheadFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "searchSuggestionPresenter", "Lcom/expedia/bookings/androidcommon/search/suggestion/SearchSuggestionPresenter;", "getSearchSuggestionPresenter", "()Lcom/expedia/bookings/androidcommon/search/suggestion/SearchSuggestionPresenter;", "searchSuggestionPresenter$delegate", "Lkotlin/properties/ReadOnlyProperty;", "viewModel", "Lcom/expedia/bookings/androidcommon/typeahead/TypeAheadFragmentViewModel;", "getViewModel", "()Lcom/expedia/bookings/androidcommon/typeahead/TypeAheadFragmentViewModel;", "setViewModel", "(Lcom/expedia/bookings/androidcommon/typeahead/TypeAheadFragmentViewModel;)V", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "removeSuggestionStatusBar", "closeFragment", "onDestroy", "Companion", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class TypeAheadFragment extends Fragment {

    @NotNull
    public static final String HINT = "HINT";

    /* renamed from: searchSuggestionPresenter$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty searchSuggestionPresenter = KotterKnifeKt.bindView(this, C10001R.id.search_suggestion_presenter);
    public TypeAheadFragmentViewModel viewModel;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(TypeAheadFragment.class, "searchSuggestionPresenter", "getSearchSuggestionPresenter()Lcom/expedia/bookings/androidcommon/search/suggestion/SearchSuggestionPresenter;", 0))};
    public static final int $stable = 8;

    /* JADX INFO: Access modifiers changed from: private */
    public final void closeFragment() {
        C10637Ui.hideKeyboard(requireActivity());
        FragmentManager parentFragmentManager = getParentFragmentManager();
        Intrinsics.checkNotNullExpressionValue(parentFragmentManager, "getParentFragmentManager(...)");
        AbstractC4020m0 abstractC4020m0M18184r = parentFragmentManager.m18184r();
        Intrinsics.checkNotNullExpressionValue(abstractC4020m0M18184r, "beginTransaction()");
        abstractC4020m0M18184r.mo18257q(this);
        abstractC4020m0M18184r.mo18250i();
    }

    private final SearchSuggestionPresenter getSearchSuggestionPresenter() {
        return (SearchSuggestionPresenter) this.searchSuggestionPresenter.getValue(this, $$delegatedProperties[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$1(TypeAheadFragment typeAheadFragment) {
        typeAheadFragment.closeFragment();
        return Unit.f159932a;
    }

    private final void removeSuggestionStatusBar() {
        ViewGroup.LayoutParams layoutParams = getSearchSuggestionPresenter().getToolBarView().getLayoutParams();
        Intrinsics.m123813h(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = 0;
        getSearchSuggestionPresenter().removeView(getSearchSuggestionPresenter().findViewById(C10001R.id.expedia_fake_status_bar));
    }

    @NotNull
    public final TypeAheadFragmentViewModel getViewModel() {
        TypeAheadFragmentViewModel typeAheadFragmentViewModel = this.viewModel;
        if (typeAheadFragmentViewModel != null) {
            return typeAheadFragmentViewModel;
        }
        Intrinsics.m123828w("viewModel");
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(@NotNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(C10001R.layout.destination_search_activity, container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        getViewModel().onDestroy();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, Bundle savedInstanceState) {
        String string;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        getSearchSuggestionPresenter().setVisibility(0);
        getSearchSuggestionPresenter().setSuggestionAdapter(getViewModel().getAdapter());
        Bundle arguments = getArguments();
        if (arguments != null && (string = arguments.getString(HINT)) != null) {
            getSearchSuggestionPresenter().getSearchLocationEditText().setQueryHint(string);
        }
        removeSuggestionStatusBar();
        getViewModel().setSubmitCompletion(new Function0() { // from class: com.expedia.bookings.androidcommon.typeahead.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TypeAheadFragment.onViewCreated$lambda$1(this.f48069d);
            }
        });
        getSearchSuggestionPresenter().setOnBackPressListener(new View.OnClickListener() { // from class: com.expedia.bookings.androidcommon.typeahead.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f48070d.closeFragment();
            }
        });
    }

    public final void setViewModel(@NotNull TypeAheadFragmentViewModel typeAheadFragmentViewModel) {
        Intrinsics.checkNotNullParameter(typeAheadFragmentViewModel, "<set-?>");
        this.viewModel = typeAheadFragmentViewModel;
    }
}
