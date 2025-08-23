package p802z7;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteCursor;
import android.database.sqlite.SQLiteCursorDriver;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteQuery;
import android.database.sqlite.SQLiteStatement;
import android.os.CancellationSignal;
import android.text.TextUtils;
import android.util.Pair;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p767y7.C84905a;
import p767y7.C84906b;
import p767y7.InterfaceC84911g;
import p767y7.InterfaceC84914j;
import p767y7.InterfaceC84915k;

/* compiled from: FrameworkSQLiteDatabase.kt */
@Metadata(m122959d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0014\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000 @2\u00020\u0001:\u0001AB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\rJ\u000f\u0010\u0010\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0010\u0010\rJ\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ!\u0010\u001d\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u00182\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0017¢\u0006\u0004\b\u001d\u0010\u001eJE\u0010(\u001a\u00020 2\u0006\u0010\u001f\u001a\u00020\u00062\u0006\u0010!\u001a\u00020 2\u0006\u0010#\u001a\u00020\"2\b\u0010$\u001a\u0004\u0018\u00010\u00062\u0012\u0010'\u001a\u000e\u0012\b\b\u0001\u0012\u0004\u0018\u00010&\u0018\u00010%H\u0016¢\u0006\u0004\b(\u0010)J\u0017\u0010*\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b*\u0010+J)\u0010-\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0010\u0010,\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010&0%H\u0016¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\u000bH\u0016¢\u0006\u0004\b/\u0010\rJ\u0015\u00101\u001a\u00020\u00112\u0006\u00100\u001a\u00020\u0002¢\u0006\u0004\b1\u00102R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u0014\u00105\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b5\u0010\u0013R\u0016\u00108\u001a\u0004\u0018\u00010\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b6\u00107R\u0014\u0010:\u001a\u00020\u00118WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b9\u0010\u0013R(\u0010?\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060<\u0018\u00010;8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b=\u0010>¨\u0006B"}, m122960d2 = {"Lz7/c;", "Ly7/g;", "Landroid/database/sqlite/SQLiteDatabase;", "delegate", "<init>", "(Landroid/database/sqlite/SQLiteDatabase;)V", "", "sql", "Ly7/k;", "B0", "(Ljava/lang/String;)Ly7/k;", "", "o", "()V", "t", "h0", "d0", "", "U0", "()Z", "query", "Landroid/database/Cursor;", "M0", "(Ljava/lang/String;)Landroid/database/Cursor;", "Ly7/j;", "C", "(Ly7/j;)Landroid/database/Cursor;", "Landroid/os/CancellationSignal;", "cancellationSignal", "Q0", "(Ly7/j;Landroid/os/CancellationSignal;)Landroid/database/Cursor;", "table", "", "conflictAlgorithm", "Landroid/content/ContentValues;", "values", "whereClause", "", "", "whereArgs", "I0", "(Ljava/lang/String;ILandroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/Object;)I", "R", "(Ljava/lang/String;)V", "bindArgs", "e0", "(Ljava/lang/String;[Ljava/lang/Object;)V", "close", "sqLiteDatabase", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroid/database/sqlite/SQLiteDatabase;)Z", "d", "Landroid/database/sqlite/SQLiteDatabase;", "isOpen", "getPath", "()Ljava/lang/String;", "path", "X0", "isWriteAheadLoggingEnabled", "", "Landroid/util/Pair;", "p", "()Ljava/util/List;", "attachedDbs", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "sqlite-framework_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: z7.c */
/* loaded from: classes12.dex */
public final class C86898c implements InterfaceC84911g {

    /* renamed from: f */
    @NotNull
    public static final String[] f358783f = {"", " OR ROLLBACK ", " OR ABORT ", " OR FAIL ", " OR IGNORE ", " OR REPLACE "};

    /* renamed from: g */
    @NotNull
    public static final String[] f358784g = new String[0];

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final SQLiteDatabase delegate;

    /* compiled from: FrameworkSQLiteDatabase.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\t\u001a\u00020\b2\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\n¢\u0006\u0004\b\t\u0010\n"}, m122960d2 = {"Landroid/database/sqlite/SQLiteDatabase;", "<anonymous parameter 0>", "Landroid/database/sqlite/SQLiteCursorDriver;", "masterQuery", "", "editTable", "Landroid/database/sqlite/SQLiteQuery;", "sqLiteQuery", "Landroid/database/sqlite/SQLiteCursor;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/database/sqlite/SQLiteDatabase;Landroid/database/sqlite/SQLiteCursorDriver;Ljava/lang/String;Landroid/database/sqlite/SQLiteQuery;)Landroid/database/sqlite/SQLiteCursor;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: z7.c$b */
    public static final class b extends Lambda implements Function4<SQLiteDatabase, SQLiteCursorDriver, String, SQLiteQuery, SQLiteCursor> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC84914j f358786d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC84914j interfaceC84914j) {
            super(4);
            this.f358786d = interfaceC84914j;
        }

        @Override // kotlin.jvm.functions.Function4
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final SQLiteCursor invoke(SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
            InterfaceC84914j interfaceC84914j = this.f358786d;
            Intrinsics.m123812g(sQLiteQuery);
            interfaceC84914j.mo22652a(new C86902g(sQLiteQuery));
            return new SQLiteCursor(sQLiteCursorDriver, str, sQLiteQuery);
        }
    }

    public C86898c(@NotNull SQLiteDatabase delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.delegate = delegate;
    }

    /* renamed from: d */
    public static final Cursor m272693d(Function4 tmp0, SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        return (Cursor) tmp0.invoke(sQLiteDatabase, sQLiteCursorDriver, str, sQLiteQuery);
    }

    /* renamed from: e */
    public static final Cursor m272694e(InterfaceC84914j query, SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
        Intrinsics.checkNotNullParameter(query, "$query");
        Intrinsics.m123812g(sQLiteQuery);
        query.mo22652a(new C86902g(sQLiteQuery));
        return new SQLiteCursor(sQLiteCursorDriver, str, sQLiteQuery);
    }

    @Override // p767y7.InterfaceC84911g
    @NotNull
    /* renamed from: B0 */
    public InterfaceC84915k mo22674B0(@NotNull String sql) throws SQLException {
        Intrinsics.checkNotNullParameter(sql, "sql");
        SQLiteStatement sQLiteStatementCompileStatement = this.delegate.compileStatement(sql);
        Intrinsics.checkNotNullExpressionValue(sQLiteStatementCompileStatement, "delegate.compileStatement(sql)");
        return new C86903h(sQLiteStatementCompileStatement);
    }

    @Override // p767y7.InterfaceC84911g
    @NotNull
    /* renamed from: C */
    public Cursor mo22675C(@NotNull InterfaceC84914j query) {
        Intrinsics.checkNotNullParameter(query, "query");
        final b bVar = new b(query);
        Cursor cursorRawQueryWithFactory = this.delegate.rawQueryWithFactory(new SQLiteDatabase.CursorFactory() { // from class: z7.b
            @Override // android.database.sqlite.SQLiteDatabase.CursorFactory
            public final Cursor newCursor(SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
                return C86898c.m272693d(bVar, sQLiteDatabase, sQLiteCursorDriver, str, sQLiteQuery);
            }
        }, query.getQuery(), f358784g, null);
        Intrinsics.checkNotNullExpressionValue(cursorRawQueryWithFactory, "delegate.rawQueryWithFac…EMPTY_STRING_ARRAY, null)");
        return cursorRawQueryWithFactory;
    }

    @Override // p767y7.InterfaceC84911g
    /* renamed from: I0 */
    public int mo22676I0(@NotNull String table, int conflictAlgorithm, @NotNull ContentValues values, String whereClause, Object[] whereArgs) throws SQLException {
        Intrinsics.checkNotNullParameter(table, "table");
        Intrinsics.checkNotNullParameter(values, "values");
        if (values.size() == 0) {
            throw new IllegalArgumentException("Empty values");
        }
        int size = values.size();
        int length = whereArgs == null ? size : whereArgs.length + size;
        Object[] objArr = new Object[length];
        StringBuilder sb4 = new StringBuilder();
        sb4.append("UPDATE ");
        sb4.append(f358783f[conflictAlgorithm]);
        sb4.append(table);
        sb4.append(" SET ");
        int i14 = 0;
        for (String str : values.keySet()) {
            sb4.append(i14 > 0 ? "," : "");
            sb4.append(str);
            objArr[i14] = values.get(str);
            sb4.append("=?");
            i14++;
        }
        if (whereArgs != null) {
            for (int i15 = size; i15 < length; i15++) {
                objArr[i15] = whereArgs[i15 - size];
            }
        }
        if (!TextUtils.isEmpty(whereClause)) {
            sb4.append(" WHERE ");
            sb4.append(whereClause);
        }
        String string = sb4.toString();
        Intrinsics.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
        InterfaceC84915k interfaceC84915kMo22674B0 = mo22674B0(string);
        C84905a.INSTANCE.m267123b(interfaceC84915kMo22674B0, objArr);
        return interfaceC84915kMo22674B0.mo22702q();
    }

    @Override // p767y7.InterfaceC84911g
    @NotNull
    /* renamed from: M0 */
    public Cursor mo22677M0(@NotNull String query) {
        Intrinsics.checkNotNullParameter(query, "query");
        return mo22675C(new C84905a(query));
    }

    @Override // p767y7.InterfaceC84911g
    @NotNull
    /* renamed from: Q0 */
    public Cursor mo22678Q0(@NotNull final InterfaceC84914j query, CancellationSignal cancellationSignal) {
        Intrinsics.checkNotNullParameter(query, "query");
        SQLiteDatabase sQLiteDatabase = this.delegate;
        String query2 = query.getQuery();
        String[] strArr = f358784g;
        Intrinsics.m123812g(cancellationSignal);
        return C84906b.m267128e(sQLiteDatabase, query2, strArr, null, cancellationSignal, new SQLiteDatabase.CursorFactory() { // from class: z7.a
            @Override // android.database.sqlite.SQLiteDatabase.CursorFactory
            public final Cursor newCursor(SQLiteDatabase sQLiteDatabase2, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
                return C86898c.m272694e(query, sQLiteDatabase2, sQLiteCursorDriver, str, sQLiteQuery);
            }
        });
    }

    @Override // p767y7.InterfaceC84911g
    /* renamed from: R */
    public void mo22679R(@NotNull String sql) throws SQLException {
        Intrinsics.checkNotNullParameter(sql, "sql");
        this.delegate.execSQL(sql);
    }

    @Override // p767y7.InterfaceC84911g
    /* renamed from: U0 */
    public boolean mo22680U0() {
        return this.delegate.inTransaction();
    }

    @Override // p767y7.InterfaceC84911g
    /* renamed from: X0 */
    public boolean mo22681X0() {
        return C84906b.m267127d(this.delegate);
    }

    /* renamed from: c */
    public final boolean m272695c(@NotNull SQLiteDatabase sqLiteDatabase) {
        Intrinsics.checkNotNullParameter(sqLiteDatabase, "sqLiteDatabase");
        return Intrinsics.m123810e(this.delegate, sqLiteDatabase);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.delegate.close();
    }

    @Override // p767y7.InterfaceC84911g
    /* renamed from: d0 */
    public void mo22683d0() {
        this.delegate.setTransactionSuccessful();
    }

    @Override // p767y7.InterfaceC84911g
    /* renamed from: e0 */
    public void mo22684e0(@NotNull String sql, @NotNull Object[] bindArgs) throws SQLException {
        Intrinsics.checkNotNullParameter(sql, "sql");
        Intrinsics.checkNotNullParameter(bindArgs, "bindArgs");
        this.delegate.execSQL(sql, bindArgs);
    }

    @Override // p767y7.InterfaceC84911g
    public String getPath() {
        return this.delegate.getPath();
    }

    @Override // p767y7.InterfaceC84911g
    /* renamed from: h0 */
    public void mo22685h0() {
        this.delegate.endTransaction();
    }

    @Override // p767y7.InterfaceC84911g
    public boolean isOpen() {
        return this.delegate.isOpen();
    }

    @Override // p767y7.InterfaceC84911g
    /* renamed from: o */
    public void mo22686o() {
        this.delegate.beginTransaction();
    }

    @Override // p767y7.InterfaceC84911g
    /* renamed from: p */
    public List<Pair<String, String>> mo22687p() {
        return this.delegate.getAttachedDbs();
    }

    @Override // p767y7.InterfaceC84911g
    /* renamed from: t */
    public void mo22688t() {
        this.delegate.beginTransactionNonExclusive();
    }
}
