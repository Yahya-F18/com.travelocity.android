package com.expedia.packages.navigation.routing;

import com.expedia.cars.utils.Navigation;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ScreenRoute.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0002\u001aS\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003*\u0002H\u000222\u0010\u0004\u001a\u001a\u0012\u0016\b\u0001\u0012\u0012\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u00060\u0005\"\u0012\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u0006¢\u0006\u0002\u0010\t¨\u0006\n"}, m122960d2 = {"generatePath", "Lcom/expedia/packages/navigation/routing/NavigableRoute;", "R", "Lcom/expedia/packages/navigation/routing/ScreenRoute;", Navigation.CAR_SEARCH_PARAMS, "", "Lkotlin/Pair;", "", "", "(Lcom/expedia/packages/navigation/routing/ScreenRoute;[Lkotlin/Pair;)Lcom/expedia/packages/navigation/routing/NavigableRoute;", "packages_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class ScreenRouteKt {
    @NotNull
    public static final <R extends ScreenRoute> NavigableRoute<R> generatePath(@NotNull R r14, @NotNull Pair<String, ? extends Object>... params) {
        Intrinsics.checkNotNullParameter(r14, "<this>");
        Intrinsics.checkNotNullParameter(params, "params");
        return (NavigableRoute<R>) new NavigableRoute<R>(r14, params) { // from class: com.expedia.packages.navigation.routing.ScreenRouteKt.generatePath.1
            private final String path;

            /* JADX INFO: Incorrect field signature: TR; */
            private final ScreenRoute screenRoute;

            /* JADX WARN: Incorrect types in method signature: (TR;[Lkotlin/Pair<Ljava/lang/String;+Ljava/lang/Object;>;)V */
            {
                this.screenRoute = r14;
                this.path = r14.getRouteDefinition().getFormattedRoutePath(params);
            }

            @Override // com.expedia.packages.navigation.routing.NavigableRoute
            public String getPath() {
                return this.path;
            }

            /* JADX WARN: Incorrect return type in method signature: ()TR; */
            @Override // com.expedia.packages.navigation.routing.NavigableRoute
            public ScreenRoute getScreenRoute() {
                return this.screenRoute;
            }
        };
    }
}
