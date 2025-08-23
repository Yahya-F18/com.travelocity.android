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
/* compiled from: PaymentPayType.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, m122960d2 = {"Lmd0/xp2;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class xp2 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f206255f;

    /* renamed from: g */
    public static final xp2 f206256g = new xp2("PAY_LATER", 0, "PAY_LATER");

    /* renamed from: h */
    public static final xp2 f206257h = new xp2("PAY_NOW", 1, "PAY_NOW");

    /* renamed from: i */
    public static final xp2 f206258i = new xp2("UNKNOWN__", 2, "UNKNOWN__");

    /* renamed from: j */
    public static final /* synthetic */ xp2[] f206259j;

    /* renamed from: k */
    public static final /* synthetic */ EnumEntries f206260k;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: PaymentPayType.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/xp2$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/xp2;", "b", "(Ljava/lang/String;)Lmd0/xp2;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.xp2$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m162424a() {
            return xp2.f206255f;
        }

        @NotNull
        /* renamed from: b */
        public final xp2 m162425b(@NotNull String rawValue) {
            xp2 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<xp2> it = xp2.m162422i().iterator();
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
            xp2 xp2Var = next;
            return xp2Var == null ? xp2.f206258i : xp2Var;
        }

        public Companion() {
        }
    }

    static {
        xp2[] xp2VarArrM162420a = m162420a();
        f206259j = xp2VarArrM162420a;
        f206260k = EnumEntriesKt.m123683a(xp2VarArrM162420a);
        INSTANCE = new Companion(null);
        f206255f = new C46474g0("PaymentPayType", C41063f.m123530q("PAY_LATER", "PAY_NOW"));
    }

    public xp2(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ xp2[] m162420a() {
        return new xp2[]{f206256g, f206257h, f206258i};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<xp2> m162422i() {
        return f206260k;
    }

    public static xp2 valueOf(String str) {
        return (xp2) Enum.valueOf(xp2.class, str);
    }

    public static xp2[] values() {
        return (xp2[]) f206259j.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
