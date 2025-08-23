package com.expedia.destination.navigation;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import androidx.compose.foundation.C2654u;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.engagement.google.usecase.PublishArticleEntitiesUseCase;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookings.utils.navigation.DeepLinkActionHandler;
import com.expedia.destination.jacoco.NoTestCoverageGenerated;
import com.expedia.destination.navigation.Screen;
import com.expedia.destination.travelguide.TravelGuideScreenKt;
import com.expedia.destination.viewmodel.DestinationViewModel;
import com.expedia.destination.wishlist.WishlistDestinationScreenKt;
import com.expediagroup.egds.tokens.C18516a;
import ez1.DestinationWishList;
import ez1.WishlistErrorDialog;
import fz1.C28612v1;
import gz1.C31114a;
import hz2.C33416e;
import kk3.C40681c;
import kk3.InterfaceC40680b;
import kotlin.AbstractC33731g0;
import kotlin.AbstractC33737j0;
import kotlin.C33721b0;
import kotlin.C33730g;
import kotlin.C33742m;
import kotlin.C33744n;
import kotlin.C33747p;
import kotlin.C33756y;
import kotlin.C53482q;
import kotlin.C53493s2;
import kotlin.C53504v1;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.C41405k;
import kotlin.text.StringsKt;
import ly1.EnumC45615c;
import ly1.InterfaceC45644m0;
import ly1.LoginResultHandler;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p183dn.DestinationWishListResponse;
import p338j7.C36207i;
import p338j7.C36208j;
import p338j7.C36209k;
import p607t1.C71330i;
import p658v0.C76975c;
import rz2.C66903q;
import tz2.InterfaceC74591w;
import uz2.AbstractC76863d;

