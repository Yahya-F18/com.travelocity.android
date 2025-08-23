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
/* compiled from: PropertyStyle.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0011\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\bj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012¨\u0006\u0013"}, m122960d2 = {"Lmd0/j33;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "i", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "j", "k", "l", "m", "n", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class j33 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f193393f;

    /* renamed from: g */
    public static final j33 f193394g = new j33("BOUTIQUE", 0, "BOUTIQUE");

    /* renamed from: h */
    public static final j33 f193395h = new j33("HOMES", 1, "HOMES");

    /* renamed from: i */
    public static final j33 f193396i = new j33("HOTELS", 2, "HOTELS");

    /* renamed from: j */
    public static final j33 f193397j = new j33("LGBT", 3, "LGBT");

    /* renamed from: k */
    public static final j33 f193398k = new j33("LUXURY", 4, "LUXURY");

    /* renamed from: l */
    public static final j33 f193399l = new j33("OUTDOOR", 5, "OUTDOOR");

    /* renamed from: m */
    public static final j33 f193400m = new j33("UNIQUE", 6, "UNIQUE");

    /* renamed from: n */
    public static final j33 f193401n = new j33("UNKNOWN__", 7, "UNKNOWN__");

    /* renamed from: o */
    public static final /* synthetic */ j33[] f193402o;

    /* renamed from: p */
    public static final /* synthetic */ EnumEntries f193403p;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: PropertyStyle.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lmd0/j33$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/j33;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Lmd0/j33;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.j33$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final j33 m151945a(@NotNull String rawValue) {
            j33 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<j33> it = j33.m151943b().iterator();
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
            j33 j33Var = next;
            return j33Var == null ? j33.f193401n : j33Var;
        }

        public Companion() {
        }
    }

    static {
        j33[] j33VarArrM151942a = m151942a();
        f193402o = j33VarArrM151942a;
        f193403p = EnumEntriesKt.m123683a(j33VarArrM151942a);
        INSTANCE = new Companion(null);
        f193393f = new C46474g0("PropertyStyle", C41063f.m123530q("BOUTIQUE", "HOMES", "HOTELS", "LGBT", "LUXURY", "OUTDOOR", "UNIQUE"));
    }

    public j33(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ j33[] m151942a() {
        return new j33[]{f193394g, f193395h, f193396i, f193397j, f193398k, f193399l, f193400m, f193401n};
    }

    @NotNull
    /* renamed from: b */
    public static EnumEntries<j33> m151943b() {
        return f193403p;
    }

    public static j33 valueOf(String str) {
        return (j33) Enum.valueOf(j33.class, str);
    }

    public static j33[] values() {
        return (j33[]) f193402o.clone();
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
