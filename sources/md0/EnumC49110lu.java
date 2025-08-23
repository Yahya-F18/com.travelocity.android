package md0;

import com.expedia.flights.results.oneKeyLoyalty.presentation.view.OneKeyLoyaltyFragment;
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
/* compiled from: BulletStyle.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\b¨\u0006\u0011"}, m122960d2 = {"Lmd0/lu;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "k", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.lu */
/* loaded from: classes17.dex */
public final class EnumC49110lu {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f195242f;

    /* renamed from: g */
    public static final EnumC49110lu f195243g = new EnumC49110lu(OneKeyLoyaltyFragment.DEFAULT, 0, OneKeyLoyaltyFragment.DEFAULT);

    /* renamed from: h */
    public static final EnumC49110lu f195244h = new EnumC49110lu("ICON_ALTERNATE", 1, "ICON_ALTERNATE");

    /* renamed from: i */
    public static final EnumC49110lu f195245i = new EnumC49110lu("ICON_STANDARD", 2, "ICON_STANDARD");

    /* renamed from: j */
    public static final EnumC49110lu f195246j = new EnumC49110lu("NO_BULLET", 3, "NO_BULLET");

    /* renamed from: k */
    public static final EnumC49110lu f195247k = new EnumC49110lu("UNRECOGNIZED", 4, "UNRECOGNIZED");

    /* renamed from: l */
    public static final EnumC49110lu f195248l = new EnumC49110lu("UNKNOWN__", 5, "UNKNOWN__");

    /* renamed from: m */
    public static final /* synthetic */ EnumC49110lu[] f195249m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f195250n;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: BulletStyle.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/lu$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/lu;", "b", "(Ljava/lang/String;)Lmd0/lu;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.lu$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m153469a() {
            return EnumC49110lu.f195242f;
        }

        @NotNull
        /* renamed from: b */
        public final EnumC49110lu m153470b(@NotNull String rawValue) {
            EnumC49110lu next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<EnumC49110lu> it = EnumC49110lu.m153467i().iterator();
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
            EnumC49110lu enumC49110lu = next;
            return enumC49110lu == null ? EnumC49110lu.f195248l : enumC49110lu;
        }

        public Companion() {
        }
    }

    static {
        EnumC49110lu[] enumC49110luArrM153465a = m153465a();
        f195249m = enumC49110luArrM153465a;
        f195250n = EnumEntriesKt.m123683a(enumC49110luArrM153465a);
        INSTANCE = new Companion(null);
        f195242f = new C46474g0("BulletStyle", C41063f.m123530q(OneKeyLoyaltyFragment.DEFAULT, "ICON_ALTERNATE", "ICON_STANDARD", "NO_BULLET", "UNRECOGNIZED"));
    }

    public EnumC49110lu(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC49110lu[] m153465a() {
        return new EnumC49110lu[]{f195243g, f195244h, f195245i, f195246j, f195247k, f195248l};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<EnumC49110lu> m153467i() {
        return f195250n;
    }

    public static EnumC49110lu valueOf(String str) {
        return (EnumC49110lu) Enum.valueOf(EnumC49110lu.class, str);
    }

    public static EnumC49110lu[] values() {
        return (EnumC49110lu[]) f195249m.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
