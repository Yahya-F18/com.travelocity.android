package re2;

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
import sy.RangeIndicatorCardFragment;
import sy.ShoppingRangeIndicatorCardDisclaimerFragment;

/* compiled from: ShoppingRangeIndicatorCardData.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0004*\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\b\u001a\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u0004*\b\u0012\u0004\u0012\u00020\t0\u0004¢\u0006\u0004\b\u000b\u0010\b¨\u0006\f"}, m122960d2 = {"Lsy/gt;", "Lre2/a;", "b", "(Lsy/gt;)Lre2/a;", "", "Lsy/gt$g;", "Lrf3/m;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/List;)Ljava/util/List;", "Lsy/gt$d;", "Lrf3/i;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: re2.b */
/* loaded from: classes19.dex */
public final class C65312b {
    @NotNull
    /* renamed from: a */
    public static final List<Segment> m204327a(@NotNull List<RangeIndicatorCardFragment.Segment> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        List<RangeIndicatorCardFragment.Segment> list2 = list;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
        for (RangeIndicatorCardFragment.Segment segment : list2) {
            EnumC65393l enumC65393lValueOf = EnumC65393l.valueOf(segment.getTheme().name());
            boolean z14 = segment.getStyle() == f43.f190857g;
            List<RangeIndicatorCardFragment.Pin> listM220026a = segment.m220026a();
            ArrayList arrayList2 = new ArrayList(C41064g.m123540y(listM220026a, 10));
            Iterator<T> it = listM220026a.iterator();
            while (it.hasNext()) {
                String text = ((RangeIndicatorCardFragment.Pin) it.next()).getBadge().getText();
                if (text == null) {
                    text = "";
                }
                arrayList2.add(new Pin(text, r6.getPercentage()));
            }
            arrayList.add(new Segment(enumC65393lValueOf, z14, arrayList2));
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: b */
    public static final ShoppingRangeIndicatorCardData m204328b(@NotNull RangeIndicatorCardFragment rangeIndicatorCardFragment) {
        ShoppingRangeIndicatorCardDisclaimerFragment shoppingRangeIndicatorCardDisclaimerFragment;
        ShoppingRangeIndicatorCardDisclaimerFragment.PrimaryUIButton primaryUIButton;
        ShoppingRangeIndicatorCardDisclaimerFragment shoppingRangeIndicatorCardDisclaimerFragment2;
        ShoppingRangeIndicatorCardDisclaimerFragment shoppingRangeIndicatorCardDisclaimerFragment3;
        ShoppingRangeIndicatorCardDisclaimerFragment shoppingRangeIndicatorCardDisclaimerFragment4;
        ShoppingRangeIndicatorCardDisclaimerFragment.Trigger trigger;
        Intrinsics.checkNotNullParameter(rangeIndicatorCardFragment, "<this>");
        List<Segment> listM204327a = m204327a(rangeIndicatorCardFragment.getRangeIndicator().m220025c());
        List<Milestone> listM204329c = m204329c(rangeIndicatorCardFragment.getRangeIndicator().m220024b());
        String message = rangeIndicatorCardFragment.getMessage();
        RangeIndicatorCardFragment.Disclaimer disclaimer = rangeIndicatorCardFragment.getDisclaimer();
        String primary = null;
        ShoppingRangeIndicatorCardDisclaimerFragment.ClientSideAnalytics clientSideAnalytics = (disclaimer == null || (shoppingRangeIndicatorCardDisclaimerFragment4 = disclaimer.getShoppingRangeIndicatorCardDisclaimerFragment()) == null || (trigger = shoppingRangeIndicatorCardDisclaimerFragment4.getTrigger()) == null) ? null : trigger.getClientSideAnalytics();
        RangeIndicatorCardFragment.Disclaimer disclaimer2 = rangeIndicatorCardFragment.getDisclaimer();
        String title = (disclaimer2 == null || (shoppingRangeIndicatorCardDisclaimerFragment3 = disclaimer2.getShoppingRangeIndicatorCardDisclaimerFragment()) == null) ? null : shoppingRangeIndicatorCardDisclaimerFragment3.getTitle();
        RangeIndicatorCardFragment.Disclaimer disclaimer3 = rangeIndicatorCardFragment.getDisclaimer();
        List<String> listM220035a = (disclaimer3 == null || (shoppingRangeIndicatorCardDisclaimerFragment2 = disclaimer3.getShoppingRangeIndicatorCardDisclaimerFragment()) == null) ? null : shoppingRangeIndicatorCardDisclaimerFragment2.m220035a();
        RangeIndicatorCardFragment.Disclaimer disclaimer4 = rangeIndicatorCardFragment.getDisclaimer();
        if (disclaimer4 != null && (shoppingRangeIndicatorCardDisclaimerFragment = disclaimer4.getShoppingRangeIndicatorCardDisclaimerFragment()) != null && (primaryUIButton = shoppingRangeIndicatorCardDisclaimerFragment.getPrimaryUIButton()) != null) {
            primary = primaryUIButton.getPrimary();
        }
        return new ShoppingRangeIndicatorCardData(listM204327a, listM204329c, message, clientSideAnalytics, title, listM220035a, primary);
    }

    @NotNull
    /* renamed from: c */
    public static final List<Milestone> m204329c(@NotNull List<RangeIndicatorCardFragment.Milestone> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        List<RangeIndicatorCardFragment.Milestone> list2 = list;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(new Milestone(((RangeIndicatorCardFragment.Milestone) it.next()).getLabel().getText()));
        }
        return arrayList;
    }
}
