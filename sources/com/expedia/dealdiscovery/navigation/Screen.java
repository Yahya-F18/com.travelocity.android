package com.expedia.dealdiscovery.navigation;

import com.expedia.dealdiscovery.C14277R;
import com.expedia.dealdiscovery.navigation.Screen;
import com.google.android.libraries.places.api.model.PlaceTypes;
import java.util.List;
import kotlin.AbstractC33731g0;
import kotlin.C33728f;
import kotlin.C33730g;
import kotlin.C33742m;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: Screen.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b1\u0018\u00002\u00020\u0001:\u0003\u0014\u0015\u0016B+\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\u0082\u0001\u0003\u0017\u0018\u0019¨\u0006\u001a"}, m122960d2 = {"Lcom/expedia/dealdiscovery/navigation/Screen;", "", "", PlaceTypes.ROUTE, "", "toolBarTitle", "", "Li7/f;", "navArguments", "<init>", "(Ljava/lang/String;ILjava/util/List;)V", "Ljava/lang/String;", "getRoute", "()Ljava/lang/String;", "I", "getToolBarTitle", "()I", "Ljava/util/List;", "getNavArguments", "()Ljava/util/List;", "AllDealsScreen", "DealSearchFormScreen", "DealDestinationScreen", "Lcom/expedia/dealdiscovery/navigation/Screen$AllDealsScreen;", "Lcom/expedia/dealdiscovery/navigation/Screen$DealDestinationScreen;", "Lcom/expedia/dealdiscovery/navigation/Screen$DealSearchFormScreen;", "deal-discovery_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public abstract class Screen {
    public static final int $stable = 8;

    @NotNull
    private final List<C33728f> navArguments;

    @NotNull
    private final String route;
    private final int toolBarTitle;

    /* compiled from: Screen.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m122960d2 = {"Lcom/expedia/dealdiscovery/navigation/Screen$AllDealsScreen;", "Lcom/expedia/dealdiscovery/navigation/Screen;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "deal-discovery_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class AllDealsScreen extends Screen {
        public static final int $stable = 0;

        @NotNull
        public static final AllDealsScreen INSTANCE = new AllDealsScreen();

        private AllDealsScreen() {
            super(ScreenKt.FLIGHT_DEALS_ROUTE, C14277R.string.flight_deals_screen_toolbar_title, null, 4, null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof AllDealsScreen);
        }

        public int hashCode() {
            return -395576725;
        }

        @NotNull
        public String toString() {
            return "AllDealsScreen";
        }
    }

    /* compiled from: Screen.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005J\u0013\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nHÖ\u0003J\t\u0010\u000b\u001a\u00020\fHÖ\u0001J\t\u0010\r\u001a\u00020\u0005HÖ\u0001¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/dealdiscovery/navigation/Screen$DealDestinationScreen;", "Lcom/expedia/dealdiscovery/navigation/Screen;", "<init>", "()V", "createRoute", "", "data", "equals", "", "other", "", "hashCode", "", "toString", "deal-discovery_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class DealDestinationScreen extends Screen {
        public static final int $stable = 0;

        @NotNull
        public static final DealDestinationScreen INSTANCE = new DealDestinationScreen();

        private DealDestinationScreen() {
            super(ScreenKt.DEAL_DESTINATION_ROUTE, C14277R.string.flight_deals_screen_toolbar_title, C41062e.m123518e(C33730g.m100094a(ScreenKt.DESTINATION_ARG, new Function1() { // from class: com.expedia.dealdiscovery.navigation.j
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Screen.DealDestinationScreen._init_$lambda$0((C33742m) obj);
                }
            })), null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit _init_$lambda$0(C33742m navArgument) {
            Intrinsics.checkNotNullParameter(navArgument, "$this$navArgument");
            navArgument.m100205d(AbstractC33731g0.f127391m);
            navArgument.m100203b("");
            return Unit.f159932a;
        }

        @NotNull
        public final String createRoute(@NotNull String data) {
            Intrinsics.checkNotNullParameter(data, "data");
            return "destination/" + data;
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof DealDestinationScreen);
        }

        public int hashCode() {
            return -1704415499;
        }

        @NotNull
        public String toString() {
            return "DealDestinationScreen";
        }
    }

    /* compiled from: Screen.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m122960d2 = {"Lcom/expedia/dealdiscovery/navigation/Screen$DealSearchFormScreen;", "Lcom/expedia/dealdiscovery/navigation/Screen;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "deal-discovery_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class DealSearchFormScreen extends Screen {
        public static final int $stable = 0;

        @NotNull
        public static final DealSearchFormScreen INSTANCE = new DealSearchFormScreen();

        private DealSearchFormScreen() {
            super(ScreenKt.DEALS_SEARCH_ROUTE, C14277R.string.flight_deals_screen_toolbar_title, null, 4, null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof DealSearchFormScreen);
        }

        public int hashCode() {
            return -1671832099;
        }

        @NotNull
        public String toString() {
            return "DealSearchFormScreen";
        }
    }

    public /* synthetic */ Screen(String str, int i14, List list, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i14, list);
    }

    @NotNull
    public final List<C33728f> getNavArguments() {
        return this.navArguments;
    }

    @NotNull
    public final String getRoute() {
        return this.route;
    }

    public final int getToolBarTitle() {
        return this.toolBarTitle;
    }

    private Screen(String str, int i14, List<C33728f> list) {
        this.route = str;
        this.toolBarTitle = i14;
        this.navArguments = list;
    }

    public /* synthetic */ Screen(String str, int i14, List list, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i14, (i15 & 4) != 0 ? C41063f.m123527n() : list, null);
    }
}
