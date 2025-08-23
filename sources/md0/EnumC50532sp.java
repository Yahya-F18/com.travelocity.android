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
/* compiled from: BookingServicingClient.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, m122960d2 = {"Lmd0/sp;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.sp */
/* loaded from: classes17.dex */
public final class EnumC50532sp {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f200960f;

    /* renamed from: g */
    public static final EnumC50532sp f200961g = new EnumC50532sp("VIRTUAL_AGENT", 0, "VIRTUAL_AGENT");

    /* renamed from: h */
    public static final EnumC50532sp f200962h = new EnumC50532sp("VNEXT", 1, "VNEXT");

    /* renamed from: i */
    public static final EnumC50532sp f200963i = new EnumC50532sp("WEB", 2, "WEB");

    /* renamed from: j */
    public static final EnumC50532sp f200964j = new EnumC50532sp("UNKNOWN__", 3, "UNKNOWN__");

    /* renamed from: k */
    public static final /* synthetic */ EnumC50532sp[] f200965k;

    /* renamed from: l */
    public static final /* synthetic */ EnumEntries f200966l;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: BookingServicingClient.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/sp$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/sp;", "b", "(Ljava/lang/String;)Lmd0/sp;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.sp$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m158125a() {
            return EnumC50532sp.f200960f;
        }

        @NotNull
        /* renamed from: b */
        public final EnumC50532sp m158126b(@NotNull String rawValue) {
            EnumC50532sp next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<EnumC50532sp> it = EnumC50532sp.m158123i().iterator();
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
            EnumC50532sp enumC50532sp = next;
            return enumC50532sp == null ? EnumC50532sp.f200964j : enumC50532sp;
        }

        public Companion() {
        }
    }

    static {
        EnumC50532sp[] enumC50532spArrM158121a = m158121a();
        f200965k = enumC50532spArrM158121a;
        f200966l = EnumEntriesKt.m123683a(enumC50532spArrM158121a);
        INSTANCE = new Companion(null);
        f200960f = new C46474g0("BookingServicingClient", C41063f.m123530q("VIRTUAL_AGENT", "VNEXT", "WEB"));
    }

    public EnumC50532sp(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC50532sp[] m158121a() {
        return new EnumC50532sp[]{f200961g, f200962h, f200963i, f200964j};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<EnumC50532sp> m158123i() {
        return f200966l;
    }

    public static EnumC50532sp valueOf(String str) {
        return (EnumC50532sp) Enum.valueOf(EnumC50532sp.class, str);
    }

    public static EnumC50532sp[] values() {
        return (EnumC50532sp[]) f200965k.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
