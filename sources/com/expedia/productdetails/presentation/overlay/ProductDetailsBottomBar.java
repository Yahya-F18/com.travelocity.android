package com.expedia.productdetails.presentation.overlay;

import ah1.ChoreographyConfig;
import android.content.res.Resources;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.platformfeatures.LineOfBusiness;
import com.expedia.data.UniversalLocalProviderKt;
import com.expedia.productdetails.C17195R;
import com.expedia.productdetails.data.UniversalDetailsInputState;
import com.expedia.productdetails.data.UniversalDetailsState;
import com.expedia.productdetails.presentation.ProductDetailsAction;
import com.expedia.productdetails.template.ProductDetailsComponent;
import com.expedia.productdetails.template.ProductDetailsComponentId;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ConditionArgument;
import kotlin.C53513x2;
import kotlin.EnumC73855f;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import lf2.AbstractC43754b;
import org.jetbrains.annotations.NotNull;
import p607t1.C71330i;
import rz2.C66903q;
import vj0.InterfaceC77835d;
import zg2.PriceSummaryBottomSheetState;

/* compiled from: ProductDetailsBottomBar.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003JO\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u00062\u0006\u0010\f\u001a\u00020\u000b2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\rH\u0017¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00138VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0018\u001a\u00020\u00178VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001c²\u0006\u000e\u0010\u001b\u001a\u00020\u001a8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lcom/expedia/productdetails/presentation/overlay/ProductDetailsBottomBar;", "Lcom/expedia/productdetails/template/ProductDetailsComponent;", "<init>", "()V", "Landroidx/compose/ui/Modifier;", "modifier", "Ln0/d3;", "Lcom/expedia/productdetails/data/UniversalDetailsState;", "detailsState", "Lcom/expedia/productdetails/data/UniversalDetailsInputState;", "detailsParamState", "Lah1/d;", "choreographyConfig", "Lkotlin/Function1;", "Lcom/expedia/productdetails/presentation/ProductDetailsAction;", "", "onAction", "ComponentView", "(Landroidx/compose/ui/Modifier;Ln0/d3;Ln0/d3;Lah1/d;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lcom/expedia/productdetails/template/ProductDetailsComponentId;", "getIdentifier", "()Lcom/expedia/productdetails/template/ProductDetailsComponentId;", ConditionArgument.JSON_PROPERTY_IDENTIFIER, "", "isEnabled", "()Z", "Lzg2/r;", "showPriceBlockDisplay", "product-details_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class ProductDetailsBottomBar extends ProductDetailsComponent {
    public static final int $stable = 0;

    private static final PriceSummaryBottomSheetState ComponentView$lambda$1(InterfaceC53449i1<PriceSummaryBottomSheetState> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ComponentView$lambda$10$lambda$9(InterfaceC53449i1 interfaceC53449i1) {
        interfaceC53449i1.setValue(ComponentView$lambda$1(interfaceC53449i1).m274272a(false, null, EnumC73855f.f298398i));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ComponentView$lambda$4$lambda$3(Function1 function1, ProductDetailsAction action) {
        Intrinsics.checkNotNullParameter(action, "action");
        function1.invoke(action);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ComponentView$lambda$6$lambda$5(InterfaceC53449i1 interfaceC53449i1, AbstractC43754b.f action) {
        Intrinsics.checkNotNullParameter(action, "action");
        interfaceC53449i1.setValue(ComponentView$lambda$1(interfaceC53449i1).m274272a(true, action.getRatePlan(), action.getLodgingTemplate()));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ComponentView$lambda$8$lambda$7(Function1 function1) {
        function1.invoke(new ProductDetailsAction.Scroll(0));
        return Unit.f159932a;
    }

    @Override // com.expedia.productdetails.template.ProductDetailsComponent
    public void ComponentView(@NotNull Modifier modifier, @NotNull InterfaceC53426d3<UniversalDetailsState> detailsState, @NotNull InterfaceC53426d3<UniversalDetailsInputState> detailsParamState, @NotNull ChoreographyConfig choreographyConfig, @NotNull final Function1<? super ProductDetailsAction, Unit> onAction, InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
        boolean z14;
        InterfaceC3048a interfaceC3048a2 = interfaceC3048a;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(detailsState, "detailsState");
        Intrinsics.checkNotNullParameter(detailsParamState, "detailsParamState");
        Intrinsics.checkNotNullParameter(choreographyConfig, "choreographyConfig");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        interfaceC3048a2.mo12271u(147440575);
        if (C3049b.m12463J()) {
            C3049b.m12472S(147440575, i14, -1, "com.expedia.productdetails.presentation.overlay.ProductDetailsBottomBar.ComponentView (ProductDetailsBottomBar.kt:50)");
        }
        interfaceC3048a2.mo12271u(-405276413);
        Object objMo12199O = interfaceC3048a2.mo12199O();
        InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
        if (objMo12199O == companion.m12453a()) {
            objMo12199O = C53513x2.m167685f(new PriceSummaryBottomSheetState(false, null, EnumC73855f.f298398i), null, 2, null);
            interfaceC3048a2.mo12187I(objMo12199O);
        }
        final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
        interfaceC3048a2.mo12262r();
        InterfaceC77835d interfaceC77835d = (InterfaceC77835d) interfaceC3048a2.mo12231e(C66903q.m209713L());
        if (interfaceC3048a2.mo12231e(UniversalLocalProviderKt.getLocalLobProvider()) == LineOfBusiness.HOTELS) {
            interfaceC3048a2.mo12271u(321653968);
            interfaceC3048a2.mo12271u(-405258579);
            z14 = (((i14 & 57344) ^ 24576) > 16384 && interfaceC3048a2.mo12268t(onAction)) || (i14 & 24576) == 16384;
            Object objMo12199O2 = interfaceC3048a2.mo12199O();
            if (z14 || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function1() { // from class: com.expedia.productdetails.presentation.overlay.f
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ProductDetailsBottomBar.ComponentView$lambda$4$lambda$3(onAction, (ProductDetailsAction) obj);
                    }
                };
                interfaceC3048a2.mo12187I(objMo12199O2);
            }
            Function1 function1 = (Function1) objMo12199O2;
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12271u(-405254523);
            Object objMo12199O3 = interfaceC3048a2.mo12199O();
            if (objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new Function1() { // from class: com.expedia.productdetails.presentation.overlay.g
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ProductDetailsBottomBar.ComponentView$lambda$6$lambda$5(interfaceC53449i1, (AbstractC43754b.f) obj);
                    }
                };
                interfaceC3048a2.mo12187I(objMo12199O3);
            }
            interfaceC3048a2.mo12262r();
            int i15 = i14 >> 3;
            int i16 = i14 << 6;
            ProductDetailsBottomBarKt.LodgingBottomBar(detailsState, detailsParamState, modifier, function1, (Function1) objMo12199O3, choreographyConfig, interfaceC3048a2, (i15 & 112) | (i15 & 14) | 24576 | (i16 & 896) | (ChoreographyConfig.f4220e << 15) | (i16 & 458752), 0);
            interfaceC3048a2.mo12262r();
        } else {
            interfaceC3048a2.mo12271u(322322638);
            String strM223057b = C71330i.m223057b(C17195R.string.select_a_room_instruction, interfaceC3048a2, 0);
            interfaceC3048a2.mo12271u(-405237541);
            z14 = (((i14 & 57344) ^ 24576) > 16384 && interfaceC3048a2.mo12268t(onAction)) || (i14 & 24576) == 16384;
            Object objMo12199O4 = interfaceC3048a2.mo12199O();
            if (z14 || objMo12199O4 == companion.m12453a()) {
                objMo12199O4 = new Function0() { // from class: com.expedia.productdetails.presentation.overlay.h
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ProductDetailsBottomBar.ComponentView$lambda$8$lambda$7(onAction);
                    }
                };
                interfaceC3048a2.mo12187I(objMo12199O4);
            }
            interfaceC3048a2.mo12262r();
            ProductDetailsBottomButtonKt.ProductDetailsBottomButton(true, strM223057b, modifier, (Function0) objMo12199O4, interfaceC3048a, ((i14 << 6) & 896) | 6, 0);
            interfaceC3048a2 = interfaceC3048a;
            interfaceC3048a2.mo12262r();
        }
        if (ComponentView$lambda$1(interfaceC53449i1).getRatePlan() != null) {
            PriceSummaryBottomSheetState priceSummaryBottomSheetStateComponentView$lambda$1 = ComponentView$lambda$1(interfaceC53449i1);
            interfaceC3048a2.mo12271u(-405222188);
            Object objMo12199O5 = interfaceC3048a2.mo12199O();
            if (objMo12199O5 == companion.m12453a()) {
                objMo12199O5 = new Function0() { // from class: com.expedia.productdetails.presentation.overlay.i
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ProductDetailsBottomBar.ComponentView$lambda$10$lambda$9(interfaceC53449i1);
                    }
                };
                interfaceC3048a2.mo12187I(objMo12199O5);
            }
            interfaceC3048a2.mo12262r();
            int i17 = i14 >> 3;
            PriceBlockDisplayKt.PriceBlockDisplay(detailsState, detailsParamState, onAction, (Function0) objMo12199O5, priceSummaryBottomSheetStateComponentView$lambda$1, interfaceC77835d, interfaceC3048a2, ((i14 >> 6) & 896) | (i17 & 112) | (i17 & 14) | 3072 | (PriceSummaryBottomSheetState.f361432d << 12));
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }

    @Override // com.expedia.productdetails.template.ProductDetailsComponent
    @NotNull
    public ProductDetailsComponentId getIdentifier() {
        return ProductDetailsComponentId.PRODUCT_BOTTOM_BAR;
    }

    @Override // com.expedia.productdetails.template.ProductDetailsComponent
    public boolean isEnabled() {
        return true;
    }
}
