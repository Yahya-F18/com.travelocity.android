package x43;

import android.view.View;
import com.expedia.bookings.data.DrawableResource;
import java.util.List;
import kotlin.Metadata;

/* compiled from: EGTopViewNavigationViewModel.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0004R\u0016\u0010\u000b\u001a\u0004\u0018\u00010\b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u001e\u0010\u0010\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\r\u0018\u00010\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m122960d2 = {"Lx43/k;", "Landroid/view/View$OnClickListener;", "", "getPrimaryText", "()Ljava/lang/String;", "primaryText", "getSecondaryText", "secondaryText", "Lcom/expedia/bookings/data/DrawableResource$ResIdHolder;", "getNavIcon", "()Lcom/expedia/bookings/data/DrawableResource$ResIdHolder;", "navIcon", "", "Lx43/b;", "getRightActionItem", "()Ljava/util/List;", "rightActionItem", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: x43.k */
/* loaded from: classes3.dex */
public interface InterfaceViewOnClickListenerC81572k extends View.OnClickListener {
    DrawableResource.ResIdHolder getNavIcon();

    String getPrimaryText();

    List<InterfaceViewOnClickListenerC81563b> getRightActionItem();

    String getSecondaryText();
}
