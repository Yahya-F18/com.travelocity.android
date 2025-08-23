package kx1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.CardinalTemplate;
import ge.EgdsCardinalLocalizedText;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.C41405k;
import l10.SearchToolsEgdsLocalizedText;
import md0.kr2;
import org.jetbrains.annotations.NotNull;
import q10.EGDSBasicOptionFragment;
import q10.EGDSBasicTravelerSelectorFragment;
import q10.EGDSOpenTravelerSelectorActionFragment;
import q10.EGDSTravelerChildAgeSelectFragment;
import q10.EGDSTravelerChildrenFragment;
import q10.EGDSTravelerInfantFragment;
import q10.EGDSTravelerStepInputFragment;
import q10.EGDSTravelersFragment;
import q10.EgdsSearchFormTravelersField;

/* compiled from: DealsTravelers.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010 \n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0011\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0011\u0010\u001c\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u001c\u0010\u000fJ\u000f\u0010\u001d\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001d\u0010\u0012J\u000f\u0010\u001e\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001e\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R$\u0010#\u001a\u00020\u00102\u0006\u0010!\u001a\u00020\u00108\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0007\u0010\"\u001a\u0004\b\u001f\u0010\u0012R0\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00100$2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00100$8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b%\u0010'R0\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00100$2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00100$8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b)\u0010&\u001a\u0004\b)\u0010'R0\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00100$2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00100$8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b+\u0010&\u001a\u0004\b+\u0010'R$\u00100\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010 \u001a\u0004\b-\u0010.\"\u0004\b/\u0010\u0005¨\u00061"}, m122960d2 = {"Lkx1/b;", "", "Lq10/k1;", "egdsSearchFormTravelersField", "<init>", "(Lq10/k1;)V", "Lq10/i;", "b", "()Lq10/i;", "newFragment", "", "k", "(Lq10/i;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "j", "()V", "Lq10/c1;", "i", "()Lq10/c1;", "h", "g", "l", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lq10/k1;", "value", "I", "adults", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "children", "d", "infantsInSeat", "e", "infantsOnLap", PhoneLaunchActivity.TAG, "()Lq10/k1;", "setSelectorFragment", "selectorFragment", "deal-discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: kx1.b, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class DealsTravelers {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final EgdsSearchFormTravelersField egdsSearchFormTravelersField;

    /* renamed from: b, reason: from kotlin metadata */
    public int adults;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public List<Integer> children;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public List<Integer> infantsInSeat;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public List<Integer> infantsOnLap;

    /* renamed from: f, reason: from kotlin metadata */
    public EgdsSearchFormTravelersField selectorFragment;

    public DealsTravelers(@NotNull EgdsSearchFormTravelersField egdsSearchFormTravelersField) {
        Intrinsics.checkNotNullParameter(egdsSearchFormTravelersField, "egdsSearchFormTravelersField");
        this.egdsSearchFormTravelersField = egdsSearchFormTravelersField;
        this.children = C41063f.m123527n();
        this.infantsInSeat = C41063f.m123527n();
        this.infantsOnLap = C41063f.m123527n();
        this.selectorFragment = egdsSearchFormTravelersField;
        m133421j();
        m133423l();
    }

    /* renamed from: a, reason: from getter */
    public final int getAdults() {
        return this.adults;
    }

    /* renamed from: b */
    public final EGDSBasicTravelerSelectorFragment m133413b() {
        EgdsSearchFormTravelersField.Action action;
        EGDSOpenTravelerSelectorActionFragment eGDSOpenTravelerSelectorActionFragment;
        EGDSOpenTravelerSelectorActionFragment.TravelerSelector travelerSelector;
        EgdsSearchFormTravelersField egdsSearchFormTravelersField = this.selectorFragment;
        if (egdsSearchFormTravelersField == null || (action = egdsSearchFormTravelersField.getAction()) == null || (eGDSOpenTravelerSelectorActionFragment = action.getEGDSOpenTravelerSelectorActionFragment()) == null || (travelerSelector = eGDSOpenTravelerSelectorActionFragment.getTravelerSelector()) == null) {
            return null;
        }
        return travelerSelector.getEGDSBasicTravelerSelectorFragment();
    }

    @NotNull
    /* renamed from: c */
    public final List<Integer> m133414c() {
        return this.children;
    }

    @NotNull
    /* renamed from: d */
    public final List<Integer> m133415d() {
        return this.infantsInSeat;
    }

    @NotNull
    /* renamed from: e */
    public final List<Integer> m133416e() {
        return this.infantsOnLap;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof DealsTravelers) && Intrinsics.m123810e(this.egdsSearchFormTravelersField, ((DealsTravelers) other).egdsSearchFormTravelersField);
    }

    /* renamed from: f, reason: from getter */
    public final EgdsSearchFormTravelersField getSelectorFragment() {
        return this.selectorFragment;
    }

    /* renamed from: g */
    public final int m133418g() {
        return this.adults + this.children.size() + this.infantsInSeat.size() + this.infantsOnLap.size();
    }

    /* renamed from: h */
    public final String m133419h() {
        Object next;
        CardinalTemplate cardinalTemplate;
        String template;
        String str;
        Object next2;
        CardinalTemplate cardinalTemplate2;
        EgdsSearchFormTravelersField.LabelTemplate labelTemplate;
        SearchToolsEgdsLocalizedText searchToolsEgdsLocalizedText;
        EgdsCardinalLocalizedText egdsCardinalLocalizedText;
        int iM133418g = m133418g();
        EgdsSearchFormTravelersField egdsSearchFormTravelersField = this.selectorFragment;
        List<EgdsCardinalLocalizedText.Template> listM88236e = (egdsSearchFormTravelersField == null || (labelTemplate = egdsSearchFormTravelersField.getLabelTemplate()) == null || (searchToolsEgdsLocalizedText = labelTemplate.getSearchToolsEgdsLocalizedText()) == null || (egdsCardinalLocalizedText = searchToolsEgdsLocalizedText.getEgdsCardinalLocalizedText()) == null) ? null : egdsCardinalLocalizedText.m88236e();
        if (iM133418g > 1) {
            if (listM88236e != null) {
                Iterator<T> it = listM88236e.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it.next();
                    if (((EgdsCardinalLocalizedText.Template) next2).getCardinalTemplate().getCategory() == kr2.f194518h) {
                        break;
                    }
                }
                EgdsCardinalLocalizedText.Template template2 = (EgdsCardinalLocalizedText.Template) next2;
                if (template2 != null && (cardinalTemplate2 = template2.getCardinalTemplate()) != null) {
                    template = cardinalTemplate2.getTemplate();
                    str = template;
                }
            }
            str = null;
        } else {
            if (listM88236e != null) {
                Iterator<T> it4 = listM88236e.iterator();
                while (true) {
                    if (!it4.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it4.next();
                    if (((EgdsCardinalLocalizedText.Template) next).getCardinalTemplate().getCategory() == kr2.f194519i) {
                        break;
                    }
                }
                EgdsCardinalLocalizedText.Template template3 = (EgdsCardinalLocalizedText.Template) next;
                if (template3 != null && (cardinalTemplate = template3.getCardinalTemplate()) != null) {
                    template = cardinalTemplate.getTemplate();
                    str = template;
                }
            }
            str = null;
        }
        if (str != null) {
            return C41405k.m130407J(str, "${travelerCount}", String.valueOf(iM133418g), false, 4, null);
        }
        return null;
    }

    public int hashCode() {
        return this.egdsSearchFormTravelersField.hashCode();
    }

    /* renamed from: i */
    public final EGDSTravelersFragment m133420i() {
        EgdsSearchFormTravelersField.Action action;
        EGDSOpenTravelerSelectorActionFragment eGDSOpenTravelerSelectorActionFragment;
        EGDSOpenTravelerSelectorActionFragment.TravelerSelector travelerSelector;
        EGDSBasicTravelerSelectorFragment eGDSBasicTravelerSelectorFragment;
        EGDSBasicTravelerSelectorFragment.Travelers travelers;
        EGDSTravelersFragment eGDSTravelersFragment;
        EgdsSearchFormTravelersField egdsSearchFormTravelersField = this.selectorFragment;
        if (egdsSearchFormTravelersField == null || (action = egdsSearchFormTravelersField.getAction()) == null || (eGDSOpenTravelerSelectorActionFragment = action.getEGDSOpenTravelerSelectorActionFragment()) == null || (travelerSelector = eGDSOpenTravelerSelectorActionFragment.getTravelerSelector()) == null || (eGDSBasicTravelerSelectorFragment = travelerSelector.getEGDSBasicTravelerSelectorFragment()) == null || (travelers = eGDSBasicTravelerSelectorFragment.getTravelers()) == null || (eGDSTravelersFragment = travelers.getEGDSTravelersFragment()) == null) {
            return null;
        }
        return eGDSTravelersFragment;
    }

    /* renamed from: j */
    public final void m133421j() {
        List<Integer> listM123527n;
        List<Integer> listM123527n2;
        List<Integer> listM123527n3;
        EGDSTravelerInfantFragment eGDSTravelerInfantFragment;
        List<EGDSTravelerInfantFragment.Age> listM192707d;
        EGDSBasicOptionFragment eGDSBasicOptionFragment;
        String value;
        List<EGDSTravelerChildAgeSelectFragment.Option> listM192924e;
        EGDSTravelerInfantFragment eGDSTravelerInfantFragment2;
        List<EGDSTravelerInfantFragment.Age> listM192707d2;
        EGDSBasicOptionFragment eGDSBasicOptionFragment2;
        String value2;
        List<EGDSTravelerChildAgeSelectFragment.Option> listM192924e2;
        EGDSTravelerChildrenFragment eGDSTravelerChildrenFragment;
        List<EGDSTravelerChildrenFragment.Age> listM192645d;
        EGDSBasicOptionFragment eGDSBasicOptionFragment3;
        String value3;
        List<EGDSTravelerChildAgeSelectFragment.Option> listM192924e3;
        EGDSTravelersFragment eGDSTravelersFragmentM133420i = m133420i();
        if (eGDSTravelersFragmentM133420i == null) {
            return;
        }
        EGDSTravelerStepInputFragment eGDSTravelerStepInputFragment = eGDSTravelersFragmentM133420i.getAdults().getEGDSTravelerStepInputFragment();
        this.adults = eGDSTravelerStepInputFragment != null ? eGDSTravelerStepInputFragment.getValue() : 0;
        EGDSTravelersFragment.Children children = eGDSTravelersFragmentM133420i.getChildren();
        if (children == null || (eGDSTravelerChildrenFragment = children.getEGDSTravelerChildrenFragment()) == null || (listM192645d = eGDSTravelerChildrenFragment.m192645d()) == null) {
            listM123527n = C41063f.m123527n();
        } else {
            List<EGDSTravelerChildrenFragment.Age> list = listM192645d;
            ArrayList<EGDSTravelerChildAgeSelectFragment.Option> arrayList = new ArrayList(C41064g.m123540y(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                EGDSTravelerChildAgeSelectFragment eGDSTravelerChildAgeSelectFragment = ((EGDSTravelerChildrenFragment.Age) it.next()).getEGDSTravelerChildAgeSelectFragment();
                arrayList.add((eGDSTravelerChildAgeSelectFragment == null || (listM192924e3 = eGDSTravelerChildAgeSelectFragment.m192924e()) == null) ? null : (EGDSTravelerChildAgeSelectFragment.Option) CollectionsKt.m123361v0(listM192924e3));
            }
            listM123527n = new ArrayList<>();
            for (EGDSTravelerChildAgeSelectFragment.Option option : arrayList) {
                Integer numValueOf = (option == null || (eGDSBasicOptionFragment3 = option.getEGDSBasicOptionFragment()) == null || (value3 = eGDSBasicOptionFragment3.getValue()) == null) ? null : Integer.valueOf(Integer.parseInt(value3));
                if (numValueOf != null) {
                    listM123527n.add(numValueOf);
                }
            }
        }
        this.children = listM123527n;
        EGDSTravelersFragment.InfantsInSeat infantsInSeat = eGDSTravelersFragmentM133420i.getInfantsInSeat();
        if (infantsInSeat == null || (eGDSTravelerInfantFragment2 = infantsInSeat.getEGDSTravelerInfantFragment()) == null || (listM192707d2 = eGDSTravelerInfantFragment2.m192707d()) == null) {
            listM123527n2 = C41063f.m123527n();
        } else {
            List<EGDSTravelerInfantFragment.Age> list2 = listM192707d2;
            ArrayList<EGDSTravelerChildAgeSelectFragment.Option> arrayList2 = new ArrayList(C41064g.m123540y(list2, 10));
            Iterator<T> it4 = list2.iterator();
            while (it4.hasNext()) {
                EGDSTravelerChildAgeSelectFragment eGDSTravelerChildAgeSelectFragment2 = ((EGDSTravelerInfantFragment.Age) it4.next()).getEGDSTravelerChildAgeSelectFragment();
                arrayList2.add((eGDSTravelerChildAgeSelectFragment2 == null || (listM192924e2 = eGDSTravelerChildAgeSelectFragment2.m192924e()) == null) ? null : (EGDSTravelerChildAgeSelectFragment.Option) CollectionsKt.m123361v0(listM192924e2));
            }
            listM123527n2 = new ArrayList<>();
            for (EGDSTravelerChildAgeSelectFragment.Option option2 : arrayList2) {
                Integer numValueOf2 = (option2 == null || (eGDSBasicOptionFragment2 = option2.getEGDSBasicOptionFragment()) == null || (value2 = eGDSBasicOptionFragment2.getValue()) == null) ? null : Integer.valueOf(Integer.parseInt(value2));
                if (numValueOf2 != null) {
                    listM123527n2.add(numValueOf2);
                }
            }
        }
        this.infantsInSeat = listM123527n2;
        EGDSTravelersFragment.InfantsOnLap infantsOnLap = eGDSTravelersFragmentM133420i.getInfantsOnLap();
        if (infantsOnLap == null || (eGDSTravelerInfantFragment = infantsOnLap.getEGDSTravelerInfantFragment()) == null || (listM192707d = eGDSTravelerInfantFragment.m192707d()) == null) {
            listM123527n3 = C41063f.m123527n();
        } else {
            List<EGDSTravelerInfantFragment.Age> list3 = listM192707d;
            ArrayList<EGDSTravelerChildAgeSelectFragment.Option> arrayList3 = new ArrayList(C41064g.m123540y(list3, 10));
            Iterator<T> it5 = list3.iterator();
            while (it5.hasNext()) {
                EGDSTravelerChildAgeSelectFragment eGDSTravelerChildAgeSelectFragment3 = ((EGDSTravelerInfantFragment.Age) it5.next()).getEGDSTravelerChildAgeSelectFragment();
                arrayList3.add((eGDSTravelerChildAgeSelectFragment3 == null || (listM192924e = eGDSTravelerChildAgeSelectFragment3.m192924e()) == null) ? null : (EGDSTravelerChildAgeSelectFragment.Option) CollectionsKt.m123361v0(listM192924e));
            }
            listM123527n3 = new ArrayList<>();
            for (EGDSTravelerChildAgeSelectFragment.Option option3 : arrayList3) {
                Integer numValueOf3 = (option3 == null || (eGDSBasicOptionFragment = option3.getEGDSBasicOptionFragment()) == null || (value = eGDSBasicOptionFragment.getValue()) == null) ? null : Integer.valueOf(Integer.parseInt(value));
                if (numValueOf3 != null) {
                    listM123527n3.add(numValueOf3);
                }
            }
        }
        this.infantsOnLap = listM123527n3;
    }

    /* renamed from: k */
    public final void m133422k(@NotNull EGDSBasicTravelerSelectorFragment newFragment) {
        EgdsSearchFormTravelersField.Action action;
        Intrinsics.checkNotNullParameter(newFragment, "newFragment");
        EgdsSearchFormTravelersField egdsSearchFormTravelersField = this.selectorFragment;
        EgdsSearchFormTravelersField.Action action2 = egdsSearchFormTravelersField != null ? egdsSearchFormTravelersField.getAction() : null;
        EGDSOpenTravelerSelectorActionFragment eGDSOpenTravelerSelectorActionFragment = (egdsSearchFormTravelersField == null || (action = egdsSearchFormTravelersField.getAction()) == null) ? null : action.getEGDSOpenTravelerSelectorActionFragment();
        if (action2 == null || eGDSOpenTravelerSelectorActionFragment == null) {
            return;
        }
        this.selectorFragment = new EgdsSearchFormTravelersField(new EgdsSearchFormTravelersField.Action(action2.get__typename(), new EGDSOpenTravelerSelectorActionFragment(eGDSOpenTravelerSelectorActionFragment.getAnalytics(), new EGDSOpenTravelerSelectorActionFragment.TravelerSelector(eGDSOpenTravelerSelectorActionFragment.getTravelerSelector().get__typename(), null, newFragment))), egdsSearchFormTravelersField.getTravelSelectorElementId(), egdsSearchFormTravelersField.getErrorMessage(), egdsSearchFormTravelersField.getInstructions(), egdsSearchFormTravelersField.getTravelSelectorLabel(), egdsSearchFormTravelersField.getLabelTemplate(), egdsSearchFormTravelersField.getLeftIcon(), egdsSearchFormTravelersField.getPlaceholder(), egdsSearchFormTravelersField.getRequired(), egdsSearchFormTravelersField.getReadOnly(), egdsSearchFormTravelersField.getRightIcon(), egdsSearchFormTravelersField.m192742n(), egdsSearchFormTravelersField.getValue());
        m133421j();
        m133423l();
    }

    /* renamed from: l */
    public final void m133423l() {
        EgdsSearchFormTravelersField egdsSearchFormTravelersField = this.selectorFragment;
        this.selectorFragment = egdsSearchFormTravelersField != null ? EgdsSearchFormTravelersField.m192729b(egdsSearchFormTravelersField, null, null, null, null, null, null, null, null, null, false, null, null, m133419h(), 4095, null) : null;
    }

    @NotNull
    public String toString() {
        return "DealsTravelers(egdsSearchFormTravelersField=" + this.egdsSearchFormTravelersField + ")";
    }
}
