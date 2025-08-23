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
/* compiled from: Alignment.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, m122960d2 = {"Lx03/a;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: x03.a */
/* loaded from: classes3.dex */
public final class EnumC81264a {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f335560f;

    /* renamed from: g */
    public static final EnumC81264a f335561g = new EnumC81264a("CENTER", 0, "CENTER");

    /* renamed from: h */
    public static final EnumC81264a f335562h = new EnumC81264a("LEFT", 1, "LEFT");

    /* renamed from: i */
    public static final EnumC81264a f335563i = new EnumC81264a("RIGHT", 2, "RIGHT");

    /* renamed from: j */
    public static final EnumC81264a f335564j = new EnumC81264a("UNKNOWN__", 3, "UNKNOWN__");

    /* renamed from: k */
    public static final /* synthetic */ EnumC81264a[] f335565k;

    /* renamed from: l */
    public static final /* synthetic */ EnumEntries f335566l;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: Alignment.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lx03/a$a;", "", "<init>", "()V", "", "rawValue", "Lx03/a;", "b", "(Ljava/lang/String;)Lx03/a;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: x03.a$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m256942a() {
            return EnumC81264a.f335560f;
        }

        @NotNull
        /* renamed from: b */
        public final EnumC81264a m256943b(@NotNull String rawValue) {
            EnumC81264a next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<EnumC81264a> it = EnumC81264a.m256940i().iterator();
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
            EnumC81264a enumC81264a = next;
            return enumC81264a == null ? EnumC81264a.f335564j : enumC81264a;
        }

        public Companion() {
        }
    }

    static {
        EnumC81264a[] enumC81264aArrM256938a = m256938a();
        f335565k = enumC81264aArrM256938a;
        f335566l = EnumEntriesKt.m123683a(enumC81264aArrM256938a);
        INSTANCE = new Companion(null);
        f335560f = new C46474g0("Alignment", C41063f.m123530q("CENTER", "LEFT", "RIGHT"));
    }

    public EnumC81264a(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC81264a[] m256938a() {
        return new EnumC81264a[]{f335561g, f335562h, f335563i, f335564j};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<EnumC81264a> m256940i() {
        return f335566l;
    }

    public static EnumC81264a valueOf(String str) {
        return (EnumC81264a) Enum.valueOf(EnumC81264a.class, str);
    }

    public static EnumC81264a[] values() {
        return (EnumC81264a[]) f335565k.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
