package com.p063eg.shareduicomponents.pricesummary;

import com.expedia.analytics.clickstream.ClickstreamConstants;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PriceSummaryV2.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, m122960d2 = {"Lcom/eg/shareduicomponents/pricesummary/v1;", "", "<init>", "(Ljava/lang/String;I)V", "", "b", "()Ljava/lang/String;", "d", "e", "pricing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: com.eg.shareduicomponents.pricesummary.v1 */
/* loaded from: classes2.dex */
public final class EnumC9432v1 {

    /* renamed from: d */
    public static final EnumC9432v1 f46059d = new EnumC9432v1("SRP", 0);

    /* renamed from: e */
    public static final EnumC9432v1 f46060e = new EnumC9432v1("PDP", 1);

    /* renamed from: f */
    public static final /* synthetic */ EnumC9432v1[] f46061f;

    /* renamed from: g */
    public static final /* synthetic */ EnumEntries f46062g;

    /* compiled from: PriceSummaryV2.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: com.eg.shareduicomponents.pricesummary.v1$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f46063a;

        static {
            int[] iArr = new int[EnumC9432v1.values().length];
            try {
                iArr[EnumC9432v1.f46059d.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC9432v1.f46060e.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f46063a = iArr;
        }
    }

    static {
        EnumC9432v1[] enumC9432v1ArrM36914a = m36914a();
        f46061f = enumC9432v1ArrM36914a;
        f46062g = EnumEntriesKt.m123683a(enumC9432v1ArrM36914a);
    }

    public EnumC9432v1(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC9432v1[] m36914a() {
        return new EnumC9432v1[]{f46059d, f46060e};
    }

    public static EnumC9432v1 valueOf(String str) {
        return (EnumC9432v1) Enum.valueOf(EnumC9432v1.class, str);
    }

    public static EnumC9432v1[] values() {
        return (EnumC9432v1[]) f46061f.clone();
    }

    @NotNull
    /* renamed from: b */
    public final String m36915b() {
        int i14 = a.f46063a[ordinal()];
        if (i14 == 1) {
            return ClickstreamConstants.SEARCH_RESULTS_PAGE;
        }
        if (i14 == 2) {
            return "Product Details";
        }
        throw new NoWhenBranchMatchedException();
    }
}
