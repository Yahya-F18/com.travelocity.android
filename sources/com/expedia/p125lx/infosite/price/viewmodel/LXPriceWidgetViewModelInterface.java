package com.expedia.p125lx.infosite.price.viewmodel;

import com.expedia.p125lx.dependency.LXDependencySource;
import com.expedia.p125lx.infosite.textinfo.LXTextInfoIconViewModel;
import com.expedia.util.Optional;
import com.expediagroup.egds.tokens.C18515R;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;

/* compiled from: LXPriceWidgetViewModelInterface.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00068&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\rR\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\rR\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\rR\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\rR\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00170\n8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\rR\u0014\u0010\u001d\u001a\u00020\u001a8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001cR\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\rR \u0010\"\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0 0\n8&X¦\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\r¨\u0006#"}, m122960d2 = {"Lcom/expedia/lx/infosite/price/viewmodel/LXPriceWidgetViewModelInterface;", "", "", "strikeThroughPriceTextSize", "()I", "activityPriceTextSize", "Lcom/expedia/lx/dependency/LXDependencySource;", "getLxDependencySource", "()Lcom/expedia/lx/dependency/LXDependencySource;", "lxDependencySource", "Lvt3/b;", "", "getActivityTitleStream", "()Lvt3/b;", "activityTitleStream", "getOriginalPriceStream", "originalPriceStream", "getPriceStream", "priceStream", "getPriceContDescStream", "priceContDescStream", "getPerTicketTypeStream", "perTicketTypeStream", "", "getVbpVisibility", "vbpVisibility", "Lcom/expedia/lx/infosite/textinfo/LXTextInfoIconViewModel;", "getVbpContainerViewModel", "()Lcom/expedia/lx/infosite/textinfo/LXTextInfoIconViewModel;", "vbpContainerViewModel", "getLoyaltyPointsStream", "loyaltyPointsStream", "Lcom/expedia/util/Optional;", "getShowPriceDisclaimerStream", "showPriceDisclaimerStream", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface LXPriceWidgetViewModelInterface {

    /* compiled from: LXPriceWidgetViewModelInterface.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        public static int activityPriceTextSize(@NotNull LXPriceWidgetViewModelInterface lXPriceWidgetViewModelInterface) {
            return lXPriceWidgetViewModelInterface.getLxDependencySource().getFetchResources().dimenPixelSize(C18515R.dimen.font__size__600);
        }

        public static int strikeThroughPriceTextSize(@NotNull LXPriceWidgetViewModelInterface lXPriceWidgetViewModelInterface) {
            return lXPriceWidgetViewModelInterface.getLxDependencySource().getFetchResources().dimenPixelSize(C18515R.dimen.font__size__300);
        }
    }

    int activityPriceTextSize();

    @NotNull
    C78332b<String> getActivityTitleStream();

    @NotNull
    C78332b<String> getLoyaltyPointsStream();

    @NotNull
    LXDependencySource getLxDependencySource();

    @NotNull
    C78332b<String> getOriginalPriceStream();

    @NotNull
    C78332b<String> getPerTicketTypeStream();

    @NotNull
    C78332b<String> getPriceContDescStream();

    @NotNull
    C78332b<String> getPriceStream();

    @NotNull
    C78332b<Optional<String>> getShowPriceDisclaimerStream();

    @NotNull
    LXTextInfoIconViewModel getVbpContainerViewModel();

    @NotNull
    C78332b<Boolean> getVbpVisibility();

    int strikeThroughPriceTextSize();
}