/* compiled from: DestinationNavigation.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000f\u001a©\u0001\u0010\u0014\u001a\u00020\u00062\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u00032\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u000526\u0010\r\u001a2\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\u00060\b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00060\u00102\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0001¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0017\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0003H\u0003¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u0013\u0010\u001a\u001a\u00020\u0006*\u00020\u0019H\u0002¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u0013\u0010\u001c\u001a\u00020\u0006*\u00020\u0019H\u0002¢\u0006\u0004\b\u001c\u0010\u001b\u001a\u001b\u0010\u001e\u001a\u00020\u0006*\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u001e\u0010\u001f\u001a\u001b\u0010!\u001a\u00020\u0006*\u00020\u00192\u0006\u0010 \u001a\u00020\u0000H\u0002¢\u0006\u0004\b!\u0010\u001f\u001a#\u0010\"\u001a\u00020\u0006*\u00020\u00192\u0006\u0010 \u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\"\u0010#\u001a\u001b\u0010$\u001a\u00020\u0006*\u00020\u00192\u0006\u0010 \u001a\u00020\u0000H\u0002¢\u0006\u0004\b$\u0010\u001f\u001a[\u0010%\u001a\u00020\u0006*\u00020\u00192\u0006\u0010 \u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u000326\u0010\r\u001a2\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\u00060\bH\u0002¢\u0006\u0004\b%\u0010&¨\u0006(²\u0006\u000e\u0010'\u001a\u00020\u00008\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"", ScreenKt.TRAVEL_GUIDE_ARGUMENT_NAME, "destinationCategoryId", "", "showTransparentToolbar", "Lkotlin/Function0;", "", "callbackBackButton", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "openExternally", "uri", "onLinkClicked", "Lcom/expedia/destination/viewmodel/DestinationViewModel;", "viewModel", "Lkotlin/Function1;", "setFitSystemWindows", "onFinish", "onBannerClick", "DestinationNavigation", "(Ljava/lang/String;Ljava/lang/String;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lcom/expedia/destination/viewmodel/DestinationViewModel;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "transparent", "ChangeSystemBars", "(ZLandroidx/compose/runtime/a;I)V", "Li7/p;", "navigateToDiscoverDestinations", "(Li7/p;)V", "navigateToWizardScreen", "categoryId", "navigateToDestinationCategory", "(Li7/p;Ljava/lang/String;)V", "resource", "navigateToTravelGuide", "navigateToWishListDestinationScreen", "(Li7/p;Ljava/lang/String;Lcom/expedia/destination/viewmodel/DestinationViewModel;)V", "navigateTotDestinationScreenFromExpandedList", "handleTravelGuideDestination", "(Li7/p;Ljava/lang/String;ZLkotlin/jvm/functions/Function2;)V", "startDestination", "destination_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class DestinationNavigationKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final void ChangeSystemBars(final boolean z14, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1414087426);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12274v(z14) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1414087426, i15, -1, "com.expedia.destination.navigation.ChangeSystemBars (DestinationNavigation.kt:335)");
            }
            InterfaceC40680b.m122218a(C40681c.m122225e(null, interfaceC3048aMo12172C, 0, 1), z14 ? Color.INSTANCE.m13137g() : C18516a.f60310a.m47149Po(interfaceC3048aMo12172C, C18516a.f60311b), !C2654u.m10476a(interfaceC3048aMo12172C, 0), false, null, 12, null);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.destination.navigation.h
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return DestinationNavigationKt.ChangeSystemBars$lambda$13(z14, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChangeSystemBars$lambda$13(boolean z14, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        ChangeSystemBars(z14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    public static final void DestinationNavigation(final String str, final String str2, final boolean z14, @NotNull final Function0<Unit> callbackBackButton, @NotNull final Function2<? super Boolean, ? super String, Unit> onLinkClicked, @NotNull final DestinationViewModel viewModel, @NotNull final Function1<? super Boolean, Unit> setFitSystemWindows, @NotNull final Function0<Unit> onFinish, @NotNull final Function0<Unit> onBannerClick, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        boolean z15;
        final C33721b0 c33721b0;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(callbackBackButton, "callbackBackButton");
        Intrinsics.checkNotNullParameter(onLinkClicked, "onLinkClicked");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(setFitSystemWindows, "setFitSystemWindows");
        Intrinsics.checkNotNullParameter(onFinish, "onFinish");
        Intrinsics.checkNotNullParameter(onBannerClick, "onBannerClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1494267438);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str2) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            z15 = z14;
            i15 |= interfaceC3048aMo12172C.mo12274v(z15) ? 256 : 128;
        } else {
            z15 = z14;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(callbackBackButton) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onLinkClicked) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(viewModel) ? 131072 : 65536;
        }
        if ((1572864 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(setFitSystemWindows) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        if ((12582912 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onFinish) ? 8388608 : 4194304;
        }
        if ((100663296 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onBannerClick) ? 67108864 : 33554432;
        }
        if ((38347923 & i15) == 38347922 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1494267438, i15, -1, "com.expedia.destination.navigation.DestinationNavigation (DestinationNavigation.kt:57)");
            }
            final Context context = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            interfaceC3048aMo12172C.mo12271u(1232782404);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(Screen.TravelGuide.INSTANCE.getRoute(), null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            C33721b0 c33721b0M108295e = C36208j.m108295e(new AbstractC33737j0[0], interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12271u(1232787105);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(viewModel) | interfaceC3048aMo12172C.mo12203Q(context);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function1() { // from class: com.expedia.destination.navigation.d
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return DestinationNavigationKt.DestinationNavigation$lambda$4$lambda$3(viewModel, context, (String) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            final Function1 function1 = (Function1) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(1232793434);
            boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(viewModel) | interfaceC3048aMo12172C.mo12203Q(context);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new Function1() { // from class: com.expedia.destination.navigation.e
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return DestinationNavigationKt.DestinationNavigation$lambda$6$lambda$5(viewModel, context, (LoginResultHandler) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            final Function1 function12 = (Function1) objMo12199O3;
            interfaceC3048aMo12172C.mo12262r();
            if (Intrinsics.m123810e(str2, "destination-page")) {
                interfaceC53449i1.setValue(Screen.WishlistDestination.INSTANCE.getRoute());
            } else if (Intrinsics.m123810e(str2, "wizard-page")) {
                interfaceC53449i1.setValue(Screen.WishlistWizard.INSTANCE.getRoute());
            } else if (Intrinsics.m123810e(str2, "saved-destinations-page")) {
                interfaceC53449i1.setValue(Screen.WishlistSeeAllDestinations.INSTANCE.getRoute());
            } else if (str2 != null && str2.length() != 0) {
                interfaceC53449i1.setValue(Screen.DestinationCategory.INSTANCE.getRoute());
            } else if (str == null || str.length() == 0) {
                interfaceC53449i1.setValue(Screen.DiscoverDestinations.INSTANCE.getRoute());
            }
            String strDestinationNavigation$lambda$1 = DestinationNavigation$lambda$1(interfaceC53449i1);
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "DestinationNavigation");
            interfaceC3048aMo12172C.mo12271u(1232833349);
            boolean zMo12203Q3 = ((i15 & 14) == 4) | ((3670016 & i15) == 1048576) | ((i15 & 896) == 256) | interfaceC3048aMo12172C.mo12203Q(viewModel) | ((i15 & 7168) == 2048) | interfaceC3048aMo12172C.mo12203Q(c33721b0M108295e) | ((57344 & i15) == 16384) | ((234881024 & i15) == 67108864) | interfaceC3048aMo12172C.mo12268t(function12) | interfaceC3048aMo12172C.mo12268t(function1) | ((i15 & 112) == 32) | ((i15 & 29360128) == 8388608);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q3 || objMo12199O4 == companion.m12453a()) {
                c33721b0 = c33721b0M108295e;
                final boolean z16 = z15;
                Function1 function13 = new Function1() { // from class: com.expedia.destination.navigation.f
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return DestinationNavigationKt.DestinationNavigation$lambda$11$lambda$10(str, setFitSystemWindows, z16, viewModel, callbackBackButton, onBannerClick, c33721b0, onLinkClicked, function12, function1, str2, onFinish, (C33756y) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(function13);
                objMo12199O4 = function13;
            } else {
                c33721b0 = c33721b0M108295e;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C36209k.m108300b(c33721b0, strDestinationNavigation$lambda$1, modifierM15206a, null, (Function1) objMo12199O4, interfaceC3048a2, 384, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.destination.navigation.g
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return DestinationNavigationKt.DestinationNavigation$lambda$12(str, str2, z14, callbackBackButton, onLinkClicked, viewModel, setFitSystemWindows, onFinish, onBannerClick, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final String DestinationNavigation$lambda$1(InterfaceC53449i1<String> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DestinationNavigation$lambda$11$lambda$10(final String str, final Function1 function1, final boolean z14, final DestinationViewModel destinationViewModel, final Function0 function0, final Function0 function02, final C33721b0 c33721b0, final Function2 function2, final Function1 function12, final Function1 function13, final String str2, final Function0 function03, C33756y NavHost) {
        Intrinsics.checkNotNullParameter(NavHost, "$this$NavHost");
        C36207i.m108290b(NavHost, Screen.TravelGuide.INSTANCE.getRoute(), C41062e.m123518e(C33730g.m100094a(ScreenKt.TRAVEL_GUIDE_ARGUMENT_NAME, new Function1() { // from class: com.expedia.destination.navigation.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DestinationNavigationKt.DestinationNavigation$lambda$11$lambda$10$lambda$7(str, (C33742m) obj);
            }
        })), null, C76975c.m241306c(1664463219, true, new Function3<C33744n, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.destination.navigation.DestinationNavigationKt$DestinationNavigation$1$1$2
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(C33744n c33744n, InterfaceC3048a interfaceC3048a, Integer num) {
                invoke(c33744n, interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(C33744n navBackStackEntry, InterfaceC3048a interfaceC3048a, int i14) {
                Intrinsics.checkNotNullParameter(navBackStackEntry, "navBackStackEntry");
                if (C3049b.m12463J()) {
                    C3049b.m12472S(1664463219, i14, -1, "com.expedia.destination.navigation.DestinationNavigation.<anonymous>.<anonymous>.<anonymous> (DestinationNavigation.kt:103)");
                }
                Unit unit = Unit.f159932a;
                interfaceC3048a.mo12271u(60032678);
                boolean zMo12268t = interfaceC3048a.mo12268t(function1);
                Function1<Boolean, Unit> function14 = function1;
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new DestinationNavigationKt$DestinationNavigation$1$1$2$1$1(function14, null);
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                C90423g0.m167427g(unit, (Function2) objMo12199O, interfaceC3048a, 6);
                DestinationNavigationKt.ChangeSystemBars(z14, interfaceC3048a, 0);
                Bundle arguments = navBackStackEntry.getArguments();
                final String string = arguments != null ? arguments.getString(ScreenKt.TRAVEL_GUIDE_ARGUMENT_NAME) : null;
                C33416e c33416e = C33416e.f126056a;
                final DestinationViewModel destinationViewModel2 = destinationViewModel;
                final Function0<Unit> function04 = function0;
                final Function0<Unit> function05 = function02;
                final C33721b0 c33721b02 = c33721b0;
                final Function2<Boolean, String, Unit> function22 = function2;
                c33416e.m99020b(C76975c.m241308e(29397787, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.destination.navigation.DestinationNavigationKt$DestinationNavigation$1$1$2.2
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
                            C3049b.m12472S(29397787, i15, -1, "com.expedia.destination.navigation.DestinationNavigation.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DestinationNavigation.kt:109)");
                        }
                        C53504v1<InterfaceC74591w> c53504v1M167645d = C66903q.m209722U().m167645d(destinationViewModel2.getDestinationTrackingProviderFactory().createTravelGuideProvider(string));
                        final String str3 = string;
                        final Function0<Unit> function06 = function04;
                        final DestinationViewModel destinationViewModel3 = destinationViewModel2;
                        final Function0<Unit> function07 = function05;
                        final C33721b0 c33721b03 = c33721b02;
                        final Function2<Boolean, String, Unit> function23 = function22;
                        C53482q.m167585a(c53504v1M167645d, C76975c.m241308e(1062602331, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.destination.navigation.DestinationNavigationKt.DestinationNavigation.1.1.2.2.1
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a3, Integer num) throws Resources.NotFoundException {
                                invoke(interfaceC3048a3, num.intValue());
                                return Unit.f159932a;
                            }

                            public final void invoke(InterfaceC3048a interfaceC3048a3, int i16) throws Resources.NotFoundException {
                                if ((i16 & 3) == 2 && interfaceC3048a3.mo12229d()) {
                                    interfaceC3048a3.mo12256p();
                                    return;
                                }
                                if (C3049b.m12463J()) {
                                    C3049b.m12472S(1062602331, i16, -1, "com.expedia.destination.navigation.DestinationNavigation.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DestinationNavigation.kt:113)");
                                }
                                String str4 = str3;
                                Function0<Unit> function08 = function06;
                                final C33721b0 c33721b04 = c33721b03;
                                final Function2<Boolean, String, Unit> function24 = function23;
                                InterfaceC45644m0 interfaceC45644m0 = new InterfaceC45644m0() { // from class: com.expedia.destination.navigation.DestinationNavigationKt.DestinationNavigation.1.1.2.2.1.1
                                    @Override // ly1.InterfaceC45644m0
                                    @NoTestCoverageGenerated
                                    public void onLinkClicked(EnumC45615c target, String uri) {
                                        Intrinsics.checkNotNullParameter(target, "target");
                                        Intrinsics.checkNotNullParameter(uri, "uri");
                                        DestinationNavigationKt.handleTravelGuideDestination(c33721b04, uri, target == EnumC45615c.f183200e, function24);
                                    }
                                };
                                DestinationViewModel destinationViewModel4 = destinationViewModel3;
                                TravelGuideScreenKt.TravelGuideScreen(str4, function08, interfaceC45644m0, destinationViewModel4, destinationViewModel4.generatePropertyRecommendationsQueryParams(str3), function07, interfaceC3048a3, 0);
                                if (C3049b.m12463J()) {
                                    C3049b.m12471R();
                                }
                            }
                        }, interfaceC3048a2, 54), interfaceC3048a2, C53504v1.f214261i | 48);
                        if (C3049b.m12463J()) {
                            C3049b.m12471R();
                        }
                    }
                }, interfaceC3048a, 54), interfaceC3048a, (C33416e.f126058c << 3) | 6);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }), 4, null);
        C36207i.m108290b(NavHost, Screen.DiscoverDestinations.INSTANCE.getRoute(), null, null, C76975c.m241306c(-999654806, true, new Function3<C33744n, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.destination.navigation.DestinationNavigationKt$DestinationNavigation$1$1$3
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(C33744n c33744n, InterfaceC3048a interfaceC3048a, Integer num) {
                invoke(c33744n, interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(C33744n it, InterfaceC3048a interfaceC3048a, int i14) {
                Intrinsics.checkNotNullParameter(it, "it");
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-999654806, i14, -1, "com.expedia.destination.navigation.DestinationNavigation.<anonymous>.<anonymous>.<anonymous> (DestinationNavigation.kt:139)");
                }
                Unit unit = Unit.f159932a;
                interfaceC3048a.mo12271u(60087045);
                boolean zMo12268t = interfaceC3048a.mo12268t(function1);
                Function1<Boolean, Unit> function14 = function1;
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new DestinationNavigationKt$DestinationNavigation$1$1$3$1$1(function14, null);
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                C90423g0.m167427g(unit, (Function2) objMo12199O, interfaceC3048a, 6);
                DestinationNavigationKt.ChangeSystemBars(z14, interfaceC3048a, 0);
                C33416e c33416e = C33416e.f126056a;
                final DestinationViewModel destinationViewModel2 = destinationViewModel;
                final C33721b0 c33721b02 = c33721b0;
                final Function0<Unit> function04 = function0;
                final Function1<LoginResultHandler, Unit> function15 = function12;
                final Function1<String, Unit> function16 = function13;
                c33416e.m99020b(C76975c.m241308e(-339504622, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.destination.navigation.DestinationNavigationKt$DestinationNavigation$1$1$3.2

                    /* compiled from: DestinationNavigation.kt */
                    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                    @SourceDebugExtension
                    /* renamed from: com.expedia.destination.navigation.DestinationNavigationKt$DestinationNavigation$1$1$3$2$1, reason: invalid class name */
                    public static final class AnonymousClass1 implements Function2<InterfaceC3048a, Integer, Unit> {
                        final /* synthetic */ Function0<Unit> $callbackBackButton;
                        final /* synthetic */ C33721b0 $navController;
                        final /* synthetic */ Function1<LoginResultHandler, Unit> $onLoginFlow;
                        final /* synthetic */ Function1<String, Unit> $onToastAction;
                        final /* synthetic */ DestinationViewModel $viewModel;

                        /* JADX WARN: Multi-variable type inference failed */
                        public AnonymousClass1(DestinationViewModel destinationViewModel, C33721b0 c33721b0, Function0<Unit> function0, Function1<? super LoginResultHandler, Unit> function1, Function1<? super String, Unit> function12) {
                            this.$viewModel = destinationViewModel;
                            this.$navController = c33721b0;
                            this.$callbackBackButton = function0;
                            this.$onLoginFlow = function1;
                            this.$onToastAction = function12;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$1$lambda$0(C33721b0 c33721b0, String param) {
                            Intrinsics.checkNotNullParameter(param, "param");
                            DestinationNavigationKt.navigateToDestinationCategory(c33721b0, param);
                            return Unit.f159932a;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$3$lambda$2(C33721b0 c33721b0, String resource) {
                            Intrinsics.checkNotNullParameter(resource, "resource");
                            DestinationNavigationKt.navigateToTravelGuide(c33721b0, resource);
                            return Unit.f159932a;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$5$lambda$4(C33721b0 c33721b0, String param) {
                            Intrinsics.checkNotNullParameter(param, "param");
                            DestinationNavigationKt.navigateToDestinationCategory(c33721b0, param);
                            return Unit.f159932a;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$7$lambda$6(C33721b0 c33721b0, String resource) {
                            Intrinsics.checkNotNullParameter(resource, "resource");
                            DestinationNavigationKt.navigateToTravelGuide(c33721b0, resource);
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
                                C3049b.m12472S(432616786, i14, -1, "com.expedia.destination.navigation.DestinationNavigation.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DestinationNavigation.kt:148)");
                            }
                            if (this.$viewModel.getPillsValidation()) {
                                interfaceC3048a.mo12271u(1033230042);
                                interfaceC3048a.mo12271u(-1352140311);
                                boolean zMo12203Q = interfaceC3048a.mo12203Q(this.$navController);
                                final C33721b0 c33721b0 = this.$navController;
                                Object objMo12199O = interfaceC3048a.mo12199O();
                                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                                    objMo12199O = 
                                    /*  JADX ERROR: Method code generation error
                                        jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0051: CONSTRUCTOR (r3v9 'objMo12199O' java.lang.Object) = (r2v5 'c33721b0' i7.b0 A[DONT_INLINE]) A[MD:(i7.b0):void (m)] (LINE:8) call: com.expedia.destination.navigation.i.<init>(i7.b0):void type: CONSTRUCTOR in method: com.expedia.destination.navigation.DestinationNavigationKt.DestinationNavigation.1.1.3.2.1.invoke(androidx.compose.runtime.a, int):void, file: classes5.dex
                                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                                        	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                                        	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                        	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                        	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:298)
                                        	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:277)
                                        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:410)
                                        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:335)
                                        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:301)
                                        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
                                        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
                                        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                                        	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:258)
                                        Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.expedia.destination.navigation.i, state: NOT_LOADED
                                        	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:304)
                                        	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:807)
                                        	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                                        	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                                        	... 31 more
                                        */
                                    /*
                                        Method dump skipped, instructions count: 288
                                        To view this dump add '--comments-level debug' option
                                    */
                                    throw new UnsupportedOperationException("Method not decompiled: com.expedia.destination.navigation.DestinationNavigationKt$DestinationNavigation$1$1$3.C143292.AnonymousClass1.invoke(androidx.compose.runtime.a, int):void");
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
                                    C3049b.m12472S(-339504622, i15, -1, "com.expedia.destination.navigation.DestinationNavigation.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DestinationNavigation.kt:144)");
                                }
                                C53482q.m167585a(C66903q.m209722U().m167645d(destinationViewModel2.getDestinationTrackingProviderFactory().createDestinationGalleryProvider()), C76975c.m241308e(432616786, true, new AnonymousClass1(destinationViewModel2, c33721b02, function04, function15, function16), interfaceC3048a2, 54), interfaceC3048a2, C53504v1.f214261i | 48);
                                if (C3049b.m12463J()) {
                                    C3049b.m12471R();
                                }
                            }
                        }, interfaceC3048a, 54), interfaceC3048a, 6 | (C33416e.f126058c << 3));
                        if (C3049b.m12463J()) {
                            C3049b.m12471R();
                        }
                    }
                }), 6, null);
                C36207i.m108290b(NavHost, Screen.DestinationCategory.INSTANCE.getRoute(), C41062e.m123518e(C33730g.m100094a("categoryId", new Function1() { // from class: com.expedia.destination.navigation.b
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return DestinationNavigationKt.DestinationNavigation$lambda$11$lambda$10$lambda$8((C33742m) obj);
                    }
                })), null, C76975c.m241306c(1489809195, true, new Function3<C33744n, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.destination.navigation.DestinationNavigationKt$DestinationNavigation$1$1$5
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(C33744n c33744n, InterfaceC3048a interfaceC3048a, Integer num) {
                        invoke(c33744n, interfaceC3048a, num.intValue());
                        return Unit.f159932a;
                    }

                    public final void invoke(C33744n it, InterfaceC3048a interfaceC3048a, int i14) {
                        String string;
                        Intrinsics.checkNotNullParameter(it, "it");
                        if (C3049b.m12463J()) {
                            C3049b.m12472S(1489809195, i14, -1, "com.expedia.destination.navigation.DestinationNavigation.<anonymous>.<anonymous>.<anonymous> (DestinationNavigation.kt:178)");
                        }
                        Unit unit = Unit.f159932a;
                        interfaceC3048a.mo12271u(60146021);
                        boolean zMo12268t = interfaceC3048a.mo12268t(function1);
                        Function1<Boolean, Unit> function14 = function1;
                        Object objMo12199O = interfaceC3048a.mo12199O();
                        if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                            objMo12199O = new DestinationNavigationKt$DestinationNavigation$1$1$5$1$1(function14, null);
                            interfaceC3048a.mo12187I(objMo12199O);
                        }
                        interfaceC3048a.mo12262r();
                        C90423g0.m167427g(unit, (Function2) objMo12199O, interfaceC3048a, 6);
                        DestinationNavigationKt.ChangeSystemBars(z14, interfaceC3048a, 0);
                        Bundle arguments = it.getArguments();
                        if (arguments == null || (string = arguments.getString("categoryId")) == null) {
                            string = str2;
                        }
                        final String str3 = string;
                        C33416e c33416e = C33416e.f126056a;
                        final DestinationViewModel destinationViewModel2 = destinationViewModel;
                        final C33721b0 c33721b02 = c33721b0;
                        final Function0<Unit> function04 = function0;
                        final Function1<String, Unit> function15 = function13;
                        final Function1<LoginResultHandler, Unit> function16 = function12;
                        c33416e.m99020b(C76975c.m241308e(-2145007917, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.destination.navigation.DestinationNavigationKt$DestinationNavigation$1$1$5.2

                            /* compiled from: DestinationNavigation.kt */
                            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                            @SourceDebugExtension
                            /* renamed from: com.expedia.destination.navigation.DestinationNavigationKt$DestinationNavigation$1$1$5$2$1, reason: invalid class name */
                            public static final class AnonymousClass1 implements Function2<InterfaceC3048a, Integer, Unit> {
                                final /* synthetic */ Function0<Unit> $callbackBackButton;
                                final /* synthetic */ String $categoryId;
                                final /* synthetic */ C33721b0 $navController;
                                final /* synthetic */ Function1<LoginResultHandler, Unit> $onLoginFlow;
                                final /* synthetic */ Function1<String, Unit> $onToastAction;
                                final /* synthetic */ DestinationViewModel $viewModel;

                                /* JADX WARN: Multi-variable type inference failed */
                                public AnonymousClass1(DestinationViewModel destinationViewModel, String str, C33721b0 c33721b0, Function0<Unit> function0, Function1<? super String, Unit> function1, Function1<? super LoginResultHandler, Unit> function12) {
                                    this.$viewModel = destinationViewModel;
                                    this.$categoryId = str;
                                    this.$navController = c33721b0;
                                    this.$callbackBackButton = function0;
                                    this.$onToastAction = function1;
                                    this.$onLoginFlow = function12;
                                }

                                /* JADX INFO: Access modifiers changed from: private */
                                public static final Unit invoke$lambda$1$lambda$0(C33721b0 c33721b0, String resource) {
                                    Intrinsics.checkNotNullParameter(resource, "resource");
                                    DestinationNavigationKt.navigateToTravelGuide(c33721b0, resource);
                                    return Unit.f159932a;
                                }

                                /* JADX INFO: Access modifiers changed from: private */
                                public static final Unit invoke$lambda$3$lambda$2(C33721b0 c33721b0, String resource) {
                                    Intrinsics.checkNotNullParameter(resource, "resource");
                                    DestinationNavigationKt.navigateToTravelGuide(c33721b0, resource);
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
                                        C3049b.m12472S(-1372886509, i14, -1, "com.expedia.destination.navigation.DestinationNavigation.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DestinationNavigation.kt:188)");
                                    }
                                    if (this.$viewModel.getPillsValidation()) {
                                        interfaceC3048a.mo12271u(1035180748);
                                        String str = this.$categoryId;
                                        if (str == null) {
                                            str = "";
                                        }
                                        interfaceC3048a.mo12271u(-1352075193);
                                        boolean zMo12203Q = interfaceC3048a.mo12203Q(this.$navController);
                                        final C33721b0 c33721b0 = this.$navController;
                                        Object objMo12199O = interfaceC3048a.mo12199O();
                                        if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                                            objMo12199O = 
                                            /*  JADX ERROR: Method code generation error
                                                jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0058: CONSTRUCTOR (r4v5 'objMo12199O' java.lang.Object) = (r3v3 'c33721b0' i7.b0 A[DONT_INLINE]) A[MD:(i7.b0):void (m)] (LINE:9) call: com.expedia.destination.navigation.m.<init>(i7.b0):void type: CONSTRUCTOR in method: com.expedia.destination.navigation.DestinationNavigationKt.DestinationNavigation.1.1.5.2.1.invoke(androidx.compose.runtime.a, int):void, file: classes5.dex
                                                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                                                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                                                	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                                                	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                                	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                                	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                                	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                                	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:298)
                                                	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:277)
                                                	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:410)
                                                	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:335)
                                                	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:301)
                                                	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
                                                	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
                                                	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                                                	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:258)
                                                Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.expedia.destination.navigation.m, state: NOT_LOADED
                                                	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:304)
                                                	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:807)
                                                	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                                                	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                                                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                                                	... 31 more
                                                */
                                            /*
                                                this = this;
                                                r0 = r17
                                                r13 = r18
                                                r1 = r19
                                                r2 = r1 & 3
                                                r3 = 2
                                                if (r2 != r3) goto L16
                                                boolean r2 = r13.mo12229d()
                                                if (r2 != 0) goto L12
                                                goto L16
                                            L12:
                                                r13.mo12256p()
                                                return
                                            L16:
                                                boolean r2 = androidx.compose.runtime.C3049b.m12463J()
                                                if (r2 == 0) goto L25
                                                r2 = -1
                                                java.lang.String r3 = "com.expedia.destination.navigation.DestinationNavigation.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DestinationNavigation.kt:188)"
                                                r4 = -1372886509(0xffffffffae2b6a13, float:-3.897511E-11)
                                                androidx.compose.runtime.C3049b.m12472S(r4, r1, r2, r3)
                                            L25:
                                                com.expedia.destination.viewmodel.DestinationViewModel r1 = r0.$viewModel
                                                boolean r1 = r1.getPillsValidation()
                                                java.lang.String r2 = ""
                                                if (r1 == 0) goto L7d
                                                r1 = 1035180748(0x3db39acc, float:0.087697595)
                                                r13.mo12271u(r1)
                                                java.lang.String r1 = r0.$categoryId
                                                if (r1 != 0) goto L3a
                                                r1 = r2
                                            L3a:
                                                r2 = -1352075193(0xffffffffaf68f847, float:-2.1188483E-10)
                                                r13.mo12271u(r2)
                                                i7.b0 r2 = r0.$navController
                                                boolean r2 = r13.mo12203Q(r2)
                                                i7.b0 r3 = r0.$navController
                                                java.lang.Object r4 = r13.mo12199O()
                                                if (r2 != 0) goto L56
                                                androidx.compose.runtime.a$a r2 = androidx.compose.runtime.InterfaceC3048a.INSTANCE
                                                java.lang.Object r2 = r2.m12453a()
                                                if (r4 != r2) goto L5e
                                            L56:
                                                com.expedia.destination.navigation.m r4 = new com.expedia.destination.navigation.m
                                                r4.<init>(r3)
                                                r13.mo12187I(r4)
                                            L5e:
                                                r9 = r4
                                                kotlin.jvm.functions.Function1 r9 = (kotlin.jvm.functions.Function1) r9
                                                r13.mo12262r()
                                                kotlin.jvm.functions.Function0<kotlin.Unit> r10 = r0.$callbackBackButton
                                                kotlin.jvm.functions.Function1<java.lang.String, kotlin.Unit> r11 = r0.$onToastAction
                                                kotlin.jvm.functions.Function1<ly1.l0, kotlin.Unit> r12 = r0.$onLoginFlow
                                                r15 = 0
                                                r16 = 509(0x1fd, float:7.13E-43)
                                                r0 = 0
                                                r2 = 0
                                                r3 = 0
                                                r4 = 0
                                                r5 = 0
                                                r6 = 0
                                                r7 = 0
                                                r8 = 0
                                                r14 = 0
                                                gy1.C31076s1.m92696b(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
                                                r13.mo12262r()
                                                goto Lca
                                            L7d:
                                                r1 = 1035642648(0x3dbaa718, float:0.09113902)
                                                r13.mo12271u(r1)
                                                java.lang.String r1 = r0.$categoryId
                                                if (r1 != 0) goto L88
                                                r1 = r2
                                            L88:
                                                r2 = -1352060793(0xffffffffaf693087, float:-2.1208467E-10)
                                                r13.mo12271u(r2)
                                                i7.b0 r2 = r0.$navController
                                                boolean r2 = r13.mo12203Q(r2)
                                                i7.b0 r3 = r0.$navController
                                                java.lang.Object r4 = r13.mo12199O()
                                                if (r2 != 0) goto La4
                                                androidx.compose.runtime.a$a r2 = androidx.compose.runtime.InterfaceC3048a.INSTANCE
                                                java.lang.Object r2 = r2.m12453a()
                                                if (r4 != r2) goto Lac
                                            La4:
                                                com.expedia.destination.navigation.n r4 = new com.expedia.destination.navigation.n
                                                r4.<init>(r3)
                                                r13.mo12187I(r4)
                                            Lac:
                                                r9 = r4
                                                kotlin.jvm.functions.Function1 r9 = (kotlin.jvm.functions.Function1) r9
                                                r13.mo12262r()
                                                kotlin.jvm.functions.Function0<kotlin.Unit> r10 = r0.$callbackBackButton
                                                kotlin.jvm.functions.Function1<ly1.l0, kotlin.Unit> r11 = r0.$onLoginFlow
                                                kotlin.jvm.functions.Function1<java.lang.String, kotlin.Unit> r12 = r0.$onToastAction
                                                r15 = 0
                                                r16 = 509(0x1fd, float:7.13E-43)
                                                r0 = 0
                                                r2 = 0
                                                r3 = 0
                                                r4 = 0
                                                r5 = 0
                                                r6 = 0
                                                r7 = 0
                                                r8 = 0
                                                r14 = 0
                                                gy1.C31082u1.m92700b(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
                                                r18.mo12262r()
                                            Lca:
                                                boolean r0 = androidx.compose.runtime.C3049b.m12463J()
                                                if (r0 == 0) goto Ld3
                                                androidx.compose.runtime.C3049b.m12471R()
                                            Ld3:
                                                return
                                            */
                                            throw new UnsupportedOperationException("Method not decompiled: com.expedia.destination.navigation.DestinationNavigationKt$DestinationNavigation$1$1$5.C143302.AnonymousClass1.invoke(androidx.compose.runtime.a, int):void");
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
                                            C3049b.m12472S(-2145007917, i15, -1, "com.expedia.destination.navigation.DestinationNavigation.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DestinationNavigation.kt:184)");
                                        }
                                        C53482q.m167585a(C66903q.m209722U().m167645d(destinationViewModel2.getDestinationTrackingProviderFactory().createDestinationCategoryProvider(str3)), C76975c.m241308e(-1372886509, true, new AnonymousClass1(destinationViewModel2, str3, c33721b02, function04, function15, function16), interfaceC3048a2, 54), interfaceC3048a2, C53504v1.f214261i | 48);
                                        if (C3049b.m12463J()) {
                                            C3049b.m12471R();
                                        }
                                    }
                                }, interfaceC3048a, 54), interfaceC3048a, (C33416e.f126058c << 3) | 6);
                                if (C3049b.m12463J()) {
                                    C3049b.m12471R();
                                }
                            }
                        }), 4, null);
                        C36207i.m108290b(NavHost, Screen.WishlistWizard.INSTANCE.getRoute(), null, null, C76975c.m241306c(-315694100, true, new Function3<C33744n, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.destination.navigation.DestinationNavigationKt$DestinationNavigation$1$1$6
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(C33744n c33744n, InterfaceC3048a interfaceC3048a, Integer num) {
                                invoke(c33744n, interfaceC3048a, num.intValue());
                                return Unit.f159932a;
                            }

                            public final void invoke(C33744n it, InterfaceC3048a interfaceC3048a, int i14) {
                                Intrinsics.checkNotNullParameter(it, "it");
                                if (C3049b.m12463J()) {
                                    C3049b.m12472S(-315694100, i14, -1, "com.expedia.destination.navigation.DestinationNavigation.<anonymous>.<anonymous>.<anonymous> (DestinationNavigation.kt:212)");
                                }
                                Unit unit = Unit.f159932a;
                                interfaceC3048a.mo12271u(60198629);
                                boolean zMo12268t = interfaceC3048a.mo12268t(function1);
                                Function1<Boolean, Unit> function14 = function1;
                                Object objMo12199O = interfaceC3048a.mo12199O();
                                if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                                    objMo12199O = new DestinationNavigationKt$DestinationNavigation$1$1$6$1$1(function14, null);
                                    interfaceC3048a.mo12187I(objMo12199O);
                                }
                                interfaceC3048a.mo12262r();
                                C90423g0.m167427g(unit, (Function2) objMo12199O, interfaceC3048a, 6);
                                DestinationNavigationKt.ChangeSystemBars(z14, interfaceC3048a, 0);
                                final DestinationViewModel destinationViewModel2 = destinationViewModel;
                                final Function0<Unit> function04 = function0;
                                final C33721b0 c33721b02 = c33721b0;
                                kotlin.Function0.m31516e(C76975c.m241308e(-1925994350, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.destination.navigation.DestinationNavigationKt$DestinationNavigation$1$1$6.2

                                    /* compiled from: DestinationNavigation.kt */
                                    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                                    @SourceDebugExtension
                                    /* renamed from: com.expedia.destination.navigation.DestinationNavigationKt$DestinationNavigation$1$1$6$2$1, reason: invalid class name */
                                    public static final class AnonymousClass1 implements Function2<InterfaceC3048a, Integer, Unit> {
                                        final /* synthetic */ Function0<Unit> $callbackBackButton;
                                        final /* synthetic */ C33721b0 $navController;
                                        final /* synthetic */ DestinationViewModel $viewModel;

                                        public AnonymousClass1(Function0<Unit> function0, C33721b0 c33721b0, DestinationViewModel destinationViewModel) {
                                            this.$callbackBackButton = function0;
                                            this.$navController = c33721b0;
                                            this.$viewModel = destinationViewModel;
                                        }

                                        /* JADX INFO: Access modifiers changed from: private */
                                        public static final Unit invoke$lambda$1$lambda$0(C33721b0 c33721b0, DestinationViewModel destinationViewModel, String it) {
                                            Intrinsics.checkNotNullParameter(it, "it");
                                            DestinationNavigationKt.navigateToWishListDestinationScreen(c33721b0, it, destinationViewModel);
                                            return Unit.f159932a;
                                        }

                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
                                            invoke(interfaceC3048a, num.intValue());
                                            return Unit.f159932a;
                                        }

                                        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
                                            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                                                interfaceC3048a.mo12256p();
                                                return;
                                            }
                                            if (C3049b.m12463J()) {
                                                C3049b.m12472S(1348303826, i14, -1, "com.expedia.destination.navigation.DestinationNavigation.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DestinationNavigation.kt:221)");
                                            }
                                            String strM223057b = C71330i.m223057b(C10001R.string.wishlist_wizard_heading, interfaceC3048a, 0);
                                            String strM223057b2 = C71330i.m223057b(C10001R.string.wishlist_wizard_inputTitle, interfaceC3048a, 0);
                                            String strM223057b3 = C71330i.m223057b(C10001R.string.wishlist_wizard_button_label, interfaceC3048a, 0);
                                            String strM223057b4 = C71330i.m223057b(C10001R.string.wishlist_wizard_clear, interfaceC3048a, 0);
                                            WishlistErrorDialog wishlistErrorDialog = new WishlistErrorDialog(C71330i.m223057b(C10001R.string.wishlist_wizard_error_heading, interfaceC3048a, 0), C71330i.m223057b(C10001R.string.wishlist_wizard_error_paragraph, interfaceC3048a, 0), C71330i.m223057b(C10001R.string.wishlist_wizard_error_label, interfaceC3048a, 0), null, null, 24, null);
                                            Function0<Unit> function0 = this.$callbackBackButton;
                                            interfaceC3048a.mo12271u(-1352012126);
                                            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.$navController) | interfaceC3048a.mo12203Q(this.$viewModel);
                                            final C33721b0 c33721b0 = this.$navController;
                                            final DestinationViewModel destinationViewModel = this.$viewModel;
                                            Object objMo12199O = interfaceC3048a.mo12199O();
                                            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                                                objMo12199O = 
                                                /*  JADX ERROR: Method code generation error
                                                    jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0084: CONSTRUCTOR (r10v2 'objMo12199O' java.lang.Object) = 
                                                      (r7v2 'c33721b0' i7.b0 A[DONT_INLINE])
                                                      (r0v1 'destinationViewModel' com.expedia.destination.viewmodel.DestinationViewModel A[DONT_INLINE])
                                                     A[MD:(i7.b0, com.expedia.destination.viewmodel.DestinationViewModel):void (m)] (LINE:25) call: com.expedia.destination.navigation.o.<init>(i7.b0, com.expedia.destination.viewmodel.DestinationViewModel):void type: CONSTRUCTOR in method: com.expedia.destination.navigation.DestinationNavigationKt.DestinationNavigation.1.1.6.2.1.invoke(androidx.compose.runtime.a, int):void, file: classes5.dex
                                                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                                                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                                                    	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                                                    	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                                    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                    	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:298)
                                                    	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:277)
                                                    	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:410)
                                                    	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:335)
                                                    	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:301)
                                                    	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
                                                    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
                                                    	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                                                    	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:258)
                                                    Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.expedia.destination.navigation.o, state: NOT_LOADED
                                                    	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:304)
                                                    	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:807)
                                                    	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                                                    	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                                                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                                                    	... 25 more
                                                    */
                                                /*
                                                    this = this;
                                                    r0 = r17
                                                    r8 = r18
                                                    r1 = r19
                                                    r2 = r1 & 3
                                                    r3 = 2
                                                    if (r2 != r3) goto L16
                                                    boolean r2 = r8.mo12229d()
                                                    if (r2 != 0) goto L12
                                                    goto L16
                                                L12:
                                                    r8.mo12256p()
                                                    return
                                                L16:
                                                    boolean r2 = androidx.compose.runtime.C3049b.m12463J()
                                                    if (r2 == 0) goto L25
                                                    r2 = -1
                                                    java.lang.String r3 = "com.expedia.destination.navigation.DestinationNavigation.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DestinationNavigation.kt:221)"
                                                    r4 = 1348303826(0x505d7bd2, float:1.48635177E10)
                                                    androidx.compose.runtime.C3049b.m12472S(r4, r1, r2, r3)
                                                L25:
                                                    int r1 = com.expedia.bookings.androidcommon.C10001R.string.wishlist_wizard_heading
                                                    r2 = 0
                                                    java.lang.String r1 = p607t1.C71330i.m223057b(r1, r8, r2)
                                                    int r3 = com.expedia.bookings.androidcommon.C10001R.string.wishlist_wizard_inputTitle
                                                    java.lang.String r3 = p607t1.C71330i.m223057b(r3, r8, r2)
                                                    int r4 = com.expedia.bookings.androidcommon.C10001R.string.wishlist_wizard_button_label
                                                    java.lang.String r4 = p607t1.C71330i.m223057b(r4, r8, r2)
                                                    int r5 = com.expedia.bookings.androidcommon.C10001R.string.wishlist_wizard_clear
                                                    java.lang.String r5 = p607t1.C71330i.m223057b(r5, r8, r2)
                                                    ez1.n r9 = new ez1.n
                                                    int r6 = com.expedia.bookings.androidcommon.C10001R.string.wishlist_wizard_error_heading
                                                    java.lang.String r10 = p607t1.C71330i.m223057b(r6, r8, r2)
                                                    int r6 = com.expedia.bookings.androidcommon.C10001R.string.wishlist_wizard_error_paragraph
                                                    java.lang.String r11 = p607t1.C71330i.m223057b(r6, r8, r2)
                                                    int r6 = com.expedia.bookings.androidcommon.C10001R.string.wishlist_wizard_error_label
                                                    java.lang.String r12 = p607t1.C71330i.m223057b(r6, r8, r2)
                                                    r15 = 24
                                                    r16 = 0
                                                    r13 = 0
                                                    r14 = 0
                                                    r9.<init>(r10, r11, r12, r13, r14, r15, r16)
                                                    kotlin.jvm.functions.Function0<kotlin.Unit> r6 = r0.$callbackBackButton
                                                    r2 = -1352012126(0xffffffffaf69eea2, float:-2.1276006E-10)
                                                    r8.mo12271u(r2)
                                                    i7.b0 r2 = r0.$navController
                                                    boolean r2 = r8.mo12203Q(r2)
                                                    com.expedia.destination.viewmodel.DestinationViewModel r7 = r0.$viewModel
                                                    boolean r7 = r8.mo12203Q(r7)
                                                    r2 = r2 | r7
                                                    i7.b0 r7 = r0.$navController
                                                    com.expedia.destination.viewmodel.DestinationViewModel r0 = r0.$viewModel
                                                    java.lang.Object r10 = r8.mo12199O()
                                                    if (r2 != 0) goto L82
                                                    androidx.compose.runtime.a$a r2 = androidx.compose.runtime.InterfaceC3048a.INSTANCE
                                                    java.lang.Object r2 = r2.m12453a()
                                                    if (r10 != r2) goto L8a
                                                L82:
                                                    com.expedia.destination.navigation.o r10 = new com.expedia.destination.navigation.o
                                                    r10.<init>(r7, r0)
                                                    r8.mo12187I(r10)
                                                L8a:
                                                    r7 = r10
                                                    kotlin.jvm.functions.Function1 r7 = (kotlin.jvm.functions.Function1) r7
                                                    r8.mo12262r()
                                                    int r0 = ez1.WishlistErrorDialog.f94725f
                                                    int r0 = r0 << 15
                                                    r10 = 1
                                                    r2 = r3
                                                    r3 = r4
                                                    r4 = r5
                                                    r5 = r9
                                                    r9 = r0
                                                    r0 = 0
                                                    kotlin.C35820h0.m107081I(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
                                                    boolean r0 = androidx.compose.runtime.C3049b.m12463J()
                                                    if (r0 == 0) goto La7
                                                    androidx.compose.runtime.C3049b.m12471R()
                                                La7:
                                                    return
                                                */
                                                throw new UnsupportedOperationException("Method not decompiled: com.expedia.destination.navigation.DestinationNavigationKt$DestinationNavigation$1$1$6.C143312.AnonymousClass1.invoke(androidx.compose.runtime.a, int):void");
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
                                                C3049b.m12472S(-1925994350, i15, -1, "com.expedia.destination.navigation.DestinationNavigation.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DestinationNavigation.kt:217)");
                                            }
                                            C53482q.m167585a(C66903q.m209722U().m167645d(destinationViewModel2.getDestinationTrackingProviderFactory().createWizardProvider()), C76975c.m241308e(1348303826, true, new AnonymousClass1(function04, c33721b02, destinationViewModel2), interfaceC3048a2, 54), interfaceC3048a2, C53504v1.f214261i | 48);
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
                            C36207i.m108290b(NavHost, Screen.WishlistDestination.INSTANCE.getRoute(), C41062e.m123518e(C33730g.m100094a(ScreenKt.WISHLIST_DESTINATION_ARGUMENT_ID, new Function1() { // from class: com.expedia.destination.navigation.c
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return DestinationNavigationKt.DestinationNavigation$lambda$11$lambda$10$lambda$9(str, (C33742m) obj);
                                }
                            })), null, C76975c.m241306c(-2121197395, true, new Function3<C33744n, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.destination.navigation.DestinationNavigationKt$DestinationNavigation$1$1$8
                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(C33744n c33744n, InterfaceC3048a interfaceC3048a, Integer num) {
                                    invoke(c33744n, interfaceC3048a, num.intValue());
                                    return Unit.f159932a;
                                }

                                public final void invoke(C33744n navBackStackEntry, InterfaceC3048a interfaceC3048a, int i14) {
                                    Intrinsics.checkNotNullParameter(navBackStackEntry, "navBackStackEntry");
                                    if (C3049b.m12463J()) {
                                        C3049b.m12472S(-2121197395, i14, -1, "com.expedia.destination.navigation.DestinationNavigation.<anonymous>.<anonymous>.<anonymous> (DestinationNavigation.kt:264)");
                                    }
                                    Unit unit = Unit.f159932a;
                                    interfaceC3048a.mo12271u(60277925);
                                    boolean zMo12268t = interfaceC3048a.mo12268t(function1);
                                    Function1<Boolean, Unit> function14 = function1;
                                    Object objMo12199O = interfaceC3048a.mo12199O();
                                    if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                                        objMo12199O = new DestinationNavigationKt$DestinationNavigation$1$1$8$1$1(function14, null);
                                        interfaceC3048a.mo12187I(objMo12199O);
                                    }
                                    interfaceC3048a.mo12262r();
                                    C90423g0.m167427g(unit, (Function2) objMo12199O, interfaceC3048a, 6);
                                    DestinationNavigationKt.ChangeSystemBars(z14, interfaceC3048a, 0);
                                    Bundle arguments = navBackStackEntry.getArguments();
                                    final String string = arguments != null ? arguments.getString(ScreenKt.WISHLIST_DESTINATION_ARGUMENT_ID) : null;
                                    final DestinationViewModel destinationViewModel2 = destinationViewModel;
                                    final Function0<Unit> function04 = function03;
                                    final C33721b0 c33721b02 = c33721b0;
                                    final Function2<Boolean, String, Unit> function22 = function2;
                                    kotlin.Function0.m31516e(C76975c.m241308e(563469651, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.destination.navigation.DestinationNavigationKt$DestinationNavigation$1$1$8.2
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
                                                C3049b.m12472S(563469651, i15, -1, "com.expedia.destination.navigation.DestinationNavigation.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DestinationNavigation.kt:271)");
                                            }
                                            C53504v1<InterfaceC74591w> c53504v1M167645d = C66903q.m209722U().m167645d(destinationViewModel2.getDestinationTrackingProviderFactory().createDestinationProvider(string));
                                            final String str3 = string;
                                            final Function0<Unit> function05 = function04;
                                            final DestinationViewModel destinationViewModel3 = destinationViewModel2;
                                            final C33721b0 c33721b03 = c33721b02;
                                            final Function2<Boolean, String, Unit> function23 = function22;
                                            C53482q.m167585a(c53504v1M167645d, C76975c.m241308e(-457199469, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.destination.navigation.DestinationNavigationKt.DestinationNavigation.1.1.8.2.1
                                                @Override // kotlin.jvm.functions.Function2
                                                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a3, Integer num) {
                                                    invoke(interfaceC3048a3, num.intValue());
                                                    return Unit.f159932a;
                                                }

                                                public final void invoke(InterfaceC3048a interfaceC3048a3, int i16) {
                                                    if ((i16 & 3) == 2 && interfaceC3048a3.mo12229d()) {
                                                        interfaceC3048a3.mo12256p();
                                                        return;
                                                    }
                                                    if (C3049b.m12463J()) {
                                                        C3049b.m12472S(-457199469, i16, -1, "com.expedia.destination.navigation.DestinationNavigation.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DestinationNavigation.kt:275)");
                                                    }
                                                    String str4 = str3;
                                                    Function0<Unit> function06 = function05;
                                                    final C33721b0 c33721b04 = c33721b03;
                                                    final Function2<Boolean, String, Unit> function24 = function23;
                                                    InterfaceC45644m0 interfaceC45644m0 = new InterfaceC45644m0() { // from class: com.expedia.destination.navigation.DestinationNavigationKt.DestinationNavigation.1.1.8.2.1.1
                                                        @Override // ly1.InterfaceC45644m0
                                                        @NoTestCoverageGenerated
                                                        public void onLinkClicked(EnumC45615c target, String uri) {
                                                            Intrinsics.checkNotNullParameter(target, "target");
                                                            Intrinsics.checkNotNullParameter(uri, "uri");
                                                            DestinationNavigationKt.handleTravelGuideDestination(c33721b04, uri, target == EnumC45615c.f183200e, function24);
                                                        }
                                                    };
                                                    DestinationViewModel destinationViewModel4 = destinationViewModel3;
                                                    WishlistDestinationScreenKt.WishlistDestinationScreen(str4, function06, interfaceC45644m0, destinationViewModel4, destinationViewModel4.generatePropertyRecommendationsQueryParams(str3), interfaceC3048a3, 0);
                                                    if (C3049b.m12463J()) {
                                                        C3049b.m12471R();
                                                    }
                                                }
                                            }, interfaceC3048a2, 54), interfaceC3048a2, C53504v1.f214261i | 48);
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
                            C36207i.m108290b(NavHost, Screen.WishlistSeeAllDestinations.INSTANCE.getRoute(), null, null, C76975c.m241306c(368266606, true, new Function3<C33744n, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.destination.navigation.DestinationNavigationKt$DestinationNavigation$1$1$9
                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(C33744n c33744n, InterfaceC3048a interfaceC3048a, Integer num) {
                                    invoke(c33744n, interfaceC3048a, num.intValue());
                                    return Unit.f159932a;
                                }

                                public final void invoke(C33744n it, InterfaceC3048a interfaceC3048a, int i14) {
                                    Intrinsics.checkNotNullParameter(it, "it");
                                    if (C3049b.m12463J()) {
                                        C3049b.m12472S(368266606, i14, -1, "com.expedia.destination.navigation.DestinationNavigation.<anonymous>.<anonymous>.<anonymous> (DestinationNavigation.kt:300)");
                                    }
                                    Unit unit = Unit.f159932a;
                                    interfaceC3048a.mo12271u(60331109);
                                    boolean zMo12268t = interfaceC3048a.mo12268t(function1);
                                    Function1<Boolean, Unit> function14 = function1;
                                    Object objMo12199O = interfaceC3048a.mo12199O();
                                    if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                                        objMo12199O = new DestinationNavigationKt$DestinationNavigation$1$1$9$1$1(function14, null);
                                        interfaceC3048a.mo12187I(objMo12199O);
                                    }
                                    interfaceC3048a.mo12262r();
                                    C90423g0.m167427g(unit, (Function2) objMo12199O, interfaceC3048a, 6);
                                    DestinationNavigationKt.ChangeSystemBars(z14, interfaceC3048a, 0);
                                    final DestinationViewModel destinationViewModel2 = destinationViewModel;
                                    final C33721b0 c33721b02 = c33721b0;
                                    final Function0<Unit> function04 = function0;
                                    final Function0<Unit> function05 = function03;
                                    kotlin.Function0.m31516e(C76975c.m241308e(-1242033644, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.destination.navigation.DestinationNavigationKt$DestinationNavigation$1$1$9.2

                                        /* compiled from: DestinationNavigation.kt */
                                        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                                        @SourceDebugExtension
                                        /* renamed from: com.expedia.destination.navigation.DestinationNavigationKt$DestinationNavigation$1$1$9$2$1, reason: invalid class name */
                                        public static final class AnonymousClass1 implements Function2<InterfaceC3048a, Integer, Unit> {
                                            final /* synthetic */ Function0<Unit> $callbackBackButton;
                                            final /* synthetic */ C33721b0 $navController;
                                            final /* synthetic */ Function0<Unit> $onFinish;
                                            final /* synthetic */ DestinationViewModel $viewModel;

                                            public AnonymousClass1(DestinationViewModel destinationViewModel, C33721b0 c33721b0, Function0<Unit> function0, Function0<Unit> function02) {
                                                this.$viewModel = destinationViewModel;
                                                this.$navController = c33721b0;
                                                this.$callbackBackButton = function0;
                                                this.$onFinish = function02;
                                            }

                                            /* JADX INFO: Access modifiers changed from: private */
                                            public static final Unit invoke$lambda$1$lambda$0(C33721b0 c33721b0, String it) {
                                                Intrinsics.checkNotNullParameter(it, "it");
                                                DestinationNavigationKt.navigateToWizardScreen(c33721b0);
                                                return Unit.f159932a;
                                            }

                                            /* JADX INFO: Access modifiers changed from: private */
                                            public static final Unit invoke$lambda$3$lambda$2(C33721b0 c33721b0, String it) {
                                                Intrinsics.checkNotNullParameter(it, "it");
                                                DestinationNavigationKt.navigateTotDestinationScreenFromExpandedList(c33721b0, it);
                                                return Unit.f159932a;
                                            }

                                            /* JADX INFO: Access modifiers changed from: private */
                                            public static final Unit invoke$lambda$5$lambda$4(DestinationViewModel destinationViewModel) {
                                                destinationViewModel.refreshFullSheet();
                                                return Unit.f159932a;
                                            }

                                            /* JADX INFO: Access modifiers changed from: private */
                                            public static final Unit invoke$lambda$7$lambda$6(Function0 function0) {
                                                function0.invoke();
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
                                                    C3049b.m12472S(2032264532, i14, -1, "com.expedia.destination.navigation.DestinationNavigation.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DestinationNavigation.kt:309)");
                                                }
                                                AbstractC76863d abstractC76863d = (AbstractC76863d) C53493s2.m167615b(this.$viewModel.getFlowExpandedList(), null, interfaceC3048a, 0, 1).getValue();
                                                if (abstractC76863d instanceof AbstractC76863d.Error) {
                                                    interfaceC3048a.mo12271u(1040875510);
                                                    interfaceC3048a.mo12262r();
                                                } else if (abstractC76863d instanceof AbstractC76863d.Loading) {
                                                    interfaceC3048a.mo12271u(-1351895066);
                                                    C28612v1.m85205k(interfaceC3048a, 0);
                                                    interfaceC3048a.mo12262r();
                                                } else {
                                                    if (!(abstractC76863d instanceof AbstractC76863d.Success)) {
                                                        interfaceC3048a.mo12271u(-1351897664);
                                                        interfaceC3048a.mo12262r();
                                                        throw new NoWhenBranchMatchedException();
                                                    }
                                                    interfaceC3048a.mo12271u(1041023442);
                                                    this.$viewModel.refreshFullSheet();
                                                    DestinationWishList destinationWishListM92773h = C31114a.m92773h((DestinationWishListResponse) ((AbstractC76863d.Success) abstractC76863d).mo240752a());
                                                    interfaceC3048a.mo12271u(-1351884364);
                                                    boolean zMo12203Q = interfaceC3048a.mo12203Q(this.$navController);
                                                    final C33721b0 c33721b0 = this.$navController;
                                                    Object objMo12199O = interfaceC3048a.mo12199O();
                                                    if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                                                        objMo12199O = 
                                                        /*  JADX ERROR: Method code generation error
                                                            jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x008c: CONSTRUCTOR (r2v2 'objMo12199O' java.lang.Object) = (r1v2 'c33721b0' i7.b0 A[DONT_INLINE]) A[MD:(i7.b0):void (m)] (LINE:13) call: com.expedia.destination.navigation.p.<init>(i7.b0):void type: CONSTRUCTOR in method: com.expedia.destination.navigation.DestinationNavigationKt.DestinationNavigation.1.1.9.2.1.invoke(androidx.compose.runtime.a, int):void, file: classes5.dex
                                                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                                                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                                                            	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                                                            	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                                            	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:140)
                                                            	at jadx.core.codegen.RegionGen.connectElseIf(RegionGen.java:157)
                                                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:136)
                                                            	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                            	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:298)
                                                            	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:277)
                                                            	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:410)
                                                            	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:335)
                                                            	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:301)
                                                            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
                                                            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
                                                            	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                                                            	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:258)
                                                            Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.expedia.destination.navigation.p, state: NOT_LOADED
                                                            	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:304)
                                                            	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:807)
                                                            	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                                                            	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                                                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                                                            	... 37 more
                                                            */
                                                        /*
                                                            Method dump skipped, instructions count: 315
                                                            To view this dump add '--comments-level debug' option
                                                        */
                                                        throw new UnsupportedOperationException("Method not decompiled: com.expedia.destination.navigation.DestinationNavigationKt$DestinationNavigation$1$1$9.C143332.AnonymousClass1.invoke(androidx.compose.runtime.a, int):void");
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
                                                        C3049b.m12472S(-1242033644, i15, -1, "com.expedia.destination.navigation.DestinationNavigation.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DestinationNavigation.kt:305)");
                                                    }
                                                    C53482q.m167585a(C66903q.m209722U().m167645d(destinationViewModel2.getDestinationTrackingProviderFactory().createSeeFullWishlistProvider()), C76975c.m241308e(2032264532, true, new AnonymousClass1(destinationViewModel2, c33721b02, function04, function05), interfaceC3048a2, 54), interfaceC3048a2, C53504v1.f214261i | 48);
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
                                    return Unit.f159932a;
                                }

                                /* JADX INFO: Access modifiers changed from: private */
                                public static final Unit DestinationNavigation$lambda$11$lambda$10$lambda$7(String str, C33742m navArgument) {
                                    Intrinsics.checkNotNullParameter(navArgument, "$this$navArgument");
                                    navArgument.m100205d(AbstractC33731g0.f127391m);
                                    navArgument.m100203b(str);
                                    navArgument.m100204c(true);
                                    return Unit.f159932a;
                                }

                                /* JADX INFO: Access modifiers changed from: private */
                                public static final Unit DestinationNavigation$lambda$11$lambda$10$lambda$8(C33742m navArgument) {
                                    Intrinsics.checkNotNullParameter(navArgument, "$this$navArgument");
                                    navArgument.m100205d(AbstractC33731g0.f127391m);
                                    navArgument.m100204c(true);
                                    return Unit.f159932a;
                                }

                                /* JADX INFO: Access modifiers changed from: private */
                                public static final Unit DestinationNavigation$lambda$11$lambda$10$lambda$9(String str, C33742m navArgument) {
                                    Intrinsics.checkNotNullParameter(navArgument, "$this$navArgument");
                                    navArgument.m100205d(AbstractC33731g0.f127391m);
                                    navArgument.m100203b(str);
                                    navArgument.m100204c(true);
                                    return Unit.f159932a;
                                }

                                /* JADX INFO: Access modifiers changed from: private */
                                public static final Unit DestinationNavigation$lambda$12(String str, String str2, boolean z14, Function0 function0, Function2 function2, DestinationViewModel destinationViewModel, Function1 function1, Function0 function02, Function0 function03, int i14, InterfaceC3048a interfaceC3048a, int i15) {
                                    DestinationNavigation(str, str2, z14, function0, function2, destinationViewModel, function1, function02, function03, interfaceC3048a, C53512x1.m167679a(i14 | 1));
                                    return Unit.f159932a;
                                }

                                /* JADX INFO: Access modifiers changed from: private */
                                public static final Unit DestinationNavigation$lambda$4$lambda$3(DestinationViewModel destinationViewModel, Context context, String deeplink) {
                                    Intrinsics.checkNotNullParameter(deeplink, "deeplink");
                                    DeepLinkActionHandler.DefaultImpls.handleDeepLink$default(destinationViewModel.getDeepLinkActionHandler(), deeplink, context, false, 4, null);
                                    return Unit.f159932a;
                                }

                                /* JADX INFO: Access modifiers changed from: private */
                                public static final Unit DestinationNavigation$lambda$6$lambda$5(DestinationViewModel destinationViewModel, Context context, LoginResultHandler loginHandler) {
                                    Intrinsics.checkNotNullParameter(loginHandler, "loginHandler");
                                    destinationViewModel.wishlistToggleSignIn(loginHandler, context);
                                    return Unit.f159932a;
                                }

                                /* JADX INFO: Access modifiers changed from: private */
                                public static final void handleTravelGuideDestination(C33747p c33747p, String str, boolean z14, Function2<? super Boolean, ? super String, Unit> function2) {
                                    if (StringsKt.m130339n0(str)) {
                                        return;
                                    }
                                    if (StringsKt.m130301U(str, PublishArticleEntitiesUseCase.DISCOVER_DESTINATIONS_PATH, false, 2, null)) {
                                        navigateToDiscoverDestinations(c33747p);
                                    } else if (StringsKt.m130301U(str, "native-travel-guide-poc", false, 2, null)) {
                                        navigateToTravelGuide(c33747p, str);
                                    } else {
                                        function2.invoke(Boolean.valueOf(z14), str);
                                    }
                                }

                                /* JADX INFO: Access modifiers changed from: private */
                                public static final void navigateToDestinationCategory(C33747p c33747p, String str) {
                                    if (StringsKt.m130339n0(str)) {
                                        return;
                                    }
                                    C33747p.m100233b0(c33747p, C41405k.m130407J(Screen.DestinationCategory.INSTANCE.getRoute(), "{categoryId}", str, false, 4, null), null, null, 6, null);
                                }

                                private static final void navigateToDiscoverDestinations(C33747p c33747p) {
                                    C33747p.m100233b0(c33747p, Screen.DiscoverDestinations.INSTANCE.getRoute(), null, null, 6, null);
                                }

                                /* JADX INFO: Access modifiers changed from: private */
                                public static final void navigateToTravelGuide(C33747p c33747p, String str) {
                                    if (StringsKt.m130339n0(str)) {
                                        return;
                                    }
                                    C33747p.m100233b0(c33747p, C41405k.m130407J(Screen.TravelGuide.INSTANCE.getRoute(), "{placeId}", StringsKt.m130328h1(str, '/', null, 2, null), false, 4, null), null, null, 6, null);
                                }

                                /* JADX INFO: Access modifiers changed from: private */
                                public static final void navigateToWishListDestinationScreen(C33747p c33747p, String str, DestinationViewModel destinationViewModel) {
                                    if (StringsKt.m130339n0(str)) {
                                        return;
                                    }
                                    destinationViewModel.mutate(str);
                                    C33747p.m100233b0(c33747p, C41405k.m130407J(Screen.WishlistDestination.INSTANCE.getRoute(), "{wishlist_destination}", str, false, 4, null), null, null, 6, null);
                                }

                                /* JADX INFO: Access modifiers changed from: private */
                                public static final void navigateToWizardScreen(C33747p c33747p) {
                                    C33747p.m100233b0(c33747p, Screen.WishlistWizard.INSTANCE.getRoute(), null, null, 6, null);
                                }

                                /* JADX INFO: Access modifiers changed from: private */
                                public static final void navigateTotDestinationScreenFromExpandedList(C33747p c33747p, String str) {
                                    if (StringsKt.m130339n0(str)) {
                                        return;
                                    }
                                    C33747p.m100233b0(c33747p, C41405k.m130407J(Screen.WishlistDestination.INSTANCE.getRoute(), "{wishlist_destination}", StringsKt.m130328h1(str, '=', null, 2, null), false, 4, null), null, null, 6, null);
                                }
                            }
