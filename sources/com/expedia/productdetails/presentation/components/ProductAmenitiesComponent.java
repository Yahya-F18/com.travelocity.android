package com.expedia.productdetails.presentation.components;

import ah1.ChoreographyConfig;
import android.content.res.Resources;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.productdetails.data.UniversalDetailsInputState;
import com.expedia.productdetails.data.UniversalDetailsInputStateKt;
import com.expedia.productdetails.data.UniversalDetailsState;
import com.expedia.productdetails.presentation.DevicePaddingModifiersKt;
import com.expedia.productdetails.presentation.ProductDetailsAction;
import com.expedia.productdetails.presentation.ProductDetailsIdentifiers;
import com.expedia.productdetails.template.ProductDetailsComponent;
import com.expedia.productdetails.template.ProductDetailsComponentId;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ConditionArgument;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.ProductIdentifierInput;
import md0.PropertySearchCriteriaInput;
import org.jetbrains.annotations.NotNull;
import p182dl.ProductAmenitiesQuery;
import p658v0.C76975c;
import p658v0.InterfaceC76973a;
import p662v4.C77246a;
import rl2.AbstractC65694d;
import rl2.C65702l;
import rl2.C65704n;
import sl2.C69277r;

/* compiled from: ProductAmenitiesComponent.kt */
@Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J[\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\u0014\b\u0002\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\f0\nH\u0003¢\u0006\u0004\b\u0012\u0010\u0013JO\u0010\u0019\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00142\u0006\u0010\t\u001a\u00020\b2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nH\u0017¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001e\u001a\u00020\u001b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dR\u0014\u0010 \u001a\u00020\u001f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b \u0010!¨\u0006#²\u0006\f\u0010\"\u001a\u00020\u001f8\nX\u008a\u0084\u0002"}, m122960d2 = {"Lcom/expedia/productdetails/presentation/components/ProductAmenitiesComponent;", "Lcom/expedia/productdetails/template/ProductDetailsComponent;", "<init>", "()V", "Lrl2/l;", "productAmenitiesViewModel", "Lmd0/jx2;", "productIdentifier", "Lah1/d;", "choreographyConfig", "Lkotlin/Function1;", "Lcom/expedia/productdetails/presentation/ProductDetailsAction;", "", "onAction", "Landroidx/compose/ui/Modifier;", "modifier", "Lrl2/d;", "productAmenitiesInteraction", "ProductAmenitiesComponentWrapper", "(Lrl2/l;Lmd0/jx2;Lah1/d;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Ln0/d3;", "Lcom/expedia/productdetails/data/UniversalDetailsState;", "detailsState", "Lcom/expedia/productdetails/data/UniversalDetailsInputState;", "detailsParamState", "ComponentView", "(Landroidx/compose/ui/Modifier;Ln0/d3;Ln0/d3;Lah1/d;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lcom/expedia/productdetails/template/ProductDetailsComponentId;", "getIdentifier", "()Lcom/expedia/productdetails/template/ProductDetailsComponentId;", ConditionArgument.JSON_PROPERTY_IDENTIFIER, "", "isEnabled", "()Z", "shouldScrollToRooms", "product-details_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class ProductAmenitiesComponent extends ProductDetailsComponent {
    public static final int $stable = 0;

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ComponentView$lambda$1(InterfaceC53426d3<Boolean> interfaceC53426d3) {
        return interfaceC53426d3.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ComponentView$lambda$4$lambda$3(InterfaceC53449i1 interfaceC53449i1, AbstractC65694d it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it instanceof AbstractC65694d.a) {
            interfaceC53449i1.setValue(Boolean.TRUE);
        }
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ComponentView$lambda$6$lambda$5(InterfaceC53449i1 interfaceC53449i1) {
        interfaceC53449i1.setValue(Boolean.FALSE);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:115:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0117  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void ProductAmenitiesComponentWrapper(final rl2.C65702l r21, final md0.ProductIdentifierInput r22, final ah1.ChoreographyConfig r23, final kotlin.jvm.functions.Function1<? super com.expedia.productdetails.presentation.ProductDetailsAction, kotlin.Unit> r24, androidx.compose.p019ui.Modifier r25, kotlin.jvm.functions.Function1<? super rl2.AbstractC65694d, kotlin.Unit> r26, androidx.compose.runtime.InterfaceC3048a r27, final int r28, final int r29) {
        /*
            Method dump skipped, instructions count: 486
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.productdetails.presentation.components.ProductAmenitiesComponent.ProductAmenitiesComponentWrapper(rl2.l, md0.jx2, ah1.d, kotlin.jvm.functions.Function1, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ProductAmenitiesQuery.Data ProductAmenitiesComponentWrapper$lambda$11$lambda$10(ProductAmenitiesQuery.Amenities amenities) {
        Intrinsics.checkNotNullParameter(amenities, "amenities");
        return new ProductAmenitiesQuery.Data(amenities);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProductAmenitiesComponentWrapper$lambda$12(ProductAmenitiesComponent productAmenitiesComponent, C65702l c65702l, ProductIdentifierInput productIdentifierInput, ChoreographyConfig choreographyConfig, Function1 function1, Modifier modifier, Function1 function12, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        productAmenitiesComponent.ProductAmenitiesComponentWrapper(c65702l, productIdentifierInput, choreographyConfig, function1, modifier, function12, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProductAmenitiesComponentWrapper$lambda$8$lambda$7(AbstractC65694d it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    @Override // com.expedia.productdetails.template.ProductDetailsComponent
    public void ComponentView(@NotNull Modifier modifier, @NotNull InterfaceC53426d3<UniversalDetailsState> detailsState, @NotNull final InterfaceC53426d3<UniversalDetailsInputState> detailsParamState, @NotNull ChoreographyConfig choreographyConfig, @NotNull final Function1<? super ProductDetailsAction, Unit> onAction, InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(detailsState, "detailsState");
        Intrinsics.checkNotNullParameter(detailsParamState, "detailsParamState");
        Intrinsics.checkNotNullParameter(choreographyConfig, "choreographyConfig");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        interfaceC3048a.mo12271u(-44928497);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-44928497, i14, -1, "com.expedia.productdetails.presentation.components.ProductAmenitiesComponent.ComponentView (ProductAmenitiesComponent.kt:48)");
        }
        interfaceC3048a.mo12271u(-2104509069);
        Object objMo12199O = interfaceC3048a.mo12199O();
        InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
        if (objMo12199O == companion.m12453a()) {
            objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
            interfaceC3048a.mo12187I(objMo12199O);
        }
        final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
        interfaceC3048a.mo12262r();
        C65702l c65702lM205906b = C65704n.m205906b(interfaceC3048a, 0);
        InterfaceC53426d3 interfaceC53426d3M242495c = C77246a.m242495c(c65702lM205906b.m205901o3(), null, null, null, interfaceC3048a, 0, 7);
        Boolean boolValueOf = Boolean.valueOf(ComponentView$lambda$1(interfaceC53426d3M242495c));
        interfaceC3048a.mo12271u(-2104500819);
        boolean zMo12268t = interfaceC3048a.mo12268t(interfaceC53426d3M242495c) | ((((57344 & i14) ^ 24576) > 16384 && interfaceC3048a.mo12268t(onAction)) || (i14 & 24576) == 16384) | interfaceC3048a.mo12203Q(c65702lM205906b);
        Object objMo12199O2 = interfaceC3048a.mo12199O();
        if (zMo12268t || objMo12199O2 == companion.m12453a()) {
            objMo12199O2 = new ProductAmenitiesComponent$ComponentView$1$1(onAction, c65702lM205906b, interfaceC53426d3M242495c, null);
            interfaceC3048a.mo12187I(objMo12199O2);
        }
        interfaceC3048a.mo12262r();
        C90423g0.m167427g(boolValueOf, (Function2) objMo12199O2, interfaceC3048a, 0);
        Modifier modifierM15206a = C3519q2.m15206a(DevicePaddingModifiersKt.m280044pdpContainerComponentHorizontalPadding3ABfNKs$default(DevicePaddingModifiersKt.m280046pdpContainerComponentTopPadding3ABfNKs$default(modifier, 0.0f, 1, null), 0.0f, 1, null), ProductDetailsIdentifiers.TEST_TAG_AMENITIES);
        ProductIdentifierInput productIdentifierInput = UniversalDetailsInputStateKt.getProductIdentifierInput(detailsParamState.getValue());
        interfaceC3048a.mo12271u(-2104475643);
        Object objMo12199O3 = interfaceC3048a.mo12199O();
        if (objMo12199O3 == companion.m12453a()) {
            objMo12199O3 = new Function1() { // from class: com.expedia.productdetails.presentation.components.v0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ProductAmenitiesComponent.ComponentView$lambda$4$lambda$3(interfaceC53449i1, (AbstractC65694d) obj);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O3);
        }
        interfaceC3048a.mo12262r();
        int i15 = i14 >> 3;
        ProductAmenitiesComponentWrapper(c65702lM205906b, productIdentifierInput, choreographyConfig, onAction, modifierM15206a, (Function1) objMo12199O3, interfaceC3048a, 196608 | C65702l.f263656e | (ChoreographyConfig.f4220e << 6) | (i15 & 896) | (i15 & 7168) | ((i14 << 3) & 3670016), 0);
        if (((Boolean) interfaceC53449i1.getValue()).booleanValue()) {
            final PropertySearchCriteriaInput propertySearchCriteriaInputM146515a = UniversalDetailsInputStateKt.getPropertySearchCriteriaInput(detailsParamState.getValue()).m146515a();
            if (propertySearchCriteriaInputM146515a != null) {
                InterfaceC76973a interfaceC76973aM241308e = C76975c.m241308e(-952032292, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.productdetails.presentation.components.ProductAmenitiesComponent.ComponentView.3
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a2, Integer num) {
                        invoke(interfaceC3048a2, num.intValue());
                        return Unit.f159932a;
                    }

                    public final void invoke(InterfaceC3048a interfaceC3048a2, int i16) {
                        if ((i16 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                            interfaceC3048a2.mo12256p();
                            return;
                        }
                        if (C3049b.m12463J()) {
                            C3049b.m12472S(-952032292, i16, -1, "com.expedia.productdetails.presentation.components.ProductAmenitiesComponent.ComponentView.<anonymous> (ProductAmenitiesComponent.kt:84)");
                        }
                        LocationComponentKt.ProductUGCReviewsOverlay(detailsParamState, propertySearchCriteriaInputM146515a, null, "AmenitySection", onAction, interfaceC3048a2, 3072, 4);
                        if (C3049b.m12463J()) {
                            C3049b.m12471R();
                        }
                    }
                }, interfaceC3048a, 54);
                interfaceC3048a.mo12271u(-2104445515);
                Object objMo12199O4 = interfaceC3048a.mo12199O();
                if (objMo12199O4 == companion.m12453a()) {
                    objMo12199O4 = new Function0() { // from class: com.expedia.productdetails.presentation.components.w0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ProductAmenitiesComponent.ComponentView$lambda$6$lambda$5(interfaceC53449i1);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O4);
                }
                interfaceC3048a.mo12262r();
                C69277r.m216373d(null, null, interfaceC76973aM241308e, null, (Function0) objMo12199O4, interfaceC3048a, 24960, 11);
            } else {
                interfaceC53449i1.setValue(Boolean.FALSE);
            }
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }

    @Override // com.expedia.productdetails.template.ProductDetailsComponent
    @NotNull
    public ProductDetailsComponentId getIdentifier() {
        return ProductDetailsComponentId.PRODUCT_AMENITIES;
    }

    @Override // com.expedia.productdetails.template.ProductDetailsComponent
    /* renamed from: isEnabled */
    public boolean getIsEnabled() {
        return true;
    }
}
