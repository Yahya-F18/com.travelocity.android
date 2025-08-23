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
/* compiled from: EGDSMapMarkerStatus.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, m122960d2 = {"Lmd0/qn0;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "k", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class qn0 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f198492f;

    /* renamed from: g */
    public static final qn0 f198493g = new qn0("AVAILABLE", 0, "AVAILABLE");

    /* renamed from: h */
    public static final qn0 f198494h = new qn0("FILTERED", 1, "FILTERED");

    /* renamed from: i */
    public static final qn0 f198495i = new qn0("SOLD_OUT", 2, "SOLD_OUT");

    /* renamed from: j */
    public static final qn0 f198496j = new qn0("UNKNOWN", 3, "UNKNOWN");

    /* renamed from: k */
    public static final qn0 f198497k = new qn0("UNKNOWN__", 4, "UNKNOWN__");

    /* renamed from: l */
    public static final /* synthetic */ qn0[] f198498l;

    /* renamed from: m */
    public static final /* synthetic */ EnumEntries f198499m;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: EGDSMapMarkerStatus.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/qn0$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/qn0;", "b", "(Ljava/lang/String;)Lmd0/qn0;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.qn0$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m156292a() {
            return qn0.f198492f;
        }

        @NotNull
        /* renamed from: b */
        public final qn0 m156293b(@NotNull String rawValue) {
            qn0 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<qn0> it = qn0.m156290i().iterator();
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
            qn0 qn0Var = next;
            return qn0Var == null ? qn0.f198497k : qn0Var;
        }

        public Companion() {
        }
    }

    static {
        qn0[] qn0VarArrM156288a = m156288a();
        f198498l = qn0VarArrM156288a;
        f198499m = EnumEntriesKt.m123683a(qn0VarArrM156288a);
        INSTANCE = new Companion(null);
        f198492f = new C46474g0("EGDSMapMarkerStatus", C41063f.m123530q("AVAILABLE", "FILTERED", "SOLD_OUT", "UNKNOWN"));
    }

    public qn0(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ qn0[] m156288a() {
        return new qn0[]{f198493g, f198494h, f198495i, f198496j, f198497k};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<qn0> m156290i() {
        return f198499m;
    }

    public static qn0 valueOf(String str) {
        return (qn0) Enum.valueOf(qn0.class, str);
    }

    public static qn0[] values() {
        return (qn0[]) f198498l.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
