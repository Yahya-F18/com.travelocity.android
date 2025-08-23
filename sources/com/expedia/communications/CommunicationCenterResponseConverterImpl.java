package com.expedia.communications;

import com.expedia.communications.data.model.NotificationsResourceKt;
import java.util.List;
import jg1.CommunicationCenterQuery;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import qs1.AbstractC63015x;

/* compiled from: CommunicationCenterResponseConverter.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005*\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\t\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\b¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/communications/CommunicationCenterResponseConverterImpl;", "Lcom/expedia/communications/CommunicationCenterResponseConverter;", "<init>", "()V", "Ljg1/e$d;", "", "Lqs1/x;", "toNotificationCenterMessageList", "(Ljg1/e$d;)Ljava/util/List;", "data", "convert", "communications_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class CommunicationCenterResponseConverterImpl implements CommunicationCenterResponseConverter {
    public static final int $stable = 0;

    private final List<AbstractC63015x> toNotificationCenterMessageList(CommunicationCenterQuery.Data data) {
        return NotificationsResourceKt.toNotificationsList(data);
    }

    @Override // com.expedia.communications.CommunicationCenterResponseConverter
    @NotNull
    public List<AbstractC63015x> convert(@NotNull CommunicationCenterQuery.Data data) {
        Intrinsics.checkNotNullParameter(data, "data");
        return toNotificationCenterMessageList(data);
    }
}
