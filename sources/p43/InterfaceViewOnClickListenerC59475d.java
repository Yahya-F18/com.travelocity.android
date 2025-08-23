package p43;

import android.view.View;
import com.expedia.bookings.data.DrawableResource;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: StepIndicatorItemData.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001R\u0014\u0010\u0005\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\u0004R\u0014\u0010\u000b\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u0004R\u0014\u0010\r\u001a\u00020\f8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0004R\u0014\u0010\u0012\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0004R\u0016\u0010\u0016\u001a\u0004\u0018\u00010\u00138&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lp43/d;", "Landroid/view/View$OnClickListener;", "", "getTitle", "()Ljava/lang/String;", "title", "getOrigin", "origin", "getDestination", "destination", "getA11yTitle", "a11yTitle", "", "isSelected", "()Z", "getSubTitle", "subTitle", "getA11ySubTitle", "a11ySubTitle", "Lcom/expedia/bookings/data/DrawableResource$ResIdHolder;", "getDividerIcon", "()Lcom/expedia/bookings/data/DrawableResource$ResIdHolder;", "dividerIcon", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: p43.d */
/* loaded from: classes3.dex */
public interface InterfaceViewOnClickListenerC59475d extends View.OnClickListener {
    @NotNull
    String getA11ySubTitle();

    @NotNull
    String getA11yTitle();

    @NotNull
    String getDestination();

    DrawableResource.ResIdHolder getDividerIcon();

    @NotNull
    String getOrigin();

    @NotNull
    String getSubTitle();

    @NotNull
    String getTitle();

    boolean isSelected();
}
