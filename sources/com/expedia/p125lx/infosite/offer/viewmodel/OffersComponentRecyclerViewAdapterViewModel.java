package com.expedia.p125lx.infosite.offer.viewmodel;

import com.expedia.bookings.data.p075lx.LXInfositeParams;
import com.expedia.bookings.data.p075lx.LazyOffersState;
import com.expedia.p125lx.dependency.LXDependencySource;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.ActivityOfferFilterInput;
import org.jetbrains.annotations.NotNull;
import p707wk.OffersListComponent;
import vt3.C78332b;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;

/* compiled from: OffersComponentRecyclerViewAdapterViewModel.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J+\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R%\u0010\u0016\u001a\u0010\u0012\f\u0012\n \u0015*\u0004\u0018\u00010\u00140\u00140\u00138\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R%\u0010\u001a\u001a\u0010\u0012\f\u0012\n \u0015*\u0004\u0018\u00010\u00060\u00060\u00138\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0017\u001a\u0004\b\u001b\u0010\u0019R\"\u0010\u001d\u001a\u00020\u001c8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"¨\u0006#"}, m122960d2 = {"Lcom/expedia/lx/infosite/offer/viewmodel/OffersComponentRecyclerViewAdapterViewModel;", "", "Lcom/expedia/lx/dependency/LXDependencySource;", "lxDependencySource", "<init>", "(Lcom/expedia/lx/dependency/LXDependencySource;)V", "", "offerId", "Lmd0/z2;", "offerFilterInput", "Lws3/x;", "Lcom/expedia/bookings/data/lx/LazyOffersState;", "observer", "Lxs3/c;", "applyOfferFilters", "(Ljava/lang/String;Lmd0/z2;Lws3/x;)Lxs3/c;", "Lcom/expedia/lx/dependency/LXDependencySource;", "getLxDependencySource", "()Lcom/expedia/lx/dependency/LXDependencySource;", "Lvt3/b;", "Lwk/ic;", "kotlin.jvm.PlatformType", "sharedUIOffersComponentResponseStream", "Lvt3/b;", "getSharedUIOffersComponentResponseStream", "()Lvt3/b;", "prepareCreateTripResponseStream", "getPrepareCreateTripResponseStream", "Lcom/expedia/bookings/data/lx/LXInfositeParams;", "infositeParams", "Lcom/expedia/bookings/data/lx/LXInfositeParams;", "getInfositeParams", "()Lcom/expedia/bookings/data/lx/LXInfositeParams;", "setInfositeParams", "(Lcom/expedia/bookings/data/lx/LXInfositeParams;)V", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class OffersComponentRecyclerViewAdapterViewModel {
    public static final int $stable = 8;
    public LXInfositeParams infositeParams;

    @NotNull
    private final LXDependencySource lxDependencySource;

    @NotNull
    private final C78332b<String> prepareCreateTripResponseStream;

    @NotNull
    private final C78332b<OffersListComponent> sharedUIOffersComponentResponseStream;

    public OffersComponentRecyclerViewAdapterViewModel(@NotNull LXDependencySource lxDependencySource) {
        Intrinsics.checkNotNullParameter(lxDependencySource, "lxDependencySource");
        this.lxDependencySource = lxDependencySource;
        C78332b<OffersListComponent> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.sharedUIOffersComponentResponseStream = c78332bM246056c;
        C78332b<String> c78332bM246056c2 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c2, "create(...)");
        this.prepareCreateTripResponseStream = c78332bM246056c2;
    }

    @NotNull
    public final InterfaceC83962c applyOfferFilters(@NotNull String offerId, @NotNull ActivityOfferFilterInput offerFilterInput, @NotNull InterfaceC80856x<LazyOffersState> observer) {
        Intrinsics.checkNotNullParameter(offerId, "offerId");
        Intrinsics.checkNotNullParameter(offerFilterInput, "offerFilterInput");
        Intrinsics.checkNotNullParameter(observer, "observer");
        return this.lxDependencySource.getGraphQLLXServices().activityOfferDetail(offerId, offerFilterInput, getInfositeParams(), observer);
    }

    @NotNull
    public final LXInfositeParams getInfositeParams() {
        LXInfositeParams lXInfositeParams = this.infositeParams;
        if (lXInfositeParams != null) {
            return lXInfositeParams;
        }
        Intrinsics.m123828w("infositeParams");
        return null;
    }

    @NotNull
    public final LXDependencySource getLxDependencySource() {
        return this.lxDependencySource;
    }

    @NotNull
    public final C78332b<String> getPrepareCreateTripResponseStream() {
        return this.prepareCreateTripResponseStream;
    }

    @NotNull
    public final C78332b<OffersListComponent> getSharedUIOffersComponentResponseStream() {
        return this.sharedUIOffersComponentResponseStream;
    }

    public final void setInfositeParams(@NotNull LXInfositeParams lXInfositeParams) {
        Intrinsics.checkNotNullParameter(lXInfositeParams, "<set-?>");
        this.infositeParams = lXInfositeParams;
    }
}
