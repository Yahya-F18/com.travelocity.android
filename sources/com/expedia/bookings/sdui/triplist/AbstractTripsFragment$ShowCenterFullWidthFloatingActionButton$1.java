package com.expedia.bookings.sdui.triplist;

import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.sdui.TripsFabViewModel;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18518c;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;

/* compiled from: AbstractTripsFragment.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class AbstractTripsFragment$ShowCenterFullWidthFloatingActionButton$1 implements Function2<InterfaceC3048a, Integer, Unit> {
    final /* synthetic */ TripsFabViewModel $fab;
    final /* synthetic */ AbstractTripsFragment this$0;

    public AbstractTripsFragment$ShowCenterFullWidthFloatingActionButton$1(TripsFabViewModel tripsFabViewModel, AbstractTripsFragment abstractTripsFragment) {
        this.$fab = tripsFabViewModel;
        this.this$0 = abstractTripsFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(TripsFabViewModel tripsFabViewModel, AbstractTripsFragment abstractTripsFragment) {
        tripsFabViewModel.onClick(abstractTripsFragment.getBinding().centerFullWidthFab);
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
            C3049b.m12472S(682266235, i14, -1, "com.expedia.bookings.sdui.triplist.AbstractTripsFragment.ShowCenterFullWidthFloatingActionButton.<anonymous> (AbstractTripsFragment.kt:570)");
        }
        EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(AbstractC82441k.d.f340283b, null, this.$fab.getPrimary(), false, false, false, null, 122, null);
        interfaceC3048a.mo12271u(-2104057304);
        boolean zMo12203Q = interfaceC3048a.mo12203Q(this.$fab) | interfaceC3048a.mo12203Q(this.this$0);
        final TripsFabViewModel tripsFabViewModel = this.$fab;
        final AbstractTripsFragment abstractTripsFragment = this.this$0;
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new Function0() { // from class: com.expedia.bookings.sdui.triplist.x
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return AbstractTripsFragment$ShowCenterFullWidthFloatingActionButton$1.invoke$lambda$1$lambda$0(tripsFabViewModel, abstractTripsFragment);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O);
        }
        interfaceC3048a.mo12262r();
        EGDSButtonKt.m45617f(eGDSButtonAttributes, (Function0) objMo12199O, C3519q2.m15206a(C2043r1.m7574i(Modifier.INSTANCE, C18518c.f60317a.m48493w5(interfaceC3048a, C18518c.f60318b)), "FloatingFullWidth"), null, interfaceC3048a, 0, 8);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
    }
}
