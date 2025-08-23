package q23;

import android.view.View;
import com.expedia.bookings.data.DrawableResource;
import com.expedia.bookings.utils.Constants;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGButtonViewModel.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001R\u0014\u0010\u0005\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004R\u0016\u0010\t\u001a\u0004\u0018\u00010\u00068&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\r\u001a\u00020\n8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u0011\u001a\u00020\u000e8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0013\u001a\u0004\u0018\u00010\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0004R\u0014\u0010\u0017\u001a\u00020\u00148&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, m122960d2 = {"Lq23/c;", "Landroid/view/View$OnClickListener;", "", "getText", "()Ljava/lang/CharSequence;", TextNodeElement.JSON_PROPERTY_TEXT, "Lcom/expedia/bookings/data/DrawableResource$ResIdHolder;", "getImage", "()Lcom/expedia/bookings/data/DrawableResource$ResIdHolder;", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "", "getEnabled", "()Z", "enabled", "Lq23/d;", "getWidth", "()Lq23/d;", OTUXParamsKeys.OT_UX_WIDTH, "getAccessibility", Constants.HOTEL_FILTER_ACCESSIBILITY, "", "getHorizontalAlignment", "()I", "horizontalAlignment", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: q23.c */
/* loaded from: classes3.dex */
public interface InterfaceViewOnClickListenerC61881c extends View.OnClickListener {
    CharSequence getAccessibility();

    boolean getEnabled();

    int getHorizontalAlignment();

    DrawableResource.ResIdHolder getImage();

    @NotNull
    CharSequence getText();

    @NotNull
    EnumC61882d getWidth();
}
