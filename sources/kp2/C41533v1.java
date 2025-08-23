package kp2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.SearchDetail;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.kl0;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import q10.EGDSBasicCheckBoxFragment;
import q10.EGDSBasicOptionFragment;
import q10.EGDSBasicTravelerSelectorFragment;
import q10.EGDSRoomsTravelerSelectorFragment;
import q10.EGDSTravelerChildAgeSelectFragment;
import q10.EGDSTravelerChildrenFragment;
import q10.EGDSTravelerSelectorRoomFragment;
import q10.EGDSTravelerStepInputFragment;
import q10.EGDSTravelersFragment;
import sb3.Option;

/* compiled from: UpdateTravelersUtils.kt */
@Metadata(m122959d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u001a%\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a1\u0010\u0013\u001a\u00020\u00122\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u00042\u0006\u0010\u0011\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0013\u0010\u0014\u001a)\u0010\u0016\u001a\u00020\u00152\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0016\u0010\u0017\u001aO\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0019\u001a\u00020\u00182\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u000e\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u00042\u0014\u0010\u001d\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u0004\u0018\u00010\u00042\u0006\u0010\u0011\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u001f\u0010 \u001a?\u0010\"\u001a\u00020!2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u000e\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u00042\u0014\u0010\u001d\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\"\u0010#\u001a?\u0010(\u001a\u0014\u0012\u0004\u0012\u00020\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020'0\u00040&2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010$\u001a\u00020\u000f2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0004H\u0002¢\u0006\u0004\b(\u0010)\u001a?\u0010*\u001a\u0014\u0012\u0004\u0012\u00020\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020'0\u00040&2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010$\u001a\u00020\u000f2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0004H\u0002¢\u0006\u0004\b*\u0010+\u001aG\u0010-\u001a\u0014\u0012\u0004\u0012\u00020\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020'0\u00040&2\u000e\u0010,\u001a\n\u0012\u0004\u0012\u00020'\u0018\u00010\u00042\u0006\u0010$\u001a\u00020\u000f2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0004H\u0002¢\u0006\u0004\b-\u0010.\u001a\u001b\u0010/\u001a\u0004\u0018\u00010\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0002¢\u0006\u0004\b/\u00100¨\u00061"}, m122960d2 = {"Lq10/s;", "roomsTravelerSelector", "Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SearchDetail;", "searchDetail", "", "Lq10/s$d;", "i", "(Lq10/s;Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SearchDetail;)Ljava/util/List;", "Lq10/c1;", "oldTravelers", "Lq10/i$c;", "j", "(Lq10/c1;Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SearchDetail;)Lq10/i$c;", "Lq10/w0;", "adultsFragment", "", "adultTravelerCounts", "roomNumber", "Lq10/n0$a;", "b", "(Lq10/w0;Ljava/util/List;I)Lq10/n0$a;", "Lq10/c1$a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lq10/w0;Ljava/util/List;)Lq10/c1$a;", "Lq10/n0;", "oldRoomFragment", "Lq10/d0;", "childrenFragment", "childTravelerCounts", "childAges", "Lq10/n0$b;", "d", "(Lq10/n0;Lq10/d0;Ljava/util/List;Ljava/util/List;I)Lq10/n0$b;", "Lq10/c1$b;", "e", "(Lq10/d0;Ljava/util/List;Ljava/util/List;)Lq10/c1$b;", "childTravelerCount", "childrenAgesForTheRoom", "Lkotlin/Pair;", "Lq10/z$b;", "h", "(Lq10/n0;ILjava/util/List;)Lkotlin/Pair;", "g", "(Lq10/d0;ILjava/util/List;)Lkotlin/Pair;", "childrenTemplateOptions", PhoneLaunchActivity.TAG, "(Ljava/util/List;ILjava/util/List;)Lkotlin/Pair;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lq10/d0;)Lq10/d0;", "search-tools_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: kp2.v1 */
/* loaded from: classes2.dex */
public final class C41533v1 {
    /* renamed from: a */
    public static final EGDSTravelerChildrenFragment m130893a(EGDSTravelerChildrenFragment eGDSTravelerChildrenFragment) {
        if (eGDSTravelerChildrenFragment == null) {
            return null;
        }
        EGDSTravelerChildrenFragment.Count count = eGDSTravelerChildrenFragment.getCount();
        EGDSTravelerStepInputFragment eGDSTravelerStepInputFragment = count.getEGDSTravelerStepInputFragment();
        return EGDSTravelerChildrenFragment.m192642b(eGDSTravelerChildrenFragment, null, C41063f.m123527n(), EGDSTravelerChildrenFragment.Count.m192651b(count, null, eGDSTravelerStepInputFragment != null ? eGDSTravelerStepInputFragment.m192889a((6655 & 1) != 0 ? eGDSTravelerStepInputFragment.decreaseAnalytics : null, (6655 & 2) != 0 ? eGDSTravelerStepInputFragment.decreaseText : null, (6655 & 4) != 0 ? eGDSTravelerStepInputFragment.decreaseTextTemplate : null, (6655 & 8) != 0 ? eGDSTravelerStepInputFragment.egdsElementId : null, (6655 & 16) != 0 ? eGDSTravelerStepInputFragment.increaseAnalytics : null, (6655 & 32) != 0 ? eGDSTravelerStepInputFragment.increaseText : null, (6655 & 64) != 0 ? eGDSTravelerStepInputFragment.increaseTextTemplate : null, (6655 & 128) != 0 ? eGDSTravelerStepInputFragment.key : null, (6655 & 256) != 0 ? eGDSTravelerStepInputFragment.label : null, (6655 & 512) != 0 ? eGDSTravelerStepInputFragment.max : null, (6655 & 1024) != 0 ? eGDSTravelerStepInputFragment.min : null, (6655 & 2048) != 0 ? eGDSTravelerStepInputFragment.step : 0, (6655 & 4096) != 0 ? eGDSTravelerStepInputFragment.subLabel : null, (6655 & Segment.SIZE) != 0 ? eGDSTravelerStepInputFragment.value : 0) : null, 1, null), 1, null);
    }

    /* renamed from: b */
    public static final EGDSTravelerSelectorRoomFragment.Adults m130894b(EGDSTravelerStepInputFragment eGDSTravelerStepInputFragment, List<Integer> list, int i14) {
        int iIntValue;
        if (eGDSTravelerStepInputFragment == null) {
            return new EGDSTravelerSelectorRoomFragment.Adults("", null);
        }
        List<Integer> list2 = list;
        if (list2 == null || list2.isEmpty() || C41063f.m123529p(list) < i14) {
            Integer min = eGDSTravelerStepInputFragment.getMin();
            iIntValue = min != null ? min.intValue() : 1;
        } else {
            iIntValue = list.get(i14).intValue();
        }
        return new EGDSTravelerSelectorRoomFragment.Adults("", eGDSTravelerStepInputFragment.m192889a((6655 & 1) != 0 ? eGDSTravelerStepInputFragment.decreaseAnalytics : null, (6655 & 2) != 0 ? eGDSTravelerStepInputFragment.decreaseText : null, (6655 & 4) != 0 ? eGDSTravelerStepInputFragment.decreaseTextTemplate : null, (6655 & 8) != 0 ? eGDSTravelerStepInputFragment.egdsElementId : null, (6655 & 16) != 0 ? eGDSTravelerStepInputFragment.increaseAnalytics : null, (6655 & 32) != 0 ? eGDSTravelerStepInputFragment.increaseText : null, (6655 & 64) != 0 ? eGDSTravelerStepInputFragment.increaseTextTemplate : null, (6655 & 128) != 0 ? eGDSTravelerStepInputFragment.key : null, (6655 & 256) != 0 ? eGDSTravelerStepInputFragment.label : null, (6655 & 512) != 0 ? eGDSTravelerStepInputFragment.max : null, (6655 & 1024) != 0 ? eGDSTravelerStepInputFragment.min : null, (6655 & 2048) != 0 ? eGDSTravelerStepInputFragment.step : 0, (6655 & 4096) != 0 ? eGDSTravelerStepInputFragment.subLabel : null, (6655 & Segment.SIZE) != 0 ? eGDSTravelerStepInputFragment.value : iIntValue));
    }

    /* renamed from: c */
    public static final EGDSTravelersFragment.Adults m130895c(EGDSTravelerStepInputFragment eGDSTravelerStepInputFragment, List<Integer> list) {
        int iIntValue;
        if (eGDSTravelerStepInputFragment == null) {
            return new EGDSTravelersFragment.Adults("", null);
        }
        List<Integer> list2 = list;
        if (list2 == null || list2.isEmpty()) {
            Integer min = eGDSTravelerStepInputFragment.getMin();
            iIntValue = min != null ? min.intValue() : 1;
        } else {
            iIntValue = CollectionsKt.m123334h1(list);
        }
        return new EGDSTravelersFragment.Adults("", eGDSTravelerStepInputFragment.m192889a((6655 & 1) != 0 ? eGDSTravelerStepInputFragment.decreaseAnalytics : null, (6655 & 2) != 0 ? eGDSTravelerStepInputFragment.decreaseText : null, (6655 & 4) != 0 ? eGDSTravelerStepInputFragment.decreaseTextTemplate : null, (6655 & 8) != 0 ? eGDSTravelerStepInputFragment.egdsElementId : null, (6655 & 16) != 0 ? eGDSTravelerStepInputFragment.increaseAnalytics : null, (6655 & 32) != 0 ? eGDSTravelerStepInputFragment.increaseText : null, (6655 & 64) != 0 ? eGDSTravelerStepInputFragment.increaseTextTemplate : null, (6655 & 128) != 0 ? eGDSTravelerStepInputFragment.key : null, (6655 & 256) != 0 ? eGDSTravelerStepInputFragment.label : null, (6655 & 512) != 0 ? eGDSTravelerStepInputFragment.max : null, (6655 & 1024) != 0 ? eGDSTravelerStepInputFragment.min : null, (6655 & 2048) != 0 ? eGDSTravelerStepInputFragment.step : 0, (6655 & 4096) != 0 ? eGDSTravelerStepInputFragment.subLabel : null, (6655 & Segment.SIZE) != 0 ? eGDSTravelerStepInputFragment.value : iIntValue));
    }

    /* renamed from: d */
    public static final EGDSTravelerSelectorRoomFragment.Children m130896d(EGDSTravelerSelectorRoomFragment eGDSTravelerSelectorRoomFragment, EGDSTravelerChildrenFragment eGDSTravelerChildrenFragment, List<Integer> list, List<? extends List<Integer>> list2, int i14) {
        List listM123527n;
        if (eGDSTravelerChildrenFragment == null) {
            return new EGDSTravelerSelectorRoomFragment.Children("", null);
        }
        if (list == null || C41063f.m123529p(list) < i14 || CollectionsKt.m123334h1(list) < 1 || list2 == null || C41063f.m123529p(list2) < i14) {
            return new EGDSTravelerSelectorRoomFragment.Children("", m130893a(eGDSTravelerChildrenFragment));
        }
        Pair<Integer, List<EGDSTravelerChildAgeSelectFragment.Option>> pairM130900h = m130900h(eGDSTravelerSelectorRoomFragment, list.get(i14).intValue(), list2.get(i14));
        int iIntValue = pairM130900h.m122967a().intValue();
        List<EGDSTravelerChildAgeSelectFragment.Option> listM122968b = pairM130900h.m122968b();
        if (listM122968b.isEmpty()) {
            listM123527n = C41063f.m123527n();
        } else {
            List<EGDSTravelerChildAgeSelectFragment.Option> list3 = listM122968b;
            ArrayList arrayList = new ArrayList(C41064g.m123540y(list3, 10));
            for (EGDSTravelerChildAgeSelectFragment.Option option : list3) {
                EGDSBasicOptionFragment eGDSBasicOptionFragment = option.getEGDSBasicOptionFragment();
                String label = eGDSBasicOptionFragment != null ? eGDSBasicOptionFragment.getLabel() : null;
                Intrinsics.m123812g(label);
                EGDSBasicOptionFragment eGDSBasicOptionFragment2 = option.getEGDSBasicOptionFragment();
                String value = eGDSBasicOptionFragment2 != null ? eGDSBasicOptionFragment2.getValue() : null;
                Intrinsics.m123812g(value);
                arrayList.add(new Option(label, value));
            }
            listM123527n = arrayList;
        }
        List<EGDSTravelerChildAgeSelectFragment.Option> list4 = listM122968b;
        ArrayList arrayList2 = new ArrayList(C41064g.m123540y(list4, 10));
        for (EGDSTravelerChildAgeSelectFragment.Option option2 : list4) {
            arrayList2.add("");
        }
        return new EGDSTravelerSelectorRoomFragment.Children("", C41508n0.m130819k(eGDSTravelerChildrenFragment, iIntValue, arrayList2, listM123527n));
    }

    /* renamed from: e */
    public static final EGDSTravelersFragment.Children m130897e(EGDSTravelerChildrenFragment eGDSTravelerChildrenFragment, List<Integer> list, List<? extends List<Integer>> list2) {
        List<? extends List<Integer>> list3;
        List listM123527n;
        if (eGDSTravelerChildrenFragment == null) {
            return new EGDSTravelersFragment.Children("", null);
        }
        List<Integer> list4 = list;
        if (list4 != null && !list4.isEmpty()) {
            List<Integer> list5 = list;
            if (CollectionsKt.m123334h1(list5) >= 1 && (list3 = list2) != null && !list3.isEmpty()) {
                Pair<Integer, List<EGDSTravelerChildAgeSelectFragment.Option>> pairM130899g = m130899g(eGDSTravelerChildrenFragment, CollectionsKt.m123334h1(list5), C41064g.m123538A(list2));
                int iIntValue = pairM130899g.m122967a().intValue();
                List<EGDSTravelerChildAgeSelectFragment.Option> listM122968b = pairM130899g.m122968b();
                if (listM122968b.isEmpty()) {
                    listM123527n = C41063f.m123527n();
                } else {
                    List<EGDSTravelerChildAgeSelectFragment.Option> list6 = listM122968b;
                    ArrayList arrayList = new ArrayList(C41064g.m123540y(list6, 10));
                    for (EGDSTravelerChildAgeSelectFragment.Option option : list6) {
                        EGDSBasicOptionFragment eGDSBasicOptionFragment = option.getEGDSBasicOptionFragment();
                        String label = eGDSBasicOptionFragment != null ? eGDSBasicOptionFragment.getLabel() : null;
                        Intrinsics.m123812g(label);
                        EGDSBasicOptionFragment eGDSBasicOptionFragment2 = option.getEGDSBasicOptionFragment();
                        String value = eGDSBasicOptionFragment2 != null ? eGDSBasicOptionFragment2.getValue() : null;
                        Intrinsics.m123812g(value);
                        arrayList.add(new Option(label, value));
                    }
                    listM123527n = arrayList;
                }
                List<EGDSTravelerChildAgeSelectFragment.Option> list7 = listM122968b;
                ArrayList arrayList2 = new ArrayList(C41064g.m123540y(list7, 10));
                for (EGDSTravelerChildAgeSelectFragment.Option option2 : list7) {
                    arrayList2.add("");
                }
                return new EGDSTravelersFragment.Children("", C41508n0.m130819k(eGDSTravelerChildrenFragment, iIntValue, arrayList2, listM123527n));
            }
        }
        return new EGDSTravelersFragment.Children("", m130893a(eGDSTravelerChildrenFragment));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: f */
    public static final Pair<Integer, List<EGDSTravelerChildAgeSelectFragment.Option>> m130898f(List<EGDSTravelerChildAgeSelectFragment.Option> list, int i14, List<Integer> list2) {
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list2.iterator();
        while (true) {
            EGDSTravelerChildAgeSelectFragment.Option option = null;
            if (!it.hasNext()) {
                break;
            }
            int iIntValue = ((Number) it.next()).intValue();
            if (list != null) {
                Iterator<T> it4 = list.iterator();
                while (true) {
                    if (!it4.hasNext()) {
                        break;
                    }
                    Object next = it4.next();
                    EGDSBasicOptionFragment eGDSBasicOptionFragment = ((EGDSTravelerChildAgeSelectFragment.Option) next).getEGDSBasicOptionFragment();
                    if (Intrinsics.m123810e(eGDSBasicOptionFragment != null ? eGDSBasicOptionFragment.getValue() : null, String.valueOf(iIntValue))) {
                        option = next;
                        break;
                    }
                }
                option = option;
            }
            if (option != null) {
                arrayList.add(option);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            EGDSTravelerChildAgeSelectFragment.Option option2 = (EGDSTravelerChildAgeSelectFragment.Option) obj;
            EGDSBasicOptionFragment eGDSBasicOptionFragment2 = option2.getEGDSBasicOptionFragment();
            if ((eGDSBasicOptionFragment2 != null ? eGDSBasicOptionFragment2.getLabel() : null) == null) {
                EGDSBasicOptionFragment eGDSBasicOptionFragment3 = option2.getEGDSBasicOptionFragment();
                if ((eGDSBasicOptionFragment3 != null ? eGDSBasicOptionFragment3.getValue() : null) != null) {
                }
            }
            arrayList2.add(obj);
        }
        int iMin = Math.min(arrayList2.size(), i14);
        return TuplesKt.m122991a(Integer.valueOf(iMin), CollectionsKt.m123336i1(arrayList2, iMin));
    }

    /* renamed from: g */
    public static final Pair<Integer, List<EGDSTravelerChildAgeSelectFragment.Option>> m130899g(EGDSTravelerChildrenFragment eGDSTravelerChildrenFragment, int i14, List<Integer> list) {
        EGDSTravelerChildAgeSelectFragment eGDSTravelerChildAgeSelectFragment = eGDSTravelerChildrenFragment.getAgeTemplate().getEGDSTravelerChildAgeSelectFragment();
        return m130898f(eGDSTravelerChildAgeSelectFragment != null ? eGDSTravelerChildAgeSelectFragment.m192924e() : null, i14, list);
    }

    /* renamed from: h */
    public static final Pair<Integer, List<EGDSTravelerChildAgeSelectFragment.Option>> m130900h(EGDSTravelerSelectorRoomFragment eGDSTravelerSelectorRoomFragment, int i14, List<Integer> list) {
        EGDSTravelerChildrenFragment.AgeTemplate ageTemplate;
        EGDSTravelerChildAgeSelectFragment eGDSTravelerChildAgeSelectFragment;
        EGDSTravelerChildrenFragment eGDSTravelerChildrenFragment = eGDSTravelerSelectorRoomFragment.getChildren().getEGDSTravelerChildrenFragment();
        return m130898f((eGDSTravelerChildrenFragment == null || (ageTemplate = eGDSTravelerChildrenFragment.getAgeTemplate()) == null || (eGDSTravelerChildAgeSelectFragment = ageTemplate.getEGDSTravelerChildAgeSelectFragment()) == null) ? null : eGDSTravelerChildAgeSelectFragment.m192924e(), i14, list);
    }

    @NotNull
    /* renamed from: i */
    public static final List<EGDSRoomsTravelerSelectorFragment.Room> m130901i(@NotNull EGDSRoomsTravelerSelectorFragment roomsTravelerSelector, @NotNull SearchDetail searchDetail) {
        Intrinsics.checkNotNullParameter(roomsTravelerSelector, "roomsTravelerSelector");
        Intrinsics.checkNotNullParameter(searchDetail, "searchDetail");
        ArrayList arrayList = new ArrayList();
        if (roomsTravelerSelector.m192848h().isEmpty()) {
            return C41063f.m123527n();
        }
        EGDSTravelerSelectorRoomFragment eGDSTravelerSelectorRoomFragment = roomsTravelerSelector.m192848h().get(0).getEGDSTravelerSelectorRoomFragment();
        List<Integer> adultTravelerCounts = searchDetail.getAdultTravelerCounts();
        int size = adultTravelerCounts != null ? adultTravelerCounts.size() : 0;
        EGDSTravelerStepInputFragment eGDSTravelerStepInputFragment = eGDSTravelerSelectorRoomFragment.getAdults().getEGDSTravelerStepInputFragment();
        List<Integer> childTravelerCounts = searchDetail.getChildTravelerCounts();
        List<List<Integer>> childrenAges = searchDetail.getChildrenAges();
        EGDSTravelerChildrenFragment eGDSTravelerChildrenFragment = eGDSTravelerSelectorRoomFragment.getChildren().getEGDSTravelerChildrenFragment();
        if (size < 1) {
            return roomsTravelerSelector.m192848h();
        }
        for (int i14 = 0; i14 < size; i14++) {
            arrayList.add(new EGDSRoomsTravelerSelectorFragment.Room("", new EGDSTravelerSelectorRoomFragment(m130894b(eGDSTravelerStepInputFragment, adultTravelerCounts, i14), m130896d(eGDSTravelerSelectorRoomFragment, eGDSTravelerChildrenFragment, childTravelerCounts, childrenAges, i14), eGDSTravelerSelectorRoomFragment.getInfantsInSeat(), eGDSTravelerSelectorRoomFragment.getInfantsOnLap(), eGDSTravelerSelectorRoomFragment.getLabel(), eGDSTravelerSelectorRoomFragment.getRemoveRoomButton(), eGDSTravelerSelectorRoomFragment.getTravelerNote())));
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: j */
    public static final EGDSBasicTravelerSelectorFragment.Travelers m130902j(@NotNull EGDSTravelersFragment oldTravelers, @NotNull SearchDetail searchDetail) {
        EGDSBasicCheckBoxFragment eGDSBasicCheckBoxFragment;
        Intrinsics.checkNotNullParameter(oldTravelers, "oldTravelers");
        Intrinsics.checkNotNullParameter(searchDetail, "searchDetail");
        List<Integer> adultTravelerCounts = searchDetail.getAdultTravelerCounts();
        int iIntValue = 0;
        if ((adultTravelerCounts != null ? adultTravelerCounts.size() : 0) < 1) {
            return new EGDSBasicTravelerSelectorFragment.Travelers("", oldTravelers);
        }
        EGDSTravelersFragment.Adults adultsM130895c = m130895c(oldTravelers.getAdults().getEGDSTravelerStepInputFragment(), adultTravelerCounts);
        List<Integer> childTravelerCounts = searchDetail.getChildTravelerCounts();
        List<List<Integer>> childrenAges = searchDetail.getChildrenAges();
        EGDSTravelersFragment.Children children = oldTravelers.getChildren();
        EGDSBasicCheckBoxFragment eGDSBasicCheckBoxFragmentM192582b = null;
        EGDSTravelersFragment.Children childrenM130897e = m130897e(children != null ? children.getEGDSTravelerChildrenFragment() : null, childTravelerCounts, childrenAges);
        EGDSTravelersFragment.TravelerNote travelerNote = oldTravelers.getTravelerNote();
        List<Integer> petCounts = searchDetail.getPetCounts();
        if (petCounts != null && !petCounts.isEmpty()) {
            iIntValue = ((Number) CollectionsKt.m123361v0(petCounts)).intValue();
        }
        EGDSTravelersFragment.Pets pets = oldTravelers.getPets();
        if (pets != null && (eGDSBasicCheckBoxFragment = pets.getEGDSBasicCheckBoxFragment()) != null) {
            eGDSBasicCheckBoxFragmentM192582b = EGDSBasicCheckBoxFragment.m192582b(eGDSBasicCheckBoxFragment, null, false, null, null, iIntValue > 0 ? kl0.f194392g : kl0.f194394i, false, null, null, null, 495, null);
        }
        return new EGDSBasicTravelerSelectorFragment.Travelers("", new EGDSTravelersFragment(adultsM130895c, childrenM130897e, oldTravelers.getInfantsInSeat(), oldTravelers.getInfantsOnLap(), new EGDSTravelersFragment.Pets("", eGDSBasicCheckBoxFragmentM192582b), travelerNote));
    }
}
