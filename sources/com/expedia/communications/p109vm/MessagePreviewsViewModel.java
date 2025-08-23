package com.expedia.communications.p109vm;

import androidx.view.AbstractC4086d1;
import aw3.InterfaceC5605i0;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import tz2.InterfaceC74591w;
import ur1.C76257d;

/* compiled from: MessagePreviewsViewModel.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H&¢\u0006\u0004\b\u0006\u0010\u0003R\u0014\u0010\n\u001a\u00020\u00078&X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0013\u001a\u00020\u00108&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/communications/vm/MessagePreviewsViewModel;", "Landroidx/lifecycle/d1;", "<init>", "()V", "", "refreshPage", "trackScreenStarted", "Ltz2/w;", "getLocalTracking", "()Ltz2/w;", "localTracking", "Law3/i0;", "Lcom/expedia/communications/vm/MessagePreviewsEvent;", "getRefreshTrigger", "()Law3/i0;", "refreshTrigger", "Lur1/d;", "getClickProvider", "()Lur1/d;", "clickProvider", "communications_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public abstract class MessagePreviewsViewModel extends AbstractC4086d1 {
    public static final int $stable = 0;

    @NotNull
    public abstract C76257d getClickProvider();

    @NotNull
    public abstract InterfaceC74591w getLocalTracking();

    @NotNull
    public abstract InterfaceC5605i0<MessagePreviewsEvent> getRefreshTrigger();

    public abstract void refreshPage();

    public abstract void trackScreenStarted();
}
