package com.expedia.productdetails.presentation.components;

import ah1.ChoreographyConfig;
import androidx.compose.foundation.C2654u;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.productdetails.data.UniversalDetailsInputState;
import com.expedia.productdetails.data.UniversalDetailsState;
import com.expedia.productdetails.presentation.DevicePaddingModifiersKt;
import com.expedia.productdetails.presentation.ProductDetailsAction;
import com.expedia.productdetails.presentation.ProductDetailsIdentifiers;
import com.expedia.productdetails.presentation.components.NotificationBannerComponent;
import com.expedia.productdetails.template.ProductDetailsComponent;
import com.expedia.productdetails.template.ProductDetailsComponentId;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ConditionArgument;
import db3.C21571b;
import db3.C21584o;
import db3.EGDSColorTheme;
import eb3.C24469a;
import kotlin.InterfaceC53426d3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.NotificationOptionalContextInput;
import md0.af2;
import md0.xx1;
import md0.zl2;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import vv1.C78440j;

/* compiled from: NotificationBannerComponent.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005JO\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\b2\u0006\u0010\u000e\u001a\u00020\r2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000fH\u0017¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0015R\u0014\u0010\u0017\u001a\u00020\u00168BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001c\u001a\u00020\u00198VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001d\u001a\u00020\u00168VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u0018¨\u0006\u001e"}, m122960d2 = {"Lcom/expedia/productdetails/presentation/components/NotificationBannerComponent;", "Lcom/expedia/productdetails/template/ProductDetailsComponent;", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "<init>", "(Lcom/expedia/bookings/tnl/TnLEvaluator;)V", "Landroidx/compose/ui/Modifier;", "modifier", "Ln0/d3;", "Lcom/expedia/productdetails/data/UniversalDetailsState;", "detailsState", "Lcom/expedia/productdetails/data/UniversalDetailsInputState;", "detailsParamState", "Lah1/d;", "choreographyConfig", "Lkotlin/Function1;", "Lcom/expedia/productdetails/presentation/ProductDetailsAction;", "", "onAction", "ComponentView", "(Landroidx/compose/ui/Modifier;Ln0/d3;Ln0/d3;Lah1/d;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "", "isOneKeyPreAnnouncementEnabled", "()Z", "Lcom/expedia/productdetails/template/ProductDetailsComponentId;", "getIdentifier", "()Lcom/expedia/productdetails/template/ProductDetailsComponentId;", ConditionArgument.JSON_PROPERTY_IDENTIFIER, "isEnabled", "product-details_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class NotificationBannerComponent extends ProductDetailsComponent {
    public static final int $stable = 8;

    @NotNull
    private final TnLEvaluator tnLEvaluator;

    /* compiled from: NotificationBannerComponent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expedia.productdetails.presentation.components.NotificationBannerComponent$ComponentView$1 */
    public static final class C172331 implements Function2<InterfaceC3048a, Integer, Unit> {
        final /* synthetic */ ChoreographyConfig $choreographyConfig;
        final /* synthetic */ Modifier $modifier;
        final /* synthetic */ Function1<ProductDetailsAction, Unit> $onAction;

        /* JADX WARN: Multi-variable type inference failed */
        public C172331(Modifier modifier, ChoreographyConfig choreographyConfig, Function1<? super ProductDetailsAction, Unit> function1) {
            this.$modifier = modifier;
            this.$choreographyConfig = choreographyConfig;
            this.$onAction = function1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(Function1 function1, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            function1.invoke(new ProductDetailsAction.NavigateToLink(it));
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
                C3049b.m12472S(-1957127962, i14, -1, "com.expedia.productdetails.presentation.components.NotificationBannerComponent.ComponentView.<anonymous> (NotificationBannerComponent.kt:59)");
            }
            zl2 zl2Var = zl2.f207715k;
            xx1 xx1Var = xx1.f206411o;
            af2 af2Var = af2.f187795h;
            NotificationOptionalContextInput notificationOptionalContextInput = new NotificationOptionalContextInput(null, null, null, null, null, null, null, null, null, null, null, null, null, 8191, null);
            AbstractC46506w0.Present presentM146518b = AbstractC46506w0.INSTANCE.m146518b("page.Hotels.Infosite.Information");
            Modifier modifierM15206a = C3519q2.m15206a(DevicePaddingModifiersKt.m280044pdpContainerComponentHorizontalPadding3ABfNKs$default(DevicePaddingModifiersKt.m280046pdpContainerComponentTopPadding3ABfNKs$default(this.$modifier, 0.0f, 1, null), 0.0f, 1, null), ProductDetailsIdentifiers.TEST_TAG_INLINE_NOTIFICATION_BANNER);
            ChoreographyConfig choreographyConfig = this.$choreographyConfig;
            interfaceC3048a.mo12271u(-222916358);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.$onAction);
            final Function1<ProductDetailsAction, Unit> function1 = this.$onAction;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: com.expedia.productdetails.presentation.components.n0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return NotificationBannerComponent.C172331.invoke$lambda$1$lambda$0(function1, (String) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C78440j.m246308b(null, zl2Var, xx1Var, af2Var, notificationOptionalContextInput, presentM146518b, null, null, null, false, choreographyConfig, null, null, null, modifierM15206a, (Function1) objMo12199O, interfaceC3048a, 3504, ChoreographyConfig.f4220e, 15297);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    public NotificationBannerComponent(@NotNull TnLEvaluator tnLEvaluator) {
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        this.tnLEvaluator = tnLEvaluator;
    }

    private final boolean isOneKeyPreAnnouncementEnabled() {
        return TnLEvaluator.DefaultImpls.isVariantOne$default(this.tnLEvaluator, TnLMVTValue.ONEKEY_PRE_ANNOUNCEMENT_BANNER, false, 2, null) || TnLEvaluator.DefaultImpls.isVariantOne$default(this.tnLEvaluator, TnLMVTValue.ONEKEY_PRE_ANNOUNCEMENT_BANNER_WITH_DATES, false, 2, null);
    }

    @Override // com.expedia.productdetails.template.ProductDetailsComponent
    public void ComponentView(@NotNull Modifier modifier, @NotNull InterfaceC53426d3<UniversalDetailsState> detailsState, @NotNull InterfaceC53426d3<UniversalDetailsInputState> detailsParamState, @NotNull ChoreographyConfig choreographyConfig, @NotNull Function1<? super ProductDetailsAction, Unit> onAction, InterfaceC3048a interfaceC3048a, int i14) {
        EGDSColorTheme eGDSColorThemeM63419a;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(detailsState, "detailsState");
        Intrinsics.checkNotNullParameter(detailsParamState, "detailsParamState");
        Intrinsics.checkNotNullParameter(choreographyConfig, "choreographyConfig");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        interfaceC3048a.mo12271u(1984729197);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1984729197, i14, -1, "com.expedia.productdetails.presentation.components.NotificationBannerComponent.ComponentView (NotificationBannerComponent.kt:47)");
        }
        interfaceC3048a.mo12271u(-1062973660);
        if (!isOneKeyPreAnnouncementEnabled()) {
            eGDSColorThemeM63419a = null;
        } else if (C2654u.m10476a(interfaceC3048a, 0)) {
            interfaceC3048a.mo12271u(1407625807);
            eGDSColorThemeM63419a = C21571b.m63344a(interfaceC3048a, 0);
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(1407680398);
            eGDSColorThemeM63419a = C21584o.m63419a(interfaceC3048a, 0);
            interfaceC3048a.mo12262r();
        }
        interfaceC3048a.mo12262r();
        C24469a.m72287a(eGDSColorThemeM63419a, null, false, C76975c.m241308e(-1957127962, true, new C172331(modifier, choreographyConfig, onAction), interfaceC3048a, 54), interfaceC3048a, 3072, 6);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }

    @Override // com.expedia.productdetails.template.ProductDetailsComponent
    @NotNull
    public ProductDetailsComponentId getIdentifier() {
        return ProductDetailsComponentId.NOTIFICATION_BANNER;
    }

    @Override // com.expedia.productdetails.template.ProductDetailsComponent
    /* renamed from: isEnabled */
    public boolean getIsEnabled() {
        return TnLEvaluator.DefaultImpls.isVariantOne$default(this.tnLEvaluator, TnLMVTValue.ONEKEY_PRE_ANNOUNCEMENT_BANNER, false, 2, null) || TnLEvaluator.DefaultImpls.isVariantOne$default(this.tnLEvaluator, TnLMVTValue.ONEKEY_PRE_ANNOUNCEMENT_BANNER_WITH_DATES, false, 2, null) || TnLEvaluator.DefaultImpls.isVariantOne$default(this.tnLEvaluator, TnLMVTValue.SURFACE_AFTER_WIZARD_BANNER_NATIVE_TOGGLE, false, 2, null);
    }
}
