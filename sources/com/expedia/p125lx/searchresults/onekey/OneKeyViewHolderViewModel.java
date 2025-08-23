package com.expedia.p125lx.searchresults.onekey;

import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5625s0;
import com.expedia.analytics.legacy.uisprime.UISConstants;
import com.expedia.bookings.data.p075lx.LxSearchParams;
import com.expedia.bookings.extensions.DisposableExtensionsKt;
import com.expedia.p125lx.common.LXOneKeyLoyaltyDataSource;
import com.expedia.p125lx.common.PageUsableDataConstants;
import com.expedia.p125lx.dependency.LXDependencySource;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41077t;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import md0.zl2;
import org.jetbrains.annotations.NotNull;
import p604sw.AndroidOneKeyLoyaltyBannerQuery;
import s72.UISPrimePageIdentity;
import uz2.AbstractC76863d;
import vt3.C78332b;
import xs3.C83961b;
import xs3.InterfaceC83962c;
import zs3.InterfaceC88511a;
import zs3.InterfaceC88517g;
import zs3.InterfaceC88527q;

/* compiled from: OneKeyViewHolderViewModel.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\u0005¢\u0006\u0004\b\u000b\u0010\nJ\r\u0010\f\u001a\u00020\u0005¢\u0006\u0004\b\f\u0010\nJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R \u0010\u001c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\u001a0\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR#\u0010\u001f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\u001a0\u001e8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u001d\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b#\u0010\u0013\u001a\u0004\b$\u0010\u0015¨\u0006%"}, m122960d2 = {"Lcom/expedia/lx/searchresults/onekey/OneKeyViewHolderViewModel;", "", "Lcom/expedia/lx/dependency/LXDependencySource;", "lxDependencySource", "Lvt3/b;", "", "swpChanged", "<init>", "(Lcom/expedia/lx/dependency/LXDependencySource;Lvt3/b;)V", "updateOneKeyState", "()V", "toggleSWP", "onBackPressed", "Ls72/s;", "getPageIdentity", "()Ls72/s;", "Lcom/expedia/lx/dependency/LXDependencySource;", "getLxDependencySource", "()Lcom/expedia/lx/dependency/LXDependencySource;", "Lvt3/b;", "getSwpChanged", "()Lvt3/b;", "Lxs3/b;", "compositeDisposable", "Lxs3/b;", "Law3/e0;", "Luz2/d;", "Lsw/a$b;", "_oneKeyState", "Law3/e0;", "Law3/s0;", "oneKeyState", "Law3/s0;", "getOneKeyState", "()Law3/s0;", "paramsUpdated", "getParamsUpdated", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class OneKeyViewHolderViewModel {
    public static final int $stable = 8;

    @NotNull
    private final InterfaceC5597e0<AbstractC76863d<AndroidOneKeyLoyaltyBannerQuery.Data>> _oneKeyState;

    @NotNull
    private final C83961b compositeDisposable;

    @NotNull
    private final LXDependencySource lxDependencySource;

    @NotNull
    private final InterfaceC5625s0<AbstractC76863d<AndroidOneKeyLoyaltyBannerQuery.Data>> oneKeyState;

    @NotNull
    private final C78332b<Unit> paramsUpdated;

    @NotNull
    private final C78332b<Unit> swpChanged;

    public OneKeyViewHolderViewModel(@NotNull LXDependencySource lxDependencySource, @NotNull C78332b<Unit> swpChanged) {
        Intrinsics.checkNotNullParameter(lxDependencySource, "lxDependencySource");
        Intrinsics.checkNotNullParameter(swpChanged, "swpChanged");
        this.lxDependencySource = lxDependencySource;
        this.swpChanged = swpChanged;
        C83961b c83961b = new C83961b();
        this.compositeDisposable = c83961b;
        InterfaceC5597e0<AbstractC76863d<AndroidOneKeyLoyaltyBannerQuery.Data>> interfaceC5597e0M25784a = C5629u0.m25784a(new AbstractC76863d.Loading(null, null, 2, null));
        this._oneKeyState = interfaceC5597e0M25784a;
        this.oneKeyState = interfaceC5597e0M25784a;
        C78332b<Unit> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.paramsUpdated = c78332bM246056c;
        InterfaceC83962c interfaceC83962cSubscribe = lxDependencySource.getUserLoginStateChangeListener().getUserLoginStateChanged().filter(new InterfaceC88527q() { // from class: com.expedia.lx.searchresults.onekey.OneKeyViewHolderViewModel.1
            @Override // zs3.InterfaceC88527q
            public final boolean test(Boolean it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return it.booleanValue();
            }
        }).distinct().subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.searchresults.onekey.OneKeyViewHolderViewModel.2
            @Override // zs3.InterfaceC88517g
            public final void accept(Boolean it) {
                Intrinsics.checkNotNullParameter(it, "it");
                OneKeyViewHolderViewModel.this.updateOneKeyState();
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, c83961b);
        InterfaceC83962c interfaceC83962cSubscribe2 = c78332bM246056c.subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.searchresults.onekey.OneKeyViewHolderViewModel.3
            @Override // zs3.InterfaceC88517g
            public final void accept(Unit unit) {
                OneKeyViewHolderViewModel.this.updateOneKeyState();
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe2, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe2, c83961b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateOneKeyState() {
        LXOneKeyLoyaltyDataSource oneKeyDataSource = this.lxDependencySource.getOneKeyDataSource();
        zl2 zl2Var = zl2.f207722r;
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        LxSearchParams lxSearchParams = this.lxDependencySource.getLxState().searchParams;
        oneKeyDataSource.oneKeyBanner(zl2Var, companion.m146518b(Boolean.valueOf(lxSearchParams != null ? lxSearchParams.getShopWithPoints() : true))).doOnComplete(new InterfaceC88511a() { // from class: com.expedia.lx.searchresults.onekey.d
            @Override // zs3.InterfaceC88511a
            public final void run() {
                OneKeyViewHolderViewModel.updateOneKeyState$lambda$0(this.f53327d);
            }
        }).subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.searchresults.onekey.OneKeyViewHolderViewModel.updateOneKeyState.2
            @Override // zs3.InterfaceC88517g
            public final void accept(AbstractC76863d<AndroidOneKeyLoyaltyBannerQuery.Data> it) {
                Intrinsics.checkNotNullParameter(it, "it");
                OneKeyViewHolderViewModel.this._oneKeyState.mo25601h(it);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updateOneKeyState$lambda$0(OneKeyViewHolderViewModel oneKeyViewHolderViewModel) {
        if (oneKeyViewHolderViewModel.oneKeyState.getValue() instanceof AbstractC76863d.Loading) {
            oneKeyViewHolderViewModel._oneKeyState.mo25601h(new AbstractC76863d.Error(null, new Exception("Timeout"), null, null, C41077t.m123590j(), 12, null));
        }
    }

    @NotNull
    public final LXDependencySource getLxDependencySource() {
        return this.lxDependencySource;
    }

    @NotNull
    public final InterfaceC5625s0<AbstractC76863d<AndroidOneKeyLoyaltyBannerQuery.Data>> getOneKeyState() {
        return this.oneKeyState;
    }

    @NotNull
    public final UISPrimePageIdentity getPageIdentity() {
        return new UISPrimePageIdentity(UISConstants.UISPrimeFunnelLocationType.SEARCH.getValue(), UISConstants.UISPrimeProductType.ACTIVITY.getValue(), PageUsableDataConstants.LX_SEARCH);
    }

    @NotNull
    public final C78332b<Unit> getParamsUpdated() {
        return this.paramsUpdated;
    }

    @NotNull
    public final C78332b<Unit> getSwpChanged() {
        return this.swpChanged;
    }

    public final void onBackPressed() {
        this.compositeDisposable.dispose();
    }

    public final void toggleSWP() {
        this.swpChanged.onNext(Unit.f159932a);
    }
}
