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
/* compiled from: EGDSCheckBoxState.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, m122960d2 = {"Lx03/p;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: x03.p */
/* loaded from: classes3.dex */
public final class EnumC81339p {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f335980f;

    /* renamed from: g */
    public static final EnumC81339p f335981g = new EnumC81339p("CHECKED", 0, "CHECKED");

    /* renamed from: h */
    public static final EnumC81339p f335982h = new EnumC81339p("INDETERMINATE", 1, "INDETERMINATE");

    /* renamed from: i */
    public static final EnumC81339p f335983i = new EnumC81339p("UNCHECKED", 2, "UNCHECKED");

    /* renamed from: j */
    public static final EnumC81339p f335984j = new EnumC81339p("UNKNOWN__", 3, "UNKNOWN__");

    /* renamed from: k */
    public static final /* synthetic */ EnumC81339p[] f335985k;

    /* renamed from: l */
    public static final /* synthetic */ EnumEntries f335986l;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: EGDSCheckBoxState.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lx03/p$a;", "", "<init>", "()V", "", "rawValue", "Lx03/p;", "b", "(Ljava/lang/String;)Lx03/p;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: x03.p$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m257224a() {
            return EnumC81339p.f335980f;
        }

        @NotNull
        /* renamed from: b */
        public final EnumC81339p m257225b(@NotNull String rawValue) {
            EnumC81339p next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<EnumC81339p> it = EnumC81339p.m257222i().iterator();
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
            EnumC81339p enumC81339p = next;
            return enumC81339p == null ? EnumC81339p.f335984j : enumC81339p;
        }

        public Companion() {
        }
    }

    static {
        EnumC81339p[] enumC81339pArrM257220a = m257220a();
        f335985k = enumC81339pArrM257220a;
        f335986l = EnumEntriesKt.m123683a(enumC81339pArrM257220a);
        INSTANCE = new Companion(null);
        f335980f = new C46474g0("EGDSCheckBoxState", C41063f.m123530q("CHECKED", "INDETERMINATE", "UNCHECKED"));
    }

    public EnumC81339p(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC81339p[] m257220a() {
        return new EnumC81339p[]{f335981g, f335982h, f335983i, f335984j};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<EnumC81339p> m257222i() {
        return f335986l;
    }

    public static EnumC81339p valueOf(String str) {
        return (EnumC81339p) Enum.valueOf(EnumC81339p.class, str);
    }

    public static EnumC81339p[] values() {
        return (EnumC81339p[]) f335985k.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
