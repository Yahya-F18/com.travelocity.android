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
/* compiled from: IdentitySocialButtonType.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, m122960d2 = {"Lx03/a2;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: x03.a2 */
/* loaded from: classes3.dex */
public final class EnumC81267a2 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f335582f;

    /* renamed from: g */
    public static final EnumC81267a2 f335583g = new EnumC81267a2("PRIMARY", 0, "PRIMARY");

    /* renamed from: h */
    public static final EnumC81267a2 f335584h = new EnumC81267a2("SECONDARY", 1, "SECONDARY");

    /* renamed from: i */
    public static final EnumC81267a2 f335585i = new EnumC81267a2("UNKNOWN__", 2, "UNKNOWN__");

    /* renamed from: j */
    public static final /* synthetic */ EnumC81267a2[] f335586j;

    /* renamed from: k */
    public static final /* synthetic */ EnumEntries f335587k;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: IdentitySocialButtonType.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lx03/a2$a;", "", "<init>", "()V", "", "rawValue", "Lx03/a2;", "b", "(Ljava/lang/String;)Lx03/a2;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: x03.a2$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m256956a() {
            return EnumC81267a2.f335582f;
        }

        @NotNull
        /* renamed from: b */
        public final EnumC81267a2 m256957b(@NotNull String rawValue) {
            EnumC81267a2 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<EnumC81267a2> it = EnumC81267a2.m256954i().iterator();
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
            EnumC81267a2 enumC81267a2 = next;
            return enumC81267a2 == null ? EnumC81267a2.f335585i : enumC81267a2;
        }

        public Companion() {
        }
    }

    static {
        EnumC81267a2[] enumC81267a2ArrM256952a = m256952a();
        f335586j = enumC81267a2ArrM256952a;
        f335587k = EnumEntriesKt.m123683a(enumC81267a2ArrM256952a);
        INSTANCE = new Companion(null);
        f335582f = new C46474g0("IdentitySocialButtonType", C41063f.m123530q("PRIMARY", "SECONDARY"));
    }

    public EnumC81267a2(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC81267a2[] m256952a() {
        return new EnumC81267a2[]{f335583g, f335584h, f335585i};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<EnumC81267a2> m256954i() {
        return f335587k;
    }

    public static EnumC81267a2 valueOf(String str) {
        return (EnumC81267a2) Enum.valueOf(EnumC81267a2.class, str);
    }

    public static EnumC81267a2[] values() {
        return (EnumC81267a2[]) f335586j.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
