package com.expedia.legacy.search.data;

import android.database.Cursor;
import androidx.annotation.NonNull;
import androidx.room.AbstractC4737h0;
import androidx.room.AbstractC4740j;
import androidx.room.AbstractC4742k;
import androidx.room.AbstractC4758x;
import androidx.room.C4723a0;
import com.expedia.bookings.data.packages.PackageRecentSearch;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import p634u7.C74909d;
import p665v7.C77325a;
import p665v7.C77326b;
import p767y7.InterfaceC84915k;
import ws3.AbstractC80838f;

/* loaded from: classes5.dex */
public final class PackageRecentSearchDAO_Impl extends PackageRecentSearchDAO {
    private final AbstractC4758x __db;
    private final AbstractC4740j<PackageRecentSearch> __deletionAdapterOfPackageRecentSearch;
    private final AbstractC4742k<PackageRecentSearch> __insertionAdapterOfPackageRecentSearch;
    private final AbstractC4737h0 __preparedStmtOfClearPackagesData;

    public PackageRecentSearchDAO_Impl(@NonNull AbstractC4758x abstractC4758x) {
        this.__db = abstractC4758x;
        this.__insertionAdapterOfPackageRecentSearch = new AbstractC4742k<PackageRecentSearch>(abstractC4758x) { // from class: com.expedia.legacy.search.data.PackageRecentSearchDAO_Impl.1
            @Override // androidx.room.AbstractC4737h0
            @NonNull
            public String createQuery() {
                return "INSERT OR REPLACE INTO `package_recent_searches` (`multiRoomAdults`,`multiRoomChildren`,`packageType`,`sourceAirportCode`,`destinationAirportCode`,`sourceSuggestion`,`destinationSuggestion`,`startDate`,`endDate`,`flightClass`,`dateSearchedOn`,`adultTravelerCount`,`childTraveler`,`isInfantInLap`,`isRoundTrip`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
            }

            @Override // androidx.room.AbstractC4742k
            public void bind(@NonNull InterfaceC84915k interfaceC84915k, @NonNull PackageRecentSearch packageRecentSearch) {
                interfaceC84915k.mo22656i(1, packageRecentSearch.getMultiRoomAdults());
                interfaceC84915k.mo22656i(2, packageRecentSearch.getMultiRoomChildren());
                interfaceC84915k.mo22656i(3, packageRecentSearch.getPackageType());
                interfaceC84915k.mo22656i(4, packageRecentSearch.getSourceAirportCode());
                interfaceC84915k.mo22656i(5, packageRecentSearch.getDestinationAirportCode());
                interfaceC84915k.mo22649H(6, packageRecentSearch.getSourceSuggestion());
                interfaceC84915k.mo22649H(7, packageRecentSearch.getDestinationSuggestion());
                interfaceC84915k.mo22656i(8, packageRecentSearch.getStartDate());
                interfaceC84915k.mo22656i(9, packageRecentSearch.getEndDate());
                interfaceC84915k.mo22656i(10, packageRecentSearch.getFlightClass());
                interfaceC84915k.mo22648G(11, packageRecentSearch.getDateSearchedOn());
                interfaceC84915k.mo22648G(12, packageRecentSearch.getAdultTravelerCount());
                interfaceC84915k.mo22656i(13, packageRecentSearch.getChildTraveler());
                interfaceC84915k.mo22648G(14, packageRecentSearch.getIsInfantInLap() ? 1L : 0L);
                interfaceC84915k.mo22648G(15, packageRecentSearch.getIsRoundTrip() ? 1L : 0L);
            }
        };
        this.__deletionAdapterOfPackageRecentSearch = new AbstractC4740j<PackageRecentSearch>(abstractC4758x) { // from class: com.expedia.legacy.search.data.PackageRecentSearchDAO_Impl.2
            @Override // androidx.room.AbstractC4740j, androidx.room.AbstractC4737h0
            @NonNull
            public String createQuery() {
                return "DELETE FROM `package_recent_searches` WHERE `sourceAirportCode` = ? AND `destinationAirportCode` = ? AND `startDate` = ? AND `endDate` = ? AND `flightClass` = ? AND `adultTravelerCount` = ? AND `childTraveler` = ? AND `packageType` = ?";
            }

            @Override // androidx.room.AbstractC4740j
            public void bind(@NonNull InterfaceC84915k interfaceC84915k, @NonNull PackageRecentSearch packageRecentSearch) {
                interfaceC84915k.mo22656i(1, packageRecentSearch.getSourceAirportCode());
                interfaceC84915k.mo22656i(2, packageRecentSearch.getDestinationAirportCode());
                interfaceC84915k.mo22656i(3, packageRecentSearch.getStartDate());
                interfaceC84915k.mo22656i(4, packageRecentSearch.getEndDate());
                interfaceC84915k.mo22656i(5, packageRecentSearch.getFlightClass());
                interfaceC84915k.mo22648G(6, packageRecentSearch.getAdultTravelerCount());
                interfaceC84915k.mo22656i(7, packageRecentSearch.getChildTraveler());
                interfaceC84915k.mo22656i(8, packageRecentSearch.getPackageType());
            }
        };
        this.__preparedStmtOfClearPackagesData = new AbstractC4737h0(abstractC4758x) { // from class: com.expedia.legacy.search.data.PackageRecentSearchDAO_Impl.3
            @Override // androidx.room.AbstractC4737h0
            @NonNull
            public String createQuery() {
                return "DELETE FROM package_recent_searches";
            }
        };
    }

