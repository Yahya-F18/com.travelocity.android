package com.expedia.bookings.metrics;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import md0.mw2;
import org.jetbrains.annotations.NotNull;
import yg0.EnumC85379a;

/* compiled from: DatadogPrivacyTrackingStateObserver.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0015\u0010\u0002\u001a\u00020\u0001*\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lmd0/mw2;", "Lyg0/a;", "convertPrivacyTrackingStateToTrackingConsent", "(Lmd0/mw2;)Lyg0/a;", "project_travelocityRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class DatadogPrivacyTrackingStateObserverKt {

    /* compiled from: DatadogPrivacyTrackingStateObserver.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[mw2.values().length];
            try {
                iArr[mw2.f196038i.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[mw2.f196037h.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[mw2.f196036g.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @NotNull
    public static final EnumC85379a convertPrivacyTrackingStateToTrackingConsent(mw2 mw2Var) {
        int i14 = mw2Var == null ? -1 : WhenMappings.$EnumSwitchMapping$0[mw2Var.ordinal()];
        if (i14 == -1 || i14 == 1) {
            return EnumC85379a.PENDING;
        }
        if (i14 == 2) {
            return EnumC85379a.GRANTED;
        }
        if (i14 == 3) {
            return EnumC85379a.NOT_GRANTED;
        }
        throw new NoWhenBranchMatchedException();
    }
}
