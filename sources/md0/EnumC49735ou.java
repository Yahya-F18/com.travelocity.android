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
/* compiled from: BusinessModelType.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, m122960d2 = {"Lmd0/ou;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.ou */
/* loaded from: classes17.dex */
public final class EnumC49735ou {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f197264f;

    /* renamed from: g */
    public static final EnumC49735ou f197265g = new EnumC49735ou("EXPEDIA_COLLECT", 0, "EXPEDIA_COLLECT");

    /* renamed from: h */
    public static final EnumC49735ou f197266h = new EnumC49735ou("HOTEL_COLLECT", 1, "HOTEL_COLLECT");

    /* renamed from: i */
    public static final EnumC49735ou f197267i = new EnumC49735ou("UNKNOWN__", 2, "UNKNOWN__");

    /* renamed from: j */
    public static final /* synthetic */ EnumC49735ou[] f197268j;

    /* renamed from: k */
    public static final /* synthetic */ EnumEntries f197269k;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: BusinessModelType.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/ou$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/ou;", "b", "(Ljava/lang/String;)Lmd0/ou;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.ou$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m155221a() {
            return EnumC49735ou.f197264f;
        }

        @NotNull
        /* renamed from: b */
        public final EnumC49735ou m155222b(@NotNull String rawValue) {
            EnumC49735ou next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<EnumC49735ou> it = EnumC49735ou.m155219i().iterator();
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
            EnumC49735ou enumC49735ou = next;
            return enumC49735ou == null ? EnumC49735ou.f197267i : enumC49735ou;
        }

        public Companion() {
        }
    }

    static {
        EnumC49735ou[] enumC49735ouArrM155217a = m155217a();
        f197268j = enumC49735ouArrM155217a;
        f197269k = EnumEntriesKt.m123683a(enumC49735ouArrM155217a);
        INSTANCE = new Companion(null);
        f197264f = new C46474g0("BusinessModelType", C41063f.m123530q("EXPEDIA_COLLECT", "HOTEL_COLLECT"));
    }

    public EnumC49735ou(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC49735ou[] m155217a() {
        return new EnumC49735ou[]{f197265g, f197266h, f197267i};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<EnumC49735ou> m155219i() {
        return f197269k;
    }

    public static EnumC49735ou valueOf(String str) {
        return (EnumC49735ou) Enum.valueOf(EnumC49735ou.class, str);
    }

    public static EnumC49735ou[] values() {
        return (EnumC49735ou[]) f197268j.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
