package com.expedia.productdetails.presentation.components;

import ah1.ChoreographyConfig;
import android.content.res.Configuration;
import android.content.res.Resources;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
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
import com.expedia.productdetails.presentation.components.RatingSummaryComponent;
import com.expedia.productdetails.template.ProductDetailsComponent;
import com.expedia.productdetails.template.ProductDetailsComponentId;
import com.expedia.productdetails.template.view.ProductTemplateComponentWrapperKt;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ConditionArgument;
import d00.ProductRatingSummaryQuery;
import db3.C21585p;
import e00.C23776v;
import h00.C31135c;
import java.util.List;
import java.util.Map;
import kotlin.C53482q;
import kotlin.C53504v1;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ld3.GridContext;
import ma.AbstractC46511z;
import ma.C46463b;
import ma.C46498s0;
import md0.ProductIdentifierInput;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p658v0.C76975c;
import p658v0.InterfaceC76973a;
import p723x0.C81225c;
import rz2.C66903q;
import uz2.AbstractC76863d;
import vj0.InterfaceC77835d;
import xv3.AbstractC84089k2;
import xv3.C84060e1;
import ym2.C85725c0;
import ym2.C85753q0;

/* compiled from: RatingSummaryComponent.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005JO\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\b2\u0006\u0010\u000e\u001a\u00020\r2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000fH\u0017¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0015R\u0014\u0010\u0019\u001a\u00020\u00168VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001b\u001a\u00020\u001a8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001e²\u0006\u000e\u0010\u001d\u001a\u00020\u001a8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lcom/expedia/productdetails/presentation/components/RatingSummaryComponent;", "Lcom/expedia/productdetails/template/ProductDetailsComponent;", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "<init>", "(Lcom/expedia/bookings/tnl/TnLEvaluator;)V", "Landroidx/compose/ui/Modifier;", "modifier", "Ln0/d3;", "Lcom/expedia/productdetails/data/UniversalDetailsState;", "detailsState", "Lcom/expedia/productdetails/data/UniversalDetailsInputState;", "detailsParamState", "Lah1/d;", "choreographyConfig", "Lkotlin/Function1;", "Lcom/expedia/productdetails/presentation/ProductDetailsAction;", "", "onAction", "ComponentView", "(Landroidx/compose/ui/Modifier;Ln0/d3;Ln0/d3;Lah1/d;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "Lcom/expedia/productdetails/template/ProductDetailsComponentId;", "getIdentifier", "()Lcom/expedia/productdetails/template/ProductDetailsComponentId;", ConditionArgument.JSON_PROPERTY_IDENTIFIER, "", "isEnabled", "()Z", "shouldHide", "product-details_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class RatingSummaryComponent extends ProductDetailsComponent {
    public static final int $stable = 8;

    @NotNull
    private final TnLEvaluator tnLEvaluator;

    /* compiled from: RatingSummaryComponent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expedia.productdetails.presentation.components.RatingSummaryComponent$ComponentView$2 */
    public static final class C172442 implements Function2<InterfaceC3048a, Integer, Unit> {
        final /* synthetic */ ChoreographyConfig $choreographyConfig;
        final /* synthetic */ C46498s0<ProductRatingSummaryQuery.ProductRatingSummary> $delegate;
        final /* synthetic */ InterfaceC53426d3<UniversalDetailsInputState> $detailsParamState;
        final /* synthetic */ Function1<ProductDetailsAction, Unit> $onAction;
        final /* synthetic */ Modifier $ratingModifier;

        /* JADX WARN: Multi-variable type inference failed */
        public C172442(C46498s0<ProductRatingSummaryQuery.ProductRatingSummary> c46498s0, ChoreographyConfig choreographyConfig, Function1<? super ProductDetailsAction, Unit> function1, Modifier modifier, InterfaceC53426d3<UniversalDetailsInputState> interfaceC53426d3) {
            this.$delegate = c46498s0;
            this.$choreographyConfig = choreographyConfig;
            this.$onAction = function1;
            this.$ratingModifier = modifier;
            this.$detailsParamState = interfaceC53426d3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final ProductRatingSummaryQuery.Data invoke$lambda$1$lambda$0(ProductRatingSummaryQuery.ProductRatingSummary rating) {
            Intrinsics.checkNotNullParameter(rating, "rating");
            return new ProductRatingSummaryQuery.Data(rating);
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
                C3049b.m12472S(-1258270231, i14, -1, "com.expedia.productdetails.presentation.components.RatingSummaryComponent.ComponentView.<anonymous> (RatingSummaryComponent.kt:88)");
            }
            Map<String, Object> templateConfig = RatingSummaryComponent.this.getTemplateConfig();
            List<AbstractC46511z> listM92867a = C31135c.f116658a.m92867a();
            String identifier = RatingSummaryComponent.this.getIdentifier().getIdentifier();
            C46498s0<ProductRatingSummaryQuery.ProductRatingSummary> c46498s0 = this.$delegate;
            ChoreographyConfig choreographyConfig = this.$choreographyConfig;
            interfaceC3048a.mo12271u(1689871214);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: com.expedia.productdetails.presentation.components.u1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return RatingSummaryComponent.C172442.invoke$lambda$1$lambda$0((ProductRatingSummaryQuery.ProductRatingSummary) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            final Modifier modifier = this.$ratingModifier;
            final InterfaceC53426d3<UniversalDetailsInputState> interfaceC53426d3 = this.$detailsParamState;
            final Function1<ProductDetailsAction, Unit> function1 = this.$onAction;
            InterfaceC76973a interfaceC76973aM241308e = C76975c.m241308e(706257558, true, new Function3<AbstractC76863d<? extends ProductRatingSummaryQuery.Data>, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.productdetails.presentation.components.RatingSummaryComponent.ComponentView.2.2
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(AbstractC76863d<? extends ProductRatingSummaryQuery.Data> abstractC76863d, InterfaceC3048a interfaceC3048a2, Integer num) throws Resources.NotFoundException {
                    invoke((AbstractC76863d<ProductRatingSummaryQuery.Data>) abstractC76863d, interfaceC3048a2, num.intValue());
                    return Unit.f159932a;
                }

                public final void invoke(AbstractC76863d<ProductRatingSummaryQuery.Data> ratingTemplateResult, InterfaceC3048a interfaceC3048a2, int i15) throws Resources.NotFoundException {
                    Intrinsics.checkNotNullParameter(ratingTemplateResult, "ratingTemplateResult");
                    if ((i15 & 6) == 0) {
                        i15 |= (i15 & 8) == 0 ? interfaceC3048a2.mo12268t(ratingTemplateResult) : interfaceC3048a2.mo12203Q(ratingTemplateResult) ? 4 : 2;
                    }
                    if ((i15 & 19) == 18 && interfaceC3048a2.mo12229d()) {
                        interfaceC3048a2.mo12256p();
                        return;
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(706257558, i15, -1, "com.expedia.productdetails.presentation.components.RatingSummaryComponent.ComponentView.<anonymous>.<anonymous> (RatingSummaryComponent.kt:98)");
                    }
                    Modifier modifier2 = modifier;
                    final InterfaceC53426d3<UniversalDetailsInputState> interfaceC53426d32 = interfaceC53426d3;
                    final Function1<ProductDetailsAction, Unit> function12 = function1;
                    C85725c0.m269197C(modifier2, ratingTemplateResult, C76975c.m241308e(-1143927859, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.productdetails.presentation.components.RatingSummaryComponent.ComponentView.2.2.1
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a3, Integer num) {
                            invoke(interfaceC3048a3, num.intValue());
                            return Unit.f159932a;
                        }

                        public final void invoke(InterfaceC3048a interfaceC3048a3, int i16) {
                            if ((i16 & 3) == 2 && interfaceC3048a3.mo12229d()) {
                                interfaceC3048a3.mo12256p();
                                return;
                            }
                            if (C3049b.m12463J()) {
                                C3049b.m12472S(-1143927859, i16, -1, "com.expedia.productdetails.presentation.components.RatingSummaryComponent.ComponentView.<anonymous>.<anonymous>.<anonymous> (RatingSummaryComponent.kt:102)");
                            }
                            ProductReviewsOverviewComponentKt.ReviewsOverlay(interfaceC53426d32, null, function12, interfaceC3048a3, 0, 2);
                            if (C3049b.m12463J()) {
                                C3049b.m12471R();
                            }
                        }
                    }, interfaceC3048a2, 54), interfaceC3048a2, (AbstractC76863d.f311893d << 3) | 384 | ((i15 << 3) & 112), 0);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }, interfaceC3048a, 54);
            final RatingSummaryComponent ratingSummaryComponent = RatingSummaryComponent.this;
            final InterfaceC53426d3<UniversalDetailsInputState> interfaceC53426d32 = this.$detailsParamState;
            final ChoreographyConfig choreographyConfig2 = this.$choreographyConfig;
            final Modifier modifier2 = this.$ratingModifier;
            final Function1<ProductDetailsAction, Unit> function12 = this.$onAction;
            ProductTemplateComponentWrapperKt.ProductTemplateComponentWrapper(templateConfig, listM92867a, c46498s0, choreographyConfig, (Function1) objMo12199O, identifier, interfaceC76973aM241308e, C76975c.m241308e(-1824753450, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.productdetails.presentation.components.RatingSummaryComponent.ComponentView.2.3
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
                        C3049b.m12472S(-1824753450, i15, -1, "com.expedia.productdetails.presentation.components.RatingSummaryComponent.ComponentView.<anonymous>.<anonymous> (RatingSummaryComponent.kt:107)");
                    }
                    String identifier2 = ratingSummaryComponent.getIdentifier().getIdentifier();
                    ProductIdentifierInput productIdentifierInput = UniversalDetailsInputStateKt.getProductIdentifierInput(interfaceC53426d32.getValue());
                    ChoreographyConfig choreographyConfig3 = choreographyConfig2;
                    Modifier modifier3 = modifier2;
                    final InterfaceC53426d3<UniversalDetailsInputState> interfaceC53426d33 = interfaceC53426d32;
                    final Function1<ProductDetailsAction, Unit> function13 = function12;
                    C85753q0.m269303b(null, productIdentifierInput, null, null, null, false, choreographyConfig3, null, identifier2, null, modifier3, C76975c.m241308e(-138383497, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.productdetails.presentation.components.RatingSummaryComponent.ComponentView.2.3.1
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a3, Integer num) {
                            invoke(interfaceC3048a3, num.intValue());
                            return Unit.f159932a;
                        }

                        public final void invoke(InterfaceC3048a interfaceC3048a3, int i16) {
                            if ((i16 & 3) == 2 && interfaceC3048a3.mo12229d()) {
                                interfaceC3048a3.mo12256p();
                                return;
                            }
                            if (C3049b.m12463J()) {
                                C3049b.m12472S(-138383497, i16, -1, "com.expedia.productdetails.presentation.components.RatingSummaryComponent.ComponentView.<anonymous>.<anonymous>.<anonymous> (RatingSummaryComponent.kt:112)");
                            }
                            ProductReviewsOverviewComponentKt.ReviewsOverlay(interfaceC53426d33, null, function13, interfaceC3048a3, 0, 2);
                            if (C3049b.m12463J()) {
                                C3049b.m12471R();
                            }
                        }
                    }, interfaceC3048a2, 54), interfaceC3048a2, ChoreographyConfig.f4220e << 18, 48, 701);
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

    public RatingSummaryComponent(@NotNull TnLEvaluator tnLEvaluator) {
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

    @Override // com.expedia.productdetails.template.ProductDetailsComponent
    public void ComponentView(@NotNull Modifier modifier, @NotNull InterfaceC53426d3<UniversalDetailsState> detailsState, @NotNull InterfaceC53426d3<UniversalDetailsInputState> detailsParamState, @NotNull final ChoreographyConfig choreographyConfig, @NotNull Function1<? super ProductDetailsAction, Unit> onAction, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(detailsState, "detailsState");
        Intrinsics.checkNotNullParameter(detailsParamState, "detailsParamState");
        Intrinsics.checkNotNullParameter(choreographyConfig, "choreographyConfig");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        interfaceC3048a.mo12271u(1757383977);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1757383977, i14, -1, "com.expedia.productdetails.presentation.components.RatingSummaryComponent.ComponentView (RatingSummaryComponent.kt:56)");
        }
        final boolean zIsVariant$default = TnLEvaluator.DefaultImpls.isVariant$default(this.tnLEvaluator, TnLMVTValue.PDP_GUEST_CHOICE_V2, false, 2, null);
        Object[] objArr = new Object[0];
        interfaceC3048a.mo12271u(-54051120);
        int i16 = (i14 & 7168) ^ 3072;
        boolean zMo12274v = ((i16 > 2048 && interfaceC3048a.mo12203Q(choreographyConfig)) || (i14 & 3072) == 2048) | interfaceC3048a.mo12274v(zIsVariant$default);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12274v || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new Function0() { // from class: com.expedia.productdetails.presentation.components.s1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return RatingSummaryComponent.ComponentView$lambda$1$lambda$0(choreographyConfig, zIsVariant$default);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O);
        }
        interfaceC3048a.mo12262r();
        final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) C81225c.m256795d(objArr, null, null, (Function0) objMo12199O, interfaceC3048a, 0, 6);
        InterfaceC77835d interfaceC77835d = (InterfaceC77835d) interfaceC3048a.mo12231e(C66903q.m209713L());
        interfaceC3048a.mo12271u(-54044269);
        if (zIsVariant$default) {
            interfaceC3048a.mo12271u(-54040590);
            boolean zMo12268t = interfaceC3048a.mo12268t(interfaceC53449i1) | ((i16 > 2048 && interfaceC3048a.mo12203Q(choreographyConfig)) || (i14 & 3072) == 2048);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function1() { // from class: com.expedia.productdetails.presentation.components.t1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return RatingSummaryComponent.ComponentView$lambda$5$lambda$4(choreographyConfig, interfaceC53449i1, (GuestChoiceV2Component.GuestChoiceV2Signal) obj);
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
                objMo12199O3 = new C17243xcd117ab9(interfaceC77835d, abstractC84089k2M264496c, null, function1, null);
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
        Modifier modifierM15206a = C3519q2.m15206a(DevicePaddingModifiersKt.m280044pdpContainerComponentHorizontalPadding3ABfNKs$default(DevicePaddingModifiersKt.m280045pdpContainerComponentTopPadding3ABfNKs(modifier.then(ComponentView$lambda$2(interfaceC53449i1) ? C2043r1.m7574i(modifier, C42759h.m134762p(i15)) : modifier), C18518c.f60317a.m48240Q5(interfaceC3048a, C18518c.f60318b)), 0.0f, 1, null), ProductDetailsIdentifiers.TEST_TAG_RATING);
        interfaceC3048a.mo12271u(-54027008);
        Object objMo12199O4 = interfaceC3048a.mo12199O();
        if (objMo12199O4 == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O4 = C46463b.m146339c(C23776v.f83318a, true);
            interfaceC3048a.mo12187I(objMo12199O4);
        }
        interfaceC3048a.mo12262r();
        C53482q.m167585a(C21585p.m63428i().m167645d(new GridContext(3, 0, 0.0f, C42759h.m134762p(((Configuration) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14819f())).screenHeightDp), 6, null)), C76975c.m241308e(-1258270231, true, new C172442((C46498s0) objMo12199O4, choreographyConfig, onAction, modifierM15206a, detailsParamState), interfaceC3048a, 54), interfaceC3048a, C53504v1.f214261i | 48);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }

    @Override // com.expedia.productdetails.template.ProductDetailsComponent
    @NotNull
    public ProductDetailsComponentId getIdentifier() {
        return ProductDetailsComponentId.PRODUCT_RATING;
    }

    @Override // com.expedia.productdetails.template.ProductDetailsComponent
    /* renamed from: isEnabled */
    public boolean getIsEnabled() {
        return true;
    }
}
