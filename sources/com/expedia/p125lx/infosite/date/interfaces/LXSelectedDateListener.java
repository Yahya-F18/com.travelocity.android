package com.expedia.p125lx.infosite.date.interfaces;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.joda.time.LocalDate;

/* compiled from: LXSelectedDateListener.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/lx/infosite/date/interfaces/LXSelectedDateListener;", "", "onSelectedDateListener", "", "selectedDate", "Lorg/joda/time/LocalDate;", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface LXSelectedDateListener {

    /* compiled from: LXSelectedDateListener.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        public static void onSelectedDateListener(@NotNull LXSelectedDateListener lXSelectedDateListener, @NotNull LocalDate selectedDate) {
            Intrinsics.checkNotNullParameter(selectedDate, "selectedDate");
        }
    }

    void onSelectedDateListener(@NotNull LocalDate selectedDate);
}
