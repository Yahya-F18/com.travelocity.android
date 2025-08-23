package com.expedia.android.foundation.remotelogger.internal.storage.sqlite;

import android.database.Cursor;
import androidx.room.AbstractC4737h0;
import androidx.room.AbstractC4740j;
import androidx.room.AbstractC4742k;
import androidx.room.AbstractC4758x;
import androidx.room.C4723a0;
import androidx.room.C4732f;
import com.expedia.android.foundation.remotelogger.internal.storage.sqlite.entity.Log;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p665v7.C77325a;
import p665v7.C77326b;
import p767y7.InterfaceC84915k;

/* loaded from: classes3.dex */
public final class LogDao_Impl implements LogDao {
    private final AbstractC4758x __db;
    private final AbstractC4740j<Log> __deletionAdapterOfLog;
    private final AbstractC4742k<Log> __insertionAdapterOfLog;
    private final AbstractC4737h0 __preparedStmtOfDeleteById;

    public LogDao_Impl(AbstractC4758x abstractC4758x) {
        this.__db = abstractC4758x;
        this.__insertionAdapterOfLog = new AbstractC4742k<Log>(abstractC4758x) { // from class: com.expedia.android.foundation.remotelogger.internal.storage.sqlite.LogDao_Impl.1
            @Override // androidx.room.AbstractC4737h0
            public String createQuery() {
                return "INSERT OR ABORT INTO `Log` (`schemaVersion`,`timestamp`,`data`,`id`) VALUES (?,?,?,nullif(?, 0))";
            }

            @Override // androidx.room.AbstractC4742k
            public void bind(InterfaceC84915k interfaceC84915k, Log log) {
                interfaceC84915k.mo22648G(1, log.getSchemaVersion());
                interfaceC84915k.mo22648G(2, log.getTimestamp());
                if (log.getData() == null) {
                    interfaceC84915k.mo22650L(3);
                } else {
                    interfaceC84915k.mo22656i(3, log.getData());
                }
                interfaceC84915k.mo22648G(4, log.getId());
            }
        };
        this.__deletionAdapterOfLog = new AbstractC4740j<Log>(abstractC4758x) { // from class: com.expedia.android.foundation.remotelogger.internal.storage.sqlite.LogDao_Impl.2
            @Override // androidx.room.AbstractC4740j, androidx.room.AbstractC4737h0
            public String createQuery() {
                return "DELETE FROM `Log` WHERE `id` = ?";
            }

            @Override // androidx.room.AbstractC4740j
            public void bind(InterfaceC84915k interfaceC84915k, Log log) {
                interfaceC84915k.mo22648G(1, log.getId());
            }
        };
        this.__preparedStmtOfDeleteById = new AbstractC4737h0(abstractC4758x) { // from class: com.expedia.android.foundation.remotelogger.internal.storage.sqlite.LogDao_Impl.3
            @Override // androidx.room.AbstractC4737h0
            public String createQuery() {
                return "DELETE FROM Log WHERE id = ?";
            }
        };
    }

    public static List<Class<?>> getRequiredConverters() {
        return Collections.EMPTY_LIST;
    }

    @Override // com.expedia.android.foundation.remotelogger.internal.storage.sqlite.LogDao
    public Object delete(final Log log, Continuation<? super Integer> continuation) {
        return C4732f.m22720c(this.__db, true, new Callable<Integer>() { // from class: com.expedia.android.foundation.remotelogger.internal.storage.sqlite.LogDao_Impl.5
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public Integer call() throws Exception {
                LogDao_Impl.this.__db.beginTransaction();
                try {
                    int iHandle = LogDao_Impl.this.__deletionAdapterOfLog.handle(log);
                    LogDao_Impl.this.__db.setTransactionSuccessful();
                    return Integer.valueOf(iHandle);
                } finally {
                    LogDao_Impl.this.__db.endTransaction();
                }
            }
        }, continuation);
    }

