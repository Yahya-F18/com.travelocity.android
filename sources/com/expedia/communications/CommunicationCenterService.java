package com.expedia.communications;

import aw3.InterfaceC5604i;
import java.util.List;
import jg1.CommunicationCenterEntryPointQuery;
import jg1.CommunicationCenterQuery;
import jg1.CommunicationCenterUpdateNotificationsStateMutation;
import kotlin.Metadata;
import ma.C46469e;
import md0.f30;
import org.jetbrains.annotations.NotNull;

/* compiled from: CommunicationCenterService.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001b\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u001b\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00030\u0002H&¢\u0006\u0004\b\b\u0010\u0006J1\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u00030\u00022\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\r\u001a\u00020\fH&¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/communications/CommunicationCenterService;", "", "Law3/i;", "Lma/e;", "Ljg1/e$d;", "fetchCommunicationCenter", "()Law3/i;", "Ljg1/d$d;", "fetchEntryPoint", "", "", "notificationIDs", "Lmd0/f30;", "state", "Ljg1/g$b;", "mutate", "(Ljava/util/List;Lmd0/f30;)Law3/i;", "communications_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface CommunicationCenterService {
    @NotNull
    InterfaceC5604i<C46469e<CommunicationCenterQuery.Data>> fetchCommunicationCenter();

    @NotNull
    InterfaceC5604i<C46469e<CommunicationCenterEntryPointQuery.Data>> fetchEntryPoint();

    @NotNull
    InterfaceC5604i<C46469e<CommunicationCenterUpdateNotificationsStateMutation.Data>> mutate(@NotNull List<String> notificationIDs, @NotNull f30 state);
}
