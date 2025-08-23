package com.expedia.communications.dagger;

import androidx.view.AbstractC4086d1;
import com.expedia.PaymentsHandler;
import com.expedia.PaymentsHandlerImpl;
import com.expedia.bookings.androidcommon.dagger.ViewModelKey;
import com.expedia.bookings.notification.viewmodel.ConversationDetailComponentViewModel;
import com.expedia.communications.activity.ConversationViewModel;
import com.expedia.communications.activity.ConversationViewModelImpl;
import com.expedia.communications.core.network.DownloadAttachmentsService;
import com.expedia.communications.core.network.UploadAttachmentsService;
import com.expedia.communications.p109vm.CommCenterConversationDetailsViewModel;
import com.expedia.communications.p109vm.CommCenterConversationDetailsViewModelImpl;
import com.expedia.communications.p109vm.CommunicationCenterCreateTripInvitationDialogViewModel;
import com.expedia.communications.p109vm.CommunicationCenterCreateTripInvitationDialogViewModelImpl;
import com.expedia.communications.p109vm.ConversationDetailComponentViewModelImpl;
import com.expedia.communications.p109vm.FullTakeoverConversationDetailViewModel;
import com.expedia.communications.p109vm.FullTakeoverConversationDetailViewModelImpl;
import com.expedia.communications.p109vm.MessagePreviewsViewModel;
import com.expedia.communications.p109vm.MessagePreviewsViewModelImpl;
import com.expedia.communications.util.CommunicationCenterMessagesActionHandlerImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ns1.C55990j;
import org.jetbrains.annotations.NotNull;
import ur1.C76257d;
import ur1.InterfaceC76256c;
import wt2.C80866a;

