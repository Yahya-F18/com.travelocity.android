package h33;

import android.content.res.Resources;
import android.view.View;
import com.egcomponents.C9494R;
import com.egcomponents.badge.BadgeWidget;
import com.expedia.analytics.appsflyer.AppsFlyerConstants;
import com.expedia.android.design.component.UDSCardView;
import com.expedia.android.design.component.UDSImage;
import com.expedia.android.design.component.UDSPriceLockup;
import com.expedia.android.design.extensions.TextViewExtensionsKt;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.EGImageLoader;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.tokens.C18515R;
import com.p063eg.android.p064ui.components.TextView;
import j23.AbstractC36073o;
import kotlin.C7544i;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import n33.C53659a;
import org.jetbrains.annotations.NotNull;
import p005a3.C0149a;

/* compiled from: EGFlightCardViewHolder.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\u0010\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0013R\u0014\u0010\u0018\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0013R\u0014\u0010\u001a\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0013R\u0014\u0010\u001c\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0013R\u0014\u0010\u001e\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0013R\u0014\u0010\"\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010$\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\u0013R\u0014\u0010(\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010,\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u0010.\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010\u0013¨\u0006/"}, m122960d2 = {"Lh33/a;", "Lj23/o;", "Lh33/c;", "Landroid/view/View;", "view", "<init>", "(Landroid/view/View;)V", "viewModel", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lh33/c;)V", "d", "Landroid/view/View;", "Lcom/expedia/android/design/component/UDSCardView;", "e", "Lcom/expedia/android/design/component/UDSCardView;", "card", "Lcom/eg/android/ui/components/TextView;", PhoneLaunchActivity.TAG, "Lcom/eg/android/ui/components/TextView;", "timings", "g", "differentialDayArrival", "h", "urgencyMessaging", "i", "locations", "j", "durationAndStops", "k", "layoverInfo", "Lcom/expedia/android/design/component/UDSImage;", "l", "Lcom/expedia/android/design/component/UDSImage;", "airlineLogo", "m", "airlineName", "Lcom/expedia/android/design/component/UDSPriceLockup;", "n", "Lcom/expedia/android/design/component/UDSPriceLockup;", AppsFlyerConstants.PRICE, "Lcom/egcomponents/badge/BadgeWidget;", "o", "Lcom/egcomponents/badge/BadgeWidget;", "badge", "p", "covidHygieneMessaging", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: h33.a */
/* loaded from: classes3.dex */
public final class C31314a extends AbstractC36073o<InterfaceViewOnClickListenerC31316c> {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final View view;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final UDSCardView card;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final TextView timings;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final TextView differentialDayArrival;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final TextView urgencyMessaging;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final TextView locations;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final TextView durationAndStops;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final TextView layoverInfo;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final UDSImage airlineLogo;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final TextView airlineName;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final UDSPriceLockup price;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final BadgeWidget badge;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final TextView covidHygieneMessaging;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C31314a(@NotNull View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.view = view;
        View viewFindViewById = view.findViewById(C9494R.id.flightCell);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.card = (UDSCardView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(C9494R.id.flight_time);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.timings = (TextView) viewFindViewById2;
        View viewFindViewById3 = view.findViewById(C9494R.id.differential_day_arrival);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.differentialDayArrival = (TextView) viewFindViewById3;
        View viewFindViewById4 = view.findViewById(C9494R.id.urgency_messaging);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.urgencyMessaging = (TextView) viewFindViewById4;
        View viewFindViewById5 = view.findViewById(C9494R.id.location);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.locations = (TextView) viewFindViewById5;
        View viewFindViewById6 = view.findViewById(C9494R.id.duration_and_stops);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.durationAndStops = (TextView) viewFindViewById6;
        View viewFindViewById7 = view.findViewById(C9494R.id.layover_info);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        this.layoverInfo = (TextView) viewFindViewById7;
        View viewFindViewById8 = view.findViewById(C9494R.id.airline_logo);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
        this.airlineLogo = (UDSImage) viewFindViewById8;
        View viewFindViewById9 = view.findViewById(C9494R.id.airline_name);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(...)");
        this.airlineName = (TextView) viewFindViewById9;
        View viewFindViewById10 = view.findViewById(C9494R.id.flights_price);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById10, "findViewById(...)");
        this.price = (UDSPriceLockup) viewFindViewById10;
        View viewFindViewById11 = view.findViewById(C9494R.id.flight_badge);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById11, "findViewById(...)");
        this.badge = (BadgeWidget) viewFindViewById11;
        View viewFindViewById12 = view.findViewById(C9494R.id.covidHygieneMessage);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById12, "findViewById(...)");
        this.covidHygieneMessaging = (TextView) viewFindViewById12;
    }

    @Override // j23.AbstractC36073o
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public void mo616b(@NotNull InterfaceViewOnClickListenerC31316c viewModel) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.card.setFeatureHeaderText(viewModel.m93299H());
        this.timings.setText(viewModel.m93306i());
        TextViewExtensionsKt.setTextAndVisibility(this.differentialDayArrival, viewModel.m93302L());
        TextViewExtensionsKt.setTextAndVisibility(this.urgencyMessaging, viewModel.m93301K());
        this.locations.setText(viewModel.m93307i0());
        this.durationAndStops.setText(viewModel.m93305d0());
        TextViewExtensionsKt.setTextAndVisibility(this.layoverInfo, viewModel.m93309m0());
        EGImageLoader.DefaultImpls.load$default(C53659a.f214981a, this.airlineLogo.getImageView(), viewModel.m93303M(), C0149a.getDrawable(this.view.getContext(), C18515R.drawable.icon__flight_takeoff), null, 8, null);
        this.airlineName.setText(viewModel.m93304P());
        UDSPriceLockup uDSPriceLockup = this.price;
        viewModel.m93308k();
        C7544i.m31528a(uDSPriceLockup, null);
        this.price.setPrimarySubtextWeight(1);
        this.badge.m37127i(viewModel.m93298E());
        TextViewExtensionsKt.setTextAndVisibility(this.covidHygieneMessaging, viewModel.m93300I());
        this.view.setContentDescription(viewModel.getContentDescription());
        this.view.setOnClickListener(viewModel);
    }
}
