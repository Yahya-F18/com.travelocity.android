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
/* compiled from: AuthenticationState.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\bj\u0002\b\u000e¨\u0006\u000f"}, m122960d2 = {"Lx03/e;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "i", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "j", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: x03.e */
/* loaded from: classes3.dex */
public final class EnumC81284e {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f335685f;

    /* renamed from: g */
    public static final EnumC81284e f335686g = new EnumC81284e("ANONYMOUS", 0, "ANONYMOUS");

    /* renamed from: h */
    public static final EnumC81284e f335687h = new EnumC81284e("AUTHENTICATED", 1, "AUTHENTICATED");

    /* renamed from: i */
    public static final EnumC81284e f335688i = new EnumC81284e("IDENTIFIED", 2, "IDENTIFIED");

    /* renamed from: j */
    public static final EnumC81284e f335689j = new EnumC81284e("UNKNOWN__", 3, "UNKNOWN__");

    /* renamed from: k */
    public static final /* synthetic */ EnumC81284e[] f335690k;

    /* renamed from: l */
    public static final /* synthetic */ EnumEntries f335691l;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: AuthenticationState.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lx03/e$a;", "", "<init>", "()V", "", "rawValue", "Lx03/e;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Lx03/e;", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: x03.e$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final EnumC81284e m257033a(@NotNull String rawValue) {
            EnumC81284e next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<EnumC81284e> it = EnumC81284e.m257031b().iterator();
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
            EnumC81284e enumC81284e = next;
            return enumC81284e == null ? EnumC81284e.f335689j : enumC81284e;
        }

        public Companion() {
        }
    }

    static {
        EnumC81284e[] enumC81284eArrM257030a = m257030a();
        f335690k = enumC81284eArrM257030a;
        f335691l = EnumEntriesKt.m123683a(enumC81284eArrM257030a);
        INSTANCE = new Companion(null);
        f335685f = new C46474g0("AuthenticationState", C41063f.m123530q("ANONYMOUS", "AUTHENTICATED", "IDENTIFIED"));
    }

    public EnumC81284e(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC81284e[] m257030a() {
        return new EnumC81284e[]{f335686g, f335687h, f335688i, f335689j};
    }

    @NotNull
    /* renamed from: b */
    public static EnumEntries<EnumC81284e> m257031b() {
        return f335691l;
    }

    public static EnumC81284e valueOf(String str) {
        return (EnumC81284e) Enum.valueOf(EnumC81284e.class, str);
    }

    public static EnumC81284e[] values() {
        return (EnumC81284e[]) f335690k.clone();
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
