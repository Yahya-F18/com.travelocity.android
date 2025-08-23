package com.expedia.bookings.sdui.p087db.dao;

import android.database.Cursor;
import androidx.annotation.NonNull;
import androidx.room.AbstractC4737h0;
import androidx.room.AbstractC4742k;
import androidx.room.AbstractC4758x;
import androidx.room.C4723a0;
import androidx.room.C4732f;
import aw3.InterfaceC5604i;
import com.expedia.bookings.data.converters.ListConverter;
import com.expedia.bookings.data.sdui.trips.SDUITripsDrawer;
import com.expedia.bookings.data.sdui.trips.SDUITripsView;
import com.expedia.bookings.sdui.p087db.TripsDrawerConverter;
import com.expedia.bookings.sdui.p087db.TripsViewConverter;
import com.expedia.bookings.sdui.p087db.dbo.FilteredTrips;
import com.expedia.bookings.sdui.p087db.dbo.ItemEmailItinerary;
import com.expedia.bookings.sdui.p087db.dbo.TripDetails;
import com.expedia.bookings.sdui.p087db.dbo.TripOverview;
import com.expedia.bookings.sdui.p087db.dbo.Trips;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p665v7.C77325a;
import p665v7.C77326b;
import p767y7.InterfaceC84915k;

/* loaded from: classes3.dex */
public final class TripsViewDao_Impl implements TripsViewDao {
    private final AbstractC4758x __db;
    private final AbstractC4742k<FilteredTrips> __insertionAdapterOfFilteredTrips;
    private final AbstractC4742k<ItemEmailItinerary> __insertionAdapterOfItemEmailItinerary;
    private final AbstractC4742k<TripDetails> __insertionAdapterOfTripDetails;
    private final AbstractC4742k<TripOverview> __insertionAdapterOfTripOverview;
    private final AbstractC4742k<Trips> __insertionAdapterOfTrips;
    private final ListConverter __listConverter = new ListConverter();
    private final AbstractC4737h0 __preparedStmtOfClearFilteredTrips;
    private final AbstractC4737h0 __preparedStmtOfClearItemEmailItinerary;
    private final AbstractC4737h0 __preparedStmtOfClearTripCreation;
    private final AbstractC4737h0 __preparedStmtOfClearTripItemDetails;
    private final AbstractC4737h0 __preparedStmtOfClearTripOverview;
    private final AbstractC4737h0 __preparedStmtOfClearTrips;

