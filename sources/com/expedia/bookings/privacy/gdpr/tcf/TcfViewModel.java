package com.expedia.bookings.privacy.gdpr.tcf;

import androidx.view.AbstractC4086d1;
import aw3.InterfaceC5605i0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;

/* compiled from: TcfViewModel.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004H¦@¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\u00078&X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u00078&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\t¨\u0006\r"}, m122960d2 = {"Lcom/expedia/bookings/privacy/gdpr/tcf/TcfViewModel;", "Landroidx/lifecycle/d1;", "<init>", "()V", "", "checkShouldShowBanner", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Law3/i0;", "getShowBanner", "()Law3/i0;", "showBanner", "getNavigate", "navigate", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public abstract class TcfViewModel extends AbstractC4086d1 {
    public static final int $stable = 0;

    public abstract Object checkShouldShowBanner(@NotNull Continuation<? super Unit> continuation);

    @NotNull
    public abstract InterfaceC5605i0<Unit> getNavigate();

    @NotNull
    public abstract InterfaceC5605i0<Unit> getShowBanner();
}
