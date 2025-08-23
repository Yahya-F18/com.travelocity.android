package yl1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import re.BookingServicingToolbarFragment;
import zl1.AbstractC87981a;

/* compiled from: BookingServicingReviewExt.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lzl1/a;", "Lre/pe;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lzl1/a;)Lre/pe;", "booking-servicing_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: yl1.a */
/* loaded from: classes18.dex */
public final class C85700a {
    /* renamed from: a */
    public static final BookingServicingToolbarFragment m269155a(@NotNull AbstractC87981a abstractC87981a) {
        Intrinsics.checkNotNullParameter(abstractC87981a, "<this>");
        if (abstractC87981a instanceof AbstractC87981a.Success) {
            return ((AbstractC87981a.Success) abstractC87981a).getToolbar();
        }
        if (abstractC87981a instanceof AbstractC87981a.ServicingError) {
            return ((AbstractC87981a.ServicingError) abstractC87981a).getToolbar();
        }
        return null;
    }
}
