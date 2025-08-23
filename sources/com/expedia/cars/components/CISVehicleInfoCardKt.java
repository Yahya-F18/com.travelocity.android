package com.expedia.cars.components;

import android.net.Uri;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.cars.common.CarsInteraction;
import com.expedia.cars.common.TripsSaveItemVMProviderKt;
import com.expedia.cars.components.mockData.CarDetailMock;
import com.expedia.cars.data.details.Attribute;
import com.expedia.cars.data.details.DataExtensionsKt;
import com.expedia.cars.data.details.Icon;
import com.expedia.cars.data.details.Image;
import com.expedia.cars.data.details.OfferBadge;
import com.expedia.cars.data.details.TripsSaveItemWrapper;
import com.expedia.cars.data.details.Vehicle;
import com.expedia.cars.detail.CarDetailEvents;
import com.expedia.cars.jacoco.NoTestCoverageGenerated;
import com.expedia.cars.utils.LocalDateSerializer;
import com.expedia.cars.utils.OfferCardTestingTags;
import com.expedia.cars.utils.UriSerializer;
import com.expediagroup.egds.tokens.C18518c;
import com.google.gson.C19427e;
import com.google.gson.C19428f;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import java.util.Iterator;
import java.util.List;
import kb2.TripsSaveItemVM;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.wn3;
import org.jetbrains.annotations.NotNull;
import org.joda.time.LocalDate;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import s30.TripsSaveItem;
import tp3.C73923a;

