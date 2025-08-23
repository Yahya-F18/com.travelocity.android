package q62;

import as.FlightsExperienceActionButtonFragment;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsTextWrapper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import l62.C43148z;
import l62.FlightsOneClickFareUpgradeSelectedFareSection;
import l62.FlightsOneClickFareUpgradedFareSection;
import l62.OneClickFareUpgradeTitle;
import l62.UpgradeFarePriceData;
import ma.AbstractC46506w0;
import md0.FlightsOneClickFareLastSelectedTokensInput;
import md0.v11;
import org.jetbrains.annotations.NotNull;
import p488or.FlightsOneClickRefundabilityFareUpgradeCardFragment;
import p488or.FlightsOneClickRefundabilityFareUpgradeCardLoadedFragment;
import p650uq.FlightsSelectedFareSectionAmenitiesFragment;
import p650uq.FlightsSelectedFareSectionTitleFragment;
import sb3.EnumC68177b;

/* compiled from: RefundabilityLoadedDataHelper.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0013\u0010\n\u001a\u00020\t*\u00020\bH\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a\u0013\u0010\u000e\u001a\u00020\r*\u00020\fH\u0000¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Lor/g$i;", "Ll62/h;", "d", "(Lor/g$i;)Ll62/h;", "Lor/g$g;", "Ll62/f1;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lor/g$g;)Ll62/f1;", "Lor/a$c;", "Lmd0/c81;", "b", "(Lor/a$c;)Lmd0/c81;", "Lmd0/v11;", "Lsb3/b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lmd0/v11;)Lsb3/b;", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: q62.d */
/* loaded from: classes19.dex */
public final class C62054d {

    /* compiled from: RefundabilityLoadedDataHelper.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: q62.d$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f246807a;

        static {
            int[] iArr = new int[v11.values().length];
            try {
                iArr[v11.f202584g.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[v11.f202585h.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[v11.f202586i.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[v11.f202587j.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f246807a = iArr;
        }
    }

    @NotNull
    /* renamed from: a */
    public static final EnumC68177b m193435a(@NotNull v11 v11Var) {
        Intrinsics.checkNotNullParameter(v11Var, "<this>");
        int i14 = a.f246807a[v11Var.ordinal()];
        if (i14 == 1) {
            return EnumC68177b.f272722n;
        }
        if (i14 == 2) {
            return EnumC68177b.f272713e;
        }
        if (i14 == 3) {
            return EnumC68177b.f272714f;
        }
        if (i14 == 4) {
            return EnumC68177b.f272713e;
        }
        throw new NoWhenBranchMatchedException();
    }

    @NotNull
    /* renamed from: b */
    public static final FlightsOneClickFareLastSelectedTokensInput m193436b(@NotNull FlightsOneClickRefundabilityFareUpgradeCardFragment.LastSelectedOfferTokensInformation lastSelectedOfferTokensInformation) {
        Intrinsics.checkNotNullParameter(lastSelectedOfferTokensInformation, "<this>");
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        return new FlightsOneClickFareLastSelectedTokensInput(companion.m146518b(lastSelectedOfferTokensInformation.getLastChangedOfferToken()), companion.m146518b(lastSelectedOfferTokensInformation.getLastSelectedOfferToken()));
    }

    @NotNull
    /* renamed from: c */
    public static final OneClickFareUpgradeTitle m193437c(@NotNull FlightsOneClickRefundabilityFareUpgradeCardLoadedFragment.Title title) {
        Intrinsics.checkNotNullParameter(title, "<this>");
        FlightsSelectedFareSectionTitleFragment.Title title2 = title.getFlightsSelectedFareSectionTitleFragment().getTitle();
        EgdsTextWrapper egdsTextWrapper = title2 != null ? title2.getEgdsTextWrapper() : null;
        FlightsSelectedFareSectionTitleFragment.Icon icon = title.getFlightsSelectedFareSectionTitleFragment().getIcon();
        return new OneClickFareUpgradeTitle(egdsTextWrapper, icon != null ? icon.getIcon() : null, title.getFlightsSelectedFareSectionTitleFragment().getFareNameAvailable());
    }

