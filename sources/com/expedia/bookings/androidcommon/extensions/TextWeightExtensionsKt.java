package com.expedia.bookings.androidcommon.extensions;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import md0.tn3;
import md3.EnumC52076d;
import org.jetbrains.annotations.NotNull;

/* compiled from: TextWeightExtensions.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lmd0/tn3;", "Lmd3/d;", "getEGDSTextWeight", "(Lmd0/tn3;)Lmd3/d;", "AndroidCommon_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class TextWeightExtensionsKt {

    /* compiled from: TextWeightExtensions.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[tn3.values().length];
            try {
                iArr[tn3.f201664g.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[tn3.f201665h.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[tn3.f201666i.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[tn3.f201667j.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @NotNull
    public static final EnumC52076d getEGDSTextWeight(tn3 tn3Var) {
        int i14 = tn3Var == null ? -1 : WhenMappings.$EnumSwitchMapping$0[tn3Var.ordinal()];
        if (i14 != -1) {
            if (i14 == 1) {
                return EnumC52076d.f208150g;
            }
            if (i14 == 2) {
                return EnumC52076d.f208149f;
            }
            if (i14 == 3) {
                return EnumC52076d.f208148e;
            }
            if (i14 != 4) {
                throw new NoWhenBranchMatchedException();
            }
        }
        return EnumC52076d.f208148e;
    }
}
