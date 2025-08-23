package com.expedia.cars.components;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.cars.analytics.Analytics;
import com.expedia.cars.components.mockData.MockLocationDetails;
import com.expedia.cars.data.LocationDisplayConfig;
import com.expedia.cars.data.details.Action;
import com.expedia.cars.data.details.CarActionableItem;
import com.expedia.cars.data.details.CarDetailsMap;
import com.expedia.cars.data.details.Location;
import com.expedia.cars.data.details.RentalLocations;
import com.expedia.cars.detail.CarDetailEvents;
import com.expedia.cars.jacoco.NoTestCoverageGenerated;
import com.expedia.cars.utils.AnalyticsExtensionsKt;
import com.expedia.cars.utils.CarConstants;
import com.expedia.cars.utils.CarsKeyRentalPolicy;
import com.expedia.cars.utils.CarsMapOnPdp;
import com.expedia.cars.utils.CarsRentalLocationTestingTags;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.components.core.composables.C18452r;
import com.expediagroup.egds.components.core.composables.C18462u;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18518c;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.C53423d0;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53493s2;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.InterfaceC53418c0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import oc3.ExpandoPeekLink;
import org.jetbrains.annotations.NotNull;
import p607t1.C71330i;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import sb3.EGDSCardAttributes;
import sb3.EGDSCardContent;
import sb3.EnumC68177b;
import sb3.EnumC68178c;
import tc3.EnumC72105i;
import tl.CarAnalytics;
import tl.CarPickupRequirementDetailsForSupplier;
import tl.PickUpInstructions;

