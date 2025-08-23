package com.p063eg.shareduicomponents.pricesummary;

import androidx.compose.p019ui.InterfaceC3070c;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PriceSummaryV2.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, m122960d2 = {"Lcom/eg/shareduicomponents/pricesummary/y1;", "", "<init>", "(Ljava/lang/String;I)V", "Landroidx/compose/ui/c$b;", "b", "()Landroidx/compose/ui/c$b;", "d", "e", "pricing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: com.eg.shareduicomponents.pricesummary.y1 */
/* loaded from: classes2.dex */
public final class EnumC9444y1 {

    /* renamed from: d */
    public static final EnumC9444y1 f46094d = new EnumC9444y1("START", 0);

    /* renamed from: e */
    public static final EnumC9444y1 f46095e = new EnumC9444y1("END", 1);

    /* renamed from: f */
    public static final /* synthetic */ EnumC9444y1[] f46096f;

    /* renamed from: g */
    public static final /* synthetic */ EnumEntries f46097g;

    /* compiled from: PriceSummaryV2.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: com.eg.shareduicomponents.pricesummary.y1$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f46098a;

        static {
            int[] iArr = new int[EnumC9444y1.values().length];
            try {
                iArr[EnumC9444y1.f46094d.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC9444y1.f46095e.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f46098a = iArr;
        }
    }

    static {
        EnumC9444y1[] enumC9444y1ArrM36927a = m36927a();
        f46096f = enumC9444y1ArrM36927a;
        f46097g = EnumEntriesKt.m123683a(enumC9444y1ArrM36927a);
    }

    public EnumC9444y1(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC9444y1[] m36927a() {
        return new EnumC9444y1[]{f46094d, f46095e};
    }

    public static EnumC9444y1 valueOf(String str) {
        return (EnumC9444y1) Enum.valueOf(EnumC9444y1.class, str);
    }

    public static EnumC9444y1[] values() {
        return (EnumC9444y1[]) f46096f.clone();
    }

    @NotNull
    /* renamed from: b */
    public final InterfaceC3070c.b m36928b() {
        int i14 = a.f46098a[ordinal()];
        if (i14 == 1) {
            return InterfaceC3070c.INSTANCE.m12808k();
        }
        if (i14 == 2) {
            return InterfaceC3070c.INSTANCE.m12807j();
        }
        throw new NoWhenBranchMatchedException();
    }
}
