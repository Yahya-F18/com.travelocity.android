package com.expedia.flights.rateDetails.brandPolicies;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import com.expedia.android.design.component.UDSExpandoCard;
import com.expedia.android.design.component.UDSExpandoListener;
import com.expedia.bookings.extensions.DisposableExtensionsKt;
import com.expedia.flights.C14424R;
import com.expedia.flights.rateDetails.tracking.FlightsRateDetailsTracking;
import com.expediagroup.egds.tokens.C18515R;
import com.p063eg.android.p064ui.components.TextView;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p005a3.C0149a;
import vt3.C78332b;
import xs3.C83961b;
import xs3.InterfaceC83962c;
import zs3.InterfaceC88517g;

/* compiled from: FlightsBrandPoliciesWidget.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000e\u001a\u00020\b2\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0010\u0010\nJ#\u0010\u0016\u001a\u00020\b2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\b¢\u0006\u0004\b\u0018\u0010\nR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001c\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0013\u0010\u001cR\u0016\u0010\u0015\u001a\u00020\u00148\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0015\u0010\u001dR\u0014\u0010\u001f\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u001b\u0010&\u001a\u00020!8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%¨\u0006'"}, m122960d2 = {"Lcom/expedia/flights/rateDetails/brandPolicies/FlightsBrandPoliciesWidget;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "setupData", "()V", "", "", "brandPolicies", "setupPoliciesList", "(Ljava/util/List;)V", "brandPoliciesExpandoListenerForTracking", "Lvt3/b;", "Lcom/expedia/flights/rateDetails/brandPolicies/BrandPoliciesData;", "brandPoliciesDataSubject", "Lcom/expedia/flights/rateDetails/tracking/FlightsRateDetailsTracking;", "rateDetailsTracking", "setup", "(Lvt3/b;Lcom/expedia/flights/rateDetails/tracking/FlightsRateDetailsTracking;)V", "disposeSubscriptions", "Landroid/util/AttributeSet;", "getAttrs", "()Landroid/util/AttributeSet;", "Lvt3/b;", "Lcom/expedia/flights/rateDetails/tracking/FlightsRateDetailsTracking;", "Lxs3/b;", "compositeDisposable", "Lxs3/b;", "Lcom/expedia/android/design/component/UDSExpandoCard;", "brandPoliciesExpandoCard$delegate", "Lkotlin/Lazy;", "getBrandPoliciesExpandoCard", "()Lcom/expedia/android/design/component/UDSExpandoCard;", "brandPoliciesExpandoCard", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class FlightsBrandPoliciesWidget extends LinearLayout {
    public static final int $stable = 8;
    private final AttributeSet attrs;
    private C78332b<BrandPoliciesData> brandPoliciesDataSubject;

    /* renamed from: brandPoliciesExpandoCard$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy brandPoliciesExpandoCard;

    @NotNull
    private final C83961b compositeDisposable;
    private FlightsRateDetailsTracking rateDetailsTracking;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlightsBrandPoliciesWidget(@NotNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.attrs = attributeSet;
        this.compositeDisposable = new C83961b();
        this.brandPoliciesExpandoCard = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.flights.rateDetails.brandPolicies.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return FlightsBrandPoliciesWidget.brandPoliciesExpandoCard_delegate$lambda$0(this.f52042d);
            }
        });
        View.inflate(context, C14424R.layout.brand_policies_expando_card_widget, this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final UDSExpandoCard brandPoliciesExpandoCard_delegate$lambda$0(FlightsBrandPoliciesWidget flightsBrandPoliciesWidget) {
        return (UDSExpandoCard) flightsBrandPoliciesWidget.findViewById(C14424R.id.brandPoliciesExpandoCard);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void brandPoliciesExpandoListenerForTracking() {
        getBrandPoliciesExpandoCard().setExpandoListener(new UDSExpandoListener() { // from class: com.expedia.flights.rateDetails.brandPolicies.FlightsBrandPoliciesWidget.brandPoliciesExpandoListenerForTracking.1
            @Override // com.expedia.android.design.component.UDSExpandoListener
            public void onCollapseClick() {
                FlightsRateDetailsTracking flightsRateDetailsTracking = FlightsBrandPoliciesWidget.this.rateDetailsTracking;
                if (flightsRateDetailsTracking == null) {
                    Intrinsics.m123828w("rateDetailsTracking");
                    flightsRateDetailsTracking = null;
                }
                flightsRateDetailsTracking.trackBrandPoliciesWidgetCollapseClick();
            }

            @Override // com.expedia.android.design.component.UDSExpandoListener
            public void onExpandClick() {
                FlightsRateDetailsTracking flightsRateDetailsTracking = FlightsBrandPoliciesWidget.this.rateDetailsTracking;
                if (flightsRateDetailsTracking == null) {
                    Intrinsics.m123828w("rateDetailsTracking");
                    flightsRateDetailsTracking = null;
                }
                flightsRateDetailsTracking.trackBrandPoliciesWidgetExpandClick();
            }

            @Override // com.expedia.android.design.component.UDSExpandoListener
            public void onCollapsed() {
            }

            @Override // com.expedia.android.design.component.UDSExpandoListener
            public void onExpanded() {
            }

            @Override // com.expedia.android.design.component.UDSExpandoListener
            public void onUpdate(float animatedFraction) {
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final UDSExpandoCard getBrandPoliciesExpandoCard() {
        Object value = this.brandPoliciesExpandoCard.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (UDSExpandoCard) value;
    }

    private final void setupData() {
        C78332b<BrandPoliciesData> c78332b = this.brandPoliciesDataSubject;
        if (c78332b == null) {
            Intrinsics.m123828w("brandPoliciesDataSubject");
            c78332b = null;
        }
        InterfaceC83962c interfaceC83962cSubscribe = c78332b.subscribe(new InterfaceC88517g() { // from class: com.expedia.flights.rateDetails.brandPolicies.FlightsBrandPoliciesWidget.setupData.1
            @Override // zs3.InterfaceC88517g
            public final void accept(BrandPoliciesData brandPoliciesData) throws Resources.NotFoundException {
                Pair<String, String> policyExpandCollapseString = brandPoliciesData.getPolicyExpandCollapseString();
                if (policyExpandCollapseString != null) {
                    FlightsBrandPoliciesWidget.this.getBrandPoliciesExpandoCard().setExpandText(policyExpandCollapseString.m122970e());
                    FlightsBrandPoliciesWidget.this.getBrandPoliciesExpandoCard().setCollapseText(policyExpandCollapseString.m122971f());
                    int dimensionPixelSize = FlightsBrandPoliciesWidget.this.getResources().getDimensionPixelSize(C18515R.dimen.sizing__6x);
                    int paddingTop = FlightsBrandPoliciesWidget.this.getBrandPoliciesExpandoCard().getHeaderView().getPaddingTop();
                    FlightsBrandPoliciesWidget.this.getBrandPoliciesExpandoCard().getHeaderView().setPadding(dimensionPixelSize, paddingTop, paddingTop, paddingTop);
                    FlightsBrandPoliciesWidget.this.setupPoliciesList(brandPoliciesData.getPolicies());
                    FlightsBrandPoliciesWidget.this.getBrandPoliciesExpandoCard().setUpdatedExpandedHeight(-10);
                    FlightsBrandPoliciesWidget.this.brandPoliciesExpandoListenerForTracking();
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, this.compositeDisposable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setupPoliciesList(List<String> brandPolicies) {
        LinearLayout linearLayout = (LinearLayout) getBrandPoliciesExpandoCard().findViewById(C14424R.id.policiesList);
        if (brandPolicies != null) {
            linearLayout.removeAllViews();
            getBrandPoliciesExpandoCard().setVisibility(0);
            linearLayout.setVisibility(0);
            for (String str : brandPolicies) {
                TextView textView = new TextView(getContext(), null);
                textView.setText(str);
                textView.setContentDescription(str);
                textView.setTextColor(C0149a.getColor(getContext(), C18515R.color.typography__paragraph__text_color));
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
                layoutParams.setMargins(0, getContext().getResources().getDimensionPixelSize(C18515R.dimen.spacing__3x), 0, 0);
                textView.setLayoutParams(layoutParams);
                linearLayout.addView(textView);
            }
        }
    }

    public final void disposeSubscriptions() {
        this.compositeDisposable.dispose();
    }

    public final AttributeSet getAttrs() {
        return this.attrs;
    }

    public final void setup(@NotNull C78332b<BrandPoliciesData> brandPoliciesDataSubject, @NotNull FlightsRateDetailsTracking rateDetailsTracking) {
        Intrinsics.checkNotNullParameter(brandPoliciesDataSubject, "brandPoliciesDataSubject");
        Intrinsics.checkNotNullParameter(rateDetailsTracking, "rateDetailsTracking");
        this.brandPoliciesDataSubject = brandPoliciesDataSubject;
        this.rateDetailsTracking = rateDetailsTracking;
        setupData();
    }
}
