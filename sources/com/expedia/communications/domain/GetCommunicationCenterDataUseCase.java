package com.expedia.communications.domain;

import aw3.C5608k;
import aw3.InterfaceC5604i;
import com.expedia.communications.data.repository.NotificationsEmptyStateRepository;
import com.expedia.communications.data.repository.NotificationsRepository;
import com.expedia.communications.data.repository.PushOptInReminderRepository;
import du3.C23268a;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import qs1.AbstractC63015x;
import qs1.EmptyStateModel;
import qs1.PushOptInReminderModel;

/* compiled from: GetCommunicationCenterDataUseCase.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0086\u0002¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000fR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/communications/domain/GetCommunicationCenterDataUseCase;", "", "Lcom/expedia/communications/data/repository/NotificationsRepository;", "notificationsRepository", "Lcom/expedia/communications/data/repository/NotificationsEmptyStateRepository;", "notificationsEmptyStateRepository", "Lcom/expedia/communications/data/repository/PushOptInReminderRepository;", "pushOptInReminderRepository", "<init>", "(Lcom/expedia/communications/data/repository/NotificationsRepository;Lcom/expedia/communications/data/repository/NotificationsEmptyStateRepository;Lcom/expedia/communications/data/repository/PushOptInReminderRepository;)V", "Law3/i;", "Lcom/expedia/communications/domain/CommunicationCenterUiState;", "invoke", "()Law3/i;", "Lcom/expedia/communications/data/repository/NotificationsRepository;", "Lcom/expedia/communications/data/repository/NotificationsEmptyStateRepository;", "Lcom/expedia/communications/data/repository/PushOptInReminderRepository;", "communications_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class GetCommunicationCenterDataUseCase {
    public static final int $stable = 0;

    @NotNull
    private final NotificationsEmptyStateRepository notificationsEmptyStateRepository;

    @NotNull
    private final NotificationsRepository notificationsRepository;

    @NotNull
    private final PushOptInReminderRepository pushOptInReminderRepository;

    /* compiled from: GetCommunicationCenterDataUseCase.kt */
    @Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u00072\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m122960d2 = {"", "Lqs1/x;", "notifications", "Lqs1/h;", "emptyState", "Lqs1/z;", "pushOptInReminder", "Lcom/expedia/communications/domain/CommunicationCenterUiState;", "<anonymous>", "(Ljava/util/List;Lqs1/h;Lqs1/z;)Lcom/expedia/communications/domain/CommunicationCenterUiState;"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.communications.domain.GetCommunicationCenterDataUseCase$invoke$1", m123675f = "GetCommunicationCenterDataUseCase.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.communications.domain.GetCommunicationCenterDataUseCase$invoke$1 */
    public static final class C141551 extends SuspendLambda implements Function4<List<? extends AbstractC63015x>, EmptyStateModel, PushOptInReminderModel, Continuation<? super CommunicationCenterUiState>, Object> {
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        /* synthetic */ Object L$2;
        int label;

        public C141551(Continuation<? super C141551> continuation) {
            super(4, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            return new CommunicationCenterUiState((List) this.L$0, (EmptyStateModel) this.L$1, (PushOptInReminderModel) this.L$2);
        }

        @Override // kotlin.jvm.functions.Function4
        public final Object invoke(List<? extends AbstractC63015x> list, EmptyStateModel emptyStateModel, PushOptInReminderModel pushOptInReminderModel, Continuation<? super CommunicationCenterUiState> continuation) {
            C141551 c141551 = new C141551(continuation);
            c141551.L$0 = list;
            c141551.L$1 = emptyStateModel;
            c141551.L$2 = pushOptInReminderModel;
            return c141551.invokeSuspend(Unit.f159932a);
        }
    }

    public GetCommunicationCenterDataUseCase(@NotNull NotificationsRepository notificationsRepository, @NotNull NotificationsEmptyStateRepository notificationsEmptyStateRepository, @NotNull PushOptInReminderRepository pushOptInReminderRepository) {
        Intrinsics.checkNotNullParameter(notificationsRepository, "notificationsRepository");
        Intrinsics.checkNotNullParameter(notificationsEmptyStateRepository, "notificationsEmptyStateRepository");
        Intrinsics.checkNotNullParameter(pushOptInReminderRepository, "pushOptInReminderRepository");
        this.notificationsRepository = notificationsRepository;
        this.notificationsEmptyStateRepository = notificationsEmptyStateRepository;
        this.pushOptInReminderRepository = pushOptInReminderRepository;
    }

    @NotNull
    public final InterfaceC5604i<CommunicationCenterUiState> invoke() {
        return C5608k.m25701n(this.notificationsRepository.getNotifications(), this.notificationsEmptyStateRepository.getEmptyState(), this.pushOptInReminderRepository.getPushOptInReminder(), new C141551(null));
    }
}
