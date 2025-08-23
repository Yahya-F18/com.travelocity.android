package com.expedia.packages.udp;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.packages.udpContainer.view.PackageUDPComposeRootKt;
import com.expedia.packages.udpContainer.viewmodel.PackageUDPContainerViewModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PackagesUDPFragment.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class PackagesUDPFragment$onCreateView$1$1 implements Function2<InterfaceC3048a, Integer, Unit> {
    final /* synthetic */ PackagesUDPFragment this$0;

    public PackagesUDPFragment$onCreateView$1$1(PackagesUDPFragment packagesUDPFragment) {
        this.this$0 = packagesUDPFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(PackagesUDPFragment packagesUDPFragment) {
        packagesUDPFragment.onBackPressed();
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
            C3049b.m12472S(-1530248567, i14, -1, "com.expedia.packages.udp.PackagesUDPFragment.onCreateView.<anonymous>.<anonymous> (PackagesUDPFragment.kt:353)");
        }
        PackageUDPContainerViewModel containerViewModel = this.this$0.getContainerViewModel();
        interfaceC3048a.mo12271u(-2120104190);
        boolean zMo12203Q = interfaceC3048a.mo12203Q(this.this$0);
        final PackagesUDPFragment packagesUDPFragment = this.this$0;
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new Function0() { // from class: com.expedia.packages.udp.x1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return PackagesUDPFragment$onCreateView$1$1.invoke$lambda$1$lambda$0(packagesUDPFragment);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O);
        }
        interfaceC3048a.mo12262r();
        PackageUDPComposeRootKt.PackageUDPComposeRoot(containerViewModel, (Function0) objMo12199O, interfaceC3048a, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
    }
}
