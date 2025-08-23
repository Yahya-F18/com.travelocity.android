package com.expedia.p125lx.infosite.redemption.viewmodel;

import com.expedia.bookings.extensions.DisposableExtensionsKt;
import com.expedia.p125lx.dependency.LXDependencySource;
import com.expedia.p125lx.infosite.data.DistanceIconObject;
import com.expedia.p125lx.infosite.redemption.data.LXRedemptionAddress;
import com.expedia.p125lx.infosite.redemption.viewmodel.LXRedemptionWidgetViewModel;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;
import xs3.C83961b;
import xs3.InterfaceC83962c;
import zs3.InterfaceC88517g;

/* compiled from: LXRedemptionWidgetViewModelImpl.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bR1\u0010\r\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u000b \f*\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n0\n0\t8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R(\u0010\u0012\u001a\u0010\u0012\f\u0012\n \f*\u0004\u0018\u00010\u00110\u00110\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u000e\u001a\u0004\b\u0013\u0010\u0010R(\u0010\u0015\u001a\u0010\u0012\f\u0012\n \f*\u0004\u0018\u00010\u00140\u00140\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u000e\u001a\u0004\b\u0016\u0010\u0010R(\u0010\u0018\u001a\u0010\u0012\f\u0012\n \f*\u0004\u0018\u00010\u00170\u00170\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u000e\u001a\u0004\b\u0019\u0010\u0010R(\u0010\u001a\u001a\u0010\u0012\f\u0012\n \f*\u0004\u0018\u00010\u00170\u00170\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u000e\u001a\u0004\b\u001b\u0010\u0010R4\u0010\u001c\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u000b \f*\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n0\n0\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u000e\u001a\u0004\b\u001d\u0010\u0010R\u001b\u0010#\u001a\u00020\u001e8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u001a\u0010%\u001a\u00020$8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(¨\u0006)"}, m122960d2 = {"Lcom/expedia/lx/infosite/redemption/viewmodel/LXRedemptionWidgetViewModelImpl;", "Lcom/expedia/lx/infosite/redemption/viewmodel/LXRedemptionWidgetViewModel;", "Lcom/expedia/lx/dependency/LXDependencySource;", "lxDependencySource", "<init>", "(Lcom/expedia/lx/dependency/LXDependencySource;)V", "Lcom/expedia/lx/dependency/LXDependencySource;", "getLxDependencySource", "()Lcom/expedia/lx/dependency/LXDependencySource;", "Lvt3/b;", "", "Lcom/expedia/lx/infosite/redemption/data/LXRedemptionAddress;", "kotlin.jvm.PlatformType", "redemptionLocationsStream", "Lvt3/b;", "getRedemptionLocationsStream", "()Lvt3/b;", "", "refreshViewStream", "getRefreshViewStream", "", "redemptionDistanceIconStream", "getRedemptionDistanceIconStream", "", "redemptionDistanceTextStream", "getRedemptionDistanceTextStream", "redemptionContentStream", "getRedemptionContentStream", "redemptionAddressStream", "getRedemptionAddressStream", "Lcom/expedia/lx/infosite/redemption/viewmodel/LXRedemptionLocationPopUpViewModel;", "redemptionLocationPopUpViewModel$delegate", "Lkotlin/Lazy;", "getRedemptionLocationPopUpViewModel", "()Lcom/expedia/lx/infosite/redemption/viewmodel/LXRedemptionLocationPopUpViewModel;", "redemptionLocationPopUpViewModel", "Lxs3/b;", "compositeDisposable", "Lxs3/b;", "getCompositeDisposable", "()Lxs3/b;", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class LXRedemptionWidgetViewModelImpl implements LXRedemptionWidgetViewModel {
    public static final int $stable = 8;

    @NotNull
    private final C83961b compositeDisposable;

    @NotNull
    private final LXDependencySource lxDependencySource;

    @NotNull
    private final C78332b<List<LXRedemptionAddress>> redemptionAddressStream;

    @NotNull
    private final C78332b<String> redemptionContentStream;

    @NotNull
    private final C78332b<Integer> redemptionDistanceIconStream;

    @NotNull
    private final C78332b<String> redemptionDistanceTextStream;

    /* renamed from: redemptionLocationPopUpViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy redemptionLocationPopUpViewModel;

    @NotNull
    private final C78332b<List<LXRedemptionAddress>> redemptionLocationsStream;

    @NotNull
    private final C78332b<Unit> refreshViewStream;

    public LXRedemptionWidgetViewModelImpl(@NotNull LXDependencySource lxDependencySource) {
        Intrinsics.checkNotNullParameter(lxDependencySource, "lxDependencySource");
        this.lxDependencySource = lxDependencySource;
        C78332b<List<LXRedemptionAddress>> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.redemptionLocationsStream = c78332bM246056c;
        C78332b<Unit> c78332bM246056c2 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c2, "create(...)");
        this.refreshViewStream = c78332bM246056c2;
        C78332b<Integer> c78332bM246056c3 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c3, "create(...)");
        this.redemptionDistanceIconStream = c78332bM246056c3;
        C78332b<String> c78332bM246056c4 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c4, "create(...)");
        this.redemptionDistanceTextStream = c78332bM246056c4;
        C78332b<String> c78332bM246056c5 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c5, "create(...)");
        this.redemptionContentStream = c78332bM246056c5;
        C78332b<List<LXRedemptionAddress>> c78332bM246056c6 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c6, "create(...)");
        this.redemptionAddressStream = c78332bM246056c6;
        this.redemptionLocationPopUpViewModel = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.lx.infosite.redemption.viewmodel.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LXRedemptionWidgetViewModelImpl.redemptionLocationPopUpViewModel_delegate$lambda$0();
            }
        });
        this.compositeDisposable = new C83961b();
        InterfaceC83962c interfaceC83962cSubscribe = c78332bM246056c.subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.infosite.redemption.viewmodel.LXRedemptionWidgetViewModelImpl.1
            @Override // zs3.InterfaceC88517g
            public final void accept(List<LXRedemptionAddress> list) {
                LXRedemptionWidgetViewModelImpl.this.getRefreshViewStream().onNext(Unit.f159932a);
                Intrinsics.m123812g(list);
                if (list.isEmpty()) {
                    return;
                }
                LXRedemptionAddress lXRedemptionAddress = (LXRedemptionAddress) CollectionsKt.m123361v0(list);
                LXRedemptionWidgetViewModelImpl.this.getRedemptionContentStream().onNext(lXRedemptionAddress.getAddress());
                DistanceIconObject distanceIcon = lXRedemptionAddress.getDistanceIcon();
                if (distanceIcon != null) {
                    LXRedemptionWidgetViewModelImpl lXRedemptionWidgetViewModelImpl = LXRedemptionWidgetViewModelImpl.this;
                    lXRedemptionWidgetViewModelImpl.getRedemptionDistanceIconStream().onNext(Integer.valueOf(distanceIcon.getIcon()));
                    lXRedemptionWidgetViewModelImpl.getRedemptionDistanceTextStream().onNext(distanceIcon.getLabel());
                }
                LXRedemptionWidgetViewModelImpl.this.getRedemptionAddressStream().onNext(list);
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, getCompositeDisposable());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LXRedemptionLocationPopUpViewModel redemptionLocationPopUpViewModel_delegate$lambda$0() {
        return new LXRedemptionLocationPopUpViewModel();
    }

    @Override // com.expedia.p125lx.infosite.redemption.viewmodel.LXRedemptionWidgetViewModel
    public void cleanUp() {
        LXRedemptionWidgetViewModel.DefaultImpls.cleanUp(this);
    }

    @Override // com.expedia.p125lx.infosite.redemption.viewmodel.LXRedemptionWidgetViewModel
    @NotNull
    public C83961b getCompositeDisposable() {
        return this.compositeDisposable;
    }

    @Override // com.expedia.p125lx.infosite.redemption.viewmodel.LXRedemptionWidgetViewModel
    @NotNull
    public LXDependencySource getLxDependencySource() {
        return this.lxDependencySource;
    }

    @Override // com.expedia.p125lx.infosite.redemption.viewmodel.LXRedemptionWidgetViewModel
    @NotNull
    public C78332b<List<LXRedemptionAddress>> getRedemptionAddressStream() {
        return this.redemptionAddressStream;
    }

    @Override // com.expedia.p125lx.infosite.redemption.viewmodel.LXRedemptionWidgetViewModel
    @NotNull
    public C78332b<String> getRedemptionContentStream() {
        return this.redemptionContentStream;
    }

    @Override // com.expedia.p125lx.infosite.redemption.viewmodel.LXRedemptionWidgetViewModel
    @NotNull
    public C78332b<Integer> getRedemptionDistanceIconStream() {
        return this.redemptionDistanceIconStream;
    }

    @Override // com.expedia.p125lx.infosite.redemption.viewmodel.LXRedemptionWidgetViewModel
    @NotNull
    public C78332b<String> getRedemptionDistanceTextStream() {
        return this.redemptionDistanceTextStream;
    }

    @Override // com.expedia.p125lx.infosite.redemption.viewmodel.LXRedemptionWidgetViewModel
    @NotNull
    public LXRedemptionLocationPopUpViewModel getRedemptionLocationPopUpViewModel() {
        return (LXRedemptionLocationPopUpViewModel) this.redemptionLocationPopUpViewModel.getValue();
    }

    @NotNull
    public final C78332b<List<LXRedemptionAddress>> getRedemptionLocationsStream() {
        return this.redemptionLocationsStream;
    }

    @Override // com.expedia.p125lx.infosite.redemption.viewmodel.LXRedemptionWidgetViewModel
    @NotNull
    public C78332b<Unit> getRefreshViewStream() {
        return this.refreshViewStream;
    }

    @Override // com.expedia.p125lx.infosite.redemption.viewmodel.LXRedemptionWidgetViewModel
    public void trackLinkLXRedemptionPopUpDone() {
        LXRedemptionWidgetViewModel.DefaultImpls.trackLinkLXRedemptionPopUpDone(this);
    }

    @Override // com.expedia.p125lx.infosite.redemption.viewmodel.LXRedemptionWidgetViewModel
    public void trackLinkLXRedemptionReadMore() {
        LXRedemptionWidgetViewModel.DefaultImpls.trackLinkLXRedemptionReadMore(this);
    }
}
