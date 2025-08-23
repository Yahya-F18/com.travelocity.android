package com.expedia.bookings.commerce.search.recentSearch.data;

import android.database.Cursor;
import androidx.annotation.NonNull;
import androidx.room.AbstractC4737h0;
import androidx.room.AbstractC4740j;
import androidx.room.AbstractC4742k;
import androidx.room.AbstractC4758x;
import androidx.room.C4723a0;
import com.expedia.bookings.data.flights.FlightRecentSearch;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import p634u7.C74909d;
import p665v7.C77325a;
import p665v7.C77326b;
import p767y7.InterfaceC84915k;
import ws3.AbstractC80838f;

/* loaded from: classes4.dex */
public final class FlightsRecentSearchDAO_Impl extends FlightsRecentSearchDAO {
    private final AbstractC4758x __db;
    private final AbstractC4740j<FlightRecentSearch> __deletionAdapterOfFlightRecentSearch;
    private final AbstractC4742k<FlightRecentSearch> __insertionAdapterOfFlightRecentSearch;
    private final AbstractC4737h0 __preparedStmtOfClear;

    public FlightsRecentSearchDAO_Impl(@NonNull AbstractC4758x abstractC4758x) {
        this.__db = abstractC4758x;
        this.__insertionAdapterOfFlightRecentSearch = new AbstractC4742k<FlightRecentSearch>(abstractC4758x) { // from class: com.expedia.bookings.commerce.search.recentSearch.data.FlightsRecentSearchDAO_Impl.1
            @Override // androidx.room.AbstractC4737h0
            @NonNull
            public String createQuery() {
                return "INSERT OR REPLACE INTO `flight_recent_searches` (`sourceAirportCode`,`destinationAirportCode`,`sourceSuggestion`,`destinationSuggestion`,`startDate`,`endDate`,`flightClass`,`dateSearchedOn`,`adultTravelerCount`,`childTraveler`,`isInfantInLap`,`isRoundTrip`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?)";
            }

            @Override // androidx.room.AbstractC4742k
            public void bind(@NonNull InterfaceC84915k interfaceC84915k, @NonNull FlightRecentSearch flightRecentSearch) {
                interfaceC84915k.mo22656i(1, flightRecentSearch.getSourceAirportCode());
                interfaceC84915k.mo22656i(2, flightRecentSearch.getDestinationAirportCode());
                interfaceC84915k.mo22649H(3, flightRecentSearch.getSourceSuggestion());
                interfaceC84915k.mo22649H(4, flightRecentSearch.getDestinationSuggestion());
                interfaceC84915k.mo22656i(5, flightRecentSearch.getStartDate());
                interfaceC84915k.mo22656i(6, flightRecentSearch.getEndDate());
                interfaceC84915k.mo22656i(7, flightRecentSearch.getFlightClass());
                interfaceC84915k.mo22648G(8, flightRecentSearch.getDateSearchedOn());
                interfaceC84915k.mo22648G(9, flightRecentSearch.getAdultTravelerCount());
                interfaceC84915k.mo22656i(10, flightRecentSearch.getChildTraveler());
                interfaceC84915k.mo22648G(11, flightRecentSearch.getIsInfantInLap() ? 1L : 0L);
                interfaceC84915k.mo22648G(12, flightRecentSearch.getIsRoundTrip() ? 1L : 0L);
            }
        };
        this.__deletionAdapterOfFlightRecentSearch = new AbstractC4740j<FlightRecentSearch>(abstractC4758x) { // from class: com.expedia.bookings.commerce.search.recentSearch.data.FlightsRecentSearchDAO_Impl.2
            @Override // androidx.room.AbstractC4740j, androidx.room.AbstractC4737h0
            @NonNull
            public String createQuery() {
                return "DELETE FROM `flight_recent_searches` WHERE `sourceAirportCode` = ? AND `destinationAirportCode` = ? AND `isRoundTrip` = ?";
            }

            @Override // androidx.room.AbstractC4740j
            public void bind(@NonNull InterfaceC84915k interfaceC84915k, @NonNull FlightRecentSearch flightRecentSearch) {
                interfaceC84915k.mo22656i(1, flightRecentSearch.getSourceAirportCode());
                interfaceC84915k.mo22656i(2, flightRecentSearch.getDestinationAirportCode());
                interfaceC84915k.mo22648G(3, flightRecentSearch.getIsRoundTrip() ? 1L : 0L);
            }
        };
        this.__preparedStmtOfClear = new AbstractC4737h0(abstractC4758x) { // from class: com.expedia.bookings.commerce.search.recentSearch.data.FlightsRecentSearchDAO_Impl.3
            @Override // androidx.room.AbstractC4737h0
            @NonNull
            public String createQuery() {
                return "DELETE FROM flight_recent_searches";
            }
        };
    }

