package com.expedia.packages.psr.search.view;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import p813zj.ShoppingTextInputField;

/* compiled from: PackagesSearchResultsFragment.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public /* synthetic */ class PackagesSearchResultsFragment$addSortAndFilter$1$3$1 extends FunctionReferenceImpl implements Function1<ShoppingTextInputField, Unit> {
    public PackagesSearchResultsFragment$addSortAndFilter$1$3$1(Object obj) {
        super(1, obj, PackagesSearchResultsFragment.class, "showSearchSuggestionBottomSheet", "showSearchSuggestionBottomSheet(Lcom/bex/graphqlmodels/sharedtypes/fragment/ShoppingTextInputField;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(ShoppingTextInputField shoppingTextInputField) {
        invoke2(shoppingTextInputField);
        return Unit.f159932a;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(ShoppingTextInputField p04) {
        Intrinsics.checkNotNullParameter(p04, "p0");
        ((PackagesSearchResultsFragment) this.receiver).showSearchSuggestionBottomSheet(p04);
    }
}
