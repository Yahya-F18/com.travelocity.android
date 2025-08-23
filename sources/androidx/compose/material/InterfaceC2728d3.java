package androidx.compose.material;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.hotels.utils.HotelDetailConstants;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: SnackbarHost.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00068&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\u000b\u001a\u0004\u0018\u00010\u00068&X¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\bR\u0014\u0010\u000f\u001a\u00020\f8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0010À\u0006\u0001"}, m122960d2 = {"Landroidx/compose/material/d3;", "", "", "performAction", "()V", "dismiss", "", "getMessage", "()Ljava/lang/String;", GrowthMobileProviderImpl.MESSAGE, "getActionLabel", "actionLabel", "Landroidx/compose/material/f3;", "getDuration", "()Landroidx/compose/material/f3;", HotelDetailConstants.LODGING_PDP_LOAD_VIEW_DURATION_KEY, "material_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.material.d3 */
/* loaded from: classes.dex */
public interface InterfaceC2728d3 {
    void dismiss();

    String getActionLabel();

    @NotNull
    EnumC2739f3 getDuration();

    @NotNull
    String getMessage();

    void performAction();
}
