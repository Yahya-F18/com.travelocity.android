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
/* compiled from: BookingServicingLinkTarget.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, m122960d2 = {"Lmd0/vr;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.vr */
/* loaded from: classes17.dex */
public final class EnumC51153vr {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f204991f;

    /* renamed from: g */
    public static final EnumC51153vr f204992g = new EnumC51153vr("EXTERNAL", 0, "EXTERNAL");

    /* renamed from: h */
    public static final EnumC51153vr f204993h = new EnumC51153vr("INTERNAL", 1, "INTERNAL");

    /* renamed from: i */
    public static final EnumC51153vr f204994i = new EnumC51153vr("UNKNOWN__", 2, "UNKNOWN__");

    /* renamed from: j */
    public static final /* synthetic */ EnumC51153vr[] f204995j;

    /* renamed from: k */
    public static final /* synthetic */ EnumEntries f204996k;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: BookingServicingLinkTarget.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/vr$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/vr;", "b", "(Ljava/lang/String;)Lmd0/vr;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.vr$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m161347a() {
            return EnumC51153vr.f204991f;
        }

        @NotNull
        /* renamed from: b */
        public final EnumC51153vr m161348b(@NotNull String rawValue) {
            EnumC51153vr next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<EnumC51153vr> it = EnumC51153vr.m161345i().iterator();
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
            EnumC51153vr enumC51153vr = next;
            return enumC51153vr == null ? EnumC51153vr.f204994i : enumC51153vr;
        }

        public Companion() {
        }
    }

    static {
        EnumC51153vr[] enumC51153vrArrM161343a = m161343a();
        f204995j = enumC51153vrArrM161343a;
        f204996k = EnumEntriesKt.m123683a(enumC51153vrArrM161343a);
        INSTANCE = new Companion(null);
        f204991f = new C46474g0("BookingServicingLinkTarget", C41063f.m123530q("EXTERNAL", "INTERNAL"));
    }

    public EnumC51153vr(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC51153vr[] m161343a() {
        return new EnumC51153vr[]{f204992g, f204993h, f204994i};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<EnumC51153vr> m161345i() {
        return f204996k;
    }

    public static EnumC51153vr valueOf(String str) {
        return (EnumC51153vr) Enum.valueOf(EnumC51153vr.class, str);
    }

    public static EnumC51153vr[] values() {
        return (EnumC51153vr[]) f204995j.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
