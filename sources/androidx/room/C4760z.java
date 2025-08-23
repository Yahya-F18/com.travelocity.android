package androidx.room;

import android.database.Cursor;
import android.database.SQLException;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.p385io.CloseableKt;
import org.jetbrains.annotations.NotNull;
import p613t7.AbstractC71851b;
import p767y7.C84905a;
import p767y7.InterfaceC84911g;
import p767y7.InterfaceC84912h;

/* compiled from: RoomOpenHelper.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000f\b\u0017\u0018\u0000 \u00142\u00020\u0001:\u0003\u001f\u000e\u001bB'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0010\u0010\u000fJ'\u0010\u0014\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J'\u0010\u0016\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0016\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0017\u0010\u000fJ\u0017\u0010\u0018\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0018\u0010\u000fJ\u0017\u0010\u0019\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0019\u0010\u000fJ\u0017\u0010\u001a\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001a\u0010\u000fR\u0018\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u001dR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u001eR\u0014\u0010\b\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u001e¨\u0006 "}, m122960d2 = {"Landroidx/room/z;", "Ly7/h$a;", "Landroidx/room/h;", "configuration", "Landroidx/room/z$b;", "delegate", "", "identityHash", "legacyHash", "<init>", "(Landroidx/room/h;Landroidx/room/z$b;Ljava/lang/String;Ljava/lang/String;)V", "Ly7/g;", "db", "", "b", "(Ly7/g;)V", "d", "", "oldVersion", "newVersion", "g", "(Ly7/g;II)V", "e", PhoneLaunchActivity.TAG, "h", "j", "i", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Landroidx/room/h;", "Landroidx/room/z$b;", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "room-runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.room.z */
/* loaded from: classes12.dex */
public class C4760z extends InterfaceC84912h.a {

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: c, reason: from kotlin metadata */
    public C4736h configuration;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final b delegate;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final String identityHash;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final String legacyHash;

    /* compiled from: RoomOpenHelper.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\t\u0010\b¨\u0006\n"}, m122960d2 = {"Landroidx/room/z$a;", "", "<init>", "()V", "Ly7/g;", "db", "", "b", "(Ly7/g;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "room-runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: androidx.room.z$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final boolean m22831a(@NotNull InterfaceC84911g db4) {
            Intrinsics.checkNotNullParameter(db4, "db");
            Cursor cursorMo22677M0 = db4.mo22677M0("SELECT count(*) FROM sqlite_master WHERE name != 'android_metadata'");
            try {
                boolean z14 = false;
                if (cursorMo22677M0.moveToFirst()) {
                    if (cursorMo22677M0.getInt(0) == 0) {
                        z14 = true;
                    }
                }
                CloseableKt.m123703a(cursorMo22677M0, null);
                return z14;
            } finally {
            }
        }

        /* renamed from: b */
        public final boolean m22832b(@NotNull InterfaceC84911g db4) {
            Intrinsics.checkNotNullParameter(db4, "db");
            Cursor cursorMo22677M0 = db4.mo22677M0("SELECT 1 FROM sqlite_master WHERE type = 'table' AND name='room_master_table'");
            try {
                boolean z14 = false;
                if (cursorMo22677M0.moveToFirst()) {
                    if (cursorMo22677M0.getInt(0) != 0) {
                        z14 = true;
                    }
                }
                CloseableKt.m123703a(cursorMo22677M0, null);
                return z14;
            } finally {
            }
        }

