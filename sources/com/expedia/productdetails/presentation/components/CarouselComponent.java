package com.expedia.productdetails.presentation.components;

import ah1.ChoreographyConfig;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import aw3.InterfaceC5625s0;
import com.expedia.productdetails.data.UniversalDetailsInputState;
import com.expedia.productdetails.data.UniversalDetailsInputStateKt;
import com.expedia.productdetails.data.UniversalDetailsState;
import com.expedia.productdetails.presentation.ProductDetailsAction;
import com.expedia.productdetails.presentation.ProductDetailsIdentifiers;
import com.expedia.productdetails.presentation.components.CarouselComponent;
import com.expedia.productdetails.template.ProductDetailsComponent;
import com.expedia.productdetails.template.ProductDetailsComponentId;
import com.expedia.productdetails.template.view.ProductTemplateComponentWrapperKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ConditionArgument;
import fm2.C27606t0;
import fm2.C27616w1;
import fm2.ProductCarouselConfigState;
import java.util.List;
import java.util.Map;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ls.ProductGalleryQuery;
import ma.AbstractC46511z;
import ma.C46463b;
import ma.C46498s0;
import md0.ProductIdentifierInput;
import ms.C53112b;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import p658v0.InterfaceC76973a;
import p662v4.C77246a;
import ps.C60913a;
import uz2.AbstractC76863d;
import yn2.C85777a;
import yn2.C85779c;

