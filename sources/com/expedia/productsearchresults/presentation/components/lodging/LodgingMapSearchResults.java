package com.expedia.productsearchresults.presentation.components.lodging;

import ae2.C0695f;
import ae2.C0709j1;
import ae2.C0712k1;
import ae2.InterfaceC0701h;
import ae2.PropertyMapConfiguration;
import android.content.Context;
import android.content.res.Resources;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.android.maps.api.ActionOnMapClick;
import com.expedia.android.maps.api.CameraMoveReason;
import com.expedia.android.maps.api.EGCameraState;
import com.expedia.android.maps.api.MapFeature;
import com.expedia.android.maps.api.MapIdentifiable;
import com.expedia.android.maps.api.configuration.EGMapClusteringConfiguration;
import com.expedia.android.maps.api.configuration.EGMapConfiguration;
import com.expedia.android.maps.api.configuration.EGMapFeatureConfiguration;
import com.expedia.android.maps.api.configuration.EGMapGesturesConfiguration;
import com.expedia.android.maps.clustering.ActionOnClusterClick;
import com.expedia.android.maps.clustering.ClusterAlgorithm;
import com.expedia.bookings.androidcommon.config.ProductFlavourFeatureConfig;
import com.expedia.bookings.androidcommon.tracking.EGMapMemoryLogger;
import com.expedia.bookings.androidcommon.utils.DeviceTypeProvider;
import com.expedia.bookings.androidcommon.utils.MapSettings;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.data.CountValue;
import com.expedia.data.UniversalSearchParams;
import com.expedia.productsearchresults.data.UniversalPropertiesInputStateKt;
import com.expedia.productsearchresults.presentation.ProductSearchResultsAction;
import com.expedia.productsearchresults.presentation.components.QuickFiltersBarKt;
import com.expedia.productsearchresults.template.ProductSearchResultsParams;
import com.expedia.productsearchresults.template.SearchResultsComponent;
import com.expedia.productsearchresults.template.SearchResultsComponentId;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ConditionArgument;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import ir1.EnumC35430a;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import ke.EgdsMapFeature;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.C41076s;
import kotlin.collections.C41077t;
import kotlin.collections.C41080w;
import kotlin.collections.C41081x;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.xx1;
import org.jetbrains.annotations.NotNull;
import p497oy.LodgingCard;
import p658v0.C76975c;
import td2.LodgingPropertiesInputState;

