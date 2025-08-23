package com.expedia.analytics.tracking.helpers;

import com.expedia.analytics.tracking.data.UISPrimeData;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: ParentViewProvider.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J \u0010\u0002\u001a\u00020\u00032\u0016\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0007H&¨\u0006\b"}, m122960d2 = {"Lcom/expedia/analytics/tracking/helpers/ParentViewProvider;", "", "getParentView", "Lcom/expedia/analytics/tracking/data/UISPrimeData$ParentView;", "traceIdOfTheView", "", GraphQLAction.JSON_PROPERTY_EXTENSIONS, "", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface ParentViewProvider {
    @NotNull
    UISPrimeData.ParentView getParentView(@NotNull String traceIdOfTheView);

    @NotNull
    UISPrimeData.ParentView getParentView(Map<String, ? extends Object> extensions);
}
