package com.expedia.bookings.account.fragment;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.account.fragment.AccountSettingsFragment$setupClickstreamEventDebuggerSheet$1$1;
import com.p063eg.clickstream.debugger.EventDebuggerSheetKt;
import kotlin.C53482q;
import kotlin.C53504v1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import p658v0.C76975c;

/* compiled from: AccountSettingsFragment.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class AccountSettingsFragment$setupClickstreamEventDebuggerSheet$1$1 implements Function2<InterfaceC3048a, Integer, Unit> {
    final /* synthetic */ AccountSettingsFragment this$0;

    /* compiled from: AccountSettingsFragment.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expedia.bookings.account.fragment.AccountSettingsFragment$setupClickstreamEventDebuggerSheet$1$1$1 */
    public static final class C98811 implements Function2<InterfaceC3048a, Integer, Unit> {
        final /* synthetic */ AccountSettingsFragment this$0;

        public C98811(AccountSettingsFragment accountSettingsFragment) {
            this.this$0 = accountSettingsFragment;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(AccountSettingsFragment accountSettingsFragment) {
            accountSettingsFragment.setShowClickstreamDebugger(false);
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
                C3049b.m12472S(2072992052, i14, -1, "com.expedia.bookings.account.fragment.AccountSettingsFragment.setupClickstreamEventDebuggerSheet.<anonymous>.<anonymous>.<anonymous> (AccountSettingsFragment.kt:723)");
            }
            boolean showClickstreamDebugger = this.this$0.getShowClickstreamDebugger();
            interfaceC3048a.mo12271u(1310114209);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.this$0);
            final AccountSettingsFragment accountSettingsFragment = this.this$0;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: com.expedia.bookings.account.fragment.j
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return AccountSettingsFragment$setupClickstreamEventDebuggerSheet$1$1.C98811.invoke$lambda$1$lambda$0(accountSettingsFragment);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            EventDebuggerSheetKt.EventDebuggerSheet(showClickstreamDebugger, (Function0) objMo12199O, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    public AccountSettingsFragment$setupClickstreamEventDebuggerSheet$1$1(AccountSettingsFragment accountSettingsFragment) {
        this.this$0 = accountSettingsFragment;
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
            C3049b.m12472S(1265812596, i14, -1, "com.expedia.bookings.account.fragment.AccountSettingsFragment.setupClickstreamEventDebuggerSheet.<anonymous>.<anonymous> (AccountSettingsFragment.kt:720)");
        }
        C53482q.m167585a(EventDebuggerSheetKt.getLocalEventValidator().m167645d(this.this$0.getDependencies().getClickstreamComponent().eventValidator()), C76975c.m241308e(2072992052, true, new C98811(this.this$0), interfaceC3048a, 54), interfaceC3048a, C53504v1.f214261i | 48);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
    }
}
