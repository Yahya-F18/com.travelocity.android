package com.expedia.bookings.data;

import android.database.SQLException;
import androidx.annotation.NonNull;
import androidx.room.AbstractC4758x;
import androidx.room.C4736h;
import androidx.room.C4750q;
import androidx.room.C4760z;
import com.expedia.bookings.commerce.search.recentSearch.data.FlightsRecentSearchDAO;
import com.expedia.bookings.commerce.search.recentSearch.data.FlightsRecentSearchDAO_Impl;
import com.expedia.bookings.sdui.p087db.dao.TripsViewDao;
import com.expedia.bookings.sdui.p087db.dao.TripsViewDao_Impl;
import com.expedia.bookings.template.TemplateDao;
import com.expedia.bookings.template.TemplateDao_Impl;
import com.expedia.legacy.search.data.PackageRecentSearchDAO;
import com.expedia.legacy.search.data.PackageRecentSearchDAO_Impl;
import com.expedia.trips.local.itinbuilder.TripItineraryBuilderUserPreferencesDao;
import com.expedia.trips.local.itinbuilder.TripItineraryBuilderUserPreferencesDao_Impl;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p613t7.AbstractC71851b;
import p613t7.InterfaceC71850a;
import p665v7.C77326b;
import p665v7.C77329e;
import p767y7.InterfaceC84911g;
import p767y7.InterfaceC84912h;

/* loaded from: classes4.dex */
public final class AppDatabase_Impl extends AppDatabase {
    private volatile FlightsRecentSearchDAO _flightsRecentSearchDAO;
    private volatile PackageRecentSearchDAO _packageRecentSearchDAO;
    private volatile TemplateDao _templateDao;
    private volatile TripItineraryBuilderUserPreferencesDao _tripItineraryBuilderUserPreferencesDao;
    private volatile TripsViewDao _tripsViewDao;