        public Companion() {
        }
    }

    /* compiled from: RoomOpenHelper.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b'\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\u000b\u0010\nJ\u0017\u0010\f\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\f\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\r\u0010\nJ\u0017\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0015¢\u0006\u0004\b\u000e\u0010\nJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0012\u0010\nJ\u0017\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0013\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Landroidx/room/z$b;", "", "", "version", "<init>", "(I)V", "Ly7/g;", "db", "", "dropAllTables", "(Ly7/g;)V", "createAllTables", "onOpen", "onCreate", "validateMigration", "Landroidx/room/z$c;", "onValidateSchema", "(Ly7/g;)Landroidx/room/z$c;", "onPreMigrate", "onPostMigrate", "I", "room-runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.room.z$b */
    public static abstract class b {

        @JvmField
        public final int version;

        public b(int i14) {
            this.version = i14;
        }

        public abstract void createAllTables(@NotNull InterfaceC84911g db4);

        public abstract void dropAllTables(@NotNull InterfaceC84911g db4);

        public abstract void onCreate(@NotNull InterfaceC84911g db4);

        public abstract void onOpen(@NotNull InterfaceC84911g db4);

        public void onPostMigrate(@NotNull InterfaceC84911g db4) {
            Intrinsics.checkNotNullParameter(db4, "db");
        }

        public void onPreMigrate(@NotNull InterfaceC84911g db4) {
            Intrinsics.checkNotNullParameter(db4, "db");
        }

        @NotNull
        public c onValidateSchema(@NotNull InterfaceC84911g db4) {
            Intrinsics.checkNotNullParameter(db4, "db");
            validateMigration(db4);
            return new c(true, null);
        }

        @Deprecated
        public void validateMigration(@NotNull InterfaceC84911g db4) {
            Intrinsics.checkNotNullParameter(db4, "db");
            throw new UnsupportedOperationException("validateMigration is deprecated");
        }
    }

    /* compiled from: RoomOpenHelper.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0017\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Landroidx/room/z$c;", "", "", "isValid", "", "expectedFoundMsg", "<init>", "(ZLjava/lang/String;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Z", "b", "Ljava/lang/String;", "room-runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.room.z$c */
    public static class c {

        /* renamed from: a, reason: from kotlin metadata */
        @JvmField
        public final boolean isValid;

        /* renamed from: b, reason: from kotlin metadata */
        @JvmField
        public final String expectedFoundMsg;

        public c(boolean z14, String str) {
            this.isValid = z14;
            this.expectedFoundMsg = str;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4760z(@NotNull C4736h configuration, @NotNull b delegate, @NotNull String identityHash, @NotNull String legacyHash) {
        super(delegate.version);
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        Intrinsics.checkNotNullParameter(identityHash, "identityHash");
        Intrinsics.checkNotNullParameter(legacyHash, "legacyHash");
        this.configuration = configuration;
        this.delegate = delegate;
        this.identityHash = identityHash;
        this.legacyHash = legacyHash;
    }

    @Override // p767y7.InterfaceC84912h.a
    /* renamed from: b */
    public void mo22823b(@NotNull InterfaceC84911g db4) {
        Intrinsics.checkNotNullParameter(db4, "db");
        super.mo22823b(db4);
    }

    @Override // p767y7.InterfaceC84912h.a
    /* renamed from: d */
    public void mo22824d(@NotNull InterfaceC84911g db4) throws SQLException {
        Intrinsics.checkNotNullParameter(db4, "db");
        boolean zM22831a = INSTANCE.m22831a(db4);
        this.delegate.createAllTables(db4);
        if (!zM22831a) {
            c cVarOnValidateSchema = this.delegate.onValidateSchema(db4);
            if (!cVarOnValidateSchema.isValid) {
                throw new IllegalStateException("Pre-packaged database has an invalid schema: " + cVarOnValidateSchema.expectedFoundMsg);
            }
        }
        m22830j(db4);
        this.delegate.onCreate(db4);
    }

    @Override // p767y7.InterfaceC84912h.a
    /* renamed from: e */
    public void mo22825e(@NotNull InterfaceC84911g db4, int oldVersion, int newVersion) throws SQLException {
        Intrinsics.checkNotNullParameter(db4, "db");
        mo22827g(db4, oldVersion, newVersion);
    }

    @Override // p767y7.InterfaceC84912h.a
    /* renamed from: f */
    public void mo22826f(@NotNull InterfaceC84911g db4) throws SQLException {
        Intrinsics.checkNotNullParameter(db4, "db");
        super.mo22826f(db4);
        m22828h(db4);
        this.delegate.onOpen(db4);
        this.configuration = null;
    }

    @Override // p767y7.InterfaceC84912h.a
    /* renamed from: g */
    public void mo22827g(@NotNull InterfaceC84911g db4, int oldVersion, int newVersion) throws SQLException {
        List<AbstractC71851b> listM22817d;
        Intrinsics.checkNotNullParameter(db4, "db");
        C4736h c4736h = this.configuration;
        if (c4736h == null || (listM22817d = c4736h.migrationContainer.m22817d(oldVersion, newVersion)) == null) {
            C4736h c4736h2 = this.configuration;
            if (c4736h2 != null && !c4736h2.m22730a(oldVersion, newVersion)) {
                this.delegate.dropAllTables(db4);
                this.delegate.createAllTables(db4);
                return;
            }
            throw new IllegalStateException("A migration from " + oldVersion + " to " + newVersion + " was required but not found. Please provide the necessary Migration path via RoomDatabase.Builder.addMigration(Migration ...) or allow for destructive migrations via one of the RoomDatabase.Builder.fallbackToDestructiveMigration* methods.");
        }
        this.delegate.onPreMigrate(db4);
        Iterator<T> it = listM22817d.iterator();
        while (it.hasNext()) {
            ((AbstractC71851b) it.next()).migrate(db4);
        }
        c cVarOnValidateSchema = this.delegate.onValidateSchema(db4);
        if (cVarOnValidateSchema.isValid) {
            this.delegate.onPostMigrate(db4);
            m22830j(db4);
        } else {
            throw new IllegalStateException("Migration didn't properly handle: " + cVarOnValidateSchema.expectedFoundMsg);
        }
    }

    /* renamed from: h */
    public final void m22828h(InterfaceC84911g db4) throws SQLException {
        if (!INSTANCE.m22832b(db4)) {
            c cVarOnValidateSchema = this.delegate.onValidateSchema(db4);
            if (cVarOnValidateSchema.isValid) {
                this.delegate.onPostMigrate(db4);
                m22830j(db4);
                return;
            } else {
                throw new IllegalStateException("Pre-packaged database has an invalid schema: " + cVarOnValidateSchema.expectedFoundMsg);
            }
        }
        Cursor cursorMo22675C = db4.mo22675C(new C84905a("SELECT identity_hash FROM room_master_table WHERE id = 42 LIMIT 1"));
        try {
            String string = cursorMo22675C.moveToFirst() ? cursorMo22675C.getString(0) : null;
            CloseableKt.m123703a(cursorMo22675C, null);
            if (Intrinsics.m123810e(this.identityHash, string) || Intrinsics.m123810e(this.legacyHash, string)) {
                return;
            }
            throw new IllegalStateException("Room cannot verify the data integrity. Looks like you've changed schema but forgot to update the version number. You can simply fix this by increasing the version number. Expected identity hash: " + this.identityHash + ", found: " + string);
        } catch (Throwable th4) {
            try {
                throw th4;
            } catch (Throwable th5) {
                CloseableKt.m123703a(cursorMo22675C, th4);
                throw th5;
            }
        }
    }

    /* renamed from: i */
    public final void m22829i(InterfaceC84911g db4) throws SQLException {
        db4.mo22679R("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
    }

    /* renamed from: j */
    public final void m22830j(InterfaceC84911g db4) throws SQLException {
        m22829i(db4);
        db4.mo22679R(C4759y.m22822a(this.identityHash));
    }
}
