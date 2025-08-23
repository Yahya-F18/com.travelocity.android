package com.expedia.dealdiscovery.util;

import android.content.res.Resources;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.dealdiscovery.navigation.Screen;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import nd3.EnumC54971t;
import org.jetbrains.annotations.NotNull;
import p607t1.C71330i;

/* compiled from: DealDiscoveryViewUtils.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"", "screenRoute", "getToolbarTitle", "(Ljava/lang/String;Landroidx/compose/runtime/a;I)Ljava/lang/String;", "Lnd3/t;", "getToolbarNavIcon", "(Ljava/lang/String;Landroidx/compose/runtime/a;I)Lnd3/t;", "deal-discovery_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class DealDiscoveryViewUtilsKt {
    @NotNull
    public static final EnumC54971t getToolbarNavIcon(@NotNull String screenRoute, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(screenRoute, "screenRoute");
        if (C3049b.m12463J()) {
            C3049b.m12472S(573265672, i14, -1, "com.expedia.dealdiscovery.util.getToolbarNavIcon (DealDiscoveryViewUtils.kt:30)");
        }
        EnumC54971t enumC54971t = StringsKt.m130301U(screenRoute, Screen.DealSearchFormScreen.INSTANCE.getRoute(), false, 2, null) ? EnumC54971t.f217476f : EnumC54971t.f217475e;
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        return enumC54971t;
    }

    @NotNull
    public static final String getToolbarTitle(@NotNull String screenRoute, InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
        String strM223057b;
        Intrinsics.checkNotNullParameter(screenRoute, "screenRoute");
        if (C3049b.m12463J()) {
            C3049b.m12472S(413755568, i14, -1, "com.expedia.dealdiscovery.util.getToolbarTitle (DealDiscoveryViewUtils.kt:10)");
        }
        Screen.AllDealsScreen allDealsScreen = Screen.AllDealsScreen.INSTANCE;
        if (StringsKt.m130301U(screenRoute, allDealsScreen.getRoute(), false, 2, null)) {
            interfaceC3048a.mo12271u(-1390107724);
            strM223057b = C71330i.m223057b(allDealsScreen.getToolBarTitle(), interfaceC3048a, 0);
            interfaceC3048a.mo12262r();
        } else {
            Screen.DealSearchFormScreen dealSearchFormScreen = Screen.DealSearchFormScreen.INSTANCE;
            if (StringsKt.m130301U(screenRoute, dealSearchFormScreen.getRoute(), false, 2, null)) {
                interfaceC3048a.mo12271u(-1389960877);
                strM223057b = C71330i.m223057b(dealSearchFormScreen.getToolBarTitle(), interfaceC3048a, 0);
                interfaceC3048a.mo12262r();
            } else {
                interfaceC3048a.mo12271u(-1389851757);
                strM223057b = C71330i.m223057b(dealSearchFormScreen.getToolBarTitle(), interfaceC3048a, 0);
                interfaceC3048a.mo12262r();
            }
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        return strM223057b;
    }
}
