package kp2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import l10.EGDSTravelersInputValidationFragment;
import md0.nr0;
import mp2.ValidationCallback;
import org.jetbrains.annotations.NotNull;
import q10.EGDSBasicOptionFragment;
import q10.EGDSTravelerChildrenFragment;
import q10.EGDSTravelerInfantFragment;
import q10.EGDSTravelerStepInputFragment;
import yp2.C85872a;
import yp2.C85879h;

/* compiled from: InfantValidationUtils.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\u001aO\u0010\n\u001a\u00020\t2\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0010\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u00022\u0010\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u00022\u0010\u0010\b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u0002H\u0000¢\u0006\u0004\b\n\u0010\u000b\u001aO\u0010\r\u001a\u00020\t2\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0010\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u00022\u0010\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u00022\u0010\u0010\f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u0002H\u0000¢\u0006\u0004\b\r\u0010\u000b\u001a=\u0010\u0010\u001a\u00020\u000e2\u0010\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u00022\u0010\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Ll10/n1;", "validation", "", "Lq10/w0;", "adults", "Lq10/d0;", "children", "Lq10/i0;", "infantsInSeat", "Lmp2/e;", "b", "(Ll10/n1;Ljava/util/List;Ljava/util/List;Ljava/util/List;)Lmp2/e;", "infantsOnLap", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "", "minAgeToHoldInfant", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/List;Ljava/util/List;Ljava/lang/Integer;)I", "search-tools_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: kp2.b0 */
/* loaded from: classes2.dex */
public final class C41472b0 {
    /* renamed from: a */
    public static final int m130794a(List<EGDSTravelerStepInputFragment> list, List<EGDSTravelerChildrenFragment> list2, Integer num) {
        List listS0;
        String value;
        List listS02;
        int size = 0;
        if (list != null && (listS02 = CollectionsKt.m123355s0(list)) != null) {
            Iterator it = listS02.iterator();
            while (it.hasNext()) {
                size += ((EGDSTravelerStepInputFragment) it.next()).getValue();
            }
        }
        if (list2 != null && (listS0 = CollectionsKt.m123355s0(list2)) != null) {
            Iterator it4 = listS0.iterator();
            while (it4.hasNext()) {
                List<EGDSTravelerChildrenFragment.Age> listM192645d = ((EGDSTravelerChildrenFragment) it4.next()).m192645d();
                ArrayList arrayList = new ArrayList();
                for (Object obj : listM192645d) {
                    EGDSBasicOptionFragment eGDSBasicOptionFragmentM269671t = C85879h.m269671t((EGDSTravelerChildrenFragment.Age) obj);
                    if (C85872a.m269599g((eGDSBasicOptionFragmentM269671t == null || (value = eGDSBasicOptionFragmentM269671t.getValue()) == null) ? null : StringsKt.toIntOrNull(value)) >= (num != null ? num.intValue() : 12)) {
                        arrayList.add(obj);
                    }
                }
                size += arrayList.size();
            }
        }
        return size;
    }

    @NotNull
    /* renamed from: b */
    public static final ValidationCallback m130795b(EGDSTravelersInputValidationFragment eGDSTravelersInputValidationFragment, List<EGDSTravelerStepInputFragment> list, List<EGDSTravelerChildrenFragment> list2, List<EGDSTravelerInfantFragment> list3) {
        Integer numValueOf;
        List listS0;
        ValidationCallback validationCallback = new ValidationCallback(false, null, null, 7, null);
        if (eGDSTravelersInputValidationFragment != null) {
            int iM130794a = m130794a(list, list2, eGDSTravelersInputValidationFragment.getMinAgeToHoldInfant());
            if (list3 == null || (listS0 = CollectionsKt.m123355s0(list3)) == null) {
                numValueOf = null;
            } else {
                Iterator it = listS0.iterator();
                int iM269599g = 0;
                while (it.hasNext()) {
                    iM269599g += C85872a.m269599g(C85879h.m269642N((EGDSTravelerInfantFragment) it.next()));
                }
                numValueOf = Integer.valueOf(iM269599g);
            }
            if (iM130794a < C85872a.m269599g(numValueOf) / (eGDSTravelersInputValidationFragment.getInfantsInSeatPerAdult() != null ? r9.intValue() : 2)) {
                return new ValidationCallback(true, eGDSTravelersInputValidationFragment.getErrorMessage(), nr0.f196548h);
            }
        }
        return validationCallback;
    }

    @NotNull
    /* renamed from: c */
    public static final ValidationCallback m130796c(EGDSTravelersInputValidationFragment eGDSTravelersInputValidationFragment, List<EGDSTravelerStepInputFragment> list, List<EGDSTravelerChildrenFragment> list2, List<EGDSTravelerInfantFragment> list3) {
        Integer numValueOf;
        List listS0;
        ValidationCallback validationCallback = new ValidationCallback(false, null, null, 7, null);
        if (eGDSTravelersInputValidationFragment != null) {
            int iM130794a = m130794a(list, list2, eGDSTravelersInputValidationFragment.getMinAgeToHoldInfant());
            if (list3 == null || (listS0 = CollectionsKt.m123355s0(list3)) == null) {
                numValueOf = null;
            } else {
                Iterator it = listS0.iterator();
                int iM269599g = 0;
                while (it.hasNext()) {
                    iM269599g += C85872a.m269599g(C85879h.m269642N((EGDSTravelerInfantFragment) it.next()));
                }
                numValueOf = Integer.valueOf(iM269599g);
            }
            if (iM130794a < C85872a.m269599g(numValueOf)) {
                return new ValidationCallback(true, eGDSTravelersInputValidationFragment.getErrorMessage(), nr0.f196549i);
            }
        }
        return validationCallback;
    }
}
