package com.expedia.packages.navigation;

import com.expedia.packages.navigation.routing.NavigableRoute;
import com.expedia.packages.navigation.routing.ScreenRoute;
import kotlin.C33721b0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;

/* compiled from: NavigationController.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J(\u0010\n\u001a\u00020\t\"\b\b\u0000\u0010\u0006*\u00020\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007H¦@¢\u0006\u0004\b\n\u0010\u000bJ@\u0010\u000f\u001a\u00020\t\"\b\b\u0000\u0010\f*\u00020\u0005\"\b\b\u0001\u0010\r*\u00020\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00072\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00010\u0007H¦@¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/packages/navigation/NavigationController;", "", "Li7/b0;", "getNavController", "()Li7/b0;", "Lcom/expedia/packages/navigation/routing/ScreenRoute;", "T", "Lcom/expedia/packages/navigation/routing/NavigableRoute;", "destinationRoute", "", "navigateTo", "(Lcom/expedia/packages/navigation/routing/NavigableRoute;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "R", "PR", "parentRoute", "navigateBackTo", "(Lcom/expedia/packages/navigation/routing/NavigableRoute;Lcom/expedia/packages/navigation/routing/NavigableRoute;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public interface NavigationController {
    @NotNull
    C33721b0 getNavController();

    <R extends ScreenRoute, PR extends ScreenRoute> Object navigateBackTo(@NotNull NavigableRoute<R> navigableRoute, @NotNull NavigableRoute<PR> navigableRoute2, @NotNull Continuation<? super Unit> continuation);

    <T extends ScreenRoute> Object navigateTo(@NotNull NavigableRoute<T> navigableRoute, @NotNull Continuation<? super Unit> continuation);
}