/* compiled from: CISVehicleInfoCard.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\u001ax\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0001\u001a\u00020\u00002\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052#\b\u0002\u0010\r\u001a\u001d\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f0\u00072\u0014\b\u0002\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\f0\u00072\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0007¢\u0006\u0004\b\u0012\u0010\u0013\u001av\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0001\u001a\u00020\u00002\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052#\b\u0002\u0010\r\u001a\u001d\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f0\u00072\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\f0\u00072\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0007¢\u0006\u0004\b\u0014\u0010\u0013\u001a3\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u00102\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\f0\u00072\u0006\u0010\u0016\u001a\u00020\u0015H\u0003¢\u0006\u0004\b\u0017\u0010\u0018\u001a@\u0010\u001b\u001a\u00020\f2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00022!\u0010\r\u001a\u001d\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f0\u0007H\u0007¢\u0006\u0004\b\u001b\u0010\u001c\u001aD\u0010\u001e\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\u00192!\u0010\r\u001a\u001d\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f0\u00072\b\b\u0002\u0010\u0016\u001a\u00020\u0015H\u0007¢\u0006\u0004\b\u001e\u0010\u001f\u001a\u001f\u0010 \u001a\u00020\f2\u000e\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002H\u0007¢\u0006\u0004\b \u0010!\u001a\u000f\u0010\"\u001a\u00020\fH\u0007¢\u0006\u0004\b\"\u0010#¨\u0006$"}, m122960d2 = {"Lcom/expedia/cars/data/details/Vehicle;", "vehicle", "", "Lcom/expedia/cars/data/details/OfferBadge;", "offerBadges", "Lcom/expedia/cars/data/details/Image;", "vendorImage", "Lkotlin/Function1;", "Lcom/expedia/cars/detail/CarDetailEvents;", "Lkotlin/ParameterName;", "name", "event", "", "handleAction", "Lcom/expedia/cars/common/CarsInteraction;", "interaction", "Lcom/expedia/cars/data/details/TripsSaveItemWrapper;", "tripsSaveItemWrapper", "CISVehicleInfoCard", "(Lcom/expedia/cars/data/details/Vehicle;Ljava/util/List;Lcom/expedia/cars/data/details/Image;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lcom/expedia/cars/data/details/TripsSaveItemWrapper;Landroidx/compose/runtime/a;II)V", "CISVehicleInfoCardContent", "Landroidx/compose/ui/Modifier;", "modifier", "TripSaveItem", "(Lcom/expedia/cars/data/details/TripsSaveItemWrapper;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)V", "Lcom/expedia/cars/data/details/Attribute;", C20314k.a.f69536h, "CarFeatures", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "attr", "VehicleAttribute", "(Lcom/expedia/cars/data/details/Attribute;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "CISOfferBadges", "(Ljava/util/List;Landroidx/compose/runtime/a;I)V", "PreviewCarOfferCard", "(Landroidx/compose/runtime/a;I)V", "cars_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class CISVehicleInfoCardKt {
    public static final void CISOfferBadges(@NotNull final List<OfferBadge> offerBadges, InterfaceC3048a interfaceC3048a, final int i14) {
        Intrinsics.checkNotNullParameter(offerBadges, "offerBadges");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1001129782);
        int i15 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(offerBadges) ? 4 : 2) | i14 : i14;
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1001129782, i15, -1, "com.expedia.cars.components.CISOfferBadges (CISVehicleInfoCard.kt:246)");
            }
            C2008g.f fVarM7434o = C2008g.f10113a.m7434o(C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b));
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, OfferCardTestingTags.DEAL_BADGE_COMPONENT);
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(fVarM7434o, InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            interfaceC3048aMo12172C.mo12271u(-849717865);
            for (OfferBadge offerBadge : offerBadges) {
                interfaceC3048aMo12172C.mo12271u(-849716697);
                if (offerBadge != null) {
                    String text = offerBadge.getText();
                    String theme = offerBadge.getTheme();
                    if (theme == null) {
                        theme = "";
                    }
                    wn3 wn3VarValueOf = wn3.valueOf(theme);
                    Icon icon = offerBadge.getIcon();
                    DealBadgeKt.DealBadge(null, text, icon != null ? DataExtensionsKt.toIcon(icon) : null, wn3VarValueOf, 0.0f, interfaceC3048aMo12172C, 0, 17);
                }
                interfaceC3048aMo12172C.mo12262r();
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.cars.components.n
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CISVehicleInfoCardKt.CISOfferBadges$lambda$39(offerBadges, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CISOfferBadges$lambda$39(List list, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        CISOfferBadges(list, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0181  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void CISVehicleInfoCard(@org.jetbrains.annotations.NotNull final com.expedia.cars.data.details.Vehicle r24, final java.util.List<com.expedia.cars.data.details.OfferBadge> r25, com.expedia.cars.data.details.Image r26, kotlin.jvm.functions.Function1<? super com.expedia.cars.detail.CarDetailEvents, kotlin.Unit> r27, kotlin.jvm.functions.Function1<? super com.expedia.cars.common.CarsInteraction, kotlin.Unit> r28, final com.expedia.cars.data.details.TripsSaveItemWrapper r29, androidx.compose.runtime.InterfaceC3048a r30, final int r31, final int r32) {
        /*
            Method dump skipped, instructions count: 402
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.cars.components.CISVehicleInfoCardKt.CISVehicleInfoCard(com.expedia.cars.data.details.Vehicle, java.util.List, com.expedia.cars.data.details.Image, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, com.expedia.cars.data.details.TripsSaveItemWrapper, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CISVehicleInfoCard$lambda$1$lambda$0(CarDetailEvents it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CISVehicleInfoCard$lambda$3$lambda$2(CarsInteraction it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CISVehicleInfoCard$lambda$4(Vehicle vehicle, List list, Image image, Function1 function1, Function1 function12, TripsSaveItemWrapper tripsSaveItemWrapper, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        CISVehicleInfoCard(vehicle, list, image, function1, function12, tripsSaveItemWrapper, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0228  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x02dc  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x02e1  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x02e4  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x033e  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0393  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0396  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0405  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0456  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x04a4  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x04e7  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x04f3  */
    /* JADX WARN: Removed duplicated region for block: B:180:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01ae  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void CISVehicleInfoCardContent(@org.jetbrains.annotations.NotNull final com.expedia.cars.data.details.Vehicle r32, final java.util.List<com.expedia.cars.data.details.OfferBadge> r33, com.expedia.cars.data.details.Image r34, kotlin.jvm.functions.Function1<? super com.expedia.cars.detail.CarDetailEvents, kotlin.Unit> r35, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super com.expedia.cars.common.CarsInteraction, kotlin.Unit> r36, final com.expedia.cars.data.details.TripsSaveItemWrapper r37, androidx.compose.runtime.InterfaceC3048a r38, final int r39, final int r40) {
        /*
            Method dump skipped, instructions count: 1286
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.cars.components.CISVehicleInfoCardKt.CISVehicleInfoCardContent(com.expedia.cars.data.details.Vehicle, java.util.List, com.expedia.cars.data.details.Image, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, com.expedia.cars.data.details.TripsSaveItemWrapper, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CISVehicleInfoCardContent$lambda$21$lambda$12$lambda$11(InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: CISVehicleInfoCardContent$lambda$21$lambda$15$lambda$14$lambda$13 */
    public static final Unit m42131x7e62688(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241667v(semantics);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: CISVehicleInfoCardContent$lambda$21$lambda$19$lambda$18$lambda$17 */
    public static final Unit m42132x8ddcc794(Function1 function1, CarDetailEvents event) {
        Intrinsics.checkNotNullParameter(event, "event");
        function1.invoke(event);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CISVehicleInfoCardContent$lambda$22(Vehicle vehicle, List list, Image image, Function1 function1, Function1 function12, TripsSaveItemWrapper tripsSaveItemWrapper, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        CISVehicleInfoCardContent(vehicle, list, image, function1, function12, tripsSaveItemWrapper, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CISVehicleInfoCardContent$lambda$6$lambda$5(CarDetailEvents it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    public static final void CarFeatures(@NotNull final List<Attribute> attributes, @NotNull final Function1<? super CarDetailEvents, Unit> handleAction, InterfaceC3048a interfaceC3048a, final int i14) {
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        Intrinsics.checkNotNullParameter(handleAction, "handleAction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1012345139);
        int i15 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(attributes) ? 4 : 2) | i14 : i14;
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(handleAction) ? 32 : 16;
        }
        int i16 = i15;
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1012345139, i16, -1, "com.expedia.cars.components.CarFeatures (CISVehicleInfoCard.kt:189)");
            }
            for (List list : CollectionsKt.m123335i0(attributes, 2)) {
                Modifier modifierM7573h = C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null);
                InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12806i(), interfaceC3048aMo12172C, 48);
                int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7573h);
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
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
                if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
                C2038p1 c2038p1 = C2038p1.f10238a;
                interfaceC3048aMo12172C.mo12271u(217675161);
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    VehicleAttribute((Attribute) it.next(), handleAction, InterfaceC2035o1.m7538e(c2038p1, Modifier.INSTANCE, 0.5f, false, 2, null), interfaceC3048aMo12172C, i16 & 112, 0);
                }
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12244l();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.cars.components.m
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CISVehicleInfoCardKt.CarFeatures$lambda$29(attributes, handleAction, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CarFeatures$lambda$29(List list, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        CarFeatures(list, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    @NoTestCoverageGenerated
    public static final void PreviewCarOfferCard(InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1187732013);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1187732013, i14, -1, "com.expedia.cars.components.PreviewCarOfferCard (CISVehicleInfoCard.kt:262)");
            }
            CarDetailMock carDetailMock = CarDetailMock.INSTANCE;
            String vehicle = carDetailMock.getVehicle();
            C19428f c19428fM53937e = new C19428f().m53937e(LocalDate.class, new LocalDateSerializer()).m53937e(Uri.class, new UriSerializer());
            Intrinsics.checkNotNullExpressionValue(c19428fM53937e, "registerTypeAdapter(...)");
            C19427e c19427eM53935c = c19428fM53937e.m53935c();
            Intrinsics.checkNotNullExpressionValue(c19427eM53935c, "create(...)");
            Vehicle vehicle2 = (Vehicle) c19427eM53935c.m53907m(vehicle, new C73923a<Vehicle>() { // from class: com.expedia.cars.components.CISVehicleInfoCardKt$PreviewCarOfferCard$$inlined$toDataClass$1
            }.getType());
            String offerBadges = carDetailMock.getOfferBadges();
            C19428f c19428fM53937e2 = new C19428f().m53937e(LocalDate.class, new LocalDateSerializer()).m53937e(Uri.class, new UriSerializer());
            Intrinsics.checkNotNullExpressionValue(c19428fM53937e2, "registerTypeAdapter(...)");
            C19427e c19427eM53935c2 = c19428fM53937e2.m53935c();
            Intrinsics.checkNotNullExpressionValue(c19427eM53935c2, "create(...)");
            List list = (List) c19427eM53935c2.m53907m(offerBadges, new C73923a<List<? extends OfferBadge>>() { // from class: com.expedia.cars.components.CISVehicleInfoCardKt$PreviewCarOfferCard$$inlined$toDataClass$2
            }.getType());
            String tripsSaveItemJsonData = carDetailMock.getTripsSaveItemJsonData();
            C19428f c19428fM53937e3 = new C19428f().m53937e(LocalDate.class, new LocalDateSerializer()).m53937e(Uri.class, new UriSerializer());
            Intrinsics.checkNotNullExpressionValue(c19428fM53937e3, "registerTypeAdapter(...)");
            C19427e c19427eM53935c3 = c19428fM53937e3.m53935c();
            Intrinsics.checkNotNullExpressionValue(c19427eM53935c3, "create(...)");
            CISVehicleInfoCard(vehicle2, list, null, null, null, (TripsSaveItemWrapper) c19427eM53935c3.m53907m(tripsSaveItemJsonData, new C73923a<TripsSaveItemWrapper>() { // from class: com.expedia.cars.components.CISVehicleInfoCardKt$PreviewCarOfferCard$$inlined$toDataClass$3
            }.getType()), interfaceC3048aMo12172C, 0, 28);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.cars.components.w
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CISVehicleInfoCardKt.PreviewCarOfferCard$lambda$40(i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreviewCarOfferCard$lambda$40(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        PreviewCarOfferCard(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    private static final void TripSaveItem(final TripsSaveItemWrapper tripsSaveItemWrapper, final Function1<? super CarsInteraction, Unit> function1, final Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(949871737);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(tripsSaveItemWrapper) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(949871737, i15, -1, "com.expedia.cars.components.TripSaveItem (CISVehicleInfoCard.kt:173)");
            }
            TripsSaveItem saveTripItem = tripsSaveItemWrapper.getSaveTripItem();
            if (saveTripItem != null) {
                TripsSaveItemVM tripsSaveItemVM = (TripsSaveItemVM) ((Function1) interfaceC3048aMo12172C.mo12231e(TripsSaveItemVMProviderKt.getLocalTripsSaveItemVMProvider())).invoke(saveTripItem);
                interfaceC3048aMo12172C.mo12271u(-440032141);
                if (tripsSaveItemVM != null) {
                    CarsSaveItemKt.CarsTripSaveItem(tripsSaveItemVM, modifier, function1, interfaceC3048aMo12172C, ((i15 << 3) & 896) | TripsSaveItemVM.f151658p | ((i15 >> 3) & 112));
                    Unit unit = Unit.f159932a;
                }
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.cars.components.x
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CISVehicleInfoCardKt.TripSaveItem$lambda$25(tripsSaveItemWrapper, function1, modifier, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TripSaveItem$lambda$25(TripsSaveItemWrapper tripsSaveItemWrapper, Function1 function1, Modifier modifier, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        TripSaveItem(tripsSaveItemWrapper, function1, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:95:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void VehicleAttribute(@org.jetbrains.annotations.NotNull final com.expedia.cars.data.details.Attribute r23, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super com.expedia.cars.detail.CarDetailEvents, kotlin.Unit> r24, androidx.compose.p019ui.Modifier r25, androidx.compose.runtime.InterfaceC3048a r26, final int r27, final int r28) {
        /*
            Method dump skipped, instructions count: 542
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.cars.components.CISVehicleInfoCardKt.VehicleAttribute(com.expedia.cars.data.details.Attribute, kotlin.jvm.functions.Function1, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VehicleAttribute$lambda$34$lambda$32$lambda$31$lambda$30(Function1 function1, Attribute attribute) {
        function1.invoke(new CarDetailEvents.HandleAction(attribute.getInfo().getCarActionableItem().getAction(), attribute.getInfo().getVehicleFeatureDialog()));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VehicleAttribute$lambda$35(Attribute attribute, Function1 function1, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        VehicleAttribute(attribute, function1, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
