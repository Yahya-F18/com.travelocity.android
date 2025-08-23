package p802z7;

import android.content.Context;
import android.database.DatabaseErrorHandler;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.File;
import java.io.IOException;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p010a8.C0327a;
import p767y7.C84906b;
import p767y7.C84908d;
import p767y7.InterfaceC84911g;
import p767y7.InterfaceC84912h;
import p802z7.C86899d;

/* compiled from: FrameworkSQLiteOpenHelper.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\f\b\u0000\u0018\u0000 .2\u00020\u0001:\u0003/01B7\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\bH\u0017¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\n\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001aR\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0016\u0010\"\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\u001aR\u0016\u0010%\u001a\u0004\u0018\u00010\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b#\u0010$R\u0014\u0010)\u001a\u00020&8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b'\u0010(R\u001b\u0010-\u001a\u00020\u001d8BX\u0082\u0084\u0002¢\u0006\f\u001a\u0004\b\u0019\u0010**\u0004\b+\u0010,¨\u00062"}, m122960d2 = {"Lz7/d;", "Ly7/h;", "Landroid/content/Context;", "context", "", "name", "Ly7/h$a;", "callback", "", "useNoBackupDirectory", "allowDataLossOnRecovery", "<init>", "(Landroid/content/Context;Ljava/lang/String;Ly7/h$a;ZZ)V", "enabled", "", "setWriteAheadLoggingEnabled", "(Z)V", "close", "()V", "d", "Landroid/content/Context;", "e", "Ljava/lang/String;", PhoneLaunchActivity.TAG, "Ly7/h$a;", "g", "Z", "h", "Lkotlin/Lazy;", "Lz7/d$c;", "i", "Lkotlin/Lazy;", "lazyDelegate", "j", "writeAheadLoggingEnabled", "getDatabaseName", "()Ljava/lang/String;", "databaseName", "Ly7/g;", "getWritableDatabase", "()Ly7/g;", "writableDatabase", "()Lz7/d$c;", "getDelegate$delegate", "(Lz7/d;)Ljava/lang/Object;", "delegate", "k", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "sqlite-framework_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: z7.d */
/* loaded from: classes12.dex */
public final class C86899d implements InterfaceC84912h {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    /* renamed from: e, reason: from kotlin metadata */
    public final String name;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC84912h.a callback;

    /* renamed from: g, reason: from kotlin metadata */
    public final boolean useNoBackupDirectory;

    /* renamed from: h, reason: from kotlin metadata */
    public final boolean allowDataLossOnRecovery;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final Lazy<c> lazyDelegate;

    /* renamed from: j, reason: from kotlin metadata */
    public boolean writeAheadLoggingEnabled;

    /* compiled from: FrameworkSQLiteOpenHelper.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b\"\u0004\b\t\u0010\u0005¨\u0006\n"}, m122960d2 = {"Lz7/d$b;", "", "Lz7/c;", "db", "<init>", "(Lz7/c;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lz7/c;", "()Lz7/c;", "b", "sqlite-framework_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: z7.d$b */
    public static final class b {

        /* renamed from: a, reason: from kotlin metadata */
        public C86898c db;

        public b(C86898c c86898c) {
            this.db = c86898c;
        }

        /* renamed from: a, reason: from getter */
        public final C86898c getDb() {
            return this.db;
        }

        /* renamed from: b */
        public final void m272705b(C86898c c86898c) {
            this.db = c86898c;
        }
    }

