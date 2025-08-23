package p204e9;

import android.content.Context;
import android.util.LruCache;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ConditionArgument;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import java.io.IOException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p058c9.AbstractC7636c;
import p058c9.InterfaceC7640g;
import p173d9.C21373a;
import p173d9.InterfaceC21374b;
import p173d9.InterfaceC21375c;
import p173d9.InterfaceC21376d;
import p173d9.InterfaceC21377e;
import p173d9.InterfaceC21378f;
import p767y7.InterfaceC84911g;
import p767y7.InterfaceC84912h;
import p802z7.C86901f;

/* compiled from: AndroidSqliteDriver.kt */
@Metadata(m122959d1 = {"\u0000«\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001G\u0018\u00002\u00020\u0001:\u0002RSB5\b\u0002\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bBe\b\u0017\u0012\u0012\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\f\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0014\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0016\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0018\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u001aJ#\u0010\u001d\u001a\u00020\u000e2\u0012\u0010\u001c\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00120\u001b\"\u00020\u0012H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0015\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u001fH\u0016¢\u0006\u0004\b!\u0010\"J\u0011\u0010#\u001a\u0004\u0018\u00010 H\u0016¢\u0006\u0004\b#\u0010$JJ\u0010,\u001a\b\u0012\u0004\u0012\u00020\b0\u001f2\b\u0010%\u001a\u0004\u0018\u00010\u00062\u0006\u0010&\u001a\u00020\u00122\u0006\u0010'\u001a\u00020\u00062\u0019\u0010+\u001a\u0015\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020\u000e\u0018\u00010(¢\u0006\u0002\b*H\u0016¢\u0006\u0004\b,\u0010-Jp\u00101\u001a\b\u0012\u0004\u0012\u00028\u00000\r\"\u0004\b\u0000\u0010.2\b\u0010%\u001a\u0004\u0018\u00010\u00062\u0006\u0010&\u001a\u00020\u00122\u0018\u00100\u001a\u0014\u0012\u0004\u0012\u00020/\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u001f0(2\u0006\u0010'\u001a\u00020\u00062\u0019\u0010+\u001a\u0015\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020\u000e\u0018\u00010(¢\u0006\u0002\b*H\u0016ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u00020\u000eH\u0016¢\u0006\u0004\b3\u00104Jm\u0010:\u001a\b\u0012\u0004\u0012\u00028\u00000\r\"\u0004\b\u0000\u001052\b\u0010%\u001a\u0004\u0018\u00010\u00062\f\u00108\u001a\b\u0012\u0004\u0012\u000207062\u0019\u0010+\u001a\u0015\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020\u000e\u0018\u00010(¢\u0006\u0002\b*2\u0017\u00109\u001a\u0013\u0012\u0004\u0012\u000207\u0012\u0004\u0012\u00028\u00000(¢\u0006\u0002\b*H\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b:\u0010;R\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010>R\u0016\u0010\t\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010?R\u001a\u0010C\u001a\b\u0012\u0004\u0012\u00020 0@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR\u001b\u0010\u0005\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bD\u0010E\u001a\u0004\bA\u0010FR\u0014\u0010J\u001a\u00020G8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010IR<\u0010Q\u001a*\u0012\u0004\u0012\u00020\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020M0L0Kj\u0014\u0012\u0004\u0012\u00020\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020M0L`N8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010P\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006T"}, m122960d2 = {"Le9/d;", "Ld9/d;", "Ly7/h;", "openHelper", "Ly7/g;", "database", "", "cacheSize", "", "windowSizeBytes", "<init>", "(Ly7/h;Ly7/g;ILjava/lang/Long;)V", "Ld9/f;", "Ld9/b$b;", "", "schema", "Landroid/content/Context;", "context", "", "name", "Ly7/h$c;", "factory", "Ly7/h$a;", "callback", "", "useNoBackupDirectory", "(Ld9/f;Landroid/content/Context;Ljava/lang/String;Ly7/h$c;Ly7/h$a;IZLjava/lang/Long;)V", "", "queryKeys", "G0", "([Ljava/lang/String;)V", "Ld9/b;", "Lc9/g$b;", "u0", "()Ld9/b;", "E", "()Lc9/g$b;", ConditionArgument.JSON_PROPERTY_IDENTIFIER, "sql", "parameters", "Lkotlin/Function1;", "Ld9/e;", "Lkotlin/ExtensionFunctionType;", "binders", "T0", "(Ljava/lang/Integer;Ljava/lang/String;ILkotlin/jvm/functions/Function1;)Ld9/b;", "R", "Ld9/c;", "mapper", PhoneLaunchActivity.TAG, "(Ljava/lang/Integer;Ljava/lang/String;Lkotlin/jvm/functions/Function1;ILkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "close", "()V", "T", "Lkotlin/Function0;", "Le9/e;", "createStatement", "result", "e", "(Ljava/lang/Integer;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "d", "Ly7/h;", "I", "Ljava/lang/Long;", "Ljava/lang/ThreadLocal;", "g", "Ljava/lang/ThreadLocal;", "transactions", "h", "Lkotlin/Lazy;", "()Ly7/g;", "e9/d$h", "i", "Le9/d$h;", "statements", "Ljava/util/LinkedHashMap;", "", "Lc9/c$a;", "Lkotlin/collections/LinkedHashMap;", "j", "Ljava/util/LinkedHashMap;", "listeners", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "b", "sqldelight-android-driver_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: e9.d */
/* loaded from: classes12.dex */
public final class C24337d implements InterfaceC21376d {

    /* renamed from: d, reason: from kotlin metadata */
    public final InterfaceC84912h openHelper;

    /* renamed from: e, reason: from kotlin metadata */
    public final int cacheSize;

    /* renamed from: f, reason: from kotlin metadata */
    public final Long windowSizeBytes;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final ThreadLocal<InterfaceC7640g.b> transactions;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final Lazy database;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final h statements;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final LinkedHashMap<String, Set<AbstractC7636c.a>> listeners;

    /* compiled from: AndroidSqliteDriver.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\b\u0016\u0018\u00002\u00020\u0001B/\u0012\u0012\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002\u0012\u0012\u0010\b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00070\u0006\"\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u0012\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013R \u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u001c\u0010\b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Le9/d$a;", "Ly7/h$a;", "Ld9/f;", "Ld9/b$b;", "", "schema", "", "Ld9/a;", "callbacks", "<init>", "(Ld9/f;[Ld9/a;)V", "Ly7/g;", "db", "d", "(Ly7/g;)V", "", "oldVersion", "newVersion", "g", "(Ly7/g;II)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ld9/f;", "[Ld9/a;", "sqldelight-android-driver_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: e9.d$a */
    public static class a extends InterfaceC84912h.a {

        /* renamed from: c, reason: from kotlin metadata */
        @NotNull
        public final InterfaceC21378f<InterfaceC21374b.b<Unit>> schema;

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public final C21373a[] callbacks;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@NotNull InterfaceC21378f<InterfaceC21374b.b<Unit>> schema, @NotNull C21373a... callbacks) {
            super((int) schema.getVersion());
            Intrinsics.checkNotNullParameter(schema, "schema");
            Intrinsics.checkNotNullParameter(callbacks, "callbacks");
            if (schema.getVersion() <= 2147483647L) {
                this.schema = schema;
                this.callbacks = callbacks;
            } else {
                throw new IllegalStateException(("Schema version is larger than Int.MAX_VALUE: " + schema.getVersion() + '.').toString());
            }
        }

        @Override // p767y7.InterfaceC84912h.a
        /* renamed from: d */
        public void mo22824d(@NotNull InterfaceC84911g db4) {
            Intrinsics.checkNotNullParameter(db4, "db");
            this.schema.mo62756a(new C24337d(null, db4, 1, null, 8, null));
        }

        @Override // p767y7.InterfaceC84912h.a
        /* renamed from: g */
        public void mo22827g(@NotNull InterfaceC84911g db4, int oldVersion, int newVersion) {
            Intrinsics.checkNotNullParameter(db4, "db");
            C21373a[] c21373aArr = this.callbacks;
            this.schema.mo62757b(new C24337d(null, db4, 1, null, 8, null), oldVersion, newVersion, (C21373a[]) Arrays.copyOf(c21373aArr, c21373aArr.length));
        }
    }

    /* compiled from: AndroidSqliteDriver.kt */
    @Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\t\u0010\nR\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u00018\u0014X\u0094\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Le9/d$b;", "Lc9/g$b;", "enclosingTransaction", "<init>", "(Le9/d;Lc9/g$b;)V", "", "successful", "Ld9/b;", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Z)Ld9/b;", "i", "Lc9/g$b;", PhoneLaunchActivity.TAG, "()Lc9/g$b;", "sqldelight-android-driver_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: e9.d$b */
    public final class b extends InterfaceC7640g.b {

        /* renamed from: i, reason: from kotlin metadata */
        public final InterfaceC7640g.b enclosingTransaction;

        public b(InterfaceC7640g.b bVar) {
            this.enclosingTransaction = bVar;
        }

        @Override // p058c9.InterfaceC7640g.b
        @NotNull
        /* renamed from: c */
        public InterfaceC21374b<Unit> mo31738c(boolean successful) {
            if (getEnclosingTransaction() == null) {
                if (successful) {
                    C24337d.this.m71933g().mo22683d0();
                    C24337d.this.m71933g().mo22685h0();
                } else {
                    C24337d.this.m71933g().mo22685h0();
                }
            }
            C24337d.this.transactions.set(getEnclosingTransaction());
            return InterfaceC21374b.b.m62742a(InterfaceC21374b.INSTANCE.m62741a());
        }

        @Override // p058c9.InterfaceC7640g.b
        /* renamed from: f, reason: from getter */
        public InterfaceC7640g.b getEnclosingTransaction() {
            return this.enclosingTransaction;
        }
    }

    /* compiled from: AndroidSqliteDriver.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Ly7/g;", "g", "()Ly7/g;"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: e9.d$c */
    public static final class c extends Lambda implements Function0<InterfaceC84911g> {

        /* renamed from: e */
        public final /* synthetic */ InterfaceC84911g f86473e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(InterfaceC84911g interfaceC84911g) {
            super(0);
            this.f86473e = interfaceC84911g;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final InterfaceC84911g invoke() {
            InterfaceC84911g writableDatabase;
            InterfaceC84912h interfaceC84912h = C24337d.this.openHelper;
            if (interfaceC84912h != null && (writableDatabase = interfaceC84912h.getWritableDatabase()) != null) {
                return writableDatabase;
            }
            InterfaceC84911g interfaceC84911g = this.f86473e;
            Intrinsics.m123812g(interfaceC84911g);
            return interfaceC84911g;
        }
    }

    /* compiled from: AndroidSqliteDriver.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Le9/e;", "g", "()Le9/e;"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: e9.d$d */
    public static final class d extends Lambda implements Function0<InterfaceC24338e> {

        /* renamed from: e */
        public final /* synthetic */ String f86475e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(String str) {
            super(0);
            this.f86475e = str;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final InterfaceC24338e invoke() {
            return new C24335b(C24337d.this.m71933g().mo22674B0(this.f86475e));
        }
    }

    /* compiled from: AndroidSqliteDriver.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Le9/e;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Le9/e;)Ljava/lang/Long;"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: e9.d$e */
    public static final class e extends Lambda implements Function1<InterfaceC24338e, Long> {

        /* renamed from: d */
        public static final e f86476d = new e();

        public e() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Long invoke(@NotNull InterfaceC24338e execute) {
            Intrinsics.checkNotNullParameter(execute, "$this$execute");
            return Long.valueOf(execute.execute());
        }
    }

    /* compiled from: AndroidSqliteDriver.kt */
    @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"R", "Le9/e;", "g", "()Le9/e;"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: e9.d$f */
    public static final class f extends Lambda implements Function0<InterfaceC24338e> {

        /* renamed from: d */
        public final /* synthetic */ String f86477d;

        /* renamed from: e */
        public final /* synthetic */ C24337d f86478e;

        /* renamed from: f */
        public final /* synthetic */ int f86479f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(String str, C24337d c24337d, int i14) {
            super(0);
            this.f86477d = str;
            this.f86478e = c24337d;
            this.f86479f = i14;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final InterfaceC24338e invoke() {
            return new C24336c(this.f86477d, this.f86478e.m71933g(), this.f86479f, this.f86478e.windowSizeBytes);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* compiled from: AndroidSqliteDriver.kt */
    @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"R", "Le9/e;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Le9/e;)Ljava/lang/Object;"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: e9.d$g */
    public static final class g<R> extends Lambda implements Function1<InterfaceC24338e, R> {

        /* renamed from: d */
        public final /* synthetic */ Function1<InterfaceC21375c, InterfaceC21374b<R>> f86480d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public g(Function1<? super InterfaceC21375c, ? extends InterfaceC21374b<R>> function1) {
            super(1);
            this.f86480d = function1;
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final R invoke(@NotNull InterfaceC24338e execute) {
            Intrinsics.checkNotNullParameter(execute, "$this$execute");
            return (R) execute.mo71923b(this.f86480d);
        }
    }

    /* compiled from: AndroidSqliteDriver.kt */
    @Metadata(m122959d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001J1\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u0003H\u0014¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"e9/d$h", "Landroid/util/LruCache;", "", "Le9/e;", "", "evicted", Element.JSON_PROPERTY_KEY, "oldValue", "newValue", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(ZILe9/e;Le9/e;)V", "sqldelight-android-driver_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: e9.d$h */
    public static final class h extends LruCache<Integer, InterfaceC24338e> {
        public h(int i14) {
            super(i14);
        }

        /* renamed from: a */
        public void m71939a(boolean evicted, int key, @NotNull InterfaceC24338e oldValue, InterfaceC24338e newValue) {
            Intrinsics.checkNotNullParameter(oldValue, "oldValue");
            if (evicted) {
                oldValue.close();
            }
        }

        @Override // android.util.LruCache
        public /* bridge */ /* synthetic */ void entryRemoved(boolean z14, Integer num, InterfaceC24338e interfaceC24338e, InterfaceC24338e interfaceC24338e2) {
            m71939a(z14, num.intValue(), interfaceC24338e, interfaceC24338e2);
        }
    }

    public C24337d(InterfaceC84912h interfaceC84912h, InterfaceC84911g interfaceC84911g, int i14, Long l14) {
        this.openHelper = interfaceC84912h;
        this.cacheSize = i14;
        this.windowSizeBytes = l14;
        if (!((interfaceC84912h != null) ^ (interfaceC84911g != null))) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        this.transactions = new ThreadLocal<>();
        this.database = LazyKt__LazyJVMKt.m122956b(new c(interfaceC84911g));
        this.statements = new h(i14);
        this.listeners = new LinkedHashMap<>();
    }

    @Override // p173d9.InterfaceC21376d
    /* renamed from: E */
    public InterfaceC7640g.b mo62748E() {
        return this.transactions.get();
    }

    @Override // p173d9.InterfaceC21376d
    /* renamed from: F */
    public /* bridge */ /* synthetic */ InterfaceC21374b mo62749F(Integer num, String str, Function1 function1, int i14, Function1 function12) {
        return InterfaceC21374b.b.m62742a(m71932f(num, str, function1, i14, function12));
    }

    @Override // p173d9.InterfaceC21376d
    /* renamed from: G0 */
    public void mo62750G0(@NotNull String... queryKeys) {
        Intrinsics.checkNotNullParameter(queryKeys, "queryKeys");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        synchronized (this.listeners) {
            try {
                for (String str : queryKeys) {
                    Set<AbstractC7636c.a> set = this.listeners.get(str);
                    if (set != null) {
                        linkedHashSet.addAll(set);
                    }
                }
                Unit unit = Unit.f159932a;
            } catch (Throwable th4) {
                throw th4;
            }
        }
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            ((AbstractC7636c.a) it.next()).m31731a();
        }
    }

    @Override // p173d9.InterfaceC21376d
    @NotNull
    /* renamed from: T0 */
    public InterfaceC21374b<Long> mo62751T0(Integer identifier, @NotNull String sql, int parameters, Function1<? super InterfaceC21377e, Unit> binders) {
        Intrinsics.checkNotNullParameter(sql, "sql");
        return InterfaceC21374b.b.m62742a(m71931e(identifier, new d(sql), binders, e.f86476d));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        Unit unit;
        this.statements.evictAll();
        InterfaceC84912h interfaceC84912h = this.openHelper;
        if (interfaceC84912h != null) {
            interfaceC84912h.close();
            unit = Unit.f159932a;
        } else {
            unit = null;
        }
        if (unit == null) {
            m71933g().close();
        }
    }

    /* renamed from: e */
    public final <T> Object m71931e(Integer identifier, Function0<? extends InterfaceC24338e> createStatement, Function1<? super InterfaceC21377e, Unit> binders, Function1<? super InterfaceC24338e, ? extends T> result) {
        InterfaceC24338e interfaceC24338eRemove = identifier != null ? this.statements.remove(identifier) : null;
        if (interfaceC24338eRemove == null) {
            interfaceC24338eRemove = createStatement.invoke();
        }
        if (binders != null) {
            try {
                binders.invoke(interfaceC24338eRemove);
            } catch (Throwable th4) {
                if (identifier != null) {
                    InterfaceC24338e interfaceC24338ePut = this.statements.put(identifier, interfaceC24338eRemove);
                    if (interfaceC24338ePut != null) {
                        interfaceC24338ePut.close();
                    }
                } else {
                    interfaceC24338eRemove.close();
                }
                throw th4;
            }
        }
        Object objM62743b = InterfaceC21374b.b.m62743b(result.invoke(interfaceC24338eRemove));
        if (identifier == null) {
            interfaceC24338eRemove.close();
            return objM62743b;
        }
        InterfaceC24338e interfaceC24338ePut2 = this.statements.put(identifier, interfaceC24338eRemove);
        if (interfaceC24338ePut2 != null) {
            interfaceC24338ePut2.close();
        }
        return objM62743b;
    }

    @NotNull
    /* renamed from: f */
    public <R> Object m71932f(Integer identifier, @NotNull String sql, @NotNull Function1<? super InterfaceC21375c, ? extends InterfaceC21374b<R>> mapper, int parameters, Function1<? super InterfaceC21377e, Unit> binders) {
        Intrinsics.checkNotNullParameter(sql, "sql");
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        return m71931e(identifier, new f(sql, this, parameters), binders, new g(mapper));
    }

    /* renamed from: g */
    public final InterfaceC84911g m71933g() {
        return (InterfaceC84911g) this.database.getValue();
    }

    @Override // p173d9.InterfaceC21376d
    @NotNull
    /* renamed from: u0 */
    public InterfaceC21374b<InterfaceC7640g.b> mo62752u0() {
        InterfaceC7640g.b bVar = this.transactions.get();
        b bVar2 = new b(bVar);
        this.transactions.set(bVar2);
        if (bVar == null) {
            m71933g().mo22688t();
        }
        return InterfaceC21374b.b.m62742a(InterfaceC21374b.b.m62743b(bVar2));
    }

    public /* synthetic */ C24337d(InterfaceC84912h interfaceC84912h, InterfaceC84911g interfaceC84911g, int i14, Long l14, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this((i15 & 1) != 0 ? null : interfaceC84912h, (i15 & 2) != 0 ? null : interfaceC84911g, i14, (i15 & 8) != 0 ? null : l14);
    }

    public /* synthetic */ C24337d(InterfaceC21378f interfaceC21378f, Context context, String str, InterfaceC84912h.c cVar, InterfaceC84912h.a aVar, int i14, boolean z14, Long l14, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC21378f, context, (i15 & 4) != 0 ? null : str, (i15 & 8) != 0 ? new C86901f() : cVar, (i15 & 16) != 0 ? new a(interfaceC21378f, new C21373a[0]) : aVar, (i15 & 32) != 0 ? 20 : i14, (i15 & 64) != 0 ? false : z14, (i15 & 128) != 0 ? null : l14);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public C24337d(@NotNull InterfaceC21378f<InterfaceC21374b.b<Unit>> schema, @NotNull Context context, String str, @NotNull InterfaceC84912h.c factory, @NotNull InterfaceC84912h.a callback, int i14, boolean z14, Long l14) {
        this(factory.mo22714a(InterfaceC84912h.b.INSTANCE.m267144a(context).m267141c(callback).m267142d(str).m267143e(z14).m267140b()), null, i14, l14);
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(factory, "factory");
        Intrinsics.checkNotNullParameter(callback, "callback");
    }
}
