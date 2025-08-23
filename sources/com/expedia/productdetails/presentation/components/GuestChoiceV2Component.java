package com.expedia.productdetails.presentation.components;

import ah1.ChoreographyConfig;
import ah2.C0969s;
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
import com.expedia.productdetails.template.ProductDetailsComponent;
import com.expedia.productdetails.template.ProductDetailsComponentId;
import com.expedia.productdetails.template.view.ProductTemplateComponentWrapperKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ConditionArgument;
import java.util.List;
import java.util.Map;
import kotlin.C53513x2;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46511z;
import ma.C46463b;
import ma.C46498s0;
import md0.ContextInput;
import md0.ProductIdentifierInput;
import md0.PropertySearchCriteriaInput;
import mo.RandomAccessOneQuery;
import org.jetbrains.annotations.NotNull;
import p485oo.C58055m4;
import p485oo.RandomAccessOneContentResponse;
import p546qo.C62718a;
import p658v0.C76975c;
import rz2.C66892f0;
import rz2.C66903q;
import uz2.AbstractC76863d;
import vj0.InterfaceC77834c;
import vj0.InterfaceC77835d;

/* compiled from: GuestChoiceV2Component.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u001eB\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005JO\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\b2\u0006\u0010\u000e\u001a\u00020\r2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000fH\u0017¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0015R\u001a\u0010\u0017\u001a\u00020\u00168\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001c\u001a\u00020\u001b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, m122960d2 = {"Lcom/expedia/productdetails/presentation/components/GuestChoiceV2Component;", "Lcom/expedia/productdetails/template/ProductDetailsComponent;", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "<init>", "(Lcom/expedia/bookings/tnl/TnLEvaluator;)V", "Landroidx/compose/ui/Modifier;", "modifier", "Ln0/d3;", "Lcom/expedia/productdetails/data/UniversalDetailsState;", "detailsState", "Lcom/expedia/productdetails/data/UniversalDetailsInputState;", "detailsParamState", "Lah1/d;", "choreographyConfig", "Lkotlin/Function1;", "Lcom/expedia/productdetails/presentation/ProductDetailsAction;", "", "onAction", "ComponentView", "(Landroidx/compose/ui/Modifier;Ln0/d3;Ln0/d3;Lah1/d;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "Lcom/expedia/productdetails/template/ProductDetailsComponentId;", ConditionArgument.JSON_PROPERTY_IDENTIFIER, "Lcom/expedia/productdetails/template/ProductDetailsComponentId;", "getIdentifier", "()Lcom/expedia/productdetails/template/ProductDetailsComponentId;", "", "isEnabled", "()Z", "GuestChoiceV2Signal", "product-details_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class GuestChoiceV2Component extends ProductDetailsComponent {
    public static final int $stable = 8;

    @NotNull
    private final ProductDetailsComponentId identifier;

    @NotNull
    private final TnLEvaluator tnLEvaluator;

    /* compiled from: GuestChoiceV2Component.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expedia.productdetails.presentation.components.GuestChoiceV2Component$ComponentView$2 */
    public static final class C172282 implements Function3<AbstractC76863d<? extends RandomAccessOneQuery.Data>, InterfaceC3048a, Integer, Unit> {
        final /* synthetic */ InterfaceC53449i1<Boolean> $guestChoiceDataAvailableState;
        final /* synthetic */ Modifier $modifierInternal;
        final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> $reviewDialogLauncher;

        /* JADX WARN: Multi-variable type inference failed */
        public C172282(Modifier modifier, InterfaceC53449i1<Boolean> interfaceC53449i1, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2) {
            this.$modifierInternal = modifier;
            this.$guestChoiceDataAvailableState = interfaceC53449i1;
            this.$reviewDialogLauncher = function2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(InterfaceC53449i1 interfaceC53449i1, Boolean bool) {
            interfaceC53449i1.setValue(bool);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(AbstractC76863d<? extends RandomAccessOneQuery.Data> abstractC76863d, InterfaceC3048a interfaceC3048a, Integer num) {
            invoke((AbstractC76863d<RandomAccessOneQuery.Data>) abstractC76863d, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(AbstractC76863d<RandomAccessOneQuery.Data> randomAccessOneResult, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(randomAccessOneResult, "randomAccessOneResult");
            if ((i14 & 6) == 0) {
                i14 |= (i14 & 8) == 0 ? interfaceC3048a.mo12268t(randomAccessOneResult) : interfaceC3048a.mo12203Q(randomAccessOneResult) ? 4 : 2;
            }
            if ((i14 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(248658070, i14, -1, "com.expedia.productdetails.presentation.components.GuestChoiceV2Component.ComponentView.<anonymous> (GuestChoiceV2Component.kt:99)");
            }
            Modifier modifier = this.$modifierInternal;
            Boolean value = this.$guestChoiceDataAvailableState.getValue();
            interfaceC3048a.mo12271u(734015019);
            final InterfaceC53449i1<Boolean> interfaceC53449i1 = this.$guestChoiceDataAvailableState;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: com.expedia.productdetails.presentation.components.w
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return GuestChoiceV2Component.C172282.invoke$lambda$1$lambda$0(interfaceC53449i1, (Boolean) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C0969s.m3026h(modifier, randomAccessOneResult, value, (Function1) objMo12199O, this.$reviewDialogLauncher, interfaceC3048a, (AbstractC76863d.f311893d << 3) | 27648 | ((i14 << 3) & 112), 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: GuestChoiceV2Component.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expedia.productdetails.presentation.components.GuestChoiceV2Component$ComponentView$3 */
    public static final class C172293 implements Function2<InterfaceC3048a, Integer, Unit> {
        final /* synthetic */ ChoreographyConfig $choreographyConfig;
        final /* synthetic */ InterfaceC53426d3<UniversalDetailsInputState> $detailsParamState;
        final /* synthetic */ InterfaceC53449i1<Boolean> $guestChoiceDataAvailableState;
        final /* synthetic */ Modifier $modifierInternal;
        final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> $reviewDialogLauncher;

        /* JADX WARN: Multi-variable type inference failed */
        public C172293(InterfaceC53426d3<UniversalDetailsInputState> interfaceC53426d3, InterfaceC53449i1<Boolean> interfaceC53449i1, Modifier modifier, ChoreographyConfig choreographyConfig, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2) {
            this.$detailsParamState = interfaceC53426d3;
            this.$guestChoiceDataAvailableState = interfaceC53449i1;
            this.$modifierInternal = modifier;
            this.$choreographyConfig = choreographyConfig;
            this.$reviewDialogLauncher = function2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(InterfaceC53449i1 interfaceC53449i1, Boolean bool) {
            interfaceC53449i1.setValue(bool);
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
                C3049b.m12472S(85876438, i14, -1, "com.expedia.productdetails.presentation.components.GuestChoiceV2Component.ComponentView.<anonymous> (GuestChoiceV2Component.kt:110)");
            }
            String identifier = GuestChoiceV2Component.this.getIdentifier().getIdentifier();
            ProductIdentifierInput productIdentifierInput = UniversalDetailsInputStateKt.getProductIdentifierInput(this.$detailsParamState.getValue());
            Boolean value = this.$guestChoiceDataAvailableState.getValue();
            Modifier modifier = this.$modifierInternal;
            interfaceC3048a.mo12271u(734033835);
            final InterfaceC53449i1<Boolean> interfaceC53449i1 = this.$guestChoiceDataAvailableState;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: com.expedia.productdetails.presentation.components.x
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return GuestChoiceV2Component.C172293.invoke$lambda$1$lambda$0(interfaceC53449i1, (Boolean) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C0969s.m3025g(modifier, productIdentifierInput, value, (Function1) objMo12199O, null, null, null, null, this.$choreographyConfig, identifier, this.$reviewDialogLauncher, interfaceC3048a, (ChoreographyConfig.f4220e << 24) | 3072, 6, 240);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: GuestChoiceV2Component.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004R\u001a\u0010\u0005\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\b¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/productdetails/presentation/components/GuestChoiceV2Component$GuestChoiceV2Signal;", "Lvj0/c;", "", "<init>", "()V", "topic", "Lkotlin/Unit;", "getTopic", "()Lkotlin/Unit;", "payload", "getPayload", "product-details_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class GuestChoiceV2Signal implements InterfaceC77834c<Unit, Unit> {
        public static final int $stable = 0;

        @NotNull
        private final Unit payload;

        @NotNull
        private final Unit topic;

        public GuestChoiceV2Signal() {
            Unit unit = Unit.f159932a;
            this.topic = unit;
            this.payload = unit;
        }

        @Override // vj0.InterfaceC77834c
        @NotNull
        public Unit getPayload() {
            return this.payload;
        }

        @Override // vj0.InterfaceC77834c
        @NotNull
        public Unit getTopic() {
            return this.topic;
        }
    }

    public GuestChoiceV2Component(@NotNull TnLEvaluator tnLEvaluator) {
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        this.tnLEvaluator = tnLEvaluator;
        this.identifier = ProductDetailsComponentId.GUEST_CHOICE_V2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final RandomAccessOneQuery.Data ComponentView$lambda$4$lambda$3(RandomAccessOneContentResponse randomAccessOneContentResponse) {
        Intrinsics.checkNotNullParameter(randomAccessOneContentResponse, "randomAccessOneContentResponse");
        return new RandomAccessOneQuery.Data(new RandomAccessOneQuery.RandomAccessOne("RandomAccessOne", randomAccessOneContentResponse));
    }

    @Override // com.expedia.productdetails.template.ProductDetailsComponent
    public void ComponentView(@NotNull Modifier modifier, @NotNull InterfaceC53426d3<UniversalDetailsState> detailsState, @NotNull InterfaceC53426d3<UniversalDetailsInputState> detailsParamState, @NotNull ChoreographyConfig choreographyConfig, @NotNull Function1<? super ProductDetailsAction, Unit> onAction, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(detailsState, "detailsState");
        Intrinsics.checkNotNullParameter(detailsParamState, "detailsParamState");
        Intrinsics.checkNotNullParameter(choreographyConfig, "choreographyConfig");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        interfaceC3048a.mo12271u(1892808105);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1892808105, i14, -1, "com.expedia.productdetails.presentation.components.GuestChoiceV2Component.ComponentView (GuestChoiceV2Component.kt:51)");
        }
        ContextInput contextInputM209675E = C66892f0.m209675E(interfaceC3048a, 0);
        String id4 = detailsParamState.getValue().getDetailParams().getId();
        PropertySearchCriteriaInput propertySearchCriteriaInputM146515a = UniversalDetailsInputStateKt.getPropertySearchCriteriaInput(detailsParamState.getValue()).m146515a();
        interfaceC3048a.mo12271u(1381061749);
        Object objMo12199O = interfaceC3048a.mo12199O();
        InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
        if (objMo12199O == companion.m12453a()) {
            objMo12199O = C53513x2.m167685f(null, null, 2, null);
            interfaceC3048a.mo12187I(objMo12199O);
        }
        InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
        interfaceC3048a.mo12262r();
        interfaceC3048a.mo12271u(1381063660);
        Object objMo12199O2 = interfaceC3048a.mo12199O();
        if (objMo12199O2 == companion.m12453a()) {
            objMo12199O2 = C46463b.m146340d(C58055m4.f230886a, false, 1, null);
            interfaceC3048a.mo12187I(objMo12199O2);
        }
        C46498s0 c46498s0 = (C46498s0) objMo12199O2;
        interfaceC3048a.mo12262r();
        Modifier modifierM15206a = C3519q2.m15206a(DevicePaddingModifiersKt.m280044pdpContainerComponentHorizontalPadding3ABfNKs$default(DevicePaddingModifiersKt.m280046pdpContainerComponentTopPadding3ABfNKs$default(C2043r1.m7573h(modifier, 0.0f, 1, null), 0.0f, 1, null), 0.0f, 1, null), ProductDetailsIdentifiers.TEST_TAG_GUEST_CHOICE_V2);
        interfaceC3048a.mo12271u(1381077666);
        Object objMo12199O3 = interfaceC3048a.mo12199O();
        if (objMo12199O3 == companion.m12453a()) {
            objMo12199O3 = C76975c.m241306c(-904989884, true, new GuestChoiceV2Component$ComponentView$reviewDialogLauncher$1$1(propertySearchCriteriaInputM146515a, contextInputM209675E, id4, onAction));
            interfaceC3048a.mo12187I(objMo12199O3);
        }
        Function2 function2 = (Function2) objMo12199O3;
        interfaceC3048a.mo12262r();
        Map<String, Object> templateConfig = getTemplateConfig();
        List<AbstractC46511z> listM195413a = C62718a.f250053a.m195413a();
        String identifier = getIdentifier().getIdentifier();
        interfaceC3048a.mo12271u(1381104724);
        Object objMo12199O4 = interfaceC3048a.mo12199O();
        if (objMo12199O4 == companion.m12453a()) {
            objMo12199O4 = new Function1() { // from class: com.expedia.productdetails.presentation.components.v
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return GuestChoiceV2Component.ComponentView$lambda$4$lambda$3((RandomAccessOneContentResponse) obj);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O4);
        }
        interfaceC3048a.mo12262r();
        ProductTemplateComponentWrapperKt.ProductTemplateComponentWrapper(templateConfig, listM195413a, c46498s0, choreographyConfig, (Function1) objMo12199O4, identifier, C76975c.m241308e(248658070, true, new C172282(modifierM15206a, interfaceC53449i1, function2), interfaceC3048a, 54), C76975c.m241308e(85876438, true, new C172293(detailsParamState, interfaceC53449i1, modifierM15206a, choreographyConfig, function2), interfaceC3048a, 54), onAction, interfaceC3048a, (ChoreographyConfig.f4220e << 9) | 14180352 | (i14 & 7168) | ((i14 << 12) & 234881024));
        InterfaceC77835d interfaceC77835d = (InterfaceC77835d) interfaceC3048a.mo12231e(C66903q.m209713L());
        if (choreographyConfig.getEnableChoreography()) {
            if (Intrinsics.m123810e(interfaceC53449i1.getValue(), Boolean.TRUE)) {
                interfaceC77835d.publish(new GuestChoiceV2Signal());
            }
        } else if (Intrinsics.m123810e(interfaceC53449i1.getValue(), Boolean.FALSE)) {
            interfaceC77835d.publish(new GuestChoiceV2Signal());
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }

    @Override // com.expedia.productdetails.template.ProductDetailsComponent
    @NotNull
    public ProductDetailsComponentId getIdentifier() {
        return this.identifier;
    }

    @Override // com.expedia.productdetails.template.ProductDetailsComponent
    /* renamed from: isEnabled */
    public boolean getIsEnabled() {
        return TnLEvaluator.DefaultImpls.isVariant$default(this.tnLEvaluator, TnLMVTValue.PDP_GUEST_CHOICE_V2, false, 2, null);
    }
}
