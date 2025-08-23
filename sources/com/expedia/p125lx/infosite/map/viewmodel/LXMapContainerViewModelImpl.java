package com.expedia.p125lx.infosite.map.viewmodel;

import com.expedia.p125lx.C16007R;
import com.expedia.p125lx.dependency.LXDependencySource;
import com.expedia.p125lx.infosite.map.viewmodel.LXMapContainerViewModel;
import com.expedia.p125lx.infosite.map.viewmodel.LXMapContainerViewModelImpl;
import com.expedia.p125lx.infosite.redemption.data.LXRedemptionAddress;
import com.expedia.p125lx.infosite.redemption.viewmodel.LXRedemptionWidgetViewModelImpl;
import com.google.android.gms.maps.model.LatLng;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import sk.AndroidActivityDetailsActivityInfoQuery;
import vt3.C78332b;
import xs3.C83961b;

/* compiled from: LXMapContainerViewModelImpl.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\u000e\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R(\u0010\u0019\u001a\u0010\u0012\f\u0012\n \u0018*\u0004\u0018\u00010\u00170\u00170\u00168\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR(\u0010\u001e\u001a\u0010\u0012\f\u0012\n \u0018*\u0004\u0018\u00010\u001d0\u001d0\u00168\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u001a\u001a\u0004\b\u001f\u0010\u001cR(\u0010 \u001a\u0010\u0012\f\u0012\n \u0018*\u0004\u0018\u00010\r0\r0\u00168\u0016X\u0096\u0004¢\u0006\f\n\u0004\b \u0010\u001a\u001a\u0004\b!\u0010\u001cR(\u0010\"\u001a\u0010\u0012\f\u0012\n \u0018*\u0004\u0018\u00010\r0\r0\u00168\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\"\u0010\u001a\u001a\u0004\b#\u0010\u001cR\u001b\u0010)\u001a\u00020$8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u001b\u0010-\u001a\u00020\u001d8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b*\u0010&\u001a\u0004\b+\u0010,¨\u0006."}, m122960d2 = {"Lcom/expedia/lx/infosite/map/viewmodel/LXMapContainerViewModelImpl;", "Lcom/expedia/lx/infosite/map/viewmodel/LXMapContainerViewModel;", "Lcom/expedia/lx/dependency/LXDependencySource;", "lxDependencySource", "Lxs3/b;", "compositeDisposable", "<init>", "(Lcom/expedia/lx/dependency/LXDependencySource;Lxs3/b;)V", "Lsk/i$n;", "eventLocation", "", "Lcom/expedia/lx/infosite/redemption/data/LXRedemptionAddress;", "redemptionLocations", "", "prepareMapSection", "(Lsk/i$n;Ljava/util/List;)V", "Lcom/expedia/lx/dependency/LXDependencySource;", "getLxDependencySource", "()Lcom/expedia/lx/dependency/LXDependencySource;", "Lxs3/b;", "getCompositeDisposable", "()Lxs3/b;", "Lvt3/b;", "Lcom/google/android/gms/maps/model/LatLng;", "kotlin.jvm.PlatformType", "latLngStream", "Lvt3/b;", "getLatLngStream", "()Lvt3/b;", "", "displayEventLocationStream", "getDisplayEventLocationStream", "showRedemptionLocationLabelStream", "getShowRedemptionLocationLabelStream", "refreshViewStream", "getRefreshViewStream", "Lcom/expedia/lx/infosite/redemption/viewmodel/LXRedemptionWidgetViewModelImpl;", "redemptionViewModel$delegate", "Lkotlin/Lazy;", "getRedemptionViewModel", "()Lcom/expedia/lx/infosite/redemption/viewmodel/LXRedemptionWidgetViewModelImpl;", "redemptionViewModel", "eventLocationTitle$delegate", "getEventLocationTitle", "()Ljava/lang/String;", "eventLocationTitle", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class LXMapContainerViewModelImpl implements LXMapContainerViewModel {
    public static final int $stable = 8;

    @NotNull
    private final C83961b compositeDisposable;

    @NotNull
    private final C78332b<String> displayEventLocationStream;

    /* renamed from: eventLocationTitle$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy eventLocationTitle;

    @NotNull
    private final C78332b<LatLng> latLngStream;

    @NotNull
    private final LXDependencySource lxDependencySource;

    /* renamed from: redemptionViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy redemptionViewModel;

    @NotNull
    private final C78332b<Unit> refreshViewStream;

    @NotNull
    private final C78332b<Unit> showRedemptionLocationLabelStream;

    public LXMapContainerViewModelImpl(@NotNull LXDependencySource lxDependencySource, @NotNull C83961b compositeDisposable) {
        Intrinsics.checkNotNullParameter(lxDependencySource, "lxDependencySource");
        Intrinsics.checkNotNullParameter(compositeDisposable, "compositeDisposable");
        this.lxDependencySource = lxDependencySource;
        this.compositeDisposable = compositeDisposable;
        C78332b<LatLng> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.latLngStream = c78332bM246056c;
        C78332b<String> c78332bM246056c2 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c2, "create(...)");
        this.displayEventLocationStream = c78332bM246056c2;
        C78332b<Unit> c78332bM246056c3 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c3, "create(...)");
        this.showRedemptionLocationLabelStream = c78332bM246056c3;
        C78332b<Unit> c78332bM246056c4 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c4, "create(...)");
        this.refreshViewStream = c78332bM246056c4;
        this.redemptionViewModel = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: d83.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LXMapContainerViewModelImpl.redemptionViewModel_delegate$lambda$0(this.f73696d);
            }
        });
        this.eventLocationTitle = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: d83.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LXMapContainerViewModelImpl.eventLocationTitle_delegate$lambda$1(this.f73697d);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String eventLocationTitle_delegate$lambda$1(LXMapContainerViewModelImpl lXMapContainerViewModelImpl) {
        return lXMapContainerViewModelImpl.getLxDependencySource().getStringSource().fetch(C16007R.string.event_location_activity_details);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LXRedemptionWidgetViewModelImpl redemptionViewModel_delegate$lambda$0(LXMapContainerViewModelImpl lXMapContainerViewModelImpl) {
        return new LXRedemptionWidgetViewModelImpl(lXMapContainerViewModelImpl.getLxDependencySource());
    }

    @Override // com.expedia.p125lx.infosite.map.viewmodel.LXMapContainerViewModel
    public void cleanUp() {
        LXMapContainerViewModel.DefaultImpls.cleanUp(this);
    }

    @Override // com.expedia.p125lx.infosite.map.viewmodel.LXMapContainerViewModel
    @NotNull
    public C83961b getCompositeDisposable() {
        return this.compositeDisposable;
    }

    @Override // com.expedia.p125lx.infosite.map.viewmodel.LXMapContainerViewModel
    @NotNull
    public C78332b<String> getDisplayEventLocationStream() {
        return this.displayEventLocationStream;
    }

    @Override // com.expedia.p125lx.infosite.map.viewmodel.LXMapContainerViewModel
    @NotNull
    public String getEventLocationTitle() {
        return (String) this.eventLocationTitle.getValue();
    }

    @Override // com.expedia.p125lx.infosite.map.viewmodel.LXMapContainerViewModel
    @NotNull
    public C78332b<LatLng> getLatLngStream() {
        return this.latLngStream;
    }

    @Override // com.expedia.p125lx.infosite.map.viewmodel.LXMapContainerViewModel
    @NotNull
    public LXDependencySource getLxDependencySource() {
        return this.lxDependencySource;
    }

    @Override // com.expedia.p125lx.infosite.map.viewmodel.LXMapContainerViewModel
    @NotNull
    public C78332b<Unit> getRefreshViewStream() {
        return this.refreshViewStream;
    }

    @Override // com.expedia.p125lx.infosite.map.viewmodel.LXMapContainerViewModel
    @NotNull
    public C78332b<Unit> getShowRedemptionLocationLabelStream() {
        return this.showRedemptionLocationLabelStream;
    }

    public final void prepareMapSection(@NotNull AndroidActivityDetailsActivityInfoQuery.Event eventLocation, @NotNull List<LXRedemptionAddress> redemptionLocations) {
        Intrinsics.checkNotNullParameter(eventLocation, "eventLocation");
        Intrinsics.checkNotNullParameter(redemptionLocations, "redemptionLocations");
        C78332b<Unit> refreshViewStream = getRefreshViewStream();
        Unit unit = Unit.f159932a;
        refreshViewStream.onNext(unit);
        getLatLngStream().onNext(new LatLng(eventLocation.getCoordinates().getCoordinates().getLatitude(), eventLocation.getCoordinates().getCoordinates().getLongitude()));
        String formattedAddress = eventLocation.getFormattedAddress();
        if (formattedAddress != null && !StringsKt.m130339n0(formattedAddress)) {
            C78332b<String> displayEventLocationStream = getDisplayEventLocationStream();
            String formattedAddress2 = eventLocation.getFormattedAddress();
            if (formattedAddress2 == null) {
                formattedAddress2 = "";
            }
            displayEventLocationStream.onNext(formattedAddress2);
        }
        if (redemptionLocations.isEmpty()) {
            return;
        }
        getShowRedemptionLocationLabelStream().onNext(unit);
        getRedemptionViewModel().getRedemptionLocationsStream().onNext(redemptionLocations);
    }

    @Override // com.expedia.p125lx.infosite.map.viewmodel.LXMapContainerViewModel
    @NotNull
    public LXRedemptionWidgetViewModelImpl getRedemptionViewModel() {
        return (LXRedemptionWidgetViewModelImpl) this.redemptionViewModel.getValue();
    }

    public /* synthetic */ LXMapContainerViewModelImpl(LXDependencySource lXDependencySource, C83961b c83961b, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(lXDependencySource, (i14 & 2) != 0 ? new C83961b() : c83961b);
    }
}
