package v23;

import android.view.View;
import com.expedia.bookings.data.DrawableResource;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGInlineNotificationViewModel.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001R\u0014\u0010\u0005\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0004R\u0016\u0010\t\u001a\u0004\u0018\u00010\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\u0004R\u0016\u0010\u000b\u001a\u0004\u0018\u00010\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u0004R\u0016\u0010\u000f\u001a\u0004\u0018\u00010\f8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e¨\u0006\u0010"}, m122960d2 = {"Lv23/c;", "Landroid/view/View$OnClickListener;", "", "getBody", "()Ljava/lang/CharSequence;", "body", "getBottomLink", "bottomLink", "getBottomSecondaryLink", "bottomSecondaryLink", "getTitle", "title", "Lcom/expedia/bookings/data/DrawableResource$ResIdHolder;", "getIcon", "()Lcom/expedia/bookings/data/DrawableResource$ResIdHolder;", IconElement.JSON_PROPERTY_ICON, "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: v23.c */
/* loaded from: classes3.dex */
public interface InterfaceViewOnClickListenerC77210c extends View.OnClickListener {
    @NotNull
    CharSequence getBody();

    CharSequence getBottomLink();

    CharSequence getBottomSecondaryLink();

    DrawableResource.ResIdHolder getIcon();

    CharSequence getTitle();
}