    @NonNull
    public static List<Class<?>> getRequiredConverters() {
        return Collections.EMPTY_LIST;
    }

    @Override // com.expedia.bookings.commerce.search.recentSearch.data.FlightsRecentSearchDAO
    public void clear() {
        this.__db.assertNotSuspendingTransaction();
        InterfaceC84915k interfaceC84915kAcquire = this.__preparedStmtOfClear.acquire();
        try {
            this.__db.beginTransaction();
            try {
                interfaceC84915kAcquire.mo22702q();
                this.__db.setTransactionSuccessful();
            } finally {
                this.__db.endTransaction();
            }
        } finally {
            this.__preparedStmtOfClear.release(interfaceC84915kAcquire);
        }
    }

    @Override // com.expedia.bookings.commerce.search.recentSearch.data.FlightsRecentSearchDAO
    public int count() {
        C4723a0 c4723a0M22647b = C4723a0.m22647b("SELECT count(*) FROM flight_recent_searches", 0);
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorM242635c = C77326b.m242635c(this.__db, c4723a0M22647b, false, null);
        try {
            return cursorM242635c.moveToFirst() ? cursorM242635c.getInt(0) : 0;
        } finally {
            cursorM242635c.close();
            c4723a0M22647b.release();
        }
    }

    @Override // com.expedia.bookings.commerce.search.recentSearch.data.FlightsRecentSearchDAO
    public void delete(FlightRecentSearch flightRecentSearch) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__deletionAdapterOfFlightRecentSearch.handle(flightRecentSearch);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.expedia.bookings.commerce.search.recentSearch.data.FlightsRecentSearchDAO
    public FlightRecentSearch getOldestRecentSearch() {
        C4723a0 c4723a0M22647b = C4723a0.m22647b("SELECT * FROM flight_recent_searches ORDER BY dateSearchedOn asc LIMIT 1", 0);
        this.__db.assertNotSuspendingTransaction();
        FlightRecentSearch flightRecentSearch = null;
        Cursor cursorM242635c = C77326b.m242635c(this.__db, c4723a0M22647b, false, null);
        try {
            int iM242632d = C77325a.m242632d(cursorM242635c, "sourceAirportCode");
            int iM242632d2 = C77325a.m242632d(cursorM242635c, "destinationAirportCode");
            int iM242632d3 = C77325a.m242632d(cursorM242635c, "sourceSuggestion");
            int iM242632d4 = C77325a.m242632d(cursorM242635c, "destinationSuggestion");
            int iM242632d5 = C77325a.m242632d(cursorM242635c, "startDate");
            int iM242632d6 = C77325a.m242632d(cursorM242635c, "endDate");
            int iM242632d7 = C77325a.m242632d(cursorM242635c, "flightClass");
            int iM242632d8 = C77325a.m242632d(cursorM242635c, "dateSearchedOn");
            int iM242632d9 = C77325a.m242632d(cursorM242635c, "adultTravelerCount");
            int iM242632d10 = C77325a.m242632d(cursorM242635c, "childTraveler");
            int iM242632d11 = C77325a.m242632d(cursorM242635c, "isInfantInLap");
            int iM242632d12 = C77325a.m242632d(cursorM242635c, "isRoundTrip");
            if (cursorM242635c.moveToFirst()) {
                flightRecentSearch = new FlightRecentSearch(cursorM242635c.getString(iM242632d), cursorM242635c.getString(iM242632d2), cursorM242635c.getBlob(iM242632d3), cursorM242635c.getBlob(iM242632d4), cursorM242635c.getString(iM242632d5), cursorM242635c.getString(iM242632d6), cursorM242635c.getString(iM242632d7), cursorM242635c.getLong(iM242632d8), cursorM242635c.getInt(iM242632d9), cursorM242635c.getString(iM242632d10), cursorM242635c.getInt(iM242632d11) != 0, cursorM242635c.getInt(iM242632d12) != 0);
            }
            return flightRecentSearch;
        } finally {
            cursorM242635c.close();
            c4723a0M22647b.release();
        }
    }

