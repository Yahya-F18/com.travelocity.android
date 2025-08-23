package com.expedia.bookings.utils;

import android.database.SQLException;
import androidx.annotation.NonNull;
import p613t7.AbstractC71851b;
import p767y7.InterfaceC84911g;

/* loaded from: classes5.dex */
public class MigrationUtil {
    public static final AbstractC71851b MIGRATION_1_2;
    public static final AbstractC71851b MIGRATION_2_3;
    public static final AbstractC71851b MIGRATION_4_5 = new AbstractC71851b(4, 5) { // from class: com.expedia.bookings.utils.MigrationUtil.3
        @Override // p613t7.AbstractC71851b
        public void migrate(@NonNull InterfaceC84911g interfaceC84911g) throws SQLException {
            interfaceC84911g.mo22679R("CREATE TABLE IF NOT EXISTS `Trips` (`userId` TEXT NOT NULL, `tripsView` TEXT, PRIMARY KEY(`userId`))");
            interfaceC84911g.mo22679R("CREATE TABLE IF NOT EXISTS `FilteredTrips` (`userId` TEXT NOT NULL, `filter` TEXT NOT NULL, `tripsView` TEXT, PRIMARY KEY(`userId`, `filter`))");
            interfaceC84911g.mo22679R("CREATE TABLE IF NOT EXISTS `TripOverview` (`userId` TEXT NOT NULL, `tripViewId` TEXT NOT NULL, `tripsView` TEXT, PRIMARY KEY(`userId`, `tripViewId`))");
            interfaceC84911g.mo22679R("CREATE TABLE IF NOT EXISTS `TripItemDetails` (`userId` TEXT NOT NULL, `tripViewId` TEXT NOT NULL, `tripItemId` TEXT NOT NULL, `tripsView` TEXT, PRIMARY KEY(`userId`, `tripItemId`))");
        }
    };

    static {
        int i14 = 2;
        MIGRATION_1_2 = new AbstractC71851b(1, i14) { // from class: com.expedia.bookings.utils.MigrationUtil.1
            @Override // p613t7.AbstractC71851b
            public void migrate(InterfaceC84911g interfaceC84911g) throws SQLException {
                interfaceC84911g.mo22679R("CREATE TABLE IF NOT EXISTS `package_recent_searches` (`multiRoomAdults` TEXT NOT NULL, `multiRoomChildren` TEXT NOT NULL, `sourceAirportCode` TEXT NOT NULL, `destinationAirportCode` TEXT NOT NULL, `sourceSuggestion` BLOB NOT NULL, `destinationSuggestion` BLOB NOT NULL, `startDate` TEXT NOT NULL, `endDate` TEXT NOT NULL, `flightClass` TEXT NOT NULL, `dateSearchedOn` INTEGER NOT NULL, `amount` INTEGER NOT NULL, `currencyCode` TEXT NOT NULL, `adultTravelerCount` INTEGER NOT NULL, `childTraveler` TEXT NOT NULL, `isInfantInLap` INTEGER NOT NULL, `isRoundTrip` INTEGER NOT NULL, PRIMARY KEY(`sourceAirportCode`, `destinationAirportCode`, `startDate`, `endDate`, `flightClass`, `adultTravelerCount`, `childTraveler`))");
            }
        };
        MIGRATION_2_3 = new AbstractC71851b(i14, 3) { // from class: com.expedia.bookings.utils.MigrationUtil.2
            @Override // p613t7.AbstractC71851b
            public void migrate(InterfaceC84911g interfaceC84911g) throws SQLException {
                interfaceC84911g.mo22679R("CREATE TABLE IF NOT EXISTS `package_recent_searches_new` (`multiRoomAdults` TEXT NOT NULL, `multiRoomChildren` TEXT NOT NULL, `packageType` TEXT NOT NULL, `sourceAirportCode` TEXT NOT NULL, `destinationAirportCode` TEXT NOT NULL, `sourceSuggestion` BLOB NOT NULL, `destinationSuggestion` BLOB NOT NULL, `startDate` TEXT NOT NULL, `endDate` TEXT NOT NULL, `flightClass` TEXT NOT NULL, `dateSearchedOn` INTEGER NOT NULL, `amount` INTEGER NOT NULL, `currencyCode` TEXT NOT NULL, `adultTravelerCount` INTEGER NOT NULL, `childTraveler` TEXT NOT NULL, `isInfantInLap` INTEGER NOT NULL, `isRoundTrip` INTEGER NOT NULL, PRIMARY KEY(`sourceAirportCode`, `destinationAirportCode`, `startDate`, `endDate`, `flightClass`, `adultTravelerCount`, `childTraveler`, `packageType`))");
                interfaceC84911g.mo22679R("INSERT INTO package_recent_searches_new (multiRoomAdults, multiRoomChildren, packageType, sourceAirportCode, destinationAirportCode, sourceSuggestion, destinationSuggestion, startDate, endDate, flightClass, dateSearchedOn, amount, currencyCode, adultTravelerCount, childTraveler, isInfantInLap, isRoundTrip) SELECT multiRoomAdults, multiRoomChildren, 'FLIGHT_HOTEL', sourceAirportCode, destinationAirportCode, sourceSuggestion,  destinationSuggestion, startDate, endDate, flightClass, dateSearchedOn, amount, currencyCode, adultTravelerCount, childTraveler, isInfantInLap, isRoundTrip  FROM package_recent_searches");
                interfaceC84911g.mo22679R("DROP TABLE package_recent_searches");
                interfaceC84911g.mo22679R("ALTER TABLE package_recent_searches_new RENAME TO package_recent_searches");
            }
        };
    }
}
