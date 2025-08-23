package com.expedia.bookings.launch;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import bj2.ProfileCompletenessData;
import com.expedia.bookings.androidcommon.connectivity.NetworkConnectivity;
import com.expedia.bookings.androidcommon.snackbar.SnackbarViewModel;
import com.expedia.bookings.launch.profilecompleteness.ProfileCompletenessDialogViewModel;
import com.expedia.bookings.launch.profilecompleteness.ProfileCompletenessSheetKt;
import com.expedia.profile.dashboard.UniversalProfileContextProvider;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PhoneLaunchActivity.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class PhoneLaunchActivity$showProfileCompletenessDialog$1$1$1$1 implements Function2<InterfaceC3048a, Integer, Unit> {
    final /* synthetic */ ProfileCompletenessData $data;
    final /* synthetic */ PhoneLaunchActivity this$0;

    public PhoneLaunchActivity$showProfileCompletenessDialog$1$1$1$1(ProfileCompletenessData profileCompletenessData, PhoneLaunchActivity phoneLaunchActivity) {
        this.$data = profileCompletenessData;
        this.this$0 = phoneLaunchActivity;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(PhoneLaunchActivity phoneLaunchActivity, String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        phoneLaunchActivity.showSnackbar(new SnackbarViewModel(message, null, 0, null, null, null, 62, null));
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
            C3049b.m12472S(879838960, i14, -1, "com.expedia.bookings.launch.PhoneLaunchActivity.showProfileCompletenessDialog.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PhoneLaunchActivity.kt:875)");
        }
        ProfileCompletenessData profileCompletenessData = this.$data;
        ProfileCompletenessDialogViewModel profileCompletenessDialogViewModel = this.this$0.getProfileCompletenessDialogViewModel();
        UniversalProfileContextProvider upContextProvider = this.this$0.getUpContextProvider();
        NetworkConnectivity networkConnectivity = this.this$0.getNetworkConnectivity();
        interfaceC3048a.mo12271u(-1172195385);
        boolean zMo12203Q = interfaceC3048a.mo12203Q(this.this$0);
        final PhoneLaunchActivity phoneLaunchActivity = this.this$0;
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new Function1() { // from class: com.expedia.bookings.launch.r
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return PhoneLaunchActivity$showProfileCompletenessDialog$1$1$1$1.invoke$lambda$1$lambda$0(phoneLaunchActivity, (String) obj);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O);
        }
        interfaceC3048a.mo12262r();
        ProfileCompletenessSheetKt.ShowProfileCompletenessSheet(profileCompletenessData, profileCompletenessDialogViewModel, upContextProvider, networkConnectivity, (Function1) objMo12199O, interfaceC3048a, ProfileCompletenessData.f34789g);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
    }
}
