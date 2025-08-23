package v33;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatActivity;
import com.egcomponents.C9494R;
import com.egcomponents.badge.BadgeWidget;
import com.expedia.analytics.appsflyer.AppsFlyerConstants;
import com.expedia.android.design.component.UDSImage;
import com.expedia.android.design.component.UDSMoreInfoTrigger;
import com.expedia.android.design.component.UDSPriceLockup;
import com.expedia.android.design.extensions.ViewExtensionsKt;
import com.expedia.bookings.data.DrawableResource;
import com.expedia.bookings.factory.UDSTypographyFactoryImpl;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.EGImageLoader;
import com.expedia.bookings.widget.FavoriteIcon;
import com.expedia.bookings.widget.StarRatingBar;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import com.expediagroup.egds.tokens.C18515R;
import com.google.android.libraries.places.api.model.PlaceTypes;
import com.p063eg.android.p064ui.components.TextView;
import gk0.C30306b;
import io.ably.lib.transport.Defaults;
import j23.AbstractC36073o;
import java.util.List;
import java.util.Set;
import kotlin.C7540f;
import kotlin.C7544i;
import kotlin.C7557v;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n33.C53659a;
import org.jetbrains.annotations.NotNull;
import vt3.AbstractC78335e;
import zs3.InterfaceC88517g;

/* compiled from: EGLodgingCardViewHolder.kt */
@Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B§\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u0005\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0010\u001a\u00020\u0005\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0013\u001a\u00020\t\u0012\u0006\u0010\u0014\u001a\u00020\u0005\u0012\u0006\u0010\u0015\u001a\u00020\u0005\u0012\u0006\u0010\u0016\u001a\u00020\u000b\u0012\u0006\u0010\u0017\u001a\u00020\u0007\u0012\u0006\u0010\u0018\u001a\u00020\u0005\u0012\u0006\u0010\u001a\u001a\u00020\u0019\u0012\u0006\u0010\u001b\u001a\u00020\u0005\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u0012\u0006\u0010\u001e\u001a\u00020\u000b\u0012\u0006\u0010\u001f\u001a\u00020\u0005¢\u0006\u0004\b \u0010!J\u0017\u0010$\u001a\u00020#2\u0006\u0010\"\u001a\u00020\u0002H\u0017¢\u0006\u0004\b$\u0010%R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010&R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u0010\r\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010(R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0014\u0010\u0010\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u0010(R\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u0014\u0010\u0013\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u0010,R\u0014\u0010\u0014\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u0010(R\u0014\u0010\u0015\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u0010(R\u0014\u0010\u0016\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u0010.R\u0014\u0010\u0017\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010*R\u0014\u0010\u0018\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010(R\u0014\u0010\u001a\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\u0014\u0010\u001b\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010(R\u0014\u0010\u001d\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?R\u0014\u0010\u001e\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010.R\u0014\u0010\u001f\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010(R\u0014\u0010E\u001a\u00020B8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010D¨\u0006F"}, m122960d2 = {"Lv33/a;", "Lj23/o;", "Lv33/c;", "Landroid/view/View;", "view", "Lcom/eg/android/ui/components/TextView;", "pinnedText", "Lcom/expedia/android/design/component/UDSImage;", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "Lcom/egcomponents/badge/BadgeWidget;", "primaryBadge", "Landroid/widget/LinearLayout;", "enrichedMessages", "name", "Lcom/expedia/bookings/widget/StarRatingBar;", "starRating", PlaceTypes.NEIGHBORHOOD, "Lcom/expedia/bookings/widget/FavoriteIcon;", "favoriteIcon", "secondaryBadge", "guestRating", "guestRatingSupportMessage", "featuredMessages", "loyaltyIcon", "loyaltyMessage", "Lcom/expedia/android/design/component/UDSPriceLockup;", AppsFlyerConstants.PRICE, "dates", "Lcom/expedia/android/design/component/UDSMoreInfoTrigger;", "legalDisclaimer", "urgentMessages", "soldOutLabel", "<init>", "(Landroid/view/View;Lcom/eg/android/ui/components/TextView;Lcom/expedia/android/design/component/UDSImage;Lcom/egcomponents/badge/BadgeWidget;Landroid/widget/LinearLayout;Lcom/eg/android/ui/components/TextView;Lcom/expedia/bookings/widget/StarRatingBar;Lcom/eg/android/ui/components/TextView;Lcom/expedia/bookings/widget/FavoriteIcon;Lcom/egcomponents/badge/BadgeWidget;Lcom/eg/android/ui/components/TextView;Lcom/eg/android/ui/components/TextView;Landroid/widget/LinearLayout;Lcom/expedia/android/design/component/UDSImage;Lcom/eg/android/ui/components/TextView;Lcom/expedia/android/design/component/UDSPriceLockup;Lcom/eg/android/ui/components/TextView;Lcom/expedia/android/design/component/UDSMoreInfoTrigger;Landroid/widget/LinearLayout;Lcom/eg/android/ui/components/TextView;)V", "viewModel", "", "d", "(Lv33/c;)V", "Landroid/view/View;", "e", "Lcom/eg/android/ui/components/TextView;", PhoneLaunchActivity.TAG, "Lcom/expedia/android/design/component/UDSImage;", "g", "Lcom/egcomponents/badge/BadgeWidget;", "h", "Landroid/widget/LinearLayout;", "i", "j", "Lcom/expedia/bookings/widget/StarRatingBar;", "k", "l", "Lcom/expedia/bookings/widget/FavoriteIcon;", "m", "n", "o", "p", "q", "r", "s", "Lcom/expedia/android/design/component/UDSPriceLockup;", "t", "u", "Lcom/expedia/android/design/component/UDSMoreInfoTrigger;", Defaults.ABLY_VERSION_PARAM, "w", "Lc53/v;", "x", "Lc53/v;", "propertyEnrichedMessageSetter", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: v33.a */
/* loaded from: classes3.dex */
public final class C77243a extends AbstractC36073o<InterfaceViewOnClickListenerC77245c> {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final View view;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final TextView pinnedText;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final UDSImage image;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final BadgeWidget primaryBadge;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final LinearLayout enrichedMessages;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final TextView name;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final StarRatingBar starRating;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final TextView neighborhood;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final FavoriteIcon favoriteIcon;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final BadgeWidget secondaryBadge;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final TextView guestRating;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final TextView guestRatingSupportMessage;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final LinearLayout featuredMessages;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final UDSImage loyaltyIcon;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final TextView loyaltyMessage;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public final UDSPriceLockup price;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public final TextView dates;

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public final UDSMoreInfoTrigger legalDisclaimer;

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public final LinearLayout urgentMessages;

