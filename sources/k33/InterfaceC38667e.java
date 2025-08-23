package k33;

import com.expediagroup.egds.components.core.views.EGDSButton;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import j23.AbstractC36062d;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGGalleryCarouselViewModel.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0016\u0010\n\u001a\u0004\u0018\u00010\u00078&X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0016\u0010\u000e\u001a\u0004\u0018\u00010\u000b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0016\u0010\u0012\u001a\u0004\u0018\u00010\u000f8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0014\u001a\u0004\u0018\u00010\u000b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\rR\u0016\u0010\u0016\u001a\u0004\u0018\u00010\u000f8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0011R\u0014\u0010\u0019\u001a\u00020\u00078&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001d\u001a\u0004\u0018\u00010\u001a8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, m122960d2 = {"Lk33/e;", "", "", "Lj23/d$i0;", "getItems", "()Ljava/util/List;", "items", "", "getHeight", "()Ljava/lang/Integer;", OTUXParamsKeys.OT_UX_HEIGHT, "Lcom/expediagroup/egds/components/core/views/EGDSButton;", "getPrevButton", "()Lcom/expediagroup/egds/components/core/views/EGDSButton;", "prevButton", "", "getPrevButtonAccessibilityText", "()Ljava/lang/String;", "prevButtonAccessibilityText", "getNextButton", "nextButton", "getNextButtonAccessibilityText", "nextButtonAccessibilityText", "getStartIndex", "()I", "startIndex", "Lk33/f;", "getOnScrollListener", "()Lk33/f;", "onScrollListener", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: k33.e */
/* loaded from: classes3.dex */
public interface InterfaceC38667e {
    Integer getHeight();

    @NotNull
    List<AbstractC36062d.Image> getItems();

    EGDSButton getNextButton();

    String getNextButtonAccessibilityText();

    InterfaceC38668f getOnScrollListener();

    EGDSButton getPrevButton();

    String getPrevButtonAccessibilityText();

    int getStartIndex();
}