/* compiled from: LodgingMapSearchResults.kt */
@Metadata(m122959d1 = {"\u0000´\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J;\u0010\u001b\u001a\u00020\u00192\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00190\u0017H\u0017¢\u0006\u0004\b\u001b\u0010\u001cJ9\u0010#\u001a\u00020\u00192\u0006\u0010\u001e\u001a\u00020\u001d2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00150\u001f2\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00190\u0017H\u0001¢\u0006\u0004\b!\u0010\"J!\u0010*\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020&0%\u0012\u0004\u0012\u00020'0$H\u0001¢\u0006\u0004\b(\u0010)J\u008c\u0001\u0010<\u001a\u0002092\u0006\u0010,\u001a\u00020+2'\u00102\u001a#\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020&0-¢\u0006\f\b.\u0012\b\b/\u0012\u0004\b\b(0\u0012\u0004\u0012\u0002010\u00172#\u00105\u001a\u001f\u0012\u0013\u0012\u001103¢\u0006\f\b.\u0012\b\b/\u0012\u0004\b\b(4\u0012\u0006\u0012\u0004\u0018\u00010&0\u00172%\b\u0002\u00108\u001a\u001f\u0012\u0013\u0012\u001106¢\u0006\f\b.\u0012\b\b/\u0012\u0004\b\b(7\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0017H\u0001¢\u0006\u0004\b:\u0010;Je\u0010@\u001a\u00020=2\u0006\u0010,\u001a\u00020+2'\u00102\u001a#\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020&0-¢\u0006\f\b.\u0012\b\b/\u0012\u0004\b\b(0\u0012\u0004\u0012\u0002010\u00172#\u00105\u001a\u001f\u0012\u0013\u0012\u001103¢\u0006\f\b.\u0012\b\b/\u0012\u0004\b\b(4\u0012\u0006\u0012\u0004\u0018\u00010&0\u0017H\u0001¢\u0006\u0004\b>\u0010?R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010AR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010BR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010CR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010DR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010ER\u0014\u0010F\u001a\u00020\u00158BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bF\u0010GR\u0014\u0010I\u001a\u00020\u00158BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bH\u0010GR\u0014\u0010M\u001a\u00020J8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bK\u0010LR\u0014\u0010N\u001a\u00020\u00158VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bN\u0010G¨\u0006O"}, m122960d2 = {"Lcom/expedia/productsearchresults/presentation/components/lodging/LodgingMapSearchResults;", "Lcom/expedia/productsearchresults/template/SearchResultsComponent;", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "Lcom/expedia/bookings/androidcommon/tracking/EGMapMemoryLogger;", "egMapMemoryLogger", "Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;", "productFlavourFeatureConfig", "Lcom/expedia/bookings/androidcommon/utils/DeviceTypeProvider;", "deviceTypeProvider", "Lcom/expedia/productsearchresults/presentation/components/lodging/LodgingPropertySearchFooterProviderFactory;", "footerProviderFactory", "<init>", "(Lcom/expedia/bookings/tnl/TnLEvaluator;Lcom/expedia/bookings/androidcommon/tracking/EGMapMemoryLogger;Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;Lcom/expedia/bookings/androidcommon/utils/DeviceTypeProvider;Lcom/expedia/productsearchresults/presentation/components/lodging/LodgingPropertySearchFooterProviderFactory;)V", "Lcom/expedia/bookings/androidcommon/utils/MapSettings;", "mapSettings", "()Lcom/expedia/bookings/androidcommon/utils/MapSettings;", "Landroidx/compose/ui/Modifier;", "modifier", "Lcom/expedia/productsearchresults/template/ProductSearchResultsParams;", "stateParams", "", "choreographyEnabled", "Lkotlin/Function1;", "Lcom/expedia/productsearchresults/presentation/ProductSearchResultsAction;", "", "onAction", "ComponentView", "(Landroidx/compose/ui/Modifier;Lcom/expedia/productsearchresults/template/ProductSearchResultsParams;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lae2/h;", "interaction", "Ln0/i1;", "mergeDescendants", "lodgingMapInteraction$product_search_results_release", "(Lae2/h;Ln0/i1;Lkotlin/jvm/functions/Function1;)V", "lodgingMapInteraction", "", "", "", "Lcom/expedia/android/maps/api/configuration/EGMapClusteringConfiguration;", "getEGMapClusteringConfiguration$product_search_results_release", "()Ljava/util/Map;", "getEGMapClusteringConfiguration", "Landroid/content/res/Resources;", "resources", "", "Lkotlin/ParameterName;", "name", "hotelsId", "", "hotelsIdInLodgingListCounter", "Lcom/expedia/android/maps/api/MapFeature;", "mapFeature", "mapFeatureContentDescriptor", "Lcom/expedia/android/maps/api/CameraMoveReason;", "reason", "cameraMoveEnded", "Lcom/expedia/android/maps/api/configuration/EGMapConfiguration;", "createEGMapConfiguration$product_search_results_release", "(Landroid/content/res/Resources;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Lcom/expedia/android/maps/api/configuration/EGMapConfiguration;", "createEGMapConfiguration", "Lcom/expedia/productsearchresults/presentation/components/lodging/LodgingSRPMarkerFactory;", "getMarkerFactory$product_search_results_release", "(Landroid/content/res/Resources;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Lcom/expedia/productsearchresults/presentation/components/lodging/LodgingSRPMarkerFactory;", "getMarkerFactory", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "Lcom/expedia/bookings/androidcommon/tracking/EGMapMemoryLogger;", "Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;", "Lcom/expedia/bookings/androidcommon/utils/DeviceTypeProvider;", "Lcom/expedia/productsearchresults/presentation/components/lodging/LodgingPropertySearchFooterProviderFactory;", "isCustomPlaceEnabled", "()Z", "getLoadingStateEnabled", "loadingStateEnabled", "Lcom/expedia/productsearchresults/template/SearchResultsComponentId;", "getIdentifier", "()Lcom/expedia/productsearchresults/template/SearchResultsComponentId;", ConditionArgument.JSON_PROPERTY_IDENTIFIER, "isEnabled", "product-search-results_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class LodgingMapSearchResults extends SearchResultsComponent {
    public static final int $stable = 8;

    @NotNull
    private final DeviceTypeProvider deviceTypeProvider;

    @NotNull
    private final EGMapMemoryLogger egMapMemoryLogger;

    @NotNull
    private final LodgingPropertySearchFooterProviderFactory footerProviderFactory;

    @NotNull
    private final ProductFlavourFeatureConfig productFlavourFeatureConfig;

    @NotNull
    private final TnLEvaluator tnLEvaluator;

    public LodgingMapSearchResults(@NotNull TnLEvaluator tnLEvaluator, @NotNull EGMapMemoryLogger egMapMemoryLogger, @NotNull ProductFlavourFeatureConfig productFlavourFeatureConfig, @NotNull DeviceTypeProvider deviceTypeProvider, @NotNull LodgingPropertySearchFooterProviderFactory footerProviderFactory) {
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        Intrinsics.checkNotNullParameter(egMapMemoryLogger, "egMapMemoryLogger");
        Intrinsics.checkNotNullParameter(productFlavourFeatureConfig, "productFlavourFeatureConfig");
        Intrinsics.checkNotNullParameter(deviceTypeProvider, "deviceTypeProvider");
        Intrinsics.checkNotNullParameter(footerProviderFactory, "footerProviderFactory");
        this.tnLEvaluator = tnLEvaluator;
        this.egMapMemoryLogger = egMapMemoryLogger;
        this.productFlavourFeatureConfig = productFlavourFeatureConfig;
        this.deviceTypeProvider = deviceTypeProvider;
        this.footerProviderFactory = footerProviderFactory;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int ComponentView$lambda$4$lambda$3(C0709j1 c0709j1, Iterable hotelsId) {
        Intrinsics.checkNotNullParameter(hotelsId, "hotelsId");
        List<LodgingCard> listM2243P3 = c0709j1.m2243P3();
        int i14 = 0;
        if ((listM2243P3 instanceof Collection) && listM2243P3.isEmpty()) {
            return 0;
        }
        Iterator<T> it = listM2243P3.iterator();
        while (it.hasNext()) {
            if (CollectionsKt.m123339k0(hotelsId, ((LodgingCard) it.next()).getId()) && (i14 = i14 + 1) < 0) {
                C41063f.m123536w();
            }
        }
        return i14;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String ComponentView$lambda$7$lambda$6(C0709j1 c0709j1, MapFeature mapFeature) {
        Object next;
        Intrinsics.checkNotNullParameter(mapFeature, "mapFeature");
        List<EgdsMapFeature> listM2231J3 = c0709j1.m2231J3();
        if (listM2231J3 != null) {
            Iterator<T> it = listM2231J3.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (Intrinsics.m123810e(((EgdsMapFeature) next).getId(), mapFeature.getId())) {
                    break;
                }
            }
            EgdsMapFeature egdsMapFeature = (EgdsMapFeature) next;
            if (egdsMapFeature != null) {
                return egdsMapFeature.getOnEnterAccessibilityMessage();
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ComponentView$lambda$9$lambda$8(LodgingMapSearchResults lodgingMapSearchResults, InterfaceC53449i1 interfaceC53449i1, Function1 function1, InterfaceC0701h it) {
        Intrinsics.checkNotNullParameter(it, "it");
        lodgingMapSearchResults.lodgingMapInteraction$product_search_results_release(it, interfaceC53449i1, function1);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit createEGMapConfiguration$lambda$11$lambda$10(Function1 function1, EGCameraState eGCameraState, CameraMoveReason reason) {
        Intrinsics.checkNotNullParameter(eGCameraState, "<unused var>");
        Intrinsics.checkNotNullParameter(reason, "reason");
        function1.invoke(reason);
        return Unit.f159932a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ EGMapConfiguration createEGMapConfiguration$product_search_results_release$default(LodgingMapSearchResults lodgingMapSearchResults, Resources resources, Function1 function1, Function1 function12, Function1 function13, int i14, Object obj) {
        if ((i14 & 8) != 0) {
            function13 = null;
        }
        return lodgingMapSearchResults.createEGMapConfiguration$product_search_results_release(resources, function1, function12, function13);
    }

    private final boolean getLoadingStateEnabled() {
        return TnLEvaluator.DefaultImpls.isVariant$default(this.tnLEvaluator, TnLMVTValue.LOADING_STATE_ON_SRP_MAP_CARD, false, 2, null);
    }

    private final boolean isCustomPlaceEnabled() {
        return this.tnLEvaluator.isVariant(TnLMVTValue.CUSTOM_PLACE_ON_SRP_MAP, true);
    }

    private final MapSettings mapSettings() {
        return this.productFlavourFeatureConfig.hotelSettingsProvider(this.tnLEvaluator, this.deviceTypeProvider).getSerpMapSettings();
    }

    @Override // com.expedia.productsearchresults.template.SearchResultsComponent
    public void ComponentView(@NotNull Modifier modifier, @NotNull ProductSearchResultsParams stateParams, boolean z14, @NotNull final Function1<? super ProductSearchResultsAction, Unit> onAction, InterfaceC3048a interfaceC3048a, int i14) {
        float fM48380i4;
        float fM48380i42;
        float fM48380i43;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(stateParams, "stateParams");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        interfaceC3048a.mo12271u(816464803);
        if (C3049b.m12463J()) {
            C3049b.m12472S(816464803, i14, -1, "com.expedia.productsearchresults.presentation.components.lodging.LodgingMapSearchResults.ComponentView (LodgingMapSearchResults.kt:81)");
        }
        final C0709j1 c0709j1M2290a = C0712k1.m2290a(xx1.f206408l, null, null, null, interfaceC3048a, 6, 14);
        interfaceC3048a.mo12271u(350101702);
        Object objMo12199O = interfaceC3048a.mo12199O();
        InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
        if (objMo12199O == companion.m12453a()) {
            objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
            interfaceC3048a.mo12187I(objMo12199O);
        }
        final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
        interfaceC3048a.mo12262r();
        UniversalSearchParams searchParams = stateParams.getSearchParamsState().getValue().getSearchParams();
        List<CountValue> paginationParams = stateParams.getSearchParamsState().getValue().getPaginationParams();
        interfaceC3048a.mo12271u(350109231);
        boolean zMo12268t = interfaceC3048a.mo12268t(searchParams) | interfaceC3048a.mo12268t(paginationParams);
        Object objMo12199O2 = interfaceC3048a.mo12199O();
        if (zMo12268t || objMo12199O2 == companion.m12453a()) {
            objMo12199O2 = C53513x2.m167685f(UniversalPropertiesInputStateKt.getLodgingPropertiesInputState$default(searchParams, paginationParams, null, 4, null), null, 2, null);
            interfaceC3048a.mo12187I(objMo12199O2);
        }
        final InterfaceC53449i1 interfaceC53449i12 = (InterfaceC53449i1) objMo12199O2;
        interfaceC3048a.mo12262r();
        Modifier modifierM15206a = C3519q2.m15206a(modifier, LodgingMapSearchResultsKt.PROPERTY_DYNAMIC_MAP_TEST_TAG);
        LodgingPropertySearchFooterProvider lodgingPropertySearchFooterProviderCreate = this.footerProviderFactory.create((LodgingPropertiesInputState) interfaceC53449i12.getValue());
        boolean zBooleanValue = ((Boolean) interfaceC53449i1.getValue()).booleanValue();
        if (isCustomPlaceEnabled()) {
            interfaceC3048a.mo12271u(350130638);
            fM48380i4 = C18518c.f60317a.m48493w5(interfaceC3048a, C18518c.f60318b);
        } else {
            interfaceC3048a.mo12271u(350131500);
            fM48380i4 = C18518c.f60317a.m48380i4(interfaceC3048a, C18518c.f60318b);
        }
        interfaceC3048a.mo12262r();
        if (isCustomPlaceEnabled()) {
            interfaceC3048a.mo12271u(350133902);
            fM48380i42 = C18518c.f60317a.m48493w5(interfaceC3048a, C18518c.f60318b);
        } else {
            interfaceC3048a.mo12271u(350134764);
            fM48380i42 = C18518c.f60317a.m48380i4(interfaceC3048a, C18518c.f60318b);
        }
        interfaceC3048a.mo12262r();
        if (isCustomPlaceEnabled()) {
            interfaceC3048a.mo12271u(350137102);
            fM48380i43 = C18518c.f60317a.m48493w5(interfaceC3048a, C18518c.f60318b);
        } else {
            interfaceC3048a.mo12271u(350137964);
            fM48380i43 = C18518c.f60317a.m48380i4(interfaceC3048a, C18518c.f60318b);
        }
        interfaceC3048a.mo12262r();
        InterfaceC2006f1 interfaceC2006f1M7341d = C1998d1.m7341d(fM48380i42, fM48380i4, fM48380i43, C18518c.f60317a.m48461s5(interfaceC3048a, C18518c.f60318b));
        Resources resources = ((Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g())).getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        interfaceC3048a.mo12271u(350146153);
        boolean zMo12268t2 = interfaceC3048a.mo12268t(c0709j1M2290a);
        Object objMo12199O3 = interfaceC3048a.mo12199O();
        if (zMo12268t2 || objMo12199O3 == companion.m12453a()) {
            objMo12199O3 = new Function1() { // from class: com.expedia.productsearchresults.presentation.components.lodging.d
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Integer.valueOf(LodgingMapSearchResults.ComponentView$lambda$4$lambda$3(c0709j1M2290a, (Iterable) obj));
                }
            };
            interfaceC3048a.mo12187I(objMo12199O3);
        }
        Function1<? super Iterable<String>, Integer> function1 = (Function1) objMo12199O3;
        interfaceC3048a.mo12262r();
        interfaceC3048a.mo12271u(350152138);
        boolean zMo12268t3 = interfaceC3048a.mo12268t(c0709j1M2290a);
        Object objMo12199O4 = interfaceC3048a.mo12199O();
        if (zMo12268t3 || objMo12199O4 == companion.m12453a()) {
            objMo12199O4 = new Function1() { // from class: com.expedia.productsearchresults.presentation.components.lodging.e
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return LodgingMapSearchResults.ComponentView$lambda$7$lambda$6(c0709j1M2290a, (MapFeature) obj);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O4);
        }
        interfaceC3048a.mo12262r();
        PropertyMapConfiguration propertyMapConfiguration = new PropertyMapConfiguration(false, false, interfaceC2006f1M7341d, true, false, createEGMapConfiguration$product_search_results_release(resources, function1, (Function1) objMo12199O4, null), stateParams.getSnackbarHostState(), true, 3, null);
        interfaceC3048a.mo12271u(350179961);
        boolean zMo12203Q = interfaceC3048a.mo12203Q(this) | ((((i14 & 7168) ^ 3072) > 2048 && interfaceC3048a.mo12268t(onAction)) || (i14 & 3072) == 2048);
        Object objMo12199O5 = interfaceC3048a.mo12199O();
        if (zMo12203Q || objMo12199O5 == companion.m12453a()) {
            objMo12199O5 = new Function1() { // from class: com.expedia.productsearchresults.presentation.components.lodging.f
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return LodgingMapSearchResults.ComponentView$lambda$9$lambda$8(this.f54634d, interfaceC53449i1, onAction, (InterfaceC0701h) obj);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O5);
        }
        interfaceC3048a.mo12262r();
        C0695f.m2172d(modifierM15206a, interfaceC53449i12, lodgingPropertySearchFooterProviderCreate, null, propertyMapConfiguration, c0709j1M2290a, zBooleanValue, null, (Function1) objMo12199O5, C76975c.m241308e(-665160820, true, new Function3<C0709j1, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.productsearchresults.presentation.components.lodging.LodgingMapSearchResults.ComponentView.4
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(C0709j1 c0709j1, InterfaceC3048a interfaceC3048a2, Integer num) {
                invoke(c0709j1, interfaceC3048a2, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(C0709j1 it, InterfaceC3048a interfaceC3048a2, int i15) {
                Intrinsics.checkNotNullParameter(it, "it");
                if ((i15 & 17) == 16 && interfaceC3048a2.mo12229d()) {
                    interfaceC3048a2.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-665160820, i15, -1, "com.expedia.productsearchresults.presentation.components.lodging.LodgingMapSearchResults.ComponentView.<anonymous> (LodgingMapSearchResults.kt:124)");
                }
                QuickFiltersBarKt.ProductSearchResultsQuickFiltersBar(interfaceC53449i12.getValue(), true, onAction, interfaceC3048a2, LodgingPropertiesInputState.f289511h | 48);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }, interfaceC3048a, 54), interfaceC3048a, (PropertyMapConfiguration.f3629i << 12) | 805306368, ModuleDescriptor.MODULE_VERSION);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }

    @NotNull
    public final EGMapConfiguration createEGMapConfiguration$product_search_results_release(@NotNull Resources resources, @NotNull Function1<? super Iterable<String>, Integer> hotelsIdInLodgingListCounter, @NotNull Function1<? super MapFeature, String> mapFeatureContentDescriptor, final Function1<? super CameraMoveReason, Unit> cameraMoveEnded) {
        Intrinsics.checkNotNullParameter(resources, "resources");
        Intrinsics.checkNotNullParameter(hotelsIdInLodgingListCounter, "hotelsIdInLodgingListCounter");
        Intrinsics.checkNotNullParameter(mapFeatureContentDescriptor, "mapFeatureContentDescriptor");
        LodgingSRPMarkerFactory markerFactory$product_search_results_release = getMarkerFactory$product_search_results_release(resources, hotelsIdInLodgingListCounter, mapFeatureContentDescriptor);
        Set setM123628d = C41080w.m123628d(ActionOnMapClick.CLEAR_SELECTED);
        EGMapMemoryLogger eGMapMemoryLogger = this.egMapMemoryLogger;
        EnumC35430a enumC35430a = EnumC35430a.f135354o;
        EGMapFeatureConfiguration eGMapFeatureConfiguration = new EGMapFeatureConfiguration(C41076s.m123584f(TuplesKt.m122991a(C41080w.m123628d(enumC35430a.getValue()), MapFeature.MarkerType.PRICE)), C41076s.m123584f(TuplesKt.m122991a(C41080w.m123628d(enumC35430a.getValue()), C41062e.m123518e(MapIdentifiable.ActionOnClick.SELECT))), C41076s.m123584f(TuplesKt.m122991a(C41080w.m123628d(enumC35430a.getValue()), C41062e.m123518e(MapIdentifiable.ActionOnSelect.HIGHLIGHT))), C41076s.m123584f(TuplesKt.m122991a(C41080w.m123628d(enumC35430a.getValue()), C41062e.m123518e(MapIdentifiable.ActionOnDeselect.DEHIGHLIGHT))), null, C41077t.m123594n(TuplesKt.m122991a(C41080w.m123628d(MapIdentifiable.HIGHLIGHTED_LABEL), Float.valueOf(20.0f)), TuplesKt.m122991a(C41080w.m123628d(MapIdentifiable.Status.Available.INSTANCE.getLabel()), Float.valueOf(10.0f))), null, null, null, null, null, null, null, C41076s.m123584f(TuplesKt.m122991a(C41080w.m123628d(EnumC35430a.f135336C.getValue()), 3)), null, getEGMapClusteringConfiguration$product_search_results_release(), null, 90064, null);
        Set setM123628d2 = C41080w.m123628d(EnumC35430a.f135338E.getValue());
        Float fValueOf = Float.valueOf(15.0f);
        return new EGMapConfiguration(0.0f, null, null, false, false, 0, 0, 0, 0, 0, 0, 0.0f, 0.0f, 0, null, markerFactory$product_search_results_release, setM123628d, null, null, null, null, null, null, null, null, null, null, cameraMoveEnded != null ? new C17469x1007bd4c(new Function2() { // from class: com.expedia.productsearchresults.presentation.components.lodging.c
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return LodgingMapSearchResults.createEGMapConfiguration$lambda$11$lambda$10(cameraMoveEnded, (EGCameraState) obj, (CameraMoveReason) obj2);
            }
        }) : null, null, null, null, null, null, null, eGMapMemoryLogger, new EGMapFeatureConfiguration(null, null, null, null, null, C41077t.m123594n(TuplesKt.m122991a(setM123628d2, fValueOf), TuplesKt.m122991a(C41080w.m123628d(EnumC35430a.f135339F.getValue()), fValueOf)), null, null, null, null, null, null, null, null, null, null, null, 131039, null), eGMapFeatureConfiguration, new EGMapGesturesConfiguration(false, false, false, false, 10, null), null, null, null, -134316049, 451, null);
    }

    @NotNull
    public final Map<Set<String>, EGMapClusteringConfiguration> getEGMapClusteringConfiguration$product_search_results_release() {
        return mapSettings().isClusteringEnabled() ? C41076s.m123584f(TuplesKt.m122991a(C41081x.m123629e(), new EGMapClusteringConfiguration(C41062e.m123518e(ActionOnClusterClick.ZOOM_TO_EXTENT), ClusterAlgorithm.NON_HIERARCHICAL_DISTANCE_BASED, 0.0f, 15.0f, 11, true, 10.0f, null, 100, C41081x.m123634j(MapIdentifiable.HIGHLIGHTED_LABEL, MapIdentifiable.Status.Unavailable.INSTANCE.getLabel()), 128, null))) : C41076s.m123584f(TuplesKt.m122991a(C41081x.m123629e(), new EGMapClusteringConfiguration(null, null, 0.0f, 0.0f, 0, false, 0.0f, null, 0, null, 1023, null)));
    }

    @Override // com.expedia.productsearchresults.template.SearchResultsComponent
    @NotNull
    public SearchResultsComponentId getIdentifier() {
        return SearchResultsComponentId.LODGING_MAP_VIEW;
    }

    @NotNull
    public final LodgingSRPMarkerFactory getMarkerFactory$product_search_results_release(@NotNull Resources resources, @NotNull Function1<? super Iterable<String>, Integer> hotelsIdInLodgingListCounter, @NotNull Function1<? super MapFeature, String> mapFeatureContentDescriptor) {
        Intrinsics.checkNotNullParameter(resources, "resources");
        Intrinsics.checkNotNullParameter(hotelsIdInLodgingListCounter, "hotelsIdInLodgingListCounter");
        Intrinsics.checkNotNullParameter(mapFeatureContentDescriptor, "mapFeatureContentDescriptor");
        return new LodgingSRPMarkerFactory(resources, getLoadingStateEnabled(), hotelsIdInLodgingListCounter, mapFeatureContentDescriptor);
    }

    @Override // com.expedia.productsearchresults.template.SearchResultsComponent
    public boolean isEnabled() {
        return true;
    }

    public final void lodgingMapInteraction$product_search_results_release(@NotNull InterfaceC0701h interaction, @NotNull InterfaceC53449i1<Boolean> mergeDescendants, @NotNull Function1<? super ProductSearchResultsAction, Unit> onAction) {
        Intrinsics.checkNotNullParameter(interaction, "interaction");
        Intrinsics.checkNotNullParameter(mergeDescendants, "mergeDescendants");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        if (interaction instanceof InterfaceC0701h.f) {
            mergeDescendants.setValue(Boolean.TRUE);
            return;
        }
        if (interaction instanceof InterfaceC0701h.d) {
            mergeDescendants.setValue(Boolean.FALSE);
        } else if (!(interaction instanceof InterfaceC0701h.e)) {
            onAction.invoke(new ProductSearchResultsAction.ProductMapAction(interaction));
        } else {
            mergeDescendants.setValue(Boolean.FALSE);
            onAction.invoke(new ProductSearchResultsAction.ProductMapAction(interaction));
        }
    }
}
