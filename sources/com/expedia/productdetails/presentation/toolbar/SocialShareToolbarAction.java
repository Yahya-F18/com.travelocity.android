package com.expedia.productdetails.presentation.toolbar;

import ah1.ChoreographyConfig;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.AbstractC4086d1;
import androidx.view.C4095g1;
import androidx.view.InterfaceC4101i1;
import androidx.view.InterfaceC4121o;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.utils.Constants;
import com.expedia.data.UniversalSearchParams;
import com.expedia.data.lodging.LodgingSearchParams;
import com.expedia.productdetails.data.UniversalDetailsInputState;
import com.expedia.productdetails.data.UniversalDetailsState;
import com.expedia.productdetails.presentation.ProductDetailsAction;
import com.expedia.productdetails.template.ProductDetailsComponent;
import com.expedia.productdetails.template.ProductDetailsComponentId;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ConditionArgument;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.ShareDestinationContextInput;
import md0.sk3;
import md0.xx1;
import org.jetbrains.annotations.NotNull;
import p595s4.C67895a;
import p692w4.AbstractC78835a;
import p727x4.C81550a;
import p727x4.C81552c;
import sq2.C69565c;
import sq2.SocialShareActionArgument;
import xb3.EnumC82438h;

/* compiled from: SocialShareToolbarAction.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005JO\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\b2\u0006\u0010\u000e\u001a\u00020\r2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000fH\u0017¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0015R\u0014\u0010\u0019\u001a\u00020\u00168VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001b\u001a\u00020\u001a8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Lcom/expedia/productdetails/presentation/toolbar/SocialShareToolbarAction;", "Lcom/expedia/productdetails/template/ProductDetailsComponent;", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "<init>", "(Lcom/expedia/bookings/tnl/TnLEvaluator;)V", "Landroidx/compose/ui/Modifier;", "modifier", "Ln0/d3;", "Lcom/expedia/productdetails/data/UniversalDetailsState;", "detailsState", "Lcom/expedia/productdetails/data/UniversalDetailsInputState;", "detailsParamState", "Lah1/d;", "choreographyConfig", "Lkotlin/Function1;", "Lcom/expedia/productdetails/presentation/ProductDetailsAction;", "", "onAction", "ComponentView", "(Landroidx/compose/ui/Modifier;Ln0/d3;Ln0/d3;Lah1/d;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "Lcom/expedia/productdetails/template/ProductDetailsComponentId;", "getIdentifier", "()Lcom/expedia/productdetails/template/ProductDetailsComponentId;", ConditionArgument.JSON_PROPERTY_IDENTIFIER, "", "isEnabled", "()Z", "product-details_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class SocialShareToolbarAction extends ProductDetailsComponent {
    public static final int $stable = 8;

    @NotNull
    private final TnLEvaluator tnLEvaluator;

    public SocialShareToolbarAction(@NotNull TnLEvaluator tnLEvaluator) {
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        this.tnLEvaluator = tnLEvaluator;
    }

    @Override // com.expedia.productdetails.template.ProductDetailsComponent
    public void ComponentView(@NotNull Modifier modifier, @NotNull InterfaceC53426d3<UniversalDetailsState> detailsState, @NotNull InterfaceC53426d3<UniversalDetailsInputState> detailsParamState, @NotNull ChoreographyConfig choreographyConfig, @NotNull Function1<? super ProductDetailsAction, Unit> onAction, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(detailsState, "detailsState");
        Intrinsics.checkNotNullParameter(detailsParamState, "detailsParamState");
        Intrinsics.checkNotNullParameter(choreographyConfig, "choreographyConfig");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        interfaceC3048a.mo12271u(-259190446);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-259190446, i14, -1, "com.expedia.productdetails.presentation.toolbar.SocialShareToolbarAction.ComponentView (SocialShareToolbarAction.kt:41)");
        }
        interfaceC3048a.mo12197N(1890788296);
        InterfaceC4101i1 interfaceC4101i1M258235a = C81550a.f337110a.m258235a(interfaceC3048a, C81550a.f337112c);
        if (interfaceC4101i1M258235a == null) {
            throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
        }
        C4095g1.c cVarM213168a = C67895a.m213168a(interfaceC4101i1M258235a, interfaceC3048a, 8);
        interfaceC3048a.mo12197N(1729797275);
        AbstractC4086d1 abstractC4086d1M258241d = C81552c.m258241d(SocialShareToolbarActionViewModel.class, interfaceC4101i1M258235a, null, cVarM213168a, interfaceC4101i1M258235a instanceof InterfaceC4121o ? ((InterfaceC4121o) interfaceC4101i1M258235a).getDefaultViewModelCreationExtras() : AbstractC78835a.a.f323498b, interfaceC3048a, 36936, 0);
        interfaceC3048a.mo12221Z();
        interfaceC3048a.mo12221Z();
        SocialShareToolbarActionViewModel socialShareToolbarActionViewModel = (SocialShareToolbarActionViewModel) abstractC4086d1M258241d;
        UniversalSearchParams searchParams = detailsParamState.getValue().getSearchParams();
        Intrinsics.m123813h(searchParams, "null cannot be cast to non-null type com.expedia.data.lodging.LodgingSearchParams");
        LodgingSearchParams lodgingSearchParams = (LodgingSearchParams) searchParams;
        if (detailsParamState.getValue().getSearchParams() instanceof LodgingSearchParams) {
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM15206a = C3519q2.m15206a(companion, "SocialShareButton");
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM15206a);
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
            sk3 sk3Var = sk3.f200869l;
            xx1 xx1Var = xx1.f206408l;
            AbstractC46506w0.Companion companion3 = AbstractC46506w0.INSTANCE;
            SocialShareActionArgument socialShareActionArgument = new SocialShareActionArgument(new ShareDestinationContextInput(null, null, companion3.m146519c(socialShareToolbarActionViewModel.getFilters(detailsParamState.getValue(), lodgingSearchParams.getAdultRoomsMap(), lodgingSearchParams.getChildrenRoomsMap())), companion3.m146518b(detailsParamState.getValue().getDetailParams().getId()), companion3.m146518b(lodgingSearchParams.getRegionId()), null, 35, null), xx1Var, sk3Var, null, Constants.OPTIONAL_PAGE_ID_HOTEL_PDP, null, null, 104, null);
            AbstractC46506w0.Present presentM146518b = companion3.m146518b(Constants.OPTIONAL_PAGE_ID_HOTEL_PDP);
            EnumC82438h enumC82438h = EnumC82438h.f340256j;
            interfaceC3048a.mo12271u(89009255);
            Object objMo12199O = interfaceC3048a.mo12199O();
            InterfaceC3048a.Companion companion4 = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion4.m12453a()) {
                objMo12199O = new Function0() { // from class: com.expedia.productdetails.presentation.toolbar.o
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Unit.f159932a;
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            Function0 function0 = (Function0) objMo12199O;
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(89010791);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (objMo12199O2 == companion4.m12453a()) {
                objMo12199O2 = new Function0() { // from class: com.expedia.productdetails.presentation.toolbar.p
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Unit.f159932a;
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            C69565c.m217260b(sk3Var, presentM146518b, null, null, null, null, null, null, false, null, null, null, companion, socialShareActionArgument, enumC82438h, false, function0, (Function0) objMo12199O2, interfaceC3048a, 6, (SocialShareActionArgument.f278860h << 9) | 14377344, 4092);
            interfaceC3048a.mo12244l();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }

    @Override // com.expedia.productdetails.template.ProductDetailsComponent
    @NotNull
    public ProductDetailsComponentId getIdentifier() {
        return ProductDetailsComponentId.TOOLBAR_SHARE_ACTION;
    }

    @Override // com.expedia.productdetails.template.ProductDetailsComponent
    /* renamed from: isEnabled */
    public boolean getIsEnabled() {
        return this.tnLEvaluator.isVariantOne(TnLMVTValue.SHARE_BUTTON_HOTEL_PDP, true);
    }
}
