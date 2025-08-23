package com.expedia.bookings.affiliate;

import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.InterfaceC4096h;
import androidx.view.InterfaceC4149x;
import com.expedia.bookings.androidcommon.utils.AffiliateTokenSource;
import com.expedia.bookings.utils.navigation.NavUtils;
import com.expedia.bookings.utils.theme.AppThemeKt;
import com.p063eg.shareduicomponents.affiliate.C9028a;
import hz2.C33416e;
import kotlin.C36723b4;
import kotlin.C36765ea;
import kotlin.C36771f4;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.AffiliatesClientContextInput;
import md0.ContextInput;
import org.jetbrains.annotations.NotNull;
import p163d.C21021e;
import p658v0.C76975c;
import rz2.C66892f0;
import xv3.C84060e1;
import xv3.C84086k;
import xv3.C84107p0;
import xv3.InterfaceC84046b2;

/* compiled from: AffiliateActivity.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\f\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\f\u0010\u0003J\r\u0010\r\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\u0003R+\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R+\u0010\u001d\u001a\u00020\u00172\u0006\u0010\u000f\u001a\u00020\u00178F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0018\u0010\u0011\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\"\u0010\u001f\u001a\u00020\u001e8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\"\u0010&\u001a\u00020%8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\u001d\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00060,8\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\u001d\u00101\u001a\b\u0012\u0004\u0012\u00020\u00060,8\u0006¢\u0006\f\n\u0004\b1\u0010.\u001a\u0004\b2\u00100¨\u00064²\u0006\u000e\u00103\u001a\u00020\u000e8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lcom/expedia/bookings/affiliate/AffiliateActivity;", "Lcom/expedia/bookings/androidcommon/ui/AbstractAppCompatActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "ShowPointOfSale", "(Landroidx/compose/runtime/a;I)V", "AccountConnect", "onStart", "updateAffiliateTokenOnSuccessfulAccountLink", "", "<set-?>", "refreshState$delegate", "Ln0/i1;", "getRefreshState", "()I", "setRefreshState", "(I)V", "refreshState", "", "accountConnectCalled$delegate", "getAccountConnectCalled", "()Z", "setAccountConnectCalled", "(Z)V", "accountConnectCalled", "Lcom/expedia/bookings/androidcommon/utils/AffiliateTokenSource;", "affiliateTokenSource", "Lcom/expedia/bookings/androidcommon/utils/AffiliateTokenSource;", "getAffiliateTokenSource", "()Lcom/expedia/bookings/androidcommon/utils/AffiliateTokenSource;", "setAffiliateTokenSource", "(Lcom/expedia/bookings/androidcommon/utils/AffiliateTokenSource;)V", "Ljj1/b4;", "affiliateViewModel", "Ljj1/b4;", "getAffiliateViewModel", "()Ljj1/b4;", "setAffiliateViewModel", "(Ljj1/b4;)V", "Lkotlin/Function0;", "onCancel", "Lkotlin/jvm/functions/Function0;", "getOnCancel", "()Lkotlin/jvm/functions/Function0;", "onGoToSetting", "getOnGoToSetting", "refresh", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class AffiliateActivity extends Hilt_AffiliateActivity {
    public static final int $stable = 8;
    public AffiliateTokenSource affiliateTokenSource;
    public C36723b4 affiliateViewModel;

    /* renamed from: refreshState$delegate, reason: from kotlin metadata */
    @NotNull
    private final InterfaceC53449i1 refreshState = C53513x2.m167685f(1, null, 2, null);

    /* renamed from: accountConnectCalled$delegate, reason: from kotlin metadata */
    @NotNull
    private final InterfaceC53449i1 accountConnectCalled = C53513x2.m167685f(Boolean.FALSE, null, 2, null);

    @NotNull
    private final Function0<Unit> onCancel = new Function0() { // from class: com.expedia.bookings.affiliate.a
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return AffiliateActivity.onCancel$lambda$1(this.f47337d);
        }
    };

    @NotNull
    private final Function0<Unit> onGoToSetting = new Function0() { // from class: com.expedia.bookings.affiliate.b
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return AffiliateActivity.onGoToSetting$lambda$2(this.f47342d);
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AccountConnect$lambda$10$lambda$9(AffiliateActivity affiliateActivity) {
        AffiliateUtils.INSTANCE.showAccountCreation(affiliateActivity);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AccountConnect$lambda$11(AffiliateActivity affiliateActivity, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        affiliateActivity.AccountConnect(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void AccountConnect$lambda$5(InterfaceC53449i1<Integer> interfaceC53449i1, int i14) {
        interfaceC53449i1.setValue(Integer.valueOf(i14));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AccountConnect$lambda$8$lambda$7(AffiliateActivity affiliateActivity) {
        affiliateActivity.finish();
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ShowPointOfSale$lambda$0(AffiliateActivity affiliateActivity, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        affiliateActivity.ShowPointOfSale(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCancel$lambda$1(AffiliateActivity affiliateActivity) {
        affiliateActivity.finish();
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onGoToSetting$lambda$2(AffiliateActivity affiliateActivity) {
        NavUtils.startActivityForAccount(affiliateActivity, true);
        return Unit.f159932a;
    }

    public final void AccountConnect(InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1055747237);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(this) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1055747237, i15, -1, "com.expedia.bookings.affiliate.AffiliateActivity.AccountConnect (AffiliateActivity.kt:55)");
            }
            interfaceC3048aMo12172C.mo12271u(-1620787857);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(1, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            C36771f4 c36771f4 = C36771f4.f141304a;
            c36771f4.m110182m(C66892f0.m209675E(interfaceC3048aMo12172C, 0));
            Integer numValueOf = Integer.valueOf(getRefreshState());
            interfaceC3048aMo12172C.mo12271u(-1620782773);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(this);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new AffiliateActivity$AccountConnect$1$1(this, interfaceC53449i1, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(numValueOf, (Function2) objMo12199O2, interfaceC3048aMo12172C, 0);
            AffiliatesClientContextInput affiliatesClientContextInputM110173d = c36771f4.m110173d();
            ContextInput contextInputM209675E = C66892f0.m209675E(interfaceC3048aMo12172C, 0);
            C36723b4 affiliateViewModel = getAffiliateViewModel();
            interfaceC3048aMo12172C.mo12271u(-1620777883);
            boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(this);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new Function0() { // from class: com.expedia.bookings.affiliate.d
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return AffiliateActivity.AccountConnect$lambda$8$lambda$7(this.f47345d);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            Function0 function0 = (Function0) objMo12199O3;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-1620775786);
            boolean zMo12203Q3 = interfaceC3048aMo12172C.mo12203Q(this);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q3 || objMo12199O4 == companion.m12453a()) {
                objMo12199O4 = new Function0() { // from class: com.expedia.bookings.affiliate.e
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return AffiliateActivity.AccountConnect$lambda$10$lambda$9(this.f47346d);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            interfaceC3048aMo12172C.mo12262r();
            C36765ea.m110167b(contextInputM209675E, affiliatesClientContextInputM110173d, null, null, null, false, null, null, null, function0, (Function0) objMo12199O4, affiliateViewModel, interfaceC3048aMo12172C, 0, C36723b4.f141033C << 3, 508);
            setAccountConnectCalled(true);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.bookings.affiliate.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AffiliateActivity.AccountConnect$lambda$11(this.f47347d, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public final void ShowPointOfSale(InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-2034148083);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(this) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2034148083, i15, -1, "com.expedia.bookings.affiliate.AffiliateActivity.ShowPointOfSale (AffiliateActivity.kt:51)");
            }
            C9028a.m35708e(this.onCancel, this.onGoToSetting, interfaceC3048aMo12172C, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.bookings.affiliate.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AffiliateActivity.ShowPointOfSale$lambda$0(this.f47343d, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean getAccountConnectCalled() {
        return ((Boolean) this.accountConnectCalled.getValue()).booleanValue();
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
    public final C36723b4 getAffiliateViewModel() {
        C36723b4 c36723b4 = this.affiliateViewModel;
        if (c36723b4 != null) {
            return c36723b4;
        }
        Intrinsics.m123828w("affiliateViewModel");
        return null;
    }

    @NotNull
    public final Function0<Unit> getOnCancel() {
        return this.onCancel;
    }

    @NotNull
    public final Function0<Unit> getOnGoToSetting() {
        return this.onGoToSetting;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int getRefreshState() {
        return ((Number) this.refreshState.getValue()).intValue();
    }

    @Override // com.expedia.bookings.affiliate.Hilt_AffiliateActivity, com.expedia.bookings.androidcommon.p071ui.AbstractAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        C21021e.m61612b(this, null, C76975c.m241306c(-96734194, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.affiliate.AffiliateActivity.onCreate.1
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
                    C3049b.m12472S(-96734194, i14, -1, "com.expedia.bookings.affiliate.AffiliateActivity.onCreate.<anonymous> (AffiliateActivity.kt:42)");
                }
                C33416e c33416e = C33416e.f126056a;
                final AffiliateActivity affiliateActivity = AffiliateActivity.this;
                c33416e.m99020b(C76975c.m241308e(-2025934490, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.affiliate.AffiliateActivity.onCreate.1.1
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
                            C3049b.m12472S(-2025934490, i15, -1, "com.expedia.bookings.affiliate.AffiliateActivity.onCreate.<anonymous>.<anonymous> (AffiliateActivity.kt:43)");
                        }
                        final AffiliateActivity affiliateActivity2 = affiliateActivity;
                        AppThemeKt.AppTheme(C76975c.m241308e(360283035, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.affiliate.AffiliateActivity.onCreate.1.1.1
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a3, Integer num) throws Resources.NotFoundException {
                                invoke(interfaceC3048a3, num.intValue());
                                return Unit.f159932a;
                            }

                            public final void invoke(InterfaceC3048a interfaceC3048a3, int i16) throws Resources.NotFoundException {
                                Bundle extras;
                                if ((i16 & 3) == 2 && interfaceC3048a3.mo12229d()) {
                                    interfaceC3048a3.mo12256p();
                                    return;
                                }
                                if (C3049b.m12463J()) {
                                    C3049b.m12472S(360283035, i16, -1, "com.expedia.bookings.affiliate.AffiliateActivity.onCreate.<anonymous>.<anonymous>.<anonymous> (AffiliateActivity.kt:44)");
                                }
                                Intent intent = affiliateActivity2.getIntent();
                                if (intent == null || (extras = intent.getExtras()) == null || !extras.getBoolean(AffiliateConstantKt.POINT_OF_SALE_ERROR_VIEW)) {
                                    interfaceC3048a3.mo12271u(-1657287912);
                                    affiliateActivity2.AccountConnect(interfaceC3048a3, 0);
                                    affiliateActivity2.updateAffiliateTokenOnSuccessfulAccountLink();
                                    interfaceC3048a3.mo12262r();
                                } else {
                                    interfaceC3048a3.mo12271u(-1657359863);
                                    affiliateActivity2.ShowPointOfSale(interfaceC3048a3, 0);
                                    interfaceC3048a3.mo12262r();
                                }
                                if (C3049b.m12463J()) {
                                    C3049b.m12471R();
                                }
                            }
                        }, interfaceC3048a2, 54), interfaceC3048a2, 6);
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

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        setRefreshState(getRefreshState() + 1);
    }

    public final void setAccountConnectCalled(boolean z14) {
        this.accountConnectCalled.setValue(Boolean.valueOf(z14));
    }

    public final void setAffiliateTokenSource(@NotNull AffiliateTokenSource affiliateTokenSource) {
        Intrinsics.checkNotNullParameter(affiliateTokenSource, "<set-?>");
        this.affiliateTokenSource = affiliateTokenSource;
    }

    public final void setAffiliateViewModel(@NotNull C36723b4 c36723b4) {
        Intrinsics.checkNotNullParameter(c36723b4, "<set-?>");
        this.affiliateViewModel = c36723b4;
    }

    public final void setRefreshState(int i14) {
        this.refreshState.setValue(Integer.valueOf(i14));
    }

    public final void updateAffiliateTokenOnSuccessfulAccountLink() {
        final InterfaceC84046b2 interfaceC84046b2M264625d = C84086k.m264625d(C84107p0.m264714a(C84060e1.m264496c()), null, null, new C9974xd8b8e7f7(this, null), 3, null);
        getLifecycle().mo18743a(new InterfaceC4096h() { // from class: com.expedia.bookings.affiliate.AffiliateActivity.updateAffiliateTokenOnSuccessfulAccountLink.1
            @Override // androidx.view.InterfaceC4096h
            public /* bridge */ /* synthetic */ void onCreate(@NotNull InterfaceC4149x interfaceC4149x) {
                super.onCreate(interfaceC4149x);
            }

            @Override // androidx.view.InterfaceC4096h
            public void onDestroy(InterfaceC4149x owner) {
                Intrinsics.checkNotNullParameter(owner, "owner");
                super.onDestroy(owner);
                InterfaceC84046b2.a.m264439a(interfaceC84046b2M264625d, null, 1, null);
            }

            @Override // androidx.view.InterfaceC4096h
            public /* bridge */ /* synthetic */ void onPause(@NotNull InterfaceC4149x interfaceC4149x) {
                super.onPause(interfaceC4149x);
            }

            @Override // androidx.view.InterfaceC4096h
            public /* bridge */ /* synthetic */ void onResume(@NotNull InterfaceC4149x interfaceC4149x) {
                super.onResume(interfaceC4149x);
            }

            @Override // androidx.view.InterfaceC4096h
            public /* bridge */ /* synthetic */ void onStart(@NotNull InterfaceC4149x interfaceC4149x) {
                super.onStart(interfaceC4149x);
            }

            @Override // androidx.view.InterfaceC4096h
            public /* bridge */ /* synthetic */ void onStop(@NotNull InterfaceC4149x interfaceC4149x) {
                super.onStop(interfaceC4149x);
            }
        });
    }
}
