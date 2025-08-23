package androidx.room;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteException;
import android.util.Log;
import androidx.view.AbstractC4088e0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import io.ably.lib.http.HttpConstants;
import io.ably.lib.transport.Defaults;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.Lock;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41077t;
import kotlin.collections.C41080w;
import kotlin.collections.C41081x;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.p385io.CloseableKt;
import kotlin.text.C41405k;
import org.jetbrains.annotations.NotNull;
import p419m.C45720b;
import p767y7.C84905a;
import p767y7.InterfaceC84911g;
import p767y7.InterfaceC84915k;

/* compiled from: InvalidationTracker.kt */
@Metadata(m122959d1 = {"\u0000²\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u0000 \u001b2\u00020\u0001:\u0005@D,.>BX\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u001d\u0010\t\u001a\u0019\u0012\u0004\u0012\u00020\u0005\u0012\u000f\u0012\r\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\u0002\b\b0\u0004\u0012\u0012\u0010\u000b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\n\"\u00020\u0005¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0017\u0010\u0016J'\u0010\u0018\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\n2\u000e\u0010\u000b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\nH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J'\u0010\u001b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\n2\u000e\u0010\u001a\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\nH\u0002¢\u0006\u0004\b\u001b\u0010\u0019J\u0017\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\u001cH\u0000¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u0011H\u0000¢\u0006\u0004\b \u0010!J'\u0010'\u001a\u00020\u000e2\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\u00052\u0006\u0010&\u001a\u00020%H\u0000¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\u000eH\u0000¢\u0006\u0004\b)\u0010\u0010J\u0017\u0010,\u001a\u00020\u000e2\u0006\u0010+\u001a\u00020*H\u0017¢\u0006\u0004\b,\u0010-J\u0017\u0010.\u001a\u00020\u000e2\u0006\u0010+\u001a\u00020*H\u0017¢\u0006\u0004\b.\u0010-J\u0017\u0010/\u001a\u00020\u000e2\u0006\u0010+\u001a\u00020*H\u0017¢\u0006\u0004\b/\u0010-J\u000f\u00101\u001a\u000200H\u0000¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u00020\u000eH\u0016¢\u0006\u0004\b3\u0010\u0010J#\u00105\u001a\u00020\u000e2\u0012\u00104\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\n\"\u00020\u0005H\u0007¢\u0006\u0004\b5\u00106J\u0017\u00107\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u0011H\u0000¢\u0006\u0004\b7\u0010!J\u000f\u00108\u001a\u00020\u000eH\u0000¢\u0006\u0004\b8\u0010\u0010JC\u0010>\u001a\b\u0012\u0004\u0012\u00028\u00000=\"\u0004\b\u0000\u001092\u000e\u0010\u000b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\n2\u0006\u0010:\u001a\u0002002\u000e\u0010<\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000;H\u0017¢\u0006\u0004\b>\u0010?R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\bB\u0010CR \u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010ER+\u0010\t\u001a\u0019\u0012\u0004\u0012\u00020\u0005\u0012\u000f\u0012\r\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\u0002\b\b0\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010ER&\u0010H\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00130\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b.\u0010E\u001a\u0004\bF\u0010GR\"\u0010L\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\n8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b>\u0010I\u001a\u0004\bJ\u0010KR\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u0010MR\u001a\u0010S\u001a\u00020N8GX\u0087\u0004¢\u0006\f\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010RR\u0016\u0010U\u001a\u0002008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010TR$\u0010\\\u001a\u0004\u0018\u00010V8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bW\u0010X\u001a\u0004\bO\u0010Y\"\u0004\bZ\u0010[R\u0014\u0010_\u001a\u00020]8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010^R\u0014\u0010b\u001a\u00020`8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010aR&\u0010g\u001a\u000e\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020d0c8\u0000X\u0081\u0004¢\u0006\f\n\u0004\b \u0010e\u001a\u0004\bW\u0010fR\u0018\u0010j\u001a\u0004\u0018\u00010h8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u0010iR\u0014\u0010l\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010kR\u0014\u0010m\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u0010kR\u001a\u0010q\u001a\u00020n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b/\u0010o\u0012\u0004\bp\u0010\u0010¨\u0006r"}, m122960d2 = {"Landroidx/room/q;", "", "Landroidx/room/x;", "database", "", "", "shadowTablesMap", "", "Lkotlin/jvm/JvmSuppressWildcards;", "viewTables", "", "tableNames", "<init>", "(Landroidx/room/x;Ljava/util/Map;Ljava/util/Map;[Ljava/lang/String;)V", "", "n", "()V", "Ly7/g;", "db", "", "tableId", Defaults.ABLY_VERSION_PARAM, "(Ly7/g;I)V", "t", "y", "([Ljava/lang/String;)[Ljava/lang/String;", "names", "q", "Landroidx/room/c;", "autoCloser", "r", "(Landroidx/room/c;)V", "l", "(Ly7/g;)V", "Landroid/content/Context;", "context", "name", "Landroid/content/Intent;", "serviceIntent", "s", "(Landroid/content/Context;Ljava/lang/String;Landroid/content/Intent;)V", "u", "Landroidx/room/q$c;", "observer", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/room/q$c;)V", "d", "p", "", PhoneLaunchActivity.TAG, "()Z", "o", "tables", "m", "([Ljava/lang/String;)V", "x", "w", "T", "inTransaction", "Ljava/util/concurrent/Callable;", "computeFunction", "Landroidx/lifecycle/e0;", "e", "([Ljava/lang/String;ZLjava/util/concurrent/Callable;)Landroidx/lifecycle/e0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroidx/room/x;", "h", "()Landroidx/room/x;", "b", "Ljava/util/Map;", "k", "()Ljava/util/Map;", "tableIdLookup", "[Ljava/lang/String;", "getTablesNames$room_runtime_release", "()[Ljava/lang/String;", "tablesNames", "Landroidx/room/c;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "g", "Ljava/util/concurrent/atomic/AtomicBoolean;", "j", "()Ljava/util/concurrent/atomic/AtomicBoolean;", "pendingRefresh", "Z", "initialized", "Ly7/k;", "i", "Ly7/k;", "()Ly7/k;", "setCleanupStatement$room_runtime_release", "(Ly7/k;)V", "cleanupStatement", "Landroidx/room/q$b;", "Landroidx/room/q$b;", "observedTableTracker", "Landroidx/room/o;", "Landroidx/room/o;", "invalidationLiveDataContainer", "Lm/b;", "Landroidx/room/q$d;", "Lm/b;", "()Lm/b;", "observerMap", "Landroidx/room/u;", "Landroidx/room/u;", "multiInstanceInvalidationClient", "Ljava/lang/Object;", "syncTriggersLock", "trackerLock", "Ljava/lang/Runnable;", "Ljava/lang/Runnable;", "getRefreshRunnable$annotations", "refreshRunnable", "room-runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.room.q */
/* loaded from: classes12.dex */
public class C4750q {

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: r */
    @NotNull
    public static final String[] f26201r = {"UPDATE", HttpConstants.Methods.DELETE, "INSERT"};

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final AbstractC4758x database;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Map<String, String> shadowTablesMap;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Map<String, Set<String>> viewTables;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Map<String, Integer> tableIdLookup;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final String[] tablesNames;

    /* renamed from: f, reason: from kotlin metadata */
    public C4726c autoCloser;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final AtomicBoolean pendingRefresh;

    /* renamed from: h, reason: from kotlin metadata */
    public volatile boolean initialized;

    /* renamed from: i, reason: from kotlin metadata */
    public volatile InterfaceC84915k cleanupStatement;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final b observedTableTracker;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final C4748o invalidationLiveDataContainer;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final C45720b<c, d> observerMap;

    /* renamed from: m, reason: from kotlin metadata */
    public C4755u multiInstanceInvalidationClient;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final Object syncTriggersLock;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final Object trackerLock;

    /* renamed from: p, reason: from kotlin metadata */
    @JvmField
    @NotNull
    public final Runnable refreshRunnable;

    /* compiled from: InvalidationTracker.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0000¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u000fR\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0015\u0010\u000f¨\u0006\u0016"}, m122960d2 = {"Landroidx/room/q$a;", "", "<init>", "()V", "", "tableName", "triggerType", "b", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "Ly7/g;", "database", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ly7/g;)V", "CREATE_TRACKING_TABLE_SQL", "Ljava/lang/String;", "INVALIDATED_COLUMN_NAME", "TABLE_ID_COLUMN_NAME", "", "TRIGGERS", "[Ljava/lang/String;", "UPDATE_TABLE_NAME", "room-runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.room.q$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final void m22768a(@NotNull InterfaceC84911g database) {
            Intrinsics.checkNotNullParameter(database, "database");
            if (database.mo22681X0()) {
                database.mo22688t();
            } else {
                database.mo22686o();
            }
        }

        @NotNull
        /* renamed from: b */
        public final String m22769b(@NotNull String tableName, @NotNull String triggerType) {
            Intrinsics.checkNotNullParameter(tableName, "tableName");
            Intrinsics.checkNotNullParameter(triggerType, "triggerType");
            return "`room_table_modification_trigger_" + tableName + '_' + triggerType + '`';
        }

        public Companion() {
        }
    }

    /* compiled from: InvalidationTracker.kt */
    @Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0016\n\u0002\b\u0004\n\u0002\u0010\u0018\n\u0002\b\f\b\u0000\u0018\u0000 !2\u00020\u0001:\u0001\u000fB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\n\u0010\u0007\u001a\u00020\u0006\"\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000b\u001a\u00020\b2\n\u0010\u0007\u001a\u00020\u0006\"\u00020\u0002¢\u0006\u0004\b\u000b\u0010\nJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u0011\u0010\u000f\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0015\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0018\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0017R\u0014\u0010\u001a\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0019R\"\u0010 \u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001f¨\u0006\""}, m122960d2 = {"Landroidx/room/q$b;", "", "", "tableCount", "<init>", "(I)V", "", "tableIds", "", "b", "([I)Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "", "d", "()V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()[I", "", "[J", "getTableObservers", "()[J", "tableObservers", "", "[Z", "triggerStates", "[I", "triggerStateChanges", "Z", "getNeedsSync", "()Z", "setNeedsSync", "(Z)V", "needsSync", "e", "room-runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: androidx.room.q$b */
    public static final class b {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final long[] tableObservers;

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final boolean[] triggerStates;

        /* renamed from: c, reason: from kotlin metadata */
        @NotNull
        public final int[] triggerStateChanges;

        /* renamed from: d, reason: from kotlin metadata */
        public boolean needsSync;

        public b(int i14) {
            this.tableObservers = new long[i14];
            this.triggerStates = new boolean[i14];
            this.triggerStateChanges = new int[i14];
        }

        @JvmName
        /* renamed from: a */
        public final int[] m22770a() {
            synchronized (this) {
                try {
                    if (!this.needsSync) {
                        return null;
                    }
                    long[] jArr = this.tableObservers;
                    int length = jArr.length;
                    int i14 = 0;
                    int i15 = 0;
                    while (i14 < length) {
                        int i16 = i15 + 1;
                        int i17 = 1;
                        boolean z14 = jArr[i14] > 0;
                        boolean[] zArr = this.triggerStates;
                        if (z14 != zArr[i15]) {
                            int[] iArr = this.triggerStateChanges;
                            if (!z14) {
                                i17 = 2;
                            }
                            iArr[i15] = i17;
                        } else {
                            this.triggerStateChanges[i15] = 0;
                        }
                        zArr[i15] = z14;
                        i14++;
                        i15 = i16;
                    }
                    this.needsSync = false;
                    return (int[]) this.triggerStateChanges.clone();
                } catch (Throwable th4) {
                    throw th4;
                }
            }
        }

        /* renamed from: b */
        public final boolean m22771b(@NotNull int... tableIds) {
            boolean z14;
            Intrinsics.checkNotNullParameter(tableIds, "tableIds");
            synchronized (this) {
                try {
                    z14 = false;
                    for (int i14 : tableIds) {
                        long[] jArr = this.tableObservers;
                        long j14 = jArr[i14];
                        jArr[i14] = 1 + j14;
                        if (j14 == 0) {
                            z14 = true;
                            this.needsSync = true;
                        }
                    }
                    Unit unit = Unit.f159932a;
                } catch (Throwable th4) {
                    throw th4;
                }
            }
            return z14;
        }

        /* renamed from: c */
        public final boolean m22772c(@NotNull int... tableIds) {
            boolean z14;
            Intrinsics.checkNotNullParameter(tableIds, "tableIds");
            synchronized (this) {
                try {
                    z14 = false;
                    for (int i14 : tableIds) {
                        long[] jArr = this.tableObservers;
                        long j14 = jArr[i14];
                        jArr[i14] = j14 - 1;
                        if (j14 == 1) {
                            z14 = true;
                            this.needsSync = true;
                        }
                    }
                    Unit unit = Unit.f159932a;
                } catch (Throwable th4) {
                    throw th4;
                }
            }
            return z14;
        }

        /* renamed from: d */
        public final void m22773d() {
            synchronized (this) {
                Arrays.fill(this.triggerStates, false);
                this.needsSync = true;
                Unit unit = Unit.f159932a;
            }
        }
    }

    /* compiled from: InvalidationTracker.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\b&\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\t\u001a\u00020\b2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007H&¢\u0006\u0004\b\t\u0010\nR\"\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\rR\u0014\u0010\u0011\u001a\u00020\u000e8PX\u0090\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, m122960d2 = {"Landroidx/room/q$c;", "", "", "", "tables", "<init>", "([Ljava/lang/String;)V", "", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/util/Set;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "[Ljava/lang/String;", "()[Ljava/lang/String;", "", "b", "()Z", "isRemote", "room-runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: androidx.room.q$c */
    public static abstract class c {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final String[] tables;

        public c(@NotNull String[] tables) {
            Intrinsics.checkNotNullParameter(tables, "tables");
            this.tables = tables;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String[] getTables() {
            return this.tables;
        }

        /* renamed from: b */
        public boolean mo22775b() {
            return false;
        }

        /* renamed from: c */
        public abstract void mo22713c(@NotNull Set<String> tables);
    }

    /* compiled from: InvalidationTracker.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0010\b\u0000\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000f\u001a\u00020\u000e2\u000e\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000bH\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0012\u001a\u00020\u000e2\u000e\u0010\u0011\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00070\u0006H\u0000¢\u0006\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0018\u001a\u0004\b\u0014\u0010\u0019R\u001c\u0010\b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u001aR\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00070\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, m122960d2 = {"Landroidx/room/q$d;", "", "Landroidx/room/q$c;", "observer", "", "tableIds", "", "", "tableNames", "<init>", "(Landroidx/room/q$c;[I[Ljava/lang/String;)V", "", "", "invalidatedTablesIds", "", "b", "(Ljava/util/Set;)V", "tables", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "([Ljava/lang/String;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroidx/room/q$c;", "getObserver$room_runtime_release", "()Landroidx/room/q$c;", "[I", "()[I", "[Ljava/lang/String;", "d", "Ljava/util/Set;", "singleTableSet", "room-runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: androidx.room.q$d */
    public static final class d {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final c observer;

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final int[] tableIds;

        /* renamed from: c, reason: from kotlin metadata */
        @NotNull
        public final String[] tableNames;

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public final Set<String> singleTableSet;

        public d(@NotNull c observer, @NotNull int[] tableIds, @NotNull String[] tableNames) {
            Intrinsics.checkNotNullParameter(observer, "observer");
            Intrinsics.checkNotNullParameter(tableIds, "tableIds");
            Intrinsics.checkNotNullParameter(tableNames, "tableNames");
            this.observer = observer;
            this.tableIds = tableIds;
            this.tableNames = tableNames;
            this.singleTableSet = !(tableNames.length == 0) ? C41080w.m123628d(tableNames[0]) : C41081x.m123629e();
            if (tableIds.length != tableNames.length) {
                throw new IllegalStateException("Check failed.");
            }
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final int[] getTableIds() {
            return this.tableIds;
        }

        /* renamed from: b */
        public final void m22777b(@NotNull Set<Integer> invalidatedTablesIds) {
            Set<String> setM123629e;
            Intrinsics.checkNotNullParameter(invalidatedTablesIds, "invalidatedTablesIds");
            int[] iArr = this.tableIds;
            int length = iArr.length;
            if (length != 0) {
                int i14 = 0;
                if (length != 1) {
                    Set setM123626b = C41080w.m123626b();
                    int[] iArr2 = this.tableIds;
                    int length2 = iArr2.length;
                    int i15 = 0;
                    while (i14 < length2) {
                        int i16 = i15 + 1;
                        if (invalidatedTablesIds.contains(Integer.valueOf(iArr2[i14]))) {
                            setM123626b.add(this.tableNames[i15]);
                        }
                        i14++;
                        i15 = i16;
                    }
                    setM123629e = C41080w.m123625a(setM123626b);
                } else {
                    setM123629e = invalidatedTablesIds.contains(Integer.valueOf(iArr[0])) ? this.singleTableSet : C41081x.m123629e();
                }
            } else {
                setM123629e = C41081x.m123629e();
            }
            if (setM123629e.isEmpty()) {
                return;
            }
            this.observer.mo22713c(setM123629e);
        }

        /* renamed from: c */
        public final void m22778c(@NotNull String[] tables) {
            Set<String> setM123629e;
            Intrinsics.checkNotNullParameter(tables, "tables");
            int length = this.tableNames.length;
            if (length == 0) {
                setM123629e = C41081x.m123629e();
            } else if (length == 1) {
                int length2 = tables.length;
                int i14 = 0;
                while (true) {
                    if (i14 >= length2) {
                        setM123629e = C41081x.m123629e();
                        break;
                    } else {
                        if (C41405k.m130398A(tables[i14], this.tableNames[0], true)) {
                            setM123629e = this.singleTableSet;
                            break;
                        }
                        i14++;
                    }
                }
            } else {
                Set setM123626b = C41080w.m123626b();
                for (String str : tables) {
                    for (String str2 : this.tableNames) {
                        if (C41405k.m130398A(str2, str, true)) {
                            setM123626b.add(str2);
                        }
                    }
                }
                setM123629e = C41080w.m123625a(setM123626b);
            }
            if (setM123629e.isEmpty()) {
                return;
            }
            this.observer.mo22713c(setM123629e);
        }
    }

    /* compiled from: InvalidationTracker.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\u000b\u001a\u00020\n2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00010\u00118\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, m122960d2 = {"Landroidx/room/q$e;", "Landroidx/room/q$c;", "Landroidx/room/q;", "tracker", "delegate", "<init>", "(Landroidx/room/q;Landroidx/room/q$c;)V", "", "", "tables", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/util/Set;)V", "b", "Landroidx/room/q;", "getTracker", "()Landroidx/room/q;", "Ljava/lang/ref/WeakReference;", "Ljava/lang/ref/WeakReference;", "getDelegateRef", "()Ljava/lang/ref/WeakReference;", "delegateRef", "room-runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.room.q$e */
    public static final class e extends c {

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final C4750q tracker;

        /* renamed from: c, reason: from kotlin metadata */
        @NotNull
        public final WeakReference<c> delegateRef;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(@NotNull C4750q tracker, @NotNull c delegate) {
            super(delegate.getTables());
            Intrinsics.checkNotNullParameter(tracker, "tracker");
            Intrinsics.checkNotNullParameter(delegate, "delegate");
            this.tracker = tracker;
            this.delegateRef = new WeakReference<>(delegate);
        }

        @Override // androidx.room.C4750q.c
        /* renamed from: c */
        public void mo22713c(@NotNull Set<String> tables) {
            Intrinsics.checkNotNullParameter(tables, "tables");
            c cVar = this.delegateRef.get();
            if (cVar == null) {
                this.tracker.m22758p(this);
            } else {
                cVar.mo22713c(tables);
            }
        }
    }

    /* compiled from: InvalidationTracker.kt */
    @Metadata(m122959d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010\b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"androidx/room/q$f", "Ljava/lang/Runnable;", "", "run", "()V", "", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/Set;", "room-runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: androidx.room.q$f */
    public static final class f implements Runnable {
        public f() {
        }

        /* renamed from: a */
        public final Set<Integer> m22779a() {
            C4750q c4750q = C4750q.this;
            Set setM123626b = C41080w.m123626b();
            Cursor cursorQuery$default = AbstractC4758x.query$default(c4750q.getDatabase(), new C84905a("SELECT * FROM room_table_modification_log WHERE invalidated = 1;"), null, 2, null);
            while (cursorQuery$default.moveToNext()) {
                try {
                    setM123626b.add(Integer.valueOf(cursorQuery$default.getInt(0)));
                } finally {
                }
            }
            Unit unit = Unit.f159932a;
            CloseableKt.m123703a(cursorQuery$default, null);
            Set<Integer> setM123625a = C41080w.m123625a(setM123626b);
            if (setM123625a.isEmpty()) {
                return setM123625a;
            }
            if (C4750q.this.getCleanupStatement() == null) {
                throw new IllegalStateException("Required value was null.");
            }
            InterfaceC84915k cleanupStatement = C4750q.this.getCleanupStatement();
            if (cleanupStatement == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            cleanupStatement.mo22702q();
            return setM123625a;
        }

        @Override // java.lang.Runnable
        public void run() {
            Set<Integer> setM123629e;
            C4726c c4726c;
            C4726c c4726c2;
            Lock closeLock$room_runtime_release = C4750q.this.getDatabase().getCloseLock$room_runtime_release();
            closeLock$room_runtime_release.lock();
            try {
                try {
                } finally {
                    closeLock$room_runtime_release.unlock();
                    c4726c2 = C4750q.this.autoCloser;
                    if (c4726c2 != null) {
                        c4726c2.m22664e();
                    }
                }
            } catch (SQLiteException e14) {
                Log.e("ROOM", "Cannot run invalidation tracker. Is the db closed?", e14);
                setM123629e = C41081x.m123629e();
                closeLock$room_runtime_release.unlock();
                c4726c = C4750q.this.autoCloser;
                if (c4726c != null) {
                }
            } catch (IllegalStateException e15) {
                Log.e("ROOM", "Cannot run invalidation tracker. Is the db closed?", e15);
                setM123629e = C41081x.m123629e();
                closeLock$room_runtime_release.unlock();
                c4726c = C4750q.this.autoCloser;
                if (c4726c != null) {
                }
            }
            if (!C4750q.this.m22748f()) {
                if (c4726c2 != null) {
                    return;
                } else {
                    return;
                }
            }
            if (!C4750q.this.getPendingRefresh().compareAndSet(true, false)) {
                closeLock$room_runtime_release.unlock();
                C4726c c4726c3 = C4750q.this.autoCloser;
                if (c4726c3 != null) {
                    c4726c3.m22664e();
                    return;
                }
                return;
            }
            if (C4750q.this.getDatabase().inTransaction()) {
                closeLock$room_runtime_release.unlock();
                C4726c c4726c4 = C4750q.this.autoCloser;
                if (c4726c4 != null) {
                    c4726c4.m22664e();
                    return;
                }
                return;
            }
            InterfaceC84911g writableDatabase = C4750q.this.getDatabase().getOpenHelper().getWritableDatabase();
            writableDatabase.mo22688t();
            try {
                setM123629e = m22779a();
                writableDatabase.mo22683d0();
                closeLock$room_runtime_release.unlock();
                c4726c = C4750q.this.autoCloser;
                if (c4726c != null) {
                    c4726c.m22664e();
                }
                if (setM123629e.isEmpty()) {
                    return;
                }
                C45720b<c, d> c45720bM22751i = C4750q.this.m22751i();
                C4750q c4750q = C4750q.this;
                synchronized (c45720bM22751i) {
                    try {
                        Iterator<Map.Entry<K, V>> it = c4750q.m22751i().iterator();
                        while (it.hasNext()) {
                            ((d) ((Map.Entry) it.next()).getValue()).m22777b(setM123629e);
                        }
                        Unit unit = Unit.f159932a;
                    } catch (Throwable th4) {
                        throw th4;
                    }
                }
            } finally {
                writableDatabase.mo22685h0();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C4750q(@NotNull AbstractC4758x database, @NotNull Map<String, String> shadowTablesMap, @NotNull Map<String, Set<String>> viewTables, @NotNull String... tableNames) {
        String lowerCase;
        Intrinsics.checkNotNullParameter(database, "database");
        Intrinsics.checkNotNullParameter(shadowTablesMap, "shadowTablesMap");
        Intrinsics.checkNotNullParameter(viewTables, "viewTables");
        Intrinsics.checkNotNullParameter(tableNames, "tableNames");
        this.database = database;
        this.shadowTablesMap = shadowTablesMap;
        this.viewTables = viewTables;
        this.pendingRefresh = new AtomicBoolean(false);
        this.observedTableTracker = new b(tableNames.length);
        this.invalidationLiveDataContainer = new C4748o(database);
        this.observerMap = new C45720b<>();
        this.syncTriggersLock = new Object();
        this.trackerLock = new Object();
        this.tableIdLookup = new LinkedHashMap();
        int length = tableNames.length;
        String[] strArr = new String[length];
        for (int i14 = 0; i14 < length; i14++) {
            String str = tableNames[i14];
            Locale US = Locale.US;
            Intrinsics.checkNotNullExpressionValue(US, "US");
            String lowerCase2 = str.toLowerCase(US);
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "this as java.lang.String).toLowerCase(locale)");
            this.tableIdLookup.put(lowerCase2, Integer.valueOf(i14));
            String str2 = this.shadowTablesMap.get(tableNames[i14]);
            if (str2 != null) {
                Intrinsics.checkNotNullExpressionValue(US, "US");
                lowerCase = str2.toLowerCase(US);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(locale)");
            } else {
                lowerCase = null;
            }
            if (lowerCase != null) {
                lowerCase2 = lowerCase;
            }
            strArr[i14] = lowerCase2;
        }
        this.tablesNames = strArr;
        for (Map.Entry<String, String> entry : this.shadowTablesMap.entrySet()) {
            String value = entry.getValue();
            Locale US2 = Locale.US;
            Intrinsics.checkNotNullExpressionValue(US2, "US");
            String lowerCase3 = value.toLowerCase(US2);
            Intrinsics.checkNotNullExpressionValue(lowerCase3, "this as java.lang.String).toLowerCase(locale)");
            if (this.tableIdLookup.containsKey(lowerCase3)) {
                String key = entry.getKey();
                Intrinsics.checkNotNullExpressionValue(US2, "US");
                String lowerCase4 = key.toLowerCase(US2);
                Intrinsics.checkNotNullExpressionValue(lowerCase4, "this as java.lang.String).toLowerCase(locale)");
                Map<String, Integer> map = this.tableIdLookup;
                map.put(lowerCase4, C41077t.m123591k(map, lowerCase3));
            }
        }
        this.refreshRunnable = new f();
    }

    @SuppressLint({"RestrictedApi"})
    /* renamed from: c */
    public void m22745c(@NotNull c observer) {
        d dVarMo144016m;
        Intrinsics.checkNotNullParameter(observer, "observer");
        String[] strArrM22759q = m22759q(observer.getTables());
        ArrayList arrayList = new ArrayList(strArrM22759q.length);
        for (String str : strArrM22759q) {
            Map<String, Integer> map = this.tableIdLookup;
            Locale US = Locale.US;
            Intrinsics.checkNotNullExpressionValue(US, "US");
            String lowerCase = str.toLowerCase(US);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(locale)");
            Integer num = map.get(lowerCase);
            if (num == null) {
                throw new IllegalArgumentException("There is no table with name " + str);
            }
            arrayList.add(num);
        }
        int[] iArrP1 = CollectionsKt.m123350p1(arrayList);
        d dVar = new d(observer, iArrP1, strArrM22759q);
        synchronized (this.observerMap) {
            dVarMo144016m = this.observerMap.mo144016m(observer, dVar);
        }
        if (dVarMo144016m == null && this.observedTableTracker.m22771b(Arrays.copyOf(iArrP1, iArrP1.length))) {
            m22765w();
        }
    }

    /* renamed from: d */
    public void m22746d(@NotNull c observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        m22745c(new e(this, observer));
    }

    @NotNull
    /* renamed from: e */
    public <T> AbstractC4088e0<T> m22747e(@NotNull String[] tableNames, boolean inTransaction, @NotNull Callable<T> computeFunction) {
        Intrinsics.checkNotNullParameter(tableNames, "tableNames");
        Intrinsics.checkNotNullParameter(computeFunction, "computeFunction");
        return this.invalidationLiveDataContainer.m22740a(m22767y(tableNames), inTransaction, computeFunction);
    }

    /* renamed from: f */
    public final boolean m22748f() {
        if (!this.database.isOpenInternal()) {
            return false;
        }
        if (!this.initialized) {
            this.database.getOpenHelper().getWritableDatabase();
        }
        if (this.initialized) {
            return true;
        }
        Log.e("ROOM", "database is not initialized even though it is open");
        return false;
    }

    /* renamed from: g, reason: from getter */
    public final InterfaceC84915k getCleanupStatement() {
        return this.cleanupStatement;
    }

    @NotNull
    /* renamed from: h, reason: from getter */
    public final AbstractC4758x getDatabase() {
        return this.database;
    }

    @NotNull
    /* renamed from: i */
    public final C45720b<c, d> m22751i() {
        return this.observerMap;
    }

    @NotNull
    /* renamed from: j, reason: from getter */
    public final AtomicBoolean getPendingRefresh() {
        return this.pendingRefresh;
    }

    @NotNull
    /* renamed from: k */
    public final Map<String, Integer> m22753k() {
        return this.tableIdLookup;
    }

    /* renamed from: l */
    public final void m22754l(@NotNull InterfaceC84911g database) {
        Intrinsics.checkNotNullParameter(database, "database");
        synchronized (this.trackerLock) {
            if (this.initialized) {
                Log.e("ROOM", "Invalidation tracker is initialized twice :/.");
                return;
            }
            database.mo22679R("PRAGMA temp_store = MEMORY;");
            database.mo22679R("PRAGMA recursive_triggers='ON';");
            database.mo22679R("CREATE TEMP TABLE room_table_modification_log (table_id INTEGER PRIMARY KEY, invalidated INTEGER NOT NULL DEFAULT 0)");
            m22766x(database);
            this.cleanupStatement = database.mo22674B0("UPDATE room_table_modification_log SET invalidated = 0 WHERE invalidated = 1");
            this.initialized = true;
            Unit unit = Unit.f159932a;
        }
    }

    /* renamed from: m */
    public final void m22755m(@NotNull String... tables) {
        Intrinsics.checkNotNullParameter(tables, "tables");
        synchronized (this.observerMap) {
            try {
                Iterator<Map.Entry<K, V>> it = this.observerMap.iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    Intrinsics.checkNotNullExpressionValue(entry, "(observer, wrapper)");
                    c cVar = (c) entry.getKey();
                    d dVar = (d) entry.getValue();
                    if (!cVar.mo22775b()) {
                        dVar.m22778c(tables);
                    }
                }
                Unit unit = Unit.f159932a;
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    /* renamed from: n */
    public final void m22756n() {
        synchronized (this.trackerLock) {
            this.initialized = false;
            this.observedTableTracker.m22773d();
            InterfaceC84915k interfaceC84915k = this.cleanupStatement;
            if (interfaceC84915k != null) {
                interfaceC84915k.close();
                Unit unit = Unit.f159932a;
            }
        }
    }

    /* renamed from: o */
    public void m22757o() {
        if (this.pendingRefresh.compareAndSet(false, true)) {
            C4726c c4726c = this.autoCloser;
            if (c4726c != null) {
                c4726c.m22668j();
            }
            this.database.getQueryExecutor().execute(this.refreshRunnable);
        }
    }

    @SuppressLint({"RestrictedApi"})
    /* renamed from: p */
    public void m22758p(@NotNull c observer) {
        d dVarMo144017n;
        Intrinsics.checkNotNullParameter(observer, "observer");
        synchronized (this.observerMap) {
            dVarMo144017n = this.observerMap.mo144017n(observer);
        }
        if (dVarMo144017n != null) {
            b bVar = this.observedTableTracker;
            int[] tableIds = dVarMo144017n.getTableIds();
            if (bVar.m22772c(Arrays.copyOf(tableIds, tableIds.length))) {
                m22765w();
            }
        }
    }

    /* renamed from: q */
    public final String[] m22759q(String[] names) {
        Set setM123626b = C41080w.m123626b();
        for (String str : names) {
            Map<String, Set<String>> map = this.viewTables;
            Locale US = Locale.US;
            Intrinsics.checkNotNullExpressionValue(US, "US");
            String lowerCase = str.toLowerCase(US);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(locale)");
            if (map.containsKey(lowerCase)) {
                Map<String, Set<String>> map2 = this.viewTables;
                Intrinsics.checkNotNullExpressionValue(US, "US");
                String lowerCase2 = str.toLowerCase(US);
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "this as java.lang.String).toLowerCase(locale)");
                Set<String> set = map2.get(lowerCase2);
                Intrinsics.m123812g(set);
                setM123626b.addAll(set);
            } else {
                setM123626b.add(str);
            }
        }
        return (String[]) C41080w.m123625a(setM123626b).toArray(new String[0]);
    }

    /* renamed from: r */
    public final void m22760r(@NotNull C4726c autoCloser) {
        Intrinsics.checkNotNullParameter(autoCloser, "autoCloser");
        this.autoCloser = autoCloser;
        autoCloser.m22671m(new Runnable() { // from class: androidx.room.p
            @Override // java.lang.Runnable
            public final void run() {
                this.f26199d.m22756n();
            }
        });
    }

    /* renamed from: s */
    public final void m22761s(@NotNull Context context, @NotNull String name, @NotNull Intent serviceIntent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(serviceIntent, "serviceIntent");
        this.multiInstanceInvalidationClient = new C4755u(context, name, serviceIntent, this, this.database.getQueryExecutor());
    }

    /* renamed from: t */
    public final void m22762t(InterfaceC84911g db4, int tableId) throws SQLException {
        db4.mo22679R("INSERT OR IGNORE INTO room_table_modification_log VALUES(" + tableId + ", 0)");
        String str = this.tablesNames[tableId];
        for (String str2 : f26201r) {
            String str3 = "CREATE TEMP TRIGGER IF NOT EXISTS " + INSTANCE.m22769b(str, str2) + " AFTER " + str2 + " ON `" + str + "` BEGIN UPDATE room_table_modification_log SET invalidated = 1 WHERE table_id = " + tableId + " AND invalidated = 0; END";
            Intrinsics.checkNotNullExpressionValue(str3, "StringBuilder().apply(builderAction).toString()");
            db4.mo22679R(str3);
        }
    }

    /* renamed from: u */
    public final void m22763u() {
        C4755u c4755u = this.multiInstanceInvalidationClient;
        if (c4755u != null) {
            c4755u.m22794o();
        }
        this.multiInstanceInvalidationClient = null;
    }

    /* renamed from: v */
    public final void m22764v(InterfaceC84911g db4, int tableId) throws SQLException {
        String str = this.tablesNames[tableId];
        for (String str2 : f26201r) {
            String str3 = "DROP TRIGGER IF EXISTS " + INSTANCE.m22769b(str, str2);
            Intrinsics.checkNotNullExpressionValue(str3, "StringBuilder().apply(builderAction).toString()");
            db4.mo22679R(str3);
        }
    }

    /* renamed from: w */
    public final void m22765w() {
        if (this.database.isOpenInternal()) {
            m22766x(this.database.getOpenHelper().getWritableDatabase());
        }
    }

    /* renamed from: x */
    public final void m22766x(@NotNull InterfaceC84911g database) {
        Intrinsics.checkNotNullParameter(database, "database");
        if (database.mo22680U0()) {
            return;
        }
        try {
            Lock closeLock$room_runtime_release = this.database.getCloseLock$room_runtime_release();
            closeLock$room_runtime_release.lock();
            try {
                synchronized (this.syncTriggersLock) {
                    int[] iArrM22770a = this.observedTableTracker.m22770a();
                    if (iArrM22770a != null) {
                        INSTANCE.m22768a(database);
                        try {
                            int length = iArrM22770a.length;
                            int i14 = 0;
                            int i15 = 0;
                            while (i14 < length) {
                                int i16 = iArrM22770a[i14];
                                int i17 = i15 + 1;
                                if (i16 == 1) {
                                    m22762t(database, i15);
                                } else if (i16 == 2) {
                                    m22764v(database, i15);
                                }
                                i14++;
                                i15 = i17;
                            }
                            database.mo22683d0();
                            database.mo22685h0();
                            Unit unit = Unit.f159932a;
                        } catch (Throwable th4) {
                            database.mo22685h0();
                            throw th4;
                        }
                    }
                }
            } finally {
                closeLock$room_runtime_release.unlock();
            }
        } catch (SQLiteException e14) {
            Log.e("ROOM", "Cannot run invalidation tracker. Is the db closed?", e14);
        } catch (IllegalStateException e15) {
            Log.e("ROOM", "Cannot run invalidation tracker. Is the db closed?", e15);
        }
    }

    /* renamed from: y */
    public final String[] m22767y(String[] tableNames) {
        String[] strArrM22759q = m22759q(tableNames);
        for (String str : strArrM22759q) {
            Map<String, Integer> map = this.tableIdLookup;
            Locale US = Locale.US;
            Intrinsics.checkNotNullExpressionValue(US, "US");
            String lowerCase = str.toLowerCase(US);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(locale)");
            if (!map.containsKey(lowerCase)) {
                throw new IllegalArgumentException(("There is no table with name " + str).toString());
            }
        }
        return strArrM22759q;
    }
}
