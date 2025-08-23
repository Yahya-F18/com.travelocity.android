package com.expedia.communications.p109vm;

import aw3.InterfaceC5625s0;
import com.expedia.communications.navigation.InboxScreen;
import kotlin.Metadata;
import md0.OptionalContextInput;
import org.jetbrains.annotations.NotNull;
import sz2.InterfaceC71247a;
import ur1.C76257d;
import ur1.CommunicationCenterAppContext;

/* compiled from: InboxViewModel.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u000b\u001a\u00020\b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000f\u001a\u00020\f8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00150\u00108&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0013¨\u0006\u0018"}, m122960d2 = {"Lcom/expedia/communications/vm/InboxViewModel;", "", "Lcom/expedia/communications/navigation/InboxScreen;", "getHomeScreen", "()Lcom/expedia/communications/navigation/InboxScreen;", "", "onResume", "()V", "Lur1/d;", "getActionsClickProvider", "()Lur1/d;", "actionsClickProvider", "Lsz2/a;", "getNotificationPermissionRequester", "()Lsz2/a;", "notificationPermissionRequester", "Law3/s0;", "Lur1/e;", "getCommunicationCenterAppContext", "()Law3/s0;", "communicationCenterAppContext", "Lmd0/cj2;", "getOptionalContextInput", "optionalContextInput", "communications_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface InboxViewModel {
    @NotNull
    C76257d getActionsClickProvider();

    @NotNull
    InterfaceC5625s0<CommunicationCenterAppContext> getCommunicationCenterAppContext();

    @NotNull
    InboxScreen getHomeScreen();

    @NotNull
    InterfaceC71247a getNotificationPermissionRequester();

    @NotNull
    InterfaceC5625s0<OptionalContextInput> getOptionalContextInput();

    void onResume();
}
