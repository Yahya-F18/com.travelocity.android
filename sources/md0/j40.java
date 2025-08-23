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
/* compiled from: ContactUsOptionType.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\b¨\u0006\u0011"}, m122960d2 = {"Lmd0/j40;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "k", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class j40 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f193412f;

    /* renamed from: g */
    public static final j40 f193413g = new j40("CALL_BACK_WITH_AGENT", 0, "CALL_BACK_WITH_AGENT");

    /* renamed from: h */
    public static final j40 f193414h = new j40("CALL_TO_AGENT", 1, "CALL_TO_AGENT");

    /* renamed from: i */
    public static final j40 f193415i = new j40("CHAT_BACK_WITH_AGENT", 2, "CHAT_BACK_WITH_AGENT");

    /* renamed from: j */
    public static final j40 f193416j = new j40("CHAT_WITH_AGENT", 3, "CHAT_WITH_AGENT");

    /* renamed from: k */
    public static final j40 f193417k = new j40("SEND_EMAIL_AGENT", 4, "SEND_EMAIL_AGENT");

    /* renamed from: l */
    public static final j40 f193418l = new j40("UNKNOWN__", 5, "UNKNOWN__");

    /* renamed from: m */
    public static final /* synthetic */ j40[] f193419m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f193420n;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: ContactUsOptionType.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/j40$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/j40;", "b", "(Ljava/lang/String;)Lmd0/j40;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.j40$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m151956a() {
            return j40.f193412f;
        }

        @NotNull
        /* renamed from: b */
        public final j40 m151957b(@NotNull String rawValue) {
            j40 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<j40> it = j40.m151954i().iterator();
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
            j40 j40Var = next;
            return j40Var == null ? j40.f193418l : j40Var;
        }

        public Companion() {
        }
    }

    static {
        j40[] j40VarArrM151952a = m151952a();
        f193419m = j40VarArrM151952a;
        f193420n = EnumEntriesKt.m123683a(j40VarArrM151952a);
        INSTANCE = new Companion(null);
        f193412f = new C46474g0("ContactUsOptionType", C41063f.m123530q("CALL_BACK_WITH_AGENT", "CALL_TO_AGENT", "CHAT_BACK_WITH_AGENT", "CHAT_WITH_AGENT", "SEND_EMAIL_AGENT"));
    }

    public j40(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ j40[] m151952a() {
        return new j40[]{f193413g, f193414h, f193415i, f193416j, f193417k, f193418l};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<j40> m151954i() {
        return f193420n;
    }

    public static j40 valueOf(String str) {
        return (j40) Enum.valueOf(j40.class, str);
    }

    public static j40[] values() {
        return (j40[]) f193419m.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
