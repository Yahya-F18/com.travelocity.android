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
/* compiled from: UniversalProfileMoreDetailsOptionType.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, m122960d2 = {"Lmd0/dx4;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "k", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class dx4 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f190088f;

    /* renamed from: g */
    public static final dx4 f190089g = new dx4("AIRPORT_SECURITY", 0, "AIRPORT_SECURITY");

    /* renamed from: h */
    public static final dx4 f190090h = new dx4("FLIGHT_PREFERENCES", 1, "FLIGHT_PREFERENCES");

    /* renamed from: i */
    public static final dx4 f190091i = new dx4("REWARD_PROGRAM", 2, "REWARD_PROGRAM");

    /* renamed from: j */
    public static final dx4 f190092j = new dx4("TRAVELER_DOCUMENTS", 3, "TRAVELER_DOCUMENTS");

    /* renamed from: k */
    public static final dx4 f190093k = new dx4("UNKNOWN__", 4, "UNKNOWN__");

    /* renamed from: l */
    public static final /* synthetic */ dx4[] f190094l;

    /* renamed from: m */
    public static final /* synthetic */ EnumEntries f190095m;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: UniversalProfileMoreDetailsOptionType.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/dx4$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/dx4;", "b", "(Ljava/lang/String;)Lmd0/dx4;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.dx4$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m149118a() {
            return dx4.f190088f;
        }

        @NotNull
        /* renamed from: b */
        public final dx4 m149119b(@NotNull String rawValue) {
            dx4 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<dx4> it = dx4.m149116i().iterator();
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
            dx4 dx4Var = next;
            return dx4Var == null ? dx4.f190093k : dx4Var;
        }

        public Companion() {
        }
    }

    static {
        dx4[] dx4VarArrM149114a = m149114a();
        f190094l = dx4VarArrM149114a;
        f190095m = EnumEntriesKt.m123683a(dx4VarArrM149114a);
        INSTANCE = new Companion(null);
        f190088f = new C46474g0("UniversalProfileMoreDetailsOptionType", C41063f.m123530q("AIRPORT_SECURITY", "FLIGHT_PREFERENCES", "REWARD_PROGRAM", "TRAVELER_DOCUMENTS"));
    }

    public dx4(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ dx4[] m149114a() {
        return new dx4[]{f190089g, f190090h, f190091i, f190092j, f190093k};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<dx4> m149116i() {
        return f190095m;
    }

    public static dx4 valueOf(String str) {
        return (dx4) Enum.valueOf(dx4.class, str);
    }

    public static dx4[] values() {
        return (dx4[]) f190094l.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