    @NotNull
    /* renamed from: d */
    public static final FlightsOneClickFareUpgradedFareSection m193438d(@NotNull FlightsOneClickRefundabilityFareUpgradeCardLoadedFragment.UpgradeFareSection upgradeFareSection) {
        List listM123527n;
        UpgradeFarePriceData upgradeFarePriceData;
        List listM123527n2;
        FlightsSelectedFareSectionAmenitiesFragment flightsSelectedFareSectionAmenitiesFragment;
        List<FlightsSelectedFareSectionAmenitiesFragment.Section> listM238642a;
        Intrinsics.checkNotNullParameter(upgradeFareSection, "<this>");
        FlightsOneClickRefundabilityFareUpgradeCardLoadedFragment.Content content = upgradeFareSection.getContent();
        if (content == null || (flightsSelectedFareSectionAmenitiesFragment = content.getFlightsSelectedFareSectionAmenitiesFragment()) == null || (listM238642a = flightsSelectedFareSectionAmenitiesFragment.m238642a()) == null) {
            listM123527n = C41063f.m123527n();
        } else {
            List<FlightsSelectedFareSectionAmenitiesFragment.Section> list = listM238642a;
            listM123527n = new ArrayList(C41064g.m123540y(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                listM123527n.add(C43148z.m136045h((FlightsSelectedFareSectionAmenitiesFragment.Section) it.next()));
            }
        }
        FlightsOneClickRefundabilityFareUpgradeCardLoadedFragment.UpgradedAction upgradedAction = upgradeFareSection.getUpgradedAction();
        FlightsExperienceActionButtonFragment flightsExperienceActionButtonFragment = upgradedAction != null ? upgradedAction.getFlightsExperienceActionButtonFragment() : null;
        FlightsOneClickRefundabilityFareUpgradeCardLoadedFragment.UpgradeFarePrice upgradeFarePrice = upgradeFareSection.getUpgradeFarePrice();
        if (upgradeFarePrice != null) {
            List<FlightsOneClickRefundabilityFareUpgradeCardLoadedFragment.SecondaryText> listM182260d = upgradeFarePrice.m182260d();
            if (listM182260d != null) {
                List<FlightsOneClickRefundabilityFareUpgradeCardLoadedFragment.SecondaryText> list2 = listM182260d;
                listM123527n2 = new ArrayList(C41064g.m123540y(list2, 10));
                Iterator<T> it4 = list2.iterator();
                while (it4.hasNext()) {
                    listM123527n2.add(((FlightsOneClickRefundabilityFareUpgradeCardLoadedFragment.SecondaryText) it4.next()).getEgdsTextWrapper());
                }
            } else {
                listM123527n2 = C41063f.m123527n();
            }
            FlightsOneClickRefundabilityFareUpgradeCardLoadedFragment.PrimaryText primaryText = upgradeFarePrice.getPrimaryText();
            EgdsTextWrapper egdsTextWrapper = primaryText != null ? primaryText.getEgdsTextWrapper() : null;
            String accessibilityInfo = upgradeFarePrice.getAccessibilityInfo();
            List<FlightsOneClickRefundabilityFareUpgradeCardLoadedFragment.AnalyticsList> listM182258b = upgradeFarePrice.m182258b();
            ArrayList arrayList = new ArrayList(C41064g.m123540y(listM182258b, 10));
            Iterator<T> it5 = listM182258b.iterator();
            while (it5.hasNext()) {
                arrayList.add(((FlightsOneClickRefundabilityFareUpgradeCardLoadedFragment.AnalyticsList) it5.next()).getFlightsClientSideAnalyticsFragment());
            }
            upgradeFarePriceData = new UpgradeFarePriceData(egdsTextWrapper, listM123527n2, accessibilityInfo, arrayList);
        } else {
            upgradeFarePriceData = new UpgradeFarePriceData(null, C41063f.m123527n(), null, null);
        }
        UpgradeFarePriceData upgradeFarePriceData2 = upgradeFarePriceData;
        FlightsOneClickRefundabilityFareUpgradeCardLoadedFragment.Title title = upgradeFareSection.getTitle();
        OneClickFareUpgradeTitle oneClickFareUpgradeTitleM193437c = title != null ? m193437c(title) : null;
        List<FlightsOneClickRefundabilityFareUpgradeCardLoadedFragment.AnalyticsList1> listM182261a = upgradeFareSection.m182261a();
        ArrayList arrayList2 = new ArrayList(C41064g.m123540y(listM182261a, 10));
        Iterator<T> it6 = listM182261a.iterator();
        while (it6.hasNext()) {
            arrayList2.add(((FlightsOneClickRefundabilityFareUpgradeCardLoadedFragment.AnalyticsList1) it6.next()).getFlightsClientSideAnalyticsFragment());
        }
        FlightsOneClickFareUpgradeSelectedFareSection flightsOneClickFareUpgradeSelectedFareSection = new FlightsOneClickFareUpgradeSelectedFareSection(listM123527n, oneClickFareUpgradeTitleM193437c, arrayList2);
        v11 cardTheme = upgradeFareSection.getCardTheme();
        FlightsOneClickRefundabilityFareUpgradeCardLoadedFragment.DetailsAndFares detailsAndFares = upgradeFareSection.getDetailsAndFares();
        return new FlightsOneClickFareUpgradedFareSection(flightsOneClickFareUpgradeSelectedFareSection, cardTheme, flightsExperienceActionButtonFragment, upgradeFarePriceData2, detailsAndFares != null ? detailsAndFares.getFlightsDetailsAndFaresPresentation() : null);
    }
}