/* compiled from: CommunicationCenterInboxModule.kt */
@Metadata(m122959d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b'\u0018\u0000  2\u00020\u0001:\u0001 B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\fH'¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u0010H'¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0014H'¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0017H'¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u001aH'¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u001dH'¢\u0006\u0004\b\u001e\u0010\u001f¨\u0006!"}, m122960d2 = {"Lcom/expedia/communications/dagger/CommunicationCenterInboxModule;", "", "<init>", "()V", "Lcom/expedia/communications/vm/MessagePreviewsViewModelImpl;", "impl", "Landroidx/lifecycle/d1;", "bindsMessagePreviewsViewModel", "(Lcom/expedia/communications/vm/MessagePreviewsViewModelImpl;)Landroidx/lifecycle/d1;", "Lcom/expedia/communications/vm/CommCenterConversationDetailsViewModelImpl;", "bindsConversationDetailsViewModel", "(Lcom/expedia/communications/vm/CommCenterConversationDetailsViewModelImpl;)Landroidx/lifecycle/d1;", "Lcom/expedia/communications/util/CommunicationCenterMessagesActionHandlerImpl;", "Lur1/c;", "bindsCommCenterClickProvider", "(Lcom/expedia/communications/util/CommunicationCenterMessagesActionHandlerImpl;)Lur1/c;", "Lcom/expedia/PaymentsHandlerImpl;", "Lcom/expedia/PaymentsHandler;", "bindsPaymentsHandler", "(Lcom/expedia/PaymentsHandlerImpl;)Lcom/expedia/PaymentsHandler;", "Lcom/expedia/communications/activity/ConversationViewModelImpl;", "bindConversationViewModel", "(Lcom/expedia/communications/activity/ConversationViewModelImpl;)Landroidx/lifecycle/d1;", "Lcom/expedia/communications/vm/ConversationDetailComponentViewModelImpl;", "bindConversationDetailsViewModel", "(Lcom/expedia/communications/vm/ConversationDetailComponentViewModelImpl;)Landroidx/lifecycle/d1;", "Lcom/expedia/communications/vm/CommunicationCenterCreateTripInvitationDialogViewModelImpl;", "bindCommunicationCenterCreateTripInvitationDialogViewModel", "(Lcom/expedia/communications/vm/CommunicationCenterCreateTripInvitationDialogViewModelImpl;)Landroidx/lifecycle/d1;", "Lcom/expedia/communications/vm/FullTakeoverConversationDetailViewModelImpl;", "bindFullTakeoverConversationDetailViewModel", "(Lcom/expedia/communications/vm/FullTakeoverConversationDetailViewModelImpl;)Landroidx/lifecycle/d1;", "Companion", "communications_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public abstract class CommunicationCenterInboxModule {
    public static final int $stable = 0;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* compiled from: CommunicationCenterInboxModule.kt */
    @Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\b\u0001\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/communications/dagger/CommunicationCenterInboxModule$Companion;", "", "<init>", "()V", "Lur1/c;", "commsCenterActionHandler", "Lur1/d;", "provideCommCenterClickProvider", "(Lur1/c;)Lur1/d;", "Lcom/expedia/communications/core/network/DownloadAttachmentsService;", "downloadAttachmentsService", "Lcom/expedia/communications/core/network/UploadAttachmentsService;", "uploadAttachmentsService", "Lns1/j;", "provideAttachmentViewModelFactory", "(Lcom/expedia/communications/core/network/DownloadAttachmentsService;Lcom/expedia/communications/core/network/UploadAttachmentsService;)Lns1/j;", "Lwt2/a;", "providesIntentLauncher", "()Lwt2/a;", "communications_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final C55990j provideAttachmentViewModelFactory(@NotNull DownloadAttachmentsService downloadAttachmentsService, @NotNull UploadAttachmentsService uploadAttachmentsService) {
            Intrinsics.checkNotNullParameter(downloadAttachmentsService, "downloadAttachmentsService");
            Intrinsics.checkNotNullParameter(uploadAttachmentsService, "uploadAttachmentsService");
            return new C55990j(uploadAttachmentsService, downloadAttachmentsService);
        }

        @NotNull
        public final C76257d provideCommCenterClickProvider(@NotNull InterfaceC76256c commsCenterActionHandler) {
            Intrinsics.checkNotNullParameter(commsCenterActionHandler, "commsCenterActionHandler");
            return new C76257d(commsCenterActionHandler);
        }

        @NotNull
        public final C80866a providesIntentLauncher() {
            return C80866a.f334067a;
        }

        private Companion() {
        }
    }

    @ViewModelKey(CommunicationCenterCreateTripInvitationDialogViewModel.class)
    @NotNull
    public abstract AbstractC4086d1 bindCommunicationCenterCreateTripInvitationDialogViewModel(@NotNull CommunicationCenterCreateTripInvitationDialogViewModelImpl impl);

    @ViewModelKey(ConversationDetailComponentViewModel.class)
    @NotNull
    public abstract AbstractC4086d1 bindConversationDetailsViewModel(@NotNull ConversationDetailComponentViewModelImpl impl);

    @ViewModelKey(ConversationViewModel.class)
    @NotNull
    public abstract AbstractC4086d1 bindConversationViewModel(@NotNull ConversationViewModelImpl impl);

    @ViewModelKey(FullTakeoverConversationDetailViewModel.class)
    @NotNull
    public abstract AbstractC4086d1 bindFullTakeoverConversationDetailViewModel(@NotNull FullTakeoverConversationDetailViewModelImpl impl);

    @NotNull
    public abstract InterfaceC76256c bindsCommCenterClickProvider(@NotNull CommunicationCenterMessagesActionHandlerImpl impl);

    @ViewModelKey(CommCenterConversationDetailsViewModel.class)
    @NotNull
    public abstract AbstractC4086d1 bindsConversationDetailsViewModel(@NotNull CommCenterConversationDetailsViewModelImpl impl);

    @ViewModelKey(MessagePreviewsViewModel.class)
    @NotNull
    public abstract AbstractC4086d1 bindsMessagePreviewsViewModel(@NotNull MessagePreviewsViewModelImpl impl);

    @NotNull
    public abstract PaymentsHandler bindsPaymentsHandler(@NotNull PaymentsHandlerImpl impl);
}
