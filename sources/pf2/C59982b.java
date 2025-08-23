package pf2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.f43;
import org.jetbrains.annotations.NotNull;
import rf3.EnumC65393l;
import rf3.Milestone;
import rf3.Pin;
import rf3.Segment;
import sy.CheaperDatesContentFragment;

/* compiled from: CheaperDatesExtensions.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0001*\u00020\u0000¢\u0006\u0004\b\u0006\u0010\u0004¨\u0006\u0007"}, m122960d2 = {"Lsy/a2$d;", "", "Lrf3/m;", "b", "(Lsy/a2$d;)Ljava/util/List;", "Lrf3/i;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: pf2.b */
/* loaded from: classes19.dex */
public final class C59982b {
    @NotNull
    /* renamed from: a */
    public static final List<Milestone> m187375a(@NotNull CheaperDatesContentFragment.OnCheaperDatesDisclaimer onCheaperDatesDisclaimer) {
        Intrinsics.checkNotNullParameter(onCheaperDatesDisclaimer, "<this>");
        List<CheaperDatesContentFragment.Milestone> listM219156b = onCheaperDatesDisclaimer.getRangeIndicator().m219156b();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM219156b, 10));
        Iterator<T> it = listM219156b.iterator();
        while (it.hasNext()) {
            arrayList.add(new Milestone(((CheaperDatesContentFragment.Milestone) it.next()).getLabel().getText()));
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: b */
    public static final List<Segment> m187376b(@NotNull CheaperDatesContentFragment.OnCheaperDatesDisclaimer onCheaperDatesDisclaimer) {
        Intrinsics.checkNotNullParameter(onCheaperDatesDisclaimer, "<this>");
        List<CheaperDatesContentFragment.Segment> listM219157c = onCheaperDatesDisclaimer.getRangeIndicator().m219157c();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM219157c, 10));
        for (CheaperDatesContentFragment.Segment segment : listM219157c) {
            EnumC65393l enumC65393lValueOf = EnumC65393l.valueOf(segment.getTheme().name());
            boolean z14 = segment.getStyle() == f43.f190857g;
            List<CheaperDatesContentFragment.Pin> listM219158a = segment.m219158a();
            ArrayList arrayList2 = new ArrayList(C41064g.m123540y(listM219158a, 10));
            Iterator<T> it = listM219158a.iterator();
            while (it.hasNext()) {
                String text = ((CheaperDatesContentFragment.Pin) it.next()).getBadge().getText();
                if (text == null) {
                    text = "";
                }
                arrayList2.add(new Pin(text, r6.getPercentage()));
            }
            arrayList.add(new Segment(enumC65393lValueOf, z14, arrayList2));
        }
        return arrayList;
    }
}
