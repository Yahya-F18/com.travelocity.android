package ro2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.CardinalTemplate;
import ge.EgdsBasicLocalizedText;
import ge.EgdsCardinalLocalizedText;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.C41405k;
import l10.SearchToolsEgdsCompositeLocalizedText;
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
import s72.C68042r;
import tz2.InterfaceC74590v;

/* compiled from: Travelers.kt */
@Metadata(m122959d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\b¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u000f2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0011\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0011\u0010\u001e\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ1\u0010%\u001a\u0004\u0018\u00010\u00042\u0006\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020\u000b2\u0006\u0010#\u001a\u00020 2\u0006\u0010$\u001a\u00020\u0004H\u0002¢\u0006\u0004\b%\u0010&J)\u0010*\u001a\u0004\u0018\u00010\u00042\u0006\u0010\"\u001a\u00020\u000b2\u000e\u0010)\u001a\n\u0012\u0004\u0012\u00020(\u0018\u00010'H\u0002¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\u000fH\u0002¢\u0006\u0004\b,\u0010\u001aR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R$\u00101\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u000b8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b-\u0010\rR0\u00105\u001a\b\u0012\u0004\u0012\u00020\u000b0'2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000b0'8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b/\u00104R0\u00107\u001a\b\u0012\u0004\u0012\u00020\u000b0'2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000b0'8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b6\u00103\u001a\u0004\b2\u00104R0\u00108\u001a\b\u0012\u0004\u0012\u00020\u000b0'2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000b0'8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b%\u00103\u001a\u0004\b6\u00104R\u001f\u0010=\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u0002098\u0006¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b:\u0010<¨\u0006>"}, m122960d2 = {"Lro2/o;", "", "Lq10/k1;", "egdsSearchFormTravelersField", "", "cabinClassLabel", "<init>", "(Lq10/k1;Ljava/lang/String;)V", "Lq10/i;", "k", "()Lq10/i;", "", "h", "()I", "newFragment", "", "o", "(Lq10/i;)V", "value", "m", "(Ljava/lang/String;)V", "Ltz2/v;", "tracking", "j", "(Ltz2/v;)V", "n", "()V", "Lq10/c1;", "l", "()Lq10/c1;", "i", "()Ljava/lang/String;", "Ll10/c2$a;", "travelerModel", "travelersAmount", "cabinClassModel", "cabinClassValue", "e", "(Ll10/c2$a;ILl10/c2$a;Ljava/lang/String;)Ljava/lang/String;", "", "Lge/t1$d;", "templates", "g", "(ILjava/util/List;)Ljava/lang/String;", "p", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "I", "adults", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "children", "d", "infantsInSeat", "infantsOnLap", "Ln0/i1;", PhoneLaunchActivity.TAG, "Ln0/i1;", "()Ln0/i1;", "selectorFragment", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ro2.o */
/* loaded from: classes2.dex */
public final class C65781o {

    /* renamed from: a, reason: from kotlin metadata */
    public String cabinClassLabel;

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
    @NotNull
    public final InterfaceC53449i1<EgdsSearchFormTravelersField> selectorFragment;

    public C65781o(@NotNull EgdsSearchFormTravelersField egdsSearchFormTravelersField, String str) {
        Intrinsics.checkNotNullParameter(egdsSearchFormTravelersField, "egdsSearchFormTravelersField");
        this.cabinClassLabel = str;
        this.children = C41063f.m123527n();
        this.infantsInSeat = C41063f.m123527n();
        this.infantsOnLap = C41063f.m123527n();
        InterfaceC53449i1<EgdsSearchFormTravelersField> interfaceC53449i1M167685f = C53513x2.m167685f(null, null, 2, null);
        this.selectorFragment = interfaceC53449i1M167685f;
        interfaceC53449i1M167685f.setValue(egdsSearchFormTravelersField);
        m206462n();
        m206464p();
    }

    /* renamed from: a, reason: from getter */
    public final int getAdults() {
        return this.adults;
    }

    @NotNull
    /* renamed from: b */
    public final List<Integer> m206450b() {
        return this.children;
    }

    @NotNull
    /* renamed from: c */
    public final List<Integer> m206451c() {
        return this.infantsInSeat;
    }

    @NotNull
    /* renamed from: d */
    public final List<Integer> m206452d() {
        return this.infantsOnLap;
    }

    /* renamed from: e */
    public final String m206453e(SearchToolsEgdsCompositeLocalizedText.Model travelerModel, int travelersAmount, SearchToolsEgdsCompositeLocalizedText.Model cabinClassModel, String cabinClassValue) {
        String strM130407J;
        EgdsSearchFormTravelersField.LabelTemplate labelTemplate;
        SearchToolsEgdsLocalizedText searchToolsEgdsLocalizedText;
        SearchToolsEgdsCompositeLocalizedText searchToolsEgdsCompositeLocalizedText;
        EgdsCardinalLocalizedText egdsCardinalLocalizedText = travelerModel.getSearchToolsCompositeLocalizedTextModel().getModels().getEgdsCardinalLocalizedText();
        String strM206455g = m206455g(travelersAmount, egdsCardinalLocalizedText != null ? egdsCardinalLocalizedText.m88236e() : null);
        String strM130407J2 = strM206455g != null ? C41405k.m130407J(strM206455g, "${travelerCount}", String.valueOf(travelersAmount), false, 4, null) : null;
        EgdsBasicLocalizedText egdsBasicLocalizedText = cabinClassModel.getSearchToolsCompositeLocalizedTextModel().getModels().getEgdsBasicLocalizedText();
        String template = egdsBasicLocalizedText != null ? egdsBasicLocalizedText.getTemplate() : null;
        String strM130407J3 = template != null ? C41405k.m130407J(template, "${cabinClass}", cabinClassValue, false, 4, null) : null;
        EgdsSearchFormTravelersField value = this.selectorFragment.getValue();
        String template2 = (value == null || (labelTemplate = value.getLabelTemplate()) == null || (searchToolsEgdsLocalizedText = labelTemplate.getSearchToolsEgdsLocalizedText()) == null || (searchToolsEgdsCompositeLocalizedText = searchToolsEgdsLocalizedText.getSearchToolsEgdsCompositeLocalizedText()) == null) ? null : searchToolsEgdsCompositeLocalizedText.getTemplate();
        if (template2 == null || (strM130407J = C41405k.m130407J(template2, "${travelers}", String.valueOf(strM130407J2), false, 4, null)) == null) {
            return null;
        }
        return C41405k.m130407J(strM130407J, "${cabinClass}", String.valueOf(strM130407J3), false, 4, null);
    }

    @NotNull
    /* renamed from: f */
    public final InterfaceC53449i1<EgdsSearchFormTravelersField> m206454f() {
        return this.selectorFragment;
    }

    /* renamed from: g */
    public final String m206455g(int travelersAmount, List<EgdsCardinalLocalizedText.Template> templates) {
        Object next;
        CardinalTemplate cardinalTemplate;
        Object next2;
        CardinalTemplate cardinalTemplate2;
        if (travelersAmount > 1) {
            if (templates != null) {
                Iterator<T> it = templates.iterator();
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
                EgdsCardinalLocalizedText.Template template = (EgdsCardinalLocalizedText.Template) next2;
                if (template != null && (cardinalTemplate2 = template.getCardinalTemplate()) != null) {
                    return cardinalTemplate2.getTemplate();
                }
            }
            return null;
        }
        if (templates != null) {
            Iterator<T> it4 = templates.iterator();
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
            EgdsCardinalLocalizedText.Template template2 = (EgdsCardinalLocalizedText.Template) next;
            if (template2 != null && (cardinalTemplate = template2.getCardinalTemplate()) != null) {
                return cardinalTemplate.getTemplate();
            }
        }
        return null;
    }

    /* renamed from: h */
    public final int m206456h() {
        return this.adults + this.children.size() + this.infantsInSeat.size() + this.infantsOnLap.size();
    }

    /* renamed from: i */
    public final String m206457i() {
        SearchToolsEgdsCompositeLocalizedText.Model model;
        SearchToolsEgdsCompositeLocalizedText.Model model2;
        EgdsSearchFormTravelersField.LabelTemplate labelTemplate;
        SearchToolsEgdsLocalizedText searchToolsEgdsLocalizedText;
        EgdsCardinalLocalizedText egdsCardinalLocalizedText;
        Object next;
        Object next2;
        EgdsSearchFormTravelersField.LabelTemplate labelTemplate2;
        SearchToolsEgdsLocalizedText searchToolsEgdsLocalizedText2;
        SearchToolsEgdsCompositeLocalizedText searchToolsEgdsCompositeLocalizedText;
        int iM206456h = m206456h();
        EgdsSearchFormTravelersField value = this.selectorFragment.getValue();
        List<SearchToolsEgdsCompositeLocalizedText.Model> listM134350b = (value == null || (labelTemplate2 = value.getLabelTemplate()) == null || (searchToolsEgdsLocalizedText2 = labelTemplate2.getSearchToolsEgdsLocalizedText()) == null || (searchToolsEgdsCompositeLocalizedText = searchToolsEgdsLocalizedText2.getSearchToolsEgdsCompositeLocalizedText()) == null) ? null : searchToolsEgdsCompositeLocalizedText.m134350b();
        if (listM134350b != null) {
            Iterator<T> it = listM134350b.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it.next();
                if (Intrinsics.m123810e(((SearchToolsEgdsCompositeLocalizedText.Model) next2).getSearchToolsCompositeLocalizedTextModel().getKey(), "travelers")) {
                    break;
                }
            }
            model = (SearchToolsEgdsCompositeLocalizedText.Model) next2;
        } else {
            model = null;
        }
        if (listM134350b != null) {
            Iterator<T> it4 = listM134350b.iterator();
            while (true) {
                if (!it4.hasNext()) {
                    next = null;
                    break;
                }
                next = it4.next();
                if (Intrinsics.m123810e(((SearchToolsEgdsCompositeLocalizedText.Model) next).getSearchToolsCompositeLocalizedTextModel().getKey(), "cabinClass")) {
                    break;
                }
            }
            model2 = (SearchToolsEgdsCompositeLocalizedText.Model) next;
        } else {
            model2 = null;
        }
        String str = this.cabinClassLabel;
        if (str != null && model2 != null && model != null) {
            return m206453e(model, iM206456h, model2, str);
        }
        EgdsSearchFormTravelersField value2 = this.selectorFragment.getValue();
        String strM206455g = m206455g(iM206456h, (value2 == null || (labelTemplate = value2.getLabelTemplate()) == null || (searchToolsEgdsLocalizedText = labelTemplate.getSearchToolsEgdsLocalizedText()) == null || (egdsCardinalLocalizedText = searchToolsEgdsLocalizedText.getEgdsCardinalLocalizedText()) == null) ? null : egdsCardinalLocalizedText.m88236e());
        if (strM206455g != null) {
            return C41405k.m130407J(strM206455g, "${travelerCount}", String.valueOf(iM206456h), false, 4, null);
        }
        return null;
    }

    /* renamed from: j */
    public final void m206458j(InterfaceC74590v tracking) {
        EgdsSearchFormTravelersField.Action action;
        EGDSOpenTravelerSelectorActionFragment eGDSOpenTravelerSelectorActionFragment;
        EGDSOpenTravelerSelectorActionFragment.Analytics analytics;
        if (tracking != null) {
            EgdsSearchFormTravelersField value = this.selectorFragment.getValue();
            C68042r.m213549l(tracking, (value == null || (action = value.getAction()) == null || (eGDSOpenTravelerSelectorActionFragment = action.getEGDSOpenTravelerSelectorActionFragment()) == null || (analytics = eGDSOpenTravelerSelectorActionFragment.getAnalytics()) == null) ? null : analytics.getClientSideAnalytics());
        }
    }

    /* renamed from: k */
    public final EGDSBasicTravelerSelectorFragment m206459k() {
        EgdsSearchFormTravelersField.Action action;
        EGDSOpenTravelerSelectorActionFragment eGDSOpenTravelerSelectorActionFragment;
        EGDSOpenTravelerSelectorActionFragment.TravelerSelector travelerSelector;
        EgdsSearchFormTravelersField value = this.selectorFragment.getValue();
        if (value == null || (action = value.getAction()) == null || (eGDSOpenTravelerSelectorActionFragment = action.getEGDSOpenTravelerSelectorActionFragment()) == null || (travelerSelector = eGDSOpenTravelerSelectorActionFragment.getTravelerSelector()) == null) {
            return null;
        }
        return travelerSelector.getEGDSBasicTravelerSelectorFragment();
    }

    /* renamed from: l */
    public final EGDSTravelersFragment m206460l() {
        EgdsSearchFormTravelersField.Action action;
        EGDSOpenTravelerSelectorActionFragment eGDSOpenTravelerSelectorActionFragment;
        EGDSOpenTravelerSelectorActionFragment.TravelerSelector travelerSelector;
        EGDSBasicTravelerSelectorFragment eGDSBasicTravelerSelectorFragment;
        EGDSBasicTravelerSelectorFragment.Travelers travelers;
        EGDSTravelersFragment eGDSTravelersFragment;
        EgdsSearchFormTravelersField value = this.selectorFragment.getValue();
        if (value == null || (action = value.getAction()) == null || (eGDSOpenTravelerSelectorActionFragment = action.getEGDSOpenTravelerSelectorActionFragment()) == null || (travelerSelector = eGDSOpenTravelerSelectorActionFragment.getTravelerSelector()) == null || (eGDSBasicTravelerSelectorFragment = travelerSelector.getEGDSBasicTravelerSelectorFragment()) == null || (travelers = eGDSBasicTravelerSelectorFragment.getTravelers()) == null || (eGDSTravelersFragment = travelers.getEGDSTravelersFragment()) == null) {
            return null;
        }
        return eGDSTravelersFragment;
    }

    /* renamed from: m */
    public final void m206461m(String value) {
        this.cabinClassLabel = value;
    }

    /* renamed from: n */
    public final void m206462n() {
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
        EGDSTravelersFragment eGDSTravelersFragmentM206460l = m206460l();
        if (eGDSTravelersFragmentM206460l == null) {
            return;
        }
        EGDSTravelerStepInputFragment eGDSTravelerStepInputFragment = eGDSTravelersFragmentM206460l.getAdults().getEGDSTravelerStepInputFragment();
        this.adults = eGDSTravelerStepInputFragment != null ? eGDSTravelerStepInputFragment.getValue() : 0;
        EGDSTravelersFragment.Children children = eGDSTravelersFragmentM206460l.getChildren();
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
        EGDSTravelersFragment.InfantsInSeat infantsInSeat = eGDSTravelersFragmentM206460l.getInfantsInSeat();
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
        EGDSTravelersFragment.InfantsOnLap infantsOnLap = eGDSTravelersFragmentM206460l.getInfantsOnLap();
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

    /* renamed from: o */
    public final void m206463o(@NotNull EGDSBasicTravelerSelectorFragment newFragment) {
        EgdsSearchFormTravelersField.Action action;
        Intrinsics.checkNotNullParameter(newFragment, "newFragment");
        EgdsSearchFormTravelersField value = this.selectorFragment.getValue();
        EgdsSearchFormTravelersField.Action action2 = value != null ? value.getAction() : null;
        EGDSOpenTravelerSelectorActionFragment eGDSOpenTravelerSelectorActionFragment = (value == null || (action = value.getAction()) == null) ? null : action.getEGDSOpenTravelerSelectorActionFragment();
        if (action2 == null || eGDSOpenTravelerSelectorActionFragment == null) {
            return;
        }
        this.selectorFragment.setValue(new EgdsSearchFormTravelersField(new EgdsSearchFormTravelersField.Action(action2.get__typename(), new EGDSOpenTravelerSelectorActionFragment(eGDSOpenTravelerSelectorActionFragment.getAnalytics(), new EGDSOpenTravelerSelectorActionFragment.TravelerSelector(eGDSOpenTravelerSelectorActionFragment.getTravelerSelector().get__typename(), null, newFragment))), value.getTravelSelectorElementId(), value.getErrorMessage(), value.getInstructions(), value.getTravelSelectorLabel(), value.getLabelTemplate(), value.getLeftIcon(), value.getPlaceholder(), value.getRequired(), value.getReadOnly(), value.getRightIcon(), value.m192742n(), value.getValue()));
        m206462n();
        m206464p();
    }

    /* renamed from: p */
    public final void m206464p() {
        InterfaceC53449i1<EgdsSearchFormTravelersField> interfaceC53449i1 = this.selectorFragment;
        EgdsSearchFormTravelersField value = interfaceC53449i1.getValue();
        interfaceC53449i1.setValue(value != null ? EgdsSearchFormTravelersField.m192729b(value, null, null, null, null, null, null, null, null, null, false, null, null, m206457i(), 4095, null) : null);
    }

    public /* synthetic */ C65781o(EgdsSearchFormTravelersField egdsSearchFormTravelersField, String str, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(egdsSearchFormTravelersField, (i14 & 2) != 0 ? null : str);
    }
}
