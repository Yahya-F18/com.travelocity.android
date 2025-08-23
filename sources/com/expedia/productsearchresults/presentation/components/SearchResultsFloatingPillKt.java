package com.expedia.productsearchresults.presentation.components;

import android.content.Context;
import android.content.res.Resources;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.productsearchresults.presentation.ProductSearchResultsAction;
import com.expedia.productsearchresults.presentation.ViewType;
import com.expedia.productsearchresults.utils.ProductSearchResultsIdentifiers;
import com.expediagroup.egds.tokens.C18518c;
import dr2.AbstractC23031e;
import dr2.C23041o;
import dr2.OnFilterPill;
import java.util.Arrays;
import jr3.C37921a;
import kotlin.C53512x1;
import kotlin.C76886c;
import kotlin.C76914j;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import ma.AbstractC46506w0;
import md0.DestinationInput;
import md0.PropertySearchCriteriaInput;
import md0.ShoppingSearchCriteriaInput;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p607t1.C71330i;
import td2.LodgingPropertiesInputState;
import uz2.EnumC76865f;
import vz2.AbstractC78634e;
import wz2.EnumC81214a;

/* compiled from: SearchResultsFloatingPill.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0007\u001a#\u0010\u0007\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a+\u0010\u000e\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nH\u0003¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u000f\u0010\u0011\u001a\u00020\u0010H\u0003¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u000f\u0010\u0013\u001a\u00020\u0010H\u0003¢\u0006\u0004\b\u0013\u0010\u0012\u001a\u001f\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u0015H\u0003¢\u0006\u0004\b\u0017\u0010\u0018\u001a3\u0010\u001e\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020\u00152\u0012\u0010\u001d\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u001c0\u001b\"\u00020\u001cH\u0003¢\u0006\u0004\b\u001e\u0010\u001f\"\u0014\u0010 \u001a\u00020\u00108\u0002X\u0082T¢\u0006\u0006\n\u0004\b \u0010!¨\u0006#²\u0006\f\u0010\"\u001a\u00020\u00038\nX\u008a\u0084\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "Lcom/expedia/productsearchresults/presentation/ViewType;", "screenState", "Ll2/h;", "cardHeight", "mapCardPadding-TDGSqEk", "(Landroidx/compose/ui/Modifier;Lcom/expedia/productsearchresults/presentation/ViewType;FLandroidx/compose/runtime/a;I)Landroidx/compose/ui/Modifier;", "mapCardPadding", "Ltd2/b;", "inputState", "Lkotlin/Function1;", "Lcom/expedia/productsearchresults/presentation/ProductSearchResultsAction;", "", "onAction", "ProductSearchResultsSortFilter", "(Ltd2/b;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "", "getContentDescriptionMap", "(Landroidx/compose/runtime/a;I)Ljava/lang/String;", "getContentDescriptionList", "filterText", "", "count", "getContentDescriptionFilterCount", "(Ljava/lang/String;ILandroidx/compose/runtime/a;I)Ljava/lang/String;", "id", "quantity", "", "", "formatArgs", "getQuantityStringResource", "(II[Ljava/lang/Object;Landroidx/compose/runtime/a;I)Ljava/lang/String;", SearchResultsFloatingPillKt.SORT_AND_FILTER_ANIMATION_LABEL, "Ljava/lang/String;", "paddingBottom", "product-search-results_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class SearchResultsFloatingPillKt {

    @NotNull
    private static final String SORT_AND_FILTER_ANIMATION_LABEL = "SORT_AND_FILTER_ANIMATION_LABEL";

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ProductSearchResultsSortFilter(final LodgingPropertiesInputState lodgingPropertiesInputState, final Function1<? super ProductSearchResultsAction, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        AbstractC46506w0<ShoppingSearchCriteriaInput> abstractC46506w0M161537d;
        ShoppingSearchCriteriaInput shoppingSearchCriteriaInputM146515a;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(738813775);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(lodgingPropertiesInputState) : interfaceC3048aMo12172C.mo12203Q(lodgingPropertiesInputState) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(738813775, i15, -1, "com.expedia.productsearchresults.presentation.components.ProductSearchResultsSortFilter (SearchResultsFloatingPill.kt:284)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, ProductSearchResultsIdentifiers.TEST_TAG_SORT_FILTER);
            DestinationInput destinationInput = new DestinationInput(null, null, null, null, null, null, null, 127, null);
            AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
            AbstractC46506w0 abstractC46506w0M146519c = companion.m146519c(lodgingPropertiesInputState.getProductShoppingCriteriaInput());
            AbstractC46506w0 abstractC46506w0M146519c2 = companion.m146519c(lodgingPropertiesInputState.getPropertySearchCriteria());
            AbstractC46506w0 abstractC46506w0M146519c3 = companion.m146519c(lodgingPropertiesInputState.getPropertyShopOptions());
            AbstractC46506w0 abstractC46506w0M146519c4 = companion.m146519c(lodgingPropertiesInputState.getShoppingContext());
            PropertySearchCriteriaInput propertySearchCriteria = lodgingPropertiesInputState.getPropertySearchCriteria();
            ShoppingSearchCriteriaInput shoppingSearchCriteriaInput = (propertySearchCriteria == null || (abstractC46506w0M161537d = propertySearchCriteria.m161537d()) == null || (shoppingSearchCriteriaInputM146515a = abstractC46506w0M161537d.m146515a()) == null) ? new ShoppingSearchCriteriaInput(null, null, null, null, null, 31, null) : shoppingSearchCriteriaInputM146515a;
            EnumC81214a enumC81214a = EnumC81214a.f335355e;
            EnumC76865f enumC76865f = EnumC76865f.f311914f;
            AbstractC78634e batching = lodgingPropertiesInputState.getBatching();
            AbstractC46506w0 abstractC46506w0M146519c5 = companion.m146519c(Boolean.TRUE);
            Function3<Throwable, InterfaceC3048a, Integer, Unit> function3M280059getLambda2$product_search_results_release = ComposableSingletons$SearchResultsFloatingPillKt.INSTANCE.m280059getLambda2$product_search_results_release();
            interfaceC3048aMo12172C.mo12271u(896472559);
            boolean z14 = (i15 & 112) == 32;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: com.expedia.productsearchresults.presentation.components.n
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return SearchResultsFloatingPillKt.ProductSearchResultsSortFilter$lambda$2$lambda$1(function1, (AbstractC23031e) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C23041o.m67462b(null, destinationInput, null, abstractC46506w0M146519c, abstractC46506w0M146519c3, abstractC46506w0M146519c4, abstractC46506w0M146519c2, null, null, null, abstractC46506w0M146519c5, enumC81214a, enumC76865f, batching, false, function3M280059getLambda2$product_search_results_release, null, null, modifierM15206a, shoppingSearchCriteriaInput, true, true, (Function1) objMo12199O, interfaceC3048a2, 0, (AbstractC78634e.f322198a << 9) | 100860336, 54, 213893);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.productsearchresults.presentation.components.o
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SearchResultsFloatingPillKt.ProductSearchResultsSortFilter$lambda$3(lodgingPropertiesInputState, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProductSearchResultsSortFilter$lambda$2$lambda$1(Function1 function1, AbstractC23031e action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (action instanceof OnFilterPill) {
            function1.invoke(new ProductSearchResultsAction.UpdateFilterPill((OnFilterPill) action));
        } else if (action instanceof AbstractC23031e.a) {
            function1.invoke(new ProductSearchResultsAction.ErrorEvent(((AbstractC23031e.a) action).getThrowable(), null, 2, null));
        }
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProductSearchResultsSortFilter$lambda$3(LodgingPropertiesInputState lodgingPropertiesInputState, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        ProductSearchResultsSortFilter(lodgingPropertiesInputState, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String getContentDescriptionFilterCount(String str, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        interfaceC3048a.mo12271u(-1948614764);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1948614764, i15, -1, "com.expedia.productsearchresults.presentation.components.getContentDescriptionFilterCount (SearchResultsFloatingPill.kt:339)");
        }
        StringBuilder sb4 = new StringBuilder();
        interfaceC3048a.mo12271u(435374986);
        if (i14 > 0) {
            sb4.append(C37921a.m113653e(getQuantityStringResource(C10001R.plurals.number_filters_announcement_text_TEMPLATE, i14, new Object[0], interfaceC3048a, i15 & 112)).m113661k("number", i14).m113657b().toString());
            sb4.append(". ");
        }
        interfaceC3048a.mo12262r();
        interfaceC3048a.mo12271u(435387290);
        if (StringsKt.m130339n0(str)) {
            sb4.append(C71330i.m223057b(C10001R.string.hotel_results_filters_button, interfaceC3048a, 0));
        } else {
            sb4.append(str);
        }
        interfaceC3048a.mo12262r();
        String str2 = ((Object) sb4) + " " + C71330i.m223057b(C10001R.string.accessibility_cont_desc_role_button, interfaceC3048a, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return str2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String getContentDescriptionList(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
        interfaceC3048a.mo12271u(1695710083);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1695710083, i14, -1, "com.expedia.productsearchresults.presentation.components.getContentDescriptionList (SearchResultsFloatingPill.kt:330)");
        }
        String str = C71330i.m223057b(C10001R.string.show_list, interfaceC3048a, 0) + " " + C71330i.m223057b(C10001R.string.accessibility_cont_desc_role_button, interfaceC3048a, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String getContentDescriptionMap(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
        interfaceC3048a.mo12271u(47012923);
        if (C3049b.m12463J()) {
            C3049b.m12472S(47012923, i14, -1, "com.expedia.productsearchresults.presentation.components.getContentDescriptionMap (SearchResultsFloatingPill.kt:321)");
        }
        String str = C71330i.m223057b(C10001R.string.show_map, interfaceC3048a, 0) + " " + C71330i.m223057b(C10001R.string.accessibility_cont_desc_role_button, interfaceC3048a, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return str;
    }

    private static final String getQuantityStringResource(int i14, int i15, Object[] objArr, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        interfaceC3048a.mo12271u(566242957);
        if (C3049b.m12463J()) {
            C3049b.m12472S(566242957, i16, -1, "com.expedia.productsearchresults.presentation.components.getQuantityStringResource (SearchResultsFloatingPill.kt:367)");
        }
        String quantityString = ((Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g())).getResources().getQuantityString(i14, i15, Arrays.copyOf(objArr, objArr.length));
        Intrinsics.checkNotNullExpressionValue(quantityString, "getQuantityString(...)");
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return quantityString;
    }

    @NotNull
    /* renamed from: mapCardPadding-TDGSqEk, reason: not valid java name */
    public static final Modifier m280060mapCardPaddingTDGSqEk(@NotNull Modifier mapCardPadding, @NotNull ViewType screenState, float f14, InterfaceC3048a interfaceC3048a, int i14) {
        float fM134762p;
        Intrinsics.checkNotNullParameter(mapCardPadding, "$this$mapCardPadding");
        Intrinsics.checkNotNullParameter(screenState, "screenState");
        interfaceC3048a.mo12271u(1352375165);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1352375165, i14, -1, "com.expedia.productsearchresults.presentation.components.mapCardPadding (SearchResultsFloatingPill.kt:264)");
        }
        if (screenState == ViewType.SRP) {
            interfaceC3048a.mo12271u(-663646438);
            fM134762p = C18518c.f60317a.m48112A5(interfaceC3048a, C18518c.f60318b);
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(-663645550);
            fM134762p = C42759h.m134762p(C18518c.f60317a.m48112A5(interfaceC3048a, C18518c.f60318b) + f14);
            interfaceC3048a.mo12262r();
        }
        Modifier modifierThen = mapCardPadding.then(C1998d1.m7352o(mapCardPadding, 0.0f, 0.0f, 0.0f, mapCardPadding_TDGSqEk$lambda$0(C76886c.m240889c(C42759h.m134762p(C18518c.f60317a.m48136D5(interfaceC3048a, C18518c.f60318b) + fM134762p), C76914j.m240974n(300, 0, null, 6, null), SORT_AND_FILTER_ANIMATION_LABEL, null, interfaceC3048a, 432, 8)), 7, null));
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return modifierThen;
    }

    private static final float mapCardPadding_TDGSqEk$lambda$0(InterfaceC53426d3<C42759h> interfaceC53426d3) {
        return interfaceC53426d3.getValue().m134769v();
    }
}
