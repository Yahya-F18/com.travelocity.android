package com.expedia.packages.psr.search.view;

import aw3.InterfaceC5597e0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import p813zj.ShoppingTextInputField;

/* compiled from: PackagesSearchResultsFragment.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public /* synthetic */ class PackagesSearchResultsFragment$addSortAndFilter$1$2$1 extends FunctionReferenceImpl implements Function1<InterfaceC5597e0<ShoppingTextInputField>, Unit> {
    public PackagesSearchResultsFragment$addSortAndFilter$1$2$1(Object obj) {
        super(1, obj, PackagesSearchResultsFragment.class, "setupSearchSuggestionDismissCallBack", "setupSearchSuggestionDismissCallBack(Lkotlinx/coroutines/flow/MutableStateFlow;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC5597e0<ShoppingTextInputField> interfaceC5597e0) {
        invoke2(interfaceC5597e0);
        return Unit.f159932a;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(InterfaceC5597e0<ShoppingTextInputField> p04) {
        Intrinsics.checkNotNullParameter(p04, "p0");
        ((PackagesSearchResultsFragment) this.receiver).setupSearchSuggestionDismissCallBack(p04);
    }
}
