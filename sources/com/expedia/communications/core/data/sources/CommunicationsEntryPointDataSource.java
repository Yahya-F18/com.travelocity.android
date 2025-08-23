package com.expedia.communications.core.data.sources;

import jg1.CommunicationCenterEntryPointQuery;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;

/* compiled from: CommunicationsEntryPointDataSource.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0003\u001a\u0004\u0018\u00010\u0002H¦@¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"Lcom/expedia/communications/core/data/sources/CommunicationsEntryPointDataSource;", "", "Ljg1/d$d;", "fetchEntryPoint", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "communications_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface CommunicationsEntryPointDataSource {
    Object fetchEntryPoint(@NotNull Continuation<? super CommunicationCenterEntryPointQuery.Data> continuation);
}
