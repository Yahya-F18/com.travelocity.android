package com.expedia.bookings.data.flights;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: RichContentResponse.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/bookings/data/flights/RichContentResponse;", "", "<init>", "()V", "richContentList", "", "Lcom/expedia/bookings/data/flights/RichContent;", "getRichContentList", "()Ljava/util/List;", "setRichContentList", "(Ljava/util/List;)V", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class RichContentResponse {

    @NotNull
    private List<RichContent> richContentList = C41063f.m123527n();

    @NotNull
    public final List<RichContent> getRichContentList() {
        return this.richContentList;
    }

    public final void setRichContentList(@NotNull List<RichContent> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.richContentList = list;
    }
}
