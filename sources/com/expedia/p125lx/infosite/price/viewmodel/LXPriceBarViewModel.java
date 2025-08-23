package com.expedia.p125lx.infosite.price.viewmodel;

import com.expedia.analytics.appsflyer.AppsFlyerConstants;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringTemplate;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.utils.Strings;
import com.expedia.p125lx.C16007R;
import com.expedia.p125lx.dependency.LXDependencySource;
import com.expedia.p125lx.infosite.price.PriceInfo;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;
import zs3.InterfaceC88517g;

/* compiled from: LXPriceBarViewModel.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\u000b¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R%\u0010\u0018\u001a\u0010\u0012\f\u0012\n \u0017*\u0004\u0018\u00010\u00060\u00060\u00168\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR%\u0010\u001c\u001a\u0010\u0012\f\u0012\n \u0017*\u0004\u0018\u00010\b0\b0\u00168\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0019\u001a\u0004\b\u001d\u0010\u001bR\u0014\u0010\u001f\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006!"}, m122960d2 = {"Lcom/expedia/lx/infosite/price/viewmodel/LXPriceBarViewModel;", "", "Lcom/expedia/lx/dependency/LXDependencySource;", "lxDependencySource", "<init>", "(Lcom/expedia/lx/dependency/LXDependencySource;)V", "Lcom/expedia/lx/infosite/price/PriceInfo;", "priceInfo", "", "getPriceString", "(Lcom/expedia/lx/infosite/price/PriceInfo;)Ljava/lang/CharSequence;", "", "activityHasVBP", "activityHasDiscount", "", "getPriceStringTemplateId", "(ZZ)I", "shouldShowSeeTicketsCTAVariantEGTnL", "()Z", "Lcom/expedia/lx/dependency/LXDependencySource;", "getLxDependencySource", "()Lcom/expedia/lx/dependency/LXDependencySource;", "Lvt3/b;", "kotlin.jvm.PlatformType", "priceInfoStream", "Lvt3/b;", "getPriceInfoStream", "()Lvt3/b;", "priceStringStream", "getPriceStringStream", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringSource", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class LXPriceBarViewModel {
    public static final int $stable = 8;

    @NotNull
    private final LXDependencySource lxDependencySource;

    @NotNull
    private final C78332b<PriceInfo> priceInfoStream;

    @NotNull
    private final C78332b<CharSequence> priceStringStream;

    @NotNull
    private final StringSource stringSource;

    public LXPriceBarViewModel(@NotNull LXDependencySource lxDependencySource) {
        Intrinsics.checkNotNullParameter(lxDependencySource, "lxDependencySource");
        this.lxDependencySource = lxDependencySource;
        C78332b<PriceInfo> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.priceInfoStream = c78332bM246056c;
        C78332b<CharSequence> c78332bM246056c2 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c2, "create(...)");
        this.priceStringStream = c78332bM246056c2;
        this.stringSource = lxDependencySource.getStringSource();
        c78332bM246056c.subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.infosite.price.viewmodel.LXPriceBarViewModel.1
            @Override // zs3.InterfaceC88517g
            public final void accept(PriceInfo priceInfo) {
                C78332b<CharSequence> priceStringStream = LXPriceBarViewModel.this.getPriceStringStream();
                LXPriceBarViewModel lXPriceBarViewModel = LXPriceBarViewModel.this;
                Intrinsics.m123812g(priceInfo);
                priceStringStream.onNext(lXPriceBarViewModel.getPriceString(priceInfo));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CharSequence getPriceString(PriceInfo priceInfo) {
        StringTemplate stringTemplateTemplate = this.stringSource.template(getPriceStringTemplateId(priceInfo.isVolumeBasedPricing(), Strings.isNotEmpty(priceInfo.getStrikeOut())));
        String strikeOut = priceInfo.getStrikeOut();
        if (strikeOut == null) {
            strikeOut = "";
        }
        return StringsKt.m130352t1(stringTemplateTemplate.putOptional("original_price", strikeOut).put(AppsFlyerConstants.PRICE, priceInfo.getLead()).put("per_ticket", priceInfo.getLabel()).formatFromHtml());
    }

    private final int getPriceStringTemplateId(boolean activityHasVBP, boolean activityHasDiscount) {
        if (!activityHasVBP) {
            if (activityHasVBP) {
                throw new NoWhenBranchMatchedException();
            }
            return C16007R.string.activity_price_per_traveler_TEMPLATE;
        }
        if (activityHasDiscount) {
            return C16007R.string.activity_price_per_traveler_with_vbp_and_discount_TEMPLATE;
        }
        if (activityHasDiscount) {
            throw new NoWhenBranchMatchedException();
        }
        return C16007R.string.activity_price_per_traveler_with_vbp_TEMPLATE;
    }

    @NotNull
    public final LXDependencySource getLxDependencySource() {
        return this.lxDependencySource;
    }

    @NotNull
    public final C78332b<PriceInfo> getPriceInfoStream() {
        return this.priceInfoStream;
    }

    @NotNull
    public final C78332b<CharSequence> getPriceStringStream() {
        return this.priceStringStream;
    }

    public final boolean shouldShowSeeTicketsCTAVariantEGTnL() {
        return this.lxDependencySource.getTnLEvaluator().isVariant(TnLMVTValue.LX_SEE_TICKETS_CTA_ON_PDP, true);
    }
}
