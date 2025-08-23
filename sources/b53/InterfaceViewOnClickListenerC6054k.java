package b53;

import android.view.View;
import com.expedia.bookings.data.DrawableResource;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGTypographyLinkViewModel.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001R\u0014\u0010\u0005\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00068&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u000b\u001a\u00020\u00068&X¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\bR\u0016\u0010\u000f\u001a\u0004\u0018\u00010\f8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\u0013\u001a\u0004\u0018\u00010\u00108&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, m122960d2 = {"Lb53/k;", "Landroid/view/View$OnClickListener;", "Lb53/a;", "getBaseStyle", "()Lb53/a;", "baseStyle", "", "getText", "()Ljava/lang/CharSequence;", TextNodeElement.JSON_PROPERTY_TEXT, "getContentDescription", "contentDescription", "Lcom/expedia/bookings/data/DrawableResource$ResIdHolder;", "getIcon", "()Lcom/expedia/bookings/data/DrawableResource$ResIdHolder;", IconElement.JSON_PROPERTY_ICON, "", "getListPosition", "()Ljava/lang/Integer;", "listPosition", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: b53.k */
/* loaded from: classes3.dex */
public interface InterfaceViewOnClickListenerC6054k extends View.OnClickListener {
    @NotNull
    EnumC6044a getBaseStyle();

    @NotNull
    CharSequence getContentDescription();

    DrawableResource.ResIdHolder getIcon();

    Integer getListPosition();

    @NotNull
    CharSequence getText();
}