    public TripsViewDao_Impl(@NonNull AbstractC4758x abstractC4758x) {
        this.__db = abstractC4758x;
        this.__insertionAdapterOfTrips = new AbstractC4742k<Trips>(abstractC4758x) { // from class: com.expedia.bookings.sdui.db.dao.TripsViewDao_Impl.1
            @Override // androidx.room.AbstractC4737h0
            @NonNull
            public String createQuery() {
                return "INSERT OR REPLACE INTO `Trips` (`userId`,`tripsView`,`segments`) VALUES (?,?,?)";
            }

            @Override // androidx.room.AbstractC4742k
            public void bind(@NonNull InterfaceC84915k interfaceC84915k, @NonNull Trips trips) {
                String json;
                interfaceC84915k.mo22656i(1, trips.getUserId());
                if (trips.getTripsView() == null) {
                    json = null;
                } else {
                    TripsViewConverter tripsViewConverter = TripsViewConverter.INSTANCE;
                    json = TripsViewConverter.toJson(trips.getTripsView());
                }
                if (json == null) {
                    interfaceC84915k.mo22650L(2);
                } else {
                    interfaceC84915k.mo22656i(2, json);
                }
                String strFromListOfStrings = TripsViewDao_Impl.this.__listConverter.fromListOfStrings(trips.getSegments());
                if (strFromListOfStrings == null) {
                    interfaceC84915k.mo22650L(3);
                } else {
                    interfaceC84915k.mo22656i(3, strFromListOfStrings);
                }
            }
        };
        this.__insertionAdapterOfFilteredTrips = new AbstractC4742k<FilteredTrips>(abstractC4758x) { // from class: com.expedia.bookings.sdui.db.dao.TripsViewDao_Impl.2
            @Override // androidx.room.AbstractC4737h0
            @NonNull
            public String createQuery() {
                return "INSERT OR REPLACE INTO `FilteredTrips` (`userId`,`filter`,`tripsView`) VALUES (?,?,?)";
            }

            @Override // androidx.room.AbstractC4742k
            public void bind(@NonNull InterfaceC84915k interfaceC84915k, @NonNull FilteredTrips filteredTrips) {
                String json;
                interfaceC84915k.mo22656i(1, filteredTrips.getUserId());
                interfaceC84915k.mo22656i(2, filteredTrips.getFilter());
                if (filteredTrips.getTripsView() == null) {
                    json = null;
                } else {
                    TripsViewConverter tripsViewConverter = TripsViewConverter.INSTANCE;
                    json = TripsViewConverter.toJson(filteredTrips.getTripsView());
                }
                if (json == null) {
                    interfaceC84915k.mo22650L(3);
                } else {
                    interfaceC84915k.mo22656i(3, json);
                }
            }
        };
        this.__insertionAdapterOfTripOverview = new AbstractC4742k<TripOverview>(abstractC4758x) { // from class: com.expedia.bookings.sdui.db.dao.TripsViewDao_Impl.3
            @Override // androidx.room.AbstractC4737h0
            @NonNull
            public String createQuery() {
                return "INSERT OR REPLACE INTO `TripOverview` (`userId`,`tripViewId`,`segments`,`tripsView`) VALUES (?,?,?,?)";
            }

            @Override // androidx.room.AbstractC4742k
            public void bind(@NonNull InterfaceC84915k interfaceC84915k, @NonNull TripOverview tripOverview) {
                String json;
                interfaceC84915k.mo22656i(1, tripOverview.getUserId());
                interfaceC84915k.mo22656i(2, tripOverview.getTripViewId());
                String strFromListOfStrings = TripsViewDao_Impl.this.__listConverter.fromListOfStrings(tripOverview.getSegments());
                if (strFromListOfStrings == null) {
                    interfaceC84915k.mo22650L(3);
                } else {
                    interfaceC84915k.mo22656i(3, strFromListOfStrings);
                }
                if (tripOverview.getTripsView() == null) {
                    json = null;
                } else {
                    TripsViewConverter tripsViewConverter = TripsViewConverter.INSTANCE;
                    json = TripsViewConverter.toJson(tripOverview.getTripsView());
                }
                if (json == null) {
                    interfaceC84915k.mo22650L(4);
                } else {
                    interfaceC84915k.mo22656i(4, json);
                }
            }
        };
        this.__insertionAdapterOfTripDetails = new AbstractC4742k<TripDetails>(abstractC4758x) { // from class: com.expedia.bookings.sdui.db.dao.TripsViewDao_Impl.4
            @Override // androidx.room.AbstractC4737h0
            @NonNull
            public String createQuery() {
                return "INSERT OR REPLACE INTO `TripDetails` (`tripItemId`,`tripsView`,`pageName`,`segments`) VALUES (?,?,?,?)";
            }

            @Override // androidx.room.AbstractC4742k
            public void bind(@NonNull InterfaceC84915k interfaceC84915k, @NonNull TripDetails tripDetails) {
                String json;
                interfaceC84915k.mo22656i(1, tripDetails.getTripItemId());
                if (tripDetails.getTripsView() == null) {
                    json = null;
                } else {
                    TripsViewConverter tripsViewConverter = TripsViewConverter.INSTANCE;
                    json = TripsViewConverter.toJson(tripDetails.getTripsView());
                }
                if (json == null) {
                    interfaceC84915k.mo22650L(2);
                } else {
                    interfaceC84915k.mo22656i(2, json);
                }
                interfaceC84915k.mo22648G(3, tripDetails.getPageName());
                String strFromListOfStrings = TripsViewDao_Impl.this.__listConverter.fromListOfStrings(tripDetails.getSegments());
                if (strFromListOfStrings == null) {
                    interfaceC84915k.mo22650L(4);
                } else {
                    interfaceC84915k.mo22656i(4, strFromListOfStrings);
                }
            }
        };
        this.__insertionAdapterOfItemEmailItinerary = new AbstractC4742k<ItemEmailItinerary>(abstractC4758x) { // from class: com.expedia.bookings.sdui.db.dao.TripsViewDao_Impl.5
            @Override // androidx.room.AbstractC4737h0
            @NonNull
            public String createQuery() {
                return "INSERT OR REPLACE INTO `ItemEmailItinerary` (`tripViewId`,`tripItemId`,`userId`,`tripsView`) VALUES (?,?,?,?)";
            }

            @Override // androidx.room.AbstractC4742k
            public void bind(@NonNull InterfaceC84915k interfaceC84915k, @NonNull ItemEmailItinerary itemEmailItinerary) {
                String json;
                interfaceC84915k.mo22656i(1, itemEmailItinerary.getTripViewId());
                interfaceC84915k.mo22656i(2, itemEmailItinerary.getTripItemId());
                interfaceC84915k.mo22656i(3, itemEmailItinerary.getUserId());
                if (itemEmailItinerary.getTripsView() == null) {
                    json = null;
                } else {
                    TripsDrawerConverter tripsDrawerConverter = TripsDrawerConverter.INSTANCE;
                    json = TripsDrawerConverter.toJson(itemEmailItinerary.getTripsView());
                }
                if (json == null) {
                    interfaceC84915k.mo22650L(4);
                } else {
                    interfaceC84915k.mo22656i(4, json);
                }
            }
        };
        this.__preparedStmtOfClearTrips = new AbstractC4737h0(abstractC4758x) { // from class: com.expedia.bookings.sdui.db.dao.TripsViewDao_Impl.6
            @Override // androidx.room.AbstractC4737h0
            @NonNull
            public String createQuery() {
                return "DELETE FROM Trips";
            }
        };
        this.__preparedStmtOfClearFilteredTrips = new AbstractC4737h0(abstractC4758x) { // from class: com.expedia.bookings.sdui.db.dao.TripsViewDao_Impl.7
            @Override // androidx.room.AbstractC4737h0
            @NonNull
            public String createQuery() {
                return "DELETE FROM FilteredTrips";
            }
        };
        this.__preparedStmtOfClearTripOverview = new AbstractC4737h0(abstractC4758x) { // from class: com.expedia.bookings.sdui.db.dao.TripsViewDao_Impl.8
            @Override // androidx.room.AbstractC4737h0
            @NonNull
            public String createQuery() {
                return "DELETE FROM TripOverview";
            }
        };
        this.__preparedStmtOfClearTripItemDetails = new AbstractC4737h0(abstractC4758x) { // from class: com.expedia.bookings.sdui.db.dao.TripsViewDao_Impl.9
            @Override // androidx.room.AbstractC4737h0
            @NonNull
            public String createQuery() {
                return "DELETE FROM TripDetails";
            }
        };
        this.__preparedStmtOfClearItemEmailItinerary = new AbstractC4737h0(abstractC4758x) { // from class: com.expedia.bookings.sdui.db.dao.TripsViewDao_Impl.10
            @Override // androidx.room.AbstractC4737h0
            @NonNull
            public String createQuery() {
                return "DELETE FROM ItemEmailItinerary";
            }
        };
        this.__preparedStmtOfClearTripCreation = new AbstractC4737h0(abstractC4758x) { // from class: com.expedia.bookings.sdui.db.dao.TripsViewDao_Impl.11
            @Override // androidx.room.AbstractC4737h0
            @NonNull
            public String createQuery() {
                return "DELETE FROM TripCreation";
            }
        };
    }

