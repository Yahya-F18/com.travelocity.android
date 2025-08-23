package com.expedia.bookings.data;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p497oy.Badge;
import p497oy.LodgingEnrichedMessage;

/* compiled from: Icon.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0004¢\u0006\u0004\b\u0002\u0010\u0005¨\u0006\u0006"}, m122960d2 = {"Loy/s$a;", "Lcom/expedia/bookings/data/Icon;", "getIcon", "(Loy/s$a;)Lcom/expedia/bookings/data/Icon;", "Loy/n7$d;", "(Loy/n7$d;)Lcom/expedia/bookings/data/Icon;", "ExpediaBookings_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class IconKt {
    @NotNull
    public static final Icon getIcon(@NotNull Badge.Icon_temp icon_temp) {
        Intrinsics.checkNotNullParameter(icon_temp, "<this>");
        return new Icon(icon_temp.getIcon().getDescription(), icon_temp.getIcon().getId());
    }

    @NotNull
    public static final Icon getIcon(@NotNull LodgingEnrichedMessage.Mark mark) {
        Intrinsics.checkNotNullParameter(mark, "<this>");
        return new Icon(mark.getDescription(), mark.getId());
    }
}
