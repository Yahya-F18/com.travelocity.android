package kotlin.coroutines.jvm.internal;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.SinceKotlin;
import kotlin.jvm.JvmName;
import org.jetbrains.annotations.NotNull;

/* compiled from: boxing.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u0005H\u0001¢\u0006\u0004\b\u0007\u0010\b\u001a\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\tH\u0001¢\u0006\u0004\b\u000b\u0010\f\u001a\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0001\u001a\u00020\rH\u0001¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0001\u001a\u00020\u0011H\u0001¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"", "primitive", "Ljava/lang/Boolean;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Z)Ljava/lang/Boolean;", "", "Ljava/lang/Integer;", "d", "(I)Ljava/lang/Integer;", "", "Ljava/lang/Long;", "e", "(J)Ljava/lang/Long;", "", "Ljava/lang/Float;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(F)Ljava/lang/Float;", "", "Ljava/lang/Double;", "b", "(D)Ljava/lang/Double;", "kotlin-stdlib"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@JvmName
/* loaded from: classes11.dex */
public final class Boxing {
    @SinceKotlin
    @PublishedApi
    @NotNull
    /* renamed from: a */
    public static final Boolean m123669a(boolean z14) {
        return Boolean.valueOf(z14);
    }

    @SinceKotlin
    @PublishedApi
    @NotNull
    /* renamed from: b */
    public static final Double m123670b(double d14) {
        return new Double(d14);
    }

    @SinceKotlin
    @PublishedApi
    @NotNull
    /* renamed from: c */
    public static final Float m123671c(float f14) {
        return new Float(f14);
    }

    @SinceKotlin
    @PublishedApi
    @NotNull
    /* renamed from: d */
    public static final Integer m123672d(int i14) {
        return new Integer(i14);
    }

    @SinceKotlin
    @PublishedApi
    @NotNull
    /* renamed from: e */
    public static final Long m123673e(long j14) {
        return new Long(j14);
    }
}
