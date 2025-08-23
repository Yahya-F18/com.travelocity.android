package com.expedia.bookingservicing.genericBooking.headsUp;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.EnumC47236cr;
import md0.EnumC50544sr;
import org.jetbrains.annotations.NotNull;

/* compiled from: GenericExtensions.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0005\u001a\u00020\u0004*\u00020\u0000H\u0000¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"", "Lmd0/cr;", "toBookingServicingFlow", "(Ljava/lang/String;)Lmd0/cr;", "Lmd0/sr;", "toBookingServicingIntent", "(Ljava/lang/String;)Lmd0/sr;", "BookingServicing_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class GenericExtensionsKt {
    @NotNull
    public static final EnumC47236cr toBookingServicingFlow(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return Intrinsics.m123810e(str, "INVOLUNTARY") ? EnumC47236cr.f189342g : Intrinsics.m123810e(str, "VOLUNTARY") ? EnumC47236cr.f189343h : EnumC47236cr.f189344i;
    }

    @NotNull
    public static final EnumC50544sr toBookingServicingIntent(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        int iHashCode = str.hashCode();
        if (iHashCode != 1924835592) {
            if (iHashCode != 1980572282) {
                if (iHashCode == 1986660272 && str.equals("CHANGE")) {
                    return EnumC50544sr.f200995i;
                }
            } else if (str.equals("CANCEL")) {
                return EnumC50544sr.f200994h;
            }
        } else if (str.equals("ACCEPT")) {
            return EnumC50544sr.f200993g;
        }
        return EnumC50544sr.f200996j;
    }
}
