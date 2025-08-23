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
/* compiled from: AgencyBusinessModel.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\b¨\u0006\u000e"}, m122960d2 = {"Lmd0/ck;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "i", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.ck */
/* loaded from: classes17.dex */
public final class EnumC47198ck {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f189218f;

    /* renamed from: g */
    public static final EnumC47198ck f189219g = new EnumC47198ck("EXPEDIA_COLLECT", 0, "EXPEDIA_COLLECT");

    /* renamed from: h */
    public static final EnumC47198ck f189220h = new EnumC47198ck("HOTEL_COLLECT", 1, "HOTEL_COLLECT");

    /* renamed from: i */
    public static final EnumC47198ck f189221i = new EnumC47198ck("UNKNOWN__", 2, "UNKNOWN__");

    /* renamed from: j */
    public static final /* synthetic */ EnumC47198ck[] f189222j;

    /* renamed from: k */
    public static final /* synthetic */ EnumEntries f189223k;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: AgencyBusinessModel.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lmd0/ck$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/ck;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Lmd0/ck;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.ck$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final EnumC47198ck m148359a(@NotNull String rawValue) {
            EnumC47198ck next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<EnumC47198ck> it = EnumC47198ck.m148357b().iterator();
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
            EnumC47198ck enumC47198ck = next;
            return enumC47198ck == null ? EnumC47198ck.f189221i : enumC47198ck;
        }

        public Companion() {
        }
    }

    static {
        EnumC47198ck[] enumC47198ckArrM148356a = m148356a();
        f189222j = enumC47198ckArrM148356a;
        f189223k = EnumEntriesKt.m123683a(enumC47198ckArrM148356a);
        INSTANCE = new Companion(null);
        f189218f = new C46474g0("AgencyBusinessModel", C41063f.m123530q("EXPEDIA_COLLECT", "HOTEL_COLLECT"));
    }

    public EnumC47198ck(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC47198ck[] m148356a() {
        return new EnumC47198ck[]{f189219g, f189220h, f189221i};
    }

    @NotNull
    /* renamed from: b */
    public static EnumEntries<EnumC47198ck> m148357b() {
        return f189223k;
    }

    public static EnumC47198ck valueOf(String str) {
        return (EnumC47198ck) Enum.valueOf(EnumC47198ck.class, str);
    }

    public static EnumC47198ck[] values() {
        return (EnumC47198ck[]) f189222j.clone();
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
