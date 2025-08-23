package com.expedia.util;

import com.expedia.bookings.universallogin.UniversalLoginWebViewClientViewModel;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: KotlinStandard.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\u001aQ\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003\"\u0004\b\u0002\u0010\u00042\b\u0010\u0005\u001a\u0004\u0018\u0001H\u00022\b\u0010\u0006\u001a\u0004\u0018\u0001H\u00032\u0018\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u0003\u0012\u0004\u0012\u0002H\u00040\bH\u0086\bø\u0001\u0000¢\u0006\u0002\u0010\t\u001ag\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003\"\u0004\b\u0002\u0010\n\"\u0004\b\u0003\u0010\u00042\b\u0010\u0005\u001a\u0004\u0018\u0001H\u00022\b\u0010\u0006\u001a\u0004\u0018\u0001H\u00032\b\u0010\u000b\u001a\u0004\u0018\u0001H\n2\u001e\u0010\u0007\u001a\u001a\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u0003\u0012\u0004\u0012\u0002H\n\u0012\u0004\u0012\u0002H\u00040\fH\u0086\bø\u0001\u0000¢\u0006\u0002\u0010\r\u001a/\u0010\u000e\u001a\u0004\u0018\u0001H\u000f\"\b\b\u0000\u0010\u000f*\u00020\u00102\u0016\u0010\u0011\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u0001H\u000f0\u0012\"\u0004\u0018\u0001H\u000f¢\u0006\u0002\u0010\u0013\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0014"}, m122960d2 = {"ifNotNull", "", "A", "B", "R", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "b", UniversalLoginWebViewClientViewModel.PARAM_KEY_CODE, "Lkotlin/Function2;", "(Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V", "C", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lkotlin/Function3;", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function3;)V", "find", "T", "", UrlParamsAndKeys.optionsParam, "", "([Ljava/lang/Object;)Ljava/lang/Object;", "ExpediaBookings_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class KotlinStandardKt {
    public static final <T> T find(@NotNull T... options) {
        Intrinsics.checkNotNullParameter(options, "options");
        for (T t14 : options) {
            if (t14 != null) {
                return t14;
            }
        }
        return null;
    }

    public static final <A, B, R> void ifNotNull(A a14, B b14, @NotNull Function2<? super A, ? super B, ? extends R> code) {
        Intrinsics.checkNotNullParameter(code, "code");
        if (a14 == null || b14 == null) {
            return;
        }
        code.invoke(a14, b14);
    }

    public static final <A, B, C, R> void ifNotNull(A a14, B b14, C c14, @NotNull Function3<? super A, ? super B, ? super C, ? extends R> code) {
        Intrinsics.checkNotNullParameter(code, "code");
        if (a14 == null || b14 == null || c14 == null) {
            return;
        }
        code.invoke(a14, b14, c14);
    }
}