    @NonNull
    public static List<Class<?>> getRequiredConverters() {
        return Collections.EMPTY_LIST;
    }

    @Override // com.expedia.legacy.search.data.PackageRecentSearchDAO
    public void clearPackagesData() {
        this.__db.assertNotSuspendingTransaction();
        InterfaceC84915k interfaceC84915kAcquire = this.__preparedStmtOfClearPackagesData.acquire();
        try {
            this.__db.beginTransaction();
            try {
                interfaceC84915kAcquire.mo22702q();
                this.__db.setTransactionSuccessful();
            } finally {
                this.__db.endTransaction();
            }
        } finally {
            this.__preparedStmtOfClearPackagesData.release(interfaceC84915kAcquire);
        }
    }

    @Override // com.expedia.legacy.search.data.PackageRecentSearchDAO
    public int countForPackages() {
        C4723a0 c4723a0M22647b = C4723a0.m22647b("SELECT count(*) FROM package_recent_searches", 0);
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorM242635c = C77326b.m242635c(this.__db, c4723a0M22647b, false, null);
        try {
            return cursorM242635c.moveToFirst() ? cursorM242635c.getInt(0) : 0;
        } finally {
            cursorM242635c.close();
            c4723a0M22647b.release();
        }
    }

    @Override // com.expedia.legacy.search.data.PackageRecentSearchDAO
    public void delete(PackageRecentSearch packageRecentSearch) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__deletionAdapterOfPackageRecentSearch.handle(packageRecentSearch);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.expedia.legacy.search.data.PackageRecentSearchDAO
    public PackageRecentSearch getOldestRecentSearchPackages() throws Throwable {
        C4723a0 c4723a0;
        int iM242632d;
        int iM242632d2;
        int iM242632d3;
        int iM242632d4;
        int iM242632d5;
        int iM242632d6;
        int iM242632d7;
        int iM242632d8;
        int iM242632d9;
        int iM242632d10;
        int iM242632d11;
        int iM242632d12;
        int iM242632d13;
        int iM242632d14;
        PackageRecentSearch packageRecentSearch;
        C4723a0 c4723a0M22647b = C4723a0.m22647b("SELECT * FROM package_recent_searches ORDER BY dateSearchedOn asc LIMIT 1", 0);
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorM242635c = C77326b.m242635c(this.__db, c4723a0M22647b, false, null);
        try {
            iM242632d = C77325a.m242632d(cursorM242635c, "multiRoomAdults");
            iM242632d2 = C77325a.m242632d(cursorM242635c, "multiRoomChildren");
            iM242632d3 = C77325a.m242632d(cursorM242635c, "packageType");
            iM242632d4 = C77325a.m242632d(cursorM242635c, "sourceAirportCode");
            iM242632d5 = C77325a.m242632d(cursorM242635c, "destinationAirportCode");
            iM242632d6 = C77325a.m242632d(cursorM242635c, "sourceSuggestion");
            iM242632d7 = C77325a.m242632d(cursorM242635c, "destinationSuggestion");
            iM242632d8 = C77325a.m242632d(cursorM242635c, "startDate");
            iM242632d9 = C77325a.m242632d(cursorM242635c, "endDate");
            iM242632d10 = C77325a.m242632d(cursorM242635c, "flightClass");
            iM242632d11 = C77325a.m242632d(cursorM242635c, "dateSearchedOn");
            iM242632d12 = C77325a.m242632d(cursorM242635c, "adultTravelerCount");
            iM242632d13 = C77325a.m242632d(cursorM242635c, "childTraveler");
            iM242632d14 = C77325a.m242632d(cursorM242635c, "isInfantInLap");
            c4723a0 = c4723a0M22647b;
        } catch (Throwable th4) {
            th = th4;
            c4723a0 = c4723a0M22647b;
        }
        try {
            int iM242632d15 = C77325a.m242632d(cursorM242635c, "isRoundTrip");
            if (cursorM242635c.moveToFirst()) {
                packageRecentSearch = new PackageRecentSearch(cursorM242635c.getString(iM242632d4), cursorM242635c.getString(iM242632d5), cursorM242635c.getBlob(iM242632d6), cursorM242635c.getBlob(iM242632d7), cursorM242635c.getString(iM242632d8), cursorM242635c.getString(iM242632d9), cursorM242635c.getString(iM242632d10), cursorM242635c.getLong(iM242632d11), cursorM242635c.getInt(iM242632d12), cursorM242635c.getString(iM242632d13), cursorM242635c.getInt(iM242632d14) != 0, cursorM242635c.getInt(iM242632d15) != 0, cursorM242635c.getString(iM242632d), cursorM242635c.getString(iM242632d2), cursorM242635c.getString(iM242632d3));
            } else {
                packageRecentSearch = null;
            }
            cursorM242635c.close();
            c4723a0.release();
            return packageRecentSearch;
        } catch (Throwable th5) {
            th = th5;
            cursorM242635c.close();
            c4723a0.release();
            throw th;
        }
    }

