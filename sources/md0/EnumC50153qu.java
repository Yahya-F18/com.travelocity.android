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
/* compiled from: ButtonSourceType.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, m122960d2 = {"Lmd0/qu;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.qu */
/* loaded from: classes17.dex */
public final class EnumC50153qu {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f198607f;

    /* renamed from: g */
    public static final EnumC50153qu f198608g = new EnumC50153qu("SCRIPT", 0, "SCRIPT");

    /* renamed from: h */
    public static final EnumC50153qu f198609h = new EnumC50153qu("URL", 1, "URL");

    /* renamed from: i */
    public static final EnumC50153qu f198610i = new EnumC50153qu("UNKNOWN__", 2, "UNKNOWN__");

    /* renamed from: j */
    public static final /* synthetic */ EnumC50153qu[] f198611j;

    /* renamed from: k */
    public static final /* synthetic */ EnumEntries f198612k;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: ButtonSourceType.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/qu$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/qu;", "b", "(Ljava/lang/String;)Lmd0/qu;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.qu$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m156392a() {
            return EnumC50153qu.f198607f;
        }

        @NotNull
        /* renamed from: b */
        public final EnumC50153qu m156393b(@NotNull String rawValue) {
            EnumC50153qu next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<EnumC50153qu> it = EnumC50153qu.m156390i().iterator();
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
            EnumC50153qu enumC50153qu = next;
            return enumC50153qu == null ? EnumC50153qu.f198610i : enumC50153qu;
        }

        public Companion() {
        }
    }

    static {
        EnumC50153qu[] enumC50153quArrM156388a = m156388a();
        f198611j = enumC50153quArrM156388a;
        f198612k = EnumEntriesKt.m123683a(enumC50153quArrM156388a);
        INSTANCE = new Companion(null);
        f198607f = new C46474g0("ButtonSourceType", C41063f.m123530q("SCRIPT", "URL"));
    }

    public EnumC50153qu(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC50153qu[] m156388a() {
        return new EnumC50153qu[]{f198608g, f198609h, f198610i};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<EnumC50153qu> m156390i() {
        return f198612k;
    }

    public static EnumC50153qu valueOf(String str) {
        return (EnumC50153qu) Enum.valueOf(EnumC50153qu.class, str);
    }

    public static EnumC50153qu[] values() {
        return (EnumC50153qu[]) f198611j.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
