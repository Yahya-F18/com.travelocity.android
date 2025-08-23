package md0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Iterator;
import kotlin.Deprecated;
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
/* compiled from: BookingServicingPath.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, m122960d2 = {"Lmd0/gs;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.gs */
/* loaded from: classes17.dex */
public final class EnumC48067gs {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f191875f;

    /* renamed from: g */
    @Deprecated
    public static final EnumC48067gs f191876g = new EnumC48067gs("ACCEPT", 0, "ACCEPT");

    /* renamed from: h */
    @Deprecated
    public static final EnumC48067gs f191877h = new EnumC48067gs("CANCEL", 1, "CANCEL");

    /* renamed from: i */
    @Deprecated
    public static final EnumC48067gs f191878i = new EnumC48067gs("CHANGE", 2, "CHANGE");

    /* renamed from: j */
    public static final EnumC48067gs f191879j = new EnumC48067gs("UNKNOWN__", 3, "UNKNOWN__");

    /* renamed from: k */
    public static final /* synthetic */ EnumC48067gs[] f191880k;

    /* renamed from: l */
    public static final /* synthetic */ EnumEntries f191881l;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: BookingServicingPath.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/gs$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/gs;", "b", "(Ljava/lang/String;)Lmd0/gs;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.gs$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m150684a() {
            return EnumC48067gs.f191875f;
        }

        @NotNull
        /* renamed from: b */
        public final EnumC48067gs m150685b(@NotNull String rawValue) {
            EnumC48067gs next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<EnumC48067gs> it = EnumC48067gs.m150682i().iterator();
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
            EnumC48067gs enumC48067gs = next;
            return enumC48067gs == null ? EnumC48067gs.f191879j : enumC48067gs;
        }

        public Companion() {
        }
    }

    static {
        EnumC48067gs[] enumC48067gsArrM150680a = m150680a();
        f191880k = enumC48067gsArrM150680a;
        f191881l = EnumEntriesKt.m123683a(enumC48067gsArrM150680a);
        INSTANCE = new Companion(null);
        f191875f = new C46474g0("BookingServicingPath", C41063f.m123530q("ACCEPT", "CANCEL", "CHANGE"));
    }

    public EnumC48067gs(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC48067gs[] m150680a() {
        return new EnumC48067gs[]{f191876g, f191877h, f191878i, f191879j};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<EnumC48067gs> m150682i() {
        return f191881l;
    }

    public static EnumC48067gs valueOf(String str) {
        return (EnumC48067gs) Enum.valueOf(EnumC48067gs.class, str);
    }

    public static EnumC48067gs[] values() {
        return (EnumC48067gs[]) f191880k.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
