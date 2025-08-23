package com.expedia.communications;

import aw3.InterfaceC5604i;
import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.communications.inbox.CommunicationCenterBucketingUtil;
import java.util.List;
import jg1.CommunicationCenterEntryPointQuery;
import jg1.CommunicationCenterQuery;
import jg1.CommunicationCenterUpdateNotificationsStateMutation;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import la.C43325c;
import ma.AbstractC46506w0;
import ma.C46469e;
import md0.OptionalContextInput;
import md0.f30;
import org.jetbrains.annotations.NotNull;

/* compiled from: CommunicationCenterService.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001b\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000b0\nH\u0016¢\u0006\u0004\b\u0010\u0010\u000eJ1\u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u000b0\n2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0019R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001aR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Lcom/expedia/communications/CommunicationCenterServiceImpl;", "Lcom/expedia/communications/CommunicationCenterService;", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "contextProvider", "Lla/c;", "client", "Lcom/expedia/communications/inbox/CommunicationCenterBucketingUtil;", "bucketingUtil", "<init>", "(Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;Lla/c;Lcom/expedia/communications/inbox/CommunicationCenterBucketingUtil;)V", "Law3/i;", "Lma/e;", "Ljg1/e$d;", "fetchCommunicationCenter", "()Law3/i;", "Ljg1/d$d;", "fetchEntryPoint", "", "", "notificationIDs", "Lmd0/f30;", "state", "Ljg1/g$b;", "mutate", "(Ljava/util/List;Lmd0/f30;)Law3/i;", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "Lla/c;", "Lcom/expedia/communications/inbox/CommunicationCenterBucketingUtil;", "communications_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class CommunicationCenterServiceImpl implements CommunicationCenterService {
    public static final int $stable = 8;

    @NotNull
    private final CommunicationCenterBucketingUtil bucketingUtil;

    @NotNull
    private final C43325c client;

    @NotNull
    private final BexApiContextInputProvider contextProvider;

    public CommunicationCenterServiceImpl(@NotNull BexApiContextInputProvider contextProvider, @NotNull C43325c client, @NotNull CommunicationCenterBucketingUtil bucketingUtil) {
        Intrinsics.checkNotNullParameter(contextProvider, "contextProvider");
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(bucketingUtil, "bucketingUtil");
        this.contextProvider = contextProvider;
        this.client = client;
        this.bucketingUtil = bucketingUtil;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.expedia.communications.CommunicationCenterService
    @NotNull
    public InterfaceC5604i<C46469e<CommunicationCenterQuery.Data>> fetchCommunicationCenter() {
        return this.client.m136657x(new CommunicationCenterQuery(this.contextProvider.getContextInput(), null, 2, 0 == true ? 1 : 0)).m136642k();
    }

    @Override // com.expedia.communications.CommunicationCenterService
    @NotNull
    public InterfaceC5604i<C46469e<CommunicationCenterEntryPointQuery.Data>> fetchEntryPoint() {
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        return this.client.m136657x(new CommunicationCenterEntryPointQuery(this.contextProvider.getContextInput(), companion.m146518b(new OptionalContextInput(null, null, companion.m146518b(Boolean.valueOf(this.bucketingUtil.shouldShowInboxTab())), null, null, 27, null)))).m136642k();
    }

    @Override // com.expedia.communications.CommunicationCenterService
    @NotNull
    public InterfaceC5604i<C46469e<CommunicationCenterUpdateNotificationsStateMutation.Data>> mutate(@NotNull List<String> notificationIDs, @NotNull f30 state) {
        Intrinsics.checkNotNullParameter(notificationIDs, "notificationIDs");
        Intrinsics.checkNotNullParameter(state, "state");
        return this.client.m136656v(new CommunicationCenterUpdateNotificationsStateMutation(this.contextProvider.getContextInput(), notificationIDs, state)).m136642k();
    }
}
