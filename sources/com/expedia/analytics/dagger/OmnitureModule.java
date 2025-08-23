package com.expedia.analytics.dagger;

import com.expedia.analytics.legacy.cesc.CESCPersistenceProvider;
import com.expedia.analytics.legacy.cesc.MatchHandler;
import com.expedia.analytics.legacy.cesc.MatchHandlerImpl;
import com.expedia.analytics.legacy.cesc.SharedPrefsCESCPersistenceProvider;
import com.expedia.analytics.legacy.omniture.PageNameProvider;
import com.expedia.analytics.legacy.omniture.PageNameProviderImpl;
import com.expedia.analytics.legacy.omniture.PageNameSetter;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: OmnitureModule.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H'J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0005H'J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH'J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u000eH'¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/analytics/dagger/OmnitureModule;", "", "bindsPageNameSetter", "Lcom/expedia/analytics/legacy/omniture/PageNameSetter;", "pageNameProvider", "Lcom/expedia/analytics/legacy/omniture/PageNameProviderImpl;", "bindsPageNameProvider", "Lcom/expedia/analytics/legacy/omniture/PageNameProvider;", "bindsCESCPersistenceProvider", "Lcom/expedia/analytics/legacy/cesc/CESCPersistenceProvider;", "impl", "Lcom/expedia/analytics/legacy/cesc/SharedPrefsCESCPersistenceProvider;", "bindMatchHandler", "Lcom/expedia/analytics/legacy/cesc/MatchHandler;", "Lcom/expedia/analytics/legacy/cesc/MatchHandlerImpl;", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface OmnitureModule {
    @NotNull
    MatchHandler bindMatchHandler(@NotNull MatchHandlerImpl impl);

    @NotNull
    CESCPersistenceProvider bindsCESCPersistenceProvider(@NotNull SharedPrefsCESCPersistenceProvider impl);

    @NotNull
    PageNameProvider bindsPageNameProvider(@NotNull PageNameProviderImpl pageNameProvider);

    @NotNull
    PageNameSetter bindsPageNameSetter(@NotNull PageNameProviderImpl pageNameProvider);
}
