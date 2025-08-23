package r33;

import android.view.View;
import com.expedia.bookings.data.DrawableResource;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import e53.AbstractC24121a;
import kotlin.InterfaceC7551p;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGImageViewModel.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u00012\u00020\u0002R\u0014\u0010\u0006\u001a\u00020\u00038&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0014\u0010\n\u001a\u00020\u00078&X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0014\u0010\f\u001a\u00020\u00078&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\t¨\u0006\r"}, m122960d2 = {"Lr33/c;", "Landroid/view/View$OnClickListener;", "Lc53/p;", "Lcom/expedia/bookings/data/DrawableResource;", "getImage", "()Lcom/expedia/bookings/data/DrawableResource;", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "Le53/a;", "getWidth", "()Le53/a;", OTUXParamsKeys.OT_UX_WIDTH, "getHeight", OTUXParamsKeys.OT_UX_HEIGHT, "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: r33.c */
/* loaded from: classes3.dex */
public interface InterfaceViewOnClickListenerC63619c extends View.OnClickListener, InterfaceC7551p {
    @NotNull
    AbstractC24121a getHeight();

    @NotNull
    DrawableResource getImage();

    @NotNull
    AbstractC24121a getWidth();
}
