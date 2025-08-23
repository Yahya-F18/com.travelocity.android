package md0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.C46474g0;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: CarryOnBagType.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/vy;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "i", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.vy */
/* loaded from: classes17.dex */
public final class EnumC51194vy {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f205126f;

    /* renamed from: g */
    public static final EnumC51194vy f205127g = new EnumC51194vy("CARRY_ON_BAG", 0, "CARRY_ON_BAG");

    /* renamed from: h */
    public static final EnumC51194vy f205128h = new EnumC51194vy("UNKNOWN__", 1, "UNKNOWN__");

    /* renamed from: i */
    public static final /* synthetic */ EnumC51194vy[] f205129i;

    /* renamed from: j */
    public static final /* synthetic */ EnumEntries f205130j;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: CarryOnBagType.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lmd0/vy$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/vy;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Lmd0/vy;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.vy$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final EnumC51194vy m161457a(@NotNull String rawValue) {
            EnumC51194vy next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<EnumC51194vy> it = EnumC51194vy.m161455b().iterator();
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
            EnumC51194vy enumC51194vy = next;
            return enumC51194vy == null ? EnumC51194vy.f205128h : enumC51194vy;
        }

        public Companion() {
        }
    }

    static {
        EnumC51194vy[] enumC51194vyArrM161454a = m161454a();
        f205129i = enumC51194vyArrM161454a;
        f205130j = EnumEntriesKt.m123683a(enumC51194vyArrM161454a);
        INSTANCE = new Companion(null);
        f205126f = new C46474g0("CarryOnBagType", C41062e.m123518e("CARRY_ON_BAG"));
    }

    public EnumC51194vy(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC51194vy[] m161454a() {
        return new EnumC51194vy[]{f205127g, f205128h};
    }

    @NotNull
    /* renamed from: b */
    public static EnumEntries<EnumC51194vy> m161455b() {
        return f205130j;
    }

    public static EnumC51194vy valueOf(String str) {
        return (EnumC51194vy) Enum.valueOf(EnumC51194vy.class, str);
    }

    public static EnumC51194vy[] values() {
        return (EnumC51194vy[]) f205129i.clone();
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
