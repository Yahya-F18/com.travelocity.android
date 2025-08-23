package com.expedia.productsearchresults.presentation.components;

import androidx.compose.animation.AbstractC1840u;
import androidx.compose.animation.C1811f;
import androidx.compose.animation.C1836s;
import androidx.compose.animation.InterfaceC1813g;
import androidx.compose.foundation.C2258n;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.material.C2813t;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cd2.AbstractC7950q2;
import cd2.C7890d3;
import cd2.SortAndFilterFloatingPillConfig;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.platformfeatures.LineOfBusiness;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.data.CountValue;
import com.expedia.data.UniversalLocalProviderKt;
import com.expedia.data.UniversalSearchParams;
import com.expedia.productsearchresults.C17423R;
import com.expedia.productsearchresults.data.UniversalPropertiesInputStateKt;
import com.expedia.productsearchresults.presentation.ProductSearchResultsAction;
import com.expedia.productsearchresults.presentation.ProductSearchResultsScreenKt;
import com.expedia.productsearchresults.presentation.components.SearchResultsFloatingPill;
import com.expedia.productsearchresults.template.ProductSearchResultsParams;
import com.expedia.productsearchresults.template.SearchResultsComponent;
import com.expedia.productsearchresults.template.SearchResultsComponentId;
import com.expedia.productsearchresults.utils.ProductSearchResultsIdentifiers;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ConditionArgument;
import db3.C21575f;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.C20502s;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.vr0;
import org.jetbrains.annotations.NotNull;
import p607t1.C71330i;
import p658v0.C76975c;
import rz2.C66903q;
import td2.LodgingPropertiesInputState;
import tz2.C74592x;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import vj0.InterfaceC77835d;
import vz2.AbstractC78634e;
import zq1.C88283u;

