package com.expedia.flights.flightsInfoSite.data;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p415lq.EGDSActionDialogFragment;
import p415lq.FlightsDialogFragment;
import p415lq.FlightsExperienceActionButton;

/* compiled from: FlightsInfoSiteDialogMapper.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u001a-\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0019\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\b*\u00020\u0000¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Llq/a5;", "Lkotlin/Function0;", "", "flightsDialogDisplayAnalytics", "flightsDialogCloseAnalytics", "Lr52/g;", "toFlightsDialogData", "(Llq/a5;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)Lr52/g;", "", "Llq/u5$c;", "skipToCKOButtonActions", "(Llq/a5;)Ljava/util/List;", "flights_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class FlightsInfoSiteDialogMapperKt {
    @NotNull
    public static final List<FlightsExperienceActionButton.ClientAction> skipToCKOButtonActions(@NotNull FlightsDialogFragment flightsDialogFragment) {
        EGDSActionDialogFragment.Footer footer;
        Intrinsics.checkNotNullParameter(flightsDialogFragment, "<this>");
        EGDSActionDialogFragment eGDSActionDialogFragment = flightsDialogFragment.getDialog().getEGDSDialogFragment().getEGDSActionDialogFragment();
        List<EGDSActionDialogFragment.Button> listM140286a = (eGDSActionDialogFragment == null || (footer = eGDSActionDialogFragment.getFooter()) == null) ? null : footer.m140286a();
        if (listM140286a == null) {
            return C41063f.m123527n();
        }
        List<EGDSActionDialogFragment.Button> list = listM140286a;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            FlightsExperienceActionButton flightsExperienceActionButton = ((EGDSActionDialogFragment.Button) it.next()).getEGDSButtonFragment().getFlightsExperienceActionButton();
            arrayList.add(flightsExperienceActionButton != null ? flightsExperienceActionButton.getClientAction() : null);
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00da  */
    @org.jetbrains.annotations.NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final r52.FlightsDialogData toFlightsDialogData(@org.jetbrains.annotations.NotNull p415lq.FlightsDialogFragment r18, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function0<kotlin.Unit> r19, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function0<kotlin.Unit> r20) {
        /*
            Method dump skipped, instructions count: 290
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.flights.flightsInfoSite.data.FlightsInfoSiteDialogMapperKt.toFlightsDialogData(lq.a5, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0):r52.g");
    }
}
