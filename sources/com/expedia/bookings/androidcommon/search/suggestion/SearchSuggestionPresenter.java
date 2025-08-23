package com.expedia.bookings.androidcommon.search.suggestion;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.TextView;
import androidx.appcompat.widget.SearchView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.view.ComponentActivity;
import com.expedia.android.design.component.UDSToolbar;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.presenter.Presenter;
import com.expedia.bookings.androidcommon.recycler.RecyclerDividerDecoration;
import com.expedia.bookings.androidcommon.search.suggestion.adapter.BaseSuggestionAdapter;
import com.expedia.bookings.androidcommon.utils.AccessibilityDelegateProvider;
import com.expedia.bookings.androidcommon.utils.C10637Ui;
import com.expedia.bookings.androidcommon.utils.FontProviderImpl;
import com.expedia.bookings.androidcommon.utils.fetchresource.FetchResources;
import com.expedia.bookings.androidcommon.utils.suggestion.SearchSuggestion;
import com.expedia.bookings.androidcommon.utils.suggestion.SearchViewStyler;
import com.expedia.bookings.extensions.DisposableExtensionsKt;
import com.expedia.bookings.utils.KotterKnifeKt;
import com.expedia.bookings.utils.graphics.ArrowXDrawable;
import com.expedia.bookings.utils.graphics.ArrowXDrawableUtil;
import com.expedia.util.NotNullObservableProperty;
import com.expediagroup.egds.tokens.C18515R;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadOnlyProperty;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import p005a3.C0149a;
import vt3.C78332b;
import xs3.C83961b;
import xs3.InterfaceC83962c;
import zs3.InterfaceC88517g;

