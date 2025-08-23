package md0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.C46474g0;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: UniversalProfileAccountManagementOptionType.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/xr4;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class xr4 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f206302f;

    /* renamed from: g */
    public static final xr4 f206303g = new xr4("TRAVELER_ARRANGER", 0, "TRAVELER_ARRANGER");

    /* renamed from: h */
    public static final xr4 f206304h = new xr4("UNKNOWN__", 1, "UNKNOWN__");

    /* renamed from: i */
    public static final /* synthetic */ xr4[] f206305i;

    /* renamed from: j */
    public static final /* synthetic */ EnumEntries f206306j;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: UniversalProfileAccountManagementOptionType.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/xr4$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/xr4;", "b", "(Ljava/lang/String;)Lmd0/xr4;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.xr4$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m162460a() {
            return xr4.f206302f;
        }

        @NotNull
        /* renamed from: b */
        public final xr4 m162461b(@NotNull String rawValue) {
            xr4 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<xr4> it = xr4.m162458i().iterator();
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
            xr4 xr4Var = next;
            return xr4Var == null ? xr4.f206304h : xr4Var;
        }

        public Companion() {
        }
    }

    static {
        xr4[] xr4VarArrM162456a = m162456a();
        f206305i = xr4VarArrM162456a;
        f206306j = EnumEntriesKt.m123683a(xr4VarArrM162456a);
        INSTANCE = new Companion(null);
        f206302f = new C46474g0("UniversalProfileAccountManagementOptionType", C41062e.m123518e("TRAVELER_ARRANGER"));
    }

    public xr4(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ xr4[] m162456a() {
        return new xr4[]{f206303g, f206304h};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<xr4> m162458i() {
        return f206306j;
    }

    public static xr4 valueOf(String str) {
        return (xr4) Enum.valueOf(xr4.class, str);
    }

    public static xr4[] values() {
        return (xr4[]) f206305i.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
