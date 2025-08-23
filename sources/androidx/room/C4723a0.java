package androidx.room;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p767y7.InterfaceC84913i;
import p767y7.InterfaceC84914j;

/* compiled from: RoomSQLiteQuery.kt */
@Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0002\b\b\n\u0002\u0010\u0016\n\u0002\b\u0004\n\u0002\u0010\u0013\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\u0007\n\u0002\u0010\u0015\n\u0002\b\f\b\u0007\u0018\u0000 C2\u00020\u00012\u00020\u0002:\u0001\u0010B\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0003¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0013\u0010\u0006J\u001f\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u0019\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001b\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001e\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\nH\u0016¢\u0006\u0004\b \u0010\u000eR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010%R\u001a\u0010*\u001a\u00020&8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b'\u0010(\u0012\u0004\b)\u0010\u000eR\u001a\u0010/\u001a\u00020+8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b,\u0010-\u0012\u0004\b.\u0010\u000eR\"\u00104\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u0007008\u0006X\u0087\u0004¢\u0006\f\n\u0004\b1\u00102\u0012\u0004\b3\u0010\u000eR\"\u00107\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001d008\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u00105\u0012\u0004\b6\u0010\u000eR\u001a\u0010<\u001a\u0002088\u0002X\u0082\u0004¢\u0006\f\n\u0004\b9\u0010:\u0012\u0004\b;\u0010\u000eR$\u0010?\u001a\u00020\u00032\u0006\u0010=\u001a\u00020\u00038\u0016@RX\u0096\u000e¢\u0006\f\n\u0004\b>\u0010\"\u001a\u0004\b!\u0010$R\u0014\u0010B\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b@\u0010A¨\u0006D"}, m122960d2 = {"Landroidx/room/a0;", "Ly7/j;", "Ly7/i;", "", "capacity", "<init>", "(I)V", "", "query", "initArgCount", "", "e", "(Ljava/lang/String;I)V", "release", "()V", "statement", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ly7/i;)V", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "L", "", "value", "G", "(IJ)V", "", "X", "(ID)V", "i", "(ILjava/lang/String;)V", "", "H", "(I[B)V", "close", "d", "I", "getCapacity", "()I", "Ljava/lang/String;", "", PhoneLaunchActivity.TAG, "[J", "getLongBindings$annotations", "longBindings", "", "g", "[D", "getDoubleBindings$annotations", "doubleBindings", "", "h", "[Ljava/lang/String;", "getStringBindings$annotations", "stringBindings", "[[B", "getBlobBindings$annotations", "blobBindings", "", "j", "[I", "getBindingTypes$annotations", "bindingTypes", "<set-?>", "k", "argCount", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/lang/String;", "sql", "l", "room-runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.room.a0 */
/* loaded from: classes12.dex */
public final class C4723a0 implements InterfaceC84914j, InterfaceC84913i {

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: m */
    @JvmField
    @NotNull
    public static final TreeMap<Integer, C4723a0> f26055m = new TreeMap<>();

    /* renamed from: d, reason: from kotlin metadata */
    public final int capacity;

    /* renamed from: e, reason: from kotlin metadata */
    public volatile String query;

    /* renamed from: f, reason: from kotlin metadata */
    @JvmField
    @NotNull
    public final long[] longBindings;

    /* renamed from: g, reason: from kotlin metadata */
    @JvmField
    @NotNull
    public final double[] doubleBindings;

    /* renamed from: h, reason: from kotlin metadata */
    @JvmField
    @NotNull
    public final String[] stringBindings;

    /* renamed from: i, reason: from kotlin metadata */
    @JvmField
    @NotNull
    public final byte[][] blobBindings;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final int[] bindingTypes;

    /* renamed from: k, reason: from kotlin metadata */
    public int argCount;

    /* compiled from: RoomSQLiteQuery.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\f\u0010\u0003R\u0014\u0010\r\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u000eR\u0014\u0010\u0011\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\u000e¨\u0006\u0013"}, m122960d2 = {"Landroidx/room/a0$a;", "", "<init>", "()V", "", "query", "", "argumentCount", "Landroidx/room/a0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;I)Landroidx/room/a0;", "", "b", "BLOB", "I", "DOUBLE", "LONG", "NULL", "STRING", "room-runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.room.a0$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        /* renamed from: a */
        public final C4723a0 m22657a(@NotNull String query, int argumentCount) {
            Intrinsics.checkNotNullParameter(query, "query");
            TreeMap<Integer, C4723a0> treeMap = C4723a0.f26055m;
            synchronized (treeMap) {
                Map.Entry<Integer, C4723a0> entryCeilingEntry = treeMap.ceilingEntry(Integer.valueOf(argumentCount));
                if (entryCeilingEntry == null) {
                    Unit unit = Unit.f159932a;
                    C4723a0 c4723a0 = new C4723a0(argumentCount, null);
                    c4723a0.m22655e(query, argumentCount);
                    return c4723a0;
                }
                treeMap.remove(entryCeilingEntry.getKey());
                C4723a0 sqliteQuery = entryCeilingEntry.getValue();
                sqliteQuery.m22655e(query, argumentCount);
                Intrinsics.checkNotNullExpressionValue(sqliteQuery, "sqliteQuery");
                return sqliteQuery;
            }
        }