    @Override // com.expedia.bookings.commerce.search.recentSearch.data.FlightsRecentSearchDAO
    public void insert(FlightRecentSearch flightRecentSearch) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__insertionAdapterOfFlightRecentSearch.insert((AbstractC4742k<FlightRecentSearch>) flightRecentSearch);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.expedia.bookings.commerce.search.recentSearch.data.FlightsRecentSearchDAO
    public AbstractC80838f<List<FlightRecentSearch>> loadAll() {
        final C4723a0 c4723a0M22647b = C4723a0.m22647b("SELECT * FROM flight_recent_searches ORDER BY dateSearchedOn desc LIMIT 3", 0);
        return C74909d.m235240d(this.__db, false, new String[]{"flight_recent_searches"}, new Callable<List<FlightRecentSearch>>() { // from class: com.expedia.bookings.commerce.search.recentSearch.data.FlightsRecentSearchDAO_Impl.4
            public void finalize() {
                c4723a0M22647b.release();
            }

            @Override // java.util.concurrent.Callable
            @NonNull
            public List<FlightRecentSearch> call() throws Exception {
                Cursor cursorM242635c = C77326b.m242635c(FlightsRecentSearchDAO_Impl.this.__db, c4723a0M22647b, false, null);
                try {
                    int iM242632d = C77325a.m242632d(cursorM242635c, "sourceAirportCode");
                    int iM242632d2 = C77325a.m242632d(cursorM242635c, "destinationAirportCode");
                    int iM242632d3 = C77325a.m242632d(cursorM242635c, "sourceSuggestion");
                    int iM242632d4 = C77325a.m242632d(cursorM242635c, "destinationSuggestion");
                    int iM242632d5 = C77325a.m242632d(cursorM242635c, "startDate");
                    int iM242632d6 = C77325a.m242632d(cursorM242635c, "endDate");
                    int iM242632d7 = C77325a.m242632d(cursorM242635c, "flightClass");
                    int iM242632d8 = C77325a.m242632d(cursorM242635c, "dateSearchedOn");
                    int iM242632d9 = C77325a.m242632d(cursorM242635c, "adultTravelerCount");
                    int iM242632d10 = C77325a.m242632d(cursorM242635c, "childTraveler");
                    int iM242632d11 = C77325a.m242632d(cursorM242635c, "isInfantInLap");
                    int iM242632d12 = C77325a.m242632d(cursorM242635c, "isRoundTrip");
                    ArrayList arrayList = new ArrayList(cursorM242635c.getCount());
                    while (cursorM242635c.moveToNext()) {
                        arrayList.add(new FlightRecentSearch(cursorM242635c.getString(iM242632d), cursorM242635c.getString(iM242632d2), cursorM242635c.getBlob(iM242632d3), cursorM242635c.getBlob(iM242632d4), cursorM242635c.getString(iM242632d5), cursorM242635c.getString(iM242632d6), cursorM242635c.getString(iM242632d7), cursorM242635c.getLong(iM242632d8), cursorM242635c.getInt(iM242632d9), cursorM242635c.getString(iM242632d10), cursorM242635c.getInt(iM242632d11) != 0, cursorM242635c.getInt(iM242632d12) != 0));
                    }
                    return arrayList;
                } finally {
                    cursorM242635c.close();
                }
            }
        });
    }
}
