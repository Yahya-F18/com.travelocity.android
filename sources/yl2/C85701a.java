package yl2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import md0.ProductIdentifierInput;
import md0.PropertySearchCriteriaInput;
import md0.TravelSearchCriteriaInput;
import md0.ox2;
import md0.xh1;
import org.jetbrains.annotations.NotNull;

/* compiled from: PropertySearchCriteriaInput.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m122960d2 = {"Lmd0/w23;", "", "propertyId", "Lmd0/jx2;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lmd0/w23;Ljava/lang/String;)Lmd0/jx2;", "product_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: yl2.a */
/* loaded from: classes2.dex */
public final class C85701a {
    @NotNull
    /* renamed from: a */
    public static final ProductIdentifierInput m269156a(@NotNull PropertySearchCriteriaInput propertySearchCriteriaInput, @NotNull String propertyId) {
        Intrinsics.checkNotNullParameter(propertySearchCriteriaInput, "<this>");
        Intrinsics.checkNotNullParameter(propertyId, "propertyId");
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        return new ProductIdentifierInput(propertyId, companion.m146518b(ox2.f197338m), null, null, companion.m146518b(new TravelSearchCriteriaInput(companion.m146517a(), null, null, companion.m146518b(propertySearchCriteriaInput), 6, null)), xh1.f206133o, 12, null);
    }
}
