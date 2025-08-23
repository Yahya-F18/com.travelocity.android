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
/* compiled from: FareState.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\b¨\u0006\u0011"}, m122960d2 = {"Lmd0/cx0;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "k", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class cx0 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f189452f;

    /* renamed from: g */
    public static final cx0 f189453g = new cx0("META_UNSELECTED", 0, "META_UNSELECTED");

    /* renamed from: h */
    public static final cx0 f189454h = new cx0("SELECTED", 1, "SELECTED");

    /* renamed from: i */
    public static final cx0 f189455i = new cx0("SELECTED_PMP_SELECTED", 2, "SELECTED_PMP_SELECTED");

    /* renamed from: j */
    public static final cx0 f189456j = new cx0("UNSELECTED", 3, "UNSELECTED");

    /* renamed from: k */
    public static final cx0 f189457k = new cx0("UNSELECTED_PMP_SELECTED", 4, "UNSELECTED_PMP_SELECTED");

    /* renamed from: l */
    public static final cx0 f189458l = new cx0("UNKNOWN__", 5, "UNKNOWN__");

    /* renamed from: m */
    public static final /* synthetic */ cx0[] f189459m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f189460n;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: FareState.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/cx0$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/cx0;", "b", "(Ljava/lang/String;)Lmd0/cx0;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.cx0$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m148556a() {
            return cx0.f189452f;
        }

        @NotNull
        /* renamed from: b */
        public final cx0 m148557b(@NotNull String rawValue) {
            cx0 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<cx0> it = cx0.m148554i().iterator();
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
            cx0 cx0Var = next;
            return cx0Var == null ? cx0.f189458l : cx0Var;
        }

        public Companion() {
        }
    }

    static {
        cx0[] cx0VarArrM148552a = m148552a();
        f189459m = cx0VarArrM148552a;
        f189460n = EnumEntriesKt.m123683a(cx0VarArrM148552a);
        INSTANCE = new Companion(null);
        f189452f = new C46474g0("FareState", C41063f.m123530q("META_UNSELECTED", "SELECTED", "SELECTED_PMP_SELECTED", "UNSELECTED", "UNSELECTED_PMP_SELECTED"));
    }

    public cx0(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ cx0[] m148552a() {
        return new cx0[]{f189453g, f189454h, f189455i, f189456j, f189457k, f189458l};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<cx0> m148554i() {
        return f189460n;
    }

    public static cx0 valueOf(String str) {
        return (cx0) Enum.valueOf(cx0.class, str);
    }

    public static cx0[] values() {
        return (cx0[]) f189459m.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
