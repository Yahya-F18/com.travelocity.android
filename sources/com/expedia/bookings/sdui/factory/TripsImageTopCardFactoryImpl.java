package com.expedia.bookings.sdui.factory;

import com.expedia.android.design.C9671R;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.data.DrawableResource;
import com.expedia.bookings.data.sdui.SDUIImage;
import com.expedia.bookings.data.sdui.trips.SDUIImageTopCard;
import com.expedia.bookings.sdui.TripsImageTopCardViewModel;
import j23.AbstractC36062d;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n33.C53662d;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsImageTopCardFactory.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/bookings/sdui/factory/TripsImageTopCardFactoryImpl;", "Lcom/expedia/bookings/sdui/factory/TripsImageTopCardFactory;", "Lcom/expedia/bookings/sdui/factory/EGClickListenerFactory;", "clickListenerFactory", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringSource", "<init>", "(Lcom/expedia/bookings/sdui/factory/EGClickListenerFactory;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;)V", "Lcom/expedia/bookings/data/sdui/trips/SDUIImageTopCard;", "card", "", "getContentDescription", "(Lcom/expedia/bookings/data/sdui/trips/SDUIImageTopCard;)Ljava/lang/String;", "Lj23/d$j0;", "create", "(Lcom/expedia/bookings/data/sdui/trips/SDUIImageTopCard;)Lj23/d$j0;", "Lcom/expedia/bookings/sdui/factory/EGClickListenerFactory;", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class TripsImageTopCardFactoryImpl implements TripsImageTopCardFactory {
    public static final int $stable = 8;

    @NotNull
    private final EGClickListenerFactory clickListenerFactory;

    @NotNull
    private final StringSource stringSource;

    public TripsImageTopCardFactoryImpl(@NotNull EGClickListenerFactory clickListenerFactory, @NotNull StringSource stringSource) {
        Intrinsics.checkNotNullParameter(clickListenerFactory, "clickListenerFactory");
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        this.clickListenerFactory = clickListenerFactory;
        this.stringSource = stringSource;
    }

    private final String getContentDescription(SDUIImageTopCard card) {
        return this.stringSource.template(C9671R.string.accessibility_cont_desc_role_button_TEMPLATE).put("button_label", String.valueOf(card.getContentDescription())).format().toString();
    }

    @Override // com.expedia.bookings.sdui.factory.TripsImageTopCardFactory
    @NotNull
    public AbstractC36062d.ImageTopCard create(@NotNull SDUIImageTopCard card) {
        Intrinsics.checkNotNullParameter(card, "card");
        SDUIImage image = card.getImage();
        return new AbstractC36062d.ImageTopCard(new TripsImageTopCardViewModel(image != null ? new DrawableResource.UrlHolder(image.getUrl(), null, false, 4, null) : C53662d.f214988a.m168277a(), card.getPrimary(), card.getSecondaries(), this.clickListenerFactory.create(card.getAction()), getContentDescription(card), card.getImpressionAnalytics()));
    }
}
