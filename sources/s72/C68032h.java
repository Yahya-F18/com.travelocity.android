package s72;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import md0.vh1;
import md0.wh1;
import org.jetbrains.annotations.NotNull;
import pc3.EnumC59868b;
import pc3.EnumC59869c;

/* compiled from: IconThemeExtensions.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0005*\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lmd0/wh1;", "Lpc3/c;", "b", "(Lmd0/wh1;)Lpc3/c;", "Lmd0/vh1;", "Lpc3/b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lmd0/vh1;)Lpc3/b;", "common_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: s72.h */
/* loaded from: classes19.dex */
public final class C68032h {

    /* compiled from: IconThemeExtensions.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: s72.h$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f272068a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f272069b;

        static {
            int[] iArr = new int[wh1.values().length];
            try {
                iArr[wh1.f368260default.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[wh1.emphasis.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[wh1.negative.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[wh1.positive.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f272068a = iArr;
            int[] iArr2 = new int[vh1.values().length];
            try {
                iArr2[vh1.STANDARD.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[vh1.POSITIVE.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[vh1.INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[vh1.WARNING.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            f272069b = iArr2;
        }
    }

    /* renamed from: a */
    public static final EnumC59868b m213510a(vh1 vh1Var) {
        int i14 = vh1Var == null ? -1 : a.f272069b[vh1Var.ordinal()];
        if (i14 == 1) {
            return EnumC59868b.f237987i;
        }
        if (i14 == 2) {
            return EnumC59868b.f237985g;
        }
        if (i14 == 3) {
            return EnumC59868b.f237984f;
        }
        if (i14 != 4) {
            return null;
        }
        return EnumC59868b.f237986h;
    }

    @NotNull
    /* renamed from: b */
    public static final EnumC59869c m213511b(wh1 wh1Var) {
        int i14 = wh1Var == null ? -1 : a.f272068a[wh1Var.ordinal()];
        return i14 != 1 ? i14 != 2 ? i14 != 3 ? i14 != 4 ? EnumC59869c.f237993d : EnumC59869c.f237995f : EnumC59869c.f237996g : EnumC59869c.f237994e : EnumC59869c.f237993d;
    }
}
