package com.expedia.bookings.utils.navigation;

import android.content.Context;
import android.os.Bundle;
import com.expedia.bookings.platformfeatures.LineOfBusiness;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: SDUISearchFormRouter.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\"\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH&¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/utils/navigation/SDUISearchFormRouter;", "", "goToSDUISearchForm", "", "context", "Landroid/content/Context;", "lob", "Lcom/expedia/bookings/platformfeatures/LineOfBusiness;", "animOptions", "Landroid/os/Bundle;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface SDUISearchFormRouter {
    void goToSDUISearchForm(@NotNull Context context, @NotNull LineOfBusiness lob, Bundle animOptions);
}
