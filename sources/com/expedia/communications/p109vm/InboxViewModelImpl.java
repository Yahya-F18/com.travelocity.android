package com.expedia.communications.p109vm;

import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.platformfeatures.buildconfig.BuildConfigProvider;
import com.expedia.bookings.utils.Constants;
import com.expedia.communications.inbox.CommunicationCenterBucketingUtil;
import com.expedia.communications.navigation.InboxScreen;
import com.expedia.communications.util.CommunicationCenterAppContextSource;
import com.expedia.communications.util.OptionalContextInputSource;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.OptionalContextInput;
import org.jetbrains.annotations.NotNull;
import sz2.InterfaceC71247a;
import ur1.C76257d;
import ur1.CommunicationCenterAppContext;
import ur1.InterfaceC76256c;

/* compiled from: InboxViewModel.kt */
@Metadata(m122959d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B9\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0014\u0010\u0012J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001cR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001dR\u001a\u0010\t\u001a\u00020\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010!R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\"R\u001a\u0010%\u001a\b\u0012\u0004\u0012\u00020$0#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R \u0010(\u001a\b\u0012\u0004\u0012\u00020$0'8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u001a\u0010-\u001a\b\u0012\u0004\u0012\u00020,0#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010&R \u0010.\u001a\b\u0012\u0004\u0012\u00020,0'8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b.\u0010)\u001a\u0004\b/\u0010+R\u0014\u00103\u001a\u0002008VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b1\u00102¨\u00064"}, m122960d2 = {"Lcom/expedia/communications/vm/InboxViewModelImpl;", "Lcom/expedia/communications/vm/InboxViewModel;", "Lur1/c;", "clickProviderActionHandler", "Lcom/expedia/communications/util/CommunicationCenterAppContextSource;", "communicationCenterAppContextSource", "Lcom/expedia/communications/util/OptionalContextInputSource;", "optionalContextInputSource", "Lsz2/a;", "notificationPermissionRequester", "Lcom/expedia/communications/inbox/CommunicationCenterBucketingUtil;", "bucketingUtil", "Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;", "buildConfigProvider", "<init>", "(Lur1/c;Lcom/expedia/communications/util/CommunicationCenterAppContextSource;Lcom/expedia/communications/util/OptionalContextInputSource;Lsz2/a;Lcom/expedia/communications/inbox/CommunicationCenterBucketingUtil;Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;)V", "", "showOnlyMessages", "()Z", "isVrbo", "isHomeAway", "Lcom/expedia/communications/navigation/InboxScreen;", "getHomeScreen", "()Lcom/expedia/communications/navigation/InboxScreen;", "", "onResume", "()V", "Lur1/c;", "Lcom/expedia/communications/util/CommunicationCenterAppContextSource;", "Lcom/expedia/communications/util/OptionalContextInputSource;", "Lsz2/a;", "getNotificationPermissionRequester", "()Lsz2/a;", "Lcom/expedia/communications/inbox/CommunicationCenterBucketingUtil;", "Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;", "Law3/e0;", "Lur1/e;", "_communicationCenterAppContext", "Law3/e0;", "Law3/s0;", "communicationCenterAppContext", "Law3/s0;", "getCommunicationCenterAppContext", "()Law3/s0;", "Lmd0/cj2;", "_optionalContextInput", "optionalContextInput", "getOptionalContextInput", "Lur1/d;", "getActionsClickProvider", "()Lur1/d;", "actionsClickProvider", "communications_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class InboxViewModelImpl implements InboxViewModel {
    public static final int $stable = 8;

    @NotNull
    private final InterfaceC5597e0<CommunicationCenterAppContext> _communicationCenterAppContext;

    @NotNull
    private final InterfaceC5597e0<OptionalContextInput> _optionalContextInput;

    @NotNull
    private final CommunicationCenterBucketingUtil bucketingUtil;

    @NotNull
    private final BuildConfigProvider buildConfigProvider;

    @NotNull
    private final InterfaceC76256c clickProviderActionHandler;

    @NotNull
    private final InterfaceC5625s0<CommunicationCenterAppContext> communicationCenterAppContext;

    @NotNull
    private final CommunicationCenterAppContextSource communicationCenterAppContextSource;

    @NotNull
    private final InterfaceC71247a notificationPermissionRequester;

    @NotNull
    private final InterfaceC5625s0<OptionalContextInput> optionalContextInput;

    @NotNull
    private final OptionalContextInputSource optionalContextInputSource;

    public InboxViewModelImpl(@NotNull InterfaceC76256c clickProviderActionHandler, @NotNull CommunicationCenterAppContextSource communicationCenterAppContextSource, @NotNull OptionalContextInputSource optionalContextInputSource, @NotNull InterfaceC71247a notificationPermissionRequester, @NotNull CommunicationCenterBucketingUtil bucketingUtil, @NotNull BuildConfigProvider buildConfigProvider) {
        Intrinsics.checkNotNullParameter(clickProviderActionHandler, "clickProviderActionHandler");
        Intrinsics.checkNotNullParameter(communicationCenterAppContextSource, "communicationCenterAppContextSource");
        Intrinsics.checkNotNullParameter(optionalContextInputSource, "optionalContextInputSource");
        Intrinsics.checkNotNullParameter(notificationPermissionRequester, "notificationPermissionRequester");
        Intrinsics.checkNotNullParameter(bucketingUtil, "bucketingUtil");
        Intrinsics.checkNotNullParameter(buildConfigProvider, "buildConfigProvider");
        this.clickProviderActionHandler = clickProviderActionHandler;
        this.communicationCenterAppContextSource = communicationCenterAppContextSource;
        this.optionalContextInputSource = optionalContextInputSource;
        this.notificationPermissionRequester = notificationPermissionRequester;
        this.bucketingUtil = bucketingUtil;
        this.buildConfigProvider = buildConfigProvider;
        InterfaceC5597e0<CommunicationCenterAppContext> interfaceC5597e0M25784a = C5629u0.m25784a(communicationCenterAppContextSource.provideAppContext());
        this._communicationCenterAppContext = interfaceC5597e0M25784a;
        this.communicationCenterAppContext = interfaceC5597e0M25784a;
        InterfaceC5597e0<OptionalContextInput> interfaceC5597e0M25784a2 = C5629u0.m25784a(optionalContextInputSource.provideOptionalContextInput());
        this._optionalContextInput = interfaceC5597e0M25784a2;
        this.optionalContextInput = interfaceC5597e0M25784a2;
    }

    private final boolean isHomeAway() {
        return Intrinsics.m123810e(this.buildConfigProvider.getFlavor(), Constants.HOMEAWAY_FLAVOR);
    }

    private final boolean isVrbo() {
        return Intrinsics.m123810e(this.buildConfigProvider.getFlavor(), "vrbo");
    }

    private final boolean showOnlyMessages() {
        return isVrbo() || isHomeAway();
    }

    @Override // com.expedia.communications.p109vm.InboxViewModel
    @NotNull
    public C76257d getActionsClickProvider() {
        return new C76257d(this.clickProviderActionHandler);
    }

    @Override // com.expedia.communications.p109vm.InboxViewModel
    @NotNull
    public InterfaceC5625s0<CommunicationCenterAppContext> getCommunicationCenterAppContext() {
        return this.communicationCenterAppContext;
    }

    @Override // com.expedia.communications.p109vm.InboxViewModel
    @NotNull
    public InboxScreen getHomeScreen() {
        return this.bucketingUtil.shouldShowInboxTab() ? InboxScreen.HomeScreen.INSTANCE : this.bucketingUtil.shouldShowNotificationsTab() ? InboxScreen.NotificationsHomeScreen.INSTANCE : showOnlyMessages() ? InboxScreen.ConversationsHomeScreen.INSTANCE : InboxScreen.UnknownScreen.INSTANCE;
    }

    @Override // com.expedia.communications.p109vm.InboxViewModel
    @NotNull
    public InterfaceC71247a getNotificationPermissionRequester() {
        return this.notificationPermissionRequester;
    }

    @Override // com.expedia.communications.p109vm.InboxViewModel
    @NotNull
    public InterfaceC5625s0<OptionalContextInput> getOptionalContextInput() {
        return this.optionalContextInput;
    }

    @Override // com.expedia.communications.p109vm.InboxViewModel
    public void onResume() {
        InterfaceC5597e0<CommunicationCenterAppContext> interfaceC5597e0 = this._communicationCenterAppContext;
        while (!interfaceC5597e0.compareAndSet(interfaceC5597e0.getValue(), this.communicationCenterAppContextSource.provideAppContext())) {
        }
        InterfaceC5597e0<OptionalContextInput> interfaceC5597e02 = this._optionalContextInput;
        while (!interfaceC5597e02.compareAndSet(interfaceC5597e02.getValue(), this.optionalContextInputSource.provideOptionalContextInput())) {
        }
    }
}
