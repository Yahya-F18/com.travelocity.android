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
/* compiled from: BookingServicingToolbarNavigationType.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\b¨\u0006\u0011"}, m122960d2 = {"Lmd0/xt;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "k", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.xt */
/* loaded from: classes17.dex */
public final class EnumC51582xt {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f206321f;

    /* renamed from: g */
    public static final EnumC51582xt f206322g = new EnumC51582xt("BACK", 0, "BACK");

    /* renamed from: h */
    public static final EnumC51582xt f206323h = new EnumC51582xt("BACK_DIALOG", 1, "BACK_DIALOG");

    /* renamed from: i */
    public static final EnumC51582xt f206324i = new EnumC51582xt("CLOSE", 2, "CLOSE");

    /* renamed from: j */
    public static final EnumC51582xt f206325j = new EnumC51582xt("EXPAND_LESS", 3, "EXPAND_LESS");

    /* renamed from: k */
    public static final EnumC51582xt f206326k = new EnumC51582xt("EXPAND_UP", 4, "EXPAND_UP");

    /* renamed from: l */
    public static final EnumC51582xt f206327l = new EnumC51582xt("UNKNOWN__", 5, "UNKNOWN__");

    /* renamed from: m */
    public static final /* synthetic */ EnumC51582xt[] f206328m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f206329n;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: BookingServicingToolbarNavigationType.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/xt$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/xt;", "b", "(Ljava/lang/String;)Lmd0/xt;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.xt$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m162478a() {
            return EnumC51582xt.f206321f;
        }

        @NotNull
        /* renamed from: b */
        public final EnumC51582xt m162479b(@NotNull String rawValue) {
            EnumC51582xt next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<EnumC51582xt> it = EnumC51582xt.m162476i().iterator();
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
            EnumC51582xt enumC51582xt = next;
            return enumC51582xt == null ? EnumC51582xt.f206327l : enumC51582xt;
        }

        public Companion() {
        }
    }

    static {
        EnumC51582xt[] enumC51582xtArrM162474a = m162474a();
        f206328m = enumC51582xtArrM162474a;
        f206329n = EnumEntriesKt.m123683a(enumC51582xtArrM162474a);
        INSTANCE = new Companion(null);
        f206321f = new C46474g0("BookingServicingToolbarNavigationType", C41063f.m123530q("BACK", "BACK_DIALOG", "CLOSE", "EXPAND_LESS", "EXPAND_UP"));
    }

    public EnumC51582xt(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC51582xt[] m162474a() {
        return new EnumC51582xt[]{f206322g, f206323h, f206324i, f206325j, f206326k, f206327l};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<EnumC51582xt> m162476i() {
        return f206329n;
    }

    public static EnumC51582xt valueOf(String str) {
        return (EnumC51582xt) Enum.valueOf(EnumC51582xt.class, str);
    }

    public static EnumC51582xt[] values() {
        return (EnumC51582xt[]) f206328m.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
