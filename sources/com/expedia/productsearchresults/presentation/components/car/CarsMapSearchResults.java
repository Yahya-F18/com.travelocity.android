package com.expedia.productsearchresults.presentation.components.car;

import ae2.C0695f;
import ae2.C0709j1;
import ae2.C0712k1;
import ae2.InterfaceC0701h;
import ae2.PropertyMapConfiguration;
import android.content.Context;
import android.content.res.Resources;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.androidcommon.socialshare.data.ShareDataKt;
import com.expedia.bookings.androidcommon.tracking.EGMapMemoryLogger;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.platformfeatures.LineOfBusiness;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.cars.utils.CarConstants;
import com.expedia.data.CountValue;
import com.expedia.data.UniversalLocalProviderKt;
import com.expedia.data.UniversalSearchParams;
import com.expedia.productsearchresults.data.UniversalPropertiesInputStateKt;
import com.expedia.productsearchresults.presentation.ProductSearchResultsAction;
import com.expedia.productsearchresults.template.ProductSearchResultsParams;
import com.expedia.productsearchresults.template.SearchResultsComponent;
import com.expedia.productsearchresults.template.SearchResultsComponentId;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ConditionArgument;
import java.util.List;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import p658v0.InterfaceC76973a;
import vz2.AbstractC78634e;

