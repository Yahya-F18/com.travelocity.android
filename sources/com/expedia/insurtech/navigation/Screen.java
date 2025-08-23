package com.expedia.insurtech.navigation;

import com.google.android.libraries.places.api.model.PlaceTypes;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.C41405k;
import org.jetbrains.annotations.NotNull;

/* compiled from: Screen.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b1\u0018\u00002\u00020\u0001:\u0002\f\rB\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\b\u001a\u00020\u00032\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\nH\u0000¢\u0006\u0002\b\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0002\u000e\u000f¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/insurtech/navigation/Screen;", "", PlaceTypes.ROUTE, "", "<init>", "(Ljava/lang/String;)V", "getRoute", "()Ljava/lang/String;", "withStringArgument", "argument", "", "withStringArgument$insurtech_release", "InsurtechPostPurchaseScreen", "ConfirmationScreen", "Lcom/expedia/insurtech/navigation/Screen$ConfirmationScreen;", "Lcom/expedia/insurtech/navigation/Screen$InsurtechPostPurchaseScreen;", "insurtech_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public abstract class Screen {
    public static final int $stable = 0;

    @NotNull
    private final String route;

    /* compiled from: Screen.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lcom/expedia/insurtech/navigation/Screen$ConfirmationScreen;", "Lcom/expedia/insurtech/navigation/Screen;", "<init>", "()V", "insurtech_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class ConfirmationScreen extends Screen {
        public static final int $stable = 0;

        @NotNull
        public static final ConfirmationScreen INSTANCE = new ConfirmationScreen();

        private ConfirmationScreen() {
            super("confirmation/{tripId}/{lob}", null);
        }
    }

    /* compiled from: Screen.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lcom/expedia/insurtech/navigation/Screen$InsurtechPostPurchaseScreen;", "Lcom/expedia/insurtech/navigation/Screen;", "<init>", "()V", "insurtech_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class InsurtechPostPurchaseScreen extends Screen {
        public static final int $stable = 0;

        @NotNull
        public static final InsurtechPostPurchaseScreen INSTANCE = new InsurtechPostPurchaseScreen();

        private InsurtechPostPurchaseScreen() {
            super("post-purchase", null);
        }
    }

    public /* synthetic */ Screen(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    @NotNull
    public final String getRoute() {
        return this.route;
    }

    @NotNull
    public final String withStringArgument$insurtech_release(@NotNull Map<String, String> argument) {
        Intrinsics.checkNotNullParameter(argument, "argument");
        String str = this.route;
        String strM130407J = str;
        for (Map.Entry<String, String> entry : argument.entrySet()) {
            String key = entry.getKey();
            strM130407J = C41405k.m130407J(strM130407J, "{" + key + "}", entry.getValue(), false, 4, null);
        }
        return strM130407J;
    }

    private Screen(String str) {
        this.route = str;
    }
}
