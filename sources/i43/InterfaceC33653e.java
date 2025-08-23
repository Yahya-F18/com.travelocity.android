package i43;

import android.content.Context;
import android.view.View;
import aw3.InterfaceC5625s0;
import d00.TripsReviewCollectionQuery;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import org.jetbrains.annotations.NotNull;
import uz2.AbstractC76863d;

/* compiled from: EGReviewCarouselViewModel.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001R,\u0010\t\u001a\u001a\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR \u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\n8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e¨\u0006\u0010"}, m122960d2 = {"Li43/e;", "", "Lkotlin/Function3;", "Landroid/content/Context;", "", "Landroid/view/View;", "", "getOpenUrl", "()Lkotlin/jvm/functions/Function3;", "openUrl", "Law3/s0;", "Luz2/d;", "Ld00/e$f;", "getReviewCarouselFlow", "()Law3/s0;", "reviewCarouselFlow", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: i43.e */
/* loaded from: classes3.dex */
public interface InterfaceC33653e {
    @NotNull
    Function3<Context, String, View, Unit> getOpenUrl();

    @NotNull
    InterfaceC5625s0<AbstractC76863d<TripsReviewCollectionQuery.ReviewsCarousel>> getReviewCarouselFlow();
}
