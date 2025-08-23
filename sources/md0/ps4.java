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
/* compiled from: UniversalProfileAnalyticsEventSubType.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, m122960d2 = {"Lmd0/ps4;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "k", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class ps4 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f197916f;

    /* renamed from: g */
    public static final ps4 f197917g = new ps4("BLURRED", 0, "BLURRED");

    /* renamed from: h */
    public static final ps4 f197918h = new ps4("FOCUSED", 1, "FOCUSED");

    /* renamed from: i */
    public static final ps4 f197919i = new ps4("INPUTTED", 2, "INPUTTED");

    /* renamed from: j */
    public static final ps4 f197920j = new ps4("SUCCEEDED", 3, "SUCCEEDED");

    /* renamed from: k */
    public static final ps4 f197921k = new ps4("UNKNOWN__", 4, "UNKNOWN__");

    /* renamed from: l */
    public static final /* synthetic */ ps4[] f197922l;

    /* renamed from: m */
    public static final /* synthetic */ EnumEntries f197923m;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: UniversalProfileAnalyticsEventSubType.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/ps4$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/ps4;", "b", "(Ljava/lang/String;)Lmd0/ps4;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.ps4$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m155797a() {
            return ps4.f197916f;
        }

        @NotNull
        /* renamed from: b */
        public final ps4 m155798b(@NotNull String rawValue) {
            ps4 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<ps4> it = ps4.m155795i().iterator();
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
            ps4 ps4Var = next;
            return ps4Var == null ? ps4.f197921k : ps4Var;
        }

        public Companion() {
        }
    }

    static {
        ps4[] ps4VarArrM155793a = m155793a();
        f197922l = ps4VarArrM155793a;
        f197923m = EnumEntriesKt.m123683a(ps4VarArrM155793a);
        INSTANCE = new Companion(null);
        f197916f = new C46474g0("UniversalProfileAnalyticsEventSubType", C41063f.m123530q("BLURRED", "FOCUSED", "INPUTTED", "SUCCEEDED"));
    }

    public ps4(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ ps4[] m155793a() {
        return new ps4[]{f197917g, f197918h, f197919i, f197920j, f197921k};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<ps4> m155795i() {
        return f197923m;
    }

    public static ps4 valueOf(String str) {
        return (ps4) Enum.valueOf(ps4.class, str);
    }

    public static ps4[] values() {
        return (ps4[]) f197922l.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
