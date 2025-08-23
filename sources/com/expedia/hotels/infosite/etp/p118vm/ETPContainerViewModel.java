package com.expedia.hotels.infosite.etp.p118vm;

import com.expedia.bookings.androidcommon.utils.fetchresource.IFetchResources;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.data.hotels.HotelOffersResponse;
import com.expedia.bookings.features.FeatureSource;
import com.expedia.bookings.platformfeatures.abacus.ABTestEvaluator;
import com.expedia.hotels.C15181R;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.C41076s;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;
import xs3.C83961b;
import zs3.InterfaceC88517g;

/* compiled from: ETPContainerViewModel.kt */
@Metadata(m122959d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ%\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR%\u0010#\u001a\u0010\u0012\f\u0012\n \"*\u0004\u0018\u00010!0!0 8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R%\u0010'\u001a\u0010\u0012\f\u0012\n \"*\u0004\u0018\u00010!0!0 8\u0006¢\u0006\f\n\u0004\b'\u0010$\u001a\u0004\b(\u0010&R1\u0010*\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020! \"*\n\u0012\u0004\u0012\u00020!\u0018\u00010)0)0 8\u0006¢\u0006\f\n\u0004\b*\u0010$\u001a\u0004\b+\u0010&R=\u0010,\u001a(\u0012$\u0012\"\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f \"*\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f\u0018\u00010\u000e0\u000e0 8\u0006¢\u0006\f\n\u0004\b,\u0010$\u001a\u0004\b-\u0010&R\u0014\u0010/\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100¨\u00061"}, m122960d2 = {"Lcom/expedia/hotels/infosite/etp/vm/ETPContainerViewModel;", "", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringSource", "Lcom/expedia/bookings/androidcommon/utils/fetchresource/IFetchResources;", "resources", "Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;", "abTestEvaluator", "Lcom/expedia/bookings/features/FeatureSource;", "featureSource", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/bookings/androidcommon/utils/fetchresource/IFetchResources;Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;Lcom/expedia/bookings/features/FeatureSource;)V", "", "formattedFreeCancellationDate", "Lkotlin/Pair;", "getCancellationTitle", "(Ljava/lang/String;)Lkotlin/Pair;", "", "destroy", "()V", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "getStringSource", "()Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "Lcom/expedia/bookings/androidcommon/utils/fetchresource/IFetchResources;", "getResources", "()Lcom/expedia/bookings/androidcommon/utils/fetchresource/IFetchResources;", "Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;", "getAbTestEvaluator", "()Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;", "Lcom/expedia/bookings/features/FeatureSource;", "getFeatureSource", "()Lcom/expedia/bookings/features/FeatureSource;", "Lvt3/b;", "Lcom/expedia/bookings/data/hotels/HotelOffersResponse$HotelRoomResponse;", "kotlin.jvm.PlatformType", "hotelRoomResponse", "Lvt3/b;", "getHotelRoomResponse", "()Lvt3/b;", "roomPriceOptionSelection", "getRoomPriceOptionSelection", "", "priceOptionsSubject", "getPriceOptionsSubject", "freeCancellationInfo", "getFreeCancellationInfo", "Lxs3/b;", "compositeDisposable", "Lxs3/b;", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class ETPContainerViewModel {
    public static final int $stable = 8;

    @NotNull
    private final ABTestEvaluator abTestEvaluator;

    @NotNull
    private final C83961b compositeDisposable;

    @NotNull
    private final FeatureSource featureSource;

    @NotNull
    private final C78332b<Pair<String, String>> freeCancellationInfo;

    @NotNull
    private final C78332b<HotelOffersResponse.HotelRoomResponse> hotelRoomResponse;

    @NotNull
    private final C78332b<List<HotelOffersResponse.HotelRoomResponse>> priceOptionsSubject;

    @NotNull
    private final IFetchResources resources;

    @NotNull
    private final C78332b<HotelOffersResponse.HotelRoomResponse> roomPriceOptionSelection;

    @NotNull
    private final StringSource stringSource;

    public ETPContainerViewModel(@NotNull StringSource stringSource, @NotNull IFetchResources resources, @NotNull ABTestEvaluator abTestEvaluator, @NotNull FeatureSource featureSource) {
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        Intrinsics.checkNotNullParameter(resources, "resources");
        Intrinsics.checkNotNullParameter(abTestEvaluator, "abTestEvaluator");
        Intrinsics.checkNotNullParameter(featureSource, "featureSource");
        this.stringSource = stringSource;
        this.resources = resources;
        this.abTestEvaluator = abTestEvaluator;
        this.featureSource = featureSource;
        C78332b<HotelOffersResponse.HotelRoomResponse> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.hotelRoomResponse = c78332bM246056c;
        C78332b<HotelOffersResponse.HotelRoomResponse> c78332bM246056c2 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c2, "create(...)");
        this.roomPriceOptionSelection = c78332bM246056c2;
        C78332b<List<HotelOffersResponse.HotelRoomResponse>> c78332bM246056c3 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c3, "create(...)");
        this.priceOptionsSubject = c78332bM246056c3;
        C78332b<Pair<String, String>> c78332bM246056c4 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c4, "create(...)");
        this.freeCancellationInfo = c78332bM246056c4;
        C83961b c83961b = new C83961b();
        this.compositeDisposable = c83961b;
        c83961b.mo25118a(c78332bM246056c.subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.infosite.etp.vm.ETPContainerViewModel.1
            @Override // zs3.InterfaceC88517g
            public final void accept(HotelOffersResponse.HotelRoomResponse hotelRoomResponse) {
                ArrayList arrayList = new ArrayList();
                Intrinsics.m123812g(hotelRoomResponse);
                arrayList.add(hotelRoomResponse);
                HotelOffersResponse.HotelRoomResponse payLaterOffer = hotelRoomResponse.payLaterOffer;
                if (payLaterOffer != null) {
                    Intrinsics.checkNotNullExpressionValue(payLaterOffer, "payLaterOffer");
                    arrayList.add(payLaterOffer);
                }
                ETPContainerViewModel.this.getPriceOptionsSubject().onNext(arrayList);
                if (hotelRoomResponse.hasFreeCancellation) {
                    ETPContainerViewModel.this.getFreeCancellationInfo().onNext(ETPContainerViewModel.this.getCancellationTitle(hotelRoomResponse.formattedFreeCancellationDate));
                }
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Pair<String, String> getCancellationTitle(String formattedFreeCancellationDate) {
        return new Pair<>(formattedFreeCancellationDate != null ? this.stringSource.fetchWithPhrase(C15181R.string.free_cancellation_before_TEMPLATE, C41076s.m123584f(TuplesKt.m122991a("date", formattedFreeCancellationDate))) : this.stringSource.fetch(C15181R.string.free_cancellation), this.stringSource.fetch(C15181R.string.hotel_free_cancellation_subtitle));
    }

    public final void destroy() {
        this.compositeDisposable.m264282e();
    }

    @NotNull
    public final ABTestEvaluator getAbTestEvaluator() {
        return this.abTestEvaluator;
    }

    @NotNull
    public final FeatureSource getFeatureSource() {
        return this.featureSource;
    }

    @NotNull
    public final C78332b<Pair<String, String>> getFreeCancellationInfo() {
        return this.freeCancellationInfo;
    }

    @NotNull
    public final C78332b<HotelOffersResponse.HotelRoomResponse> getHotelRoomResponse() {
        return this.hotelRoomResponse;
    }

    @NotNull
    public final C78332b<List<HotelOffersResponse.HotelRoomResponse>> getPriceOptionsSubject() {
        return this.priceOptionsSubject;
    }

    @NotNull
    public final IFetchResources getResources() {
        return this.resources;
    }

    @NotNull
    public final C78332b<HotelOffersResponse.HotelRoomResponse> getRoomPriceOptionSelection() {
        return this.roomPriceOptionSelection;
    }

    @NotNull
    public final StringSource getStringSource() {
        return this.stringSource;
    }
}
