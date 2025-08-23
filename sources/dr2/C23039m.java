package dr2;

import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.InterfaceC3048a;
import com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.RegionNames;
import com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.SuggestionV4;
import kotlin.AbstractC27767l2;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.ProductShoppingCriteriaInput;
import md0.PropertySearchCriteriaInput;
import md0.ShoppingSearchCriteriaInput;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import p813zj.ShoppingSortAndFilters;
import p813zj.ShoppingTextInputField;
import zq2.AbstractC88319h;

/* compiled from: PropertySortAndFilter.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a}\u0010\u0014\u001a\u00020\r2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b2\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u000f2\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u000fH\u0001¢\u0006\u0004\b\u0014\u0010\u0015\u001aS\u0010\u0019\u001a\u00020\r2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0012H\u0003¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Ln0/d3;", "Luz2/d;", "Liv/c$c;", "state", "Lmd0/ge3;", "searchCriteria", "", "floatingPillEnabled", "quickFilterEnabled", "Lkotlin/Function1;", "Ldr2/e;", "", "onPropertySortAndFilterAction", "Lma/w0;", "Lmd0/ty2;", "productShoppingCriteriaInput", "Lmd0/w23;", "criteria", "h", "(Landroidx/compose/ui/Modifier;Ln0/d3;Lmd0/ge3;ZZLkotlin/jvm/functions/Function1;Lma/w0;Lma/w0;Landroidx/compose/runtime/a;II)V", "Lzj/cb;", "sortAndFilter", "propertySearchCriteria", "j", "(Landroidx/compose/ui/Modifier;Lzj/cb;Lmd0/ge3;Lkotlin/jvm/functions/Function1;Lmd0/ty2;Lmd0/w23;Landroidx/compose/runtime/a;II)V", "sort-and-filter_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: dr2.m */
/* loaded from: classes2.dex */
public final class C23039m {
    /* JADX WARN: Removed duplicated region for block: B:113:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0276  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x02c1  */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m67452h(androidx.compose.p019ui.Modifier r24, @org.jetbrains.annotations.NotNull final kotlin.InterfaceC53426d3<? extends uz2.AbstractC76863d<p325iv.PropertySearchUniversalFiltersQuery.Data>> r25, @org.jetbrains.annotations.NotNull final md0.ShoppingSearchCriteriaInput r26, final boolean r27, final boolean r28, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super dr2.AbstractC23031e, kotlin.Unit> r29, ma.AbstractC46506w0<md0.ProductShoppingCriteriaInput> r30, ma.AbstractC46506w0<md0.PropertySearchCriteriaInput> r31, androidx.compose.runtime.InterfaceC3048a r32, final int r33, final int r34) {
        /*
            Method dump skipped, instructions count: 740
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: dr2.C23039m.m67452h(androidx.compose.ui.Modifier, n0.d3, md0.ge3, boolean, boolean, kotlin.jvm.functions.Function1, ma.w0, ma.w0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: i */
    public static final Unit m67453i(Modifier modifier, InterfaceC53426d3 interfaceC53426d3, ShoppingSearchCriteriaInput shoppingSearchCriteriaInput, boolean z14, boolean z15, Function1 function1, AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m67452h(modifier, interfaceC53426d3, shoppingSearchCriteriaInput, z14, z15, function1, abstractC46506w0, abstractC46506w02, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:130:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0153  */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m67454j(final androidx.compose.p019ui.Modifier r21, final p813zj.ShoppingSortAndFilters r22, final md0.ShoppingSearchCriteriaInput r23, final kotlin.jvm.functions.Function1<? super dr2.AbstractC23031e, kotlin.Unit> r24, md0.ProductShoppingCriteriaInput r25, md0.PropertySearchCriteriaInput r26, androidx.compose.runtime.InterfaceC3048a r27, final int r28, final int r29) {
        /*
            Method dump skipped, instructions count: 560
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: dr2.C23039m.m67454j(androidx.compose.ui.Modifier, zj.cb, md0.ge3, kotlin.jvm.functions.Function1, md0.ty2, md0.w23, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: k */
    public static final Unit m67455k(Function1 function1, AbstractC46506w0 shoppingSearchCriteria, boolean z14) {
        Intrinsics.checkNotNullParameter(shoppingSearchCriteria, "shoppingSearchCriteria");
        function1.invoke(new OnDoneClick(shoppingSearchCriteria));
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m67456l(InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, ShoppingTextInputField field, AbstractC88319h abstractC88319h) {
        Intrinsics.checkNotNullParameter(field, "field");
        Intrinsics.checkNotNullParameter(abstractC88319h, "<unused var>");
        interfaceC53449i1.setValue(field);
        interfaceC53449i12.setValue(Boolean.TRUE);
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m67457m(Function2 function2, ShoppingTextInputField shoppingTextInputField, AbstractC27767l2 typeaheadAction) {
        Intrinsics.checkNotNullParameter(typeaheadAction, "typeaheadAction");
        function2.invoke(shoppingTextInputField, typeaheadAction);
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m67458n(Modifier modifier, ShoppingSortAndFilters shoppingSortAndFilters, ShoppingSearchCriteriaInput shoppingSearchCriteriaInput, Function1 function1, ProductShoppingCriteriaInput productShoppingCriteriaInput, PropertySearchCriteriaInput propertySearchCriteriaInput, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m67454j(modifier, shoppingSortAndFilters, shoppingSearchCriteriaInput, function1, productShoppingCriteriaInput, propertySearchCriteriaInput, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m67459o(InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, ShoppingTextInputField field, AbstractC27767l2 action) {
        String shortName;
        String primaryDisplayName;
        Intrinsics.checkNotNullParameter(field, "field");
        Intrinsics.checkNotNullParameter(action, "action");
        if (action instanceof AbstractC27767l2.a) {
            SuggestionV4 selectedSuggestions = ((AbstractC27767l2.a) action).getSelectedSuggestions();
            RegionNames regionNames = selectedSuggestions != null ? selectedSuggestions.getRegionNames() : null;
            if (regionNames == null || (primaryDisplayName = regionNames.getPrimaryDisplayName()) == null) {
                shortName = regionNames != null ? regionNames.getShortName() : null;
            } else {
                shortName = primaryDisplayName;
            }
            if (shortName != null) {
                interfaceC53449i12.setValue(field.m276277a((65407 & 1) != 0 ? field.__typename : null, (65407 & 2) != 0 ? field.action : null, (65407 & 4) != 0 ? field.id : null, (65407 & 8) != 0 ? field.label : null, (65407 & 16) != 0 ? field.placeholder : null, (65407 & 32) != 0 ? field.primary : null, (65407 & 64) != 0 ? field.secondary : null, (65407 & 128) != 0 ? field.selected : shortName, (65407 & 256) != 0 ? field.typeaheadInfo : null, (65407 & 512) != 0 ? field.icon : null, (65407 & 1024) != 0 ? field.analytics : null, (65407 & 2048) != 0 ? field.multiSelections : null, (65407 & 4096) != 0 ? field.autoSuggest : null, (65407 & Segment.SIZE) != 0 ? field.textInputReceivers : null, (65407 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? field.textInputEmitters : null, (65407 & 32768) != 0 ? field.shoppingSortAndFilterCommonFields : null));
            }
            interfaceC53449i1.setValue(Boolean.FALSE);
        } else if (action instanceof AbstractC27767l2.d) {
            interfaceC53449i1.setValue(Boolean.FALSE);
        }
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final Unit m67460p(Function1 function1) {
        function1.invoke(C23028b.f79766a);
        return Unit.f159932a;
    }
}
