package com.expedia.bookings.extensions;

import android.text.style.StyleSpan;
import com.expediagroup.egds.tokens.C18515R;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import md0.sn3;
import md0.tn3;
import org.jetbrains.annotations.NotNull;

/* compiled from: TextThemeExtensions.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0017\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Lmd0/sn3;", "textTheme", "", "getTextColorFromTheme", "(Lmd0/sn3;)I", "Lmd0/tn3;", "textWeight", "Landroid/text/style/StyleSpan;", "getStyleSpanFromWeight", "(Lmd0/tn3;)Landroid/text/style/StyleSpan;", "AndroidCommon_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class TextThemeExtensionsKt {

    /* compiled from: TextThemeExtensions.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[sn3.values().length];
            try {
                iArr[sn3.f200933j.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[sn3.f200934k.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[sn3.f200935l.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[sn3.f200936m.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[sn3.f200930g.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[sn3.f200937n.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[tn3.values().length];
            try {
                iArr2[tn3.f201664g.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[tn3.f201665h.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[tn3.f201666i.ordinal()] = 3;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[tn3.f201667j.ordinal()] = 4;
            } catch (NoSuchFieldError unused10) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    @NotNull
    public static final StyleSpan getStyleSpanFromWeight(tn3 tn3Var) {
        if (tn3Var == null) {
            return new StyleSpan(0);
        }
        int i14 = WhenMappings.$EnumSwitchMapping$1[tn3Var.ordinal()];
        if (i14 == 1) {
            return new StyleSpan(1);
        }
        if (i14 == 2) {
            return new StyleSpan(1);
        }
        if (i14 == 3) {
            return new StyleSpan(0);
        }
        if (i14 == 4) {
            return new StyleSpan(0);
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final int getTextColorFromTheme(sn3 sn3Var) {
        if (sn3Var == null) {
            return C18515R.color.text_default;
        }
        switch (WhenMappings.$EnumSwitchMapping$0[sn3Var.ordinal()]) {
        }
        return C18515R.color.text_default;
    }
}
