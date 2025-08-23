package s72;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.tokens.C18515R;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import md0.uh1;
import md0.wh1;
import org.jetbrains.annotations.NotNull;
import pc3.EnumC59867a;

/* compiled from: IconSizeExtension.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0001*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0004\u0010\u0003\u001a\u0013\u0010\u0007\u001a\u00020\u0006*\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\b\u001a\u0015\u0010\t\u001a\u0004\u0018\u00010\u0000*\u0004\u0018\u00010\u0001¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Lmd0/uh1;", "Lpc3/a;", "b", "(Lmd0/uh1;)Lpc3/a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lmd0/wh1;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lmd0/wh1;)I", "d", "(Lpc3/a;)Lmd0/uh1;", "common_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: s72.g */
/* loaded from: classes19.dex */
public final class C68031g {

    /* compiled from: IconSizeExtension.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: s72.g$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f272065a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f272066b;

        /* renamed from: c */
        public static final /* synthetic */ int[] f272067c;

        static {
            int[] iArr = new int[uh1.values().length];
            try {
                iArr[uh1.EXTRA_SMALL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[uh1.SMALL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[uh1.MEDIUM.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[uh1.LARGE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[uh1.XLARGE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[uh1.MEDIUM_LARGE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[uh1.UNKNOWN__.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            f272065a = iArr;
            int[] iArr2 = new int[wh1.values().length];
            try {
                iArr2[wh1.emphasis.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[wh1.negative.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[wh1.positive.ordinal()] = 3;
            } catch (NoSuchFieldError unused10) {
            }
            f272066b = iArr2;
            int[] iArr3 = new int[EnumC59867a.values().length];
            try {
                iArr3[EnumC59867a.f237975f.ordinal()] = 1;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr3[EnumC59867a.f237976g.ordinal()] = 2;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr3[EnumC59867a.f237977h.ordinal()] = 3;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr3[EnumC59867a.f237979j.ordinal()] = 4;
            } catch (NoSuchFieldError unused14) {
            }
            f272067c = iArr3;
        }
    }

    /* renamed from: a */
    public static final int m213506a(wh1 wh1Var) {
        int i14 = wh1Var == null ? -1 : a.f272066b[wh1Var.ordinal()];
        return i14 != 1 ? i14 != 2 ? i14 != 3 ? C18515R.color.fill_default : C18515R.color.fill_positive : C18515R.color.fill_negative : C18515R.color.fill_emphasis;
    }

    @NotNull
    /* renamed from: b */
    public static final EnumC59867a m213507b(uh1 uh1Var) {
        int i14 = uh1Var == null ? -1 : a.f272065a[uh1Var.ordinal()];
        return i14 != 1 ? i14 != 2 ? i14 != 3 ? i14 != 4 ? i14 != 5 ? EnumC59867a.f237976g : EnumC59867a.f237980k : EnumC59867a.f237979j : EnumC59867a.f237977h : EnumC59867a.f237976g : EnumC59867a.f237975f;
    }

    /* renamed from: c */
    public static final EnumC59867a m213508c(uh1 uh1Var) {
        switch (uh1Var == null ? -1 : a.f272065a[uh1Var.ordinal()]) {
            case -1:
            case 5:
            case 7:
                return null;
            case 0:
            default:
                throw new NoWhenBranchMatchedException();
            case 1:
                return EnumC59867a.f237975f;
            case 2:
                return EnumC59867a.f237976g;
            case 3:
                return EnumC59867a.f237977h;
            case 4:
                return EnumC59867a.f237979j;
            case 6:
                return EnumC59867a.f237979j;
        }
    }

    /* renamed from: d */
    public static final uh1 m213509d(EnumC59867a enumC59867a) {
        int i14 = enumC59867a == null ? -1 : a.f272067c[enumC59867a.ordinal()];
        if (i14 == 1) {
            return uh1.EXTRA_SMALL;
        }
        if (i14 == 2) {
            return uh1.SMALL;
        }
        if (i14 == 3) {
            return uh1.MEDIUM;
        }
        if (i14 != 4) {
            return null;
        }
        return uh1.LARGE;
    }
}
