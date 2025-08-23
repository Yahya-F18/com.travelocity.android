package com.expedia.communications.domain.notifications;

import com.expedia.communications.data.repository.NotificationsRepository;
import du3.C23268a;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import qs1.EnumC63016y;

/* compiled from: UpdateNotificationStateUseCase.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J&\u0010\f\u001a\u00020\u000b2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\n\u001a\u00020\tH\u0086B¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/communications/domain/notifications/UpdateNotificationStateUseCase;", "", "Lcom/expedia/communications/data/repository/NotificationsRepository;", "notificationsRepository", "<init>", "(Lcom/expedia/communications/data/repository/NotificationsRepository;)V", "", "", "notificationsIds", "Lqs1/y;", "state", "", "invoke", "(Ljava/util/List;Lqs1/y;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/expedia/communications/data/repository/NotificationsRepository;", "communications_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class UpdateNotificationStateUseCase {
    public static final int $stable = 8;

    @NotNull
    private final NotificationsRepository notificationsRepository;

    public UpdateNotificationStateUseCase(@NotNull NotificationsRepository notificationsRepository) {
        Intrinsics.checkNotNullParameter(notificationsRepository, "notificationsRepository");
        this.notificationsRepository = notificationsRepository;
    }

    public final Object invoke(@NotNull List<String> list, @NotNull EnumC63016y enumC63016y, @NotNull Continuation<? super Unit> continuation) {
        Object objUpdateNotificationsState = this.notificationsRepository.updateNotificationsState(list, enumC63016y, continuation);
        return objUpdateNotificationsState == C23268a.m68194g() ? objUpdateNotificationsState : Unit.f159932a;
    }
}
