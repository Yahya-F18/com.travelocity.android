package p767y7;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SimpleSQLiteQuery.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\u0018\u0000 \u00162\u00020\u0001:\u0001\rB#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0006\u001a\u000e\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bB\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R \u0010\u0006\u001a\u000e\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0015\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0017"}, m122960d2 = {"Ly7/a;", "Ly7/j;", "", "query", "", "", "bindArgs", "<init>", "(Ljava/lang/String;[Ljava/lang/Object;)V", "(Ljava/lang/String;)V", "Ly7/i;", "statement", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ly7/i;)V", "d", "Ljava/lang/String;", "e", "[Ljava/lang/Object;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/lang/String;", "sql", PhoneLaunchActivity.TAG, "sqlite_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: y7.a */
/* loaded from: classes12.dex */
public final class C84905a implements InterfaceC84914j {

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String query;

    /* renamed from: e, reason: from kotlin metadata */
    public final Object[] bindArgs;

    /* compiled from: SimpleSQLiteQuery.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\u0007\u001a\u000e\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ)\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u0001H\u0002¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Ly7/a$a;", "", "<init>", "()V", "Ly7/i;", "statement", "", "bindArgs", "", "b", "(Ly7/i;[Ljava/lang/Object;)V", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "arg", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ly7/i;ILjava/lang/Object;)V", "sqlite_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: y7.a$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final void m267122a(InterfaceC84913i statement, int index, Object arg) {
            if (arg == null) {
                statement.mo22650L(index);
                return;
            }
            if (arg instanceof byte[]) {
                statement.mo22649H(index, (byte[]) arg);
                return;
            }
            if (arg instanceof Float) {
                statement.mo22651X(index, ((Number) arg).floatValue());
                return;
            }
            if (arg instanceof Double) {
                statement.mo22651X(index, ((Number) arg).doubleValue());
                return;
            }
            if (arg instanceof Long) {
                statement.mo22648G(index, ((Number) arg).longValue());
                return;
            }
            if (arg instanceof Integer) {
                statement.mo22648G(index, ((Number) arg).intValue());
                return;
            }
            if (arg instanceof Short) {
                statement.mo22648G(index, ((Number) arg).shortValue());
                return;
            }
            if (arg instanceof Byte) {
                statement.mo22648G(index, ((Number) arg).byteValue());
                return;
            }
            if (arg instanceof String) {
                statement.mo22656i(index, (String) arg);
                return;
            }
            if (arg instanceof Boolean) {
                statement.mo22648G(index, ((Boolean) arg).booleanValue() ? 1L : 0L);
                return;
            }
            throw new IllegalArgumentException("Cannot bind " + arg + " at index " + index + " Supported types: Null, ByteArray, Float, Double, Long, Int, Short, Byte, String");
        }

        @JvmStatic
        /* renamed from: b */
        public final void m267123b(@NotNull InterfaceC84913i statement, Object[] bindArgs) {
            Intrinsics.checkNotNullParameter(statement, "statement");
            if (bindArgs == null) {
                return;
            }
            int length = bindArgs.length;
            int i14 = 0;
            while (i14 < length) {
                Object obj = bindArgs[i14];
                i14++;
                m267122a(statement, i14, obj);
            }
        }

        public Companion() {
        }
    }

    public C84905a(@NotNull String query, Object[] objArr) {
        Intrinsics.checkNotNullParameter(query, "query");
        this.query = query;
        this.bindArgs = objArr;
    }

    @Override // p767y7.InterfaceC84914j
    /* renamed from: a */
    public void mo22652a(@NotNull InterfaceC84913i statement) {
        Intrinsics.checkNotNullParameter(statement, "statement");
        INSTANCE.m267123b(statement, this.bindArgs);
    }

    @Override // p767y7.InterfaceC84914j
    @NotNull
    /* renamed from: c, reason: from getter */
    public String getQuery() {
        return this.query;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C84905a(@NotNull String query) {
        this(query, null);
        Intrinsics.checkNotNullParameter(query, "query");
    }
}