    @NonNull
    public static List<Class<?>> getRequiredConverters() {
        return Collections.EMPTY_LIST;
    }

    @Override // com.expedia.bookings.sdui.p087db.dao.TripsViewDao
    public Object clearFilteredTrips(Continuation<? super Unit> continuation) {
        return C4732f.m22720c(this.__db, true, new Callable<Unit>() { // from class: com.expedia.bookings.sdui.db.dao.TripsViewDao_Impl.19
            @Override // java.util.concurrent.Callable
            @NonNull
            public Unit call() throws Exception {
                InterfaceC84915k interfaceC84915kAcquire = TripsViewDao_Impl.this.__preparedStmtOfClearFilteredTrips.acquire();
                try {
                    TripsViewDao_Impl.this.__db.beginTransaction();
                    try {
                        interfaceC84915kAcquire.mo22702q();
                        TripsViewDao_Impl.this.__db.setTransactionSuccessful();
                        return Unit.f159932a;
                    } finally {
                        TripsViewDao_Impl.this.__db.endTransaction();
                    }
                } finally {
                    TripsViewDao_Impl.this.__preparedStmtOfClearFilteredTrips.release(interfaceC84915kAcquire);
                }
            }
        }, continuation);
    }

    @Override // com.expedia.bookings.sdui.p087db.dao.TripsViewDao
    public Object clearItemEmailItinerary(Continuation<? super Unit> continuation) {
        return C4732f.m22720c(this.__db, true, new Callable<Unit>() { // from class: com.expedia.bookings.sdui.db.dao.TripsViewDao_Impl.21
            @Override // java.util.concurrent.Callable
            @NonNull
            public Unit call() throws Exception {
                InterfaceC84915k interfaceC84915kAcquire = TripsViewDao_Impl.this.__preparedStmtOfClearItemEmailItinerary.acquire();
                try {
                    TripsViewDao_Impl.this.__db.beginTransaction();
                    try {
                        interfaceC84915kAcquire.mo22702q();
                        TripsViewDao_Impl.this.__db.setTransactionSuccessful();
                        return Unit.f159932a;
                    } finally {
                        TripsViewDao_Impl.this.__db.endTransaction();
                    }
                } finally {
                    TripsViewDao_Impl.this.__preparedStmtOfClearItemEmailItinerary.release(interfaceC84915kAcquire);
                }
            }
        }, continuation);
    }

