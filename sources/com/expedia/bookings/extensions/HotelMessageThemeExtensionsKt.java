package com.expedia.bookings.extensions;

import com.expedia.bookings.apollographql.type.LodgingMessageTheme;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.o12;
import org.jetbrains.annotations.NotNull;
import p497oy.LodgingEnrichedMessage;

/* compiled from: HotelMessageThemeExtensions.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0004¢\u0006\u0004\b\u0002\u0010\u0005\u001a\u0011\u0010\u0006\u001a\u00020\u0000*\u00020\u0001¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lmd0/o12;", "Lcom/expedia/bookings/apollographql/type/LodgingMessageTheme;", "toLodgingMessageTheme", "(Lmd0/o12;)Lcom/expedia/bookings/apollographql/type/LodgingMessageTheme;", "Loy/n7;", "(Loy/n7;)Lcom/expedia/bookings/apollographql/type/LodgingMessageTheme;", "toBexMessageTheme", "(Lcom/expedia/bookings/apollographql/type/LodgingMessageTheme;)Lmd0/o12;", "ExpediaBookings_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class HotelMessageThemeExtensionsKt {
    @NotNull
    public static final o12 toBexMessageTheme(@NotNull LodgingMessageTheme lodgingMessageTheme) {
        Intrinsics.checkNotNullParameter(lodgingMessageTheme, "<this>");
        for (o12 o12Var : o12.values()) {
            if (Intrinsics.m123810e(o12Var.getRawValue(), lodgingMessageTheme.getRawValue())) {
                return o12Var;
            }
        }
        return o12.f196749k;
    }

    @NotNull
    public static final LodgingMessageTheme toLodgingMessageTheme(@NotNull o12 o12Var) {
        Intrinsics.checkNotNullParameter(o12Var, "<this>");
        for (LodgingMessageTheme lodgingMessageTheme : LodgingMessageTheme.values()) {
            if (Intrinsics.m123810e(lodgingMessageTheme.getRawValue(), o12Var.getRawValue())) {
                return lodgingMessageTheme;
            }
        }
        return LodgingMessageTheme.UNKNOWN__;
    }

    public static final LodgingMessageTheme toLodgingMessageTheme(@NotNull LodgingEnrichedMessage lodgingEnrichedMessage) {
        Intrinsics.checkNotNullParameter(lodgingEnrichedMessage, "<this>");
        String state = lodgingEnrichedMessage.getState();
        if (state == null) {
            return null;
        }
        for (LodgingMessageTheme lodgingMessageTheme : LodgingMessageTheme.values()) {
            if (Intrinsics.m123810e(lodgingMessageTheme.getRawValue(), state)) {
                return lodgingMessageTheme;
            }
        }
        return null;
    }
}
