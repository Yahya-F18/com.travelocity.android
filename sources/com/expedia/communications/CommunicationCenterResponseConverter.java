package com.expedia.communications;

import java.util.List;
import jg1.CommunicationCenterQuery;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import qs1.AbstractC63015x;

/* compiled from: CommunicationCenterResponseConverter.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/communications/CommunicationCenterResponseConverter;", "", "Ljg1/e$d;", "data", "", "Lqs1/x;", "convert", "(Ljg1/e$d;)Ljava/util/List;", "communications_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface CommunicationCenterResponseConverter {
    @NotNull
    List<AbstractC63015x> convert(@NotNull CommunicationCenterQuery.Data data);
}
