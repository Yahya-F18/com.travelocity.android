package com.expedia.bookings.data;

import androidx.room.AbstractC4758x;
import com.expedia.bookings.commerce.search.recentSearch.data.FlightsRecentSearchDAO;
import com.expedia.bookings.sdui.p087db.dao.TripsViewDao;
import com.expedia.bookings.template.TemplateDao;
import com.expedia.legacy.search.data.PackageRecentSearchDAO;
import com.expedia.trips.local.itinbuilder.TripItineraryBuilderUserPreferencesDao;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: AppDatabase.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH&¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH&¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H&¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/bookings/data/AppDatabase;", "Landroidx/room/x;", "<init>", "()V", "Lcom/expedia/bookings/commerce/search/recentSearch/data/FlightsRecentSearchDAO;", "flightsRecentSearchDAO", "()Lcom/expedia/bookings/commerce/search/recentSearch/data/FlightsRecentSearchDAO;", "Lcom/expedia/legacy/search/data/PackageRecentSearchDAO;", "packagesRecentSearchDAO", "()Lcom/expedia/legacy/search/data/PackageRecentSearchDAO;", "Lcom/expedia/bookings/sdui/db/dao/TripsViewDao;", "tripsViewDao", "()Lcom/expedia/bookings/sdui/db/dao/TripsViewDao;", "Lcom/expedia/bookings/template/TemplateDao;", "templateDao", "()Lcom/expedia/bookings/template/TemplateDao;", "Lcom/expedia/trips/local/itinbuilder/TripItineraryBuilderUserPreferencesDao;", "TripItineraryBuilderUserPreferencesDao", "()Lcom/expedia/trips/local/itinbuilder/TripItineraryBuilderUserPreferencesDao;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public abstract class AppDatabase extends AbstractC4758x {
    public static final int $stable = 0;

    @NotNull
    public abstract TripItineraryBuilderUserPreferencesDao TripItineraryBuilderUserPreferencesDao();

    @NotNull
    public abstract FlightsRecentSearchDAO flightsRecentSearchDAO();

    @NotNull
    public abstract PackageRecentSearchDAO packagesRecentSearchDAO();

    @NotNull
    public abstract TemplateDao templateDao();

    @NotNull
    public abstract TripsViewDao tripsViewDao();
}
