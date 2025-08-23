package com.expedia.profile.account;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.profile.transformer.upComposeElements.CopyrightDataProvider;
import com.expedia.profile.transformer.upComposeElements.EGUPCopyrightFooterKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AccountFragment.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class AccountFragment$View$1$1$2 implements Function2<InterfaceC3048a, Integer, Unit> {
    final /* synthetic */ AccountFragment this$0;

    public AccountFragment$View$1$1$2(AccountFragment accountFragment) {
        this.this$0 = accountFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(AccountFragment accountFragment, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        accountFragment.getViewModel().onICPNumberLinkClick(it);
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
            C3049b.m12472S(1545749094, i14, -1, "com.expedia.profile.account.AccountFragment.View.<anonymous>.<anonymous>.<anonymous> (AccountFragment.kt:161)");
        }
        CopyrightDataProvider copyrightData = this.this$0.getViewModel().getCopyrightData();
        interfaceC3048a.mo12271u(895884710);
        boolean zMo12203Q = interfaceC3048a.mo12203Q(this.this$0);
        final AccountFragment accountFragment = this.this$0;
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new Function1() { // from class: com.expedia.profile.account.e
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return AccountFragment$View$1$1$2.invoke$lambda$1$lambda$0(accountFragment, (String) obj);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O);
        }
        interfaceC3048a.mo12262r();
        EGUPCopyrightFooterKt.EGUPCopyrightFooter(copyrightData, (Function1) objMo12199O, interfaceC3048a, 0, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
    }
}
