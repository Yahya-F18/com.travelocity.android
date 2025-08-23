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
/* compiled from: FlexAlignItems.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, m122960d2 = {"Lmd0/kx0;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "k", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class kx0 {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f194664f;

    /* renamed from: g */
    public static final kx0 f194665g = new kx0("CENTER", 0, "CENTER");

    /* renamed from: h */
    public static final kx0 f194666h = new kx0("END", 1, "END");

    /* renamed from: i */
    public static final kx0 f194667i = new kx0("START", 2, "START");

    /* renamed from: j */
    public static final kx0 f194668j = new kx0("STRETCH", 3, "STRETCH");

    /* renamed from: k */
    public static final kx0 f194669k = new kx0("UNKNOWN__", 4, "UNKNOWN__");

    /* renamed from: l */
    public static final /* synthetic */ kx0[] f194670l;

    /* renamed from: m */
    public static final /* synthetic */ EnumEntries f194671m;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: FlexAlignItems.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/kx0$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/kx0;", "b", "(Ljava/lang/String;)Lmd0/kx0;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.kx0$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m152962a() {
            return kx0.f194664f;
        }

        @NotNull
        /* renamed from: b */
        public final kx0 m152963b(@NotNull String rawValue) {
            kx0 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<kx0> it = kx0.m152960i().iterator();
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
            kx0 kx0Var = next;
            return kx0Var == null ? kx0.f194669k : kx0Var;
        }

        public Companion() {
        }
    }

    static {
        kx0[] kx0VarArrM152958a = m152958a();
        f194670l = kx0VarArrM152958a;
        f194671m = EnumEntriesKt.m123683a(kx0VarArrM152958a);
        INSTANCE = new Companion(null);
        f194664f = new C46474g0("FlexAlignItems", C41063f.m123530q("CENTER", "END", "START", "STRETCH"));
    }

    public kx0(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ kx0[] m152958a() {
        return new kx0[]{f194665g, f194666h, f194667i, f194668j, f194669k};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<kx0> m152960i() {
        return f194671m;
    }

    public static kx0 valueOf(String str) {
        return (kx0) Enum.valueOf(kx0.class, str);
    }

    public static kx0[] values() {
        return (kx0[]) f194670l.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
