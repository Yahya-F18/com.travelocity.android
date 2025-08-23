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
/* compiled from: DirectFeedbackSheetType.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, m122960d2 = {"Lmd0/zg0;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class zg0 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f207607f;

    /* renamed from: g */
    public static final zg0 f207608g = new zg0("BOTTOM_SHEET", 0, "BOTTOM_SHEET");

    /* renamed from: h */
    public static final zg0 f207609h = new zg0("CENTERED_SHEET", 1, "CENTERED_SHEET");

    /* renamed from: i */
    public static final zg0 f207610i = new zg0("FULL_SHEET", 2, "FULL_SHEET");

    /* renamed from: j */
    public static final zg0 f207611j = new zg0("UNKNOWN__", 3, "UNKNOWN__");

    /* renamed from: k */
    public static final /* synthetic */ zg0[] f207612k;

    /* renamed from: l */
    public static final /* synthetic */ EnumEntries f207613l;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: DirectFeedbackSheetType.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/zg0$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/zg0;", "b", "(Ljava/lang/String;)Lmd0/zg0;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.zg0$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m163377a() {
            return zg0.f207607f;
        }

        @NotNull
        /* renamed from: b */
        public final zg0 m163378b(@NotNull String rawValue) {
            zg0 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<zg0> it = zg0.m163375i().iterator();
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
            zg0 zg0Var = next;
            return zg0Var == null ? zg0.f207611j : zg0Var;
        }

        public Companion() {
        }
    }

    static {
        zg0[] zg0VarArrM163373a = m163373a();
        f207612k = zg0VarArrM163373a;
        f207613l = EnumEntriesKt.m123683a(zg0VarArrM163373a);
        INSTANCE = new Companion(null);
        f207607f = new C46474g0("DirectFeedbackSheetType", C41063f.m123530q("BOTTOM_SHEET", "CENTERED_SHEET", "FULL_SHEET"));
    }

    public zg0(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ zg0[] m163373a() {
        return new zg0[]{f207608g, f207609h, f207610i, f207611j};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<zg0> m163375i() {
        return f207613l;
    }

    public static zg0 valueOf(String str) {
        return (zg0) Enum.valueOf(zg0.class, str);
    }

    public static zg0[] values() {
        return (zg0[]) f207612k.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
