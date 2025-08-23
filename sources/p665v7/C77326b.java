package p665v7;

import android.database.AbstractWindowedCursor;
import android.database.Cursor;
import android.database.SQLException;
import android.os.CancellationSignal;
import androidx.room.AbstractC4758x;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.p385io.CloseableKt;
import kotlin.text.C41405k;
import org.jetbrains.annotations.NotNull;
import p767y7.C84906b;
import p767y7.InterfaceC84911g;
import p767y7.InterfaceC84914j;

/* compiled from: DBUtil.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\u001a/\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\n\u001a\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u0001\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000e\u001a\u0015\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u000f\u0010\u0014\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Landroidx/room/x;", "db", "Ly7/j;", "sqLiteQuery", "", "maybeCopy", "Landroid/os/CancellationSignal;", "signal", "Landroid/database/Cursor;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/room/x;Ly7/j;ZLandroid/os/CancellationSignal;)Landroid/database/Cursor;", "Ly7/g;", "", "b", "(Ly7/g;)V", "Ljava/io/File;", "databaseFile", "", "d", "(Ljava/io/File;)I", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Landroid/os/CancellationSignal;", "room-runtime_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@JvmName
@SourceDebugExtension
/* renamed from: v7.b */
/* loaded from: classes12.dex */
public final class C77326b {
    /* renamed from: a */
    public static final CancellationSignal m242633a() {
        return C84906b.m267125b();
    }

    /* renamed from: b */
    public static final void m242634b(@NotNull InterfaceC84911g db4) throws SQLException {
        Intrinsics.checkNotNullParameter(db4, "db");
        List listM123516c = C41062e.m123516c();
        Cursor cursorMo22677M0 = db4.mo22677M0("SELECT name FROM sqlite_master WHERE type = 'trigger'");
        while (cursorMo22677M0.moveToNext()) {
            try {
                listM123516c.add(cursorMo22677M0.getString(0));
            } finally {
            }
        }
        Unit unit = Unit.f159932a;
        CloseableKt.m123703a(cursorMo22677M0, null);
        for (String triggerName : C41062e.m123514a(listM123516c)) {
            Intrinsics.checkNotNullExpressionValue(triggerName, "triggerName");
            if (C41405k.m130413P(triggerName, "room_fts_content_sync_", false, 2, null)) {
                db4.mo22679R("DROP TRIGGER IF EXISTS " + triggerName);
            }
        }
    }

    @NotNull
    /* renamed from: c */
    public static final Cursor m242635c(@NotNull AbstractC4758x db4, @NotNull InterfaceC84914j sqLiteQuery, boolean z14, CancellationSignal cancellationSignal) {
        Intrinsics.checkNotNullParameter(db4, "db");
        Intrinsics.checkNotNullParameter(sqLiteQuery, "sqLiteQuery");
        Cursor cursorQuery = db4.query(sqLiteQuery, cancellationSignal);
        if (!z14 || !(cursorQuery instanceof AbstractWindowedCursor)) {
            return cursorQuery;
        }
        AbstractWindowedCursor abstractWindowedCursor = (AbstractWindowedCursor) cursorQuery;
        int count = abstractWindowedCursor.getCount();
        return (abstractWindowedCursor.hasWindow() ? abstractWindowedCursor.getWindow().getNumRows() : count) < count ? C77325a.m242629a(cursorQuery) : cursorQuery;
    }

    /* renamed from: d */
    public static final int m242636d(@NotNull File databaseFile) throws IOException {
        Intrinsics.checkNotNullParameter(databaseFile, "databaseFile");
        FileChannel channel = new FileInputStream(databaseFile).getChannel();
        try {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
            channel.tryLock(60L, 4L, true);
            channel.position(60L);
            if (channel.read(byteBufferAllocate) != 4) {
                throw new IOException("Bad database header, unable to read 4 bytes at offset 60");
            }
            byteBufferAllocate.rewind();
            int i14 = byteBufferAllocate.getInt();
            CloseableKt.m123703a(channel, null);
            return i14;
        } catch (Throwable th4) {
            try {
                throw th4;
            } catch (Throwable th5) {
                CloseableKt.m123703a(channel, th4);
                throw th5;
            }
        }
    }
}
