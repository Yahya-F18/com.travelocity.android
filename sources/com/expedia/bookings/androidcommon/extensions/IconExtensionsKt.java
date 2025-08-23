package com.expedia.bookings.androidcommon.extensions;

import com.expediagroup.egds.tokens.C18515R;
import kotlin.Metadata;
import md0.uh1;
import md0.wh1;
import org.jetbrains.annotations.NotNull;
import pc3.EnumC59867a;

/* compiled from: IconExtensions.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0006\u001a\u00020\u0005*\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lmd0/uh1;", "Lpc3/a;", "getEGDSIconSize", "(Lmd0/uh1;)Lpc3/a;", "Lmd0/wh1;", "", "getEGDSIconTheme", "(Lmd0/wh1;)I", "AndroidCommon_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class IconExtensionsKt {

    /* compiled from: IconExtensions.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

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
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[wh1.values().length];
            try {
                iArr2[wh1.UNKNOWN__.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[wh1.f368260default.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[wh1.emphasis.ordinal()] = 3;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[wh1.negative.ordinal()] = 4;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr2[wh1.positive.ordinal()] = 5;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr2[wh1.inverse.ordinal()] = 6;
            } catch (NoSuchFieldError unused12) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    @NotNull
    public static final EnumC59867a getEGDSIconSize(uh1 uh1Var) {
        switch (uh1Var == null ? -1 : WhenMappings.$EnumSwitchMapping$0[uh1Var.ordinal()]) {
            case 1:
                return EnumC59867a.f237975f;
            case 2:
                return EnumC59867a.f237976g;
            case 3:
                return EnumC59867a.f237977h;
            case 4:
            case 5:
                return EnumC59867a.f237979j;
            case 6:
                return EnumC59867a.f237978i;
            default:
                return EnumC59867a.f237977h;
        }
    }

    public static final int getEGDSIconTheme(wh1 wh1Var) {
        switch (wh1Var == null ? -1 : WhenMappings.$EnumSwitchMapping$1[wh1Var.ordinal()]) {
            case -1:
            case 1:
            case 2:
                return C18515R.color.fill_default;
            case 0:
            default:
                return C18515R.color.fill_default;
            case 3:
                return C18515R.color.fill_emphasis;
            case 4:
                return C18515R.color.fill_negative;
            case 5:
                return C18515R.color.fill_positive;
            case 6:
                return C18515R.color.fill_inverse;
        }
    }
}
