package com.expedia.p125lx.infosite.date.viewmodel;

import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.joda.time.LocalDate;
import vt3.C78332b;

/* compiled from: LXDateButtonViewModel.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR=\u0010\u000f\u001a(\u0012$\u0012\"\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\r \u000e*\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\r\u0018\u00010\f0\f0\u000b8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R%\u0010\u0013\u001a\u0010\u0012\f\u0012\n \u000e*\u0004\u0018\u00010\u00040\u00040\u000b8\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0010\u001a\u0004\b\u0014\u0010\u0012¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/lx/infosite/date/viewmodel/LXDateButtonViewModel;", "", "<init>", "()V", "Lorg/joda/time/LocalDate;", "date", "Lorg/joda/time/LocalDate;", "getDate", "()Lorg/joda/time/LocalDate;", "setDate", "(Lorg/joda/time/LocalDate;)V", "Lvt3/b;", "Lkotlin/Pair;", "", "kotlin.jvm.PlatformType", "dateInfoStream", "Lvt3/b;", "getDateInfoStream", "()Lvt3/b;", "selectedDateStream", "getSelectedDateStream", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class LXDateButtonViewModel {
    public static final int $stable = 8;
    public LocalDate date;

    @NotNull
    private final C78332b<Pair<LocalDate, Boolean>> dateInfoStream;

    @NotNull
    private final C78332b<LocalDate> selectedDateStream;

    public LXDateButtonViewModel() {
        C78332b<Pair<LocalDate, Boolean>> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.dateInfoStream = c78332bM246056c;
        C78332b<LocalDate> c78332bM246056c2 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c2, "create(...)");
        this.selectedDateStream = c78332bM246056c2;
    }

    @NotNull
    public final LocalDate getDate() {
        LocalDate localDate = this.date;
        if (localDate != null) {
            return localDate;
        }
        Intrinsics.m123828w("date");
        return null;
    }

    @NotNull
    public final C78332b<Pair<LocalDate, Boolean>> getDateInfoStream() {
        return this.dateInfoStream;
    }

    @NotNull
    public final C78332b<LocalDate> getSelectedDateStream() {
        return this.selectedDateStream;
    }

    public final void setDate(@NotNull LocalDate localDate) {
        Intrinsics.checkNotNullParameter(localDate, "<set-?>");
        this.date = localDate;
    }
}
