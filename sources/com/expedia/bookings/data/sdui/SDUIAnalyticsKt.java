package com.expedia.bookings.data.sdui;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import md0.vr0;
import org.jetbrains.annotations.NotNull;

/* compiled from: SDUIAnalytics.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0004\u001a\u00020\u0000*\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m122960d2 = {"Lmd0/vr0;", "Lcom/expedia/bookings/data/sdui/SDUIEventType;", "toSDUIEventType", "(Lmd0/vr0;)Lcom/expedia/bookings/data/sdui/SDUIEventType;", "toEGReferrerEventType", "(Lcom/expedia/bookings/data/sdui/SDUIEventType;)Lmd0/vr0;", "ExpediaBookings_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class SDUIAnalyticsKt {

    /* compiled from: SDUIAnalytics.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[vr0.values().length];
            try {
                iArr[vr0.f205000g.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[vr0.f205001h.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[vr0.f205002i.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[SDUIEventType.values().length];
            try {
                iArr2[SDUIEventType.CLICK.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[SDUIEventType.IMPRESSION.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[SDUIEventType.UNKNOWN.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    @NotNull
    public static final vr0 toEGReferrerEventType(SDUIEventType sDUIEventType) {
        int i14 = sDUIEventType == null ? -1 : WhenMappings.$EnumSwitchMapping$1[sDUIEventType.ordinal()];
        if (i14 != -1) {
            if (i14 == 1) {
                return vr0.f205000g;
            }
            if (i14 == 2) {
                return vr0.f205001h;
            }
            if (i14 != 3) {
                throw new NoWhenBranchMatchedException();
            }
        }
        return vr0.f205002i;
    }

    @NotNull
    public static final SDUIEventType toSDUIEventType(vr0 vr0Var) {
        int i14 = vr0Var == null ? -1 : WhenMappings.$EnumSwitchMapping$0[vr0Var.ordinal()];
        if (i14 != -1) {
            if (i14 == 1) {
                return SDUIEventType.CLICK;
            }
            if (i14 == 2) {
                return SDUIEventType.IMPRESSION;
            }
            if (i14 != 3) {
                throw new NoWhenBranchMatchedException();
            }
        }
        return SDUIEventType.UNKNOWN;
    }
}
