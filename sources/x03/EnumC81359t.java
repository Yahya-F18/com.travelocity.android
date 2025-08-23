package x03;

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
/* compiled from: EGDSIconPosition.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, m122960d2 = {"Lx03/t;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: x03.t */
/* loaded from: classes3.dex */
public final class EnumC81359t {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f336049f;

    /* renamed from: g */
    public static final EnumC81359t f336050g = new EnumC81359t("LEADING", 0, "LEADING");

    /* renamed from: h */
    public static final EnumC81359t f336051h = new EnumC81359t("TRAILING", 1, "TRAILING");

    /* renamed from: i */
    public static final EnumC81359t f336052i = new EnumC81359t("UNKNOWN__", 2, "UNKNOWN__");

    /* renamed from: j */
    public static final /* synthetic */ EnumC81359t[] f336053j;

    /* renamed from: k */
    public static final /* synthetic */ EnumEntries f336054k;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: EGDSIconPosition.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lx03/t$a;", "", "<init>", "()V", "", "rawValue", "Lx03/t;", "b", "(Ljava/lang/String;)Lx03/t;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: x03.t$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m257276a() {
            return EnumC81359t.f336049f;
        }

        @NotNull
        /* renamed from: b */
        public final EnumC81359t m257277b(@NotNull String rawValue) {
            EnumC81359t next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<EnumC81359t> it = EnumC81359t.m257274i().iterator();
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
            EnumC81359t enumC81359t = next;
            return enumC81359t == null ? EnumC81359t.f336052i : enumC81359t;
        }

        public Companion() {
        }
    }

    static {
        EnumC81359t[] enumC81359tArrM257272a = m257272a();
        f336053j = enumC81359tArrM257272a;
        f336054k = EnumEntriesKt.m123683a(enumC81359tArrM257272a);
        INSTANCE = new Companion(null);
        f336049f = new C46474g0("EGDSIconPosition", C41063f.m123530q("LEADING", "TRAILING"));
    }

    public EnumC81359t(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC81359t[] m257272a() {
        return new EnumC81359t[]{f336050g, f336051h, f336052i};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<EnumC81359t> m257274i() {
        return f336054k;
    }

    public static EnumC81359t valueOf(String str) {
        return (EnumC81359t) Enum.valueOf(EnumC81359t.class, str);
    }

    public static EnumC81359t[] values() {
        return (EnumC81359t[]) f336053j.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