    @Override // com.expedia.bookings.sdui.p087db.dao.TripsViewDao
    public Object clearTripCreation(Continuation<? super Unit> continuation) {
        return C4732f.m22720c(this.__db, true, new Callable<Unit>() { // from class: com.expedia.bookings.sdui.db.dao.TripsViewDao_Impl.22
            @Override // java.util.concurrent.Callable
            @NonNull
            public Unit call() throws Exception {
                InterfaceC84915k interfaceC84915kAcquire = TripsViewDao_Impl.this.__preparedStmtOfClearTripCreation.acquire();
                try {
                    TripsViewDao_Impl.this.__db.beginTransaction();
                    try {
                        interfaceC84915kAcquire.mo22702q();
                        TripsViewDao_Impl.this.__db.setTransactionSuccessful();
                        return Unit.f159932a;
                    } finally {
                        TripsViewDao_Impl.this.__db.endTransaction();
                    }
                } finally {
                    TripsViewDao_Impl.this.__preparedStmtOfClearTripCreation.release(interfaceC84915kAcquire);
                }
            }
        }, continuation);
    }

    @Override // com.expedia.bookings.sdui.p087db.dao.TripsViewDao
    public void clearTripItemDetails() {
        this.__db.assertNotSuspendingTransaction();
        InterfaceC84915k interfaceC84915kAcquire = this.__preparedStmtOfClearTripItemDetails.acquire();
        try {
            this.__db.beginTransaction();
            try {
                interfaceC84915kAcquire.mo22702q();
                this.__db.setTransactionSuccessful();
            } finally {
                this.__db.endTransaction();
            }
        } finally {
            this.__preparedStmtOfClearTripItemDetails.release(interfaceC84915kAcquire);
        }
    }

    @Override // com.expedia.bookings.sdui.p087db.dao.TripsViewDao
    public Object clearTripOverview(Continuation<? super Unit> continuation) {
        return C4732f.m22720c(this.__db, true, new Callable<Unit>() { // from class: com.expedia.bookings.sdui.db.dao.TripsViewDao_Impl.20
            @Override // java.util.concurrent.Callable
            @NonNull
            public Unit call() throws Exception {
                InterfaceC84915k interfaceC84915kAcquire = TripsViewDao_Impl.this.__preparedStmtOfClearTripOverview.acquire();
                try {
                    TripsViewDao_Impl.this.__db.beginTransaction();
                    try {
                        interfaceC84915kAcquire.mo22702q();
                        TripsViewDao_Impl.this.__db.setTransactionSuccessful();
                        return Unit.f159932a;
                    } finally {
                        TripsViewDao_Impl.this.__db.endTransaction();
                    }
                } finally {
                    TripsViewDao_Impl.this.__preparedStmtOfClearTripOverview.release(interfaceC84915kAcquire);
                }
            }
        }, continuation);
    }

    @Override // com.expedia.bookings.sdui.p087db.dao.TripsViewDao
    public Object clearTrips(Continuation<? super Unit> continuation) {
        return C4732f.m22720c(this.__db, true, new Callable<Unit>() { // from class: com.expedia.bookings.sdui.db.dao.TripsViewDao_Impl.18
            @Override // java.util.concurrent.Callable
            @NonNull
            public Unit call() throws Exception {
                InterfaceC84915k interfaceC84915kAcquire = TripsViewDao_Impl.this.__preparedStmtOfClearTrips.acquire();
                try {
                    TripsViewDao_Impl.this.__db.beginTransaction();
                    try {
                        interfaceC84915kAcquire.mo22702q();
                        TripsViewDao_Impl.this.__db.setTransactionSuccessful();
                        return Unit.f159932a;
                    } finally {
                        TripsViewDao_Impl.this.__db.endTransaction();
                    }
                } finally {
                    TripsViewDao_Impl.this.__preparedStmtOfClearTrips.release(interfaceC84915kAcquire);
                }
            }
        }, continuation);
    }

