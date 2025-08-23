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
/* compiled from: CarAccessorySelectionState.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, m122960d2 = {"Lmd0/zu;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.zu */
/* loaded from: classes17.dex */
public final class EnumC52003zu {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f207885f;

    /* renamed from: g */
    public static final EnumC52003zu f207886g = new EnumC52003zu("NOT_SELECTED", 0, "NOT_SELECTED");

    /* renamed from: h */
    public static final EnumC52003zu f207887h = new EnumC52003zu("SELECTED", 1, "SELECTED");

    /* renamed from: i */
    public static final EnumC52003zu f207888i = new EnumC52003zu("UNKNOWN__", 2, "UNKNOWN__");

    /* renamed from: j */
    public static final /* synthetic */ EnumC52003zu[] f207889j;

    /* renamed from: k */
    public static final /* synthetic */ EnumEntries f207890k;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: CarAccessorySelectionState.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/zu$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/zu;", "b", "(Ljava/lang/String;)Lmd0/zu;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.zu$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m163599a() {
            return EnumC52003zu.f207885f;
        }

        @NotNull
        /* renamed from: b */
        public final EnumC52003zu m163600b(@NotNull String rawValue) {
            EnumC52003zu next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<EnumC52003zu> it = EnumC52003zu.m163597i().iterator();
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
            EnumC52003zu enumC52003zu = next;
            return enumC52003zu == null ? EnumC52003zu.f207888i : enumC52003zu;
        }

        public Companion() {
        }
    }

    static {
        EnumC52003zu[] enumC52003zuArrM163595a = m163595a();
        f207889j = enumC52003zuArrM163595a;
        f207890k = EnumEntriesKt.m123683a(enumC52003zuArrM163595a);
        INSTANCE = new Companion(null);
        f207885f = new C46474g0("CarAccessorySelectionState", C41063f.m123530q("NOT_SELECTED", "SELECTED"));
    }

    public EnumC52003zu(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC52003zu[] m163595a() {
        return new EnumC52003zu[]{f207886g, f207887h, f207888i};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<EnumC52003zu> m163597i() {
        return f207890k;
    }

    public static EnumC52003zu valueOf(String str) {
        return (EnumC52003zu) Enum.valueOf(EnumC52003zu.class, str);
    }

    public static EnumC52003zu[] values() {
        return (EnumC52003zu[]) f207889j.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
