package wp2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.shareduicomponents.searchtools.forms.internal.serialization.AdultsChangeableFields;
import com.p063eg.shareduicomponents.searchtools.forms.internal.serialization.Age;
import com.p063eg.shareduicomponents.searchtools.forms.internal.serialization.ChildrenChangeableFields;
import com.p063eg.shareduicomponents.searchtools.forms.internal.serialization.InfantsChangeableFields;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import q10.EGDSBasicOptionFragment;
import q10.EGDSTravelerChildAgeSelectFragment;
import q10.EGDSTravelerChildrenFragment;
import q10.EGDSTravelerInfantFragment;
import q10.EGDSTravelerStepInputFragment;
import yp2.C85879h;

/* compiled from: TravelersMapperUtils.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001b\u0010\u0003\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001b\u0010\b\u001a\u00020\u0006*\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u001b\u0010\r\u001a\u00020\u000b*\u00020\n2\u0006\u0010\f\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a\u001f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u000f*\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0000¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u001f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00110\u000f*\b\u0012\u0004\u0012\u00020\u00140\u000fH\u0000¢\u0006\u0004\b\u0015\u0010\u0013\u001a\u001f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f*\b\u0012\u0004\u0012\u00020\u00110\u000fH\u0002¢\u0006\u0004\b\u0016\u0010\u0013\u001a\u001f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00140\u000f*\b\u0012\u0004\u0012\u00020\u00110\u000fH\u0002¢\u0006\u0004\b\u0017\u0010\u0013\u001a\u0013\u0010\u0019\u001a\u00020\u0018*\u00020\u0011H\u0002¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lcom/eg/shareduicomponents/searchtools/forms/internal/serialization/AdultsChangeableFields;", "Lq10/w0;", "baseAdults", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lcom/eg/shareduicomponents/searchtools/forms/internal/serialization/AdultsChangeableFields;Lq10/w0;)Lq10/w0;", "Lcom/eg/shareduicomponents/searchtools/forms/internal/serialization/ChildrenChangeableFields;", "Lq10/d0;", "baseChildren", "d", "(Lcom/eg/shareduicomponents/searchtools/forms/internal/serialization/ChildrenChangeableFields;Lq10/d0;)Lq10/d0;", "Lcom/eg/shareduicomponents/searchtools/forms/internal/serialization/InfantsChangeableFields;", "Lq10/i0;", "baseInfant", "g", "(Lcom/eg/shareduicomponents/searchtools/forms/internal/serialization/InfantsChangeableFields;Lq10/i0;)Lq10/i0;", "", "Lq10/d0$a;", "Lcom/eg/shareduicomponents/searchtools/forms/internal/serialization/Age;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/List;)Ljava/util/List;", "Lq10/i0$a;", "b", PhoneLaunchActivity.TAG, "h", "Lq10/z;", "e", "(Lcom/eg/shareduicomponents/searchtools/forms/internal/serialization/Age;)Lq10/z;", "search-tools_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: wp2.a */
/* loaded from: classes2.dex */
public final class C80146a {
    @NotNull
    /* renamed from: a */
    public static final List<Age> m253217a(@NotNull List<EGDSTravelerChildrenFragment.Age> list) {
        EGDSBasicOptionFragment eGDSBasicOptionFragmentM269670s;
        Intrinsics.checkNotNullParameter(list, "<this>");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            EGDSTravelerChildAgeSelectFragment eGDSTravelerChildAgeSelectFragment = ((EGDSTravelerChildrenFragment.Age) it.next()).getEGDSTravelerChildAgeSelectFragment();
            Age age = null;
            if (eGDSTravelerChildAgeSelectFragment != null && (eGDSBasicOptionFragmentM269670s = C85879h.m269670s(eGDSTravelerChildAgeSelectFragment.m192924e())) != null) {
                age = new Age(eGDSTravelerChildAgeSelectFragment.getErrorMessage(), eGDSBasicOptionFragmentM269670s.getLabel(), eGDSBasicOptionFragmentM269670s.getValue());
            }
            if (age != null) {
                arrayList.add(age);
            }
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: b */
    public static final List<Age> m253218b(@NotNull List<EGDSTravelerInfantFragment.Age> list) {
        EGDSBasicOptionFragment eGDSBasicOptionFragmentM269670s;
        Intrinsics.checkNotNullParameter(list, "<this>");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            EGDSTravelerChildAgeSelectFragment eGDSTravelerChildAgeSelectFragment = ((EGDSTravelerInfantFragment.Age) it.next()).getEGDSTravelerChildAgeSelectFragment();
            Age age = null;
            if (eGDSTravelerChildAgeSelectFragment != null && (eGDSBasicOptionFragmentM269670s = C85879h.m269670s(eGDSTravelerChildAgeSelectFragment.m192924e())) != null) {
                age = new Age(eGDSTravelerChildAgeSelectFragment.getErrorMessage(), eGDSBasicOptionFragmentM269670s.getLabel(), eGDSBasicOptionFragmentM269670s.getValue());
            }
            if (age != null) {
                arrayList.add(age);
            }
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: c */
    public static final EGDSTravelerStepInputFragment m253219c(@NotNull AdultsChangeableFields adultsChangeableFields, @NotNull EGDSTravelerStepInputFragment baseAdults) {
        Intrinsics.checkNotNullParameter(adultsChangeableFields, "<this>");
        Intrinsics.checkNotNullParameter(baseAdults, "baseAdults");
        return baseAdults.m192889a((6655 & 1) != 0 ? baseAdults.decreaseAnalytics : null, (6655 & 2) != 0 ? baseAdults.decreaseText : null, (6655 & 4) != 0 ? baseAdults.decreaseTextTemplate : null, (6655 & 8) != 0 ? baseAdults.egdsElementId : null, (6655 & 16) != 0 ? baseAdults.increaseAnalytics : null, (6655 & 32) != 0 ? baseAdults.increaseText : null, (6655 & 64) != 0 ? baseAdults.increaseTextTemplate : null, (6655 & 128) != 0 ? baseAdults.key : null, (6655 & 256) != 0 ? baseAdults.label : null, (6655 & 512) != 0 ? baseAdults.max : adultsChangeableFields.getMax(), (6655 & 1024) != 0 ? baseAdults.min : adultsChangeableFields.getMin(), (6655 & 2048) != 0 ? baseAdults.step : 0, (6655 & 4096) != 0 ? baseAdults.subLabel : null, (6655 & Segment.SIZE) != 0 ? baseAdults.value : adultsChangeableFields.getValue());
    }

    @NotNull
    /* renamed from: d */
    public static final EGDSTravelerChildrenFragment m253220d(@NotNull ChildrenChangeableFields childrenChangeableFields, @NotNull EGDSTravelerChildrenFragment baseChildren) {
        Intrinsics.checkNotNullParameter(childrenChangeableFields, "<this>");
        Intrinsics.checkNotNullParameter(baseChildren, "baseChildren");
        EGDSTravelerChildrenFragment.Count count = baseChildren.getCount();
        EGDSTravelerStepInputFragment eGDSTravelerStepInputFragment = baseChildren.getCount().getEGDSTravelerStepInputFragment();
        return EGDSTravelerChildrenFragment.m192642b(baseChildren, null, m253222f(childrenChangeableFields.m36966a()), EGDSTravelerChildrenFragment.Count.m192651b(count, null, eGDSTravelerStepInputFragment != null ? eGDSTravelerStepInputFragment.m192889a((6655 & 1) != 0 ? eGDSTravelerStepInputFragment.decreaseAnalytics : null, (6655 & 2) != 0 ? eGDSTravelerStepInputFragment.decreaseText : null, (6655 & 4) != 0 ? eGDSTravelerStepInputFragment.decreaseTextTemplate : null, (6655 & 8) != 0 ? eGDSTravelerStepInputFragment.egdsElementId : null, (6655 & 16) != 0 ? eGDSTravelerStepInputFragment.increaseAnalytics : null, (6655 & 32) != 0 ? eGDSTravelerStepInputFragment.increaseText : null, (6655 & 64) != 0 ? eGDSTravelerStepInputFragment.increaseTextTemplate : null, (6655 & 128) != 0 ? eGDSTravelerStepInputFragment.key : null, (6655 & 256) != 0 ? eGDSTravelerStepInputFragment.label : null, (6655 & 512) != 0 ? eGDSTravelerStepInputFragment.max : childrenChangeableFields.getMax(), (6655 & 1024) != 0 ? eGDSTravelerStepInputFragment.min : childrenChangeableFields.getMin(), (6655 & 2048) != 0 ? eGDSTravelerStepInputFragment.step : 0, (6655 & 4096) != 0 ? eGDSTravelerStepInputFragment.subLabel : null, (6655 & Segment.SIZE) != 0 ? eGDSTravelerStepInputFragment.value : childrenChangeableFields.getCountValue()) : null, 1, null), 1, null);
    }

    /* renamed from: e */
    public static final EGDSTravelerChildAgeSelectFragment m253221e(Age age) {
        return new EGDSTravelerChildAgeSelectFragment(false, age.getErrorMessage(), "", C41063f.m123521h(new EGDSTravelerChildAgeSelectFragment.Option("", new EGDSBasicOptionFragment(age.getOptionLabel(), Boolean.TRUE, age.getOptionValue(), null))), new EGDSTravelerChildAgeSelectFragment.LabelTemplate("", null));
    }

    /* renamed from: f */
    public static final List<EGDSTravelerChildrenFragment.Age> m253222f(List<Age> list) {
        List<Age> list2 = list;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(new EGDSTravelerChildrenFragment.Age("", m253221e((Age) it.next())));
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: g */
    public static final EGDSTravelerInfantFragment m253223g(@NotNull InfantsChangeableFields infantsChangeableFields, @NotNull EGDSTravelerInfantFragment baseInfant) {
        Intrinsics.checkNotNullParameter(infantsChangeableFields, "<this>");
        Intrinsics.checkNotNullParameter(baseInfant, "baseInfant");
        EGDSTravelerInfantFragment.Count count = baseInfant.getCount();
        EGDSTravelerStepInputFragment eGDSTravelerStepInputFragment = baseInfant.getCount().getEGDSTravelerStepInputFragment();
        return EGDSTravelerInfantFragment.m192704b(baseInfant, null, m253224h(infantsChangeableFields.m36972a()), EGDSTravelerInfantFragment.Count.m192713b(count, null, eGDSTravelerStepInputFragment != null ? eGDSTravelerStepInputFragment.m192889a((6655 & 1) != 0 ? eGDSTravelerStepInputFragment.decreaseAnalytics : null, (6655 & 2) != 0 ? eGDSTravelerStepInputFragment.decreaseText : null, (6655 & 4) != 0 ? eGDSTravelerStepInputFragment.decreaseTextTemplate : null, (6655 & 8) != 0 ? eGDSTravelerStepInputFragment.egdsElementId : null, (6655 & 16) != 0 ? eGDSTravelerStepInputFragment.increaseAnalytics : null, (6655 & 32) != 0 ? eGDSTravelerStepInputFragment.increaseText : null, (6655 & 64) != 0 ? eGDSTravelerStepInputFragment.increaseTextTemplate : null, (6655 & 128) != 0 ? eGDSTravelerStepInputFragment.key : null, (6655 & 256) != 0 ? eGDSTravelerStepInputFragment.label : null, (6655 & 512) != 0 ? eGDSTravelerStepInputFragment.max : infantsChangeableFields.getMax(), (6655 & 1024) != 0 ? eGDSTravelerStepInputFragment.min : infantsChangeableFields.getMin(), (6655 & 2048) != 0 ? eGDSTravelerStepInputFragment.step : 0, (6655 & 4096) != 0 ? eGDSTravelerStepInputFragment.subLabel : null, (6655 & Segment.SIZE) != 0 ? eGDSTravelerStepInputFragment.value : infantsChangeableFields.getCountValue()) : null, 1, null), 1, null);
    }

    /* renamed from: h */
    public static final List<EGDSTravelerInfantFragment.Age> m253224h(List<Age> list) {
        List<Age> list2 = list;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(new EGDSTravelerInfantFragment.Age("", m253221e((Age) it.next())));
        }
        return arrayList;
    }
}