    @Override // com.expedia.bookings.data.AppDatabase
    public TripItineraryBuilderUserPreferencesDao TripItineraryBuilderUserPreferencesDao() {
        TripItineraryBuilderUserPreferencesDao tripItineraryBuilderUserPreferencesDao;
        if (this._tripItineraryBuilderUserPreferencesDao != null) {
            return this._tripItineraryBuilderUserPreferencesDao;
        }
        synchronized (this) {
            try {
                if (this._tripItineraryBuilderUserPreferencesDao == null) {
                    this._tripItineraryBuilderUserPreferencesDao = new TripItineraryBuilderUserPreferencesDao_Impl(this);
                }
                tripItineraryBuilderUserPreferencesDao = this._tripItineraryBuilderUserPreferencesDao;
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return tripItineraryBuilderUserPreferencesDao;
    }

    @Override // androidx.room.AbstractC4758x
    public void clearAllTables() throws SQLException {
        super.assertNotMainThread();
        InterfaceC84911g writableDatabase = super.getOpenHelper().getWritableDatabase();
        try {
            super.beginTransaction();
            writableDatabase.mo22679R("DELETE FROM `flight_recent_searches`");
            writableDatabase.mo22679R("DELETE FROM `package_recent_searches`");
            writableDatabase.mo22679R("DELETE FROM `Trips`");
            writableDatabase.mo22679R("DELETE FROM `FilteredTrips`");
            writableDatabase.mo22679R("DELETE FROM `TripOverview`");
            writableDatabase.mo22679R("DELETE FROM `TripDetails`");
            writableDatabase.mo22679R("DELETE FROM `SearchedTrips`");
            writableDatabase.mo22679R("DELETE FROM `ItemEmailItinerary`");
            writableDatabase.mo22679R("DELETE FROM `TripCreation`");
            writableDatabase.mo22679R("DELETE FROM `TemplateEntity`");
            writableDatabase.mo22679R("DELETE FROM `TripItinBuilderPreferencesEntity`");
            super.setTransactionSuccessful();
        } finally {
            super.endTransaction();
            writableDatabase.mo22677M0("PRAGMA wal_checkpoint(FULL)").close();
            if (!writableDatabase.mo22680U0()) {
                writableDatabase.mo22679R("VACUUM");
            }
        }
    }

    @Override // androidx.room.AbstractC4758x
    @NonNull
    public C4750q createInvalidationTracker() {
        return new C4750q(this, new HashMap(0), new HashMap(0), "flight_recent_searches", "package_recent_searches", "Trips", "FilteredTrips", "TripOverview", "TripDetails", "SearchedTrips", "ItemEmailItinerary", "TripCreation", "TemplateEntity", "TripItinBuilderPreferencesEntity");
    }

    @Override // androidx.room.AbstractC4758x
    @NonNull
    public InterfaceC84912h createOpenHelper(@NonNull C4736h c4736h) {
        return c4736h.sqliteOpenHelperFactory.mo22714a(InterfaceC84912h.b.m267138a(c4736h.context).m267142d(c4736h.name).m267141c(new C4760z(c4736h, new C4760z.b(25) { // from class: com.expedia.bookings.data.AppDatabase_Impl.1
            @Override // androidx.room.C4760z.b
            public void createAllTables(@NonNull InterfaceC84911g interfaceC84911g) throws SQLException {
                interfaceC84911g.mo22679R("CREATE TABLE IF NOT EXISTS `flight_recent_searches` (`sourceAirportCode` TEXT NOT NULL, `destinationAirportCode` TEXT NOT NULL, `sourceSuggestion` BLOB NOT NULL, `destinationSuggestion` BLOB NOT NULL, `startDate` TEXT NOT NULL, `endDate` TEXT NOT NULL, `flightClass` TEXT NOT NULL, `dateSearchedOn` INTEGER NOT NULL, `adultTravelerCount` INTEGER NOT NULL, `childTraveler` TEXT NOT NULL, `isInfantInLap` INTEGER NOT NULL, `isRoundTrip` INTEGER NOT NULL, PRIMARY KEY(`sourceAirportCode`, `destinationAirportCode`, `isRoundTrip`))");
                interfaceC84911g.mo22679R("CREATE TABLE IF NOT EXISTS `package_recent_searches` (`multiRoomAdults` TEXT NOT NULL, `multiRoomChildren` TEXT NOT NULL, `packageType` TEXT NOT NULL, `sourceAirportCode` TEXT NOT NULL, `destinationAirportCode` TEXT NOT NULL, `sourceSuggestion` BLOB NOT NULL, `destinationSuggestion` BLOB NOT NULL, `startDate` TEXT NOT NULL, `endDate` TEXT NOT NULL, `flightClass` TEXT NOT NULL, `dateSearchedOn` INTEGER NOT NULL, `adultTravelerCount` INTEGER NOT NULL, `childTraveler` TEXT NOT NULL, `isInfantInLap` INTEGER NOT NULL, `isRoundTrip` INTEGER NOT NULL, PRIMARY KEY(`sourceAirportCode`, `destinationAirportCode`, `startDate`, `endDate`, `flightClass`, `adultTravelerCount`, `childTraveler`, `packageType`))");
                interfaceC84911g.mo22679R("CREATE TABLE IF NOT EXISTS `Trips` (`userId` TEXT NOT NULL, `tripsView` TEXT, `segments` TEXT NOT NULL, PRIMARY KEY(`userId`, `segments`))");
                interfaceC84911g.mo22679R("CREATE TABLE IF NOT EXISTS `FilteredTrips` (`userId` TEXT NOT NULL, `filter` TEXT NOT NULL, `tripsView` TEXT, PRIMARY KEY(`userId`, `filter`))");
                interfaceC84911g.mo22679R("CREATE TABLE IF NOT EXISTS `TripOverview` (`userId` TEXT NOT NULL, `tripViewId` TEXT NOT NULL, `segments` TEXT NOT NULL, `tripsView` TEXT, PRIMARY KEY(`userId`, `tripViewId`, `segments`))");
                interfaceC84911g.mo22679R("CREATE TABLE IF NOT EXISTS `TripDetails` (`tripItemId` TEXT NOT NULL, `tripsView` TEXT, `pageName` INTEGER NOT NULL, `segments` TEXT NOT NULL, PRIMARY KEY(`tripItemId`, `pageName`, `segments`))");
                interfaceC84911g.mo22679R("CREATE TABLE IF NOT EXISTS `SearchedTrips` (`userId` TEXT NOT NULL, `trips` TEXT NOT NULL, PRIMARY KEY(`userId`))");
                interfaceC84911g.mo22679R("CREATE TABLE IF NOT EXISTS `ItemEmailItinerary` (`tripViewId` TEXT NOT NULL, `tripItemId` TEXT NOT NULL, `userId` TEXT NOT NULL, `tripsView` TEXT, PRIMARY KEY(`tripItemId`, `tripViewId`, `userId`))");
                interfaceC84911g.mo22679R("CREATE TABLE IF NOT EXISTS `TripCreation` (`source` TEXT, `userId` TEXT NOT NULL, `tripsView` TEXT, PRIMARY KEY(`userId`))");
                interfaceC84911g.mo22679R("CREATE TABLE IF NOT EXISTS `TemplateEntity` (`uri` TEXT NOT NULL, `destination` TEXT NOT NULL, `expUserId` TEXT NOT NULL, `template` TEXT, PRIMARY KEY(`expUserId`, `uri`, `destination`))");
                interfaceC84911g.mo22679R("CREATE TABLE IF NOT EXISTS `TripItinBuilderPreferencesEntity` (`userId` TEXT NOT NULL, `tripId` TEXT NOT NULL, `preferences` TEXT NOT NULL, PRIMARY KEY(`userId`, `tripId`))");
                interfaceC84911g.mo22679R("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                interfaceC84911g.mo22679R("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'b2a4a4f3c50602bb35ca28cbe025d50b')");
            }

            @Override // androidx.room.C4760z.b
            public void dropAllTables(@NonNull InterfaceC84911g interfaceC84911g) throws SQLException {
                interfaceC84911g.mo22679R("DROP TABLE IF EXISTS `flight_recent_searches`");
                interfaceC84911g.mo22679R("DROP TABLE IF EXISTS `package_recent_searches`");
                interfaceC84911g.mo22679R("DROP TABLE IF EXISTS `Trips`");
                interfaceC84911g.mo22679R("DROP TABLE IF EXISTS `FilteredTrips`");
                interfaceC84911g.mo22679R("DROP TABLE IF EXISTS `TripOverview`");
                interfaceC84911g.mo22679R("DROP TABLE IF EXISTS `TripDetails`");
                interfaceC84911g.mo22679R("DROP TABLE IF EXISTS `SearchedTrips`");
                interfaceC84911g.mo22679R("DROP TABLE IF EXISTS `ItemEmailItinerary`");
                interfaceC84911g.mo22679R("DROP TABLE IF EXISTS `TripCreation`");
                interfaceC84911g.mo22679R("DROP TABLE IF EXISTS `TemplateEntity`");
                interfaceC84911g.mo22679R("DROP TABLE IF EXISTS `TripItinBuilderPreferencesEntity`");
                List list = ((AbstractC4758x) AppDatabase_Impl.this).mCallbacks;
                if (list != null) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        ((AbstractC4758x.b) it.next()).m22809b(interfaceC84911g);
                    }
                }
            }

            @Override // androidx.room.C4760z.b
            public void onCreate(@NonNull InterfaceC84911g interfaceC84911g) {
                List list = ((AbstractC4758x) AppDatabase_Impl.this).mCallbacks;
                if (list != null) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        ((AbstractC4758x.b) it.next()).m22808a(interfaceC84911g);
                    }
                }
            }

            @Override // androidx.room.C4760z.b
            public void onOpen(@NonNull InterfaceC84911g interfaceC84911g) {
                ((AbstractC4758x) AppDatabase_Impl.this).mDatabase = interfaceC84911g;
                AppDatabase_Impl.this.internalInitInvalidationTracker(interfaceC84911g);
                List list = ((AbstractC4758x) AppDatabase_Impl.this).mCallbacks;
                if (list != null) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        ((AbstractC4758x.b) it.next()).mo22810c(interfaceC84911g);
                    }
                }
            }

            @Override // androidx.room.C4760z.b
            public void onPreMigrate(@NonNull InterfaceC84911g interfaceC84911g) throws SQLException {
                C77326b.m242634b(interfaceC84911g);
            }

            @Override // androidx.room.C4760z.b
            @NonNull
            public C4760z.c onValidateSchema(@NonNull InterfaceC84911g interfaceC84911g) {
                HashMap map = new HashMap(12);
                map.put("sourceAirportCode", new C77329e.a("sourceAirportCode", "TEXT", true, 1, null, 1));
                map.put("destinationAirportCode", new C77329e.a("destinationAirportCode", "TEXT", true, 2, null, 1));
                map.put("sourceSuggestion", new C77329e.a("sourceSuggestion", "BLOB", true, 0, null, 1));
                map.put("destinationSuggestion", new C77329e.a("destinationSuggestion", "BLOB", true, 0, null, 1));
                map.put("startDate", new C77329e.a("startDate", "TEXT", true, 0, null, 1));
                map.put("endDate", new C77329e.a("endDate", "TEXT", true, 0, null, 1));
                map.put("flightClass", new C77329e.a("flightClass", "TEXT", true, 0, null, 1));
                map.put("dateSearchedOn", new C77329e.a("dateSearchedOn", "INTEGER", true, 0, null, 1));
                map.put("adultTravelerCount", new C77329e.a("adultTravelerCount", "INTEGER", true, 0, null, 1));
                map.put("childTraveler", new C77329e.a("childTraveler", "TEXT", true, 0, null, 1));
                map.put("isInfantInLap", new C77329e.a("isInfantInLap", "INTEGER", true, 0, null, 1));
                map.put("isRoundTrip", new C77329e.a("isRoundTrip", "INTEGER", true, 3, null, 1));
                C77329e c77329e = new C77329e("flight_recent_searches", map, new HashSet(0), new HashSet(0));
                C77329e c77329eM242640a = C77329e.m242640a(interfaceC84911g, "flight_recent_searches");
                if (!c77329e.equals(c77329eM242640a)) {
                    return new C4760z.c(false, "flight_recent_searches(com.expedia.bookings.data.flights.FlightRecentSearch).\n Expected:\n" + c77329e + "\n Found:\n" + c77329eM242640a);
                }
                HashMap map2 = new HashMap(15);
                map2.put("multiRoomAdults", new C77329e.a("multiRoomAdults", "TEXT", true, 0, null, 1));
                map2.put("multiRoomChildren", new C77329e.a("multiRoomChildren", "TEXT", true, 0, null, 1));
                map2.put("packageType", new C77329e.a("packageType", "TEXT", true, 8, null, 1));
                map2.put("sourceAirportCode", new C77329e.a("sourceAirportCode", "TEXT", true, 1, null, 1));
                map2.put("destinationAirportCode", new C77329e.a("destinationAirportCode", "TEXT", true, 2, null, 1));
                map2.put("sourceSuggestion", new C77329e.a("sourceSuggestion", "BLOB", true, 0, null, 1));
                map2.put("destinationSuggestion", new C77329e.a("destinationSuggestion", "BLOB", true, 0, null, 1));
                map2.put("startDate", new C77329e.a("startDate", "TEXT", true, 3, null, 1));
                map2.put("endDate", new C77329e.a("endDate", "TEXT", true, 4, null, 1));
                map2.put("flightClass", new C77329e.a("flightClass", "TEXT", true, 5, null, 1));
                map2.put("dateSearchedOn", new C77329e.a("dateSearchedOn", "INTEGER", true, 0, null, 1));
                map2.put("adultTravelerCount", new C77329e.a("adultTravelerCount", "INTEGER", true, 6, null, 1));
                map2.put("childTraveler", new C77329e.a("childTraveler", "TEXT", true, 7, null, 1));
                map2.put("isInfantInLap", new C77329e.a("isInfantInLap", "INTEGER", true, 0, null, 1));
                map2.put("isRoundTrip", new C77329e.a("isRoundTrip", "INTEGER", true, 0, null, 1));
                C77329e c77329e2 = new C77329e("package_recent_searches", map2, new HashSet(0), new HashSet(0));
                C77329e c77329eM242640a2 = C77329e.m242640a(interfaceC84911g, "package_recent_searches");
                if (!c77329e2.equals(c77329eM242640a2)) {
                    return new C4760z.c(false, "package_recent_searches(com.expedia.bookings.data.packages.PackageRecentSearch).\n Expected:\n" + c77329e2 + "\n Found:\n" + c77329eM242640a2);
                }
                HashMap map3 = new HashMap(3);
                map3.put("userId", new C77329e.a("userId", "TEXT", true, 1, null, 1));
                map3.put("tripsView", new C77329e.a("tripsView", "TEXT", false, 0, null, 1));
                map3.put("segments", new C77329e.a("segments", "TEXT", true, 2, null, 1));
                C77329e c77329e3 = new C77329e("Trips", map3, new HashSet(0), new HashSet(0));
                C77329e c77329eM242640a3 = C77329e.m242640a(interfaceC84911g, "Trips");
                if (!c77329e3.equals(c77329eM242640a3)) {
                    return new C4760z.c(false, "Trips(com.expedia.bookings.sdui.db.dbo.Trips).\n Expected:\n" + c77329e3 + "\n Found:\n" + c77329eM242640a3);
                }
                HashMap map4 = new HashMap(3);
                map4.put("userId", new C77329e.a("userId", "TEXT", true, 1, null, 1));
                map4.put("filter", new C77329e.a("filter", "TEXT", true, 2, null, 1));
                map4.put("tripsView", new C77329e.a("tripsView", "TEXT", false, 0, null, 1));
                C77329e c77329e4 = new C77329e("FilteredTrips", map4, new HashSet(0), new HashSet(0));
                C77329e c77329eM242640a4 = C77329e.m242640a(interfaceC84911g, "FilteredTrips");
                if (!c77329e4.equals(c77329eM242640a4)) {
                    return new C4760z.c(false, "FilteredTrips(com.expedia.bookings.sdui.db.dbo.FilteredTrips).\n Expected:\n" + c77329e4 + "\n Found:\n" + c77329eM242640a4);
                }
                HashMap map5 = new HashMap(4);
                map5.put("userId", new C77329e.a("userId", "TEXT", true, 1, null, 1));
                map5.put("tripViewId", new C77329e.a("tripViewId", "TEXT", true, 2, null, 1));
                map5.put("segments", new C77329e.a("segments", "TEXT", true, 3, null, 1));
                map5.put("tripsView", new C77329e.a("tripsView", "TEXT", false, 0, null, 1));
                C77329e c77329e5 = new C77329e("TripOverview", map5, new HashSet(0), new HashSet(0));
                C77329e c77329eM242640a5 = C77329e.m242640a(interfaceC84911g, "TripOverview");
                if (!c77329e5.equals(c77329eM242640a5)) {
                    return new C4760z.c(false, "TripOverview(com.expedia.bookings.sdui.db.dbo.TripOverview).\n Expected:\n" + c77329e5 + "\n Found:\n" + c77329eM242640a5);
                }
                HashMap map6 = new HashMap(4);
                map6.put("tripItemId", new C77329e.a("tripItemId", "TEXT", true, 1, null, 1));
                map6.put("tripsView", new C77329e.a("tripsView", "TEXT", false, 0, null, 1));
                map6.put("pageName", new C77329e.a("pageName", "INTEGER", true, 2, null, 1));
                map6.put("segments", new C77329e.a("segments", "TEXT", true, 3, null, 1));
                C77329e c77329e6 = new C77329e("TripDetails", map6, new HashSet(0), new HashSet(0));
                C77329e c77329eM242640a6 = C77329e.m242640a(interfaceC84911g, "TripDetails");
                if (!c77329e6.equals(c77329eM242640a6)) {
                    return new C4760z.c(false, "TripDetails(com.expedia.bookings.sdui.db.dbo.TripDetails).\n Expected:\n" + c77329e6 + "\n Found:\n" + c77329eM242640a6);
                }
                HashMap map7 = new HashMap(2);
                map7.put("userId", new C77329e.a("userId", "TEXT", true, 1, null, 1));
                map7.put("trips", new C77329e.a("trips", "TEXT", true, 0, null, 1));
                C77329e c77329e7 = new C77329e("SearchedTrips", map7, new HashSet(0), new HashSet(0));
                C77329e c77329eM242640a7 = C77329e.m242640a(interfaceC84911g, "SearchedTrips");
                if (!c77329e7.equals(c77329eM242640a7)) {
                    return new C4760z.c(false, "SearchedTrips(com.expedia.bookings.vo.SearchedTrips).\n Expected:\n" + c77329e7 + "\n Found:\n" + c77329eM242640a7);
                }
                HashMap map8 = new HashMap(4);
                map8.put("tripViewId", new C77329e.a("tripViewId", "TEXT", true, 2, null, 1));
                map8.put("tripItemId", new C77329e.a("tripItemId", "TEXT", true, 1, null, 1));
                map8.put("userId", new C77329e.a("userId", "TEXT", true, 3, null, 1));
                map8.put("tripsView", new C77329e.a("tripsView", "TEXT", false, 0, null, 1));
                C77329e c77329e8 = new C77329e("ItemEmailItinerary", map8, new HashSet(0), new HashSet(0));
                C77329e c77329eM242640a8 = C77329e.m242640a(interfaceC84911g, "ItemEmailItinerary");
                if (!c77329e8.equals(c77329eM242640a8)) {
                    return new C4760z.c(false, "ItemEmailItinerary(com.expedia.bookings.sdui.db.dbo.ItemEmailItinerary).\n Expected:\n" + c77329e8 + "\n Found:\n" + c77329eM242640a8);
                }
                HashMap map9 = new HashMap(3);
                map9.put("source", new C77329e.a("source", "TEXT", false, 0, null, 1));
                map9.put("userId", new C77329e.a("userId", "TEXT", true, 1, null, 1));
                map9.put("tripsView", new C77329e.a("tripsView", "TEXT", false, 0, null, 1));
                C77329e c77329e9 = new C77329e("TripCreation", map9, new HashSet(0), new HashSet(0));
                C77329e c77329eM242640a9 = C77329e.m242640a(interfaceC84911g, "TripCreation");
                if (!c77329e9.equals(c77329eM242640a9)) {
                    return new C4760z.c(false, "TripCreation(com.expedia.bookings.sdui.db.dbo.TripCreation).\n Expected:\n" + c77329e9 + "\n Found:\n" + c77329eM242640a9);
                }
                HashMap map10 = new HashMap(4);
                map10.put("uri", new C77329e.a("uri", "TEXT", true, 2, null, 1));
                map10.put("destination", new C77329e.a("destination", "TEXT", true, 3, null, 1));
                map10.put("expUserId", new C77329e.a("expUserId", "TEXT", true, 1, null, 1));
                map10.put("template", new C77329e.a("template", "TEXT", false, 0, null, 1));
                C77329e c77329e10 = new C77329e("TemplateEntity", map10, new HashSet(0), new HashSet(0));
                C77329e c77329eM242640a10 = C77329e.m242640a(interfaceC84911g, "TemplateEntity");
                if (!c77329e10.equals(c77329eM242640a10)) {
                    return new C4760z.c(false, "TemplateEntity(com.expedia.bookings.template.TemplateEntity).\n Expected:\n" + c77329e10 + "\n Found:\n" + c77329eM242640a10);
                }
                HashMap map11 = new HashMap(3);
                map11.put("userId", new C77329e.a("userId", "TEXT", true, 1, null, 1));
                map11.put("tripId", new C77329e.a("tripId", "TEXT", true, 2, null, 1));
                map11.put("preferences", new C77329e.a("preferences", "TEXT", true, 0, null, 1));
                C77329e c77329e11 = new C77329e("TripItinBuilderPreferencesEntity", map11, new HashSet(0), new HashSet(0));
                C77329e c77329eM242640a11 = C77329e.m242640a(interfaceC84911g, "TripItinBuilderPreferencesEntity");
                if (c77329e11.equals(c77329eM242640a11)) {
                    return new C4760z.c(true, null);
                }
                return new C4760z.c(false, "TripItinBuilderPreferencesEntity(com.expedia.trips.local.itinbuilder.TripItinBuilderPreferencesEntity).\n Expected:\n" + c77329e11 + "\n Found:\n" + c77329eM242640a11);
            }

            @Override // androidx.room.C4760z.b
            public void onPostMigrate(@NonNull InterfaceC84911g interfaceC84911g) {
            }
        }, "b2a4a4f3c50602bb35ca28cbe025d50b", "c726b2024e8462e51ed168ef947d00a3")).m267140b());
    }

    @Override // com.expedia.bookings.data.AppDatabase
    public FlightsRecentSearchDAO flightsRecentSearchDAO() {
        FlightsRecentSearchDAO flightsRecentSearchDAO;
        if (this._flightsRecentSearchDAO != null) {
            return this._flightsRecentSearchDAO;
        }
        synchronized (this) {
            try {
                if (this._flightsRecentSearchDAO == null) {
                    this._flightsRecentSearchDAO = new FlightsRecentSearchDAO_Impl(this);
                }
                flightsRecentSearchDAO = this._flightsRecentSearchDAO;
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return flightsRecentSearchDAO;
    }

    @Override // androidx.room.AbstractC4758x
    @NonNull
    public List<AbstractC71851b> getAutoMigrations(@NonNull Map<Class<? extends InterfaceC71850a>, InterfaceC71850a> map) {
        return new ArrayList();
    }

    @Override // androidx.room.AbstractC4758x
    @NonNull
    public Set<Class<? extends InterfaceC71850a>> getRequiredAutoMigrationSpecs() {
        return new HashSet();
    }

    @Override // androidx.room.AbstractC4758x
    @NonNull
    public Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
        HashMap map = new HashMap();
        map.put(FlightsRecentSearchDAO.class, FlightsRecentSearchDAO_Impl.getRequiredConverters());
        map.put(PackageRecentSearchDAO.class, PackageRecentSearchDAO_Impl.getRequiredConverters());
        map.put(TripsViewDao.class, TripsViewDao_Impl.getRequiredConverters());
        map.put(TemplateDao.class, TemplateDao_Impl.getRequiredConverters());
        map.put(TripItineraryBuilderUserPreferencesDao.class, TripItineraryBuilderUserPreferencesDao_Impl.getRequiredConverters());
        return map;
    }

    @Override // com.expedia.bookings.data.AppDatabase
    public PackageRecentSearchDAO packagesRecentSearchDAO() {
        PackageRecentSearchDAO packageRecentSearchDAO;
        if (this._packageRecentSearchDAO != null) {
            return this._packageRecentSearchDAO;
        }
        synchronized (this) {
            try {
                if (this._packageRecentSearchDAO == null) {
                    this._packageRecentSearchDAO = new PackageRecentSearchDAO_Impl(this);
                }
                packageRecentSearchDAO = this._packageRecentSearchDAO;
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return packageRecentSearchDAO;
    }

    @Override // com.expedia.bookings.data.AppDatabase
    public TemplateDao templateDao() {
        TemplateDao templateDao;
        if (this._templateDao != null) {
            return this._templateDao;
        }
        synchronized (this) {
            try {
                if (this._templateDao == null) {
                    this._templateDao = new TemplateDao_Impl(this);
                }
                templateDao = this._templateDao;
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return templateDao;
    }

    @Override // com.expedia.bookings.data.AppDatabase
    public TripsViewDao tripsViewDao() {
        TripsViewDao tripsViewDao;
        if (this._tripsViewDao != null) {
            return this._tripsViewDao;
        }
        synchronized (this) {
            try {
                if (this._tripsViewDao == null) {
                    this._tripsViewDao = new TripsViewDao_Impl(this);
                }
                tripsViewDao = this._tripsViewDao;
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return tripsViewDao;
    }
}