    @Override // com.expedia.legacy.search.data.PackageRecentSearchDAO
    public void insert(PackageRecentSearch packageRecentSearch) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__insertionAdapterOfPackageRecentSearch.insert((AbstractC4742k<PackageRecentSearch>) packageRecentSearch);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.expedia.legacy.search.data.PackageRecentSearchDAO
    public AbstractC80838f<List<PackageRecentSearch>> loadAllForPackages() {
        final C4723a0 c4723a0M22647b = C4723a0.m22647b("SELECT * FROM package_recent_searches ORDER BY dateSearchedOn desc LIMIT 3", 0);
        return C74909d.m235240d(this.__db, false, new String[]{"package_recent_searches"}, new Callable<List<PackageRecentSearch>>() { // from class: com.expedia.legacy.search.data.PackageRecentSearchDAO_Impl.4
            public void finalize() {
                c4723a0M22647b.release();
            }

            @Override // java.util.concurrent.Callable
            @NonNull
            public List<PackageRecentSearch> call() throws Exception {
                Cursor cursorM242635c = C77326b.m242635c(PackageRecentSearchDAO_Impl.this.__db, c4723a0M22647b, false, null);
                try {
                    int iM242632d = C77325a.m242632d(cursorM242635c, "multiRoomAdults");
                    int iM242632d2 = C77325a.m242632d(cursorM242635c, "multiRoomChildren");
                    int iM242632d3 = C77325a.m242632d(cursorM242635c, "packageType");
                    int iM242632d4 = C77325a.m242632d(cursorM242635c, "sourceAirportCode");
                    int iM242632d5 = C77325a.m242632d(cursorM242635c, "destinationAirportCode");
                    int iM242632d6 = C77325a.m242632d(cursorM242635c, "sourceSuggestion");
                    int iM242632d7 = C77325a.m242632d(cursorM242635c, "destinationSuggestion");
                    int iM242632d8 = C77325a.m242632d(cursorM242635c, "startDate");
                    int iM242632d9 = C77325a.m242632d(cursorM242635c, "endDate");
                    int iM242632d10 = C77325a.m242632d(cursorM242635c, "flightClass");
                    int iM242632d11 = C77325a.m242632d(cursorM242635c, "dateSearchedOn");
                    int iM242632d12 = C77325a.m242632d(cursorM242635c, "adultTravelerCount");
                    int iM242632d13 = C77325a.m242632d(cursorM242635c, "childTraveler");
                    int iM242632d14 = C77325a.m242632d(cursorM242635c, "isInfantInLap");
                    int iM242632d15 = C77325a.m242632d(cursorM242635c, "isRoundTrip");
                    int i14 = iM242632d14;
                    ArrayList arrayList = new ArrayList(cursorM242635c.getCount());
                    while (cursorM242635c.moveToNext()) {
                        String string = cursorM242635c.getString(iM242632d);
                        int i15 = i14;
                        int i16 = iM242632d;
                        int i17 = iM242632d15;
                        iM242632d15 = i17;
                        arrayList.add(new PackageRecentSearch(cursorM242635c.getString(iM242632d4), cursorM242635c.getString(iM242632d5), cursorM242635c.getBlob(iM242632d6), cursorM242635c.getBlob(iM242632d7), cursorM242635c.getString(iM242632d8), cursorM242635c.getString(iM242632d9), cursorM242635c.getString(iM242632d10), cursorM242635c.getLong(iM242632d11), cursorM242635c.getInt(iM242632d12), cursorM242635c.getString(iM242632d13), cursorM242635c.getInt(i15) != 0, cursorM242635c.getInt(i17) != 0, string, cursorM242635c.getString(iM242632d2), cursorM242635c.getString(iM242632d3)));
                        iM242632d = i16;
                        i14 = i15;
                    }
                    return arrayList;
                } finally {
                    cursorM242635c.close();
                }
            }
        });
    }
}
