package com.expedia.productdetails.presentation.overlay;

import ah1.ChoreographyConfig;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.data.UniversalStateErrorKt;
import com.expedia.productdetails.data.ComponentPositionProvider;
import com.expedia.productdetails.data.UniversalDetailsState;
import com.expedia.productdetails.presentation.ProductDetailsAction;
import com.expedia.productdetails.template.ProductDetailsComponentId;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import lf2.AbstractC43754b;
import lf2.BottomBarInputConfig;
import org.jetbrains.annotations.NotNull;
import tz2.AbstractC74583o;

/* compiled from: ProductDetailsBottomBar.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001ae\u0010\u000f\u001a\u00020\t2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00002\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00072\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\t0\u00072\u0006\u0010\u000e\u001a\u00020\rH\u0003¢\u0006\u0004\b\u000f\u0010\u0010\u001a?\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u00112\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00072\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\t0\u0007H\u0001¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0013\u0010\u0018\u001a\u00020\u0017*\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019\"\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Ln0/d3;", "Lcom/expedia/productdetails/data/UniversalDetailsState;", "detailsState", "Lcom/expedia/productdetails/data/UniversalDetailsInputState;", "detailParamsState", "Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function1;", "Lcom/expedia/productdetails/presentation/ProductDetailsAction;", "", "onAction", "Llf2/b$f;", "onPropertyPriceSummarySheetAction", "Lah1/d;", "choreographyConfig", "LodgingBottomBar", "(Ln0/d3;Ln0/d3;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lah1/d;Landroidx/compose/runtime/a;II)V", "Llf2/b;", "bottomBarAction", "onProductDetailsAction", "handleActionToLaunchExternalComponent", "(Llf2/b;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "Ltz2/o;", "", "isUnitRatePlanEnabled", "(Ltz2/o;)Z", "Llf2/c;", "bottomBarInputConfig", "Llf2/c;", "product-details_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class ProductDetailsBottomBarKt {

    @NotNull
    private static final BottomBarInputConfig bottomBarInputConfig = new BottomBarInputConfig(true, true, true, true, true);

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0256  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x026f  */
    /* JADX WARN: Removed duplicated region for block: B:120:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01a2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LodgingBottomBar(kotlin.InterfaceC53426d3<com.expedia.productdetails.data.UniversalDetailsState> r32, final kotlin.InterfaceC53426d3<com.expedia.productdetails.data.UniversalDetailsInputState> r33, androidx.compose.p019ui.Modifier r34, final kotlin.jvm.functions.Function1<? super com.expedia.productdetails.presentation.ProductDetailsAction, kotlin.Unit> r35, final kotlin.jvm.functions.Function1<? super lf2.AbstractC43754b.f, kotlin.Unit> r36, final ah1.ChoreographyConfig r37, androidx.compose.runtime.InterfaceC3048a r38, final int r39, final int r40) {
        /*
            Method dump skipped, instructions count: 642
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.productdetails.presentation.overlay.ProductDetailsBottomBarKt.LodgingBottomBar(n0.d3, n0.d3, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, ah1.d, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean LodgingBottomBar$lambda$1$lambda$0(ComponentPositionProvider componentPositionProvider) {
        return !componentPositionProvider.getVisibleComponents().getValue().contains(ProductDetailsComponentId.UNIT_CATEGORIZATION.getIdentifier());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LodgingBottomBar$lambda$4$lambda$3$lambda$2(Function1 function1, Function1 function12, AbstractC43754b bottomBarAction) {
        Intrinsics.checkNotNullParameter(bottomBarAction, "bottomBarAction");
        handleActionToLaunchExternalComponent(bottomBarAction, function1, function12);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LodgingBottomBar$lambda$5(InterfaceC53426d3 interfaceC53426d3, InterfaceC53426d3 interfaceC53426d32, Modifier modifier, Function1 function1, Function1 function12, ChoreographyConfig choreographyConfig, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        LodgingBottomBar(interfaceC53426d3, interfaceC53426d32, modifier, function1, function12, choreographyConfig, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    public static final void handleActionToLaunchExternalComponent(@NotNull AbstractC43754b bottomBarAction, @NotNull Function1<? super ProductDetailsAction, Unit> onProductDetailsAction, @NotNull Function1<? super AbstractC43754b.f, Unit> onPropertyPriceSummarySheetAction) {
        ProductDetailsAction updateInfoDialogState;
        ProductDetailsAction scrollToComponent;
        Intrinsics.checkNotNullParameter(bottomBarAction, "bottomBarAction");
        Intrinsics.checkNotNullParameter(onProductDetailsAction, "onProductDetailsAction");
        Intrinsics.checkNotNullParameter(onPropertyPriceSummarySheetAction, "onPropertyPriceSummarySheetAction");
        if (bottomBarAction instanceof AbstractC43754b.CheckAvailabilityButtonHandler) {
            scrollToComponent = ProductDetailsAction.ShowCalendar.INSTANCE;
        } else {
            if (bottomBarAction instanceof AbstractC43754b.b) {
                throw new IllegalStateException("Invalid BottomBarExternalLaunch action in LodgingBottomBar. CheckoutButtonHandler is unsupported in PDP Container since BottomBarInputConfig.requestLodgingPrepareCheckoutFromSharedUi is false. BottomBarExternalLaunch.NavigateToLodgingCheckoutAction event should be used instead.");
            }
            if (bottomBarAction instanceof AbstractC43754b.i) {
                scrollToComponent = new ProductDetailsAction.ScrollToComponent(ProductDetailsComponentId.UNIT_CATEGORIZATION.getIdentifier());
            } else {
                if (bottomBarAction instanceof AbstractC43754b.NavigateToLodgingCheckoutAction) {
                    updateInfoDialogState = new ProductDetailsAction.NavigateToCheckout(((AbstractC43754b.NavigateToLodgingCheckoutAction) bottomBarAction).getData());
                } else if (bottomBarAction instanceof AbstractC43754b.Loading) {
                    updateInfoDialogState = new ProductDetailsAction.UpdatePrepareCheckoutLoadingState(((AbstractC43754b.Loading) bottomBarAction).getIsPrepareCheckoutLoading());
                } else if (bottomBarAction instanceof AbstractC43754b.Error) {
                    AbstractC43754b.Error cVar = (AbstractC43754b.Error) bottomBarAction;
                    updateInfoDialogState = new ProductDetailsAction.UpdatePrepareCheckoutErrorState(new UniversalDetailsState.PrepareCheckoutInteractionState.Error(UniversalStateErrorKt.toStateError(cVar.getThrowable()), cVar.m137471a()));
                } else {
                    if (bottomBarAction instanceof AbstractC43754b.f) {
                        onPropertyPriceSummarySheetAction.invoke(bottomBarAction);
                    } else if (bottomBarAction instanceof AbstractC43754b.ShowInfoDialog) {
                        AbstractC43754b.ShowInfoDialog gVar = (AbstractC43754b.ShowInfoDialog) bottomBarAction;
                        updateInfoDialogState = new ProductDetailsAction.UpdateInfoDialogState(new UniversalDetailsState.InfoDialogState(gVar.getHeader(), gVar.getBody()));
                    }
                    scrollToComponent = null;
                }
                scrollToComponent = updateInfoDialogState;
            }
        }
        if (scrollToComponent != null) {
            onProductDetailsAction.invoke(scrollToComponent);
        }
    }

    private static final boolean isUnitRatePlanEnabled(AbstractC74583o abstractC74583o) {
        return abstractC74583o.resolveExperiment(String.valueOf(TnLMVTValue.LEGACY_FALLBACK_DEPRECATED_ON_SUVR.getExperimentId())).isVariant1();
    }
}
