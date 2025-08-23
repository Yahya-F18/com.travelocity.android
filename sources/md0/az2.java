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
/* compiled from: ProductVideoActionType.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0010\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\bj\u0002\b\u0011¨\u0006\u0012"}, m122960d2 = {"Lmd0/az2;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "k", "m", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class az2 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f188199f;

    /* renamed from: g */
    public static final az2 f188200g = new az2("ENTER_FULLSCREEN", 0, "ENTER_FULLSCREEN");

    /* renamed from: h */
    public static final az2 f188201h = new az2("EXIT_FULLSCREEN", 1, "EXIT_FULLSCREEN");

    /* renamed from: i */
    public static final az2 f188202i = new az2("MUTE", 2, "MUTE");

    /* renamed from: j */
    public static final az2 f188203j = new az2("PAUSE", 3, "PAUSE");

    /* renamed from: k */
    public static final az2 f188204k = new az2("PLAY", 4, "PLAY");

    /* renamed from: l */
    public static final az2 f188205l = new az2("UNMUTE", 5, "UNMUTE");

    /* renamed from: m */
    public static final az2 f188206m = new az2("UNKNOWN__", 6, "UNKNOWN__");

    /* renamed from: n */
    public static final /* synthetic */ az2[] f188207n;

    /* renamed from: o */
    public static final /* synthetic */ EnumEntries f188208o;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: ProductVideoActionType.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/az2$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/az2;", "b", "(Ljava/lang/String;)Lmd0/az2;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.az2$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m147524a() {
            return az2.f188199f;
        }

        @NotNull
        /* renamed from: b */
        public final az2 m147525b(@NotNull String rawValue) {
            az2 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<az2> it = az2.m147522i().iterator();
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
            az2 az2Var = next;
            return az2Var == null ? az2.f188206m : az2Var;
        }

        public Companion() {
        }
    }

    static {
        az2[] az2VarArrM147520a = m147520a();
        f188207n = az2VarArrM147520a;
        f188208o = EnumEntriesKt.m123683a(az2VarArrM147520a);
        INSTANCE = new Companion(null);
        f188199f = new C46474g0("ProductVideoActionType", C41063f.m123530q("ENTER_FULLSCREEN", "EXIT_FULLSCREEN", "MUTE", "PAUSE", "PLAY", "UNMUTE"));
    }

    public az2(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ az2[] m147520a() {
        return new az2[]{f188200g, f188201h, f188202i, f188203j, f188204k, f188205l, f188206m};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<az2> m147522i() {
        return f188208o;
    }

    public static az2 valueOf(String str) {
        return (az2) Enum.valueOf(az2.class, str);
    }

    public static az2[] values() {
        return (az2[]) f188207n.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
