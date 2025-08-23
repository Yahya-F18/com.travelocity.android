package com.expedia.p125lx.searchresults.viewmodel;

import com.expedia.bookings.data.p075lx.LxSearchParams;
import com.expedia.p125lx.infosite.data.LXInfositeParcelableParams;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import md0.ActivityDestinationInput;
import md0.CoordinatesInput;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;

/* compiled from: LXCompactCardViewModel.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\u000e\u001a\u00020\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0000¢\u0006\u0004\b\f\u0010\r¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/lx/searchresults/viewmodel/LXCompactCardViewModel;", "", "<init>", "()V", "", "activityId", "Lcom/expedia/bookings/data/lx/LxSearchParams;", "searchParams", "Lvt3/b;", "Lcom/expedia/lx/infosite/data/LXInfositeParcelableParams;", "showInfositeStream", "", "performCompactCardClick$lx_release", "(Ljava/lang/String;Lcom/expedia/bookings/data/lx/LxSearchParams;Lvt3/b;)V", "performCompactCardClick", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class LXCompactCardViewModel {
    public static final int $stable = 0;

    public final void performCompactCardClick$lx_release(String activityId, @NotNull LxSearchParams searchParams, @NotNull C78332b<LXInfositeParcelableParams> showInfositeStream) {
        AbstractC46506w0<CoordinatesInput> abstractC46506w0M149172a;
        CoordinatesInput coordinatesInputM146515a;
        AbstractC46506w0<CoordinatesInput> abstractC46506w0M149172a2;
        CoordinatesInput coordinatesInputM146515a2;
        AbstractC46506w0<String> abstractC46506w0M149176e;
        AbstractC46506w0<String> abstractC46506w0M149175d;
        Intrinsics.checkNotNullParameter(searchParams, "searchParams");
        Intrinsics.checkNotNullParameter(showInfositeStream, "showInfositeStream");
        String strValueOf = String.valueOf(activityId);
        boolean shopWithPoints = searchParams.getShopWithPoints();
        ActivityDestinationInput activityDestinationInput = searchParams.getActivityDestinationInput();
        Double dValueOf = null;
        String strM146515a = (activityDestinationInput == null || (abstractC46506w0M149175d = activityDestinationInput.m149175d()) == null) ? null : abstractC46506w0M149175d.m146515a();
        ActivityDestinationInput activityDestinationInput2 = searchParams.getActivityDestinationInput();
        String strM146515a2 = (activityDestinationInput2 == null || (abstractC46506w0M149176e = activityDestinationInput2.m149176e()) == null) ? null : abstractC46506w0M149176e.m146515a();
        ActivityDestinationInput activityDestinationInput3 = searchParams.getActivityDestinationInput();
        Double dValueOf2 = (activityDestinationInput3 == null || (abstractC46506w0M149172a2 = activityDestinationInput3.m149172a()) == null || (coordinatesInputM146515a2 = abstractC46506w0M149172a2.m146515a()) == null) ? null : Double.valueOf(coordinatesInputM146515a2.getLatitude());
        ActivityDestinationInput activityDestinationInput4 = searchParams.getActivityDestinationInput();
        if (activityDestinationInput4 != null && (abstractC46506w0M149172a = activityDestinationInput4.m149172a()) != null && (coordinatesInputM146515a = abstractC46506w0M149172a.m146515a()) != null) {
            dValueOf = Double.valueOf(coordinatesInputM146515a.getLongitude());
        }
        showInfositeStream.onNext(new LXInfositeParcelableParams(strValueOf, shopWithPoints, strM146515a, strM146515a2, dValueOf2, dValueOf, searchParams.getActivityStartDate(), searchParams.getActivityEndDate()));
    }
}
