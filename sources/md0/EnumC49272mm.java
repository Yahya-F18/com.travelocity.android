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
/* compiled from: AuthenticationState.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\bj\u0002\b\u000e¨\u0006\u000f"}, m122960d2 = {"Lmd0/mm;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "i", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "j", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.mm */
/* loaded from: classes17.dex */
public final class EnumC49272mm {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f195808f;

    /* renamed from: g */
    public static final EnumC49272mm f195809g = new EnumC49272mm("ANONYMOUS", 0, "ANONYMOUS");

    /* renamed from: h */
    public static final EnumC49272mm f195810h = new EnumC49272mm("AUTHENTICATED", 1, "AUTHENTICATED");

    /* renamed from: i */
    public static final EnumC49272mm f195811i = new EnumC49272mm("IDENTIFIED", 2, "IDENTIFIED");

    /* renamed from: j */
    public static final EnumC49272mm f195812j = new EnumC49272mm("UNKNOWN__", 3, "UNKNOWN__");

    /* renamed from: k */
    public static final /* synthetic */ EnumC49272mm[] f195813k;

    /* renamed from: l */
    public static final /* synthetic */ EnumEntries f195814l;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: AuthenticationState.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lmd0/mm$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/mm;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Lmd0/mm;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.mm$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final EnumC49272mm m153919a(@NotNull String rawValue) {
            EnumC49272mm next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<EnumC49272mm> it = EnumC49272mm.m153917b().iterator();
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
            EnumC49272mm enumC49272mm = next;
            return enumC49272mm == null ? EnumC49272mm.f195812j : enumC49272mm;
        }

        public Companion() {
        }
    }

    static {
        EnumC49272mm[] enumC49272mmArrM153916a = m153916a();
        f195813k = enumC49272mmArrM153916a;
        f195814l = EnumEntriesKt.m123683a(enumC49272mmArrM153916a);
        INSTANCE = new Companion(null);
        f195808f = new C46474g0("AuthenticationState", C41063f.m123530q("ANONYMOUS", "AUTHENTICATED", "IDENTIFIED"));
    }

    public EnumC49272mm(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC49272mm[] m153916a() {
        return new EnumC49272mm[]{f195809g, f195810h, f195811i, f195812j};
    }

    @NotNull
    /* renamed from: b */
    public static EnumEntries<EnumC49272mm> m153917b() {
        return f195814l;
    }

    public static EnumC49272mm valueOf(String str) {
        return (EnumC49272mm) Enum.valueOf(EnumC49272mm.class, str);
    }

    public static EnumC49272mm[] values() {
        return (EnumC49272mm[]) f195813k.clone();
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
