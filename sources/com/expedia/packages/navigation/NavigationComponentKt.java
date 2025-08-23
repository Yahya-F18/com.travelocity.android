package com.expedia.packages.navigation;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.packages.common.BaseViewModel;
import com.expedia.packages.navigation.routing.ScreenRoute;
import com.google.android.libraries.places.api.model.PlaceTypes;
import kotlin.C33744n;
import kotlin.C33747p;
import kotlin.C33756y;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p338j7.C36207i;
import p338j7.C36209k;
import p658v0.C76975c;

/* compiled from: NavigationComponent.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a8\u0010\t\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0017\u0010\b\u001a\u0013\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0002\b\u0007H\u0001¢\u0006\u0004\b\t\u0010\n\u001aE\u0010\u0010\u001a\u00020\u0006*\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00022\u0014\b\u0004\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00060\u0004H\u0080\bø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a@\u0010\u0013\u001a\u00020\u0006*\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u00002\u0017\u0010\b\u001a\u0013\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0002\b\u0007H\u0080\bø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u001b\u0010\u0016\u001a\u00020\u000e*\u00020\u00152\u0006\u0010\u000b\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0016\u0010\u0017\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0018"}, m122960d2 = {"Lcom/expedia/packages/navigation/routing/ScreenRoute;", "startRoute", "Lcom/expedia/packages/navigation/NavigationController;", "navigationController", "Lkotlin/Function1;", "Li7/y;", "", "Lkotlin/ExtensionFunctionType;", "builder", "NavigationComponent", "(Lcom/expedia/packages/navigation/routing/ScreenRoute;Lcom/expedia/packages/navigation/NavigationController;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", PlaceTypes.ROUTE, "Lcom/expedia/packages/common/BaseViewModel;", "viewModel", "Li7/n;", "content", "composable", "(Li7/y;Lcom/expedia/packages/navigation/routing/ScreenRoute;Lcom/expedia/packages/common/BaseViewModel;Lcom/expedia/packages/navigation/NavigationController;Lkotlin/jvm/functions/Function3;)V", "startDestination", "navigation", "(Li7/y;Lcom/expedia/packages/navigation/routing/ScreenRoute;Lcom/expedia/packages/navigation/routing/ScreenRoute;Lkotlin/jvm/functions/Function1;)V", "Li7/p;", "getBackStackEntry", "(Li7/p;Lcom/expedia/packages/navigation/routing/ScreenRoute;)Li7/n;", "packages_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class NavigationComponentKt {
    public static final void NavigationComponent(@NotNull final ScreenRoute startRoute, @NotNull final NavigationController navigationController, @NotNull Function1<? super C33756y, Unit> builder, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final Function1<? super C33756y, Unit> function1;
        Intrinsics.checkNotNullParameter(startRoute, "startRoute");
        Intrinsics.checkNotNullParameter(navigationController, "navigationController");
        Intrinsics.checkNotNullParameter(builder, "builder");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1622071202);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(startRoute) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(navigationController) : interfaceC3048aMo12172C.mo12203Q(navigationController) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(builder) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            function1 = builder;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1622071202, i15, -1, "com.expedia.packages.navigation.NavigationComponent (NavigationComponent.kt:17)");
            }
            function1 = builder;
            C36209k.m108300b(navigationController.getNavHostController(), startRoute.getRouteDefinition().getRoutePath(), null, null, function1, interfaceC3048aMo12172C, (i15 << 6) & 57344, 12);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.packages.navigation.a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return NavigationComponentKt.NavigationComponent$lambda$0(startRoute, navigationController, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NavigationComponent$lambda$0(ScreenRoute screenRoute, NavigationController navigationController, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        NavigationComponent(screenRoute, navigationController, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    public static final void composable(@NotNull C33756y c33756y, @NotNull ScreenRoute route, @NotNull final BaseViewModel viewModel, @NotNull final NavigationController navigationController, @NotNull final Function3<? super C33744n, ? super InterfaceC3048a, ? super Integer, Unit> content) {
        Intrinsics.checkNotNullParameter(c33756y, "<this>");
        Intrinsics.checkNotNullParameter(route, "route");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(navigationController, "navigationController");
        Intrinsics.checkNotNullParameter(content, "content");
        C36207i.m108290b(c33756y, route.getRouteDefinition().getRoutePath(), route.getRouteDefinition().getNavArguments(), null, C76975c.m241306c(1285913621, true, new Function3<C33744n, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.packages.navigation.NavigationComponentKt.composable.1
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(C33744n c33744n, InterfaceC3048a interfaceC3048a, Integer num) {
                invoke(c33744n, interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(C33744n navBackStackEntry, InterfaceC3048a interfaceC3048a, int i14) {
                Intrinsics.checkNotNullParameter(navBackStackEntry, "navBackStackEntry");
                if (C3049b.m12463J()) {
                    C3049b.m12472S(1285913621, i14, -1, "com.expedia.packages.navigation.composable.<anonymous> (NavigationComponent.kt:35)");
                }
                viewModel.setNavigationController(navigationController);
                content.invoke(navBackStackEntry, interfaceC3048a, Integer.valueOf(i14 & 14));
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }), 4, null);
    }

    @NotNull
    public static final C33744n getBackStackEntry(@NotNull C33747p c33747p, @NotNull ScreenRoute route) {
        Intrinsics.checkNotNullParameter(c33747p, "<this>");
        Intrinsics.checkNotNullParameter(route, "route");
        return c33747p.m100308y(route.getRouteDefinition().getRoutePath());
    }

    public static final void navigation(@NotNull C33756y c33756y, @NotNull ScreenRoute startDestination, @NotNull ScreenRoute route, @NotNull Function1<? super C33756y, Unit> builder) {
        Intrinsics.checkNotNullParameter(c33756y, "<this>");
        Intrinsics.checkNotNullParameter(startDestination, "startDestination");
        Intrinsics.checkNotNullParameter(route, "route");
        Intrinsics.checkNotNullParameter(builder, "builder");
        C33756y c33756y2 = new C33756y(c33756y.getProvider(), startDestination.getRouteDefinition().getRoutePath(), route.getRouteDefinition().getRoutePath());
        builder.invoke(c33756y2);
        c33756y.m100427e(c33756y2);
    }
}
