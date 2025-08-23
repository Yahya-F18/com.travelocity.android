package com.expedia.productsearchresults.presentation;

import android.content.Context;
import android.content.res.Resources;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.platformfeatures.LineOfBusiness;
import com.expedia.bookings.sdui.dialog.TripsShareDialogViewModelImpl;
import com.expedia.cars.utils.Navigation;
import com.expedia.data.UniversalSearchParams;
import com.expedia.data.UniversalStateError;
import com.expedia.data.cars.CarUniversalSearchParams;
import com.expedia.navigation.ShoppingNavAction;
import com.expedia.productsearchresults.data.UniversalPropertiesInputState;
import com.expedia.productsearchresults.presentation.ProductSearchResultsAction;
import com.expedia.productsearchresults.template.ProductSearchResultsParams;
import com.expedia.template.ShoppingComponentManager;
import com.expedia.template.ShoppingScreenTemplateState;
import com.p063eg.shareduicomponents.lodging.C9324R;
import dc2.C21613g;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import nd3.EnumC54971t;
import nd3.EnumC54975x;
import okhttp3.internal.http2.Http2;
import org.jetbrains.annotations.NotNull;
import p662v4.C77246a;

/* compiled from: ProductSearchResultsScreen.kt */
@Metadata(m122959d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a7\u0010\b\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0001¢\u0006\u0004\b\b\u0010\t\u001a=\u0010\u000e\u001a\u00020\u00062\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00060\u0004H\u0001¢\u0006\u0004\b\u000e\u0010\u000f\u001aK\u0010\u0015\u001a\u00020\u00062\b\b\u0002\u0010\u0003\u001a\u00020\u00022\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000b\u001a\u00020\n2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00060\u0004H\u0001¢\u0006\u0004\b\u0015\u0010\u0016\u001a3\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u00172\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00060\u0004H\u0001¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u001f\u0010\u001d\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u001c\u001a\u00020\u001bH\u0003¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u0017\u0010\"\u001a\u00020!*\b\u0012\u0004\u0012\u00020 0\u001f¢\u0006\u0004\b\"\u0010#\u001a\u0013\u0010%\u001a\u00020!*\u0004\u0018\u00010$¢\u0006\u0004\b%\u0010&¨\u0006'²\u0006\u000e\u0010\u0014\u001a\u0004\u0018\u00010\u00138\nX\u008a\u0084\u0002"}, m122960d2 = {"Lcom/expedia/productsearchresults/presentation/ProductSearchResultsViewModel;", "viewModel", "Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function1;", "Lcom/expedia/navigation/ShoppingNavAction;", "", "onNavAction", "ProductSearchResultsRoute", "(Lcom/expedia/productsearchresults/presentation/ProductSearchResultsViewModel;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Lcom/expedia/productsearchresults/template/ProductSearchResultsParams;", Navigation.CAR_SEARCH_PARAMS, "Lcom/expedia/productsearchresults/presentation/ProductSearchResultsAction;", "onAction", "ProductSearchResultsWrapper", "(Landroidx/compose/ui/Modifier;Lcom/expedia/productsearchresults/template/ProductSearchResultsParams;Lcom/expedia/productsearchresults/presentation/ProductSearchResultsViewModel;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Lcom/expedia/template/ShoppingComponentManager;", "Lcom/expedia/productsearchresults/template/SearchResultsComponent;", "componentManager", "Lcom/expedia/template/ShoppingScreenTemplateState$SearchResultsTemplateState;", "templateState", "ProductSearchResultsScreen", "(Landroidx/compose/ui/Modifier;Lcom/expedia/template/ShoppingComponentManager;Lcom/expedia/template/ShoppingScreenTemplateState$SearchResultsTemplateState;Lcom/expedia/productsearchresults/template/ProductSearchResultsParams;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Lcom/expedia/data/UniversalSearchParams;", "searchParams", TripsShareDialogViewModelImpl.REFID_TOOLBAR, "(Lcom/expedia/productsearchresults/template/ProductSearchResultsParams;Lcom/expedia/data/UniversalSearchParams;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lcom/expedia/bookings/platformfeatures/LineOfBusiness;", "lobProvider", "createProductSearchResultsParams", "(Lcom/expedia/productsearchresults/presentation/ProductSearchResultsViewModel;Lcom/expedia/bookings/platformfeatures/LineOfBusiness;Landroidx/compose/runtime/a;I)Lcom/expedia/productsearchresults/template/ProductSearchResultsParams;", "Ln0/d3;", "Lcom/expedia/productsearchresults/presentation/ViewType;", "", "isSRP", "(Ln0/d3;)Z", "Lcom/expedia/data/UniversalStateError;", "isNetworkError", "(Lcom/expedia/data/UniversalStateError;)Z", "product-search-results_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class ProductSearchResultsScreenKt {
    /* JADX WARN: Removed duplicated region for block: B:26:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:70:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void ProductSearchResultsRoute(@org.jetbrains.annotations.NotNull final com.expedia.productsearchresults.presentation.ProductSearchResultsViewModel r15, androidx.compose.p019ui.Modifier r16, kotlin.jvm.functions.Function1<? super com.expedia.navigation.ShoppingNavAction, kotlin.Unit> r17, androidx.compose.runtime.InterfaceC3048a r18, final int r19, final int r20) {
        /*
            Method dump skipped, instructions count: 319
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.productsearchresults.presentation.ProductSearchResultsScreenKt.ProductSearchResultsRoute(com.expedia.productsearchresults.presentation.ProductSearchResultsViewModel, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProductSearchResultsRoute$lambda$1$lambda$0(ShoppingNavAction it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProductSearchResultsRoute$lambda$3$lambda$2(Function1 function1, ProductSearchResultsViewModel productSearchResultsViewModel) {
        function1.invoke(productSearchResultsViewModel.onProductSearchResultsAction(ProductSearchResultsAction.NavigateBack.INSTANCE));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProductSearchResultsRoute$lambda$4(ProductSearchResultsViewModel productSearchResultsViewModel, Modifier modifier, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        ProductSearchResultsRoute(productSearchResultsViewModel, modifier, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:120:0x02d0  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0321  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0331  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x034c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void ProductSearchResultsScreen(androidx.compose.p019ui.Modifier r25, @org.jetbrains.annotations.NotNull final com.expedia.template.ShoppingComponentManager<com.expedia.productsearchresults.template.SearchResultsComponent> r26, @org.jetbrains.annotations.NotNull final com.expedia.template.ShoppingScreenTemplateState.SearchResultsTemplateState r27, @org.jetbrains.annotations.NotNull com.expedia.productsearchresults.template.ProductSearchResultsParams r28, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super com.expedia.productsearchresults.presentation.ProductSearchResultsAction, kotlin.Unit> r29, androidx.compose.runtime.InterfaceC3048a r30, final int r31, final int r32) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 869
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.productsearchresults.presentation.ProductSearchResultsScreenKt.ProductSearchResultsScreen(androidx.compose.ui.Modifier, com.expedia.template.ShoppingComponentManager, com.expedia.template.ShoppingScreenTemplateState$SearchResultsTemplateState, com.expedia.productsearchresults.template.ProductSearchResultsParams, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ProductSearchResultsScreen$lambda$14$lambda$12$lambda$11$lambda$10 */
    public static final Unit m44991x13c2e392(Function1 function1) {
        function1.invoke(ProductSearchResultsAction.NavigateBack.INSTANCE);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProductSearchResultsScreen$lambda$15(Modifier modifier, ShoppingComponentManager shoppingComponentManager, ShoppingScreenTemplateState.SearchResultsTemplateState searchResultsTemplateState, ProductSearchResultsParams productSearchResultsParams, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        ProductSearchResultsScreen(modifier, shoppingComponentManager, searchResultsTemplateState, productSearchResultsParams, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    public static final void ProductSearchResultsWrapper(Modifier modifier, @NotNull final ProductSearchResultsParams params, @NotNull final ProductSearchResultsViewModel viewModel, @NotNull final Function1<? super ProductSearchResultsAction, Unit> onAction, InterfaceC3048a interfaceC3048a, final int i14, final int i15) throws Resources.NotFoundException {
        Modifier modifier2;
        int i16;
        Modifier modifier3;
        final Modifier modifier4;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-843930743);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
            modifier2 = modifier;
        } else if ((i14 & 6) == 0) {
            modifier2 = modifier;
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier2) ? 4 : 2) | i14;
        } else {
            modifier2 = modifier;
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(params) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(viewModel) ? 256 : 128;
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onAction) ? 2048 : 1024;
        }
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier4 = modifier2;
        } else {
            Modifier modifier5 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-843930743, i16, -1, "com.expedia.productsearchresults.presentation.ProductSearchResultsWrapper (ProductSearchResultsScreen.kt:89)");
            }
            ShoppingScreenTemplateState.SearchResultsTemplateState searchResultsTemplateStateProductSearchResultsWrapper$lambda$7$lambda$5 = ProductSearchResultsWrapper$lambda$7$lambda$5(C77246a.m242495c(viewModel.getTemplateState(), null, null, null, interfaceC3048aMo12172C, 0, 7));
            interfaceC3048aMo12172C.mo12271u(622520880);
            if (searchResultsTemplateStateProductSearchResultsWrapper$lambda$7$lambda$5 == null) {
                modifier3 = modifier5;
            } else {
                modifier3 = modifier5;
                ProductSearchResultsScreen(modifier3, viewModel.getComponentManager(), searchResultsTemplateStateProductSearchResultsWrapper$lambda$7$lambda$5, params, onAction, interfaceC3048aMo12172C, (i16 & 14) | (ShoppingScreenTemplateState.SearchResultsTemplateState.$stable << 6) | ((i16 << 6) & 7168) | ((i16 << 3) & 57344), 0);
                Unit unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier4 = modifier3;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.productsearchresults.presentation.i
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ProductSearchResultsScreenKt.ProductSearchResultsWrapper$lambda$8(modifier4, params, viewModel, onAction, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final ShoppingScreenTemplateState.SearchResultsTemplateState ProductSearchResultsWrapper$lambda$7$lambda$5(InterfaceC53426d3<ShoppingScreenTemplateState.SearchResultsTemplateState> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProductSearchResultsWrapper$lambda$8(Modifier modifier, ProductSearchResultsParams productSearchResultsParams, ProductSearchResultsViewModel productSearchResultsViewModel, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        ProductSearchResultsWrapper(modifier, productSearchResultsParams, productSearchResultsViewModel, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    public static final void Toolbar(@NotNull final ProductSearchResultsParams params, @NotNull final UniversalSearchParams searchParams, @NotNull final Function1<? super ProductSearchResultsAction, Unit> onAction, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        String mapSubtitle;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(searchParams, "searchParams");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-701698395);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(params) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(searchParams) : interfaceC3048aMo12172C.mo12203Q(searchParams) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onAction) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-701698395, i15, -1, "com.expedia.productsearchresults.presentation.Toolbar (ProductSearchResultsScreen.kt:178)");
            }
            Resources resources = ((Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g())).getResources();
            if (isSRP(params.getScreenState())) {
                interfaceC3048aMo12172C.mo12271u(977067819);
                String strE0 = CollectionsKt.m123302E0(searchParams.getDestinationDisplayNames(), null, null, null, 0, null, null, 63, null);
                EnumC54975x enumC54975x = EnumC54975x.f217496e;
                boolean z14 = false;
                EnumC54971t enumC54971t = EnumC54971t.f217475e;
                String string = resources.getString(C9324R.string.back_accessibility);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                interfaceC3048aMo12172C.mo12271u(-1769587004);
                if ((i15 & 896) == 256) {
                    z14 = true;
                }
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: com.expedia.productsearchresults.presentation.a
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ProductSearchResultsScreenKt.Toolbar$lambda$17$lambda$16(onAction);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                C21613g.m63508e(strE0, null, enumC54975x, enumC54971t, string, (Function0) objMo12199O, null, interfaceC3048aMo12172C, 3456, 66);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                boolean z15 = false;
                interfaceC3048aMo12172C.mo12271u(977473299);
                String strE02 = CollectionsKt.m123302E0(searchParams.getDestinationDisplayNames(), null, null, null, 0, null, null, 63, null);
                if (params.getMapTitle() != null && (searchParams instanceof CarUniversalSearchParams) && ((CarUniversalSearchParams) searchParams).isOneWayCarSearch()) {
                    strE02 = params.getMapTitle();
                    mapSubtitle = params.getMapSubtitle();
                } else {
                    mapSubtitle = null;
                }
                EnumC54975x enumC54975x2 = EnumC54975x.f217496e;
                String str = strE02;
                String str2 = mapSubtitle;
                EnumC54971t enumC54971t2 = EnumC54971t.f217475e;
                String string2 = resources.getString(C9324R.string.back_accessibility);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                interfaceC3048aMo12172C.mo12271u(-1769563260);
                if ((i15 & 896) == 256) {
                    z15 = true;
                }
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (z15 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function0() { // from class: com.expedia.productsearchresults.presentation.b
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ProductSearchResultsScreenKt.Toolbar$lambda$19$lambda$18(onAction);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                C21613g.m63508e(str, str2, enumC54975x2, enumC54971t2, string2, (Function0) objMo12199O2, null, interfaceC3048aMo12172C, 3456, 64);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.productsearchresults.presentation.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ProductSearchResultsScreenKt.Toolbar$lambda$20(params, searchParams, onAction, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Toolbar$lambda$17$lambda$16(Function1 function1) {
        function1.invoke(ProductSearchResultsAction.NavigateBack.INSTANCE);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Toolbar$lambda$19$lambda$18(Function1 function1) {
        function1.invoke(ProductSearchResultsAction.NavigateBack.INSTANCE);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Toolbar$lambda$20(ProductSearchResultsParams productSearchResultsParams, UniversalSearchParams universalSearchParams, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        Toolbar(productSearchResultsParams, universalSearchParams, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    private static final ProductSearchResultsParams createProductSearchResultsParams(ProductSearchResultsViewModel productSearchResultsViewModel, LineOfBusiness lineOfBusiness, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(1137980981);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1137980981, i14, -1, "com.expedia.productsearchresults.presentation.createProductSearchResultsParams (ProductSearchResultsScreen.kt:213)");
        }
        InterfaceC53426d3 interfaceC53426d3M242495c = C77246a.m242495c(productSearchResultsViewModel.getInputParams(), null, null, null, interfaceC3048a, 0, 7);
        InterfaceC53426d3 interfaceC53426d3M242495c2 = C77246a.m242495c(productSearchResultsViewModel.getPropertiesState(), null, null, null, interfaceC3048a, 0, 7);
        InterfaceC53426d3 interfaceC53426d3M242495c3 = C77246a.m242495c(productSearchResultsViewModel.getCurrentScreen(), null, null, null, interfaceC3048a, 0, 7);
        InterfaceC53426d3 interfaceC53426d3M242495c4 = C77246a.m242495c(productSearchResultsViewModel.getFilterPillAction(), null, null, null, interfaceC3048a, 0, 7);
        InterfaceC53426d3 interfaceC53426d3M242495c5 = C77246a.m242495c(productSearchResultsViewModel.getSortAndFilterState(), null, null, null, interfaceC3048a, 0, 7);
        InterfaceC53426d3 interfaceC53426d3M242495c6 = C77246a.m242495c(productSearchResultsViewModel.getMapCardHeightState(), null, null, null, interfaceC3048a, 0, 7);
        InterfaceC53426d3 interfaceC53426d3M242495c7 = C77246a.m242495c(productSearchResultsViewModel.getCollapsePlaybackState(), null, null, null, interfaceC3048a, 0, 7);
        ProductSearchResultsParams productSearchResultsParams = new ProductSearchResultsParams(interfaceC53426d3M242495c, interfaceC53426d3M242495c2, interfaceC53426d3M242495c3, interfaceC53426d3M242495c4, interfaceC53426d3M242495c5, interfaceC53426d3M242495c6, C77246a.m242495c(productSearchResultsViewModel.getSaveTripLoadingState(), null, null, null, interfaceC3048a, 0, 7), interfaceC53426d3M242495c7, C77246a.m242495c(productSearchResultsViewModel.getTripsViewDataState(), null, null, null, interfaceC3048a, 0, 7), productSearchResultsViewModel.getTripsViewDataHandler(), productSearchResultsViewModel.isOneKeyEnabled(), productSearchResultsViewModel.getOneKeyBannerInput(((UniversalPropertiesInputState) C77246a.m242495c(productSearchResultsViewModel.getInputParams(), null, null, null, interfaceC3048a, 0, 7).getValue()).getSearchParams(), lineOfBusiness), (String) C77246a.m242495c(productSearchResultsViewModel.getTitle(), null, null, null, interfaceC3048a, 0, 7).getValue(), (String) C77246a.m242495c(productSearchResultsViewModel.getSubtitle(), null, null, null, interfaceC3048a, 0, 7).getValue(), null, Http2.INITIAL_MAX_FRAME_SIZE, null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return productSearchResultsParams;
    }

    public static final boolean isNetworkError(UniversalStateError universalStateError) {
        return universalStateError instanceof UniversalStateError.NoConnectionError;
    }

    public static final boolean isSRP(@NotNull InterfaceC53426d3<? extends ViewType> interfaceC53426d3) {
        Intrinsics.checkNotNullParameter(interfaceC53426d3, "<this>");
        return interfaceC53426d3.getValue() == ViewType.SRP;
    }
}
