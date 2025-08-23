package p204e9;

import android.database.Cursor;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.p385io.CloseableKt;
import org.jetbrains.annotations.NotNull;
import p173d9.InterfaceC21374b;
import p173d9.InterfaceC21375c;
import p767y7.InterfaceC84911g;
import p767y7.InterfaceC84913i;
import p767y7.InterfaceC84914j;

/* compiled from: AndroidSqliteDriver.kt */
@Metadata(m122959d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010!\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B)\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00072\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J/\u0010\u001a\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00152\u0018\u0010\u0019\u001a\u0014\u0012\u0004\u0012\u00020\u0017\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00180\u0016H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0003H\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\"\u0010#R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u0010$\u001a\u0004\b%\u0010!R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u001a\u0010\b\u001a\u00020\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b&\u0010*R\u0016\u0010\n\u001a\u0004\u0018\u00010\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R(\u00100\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u00160-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/¨\u00061"}, m122960d2 = {"Le9/c;", "Ly7/j;", "Le9/e;", "", "sql", "Ly7/g;", "database", "", "argCount", "", "windowSizeBytes", "<init>", "(Ljava/lang/String;Ly7/g;ILjava/lang/Long;)V", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "string", "", "i", "(ILjava/lang/String;)V", "", "d", "()Ljava/lang/Void;", "R", "Lkotlin/Function1;", "Ld9/c;", "Ld9/b;", "mapper", "b", "(Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "Ly7/i;", "statement", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ly7/i;)V", "toString", "()Ljava/lang/String;", "close", "()V", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "e", "Ly7/g;", PhoneLaunchActivity.TAG, "I", "()I", "g", "Ljava/lang/Long;", "", "h", "Ljava/util/List;", "binds", "sqldelight-android-driver_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: e9.c */
/* loaded from: classes12.dex */
public final class C24336c implements InterfaceC84914j, InterfaceC24338e {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String sql;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC84911g database;

    /* renamed from: f, reason: from kotlin metadata */
    public final int argCount;

    /* renamed from: g, reason: from kotlin metadata */
    public final Long windowSizeBytes;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final List<Function1<InterfaceC84913i, Unit>> binds;

    /* compiled from: AndroidSqliteDriver.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Ly7/i;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ly7/i;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: e9.c$a */
    public static final class a extends Lambda implements Function1<InterfaceC84913i, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f86459d;

        /* renamed from: e */
        public final /* synthetic */ int f86460e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, int i14) {
            super(1);
            this.f86459d = str;
            this.f86460e = i14;
        }

        /* renamed from: a */
        public final void m71926a(@NotNull InterfaceC84913i it) {
            Intrinsics.checkNotNullParameter(it, "it");
            String str = this.f86459d;
            int i14 = this.f86460e + 1;
            if (str == null) {
                it.mo22650L(i14);
            } else {
                it.mo22656i(i14, str);
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC84913i interfaceC84913i) {
            m71926a(interfaceC84913i);
            return Unit.f159932a;
        }
    }

    public C24336c(@NotNull String sql, @NotNull InterfaceC84911g database, int i14, Long l14) {
        Intrinsics.checkNotNullParameter(sql, "sql");
        Intrinsics.checkNotNullParameter(database, "database");
        this.sql = sql;
        this.database = database;
        this.argCount = i14;
        this.windowSizeBytes = l14;
        int argCount = getArgCount();
        ArrayList arrayList = new ArrayList(argCount);
        for (int i15 = 0; i15 < argCount; i15++) {
            arrayList.add(null);
        }
        this.binds = arrayList;
    }

    @Override // p767y7.InterfaceC84914j
    /* renamed from: a */
    public void mo22652a(@NotNull InterfaceC84913i statement) {
        Intrinsics.checkNotNullParameter(statement, "statement");
        for (Function1<InterfaceC84913i, Unit> function1 : this.binds) {
            Intrinsics.m123812g(function1);
            function1.invoke(statement);
        }
    }

    @Override // p204e9.InterfaceC24338e
    /* renamed from: b */
    public <R> R mo71923b(@NotNull Function1<? super InterfaceC21375c, ? extends InterfaceC21374b<R>> mapper) {
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        Cursor cursorMo22675C = this.database.mo22675C(this);
        try {
            R value = mapper.invoke(new C24334a(cursorMo22675C, this.windowSizeBytes)).getValue();
            CloseableKt.m123703a(cursorMo22675C, null);
            return value;
        } finally {
        }
    }

    @Override // p767y7.InterfaceC84914j
    @NotNull
    /* renamed from: c, reason: from getter */
    public String getSql() {
        return this.sql;
    }

    @NotNull
    /* renamed from: d */
    public Void m71924d() {
        throw new UnsupportedOperationException();
    }

    /* renamed from: e, reason: from getter */
    public int getArgCount() {
        return this.argCount;
    }

    @Override // p204e9.InterfaceC24338e
    public /* bridge */ /* synthetic */ long execute() {
        return ((Number) m71924d()).longValue();
    }

    @Override // p173d9.InterfaceC21377e
    /* renamed from: i */
    public void mo62755i(int index, String string) {
        this.binds.set(index, new a(string, index));
    }

    @NotNull
    public String toString() {
        return getSql();
    }

    @Override // p204e9.InterfaceC24338e
    public void close() {
    }
}