    @Override // com.expedia.android.foundation.remotelogger.internal.storage.sqlite.LogDao
    public Object deleteById(final long j14, Continuation<? super Integer> continuation) {
        return C4732f.m22720c(this.__db, true, new Callable<Integer>() { // from class: com.expedia.android.foundation.remotelogger.internal.storage.sqlite.LogDao_Impl.6
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public Integer call() throws Exception {
                InterfaceC84915k interfaceC84915kAcquire = LogDao_Impl.this.__preparedStmtOfDeleteById.acquire();
                interfaceC84915kAcquire.mo22648G(1, j14);
                LogDao_Impl.this.__db.beginTransaction();
                try {
                    Integer numValueOf = Integer.valueOf(interfaceC84915kAcquire.mo22702q());
                    LogDao_Impl.this.__db.setTransactionSuccessful();
                    return numValueOf;
                } finally {
                    LogDao_Impl.this.__db.endTransaction();
                    LogDao_Impl.this.__preparedStmtOfDeleteById.release(interfaceC84915kAcquire);
                }
            }
        }, continuation);
    }

    @Override // com.expedia.android.foundation.remotelogger.internal.storage.sqlite.LogDao
    public Object getAll(int i14, Continuation<? super List<Log>> continuation) {
        final C4723a0 c4723a0M22647b = C4723a0.m22647b("SELECT * FROM Log ORDER BY timestamp LIMIT ?", 1);
        c4723a0M22647b.mo22648G(1, i14);
        return C4732f.m22719b(this.__db, false, C77326b.m242633a(), new Callable<List<Log>>() { // from class: com.expedia.android.foundation.remotelogger.internal.storage.sqlite.LogDao_Impl.7
            @Override // java.util.concurrent.Callable
            public List<Log> call() throws Exception {
                Cursor cursorM242635c = C77326b.m242635c(LogDao_Impl.this.__db, c4723a0M22647b, false, null);
                try {
                    int iM242632d = C77325a.m242632d(cursorM242635c, "schemaVersion");
                    int iM242632d2 = C77325a.m242632d(cursorM242635c, "timestamp");
                    int iM242632d3 = C77325a.m242632d(cursorM242635c, "data");
                    int iM242632d4 = C77325a.m242632d(cursorM242635c, "id");
                    ArrayList arrayList = new ArrayList(cursorM242635c.getCount());
                    while (cursorM242635c.moveToNext()) {
                        Log log = new Log(cursorM242635c.getInt(iM242632d), cursorM242635c.getLong(iM242632d2), cursorM242635c.isNull(iM242632d3) ? null : cursorM242635c.getString(iM242632d3));
                        log.setId(cursorM242635c.getLong(iM242632d4));
                        arrayList.add(log);
                    }
                    return arrayList;
                } finally {
                    cursorM242635c.close();
                    c4723a0M22647b.release();
                }
            }
        }, continuation);
    }

    @Override // com.expedia.android.foundation.remotelogger.internal.storage.sqlite.LogDao
    public Object getCount(Continuation<? super Integer> continuation) {
        final C4723a0 c4723a0M22647b = C4723a0.m22647b("SELECT COUNT(*) FROM Log", 0);
        return C4732f.m22719b(this.__db, false, C77326b.m242633a(), new Callable<Integer>() { // from class: com.expedia.android.foundation.remotelogger.internal.storage.sqlite.LogDao_Impl.8
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public Integer call() throws Exception {
                Integer numValueOf = null;
                Cursor cursorM242635c = C77326b.m242635c(LogDao_Impl.this.__db, c4723a0M22647b, false, null);
                try {
                    if (cursorM242635c.moveToFirst() && !cursorM242635c.isNull(0)) {
                        numValueOf = Integer.valueOf(cursorM242635c.getInt(0));
                    }
                    return numValueOf;
                } finally {
                    cursorM242635c.close();
                    c4723a0M22647b.release();
                }
            }
        }, continuation);
    }

    @Override // com.expedia.android.foundation.remotelogger.internal.storage.sqlite.LogDao
    public Object insert(final Log log, Continuation<? super Unit> continuation) {
        return C4732f.m22720c(this.__db, true, new Callable<Unit>() { // from class: com.expedia.android.foundation.remotelogger.internal.storage.sqlite.LogDao_Impl.4
            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                LogDao_Impl.this.__db.beginTransaction();
                try {
                    LogDao_Impl.this.__insertionAdapterOfLog.insert((AbstractC4742k) log);
                    LogDao_Impl.this.__db.setTransactionSuccessful();
                    return Unit.f159932a;
                } finally {
                    LogDao_Impl.this.__db.endTransaction();
                }
            }
        }, continuation);
    }
}
