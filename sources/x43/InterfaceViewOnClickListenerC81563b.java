package x43;

import android.view.View;
import com.expedia.bookings.data.DrawableResource;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.Metadata;

/* compiled from: EGToolbarActionItem.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004R\u0016\u0010\t\u001a\u0004\u0018\u00010\u00068&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\u000b\u001a\u0004\u0018\u00010\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u0004¨\u0006\f"}, m122960d2 = {"Lx43/b;", "Landroid/view/View$OnClickListener;", "", "getText", "()Ljava/lang/String;", TextNodeElement.JSON_PROPERTY_TEXT, "Lcom/expedia/bookings/data/DrawableResource$ResIdHolder;", "getIcon", "()Lcom/expedia/bookings/data/DrawableResource$ResIdHolder;", IconElement.JSON_PROPERTY_ICON, "getAccessibilityData", "accessibilityData", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: x43.b */
/* loaded from: classes3.dex */
public interface InterfaceViewOnClickListenerC81563b extends View.OnClickListener {
    String getAccessibilityData();

    DrawableResource.ResIdHolder getIcon();

    String getText();
}
