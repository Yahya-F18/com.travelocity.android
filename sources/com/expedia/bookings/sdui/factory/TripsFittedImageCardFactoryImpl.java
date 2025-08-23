package com.expedia.bookings.sdui.factory;

import b53.EnumC6044a;
import com.egcomponents.C9494R;
import com.expedia.bookings.androidcommon.egcomponents.EGCTypographyItemFactory;
import com.expedia.bookings.data.DrawableResource;
import com.expedia.bookings.data.sdui.trips.SDUIFittedImageCard;
import com.expedia.bookings.sdui.TripsImageViewModel;
import e53.AbstractC24121a;
import j23.AbstractC36062d;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsFittedImageCardFactory.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\n\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\t0\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\f¨\u0006\r"}, m122960d2 = {"Lcom/expedia/bookings/sdui/factory/TripsFittedImageCardFactoryImpl;", "Lcom/expedia/bookings/sdui/factory/TripsFittedImageCardFactory;", "Lcom/expedia/bookings/androidcommon/egcomponents/EGCTypographyItemFactory;", "typographyFactory", "<init>", "(Lcom/expedia/bookings/androidcommon/egcomponents/EGCTypographyItemFactory;)V", "Lcom/expedia/bookings/data/sdui/trips/SDUIFittedImageCard;", "card", "", "Lj23/d;", "create", "(Lcom/expedia/bookings/data/sdui/trips/SDUIFittedImageCard;)Ljava/util/List;", "Lcom/expedia/bookings/androidcommon/egcomponents/EGCTypographyItemFactory;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class TripsFittedImageCardFactoryImpl implements TripsFittedImageCardFactory {
    public static final int $stable = 8;

    @NotNull
    private final EGCTypographyItemFactory typographyFactory;

    public TripsFittedImageCardFactoryImpl(@NotNull EGCTypographyItemFactory typographyFactory) {
        Intrinsics.checkNotNullParameter(typographyFactory, "typographyFactory");
        this.typographyFactory = typographyFactory;
    }

    @Override // com.expedia.bookings.sdui.factory.TripsFittedImageCardFactory
    @NotNull
    public List<AbstractC36062d<?>> create(@NotNull SDUIFittedImageCard card) {
        Intrinsics.checkNotNullParameter(card, "card");
        ArrayList arrayList = new ArrayList();
        String primary = card.getPrimary();
        String str = (String) CollectionsKt.firstOrNull(card.getSecondaries());
        if (primary != null && !StringsKt.m130339n0(primary)) {
            arrayList.add(EGCTypographyItemFactory.DefaultImpls.create$default(this.typographyFactory, primary, EnumC6044a.f31670e, null, null, null, null, null, 124, null));
        }
        if (str != null && !StringsKt.m130339n0(str)) {
            arrayList.add(EGCTypographyItemFactory.DefaultImpls.create$default(this.typographyFactory, str, EnumC6044a.f31688w, null, null, null, null, null, 124, null));
        }
        arrayList.add(new AbstractC36062d.Image(new TripsImageViewModel(new DrawableResource.UrlHolder(card.getImage().getUrl(), card.getImage().getDescription(), true), AbstractC24121a.a.f85168a, new AbstractC24121a.ResId(C9494R.dimen.fitted_image_default_height), card.getImpressionAnalytics())));
        return arrayList;
    }
}
