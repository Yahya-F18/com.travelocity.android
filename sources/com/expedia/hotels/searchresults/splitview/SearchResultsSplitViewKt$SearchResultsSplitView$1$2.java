package com.expedia.hotels.searchresults.splitview;

import android.content.res.Resources;
import androidx.compose.p019ui.focus.C3143y;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import xv3.InterfaceC84103o0;

/* compiled from: SearchResultsSplitView.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class SearchResultsSplitViewKt$SearchResultsSplitView$1$2 implements Function2<InterfaceC3048a, Integer, Unit> {
    final /* synthetic */ SheetState $bottomSheetState;
    final /* synthetic */ C3143y $dragHandleFocusRequester;
    final /* synthetic */ InterfaceC84103o0 $scope;

    public SearchResultsSplitViewKt$SearchResultsSplitView$1$2(SheetState sheetState, C3143y c3143y, InterfaceC84103o0 interfaceC84103o0) {
        this.$bottomSheetState = sheetState;
        this.$dragHandleFocusRequester = c3143y;
        this.$scope = interfaceC84103o0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(C3143y c3143y, InterfaceC84103o0 interfaceC84103o0, SheetState sheetState) {
        SearchResultsSplitViewKt.SearchResultsSplitView$showList(interfaceC84103o0, sheetState);
        c3143y.m13093e();
        return Unit.f159932a;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
        invoke(interfaceC3048a, num.intValue());
        return Unit.f159932a;
    }

    public final void invoke(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
        if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
            interfaceC3048a.mo12256p();
            return;
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1094380163, i14, -1, "com.expedia.hotels.searchresults.splitview.SearchResultsSplitView.<anonymous>.<anonymous> (SearchResultsSplitView.kt:92)");
        }
        boolean z14 = !this.$bottomSheetState.getExpanded$hotels_release();
        C3143y c3143y = this.$dragHandleFocusRequester;
        interfaceC3048a.mo12271u(-973658115);
        boolean zMo12203Q = interfaceC3048a.mo12203Q(this.$scope) | interfaceC3048a.mo12203Q(this.$bottomSheetState);
        final C3143y c3143y2 = this.$dragHandleFocusRequester;
        final InterfaceC84103o0 interfaceC84103o0 = this.$scope;
        final SheetState sheetState = this.$bottomSheetState;
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new Function0() { // from class: com.expedia.hotels.searchresults.splitview.y
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return SearchResultsSplitViewKt$SearchResultsSplitView$1$2.invoke$lambda$1$lambda$0(c3143y2, interfaceC84103o0, sheetState);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O);
        }
        interfaceC3048a.mo12262r();
        SplitViewSheetDragHandleKt.SplitViewSheetDragHandle(null, z14, c3143y, (Function0) objMo12199O, interfaceC3048a, 384, 1);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
    }
}
