package al2;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import md3.AbstractC52073a;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: LodgingInstallmentPlanSize.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, m122960d2 = {"Lal2/e;", "", "<init>", "(Ljava/lang/String;I)V", "Lmd3/a;", "b", "()Lmd3/a;", "d", "e", "pricing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: al2.e */
/* loaded from: classes2.dex */
public final class EnumC1326e {

    /* renamed from: d */
    public static final EnumC1326e f6651d = new EnumC1326e("PRICE_SUMMARY", 0);

    /* renamed from: e */
    public static final EnumC1326e f6652e = new EnumC1326e("ETP", 1);

    /* renamed from: f */
    public static final /* synthetic */ EnumC1326e[] f6653f;

    /* renamed from: g */
    public static final /* synthetic */ EnumEntries f6654g;

    /* compiled from: LodgingInstallmentPlanSize.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: al2.e$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f6655a;

        static {
            int[] iArr = new int[EnumC1326e.values().length];
            try {
                iArr[EnumC1326e.f6651d.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC1326e.f6652e.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f6655a = iArr;
        }
    }

    static {
        EnumC1326e[] enumC1326eArrM4256a = m4256a();
        f6653f = enumC1326eArrM4256a;
        f6654g = EnumEntriesKt.m123683a(enumC1326eArrM4256a);
    }

    public EnumC1326e(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC1326e[] m4256a() {
        return new EnumC1326e[]{f6651d, f6652e};
    }

    public static EnumC1326e valueOf(String str) {
        return (EnumC1326e) Enum.valueOf(EnumC1326e.class, str);
    }

    public static EnumC1326e[] values() {
        return (EnumC1326e[]) f6653f.clone();
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC52073a m4257b() {
        int i14 = a.f6655a[ordinal()];
        if (i14 == 1) {
            return new AbstractC52073a.d(null, null, 0, null, 15, null);
        }
        if (i14 == 2) {
            return new AbstractC52073a.b(null, null, 0, null, 15, null);
        }
        throw new NoWhenBranchMatchedException();
    }
}
