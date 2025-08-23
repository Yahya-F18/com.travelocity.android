package com.expedia.hotels.searchresults.splitview;

import androidx.compose.p019ui.focus.C3143y;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.Intrinsics;
import xv3.InterfaceC84103o0;

/* compiled from: SearchResultsSplitView.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public /* synthetic */ class SearchResultsSplitViewKt$SearchResultsSplitView$1$3$1$1 extends AdaptedFunctionReference implements Function0<Unit> {
    final /* synthetic */ SheetState $bottomSheetState;
    final /* synthetic */ C3143y $dragHandleFocusRequester;
    final /* synthetic */ InterfaceC84103o0 $scope;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchResultsSplitViewKt$SearchResultsSplitView$1$3$1$1(InterfaceC84103o0 interfaceC84103o0, SheetState sheetState, C3143y c3143y) {
        super(0, Intrinsics.Kotlin.class, "showMap", "SearchResultsSplitView$showMap(Lkotlinx/coroutines/CoroutineScope;Lcom/expedia/hotels/searchresults/splitview/SheetState;Landroidx/compose/ui/focus/FocusRequester;)Lkotlinx/coroutines/Job;", 8);
        this.$scope = interfaceC84103o0;
        this.$bottomSheetState = sheetState;
        this.$dragHandleFocusRequester = c3143y;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.f159932a;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        SearchResultsSplitViewKt.SearchResultsSplitView$showMap(this.$scope, this.$bottomSheetState, this.$dragHandleFocusRequester);
    }
}
