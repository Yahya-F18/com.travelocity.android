package p767y7;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.os.CancellationSignal;
import android.util.Pair;
import java.io.Closeable;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: SupportSQLiteDatabase.kt */
@Metadata(m122959d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u000e\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H&¢\u0006\u0004\b\n\u0010\tJ\u000f\u0010\u000b\u001a\u00020\u0007H&¢\u0006\u0004\b\u000b\u0010\tJ\u000f\u0010\f\u001a\u00020\u0007H&¢\u0006\u0004\b\f\u0010\tJ\u000f\u0010\u000e\u001a\u00020\rH&¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u0002H&¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u0014H&¢\u0006\u0004\b\u0015\u0010\u0016J!\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u00142\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H'¢\u0006\u0004\b\u0019\u0010\u001aJE\u0010$\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001e2\b\u0010 \u001a\u0004\u0018\u00010\u00022\u0012\u0010#\u001a\u000e\u0012\b\b\u0001\u0012\u0004\u0018\u00010\"\u0018\u00010!H&¢\u0006\u0004\b$\u0010%J\u0017\u0010&\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b&\u0010'J)\u0010)\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0010\u0010(\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\"0!H&¢\u0006\u0004\b)\u0010*R\u0014\u0010+\u001a\u00020\r8&X¦\u0004¢\u0006\u0006\u001a\u0004\b+\u0010\u000fR\u0016\u0010.\u001a\u0004\u0018\u00010\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b,\u0010-R\u0014\u00100\u001a\u00020\r8gX¦\u0004¢\u0006\u0006\u001a\u0004\b/\u0010\u000fR(\u00105\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000202\u0018\u0001018fX¦\u0004¢\u0006\u0006\u001a\u0004\b3\u00104ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u00066À\u0006\u0001"}, m122960d2 = {"Ly7/g;", "Ljava/io/Closeable;", "", "sql", "Ly7/k;", "B0", "(Ljava/lang/String;)Ly7/k;", "", "o", "()V", "t", "h0", "d0", "", "U0", "()Z", "query", "Landroid/database/Cursor;", "M0", "(Ljava/lang/String;)Landroid/database/Cursor;", "Ly7/j;", "C", "(Ly7/j;)Landroid/database/Cursor;", "Landroid/os/CancellationSignal;", "cancellationSignal", "Q0", "(Ly7/j;Landroid/os/CancellationSignal;)Landroid/database/Cursor;", "table", "", "conflictAlgorithm", "Landroid/content/ContentValues;", "values", "whereClause", "", "", "whereArgs", "I0", "(Ljava/lang/String;ILandroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/Object;)I", "R", "(Ljava/lang/String;)V", "bindArgs", "e0", "(Ljava/lang/String;[Ljava/lang/Object;)V", "isOpen", "getPath", "()Ljava/lang/String;", "path", "X0", "isWriteAheadLoggingEnabled", "", "Landroid/util/Pair;", "p", "()Ljava/util/List;", "attachedDbs", "sqlite_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: y7.g */
/* loaded from: classes12.dex */
public interface InterfaceC84911g extends Closeable {
    @NotNull
    /* renamed from: B0 */
    InterfaceC84915k mo22674B0(@NotNull String sql);

    @NotNull
    /* renamed from: C */
    Cursor mo22675C(@NotNull InterfaceC84914j query);

    /* renamed from: I0 */
    int mo22676I0(@NotNull String table, int conflictAlgorithm, @NotNull ContentValues values, String whereClause, Object[] whereArgs);

    @NotNull
    /* renamed from: M0 */
    Cursor mo22677M0(@NotNull String query);

    @NotNull
    /* renamed from: Q0 */
    Cursor mo22678Q0(@NotNull InterfaceC84914j query, CancellationSignal cancellationSignal);

    /* renamed from: R */
    void mo22679R(@NotNull String sql) throws SQLException;

    /* renamed from: U0 */
    boolean mo22680U0();

    /* renamed from: X0 */
    boolean mo22681X0();

    /* renamed from: d0 */
    void mo22683d0();

    /* renamed from: e0 */
    void mo22684e0(@NotNull String sql, @NotNull Object[] bindArgs) throws SQLException;

    String getPath();

    /* renamed from: h0 */
    void mo22685h0();

    boolean isOpen();

    /* renamed from: o */
    void mo22686o();

    /* renamed from: p */
    List<Pair<String, String>> mo22687p();

    /* renamed from: t */
    void mo22688t();
}
