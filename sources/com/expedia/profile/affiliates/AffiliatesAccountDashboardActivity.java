package com.expedia.profile.affiliates;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.AbstractC4086d1;
import androidx.view.InterfaceC4101i1;
import androidx.view.InterfaceC4121o;
import com.expedia.bookings.androidcommon.utils.AffiliateTokenSource;
import com.expedia.profile.affiliates.AffiliatesAccountDashboardActivity;
import hz2.C33416e;
import kj1.C40578l0;
import kotlin.C36771f4;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.AffiliatesClientContextInput;
import md0.AffiliatesDeviceContextInput;
import md0.AffiliatesPartnerContextInput;
import md0.ClientInfoInput;
import md0.ContextInput;
import md0.EnumC49396n7;
import org.jetbrains.annotations.NotNull;
import p163d.C21021e;
import p378kc.AffiliatesMessagingCard;
import p378kc.AffiliatesOutwardLinkAction;
import p658v0.C76975c;
import p692w4.AbstractC78835a;
import p727x4.C81550a;
import p727x4.C81552c;
import rz2.C66892f0;

/* compiled from: AffiliatesAccountDashboardActivity.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\r\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0000¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0013\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\"\u0010\u0018\u001a\u00020\u00178\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\"\u0010\u001f\u001a\u00020\u001e8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$¨\u0006%"}, m122960d2 = {"Lcom/expedia/profile/affiliates/AffiliatesAccountDashboardActivity;", "Lcom/expedia/bookings/androidcommon/ui/AbstractAppCompatActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/content/Context;", "context", "handleOnBackEvent$profile_release", "(Landroid/content/Context;)V", "handleOnBackEvent", "Lkc/xi$a;", "action", "actionHandler", "(Lkc/xi$a;)V", "Lmd0/s7;", "affiliatesClientContextInput", "Lmd0/s7;", "getAffiliatesClientContextInput", "()Lmd0/s7;", "Lcom/expedia/bookings/androidcommon/utils/AffiliateTokenSource;", "affiliateTokenSource", "Lcom/expedia/bookings/androidcommon/utils/AffiliateTokenSource;", "getAffiliateTokenSource", "()Lcom/expedia/bookings/androidcommon/utils/AffiliateTokenSource;", "setAffiliateTokenSource", "(Lcom/expedia/bookings/androidcommon/utils/AffiliateTokenSource;)V", "Lcom/expedia/profile/affiliates/AffiliateAccountDashboardViewModel;", "affiliateDashBoardViewModel", "Lcom/expedia/profile/affiliates/AffiliateAccountDashboardViewModel;", "getAffiliateDashBoardViewModel", "()Lcom/expedia/profile/affiliates/AffiliateAccountDashboardViewModel;", "setAffiliateDashBoardViewModel", "(Lcom/expedia/profile/affiliates/AffiliateAccountDashboardViewModel;)V", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class AffiliatesAccountDashboardActivity extends Hilt_AffiliatesAccountDashboardActivity {
    public static final int $stable = 8;
    public AffiliateAccountDashboardViewModel affiliateDashBoardViewModel;
    public AffiliateTokenSource affiliateTokenSource;

    @NotNull
    private final AffiliatesClientContextInput affiliatesClientContextInput = AffiliatesClientContextInput.m157154b(C36771f4.f141304a.m110173d(), null, null, null, null, null, 31, null);

    public final void actionHandler(@NotNull AffiliatesMessagingCard.Action action) {
        AffiliatesOutwardLinkAction affiliatesOutwardLinkAction;
        String url;
        Intrinsics.checkNotNullParameter(action, "action");
        if (action.getAffiliatesOutwardLinkAction() == null || (affiliatesOutwardLinkAction = action.getAffiliatesOutwardLinkAction()) == null || (url = affiliatesOutwardLinkAction.getUrl()) == null) {
            return;
        }
        startActivity(new Intent("android.intent.action.VIEW", Uri.parse(url)));
    }

    @NotNull
    public final AffiliateAccountDashboardViewModel getAffiliateDashBoardViewModel() {
        AffiliateAccountDashboardViewModel affiliateAccountDashboardViewModel = this.affiliateDashBoardViewModel;
        if (affiliateAccountDashboardViewModel != null) {
            return affiliateAccountDashboardViewModel;
        }
        Intrinsics.m123828w("affiliateDashBoardViewModel");
        return null;
    }

    @NotNull
    public final AffiliateTokenSource getAffiliateTokenSource() {
        AffiliateTokenSource affiliateTokenSource = this.affiliateTokenSource;
        if (affiliateTokenSource != null) {
            return affiliateTokenSource;
        }
        Intrinsics.m123828w("affiliateTokenSource");
        return null;
    }

    @NotNull
    public final AffiliatesClientContextInput getAffiliatesClientContextInput() {
        return this.affiliatesClientContextInput;
    }

    public final void handleOnBackEvent$profile_release(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (getAffiliateDashBoardViewModel().shouldShowQualtricsSurvey()) {
            getAffiliateDashBoardViewModel().saveDashBoardQualtricsSurvey(context);
        } else {
            finish();
        }
    }

    @Override // com.expedia.profile.affiliates.Hilt_AffiliatesAccountDashboardActivity, com.expedia.bookings.androidcommon.p071ui.AbstractAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        C21021e.m61612b(this, null, C76975c.m241306c(2078898704, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.profile.affiliates.AffiliatesAccountDashboardActivity.onCreate.1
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
                    C3049b.m12472S(2078898704, i14, -1, "com.expedia.profile.affiliates.AffiliatesAccountDashboardActivity.onCreate.<anonymous> (AffiliatesAccountDashboardActivity.kt:36)");
                }
                C33416e c33416e = C33416e.f126056a;
                final AffiliatesAccountDashboardActivity affiliatesAccountDashboardActivity = AffiliatesAccountDashboardActivity.this;
                c33416e.m99020b(C76975c.m241308e(-1468079768, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.profile.affiliates.AffiliatesAccountDashboardActivity.onCreate.1.1

                    /* compiled from: AffiliatesAccountDashboardActivity.kt */
                    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                    @SourceDebugExtension
                    /* renamed from: com.expedia.profile.affiliates.AffiliatesAccountDashboardActivity$onCreate$1$1$1, reason: invalid class name and collision with other inner class name */
                    public static final class C895461 implements Function2<InterfaceC3048a, Integer, Unit> {
                        final /* synthetic */ ContextInput $context;
                        final /* synthetic */ AffiliatesAccountDashboardActivity this$0;

                        public C895461(ContextInput contextInput, AffiliatesAccountDashboardActivity affiliatesAccountDashboardActivity) {
                            this.$context = contextInput;
                            this.this$0 = affiliatesAccountDashboardActivity;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$1$lambda$0(AffiliatesAccountDashboardActivity affiliatesAccountDashboardActivity) {
                            affiliatesAccountDashboardActivity.handleOnBackEvent$profile_release(affiliatesAccountDashboardActivity);
                            return Unit.f159932a;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$3$lambda$2(AffiliatesAccountDashboardActivity affiliatesAccountDashboardActivity, AffiliatesMessagingCard.Action it) {
                            Intrinsics.checkNotNullParameter(it, "it");
                            affiliatesAccountDashboardActivity.actionHandler(it);
                            return Unit.f159932a;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                            invoke(interfaceC3048a, num.intValue());
                            return Unit.f159932a;
                        }

                        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
                            AbstractC46506w0<String> abstractC46506w0M163145b;
                            AbstractC46506w0<EnumC49396n7> abstractC46506w0M150428b;
                            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                                interfaceC3048a.mo12256p();
                                return;
                            }
                            if (C3049b.m12463J()) {
                                C3049b.m12472S(2053561949, i14, -1, "com.expedia.profile.affiliates.AffiliatesAccountDashboardActivity.onCreate.<anonymous>.<anonymous>.<anonymous> (AffiliatesAccountDashboardActivity.kt:43)");
                            }
                            ContextInput contextInput = this.$context;
                            AffiliatesClientContextInput affiliatesClientContextInput = this.this$0.getAffiliatesClientContextInput();
                            AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
                            AbstractC46506w0.Present presentM146518b = companion.m146518b("accountDashboard");
                            AffiliatesDeviceContextInput affiliatesDeviceContextInputM146515a = this.this$0.getAffiliatesClientContextInput().m157156c().m146515a();
                            String strM146515a = null;
                            AbstractC46506w0 abstractC46506w0M146519c = companion.m146519c((affiliatesDeviceContextInputM146515a == null || (abstractC46506w0M150428b = affiliatesDeviceContextInputM146515a.m150428b()) == null) ? null : abstractC46506w0M150428b.m146515a());
                            ClientInfoInput clientInfoInputM146515a = this.$context.m158959c().m146515a();
                            if (clientInfoInputM146515a != null && (abstractC46506w0M163145b = clientInfoInputM146515a.m163145b()) != null) {
                                strM146515a = abstractC46506w0M163145b.m146515a();
                            }
                            AffiliatesClientContextInput affiliatesClientContextInputM157154b = AffiliatesClientContextInput.m157154b(affiliatesClientContextInput, companion.m146519c(new AffiliatesDeviceContextInput(companion.m146519c(strM146515a), abstractC46506w0M146519c)), null, presentM146518b, null, companion.m146518b(new AffiliatesPartnerContextInput(companion.m146518b(this.this$0.getAffiliateTokenSource().getToken()))), 10, null);
                            interfaceC3048a.mo12271u(2009057769);
                            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.this$0);
                            final AffiliatesAccountDashboardActivity affiliatesAccountDashboardActivity = this.this$0;
                            Object objMo12199O = interfaceC3048a.mo12199O();
                            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                                objMo12199O = new Function0() { // from class: com.expedia.profile.affiliates.a
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return AffiliatesAccountDashboardActivity.C175301.AnonymousClass1.C895461.invoke$lambda$1$lambda$0(affiliatesAccountDashboardActivity);
                                    }
                                };
                                interfaceC3048a.mo12187I(objMo12199O);
                            }
                            Function0 function0 = (Function0) objMo12199O;
                            interfaceC3048a.mo12262r();
                            interfaceC3048a.mo12271u(2009059811);
                            boolean zMo12203Q2 = interfaceC3048a.mo12203Q(this.this$0);
                            final AffiliatesAccountDashboardActivity affiliatesAccountDashboardActivity2 = this.this$0;
                            Object objMo12199O2 = interfaceC3048a.mo12199O();
                            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                                objMo12199O2 = new Function1() { // from class: com.expedia.profile.affiliates.b
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return AffiliatesAccountDashboardActivity.C175301.AnonymousClass1.C895461.invoke$lambda$3$lambda$2(affiliatesAccountDashboardActivity2, (AffiliatesMessagingCard.Action) obj);
                                    }
                                };
                                interfaceC3048a.mo12187I(objMo12199O2);
                            }
                            interfaceC3048a.mo12262r();
                            C40578l0.m121835b(contextInput, affiliatesClientContextInputM157154b, null, null, null, false, null, null, null, function0, (Function1) objMo12199O2, interfaceC3048a, 0, 0, 508);
                            if (C3049b.m12463J()) {
                                C3049b.m12471R();
                            }
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a2, Integer num) {
                        invoke(interfaceC3048a2, num.intValue());
                        return Unit.f159932a;
                    }

                    public final void invoke(InterfaceC3048a interfaceC3048a2, int i15) {
                        if ((i15 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                            interfaceC3048a2.mo12256p();
                            return;
                        }
                        if (C3049b.m12463J()) {
                            C3049b.m12472S(-1468079768, i15, -1, "com.expedia.profile.affiliates.AffiliatesAccountDashboardActivity.onCreate.<anonymous>.<anonymous> (AffiliatesAccountDashboardActivity.kt:37)");
                        }
                        ContextInput contextInputM209675E = C66892f0.m209675E(interfaceC3048a2, 0);
                        AffiliatesAccountDashboardActivity affiliatesAccountDashboardActivity2 = affiliatesAccountDashboardActivity;
                        interfaceC3048a2.mo12197N(1729797275);
                        InterfaceC4101i1 interfaceC4101i1M258235a = C81550a.f337110a.m258235a(interfaceC3048a2, 6);
                        if (interfaceC4101i1M258235a == null) {
                            throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                        }
                        AbstractC4086d1 abstractC4086d1M258242e = C81552c.m258242e(Reflection.m123839c(AffiliateAccountDashboardViewModel.class), interfaceC4101i1M258235a, null, null, interfaceC4101i1M258235a instanceof InterfaceC4121o ? ((InterfaceC4121o) interfaceC4101i1M258235a).getDefaultViewModelCreationExtras() : AbstractC78835a.a.f323498b, interfaceC3048a2, 0, 0);
                        interfaceC3048a2.mo12221Z();
                        affiliatesAccountDashboardActivity2.setAffiliateDashBoardViewModel((AffiliateAccountDashboardViewModel) abstractC4086d1M258242e);
                        kotlin.Function0.m31514c(C76975c.m241308e(2053561949, true, new C895461(contextInputM209675E, affiliatesAccountDashboardActivity), interfaceC3048a2, 54), interfaceC3048a2, 6);
                        if (C3049b.m12463J()) {
                            C3049b.m12471R();
                        }
                    }
                }, interfaceC3048a, 54), interfaceC3048a, (C33416e.f126058c << 3) | 6);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }), 1, null);
    }

    public final void setAffiliateDashBoardViewModel(@NotNull AffiliateAccountDashboardViewModel affiliateAccountDashboardViewModel) {
        Intrinsics.checkNotNullParameter(affiliateAccountDashboardViewModel, "<set-?>");
        this.affiliateDashBoardViewModel = affiliateAccountDashboardViewModel;
    }

    public final void setAffiliateTokenSource(@NotNull AffiliateTokenSource affiliateTokenSource) {
        Intrinsics.checkNotNullParameter(affiliateTokenSource, "<set-?>");
        this.affiliateTokenSource = affiliateTokenSource;
    }
}
