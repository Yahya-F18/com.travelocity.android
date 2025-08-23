package com.expedia.bookings.launch.appupgrade;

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
import d12.C21099z;
import e12.RecommendedUpdateBannerModel;
import e12.SDUIAppUpgradeData;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;

/* compiled from: AppRecommendedUpdateBanner.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a'\u0010\u0005\u001a\u00020\u00032\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Le12/d;", "appRecommendedUpdateData", "Lkotlin/Function0;", "", "onBannerClosed", "AppRecommendedUpdateBanner", "(Le12/d;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "project_travelocityRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class AppRecommendedUpdateBannerKt {
    public static final void AppRecommendedUpdateBanner(final SDUIAppUpgradeData sDUIAppUpgradeData, @NotNull final Function0<Unit> onBannerClosed, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(onBannerClosed, "onBannerClosed");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-238795367);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(sDUIAppUpgradeData) : interfaceC3048aMo12172C.mo12203Q(sDUIAppUpgradeData) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onBannerClosed) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-238795367, i15, -1, "com.expedia.bookings.launch.appupgrade.AppRecommendedUpdateBanner (AppRecommendedUpdateBanner.kt:14)");
            }
            kotlin.Function0.m31516e(C76975c.m241308e(-949749313, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.launch.appupgrade.AppRecommendedUpdateBannerKt.AppRecommendedUpdateBanner.1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a2, Integer num) {
                    invoke(interfaceC3048a2, num.intValue());
                    return Unit.f159932a;
                }

                public final void invoke(InterfaceC3048a interfaceC3048a2, int i16) {
                    if ((i16 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                        interfaceC3048a2.mo12256p();
                        return;
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(-949749313, i16, -1, "com.expedia.bookings.launch.appupgrade.AppRecommendedUpdateBanner.<anonymous> (AppRecommendedUpdateBanner.kt:16)");
                    }
                    SDUIAppUpgradeData sDUIAppUpgradeData2 = sDUIAppUpgradeData;
                    RecommendedUpdateBannerModel recommendedUpdateData = sDUIAppUpgradeData2 != null ? sDUIAppUpgradeData2.getRecommendedUpdateData() : null;
                    if (recommendedUpdateData != null) {
                        Function0<Unit> function0 = onBannerClosed;
                        Modifier modifierM7571f = C2043r1.m7571f(Modifier.INSTANCE, 0.0f, 1, null);
                        InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
                        int iM167445a = C53447i.m167445a(interfaceC3048a2, 0);
                        InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a2.mo12239i();
                        Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a2, modifierM7571f);
                        InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
                        Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
                        if (interfaceC3048a2.mo12178E() == null) {
                            C53447i.m167447c();
                        }
                        interfaceC3048a2.mo12250n();
                        if (interfaceC3048a2.getInserting()) {
                            interfaceC3048a2.mo12213V(function0M14357a);
                        } else {
                            interfaceC3048a2.mo12241j();
                        }
                        InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a2);
                        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion.m14361e());
                        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
                        Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
                        if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                            interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                            interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                        }
                        C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
                        C2024l c2024l = C2024l.f10204a;
                        C21099z.m62035p(recommendedUpdateData, function0, interfaceC3048a2, RecommendedUpdateBannerModel.f83593k, 0);
                        interfaceC3048a2.mo12244l();
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }, interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.bookings.launch.appupgrade.a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AppRecommendedUpdateBannerKt.AppRecommendedUpdateBanner$lambda$0(sDUIAppUpgradeData, onBannerClosed, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppRecommendedUpdateBanner$lambda$0(SDUIAppUpgradeData sDUIAppUpgradeData, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        AppRecommendedUpdateBanner(sDUIAppUpgradeData, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
