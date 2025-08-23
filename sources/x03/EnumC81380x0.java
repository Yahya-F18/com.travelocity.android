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
/* compiled from: IdentityAnalyticsPayloadType.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, m122960d2 = {"Lx03/x0;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: x03.x0 */
/* loaded from: classes3.dex */
public final class EnumC81380x0 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f336297f;

    /* renamed from: g */
    public static final EnumC81380x0 f336298g = new EnumC81380x0("EG_CLICK_STREAM", 0, "EG_CLICK_STREAM");

    /* renamed from: h */
    public static final EnumC81380x0 f336299h = new EnumC81380x0("UIS_PRIME", 1, "UIS_PRIME");

    /* renamed from: i */
    public static final EnumC81380x0 f336300i = new EnumC81380x0("UNKNOWN__", 2, "UNKNOWN__");

    /* renamed from: j */
    public static final /* synthetic */ EnumC81380x0[] f336301j;

    /* renamed from: k */
    public static final /* synthetic */ EnumEntries f336302k;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: IdentityAnalyticsPayloadType.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lx03/x0$a;", "", "<init>", "()V", "", "rawValue", "Lx03/x0;", "b", "(Ljava/lang/String;)Lx03/x0;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: x03.x0$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m257334a() {
            return EnumC81380x0.f336297f;
        }

        @NotNull
        /* renamed from: b */
        public final EnumC81380x0 m257335b(@NotNull String rawValue) {
            EnumC81380x0 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<EnumC81380x0> it = EnumC81380x0.m257332i().iterator();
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
            EnumC81380x0 enumC81380x0 = next;
            return enumC81380x0 == null ? EnumC81380x0.f336300i : enumC81380x0;
        }

        public Companion() {
        }
    }

    static {
        EnumC81380x0[] enumC81380x0ArrM257330a = m257330a();
        f336301j = enumC81380x0ArrM257330a;
        f336302k = EnumEntriesKt.m123683a(enumC81380x0ArrM257330a);
        INSTANCE = new Companion(null);
        f336297f = new C46474g0("IdentityAnalyticsPayloadType", C41063f.m123530q("EG_CLICK_STREAM", "UIS_PRIME"));
    }

    public EnumC81380x0(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC81380x0[] m257330a() {
        return new EnumC81380x0[]{f336298g, f336299h, f336300i};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<EnumC81380x0> m257332i() {
        return f336302k;
    }

    public static EnumC81380x0 valueOf(String str) {
        return (EnumC81380x0) Enum.valueOf(EnumC81380x0.class, str);
    }

    public static EnumC81380x0[] values() {
        return (EnumC81380x0[]) f336301j.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
