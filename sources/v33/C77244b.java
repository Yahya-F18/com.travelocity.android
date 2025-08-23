package v33;

import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.C4702h;
import com.egcomponents.C9494R;
import com.egcomponents.badge.BadgeWidget;
import com.expedia.android.design.C9671R;
import com.expedia.android.design.component.UDSCardView;
import com.expedia.android.design.component.UDSImage;
import com.expedia.android.design.component.UDSMoreInfoTrigger;
import com.expedia.android.design.component.UDSPriceLockup;
import com.expedia.bookings.widget.FavoriteIcon;
import com.expedia.bookings.widget.StarRatingBar;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import com.p063eg.android.p064ui.components.TextView;
import j23.AbstractC36062d;
import j23.InterfaceC36074p;
import kotlin.C7538e;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGLodgingCardViewHolderFactory.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÁ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J)\u0010\n\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0010\u0010\t\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b0\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lv33/b;", "Lj23/p;", "Lv33/a;", "<init>", "()V", "Landroid/view/ViewGroup;", LocalState.JSON_PROPERTY_PARENT, "Landroidx/recyclerview/widget/h$f;", "Lj23/d;", "diffCallback", "b", "(Landroid/view/ViewGroup;Landroidx/recyclerview/widget/h$f;)Lv33/a;", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: v33.b */
/* loaded from: classes3.dex */
public final class C77244b implements InterfaceC36074p<C77243a> {

    /* renamed from: a */
    @NotNull
    public static final C77244b f313904a = new C77244b();

    @Override // j23.InterfaceC36074p
    @NotNull
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public C77243a mo624a(@NotNull ViewGroup parent, @NotNull C4702h.f<AbstractC36062d<?>> diffCallback) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(diffCallback, "diffCallback");
        View viewInflate = C7538e.f38854a.inflate(C9494R.layout.lodging_card, parent, false);
        View viewFindViewById = ((UDSCardView) viewInflate.findViewById(C9494R.id.propertyCard)).findViewById(C9671R.id.card_featured_header);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(C9494R.id.propertyImage);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        UDSImage uDSImage = (UDSImage) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(C9494R.id.primaryBadge);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        BadgeWidget badgeWidget = (BadgeWidget) viewFindViewById3;
        View viewFindViewById4 = viewInflate.findViewById(C9494R.id.enrichedMessages);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        LinearLayout linearLayout = (LinearLayout) viewFindViewById4;
        View viewFindViewById5 = viewInflate.findViewById(C9494R.id.propertyName);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        TextView textView2 = (TextView) viewFindViewById5;
        View viewFindViewById6 = viewInflate.findViewById(C9494R.id.propertyStarRating);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        StarRatingBar starRatingBar = (StarRatingBar) viewFindViewById6;
        View viewFindViewById7 = viewInflate.findViewById(C9494R.id.propertyNeighborhood);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        TextView textView3 = (TextView) viewFindViewById7;
        View viewFindViewById8 = viewInflate.findViewById(C9494R.id.favoriteIcon);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
        FavoriteIcon favoriteIcon = (FavoriteIcon) viewFindViewById8;
        View viewFindViewById9 = viewInflate.findViewById(C9494R.id.secondaryBadge);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(...)");
        BadgeWidget badgeWidget2 = (BadgeWidget) viewFindViewById9;
        View viewFindViewById10 = viewInflate.findViewById(C9494R.id.guestRating);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById10, "findViewById(...)");
        TextView textView4 = (TextView) viewFindViewById10;
        View viewFindViewById11 = viewInflate.findViewById(C9494R.id.guestRatingSupportingMessage);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById11, "findViewById(...)");
        TextView textView5 = (TextView) viewFindViewById11;
        View viewFindViewById12 = viewInflate.findViewById(C9494R.id.featuresMessages);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById12, "findViewById(...)");
        LinearLayout linearLayout2 = (LinearLayout) viewFindViewById12;
        View viewFindViewById13 = viewInflate.findViewById(C9494R.id.loyaltyIcon);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById13, "findViewById(...)");
        UDSImage uDSImage2 = (UDSImage) viewFindViewById13;
        View viewFindViewById14 = viewInflate.findViewById(C9494R.id.loyaltyMessage);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById14, "findViewById(...)");
        TextView textView6 = (TextView) viewFindViewById14;
        View viewFindViewById15 = viewInflate.findViewById(C9494R.id.propertyPrice);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById15, "findViewById(...)");
        UDSPriceLockup uDSPriceLockup = (UDSPriceLockup) viewFindViewById15;
        View viewFindViewById16 = viewInflate.findViewById(C9494R.id.travelDates);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById16, "findViewById(...)");
        TextView textView7 = (TextView) viewFindViewById16;
        View viewFindViewById17 = viewInflate.findViewById(C9494R.id.legalDisclaimer);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById17, "findViewById(...)");
        UDSMoreInfoTrigger uDSMoreInfoTrigger = (UDSMoreInfoTrigger) viewFindViewById17;
        View viewFindViewById18 = viewInflate.findViewById(C9494R.id.urgentMessages);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById18, "findViewById(...)");
        LinearLayout linearLayout3 = (LinearLayout) viewFindViewById18;
        View viewFindViewById19 = viewInflate.findViewById(C9494R.id.soldOutLabel);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById19, "findViewById(...)");
        return new C77243a(viewInflate, textView, uDSImage, badgeWidget, linearLayout, textView2, starRatingBar, textView3, favoriteIcon, badgeWidget2, textView4, textView5, linearLayout2, uDSImage2, textView6, uDSPriceLockup, textView7, uDSMoreInfoTrigger, linearLayout3, (TextView) viewFindViewById19);
    }
}