/* compiled from: SearchResultsFloatingPill.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0003¢\u0006\u0004\b\t\u0010\nJ+\u0010\u0010\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\b0\rH\u0003¢\u0006\u0004\b\u0010\u0010\u0011J;\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u00062\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\b0\rH\u0017¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0017R\u001a\u0010\u001c\u001a\u00020\u00068@X\u0081\u0004¢\u0006\f\u0012\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0018\u0010\u0019R\u0014\u0010 \u001a\u00020\u001d8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001fR\u0014\u0010!\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\u0019¨\u0006\""}, m122960d2 = {"Lcom/expedia/productsearchresults/presentation/components/SearchResultsFloatingPill;", "Lcom/expedia/productsearchresults/template/SearchResultsComponent;", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "<init>", "(Lcom/expedia/bookings/tnl/TnLEvaluator;)V", "", "show", "", ProductSearchResultsIdentifiers.TEST_TAG_ADD_A_PLACE, "(ZLandroidx/compose/runtime/a;I)V", "Lcom/expedia/productsearchresults/template/ProductSearchResultsParams;", "stateParams", "Lkotlin/Function1;", "Lcom/expedia/productsearchresults/presentation/ProductSearchResultsAction;", "onAction", "MapListPill", "(Lcom/expedia/productsearchresults/template/ProductSearchResultsParams;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Landroidx/compose/ui/Modifier;", "modifier", "choreographyEnabled", "ComponentView", "(Landroidx/compose/ui/Modifier;Lcom/expedia/productsearchresults/template/ProductSearchResultsParams;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "isCustomPlaceEnabled$product_search_results_release", "()Z", "isCustomPlaceEnabled$product_search_results_release$annotations", "()V", "isCustomPlaceEnabled", "Lcom/expedia/productsearchresults/template/SearchResultsComponentId;", "getIdentifier", "()Lcom/expedia/productsearchresults/template/SearchResultsComponentId;", ConditionArgument.JSON_PROPERTY_IDENTIFIER, "isEnabled", "product-search-results_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class SearchResultsFloatingPill extends SearchResultsComponent {
    public static final int $stable = 8;

    @NotNull
    private final TnLEvaluator tnLEvaluator;

    public SearchResultsFloatingPill(@NotNull TnLEvaluator tnLEvaluator) {
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        this.tnLEvaluator = tnLEvaluator;
    }

    private final void AddAPlaceContent(final boolean z14, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1048378856);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12274v(z14) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1048378856, i15, -1, "com.expedia.productsearchresults.presentation.components.SearchResultsFloatingPill.AddAPlaceContent (SearchResultsFloatingPill.kt:152)");
            }
            final InterfaceC77835d interfaceC77835d = (InterfaceC77835d) interfaceC3048aMo12172C.mo12231e(C66903q.m209713L());
            if (((LineOfBusiness) interfaceC3048aMo12172C.mo12231e(UniversalLocalProviderKt.getLocalLobProvider())) == LineOfBusiness.HOTELS) {
                AbstractC1840u abstractC1840uM6522o = C1836s.m6522o(null, 0.0f, 3, null);
                InterfaceC3070c.Companion companion = InterfaceC3070c.INSTANCE;
                C1811f.m6367g(z14, null, abstractC1840uM6522o.m6605c(C1836s.m6516i(null, companion.m12808k(), false, null, 13, null)), C1836s.m6524q(null, 0.0f, 3, null).m6615c(C1836s.m6530w(null, companion.m12808k(), false, null, 13, null)), null, C76975c.m241308e(1189478613, true, new Function3<InterfaceC1813g, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.productsearchresults.presentation.components.SearchResultsFloatingPill.AddAPlaceContent.1

                    /* compiled from: SearchResultsFloatingPill.kt */
                    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                    @SourceDebugExtension
                    /* renamed from: com.expedia.productsearchresults.presentation.components.SearchResultsFloatingPill$AddAPlaceContent$1$1, reason: invalid class name */
                    public static final class AnonymousClass1 implements Function2<InterfaceC3048a, Integer, Unit> {
                        final /* synthetic */ InterfaceC77835d $signalProvider;

                        public AnonymousClass1(InterfaceC77835d interfaceC77835d) {
                            this.$signalProvider = interfaceC77835d;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$1$lambda$0(InterfaceC77835d interfaceC77835d) {
                            interfaceC77835d.publish(C88283u.f365319a);
                            return Unit.f159932a;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                            invoke(interfaceC3048a, num.intValue());
                            return Unit.f159932a;
                        }

                        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
                            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                                interfaceC3048a.mo12256p();
                                return;
                            }
                            if (C3049b.m12463J()) {
                                C3049b.m12472S(-863533687, i14, -1, "com.expedia.productsearchresults.presentation.components.SearchResultsFloatingPill.AddAPlaceContent.<anonymous>.<anonymous> (SearchResultsFloatingPill.kt:164)");
                            }
                            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, ProductSearchResultsIdentifiers.TEST_TAG_ADD_A_PLACE);
                            C18518c c18518c = C18518c.f60317a;
                            int i15 = C18518c.f60318b;
                            Modifier modifierM7352o = C1998d1.m7352o(modifierM15206a, c18518c.m48128C5(interfaceC3048a, i15), 0.0f, 0.0f, 0.0f, 14, null);
                            interfaceC3048a.mo12271u(1166759633);
                            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.$signalProvider);
                            final InterfaceC77835d interfaceC77835d = this.$signalProvider;
                            Object objMo12199O = interfaceC3048a.mo12199O();
                            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                                objMo12199O = new Function0() { // from class: com.expedia.productsearchresults.presentation.components.m
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return SearchResultsFloatingPill.C174481.AnonymousClass1.invoke$lambda$1$lambda$0(interfaceC77835d);
                                    }
                                };
                                interfaceC3048a.mo12187I(objMo12199O);
                            }
                            interfaceC3048a.mo12262r();
                            C2813t.m11183a(C2258n.m8471d(modifierM7352o, false, null, null, (Function0) objMo12199O, 7, null), C2329e.m8718b(50), 0L, 0L, null, c18518c.m48278V3(interfaceC3048a, i15), ComposableSingletons$SearchResultsFloatingPillKt.INSTANCE.m280058getLambda1$product_search_results_release(), interfaceC3048a, 1572864, 28);
                            if (C3049b.m12463J()) {
                                C3049b.m12471R();
                            }
                        }
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1813g interfaceC1813g, InterfaceC3048a interfaceC3048a2, Integer num) {
                        invoke(interfaceC1813g, interfaceC3048a2, num.intValue());
                        return Unit.f159932a;
                    }

                    public final void invoke(InterfaceC1813g AnimatedVisibility, InterfaceC3048a interfaceC3048a2, int i16) {
                        Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                        if (C3049b.m12463J()) {
                            C3049b.m12472S(1189478613, i16, -1, "com.expedia.productsearchresults.presentation.components.SearchResultsFloatingPill.AddAPlaceContent.<anonymous> (SearchResultsFloatingPill.kt:163)");
                        }
                        C21575f.m63405d(null, C76975c.m241308e(-863533687, true, new AnonymousClass1(interfaceC77835d), interfaceC3048a2, 54), interfaceC3048a2, 48, 1);
                        if (C3049b.m12463J()) {
                            C3049b.m12471R();
                        }
                    }
                }, interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, (i15 & 14) | 200064, 18);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.productsearchresults.presentation.components.l
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SearchResultsFloatingPill.AddAPlaceContent$lambda$3(this.f54626d, z14, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AddAPlaceContent$lambda$3(SearchResultsFloatingPill searchResultsFloatingPill, boolean z14, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        searchResultsFloatingPill.AddAPlaceContent(z14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    private final void MapListPill(final ProductSearchResultsParams productSearchResultsParams, final Function1<? super ProductSearchResultsAction, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1664950301);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(productSearchResultsParams) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1664950301, i15, -1, "com.expedia.productsearchresults.presentation.components.SearchResultsFloatingPill.MapListPill (SearchResultsFloatingPill.kt:212)");
            }
            final InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U()));
            Modifier modifierM280060mapCardPaddingTDGSqEk = SearchResultsFloatingPillKt.m280060mapCardPaddingTDGSqEk(C3519q2.m15206a(Modifier.INSTANCE, ProductSearchResultsIdentifiers.TEST_TAG_FILTER_PILL), productSearchResultsParams.getScreenState().getValue(), C20502s.m59796c(productSearchResultsParams.getMapCardHeightState().getValue().intValue(), null, interfaceC3048aMo12172C, 0, 1), interfaceC3048aMo12172C, 6);
            SortAndFilterFloatingPillConfig sortAndFilterFloatingPillConfig = new SortAndFilterFloatingPillConfig(productSearchResultsParams.getSortAndFilterState().getValue().getShowMapPill(), false, productSearchResultsParams.getSortAndFilterState().getValue().getShowFiltersOnListMode(), productSearchResultsParams.getSortAndFilterState().getValue().getShowFiltersOnMapMode(), productSearchResultsParams.getSearchParamsState().getValue().getSearchParams().getFilterParams().getSelections().size(), productSearchResultsParams.getFloatingPillAction().getValue().getFilterTitle(), C71330i.m223057b(C17423R.string.map_button_map, interfaceC3048aMo12172C, 0), C71330i.m223057b(C17423R.string.map_button_list, interfaceC3048aMo12172C, 0), SearchResultsFloatingPillKt.getContentDescriptionMap(interfaceC3048aMo12172C, 0), SearchResultsFloatingPillKt.getContentDescriptionList(interfaceC3048aMo12172C, 0), SearchResultsFloatingPillKt.getContentDescriptionFilterCount(productSearchResultsParams.getFloatingPillAction().getValue().getFilterTitle(), productSearchResultsParams.getSearchParamsState().getValue().getSearchParams().getFilterParams().getSelections().size(), interfaceC3048aMo12172C, 0));
            interfaceC3048aMo12172C.mo12271u(96909422);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(interfaceC74590vM234673a) | interfaceC3048aMo12172C.mo12203Q(productSearchResultsParams) | ((i15 & 112) == 32);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: com.expedia.productsearchresults.presentation.components.j
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return SearchResultsFloatingPill.MapListPill$lambda$5$lambda$4(interfaceC74590vM234673a, productSearchResultsParams, function1, (AbstractC7950q2) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C7890d3.m32409s(modifierM280060mapCardPaddingTDGSqEk, sortAndFilterFloatingPillConfig, (Function1) objMo12199O, interfaceC3048aMo12172C, SortAndFilterFloatingPillConfig.f40788l << 3, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.productsearchresults.presentation.components.k
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SearchResultsFloatingPill.MapListPill$lambda$6(this.f54622d, productSearchResultsParams, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MapListPill$lambda$5$lambda$4(InterfaceC74590v interfaceC74590v, ProductSearchResultsParams productSearchResultsParams, Function1 function1, AbstractC7950q2 it) {
        vr0 eventType;
        Intrinsics.checkNotNullParameter(it, "it");
        if (Intrinsics.m123810e(it, AbstractC7950q2.a.f40805a)) {
            ClientSideAnalytics analytics = productSearchResultsParams.getFloatingPillAction().getValue().getAnalytics();
            String strName = null;
            String referrerId = analytics != null ? analytics.getReferrerId() : null;
            String str = referrerId == null ? "" : referrerId;
            ClientSideAnalytics analytics2 = productSearchResultsParams.getFloatingPillAction().getValue().getAnalytics();
            String linkName = analytics2 != null ? analytics2.getLinkName() : null;
            String str2 = linkName == null ? "" : linkName;
            ClientSideAnalytics analytics3 = productSearchResultsParams.getFloatingPillAction().getValue().getAnalytics();
            if (analytics3 != null && (eventType = analytics3.getEventType()) != null) {
                strName = eventType.name();
            }
            InterfaceC74590v.a.m234672f(interfaceC74590v, str, str2, strName == null ? "" : strName, null, 8, null);
            function1.invoke(ProductSearchResultsAction.NavigateToSearchFilters.INSTANCE);
        } else if (Intrinsics.m123810e(it, AbstractC7950q2.c.f40807a)) {
            function1.invoke(new ProductSearchResultsAction.NavigateMapOrList(true));
        } else {
            if (!Intrinsics.m123810e(it, AbstractC7950q2.b.f40806a)) {
                throw new NoWhenBranchMatchedException();
            }
            function1.invoke(new ProductSearchResultsAction.NavigateMapOrList(false));
        }
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MapListPill$lambda$6(SearchResultsFloatingPill searchResultsFloatingPill, ProductSearchResultsParams productSearchResultsParams, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        searchResultsFloatingPill.MapListPill(productSearchResultsParams, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    @Override // com.expedia.productsearchresults.template.SearchResultsComponent
    public void ComponentView(@NotNull Modifier modifier, @NotNull ProductSearchResultsParams stateParams, boolean z14, @NotNull Function1<? super ProductSearchResultsAction, Unit> onAction, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(stateParams, "stateParams");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        interfaceC3048a.mo12271u(-1021421833);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1021421833, i14, -1, "com.expedia.productsearchresults.presentation.components.SearchResultsFloatingPill.ComponentView (SearchResultsFloatingPill.kt:99)");
        }
        UniversalSearchParams searchParams = stateParams.getSearchParamsState().getValue().getSearchParams();
        List<CountValue> paginationParams = stateParams.getSearchParamsState().getValue().getPaginationParams();
        AbstractC78634e batching = stateParams.getSearchParamsState().getValue().getBatching();
        interfaceC3048a.mo12271u(272295938);
        boolean zMo12268t = interfaceC3048a.mo12268t(searchParams) | interfaceC3048a.mo12268t(paginationParams) | interfaceC3048a.mo12268t(batching);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = C53513x2.m167685f(UniversalPropertiesInputStateKt.getLodgingPropertiesInputState(searchParams, paginationParams, batching), null, 2, null);
            interfaceC3048a.mo12187I(objMo12199O);
        }
        InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
        interfaceC3048a.mo12262r();
        if (stateParams.getPropertiesState().getValue().getProductSearchResultsError() == null) {
            Modifier modifierM7571f = C2043r1.m7571f(modifier, 0.0f, 1, null);
            InterfaceC3070c.Companion companion = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7571f);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.mo12169B()) {
                interfaceC3048a.mo12213V(function0M14357a);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.mo12169B() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2024l c2024l = C2024l.f10204a;
            LodgingPropertiesInputState lodgingPropertiesInputState = (LodgingPropertiesInputState) interfaceC53449i1.getValue();
            int i15 = i14 >> 6;
            int i16 = i15 & 112;
            SearchResultsFloatingPillKt.ProductSearchResultsSortFilter(lodgingPropertiesInputState, onAction, interfaceC3048a, LodgingPropertiesInputState.f289511h | i16);
            interfaceC3048a.mo12271u(293912318);
            if (stateParams.getFloatingPillAction().getValue().getShow()) {
                Modifier modifierMo7508d = c2024l.mo7508d(modifier, companion.m12799b());
                InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), companion.m12809l(), interfaceC3048a, 0);
                int iM167445a2 = C53447i.m167445a(interfaceC3048a, 0);
                InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a.mo12239i();
                Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a, modifierMo7508d);
                Function0<InterfaceC3377c> function0M14357a2 = companion2.m14357a();
                if (interfaceC3048a.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048a.mo12250n();
                if (interfaceC3048a.mo12169B()) {
                    interfaceC3048a.mo12213V(function0M14357a2);
                } else {
                    interfaceC3048a.mo12241j();
                }
                InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048a);
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7537b, companion2.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion2.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion2.m14358b();
                if (interfaceC3048aM167455a2.mo12169B() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                    interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                    interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                }
                C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion2.m14362f());
                C2038p1 c2038p1 = C2038p1.f10238a;
                MapListPill(stateParams, onAction, interfaceC3048a, ((i14 >> 3) & 14) | i16 | (i15 & 896));
                interfaceC3048a.mo12271u(828875371);
                if (isCustomPlaceEnabled$product_search_results_release()) {
                    AddAPlaceContent(!ProductSearchResultsScreenKt.isSRP(stateParams.getScreenState()), interfaceC3048a, (i14 >> 9) & 112);
                }
                interfaceC3048a.mo12262r();
                interfaceC3048a.mo12244l();
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12244l();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }

    @Override // com.expedia.productsearchresults.template.SearchResultsComponent
    @NotNull
    public SearchResultsComponentId getIdentifier() {
        return SearchResultsComponentId.PRODUCTS_MAP_LIST_FLOATING_PILL;
    }

    public final boolean isCustomPlaceEnabled$product_search_results_release() {
        return this.tnLEvaluator.isVariant(TnLMVTValue.CUSTOM_PLACE_ON_SRP_MAP, true);
    }

    @Override // com.expedia.productsearchresults.template.SearchResultsComponent
    public boolean isEnabled() {
        return true;
    }

    public static /* synthetic */ void isCustomPlaceEnabled$product_search_results_release$annotations() {
    }
}
