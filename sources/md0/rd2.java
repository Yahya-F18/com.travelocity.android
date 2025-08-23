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
/* compiled from: MultiItemShoppingActionType.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\bj\u0002\b\u000e¨\u0006\u000f"}, m122960d2 = {"Lmd0/rd2;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "i", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "j", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class rd2 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f199080f;

    /* renamed from: g */
    public static final rd2 f199081g = new rd2("CAR_SEARCH", 0, "CAR_SEARCH");

    /* renamed from: h */
    public static final rd2 f199082h = new rd2("FLIGHT_SEARCH", 1, "FLIGHT_SEARCH");

    /* renamed from: i */
    public static final rd2 f199083i = new rd2("PROPERTY_SEARCH", 2, "PROPERTY_SEARCH");

    /* renamed from: j */
    public static final rd2 f199084j = new rd2("UNKNOWN__", 3, "UNKNOWN__");

    /* renamed from: k */
    public static final /* synthetic */ rd2[] f199085k;

    /* renamed from: l */
    public static final /* synthetic */ EnumEntries f199086l;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: MultiItemShoppingActionType.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lmd0/rd2$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/rd2;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Lmd0/rd2;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.rd2$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final rd2 m156730a(@NotNull String rawValue) {
            rd2 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<rd2> it = rd2.m156728b().iterator();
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
            rd2 rd2Var = next;
            return rd2Var == null ? rd2.f199084j : rd2Var;
        }

        public Companion() {
        }
    }

    static {
        rd2[] rd2VarArrM156727a = m156727a();
        f199085k = rd2VarArrM156727a;
        f199086l = EnumEntriesKt.m123683a(rd2VarArrM156727a);
        INSTANCE = new Companion(null);
        f199080f = new C46474g0("MultiItemShoppingActionType", C41063f.m123530q("CAR_SEARCH", "FLIGHT_SEARCH", "PROPERTY_SEARCH"));
    }

    public rd2(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ rd2[] m156727a() {
        return new rd2[]{f199081g, f199082h, f199083i, f199084j};
    }

    @NotNull
    /* renamed from: b */
    public static EnumEntries<rd2> m156728b() {
        return f199086l;
    }

    public static rd2 valueOf(String str) {
        return (rd2) Enum.valueOf(rd2.class, str);
    }

    public static rd2[] values() {
        return (rd2[]) f199085k.clone();
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
