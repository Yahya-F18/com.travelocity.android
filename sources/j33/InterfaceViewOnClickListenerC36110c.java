package j33;

import a53.InterfaceC0275d;
import android.view.View;
import com.expedia.bookings.data.DrawableResource;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import e53.EnumC24123c;
import java.util.List;
import kotlin.InterfaceC7551p;
import kotlin.Metadata;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import q23.InterfaceViewOnClickListenerC61881c;
import x23.EGDSBadgeInfo;

/* compiled from: EGFullBleedImageCardViewModel.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u00012\u00020\u0002R\u0014\u0010\u0006\u001a\u00020\u00038&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0016\u0010\n\u001a\u0004\u0018\u00010\u00078&X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0016\u0010\f\u001a\u0004\u0018\u00010\u00078&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\tR\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u00128VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0016\u001a\u00020\u00128VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0014R\u0014\u0010\u0018\u001a\u00020\u00128VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0014R\u001c\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\r8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0010R\u0016\u0010\u001d\u001a\u0004\u0018\u00010\u00078&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\tR\u0016\u0010 \u001a\u0004\u0018\u00010\u000e8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001fR\u0016\u0010$\u001a\u0004\u0018\u00010!8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010#R\u001c\u0010'\u001a\n\u0012\u0004\u0012\u00020%\u0018\u00010\r8&X¦\u0004¢\u0006\u0006\u001a\u0004\b&\u0010\u0010R\u0016\u0010+\u001a\u0004\u0018\u00010(8&X¦\u0004¢\u0006\u0006\u001a\u0004\b)\u0010*¨\u0006,"}, m122960d2 = {"Lj33/c;", "Landroid/view/View$OnClickListener;", "Lc53/p;", "Lcom/expedia/bookings/data/DrawableResource;", "getImage", "()Lcom/expedia/bookings/data/DrawableResource;", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "", "getPrimaryText", "()Ljava/lang/CharSequence;", "primaryText", "getSecondaryText", "secondaryText", "", "Lcom/expedia/bookings/data/DrawableResource$ResIdHolder;", "getBadges", "()Ljava/util/List;", "badges", "", "isEnabled", "()Z", "getShowScrim", "showScrim", "getImportantForAccessibility", "importantForAccessibility", "Lx23/b;", "getTopBadges", "topBadges", "getTripsViewContentItemPrimaryText", "tripsViewContentItemPrimaryText", "getTimerIcon", "()Lcom/expedia/bookings/data/DrawableResource$ResIdHolder;", "timerIcon", "Lq23/c;", "getInviteButton", "()Lq23/c;", "inviteButton", "La53/d;", "getEnrichedSecondaries", "enrichedSecondaries", "Le53/c;", "getLayoutTheme", "()Le53/c;", "layoutTheme", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: j33.c */
/* loaded from: classes3.dex */
public interface InterfaceViewOnClickListenerC36110c extends View.OnClickListener, InterfaceC7551p {

    /* compiled from: EGFullBleedImageCardViewModel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: j33.c$a */
    public static final class a {
        /* renamed from: a */
        public static boolean m108079a(@NotNull InterfaceViewOnClickListenerC36110c interfaceViewOnClickListenerC36110c) {
            return true;
        }

        /* renamed from: b */
        public static boolean m108080b(@NotNull InterfaceViewOnClickListenerC36110c interfaceViewOnClickListenerC36110c) {
            CharSequence primaryText = interfaceViewOnClickListenerC36110c.getPrimaryText();
            if (primaryText != null && !StringsKt.m130339n0(primaryText)) {
                return true;
            }
            CharSequence secondaryText = interfaceViewOnClickListenerC36110c.getSecondaryText();
            return (secondaryText == null || StringsKt.m130339n0(secondaryText)) ? false : true;
        }

        /* renamed from: c */
        public static boolean m108081c(@NotNull InterfaceViewOnClickListenerC36110c interfaceViewOnClickListenerC36110c) {
            return true;
        }
    }

    @NotNull
    List<DrawableResource.ResIdHolder> getBadges();

    List<InterfaceC0275d> getEnrichedSecondaries();

    @NotNull
    DrawableResource getImage();

    boolean getImportantForAccessibility();

    InterfaceViewOnClickListenerC61881c getInviteButton();

    EnumC24123c getLayoutTheme();

    CharSequence getPrimaryText();

    CharSequence getSecondaryText();

    boolean getShowScrim();

    DrawableResource.ResIdHolder getTimerIcon();

    List<EGDSBadgeInfo> getTopBadges();

    CharSequence getTripsViewContentItemPrimaryText();

    boolean isEnabled();
}
