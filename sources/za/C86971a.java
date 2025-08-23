package za;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p058c9.AbstractC7642i;
import p173d9.C21373a;
import p173d9.InterfaceC21374b;
import p173d9.InterfaceC21376d;
import p173d9.InterfaceC21378f;
import p770ya.C85146p;
import p770ya.InterfaceC85131a;

/* compiled from: JsonDatabaseImpl.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\rB\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\f\u001a\u00020\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\u000e"}, m122960d2 = {"Lza/a;", "Lc9/i;", "Lya/a;", "Ld9/d;", "driver", "<init>", "(Ld9/d;)V", "Lya/p;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lya/p;", "b", "()Lya/p;", "jsonQueries", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "apollo-normalized-cache-sqlite_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: za.a */
/* loaded from: classes12.dex */
public final class C86971a extends AbstractC7642i implements InterfaceC85131a {

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final C85146p jsonQueries;

    /* compiled from: JsonDatabaseImpl.kt */
    @Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJA\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0012\u0010\u000f\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000e0\r\"\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m122960d2 = {"Lza/a$a;", "Ld9/f;", "Ld9/b$b;", "", "<init>", "()V", "Ld9/d;", "driver", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ld9/d;)Ljava/lang/Object;", "", "oldVersion", "newVersion", "", "Ld9/a;", "callbacks", "d", "(Ld9/d;JJ[Ld9/a;)Ljava/lang/Object;", "getVersion", "()J", "version", "apollo-normalized-cache-sqlite_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: za.a$a */
    public static final class a implements InterfaceC21378f<InterfaceC21374b.b<Unit>> {

        /* renamed from: a */
        @NotNull
        public static final a f359258a = new a();

        @Override // p173d9.InterfaceC21378f
        /* renamed from: a */
        public /* bridge */ /* synthetic */ InterfaceC21374b mo62756a(InterfaceC21376d interfaceC21376d) {
            return InterfaceC21374b.b.m62742a(m272967c(interfaceC21376d));
        }

        @Override // p173d9.InterfaceC21378f
        /* renamed from: b */
        public /* bridge */ /* synthetic */ InterfaceC21374b mo62757b(InterfaceC21376d interfaceC21376d, long j14, long j15, C21373a[] c21373aArr) {
            return InterfaceC21374b.b.m62742a(m272968d(interfaceC21376d, j14, j15, c21373aArr));
        }

        @NotNull
        /* renamed from: c */
        public Object m272967c(@NotNull InterfaceC21376d driver) {
            Intrinsics.checkNotNullParameter(driver, "driver");
            InterfaceC21376d.a.m62753a(driver, null, "CREATE TABLE records (\n  _id INTEGER PRIMARY KEY AUTOINCREMENT,\n  key TEXT NOT NULL,\n  record TEXT NOT NULL\n)", 0, null, 8, null);
            InterfaceC21376d.a.m62753a(driver, null, "CREATE INDEX idx_records_key ON records(key)", 0, null, 8, null);
            return InterfaceC21374b.INSTANCE.m62741a();
        }

        @NotNull
        /* renamed from: d */
        public Object m272968d(@NotNull InterfaceC21376d driver, long oldVersion, long newVersion, @NotNull C21373a... callbacks) {
            Intrinsics.checkNotNullParameter(driver, "driver");
            Intrinsics.checkNotNullParameter(callbacks, "callbacks");
            return InterfaceC21374b.INSTANCE.m62741a();
        }

        @Override // p173d9.InterfaceC21378f
        public long getVersion() {
            return 1L;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C86971a(@NotNull InterfaceC21376d driver) {
        super(driver);
        Intrinsics.checkNotNullParameter(driver, "driver");
        this.jsonQueries = new C85146p(driver);
    }

    @Override // p770ya.InterfaceC85131a
    @NotNull
    /* renamed from: b, reason: from getter */
    public C85146p getJsonQueries() {
        return this.jsonQueries;
    }
}
