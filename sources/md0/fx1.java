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
/* compiled from: JourneyExperience.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, m122960d2 = {"Lmd0/fx1;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class fx1 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f191343f;

    /* renamed from: g */
    public static final fx1 f191344g = new fx1("NEW_JOURNEY_PLAYBACK", 0, "NEW_JOURNEY_PLAYBACK");

    /* renamed from: h */
    public static final fx1 f191345h = new fx1("OLD_JOURNEY_PLAYBACK", 1, "OLD_JOURNEY_PLAYBACK");

    /* renamed from: i */
    public static final fx1 f191346i = new fx1("UNKNOWN__", 2, "UNKNOWN__");

    /* renamed from: j */
    public static final /* synthetic */ fx1[] f191347j;

    /* renamed from: k */
    public static final /* synthetic */ EnumEntries f191348k;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: JourneyExperience.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/fx1$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/fx1;", "b", "(Ljava/lang/String;)Lmd0/fx1;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.fx1$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m150213a() {
            return fx1.f191343f;
        }

        @NotNull
        /* renamed from: b */
        public final fx1 m150214b(@NotNull String rawValue) {
            fx1 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<fx1> it = fx1.m150211i().iterator();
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
            fx1 fx1Var = next;
            return fx1Var == null ? fx1.f191346i : fx1Var;
        }

        public Companion() {
        }
    }

    static {
        fx1[] fx1VarArrM150209a = m150209a();
        f191347j = fx1VarArrM150209a;
        f191348k = EnumEntriesKt.m123683a(fx1VarArrM150209a);
        INSTANCE = new Companion(null);
        f191343f = new C46474g0("JourneyExperience", C41063f.m123530q("NEW_JOURNEY_PLAYBACK", "OLD_JOURNEY_PLAYBACK"));
    }

    public fx1(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ fx1[] m150209a() {
        return new fx1[]{f191344g, f191345h, f191346i};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<fx1> m150211i() {
        return f191348k;
    }

    public static fx1 valueOf(String str) {
        return (fx1) Enum.valueOf(fx1.class, str);
    }

    public static fx1[] values() {
        return (fx1[]) f191347j.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
