package y33;

import android.view.View;
import com.expedia.bookings.data.DrawableResource;
import com.expedia.bookings.utils.Constants;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGMenuListItemViewModel.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u00012\u00020\u0002R\u0014\u0010\u0006\u001a\u00020\u00038&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0016\u0010\n\u001a\u0004\u0018\u00010\u00078&X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0016\u0010\f\u001a\u0004\u0018\u00010\u00038&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u0005¨\u0006\r"}, m122960d2 = {"Ly33/c;", "", "Landroid/view/View$OnClickListener;", "", "getPrimary", "()Ljava/lang/CharSequence;", "primary", "Lcom/expedia/bookings/data/DrawableResource$ResIdHolder;", "getIcon", "()Lcom/expedia/bookings/data/DrawableResource$ResIdHolder;", IconElement.JSON_PROPERTY_ICON, "getAccessibility", Constants.HOTEL_FILTER_ACCESSIBILITY, "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: y33.c */
/* loaded from: classes3.dex */
public interface InterfaceViewOnClickListenerC84765c extends View.OnClickListener {
    CharSequence getAccessibility();

    DrawableResource.ResIdHolder getIcon();

    @NotNull
    CharSequence getPrimary();
}
