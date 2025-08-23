package com.expedia.cars.search.sponsoredcontent;

import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.cars.data.CarSearchParamsData;
import com.expedia.cars.utils.Navigation;
import com.expediagroup.egds.tokens.C18516a;
import js2.AbstractC37958f;
import ke.ClientSideAnalytics;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.SponsoredContentContextInput;
import org.jetbrains.annotations.NotNull;
import yr2.C85994d;
import yr2.InterstitialAdVariants;

/* compiled from: CarInterstitialContainer.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a-\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a\u001d\u0010\u000b\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Lcom/expedia/cars/data/CarSearchParamsData;", Navigation.NAV_PRIMARY_PARAMS, "Lcom/expedia/cars/search/sponsoredcontent/CarSponsoredContentViewModel;", "carSponsoredContentViewModelImpl", "Lkotlin/Function0;", "", "loadingScreenContent", "CarInterstitialContainer", "(Lcom/expedia/cars/data/CarSearchParamsData;Lcom/expedia/cars/search/sponsoredcontent/CarSponsoredContentViewModel;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;I)V", "Ljs2/f;", "action", "handleAction", "(Ljs2/f;Lcom/expedia/cars/search/sponsoredcontent/CarSponsoredContentViewModel;)V", "cars_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class CarInterstitialContainerKt {
    public static final void CarInterstitialContainer(@NotNull final CarSearchParamsData primaryParams, @NotNull final CarSponsoredContentViewModel carSponsoredContentViewModelImpl, @NotNull final Function2<? super InterfaceC3048a, ? super Integer, Unit> loadingScreenContent, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(primaryParams, "primaryParams");
        Intrinsics.checkNotNullParameter(carSponsoredContentViewModelImpl, "carSponsoredContentViewModelImpl");
        Intrinsics.checkNotNullParameter(loadingScreenContent, "loadingScreenContent");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1492337803);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(primaryParams) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(carSponsoredContentViewModelImpl) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(loadingScreenContent) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1492337803, i15, -1, "com.expedia.cars.search.sponsoredcontent.CarInterstitialContainer (CarInterstitialContainer.kt:18)");
            }
            SponsoredContentContextInput carsSponsoredContentContext = carSponsoredContentViewModelImpl.getCarsSponsoredContentContext(primaryParams);
            Modifier modifierM7571f = C2043r1.m7571f(C1882e.m6778d(Modifier.INSTANCE, C18516a.f60310a.m47704kp(interfaceC3048aMo12172C, C18516a.f60311b), null, 2, null), 0.0f, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7571f);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2024l c2024l = C2024l.f10204a;
            InterstitialAdVariants interstitialAdVariants = new InterstitialAdVariants(true);
            interfaceC3048aMo12172C.mo12271u(-725524016);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(carSponsoredContentViewModelImpl);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: com.expedia.cars.search.sponsoredcontent.a
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CarInterstitialContainerKt.CarInterstitialContainer$lambda$2$lambda$1$lambda$0(carSponsoredContentViewModelImpl, (AbstractC37958f) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C85994d.m270074b(null, carsSponsoredContentContext, null, null, null, false, null, null, null, interstitialAdVariants, (Function1) objMo12199O, loadingScreenContent, interfaceC3048aMo12172C, InterstitialAdVariants.f354756b << 27, (i15 >> 3) & 112, 509);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.cars.search.sponsoredcontent.b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CarInterstitialContainerKt.CarInterstitialContainer$lambda$3(primaryParams, carSponsoredContentViewModelImpl, loadingScreenContent, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CarInterstitialContainer$lambda$2$lambda$1$lambda$0(CarSponsoredContentViewModel carSponsoredContentViewModel, AbstractC37958f action) {
        Intrinsics.checkNotNullParameter(action, "action");
        handleAction(action, carSponsoredContentViewModel);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CarInterstitialContainer$lambda$3(CarSearchParamsData carSearchParamsData, CarSponsoredContentViewModel carSponsoredContentViewModel, Function2 function2, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        CarInterstitialContainer(carSearchParamsData, carSponsoredContentViewModel, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    public static final void handleAction(@NotNull AbstractC37958f action, @NotNull CarSponsoredContentViewModel carSponsoredContentViewModelImpl) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(carSponsoredContentViewModelImpl, "carSponsoredContentViewModelImpl");
        if (!(action instanceof AbstractC37958f.AdImpressionCallback)) {
            if (action instanceof AbstractC37958f.BeaconCallback) {
                carSponsoredContentViewModelImpl.fireRenderBeacon(((AbstractC37958f.BeaconCallback) action).getUrl());
            }
        } else {
            ClientSideAnalytics clientSideAnalytics = ((AbstractC37958f.AdImpressionCallback) action).getClientSideAnalytics();
            if (clientSideAnalytics != null) {
                carSponsoredContentViewModelImpl.trackInterstitialAdImpression(clientSideAnalytics);
            }
        }
    }
}
