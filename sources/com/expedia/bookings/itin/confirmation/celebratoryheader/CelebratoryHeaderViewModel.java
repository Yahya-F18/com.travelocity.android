package com.expedia.bookings.itin.confirmation.celebratoryheader;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* compiled from: CelebratoryHeaderViewModel.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&R\u001e\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005X¦\u000e¢\u0006\f\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001e\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005X¦\u000e¢\u0006\f\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR$\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00030\u000eX¦\u000e¢\u0006\f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/bookings/itin/confirmation/celebratoryheader/CelebratoryHeaderViewModel;", "", "bindView", "", "useCelebratoryIllustration", "Lkotlin/Function0;", "getUseCelebratoryIllustration", "()Lkotlin/jvm/functions/Function0;", "setUseCelebratoryIllustration", "(Lkotlin/jvm/functions/Function0;)V", "useAlternateIllustration", "getUseAlternateIllustration", "setUseAlternateIllustration", "updateCelebratoryText", "Lkotlin/Function1;", "", "getUpdateCelebratoryText", "()Lkotlin/jvm/functions/Function1;", "setUpdateCelebratoryText", "(Lkotlin/jvm/functions/Function1;)V", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface CelebratoryHeaderViewModel {
    void bindView();

    @NotNull
    Function1<String, Unit> getUpdateCelebratoryText();

    @NotNull
    Function0<Unit> getUseAlternateIllustration();

    @NotNull
    Function0<Unit> getUseCelebratoryIllustration();

    void setUpdateCelebratoryText(@NotNull Function1<? super String, Unit> function1);

    void setUseAlternateIllustration(@NotNull Function0<Unit> function0);

    void setUseCelebratoryIllustration(@NotNull Function0<Unit> function0);
}
