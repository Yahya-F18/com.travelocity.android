package com.expedia.communications.core.data.p106di;

import com.expedia.communications.core.data.sources.CommunicationsEntryPointDataSource;
import com.expedia.communications.core.data.sources.CommunicationsEntryPointDataSourceImpl;
import com.expedia.communications.core.data.sources.ConversationsDataSource;
import com.expedia.communications.core.data.sources.ConversationsDataSourceImpl;
import com.expedia.communications.core.data.sources.NotificationsDataSource;
import com.expedia.communications.core.data.sources.NotificationsDataSourceImpl;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: DataSourcesModule.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H'J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\nH'J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\rH'¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/communications/core/data/di/DataSourcesModule;", "", "<init>", "()V", "bindNotificationsDataSource", "Lcom/expedia/communications/core/data/sources/NotificationsDataSource;", "impl", "Lcom/expedia/communications/core/data/sources/NotificationsDataSourceImpl;", "bindConversationsDataSource", "Lcom/expedia/communications/core/data/sources/ConversationsDataSource;", "Lcom/expedia/communications/core/data/sources/ConversationsDataSourceImpl;", "bindCommunicationsEntryPointDataSource", "Lcom/expedia/communications/core/data/sources/CommunicationsEntryPointDataSource;", "Lcom/expedia/communications/core/data/sources/CommunicationsEntryPointDataSourceImpl;", "communications_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public abstract class DataSourcesModule {
    public static final int $stable = 0;

    @NotNull
    public abstract CommunicationsEntryPointDataSource bindCommunicationsEntryPointDataSource(@NotNull CommunicationsEntryPointDataSourceImpl impl);

    @NotNull
    public abstract ConversationsDataSource bindConversationsDataSource(@NotNull ConversationsDataSourceImpl impl);

    @NotNull
    public abstract NotificationsDataSource bindNotificationsDataSource(@NotNull NotificationsDataSourceImpl impl);
}
