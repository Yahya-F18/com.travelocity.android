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
/* compiled from: AvatarSize.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, m122960d2 = {"Lmd0/vm;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "k", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.vm */
/* loaded from: classes17.dex */
public final class EnumC51124vm {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f204858f;

    /* renamed from: g */
    public static final EnumC51124vm f204859g = new EnumC51124vm("LARGE", 0, "LARGE");

    /* renamed from: h */
    public static final EnumC51124vm f204860h = new EnumC51124vm("MEDIUM", 1, "MEDIUM");

    /* renamed from: i */
    public static final EnumC51124vm f204861i = new EnumC51124vm("SMALL", 2, "SMALL");

    /* renamed from: j */
    public static final EnumC51124vm f204862j = new EnumC51124vm("XLARGE", 3, "XLARGE");

    /* renamed from: k */
    public static final EnumC51124vm f204863k = new EnumC51124vm("UNKNOWN__", 4, "UNKNOWN__");

    /* renamed from: l */
    public static final /* synthetic */ EnumC51124vm[] f204864l;

    /* renamed from: m */
    public static final /* synthetic */ EnumEntries f204865m;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: AvatarSize.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/vm$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/vm;", "b", "(Ljava/lang/String;)Lmd0/vm;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.vm$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m161252a() {
            return EnumC51124vm.f204858f;
        }

        @NotNull
        /* renamed from: b */
        public final EnumC51124vm m161253b(@NotNull String rawValue) {
            EnumC51124vm next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<EnumC51124vm> it = EnumC51124vm.m161250i().iterator();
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
            EnumC51124vm enumC51124vm = next;
            return enumC51124vm == null ? EnumC51124vm.f204863k : enumC51124vm;
        }

        public Companion() {
        }
    }

    static {
        EnumC51124vm[] enumC51124vmArrM161248a = m161248a();
        f204864l = enumC51124vmArrM161248a;
        f204865m = EnumEntriesKt.m123683a(enumC51124vmArrM161248a);
        INSTANCE = new Companion(null);
        f204858f = new C46474g0("AvatarSize", C41063f.m123530q("LARGE", "MEDIUM", "SMALL", "XLARGE"));
    }

    public EnumC51124vm(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC51124vm[] m161248a() {
        return new EnumC51124vm[]{f204859g, f204860h, f204861i, f204862j, f204863k};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<EnumC51124vm> m161250i() {
        return f204865m;
    }

    public static EnumC51124vm valueOf(String str) {
        return (EnumC51124vm) Enum.valueOf(EnumC51124vm.class, str);
    }

    public static EnumC51124vm[] values() {
        return (EnumC51124vm[]) f204864l.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
