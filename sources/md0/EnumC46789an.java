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
/* compiled from: BaggageType.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, m122960d2 = {"Lmd0/an;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.an */
/* loaded from: classes17.dex */
public final class EnumC46789an {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f187952f;

    /* renamed from: g */
    public static final EnumC46789an f187953g = new EnumC46789an("CARRY_BAG", 0, "CARRY_BAG");

    /* renamed from: h */
    public static final EnumC46789an f187954h = new EnumC46789an("CHECKED_BAG", 1, "CHECKED_BAG");

    /* renamed from: i */
    public static final EnumC46789an f187955i = new EnumC46789an("UNKNOWN", 2, "UNKNOWN");

    /* renamed from: j */
    public static final EnumC46789an f187956j = new EnumC46789an("UNKNOWN__", 3, "UNKNOWN__");

    /* renamed from: k */
    public static final /* synthetic */ EnumC46789an[] f187957k;

    /* renamed from: l */
    public static final /* synthetic */ EnumEntries f187958l;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: BaggageType.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/an$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/an;", "b", "(Ljava/lang/String;)Lmd0/an;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.an$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m147353a() {
            return EnumC46789an.f187952f;
        }

        @NotNull
        /* renamed from: b */
        public final EnumC46789an m147354b(@NotNull String rawValue) {
            EnumC46789an next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<EnumC46789an> it = EnumC46789an.m147351i().iterator();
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
            EnumC46789an enumC46789an = next;
            return enumC46789an == null ? EnumC46789an.f187956j : enumC46789an;
        }

        public Companion() {
        }
    }

    static {
        EnumC46789an[] enumC46789anArrM147349a = m147349a();
        f187957k = enumC46789anArrM147349a;
        f187958l = EnumEntriesKt.m123683a(enumC46789anArrM147349a);
        INSTANCE = new Companion(null);
        f187952f = new C46474g0("BaggageType", C41063f.m123530q("CARRY_BAG", "CHECKED_BAG", "UNKNOWN"));
    }

    public EnumC46789an(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC46789an[] m147349a() {
        return new EnumC46789an[]{f187953g, f187954h, f187955i, f187956j};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<EnumC46789an> m147351i() {
        return f187958l;
    }

    public static EnumC46789an valueOf(String str) {
        return (EnumC46789an) Enum.valueOf(EnumC46789an.class, str);
    }

    public static EnumC46789an[] values() {
        return (EnumC46789an[]) f187957k.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