/* compiled from: SearchSuggestionPresenter.kt */
@Metadata(m122959d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\nJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\b¢\u0006\u0004\b\u000f\u0010\nJ\u0017\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0014\u0010\nJ\u000f\u0010\u0015\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0015\u0010\nR\u001b\u0010\u0019\u001a\u00020\f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u000eR\u001b\u0010\u001e\u001a\u00020\u001a8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u0017\u001a\u0004\b\u001c\u0010\u001dR\u001b\u0010#\u001a\u00020\u001f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b \u0010\u0017\u001a\u0004\b!\u0010\"R\u0017\u0010%\u001a\u00020$8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\"\u0010*\u001a\u00020)8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R$\u00101\u001a\u0004\u0018\u0001008\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\u0014\u00108\u001a\u0002078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u001b\u0010?\u001a\u00020:8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>R+\u0010H\u001a\u00020@2\u0006\u0010A\u001a\u00020@8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bB\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010G¨\u0006I"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/search/suggestion/SearchSuggestionPresenter;", "Lcom/expedia/bookings/androidcommon/presenter/Presenter;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "show", "()V", "setUpStatusBar", "Lcom/expedia/android/design/component/UDSToolbar;", "getToolBarView", "()Lcom/expedia/android/design/component/UDSToolbar;", "clearAllSuggestions", "", "visibility", "setVisibility", "(I)V", "onDetachedFromWindow", "onAttachedToWindow", "toolbar$delegate", "Lkotlin/properties/ReadOnlyProperty;", "getToolbar", "toolbar", "Landroidx/recyclerview/widget/RecyclerView;", "suggestionRecyclerView$delegate", "getSuggestionRecyclerView", "()Landroidx/recyclerview/widget/RecyclerView;", "suggestionRecyclerView", "Landroidx/appcompat/widget/SearchView;", "searchLocationEditText$delegate", "getSearchLocationEditText", "()Landroidx/appcompat/widget/SearchView;", "searchLocationEditText", "Lxs3/b;", "compositeDisposable", "Lxs3/b;", "getCompositeDisposable", "()Lxs3/b;", "", "showKeyboard", "Z", "getShowKeyboard", "()Z", "setShowKeyboard", "(Z)V", "Landroid/view/View$OnClickListener;", "onBackPressListener", "Landroid/view/View$OnClickListener;", "getOnBackPressListener", "()Landroid/view/View$OnClickListener;", "setOnBackPressListener", "(Landroid/view/View$OnClickListener;)V", "Landroidx/appcompat/widget/SearchView$m;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Landroidx/appcompat/widget/SearchView$m;", "Lcom/expedia/bookings/utils/graphics/ArrowXDrawable;", "navIcon$delegate", "Lkotlin/Lazy;", "getNavIcon", "()Lcom/expedia/bookings/utils/graphics/ArrowXDrawable;", "navIcon", "Lcom/expedia/bookings/androidcommon/search/suggestion/adapter/BaseSuggestionAdapter;", "<set-?>", "suggestionAdapter$delegate", "Lkotlin/properties/ReadWriteProperty;", "getSuggestionAdapter", "()Lcom/expedia/bookings/androidcommon/search/suggestion/adapter/BaseSuggestionAdapter;", "setSuggestionAdapter", "(Lcom/expedia/bookings/androidcommon/search/suggestion/adapter/BaseSuggestionAdapter;)V", "suggestionAdapter", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class SearchSuggestionPresenter extends Presenter {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(SearchSuggestionPresenter.class, "toolbar", "getToolbar()Lcom/expedia/android/design/component/UDSToolbar;", 0)), Reflection.m123848l(new PropertyReference1Impl(SearchSuggestionPresenter.class, "suggestionRecyclerView", "getSuggestionRecyclerView()Landroidx/recyclerview/widget/RecyclerView;", 0)), Reflection.m123848l(new PropertyReference1Impl(SearchSuggestionPresenter.class, "searchLocationEditText", "getSearchLocationEditText()Landroidx/appcompat/widget/SearchView;", 0)), Reflection.m123844h(new MutablePropertyReference1Impl(SearchSuggestionPresenter.class, "suggestionAdapter", "getSuggestionAdapter()Lcom/expedia/bookings/androidcommon/search/suggestion/adapter/BaseSuggestionAdapter;", 0))};
    public static final int $stable = 8;

    @NotNull
    private final C83961b compositeDisposable;

    @NotNull
    private final SearchView.InterfaceC1662m listener;

    /* renamed from: navIcon$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy navIcon;
    private View.OnClickListener onBackPressListener;

    /* renamed from: searchLocationEditText$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty searchLocationEditText;
    private boolean showKeyboard;

    /* renamed from: suggestionAdapter$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadWriteProperty suggestionAdapter;

    /* renamed from: suggestionRecyclerView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty suggestionRecyclerView;

    /* renamed from: toolbar$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty toolbar;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchSuggestionPresenter(@NotNull final Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.toolbar = KotterKnifeKt.bindView(this, C10001R.id.search_suggestion_toolbar);
        this.suggestionRecyclerView = KotterKnifeKt.bindView(this, C10001R.id.suggestion_list);
        this.searchLocationEditText = KotterKnifeKt.bindView(this, C10001R.id.toolbar_searchView);
        this.compositeDisposable = new C83961b();
        this.onBackPressListener = new View.OnClickListener() { // from class: com.expedia.bookings.androidcommon.search.suggestion.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SearchSuggestionPresenter.onBackPressListener$lambda$0(context, view);
            }
        };
        this.listener = new SearchView.InterfaceC1662m() { // from class: com.expedia.bookings.androidcommon.search.suggestion.SearchSuggestionPresenter$listener$1
            @Override // androidx.appcompat.widget.SearchView.InterfaceC1662m
            public boolean onQueryTextChange(String query) {
                Intrinsics.checkNotNullParameter(query, "query");
                this.this$0.getSuggestionAdapter().getViewModel().getQueryObserver().onNext(query);
                return false;
            }

            @Override // androidx.appcompat.widget.SearchView.InterfaceC1662m
            public boolean onQueryTextSubmit(String query) {
                Intrinsics.checkNotNullParameter(query, "query");
                return false;
            }
        };
        this.navIcon = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.bookings.androidcommon.search.suggestion.e
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SearchSuggestionPresenter.navIcon_delegate$lambda$1(this.f47898d, context);
            }
        });
        this.suggestionAdapter = new NotNullObservableProperty<BaseSuggestionAdapter>() { // from class: com.expedia.bookings.androidcommon.search.suggestion.SearchSuggestionPresenter$special$$inlined$notNullAndObservable$1
            @Override // com.expedia.util.NotNullObservableProperty
            public void afterChange(BaseSuggestionAdapter newValue) {
                Intrinsics.checkNotNullParameter(newValue, "newValue");
                BaseSuggestionAdapter baseSuggestionAdapter = newValue;
                this.this$0.getSearchLocationEditText().setOnQueryTextListener(this.this$0.listener);
                this.this$0.getSuggestionRecyclerView().setAdapter(baseSuggestionAdapter);
                this.this$0.clearAllSuggestions();
                if (baseSuggestionAdapter.getSuggestionItems().isEmpty()) {
                    this.this$0.listener.onQueryTextChange("");
                }
                C78332b<Unit> announceSuggestionBeingLoaded = baseSuggestionAdapter.getViewModel().getAnnounceSuggestionBeingLoaded();
                final SearchSuggestionPresenter searchSuggestionPresenter = this.this$0;
                final Context context2 = context;
                InterfaceC83962c interfaceC83962cSubscribe = announceSuggestionBeingLoaded.subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.androidcommon.search.suggestion.SearchSuggestionPresenter$suggestionAdapter$2$1
                    @Override // zs3.InterfaceC88517g
                    public final void accept(Unit unit) {
                        searchSuggestionPresenter.announceForAccessibility(context2.getResources().getString(C10001R.string.suggestion_loading));
                    }
                });
                Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
                DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, this.this$0.getCompositeDisposable());
            }
        };
        View.inflate(context, C10001R.layout.widget_search_suggestion, this);
        getToolbar().setNavIcon(getNavIcon());
        getToolbar().setOnScrollChangeElevationListener(getSuggestionRecyclerView());
        getSuggestionRecyclerView().setLayoutManager(new LinearLayoutManager(context));
        getSuggestionRecyclerView().addItemDecoration(new RecyclerDividerDecoration(getContext(), 0, 0, 0, 0, 0, (int) TypedValue.applyDimension(1, 25.0f, getResources().getDisplayMetrics()), false));
        getToolbar().setNavigationContentDescription(C10001R.string.toolbar_back_to_search_cont_desc);
        setUpStatusBar();
        new SearchViewStyler(new FontProviderImpl(context), new FetchResources(context), AccessibilityDelegateProvider.INSTANCE).styleSearchView(getSearchLocationEditText(), new TextView.OnEditorActionListener() { // from class: com.expedia.bookings.androidcommon.search.suggestion.f
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i14, KeyEvent keyEvent) {
                return SearchSuggestionPresenter._init_$lambda$3(this.f47900a, textView, i14, keyEvent);
            }
        }, new SearchViewStyler.SearchViewStylerColors(C18515R.color.typeahead__input__text_color, C18515R.color.typeahead__input__placeholder__text_color, C18515R.color.field__focus__icon__fill_color));
        getToolbar().setNavigationOnClickListener(new View.OnClickListener() { // from class: com.expedia.bookings.androidcommon.search.suggestion.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SearchSuggestionPresenter._init_$lambda$4(this.f47901d, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean _init_$lambda$3(SearchSuggestionPresenter searchSuggestionPresenter, TextView textView, int i14, KeyEvent keyEvent) {
        CharSequence query;
        if (i14 != 3) {
            return false;
        }
        if (!searchSuggestionPresenter.getSuggestionAdapter().getViewModel().getShouldPassSuggestions() || (query = searchSuggestionPresenter.getSearchLocationEditText().getQuery()) == null || StringsKt.m130339n0(query)) {
            C10637Ui.hideKeyboard(searchSuggestionPresenter);
        } else {
            searchSuggestionPresenter.getSuggestionAdapter().getViewModel().getSuggestionSelectedSubject().onNext(new SearchSuggestion(searchSuggestionPresenter.getSuggestionAdapter().getViewModel().suggestionWithRawQueryString(searchSuggestionPresenter.getSearchLocationEditText().getQuery().toString(), true)));
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$4(SearchSuggestionPresenter searchSuggestionPresenter, View view) {
        C10637Ui.hideKeyboard(searchSuggestionPresenter);
        View.OnClickListener onClickListener = searchSuggestionPresenter.onBackPressListener;
        if (onClickListener != null) {
            onClickListener.onClick(searchSuggestionPresenter);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ArrowXDrawable navIcon_delegate$lambda$1(SearchSuggestionPresenter searchSuggestionPresenter, Context context) {
        ArrowXDrawable navigationIconDrawable = ArrowXDrawableUtil.getNavigationIconDrawable(searchSuggestionPresenter.getContext(), ArrowXDrawableUtil.ArrowDrawableType.BACK);
        navigationIconDrawable.setColorFilter(new PorterDuffColorFilter(C0149a.getColor(context, C18515R.color.field__default__label__text_color), PorterDuff.Mode.SRC_IN));
        return navigationIconDrawable;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onBackPressListener$lambda$0(Context context, View view) {
        ComponentActivity componentActivity = context instanceof ComponentActivity ? (ComponentActivity) context : null;
        if (componentActivity != null) {
            componentActivity.onBackPressed();
        }
    }

    private final void setUpStatusBar() {
        if (C10637Ui.getStatusBarHeight(getContext()) > 0) {
            addView(C10637Ui.setUpStatusBar(getContext(), getToolbar(), null));
        }
    }

    private final void show() {
        getSearchLocationEditText().sendAccessibilityEvent(8);
        getSearchLocationEditText().post(new Runnable() { // from class: com.expedia.bookings.androidcommon.search.suggestion.c
            @Override // java.lang.Runnable
            public final void run() {
                SearchSuggestionPresenter.show$lambda$6(this.f47896d);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void show$lambda$6(SearchSuggestionPresenter searchSuggestionPresenter) {
        searchSuggestionPresenter.getSearchLocationEditText().setIconified(false);
        searchSuggestionPresenter.getSearchLocationEditText().requestFocusFromTouch();
        Object systemService = searchSuggestionPresenter.getContext().getSystemService("input_method");
        Intrinsics.m123813h(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        InputMethodManager inputMethodManager = (InputMethodManager) systemService;
        View viewFindFocus = searchSuggestionPresenter.getSearchLocationEditText().findFocus();
        if (viewFindFocus != null) {
            inputMethodManager.showSoftInput(viewFindFocus, 1);
        }
    }

    public final void clearAllSuggestions() {
        getSearchLocationEditText().m5537b0("", true);
    }

    @NotNull
    public final C83961b getCompositeDisposable() {
        return this.compositeDisposable;
    }

    @NotNull
    public final ArrowXDrawable getNavIcon() {
        Object value = this.navIcon.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ArrowXDrawable) value;
    }

    public final View.OnClickListener getOnBackPressListener() {
        return this.onBackPressListener;
    }

    @NotNull
    public final SearchView getSearchLocationEditText() {
        return (SearchView) this.searchLocationEditText.getValue(this, $$delegatedProperties[2]);
    }

    public final boolean getShowKeyboard() {
        return this.showKeyboard;
    }

    @NotNull
    public final BaseSuggestionAdapter getSuggestionAdapter() {
        return (BaseSuggestionAdapter) this.suggestionAdapter.getValue(this, $$delegatedProperties[3]);
    }

    @NotNull
    public final RecyclerView getSuggestionRecyclerView() {
        return (RecyclerView) this.suggestionRecyclerView.getValue(this, $$delegatedProperties[1]);
    }

    @NotNull
    public final UDSToolbar getToolBarView() {
        return getToolbar();
    }

    @NotNull
    public final UDSToolbar getToolbar() {
        return (UDSToolbar) this.toolbar.getValue(this, $$delegatedProperties[0]);
    }

    @Override // com.expedia.bookings.androidcommon.presenter.Presenter, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() throws IllegalAccessException, IllegalArgumentException {
        super.onAttachedToWindow();
        if (this.showKeyboard) {
            show();
        }
    }

    @Override // com.expedia.bookings.androidcommon.presenter.Presenter, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.compositeDisposable.dispose();
        getSearchLocationEditText().setOnQueryTextListener(null);
        getSuggestionRecyclerView().setAdapter(null);
    }

    public final void setOnBackPressListener(View.OnClickListener onClickListener) {
        this.onBackPressListener = onClickListener;
    }

    public final void setShowKeyboard(boolean z14) {
        this.showKeyboard = z14;
    }

    public final void setSuggestionAdapter(@NotNull BaseSuggestionAdapter baseSuggestionAdapter) {
        Intrinsics.checkNotNullParameter(baseSuggestionAdapter, "<set-?>");
        this.suggestionAdapter.setValue(this, $$delegatedProperties[3], baseSuggestionAdapter);
    }

    @Override // android.view.View
    public void setVisibility(int visibility) {
        super.setVisibility(visibility);
        if (visibility == 0) {
            show();
        }
    }
}
