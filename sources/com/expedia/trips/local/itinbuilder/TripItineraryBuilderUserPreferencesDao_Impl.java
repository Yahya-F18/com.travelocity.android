package com.expedia.trips.local.itinbuilder;

import android.database.Cursor;
import androidx.annotation.NonNull;
import androidx.room.AbstractC4737h0;
import androidx.room.AbstractC4742k;
import androidx.room.AbstractC4758x;
import androidx.room.C4723a0;
import androidx.room.C4732f;
import aw3.InterfaceC5604i;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p665v7.C77325a;
import p665v7.C77326b;
import p767y7.InterfaceC84915k;

/* loaded from: classes6.dex */
public final class TripItineraryBuilderUserPreferencesDao_Impl implements TripItineraryBuilderUserPreferencesDao {
    private final AbstractC4758x __db;
    private final AbstractC4742k<TripItinBuilderPreferencesEntity> __insertionAdapterOfTripItinBuilderPreferencesEntity;
    private final AbstractC4737h0 __preparedStmtOfClearItinBuilderPreferences;
    private final AbstractC4737h0 __preparedStmtOfUnsaveItinBuilderPreference;

    public TripItineraryBuilderUserPreferencesDao_Impl(@NonNull AbstractC4758x abstractC4758x) {
        this.__db = abstractC4758x;
        this.__insertionAdapterOfTripItinBuilderPreferencesEntity = new AbstractC4742k<TripItinBuilderPreferencesEntity>(abstractC4758x) { // from class: com.expedia.trips.local.itinbuilder.TripItineraryBuilderUserPreferencesDao_Impl.1
            @Override // androidx.room.AbstractC4737h0
            @NonNull
            public String createQuery() {
                return "INSERT OR REPLACE INTO `TripItinBuilderPreferencesEntity` (`userId`,`tripId`,`preferences`) VALUES (?,?,?)";
            }

            @Override // androidx.room.AbstractC4742k
            public void bind(@NonNull InterfaceC84915k interfaceC84915k, @NonNull TripItinBuilderPreferencesEntity tripItinBuilderPreferencesEntity) {
                interfaceC84915k.mo22656i(1, tripItinBuilderPreferencesEntity.getUserId());
                interfaceC84915k.mo22656i(2, tripItinBuilderPreferencesEntity.getTripId());
                interfaceC84915k.mo22656i(3, TripItinBuilderPreferencesTypeConverter.INSTANCE.fromTripItinBuilderPreferences(tripItinBuilderPreferencesEntity.getPreferences()));
            }
        };
        this.__preparedStmtOfUnsaveItinBuilderPreference = new AbstractC4737h0(abstractC4758x) { // from class: com.expedia.trips.local.itinbuilder.TripItineraryBuilderUserPreferencesDao_Impl.2
            @Override // androidx.room.AbstractC4737h0
            @NonNull
            public String createQuery() {
                return "DELETE FROM TripItinBuilderPreferencesEntity WHERE userId = ? AND tripId = ?";
            }
        };
        this.__preparedStmtOfClearItinBuilderPreferences = new AbstractC4737h0(abstractC4758x) { // from class: com.expedia.trips.local.itinbuilder.TripItineraryBuilderUserPreferencesDao_Impl.3
            @Override // androidx.room.AbstractC4737h0
            @NonNull
            public String createQuery() {
                return "DELETE FROM TripItinBuilderPreferencesEntity";
            }
        };
    }

    @NonNull
    public static List<Class<?>> getRequiredConverters() {
        return Collections.EMPTY_LIST;
    }

    @Override // com.expedia.trips.local.itinbuilder.TripItineraryBuilderUserPreferencesDao
    public Object clearItinBuilderPreferences(Continuation<? super Unit> continuation) {
        return C4732f.m22720c(this.__db, true, new Callable<Unit>() { // from class: com.expedia.trips.local.itinbuilder.TripItineraryBuilderUserPreferencesDao_Impl.6
            @Override // java.util.concurrent.Callable
            @NonNull
            public Unit call() throws Exception {
                InterfaceC84915k interfaceC84915kAcquire = TripItineraryBuilderUserPreferencesDao_Impl.this.__preparedStmtOfClearItinBuilderPreferences.acquire();
                try {
                    TripItineraryBuilderUserPreferencesDao_Impl.this.__db.beginTransaction();
                    try {
                        interfaceC84915kAcquire.mo22702q();
                        TripItineraryBuilderUserPreferencesDao_Impl.this.__db.setTransactionSuccessful();
                        return Unit.f159932a;
                    } finally {
                        TripItineraryBuilderUserPreferencesDao_Impl.this.__db.endTransaction();
                    }
                } finally {
                    TripItineraryBuilderUserPreferencesDao_Impl.this.__preparedStmtOfClearItinBuilderPreferences.release(interfaceC84915kAcquire);
                }
            }
        }, continuation);
    }

