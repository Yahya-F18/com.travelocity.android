package o33;

import android.view.View;
import com.expedia.bookings.data.DrawableResource;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import java.util.List;
import kotlin.InterfaceC7551p;
import kotlin.Metadata;
import l33.EnumC42950a;
import x23.EGDSBadgeInfo;

/* compiled from: EGImageSlimCardViewModel.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u00012\u00020\u0002J\u000f\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0004\u0010\u0005R\u0016\u0010\t\u001a\u0004\u0018\u00010\u00068&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u001c\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0016\u0010\u0012\u001a\u0004\u0018\u00010\u000f8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\n8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\rR\u0016\u0010\u0019\u001a\u0004\u0018\u00010\u00168&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001b\u001a\u0004\u0018\u00010\u00068&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\bR\u0016\u0010\u001f\u001a\u0004\u0018\u00010\u001c8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001eR\u0016\u0010#\u001a\u0004\u0018\u00010 8&X¦\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\"¨\u0006$"}, m122960d2 = {"Lo33/f;", "Landroid/view/View$OnClickListener;", "Lc53/p;", "", "trackPriceAlertImpression", "()V", "", "getPrimary", "()Ljava/lang/CharSequence;", "primary", "", "", "getSecondaries", "()Ljava/util/List;", "secondaries", "Lcom/expedia/bookings/data/DrawableResource$ResIdHolder;", "getIcon", "()Lcom/expedia/bookings/data/DrawableResource$ResIdHolder;", IconElement.JSON_PROPERTY_ICON, "Lx23/b;", "getBadgeList", "badgeList", "Lcom/expedia/bookings/data/DrawableResource;", "getThumbnail", "()Lcom/expedia/bookings/data/DrawableResource;", "thumbnail", "getActionLabel", "actionLabel", "Ll33/a;", "getIconTheme", "()Ll33/a;", "iconTheme", "Lo33/a;", "getPriceAlertToggle", "()Lo33/a;", "priceAlertToggle", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: o33.f */
/* loaded from: classes3.dex */
public interface InterfaceViewOnClickListenerC56959f extends View.OnClickListener, InterfaceC7551p {
    CharSequence getActionLabel();

    List<EGDSBadgeInfo> getBadgeList();

    DrawableResource.ResIdHolder getIcon();

    EnumC42950a getIconTheme();

    EGIconToggle getPriceAlertToggle();

    CharSequence getPrimary();

    List<String> getSecondaries();

    DrawableResource getThumbnail();

    void trackPriceAlertImpression();
}
