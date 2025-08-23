package com.expedia.p125lx.infosite.price.viewmodel;

import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.p125lx.common.LXUtils;
import com.expedia.p125lx.dependency.LXDependencySource;
import com.expedia.p125lx.infosite.price.PriceDisplayInfo;
import com.expedia.p125lx.infosite.price.viewmodel.LXPriceWidgetViewModelInterface;
import com.expedia.p125lx.infosite.textinfo.LXTextInfoIconViewModel;
import com.expedia.util.Optional;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import p707wk.ActivityPrice;
import p813zj.Money;
import vt3.C78332b;

/* compiled from: LXPriceWidgetViewModel.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u000b\u001a\u0004\b\f\u0010\rR(\u0010\u0011\u001a\u0010\u0012\f\u0012\n \u0010*\u0004\u0018\u00010\u000f0\u000f0\u000e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R(\u0010\u0015\u001a\u0010\u0012\f\u0012\n \u0010*\u0004\u0018\u00010\u000f0\u000f0\u000e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0012\u001a\u0004\b\u0016\u0010\u0014R(\u0010\u0017\u001a\u0010\u0012\f\u0012\n \u0010*\u0004\u0018\u00010\u000f0\u000f0\u000e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0012\u001a\u0004\b\u0018\u0010\u0014R(\u0010\u0019\u001a\u0010\u0012\f\u0012\n \u0010*\u0004\u0018\u00010\u000f0\u000f0\u000e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u0012\u001a\u0004\b\u001a\u0010\u0014R(\u0010\u001b\u001a\u0010\u0012\f\u0012\n \u0010*\u0004\u0018\u00010\u000f0\u000f0\u000e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u0012\u001a\u0004\b\u001c\u0010\u0014R(\u0010\u001e\u001a\u0010\u0012\f\u0012\n \u0010*\u0004\u0018\u00010\u001d0\u001d0\u000e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u0012\u001a\u0004\b\u001f\u0010\u0014R(\u0010 \u001a\u0010\u0012\f\u0012\n \u0010*\u0004\u0018\u00010\u000f0\u000f0\u000e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b \u0010\u0012\u001a\u0004\b!\u0010\u0014R4\u0010#\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u000f \u0010*\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\"0\"0\u000e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b#\u0010\u0012\u001a\u0004\b$\u0010\u0014R\u001a\u0010&\u001a\u00020%8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u0018\u0010*\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+¨\u0006,"}, m122960d2 = {"Lcom/expedia/lx/infosite/price/viewmodel/LXPriceWidgetViewModel;", "Lcom/expedia/lx/infosite/price/viewmodel/LXPriceWidgetViewModelInterface;", "Lcom/expedia/lx/dependency/LXDependencySource;", "lxDependencySource", "<init>", "(Lcom/expedia/lx/dependency/LXDependencySource;)V", "Lcom/expedia/lx/infosite/price/PriceDisplayInfo;", "info", "", "displayInfo", "(Lcom/expedia/lx/infosite/price/PriceDisplayInfo;)V", "Lcom/expedia/lx/dependency/LXDependencySource;", "getLxDependencySource", "()Lcom/expedia/lx/dependency/LXDependencySource;", "Lvt3/b;", "", "kotlin.jvm.PlatformType", "activityTitleStream", "Lvt3/b;", "getActivityTitleStream", "()Lvt3/b;", "originalPriceStream", "getOriginalPriceStream", "priceStream", "getPriceStream", "priceContDescStream", "getPriceContDescStream", "perTicketTypeStream", "getPerTicketTypeStream", "", "vbpVisibility", "getVbpVisibility", "loyaltyPointsStream", "getLoyaltyPointsStream", "Lcom/expedia/util/Optional;", "showPriceDisclaimerStream", "getShowPriceDisclaimerStream", "Lcom/expedia/lx/infosite/textinfo/LXTextInfoIconViewModel;", "vbpContainerViewModel", "Lcom/expedia/lx/infosite/textinfo/LXTextInfoIconViewModel;", "getVbpContainerViewModel", "()Lcom/expedia/lx/infosite/textinfo/LXTextInfoIconViewModel;", "vbpData", "Ljava/lang/String;", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class LXPriceWidgetViewModel implements LXPriceWidgetViewModelInterface {
    public static final int $stable = 8;

    @NotNull
    private final C78332b<String> activityTitleStream;

    @NotNull
    private final C78332b<String> loyaltyPointsStream;

    @NotNull
    private final LXDependencySource lxDependencySource;

    @NotNull
    private final C78332b<String> originalPriceStream;

    @NotNull
    private final C78332b<String> perTicketTypeStream;

    @NotNull
    private final C78332b<String> priceContDescStream;

    @NotNull
    private final C78332b<String> priceStream;

    @NotNull
    private final C78332b<Optional<String>> showPriceDisclaimerStream;

    @NotNull
    private final LXTextInfoIconViewModel vbpContainerViewModel;
    private String vbpData;

    @NotNull
    private final C78332b<Boolean> vbpVisibility;

    public LXPriceWidgetViewModel(@NotNull LXDependencySource lxDependencySource) {
        Intrinsics.checkNotNullParameter(lxDependencySource, "lxDependencySource");
        this.lxDependencySource = lxDependencySource;
        C78332b<String> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.activityTitleStream = c78332bM246056c;
        C78332b<String> c78332bM246056c2 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c2, "create(...)");
        this.originalPriceStream = c78332bM246056c2;
        C78332b<String> c78332bM246056c3 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c3, "create(...)");
        this.priceStream = c78332bM246056c3;
        C78332b<String> c78332bM246056c4 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c4, "create(...)");
        this.priceContDescStream = c78332bM246056c4;
        C78332b<String> c78332bM246056c5 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c5, "create(...)");
        this.perTicketTypeStream = c78332bM246056c5;
        C78332b<Boolean> c78332bM246056c6 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c6, "create(...)");
        this.vbpVisibility = c78332bM246056c6;
        C78332b<String> c78332bM246056c7 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c7, "create(...)");
        this.loyaltyPointsStream = c78332bM246056c7;
        C78332b<Optional<String>> c78332bM246056c8 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c8, "create(...)");
        this.showPriceDisclaimerStream = c78332bM246056c8;
        this.vbpContainerViewModel = new LXTextInfoIconViewModel(getLxDependencySource());
    }

    @Override // com.expedia.p125lx.infosite.price.viewmodel.LXPriceWidgetViewModelInterface
    public int activityPriceTextSize() {
        return LXPriceWidgetViewModelInterface.DefaultImpls.activityPriceTextSize(this);
    }

    public final void displayInfo(@NotNull PriceDisplayInfo info) {
        ActivityPrice.Lead lead;
        Money money;
        String formatted;
        ActivityPrice.StrikeOut strikeOut;
        Money money2;
        String formatted2;
        Intrinsics.checkNotNullParameter(info, "info");
        ActivityPrice priceObject = info.getPriceObject();
        String str = (priceObject == null || (strikeOut = priceObject.getStrikeOut()) == null || (money2 = strikeOut.getMoney()) == null || (formatted2 = money2.getFormatted()) == null) ? "" : formatted2;
        ActivityPrice priceObject2 = info.getPriceObject();
        String str2 = (priceObject2 == null || (lead = priceObject2.getLead()) == null || (money = lead.getMoney()) == null || (formatted = money.getFormatted()) == null) ? "" : formatted;
        String label = info.getLabel();
        String str3 = label == null ? "" : label;
        List<String> priceDescription = info.getPriceDescription();
        if ((priceDescription != null ? priceDescription.size() : 0) > 1) {
            List<String> priceDescription2 = info.getPriceDescription();
            this.vbpData = priceDescription2 != null ? (String) CollectionsKt.m123365x0(priceDescription2, 1) : null;
        }
        getActivityTitleStream().onNext(info.getTitle());
        getPriceStream().onNext(str2);
        getOriginalPriceStream().onNext(str);
        C78332b<String> priceContDescStream = getPriceContDescStream();
        LXUtils lXUtils = LXUtils.INSTANCE;
        StringSource stringSource = getLxDependencySource().getStringSource();
        String str4 = this.vbpData;
        priceContDescStream.onNext(lXUtils.getPriceContDesc(stringSource, str2, str, str3, !(str4 == null || StringsKt.m130339n0(str4))));
        C78332b<String> loyaltyPointsStream = getLoyaltyPointsStream();
        String activityLoyaltyPoints = info.getActivityLoyaltyPoints();
        loyaltyPointsStream.onNext(activityLoyaltyPoints != null ? activityLoyaltyPoints : "");
        getPerTicketTypeStream().onNext(str3);
        List<String> priceDescription3 = info.getPriceDescription();
        if (!(priceDescription3 == null || priceDescription3.isEmpty())) {
            getVbpVisibility().onNext(Boolean.TRUE);
            getVbpContainerViewModel().getTextStream().onNext(info.getPriceDescription());
        }
        getShowPriceDisclaimerStream().onNext(new Optional<>(str));
    }

    @Override // com.expedia.p125lx.infosite.price.viewmodel.LXPriceWidgetViewModelInterface
    @NotNull
    public C78332b<String> getActivityTitleStream() {
        return this.activityTitleStream;
    }

    @Override // com.expedia.p125lx.infosite.price.viewmodel.LXPriceWidgetViewModelInterface
    @NotNull
    public C78332b<String> getLoyaltyPointsStream() {
        return this.loyaltyPointsStream;
    }

    @Override // com.expedia.p125lx.infosite.price.viewmodel.LXPriceWidgetViewModelInterface
    @NotNull
    public LXDependencySource getLxDependencySource() {
        return this.lxDependencySource;
    }

    @Override // com.expedia.p125lx.infosite.price.viewmodel.LXPriceWidgetViewModelInterface
    @NotNull
    public C78332b<String> getOriginalPriceStream() {
        return this.originalPriceStream;
    }

    @Override // com.expedia.p125lx.infosite.price.viewmodel.LXPriceWidgetViewModelInterface
    @NotNull
    public C78332b<String> getPerTicketTypeStream() {
        return this.perTicketTypeStream;
    }

    @Override // com.expedia.p125lx.infosite.price.viewmodel.LXPriceWidgetViewModelInterface
    @NotNull
    public C78332b<String> getPriceContDescStream() {
        return this.priceContDescStream;
    }

    @Override // com.expedia.p125lx.infosite.price.viewmodel.LXPriceWidgetViewModelInterface
    @NotNull
    public C78332b<String> getPriceStream() {
        return this.priceStream;
    }

    @Override // com.expedia.p125lx.infosite.price.viewmodel.LXPriceWidgetViewModelInterface
    @NotNull
    public C78332b<Optional<String>> getShowPriceDisclaimerStream() {
        return this.showPriceDisclaimerStream;
    }

    @Override // com.expedia.p125lx.infosite.price.viewmodel.LXPriceWidgetViewModelInterface
    @NotNull
    public LXTextInfoIconViewModel getVbpContainerViewModel() {
        return this.vbpContainerViewModel;
    }

    @Override // com.expedia.p125lx.infosite.price.viewmodel.LXPriceWidgetViewModelInterface
    @NotNull
    public C78332b<Boolean> getVbpVisibility() {
        return this.vbpVisibility;
    }

    @Override // com.expedia.p125lx.infosite.price.viewmodel.LXPriceWidgetViewModelInterface
    public int strikeThroughPriceTextSize() {
        return LXPriceWidgetViewModelInterface.DefaultImpls.strikeThroughPriceTextSize(this);
    }
}