/* compiled from: CarouselComponent.kt */
@Metadata(m122959d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J=\u0010\u000e\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b2\b\b\u0002\u0010\r\u001a\u00020\fH\u0003¢\u0006\u0004\b\u000e\u0010\u000fJO\u0010\u0017\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00102\u0006\u0010\u0016\u001a\u00020\u00152\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bH\u0017¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001c\u001a\u00020\u00198VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001e\u001a\u00020\u001d8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001f¨\u0006 "}, m122960d2 = {"Lcom/expedia/productdetails/presentation/components/CarouselComponent;", "Lcom/expedia/productdetails/template/ProductDetailsComponent;", "<init>", "()V", "Lyn2/a;", "carouselVM", "Lmd0/jx2;", "productIdentifier", "Lkotlin/Function1;", "Lcom/expedia/productdetails/presentation/ProductDetailsAction;", "", "onAction", "Landroidx/compose/ui/Modifier;", "modifier", "CarouselComponentWrapper", "(Lyn2/a;Lmd0/jx2;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "Ln0/d3;", "Lcom/expedia/productdetails/data/UniversalDetailsState;", "detailsState", "Lcom/expedia/productdetails/data/UniversalDetailsInputState;", "detailsParamState", "Lah1/d;", "choreographyConfig", "ComponentView", "(Landroidx/compose/ui/Modifier;Ln0/d3;Ln0/d3;Lah1/d;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lcom/expedia/productdetails/template/ProductDetailsComponentId;", "getIdentifier", "()Lcom/expedia/productdetails/template/ProductDetailsComponentId;", ConditionArgument.JSON_PROPERTY_IDENTIFIER, "", "isEnabled", "()Z", "product-details_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class CarouselComponent extends ProductDetailsComponent {
    public static final int $stable = 0;

    /* compiled from: CarouselComponent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expedia.productdetails.presentation.components.CarouselComponent$CarouselComponentWrapper$1 */
    public static final class C172231 implements Function2<InterfaceC3048a, Integer, Unit> {
        final /* synthetic */ C85777a $carouselVM;
        final /* synthetic */ Modifier $modifier;
        final /* synthetic */ Function1<ProductDetailsAction, Unit> $onAction;
        final /* synthetic */ ProductIdentifierInput $productIdentifier;
        final /* synthetic */ CarouselComponent this$0;

        /* JADX WARN: Multi-variable type inference failed */
        public C172231(Modifier modifier, CarouselComponent carouselComponent, Function1<? super ProductDetailsAction, Unit> function1, C85777a c85777a, ProductIdentifierInput productIdentifierInput) {
            this.$modifier = modifier;
            this.this$0 = carouselComponent;
            this.$onAction = function1;
            this.$carouselVM = c85777a;
            this.$productIdentifier = productIdentifierInput;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final ProductGalleryQuery.Data invoke$lambda$3$lambda$2(ProductGalleryQuery.ProductGallery productGallery) {
            Intrinsics.checkNotNullParameter(productGallery, "productGallery");
            return new ProductGalleryQuery.Data(productGallery);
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
                C3049b.m12472S(134670253, i14, -1, "com.expedia.productdetails.presentation.components.CarouselComponent.CarouselComponentWrapper.<anonymous> (CarouselComponent.kt:83)");
            }
            final Modifier modifierM15206a = C3519q2.m15206a(this.$modifier, ProductDetailsIdentifiers.TEST_TAG_CAROUSEL);
            interfaceC3048a.mo12271u(-994527026);
            Object objMo12199O = interfaceC3048a.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C46463b.m146339c(C53112b.f212971a, true);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            C46498s0 c46498s0 = (C46498s0) objMo12199O;
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(-994522049);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                ChoreographyConfig choreographyConfig = new ChoreographyConfig(false, false, null, null, 15, null);
                interfaceC3048a.mo12187I(choreographyConfig);
                objMo12199O2 = choreographyConfig;
            }
            final ChoreographyConfig choreographyConfig2 = (ChoreographyConfig) objMo12199O2;
            interfaceC3048a.mo12262r();
            Map<String, Object> templateConfig = this.this$0.getTemplateConfig();
            List<AbstractC46511z> listM190279a = C60913a.f242451a.m190279a();
            String identifier = this.this$0.getIdentifier().getIdentifier();
            interfaceC3048a.mo12271u(-994509825);
            Object objMo12199O3 = interfaceC3048a.mo12199O();
            if (objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new Function1() { // from class: com.expedia.productdetails.presentation.components.k
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CarouselComponent.C172231.invoke$lambda$3$lambda$2((ProductGalleryQuery.ProductGallery) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O3);
            }
            Function1 function1 = (Function1) objMo12199O3;
            interfaceC3048a.mo12262r();
            final C85777a c85777a = this.$carouselVM;
            final ProductIdentifierInput productIdentifierInput = this.$productIdentifier;
            InterfaceC76973a interfaceC76973aM241308e = C76975c.m241308e(-1580251366, true, new Function3<AbstractC76863d<? extends ProductGalleryQuery.Data>, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.productdetails.presentation.components.CarouselComponent.CarouselComponentWrapper.1.2
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(AbstractC76863d<? extends ProductGalleryQuery.Data> abstractC76863d, InterfaceC3048a interfaceC3048a2, Integer num) {
                    invoke((AbstractC76863d<ProductGalleryQuery.Data>) abstractC76863d, interfaceC3048a2, num.intValue());
                    return Unit.f159932a;
                }

                public final void invoke(AbstractC76863d<ProductGalleryQuery.Data> galleryTemplateResult, InterfaceC3048a interfaceC3048a2, int i15) {
                    Intrinsics.checkNotNullParameter(galleryTemplateResult, "galleryTemplateResult");
                    if ((i15 & 6) == 0) {
                        i15 |= (i15 & 8) == 0 ? interfaceC3048a2.mo12268t(galleryTemplateResult) : interfaceC3048a2.mo12203Q(galleryTemplateResult) ? 4 : 2;
                    }
                    if ((i15 & 19) == 18 && interfaceC3048a2.mo12229d()) {
                        interfaceC3048a2.mo12256p();
                        return;
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(-1580251366, i15, -1, "com.expedia.productdetails.presentation.components.CarouselComponent.CarouselComponentWrapper.<anonymous>.<anonymous> (CarouselComponent.kt:100)");
                    }
                    C27606t0.m82009c0(modifierM15206a, productIdentifierInput.getId(), productIdentifierInput, c85777a, c85777a.m269332o3(), galleryTemplateResult, null, interfaceC3048a2, (C85777a.f353784n << 9) | (AbstractC76863d.f311893d << 15) | ((i15 << 15) & 458752), 64);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }, interfaceC3048a, 54);
            final CarouselComponent carouselComponent = this.this$0;
            final C85777a c85777a2 = this.$carouselVM;
            final ProductIdentifierInput productIdentifierInput2 = this.$productIdentifier;
            ProductTemplateComponentWrapperKt.ProductTemplateComponentWrapper(templateConfig, listM190279a, c46498s0, choreographyConfig2, function1, identifier, interfaceC76973aM241308e, C76975c.m241308e(8523098, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.productdetails.presentation.components.CarouselComponent.CarouselComponentWrapper.1.3
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a2, Integer num) {
                    invoke(interfaceC3048a2, num.intValue());
                    return Unit.f159932a;
                }

                public final void invoke(InterfaceC3048a interfaceC3048a2, int i15) {
                    if ((i15 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                        interfaceC3048a2.mo12256p();
                        return;
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(8523098, i15, -1, "com.expedia.productdetails.presentation.components.CarouselComponent.CarouselComponentWrapper.<anonymous>.<anonymous> (CarouselComponent.kt:110)");
                    }
                    String identifier2 = carouselComponent.getIdentifier().getIdentifier();
                    InterfaceC5625s0<ProductCarouselConfigState> interfaceC5625s0M269332o3 = c85777a2.m269332o3();
                    C27616w1.m82120b(null, productIdentifierInput2, null, null, null, false, choreographyConfig2, null, identifier2, null, modifierM15206a, productIdentifierInput2.getId(), c85777a2, interfaceC5625s0M269332o3, interfaceC3048a2, ChoreographyConfig.f4220e << 18, C85777a.f353784n << 6, 701);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }, interfaceC3048a, 54), this.$onAction, interfaceC3048a, (ChoreographyConfig.f4220e << 9) | 14180352);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:76:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void CarouselComponentWrapper(final yn2.C85777a r13, final md0.ProductIdentifierInput r14, final kotlin.jvm.functions.Function1<? super com.expedia.productdetails.presentation.ProductDetailsAction, kotlin.Unit> r15, androidx.compose.p019ui.Modifier r16, androidx.compose.runtime.InterfaceC3048a r17, final int r18, final int r19) {
        /*
            Method dump skipped, instructions count: 245
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.productdetails.presentation.components.CarouselComponent.CarouselComponentWrapper(yn2.a, md0.jx2, kotlin.jvm.functions.Function1, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CarouselComponentWrapper$lambda$2(CarouselComponent carouselComponent, C85777a c85777a, ProductIdentifierInput productIdentifierInput, Function1 function1, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        carouselComponent.CarouselComponentWrapper(c85777a, productIdentifierInput, function1, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    @Override // com.expedia.productdetails.template.ProductDetailsComponent
    public void ComponentView(@NotNull Modifier modifier, @NotNull InterfaceC53426d3<UniversalDetailsState> detailsState, @NotNull InterfaceC53426d3<UniversalDetailsInputState> detailsParamState, @NotNull ChoreographyConfig choreographyConfig, @NotNull Function1<? super ProductDetailsAction, Unit> onAction, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(detailsState, "detailsState");
        Intrinsics.checkNotNullParameter(detailsParamState, "detailsParamState");
        Intrinsics.checkNotNullParameter(choreographyConfig, "choreographyConfig");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        interfaceC3048a.mo12271u(-280655873);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-280655873, i14, -1, "com.expedia.productdetails.presentation.components.CarouselComponent.ComponentView (CarouselComponent.kt:44)");
        }
        boolean z14 = true;
        C85777a c85777aM269345b = C85779c.m269345b(null, interfaceC3048a, 0, 1);
        if (choreographyConfig.getEnableChoreography()) {
            c85777aM269345b.m269329A3(detailsState.getValue().getProductDetailsImageUrl());
        }
        InterfaceC53426d3 interfaceC53426d3M242495c = C77246a.m242495c(c85777aM269345b.m269336s3(), null, null, null, interfaceC3048a, 0, 7);
        Object value = interfaceC53426d3M242495c.getValue();
        interfaceC3048a.mo12271u(-239540370);
        boolean zMo12268t = interfaceC3048a.mo12268t(interfaceC53426d3M242495c);
        if ((((i14 & 57344) ^ 24576) <= 16384 || !interfaceC3048a.mo12268t(onAction)) && (i14 & 24576) != 16384) {
            z14 = false;
        }
        boolean z15 = zMo12268t | z14;
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (z15 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new CarouselComponent$ComponentView$1$1(interfaceC53426d3M242495c, onAction, null);
            interfaceC3048a.mo12187I(objMo12199O);
        }
        interfaceC3048a.mo12262r();
        C90423g0.m167427g(value, (Function2) objMo12199O, interfaceC3048a, 0);
        Object obj = (UniversalDetailsInputState) detailsParamState.getValue();
        interfaceC3048a.mo12271u(-239530617);
        boolean zMo12268t2 = interfaceC3048a.mo12268t(obj);
        Object objMo12199O2 = interfaceC3048a.mo12199O();
        if (zMo12268t2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O2 = UniversalDetailsInputStateKt.getProductIdentifierInput(detailsParamState.getValue());
            interfaceC3048a.mo12187I(objMo12199O2);
        }
        interfaceC3048a.mo12262r();
        CarouselComponentWrapper(c85777aM269345b, (ProductIdentifierInput) objMo12199O2, onAction, modifier, interfaceC3048a, C85777a.f353784n | ((i14 >> 6) & 896) | ((i14 << 9) & 7168) | ((i14 >> 3) & 57344), 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }

    @Override // com.expedia.productdetails.template.ProductDetailsComponent
    @NotNull
    public ProductDetailsComponentId getIdentifier() {
        return ProductDetailsComponentId.PRODUCT_DETAILS_CAROUSEL;
    }

    @Override // com.expedia.productdetails.template.ProductDetailsComponent
    /* renamed from: isEnabled */
    public boolean getIsEnabled() {
        return true;
    }
}