        /* renamed from: b */
        public final void m22658b() {
            TreeMap<Integer, C4723a0> treeMap = C4723a0.f26055m;
            if (treeMap.size() <= 15) {
                return;
            }
            int size = treeMap.size() - 10;
            Iterator<Integer> it = treeMap.descendingKeySet().iterator();
            Intrinsics.checkNotNullExpressionValue(it, "queryPool.descendingKeySet().iterator()");
            while (true) {
                int i14 = size - 1;
                if (size <= 0) {
                    return;
                }
                it.next();
                it.remove();
                size = i14;
            }
        }

        public Companion() {
        }
    }

    public /* synthetic */ C4723a0(int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(i14);
    }

    @JvmStatic
    @NotNull
    /* renamed from: b */
    public static final C4723a0 m22647b(@NotNull String str, int i14) {
        return INSTANCE.m22657a(str, i14);
    }

    @Override // p767y7.InterfaceC84913i
    /* renamed from: G */
    public void mo22648G(int index, long value) {
        this.bindingTypes[index] = 2;
        this.longBindings[index] = value;
    }

    @Override // p767y7.InterfaceC84913i
    /* renamed from: H */
    public void mo22649H(int index, @NotNull byte[] value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.bindingTypes[index] = 5;
        this.blobBindings[index] = value;
    }

    @Override // p767y7.InterfaceC84913i
    /* renamed from: L */
    public void mo22650L(int index) {
        this.bindingTypes[index] = 1;
    }

    @Override // p767y7.InterfaceC84913i
    /* renamed from: X */
    public void mo22651X(int index, double value) {
        this.bindingTypes[index] = 3;
        this.doubleBindings[index] = value;
    }

    @Override // p767y7.InterfaceC84914j
    /* renamed from: a */
    public void mo22652a(@NotNull InterfaceC84913i statement) {
        Intrinsics.checkNotNullParameter(statement, "statement");
        int argCount = getArgCount();
        if (1 > argCount) {
            return;
        }
        int i14 = 1;
        while (true) {
            int i15 = this.bindingTypes[i14];
            if (i15 == 1) {
                statement.mo22650L(i14);
            } else if (i15 == 2) {
                statement.mo22648G(i14, this.longBindings[i14]);
            } else if (i15 == 3) {
                statement.mo22651X(i14, this.doubleBindings[i14]);
            } else if (i15 == 4) {
                String str = this.stringBindings[i14];
                if (str == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                statement.mo22656i(i14, str);
            } else if (i15 == 5) {
                byte[] bArr = this.blobBindings[i14];
                if (bArr == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                statement.mo22649H(i14, bArr);
            }
            if (i14 == argCount) {
                return;
            } else {
                i14++;
            }
        }
    }

    @Override // p767y7.InterfaceC84914j
    @NotNull
    /* renamed from: c */
    public String getQuery() {
        String str = this.query;
        if (str != null) {
            return str;
        }
        throw new IllegalStateException("Required value was null.");
    }

    /* renamed from: d, reason: from getter */
    public int getArgCount() {
        return this.argCount;
    }

    /* renamed from: e */
    public final void m22655e(@NotNull String query, int initArgCount) {
        Intrinsics.checkNotNullParameter(query, "query");
        this.query = query;
        this.argCount = initArgCount;
    }

    @Override // p767y7.InterfaceC84913i
    /* renamed from: i */
    public void mo22656i(int index, @NotNull String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.bindingTypes[index] = 4;
        this.stringBindings[index] = value;
    }

    public final void release() {
        TreeMap<Integer, C4723a0> treeMap = f26055m;
        synchronized (treeMap) {
            treeMap.put(Integer.valueOf(this.capacity), this);
            INSTANCE.m22658b();
            Unit unit = Unit.f159932a;
        }
    }

    public C4723a0(int i14) {
        this.capacity = i14;
        int i15 = i14 + 1;
        this.bindingTypes = new int[i15];
        this.longBindings = new long[i15];
        this.doubleBindings = new double[i15];
        this.stringBindings = new String[i15];
        this.blobBindings = new byte[i15][];
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }
}
