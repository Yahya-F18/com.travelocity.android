package com.expedia.bookingservicing.navigation.compose;

import com.google.android.libraries.places.api.model.PlaceTypes;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: BookingServicingScreen.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0011\b\u0086\u0081\u0002\u0018\u0000 \u00112\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0011B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/bookingservicing/navigation/compose/BookingServicingRoutes;", "", "<init>", "(Ljava/lang/String;I)V", "FlightCancelReview", "FlightCancelConfirmation", "FlightCancelHeadsUp", "FlightAcceptReview", "FlightAcceptConfirmation", "FlightAcceptPolicies", "LodgingChangeLandingPage", "ServicingHeadsUp", "ServicingReview", "ServicingConfirm", "ChangeYourFlight", "SearchResults", "LoadingScreen", "Companion", "BookingServicing_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class BookingServicingRoutes {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ BookingServicingRoutes[] $VALUES;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;
    public static final BookingServicingRoutes FlightCancelReview = new BookingServicingRoutes("FlightCancelReview", 0);
    public static final BookingServicingRoutes FlightCancelConfirmation = new BookingServicingRoutes("FlightCancelConfirmation", 1);
    public static final BookingServicingRoutes FlightCancelHeadsUp = new BookingServicingRoutes("FlightCancelHeadsUp", 2);
    public static final BookingServicingRoutes FlightAcceptReview = new BookingServicingRoutes("FlightAcceptReview", 3);
    public static final BookingServicingRoutes FlightAcceptConfirmation = new BookingServicingRoutes("FlightAcceptConfirmation", 4);
    public static final BookingServicingRoutes FlightAcceptPolicies = new BookingServicingRoutes("FlightAcceptPolicies", 5);
    public static final BookingServicingRoutes LodgingChangeLandingPage = new BookingServicingRoutes("LodgingChangeLandingPage", 6);
    public static final BookingServicingRoutes ServicingHeadsUp = new BookingServicingRoutes("ServicingHeadsUp", 7);
    public static final BookingServicingRoutes ServicingReview = new BookingServicingRoutes("ServicingReview", 8);
    public static final BookingServicingRoutes ServicingConfirm = new BookingServicingRoutes("ServicingConfirm", 9);
    public static final BookingServicingRoutes ChangeYourFlight = new BookingServicingRoutes("ChangeYourFlight", 10);
    public static final BookingServicingRoutes SearchResults = new BookingServicingRoutes("SearchResults", 11);
    public static final BookingServicingRoutes LoadingScreen = new BookingServicingRoutes("LoadingScreen", 12);

    /* compiled from: BookingServicingScreen.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookingservicing/navigation/compose/BookingServicingRoutes$Companion;", "", "<init>", "()V", "containsRoute", "", PlaceTypes.ROUTE, "", "BookingServicing_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean containsRoute(@NotNull String route) {
            Intrinsics.checkNotNullParameter(route, "route");
            EnumEntries<BookingServicingRoutes> entries = BookingServicingRoutes.getEntries();
            if (entries != null && entries.isEmpty()) {
                return false;
            }
            Iterator<BookingServicingRoutes> it = entries.iterator();
            while (it.hasNext()) {
                if (Intrinsics.m123810e(it.next().name(), route)) {
                    return true;
                }
            }
            return false;
        }

        private Companion() {
        }
    }

    private static final /* synthetic */ BookingServicingRoutes[] $values() {
        return new BookingServicingRoutes[]{FlightCancelReview, FlightCancelConfirmation, FlightCancelHeadsUp, FlightAcceptReview, FlightAcceptConfirmation, FlightAcceptPolicies, LodgingChangeLandingPage, ServicingHeadsUp, ServicingReview, ServicingConfirm, ChangeYourFlight, SearchResults, LoadingScreen};
    }

    static {
        BookingServicingRoutes[] bookingServicingRoutesArr$values = $values();
        $VALUES = bookingServicingRoutesArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(bookingServicingRoutesArr$values);
        INSTANCE = new Companion(null);
    }

    private BookingServicingRoutes(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<BookingServicingRoutes> getEntries() {
        return $ENTRIES;
    }

    public static BookingServicingRoutes valueOf(String str) {
        return (BookingServicingRoutes) Enum.valueOf(BookingServicingRoutes.class, str);
    }

    public static BookingServicingRoutes[] values() {
        return (BookingServicingRoutes[]) $VALUES.clone();
    }
}
