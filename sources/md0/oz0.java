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
/* compiled from: FlightsActionDisplayType.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0011\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\bj\u0002\b\u0011j\u0002\b\u0012¨\u0006\u0013"}, m122960d2 = {"Lmd0/oz0;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "k", "m", "n", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class oz0 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f197374f;

    /* renamed from: g */
    public static final oz0 f197375g = new oz0("CHECKBOX", 0, "CHECKBOX");

    /* renamed from: h */
    public static final oz0 f197376h = new oz0("PRIMARY", 1, "PRIMARY");

    /* renamed from: i */
    public static final oz0 f197377i = new oz0("RADIO_BUTTON", 2, "RADIO_BUTTON");

    /* renamed from: j */
    public static final oz0 f197378j = new oz0("SECONDARY", 3, "SECONDARY");

    /* renamed from: k */
    public static final oz0 f197379k = new oz0("SWITCH", 4, "SWITCH");

    /* renamed from: l */
    public static final oz0 f197380l = new oz0("TERTIARY", 5, "TERTIARY");

    /* renamed from: m */
    public static final oz0 f197381m = new oz0("TOGGLE", 6, "TOGGLE");

    /* renamed from: n */
    public static final oz0 f197382n = new oz0("UNKNOWN__", 7, "UNKNOWN__");

    /* renamed from: o */
    public static final /* synthetic */ oz0[] f197383o;

    /* renamed from: p */
    public static final /* synthetic */ EnumEntries f197384p;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: FlightsActionDisplayType.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/oz0$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/oz0;", "b", "(Ljava/lang/String;)Lmd0/oz0;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.oz0$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m155308a() {
            return oz0.f197374f;
        }

        @NotNull
        /* renamed from: b */
        public final oz0 m155309b(@NotNull String rawValue) {
            oz0 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<oz0> it = oz0.m155306i().iterator();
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
            oz0 oz0Var = next;
            return oz0Var == null ? oz0.f197382n : oz0Var;
        }

        public Companion() {
        }
    }

    static {
        oz0[] oz0VarArrM155304a = m155304a();
        f197383o = oz0VarArrM155304a;
        f197384p = EnumEntriesKt.m123683a(oz0VarArrM155304a);
        INSTANCE = new Companion(null);
        f197374f = new C46474g0("FlightsActionDisplayType", C41063f.m123530q("CHECKBOX", "PRIMARY", "RADIO_BUTTON", "SECONDARY", "SWITCH", "TERTIARY", "TOGGLE"));
    }

    public oz0(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ oz0[] m155304a() {
        return new oz0[]{f197375g, f197376h, f197377i, f197378j, f197379k, f197380l, f197381m, f197382n};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<oz0> m155306i() {
        return f197384p;
    }

    public static oz0 valueOf(String str) {
        return (oz0) Enum.valueOf(oz0.class, str);
    }

    public static oz0[] values() {
        return (oz0[]) f197383o.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
