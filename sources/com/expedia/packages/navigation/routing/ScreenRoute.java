package com.expedia.packages.navigation.routing;

import android.net.Uri;
import com.expedia.cars.utils.Navigation;
import com.expedia.packages.navigation.routing.ScreenRoute;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.C33728f;
import kotlin.C33730g;
import kotlin.C33742m;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.C41077t;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: ScreenRoute.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b'\u0018\u00002\u00020\u0001:\u0001\bB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, m122960d2 = {"Lcom/expedia/packages/navigation/routing/ScreenRoute;", "", "routeDefinition", "Lcom/expedia/packages/navigation/routing/ScreenRoute$Definition;", "<init>", "(Lcom/expedia/packages/navigation/routing/ScreenRoute$Definition;)V", "getRouteDefinition", "()Lcom/expedia/packages/navigation/routing/ScreenRoute$Definition;", "Definition", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public abstract class ScreenRoute {
    public static final int $stable = 8;

    @NotNull
    private final Definition routeDefinition;

    public ScreenRoute(@NotNull Definition routeDefinition) {
        Intrinsics.checkNotNullParameter(routeDefinition, "routeDefinition");
        this.routeDefinition = routeDefinition;
    }

    @NotNull
    public final Definition getRouteDefinition() {
        return this.routeDefinition;
    }

    /* compiled from: ScreenRoute.kt */
    @Metadata(m122959d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B<\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012+\b\u0002\u0010\n\u001a%\u0012!\u0012\u001f\u0012\u0004\u0012\u00020\u0002\u0012\u0015\u0012\u0013\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0002\b\t0\u00050\u0004¢\u0006\u0004\b\u000b\u0010\fJ0\u0010\u0010\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u00022\u0017\u0010\u000f\u001a\u0013\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0\u0006¢\u0006\u0002\b\tH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÂ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\u0002¢\u0006\u0004\b\u0014\u0010\u0013J\u0013\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0004¢\u0006\u0004\b\u0016\u0010\u0017J7\u0010\u001b\u001a\u00020\u0002\"\b\b\u0000\u0010\u0018*\u00020\u00012\u001e\u0010\u001a\u001a\u001a\u0012\u0016\b\u0001\u0012\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0018\u00010\u00050\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ3\u0010\u001d\u001a%\u0012!\u0012\u001f\u0012\u0004\u0012\u00020\u0002\u0012\u0015\u0012\u0013\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0002\b\t0\u00050\u0004HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u0017JG\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022+\b\u0002\u0010\n\u001a%\u0012!\u0012\u001f\u0012\u0004\u0012\u00020\u0002\u0012\u0015\u0012\u0013\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0002\b\t0\u00050\u0004HÆ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b \u0010\u0013J\u0010\u0010\"\u001a\u00020!HÖ\u0001¢\u0006\u0004\b\"\u0010#J\u001a\u0010&\u001a\u00020%2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b&\u0010'R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010(R:\u0010\n\u001a%\u0012!\u0012\u001f\u0012\u0004\u0012\u00020\u0002\u0012\u0015\u0012\u0013\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0002\b\t0\u00050\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010)\u001a\u0004\b*\u0010\u0017¨\u0006+"}, m122960d2 = {"Lcom/expedia/packages/navigation/routing/ScreenRoute$Definition;", "", "", "routePath", "", "Lkotlin/Pair;", "Lkotlin/Function1;", "Lcom/expedia/packages/navigation/routing/ArgumentOptions;", "", "Lkotlin/ExtensionFunctionType;", "argumentKeys", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "path", "Landroid/net/Uri$Builder;", "block", "uriBuilder", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Ljava/lang/String;", "component1", "()Ljava/lang/String;", "getRoutePath", "Li7/f;", "getNavArguments", "()Ljava/util/List;", "T", "", Navigation.CAR_SEARCH_PARAMS, "getFormattedRoutePath", "([Lkotlin/Pair;)Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/util/List;)Lcom/expedia/packages/navigation/routing/ScreenRoute$Definition;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "Ljava/util/List;", "getArgumentKeys", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    public static final /* data */ class Definition {
        public static final int $stable = 8;

        @NotNull
        private final List<Pair<String, Function1<ArgumentOptions, Unit>>> argumentKeys;

        @NotNull
        private final String routePath;

        /* JADX WARN: Multi-variable type inference failed */
        public Definition(@NotNull String routePath, @NotNull List<? extends Pair<String, ? extends Function1<? super ArgumentOptions, Unit>>> argumentKeys) {
            Intrinsics.checkNotNullParameter(routePath, "routePath");
            Intrinsics.checkNotNullParameter(argumentKeys, "argumentKeys");
            this.routePath = routePath;
            this.argumentKeys = argumentKeys;
        }

        /* renamed from: component1, reason: from getter */
        private final String getRoutePath() {
            return this.routePath;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Definition copy$default(Definition definition, String str, List list, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = definition.routePath;
            }
            if ((i14 & 2) != 0) {
                list = definition.argumentKeys;
            }
            return definition.copy(str, list);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Uri.Builder getFormattedRoutePath$lambda$6(Definition definition, Map map, Uri.Builder uriBuilder) {
            Intrinsics.checkNotNullParameter(uriBuilder, "$this$uriBuilder");
            Iterator<T> it = definition.argumentKeys.iterator();
            while (it.hasNext()) {
                Pair pair = (Pair) it.next();
                Object obj = map.get(pair.m122970e());
                if (obj != null) {
                    uriBuilder.appendQueryParameter((String) pair.m122970e(), obj.toString());
                }
            }
            return uriBuilder;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit getNavArguments$lambda$3$lambda$2(ArgumentOptions argumentOptions, C33742m navArgument) {
            Intrinsics.checkNotNullParameter(navArgument, "$this$navArgument");
            navArgument.m100205d(argumentOptions.getType());
            if (argumentOptions.getOptional()) {
                navArgument.m100204c(true);
                navArgument.m100203b(null);
            }
            return Unit.f159932a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Uri.Builder getRoutePath$lambda$1(Definition definition, Uri.Builder uriBuilder) {
            Intrinsics.checkNotNullParameter(uriBuilder, "$this$uriBuilder");
            Iterator<T> it = definition.argumentKeys.iterator();
            while (it.hasNext()) {
                Pair pair = (Pair) it.next();
                uriBuilder.appendQueryParameter((String) pair.m122970e(), "{" + pair.m122970e() + "}");
            }
            return uriBuilder;
        }

        private final String uriBuilder(String path, Function1<? super Uri.Builder, Uri.Builder> block) {
            Uri.Builder builderAppendEncodedPath = new Uri.Builder().appendEncodedPath(path);
            Intrinsics.checkNotNullExpressionValue(builderAppendEncodedPath, "appendEncodedPath(...)");
            String string = block.invoke(builderAppendEncodedPath).build().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return StringsKt.m130282F0(string, new IntRange(0, 0)).toString();
        }

        @NotNull
        public final List<Pair<String, Function1<ArgumentOptions, Unit>>> component2() {
            return this.argumentKeys;
        }

        @NotNull
        public final Definition copy(@NotNull String routePath, @NotNull List<? extends Pair<String, ? extends Function1<? super ArgumentOptions, Unit>>> argumentKeys) {
            Intrinsics.checkNotNullParameter(routePath, "routePath");
            Intrinsics.checkNotNullParameter(argumentKeys, "argumentKeys");
            return new Definition(routePath, argumentKeys);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Definition)) {
                return false;
            }
            Definition definition = (Definition) other;
            return Intrinsics.m123810e(this.routePath, definition.routePath) && Intrinsics.m123810e(this.argumentKeys, definition.argumentKeys);
        }

        @NotNull
        public final List<Pair<String, Function1<ArgumentOptions, Unit>>> getArgumentKeys() {
            return this.argumentKeys;
        }

        @NotNull
        public final <T> String getFormattedRoutePath(@NotNull Pair<String, ? extends T>[] params) {
            Intrinsics.checkNotNullParameter(params, "params");
            ArrayList arrayList = new ArrayList();
            int length = params.length;
            for (int i14 = 0; i14 < length; i14++) {
                Pair<String, ? extends T> pair = params[i14];
                Pair pairM122991a = pair != null ? TuplesKt.m122991a(pair.m122970e(), pair.m122971f()) : null;
                if (pairM122991a != null) {
                    arrayList.add(pairM122991a);
                }
            }
            final Map mapM123602v = C41077t.m123602v(arrayList);
            return uriBuilder(this.routePath, new Function1() { // from class: j83.c
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ScreenRoute.Definition.getFormattedRoutePath$lambda$6(this.f139200d, mapM123602v, (Uri.Builder) obj);
                }
            });
        }

        @NotNull
        public final List<C33728f> getNavArguments() {
            List<Pair<String, Function1<ArgumentOptions, Unit>>> list = this.argumentKeys;
            ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                Pair pair = (Pair) it.next();
                final ArgumentOptions argumentOptions = new ArgumentOptions(null, false, 3, null);
                ((Function1) pair.m122971f()).invoke(argumentOptions);
                arrayList.add(C33730g.m100094a((String) pair.m122970e(), new Function1() { // from class: j83.b
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ScreenRoute.Definition.getNavArguments$lambda$3$lambda$2(argumentOptions, (C33742m) obj);
                    }
                }));
            }
            return arrayList;
        }

        @NotNull
        public final String getRoutePath() {
            return uriBuilder(this.routePath, new Function1() { // from class: j83.a
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ScreenRoute.Definition.getRoutePath$lambda$1(this.f139198d, (Uri.Builder) obj);
                }
            });
        }

        public int hashCode() {
            return (this.routePath.hashCode() * 31) + this.argumentKeys.hashCode();
        }

        @NotNull
        public String toString() {
            return "Definition(routePath=" + this.routePath + ", argumentKeys=" + this.argumentKeys + ")";
        }

        public /* synthetic */ Definition(String str, List list, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i14 & 2) != 0 ? C41063f.m123527n() : list);
        }
    }
}
