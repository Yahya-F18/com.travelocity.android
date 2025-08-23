package com.expedia.hotels.infosite.etp.views;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.expedia.bookings.data.hotels.HotelOffersResponse;
import com.expedia.bookings.utils.KotterKnifeKt;
import com.expedia.hotels.C15181R;
import com.expedia.hotels.infosite.etp.p118vm.ETPContainerViewModel;
import com.expedia.hotels.infosite.etp.p118vm.ETPPriceOptionViewModel;
import com.expedia.hotels.infosite.freeCancellation.FreeCancellationSlimCardView;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import xs3.C83961b;
import zs3.InterfaceC88517g;

/* compiled from: ETPContainer.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0014¢\u0006\u0004\b\r\u0010\u000eR\u001b\u0010\u0014\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001b\u0010\u0019\u001a\u00020\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0011\u001a\u0004\b\u0017\u0010\u0018R\u001b\u0010\u001e\u001a\u00020\u001a8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u0011\u001a\u0004\b\u001c\u0010\u001dR\u0014\u0010 \u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0018\u0010\t\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\"¨\u0006#"}, m122960d2 = {"Lcom/expedia/hotels/infosite/etp/views/ETPContainer;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lcom/expedia/hotels/infosite/etp/vm/ETPContainerViewModel;", "viewModel", "", "bindViewModel", "(Lcom/expedia/hotels/infosite/etp/vm/ETPContainerViewModel;)V", "onDetachedFromWindow", "()V", "Landroid/widget/LinearLayout;", "priceOptionsContainer$delegate", "Lkotlin/properties/ReadOnlyProperty;", "getPriceOptionsContainer", "()Landroid/widget/LinearLayout;", "priceOptionsContainer", "Lcom/expedia/hotels/infosite/freeCancellation/FreeCancellationSlimCardView;", "freeCancellationSlimCard$delegate", "getFreeCancellationSlimCard", "()Lcom/expedia/hotels/infosite/freeCancellation/FreeCancellationSlimCardView;", "freeCancellationSlimCard", "Landroid/view/View;", "closeETPScreen$delegate", "getCloseETPScreen", "()Landroid/view/View;", "closeETPScreen", "Lxs3/b;", "compositeDisposable", "Lxs3/b;", "Lcom/expedia/hotels/infosite/etp/vm/ETPContainerViewModel;", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class ETPContainer extends ConstraintLayout {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(ETPContainer.class, "priceOptionsContainer", "getPriceOptionsContainer()Landroid/widget/LinearLayout;", 0)), Reflection.m123848l(new PropertyReference1Impl(ETPContainer.class, "freeCancellationSlimCard", "getFreeCancellationSlimCard()Lcom/expedia/hotels/infosite/freeCancellation/FreeCancellationSlimCardView;", 0)), Reflection.m123848l(new PropertyReference1Impl(ETPContainer.class, "closeETPScreen", "getCloseETPScreen()Landroid/view/View;", 0))};
    public static final int $stable = 8;

    /* renamed from: closeETPScreen$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty closeETPScreen;

    @NotNull
    private final C83961b compositeDisposable;

    /* renamed from: freeCancellationSlimCard$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty freeCancellationSlimCard;

    /* renamed from: priceOptionsContainer$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty priceOptionsContainer;
    private ETPContainerViewModel viewModel;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ETPContainer(@NotNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.priceOptionsContainer = KotterKnifeKt.bindView(this, C15181R.id.price_option_container);
        this.freeCancellationSlimCard = KotterKnifeKt.bindView(this, C15181R.id.free_cancellation_container);
        this.closeETPScreen = KotterKnifeKt.bindView(this, C15181R.id.close_etp_button);
        this.compositeDisposable = new C83961b();
        View.inflate(context, C15181R.layout.etp_container, this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final FreeCancellationSlimCardView getFreeCancellationSlimCard() {
        return (FreeCancellationSlimCardView) this.freeCancellationSlimCard.getValue(this, $$delegatedProperties[1]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LinearLayout getPriceOptionsContainer() {
        return (LinearLayout) this.priceOptionsContainer.getValue(this, $$delegatedProperties[0]);
    }

    public final void bindViewModel(@NotNull final ETPContainerViewModel viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.viewModel = viewModel;
        this.compositeDisposable.m264281d(viewModel.getPriceOptionsSubject().subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.infosite.etp.views.ETPContainer.bindViewModel.1
            @Override // zs3.InterfaceC88517g
            public final void accept(List<? extends HotelOffersResponse.HotelRoomResponse> list) {
                ETPContainer.this.getPriceOptionsContainer().removeAllViews();
                Context context = ETPContainer.this.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                ETPPriceOptionView eTPPriceOptionView = new ETPPriceOptionView(context, null);
                ETPPriceOptionViewModel eTPPriceOptionViewModel = new ETPPriceOptionViewModel(viewModel.getStringSource());
                eTPPriceOptionView.bindViewModel(eTPPriceOptionViewModel);
                eTPPriceOptionViewModel.getRoomOfferSubject().onNext(list.get(0));
                ETPContainer.this.getPriceOptionsContainer().addView(eTPPriceOptionView);
                eTPPriceOptionViewModel.getRoomPriceOptionSelection().subscribe(viewModel.getRoomPriceOptionSelection());
                int size = list.size();
                for (int i14 = 1; i14 < size; i14++) {
                    ETPContainer.this.getPriceOptionsContainer().addView(LayoutInflater.from(ETPContainer.this.getContext()).inflate(C15181R.layout.etp_divider, (ViewGroup) null));
                    Context context2 = ETPContainer.this.getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    ETPPriceOptionView eTPPriceOptionView2 = new ETPPriceOptionView(context2, null);
                    ETPPriceOptionViewModel eTPPriceOptionViewModel2 = new ETPPriceOptionViewModel(viewModel.getStringSource());
                    eTPPriceOptionView2.bindViewModel(eTPPriceOptionViewModel2);
                    eTPPriceOptionViewModel2.getRoomOfferSubject().onNext(list.get(i14));
                    ETPContainer.this.getPriceOptionsContainer().addView(eTPPriceOptionView2);
                    eTPPriceOptionViewModel2.getRoomPriceOptionSelection().subscribe(viewModel.getRoomPriceOptionSelection());
                }
            }
        }));
        this.compositeDisposable.mo25118a(viewModel.getFreeCancellationInfo().subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.infosite.etp.views.ETPContainer.bindViewModel.2
            @Override // zs3.InterfaceC88517g
            public final void accept(Pair<String, String> pair) {
                String strM122967a = pair.m122967a();
                String strM122968b = pair.m122968b();
                ETPContainer.this.getFreeCancellationSlimCard().setBorder();
                ETPContainer.this.getFreeCancellationSlimCard().getTitleContainer().setText(strM122967a);
                ETPContainer.this.getFreeCancellationSlimCard().getSubTitleContainer().setText(strM122968b);
                ETPContainer.this.findViewById(C15181R.id.banner_separator).setVisibility(0);
                ETPContainer.this.getFreeCancellationSlimCard().setVisibility(0);
            }
        }));
    }

    @NotNull
    public final View getCloseETPScreen() {
        return (View) this.closeETPScreen.getValue(this, $$delegatedProperties[2]);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ETPContainerViewModel eTPContainerViewModel = this.viewModel;
        if (eTPContainerViewModel != null) {
            eTPContainerViewModel.destroy();
        }
        this.compositeDisposable.m264282e();
    }
}
