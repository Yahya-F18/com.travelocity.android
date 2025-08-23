package com.expedia.cars.components;

import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.text.selection.C2638y;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.cars.analytics.clickstream.CarsTrackingEvent;
import com.expedia.cars.data.LocationDisplayConfig;
import com.expedia.cars.data.details.Action;
import com.expedia.cars.data.details.CarActionableItem;
import com.expedia.cars.data.details.CarDetailsMap;
import com.expedia.cars.data.details.CardRequirement;
import com.expedia.cars.data.details.Location;
import com.expedia.cars.data.details.LocationInfo;
import com.expedia.cars.data.details.PickupRequirements;
import com.expedia.cars.data.details.Url;
import com.expedia.cars.detail.CarDetailEvents;
import com.expedia.cars.utils.CarsKeyRentalPolicy;
import com.expedia.cars.utils.CarsMapOnPdp;
import com.expedia.cars.utils.CarsRentalLocationTestingTags;
import com.expedia.cars.utils.ClickStreamEventConstants;
import com.expedia.cars.utils.MapsOnPDPTags;
import com.expediagroup.egds.components.core.composables.C18409b0;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18518c;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import tc3.AbstractC72106j;
import tc3.EnumC72099c;
import tc3.EnumC72105i;

/* compiled from: LocationInfoComponent.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a=\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0001¢\u0006\u0004\b\n\u0010\u000b\u001a5\u0010\u0012\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u001f\u0010\u0015\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0013\u0010\u0014\u001a#\u0010\u0018\u001a\u00020\b2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\b\u0002\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0018\u0010\u0019\u001a-\u0010\u001b\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u00162\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0007¢\u0006\u0004\b\u001b\u0010\u001c\u001a3\u0010\u001d\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0003¢\u0006\u0004\b\u001d\u0010\u001e\u001a-\u0010!\u001a\u00020\b2\b\u0010 \u001a\u0004\u0018\u00010\u001f2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0003¢\u0006\u0004\b!\u0010\"\u001a\u0017\u0010#\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\b#\u0010$\u001a\u0017\u0010'\u001a\u00020\b2\u0006\u0010&\u001a\u00020%H\u0003¢\u0006\u0004\b'\u0010(\u001a\u0017\u0010)\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\b)\u0010$\u001a5\u0010*\u001a\u00020\b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0007¢\u0006\u0004\b*\u0010+\u001a\u000f\u0010-\u001a\u00020,H\u0002¢\u0006\u0004\b-\u0010.¨\u0006/"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lcom/expedia/cars/data/details/Location;", "location", "Lcom/expedia/cars/data/LocationDisplayConfig;", "config", "Lkotlin/Function1;", "Lcom/expedia/cars/detail/CarDetailEvents;", "", "handleAction", "LocationInfoComponent", "(Landroidx/compose/ui/Modifier;Lcom/expedia/cars/data/details/Location;Lcom/expedia/cars/data/LocationDisplayConfig;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Lcom/expedia/cars/data/details/PickupRequirements;", "pickupRequirements", "Ll2/h;", "topPadding", "PickUpRequirementComponent-uFdPcIQ", "(Lcom/expedia/cars/data/details/PickupRequirements;FLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "PickUpRequirementComponent", "RentalPickupRequirementText-ziNgDLE", "(Lcom/expedia/cars/data/details/PickupRequirements;FLandroidx/compose/runtime/a;I)V", "RentalPickupRequirementText", "Lcom/expedia/cars/data/details/CardRequirement;", "licenseRequirement", "RentalLicenseRequirement", "(Lcom/expedia/cars/data/details/CardRequirement;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "cardRequirement", "RentalCardRequirement", "(Lcom/expedia/cars/data/details/CardRequirement;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "ShowLocationMap", "(Lcom/expedia/cars/data/details/Location;Lcom/expedia/cars/data/LocationDisplayConfig;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lcom/expedia/cars/data/details/CarDetailsMap;", "mapData", "SendMapViewAnalytics", "(Lcom/expedia/cars/data/details/CarDetailsMap;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "ShowDefault", "(Lcom/expedia/cars/data/details/Location;Landroidx/compose/runtime/a;I)V", "Lcom/expedia/cars/data/details/LocationInfo;", "dateTime", "ShowDateTime", "(Lcom/expedia/cars/data/details/LocationInfo;Landroidx/compose/runtime/a;I)V", "ShowIconWithSubInfo", "MapLink", "(Landroidx/compose/ui/Modifier;Lcom/expedia/cars/data/details/Location;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Lcom/expedia/cars/detail/CarDetailEvents$SendClickStreamAnalytics;", "sendViewInMapAnalytics", "()Lcom/expedia/cars/detail/CarDetailEvents$SendClickStreamAnalytics;", "cars_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class LocationInfoComponentKt {

    /* compiled from: LocationInfoComponent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[CarsKeyRentalPolicy.values().length];
            try {
                iArr[CarsKeyRentalPolicy.POLICY_WITH_WHITE_BACKGROUND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CarsKeyRentalPolicy.POLICY_WITH_GREY_BACKGROUND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CarsKeyRentalPolicy.NO_POLICY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[CarsMapOnPdp.values().length];
            try {
                iArr2[CarsMapOnPdp.MAP_LINK_ONLY.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[CarsMapOnPdp.MAP_LINK_WITH_IMAGE.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[CarsMapOnPdp.DEFAULT.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v4, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r13v5 */
    public static final void LocationInfoComponent(Modifier modifier, @NotNull final Location location, @NotNull final LocationDisplayConfig config, @NotNull final Function1<? super CarDetailEvents, Unit> handleAction, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        ?? r132;
        final Modifier modifier3;
        Intrinsics.checkNotNullParameter(location, "location");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(handleAction, "handleAction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-791612068);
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
            i16 |= interfaceC3048aMo12172C.mo12203Q(location) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(config) ? 256 : 128;
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(handleAction) ? 2048 : 1024;
        }
        int i18 = i16;
        if ((i18 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier2;
        } else {
            Modifier modifier4 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-791612068, i18, -1, "com.expedia.cars.components.LocationInfoComponent (LocationInfoComponent.kt:49)");
            }
            Modifier modifierM7573h = C2043r1.m7573h(modifier4, 0.0f, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7573h);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.mo12169B()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.mo12169B() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2044s c2044s = C2044s.f10280a;
            Modifier.Companion companion2 = Modifier.INSTANCE;
            Modifier modifierM6657c = FocusableKt.m6657c(companion2, false, null, 3, null);
            interfaceC3048aMo12172C.mo12271u(1660073446);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(location);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: com.expedia.cars.components.m9
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return LocationInfoComponentKt.LocationInfoComponent$lambda$5$lambda$1$lambda$0(location, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241498f = C77028m.m241498f(modifierM6657c, false, (Function1) objMo12199O, 1, null);
            C18518c c18518c = C18518c.f60317a;
            int i19 = C18518c.f60318b;
            Modifier modifier5 = modifier4;
            C18465v0.m46468a(location.getTitle(), new AbstractC52073a.c(EnumC52076d.f208149f, null, 0, null, 14, null), C1998d1.m7352o(modifierM241498f, 0.0f, c18518c.m48120B5(interfaceC3048aMo12172C, i19), 0.0f, 0.0f, 13, null), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.c.f208127f << 3, 56);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            int i24 = i18 >> 3;
            int i25 = i24 & 896;
            ShowLocationMap(location, config, handleAction, interfaceC3048aMo12172C, i24 & 1022);
            LocationInfo hoursOfOperation = location.getHoursOfOperation();
            interfaceC3048aMo12172C.mo12271u(1660087053);
            if (hoursOfOperation == null) {
                r132 = 1;
            } else {
                r132 = 1;
                IconWithSubInfoKt.IconWithSubInfo(hoursOfOperation.getIcon(), hoursOfOperation.getText(), hoursOfOperation.getLocationSubInfo(), FocusableKt.m6657c(C1998d1.m7350m(companion2, 0.0f, c18518c.m48517z5(interfaceC3048aMo12172C, i19), 1, null), false, null, 3, null), interfaceC3048aMo12172C, 0, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            LocationInfo instruction = location.getInstruction();
            interfaceC3048aMo12172C.mo12271u(1660098304);
            if (instruction != null) {
                IconWithSubInfoKt.IconWithSubInfo(instruction.getIcon(), instruction.getText(), instruction.getLocationSubInfo(), null, interfaceC3048aMo12172C, 0, 8);
            }
            interfaceC3048aMo12172C.mo12262r();
            final PickupRequirements pickupRequirements = config.getPickupRequirements();
            interfaceC3048aMo12172C.mo12271u(1660106779);
            if (pickupRequirements != null) {
                int i26 = WhenMappings.$EnumSwitchMapping$0[config.getCarsKeyRentalPolicy().ordinal()];
                if (i26 == r132) {
                    interfaceC3048aMo12172C.mo12271u(954313250);
                    m279956PickUpRequirementComponentuFdPcIQ(pickupRequirements, 0.0f, handleAction, interfaceC3048aMo12172C, i25, 2);
                    interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                    interfaceC3048aMo12172C.mo12262r();
                } else if (i26 == 2) {
                    interfaceC3048aMo12172C.mo12271u(954503404);
                    DetailRentalLocationCardKt.PickUpRequirementComponentWithCard(null, C76975c.m241308e(-882422996, r132, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.cars.components.LocationInfoComponentKt$LocationInfoComponent$1$4$1
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a2, Integer num) {
                            invoke(interfaceC3048a2, num.intValue());
                            return Unit.f159932a;
                        }

                        public final void invoke(InterfaceC3048a interfaceC3048a2, int i27) {
                            if ((i27 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                                interfaceC3048a2.mo12256p();
                                return;
                            }
                            if (C3049b.m12463J()) {
                                C3049b.m12472S(-882422996, i27, -1, "com.expedia.cars.components.LocationInfoComponent.<anonymous>.<anonymous>.<anonymous> (LocationInfoComponent.kt:88)");
                            }
                            LocationInfoComponentKt.m279956PickUpRequirementComponentuFdPcIQ(pickupRequirements, C18518c.f60317a.m48517z5(interfaceC3048a2, C18518c.f60318b), handleAction, interfaceC3048a2, 0, 0);
                            if (C3049b.m12463J()) {
                                C3049b.m12471R();
                            }
                        }
                    }, interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 48, r132);
                    interfaceC3048aMo12172C.mo12262r();
                } else {
                    if (i26 != 3) {
                        interfaceC3048aMo12172C.mo12271u(1831896766);
                        interfaceC3048aMo12172C.mo12262r();
                        throw new NoWhenBranchMatchedException();
                    }
                    interfaceC3048aMo12172C.mo12271u(1831914732);
                    interfaceC3048aMo12172C.mo12262r();
                }
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier3 = modifier5;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.cars.components.n9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return LocationInfoComponentKt.LocationInfoComponent$lambda$6(modifier3, location, config, handleAction, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LocationInfoComponent$lambda$5$lambda$1$lambda$0(Location location, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, location.getTitle());
        C77035t.m241667v(semantics);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LocationInfoComponent$lambda$6(Modifier modifier, Location location, LocationDisplayConfig locationDisplayConfig, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        LocationInfoComponent(modifier, location, locationDisplayConfig, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    public static final void MapLink(Modifier modifier, @NotNull final Location location, @NotNull final Function1<? super CarDetailEvents, Unit> handleAction, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        final Modifier modifier3;
        Intrinsics.checkNotNullParameter(location, "location");
        Intrinsics.checkNotNullParameter(handleAction, "handleAction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(47312355);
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
            i16 |= interfaceC3048aMo12172C.mo12203Q(location) ? 32 : 16;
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
                C3049b.m12472S(47312355, i16, -1, "com.expedia.cars.components.MapLink (LocationInfoComponent.kt:287)");
            }
            final CarDetailsMap mapData = location.getMapData();
            if (mapData != null) {
                final CarActionableItem viewInMapButton = mapData.getViewInMapButton();
                interfaceC3048aMo12172C.mo12271u(-1600549416);
                if (viewInMapButton != null) {
                    final String text = viewInMapButton.getText();
                    interfaceC3048aMo12172C.mo12271u(-586486658);
                    if (text != null) {
                        AbstractC72106j.c cVar = new AbstractC72106j.c(text, EnumC72105i.f289076g, false, false, 0.0f, 0, null, EnumC72099c.f289051e, 124, null);
                        Modifier modifierM15206a = C3519q2.m15206a(modifier3, MapsOnPDPTags.MAPS_ON_PDP_LINK_VIEW_TAG);
                        interfaceC3048aMo12172C.mo12271u(381818811);
                        boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(viewInMapButton) | interfaceC3048aMo12172C.mo12268t(text);
                        Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                        if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                            objMo12199O = new Function1() { // from class: com.expedia.cars.components.o9
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return LocationInfoComponentKt.MapLink$lambda$41$lambda$40$lambda$39$lambda$36$lambda$35(viewInMapButton, text, (InterfaceC77038w) obj);
                                }
                            };
                            interfaceC3048aMo12172C.mo12187I(objMo12199O);
                        }
                        interfaceC3048aMo12172C.mo12262r();
                        Modifier modifierM6657c = FocusableKt.m6657c(C77028m.m241498f(modifierM15206a, false, (Function1) objMo12199O, 1, null), false, null, 3, null);
                        interfaceC3048aMo12172C.mo12271u(381808713);
                        boolean zMo12203Q2 = ((i16 & 896) == 256) | interfaceC3048aMo12172C.mo12203Q(mapData);
                        Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                        if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                            objMo12199O2 = new Function0() { // from class: com.expedia.cars.components.p9
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return LocationInfoComponentKt.MapLink$lambda$41$lambda$40$lambda$39$lambda$38$lambda$37(handleAction, mapData);
                                }
                            };
                            interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                        }
                        interfaceC3048aMo12172C.mo12262r();
                        C18409b0.m45711a(cVar, modifierM6657c, (Function0) objMo12199O2, false, interfaceC3048aMo12172C, AbstractC72106j.c.f289105k, 8);
                        Unit unit = Unit.f159932a;
                    }
                    interfaceC3048aMo12172C.mo12262r();
                }
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.cars.components.q9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return LocationInfoComponentKt.MapLink$lambda$42(modifier3, location, handleAction, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MapLink$lambda$41$lambda$40$lambda$39$lambda$36$lambda$35(CarActionableItem carActionableItem, String str, InterfaceC77038w semantics) {
        String accessibility;
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        Action action = carActionableItem.getAction();
        if (action != null && (accessibility = action.getAccessibility()) != null) {
            str = accessibility;
        }
        C77035t.m241632d0(semantics, str);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MapLink$lambda$41$lambda$40$lambda$39$lambda$38$lambda$37(Function1 function1, CarDetailsMap carDetailsMap) {
        function1.invoke(new CarDetailEvents.MapLinkClick(carDetailsMap));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MapLink$lambda$42(Modifier modifier, Location location, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        MapLink(modifier, location, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0167  */
    /* renamed from: PickUpRequirementComponent-uFdPcIQ, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m279956PickUpRequirementComponentuFdPcIQ(@org.jetbrains.annotations.NotNull final com.expedia.cars.data.details.PickupRequirements r16, float r17, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super com.expedia.cars.detail.CarDetailEvents, kotlin.Unit> r18, androidx.compose.runtime.InterfaceC3048a r19, final int r20, final int r21) {
        /*
            Method dump skipped, instructions count: 380
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.cars.components.LocationInfoComponentKt.m279956PickUpRequirementComponentuFdPcIQ(com.expedia.cars.data.details.PickupRequirements, float, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PickUpRequirementComponent_uFdPcIQ$lambda$10(PickupRequirements pickupRequirements, float f14, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m279956PickUpRequirementComponentuFdPcIQ(pickupRequirements, f14, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:65:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void RentalCardRequirement(@org.jetbrains.annotations.NotNull final com.expedia.cars.data.details.CardRequirement r28, kotlin.jvm.functions.Function1<? super com.expedia.cars.detail.CarDetailEvents, kotlin.Unit> r29, androidx.compose.runtime.InterfaceC3048a r30, final int r31, final int r32) {
        /*
            Method dump skipped, instructions count: 381
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.cars.components.LocationInfoComponentKt.RentalCardRequirement(com.expedia.cars.data.details.CardRequirement, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RentalCardRequirement$lambda$20$lambda$19(CarDetailEvents it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RentalCardRequirement$lambda$25$lambda$22$lambda$21(CarActionableItem carActionableItem, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, carActionableItem.getText());
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RentalCardRequirement$lambda$25$lambda$24$lambda$23(Function1 function1, CarActionableItem carActionableItem) {
        Action action = carActionableItem.getAction();
        Url url = carActionableItem.getUrl();
        function1.invoke(new CarDetailEvents.HandleAction(action, url != null ? url.getRelativePath() : null));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RentalCardRequirement$lambda$26(CardRequirement cardRequirement, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        RentalCardRequirement(cardRequirement, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:61:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void RentalLicenseRequirement(final com.expedia.cars.data.details.CardRequirement r22, androidx.compose.p019ui.Modifier r23, androidx.compose.runtime.InterfaceC3048a r24, final int r25, final int r26) {
        /*
            Method dump skipped, instructions count: 423
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.cars.components.LocationInfoComponentKt.RentalLicenseRequirement(com.expedia.cars.data.details.CardRequirement, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RentalLicenseRequirement$lambda$17$lambda$15$lambda$14(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RentalLicenseRequirement$lambda$18(CardRequirement cardRequirement, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        RentalLicenseRequirement(cardRequirement, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: RentalPickupRequirementText-ziNgDLE, reason: not valid java name */
    public static final void m279957RentalPickupRequirementTextziNgDLE(@NotNull final PickupRequirements pickupRequirements, final float f14, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(pickupRequirements, "pickupRequirements");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2027665972);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(pickupRequirements) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12277w(f14) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(2027665972, i15, -1, "com.expedia.cars.components.RentalPickupRequirementText (LocationInfoComponent.kt:123)");
            }
            Modifier modifierM6657c = FocusableKt.m6657c(C3519q2.m15206a(Modifier.INSTANCE, CarsRentalLocationTestingTags.RENTAL_PICKUP_REQUIREMENT_TAG), false, null, 3, null);
            interfaceC3048aMo12172C.mo12271u(-1684140965);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(pickupRequirements);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: com.expedia.cars.components.k9
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return LocationInfoComponentKt.RentalPickupRequirementText_ziNgDLE$lambda$12$lambda$11(pickupRequirements, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18465v0.m46468a(pickupRequirements.getTitle(), new AbstractC52073a.c(EnumC52076d.f208149f, null, 0, null, 14, null), C1998d1.m7352o(C77028m.m241498f(modifierM6657c, false, (Function1) objMo12199O, 1, null), 0.0f, f14, 0.0f, 0.0f, 13, null), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.c.f208127f << 3, 56);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.cars.components.l9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return LocationInfoComponentKt.RentalPickupRequirementText_ziNgDLE$lambda$13(pickupRequirements, f14, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RentalPickupRequirementText_ziNgDLE$lambda$12$lambda$11(PickupRequirements pickupRequirements, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, pickupRequirements.getTitle());
        C77035t.m241667v(semantics);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RentalPickupRequirementText_ziNgDLE$lambda$13(PickupRequirements pickupRequirements, float f14, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m279957RentalPickupRequirementTextziNgDLE(pickupRequirements, f14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    private static final void SendMapViewAnalytics(final CarDetailsMap carDetailsMap, final Function1<? super CarDetailEvents, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2084549676);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(carDetailsMap) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(2084549676, i15, -1, "com.expedia.cars.components.SendMapViewAnalytics (LocationInfoComponent.kt:248)");
            }
            interfaceC3048aMo12172C.mo12271u(573935771);
            boolean z14 = (i15 & 112) == 32;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new LocationInfoComponentKt$SendMapViewAnalytics$1$1(function1, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(carDetailsMap, (Function2) objMo12199O, interfaceC3048aMo12172C, i15 & 14);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.cars.components.j9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return LocationInfoComponentKt.SendMapViewAnalytics$lambda$31(carDetailsMap, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SendMapViewAnalytics$lambda$31(CarDetailsMap carDetailsMap, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        SendMapViewAnalytics(carDetailsMap, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    private static final void ShowDateTime(final LocationInfo locationInfo, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2010228053);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(locationInfo) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(2010228053, i15, -1, "com.expedia.cars.components.ShowDateTime (LocationInfoComponent.kt:261)");
            }
            Modifier modifierM6657c = FocusableKt.m6657c(Modifier.INSTANCE, false, null, 3, null);
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            DateTimeKt.DateTime(locationInfo, C1998d1.m7352o(modifierM6657c, 0.0f, c18518c.m48112A5(interfaceC3048aMo12172C, i16), 0.0f, c18518c.m48517z5(interfaceC3048aMo12172C, i16), 5, null), interfaceC3048aMo12172C, i15 & 14, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.cars.components.r9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return LocationInfoComponentKt.ShowDateTime$lambda$33(locationInfo, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ShowDateTime$lambda$33(LocationInfo locationInfo, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        ShowDateTime(locationInfo, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    private static final void ShowDefault(final Location location, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(161687315);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(location) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(161687315, i15, -1, "com.expedia.cars.components.ShowDefault (LocationInfoComponent.kt:255)");
            }
            ShowDateTime(location.getDateTime(), interfaceC3048aMo12172C, 0);
            ShowIconWithSubInfo(location, interfaceC3048aMo12172C, i15 & 14);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.cars.components.e9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return LocationInfoComponentKt.ShowDefault$lambda$32(location, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ShowDefault$lambda$32(Location location, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        ShowDefault(location, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ShowIconWithSubInfo(final Location location, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1800466433);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(location) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1800466433, i15, -1, "com.expedia.cars.components.ShowIconWithSubInfo (LocationInfoComponent.kt:271)");
            }
            IconWithSubInfoKt.IconWithSubInfo(location.getAddress().getIcon(), location.getAddress().getText(), location.getAddress().getLocationSubInfo(), FocusableKt.m6657c(C1998d1.m7350m(Modifier.INSTANCE, 0.0f, C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b), 1, null), false, null, 3, null), interfaceC3048aMo12172C, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.cars.components.w9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return LocationInfoComponentKt.ShowIconWithSubInfo$lambda$34(location, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ShowIconWithSubInfo$lambda$34(Location location, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        ShowIconWithSubInfo(location, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    private static final void ShowLocationMap(final Location location, final LocationDisplayConfig locationDisplayConfig, final Function1<? super CarDetailEvents, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-639082551);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(location) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(locationDisplayConfig) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 256 : 128;
        }
        int i16 = i15;
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-639082551, i16, -1, "com.expedia.cars.components.ShowLocationMap (LocationInfoComponent.kt:209)");
            }
            int i17 = WhenMappings.$EnumSwitchMapping$1[locationDisplayConfig.getShowMapsOnPdp().ordinal()];
            Unit unit = null;
            if (i17 == 1) {
                interfaceC3048aMo12172C.mo12271u(205078278);
                CarDetailsMap mapData = location.getMapData();
                interfaceC3048aMo12172C.mo12271u(-270478290);
                if (mapData != null) {
                    ShowDateTime(location.getDateTime(), interfaceC3048aMo12172C, 0);
                    C2638y.m10363b(null, C76975c.m241308e(-872099585, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.cars.components.LocationInfoComponentKt$ShowLocationMap$1$1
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
                                C3049b.m12472S(-872099585, i18, -1, "com.expedia.cars.components.ShowLocationMap.<anonymous>.<anonymous> (LocationInfoComponent.kt:215)");
                            }
                            LocationInfoComponentKt.ShowIconWithSubInfo(location, interfaceC3048a2, 0);
                            if (C3049b.m12463J()) {
                                C3049b.m12471R();
                            }
                        }
                    }, interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 48, 1);
                    Modifier.Companion companion = Modifier.INSTANCE;
                    C18518c c18518c = C18518c.f60317a;
                    int i18 = C18518c.f60318b;
                    MapLink(C1998d1.m7352o(companion, c18518c.m48144E5(interfaceC3048aMo12172C, i18), 0.0f, 0.0f, c18518c.m48517z5(interfaceC3048aMo12172C, i18), 6, null), location, function1, interfaceC3048aMo12172C, ((i16 << 3) & 112) | (i16 & 896), 0);
                    SendMapViewAnalytics(mapData, function1, interfaceC3048aMo12172C, (i16 >> 3) & 112);
                    unit = Unit.f159932a;
                }
                interfaceC3048aMo12172C.mo12262r();
                if (unit == null) {
                    ShowDefault(location, interfaceC3048aMo12172C, i16 & 14);
                }
                interfaceC3048aMo12172C.mo12262r();
            } else if (i17 == 2) {
                interfaceC3048aMo12172C.mo12271u(205722799);
                CarDetailsMap mapData2 = location.getMapData();
                interfaceC3048aMo12172C.mo12271u(-270457499);
                if (mapData2 != null) {
                    CarPickUpMapCardKt.CarPickUpMapCard(Modifier.INSTANCE, location, function1, interfaceC3048aMo12172C, ((i16 << 3) & 112) | 6 | (i16 & 896), 0);
                    ShowDateTime(location.getDateTime(), interfaceC3048aMo12172C, 0);
                    SendMapViewAnalytics(mapData2, function1, interfaceC3048aMo12172C, (i16 >> 3) & 112);
                    unit = Unit.f159932a;
                }
                interfaceC3048aMo12172C.mo12262r();
                if (unit == null) {
                    ShowDefault(location, interfaceC3048aMo12172C, i16 & 14);
                }
                interfaceC3048aMo12172C.mo12262r();
            } else {
                if (i17 != 3) {
                    interfaceC3048aMo12172C.mo12271u(-270480792);
                    interfaceC3048aMo12172C.mo12262r();
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC3048aMo12172C.mo12271u(206151343);
                ShowDefault(location, interfaceC3048aMo12172C, i16 & 14);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.cars.components.t9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return LocationInfoComponentKt.ShowLocationMap$lambda$29(location, locationDisplayConfig, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ShowLocationMap$lambda$29(Location location, LocationDisplayConfig locationDisplayConfig, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        ShowLocationMap(location, locationDisplayConfig, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CarDetailEvents.SendClickStreamAnalytics sendViewInMapAnalytics() {
        return new CarDetailEvents.SendClickStreamAnalytics(new CarsTrackingEvent.ViewInMapPresented("Product Details", ClickStreamEventConstants.KEY_PAGE_NAME_DETAILED, null, 4, null));
    }
}
