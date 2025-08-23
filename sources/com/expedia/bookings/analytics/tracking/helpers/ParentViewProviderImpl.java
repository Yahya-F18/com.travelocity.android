package com.expedia.bookings.analytics.tracking.helpers;

import com.expedia.analytics.tracking.data.UISPrimeData;
import com.expedia.analytics.tracking.helpers.ParentViewProvider;
import com.expedia.cars.utils.ReqResponseLog;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ParentViewProviderImpl.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J \u0010\u0004\u001a\u00020\u00052\u0016\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\n\u0018\u00010\tH\u0016¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/bookings/analytics/tracking/helpers/ParentViewProviderImpl;", "Lcom/expedia/analytics/tracking/helpers/ParentViewProvider;", "<init>", "()V", "getParentView", "Lcom/expedia/analytics/tracking/data/UISPrimeData$ParentView;", "traceIdOfTheView", "", GraphQLAction.JSON_PROPERTY_EXTENSIONS, "", "", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class ParentViewProviderImpl implements ParentViewProvider {
    public static final int $stable = 0;

    @Override // com.expedia.analytics.tracking.helpers.ParentViewProvider
    @NotNull
    public UISPrimeData.ParentView getParentView(@NotNull String traceIdOfTheView) {
        Intrinsics.checkNotNullParameter(traceIdOfTheView, "traceIdOfTheView");
        return new UISPrimeData.ParentView("android.com.travelocity.android", traceIdOfTheView);
    }

    @Override // com.expedia.analytics.tracking.helpers.ParentViewProvider
    @NotNull
    public UISPrimeData.ParentView getParentView(Map<String, ? extends Object> extensions) {
        return getParentView(String.valueOf(extensions != null ? extensions.getOrDefault(ReqResponseLog.KEY_TRACE_ID, "") : null));
    }
}
