package or2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import md0.PrimaryCarCriteriaInput;
import md0.PrimaryProductShoppingCriteriaInput;
import md0.PrimaryPropertyCriteriaInput;
import md0.ProductShoppingCriteriaInput;
import md0.PropertySearchCriteriaInput;
import org.jetbrains.annotations.NotNull;
import pz2.EnumC61722i;
import tz2.AbstractC74583o;
import w12.EnumC78671a;

/* compiled from: SortAndFilterViewModel.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a+\u0010\u0007\u001a\u00020\u00062\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lmd0/w23;", "propertySearchCriteriaInput", "Lmd0/ty2;", "productShoppingCriteriaInput", "Ltz2/o;", "experimentProvider", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lmd0/w23;Lmd0/ty2;Ltz2/o;)Z", "sort-and-filter_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: or2.i */
/* loaded from: classes2.dex */
public final class C58283i {
    /* renamed from: a */
    public static final boolean m182399a(PropertySearchCriteriaInput propertySearchCriteriaInput, ProductShoppingCriteriaInput productShoppingCriteriaInput, @NotNull AbstractC74583o experimentProvider) {
        PrimaryProductShoppingCriteriaInput primarySearchCriteria;
        AbstractC46506w0<PrimaryPropertyCriteriaInput> abstractC46506w0M152379e;
        PrimaryProductShoppingCriteriaInput primarySearchCriteria2;
        AbstractC46506w0<PrimaryCarCriteriaInput> abstractC46506w0M152375a;
        Intrinsics.checkNotNullParameter(experimentProvider, "experimentProvider");
        PrimaryPropertyCriteriaInput primaryPropertyCriteriaInputM146515a = null;
        if (((productShoppingCriteriaInput == null || (primarySearchCriteria2 = productShoppingCriteriaInput.getPrimarySearchCriteria()) == null || (abstractC46506w0M152375a = primarySearchCriteria2.m152375a()) == null) ? null : abstractC46506w0M152375a.m146515a()) != null) {
            return experimentProvider.resolveExperimentAndLog(EnumC78671a.f322550o1.getId()).getBucketValue() == EnumC61722i.f245440g;
        }
        if (propertySearchCriteriaInput == null) {
            if (productShoppingCriteriaInput != null && (primarySearchCriteria = productShoppingCriteriaInput.getPrimarySearchCriteria()) != null && (abstractC46506w0M152379e = primarySearchCriteria.m152379e()) != null) {
                primaryPropertyCriteriaInputM146515a = abstractC46506w0M152379e.m146515a();
            }
            if (primaryPropertyCriteriaInputM146515a == null) {
                return false;
            }
        }
        return experimentProvider.resolveExperimentAndLog(EnumC78671a.f322546n1.getId()).getBucketValue() == EnumC61722i.f245440g;
    }
}
