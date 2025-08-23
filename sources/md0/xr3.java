package md0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.C46474g0;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: TripScheduleChangeStatus.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\b¨\u0006\u000e"}, m122960d2 = {"Lmd0/xr3;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "i", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class xr3 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f206294f;

    /* renamed from: g */
    public static final xr3 f206295g = new xr3("FLIGHT_SCHEDULE_CHANGE", 0, "FLIGHT_SCHEDULE_CHANGE");

    /* renamed from: h */
    public static final xr3 f206296h = new xr3("NO_CHANGE", 1, "NO_CHANGE");

    /* renamed from: i */
    public static final xr3 f206297i = new xr3("UNKNOWN__", 2, "UNKNOWN__");

    /* renamed from: j */
    public static final /* synthetic */ xr3[] f206298j;

    /* renamed from: k */
    public static final /* synthetic */ EnumEntries f206299k;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: TripScheduleChangeStatus.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lmd0/xr3$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/xr3;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Lmd0/xr3;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.xr3$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final xr3 m162455a(@NotNull String rawValue) {
            xr3 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<xr3> it = xr3.m162453b().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (Intrinsics.m123810e(next.getRawValue(), rawValue)) {
                    break;
                }
            }
            xr3 xr3Var = next;
            return xr3Var == null ? xr3.f206297i : xr3Var;
        }

        public Companion() {
        }
    }

    static {
        xr3[] xr3VarArrM162452a = m162452a();
        f206298j = xr3VarArrM162452a;
        f206299k = EnumEntriesKt.m123683a(xr3VarArrM162452a);
        INSTANCE = new Companion(null);
        f206294f = new C46474g0("TripScheduleChangeStatus", C41063f.m123530q("FLIGHT_SCHEDULE_CHANGE", "NO_CHANGE"));
    }

    public xr3(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ xr3[] m162452a() {
        return new xr3[]{f206295g, f206296h, f206297i};
    }

    @NotNull
    /* renamed from: b */
    public static EnumEntries<xr3> m162453b() {
        return f206299k;
    }

    public static xr3 valueOf(String str) {
        return (xr3) Enum.valueOf(xr3.class, str);
    }

    public static xr3[] values() {
        return (xr3[]) f206298j.clone();
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
