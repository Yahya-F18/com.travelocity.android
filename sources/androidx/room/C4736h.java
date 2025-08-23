package androidx.room;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import androidx.room.AbstractC4758x;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.File;
import java.io.InputStream;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p613t7.InterfaceC71850a;
import p767y7.InterfaceC84912h;

/* compiled from: DatabaseConfiguration.kt */
@Metadata(m122959d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b'\b\u0016\u0018\u00002\u00020\u0001BÏ\u0001\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0013\u001a\u00020\u0011\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\u0006\u0010\u0016\u001a\u00020\r\u0012\u0006\u0010\u0017\u001a\u00020\r\u0012\u000e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0018\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c\u0012\u000e\u0010 \u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u001e\u0012\b\u0010\"\u001a\u0004\u0018\u00010!\u0012\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00010\n\u0012\f\u0010%\u001a\b\u0012\u0004\u0012\u00020$0\n¢\u0006\u0004\b&\u0010'J\u001f\u0010*\u001a\u00020\r2\u0006\u0010(\u001a\u00020\u00192\u0006\u0010)\u001a\u00020\u0019H\u0016¢\u0006\u0004\b*\u0010+R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b*\u0010,R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u0014\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u001c\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u0014\u0010\u000e\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u0014\u0010\u0010\u001a\u00020\u000f8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u0014\u0010\u0012\u001a\u00020\u00118\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\u0014\u0010\u0013\u001a\u00020\u00118\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b;\u0010:R\u0016\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u0014\u0010\u0016\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b>\u00106R\u0014\u0010\u0017\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b?\u00106R\u001c\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010AR\u0016\u0010\u001b\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bB\u0010.R\u0016\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bC\u0010DR\u001c\u0010 \u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u001e8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bE\u0010FR\u001a\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00010\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bG\u00104R\u001a\u0010%\u001a\b\u0012\u0004\u0012\u00020$0\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bH\u00104R\u0014\u0010J\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bI\u00106¨\u0006K"}, m122960d2 = {"Landroidx/room/h;", "", "Landroid/content/Context;", "context", "", "name", "Ly7/h$c;", "sqliteOpenHelperFactory", "Landroidx/room/x$e;", "migrationContainer", "", "Landroidx/room/x$b;", "callbacks", "", "allowMainThreadQueries", "Landroidx/room/x$d;", "journalMode", "Ljava/util/concurrent/Executor;", "queryExecutor", "transactionExecutor", "Landroid/content/Intent;", "multiInstanceInvalidationServiceIntent", "requireMigration", "allowDestructiveMigrationOnDowngrade", "", "", "migrationNotRequiredFrom", "copyFromAssetPath", "Ljava/io/File;", "copyFromFile", "Ljava/util/concurrent/Callable;", "Ljava/io/InputStream;", "copyFromInputStream", "Landroidx/room/x$f;", "prepackagedDatabaseCallback", "typeConverters", "Lt7/a;", "autoMigrationSpecs", "<init>", "(Landroid/content/Context;Ljava/lang/String;Ly7/h$c;Landroidx/room/x$e;Ljava/util/List;ZLandroidx/room/x$d;Ljava/util/concurrent/Executor;Ljava/util/concurrent/Executor;Landroid/content/Intent;ZZLjava/util/Set;Ljava/lang/String;Ljava/io/File;Ljava/util/concurrent/Callable;Landroidx/room/x$f;Ljava/util/List;Ljava/util/List;)V", "fromVersion", "toVersion", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(II)Z", "Landroid/content/Context;", "b", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ly7/h$c;", "d", "Landroidx/room/x$e;", "e", "Ljava/util/List;", PhoneLaunchActivity.TAG, "Z", "g", "Landroidx/room/x$d;", "h", "Ljava/util/concurrent/Executor;", "i", "j", "Landroid/content/Intent;", "k", "l", "m", "Ljava/util/Set;", "n", "o", "Ljava/io/File;", "p", "Ljava/util/concurrent/Callable;", "q", "r", "s", "multiInstanceInvalidation", "room-runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.room.h */
/* loaded from: classes12.dex */
public class C4736h {

    /* renamed from: a, reason: from kotlin metadata */
    @JvmField
    @NotNull
    public final Context context;

    /* renamed from: b, reason: from kotlin metadata */
    @JvmField
    public final String name;

    /* renamed from: c, reason: from kotlin metadata */
    @JvmField
    @NotNull
    public final InterfaceC84912h.c sqliteOpenHelperFactory;

    /* renamed from: d, reason: from kotlin metadata */
    @JvmField
    @NotNull
    public final AbstractC4758x.e migrationContainer;

    /* renamed from: e, reason: from kotlin metadata */
    @JvmField
    public final List<AbstractC4758x.b> callbacks;

    /* renamed from: f, reason: from kotlin metadata */
    @JvmField
    public final boolean allowMainThreadQueries;

    /* renamed from: g, reason: from kotlin metadata */
    @JvmField
    @NotNull
    public final AbstractC4758x.d journalMode;

    /* renamed from: h, reason: from kotlin metadata */
    @JvmField
    @NotNull
    public final Executor queryExecutor;

    /* renamed from: i, reason: from kotlin metadata */
    @JvmField
    @NotNull
    public final Executor transactionExecutor;

    /* renamed from: j, reason: from kotlin metadata */
    @JvmField
    public final Intent multiInstanceInvalidationServiceIntent;

    /* renamed from: k, reason: from kotlin metadata */
    @JvmField
    public final boolean requireMigration;

    /* renamed from: l, reason: from kotlin metadata */
    @JvmField
    public final boolean allowDestructiveMigrationOnDowngrade;

    /* renamed from: m, reason: from kotlin metadata */
    public final Set<Integer> migrationNotRequiredFrom;

    /* renamed from: n, reason: from kotlin metadata */
    @JvmField
    public final String copyFromAssetPath;

    /* renamed from: o, reason: from kotlin metadata */
    @JvmField
    public final File copyFromFile;

    /* renamed from: p, reason: from kotlin metadata */
    @JvmField
    public final Callable<InputStream> copyFromInputStream;

    /* renamed from: q, reason: from kotlin metadata */
    @JvmField
    @NotNull
    public final List<Object> typeConverters;

    /* renamed from: r, reason: from kotlin metadata */
    @JvmField
    @NotNull
    public final List<InterfaceC71850a> autoMigrationSpecs;

    /* renamed from: s, reason: from kotlin metadata */
    @JvmField
    public final boolean multiInstanceInvalidation;

    /* JADX WARN: Multi-variable type inference failed */
    @SuppressLint({"LambdaLast"})
    public C4736h(@NotNull Context context, String str, @NotNull InterfaceC84912h.c sqliteOpenHelperFactory, @NotNull AbstractC4758x.e migrationContainer, List<? extends AbstractC4758x.b> list, boolean z14, @NotNull AbstractC4758x.d journalMode, @NotNull Executor queryExecutor, @NotNull Executor transactionExecutor, Intent intent, boolean z15, boolean z16, Set<Integer> set, String str2, File file, Callable<InputStream> callable, AbstractC4758x.f fVar, @NotNull List<? extends Object> typeConverters, @NotNull List<? extends InterfaceC71850a> autoMigrationSpecs) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sqliteOpenHelperFactory, "sqliteOpenHelperFactory");
        Intrinsics.checkNotNullParameter(migrationContainer, "migrationContainer");
        Intrinsics.checkNotNullParameter(journalMode, "journalMode");
        Intrinsics.checkNotNullParameter(queryExecutor, "queryExecutor");
        Intrinsics.checkNotNullParameter(transactionExecutor, "transactionExecutor");
        Intrinsics.checkNotNullParameter(typeConverters, "typeConverters");
        Intrinsics.checkNotNullParameter(autoMigrationSpecs, "autoMigrationSpecs");
        this.context = context;
        this.name = str;
        this.sqliteOpenHelperFactory = sqliteOpenHelperFactory;
        this.migrationContainer = migrationContainer;
        this.callbacks = list;
        this.allowMainThreadQueries = z14;
        this.journalMode = journalMode;
        this.queryExecutor = queryExecutor;
        this.transactionExecutor = transactionExecutor;
        this.multiInstanceInvalidationServiceIntent = intent;
        this.requireMigration = z15;
        this.allowDestructiveMigrationOnDowngrade = z16;
        this.migrationNotRequiredFrom = set;
        this.copyFromAssetPath = str2;
        this.copyFromFile = file;
        this.copyFromInputStream = callable;
        this.typeConverters = typeConverters;
        this.autoMigrationSpecs = autoMigrationSpecs;
        this.multiInstanceInvalidation = intent != null;
    }

    /* renamed from: a */
    public boolean m22730a(int fromVersion, int toVersion) {
        Set<Integer> set;
        return (fromVersion <= toVersion || !this.allowDestructiveMigrationOnDowngrade) && this.requireMigration && ((set = this.migrationNotRequiredFrom) == null || !set.contains(Integer.valueOf(fromVersion)));
    }
}
