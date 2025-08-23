package com.expedia.bookings.utils;

import com.expedia.bookings.androidcommon.config.ProductFlavourFeatureConfig;
import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.fragment.FragmentDependencyInjector;
import com.expedia.bookings.utils.AboutUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ContactExpediaFragmentInjector.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0002H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/bookings/utils/ContactExpediaFragmentInjector;", "Lcom/expedia/bookings/fragment/FragmentDependencyInjector;", "Lcom/expedia/bookings/utils/AboutUtils$ContactExpediaDialog;", "pointOfSaleSource", "Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "featureConfiguration", "Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;", "<init>", "(Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;)V", "fragmentClass", "Ljava/lang/Class;", "getFragmentClass", "()Ljava/lang/Class;", "inject", "", "fragment", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class ContactExpediaFragmentInjector extends FragmentDependencyInjector<AboutUtils.ContactExpediaDialog> {
    public static final int $stable = 8;

    @NotNull
    private final ProductFlavourFeatureConfig featureConfiguration;

    @NotNull
    private final Class<AboutUtils.ContactExpediaDialog> fragmentClass;

    @NotNull
    private final PointOfSaleSource pointOfSaleSource;

    public ContactExpediaFragmentInjector(@NotNull PointOfSaleSource pointOfSaleSource, @NotNull ProductFlavourFeatureConfig featureConfiguration) {
        Intrinsics.checkNotNullParameter(pointOfSaleSource, "pointOfSaleSource");
        Intrinsics.checkNotNullParameter(featureConfiguration, "featureConfiguration");
        this.pointOfSaleSource = pointOfSaleSource;
        this.featureConfiguration = featureConfiguration;
        this.fragmentClass = AboutUtils.ContactExpediaDialog.class;
    }

    @Override // com.expedia.bookings.fragment.FragmentDependencyInjector
    @NotNull
    public Class<AboutUtils.ContactExpediaDialog> getFragmentClass() {
        return this.fragmentClass;
    }

    @Override // com.expedia.bookings.fragment.FragmentDependencyInjector
    public void inject(@NotNull AboutUtils.ContactExpediaDialog fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        fragment.pointOfSaleSource = this.pointOfSaleSource;
        fragment.featureConfiguration = this.featureConfiguration;
    }
}
