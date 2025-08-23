package p665v7;

import android.database.Cursor;
import android.database.MatrixCursor;
import android.util.Log;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.p385io.CloseableKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: CursorUtil.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\u001a\u0015\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u001d\u0010\u0001\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0001\u0010\u0007\u001a\u001d\u0010\b\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\u0007\u001a\u001f\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u0007¨\u0006\u000b"}, m122960d2 = {"Landroid/database/Cursor;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/database/Cursor;)Landroid/database/Cursor;", "", "name", "", "(Landroid/database/Cursor;Ljava/lang/String;)I", "d", "cursor", "b", "room-runtime_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@JvmName
@SourceDebugExtension
/* renamed from: v7.a */
/* loaded from: classes12.dex */
public final class C77325a {
    @NotNull
    /* renamed from: a */
    public static final Cursor m242629a(@NotNull Cursor c14) {
        Intrinsics.checkNotNullParameter(c14, "c");
        try {
            MatrixCursor matrixCursor = new MatrixCursor(c14.getColumnNames(), c14.getCount());
            while (c14.moveToNext()) {
                Object[] objArr = new Object[c14.getColumnCount()];
                int columnCount = c14.getColumnCount();
                for (int i14 = 0; i14 < columnCount; i14++) {
                    int type = c14.getType(i14);
                    if (type == 0) {
                        objArr[i14] = null;
                    } else if (type == 1) {
                        objArr[i14] = Long.valueOf(c14.getLong(i14));
                    } else if (type == 2) {
                        objArr[i14] = Double.valueOf(c14.getDouble(i14));
                    } else if (type == 3) {
                        objArr[i14] = c14.getString(i14);
                    } else {
                        if (type != 4) {
                            throw new IllegalStateException();
                        }
                        objArr[i14] = c14.getBlob(i14);
                    }
                }
                matrixCursor.addRow(objArr);
            }
            CloseableKt.m123703a(c14, null);
            return matrixCursor;
        } finally {
        }
    }

    /* renamed from: b */
    public static final int m242630b(Cursor cursor, String str) {
        return -1;
    }

    /* renamed from: c */
    public static final int m242631c(@NotNull Cursor c14, @NotNull String name) {
        Intrinsics.checkNotNullParameter(c14, "c");
        Intrinsics.checkNotNullParameter(name, "name");
        int columnIndex = c14.getColumnIndex(name);
        if (columnIndex >= 0) {
            return columnIndex;
        }
        int columnIndex2 = c14.getColumnIndex('`' + name + '`');
        return columnIndex2 >= 0 ? columnIndex2 : m242630b(c14, name);
    }

    /* renamed from: d */
    public static final int m242632d(@NotNull Cursor c14, @NotNull String name) {
        String strM123285w0;
        Intrinsics.checkNotNullParameter(c14, "c");
        Intrinsics.checkNotNullParameter(name, "name");
        int iM242631c = m242631c(c14, name);
        if (iM242631c >= 0) {
            return iM242631c;
        }
        try {
            String[] columnNames = c14.getColumnNames();
            Intrinsics.checkNotNullExpressionValue(columnNames, "c.columnNames");
            strM123285w0 = ArraysKt___ArraysKt.m123285w0(columnNames, null, null, null, 0, null, null, 63, null);
        } catch (Exception e14) {
            Log.d("RoomCursorUtil", "Cannot collect column names for debug purposes", e14);
            strM123285w0 = "unknown";
        }
        throw new IllegalArgumentException("column '" + name + "' does not exist. Available columns: " + strM123285w0);
    }
}
