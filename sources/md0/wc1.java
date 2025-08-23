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
/* compiled from: FlightsStopFilterOperation.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\bj\u0002\b\u000e¨\u0006\u000f"}, m122960d2 = {"Lmd0/wc1;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "i", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "j", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class wc1 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f205356f;

    /* renamed from: g */
    public static final wc1 f205357g = new wc1("EQUAL", 0, "EQUAL");

    /* renamed from: h */
    public static final wc1 f205358h = new wc1("GREATER_THAN_EQUAL", 1, "GREATER_THAN_EQUAL");

    /* renamed from: i */
    public static final wc1 f205359i = new wc1("LESS_THAN_EQUAL", 2, "LESS_THAN_EQUAL");

    /* renamed from: j */
    public static final wc1 f205360j = new wc1("UNKNOWN__", 3, "UNKNOWN__");

    /* renamed from: k */
    public static final /* synthetic */ wc1[] f205361k;

    /* renamed from: l */
    public static final /* synthetic */ EnumEntries f205362l;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: FlightsStopFilterOperation.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lmd0/wc1$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/wc1;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Lmd0/wc1;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.wc1$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final wc1 m161672a(@NotNull String rawValue) {
            wc1 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<wc1> it = wc1.m161670b().iterator();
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
            wc1 wc1Var = next;
            return wc1Var == null ? wc1.f205360j : wc1Var;
        }

        public Companion() {
        }
    }

    static {
        wc1[] wc1VarArrM161669a = m161669a();
        f205361k = wc1VarArrM161669a;
        f205362l = EnumEntriesKt.m123683a(wc1VarArrM161669a);
        INSTANCE = new Companion(null);
        f205356f = new C46474g0("FlightsStopFilterOperation", C41063f.m123530q("EQUAL", "GREATER_THAN_EQUAL", "LESS_THAN_EQUAL"));
    }

    public wc1(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ wc1[] m161669a() {
        return new wc1[]{f205357g, f205358h, f205359i, f205360j};
    }

    @NotNull
    /* renamed from: b */
    public static EnumEntries<wc1> m161670b() {
        return f205362l;
    }

    public static wc1 valueOf(String str) {
        return (wc1) Enum.valueOf(wc1.class, str);
    }

    public static wc1[] values() {
        return (wc1[]) f205361k.clone();
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
