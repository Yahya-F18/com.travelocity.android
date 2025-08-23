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
/* compiled from: VirtualAgentControlAnalyticEventSubType.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, m122960d2 = {"Lmd0/s05;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "k", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class s05 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f199537f;

    /* renamed from: g */
    public static final s05 f199538g = new s05("BLURRED", 0, "BLURRED");

    /* renamed from: h */
    public static final s05 f199539h = new s05("FOCUSED", 1, "FOCUSED");

    /* renamed from: i */
    public static final s05 f199540i = new s05("INPUTTED", 2, "INPUTTED");

    /* renamed from: j */
    public static final s05 f199541j = new s05("SUCCEEDED", 3, "SUCCEEDED");

    /* renamed from: k */
    public static final s05 f199542k = new s05("UNKNOWN__", 4, "UNKNOWN__");

    /* renamed from: l */
    public static final /* synthetic */ s05[] f199543l;

    /* renamed from: m */
    public static final /* synthetic */ EnumEntries f199544m;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: VirtualAgentControlAnalyticEventSubType.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/s05$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/s05;", "b", "(Ljava/lang/String;)Lmd0/s05;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.s05$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m157069a() {
            return s05.f199537f;
        }

        @NotNull
        /* renamed from: b */
        public final s05 m157070b(@NotNull String rawValue) {
            s05 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<s05> it = s05.m157067i().iterator();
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
            s05 s05Var = next;
            return s05Var == null ? s05.f199542k : s05Var;
        }

        public Companion() {
        }
    }

    static {
        s05[] s05VarArrM157065a = m157065a();
        f199543l = s05VarArrM157065a;
        f199544m = EnumEntriesKt.m123683a(s05VarArrM157065a);
        INSTANCE = new Companion(null);
        f199537f = new C46474g0("VirtualAgentControlAnalyticEventSubType", C41063f.m123530q("BLURRED", "FOCUSED", "INPUTTED", "SUCCEEDED"));
    }

    public s05(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ s05[] m157065a() {
        return new s05[]{f199538g, f199539h, f199540i, f199541j, f199542k};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<s05> m157067i() {
        return f199544m;
    }

    public static s05 valueOf(String str) {
        return (s05) Enum.valueOf(s05.class, str);
    }

    public static s05[] values() {
        return (s05[]) f199543l.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
