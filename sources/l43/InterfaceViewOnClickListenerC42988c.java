package l43;

import android.view.View;
import com.expedia.bookings.data.DrawableResource;
import gd3.EGDSIconSpotlightAttributes;
import kotlin.InterfaceC7551p;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGSlimCardViewModel.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u00012\u00020\u0002R\u0014\u0010\u0006\u001a\u00020\u00038&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0016\u0010\b\u001a\u0004\u0018\u00010\u00038&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005R\u0016\u0010\n\u001a\u0004\u0018\u00010\u00038&X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0005R\u0016\u0010\u000e\u001a\u0004\u0018\u00010\u000b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0016\u0010\u0010\u001a\u0004\u0018\u00010\u000b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\rR\u0014\u0010\u0012\u001a\u00020\u00118&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0017\u001a\u0004\u0018\u00010\u00148&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, m122960d2 = {"Ll43/c;", "Landroid/view/View$OnClickListener;", "Lc53/p;", "", "getPrimaryText", "()Ljava/lang/CharSequence;", "primaryText", "getSecondaryText", "secondaryText", "getSubText", "subText", "Lcom/expedia/bookings/data/DrawableResource;", "getSubTextIcon", "()Lcom/expedia/bookings/data/DrawableResource;", "subTextIcon", "getLeftGraphic", "leftGraphic", "", "isClickable", "()Z", "Lgd3/a;", "getEgdsIconSpotlightAttributes", "()Lgd3/a;", "egdsIconSpotlightAttributes", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: l43.c */
/* loaded from: classes3.dex */
public interface InterfaceViewOnClickListenerC42988c extends View.OnClickListener, InterfaceC7551p {
    EGDSIconSpotlightAttributes getEgdsIconSpotlightAttributes();

    DrawableResource getLeftGraphic();

    @NotNull
    CharSequence getPrimaryText();

    CharSequence getSecondaryText();

    CharSequence getSubText();

    DrawableResource getSubTextIcon();

    boolean isClickable();
}
