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
/* compiled from: CarDetailsMapMarkerType.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, m122960d2 = {"Lmd0/tv;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.tv */
/* loaded from: classes17.dex */
public final class EnumC50775tv {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f201792f;

    /* renamed from: g */
    public static final EnumC50775tv f201793g = new EnumC50775tv("CarMarker", 0, "CarMarker");

    /* renamed from: h */
    public static final EnumC50775tv f201794h = new EnumC50775tv("PlaceMarker", 1, "PlaceMarker");

    /* renamed from: i */
    public static final EnumC50775tv f201795i = new EnumC50775tv("UNKNOWN__", 2, "UNKNOWN__");

    /* renamed from: j */
    public static final /* synthetic */ EnumC50775tv[] f201796j;

    /* renamed from: k */
    public static final /* synthetic */ EnumEntries f201797k;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: CarDetailsMapMarkerType.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/tv$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/tv;", "b", "(Ljava/lang/String;)Lmd0/tv;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.tv$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m158793a() {
            return EnumC50775tv.f201792f;
        }

        @NotNull
        /* renamed from: b */
        public final EnumC50775tv m158794b(@NotNull String rawValue) {
            EnumC50775tv next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<EnumC50775tv> it = EnumC50775tv.m158791i().iterator();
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
            EnumC50775tv enumC50775tv = next;
            return enumC50775tv == null ? EnumC50775tv.f201795i : enumC50775tv;
        }

        public Companion() {
        }
    }

    static {
        EnumC50775tv[] enumC50775tvArrM158789a = m158789a();
        f201796j = enumC50775tvArrM158789a;
        f201797k = EnumEntriesKt.m123683a(enumC50775tvArrM158789a);
        INSTANCE = new Companion(null);
        f201792f = new C46474g0("CarDetailsMapMarkerType", C41063f.m123530q("CarMarker", "PlaceMarker"));
    }

    public EnumC50775tv(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC50775tv[] m158789a() {
        return new EnumC50775tv[]{f201793g, f201794h, f201795i};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<EnumC50775tv> m158791i() {
        return f201797k;
    }

    public static EnumC50775tv valueOf(String str) {
        return (EnumC50775tv) Enum.valueOf(EnumC50775tv.class, str);
    }

    public static EnumC50775tv[] values() {
        return (EnumC50775tv[]) f201796j.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
