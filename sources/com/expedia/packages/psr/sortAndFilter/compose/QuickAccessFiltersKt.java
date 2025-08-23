package com.expedia.packages.psr.sortAndFilter.compose;

import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.InterfaceC3048a;
import aw3.InterfaceC5597e0;
import com.expedia.packages.psr.sortAndFilter.p133vm.PSRSortAndFilterViewModel;
import kotlin.AbstractC32877w0;
import kotlin.C53512x1;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import p813zj.ShoppingTextInputField;
import zq2.AbstractC88319h;
import zq2.C88329j;

/* compiled from: QuickAccessFilters.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\u001aS\u0010\n\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u001c\b\u0002\u0010\b\u001a\u0016\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005\u0012\u0004\u0012\u00020\u00070\u00042\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0004H\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lcom/expedia/packages/psr/sortAndFilter/vm/PSRSortAndFilterViewModel;", "viewModel", "Lkotlin/Function1;", "Law3/e0;", "Lzj/wb;", "", "setupSearchSuggestionDismissCallBack", "showSearchSuggestionBottomSheet", "QuickAccessFilters", "(Landroidx/compose/ui/Modifier;Lcom/expedia/packages/psr/sortAndFilter/vm/PSRSortAndFilterViewModel;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "packages_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class QuickAccessFiltersKt {
    /* JADX WARN: Removed duplicated region for block: B:105:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x025a  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:114:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00df  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void QuickAccessFilters(@org.jetbrains.annotations.NotNull final androidx.compose.p019ui.Modifier r23, @org.jetbrains.annotations.NotNull final com.expedia.packages.psr.sortAndFilter.p133vm.PSRSortAndFilterViewModel r24, kotlin.jvm.functions.Function1<? super aw3.InterfaceC5597e0<p813zj.ShoppingTextInputField>, kotlin.Unit> r25, kotlin.jvm.functions.Function1<? super p813zj.ShoppingTextInputField, kotlin.Unit> r26, androidx.compose.runtime.InterfaceC3048a r27, final int r28, final int r29) {
        /*
            Method dump skipped, instructions count: 624
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.packages.psr.sortAndFilter.compose.QuickAccessFiltersKt.QuickAccessFilters(androidx.compose.ui.Modifier, com.expedia.packages.psr.sortAndFilter.vm.PSRSortAndFilterViewModel, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit QuickAccessFilters$lambda$1$lambda$0(InterfaceC5597e0 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: QuickAccessFilters$lambda$11$lambda$10$lambda$9$lambda$6$lambda$5 */
    public static final Unit m44506x244130a4(InterfaceC5597e0 interfaceC5597e0, Function1 function1, ShoppingTextInputField field, AbstractC88319h inputType) {
        Intrinsics.checkNotNullParameter(field, "field");
        Intrinsics.checkNotNullParameter(inputType, "inputType");
        if (Intrinsics.m123810e(inputType, C88329j.f365537a)) {
            interfaceC5597e0.setValue(field);
            function1.invoke(field);
        }
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: QuickAccessFilters$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7 */
    public static final Unit m44507xcd412e4(PSRSortAndFilterViewModel pSRSortAndFilterViewModel, AbstractC32877w0 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!Intrinsics.m123810e(event, AbstractC32877w0.a.f123915a)) {
            if (!(event instanceof AbstractC32877w0.b)) {
                throw new NoWhenBranchMatchedException();
            }
            pSRSortAndFilterViewModel.filtersApplied(((AbstractC32877w0.b) event).m97593a().m146515a());
        }
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit QuickAccessFilters$lambda$12(Modifier modifier, PSRSortAndFilterViewModel pSRSortAndFilterViewModel, Function1 function1, Function1 function12, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        QuickAccessFilters(modifier, pSRSortAndFilterViewModel, function1, function12, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit QuickAccessFilters$lambda$3$lambda$2(ShoppingTextInputField it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }
}
