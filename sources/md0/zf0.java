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
/* compiled from: DialogButtonActionType.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\b¨\u0006\u0011"}, m122960d2 = {"Lmd0/zf0;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "k", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class zf0 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f207586f;

    /* renamed from: g */
    public static final zf0 f207587g = new zf0("CLOSE_DIALOG", 0, "CLOSE_DIALOG");

    /* renamed from: h */
    public static final zf0 f207588h = new zf0("CREATE_TRACKING_MUTATION", 1, "CREATE_TRACKING_MUTATION");

    /* renamed from: i */
    public static final zf0 f207589i = new zf0("DISABLE_TRACKING_MUTATION", 2, "DISABLE_TRACKING_MUTATION");

    /* renamed from: j */
    public static final zf0 f207590j = new zf0("EMAIL_OPT_OUT", 3, "EMAIL_OPT_OUT");

    /* renamed from: k */
    public static final zf0 f207591k = new zf0("UPDATE_TRACKING_MUTATION", 4, "UPDATE_TRACKING_MUTATION");

    /* renamed from: l */
    public static final zf0 f207592l = new zf0("UNKNOWN__", 5, "UNKNOWN__");

    /* renamed from: m */
    public static final /* synthetic */ zf0[] f207593m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f207594n;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: DialogButtonActionType.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/zf0$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/zf0;", "b", "(Ljava/lang/String;)Lmd0/zf0;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.zf0$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m163361a() {
            return zf0.f207586f;
        }

        @NotNull
        /* renamed from: b */
        public final zf0 m163362b(@NotNull String rawValue) {
            zf0 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<zf0> it = zf0.m163359i().iterator();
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
            zf0 zf0Var = next;
            return zf0Var == null ? zf0.f207592l : zf0Var;
        }

        public Companion() {
        }
    }

    static {
        zf0[] zf0VarArrM163357a = m163357a();
        f207593m = zf0VarArrM163357a;
        f207594n = EnumEntriesKt.m123683a(zf0VarArrM163357a);
        INSTANCE = new Companion(null);
        f207586f = new C46474g0("DialogButtonActionType", C41063f.m123530q("CLOSE_DIALOG", "CREATE_TRACKING_MUTATION", "DISABLE_TRACKING_MUTATION", "EMAIL_OPT_OUT", "UPDATE_TRACKING_MUTATION"));
    }

    public zf0(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ zf0[] m163357a() {
        return new zf0[]{f207587g, f207588h, f207589i, f207590j, f207591k, f207592l};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<zf0> m163359i() {
        return f207594n;
    }

    public static zf0 valueOf(String str) {
        return (zf0) Enum.valueOf(zf0.class, str);
    }

    public static zf0[] values() {
        return (zf0[]) f207593m.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
