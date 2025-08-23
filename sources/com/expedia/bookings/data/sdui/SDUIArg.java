package com.expedia.bookings.data.sdui;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: SDUIArg.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\t\b\u0004¢\u0006\u0004\b\u0003\u0010\u0004R\u0012\u0010\u0005\u001a\u00020\u0006X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0012\u0010\t\u001a\u00028\u0000X¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b\u0082\u0001\u0005\f\r\u000e\u000f\u0010¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/SDUIArg;", "T", "", "<init>", "()V", "id", "", "getId", "()Ljava/lang/String;", "value", "getValue", "()Ljava/lang/Object;", "Lcom/expedia/bookings/data/sdui/SDUIBooleanArg;", "Lcom/expedia/bookings/data/sdui/SDUIDateArg;", "Lcom/expedia/bookings/data/sdui/SDUIIntArg;", "Lcom/expedia/bookings/data/sdui/SDUIRangeArg;", "Lcom/expedia/bookings/data/sdui/SDUIStringArg;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public abstract class SDUIArg<T> {
    public /* synthetic */ SDUIArg(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @NotNull
    public abstract String getId();

    public abstract T getValue();

    private SDUIArg() {
    }
}
