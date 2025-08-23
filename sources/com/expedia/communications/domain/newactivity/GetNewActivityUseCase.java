package com.expedia.communications.domain.newactivity;

import aw3.InterfaceC5604i;
import com.expedia.communications.data.repository.CommunicationNewActivityRepository;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import qs1.CommunicationNewActivityModel;

/* compiled from: GetNewActivityUseCase.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0086\u0002¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\n¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/communications/domain/newactivity/GetNewActivityUseCase;", "", "Lcom/expedia/communications/data/repository/CommunicationNewActivityRepository;", "newActivityRepository", "<init>", "(Lcom/expedia/communications/data/repository/CommunicationNewActivityRepository;)V", "Law3/i;", "Lqs1/c;", "invoke", "()Law3/i;", "Lcom/expedia/communications/data/repository/CommunicationNewActivityRepository;", "communications_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class GetNewActivityUseCase {
    public static final int $stable = 8;

    @NotNull
    private final CommunicationNewActivityRepository newActivityRepository;

    public GetNewActivityUseCase(@NotNull CommunicationNewActivityRepository newActivityRepository) {
        Intrinsics.checkNotNullParameter(newActivityRepository, "newActivityRepository");
        this.newActivityRepository = newActivityRepository;
    }

    @NotNull
    public final InterfaceC5604i<CommunicationNewActivityModel> invoke() {
        return this.newActivityRepository.getNewActivity();
    }
}
