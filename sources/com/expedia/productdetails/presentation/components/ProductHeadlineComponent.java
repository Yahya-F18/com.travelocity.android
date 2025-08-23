package com.expedia.productdetails.presentation.components;

import ah1.ChoreographyConfig;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.productdetails.data.UniversalDetailsInputState;
import com.expedia.productdetails.data.UniversalDetailsInputStateKt;
import com.expedia.productdetails.data.UniversalDetailsState;
import com.expedia.productdetails.presentation.DevicePaddingModifiersKt;
import com.expedia.productdetails.presentation.ProductDetailsAction;
import com.expedia.productdetails.presentation.ProductDetailsIdentifiers;
import com.expedia.productdetails.presentation.components.GuestChoiceV2Component;
import com.expedia.productdetails.presentation.components.ProductHeadlineComponent;
import com.expedia.productdetails.template.ProductDetailsComponent;
import com.expedia.productdetails.template.ProductDetailsComponentId;
import com.expedia.productdetails.template.view.ProductTemplateComponentWrapperKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ConditionArgument;
import et.C25611e;
import ht.C32972a;
import java.util.List;
import java.util.Map;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46511z;
import ma.C46463b;
import ma.C46498s0;
import md0.ProductIdentifierInput;
import nm2.C55440e;
import nm2.C55466w;
import om2.AbstractC57956a;
import org.jetbrains.annotations.NotNull;
import p188dt.ProductHeadlineQuery;
import p396l2.C42759h;
import p658v0.C76975c;
import p658v0.InterfaceC76973a;
import p723x0.C81225c;
import rz2.C66903q;
import uz2.AbstractC76863d;
import vj0.InterfaceC77835d;
import xv3.AbstractC84089k2;
import xv3.C84060e1;

