package com.expedia.bookings.launch.referral.landing;

import android.os.Bundle;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.fragment.app.FragmentActivity;
import com.expedia.bookings.androidcommon.viewmodel.ViewModelFactory;
import com.expedia.bookings.utils.theme.AppThemeKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p163d.C21021e;
import p658v0.C76975c;
import xt3.InterfaceC83974a;

/* compiled from: LandingFriendActivity.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bR\"\u0010\n\u001a\u00020\t8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR(\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\"\u0010\u0018\u001a\u00020\u00118\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, m122960d2 = {"Lcom/expedia/bookings/launch/referral/landing/LandingFriendActivity;", "Lcom/expedia/bookings/androidcommon/ui/AbstractAppCompatActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Lcom/expedia/bookings/androidcommon/viewmodel/ViewModelFactory;", "viewModelFactory", "Lcom/expedia/bookings/androidcommon/viewmodel/ViewModelFactory;", "getViewModelFactory", "()Lcom/expedia/bookings/androidcommon/viewmodel/ViewModelFactory;", "setViewModelFactory", "(Lcom/expedia/bookings/androidcommon/viewmodel/ViewModelFactory;)V", "Lxt3/a;", "Lcom/expedia/bookings/launch/referral/landing/LandingFriendViewModel;", "landingFriendViewModelProvider", "Lxt3/a;", "getLandingFriendViewModelProvider", "()Lxt3/a;", "setLandingFriendViewModelProvider", "(Lxt3/a;)V", "landingFriendActivityViewModel", "Lcom/expedia/bookings/launch/referral/landing/LandingFriendViewModel;", "getLandingFriendActivityViewModel", "()Lcom/expedia/bookings/launch/referral/landing/LandingFriendViewModel;", "setLandingFriendActivityViewModel", "(Lcom/expedia/bookings/launch/referral/landing/LandingFriendViewModel;)V", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class LandingFriendActivity extends Hilt_LandingFriendActivity {
    public static final int $stable = 8;
    public LandingFriendViewModel landingFriendActivityViewModel;
    public InterfaceC83974a<LandingFriendViewModel> landingFriendViewModelProvider;
    public ViewModelFactory viewModelFactory;

    @NotNull
    public final LandingFriendViewModel getLandingFriendActivityViewModel() {
        LandingFriendViewModel landingFriendViewModel = this.landingFriendActivityViewModel;
        if (landingFriendViewModel != null) {
            return landingFriendViewModel;
        }
        Intrinsics.m123828w("landingFriendActivityViewModel");
        return null;
    }

    @NotNull
    public final InterfaceC83974a<LandingFriendViewModel> getLandingFriendViewModelProvider() {
        InterfaceC83974a<LandingFriendViewModel> interfaceC83974a = this.landingFriendViewModelProvider;
        if (interfaceC83974a != null) {
            return interfaceC83974a;
        }
        Intrinsics.m123828w("landingFriendViewModelProvider");
        return null;
    }

    @NotNull
    public final ViewModelFactory getViewModelFactory() {
        ViewModelFactory viewModelFactory = this.viewModelFactory;
        if (viewModelFactory != null) {
            return viewModelFactory;
        }
        Intrinsics.m123828w("viewModelFactory");
        return null;
    }

    @Override // com.expedia.bookings.launch.referral.landing.Hilt_LandingFriendActivity, com.expedia.bookings.androidcommon.p071ui.AbstractAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setLandingFriendActivityViewModel((LandingFriendViewModel) getViewModelFactory().newViewModel((FragmentActivity) this, (InterfaceC83974a) getLandingFriendViewModelProvider()));
        C21021e.m61612b(this, null, C76975c.m241306c(-1813313582, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.launch.referral.landing.LandingFriendActivity.onCreate.1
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
                    C3049b.m12472S(-1813313582, i14, -1, "com.expedia.bookings.launch.referral.landing.LandingFriendActivity.onCreate.<anonymous> (LandingFriendActivity.kt:29)");
                }
                final LandingFriendActivity landingFriendActivity = LandingFriendActivity.this;
                AppThemeKt.AppTheme(C76975c.m241308e(-556806777, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.launch.referral.landing.LandingFriendActivity.onCreate.1.1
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
                            C3049b.m12472S(-556806777, i15, -1, "com.expedia.bookings.launch.referral.landing.LandingFriendActivity.onCreate.<anonymous>.<anonymous> (LandingFriendActivity.kt:30)");
                        }
                        LandingFriendPageComposableKt.LandingFriendPageComposable(landingFriendActivity.getLandingFriendActivityViewModel(), interfaceC3048a2, 0);
                        if (C3049b.m12463J()) {
                            C3049b.m12471R();
                        }
                    }
                }, interfaceC3048a, 54), interfaceC3048a, 6);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }), 1, null);
    }

    public final void setLandingFriendActivityViewModel(@NotNull LandingFriendViewModel landingFriendViewModel) {
        Intrinsics.checkNotNullParameter(landingFriendViewModel, "<set-?>");
        this.landingFriendActivityViewModel = landingFriendViewModel;
    }

    public final void setLandingFriendViewModelProvider(@NotNull InterfaceC83974a<LandingFriendViewModel> interfaceC83974a) {
        Intrinsics.checkNotNullParameter(interfaceC83974a, "<set-?>");
        this.landingFriendViewModelProvider = interfaceC83974a;
    }

    public final void setViewModelFactory(@NotNull ViewModelFactory viewModelFactory) {
        Intrinsics.checkNotNullParameter(viewModelFactory, "<set-?>");
        this.viewModelFactory = viewModelFactory;
    }
}