    @Override // com.expedia.trips.local.itinbuilder.TripItineraryBuilderUserPreferencesDao
    public TripItinBuilderPreferencesEntity fetchTripItinBuilderPreferences(String str, String str2) {
        C4723a0 c4723a0M22647b = C4723a0.m22647b("SELECT * FROM TripItinBuilderPreferencesEntity WHERE userId = ? AND tripId = ?", 2);
        c4723a0M22647b.mo22656i(1, str);
        c4723a0M22647b.mo22656i(2, str2);
        this.__db.assertNotSuspendingTransaction();
        TripItinBuilderPreferencesEntity tripItinBuilderPreferencesEntity = null;
        Cursor cursorM242635c = C77326b.m242635c(this.__db, c4723a0M22647b, false, null);
        try {
            int iM242632d = C77325a.m242632d(cursorM242635c, "userId");
            int iM242632d2 = C77325a.m242632d(cursorM242635c, "tripId");
            int iM242632d3 = C77325a.m242632d(cursorM242635c, "preferences");
            if (cursorM242635c.moveToFirst()) {
                tripItinBuilderPreferencesEntity = new TripItinBuilderPreferencesEntity(cursorM242635c.getString(iM242632d), cursorM242635c.getString(iM242632d2), TripItinBuilderPreferencesTypeConverter.INSTANCE.toTripItinBuilderPreferences(cursorM242635c.getString(iM242632d3)));
            }
            return tripItinBuilderPreferencesEntity;
        } finally {
            cursorM242635c.close();
            c4723a0M22647b.release();
        }
    }

    @Override // com.expedia.trips.local.itinbuilder.TripItineraryBuilderUserPreferencesDao
    public Object saveItinBuilderPreference(final TripItinBuilderPreferencesEntity tripItinBuilderPreferencesEntity, Continuation<? super Unit> continuation) {
        return C4732f.m22720c(this.__db, true, new Callable<Unit>() { // from class: com.expedia.trips.local.itinbuilder.TripItineraryBuilderUserPreferencesDao_Impl.4
            @Override // java.util.concurrent.Callable
            @NonNull
            public Unit call() throws Exception {
                TripItineraryBuilderUserPreferencesDao_Impl.this.__db.beginTransaction();
                try {
                    TripItineraryBuilderUserPreferencesDao_Impl.this.__insertionAdapterOfTripItinBuilderPreferencesEntity.insert((AbstractC4742k) tripItinBuilderPreferencesEntity);
                    TripItineraryBuilderUserPreferencesDao_Impl.this.__db.setTransactionSuccessful();
                    return Unit.f159932a;
                } finally {
                    TripItineraryBuilderUserPreferencesDao_Impl.this.__db.endTransaction();
                }
            }
        }, continuation);
    }

    @Override // com.expedia.trips.local.itinbuilder.TripItineraryBuilderUserPreferencesDao
    public InterfaceC5604i<TripItinBuilderPreferencesEntity> tripItinBuilderPreferences(String str, String str2) {
        final C4723a0 c4723a0M22647b = C4723a0.m22647b("SELECT * FROM TripItinBuilderPreferencesEntity WHERE userId = ? AND tripId = ?", 2);
        c4723a0M22647b.mo22656i(1, str);
        c4723a0M22647b.mo22656i(2, str2);
        return C4732f.m22718a(this.__db, false, new String[]{"TripItinBuilderPreferencesEntity"}, new Callable<TripItinBuilderPreferencesEntity>() { // from class: com.expedia.trips.local.itinbuilder.TripItineraryBuilderUserPreferencesDao_Impl.7
            public void finalize() {
                c4723a0M22647b.release();
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public TripItinBuilderPreferencesEntity call() throws Exception {
                TripItinBuilderPreferencesEntity tripItinBuilderPreferencesEntity = null;
                Cursor cursorM242635c = C77326b.m242635c(TripItineraryBuilderUserPreferencesDao_Impl.this.__db, c4723a0M22647b, false, null);
                try {
                    int iM242632d = C77325a.m242632d(cursorM242635c, "userId");
                    int iM242632d2 = C77325a.m242632d(cursorM242635c, "tripId");
                    int iM242632d3 = C77325a.m242632d(cursorM242635c, "preferences");
                    if (cursorM242635c.moveToFirst()) {
                        tripItinBuilderPreferencesEntity = new TripItinBuilderPreferencesEntity(cursorM242635c.getString(iM242632d), cursorM242635c.getString(iM242632d2), TripItinBuilderPreferencesTypeConverter.INSTANCE.toTripItinBuilderPreferences(cursorM242635c.getString(iM242632d3)));
                    }
                    return tripItinBuilderPreferencesEntity;
                } finally {
                    cursorM242635c.close();
                }
            }
        });
    }

    @Override // com.expedia.trips.local.itinbuilder.TripItineraryBuilderUserPreferencesDao
    public Object unsaveItinBuilderPreference(final String str, final String str2, Continuation<? super Unit> continuation) {
        return C4732f.m22720c(this.__db, true, new Callable<Unit>() { // from class: com.expedia.trips.local.itinbuilder.TripItineraryBuilderUserPreferencesDao_Impl.5
            @Override // java.util.concurrent.Callable
            @NonNull
            public Unit call() throws Exception {
                InterfaceC84915k interfaceC84915kAcquire = TripItineraryBuilderUserPreferencesDao_Impl.this.__preparedStmtOfUnsaveItinBuilderPreference.acquire();
                interfaceC84915kAcquire.mo22656i(1, str);
                interfaceC84915kAcquire.mo22656i(2, str2);
                try {
                    TripItineraryBuilderUserPreferencesDao_Impl.this.__db.beginTransaction();
                    try {
                        interfaceC84915kAcquire.mo22702q();
                        TripItineraryBuilderUserPreferencesDao_Impl.this.__db.setTransactionSuccessful();
                        return Unit.f159932a;
                    } finally {
                        TripItineraryBuilderUserPreferencesDao_Impl.this.__db.endTransaction();
                    }
                } finally {
                    TripItineraryBuilderUserPreferencesDao_Impl.this.__preparedStmtOfUnsaveItinBuilderPreference.release(interfaceC84915kAcquire);
                }
            }
        }, continuation);
    }
}
