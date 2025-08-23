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
/* compiled from: AmenityFilter.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\bj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, m122960d2 = {"Lmd0/sk;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "i", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "j", "k", "l", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.sk */
/* loaded from: classes17.dex */
public final class EnumC50508sk {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f200846f;

    /* renamed from: g */
    public static final EnumC50508sk f200847g = new EnumC50508sk("CARRY_ON_BAG", 0, "CARRY_ON_BAG");

    /* renamed from: h */
    public static final EnumC50508sk f200848h = new EnumC50508sk("INVALID", 1, "INVALID");

    /* renamed from: i */
    public static final EnumC50508sk f200849i = new EnumC50508sk("NO_CANCEL_FEE", 2, "NO_CANCEL_FEE");

    /* renamed from: j */
    public static final EnumC50508sk f200850j = new EnumC50508sk("NO_CHANGE_FEE", 3, "NO_CHANGE_FEE");

    /* renamed from: k */
    public static final EnumC50508sk f200851k = new EnumC50508sk("SEAT_CHOICE", 4, "SEAT_CHOICE");

    /* renamed from: l */
    public static final EnumC50508sk f200852l = new EnumC50508sk("UNKNOWN__", 5, "UNKNOWN__");

    /* renamed from: m */
    public static final /* synthetic */ EnumC50508sk[] f200853m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f200854n;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: AmenityFilter.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lmd0/sk$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/sk;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Lmd0/sk;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.sk$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final EnumC50508sk m158040a(@NotNull String rawValue) {
            EnumC50508sk next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<EnumC50508sk> it = EnumC50508sk.m158038b().iterator();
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
            EnumC50508sk enumC50508sk = next;
            return enumC50508sk == null ? EnumC50508sk.f200852l : enumC50508sk;
        }

        public Companion() {
        }
    }

    static {
        EnumC50508sk[] enumC50508skArrM158037a = m158037a();
        f200853m = enumC50508skArrM158037a;
        f200854n = EnumEntriesKt.m123683a(enumC50508skArrM158037a);
        INSTANCE = new Companion(null);
        f200846f = new C46474g0("AmenityFilter", C41063f.m123530q("CARRY_ON_BAG", "INVALID", "NO_CANCEL_FEE", "NO_CHANGE_FEE", "SEAT_CHOICE"));
    }

    public EnumC50508sk(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC50508sk[] m158037a() {
        return new EnumC50508sk[]{f200847g, f200848h, f200849i, f200850j, f200851k, f200852l};
    }

    @NotNull
    /* renamed from: b */
    public static EnumEntries<EnumC50508sk> m158038b() {
        return f200854n;
    }

    public static EnumC50508sk valueOf(String str) {
        return (EnumC50508sk) Enum.valueOf(EnumC50508sk.class, str);
    }

    public static EnumC50508sk[] values() {
        return (EnumC50508sk[]) f200853m.clone();
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
