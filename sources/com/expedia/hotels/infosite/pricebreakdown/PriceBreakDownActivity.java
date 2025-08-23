package com.expedia.hotels.infosite.pricebreakdown;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import androidx.fragment.app.FragmentManager;
import com.expedia.bookings.androidcommon.udsCommonActivity.UDSFullScreenDialogActivity;
import com.expedia.bookings.androidcommon.udsCommonActivity.UDSFullScreenDialogDisplayState;
import com.expedia.bookings.data.Codes;
import com.expedia.bookings.data.hotels.HotelOffersResponse;
import com.expedia.bookings.extensions.DisposableExtensionsKt;
import com.expedia.bookings.utils.KotterKnifeKt;
import com.expedia.hotels.C15181R;
import com.expedia.hotels.infosite.etp.ETPBottomSheetFragment;
import com.google.gson.C19427e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;
import xs3.C83961b;
import xs3.InterfaceC83962c;
import zs3.InterfaceC88517g;

/* compiled from: PriceBreakDownActivity.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u0019\u0010\t\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0014¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u000b\u0010\u0003R\"\u0010\r\u001a\u00020\f8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001b\u0010\u0018\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001a\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, m122960d2 = {"Lcom/expedia/hotels/infosite/pricebreakdown/PriceBreakDownActivity;", "Lcom/expedia/bookings/androidcommon/udsCommonActivity/UDSFullScreenDialogActivity;", "<init>", "()V", "", "initObserving", "initUI", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onDestroy", "Lcom/expedia/hotels/infosite/pricebreakdown/PriceBreakDownActivityVM;", "activityVM", "Lcom/expedia/hotels/infosite/pricebreakdown/PriceBreakDownActivityVM;", "getActivityVM", "()Lcom/expedia/hotels/infosite/pricebreakdown/PriceBreakDownActivityVM;", "setActivityVM", "(Lcom/expedia/hotels/infosite/pricebreakdown/PriceBreakDownActivityVM;)V", "Lcom/expedia/hotels/infosite/pricebreakdown/PriceDetailView;", "priceDetailBottomSheet$delegate", "Lkotlin/properties/ReadOnlyProperty;", "getPriceDetailBottomSheet", "()Lcom/expedia/hotels/infosite/pricebreakdown/PriceDetailView;", "priceDetailBottomSheet", "Lxs3/b;", "compositeDisposable", "Lxs3/b;", "Companion", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class PriceBreakDownActivity extends UDSFullScreenDialogActivity {
    public PriceBreakDownActivityVM activityVM;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(PriceBreakDownActivity.class, "priceDetailBottomSheet", "getPriceDetailBottomSheet()Lcom/expedia/hotels/infosite/pricebreakdown/PriceDetailView;", 0))};

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* renamed from: priceDetailBottomSheet$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty priceDetailBottomSheet = KotterKnifeKt.bindView(this, C15181R.id.price_detail_container);

    @NotNull
    private final C83961b compositeDisposable = new C83961b();

    /* compiled from: PriceBreakDownActivity.kt */
    @Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t¨\u0006\n"}, m122960d2 = {"Lcom/expedia/hotels/infosite/pricebreakdown/PriceBreakDownActivity$Companion;", "", "<init>", "()V", "createIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "data", "Lcom/expedia/hotels/infosite/pricebreakdown/PriceDetailData;", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final Intent createIntent(@NotNull Context context, @NotNull PriceDetailData data) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(data, "data");
            Intent intent = new Intent(context, (Class<?>) PriceBreakDownActivity.class);
            Bundle bundle = new Bundle();
            bundle.putString(Codes.PRICE_DETAILS_DATA, new C19427e().m53917x(data));
            intent.putExtras(bundle);
            intent.putExtra(UDSFullScreenDialogActivity.DISPLAY_STATE, UDSFullScreenDialogDisplayState.LIGHT_WITH_TOOLBAR);
            return intent;
        }

        private Companion() {
        }
    }

    private final PriceDetailView getPriceDetailBottomSheet() {
        return (PriceDetailView) this.priceDetailBottomSheet.getValue(this, $$delegatedProperties[0]);
    }

    private final void initObserving() {
        InterfaceC83962c interfaceC83962cSubscribe = getActivityVM().getShowETPBottomSheetSubject().subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.infosite.pricebreakdown.PriceBreakDownActivity.initObserving.1
            @Override // zs3.InterfaceC88517g
            public final void accept(HotelOffersResponse.HotelRoomResponse hotelRoomResponse) {
                final ETPBottomSheetFragment companion = ETPBottomSheetFragment.INSTANCE.getInstance();
                C78332b<HotelOffersResponse.HotelRoomResponse> roomPriceOptionSelection = companion.getRoomPriceOptionSelection();
                final PriceBreakDownActivity priceBreakDownActivity = PriceBreakDownActivity.this;
                InterfaceC83962c interfaceC83962cSubscribe2 = roomPriceOptionSelection.subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.infosite.pricebreakdown.PriceBreakDownActivity.initObserving.1.1
                    @Override // zs3.InterfaceC88517g
                    public final void accept(HotelOffersResponse.HotelRoomResponse hotelRoomResponse2) {
                        companion.dismiss();
                        PriceBreakDownActivityVM activityVM = priceBreakDownActivity.getActivityVM();
                        Intrinsics.m123812g(hotelRoomResponse2);
                        activityVM.selectRoomOption(hotelRoomResponse2);
                        priceBreakDownActivity.finish();
                    }
                });
                Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe2, "subscribe(...)");
                DisposableExtensionsKt.addTo(interfaceC83962cSubscribe2, PriceBreakDownActivity.this.compositeDisposable);
                Intrinsics.m123812g(hotelRoomResponse);
                FragmentManager supportFragmentManager = PriceBreakDownActivity.this.getSupportFragmentManager();
                Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                companion.show(hotelRoomResponse, supportFragmentManager);
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, this.compositeDisposable);
        InterfaceC83962c interfaceC83962cSubscribe2 = getActivityVM().getClosePriceBreakDownSubject().subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.infosite.pricebreakdown.PriceBreakDownActivity.initObserving.2
            @Override // zs3.InterfaceC88517g
            public final void accept(Unit unit) {
                PriceBreakDownActivity.this.finish();
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe2, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe2, this.compositeDisposable);
    }

    private final void initUI() throws Resources.NotFoundException {
        String stringExtra = getIntent().getStringExtra(Codes.PRICE_DETAILS_DATA);
        if (stringExtra != null) {
            PriceDetailData priceDetailData = (PriceDetailData) new C19427e().m53906l(stringExtra, PriceDetailData.class);
            PriceBreakDownActivityVM activityVM = getActivityVM();
            Intrinsics.m123812g(priceDetailData);
            activityVM.setPriceDetailData(priceDetailData);
        }
        getPriceDetailBottomSheet().bindViewModel(getActivityVM().getPriceDetailViewModel());
        String toolbarTitle = getActivityVM().getToolbarTitle();
        if (toolbarTitle != null) {
            setToolbarTitle(toolbarTitle);
        }
    }

    @NotNull
    public final PriceBreakDownActivityVM getActivityVM() {
        PriceBreakDownActivityVM priceBreakDownActivityVM = this.activityVM;
        if (priceBreakDownActivityVM != null) {
            return priceBreakDownActivityVM;
        }
        Intrinsics.m123828w("activityVM");
        return null;
    }

    @Override // com.expedia.bookings.androidcommon.udsCommonActivity.UDSFullScreenDialogActivity, com.expedia.bookings.androidcommon.p071ui.AbstractAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) throws Resources.NotFoundException {
        super.onCreate(savedInstanceState);
        setContentView(C15181R.layout.layout_price_detail_bottom_sheet);
        initUI();
        initObserving();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.compositeDisposable.m264282e();
    }

    public final void setActivityVM(@NotNull PriceBreakDownActivityVM priceBreakDownActivityVM) {
        Intrinsics.checkNotNullParameter(priceBreakDownActivityVM, "<set-?>");
        this.activityVM = priceBreakDownActivityVM;
    }
}
