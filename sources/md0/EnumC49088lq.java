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
/* compiled from: BookingServicingExternalComponents.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\b¨\u0006\u0011"}, m122960d2 = {"Lmd0/lq;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "k", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.lq */
/* loaded from: classes17.dex */
public final class EnumC49088lq {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f195158f;

    /* renamed from: g */
    public static final EnumC49088lq f195159g = new EnumC49088lq("ADDITIONAL_INFORMATION", 0, "ADDITIONAL_INFORMATION");

    /* renamed from: h */
    public static final EnumC49088lq f195160h = new EnumC49088lq("CURRENT_FLIGHT_DETAILS", 1, "CURRENT_FLIGHT_DETAILS");

    /* renamed from: i */
    public static final EnumC49088lq f195161i = new EnumC49088lq("FLIGHT_PRICE_SUMMARY", 2, "FLIGHT_PRICE_SUMMARY");

    /* renamed from: j */
    public static final EnumC49088lq f195162j = new EnumC49088lq("NEW_FLIGHT_DETAILS", 3, "NEW_FLIGHT_DETAILS");

    /* renamed from: k */
    public static final EnumC49088lq f195163k = new EnumC49088lq("TRAVELERS_PLAYBACK", 4, "TRAVELERS_PLAYBACK");

    /* renamed from: l */
    public static final EnumC49088lq f195164l = new EnumC49088lq("UNKNOWN__", 5, "UNKNOWN__");

    /* renamed from: m */
    public static final /* synthetic */ EnumC49088lq[] f195165m;

    /* renamed from: n */
    public static final /* synthetic */ EnumEntries f195166n;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: BookingServicingExternalComponents.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/lq$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/lq;", "b", "(Ljava/lang/String;)Lmd0/lq;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.lq$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m153403a() {
            return EnumC49088lq.f195158f;
        }

        @NotNull
        /* renamed from: b */
        public final EnumC49088lq m153404b(@NotNull String rawValue) {
            EnumC49088lq next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<EnumC49088lq> it = EnumC49088lq.m153401i().iterator();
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
            EnumC49088lq enumC49088lq = next;
            return enumC49088lq == null ? EnumC49088lq.f195164l : enumC49088lq;
        }

        public Companion() {
        }
    }

    static {
        EnumC49088lq[] enumC49088lqArrM153399a = m153399a();
        f195165m = enumC49088lqArrM153399a;
        f195166n = EnumEntriesKt.m123683a(enumC49088lqArrM153399a);
        INSTANCE = new Companion(null);
        f195158f = new C46474g0("BookingServicingExternalComponents", C41063f.m123530q("ADDITIONAL_INFORMATION", "CURRENT_FLIGHT_DETAILS", "FLIGHT_PRICE_SUMMARY", "NEW_FLIGHT_DETAILS", "TRAVELERS_PLAYBACK"));
    }

    public EnumC49088lq(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC49088lq[] m153399a() {
        return new EnumC49088lq[]{f195159g, f195160h, f195161i, f195162j, f195163k, f195164l};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<EnumC49088lq> m153401i() {
        return f195166n;
    }

    public static EnumC49088lq valueOf(String str) {
        return (EnumC49088lq) Enum.valueOf(EnumC49088lq.class, str);
    }

    public static EnumC49088lq[] values() {
        return (EnumC49088lq[]) f195165m.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
