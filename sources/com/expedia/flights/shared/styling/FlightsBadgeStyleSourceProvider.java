package com.expedia.flights.shared.styling;

import com.expedia.android.design.C9671R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.t01;
import org.jetbrains.annotations.NotNull;
import vb3.EnumC77615i;

/* compiled from: FlightsBadgeStyleSourceProvider.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0007J\u0017\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0005\u0010\t¨\u0006\n"}, m122960d2 = {"Lcom/expedia/flights/shared/styling/FlightsBadgeStyleSourceProvider;", "Lcom/expedia/flights/shared/styling/FlightsBadgeStyleSource;", "<init>", "()V", "Lmd0/t01;", "style", "", "(Lmd0/t01;)I", "Lvb3/i;", "(Lvb3/i;)I", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class FlightsBadgeStyleSourceProvider implements FlightsBadgeStyleSource {
    public static final int $stable = 0;

    /* compiled from: FlightsBadgeStyleSourceProvider.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[t01.values().length];
            try {
                iArr[t01.f201161i.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[t01.f201162j.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Override // com.expedia.flights.shared.styling.FlightsBadgeStyleSource
    public int style(@NotNull t01 style) {
        Intrinsics.checkNotNullParameter(style, "style");
        int i14 = WhenMappings.$EnumSwitchMapping$0[style.ordinal()];
        return i14 != 1 ? i14 != 2 ? C9671R.style.UDSBadge : C9671R.style.UDSBadge_Deal_Member : C9671R.style.UDSBadge_Deal_Generic;
    }

    @Override // com.expedia.flights.shared.styling.FlightsBadgeStyleSource
    public int style(@NotNull EnumC77615i style) {
        Intrinsics.checkNotNullParameter(style, "style");
        if (style == EnumC77615i.f316548i) {
            return C9671R.style.UDSBadge_Deal_Member;
        }
        return C9671R.style.UDSBadge;
    }
}