/* compiled from: DetailRentalLocationCard.kt */
@Metadata(m122959d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a5\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0001¢\u0006\u0004\b\b\u0010\t\u001a5\u0010\n\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0007¢\u0006\u0004\b\n\u0010\t\u001a'\u0010\r\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00060\u000bH\u0007¢\u0006\u0004\b\r\u0010\u000e\u001a#\u0010\u0013\u001a\u00020\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0007¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u0017\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0011H\u0003¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0017\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u000fH\u0003¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u000f\u0010\u001b\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u001b\u0010\u001c\u001a5\u0010 \u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001d2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0007¢\u0006\u0004\b \u0010!\u001a5\u0010(\u001a\u0004\u0018\u00010\"*\u0004\u0018\u00010\"2\u0006\u0010$\u001a\u00020#2\u0006\u0010%\u001a\u00020#2\u0006\u0010&\u001a\u00020#2\u0006\u0010'\u001a\u00020#¢\u0006\u0004\b(\u0010)¨\u00060²\u0006\u000e\u0010+\u001a\u00020*8\n@\nX\u008a\u008e\u0002²\u0006\f\u0010,\u001a\u00020\u001d8\nX\u008a\u0084\u0002²\u0006\u000e\u0010-\u001a\u0004\u0018\u00010\u001d8\nX\u008a\u0084\u0002²\u0006\u000e\u0010/\u001a\u00020.8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lcom/expedia/cars/data/LocationDisplayConfig;", "config", "Lkotlin/Function1;", "Lcom/expedia/cars/detail/CarDetailEvents;", "", "handleAction", "DetailRentalLocationCard", "(Landroidx/compose/ui/Modifier;Lcom/expedia/cars/data/LocationDisplayConfig;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "LocationContent", "Lkotlin/Function0;", "content", "PickUpRequirementComponentWithCard", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "Ltl/n9;", "pickUpLocationInstructions", "Ltl/k4;", "pickupRequirementDetailsForSupplier", "PickUpComponent", "(Ltl/n9;Ltl/k4;Landroidx/compose/runtime/a;I)V", "details", "ShowPickupRequirementDetails", "(Ltl/k4;Landroidx/compose/runtime/a;I)V", "instruction", "ShowPickUpLocationInstructions", "(Ltl/n9;Landroidx/compose/runtime/a;I)V", "DetailRentalLocationCardPreview", "(Landroidx/compose/runtime/a;I)V", "Lcom/expedia/cars/data/details/Location;", "pickupLocation", "dropoffLocation", "ObserveClipboardEvents", "(Lcom/expedia/cars/data/details/Location;Lcom/expedia/cars/data/details/Location;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lcom/expedia/cars/data/details/CarDetailsMap;", "Ltl/j;", "viewInMapAnalytics", "zoomInAnalytics", "zoomOutAnalytics", "dragAnalytics", "withUpdatedAnalytics", "(Lcom/expedia/cars/data/details/CarDetailsMap;Ltl/j;Ltl/j;Ltl/j;Ltl/j;)Lcom/expedia/cars/data/details/CarDetailsMap;", "", "expanded", "pickup", CarConstants.DROPOFF_KEY, "", "lastHandledText", "cars_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class DetailRentalLocationCardKt {
    public static final void DetailRentalLocationCard(Modifier modifier, @NotNull final LocationDisplayConfig config, @NotNull final Function1<? super CarDetailEvents, Unit> handleAction, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        final Modifier modifier3;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(handleAction, "handleAction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1602419801);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
            modifier2 = modifier;
        } else if ((i14 & 6) == 0) {
            modifier2 = modifier;
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier2) ? 4 : 2) | i14;
        } else {
            modifier2 = modifier;
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(config) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(handleAction) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier2;
        } else {
            modifier3 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1602419801, i16, -1, "com.expedia.cars.components.DetailRentalLocationCard (DetailRentalLocationCard.kt:72)");
            }
            C18436j.m46018h(new EGDSCardAttributes(new EGDSCardContent(true, null, C76975c.m241308e(-2042138581, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.cars.components.DetailRentalLocationCardKt.DetailRentalLocationCard.1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a2, Integer num) {
                    invoke(interfaceC3048a2, num.intValue());
                    return Unit.f159932a;
                }

                public final void invoke(InterfaceC3048a interfaceC3048a2, int i18) {
                    if ((i18 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                        interfaceC3048a2.mo12256p();
                        return;
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(-2042138581, i18, -1, "com.expedia.cars.components.DetailRentalLocationCard.<anonymous> (DetailRentalLocationCard.kt:77)");
                    }
                    DetailRentalLocationCardKt.LocationContent(modifier3, config, handleAction, interfaceC3048a2, 0, 0);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }, interfaceC3048aMo12172C, 54), 2, null), null, null, null, EnumC68178c.f272728e, false, false, 110, null), FocusableKt.m6657c(C2043r1.m7573h(modifier3, 0.0f, 1, null), false, null, 3, null), null, interfaceC3048aMo12172C, EGDSCardAttributes.f272704i, 4);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.cars.components.h6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return DetailRentalLocationCardKt.DetailRentalLocationCard$lambda$0(modifier3, config, handleAction, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DetailRentalLocationCard$lambda$0(Modifier modifier, LocationDisplayConfig locationDisplayConfig, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        DetailRentalLocationCard(modifier, locationDisplayConfig, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    @NoTestCoverageGenerated
    public static final void DetailRentalLocationCardPreview(InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(578879592);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(578879592, i14, -1, "com.expedia.cars.components.DetailRentalLocationCardPreview (DetailRentalLocationCard.kt:257)");
            }
            interfaceC3048aMo12172C.mo12271u(1426304545);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: com.expedia.cars.components.d6
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return DetailRentalLocationCardKt.DetailRentalLocationCardPreview$lambda$25$lambda$24((CarDetailEvents) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            Function1 function1 = (Function1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            MockLocationDetails mockLocationDetails = MockLocationDetails.INSTANCE;
            DetailRentalLocationCard(null, new LocationDisplayConfig(MockLocationDetails.mockRentalLocationCard$default(mockLocationDetails, false, 1, null), MockLocationDetails.mockRentalLocationCard$default(mockLocationDetails, false, 1, null).getPickupRequirements(), CarsKeyRentalPolicy.NO_POLICY, CarsMapOnPdp.MAP_LINK_WITH_IMAGE), function1, interfaceC3048aMo12172C, 384, 1);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.cars.components.e6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return DetailRentalLocationCardKt.DetailRentalLocationCardPreview$lambda$26(i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DetailRentalLocationCardPreview$lambda$25$lambda$24(CarDetailEvents it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DetailRentalLocationCardPreview$lambda$26(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        DetailRentalLocationCardPreview(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    public static final void LocationContent(Modifier modifier, @NotNull final LocationDisplayConfig config, @NotNull final Function1<? super CarDetailEvents, Unit> handleAction, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        final Modifier modifier3;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(handleAction, "handleAction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(121210329);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
            modifier2 = modifier;
        } else if ((i14 & 6) == 0) {
            modifier2 = modifier;
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier2) ? 4 : 2) | i14;
        } else {
            modifier2 = modifier;
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(config) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(handleAction) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier2;
        } else {
            Modifier modifier4 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(121210329, i16, -1, "com.expedia.cars.components.LocationContent (DetailRentalLocationCard.kt:96)");
            }
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifier4);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2044s c2044s = C2044s.f10280a;
            String title = config.getRentalLocation().getTitle();
            AbstractC52073a.e eVar = new AbstractC52073a.e(EnumC52076d.f208149f, null, 0, null, 14, null);
            Modifier.Companion companion2 = Modifier.INSTANCE;
            interfaceC3048aMo12172C.mo12271u(-623788128);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: com.expedia.cars.components.n6
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return DetailRentalLocationCardKt.LocationContent$lambda$4$lambda$2$lambda$1((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18465v0.m46468a(title, eVar, FocusableKt.m6657c(C77028m.m241498f(companion2, false, (Function1) objMo12199O, 1, null), false, null, 3, null), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.e.f208129f << 3, 56);
            Location pickUpLocation = config.getRentalLocation().getPickUpLocation();
            CarDetailsMap mapData = config.getRentalLocation().getPickUpLocation().getMapData();
            Analytics analytics = Analytics.INSTANCE;
            Location locationCopy$default = Location.copy$default(pickUpLocation, null, null, null, null, null, withUpdatedAnalytics(mapData, AnalyticsExtensionsKt.toCarAnalytics(analytics.getPICKUP_ADDRESS_THUMBNAIL()), AnalyticsExtensionsKt.toCarAnalytics(analytics.getPICKUP_MAP_ZOOM_IN()), AnalyticsExtensionsKt.toCarAnalytics(analytics.getPICKUP_MAP_ZOOM_OUT()), AnalyticsExtensionsKt.toCarAnalytics(analytics.getPICKUP_MAP_LOCATION_DRAG())), AnalyticsExtensionsKt.toCarAnalytics(analytics.getPICKUP_ADDRESS_CLICKED()), 31, null);
            int i18 = i16 << 3;
            int i19 = i18 & 7168;
            int i24 = i16;
            Modifier modifier5 = modifier4;
            LocationInfoComponentKt.LocationInfoComponent(null, locationCopy$default, config, handleAction, interfaceC3048aMo12172C, i18 & 8064, 1);
            Location pickUpLocation2 = config.getRentalLocation().getPickUpLocation();
            RentalLocations rentalLocation = config.getRentalLocation();
            if (rentalLocation.isLocationDataMerged()) {
                rentalLocation = null;
            }
            ObserveClipboardEvents(pickUpLocation2, rentalLocation != null ? rentalLocation.getDropOffLocation() : null, handleAction, interfaceC3048aMo12172C, i24 & 896);
            interfaceC3048aMo12172C.mo12271u(-623754092);
            if (config.getRentalLocation().isLocationDataMerged()) {
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            } else {
                C18452r.m46347a(C1998d1.m7352o(companion2, 0.0f, C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null), interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                LocationInfoComponentKt.LocationInfoComponent(null, Location.copy$default(config.getRentalLocation().getDropOffLocation(), null, null, null, null, null, withUpdatedAnalytics(config.getRentalLocation().getDropOffLocation().getMapData(), AnalyticsExtensionsKt.toCarAnalytics(analytics.getDROP_OFF_ADDRESS_THUMBNAIL()), AnalyticsExtensionsKt.toCarAnalytics(analytics.getDROP_OFF_MAP_ZOOM_IN()), AnalyticsExtensionsKt.toCarAnalytics(analytics.getDROP_OFF_MAP_ZOOM_OUT()), AnalyticsExtensionsKt.toCarAnalytics(analytics.getDROP_OFF_MAP_LOCATION_DRAG())), AnalyticsExtensionsKt.toCarAnalytics(analytics.getDROP_OFF_ADDRESS_CLICKED()), 31, null), LocationDisplayConfig.copy$default(config, null, null, CarsKeyRentalPolicy.NO_POLICY, null, 11, null), handleAction, interfaceC3048aMo12172C, i19, 1);
            }
            interfaceC3048aMo12172C.mo12262r();
            PickUpComponent(config.getRentalLocation().getPickUpLocationInstructions(), config.getRentalLocation().getPickupRequirementDetailsForSupplier(), interfaceC3048aMo12172C, PickUpInstructions.f294970f | (CarPickupRequirementDetailsForSupplier.f294781f << 3));
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier3 = modifier5;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.cars.components.o6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return DetailRentalLocationCardKt.LocationContent$lambda$5(modifier3, config, handleAction, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LocationContent$lambda$4$lambda$2$lambda$1(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241667v(semantics);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LocationContent$lambda$5(Modifier modifier, LocationDisplayConfig locationDisplayConfig, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        LocationContent(modifier, locationDisplayConfig, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    public static final void ObserveClipboardEvents(@NotNull final Location pickupLocation, final Location location, @NotNull final Function1<? super CarDetailEvents, Unit> handleAction, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(pickupLocation, "pickupLocation");
        Intrinsics.checkNotNullParameter(handleAction, "handleAction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-57088174);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(pickupLocation) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(location) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(handleAction) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-57088174, i15, -1, "com.expedia.cars.components.ObserveClipboardEvents (DetailRentalLocationCard.kt:275)");
            }
            final Context context = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            interfaceC3048aMo12172C.mo12271u(-106840573);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                Object systemService = context.getSystemService("clipboard");
                Intrinsics.m123813h(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
                objMo12199O = (ClipboardManager) systemService;
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final ClipboardManager clipboardManager = (ClipboardManager) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            final InterfaceC53426d3 interfaceC53426d3M167631r = C53493s2.m167631r(pickupLocation, interfaceC3048aMo12172C, i15 & 14);
            final InterfaceC53426d3 interfaceC53426d3M167631r2 = C53493s2.m167631r(location, interfaceC3048aMo12172C, (i15 >> 3) & 14);
            interfaceC3048aMo12172C.mo12271u(-106833086);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = C53513x2.m167685f("", null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            Unit unit = Unit.f159932a;
            interfaceC3048aMo12172C.mo12271u(-106829672);
            boolean zMo12203Q = ((i15 & 896) == 256) | interfaceC3048aMo12172C.mo12203Q(clipboardManager) | interfaceC3048aMo12172C.mo12203Q(context) | interfaceC3048aMo12172C.mo12268t(interfaceC53426d3M167631r) | interfaceC3048aMo12172C.mo12268t(interfaceC53426d3M167631r2);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O3 == companion.m12453a()) {
                Function1 function1 = new Function1() { // from class: com.expedia.cars.components.f6
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return DetailRentalLocationCardKt.ObserveClipboardEvents$lambda$38$lambda$37(clipboardManager, context, handleAction, interfaceC53449i1, interfaceC53426d3M167631r, interfaceC53426d3M167631r2, (C53423d0) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(function1);
                objMo12199O3 = function1;
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167423c(unit, (Function1) objMo12199O3, interfaceC3048aMo12172C, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.cars.components.g6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return DetailRentalLocationCardKt.ObserveClipboardEvents$lambda$39(pickupLocation, location, handleAction, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final Location ObserveClipboardEvents$lambda$28(InterfaceC53426d3<Location> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    private static final Location ObserveClipboardEvents$lambda$29(InterfaceC53426d3<Location> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    private static final String ObserveClipboardEvents$lambda$31(InterfaceC53449i1<String> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC53418c0 ObserveClipboardEvents$lambda$38$lambda$37(final ClipboardManager clipboardManager, final Context context, final Function1 function1, final InterfaceC53449i1 interfaceC53449i1, final InterfaceC53426d3 interfaceC53426d3, final InterfaceC53426d3 interfaceC53426d32, C53423d0 DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        final ClipboardManager.OnPrimaryClipChangedListener onPrimaryClipChangedListener = new ClipboardManager.OnPrimaryClipChangedListener() { // from class: com.expedia.cars.components.l6
            @Override // android.content.ClipboardManager.OnPrimaryClipChangedListener
            public final void onPrimaryClipChanged() {
                DetailRentalLocationCardKt.ObserveClipboardEvents$lambda$38$lambda$37$lambda$35(clipboardManager, context, function1, interfaceC53449i1, interfaceC53426d3, interfaceC53426d32);
            }
        };
        clipboardManager.addPrimaryClipChangedListener(onPrimaryClipChangedListener);
        return new InterfaceC53418c0() { // from class: com.expedia.cars.components.DetailRentalLocationCardKt$ObserveClipboardEvents$lambda$38$lambda$37$$inlined$onDispose$1
            @Override // kotlin.InterfaceC53418c0
            public void dispose() {
                clipboardManager.removePrimaryClipChangedListener(onPrimaryClipChangedListener);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ObserveClipboardEvents$lambda$38$lambda$37$lambda$35(ClipboardManager clipboardManager, Context context, Function1 function1, InterfaceC53449i1 interfaceC53449i1, InterfaceC53426d3 interfaceC53426d3, InterfaceC53426d3 interfaceC53426d32) {
        ClipData.Item itemAt;
        CharSequence charSequenceCoerceToText;
        ClipData primaryClip = clipboardManager.getPrimaryClip();
        final String string = (primaryClip == null || (itemAt = primaryClip.getItemAt(0)) == null || (charSequenceCoerceToText = itemAt.coerceToText(context)) == null) ? null : charSequenceCoerceToText.toString();
        if (string == null) {
            string = "";
        }
        if (StringsKt.m130339n0(string) || Intrinsics.m123810e(string, ObserveClipboardEvents$lambda$31(interfaceC53449i1))) {
            return;
        }
        Function1 function12 = new Function1() { // from class: com.expedia.cars.components.p6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(DetailRentalLocationCardKt.ObserveClipboardEvents$lambda$38$lambda$37$lambda$35$lambda$34(string, (Location) obj));
            }
        };
        if (((Boolean) function12.invoke(ObserveClipboardEvents$lambda$28(interfaceC53426d3))).booleanValue()) {
            interfaceC53449i1.setValue(string);
            function1.invoke(new CarDetailEvents.SendAnalytics(AnalyticsExtensionsKt.toCarAnalytics(Analytics.INSTANCE.getPICKUP_ADDRESS_COPIES())));
        } else if (ObserveClipboardEvents$lambda$29(interfaceC53426d32) != null) {
            Location locationObserveClipboardEvents$lambda$29 = ObserveClipboardEvents$lambda$29(interfaceC53426d32);
            Intrinsics.m123812g(locationObserveClipboardEvents$lambda$29);
            if (((Boolean) function12.invoke(locationObserveClipboardEvents$lambda$29)).booleanValue()) {
                interfaceC53449i1.setValue(string);
                function1.invoke(new CarDetailEvents.SendAnalytics(AnalyticsExtensionsKt.toCarAnalytics(Analytics.INSTANCE.getDROP_OFF_ADDRESS_COPIES())));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ObserveClipboardEvents$lambda$38$lambda$37$lambda$35$lambda$34(String str, Location location) {
        Intrinsics.checkNotNullParameter(location, "location");
        String string = StringsKt.m130352t1(location.getAddress().getText()).toString();
        List<String> locationSubInfo = location.getAddress().getLocationSubInfo();
        if (locationSubInfo == null) {
            locationSubInfo = C41063f.m123527n();
        }
        if (StringsKt.m130301U(str, string, false, 2, null)) {
            return true;
        }
        List<String> list = locationSubInfo;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (StringsKt.m130301U(str, StringsKt.m130352t1((String) it.next()).toString(), false, 2, null)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ObserveClipboardEvents$lambda$39(Location location, Location location2, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        ObserveClipboardEvents(location, location2, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    public static final void PickUpComponent(final PickUpInstructions pickUpInstructions, final CarPickupRequirementDetailsForSupplier carPickupRequirementDetailsForSupplier, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-133091940);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(pickUpInstructions) : interfaceC3048aMo12172C.mo12203Q(pickUpInstructions) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(carPickupRequirementDetailsForSupplier) : interfaceC3048aMo12172C.mo12203Q(carPickupRequirementDetailsForSupplier) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-133091940, i15, -1, "com.expedia.cars.components.PickUpComponent (DetailRentalLocationCard.kt:170)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            interfaceC3048aMo12172C.mo12271u(-1059844836);
            if (carPickupRequirementDetailsForSupplier != null) {
                ShowPickupRequirementDetails(carPickupRequirementDetailsForSupplier, interfaceC3048aMo12172C, CarPickupRequirementDetailsForSupplier.f294781f);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-1059841178);
            if (pickUpInstructions != null) {
                ShowPickUpLocationInstructions(pickUpInstructions, interfaceC3048aMo12172C, PickUpInstructions.f294970f);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.cars.components.m6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return DetailRentalLocationCardKt.PickUpComponent$lambda$10(pickUpInstructions, carPickupRequirementDetailsForSupplier, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PickUpComponent$lambda$10(PickUpInstructions pickUpInstructions, CarPickupRequirementDetailsForSupplier carPickupRequirementDetailsForSupplier, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        PickUpComponent(pickUpInstructions, carPickupRequirementDetailsForSupplier, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    public static final void PickUpRequirementComponentWithCard(Modifier modifier, @NotNull final Function2<? super InterfaceC3048a, ? super Integer, Unit> content, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        final Modifier modifier2;
        int i16;
        Intrinsics.checkNotNullParameter(content, "content");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(34590020);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
            modifier2 = modifier;
        } else if ((i14 & 6) == 0) {
            modifier2 = modifier;
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier2) ? 4 : 2) | i14;
        } else {
            modifier2 = modifier;
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(content) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            Modifier modifier3 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(34590020, i16, -1, "com.expedia.cars.components.PickUpRequirementComponentWithCard (DetailRentalLocationCard.kt:147)");
            }
            C18436j.m46018h(new EGDSCardAttributes(new EGDSCardContent(true, null, C76975c.m241308e(1672328928, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.cars.components.DetailRentalLocationCardKt.PickUpRequirementComponentWithCard.1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a2, Integer num) {
                    invoke(interfaceC3048a2, num.intValue());
                    return Unit.f159932a;
                }

                public final void invoke(InterfaceC3048a interfaceC3048a2, int i18) {
                    if ((i18 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                        interfaceC3048a2.mo12256p();
                        return;
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(1672328928, i18, -1, "com.expedia.cars.components.PickUpRequirementComponentWithCard.<anonymous> (DetailRentalLocationCard.kt:152)");
                    }
                    content.invoke(interfaceC3048a2, 0);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }, interfaceC3048aMo12172C, 54), 2, null), EnumC68177b.f272714f, null, null, EnumC68178c.f272727d, false, false, 108, null), FocusableKt.m6657c(C2043r1.m7573h(C3519q2.m15206a(modifier3, CarsRentalLocationTestingTags.RENTAL_CARD_LAYOUT_TAG), 0.0f, 1, null), false, null, 3, null), null, interfaceC3048aMo12172C, EGDSCardAttributes.f272704i, 4);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier2 = modifier3;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.cars.components.a6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return DetailRentalLocationCardKt.PickUpRequirementComponentWithCard$lambda$6(modifier2, content, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PickUpRequirementComponentWithCard$lambda$6(Modifier modifier, Function2 function2, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        PickUpRequirementComponentWithCard(modifier, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    private static final void ShowPickUpLocationInstructions(final PickUpInstructions pickUpInstructions, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1835508136);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(pickUpInstructions) : interfaceC3048aMo12172C.mo12203Q(pickUpInstructions) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1835508136, i15, -1, "com.expedia.cars.components.ShowPickUpLocationInstructions (DetailRentalLocationCard.kt:203)");
            }
            final String title = pickUpInstructions.getTitle();
            interfaceC3048aMo12172C.mo12271u(1171772098);
            if (title != null) {
                Modifier.Companion companion = Modifier.INSTANCE;
                interfaceC3048aMo12172C.mo12271u(-598073226);
                boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(title);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: com.expedia.cars.components.i6
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return DetailRentalLocationCardKt.ShowPickUpLocationInstructions$lambda$16$lambda$15$lambda$14(title, (InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                C18465v0.m46468a(title, new AbstractC52073a.c(EnumC52076d.f208149f, null, 0, null, 14, null), C1998d1.m7352o(C3519q2.m15206a(C77028m.m241498f(companion, false, (Function1) objMo12199O, 1, null), "EGDSHeadingDrawer"), 0.0f, C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.c.f208127f << 3, 56);
                Unit unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            String description = pickUpInstructions.getDescription();
            if (description != null) {
                interfaceC3048aMo12172C.mo12271u(-598060988);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                InterfaceC3048a.Companion companion2 = InterfaceC3048a.INSTANCE;
                if (objMo12199O2 == companion2.m12453a()) {
                    objMo12199O2 = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O2;
                interfaceC3048aMo12172C.mo12262r();
                boolean zShowPickUpLocationInstructions$lambda$22$lambda$18 = ShowPickUpLocationInstructions$lambda$22$lambda$18(interfaceC53449i1);
                ExpandoPeekLink expandoPeekLink = new ExpandoPeekLink(EnumC72105i.f289076g, C71330i.m223057b(C10001R.string.expando_show_more, interfaceC3048aMo12172C, 0), C71330i.m223057b(C10001R.string.expando_show_less, interfaceC3048aMo12172C, 0), null, null, 24, null);
                interfaceC3048aMo12172C.mo12271u(-598057318);
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O3 == companion2.m12453a()) {
                    objMo12199O3 = new Function1() { // from class: com.expedia.cars.components.j6
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return DetailRentalLocationCardKt.ShowPickUpLocationInstructions$lambda$22$lambda$21$lambda$20(interfaceC53449i1, ((Boolean) obj).booleanValue());
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                }
                interfaceC3048aMo12172C.mo12262r();
                C18462u.m46435b(zShowPickUpLocationInstructions$lambda$22$lambda$18, (Function1) objMo12199O3, expandoPeekLink, false, C76975c.m241308e(-1996935535, true, new DetailRentalLocationCardKt$ShowPickUpLocationInstructions$2$2(description, interfaceC53449i1), interfaceC3048aMo12172C, 54), C76975c.m241308e(-833354350, true, new DetailRentalLocationCardKt$ShowPickUpLocationInstructions$2$3(description, interfaceC53449i1), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, (ExpandoPeekLink.f227343f << 6) | 221232, 8);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.cars.components.k6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return DetailRentalLocationCardKt.ShowPickUpLocationInstructions$lambda$23(pickUpInstructions, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ShowPickUpLocationInstructions$lambda$16$lambda$15$lambda$14(String str, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, str);
        C77035t.m241667v(semantics);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ShowPickUpLocationInstructions$lambda$22$lambda$18(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ShowPickUpLocationInstructions$lambda$22$lambda$19(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ShowPickUpLocationInstructions$lambda$22$lambda$21$lambda$20(InterfaceC53449i1 interfaceC53449i1, boolean z14) {
        ShowPickUpLocationInstructions$lambda$22$lambda$19(interfaceC53449i1, !ShowPickUpLocationInstructions$lambda$22$lambda$18(interfaceC53449i1));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ShowPickUpLocationInstructions$lambda$23(PickUpInstructions pickUpInstructions, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        ShowPickUpLocationInstructions(pickUpInstructions, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    private static final void ShowPickupRequirementDetails(final CarPickupRequirementDetailsForSupplier carPickupRequirementDetailsForSupplier, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1054782424);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(carPickupRequirementDetailsForSupplier) : interfaceC3048aMo12172C.mo12203Q(carPickupRequirementDetailsForSupplier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1054782424, i15, -1, "com.expedia.cars.components.ShowPickupRequirementDetails (DetailRentalLocationCard.kt:183)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            interfaceC3048aMo12172C.mo12271u(1605464632);
            boolean z14 = (i15 & 14) == 4 || ((i15 & 8) != 0 && interfaceC3048aMo12172C.mo12203Q(carPickupRequirementDetailsForSupplier));
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: com.expedia.cars.components.b6
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return DetailRentalLocationCardKt.ShowPickupRequirementDetails$lambda$12$lambda$11(carPickupRequirementDetailsForSupplier, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM15206a = C3519q2.m15206a(C77028m.m241498f(companion, false, (Function1) objMo12199O, 1, null), "EGDSHeadingDrawer");
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM7352o = C1998d1.m7352o(modifierM15206a, 0.0f, c18518c.m48120B5(interfaceC3048aMo12172C, i16), 0.0f, 0.0f, 13, null);
            String title = carPickupRequirementDetailsForSupplier.getTitle();
            AbstractC52073a.c cVar = new AbstractC52073a.c(EnumC52076d.f208149f, null, 0, null, 14, null);
            int i17 = AbstractC52073a.c.f208127f;
            C18465v0.m46468a(title, cVar, modifierM7352o, 0, 0, null, interfaceC3048aMo12172C, i17 << 3, 56);
            C18465v0.m46468a(carPickupRequirementDetailsForSupplier.getText(), new AbstractC52073a.c(null, null, 0, null, 15, null), C1998d1.m7352o(companion, 0.0f, c18518c.m48120B5(interfaceC3048aMo12172C, i16), 0.0f, 0.0f, 13, null), 0, 0, null, interfaceC3048aMo12172C, i17 << 3, 56);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.cars.components.c6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return DetailRentalLocationCardKt.ShowPickupRequirementDetails$lambda$13(carPickupRequirementDetailsForSupplier, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ShowPickupRequirementDetails$lambda$12$lambda$11(CarPickupRequirementDetailsForSupplier carPickupRequirementDetailsForSupplier, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, carPickupRequirementDetailsForSupplier.getTitle());
        C77035t.m241667v(semantics);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ShowPickupRequirementDetails$lambda$13(CarPickupRequirementDetailsForSupplier carPickupRequirementDetailsForSupplier, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        ShowPickupRequirementDetails(carPickupRequirementDetailsForSupplier, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    public static final CarDetailsMap withUpdatedAnalytics(CarDetailsMap carDetailsMap, @NotNull CarAnalytics viewInMapAnalytics, @NotNull CarAnalytics zoomInAnalytics, @NotNull CarAnalytics zoomOutAnalytics, @NotNull CarAnalytics dragAnalytics) {
        Action action;
        Intrinsics.checkNotNullParameter(viewInMapAnalytics, "viewInMapAnalytics");
        Intrinsics.checkNotNullParameter(zoomInAnalytics, "zoomInAnalytics");
        Intrinsics.checkNotNullParameter(zoomOutAnalytics, "zoomOutAnalytics");
        Intrinsics.checkNotNullParameter(dragAnalytics, "dragAnalytics");
        if (carDetailsMap == null) {
            return null;
        }
        CarActionableItem viewInMapButton = carDetailsMap.getViewInMapButton();
        if (viewInMapButton == null || (action = viewInMapButton.getAction()) == null) {
            return carDetailsMap;
        }
        Action actionCopy$default = Action.copy$default(action, null, null, viewInMapAnalytics, 3, null);
        CarActionableItem viewInMapButton2 = carDetailsMap.getViewInMapButton();
        return CarDetailsMap.copy$default(carDetailsMap, null, null, null, null, null, null, null, viewInMapButton2 != null ? CarActionableItem.copy$default(viewInMapButton2, actionCopy$default, null, null, null, null, 30, null) : null, zoomInAnalytics, zoomOutAnalytics, dragAnalytics, 127, null);
    }
}
