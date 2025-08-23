package com.expedia.destination.navigation;

import com.expedia.destination.utils.ConstantsKt;
import com.google.android.libraries.places.api.model.PlaceTypes;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: Screen.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b1\u0018\u00002\u00020\u0001:\u0006\b\t\n\u000b\f\rB\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0006\u000e\u000f\u0010\u0011\u0012\u0013¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/destination/navigation/Screen;", "", PlaceTypes.ROUTE, "", "<init>", "(Ljava/lang/String;)V", "getRoute", "()Ljava/lang/String;", ConstantsKt.PAGE_ID, "DiscoverDestinations", "DestinationCategory", "WishlistWizard", "WishlistDestination", "WishlistSeeAllDestinations", "Lcom/expedia/destination/navigation/Screen$DestinationCategory;", "Lcom/expedia/destination/navigation/Screen$DiscoverDestinations;", "Lcom/expedia/destination/navigation/Screen$TravelGuide;", "Lcom/expedia/destination/navigation/Screen$WishlistDestination;", "Lcom/expedia/destination/navigation/Screen$WishlistSeeAllDestinations;", "Lcom/expedia/destination/navigation/Screen$WishlistWizard;", "destination_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public abstract class Screen {
    public static final int $stable = 0;

    @NotNull
    private final String route;

    /* compiled from: Screen.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lcom/expedia/destination/navigation/Screen$DestinationCategory;", "Lcom/expedia/destination/navigation/Screen;", "<init>", "()V", "destination_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DestinationCategory extends Screen {
        public static final int $stable = 0;

        @NotNull
        public static final DestinationCategory INSTANCE = new DestinationCategory();

        private DestinationCategory() {
            super("destination_category/{categoryId}", null);
        }
    }

    /* compiled from: Screen.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lcom/expedia/destination/navigation/Screen$DiscoverDestinations;", "Lcom/expedia/destination/navigation/Screen;", "<init>", "()V", "destination_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DiscoverDestinations extends Screen {
        public static final int $stable = 0;

        @NotNull
        public static final DiscoverDestinations INSTANCE = new DiscoverDestinations();

        private DiscoverDestinations() {
            super("discover_destinations", null);
        }
    }

    /* compiled from: Screen.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lcom/expedia/destination/navigation/Screen$TravelGuide;", "Lcom/expedia/destination/navigation/Screen;", "<init>", "()V", "destination_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class TravelGuide extends Screen {
        public static final int $stable = 0;

        @NotNull
        public static final TravelGuide INSTANCE = new TravelGuide();

        private TravelGuide() {
            super("travel_guide/{placeId}", null);
        }
    }

    /* compiled from: Screen.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lcom/expedia/destination/navigation/Screen$WishlistDestination;", "Lcom/expedia/destination/navigation/Screen;", "<init>", "()V", "destination_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class WishlistDestination extends Screen {
        public static final int $stable = 0;

        @NotNull
        public static final WishlistDestination INSTANCE = new WishlistDestination();

        private WishlistDestination() {
            super("wishlist_destination/{wishlist_destination}", null);
        }
    }

    /* compiled from: Screen.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lcom/expedia/destination/navigation/Screen$WishlistSeeAllDestinations;", "Lcom/expedia/destination/navigation/Screen;", "<init>", "()V", "destination_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class WishlistSeeAllDestinations extends Screen {
        public static final int $stable = 0;

        @NotNull
        public static final WishlistSeeAllDestinations INSTANCE = new WishlistSeeAllDestinations();

        private WishlistSeeAllDestinations() {
            super("saved-destinations-page", null);
        }
    }

    /* compiled from: Screen.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lcom/expedia/destination/navigation/Screen$WishlistWizard;", "Lcom/expedia/destination/navigation/Screen;", "<init>", "()V", "destination_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class WishlistWizard extends Screen {
        public static final int $stable = 0;

        @NotNull
        public static final WishlistWizard INSTANCE = new WishlistWizard();

        private WishlistWizard() {
            super("destination_wizard", null);
        }
    }

    public /* synthetic */ Screen(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    @NotNull
    public final String getRoute() {
        return this.route;
    }

    private Screen(String str) {
        this.route = str;
    }
}