    @Override // com.expedia.bookings.sdui.p087db.dao.TripsViewDao
    public InterfaceC5604i<FilteredTrips> filteredTrips(String str, String str2) {
        final C4723a0 c4723a0M22647b = C4723a0.m22647b("SELECT * FROM FilteredTrips WHERE userId = ? AND filter = ?", 2);
        c4723a0M22647b.mo22656i(1, str);
        c4723a0M22647b.mo22656i(2, str2);
        return C4732f.m22718a(this.__db, false, new String[]{"FilteredTrips"}, new Callable<FilteredTrips>() { // from class: com.expedia.bookings.sdui.db.dao.TripsViewDao_Impl.24
            public void finalize() {
                c4723a0M22647b.release();
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public FilteredTrips call() throws Exception {
                FilteredTrips filteredTrips = null;
                SDUITripsView sDUITripsViewFromJson = null;
                Cursor cursorM242635c = C77326b.m242635c(TripsViewDao_Impl.this.__db, c4723a0M22647b, false, null);
                try {
                    int iM242632d = C77325a.m242632d(cursorM242635c, "userId");
                    int iM242632d2 = C77325a.m242632d(cursorM242635c, "filter");
                    int iM242632d3 = C77325a.m242632d(cursorM242635c, "tripsView");
                    if (cursorM242635c.moveToFirst()) {
                        String string = cursorM242635c.getString(iM242632d);
                        String string2 = cursorM242635c.getString(iM242632d2);
                        String string3 = cursorM242635c.isNull(iM242632d3) ? null : cursorM242635c.getString(iM242632d3);
                        if (string3 != null) {
                            sDUITripsViewFromJson = TripsViewConverter.fromJson(string3);
                        }
                        filteredTrips = new FilteredTrips(string, string2, sDUITripsViewFromJson);
                    }
                    return filteredTrips;
                } finally {
                    cursorM242635c.close();
                }
            }
        });
    }

    @Override // com.expedia.bookings.sdui.p087db.dao.TripsViewDao
    public InterfaceC5604i<ItemEmailItinerary> itemEmailItinerary(String str, String str2, String str3) {
        final C4723a0 c4723a0M22647b = C4723a0.m22647b("SELECT * FROM ItemEmailItinerary WHERE tripViewId = ? AND tripItemId = ? AND userId = ?", 3);
        c4723a0M22647b.mo22656i(1, str);
        c4723a0M22647b.mo22656i(2, str2);
        c4723a0M22647b.mo22656i(3, str3);
        return C4732f.m22718a(this.__db, false, new String[]{"ItemEmailItinerary"}, new Callable<ItemEmailItinerary>() { // from class: com.expedia.bookings.sdui.db.dao.TripsViewDao_Impl.27
            public void finalize() {
                c4723a0M22647b.release();
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public ItemEmailItinerary call() throws Exception {
                ItemEmailItinerary itemEmailItinerary = null;
                SDUITripsDrawer sDUITripsDrawerFromJson = null;
                Cursor cursorM242635c = C77326b.m242635c(TripsViewDao_Impl.this.__db, c4723a0M22647b, false, null);
                try {
                    int iM242632d = C77325a.m242632d(cursorM242635c, "tripViewId");
                    int iM242632d2 = C77325a.m242632d(cursorM242635c, "tripItemId");
                    int iM242632d3 = C77325a.m242632d(cursorM242635c, "userId");
                    int iM242632d4 = C77325a.m242632d(cursorM242635c, "tripsView");
                    if (cursorM242635c.moveToFirst()) {
                        String string = cursorM242635c.getString(iM242632d);
                        String string2 = cursorM242635c.getString(iM242632d2);
                        String string3 = cursorM242635c.getString(iM242632d3);
                        String string4 = cursorM242635c.isNull(iM242632d4) ? null : cursorM242635c.getString(iM242632d4);
                        if (string4 != null) {
                            sDUITripsDrawerFromJson = TripsDrawerConverter.fromJson(string4);
                        }
                        itemEmailItinerary = new ItemEmailItinerary(string, string2, string3, sDUITripsDrawerFromJson);
                    }
                    return itemEmailItinerary;
                } finally {
                    cursorM242635c.close();
                }
            }
        });
    }

    @Override // com.expedia.bookings.sdui.p087db.dao.TripsViewDao
    public Object saveFilteredTrips(final FilteredTrips filteredTrips, Continuation<? super Unit> continuation) {
        return C4732f.m22720c(this.__db, true, new Callable<Unit>() { // from class: com.expedia.bookings.sdui.db.dao.TripsViewDao_Impl.13
            @Override // java.util.concurrent.Callable
            @NonNull
            public Unit call() throws Exception {
                TripsViewDao_Impl.this.__db.beginTransaction();
                try {
                    TripsViewDao_Impl.this.__insertionAdapterOfFilteredTrips.insert((AbstractC4742k) filteredTrips);
                    TripsViewDao_Impl.this.__db.setTransactionSuccessful();
                    return Unit.f159932a;
                } finally {
                    TripsViewDao_Impl.this.__db.endTransaction();
                }
            }
        }, continuation);
    }

    @Override // com.expedia.bookings.sdui.p087db.dao.TripsViewDao
    public Object saveItemEmailItinerary(final ItemEmailItinerary itemEmailItinerary, Continuation<? super Unit> continuation) {
        return C4732f.m22720c(this.__db, true, new Callable<Unit>() { // from class: com.expedia.bookings.sdui.db.dao.TripsViewDao_Impl.17
            @Override // java.util.concurrent.Callable
            @NonNull
            public Unit call() throws Exception {
                TripsViewDao_Impl.this.__db.beginTransaction();
                try {
                    TripsViewDao_Impl.this.__insertionAdapterOfItemEmailItinerary.insert((AbstractC4742k) itemEmailItinerary);
                    TripsViewDao_Impl.this.__db.setTransactionSuccessful();
                    return Unit.f159932a;
                } finally {
                    TripsViewDao_Impl.this.__db.endTransaction();
                }
            }
        }, continuation);
    }

    @Override // com.expedia.bookings.sdui.p087db.dao.TripsViewDao
    public Object savePendingInviteInfo(final TripDetails tripDetails, Continuation<? super Unit> continuation) {
        return C4732f.m22720c(this.__db, true, new Callable<Unit>() { // from class: com.expedia.bookings.sdui.db.dao.TripsViewDao_Impl.16
            @Override // java.util.concurrent.Callable
            @NonNull
            public Unit call() throws Exception {
                TripsViewDao_Impl.this.__db.beginTransaction();
                try {
                    TripsViewDao_Impl.this.__insertionAdapterOfTripDetails.insert((AbstractC4742k) tripDetails);
                    TripsViewDao_Impl.this.__db.setTransactionSuccessful();
                    return Unit.f159932a;
                } finally {
                    TripsViewDao_Impl.this.__db.endTransaction();
                }
            }
        }, continuation);
    }

    @Override // com.expedia.bookings.sdui.p087db.dao.TripsViewDao
    public Object saveTripItemDetails(final TripDetails tripDetails, Continuation<? super Unit> continuation) {
        return C4732f.m22720c(this.__db, true, new Callable<Unit>() { // from class: com.expedia.bookings.sdui.db.dao.TripsViewDao_Impl.15
            @Override // java.util.concurrent.Callable
            @NonNull
            public Unit call() throws Exception {
                TripsViewDao_Impl.this.__db.beginTransaction();
                try {
                    TripsViewDao_Impl.this.__insertionAdapterOfTripDetails.insert((AbstractC4742k) tripDetails);
                    TripsViewDao_Impl.this.__db.setTransactionSuccessful();
                    return Unit.f159932a;
                } finally {
                    TripsViewDao_Impl.this.__db.endTransaction();
                }
            }
        }, continuation);
    }

    @Override // com.expedia.bookings.sdui.p087db.dao.TripsViewDao
    public Object saveTripOverview(final TripOverview tripOverview, Continuation<? super Unit> continuation) {
        return C4732f.m22720c(this.__db, true, new Callable<Unit>() { // from class: com.expedia.bookings.sdui.db.dao.TripsViewDao_Impl.14
            @Override // java.util.concurrent.Callable
            @NonNull
            public Unit call() throws Exception {
                TripsViewDao_Impl.this.__db.beginTransaction();
                try {
                    TripsViewDao_Impl.this.__insertionAdapterOfTripOverview.insert((AbstractC4742k) tripOverview);
                    TripsViewDao_Impl.this.__db.setTransactionSuccessful();
                    return Unit.f159932a;
                } finally {
                    TripsViewDao_Impl.this.__db.endTransaction();
                }
            }
        }, continuation);
    }

    @Override // com.expedia.bookings.sdui.p087db.dao.TripsViewDao
    public Object saveTrips(final Trips trips, Continuation<? super Unit> continuation) {
        return C4732f.m22720c(this.__db, true, new Callable<Unit>() { // from class: com.expedia.bookings.sdui.db.dao.TripsViewDao_Impl.12
            @Override // java.util.concurrent.Callable
            @NonNull
            public Unit call() throws Exception {
                TripsViewDao_Impl.this.__db.beginTransaction();
                try {
                    TripsViewDao_Impl.this.__insertionAdapterOfTrips.insert((AbstractC4742k) trips);
                    TripsViewDao_Impl.this.__db.setTransactionSuccessful();
                    return Unit.f159932a;
                } finally {
                    TripsViewDao_Impl.this.__db.endTransaction();
                }
            }
        }, continuation);
    }

    @Override // com.expedia.bookings.sdui.p087db.dao.TripsViewDao
    public InterfaceC5604i<TripDetails> tripItemDetails(String str, int i14, List<String> list) {
        final C4723a0 c4723a0M22647b = C4723a0.m22647b("SELECT * FROM TripDetails WHERE tripItemId = ? AND pageName = ? AND segments = ?", 3);
        c4723a0M22647b.mo22656i(1, str);
        c4723a0M22647b.mo22648G(2, i14);
        String strFromListOfStrings = this.__listConverter.fromListOfStrings(list);
        if (strFromListOfStrings == null) {
            c4723a0M22647b.mo22650L(3);
        } else {
            c4723a0M22647b.mo22656i(3, strFromListOfStrings);
        }
        return C4732f.m22718a(this.__db, false, new String[]{"TripDetails"}, new Callable<TripDetails>() { // from class: com.expedia.bookings.sdui.db.dao.TripsViewDao_Impl.26
            public void finalize() {
                c4723a0M22647b.release();
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public TripDetails call() throws Exception {
                TripDetails tripDetails = null;
                String string = null;
                Cursor cursorM242635c = C77326b.m242635c(TripsViewDao_Impl.this.__db, c4723a0M22647b, false, null);
                try {
                    int iM242632d = C77325a.m242632d(cursorM242635c, "tripItemId");
                    int iM242632d2 = C77325a.m242632d(cursorM242635c, "tripsView");
                    int iM242632d3 = C77325a.m242632d(cursorM242635c, "pageName");
                    int iM242632d4 = C77325a.m242632d(cursorM242635c, "segments");
                    if (cursorM242635c.moveToFirst()) {
                        String string2 = cursorM242635c.getString(iM242632d);
                        String string3 = cursorM242635c.isNull(iM242632d2) ? null : cursorM242635c.getString(iM242632d2);
                        SDUITripsView sDUITripsViewFromJson = string3 == null ? null : TripsViewConverter.fromJson(string3);
                        int i15 = cursorM242635c.getInt(iM242632d3);
                        if (!cursorM242635c.isNull(iM242632d4)) {
                            string = cursorM242635c.getString(iM242632d4);
                        }
                        List<String> listOfStrings = TripsViewDao_Impl.this.__listConverter.toListOfStrings(string);
                        if (listOfStrings == null) {
                            throw new IllegalStateException("Expected NON-NULL 'java.util.List<java.lang.String>', but it was NULL.");
                        }
                        tripDetails = new TripDetails(string2, sDUITripsViewFromJson, i15, listOfStrings);
                    }
                    cursorM242635c.close();
                    return tripDetails;
                } catch (Throwable th4) {
                    cursorM242635c.close();
                    throw th4;
                }
            }
        });
    }

    @Override // com.expedia.bookings.sdui.p087db.dao.TripsViewDao
    public InterfaceC5604i<TripOverview> tripOverview(String str, String str2, List<String> list) {
        final C4723a0 c4723a0M22647b = C4723a0.m22647b("SELECT * FROM TripOverview WHERE userId = ? AND tripViewId = ? AND segments = ?", 3);
        c4723a0M22647b.mo22656i(1, str);
        c4723a0M22647b.mo22656i(2, str2);
        String strFromListOfStrings = this.__listConverter.fromListOfStrings(list);
        if (strFromListOfStrings == null) {
            c4723a0M22647b.mo22650L(3);
        } else {
            c4723a0M22647b.mo22656i(3, strFromListOfStrings);
        }
        return C4732f.m22718a(this.__db, false, new String[]{"TripOverview"}, new Callable<TripOverview>() { // from class: com.expedia.bookings.sdui.db.dao.TripsViewDao_Impl.25
            public void finalize() {
                c4723a0M22647b.release();
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public TripOverview call() throws Exception {
                TripOverview tripOverview = null;
                SDUITripsView sDUITripsViewFromJson = null;
                Cursor cursorM242635c = C77326b.m242635c(TripsViewDao_Impl.this.__db, c4723a0M22647b, false, null);
                try {
                    int iM242632d = C77325a.m242632d(cursorM242635c, "userId");
                    int iM242632d2 = C77325a.m242632d(cursorM242635c, "tripViewId");
                    int iM242632d3 = C77325a.m242632d(cursorM242635c, "segments");
                    int iM242632d4 = C77325a.m242632d(cursorM242635c, "tripsView");
                    if (cursorM242635c.moveToFirst()) {
                        String string = cursorM242635c.getString(iM242632d);
                        String string2 = cursorM242635c.getString(iM242632d2);
                        List<String> listOfStrings = TripsViewDao_Impl.this.__listConverter.toListOfStrings(cursorM242635c.isNull(iM242632d3) ? null : cursorM242635c.getString(iM242632d3));
                        if (listOfStrings == null) {
                            throw new IllegalStateException("Expected NON-NULL 'java.util.List<java.lang.String>', but it was NULL.");
                        }
                        String string3 = cursorM242635c.isNull(iM242632d4) ? null : cursorM242635c.getString(iM242632d4);
                        if (string3 != null) {
                            sDUITripsViewFromJson = TripsViewConverter.fromJson(string3);
                        }
                        tripOverview = new TripOverview(string, string2, listOfStrings, sDUITripsViewFromJson);
                    }
                    cursorM242635c.close();
                    return tripOverview;
                } catch (Throwable th4) {
                    cursorM242635c.close();
                    throw th4;
                }
            }
        });
    }

    @Override // com.expedia.bookings.sdui.p087db.dao.TripsViewDao
    public InterfaceC5604i<Trips> tripsView(String str, List<String> list) {
        final C4723a0 c4723a0M22647b = C4723a0.m22647b("SELECT * FROM Trips WHERE userId = ? AND segments = ?", 2);
        c4723a0M22647b.mo22656i(1, str);
        String strFromListOfStrings = this.__listConverter.fromListOfStrings(list);
        if (strFromListOfStrings == null) {
            c4723a0M22647b.mo22650L(2);
        } else {
            c4723a0M22647b.mo22656i(2, strFromListOfStrings);
        }
        return C4732f.m22718a(this.__db, false, new String[]{"Trips"}, new Callable<Trips>() { // from class: com.expedia.bookings.sdui.db.dao.TripsViewDao_Impl.23
            public void finalize() {
                c4723a0M22647b.release();
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public Trips call() throws Exception {
                Trips trips = null;
                String string = null;
                Cursor cursorM242635c = C77326b.m242635c(TripsViewDao_Impl.this.__db, c4723a0M22647b, false, null);
                try {
                    int iM242632d = C77325a.m242632d(cursorM242635c, "userId");
                    int iM242632d2 = C77325a.m242632d(cursorM242635c, "tripsView");
                    int iM242632d3 = C77325a.m242632d(cursorM242635c, "segments");
                    if (cursorM242635c.moveToFirst()) {
                        String string2 = cursorM242635c.getString(iM242632d);
                        String string3 = cursorM242635c.isNull(iM242632d2) ? null : cursorM242635c.getString(iM242632d2);
                        SDUITripsView sDUITripsViewFromJson = string3 == null ? null : TripsViewConverter.fromJson(string3);
                        if (!cursorM242635c.isNull(iM242632d3)) {
                            string = cursorM242635c.getString(iM242632d3);
                        }
                        List<String> listOfStrings = TripsViewDao_Impl.this.__listConverter.toListOfStrings(string);
                        if (listOfStrings == null) {
                            throw new IllegalStateException("Expected NON-NULL 'java.util.List<java.lang.String>', but it was NULL.");
                        }
                        trips = new Trips(string2, sDUITripsViewFromJson, listOfStrings);
                    }
                    cursorM242635c.close();
                    return trips;
                } catch (Throwable th4) {
                    cursorM242635c.close();
                    throw th4;
                }
            }
        });
    }
}
