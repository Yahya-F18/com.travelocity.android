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
/* compiled from: ButtonType.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, m122960d2 = {"Lmd0/ru;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.ru */
/* loaded from: classes17.dex */
public final class EnumC50355ru {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f199391f;

    /* renamed from: g */
    public static final EnumC50355ru f199392g = new EnumC50355ru("PRIMARY", 0, "PRIMARY");

    /* renamed from: h */
    public static final EnumC50355ru f199393h = new EnumC50355ru("SECONDARY", 1, "SECONDARY");

    /* renamed from: i */
    public static final EnumC50355ru f199394i = new EnumC50355ru("TERTIARY", 2, "TERTIARY");

    /* renamed from: j */
    public static final EnumC50355ru f199395j = new EnumC50355ru("UNKNOWN__", 3, "UNKNOWN__");

    /* renamed from: k */
    public static final /* synthetic */ EnumC50355ru[] f199396k;

    /* renamed from: l */
    public static final /* synthetic */ EnumEntries f199397l;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* compiled from: ButtonType.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/ru$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/ru;", "b", "(Ljava/lang/String;)Lmd0/ru;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.ru$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m156969a() {
            return EnumC50355ru.f199391f;
        }

        @NotNull
        /* renamed from: b */
        public final EnumC50355ru m156970b(@NotNull String rawValue) {
            EnumC50355ru next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<EnumC50355ru> it = EnumC50355ru.m156967i().iterator();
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
            EnumC50355ru enumC50355ru = next;
            return enumC50355ru == null ? EnumC50355ru.f199395j : enumC50355ru;
        }

        public Companion() {
        }
    }

    static {
        EnumC50355ru[] enumC50355ruArrM156965a = m156965a();
        f199396k = enumC50355ruArrM156965a;
        f199397l = EnumEntriesKt.m123683a(enumC50355ruArrM156965a);
        INSTANCE = new Companion(null);
        f199391f = new C46474g0("ButtonType", C41063f.m123530q("PRIMARY", "SECONDARY", "TERTIARY"));
    }

    public EnumC50355ru(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC50355ru[] m156965a() {
        return new EnumC50355ru[]{f199392g, f199393h, f199394i, f199395j};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<EnumC50355ru> m156967i() {
        return f199397l;
    }

    public static EnumC50355ru valueOf(String str) {
        return (EnumC50355ru) Enum.valueOf(EnumC50355ru.class, str);
    }

    public static EnumC50355ru[] values() {
        return (EnumC50355ru[]) f199396k.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