    /* renamed from: w, reason: from kotlin metadata */
    @NotNull
    public final TextView soldOutLabel;

    /* renamed from: x, reason: from kotlin metadata */
    @NotNull
    public final C7557v propertyEnrichedMessageSetter;

    /* compiled from: EGLodgingCardViewHolder.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: v33.a$a */
    public static final class a<T> implements InterfaceC88517g {

        /* renamed from: d */
        public final /* synthetic */ InterfaceViewOnClickListenerC77245c f313902d;

        /* renamed from: e */
        public final /* synthetic */ C77243a f313903e;

        public a(InterfaceViewOnClickListenerC77245c interfaceViewOnClickListenerC77245c, C77243a c77243a) {
            this.f313902d = interfaceViewOnClickListenerC77245c;
            this.f313903e = c77243a;
        }

        @Override // zs3.InterfaceC88517g
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(Set<String> it) {
            Intrinsics.checkNotNullParameter(it, "it");
            this.f313903e.favoriteIcon.updateFavoriteBackground(it.contains(this.f313902d.getId()));
            this.f313903e.favoriteIcon.setContentDescription(this.f313902d.m242484e0());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C77243a(@NotNull View view, @NotNull TextView pinnedText, @NotNull UDSImage image, @NotNull BadgeWidget primaryBadge, @NotNull LinearLayout enrichedMessages, @NotNull TextView name, @NotNull StarRatingBar starRating, @NotNull TextView neighborhood, @NotNull FavoriteIcon favoriteIcon, @NotNull BadgeWidget secondaryBadge, @NotNull TextView guestRating, @NotNull TextView guestRatingSupportMessage, @NotNull LinearLayout featuredMessages, @NotNull UDSImage loyaltyIcon, @NotNull TextView loyaltyMessage, @NotNull UDSPriceLockup price, @NotNull TextView dates, @NotNull UDSMoreInfoTrigger legalDisclaimer, @NotNull LinearLayout urgentMessages, @NotNull TextView soldOutLabel) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(pinnedText, "pinnedText");
        Intrinsics.checkNotNullParameter(image, "image");
        Intrinsics.checkNotNullParameter(primaryBadge, "primaryBadge");
        Intrinsics.checkNotNullParameter(enrichedMessages, "enrichedMessages");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(starRating, "starRating");
        Intrinsics.checkNotNullParameter(neighborhood, "neighborhood");
        Intrinsics.checkNotNullParameter(favoriteIcon, "favoriteIcon");
        Intrinsics.checkNotNullParameter(secondaryBadge, "secondaryBadge");
        Intrinsics.checkNotNullParameter(guestRating, "guestRating");
        Intrinsics.checkNotNullParameter(guestRatingSupportMessage, "guestRatingSupportMessage");
        Intrinsics.checkNotNullParameter(featuredMessages, "featuredMessages");
        Intrinsics.checkNotNullParameter(loyaltyIcon, "loyaltyIcon");
        Intrinsics.checkNotNullParameter(loyaltyMessage, "loyaltyMessage");
        Intrinsics.checkNotNullParameter(price, "price");
        Intrinsics.checkNotNullParameter(dates, "dates");
        Intrinsics.checkNotNullParameter(legalDisclaimer, "legalDisclaimer");
        Intrinsics.checkNotNullParameter(urgentMessages, "urgentMessages");
        Intrinsics.checkNotNullParameter(soldOutLabel, "soldOutLabel");
        this.view = view;
        this.pinnedText = pinnedText;
        this.image = image;
        this.primaryBadge = primaryBadge;
        this.enrichedMessages = enrichedMessages;
        this.name = name;
        this.starRating = starRating;
        this.neighborhood = neighborhood;
        this.favoriteIcon = favoriteIcon;
        this.secondaryBadge = secondaryBadge;
        this.guestRating = guestRating;
        this.guestRatingSupportMessage = guestRatingSupportMessage;
        this.featuredMessages = featuredMessages;
        this.loyaltyIcon = loyaltyIcon;
        this.loyaltyMessage = loyaltyMessage;
        this.price = price;
        this.dates = dates;
        this.legalDisclaimer = legalDisclaimer;
        this.urgentMessages = urgentMessages;
        this.soldOutLabel = soldOutLabel;
        Context context = view.getContext();
        Intrinsics.m123813h(context, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        this.propertyEnrichedMessageSetter = new C7557v(enrichedMessages, new UDSTypographyFactoryImpl((AppCompatActivity) context));
    }

    @Override // j23.AbstractC36073o
    @SuppressLint({"InflateParams"})
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public void mo616b(@NotNull InterfaceViewOnClickListenerC77245c viewModel) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        C30306b.m90561a(this.pinnedText, viewModel.m242490n0());
        C53659a c53659a = C53659a.f214981a;
        ImageView imageView = this.image.getImageView();
        DrawableResource drawableResourceM122970e = viewModel.m242477S().m122970e();
        C7540f c7540f = C7540f.f38857a;
        Context context = this.view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        EGImageLoader.DefaultImpls.load$default(c53659a, imageView, drawableResourceM122970e, c7540f.create(context), null, 8, null);
        this.image.getImageView().setColorFilter(viewModel.m242477S().m122971f());
        this.primaryBadge.m37127i(viewModel.m242485f0());
        ViewExtensionsKt.setVisibility(this.enrichedMessages, !viewModel.m242478T().isEmpty());
        this.propertyEnrichedMessageSetter.m31537a(viewModel.m242478T(), C18515R.color.neutral__white);
        C30306b.m90561a(this.name, viewModel.getName());
        this.starRating.convertStarToCircleIfApplicable(viewModel.m242486h0().getUseCircle());
        ViewExtensionsKt.setVisibility(this.starRating, viewModel.m242486h0().getRating() > 0.0f);
        this.starRating.setRating(viewModel.m242486h0().getRating());
        this.starRating.setStarColor(viewModel.m242486h0().getColor());
        C30306b.m90561a(this.neighborhood, viewModel.m242474O());
        ViewExtensionsKt.setVisibility(this.favoriteIcon, viewModel.m242475Q());
        this.favoriteIcon.updateFavoriteBackground(viewModel.m242483c0());
        this.secondaryBadge.m37127i(viewModel.m242489k0());
        C30306b.m90561a(this.guestRating, viewModel.m242481a0());
        C30306b.m90561a(this.guestRatingSupportMessage, viewModel.m242473C());
        this.featuredMessages.removeAllViews();
        List<CharSequence> listM242480Y = viewModel.m242480Y();
        if (listM242480Y != null) {
            for (CharSequence charSequence : listM242480Y) {
                View viewInflate = LayoutInflater.from(this.view.getContext()).inflate(C9494R.layout.hotel_cell_messages_item, (ViewGroup) null);
                Intrinsics.m123813h(viewInflate, "null cannot be cast to non-null type com.eg.android.ui.components.TextView");
                TextView textView = (TextView) viewInflate;
                textView.setText(charSequence);
                this.featuredMessages.addView(textView);
            }
        }
        LinearLayout linearLayout = this.featuredMessages;
        List<CharSequence> listM242480Y2 = viewModel.m242480Y();
        ViewExtensionsKt.setVisibility(linearLayout, !(listM242480Y2 == null || listM242480Y2.isEmpty()));
        UDSImage uDSImage = this.loyaltyIcon;
        CharSequence charSequenceM242476R = viewModel.m242476R();
        ViewExtensionsKt.setVisibility(uDSImage, !(charSequenceM242476R == null || charSequenceM242476R.length() == 0));
        C30306b.m90561a(this.loyaltyMessage, viewModel.m242476R());
        UDSPriceLockup uDSPriceLockup = this.price;
        viewModel.m242488k();
        C7544i.m31528a(uDSPriceLockup, null);
        C30306b.m90561a(this.dates, viewModel.m242479X());
        this.legalDisclaimer.setText(viewModel.m242487j0());
        UDSMoreInfoTrigger uDSMoreInfoTrigger = this.legalDisclaimer;
        CharSequence charSequenceM242487j0 = viewModel.m242487j0();
        ViewExtensionsKt.setVisibility(uDSMoreInfoTrigger, !(charSequenceM242487j0 == null || charSequenceM242487j0.length() == 0));
        this.urgentMessages.removeAllViews();
        List<CharSequence> listM242491x = viewModel.m242491x();
        if (listM242491x != null) {
            for (CharSequence charSequence2 : listM242491x) {
                View viewInflate2 = LayoutInflater.from(this.view.getContext()).inflate(C9494R.layout.hotel_cell_urgent_messages_item, (ViewGroup) null);
                Intrinsics.m123813h(viewInflate2, "null cannot be cast to non-null type com.eg.android.ui.components.TextView");
                TextView textView2 = (TextView) viewInflate2;
                textView2.setText(charSequence2);
                this.urgentMessages.addView(textView2);
            }
        }
        LinearLayout linearLayout2 = this.urgentMessages;
        List<CharSequence> listM242491x2 = viewModel.m242491x();
        ViewExtensionsKt.setVisibility(linearLayout2, !(listM242491x2 == null || listM242491x2.isEmpty()));
        C30306b.m90561a(this.soldOutLabel, viewModel.m242482b0());
        this.view.setOnClickListener(viewModel);
        this.price.setOnClickListener(viewModel);
        this.favoriteIcon.setOnClickListener(viewModel);
        this.favoriteIcon.setContentDescription(viewModel.m242484e0());
        AbstractC78335e<Set<String>> abstractC78335eM242492z = viewModel.m242492z();
        if (abstractC78335eM242492z != null) {
            abstractC78335eM242492z.subscribe(new a(viewModel, this));
        }
    }
}