/* compiled from: ProductHeadlineComponent.kt */
@Metadata(m122959d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005JO\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\b2\u0006\u0010\u000e\u001a\u00020\r2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000fH\u0017¢\u0006\u0004\b\u0013\u0010\u0014J+\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u00152\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000fH\u0001¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001aR\u0014\u0010\u001e\u001a\u00020\u001b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dR\u0014\u0010 \u001a\u00020\u001f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b \u0010!¨\u0006#²\u0006\u000e\u0010\"\u001a\u00020\u001f8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lcom/expedia/productdetails/presentation/components/ProductHeadlineComponent;", "Lcom/expedia/productdetails/template/ProductDetailsComponent;", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "<init>", "(Lcom/expedia/bookings/tnl/TnLEvaluator;)V", "Landroidx/compose/ui/Modifier;", "modifier", "Ln0/d3;", "Lcom/expedia/productdetails/data/UniversalDetailsState;", "detailsState", "Lcom/expedia/productdetails/data/UniversalDetailsInputState;", "detailsParamState", "Lah1/d;", "choreographyConfig", "Lkotlin/Function1;", "Lcom/expedia/productdetails/presentation/ProductDetailsAction;", "", "onAction", "ComponentView", "(Landroidx/compose/ui/Modifier;Ln0/d3;Ln0/d3;Lah1/d;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lom2/a;", "headlineAction", "handleHeadlineAction$product_details_release", "(Lom2/a;Lkotlin/jvm/functions/Function1;)V", "handleHeadlineAction", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "Lcom/expedia/productdetails/template/ProductDetailsComponentId;", "getIdentifier", "()Lcom/expedia/productdetails/template/ProductDetailsComponentId;", ConditionArgument.JSON_PROPERTY_IDENTIFIER, "", "isEnabled", "()Z", "shouldHide", "product-details_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class ProductHeadlineComponent extends ProductDetailsComponent {
    public static final int $stable = 8;

    @NotNull
    private final TnLEvaluator tnLEvaluator;

    /* compiled from: ProductHeadlineComponent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expedia.productdetails.presentation.components.ProductHeadlineComponent$ComponentView$3 */
    public static final class C172393 implements Function3<AbstractC76863d<? extends ProductHeadlineQuery.Data>, InterfaceC3048a, Integer, Unit> {
        final /* synthetic */ Modifier $componentModifier;
        final /* synthetic */ Function1<ProductDetailsAction, Unit> $onAction;
        final /* synthetic */ ProductHeadlineComponent this$0;

        /* JADX WARN: Multi-variable type inference failed */
        public C172393(Modifier modifier, ProductHeadlineComponent productHeadlineComponent, Function1<? super ProductDetailsAction, Unit> function1) {
            this.$componentModifier = modifier;
            this.this$0 = productHeadlineComponent;
            this.$onAction = function1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(ProductHeadlineComponent productHeadlineComponent, Function1 function1, AbstractC57956a headlineAction) {
            Intrinsics.checkNotNullParameter(headlineAction, "headlineAction");
            productHeadlineComponent.handleHeadlineAction$product_details_release(headlineAction, function1);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(AbstractC76863d<? extends ProductHeadlineQuery.Data> abstractC76863d, InterfaceC3048a interfaceC3048a, Integer num) {
            invoke((AbstractC76863d<ProductHeadlineQuery.Data>) abstractC76863d, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(AbstractC76863d<ProductHeadlineQuery.Data> headlineTemplateResult, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(headlineTemplateResult, "headlineTemplateResult");
            if ((i14 & 6) == 0) {
                i14 |= (i14 & 8) == 0 ? interfaceC3048a.mo12268t(headlineTemplateResult) : interfaceC3048a.mo12203Q(headlineTemplateResult) ? 4 : 2;
            }
            if ((i14 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1108403670, i14, -1, "com.expedia.productdetails.presentation.components.ProductHeadlineComponent.ComponentView.<anonymous> (ProductHeadlineComponent.kt:90)");
            }
            Modifier modifier = this.$componentModifier;
            interfaceC3048a.mo12271u(-194473675);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.this$0) | interfaceC3048a.mo12268t(this.$onAction);
            final ProductHeadlineComponent productHeadlineComponent = this.this$0;
            final Function1<ProductDetailsAction, Unit> function1 = this.$onAction;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: com.expedia.productdetails.presentation.components.e1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ProductHeadlineComponent.C172393.invoke$lambda$1$lambda$0(productHeadlineComponent, function1, (AbstractC57956a) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C55440e.m172642c(headlineTemplateResult, modifier, (Function1) objMo12199O, interfaceC3048a, AbstractC76863d.f311893d | (i14 & 14), 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: ProductHeadlineComponent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expedia.productdetails.presentation.components.ProductHeadlineComponent$ComponentView$4 */
    public static final class C172404 implements Function2<InterfaceC3048a, Integer, Unit> {
        final /* synthetic */ ChoreographyConfig $choreographyConfig;
        final /* synthetic */ Modifier $componentModifier;
        final /* synthetic */ InterfaceC53426d3<UniversalDetailsInputState> $detailsParamState;
        final /* synthetic */ Function1<ProductDetailsAction, Unit> $onAction;
        final /* synthetic */ ProductHeadlineComponent this$0;

        /* JADX WARN: Multi-variable type inference failed */
        public C172404(InterfaceC53426d3<UniversalDetailsInputState> interfaceC53426d3, ProductHeadlineComponent productHeadlineComponent, ChoreographyConfig choreographyConfig, Modifier modifier, Function1<? super ProductDetailsAction, Unit> function1) {
            this.$detailsParamState = interfaceC53426d3;
            this.this$0 = productHeadlineComponent;
            this.$choreographyConfig = choreographyConfig;
            this.$componentModifier = modifier;
            this.$onAction = function1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(ProductHeadlineComponent productHeadlineComponent, Function1 function1, AbstractC57956a headlineAction) {
            Intrinsics.checkNotNullParameter(headlineAction, "headlineAction");
            productHeadlineComponent.handleHeadlineAction$product_details_release(headlineAction, function1);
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
                C3049b.m12472S(1298131990, i14, -1, "com.expedia.productdetails.presentation.components.ProductHeadlineComponent.ComponentView.<anonymous> (ProductHeadlineComponent.kt:99)");
            }
            ProductIdentifierInput productIdentifierInput = UniversalDetailsInputStateKt.getProductIdentifierInput(this.$detailsParamState.getValue());
            String identifier = this.this$0.getIdentifier().getIdentifier();
            ChoreographyConfig choreographyConfig = this.$choreographyConfig;
            final Function1<ProductDetailsAction, Unit> function1 = this.$onAction;
            InterfaceC76973a interfaceC76973aM241308e = C76975c.m241308e(-2115987941, true, new Function3<Throwable, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.productdetails.presentation.components.ProductHeadlineComponent.ComponentView.4.1
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(Throwable th4, InterfaceC3048a interfaceC3048a2, Integer num) {
                    invoke(th4, interfaceC3048a2, num.intValue());
                    return Unit.f159932a;
                }

                public final void invoke(Throwable it, InterfaceC3048a interfaceC3048a2, int i15) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(-2115987941, i15, -1, "com.expedia.productdetails.presentation.components.ProductHeadlineComponent.ComponentView.<anonymous>.<anonymous> (ProductHeadlineComponent.kt:104)");
                    }
                    function1.invoke(new ProductDetailsAction.ErrorEvent(it, null, 2, null));
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }, interfaceC3048a, 54);
            Modifier modifier = this.$componentModifier;
            interfaceC3048a.mo12271u(-194455339);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.this$0) | interfaceC3048a.mo12268t(this.$onAction);
            final ProductHeadlineComponent productHeadlineComponent = this.this$0;
            final Function1<ProductDetailsAction, Unit> function12 = this.$onAction;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: com.expedia.productdetails.presentation.components.f1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ProductHeadlineComponent.C172404.invoke$lambda$1$lambda$0(productHeadlineComponent, function12, (AbstractC57956a) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C55466w.m172722b(null, productIdentifierInput, null, null, null, false, choreographyConfig, interfaceC76973aM241308e, identifier, null, modifier, (Function1) objMo12199O, interfaceC3048a, (ChoreographyConfig.f4220e << 18) | 12582912, 0, 573);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    public ProductHeadlineComponent(@NotNull TnLEvaluator tnLEvaluator) {
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        this.tnLEvaluator = tnLEvaluator;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC53449i1 ComponentView$lambda$1$lambda$0(ChoreographyConfig choreographyConfig, boolean z14) {
        if (choreographyConfig.getEnableChoreography()) {
            z14 = false;
        }
        return C53513x2.m167685f(Boolean.valueOf(z14), null, 2, null);
    }

    private static final boolean ComponentView$lambda$2(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    private static final void ComponentView$lambda$3(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ComponentView$lambda$5$lambda$4(ChoreographyConfig choreographyConfig, InterfaceC53449i1 interfaceC53449i1, GuestChoiceV2Component.GuestChoiceV2Signal it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ComponentView$lambda$3(interfaceC53449i1, choreographyConfig.getEnableChoreography());
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ProductHeadlineQuery.Data ComponentView$lambda$8$lambda$7(ProductHeadlineQuery.ProductHeadline headline) {
        Intrinsics.checkNotNullParameter(headline, "headline");
        return new ProductHeadlineQuery.Data(headline);
    }

    @Override // com.expedia.productdetails.template.ProductDetailsComponent
    public void ComponentView(@NotNull Modifier modifier, @NotNull InterfaceC53426d3<UniversalDetailsState> detailsState, @NotNull InterfaceC53426d3<UniversalDetailsInputState> detailsParamState, @NotNull final ChoreographyConfig choreographyConfig, @NotNull Function1<? super ProductDetailsAction, Unit> onAction, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(detailsState, "detailsState");
        Intrinsics.checkNotNullParameter(detailsParamState, "detailsParamState");
        Intrinsics.checkNotNullParameter(choreographyConfig, "choreographyConfig");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        interfaceC3048a.mo12271u(-185212567);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-185212567, i14, -1, "com.expedia.productdetails.presentation.components.ProductHeadlineComponent.ComponentView (ProductHeadlineComponent.kt:50)");
        }
        final boolean zIsVariant$default = TnLEvaluator.DefaultImpls.isVariant$default(this.tnLEvaluator, TnLMVTValue.PDP_GUEST_CHOICE_V2, false, 2, null);
        Object[] objArr = new Object[0];
        interfaceC3048a.mo12271u(267463958);
        int i16 = i14 & 7168;
        int i17 = i16 ^ 3072;
        boolean zMo12274v = ((i17 > 2048 && interfaceC3048a.mo12203Q(choreographyConfig)) || (i14 & 3072) == 2048) | interfaceC3048a.mo12274v(zIsVariant$default);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12274v || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new Function0() { // from class: com.expedia.productdetails.presentation.components.b1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ProductHeadlineComponent.ComponentView$lambda$1$lambda$0(choreographyConfig, zIsVariant$default);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O);
        }
        interfaceC3048a.mo12262r();
        final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) C81225c.m256795d(objArr, null, null, (Function0) objMo12199O, interfaceC3048a, 0, 6);
        InterfaceC77835d interfaceC77835d = (InterfaceC77835d) interfaceC3048a.mo12231e(C66903q.m209713L());
        interfaceC3048a.mo12271u(267470841);
        if (zIsVariant$default) {
            interfaceC3048a.mo12271u(267474520);
            boolean zMo12268t = ((i17 > 2048 && interfaceC3048a.mo12203Q(choreographyConfig)) || (i14 & 3072) == 2048) | interfaceC3048a.mo12268t(interfaceC53449i1);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function1() { // from class: com.expedia.productdetails.presentation.components.c1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ProductHeadlineComponent.ComponentView$lambda$5$lambda$4(choreographyConfig, interfaceC53449i1, (GuestChoiceV2Component.GuestChoiceV2Signal) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            Function1 function1 = (Function1) objMo12199O2;
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12197N(-780939221);
            Unit unit = Unit.f159932a;
            AbstractC84089k2 abstractC84089k2M264496c = C84060e1.m264496c();
            interfaceC3048a.mo12197N(-1623276805);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(interfaceC77835d) | interfaceC3048a.mo12203Q(abstractC84089k2M264496c) | interfaceC3048a.mo12268t(null) | interfaceC3048a.mo12268t(function1);
            Object objMo12199O3 = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O3 = new C17238x8a21b7d3(interfaceC77835d, abstractC84089k2M264496c, null, function1, null);
                interfaceC3048a.mo12187I(objMo12199O3);
            }
            interfaceC3048a.mo12221Z();
            i15 = 0;
            C90423g0.m167427g(unit, (Function2) objMo12199O3, interfaceC3048a, 0);
            interfaceC3048a.mo12221Z();
        } else {
            i15 = 0;
        }
        interfaceC3048a.mo12262r();
        Modifier modifierM15206a = C3519q2.m15206a(DevicePaddingModifiersKt.m280044pdpContainerComponentHorizontalPadding3ABfNKs$default(DevicePaddingModifiersKt.m280046pdpContainerComponentTopPadding3ABfNKs$default(modifier.then(ComponentView$lambda$2(interfaceC53449i1) ? C2043r1.m7574i(modifier, C42759h.m134762p(i15)) : modifier), 0.0f, 1, null), 0.0f, 1, null), ProductDetailsIdentifiers.TEST_TAG_HEADLINE);
        interfaceC3048a.mo12271u(267487233);
        Object objMo12199O4 = interfaceC3048a.mo12199O();
        InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
        if (objMo12199O4 == companion.m12453a()) {
            objMo12199O4 = C46463b.m146340d(C25611e.f92588a, false, 1, null);
            interfaceC3048a.mo12187I(objMo12199O4);
        }
        C46498s0 c46498s0 = (C46498s0) objMo12199O4;
        interfaceC3048a.mo12262r();
        Map<String, Object> templateConfig = getTemplateConfig();
        List<AbstractC46511z> listM97813a = C32972a.f124299a.m97813a();
        String identifier = getIdentifier().getIdentifier();
        interfaceC3048a.mo12271u(267500109);
        Object objMo12199O5 = interfaceC3048a.mo12199O();
        if (objMo12199O5 == companion.m12453a()) {
            objMo12199O5 = new Function1() { // from class: com.expedia.productdetails.presentation.components.d1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ProductHeadlineComponent.ComponentView$lambda$8$lambda$7((ProductHeadlineQuery.ProductHeadline) obj);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O5);
        }
        interfaceC3048a.mo12262r();
        ProductTemplateComponentWrapperKt.ProductTemplateComponentWrapper(templateConfig, listM97813a, c46498s0, choreographyConfig, (Function1) objMo12199O5, identifier, C76975c.m241308e(1108403670, true, new C172393(modifierM15206a, this, onAction), interfaceC3048a, 54), C76975c.m241308e(1298131990, true, new C172404(detailsParamState, this, choreographyConfig, modifierM15206a, onAction), interfaceC3048a, 54), onAction, interfaceC3048a, (ChoreographyConfig.f4220e << 9) | 14180352 | i16 | ((i14 << 12) & 234881024));
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }

    @Override // com.expedia.productdetails.template.ProductDetailsComponent
    @NotNull
    public ProductDetailsComponentId getIdentifier() {
        return ProductDetailsComponentId.PRODUCT_HEADLINE;
    }

    public final void handleHeadlineAction$product_details_release(@NotNull AbstractC57956a headlineAction, @NotNull Function1<? super ProductDetailsAction, Unit> onAction) {
        Intrinsics.checkNotNullParameter(headlineAction, "headlineAction");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        if (headlineAction instanceof AbstractC57956a.LearnMoreClicked) {
            onAction.invoke(new ProductDetailsAction.NavigateToLink(((AbstractC57956a.LearnMoreClicked) headlineAction).getUrl()));
        } else {
            if (!(headlineAction instanceof AbstractC57956a.HeadlineDataFetched)) {
                throw new NoWhenBranchMatchedException();
            }
            onAction.invoke(new ProductDetailsAction.UpdateToolbarTitle(((AbstractC57956a.HeadlineDataFetched) headlineAction).getTitle()));
        }
    }

    @Override // com.expedia.productdetails.template.ProductDetailsComponent
    /* renamed from: isEnabled */
    public boolean getIsEnabled() {
        return true;
    }
}