    /* compiled from: FrameworkSQLiteOpenHelper.kt */
    @Metadata(m122959d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\t\b\u0002\u0018\u0000 =2\u00020\u0001:\u0003>?\u0010B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\n¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J'\u0010\u001d\u001a\u00020\u00172\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010 \u001a\u00020\u00172\u0006\u0010\u001f\u001a\u00020\u0012H\u0016¢\u0006\u0004\b \u0010\u0019J'\u0010!\u001a\u00020\u00172\u0006\u0010\u001f\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001aH\u0016¢\u0006\u0004\b!\u0010\u001eJ\u0017\u0010\"\u001a\u00020\u00172\u0006\u0010\u001f\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\"\u0010\u0019J\u000f\u0010#\u001a\u00020\u0017H\u0016¢\u0006\u0004\b#\u0010$J\u0017\u0010%\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\nH\u0002¢\u0006\u0004\b%\u0010&J\u0017\u0010'\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\nH\u0002¢\u0006\u0004\b'\u0010&R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010(\u001a\u0004\b)\u0010*R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b'\u0010+\u001a\u0004\b,\u0010-R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b%\u0010.\u001a\u0004\b/\u00100R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\u0016\u00106\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00102R\u0014\u0010:\u001a\u0002078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u0016\u0010<\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u00102¨\u0006@"}, m122960d2 = {"Lz7/d$c;", "Landroid/database/sqlite/SQLiteOpenHelper;", "Landroid/content/Context;", "context", "", "name", "Lz7/d$b;", "dbRef", "Ly7/h$a;", "callback", "", "allowDataLossOnRecovery", "<init>", "(Landroid/content/Context;Ljava/lang/String;Lz7/d$b;Ly7/h$a;Z)V", "writable", "Ly7/g;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Z)Ly7/g;", "Landroid/database/sqlite/SQLiteDatabase;", "sqLiteDatabase", "Lz7/c;", "d", "(Landroid/database/sqlite/SQLiteDatabase;)Lz7/c;", "", "onCreate", "(Landroid/database/sqlite/SQLiteDatabase;)V", "", "oldVersion", "newVersion", "onUpgrade", "(Landroid/database/sqlite/SQLiteDatabase;II)V", "db", "onConfigure", "onDowngrade", "onOpen", "close", "()V", PhoneLaunchActivity.TAG, "(Z)Landroid/database/sqlite/SQLiteDatabase;", "e", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Lz7/d$b;", "getDbRef", "()Lz7/d$b;", "Ly7/h$a;", "getCallback", "()Ly7/h$a;", "g", "Z", "getAllowDataLossOnRecovery", "()Z", "h", "migrated", "La8/a;", "i", "La8/a;", "lock", "j", "opened", "k", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "b", "sqlite-framework_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: z7.d$c */
    public static final class c extends SQLiteOpenHelper {

        /* renamed from: k, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public final Context context;

        /* renamed from: e, reason: from kotlin metadata */
        @NotNull
        public final b dbRef;

        /* renamed from: f, reason: from kotlin metadata */
        @NotNull
        public final InterfaceC84912h.a callback;

        /* renamed from: g, reason: from kotlin metadata */
        public final boolean allowDataLossOnRecovery;

        /* renamed from: h, reason: from kotlin metadata */
        public boolean migrated;

        /* renamed from: i, reason: from kotlin metadata */
        @NotNull
        public final C0327a lock;

        /* renamed from: j, reason: from kotlin metadata */
        public boolean opened;

        /* compiled from: FrameworkSQLiteOpenHelper.kt */
        @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\f\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Lz7/d$c$a;", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "Lz7/d$c$b;", "callbackName", "", "cause", "<init>", "(Lz7/d$c$b;Ljava/lang/Throwable;)V", "d", "Lz7/d$c$b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lz7/d$c$b;", "e", "Ljava/lang/Throwable;", "getCause", "()Ljava/lang/Throwable;", "sqlite-framework_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: z7.d$c$a */
        public static final class a extends RuntimeException {

            /* renamed from: d, reason: from kotlin metadata */
            @NotNull
            public final b callbackName;

            /* renamed from: e, reason: from kotlin metadata */
            @NotNull
            public final Throwable cause;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(@NotNull b callbackName, @NotNull Throwable cause) {
                super(cause);
                Intrinsics.checkNotNullParameter(callbackName, "callbackName");
                Intrinsics.checkNotNullParameter(cause, "cause");
                this.callbackName = callbackName;
                this.cause = cause;
            }

            @NotNull
            /* renamed from: a, reason: from getter */
            public final b getCallbackName() {
                return this.callbackName;
            }

            @Override // java.lang.Throwable
            @NotNull
            public Throwable getCause() {
                return this.cause;
            }
        }

        /* compiled from: FrameworkSQLiteOpenHelper.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, m122960d2 = {"Lz7/d$c$b;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "sqlite-framework_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: z7.d$c$b */
        public enum b {
            ON_CONFIGURE,
            ON_CREATE,
            ON_UPGRADE,
            ON_DOWNGRADE,
            ON_OPEN
        }

        /* compiled from: FrameworkSQLiteOpenHelper.kt */
        @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Lz7/d$c$c;", "", "<init>", "()V", "Lz7/d$b;", "refHolder", "Landroid/database/sqlite/SQLiteDatabase;", "sqLiteDatabase", "Lz7/c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lz7/d$b;Landroid/database/sqlite/SQLiteDatabase;)Lz7/c;", "sqlite-framework_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: z7.d$c$c, reason: collision with other inner class name and from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @NotNull
            /* renamed from: a */
            public final C86898c m272714a(@NotNull b refHolder, @NotNull SQLiteDatabase sqLiteDatabase) {
                Intrinsics.checkNotNullParameter(refHolder, "refHolder");
                Intrinsics.checkNotNullParameter(sqLiteDatabase, "sqLiteDatabase");
                C86898c db4 = refHolder.getDb();
                if (db4 != null && db4.m272695c(sqLiteDatabase)) {
                    return db4;
                }
                C86898c c86898c = new C86898c(sqLiteDatabase);
                refHolder.m272705b(c86898c);
                return c86898c;
            }

            public Companion() {
            }
        }

