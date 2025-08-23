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
/* compiled from: BookingServicingFlow.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, m122960d2 = {"Lmd0/cr;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.cr */
/* loaded from: classes17.dex */
public final class EnumC47236cr {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f189341f;

    /* renamed from: g */
    public static final EnumC47236cr f189342g = new EnumC47236cr("INVOLUNTARY", 0, "INVOLUNTARY");

    /* renamed from: h */
    public static final EnumC47236cr f189343h = new EnumC47236cr("VOLUNTARY", 1, "VOLUNTARY");

    /* renamed from: i */
    public static final EnumC47236cr f189344i = new EnumC47236cr("UNKNOWN__", 2, "UNKNOWN__");

    /* renamed from: j */
    public static final /* synthetic */ EnumC47236cr[] f189345j;

    /* renamed from: k */
    public static final /* synthetic */ EnumEntries f189346k;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: BookingServicingFlow.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/cr$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/cr;", "b", "(Ljava/lang/String;)Lmd0/cr;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.cr$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m148464a() {
            return EnumC47236cr.f189341f;
        }

        @NotNull
        /* renamed from: b */
        public final EnumC47236cr m148465b(@NotNull String rawValue) {
            EnumC47236cr next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<EnumC47236cr> it = EnumC47236cr.m148462i().iterator();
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
            EnumC47236cr enumC47236cr = next;
            return enumC47236cr == null ? EnumC47236cr.f189344i : enumC47236cr;
        }

        public Companion() {
        }
    }

    static {
        EnumC47236cr[] enumC47236crArrM148460a = m148460a();
        f189345j = enumC47236crArrM148460a;
        f189346k = EnumEntriesKt.m123683a(enumC47236crArrM148460a);
        INSTANCE = new Companion(null);
        f189341f = new C46474g0("BookingServicingFlow", C41063f.m123530q("INVOLUNTARY", "VOLUNTARY"));
    }

    public EnumC47236cr(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC47236cr[] m148460a() {
        return new EnumC47236cr[]{f189342g, f189343h, f189344i};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<EnumC47236cr> m148462i() {
        return f189346k;
    }

    public static EnumC47236cr valueOf(String str) {
        return (EnumC47236cr) Enum.valueOf(EnumC47236cr.class, str);
    }

    public static EnumC47236cr[] values() {
        return (EnumC47236cr[]) f189345j.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
