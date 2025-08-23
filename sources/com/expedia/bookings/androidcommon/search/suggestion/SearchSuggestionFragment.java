package com.expedia.bookings.androidcommon.search.suggestion;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.search.suggestion.adapter.BaseSuggestionAdapter;
import com.expedia.bookings.androidcommon.util.ScreenDimensionProvider;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.C18874b;
import com.google.android.material.bottomsheet.DialogC18873a;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SearchSuggestionFragment.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 \"2\u00020\u0001:\u0001\"B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ-\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u0019\u001a\u00020\u00182\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR$\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!¨\u0006#"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/search/suggestion/SearchSuggestionFragment;", "Lcom/google/android/material/bottomsheet/b;", "<init>", "()V", "Lcom/google/android/material/bottomsheet/a;", "bottomSheetDialog", "", "setupFullHeight", "(Lcom/google/android/material/bottomsheet/a;)V", "", "getWindowHeight", "()I", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "Lcom/expedia/bookings/androidcommon/search/suggestion/adapter/BaseSuggestionAdapter;", "adapter", "Lcom/expedia/bookings/androidcommon/search/suggestion/adapter/BaseSuggestionAdapter;", "getAdapter", "()Lcom/expedia/bookings/androidcommon/search/suggestion/adapter/BaseSuggestionAdapter;", "setAdapter", "(Lcom/expedia/bookings/androidcommon/search/suggestion/adapter/BaseSuggestionAdapter;)V", "Companion", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class SearchSuggestionFragment extends C18874b {

    @NotNull
    public static final String QUERY_HINT = "QUERY_HINT";
    private BaseSuggestionAdapter adapter;
    public static final int $stable = 8;

    private final int getWindowHeight() {
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        return new ScreenDimensionProvider(contextRequireContext).getHeight();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateDialog$lambda$4(SearchSuggestionFragment searchSuggestionFragment, DialogInterface dialogInterface) {
        Intrinsics.m123813h(dialogInterface, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
        searchSuggestionFragment.setupFullHeight((DialogC18873a) dialogInterface);
    }

    private final void setupFullHeight(DialogC18873a bottomSheetDialog) {
        View viewFindViewById = bottomSheetDialog.findViewById(C10001R.id.design_bottom_sheet);
        Intrinsics.m123813h(viewFindViewById, "null cannot be cast to non-null type android.widget.FrameLayout");
        FrameLayout frameLayout = (FrameLayout) viewFindViewById;
        BottomSheetBehavior bottomSheetBehaviorM50089G = BottomSheetBehavior.m50089G(frameLayout);
        Intrinsics.checkNotNullExpressionValue(bottomSheetBehaviorM50089G, "from(...)");
        ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
        int windowHeight = getWindowHeight();
        if (layoutParams != null) {
            layoutParams.height = windowHeight;
        }
        frameLayout.setLayoutParams(layoutParams);
        bottomSheetBehaviorM50089G.m50145l0(3);
    }

    public final BaseSuggestionAdapter getAdapter() {
        return this.adapter;
    }

    @Override // com.google.android.material.bottomsheet.C18874b, androidx.appcompat.app.C1575q, androidx.fragment.app.DialogInterfaceOnCancelListenerC4017l
    @NotNull
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(savedInstanceState);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.expedia.bookings.androidcommon.search.suggestion.b
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                SearchSuggestionFragment.onCreateDialog$lambda$4(this.f47895a, dialogInterface);
            }
        });
        return dialogOnCreateDialog;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(@NotNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(C10001R.layout.fragment_search_suggestion, container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, Bundle savedInstanceState) {
        String string;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        SearchSuggestionPresenter searchSuggestionPresenter = (SearchSuggestionPresenter) view.findViewById(C10001R.id.search_suggestion_presenter);
        BaseSuggestionAdapter baseSuggestionAdapter = this.adapter;
        if (baseSuggestionAdapter != null) {
            searchSuggestionPresenter.setSuggestionAdapter(baseSuggestionAdapter);
        }
        searchSuggestionPresenter.setOnBackPressListener(new View.OnClickListener() { // from class: com.expedia.bookings.androidcommon.search.suggestion.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f47885d.dismiss();
            }
        });
        searchSuggestionPresenter.getSearchLocationEditText().requestFocus();
        Bundle arguments = getArguments();
        if (arguments != null && (string = arguments.getString(QUERY_HINT)) != null) {
            searchSuggestionPresenter.getSearchLocationEditText().setQueryHint(string);
        }
        ViewGroup.LayoutParams layoutParams = searchSuggestionPresenter.getToolBarView().getLayoutParams();
        Intrinsics.m123813h(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = 0;
        searchSuggestionPresenter.removeView(searchSuggestionPresenter.findViewById(C10001R.id.expedia_fake_status_bar));
        searchSuggestionPresenter.getSearchLocationEditText().setQueryHint(searchSuggestionPresenter.getContext().getString(C10001R.string.filter_by_property_name));
    }

    public final void setAdapter(BaseSuggestionAdapter baseSuggestionAdapter) {
        this.adapter = baseSuggestionAdapter;
    }
}
