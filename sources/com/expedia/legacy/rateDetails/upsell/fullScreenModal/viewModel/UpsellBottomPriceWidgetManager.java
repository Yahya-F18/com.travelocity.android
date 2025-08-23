package com.expedia.legacy.rateDetails.upsell.fullScreenModal.viewModel;

import com.expedia.legacy.rateDetails.upsell.data.OfferPricing;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;
import xs3.C83961b;
import zs3.InterfaceC88517g;

/* compiled from: UpsellBottomPriceWidgetManager.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0017\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\t\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0002H\u0002¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R1\u0010\u0014\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0007 \u0013*\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00020\u00020\u00128\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R0\u0010\u0018\u001a\u0010\u0012\f\u0012\n \u0013*\u0004\u0018\u00010\u00070\u00070\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0015\u001a\u0004\b\u0019\u0010\u0017\"\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Lcom/expedia/legacy/rateDetails/upsell/fullScreenModal/viewModel/UpsellBottomPriceWidgetManager;", "", "", "Lcom/expedia/legacy/rateDetails/upsell/data/OfferPricing;", "offerPricingList", "<init>", "(Ljava/util/List;)V", "", "fareFamilyCodesList", "getTotalPrice", "(Ljava/util/List;)Ljava/lang/String;", "", "onDestroy", "()V", "Ljava/util/List;", "Lxs3/b;", "compositeDisposable", "Lxs3/b;", "Lvt3/b;", "kotlin.jvm.PlatformType", "updatePriceSubject", "Lvt3/b;", "getUpdatePriceSubject", "()Lvt3/b;", "viewPriceSubject", "getViewPriceSubject", "setViewPriceSubject", "(Lvt3/b;)V", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public class UpsellBottomPriceWidgetManager {
    public static final int $stable = 8;

    @NotNull
    private final C83961b compositeDisposable;

    @NotNull
    private final List<OfferPricing> offerPricingList;

    @NotNull
    private final C78332b<List<String>> updatePriceSubject;

    @NotNull
    private C78332b<String> viewPriceSubject;

    public UpsellBottomPriceWidgetManager(@NotNull List<OfferPricing> offerPricingList) {
        Intrinsics.checkNotNullParameter(offerPricingList, "offerPricingList");
        this.offerPricingList = offerPricingList;
        C83961b c83961b = new C83961b();
        this.compositeDisposable = c83961b;
        C78332b<List<String>> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.updatePriceSubject = c78332bM246056c;
        C78332b<String> c78332bM246056c2 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c2, "create(...)");
        this.viewPriceSubject = c78332bM246056c2;
        c83961b.mo25118a(c78332bM246056c.subscribe(new InterfaceC88517g() { // from class: com.expedia.legacy.rateDetails.upsell.fullScreenModal.viewModel.UpsellBottomPriceWidgetManager.1
            @Override // zs3.InterfaceC88517g
            public final void accept(List<String> list) {
                C78332b<String> viewPriceSubject = UpsellBottomPriceWidgetManager.this.getViewPriceSubject();
                UpsellBottomPriceWidgetManager upsellBottomPriceWidgetManager = UpsellBottomPriceWidgetManager.this;
                Intrinsics.m123812g(list);
                viewPriceSubject.onNext(upsellBottomPriceWidgetManager.getTotalPrice(list));
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getTotalPrice(List<String> fareFamilyCodesList) {
        for (OfferPricing offerPricing : this.offerPricingList) {
            boolean z14 = true;
            int i14 = 0;
            for (Object obj : offerPricing.getLegFareList()) {
                int i15 = i14 + 1;
                if (i14 < 0) {
                    C41063f.m123537x();
                }
                if (!Intrinsics.m123810e((String) obj, fareFamilyCodesList.get(i14))) {
                    z14 = false;
                }
                i14 = i15;
            }
            if (z14) {
                return offerPricing.getPrice();
            }
        }
        return this.offerPricingList.get(0).getPrice();
    }

    @NotNull
    public final C78332b<List<String>> getUpdatePriceSubject() {
        return this.updatePriceSubject;
    }

    @NotNull
    public final C78332b<String> getViewPriceSubject() {
        return this.viewPriceSubject;
    }

    public final void onDestroy() {
        this.compositeDisposable.dispose();
    }

    public final void setViewPriceSubject(@NotNull C78332b<String> c78332b) {
        Intrinsics.checkNotNullParameter(c78332b, "<set-?>");
        this.viewPriceSubject = c78332b;
    }
}
