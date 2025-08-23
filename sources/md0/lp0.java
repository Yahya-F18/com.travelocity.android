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
/* compiled from: EGDSSheetType.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\b¨\u0006\u0011"}, m122960d2 = {"Lmd0/lp0;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "k", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class lp0 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f195139f;

    /* renamed from: g */
    public static final lp0 f195140g = new lp0("BOTTOM", 0, "BOTTOM");

    /* renamed from: h */
    public static final lp0 f195141h = new lp0("CENTERED", 1, "CENTERED");

    /* renamed from: i */
    public static final lp0 f195142i = new lp0("FULLSCREEN", 2, "FULLSCREEN");

    /* renamed from: j */
    public static final lp0 f195143j = new lp0("POPOVER", 3, "POPOVER");

    /* renamed from: k */
    public static final lp0 f195144k = new lp0("SIDE", 4, "SIDE");

    /* renamed from: l */
    public static final lp0 f195145l = new lp0("UNKNOWN__", 5, "UNKNOWN__");

    /* renamed from: m */
    public static final /* synthetic */ lp0[] f195146m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f195147n;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: EGDSSheetType.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/lp0$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/lp0;", "b", "(Ljava/lang/String;)Lmd0/lp0;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.lp0$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m153389a() {
            return lp0.f195139f;
        }

        @NotNull
        /* renamed from: b */
        public final lp0 m153390b(@NotNull String rawValue) {
            lp0 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<lp0> it = lp0.m153387i().iterator();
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
            lp0 lp0Var = next;
            return lp0Var == null ? lp0.f195145l : lp0Var;
        }

        public Companion() {
        }
    }

    static {
        lp0[] lp0VarArrM153385a = m153385a();
        f195146m = lp0VarArrM153385a;
        f195147n = EnumEntriesKt.m123683a(lp0VarArrM153385a);
        INSTANCE = new Companion(null);
        f195139f = new C46474g0("EGDSSheetType", C41063f.m123530q("BOTTOM", "CENTERED", "FULLSCREEN", "POPOVER", "SIDE"));
    }

    public lp0(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ lp0[] m153385a() {
        return new lp0[]{f195140g, f195141h, f195142i, f195143j, f195144k, f195145l};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<lp0> m153387i() {
        return f195147n;
    }

    public static lp0 valueOf(String str) {
        return (lp0) Enum.valueOf(lp0.class, str);
    }

    public static lp0[] values() {
        return (lp0[]) f195146m.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