/* compiled from: CarsMapSearchResults.kt */
@Metadata(m122959d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J)\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J;\u0010\u001b\u001a\u00020\u00192\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00190\u0017H\u0017¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001dR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001eR\u0014\u0010\"\u001a\u00020\u001f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b \u0010!R\u0014\u0010#\u001a\u00020\u00158VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b#\u0010$¨\u0006%"}, m122960d2 = {"Lcom/expedia/productsearchresults/presentation/components/car/CarsMapSearchResults;", "Lcom/expedia/productsearchresults/template/SearchResultsComponent;", "Lcom/expedia/bookings/androidcommon/tracking/EGMapMemoryLogger;", "egMapMemoryLogger", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnlEvaluator", "<init>", "(Lcom/expedia/bookings/androidcommon/tracking/EGMapMemoryLogger;Lcom/expedia/bookings/tnl/TnLEvaluator;)V", "Lcom/expedia/bookings/platformfeatures/LineOfBusiness;", CarConstants.KEY_LINE_OF_BUSINESS, "Landroid/content/Context;", "context", "Lae2/j1;", "mapListViewModel", "Lae2/x0;", "createMapConfiguration", "(Lcom/expedia/bookings/platformfeatures/LineOfBusiness;Landroid/content/Context;Lae2/j1;)Lae2/x0;", "Landroidx/compose/ui/Modifier;", "modifier", "Lcom/expedia/productsearchresults/template/ProductSearchResultsParams;", "stateParams", "", "choreographyEnabled", "Lkotlin/Function1;", "Lcom/expedia/productsearchresults/presentation/ProductSearchResultsAction;", "", "onAction", "ComponentView", "(Landroidx/compose/ui/Modifier;Lcom/expedia/productsearchresults/template/ProductSearchResultsParams;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lcom/expedia/bookings/androidcommon/tracking/EGMapMemoryLogger;", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "Lcom/expedia/productsearchresults/template/SearchResultsComponentId;", "getIdentifier", "()Lcom/expedia/productsearchresults/template/SearchResultsComponentId;", ConditionArgument.JSON_PROPERTY_IDENTIFIER, "isEnabled", "()Z", "product-search-results_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class CarsMapSearchResults extends SearchResultsComponent {
    public static final int $stable = 8;

    @NotNull
    private final EGMapMemoryLogger egMapMemoryLogger;

    @NotNull
    private final TnLEvaluator tnlEvaluator;

    public CarsMapSearchResults(@NotNull EGMapMemoryLogger egMapMemoryLogger, @NotNull TnLEvaluator tnlEvaluator) {
        Intrinsics.checkNotNullParameter(egMapMemoryLogger, "egMapMemoryLogger");
        Intrinsics.checkNotNullParameter(tnlEvaluator, "tnlEvaluator");
        this.egMapMemoryLogger = egMapMemoryLogger;
        this.tnlEvaluator = tnlEvaluator;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ComponentView$lambda$3$lambda$2$lambda$1(Function1 function1, InterfaceC0701h interaction) {
        Intrinsics.checkNotNullParameter(interaction, "interaction");
        function1.invoke(new ProductSearchResultsAction.ProductMapAction(interaction));
        return Unit.f159932a;
    }

    private final PropertyMapConfiguration createMapConfiguration(LineOfBusiness lineOfBusiness, Context context, C0709j1 mapListViewModel) {
        if (lineOfBusiness != LineOfBusiness.CARS) {
            return null;
        }
        mapListViewModel.m2234K4(true);
        boolean zIsVariantOne$default = TnLEvaluator.DefaultImpls.isVariantOne$default(this.tnlEvaluator, TnLMVTValue.Cars_SRP_on_Universal_Post_MVP_Fast_Follows, false, 2, null);
        Resources resources = context.getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        return new PropertyMapConfiguration(false, zIsVariantOne$default, null, false, false, CarsMapSearchResultsKt.createCarEGMapConfiguration(resources, mapListViewModel, this.egMapMemoryLogger), null, false, PhoneLaunchActivity.RequestCodeConstants.LEARN_MORE_ABOUT_LOYALTY_REQUEST_CODE, null);
    }

    @Override // com.expedia.productsearchresults.template.SearchResultsComponent
    public void ComponentView(@NotNull Modifier modifier, @NotNull ProductSearchResultsParams stateParams, boolean z14, @NotNull final Function1<? super ProductSearchResultsAction, Unit> onAction, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(stateParams, "stateParams");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        interfaceC3048a.mo12271u(618542883);
        if (C3049b.m12463J()) {
            C3049b.m12472S(618542883, i14, -1, "com.expedia.productsearchresults.presentation.components.car.CarsMapSearchResults.ComponentView (CarsMapSearchResults.kt:57)");
        }
        UniversalSearchParams searchParams = stateParams.getSearchParamsState().getValue().getSearchParams();
        List<CountValue> paginationParams = stateParams.getSearchParamsState().getValue().getPaginationParams();
        AbstractC78634e batching = stateParams.getSearchParamsState().getValue().getBatching();
        Context context = (Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
        interfaceC3048a.mo12271u(-895898038);
        boolean zMo12268t = interfaceC3048a.mo12268t(searchParams) | interfaceC3048a.mo12268t(paginationParams) | interfaceC3048a.mo12268t(batching);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = C53513x2.m167685f(UniversalPropertiesInputStateKt.getLodgingPropertiesInputState(searchParams, paginationParams, batching), null, 2, null);
            interfaceC3048a.mo12187I(objMo12199O);
        }
        InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
        interfaceC3048a.mo12262r();
        LineOfBusiness lineOfBusiness = (LineOfBusiness) interfaceC3048a.mo12231e(UniversalLocalProviderKt.getLocalLobProvider());
        C0709j1 c0709j1M2290a = C0712k1.m2290a(ShareDataKt.toLineOfBusinessDomain(lineOfBusiness), null, null, null, interfaceC3048a, 0, 14);
        PropertyMapConfiguration propertyMapConfigurationCreateMapConfiguration = createMapConfiguration(lineOfBusiness, context, c0709j1M2290a);
        if (propertyMapConfigurationCreateMapConfiguration != null) {
            boolean z15 = true;
            InterfaceC76973a interfaceC76973aM241308e = C76975c.m241308e(1625673195, true, new Function3<Throwable, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.productsearchresults.presentation.components.car.CarsMapSearchResults$ComponentView$1$1
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(Throwable th4, InterfaceC3048a interfaceC3048a2, Integer num) {
                    invoke(th4, interfaceC3048a2, num.intValue());
                    return Unit.f159932a;
                }

                public final void invoke(Throwable throwable, InterfaceC3048a interfaceC3048a2, int i15) {
                    Intrinsics.checkNotNullParameter(throwable, "throwable");
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(1625673195, i15, -1, "com.expedia.productsearchresults.presentation.components.car.CarsMapSearchResults.ComponentView.<anonymous>.<anonymous> (CarsMapSearchResults.kt:88)");
                    }
                    onAction.invoke(new ProductSearchResultsAction.ErrorEvent(throwable, null, 2, null));
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }, interfaceC3048a, 54);
            interfaceC3048a.mo12271u(487279185);
            if ((((i14 & 7168) ^ 3072) <= 2048 || !interfaceC3048a.mo12268t(onAction)) && (i14 & 3072) != 2048) {
                z15 = false;
            }
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (z15 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function1() { // from class: com.expedia.productsearchresults.presentation.components.car.c
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CarsMapSearchResults.ComponentView$lambda$3$lambda$2$lambda$1(onAction, (InterfaceC0701h) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            C0695f.m2172d(modifier, interfaceC53449i1, null, interfaceC76973aM241308e, propertyMapConfigurationCreateMapConfiguration, c0709j1M2290a, false, null, (Function1) objMo12199O2, null, interfaceC3048a, (i14 & 14) | 3072 | (PropertyMapConfiguration.f3629i << 12), 708);
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }

    @Override // com.expedia.productsearchresults.template.SearchResultsComponent
    @NotNull
    public SearchResultsComponentId getIdentifier() {
        return SearchResultsComponentId.CARS_MAP_VIEW;
    }

    @Override // com.expedia.productsearchresults.template.SearchResultsComponent
    public boolean isEnabled() {
        return true;
    }
}
