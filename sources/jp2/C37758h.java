package jp2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ie.TypeaheadInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import n10.TypeaheadInfoFragment;
import org.jetbrains.annotations.NotNull;

/* compiled from: TypeaheadViewModel.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lie/v0;", "Ln10/e0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lie/v0;)Ln10/e0;", "search-tools_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: jp2.h */
/* loaded from: classes2.dex */
public final class C37758h {
    @NotNull
    /* renamed from: a */
    public static final TypeaheadInfoFragment m113078a(@NotNull TypeaheadInfo typeaheadInfo) {
        Intrinsics.checkNotNullParameter(typeaheadInfo, "<this>");
        return new TypeaheadInfoFragment(typeaheadInfo.getClient(), typeaheadInfo.getIsDestination(), typeaheadInfo.getLineOfBusiness(), typeaheadInfo.getMaxNumberOfResults(), typeaheadInfo.getPackageType(), typeaheadInfo.getPersonalize(), typeaheadInfo.getRegionType(), typeaheadInfo.getRegionId(), typeaheadInfo.getTypeaheadFeatures(), typeaheadInfo.getEmptyResultsPlaceholder());
    }
}
