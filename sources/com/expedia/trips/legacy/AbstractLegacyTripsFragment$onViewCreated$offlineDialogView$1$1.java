package com.expedia.trips.legacy;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.sdui.dialog.OfflineDialogKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AbstractLegacyTripsFragment.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class AbstractLegacyTripsFragment$onViewCreated$offlineDialogView$1$1 implements Function2<InterfaceC3048a, Integer, Unit> {
    final /* synthetic */ AbstractLegacyTripsFragment this$0;

    public AbstractLegacyTripsFragment$onViewCreated$offlineDialogView$1$1(AbstractLegacyTripsFragment abstractLegacyTripsFragment) {
        this.this$0 = abstractLegacyTripsFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(AbstractLegacyTripsFragment abstractLegacyTripsFragment) {
        abstractLegacyTripsFragment.showDialogState.setValue(Boolean.FALSE);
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
            C3049b.m12472S(1731735500, i14, -1, "com.expedia.trips.legacy.AbstractLegacyTripsFragment.onViewCreated.<anonymous>.<anonymous> (AbstractLegacyTripsFragment.kt:173)");
        }
        if (((Boolean) this.this$0.showDialogState.getValue()).booleanValue()) {
            interfaceC3048a.mo12271u(511702218);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.this$0);
            final AbstractLegacyTripsFragment abstractLegacyTripsFragment = this.this$0;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: com.expedia.trips.legacy.n
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return AbstractLegacyTripsFragment$onViewCreated$offlineDialogView$1$1.invoke$lambda$1$lambda$0(abstractLegacyTripsFragment);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            OfflineDialogKt.OfflineDialog((Function0) objMo12199O, interfaceC3048a, 0);
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
    }
}
