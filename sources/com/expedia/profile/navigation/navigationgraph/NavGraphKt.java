package com.expedia.profile.navigation.navigationgraph;

import android.os.Bundle;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import bw1.C7149w;
import bw1.InterfaceC7128b;
import com.expedia.profile.common.SignInComponentActionHandlerImpl;
import com.expedia.profile.communicationpref.CommunicationPrefActionHandlerImpl;
import com.expedia.profile.dashboard.UniversalProfileContextProvider;
import com.expedia.profile.fragment.CommunicationPrefViewModel;
import com.expedia.profile.navigation.navigationgraph.Screen;
import com.google.android.libraries.places.api.model.PlaceTypes;
import cw1.C20823o0;
import ew1.C25866p;
import kotlin.AbstractC33731g0;
import kotlin.C33721b0;
import kotlin.C33727e0;
import kotlin.C33730g;
import kotlin.C33742m;
import kotlin.C33744n;
import kotlin.C33756y;
import kotlin.C53512x1;
import kotlin.Function0;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.ey4;
import md0.wt4;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p338j7.C36207i;
import p338j7.C36209k;
import p658v0.C76975c;

/* compiled from: NavGraph.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0004\u001a?\u0010\r\u001a\u00020\f2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0001¢\u0006\u0004\b\r\u0010\u000e\u001a3\u0010\u0010\u001a\u00020\f*\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0010\u0010\u0011\u001a+\u0010\u0012\u001a\u00020\f*\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0012\u0010\u0013\u001a+\u0010\u0014\u001a\u00020\f*\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u001b\u0010\u0018\u001a\u00020\f*\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u0016H\u0000¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Li7/b0;", "navController", "Lcom/expedia/profile/communicationpref/CommunicationPrefActionHandlerImpl;", "actionHandler", "Lcom/expedia/profile/dashboard/UniversalProfileContextProvider;", "upContextProvider", "Lbw1/b;", "brandPreferencesActionHandler", "Lcom/expedia/profile/fragment/CommunicationPrefViewModel;", "communicationPrefViewModel", "Lcom/expedia/profile/common/SignInComponentActionHandlerImpl;", "signInActionHandler", "", "ProfileNavGraph", "(Li7/b0;Lcom/expedia/profile/communicationpref/CommunicationPrefActionHandlerImpl;Lcom/expedia/profile/dashboard/UniversalProfileContextProvider;Lbw1/b;Lcom/expedia/profile/fragment/CommunicationPrefViewModel;Lcom/expedia/profile/common/SignInComponentActionHandlerImpl;Landroidx/compose/runtime/a;I)V", "Li7/y;", "brandsListScreen", "(Li7/y;Lcom/expedia/profile/communicationpref/CommunicationPrefActionHandlerImpl;Lcom/expedia/profile/fragment/CommunicationPrefViewModel;Lcom/expedia/profile/dashboard/UniversalProfileContextProvider;Lcom/expedia/profile/common/SignInComponentActionHandlerImpl;)V", "openBrandChannels", "(Li7/y;Lbw1/b;Lcom/expedia/profile/fragment/CommunicationPrefViewModel;Lcom/expedia/profile/dashboard/UniversalProfileContextProvider;)V", "openCategoryForm", "(Li7/y;Lcom/expedia/profile/communicationpref/CommunicationPrefActionHandlerImpl;Lcom/expedia/profile/fragment/CommunicationPrefViewModel;Lcom/expedia/profile/dashboard/UniversalProfileContextProvider;)V", "", PlaceTypes.ROUTE, "navigateToRoute", "(Li7/b0;Ljava/lang/String;)V", "profile_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class NavGraphKt {
    public static final void ProfileNavGraph(@NotNull final C33721b0 navController, @NotNull final CommunicationPrefActionHandlerImpl actionHandler, @NotNull final UniversalProfileContextProvider upContextProvider, @NotNull final InterfaceC7128b brandPreferencesActionHandler, @NotNull final CommunicationPrefViewModel communicationPrefViewModel, @NotNull final SignInComponentActionHandlerImpl signInActionHandler, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(navController, "navController");
        Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
        Intrinsics.checkNotNullParameter(upContextProvider, "upContextProvider");
        Intrinsics.checkNotNullParameter(brandPreferencesActionHandler, "brandPreferencesActionHandler");
        Intrinsics.checkNotNullParameter(communicationPrefViewModel, "communicationPrefViewModel");
        Intrinsics.checkNotNullParameter(signInActionHandler, "signInActionHandler");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1465617570);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(navController) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(actionHandler) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= (i14 & 512) == 0 ? interfaceC3048aMo12172C.mo12268t(upContextProvider) : interfaceC3048aMo12172C.mo12203Q(upContextProvider) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(brandPreferencesActionHandler) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(communicationPrefViewModel) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(signInActionHandler) ? 131072 : 65536;
        }
        if ((74899 & i15) == 74898 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1465617570, i15, -1, "com.expedia.profile.navigation.navigationgraph.ProfileNavGraph (NavGraph.kt:30)");
            }
            String route = Screen.BrandsLists.INSTANCE.getRoute();
            interfaceC3048aMo12172C.mo12271u(27805466);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(actionHandler) | interfaceC3048aMo12172C.mo12203Q(communicationPrefViewModel) | ((i15 & 896) == 256 || ((i15 & 512) != 0 && interfaceC3048aMo12172C.mo12203Q(upContextProvider))) | interfaceC3048aMo12172C.mo12203Q(signInActionHandler) | interfaceC3048aMo12172C.mo12203Q(brandPreferencesActionHandler);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                Function1 function1 = new Function1() { // from class: com.expedia.profile.navigation.navigationgraph.e
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return NavGraphKt.ProfileNavGraph$lambda$1$lambda$0(actionHandler, communicationPrefViewModel, upContextProvider, signInActionHandler, brandPreferencesActionHandler, (C33756y) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(function1);
                objMo12199O = function1;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C36209k.m108300b(navController, route, null, null, (Function1) objMo12199O, interfaceC3048a2, i15 & 14, 12);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.profile.navigation.navigationgraph.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return NavGraphKt.ProfileNavGraph$lambda$2(navController, actionHandler, upContextProvider, brandPreferencesActionHandler, communicationPrefViewModel, signInActionHandler, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProfileNavGraph$lambda$1$lambda$0(CommunicationPrefActionHandlerImpl communicationPrefActionHandlerImpl, CommunicationPrefViewModel communicationPrefViewModel, UniversalProfileContextProvider universalProfileContextProvider, SignInComponentActionHandlerImpl signInComponentActionHandlerImpl, InterfaceC7128b interfaceC7128b, C33756y NavHost) {
        Intrinsics.checkNotNullParameter(NavHost, "$this$NavHost");
        brandsListScreen(NavHost, communicationPrefActionHandlerImpl, communicationPrefViewModel, universalProfileContextProvider, signInComponentActionHandlerImpl);
        openBrandChannels(NavHost, interfaceC7128b, communicationPrefViewModel, universalProfileContextProvider);
        openCategoryForm(NavHost, communicationPrefActionHandlerImpl, communicationPrefViewModel, universalProfileContextProvider);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProfileNavGraph$lambda$2(C33721b0 c33721b0, CommunicationPrefActionHandlerImpl communicationPrefActionHandlerImpl, UniversalProfileContextProvider universalProfileContextProvider, InterfaceC7128b interfaceC7128b, CommunicationPrefViewModel communicationPrefViewModel, SignInComponentActionHandlerImpl signInComponentActionHandlerImpl, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        ProfileNavGraph(c33721b0, communicationPrefActionHandlerImpl, universalProfileContextProvider, interfaceC7128b, communicationPrefViewModel, signInComponentActionHandlerImpl, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    private static final void brandsListScreen(C33756y c33756y, final CommunicationPrefActionHandlerImpl communicationPrefActionHandlerImpl, final CommunicationPrefViewModel communicationPrefViewModel, final UniversalProfileContextProvider universalProfileContextProvider, final SignInComponentActionHandlerImpl signInComponentActionHandlerImpl) {
        C36207i.m108290b(c33756y, Screen.BrandsLists.INSTANCE.getRoute(), null, null, C76975c.m241306c(1602719427, true, new Function3<C33744n, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.profile.navigation.navigationgraph.NavGraphKt.brandsListScreen.1
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(C33744n c33744n, InterfaceC3048a interfaceC3048a, Integer num) {
                invoke(c33744n, interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(C33744n it, InterfaceC3048a interfaceC3048a, int i14) {
                Intrinsics.checkNotNullParameter(it, "it");
                if (C3049b.m12463J()) {
                    C3049b.m12472S(1602719427, i14, -1, "com.expedia.profile.navigation.navigationgraph.brandsListScreen.<anonymous> (NavGraph.kt:62)");
                }
                final CommunicationPrefViewModel communicationPrefViewModel2 = communicationPrefViewModel;
                final UniversalProfileContextProvider universalProfileContextProvider2 = universalProfileContextProvider;
                final CommunicationPrefActionHandlerImpl communicationPrefActionHandlerImpl2 = communicationPrefActionHandlerImpl;
                final SignInComponentActionHandlerImpl signInComponentActionHandlerImpl2 = signInComponentActionHandlerImpl;
                Function0.m31516e(C76975c.m241308e(-2048732451, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.profile.navigation.navigationgraph.NavGraphKt.brandsListScreen.1.1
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
                            C3049b.m12472S(-2048732451, i15, -1, "com.expedia.profile.navigation.navigationgraph.brandsListScreen.<anonymous>.<anonymous> (NavGraph.kt:63)");
                        }
                        C25866p.m76669b(null, communicationPrefViewModel2.getBrandsListContextInput(), universalProfileContextProvider2.getClientInfoInput(), null, null, null, false, null, null, null, communicationPrefActionHandlerImpl2, signInComponentActionHandlerImpl2, interfaceC3048a2, 0, 0, 1017);
                        if (C3049b.m12463J()) {
                            C3049b.m12471R();
                        }
                    }
                }, interfaceC3048a, 54), interfaceC3048a, 6);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }), 6, null);
    }

    public static final void navigateToRoute(@NotNull C33721b0 c33721b0, @NotNull String route) {
        Intrinsics.checkNotNullParameter(c33721b0, "<this>");
        Intrinsics.checkNotNullParameter(route, "route");
        c33721b0.m100279a0(route, new Function1() { // from class: com.expedia.profile.navigation.navigationgraph.d
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return NavGraphKt.navigateToRoute$lambda$6((C33727e0) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit navigateToRoute$lambda$6(C33727e0 navigate) {
        Intrinsics.checkNotNullParameter(navigate, "$this$navigate");
        navigate.m100086f(true);
        return Unit.f159932a;
    }

    private static final void openBrandChannels(C33756y c33756y, final InterfaceC7128b interfaceC7128b, final CommunicationPrefViewModel communicationPrefViewModel, final UniversalProfileContextProvider universalProfileContextProvider) {
        C36207i.m108290b(c33756y, Screen.Channels.INSTANCE.getRoute() + "/{sub_experience_type}", C41062e.m123518e(C33730g.m100094a(ScreenKt.SUB_EXPERIENCE_TYPE, new Function1() { // from class: com.expedia.profile.navigation.navigationgraph.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return NavGraphKt.openBrandChannels$lambda$3((C33742m) obj);
            }
        })), null, C76975c.m241306c(1982363145, true, new Function3<C33744n, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.profile.navigation.navigationgraph.NavGraphKt.openBrandChannels.2
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(C33744n c33744n, InterfaceC3048a interfaceC3048a, Integer num) {
                invoke(c33744n, interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(C33744n it, InterfaceC3048a interfaceC3048a, int i14) {
                Intrinsics.checkNotNullParameter(it, "it");
                if (C3049b.m12463J()) {
                    C3049b.m12472S(1982363145, i14, -1, "com.expedia.profile.navigation.navigationgraph.openBrandChannels.<anonymous> (NavGraph.kt:85)");
                }
                Bundle arguments = it.getArguments();
                String string = arguments != null ? arguments.getString(ScreenKt.SUB_EXPERIENCE_TYPE) : null;
                if (string != null) {
                    communicationPrefViewModel.getContextInputModel().setUniversalProfileSubExperienceType(ey4.valueOf(string));
                }
                final CommunicationPrefViewModel communicationPrefViewModel2 = communicationPrefViewModel;
                final UniversalProfileContextProvider universalProfileContextProvider2 = universalProfileContextProvider;
                final InterfaceC7128b interfaceC7128b2 = interfaceC7128b;
                Function0.m31516e(C76975c.m241308e(1053663663, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.profile.navigation.navigationgraph.NavGraphKt.openBrandChannels.2.2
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
                            C3049b.m12472S(1053663663, i15, -1, "com.expedia.profile.navigation.navigationgraph.openBrandChannels.<anonymous>.<anonymous> (NavGraph.kt:91)");
                        }
                        C7149w.m30358b(null, communicationPrefViewModel2.getChannelListContextInput(), universalProfileContextProvider2.getClientInfoInput(), null, null, null, false, null, null, null, interfaceC7128b2, interfaceC3048a2, 0, 0, 1017);
                        if (C3049b.m12463J()) {
                            C3049b.m12471R();
                        }
                    }
                }, interfaceC3048a, 54), interfaceC3048a, 6);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }), 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit openBrandChannels$lambda$3(C33742m navArgument) {
        Intrinsics.checkNotNullParameter(navArgument, "$this$navArgument");
        navArgument.m100205d(AbstractC33731g0.f127391m);
        return Unit.f159932a;
    }

    private static final void openCategoryForm(C33756y c33756y, final CommunicationPrefActionHandlerImpl communicationPrefActionHandlerImpl, final CommunicationPrefViewModel communicationPrefViewModel, final UniversalProfileContextProvider universalProfileContextProvider) {
        C36207i.m108290b(c33756y, Screen.ChannelCategoryForm.INSTANCE.getRoute() + "/{category_type}/{sub_experience_type}", C41063f.m123530q(C33730g.m100094a(ScreenKt.CATEGORY_TYPE, new Function1() { // from class: com.expedia.profile.navigation.navigationgraph.b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return NavGraphKt.openCategoryForm$lambda$4((C33742m) obj);
            }
        }), C33730g.m100094a(ScreenKt.SUB_EXPERIENCE_TYPE, new Function1() { // from class: com.expedia.profile.navigation.navigationgraph.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return NavGraphKt.openCategoryForm$lambda$5((C33742m) obj);
            }
        })), null, C76975c.m241306c(1053591256, true, new Function3<C33744n, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.profile.navigation.navigationgraph.NavGraphKt.openCategoryForm.3
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(C33744n c33744n, InterfaceC3048a interfaceC3048a, Integer num) {
                invoke(c33744n, interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(C33744n it, InterfaceC3048a interfaceC3048a, int i14) {
                Intrinsics.checkNotNullParameter(it, "it");
                if (C3049b.m12463J()) {
                    C3049b.m12472S(1053591256, i14, -1, "com.expedia.profile.navigation.navigationgraph.openCategoryForm.<anonymous> (NavGraph.kt:114)");
                }
                Bundle arguments = it.getArguments();
                String string = arguments != null ? arguments.getString(ScreenKt.CATEGORY_TYPE) : null;
                if (string != null) {
                    communicationPrefViewModel.getContextInputModel().setUniversalProfileCommunicationPreferencesCategoryType(wt4.valueOf(string));
                }
                Bundle arguments2 = it.getArguments();
                String string2 = arguments2 != null ? arguments2.getString(ScreenKt.SUB_EXPERIENCE_TYPE) : null;
                if (string2 != null) {
                    communicationPrefViewModel.getContextInputModel().setUniversalProfileSubExperienceType(ey4.valueOf(string2));
                }
                final CommunicationPrefViewModel communicationPrefViewModel2 = communicationPrefViewModel;
                final UniversalProfileContextProvider universalProfileContextProvider2 = universalProfileContextProvider;
                final CommunicationPrefActionHandlerImpl communicationPrefActionHandlerImpl2 = communicationPrefActionHandlerImpl;
                Function0.m31516e(C76975c.m241308e(-1811452034, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.profile.navigation.navigationgraph.NavGraphKt.openCategoryForm.3.3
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
                            C3049b.m12472S(-1811452034, i15, -1, "com.expedia.profile.navigation.navigationgraph.openCategoryForm.<anonymous>.<anonymous> (NavGraph.kt:127)");
                        }
                        C20823o0.m60884b(null, communicationPrefViewModel2.getCategoryFormContextInput(), universalProfileContextProvider2.getClientInfoInput(), null, null, null, false, null, null, null, communicationPrefActionHandlerImpl2, communicationPrefViewModel2.getContextInputModel().getUniversalProfileSubExperienceType(), interfaceC3048a2, 0, 0, 1017);
                        if (C3049b.m12463J()) {
                            C3049b.m12471R();
                        }
                    }
                }, interfaceC3048a, 54), interfaceC3048a, 6);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }), 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit openCategoryForm$lambda$4(C33742m navArgument) {
        Intrinsics.checkNotNullParameter(navArgument, "$this$navArgument");
        navArgument.m100205d(AbstractC33731g0.f127391m);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit openCategoryForm$lambda$5(C33742m navArgument) {
        Intrinsics.checkNotNullParameter(navArgument, "$this$navArgument");
        navArgument.m100205d(AbstractC33731g0.f127391m);
        return Unit.f159932a;
    }
}
