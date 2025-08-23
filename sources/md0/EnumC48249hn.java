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
/* compiled from: BannerLocation.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\bj\u0002\b\u000e¨\u0006\u000f"}, m122960d2 = {"Lmd0/hn;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "i", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "j", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.hn */
/* loaded from: classes17.dex */
public final class EnumC48249hn {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f192381f;

    /* renamed from: g */
    public static final EnumC48249hn f192382g = new EnumC48249hn("HOME", 0, "HOME");

    /* renamed from: h */
    public static final EnumC48249hn f192383h = new EnumC48249hn("TRIP_CONFIRMATION", 1, "TRIP_CONFIRMATION");

    /* renamed from: i */
    public static final EnumC48249hn f192384i = new EnumC48249hn("TRIP_LIST", 2, "TRIP_LIST");

    /* renamed from: j */
    public static final EnumC48249hn f192385j = new EnumC48249hn("UNKNOWN__", 3, "UNKNOWN__");

    /* renamed from: k */
    public static final /* synthetic */ EnumC48249hn[] f192386k;

    /* renamed from: l */
    public static final /* synthetic */ EnumEntries f192387l;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: BannerLocation.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lmd0/hn$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/hn;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Lmd0/hn;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.hn$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final EnumC48249hn m151148a(@NotNull String rawValue) {
            EnumC48249hn next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<EnumC48249hn> it = EnumC48249hn.m151146b().iterator();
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
            EnumC48249hn enumC48249hn = next;
            return enumC48249hn == null ? EnumC48249hn.f192385j : enumC48249hn;
        }

        public Companion() {
        }
    }

    static {
        EnumC48249hn[] enumC48249hnArrM151145a = m151145a();
        f192386k = enumC48249hnArrM151145a;
        f192387l = EnumEntriesKt.m123683a(enumC48249hnArrM151145a);
        INSTANCE = new Companion(null);
        f192381f = new C46474g0("BannerLocation", C41063f.m123530q("HOME", "TRIP_CONFIRMATION", "TRIP_LIST"));
    }

    public EnumC48249hn(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC48249hn[] m151145a() {
        return new EnumC48249hn[]{f192382g, f192383h, f192384i, f192385j};
    }

    @NotNull
    /* renamed from: b */
    public static EnumEntries<EnumC48249hn> m151146b() {
        return f192387l;
    }

    public static EnumC48249hn valueOf(String str) {
        return (EnumC48249hn) Enum.valueOf(EnumC48249hn.class, str);
    }

    public static EnumC48249hn[] values() {
        return (EnumC48249hn[]) f192386k.clone();
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