        /* compiled from: FrameworkSQLiteOpenHelper.kt */
        @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: z7.d$c$d */
        public /* synthetic */ class d {

            /* renamed from: a */
            public static final /* synthetic */ int[] f358812a;

            static {
                int[] iArr = new int[b.values().length];
                try {
                    iArr[b.ON_CONFIGURE.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[b.ON_CREATE.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[b.ON_UPGRADE.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[b.ON_DOWNGRADE.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[b.ON_OPEN.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                f358812a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(@NotNull Context context, String str, @NotNull final b dbRef, @NotNull final InterfaceC84912h.a callback, boolean z14) {
            String string;
            super(context, str, null, callback.version, new DatabaseErrorHandler() { // from class: z7.e
                @Override // android.database.DatabaseErrorHandler
                public final void onCorruption(SQLiteDatabase sQLiteDatabase) {
                    C86899d.c.m272707b(callback, dbRef, sQLiteDatabase);
                }
            });
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(dbRef, "dbRef");
            Intrinsics.checkNotNullParameter(callback, "callback");
            this.context = context;
            this.dbRef = dbRef;
            this.callback = callback;
            this.allowDataLossOnRecovery = z14;
            if (str == null) {
                string = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(string, "randomUUID().toString()");
            } else {
                string = str;
            }
            this.lock = new C0327a(string, context.getCacheDir(), false);
        }

        /* renamed from: b */
        public static final void m272707b(InterfaceC84912h.a callback, b dbRef, SQLiteDatabase dbObj) {
            Intrinsics.checkNotNullParameter(callback, "$callback");
            Intrinsics.checkNotNullParameter(dbRef, "$dbRef");
            Companion companion = INSTANCE;
            Intrinsics.checkNotNullExpressionValue(dbObj, "dbObj");
            callback.m267137c(companion.m272714a(dbRef, dbObj));
        }

        @NotNull
        /* renamed from: c */
        public final InterfaceC84911g m272708c(boolean writable) throws IOException {
            InterfaceC84911g interfaceC84911gM272709d;
            try {
                this.lock.m922b((this.opened || getDatabaseName() == null) ? false : true);
                this.migrated = false;
                SQLiteDatabase sQLiteDatabaseM272711f = m272711f(writable);
                if (this.migrated) {
                    close();
                    interfaceC84911gM272709d = m272708c(writable);
                } else {
                    interfaceC84911gM272709d = m272709d(sQLiteDatabaseM272711f);
                }
                this.lock.m923d();
                return interfaceC84911gM272709d;
            } catch (Throwable th4) {
                this.lock.m923d();
                throw th4;
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper, java.lang.AutoCloseable
        public void close() throws IOException {
            try {
                C0327a.m921c(this.lock, false, 1, null);
                super.close();
                this.dbRef.m272705b(null);
                this.opened = false;
            } finally {
                this.lock.m923d();
            }
        }

        @NotNull
        /* renamed from: d */
        public final C86898c m272709d(@NotNull SQLiteDatabase sqLiteDatabase) {
            Intrinsics.checkNotNullParameter(sqLiteDatabase, "sqLiteDatabase");
            return INSTANCE.m272714a(this.dbRef, sqLiteDatabase);
        }

        /* renamed from: e */
        public final SQLiteDatabase m272710e(boolean writable) {
            if (writable) {
                SQLiteDatabase writableDatabase = super.getWritableDatabase();
                Intrinsics.checkNotNullExpressionValue(writableDatabase, "{\n                super.…eDatabase()\n            }");
                return writableDatabase;
            }
            SQLiteDatabase readableDatabase = super.getReadableDatabase();
            Intrinsics.checkNotNullExpressionValue(readableDatabase, "{\n                super.…eDatabase()\n            }");
            return readableDatabase;
        }

        /* renamed from: f */
        public final SQLiteDatabase m272711f(boolean writable) throws Throwable {
            File parentFile;
            String databaseName = getDatabaseName();
            boolean z14 = this.opened;
            if (databaseName != null && !z14 && (parentFile = this.context.getDatabasePath(databaseName).getParentFile()) != null) {
                parentFile.mkdirs();
                if (!parentFile.isDirectory()) {
                    Log.w("SupportSQLite", "Invalid database parent file, not a directory: " + parentFile);
                }
            }
            try {
                return m272710e(writable);
            } catch (Throwable unused) {
                super.close();
                try {
                    Thread.sleep(500L);
                } catch (InterruptedException unused2) {
                }
                try {
                    return this.m272710e(writable);
                } catch (Throwable th4) {
                    super.close();
                    if (th4 instanceof a) {
                        a aVar = th4;
                        Throwable cause = aVar.getCause();
                        int i14 = d.f358812a[aVar.getCallbackName().ordinal()];
                        if (i14 == 1 || i14 == 2 || i14 == 3 || i14 == 4 || !(cause instanceof SQLiteException)) {
                            throw cause;
                        }
                    } else if (!(th4 instanceof SQLiteException) || databaseName == null || !this.allowDataLossOnRecovery) {
                        throw th4;
                    }
                    this.context.deleteDatabase(databaseName);
                    try {
                        return this.m272710e(writable);
                    } catch (a e14) {
                        throw e14.getCause();
                    }
                }
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onConfigure(@NotNull SQLiteDatabase db4) {
            Intrinsics.checkNotNullParameter(db4, "db");
            if (!this.migrated && this.callback.version != db4.getVersion()) {
                db4.setMaxSqlCacheSize(1);
            }
            try {
                this.callback.mo22823b(m272709d(db4));
            } catch (Throwable th4) {
                throw new a(b.ON_CONFIGURE, th4);
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onCreate(@NotNull SQLiteDatabase sqLiteDatabase) {
            Intrinsics.checkNotNullParameter(sqLiteDatabase, "sqLiteDatabase");
            try {
                this.callback.mo22824d(m272709d(sqLiteDatabase));
            } catch (Throwable th4) {
                throw new a(b.ON_CREATE, th4);
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onDowngrade(@NotNull SQLiteDatabase db4, int oldVersion, int newVersion) {
            Intrinsics.checkNotNullParameter(db4, "db");
            this.migrated = true;
            try {
                this.callback.mo22825e(m272709d(db4), oldVersion, newVersion);
            } catch (Throwable th4) {
                throw new a(b.ON_DOWNGRADE, th4);
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onOpen(@NotNull SQLiteDatabase db4) {
            Intrinsics.checkNotNullParameter(db4, "db");
            if (!this.migrated) {
                try {
                    this.callback.mo22826f(m272709d(db4));
                } catch (Throwable th4) {
                    throw new a(b.ON_OPEN, th4);
                }
            }
            this.opened = true;
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onUpgrade(@NotNull SQLiteDatabase sqLiteDatabase, int oldVersion, int newVersion) {
            Intrinsics.checkNotNullParameter(sqLiteDatabase, "sqLiteDatabase");
            this.migrated = true;
            try {
                this.callback.mo22827g(m272709d(sqLiteDatabase), oldVersion, newVersion);
            } catch (Throwable th4) {
                throw new a(b.ON_UPGRADE, th4);
            }
        }
    }

    /* compiled from: FrameworkSQLiteOpenHelper.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Lz7/d$c;", "g", "()Lz7/d$c;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: z7.d$d */
    public static final class d extends Lambda implements Function0<c> {
        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final c invoke() {
            c cVar;
            if (C86899d.this.name == null || !C86899d.this.useNoBackupDirectory) {
                cVar = new c(C86899d.this.context, C86899d.this.name, new b(null), C86899d.this.callback, C86899d.this.allowDataLossOnRecovery);
            } else {
                cVar = new c(C86899d.this.context, new File(C84908d.m267132a(C86899d.this.context), C86899d.this.name).getAbsolutePath(), new b(null), C86899d.this.callback, C86899d.this.allowDataLossOnRecovery);
            }
            C84906b.m267129f(cVar, C86899d.this.writeAheadLoggingEnabled);
            return cVar;
        }
    }

    @JvmOverloads
    public C86899d(@NotNull Context context, String str, @NotNull InterfaceC84912h.a callback, boolean z14, boolean z15) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.context = context;
        this.name = str;
        this.callback = callback;
        this.useNoBackupDirectory = z14;
        this.allowDataLossOnRecovery = z15;
        this.lazyDelegate = LazyKt__LazyJVMKt.m122956b(new d());
    }

    @Override // p767y7.InterfaceC84912h, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.lazyDelegate.isInitialized()) {
            m272703g().close();
        }
    }

    /* renamed from: g */
    public final c m272703g() {
        return this.lazyDelegate.getValue();
    }

    @Override // p767y7.InterfaceC84912h
    /* renamed from: getDatabaseName, reason: from getter */
    public String getName() {
        return this.name;
    }

    @Override // p767y7.InterfaceC84912h
    @NotNull
    public InterfaceC84911g getWritableDatabase() {
        return m272703g().m272708c(true);
    }

    @Override // p767y7.InterfaceC84912h
    public void setWriteAheadLoggingEnabled(boolean enabled) {
        if (this.lazyDelegate.isInitialized()) {
            C84906b.m267129f(m272703g(), enabled);
        }
        this.writeAheadLoggingEnabled = enabled;
    }
}
