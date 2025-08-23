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
/* compiled from: AncillaryShoppingPath.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\bj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, m122960d2 = {"Lmd0/zk;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "i", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "j", "k", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.zk */
/* loaded from: classes17.dex */
public final class EnumC51946zk {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f207677f;

    /* renamed from: g */
    public static final EnumC51946zk f207678g = new EnumC51946zk("PACKAGE_INFOSITE", 0, "PACKAGE_INFOSITE");

    /* renamed from: h */
    public static final EnumC51946zk f207679h = new EnumC51946zk("PACKAGE_TRIPS", 1, "PACKAGE_TRIPS");

    /* renamed from: i */
    public static final EnumC51946zk f207680i = new EnumC51946zk("STANDALONE_INFOSITE", 2, "STANDALONE_INFOSITE");

    /* renamed from: j */
    public static final EnumC51946zk f207681j = new EnumC51946zk("STANDALONE_TRIPS", 3, "STANDALONE_TRIPS");

    /* renamed from: k */
    public static final EnumC51946zk f207682k = new EnumC51946zk("UNKNOWN__", 4, "UNKNOWN__");

    /* renamed from: l */
    public static final /* synthetic */ EnumC51946zk[] f207683l;

    /* renamed from: m */
    public static final /* synthetic */ EnumEntries f207684m;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: AncillaryShoppingPath.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lmd0/zk$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/zk;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Lmd0/zk;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.zk$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final EnumC51946zk m163437a(@NotNull String rawValue) {
            EnumC51946zk next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<EnumC51946zk> it = EnumC51946zk.m163435b().iterator();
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
            EnumC51946zk enumC51946zk = next;
            return enumC51946zk == null ? EnumC51946zk.f207682k : enumC51946zk;
        }

        public Companion() {
        }
    }

    static {
        EnumC51946zk[] enumC51946zkArrM163434a = m163434a();
        f207683l = enumC51946zkArrM163434a;
        f207684m = EnumEntriesKt.m123683a(enumC51946zkArrM163434a);
        INSTANCE = new Companion(null);
        f207677f = new C46474g0("AncillaryShoppingPath", C41063f.m123530q("PACKAGE_INFOSITE", "PACKAGE_TRIPS", "STANDALONE_INFOSITE", "STANDALONE_TRIPS"));
    }

    public EnumC51946zk(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC51946zk[] m163434a() {
        return new EnumC51946zk[]{f207678g, f207679h, f207680i, f207681j, f207682k};
    }

    @NotNull
    /* renamed from: b */
    public static EnumEntries<EnumC51946zk> m163435b() {
        return f207684m;
    }

    public static EnumC51946zk valueOf(String str) {
        return (EnumC51946zk) Enum.valueOf(EnumC51946zk.class, str);
    }

    public static EnumC51946zk[] values() {
        return (EnumC51946zk[]) f207683l.clone();
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
