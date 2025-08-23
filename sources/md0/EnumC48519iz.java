package md0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.C46474g0;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ChannelType.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/iz;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "i", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.iz */
/* loaded from: classes17.dex */
public final class EnumC48519iz {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f193237f;

    /* renamed from: g */
    public static final EnumC48519iz f193238g = new EnumC48519iz("VIRTUAL_AGENT", 0, "VIRTUAL_AGENT");

    /* renamed from: h */
    public static final EnumC48519iz f193239h = new EnumC48519iz("UNKNOWN__", 1, "UNKNOWN__");

    /* renamed from: i */
    public static final /* synthetic */ EnumC48519iz[] f193240i;

    /* renamed from: j */
    public static final /* synthetic */ EnumEntries f193241j;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: ChannelType.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lmd0/iz$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/iz;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Lmd0/iz;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.iz$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final EnumC48519iz m151860a(@NotNull String rawValue) {
            EnumC48519iz next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<EnumC48519iz> it = EnumC48519iz.m151858b().iterator();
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
            EnumC48519iz enumC48519iz = next;
            return enumC48519iz == null ? EnumC48519iz.f193239h : enumC48519iz;
        }

        public Companion() {
        }
    }

    static {
        EnumC48519iz[] enumC48519izArrM151857a = m151857a();
        f193240i = enumC48519izArrM151857a;
        f193241j = EnumEntriesKt.m123683a(enumC48519izArrM151857a);
        INSTANCE = new Companion(null);
        f193237f = new C46474g0("ChannelType", C41062e.m123518e("VIRTUAL_AGENT"));
    }

    public EnumC48519iz(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC48519iz[] m151857a() {
        return new EnumC48519iz[]{f193238g, f193239h};
    }

    @NotNull
    /* renamed from: b */
    public static EnumEntries<EnumC48519iz> m151858b() {
        return f193241j;
    }

    public static EnumC48519iz valueOf(String str) {
        return (EnumC48519iz) Enum.valueOf(EnumC48519iz.class, str);
    }

    public static EnumC48519iz[] values() {
        return (EnumC48519iz[]) f193240i.clone();
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
