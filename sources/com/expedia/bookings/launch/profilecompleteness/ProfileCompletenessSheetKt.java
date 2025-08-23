package com.expedia.bookings.launch.profilecompleteness;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import bj2.C6644u;
import bj2.ProfileCompletenessData;
import com.expedia.bookings.androidcommon.connectivity.NetworkConnectivity;
import com.expedia.bookings.launch.profilecompleteness.ProfileCompletenessSheetKt;
import com.expedia.bookings.sdui.dialog.OfflineDialogKt;
import com.expedia.bookings.utils.theme.AppThemeKt;
import com.expedia.profile.dashboard.UniversalProfileContextProvider;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import rz2.C66892f0;
import rz2.C66903q;
import tz2.InterfaceC74589u;

/* compiled from: ProfileCompletenessSheet.kt */
@kotlin.Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0004\u001aC\u0010\f\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bH\u0007¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lbj2/a0;", "data", "Lcom/expedia/bookings/launch/profilecompleteness/ProfileCompletenessDialogViewModel;", "profileCompletenessDialogViewModel", "Lcom/expedia/profile/dashboard/UniversalProfileContextProvider;", "upContextProvider", "Lcom/expedia/bookings/androidcommon/connectivity/NetworkConnectivity;", "networkConnectivity", "Lkotlin/Function1;", "", "", "onShowSnackBar", "ShowProfileCompletenessSheet", "(Lbj2/a0;Lcom/expedia/bookings/launch/profilecompleteness/ProfileCompletenessDialogViewModel;Lcom/expedia/profile/dashboard/UniversalProfileContextProvider;Lcom/expedia/bookings/androidcommon/connectivity/NetworkConnectivity;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "project_travelocityRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class ProfileCompletenessSheetKt {

    /* compiled from: ProfileCompletenessSheet.kt */
    @kotlin.Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expedia.bookings.launch.profilecompleteness.ProfileCompletenessSheetKt$ShowProfileCompletenessSheet$1 */
    public static final class C117891 implements Function2<InterfaceC3048a, Integer, Unit> {
        final /* synthetic */ ProfileCompletenessData $data;
        final /* synthetic */ InterfaceC53449i1<String> $message;
        final /* synthetic */ NetworkConnectivity $networkConnectivity;
        final /* synthetic */ Function1<String, Unit> $onShowSnackBar;
        final /* synthetic */ ProfileCompletenessDialogViewModel $profileCompletenessDialogViewModel;
        final /* synthetic */ InterfaceC53449i1<Boolean> $sheetEnabledState;
        final /* synthetic */ InterfaceC53449i1<Boolean> $showDialogState;
        final /* synthetic */ InterfaceC53449i1<Boolean> $successState;
        final /* synthetic */ UniversalProfileContextProvider $upContextProvider;

        /* compiled from: ProfileCompletenessSheet.kt */
        @kotlin.Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: com.expedia.bookings.launch.profilecompleteness.ProfileCompletenessSheetKt$ShowProfileCompletenessSheet$1$4, reason: invalid class name */
        public static final class AnonymousClass4 implements Function2<InterfaceC3048a, Integer, Unit> {
            final /* synthetic */ InterfaceC53449i1<Boolean> $showDialogState;

            public AnonymousClass4(InterfaceC53449i1<Boolean> interfaceC53449i1) {
                this.$showDialogState = interfaceC53449i1;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$1$lambda$0(InterfaceC53449i1 interfaceC53449i1) {
                interfaceC53449i1.setValue(Boolean.FALSE);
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
                    C3049b.m12472S(-1014058393, i14, -1, "com.expedia.bookings.launch.profilecompleteness.ShowProfileCompletenessSheet.<anonymous>.<anonymous> (ProfileCompletenessSheet.kt:72)");
                }
                interfaceC3048a.mo12271u(-298414779);
                final InterfaceC53449i1<Boolean> interfaceC53449i1 = this.$showDialogState;
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: com.expedia.bookings.launch.profilecompleteness.h
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ProfileCompletenessSheetKt.C117891.AnonymousClass4.invoke$lambda$1$lambda$0(interfaceC53449i1);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                OfflineDialogKt.OfflineDialog((Function0) objMo12199O, interfaceC3048a, 6);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public C117891(UniversalProfileContextProvider universalProfileContextProvider, ProfileCompletenessDialogViewModel profileCompletenessDialogViewModel, InterfaceC53449i1<Boolean> interfaceC53449i1, InterfaceC53449i1<Boolean> interfaceC53449i12, InterfaceC53449i1<String> interfaceC53449i13, ProfileCompletenessData profileCompletenessData, NetworkConnectivity networkConnectivity, Function1<? super String, Unit> function1, InterfaceC53449i1<Boolean> interfaceC53449i14) {
            this.$upContextProvider = universalProfileContextProvider;
            this.$profileCompletenessDialogViewModel = profileCompletenessDialogViewModel;
            this.$successState = interfaceC53449i1;
            this.$sheetEnabledState = interfaceC53449i12;
            this.$message = interfaceC53449i13;
            this.$data = profileCompletenessData;
            this.$networkConnectivity = networkConnectivity;
            this.$onShowSnackBar = function1;
            this.$showDialogState = interfaceC53449i14;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$3$lambda$2(final ProfileCompletenessDialogViewModel profileCompletenessDialogViewModel, NetworkConnectivity networkConnectivity, final InterfaceC53449i1 interfaceC53449i1, ProfileCompletenessMutationService profileCompletenessMutationService, ProfileCompletenessData profileCompletenessData, InterfaceC53449i1 interfaceC53449i12, final InterfaceC53449i1 interfaceC53449i13, final InterfaceC53449i1 interfaceC53449i14) {
            profileCompletenessDialogViewModel.trackPrimaryButtonClicked();
            if (networkConnectivity.hasInternetCapability()) {
                interfaceC53449i1.setValue(Boolean.FALSE);
                profileCompletenessMutationService.submitOperation(profileCompletenessData.getAccountTakeOverWidgetRequestInput(), new Function1() { // from class: com.expedia.bookings.launch.profilecompleteness.f
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ProfileCompletenessSheetKt.C117891.invoke$lambda$3$lambda$2$lambda$0(interfaceC53449i13, interfaceC53449i1, (String) obj);
                    }
                }, new Function1() { // from class: com.expedia.bookings.launch.profilecompleteness.g
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ProfileCompletenessSheetKt.C117891.invoke$lambda$3$lambda$2$lambda$1(interfaceC53449i14, interfaceC53449i13, interfaceC53449i1, profileCompletenessDialogViewModel, (String) obj);
                    }
                });
            } else {
                interfaceC53449i12.setValue(Boolean.TRUE);
            }
            return Unit.f159932a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$3$lambda$2$lambda$0(InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, String errorMessage) {
            Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
            interfaceC53449i1.setValue(errorMessage);
            interfaceC53449i12.setValue(Boolean.TRUE);
            return Unit.f159932a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$3$lambda$2$lambda$1(InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, InterfaceC53449i1 interfaceC53449i13, ProfileCompletenessDialogViewModel profileCompletenessDialogViewModel, String successMessage) {
            Intrinsics.checkNotNullParameter(successMessage, "successMessage");
            Boolean bool = Boolean.TRUE;
            interfaceC53449i1.setValue(bool);
            interfaceC53449i12.setValue(successMessage);
            interfaceC53449i13.setValue(bool);
            profileCompletenessDialogViewModel.setUserIsOptedIn();
            return Unit.f159932a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$5$lambda$4(ProfileCompletenessDialogViewModel profileCompletenessDialogViewModel) {
            profileCompletenessDialogViewModel.onDismissClicked();
            return Unit.f159932a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$7$lambda$6(ProfileCompletenessDialogViewModel profileCompletenessDialogViewModel) {
            profileCompletenessDialogViewModel.onPostponeButtonClicked();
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
                C3049b.m12472S(226306016, i14, -1, "com.expedia.bookings.launch.profilecompleteness.ShowProfileCompletenessSheet.<anonymous> (ProfileCompletenessSheet.kt:29)");
            }
            final ProfileCompletenessMutationService profileCompletenessMutationService = new ProfileCompletenessMutationService(C66892f0.m209696u(interfaceC3048a, 0), C66892f0.m209675E(interfaceC3048a, 0), this.$upContextProvider, (InterfaceC74589u) interfaceC3048a.mo12231e(C66903q.m209721T()), this.$profileCompletenessDialogViewModel);
            interfaceC3048a.mo12271u(1124315974);
            if (this.$successState.getValue().booleanValue()) {
                this.$onShowSnackBar.invoke(this.$message.getValue());
            } else {
                boolean zBooleanValue = this.$sheetEnabledState.getValue().booleanValue();
                String value = this.$message.getValue();
                ProfileCompletenessData profileCompletenessData = this.$data;
                interfaceC3048a.mo12271u(1124319713);
                boolean zMo12268t = interfaceC3048a.mo12268t(this.$profileCompletenessDialogViewModel) | interfaceC3048a.mo12203Q(this.$networkConnectivity) | interfaceC3048a.mo12203Q(profileCompletenessMutationService) | interfaceC3048a.mo12203Q(this.$data);
                final ProfileCompletenessDialogViewModel profileCompletenessDialogViewModel = this.$profileCompletenessDialogViewModel;
                final NetworkConnectivity networkConnectivity = this.$networkConnectivity;
                final InterfaceC53449i1<Boolean> interfaceC53449i1 = this.$sheetEnabledState;
                final ProfileCompletenessData profileCompletenessData2 = this.$data;
                final InterfaceC53449i1<Boolean> interfaceC53449i12 = this.$showDialogState;
                final InterfaceC53449i1<String> interfaceC53449i13 = this.$message;
                final InterfaceC53449i1<Boolean> interfaceC53449i14 = this.$successState;
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    Object obj = new Function0() { // from class: com.expedia.bookings.launch.profilecompleteness.c
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ProfileCompletenessSheetKt.C117891.invoke$lambda$3$lambda$2(profileCompletenessDialogViewModel, networkConnectivity, interfaceC53449i1, profileCompletenessMutationService, profileCompletenessData2, interfaceC53449i12, interfaceC53449i13, interfaceC53449i14);
                        }
                    };
                    interfaceC3048a.mo12187I(obj);
                    objMo12199O = obj;
                }
                Function0 function0 = (Function0) objMo12199O;
                interfaceC3048a.mo12262r();
                interfaceC3048a.mo12271u(1124356766);
                boolean zMo12268t2 = interfaceC3048a.mo12268t(this.$profileCompletenessDialogViewModel);
                final ProfileCompletenessDialogViewModel profileCompletenessDialogViewModel2 = this.$profileCompletenessDialogViewModel;
                Object objMo12199O2 = interfaceC3048a.mo12199O();
                if (zMo12268t2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function0() { // from class: com.expedia.bookings.launch.profilecompleteness.d
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ProfileCompletenessSheetKt.C117891.invoke$lambda$5$lambda$4(profileCompletenessDialogViewModel2);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O2);
                }
                Function0 function02 = (Function0) objMo12199O2;
                interfaceC3048a.mo12262r();
                interfaceC3048a.mo12271u(1124353605);
                boolean zMo12268t3 = interfaceC3048a.mo12268t(this.$profileCompletenessDialogViewModel);
                final ProfileCompletenessDialogViewModel profileCompletenessDialogViewModel3 = this.$profileCompletenessDialogViewModel;
                Object objMo12199O3 = interfaceC3048a.mo12199O();
                if (zMo12268t3 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O3 = new Function0() { // from class: com.expedia.bookings.launch.profilecompleteness.e
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ProfileCompletenessSheetKt.C117891.invoke$lambda$7$lambda$6(profileCompletenessDialogViewModel3);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O3);
                }
                interfaceC3048a.mo12262r();
                C6644u.m28806x(profileCompletenessData, zBooleanValue, function0, function02, (Function0) objMo12199O3, value, interfaceC3048a, ProfileCompletenessData.f34789g, 0);
            }
            interfaceC3048a.mo12262r();
            if (this.$showDialogState.getValue().booleanValue()) {
                AppThemeKt.AppTheme(C76975c.m241308e(-1014058393, true, new AnonymousClass4(this.$showDialogState), interfaceC3048a, 54), interfaceC3048a, 6);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    public static final void ShowProfileCompletenessSheet(@NotNull final ProfileCompletenessData data, @NotNull final ProfileCompletenessDialogViewModel profileCompletenessDialogViewModel, @NotNull final UniversalProfileContextProvider upContextProvider, @NotNull final NetworkConnectivity networkConnectivity, @NotNull final Function1<? super String, Unit> onShowSnackBar, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(profileCompletenessDialogViewModel, "profileCompletenessDialogViewModel");
        Intrinsics.checkNotNullParameter(upContextProvider, "upContextProvider");
        Intrinsics.checkNotNullParameter(networkConnectivity, "networkConnectivity");
        Intrinsics.checkNotNullParameter(onShowSnackBar, "onShowSnackBar");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(335735878);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(data) : interfaceC3048aMo12172C.mo12203Q(data) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(profileCompletenessDialogViewModel) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(upContextProvider) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(networkConnectivity) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onShowSnackBar) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i15 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(335735878, i15, -1, "com.expedia.bookings.launch.profilecompleteness.ShowProfileCompletenessSheet (ProfileCompletenessSheet.kt:23)");
            }
            interfaceC3048aMo12172C.mo12271u(-852442521);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.TRUE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-852440696);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            InterfaceC53449i1 interfaceC53449i12 = (InterfaceC53449i1) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-852439003);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = C53513x2.m167685f("", null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            InterfaceC53449i1 interfaceC53449i13 = (InterfaceC53449i1) objMo12199O3;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-852437144);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O4 == companion.m12453a()) {
                objMo12199O4 = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            interfaceC3048aMo12172C.mo12262r();
            kotlin.Function0.m31516e(C76975c.m241308e(226306016, true, new C117891(upContextProvider, profileCompletenessDialogViewModel, interfaceC53449i12, interfaceC53449i1, interfaceC53449i13, data, networkConnectivity, onShowSnackBar, (InterfaceC53449i1) objMo12199O4), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.bookings.launch.profilecompleteness.b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ProfileCompletenessSheetKt.ShowProfileCompletenessSheet$lambda$4(data, profileCompletenessDialogViewModel, upContextProvider, networkConnectivity, onShowSnackBar, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ShowProfileCompletenessSheet$lambda$4(ProfileCompletenessData profileCompletenessData, ProfileCompletenessDialogViewModel profileCompletenessDialogViewModel, UniversalProfileContextProvider universalProfileContextProvider, NetworkConnectivity networkConnectivity, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        ShowProfileCompletenessSheet(profileCompletenessData, profileCompletenessDialogViewModel, universalProfileContextProvider, networkConnectivity, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
