package com.expedia.bookings.sdui.factory;

import b53.EnumC6044a;
import com.expedia.bookings.androidcommon.egcomponents.EGCTypographyItemFactory;
import com.expedia.bookings.data.sdui.SDUIImpressionAnalytics;
import com.expedia.bookings.data.sdui.trips.SDUITripsContent;
import com.expedia.bookings.data.sdui.trips.SDUITripsContentTheme;
import com.expedia.bookings.data.sdui.trips.SDUITripsViewContentLineItem;
import j23.AbstractC36062d;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.C41068k;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsContentListFactory.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J+\u0010\u000e\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\r0\f2\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/bookings/sdui/factory/TripsContentListFactoryImpl;", "Lcom/expedia/bookings/sdui/factory/TripsContentListFactory;", "Lcom/expedia/bookings/androidcommon/egcomponents/EGCTypographyItemFactory;", "typographyFactory", "Lcom/expedia/bookings/sdui/factory/TripsViewContentLineItemFactory;", "contentLineItemFactory", "<init>", "(Lcom/expedia/bookings/androidcommon/egcomponents/EGCTypographyItemFactory;Lcom/expedia/bookings/sdui/factory/TripsViewContentLineItemFactory;)V", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsContent$TripsContentList;", "tripsContentList", "Lcom/expedia/bookings/data/sdui/SDUIImpressionAnalytics;", "impressionAnalytics", "", "Lj23/d;", "create", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsContent$TripsContentList;Lcom/expedia/bookings/data/sdui/SDUIImpressionAnalytics;)Ljava/util/List;", "Lcom/expedia/bookings/androidcommon/egcomponents/EGCTypographyItemFactory;", "Lcom/expedia/bookings/sdui/factory/TripsViewContentLineItemFactory;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class TripsContentListFactoryImpl implements TripsContentListFactory {
    public static final int $stable = 8;

    @NotNull
    private final TripsViewContentLineItemFactory contentLineItemFactory;

    @NotNull
    private final EGCTypographyItemFactory typographyFactory;

    /* compiled from: TripsContentListFactory.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SDUITripsContentTheme.values().length];
            try {
                iArr[SDUITripsContentTheme.PARAGRAPH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SDUITripsContentTheme.ORDERED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SDUITripsContentTheme.BULLETS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[SDUITripsContentTheme.NO_BULLETS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public TripsContentListFactoryImpl(@NotNull EGCTypographyItemFactory typographyFactory, @NotNull TripsViewContentLineItemFactory contentLineItemFactory) {
        Intrinsics.checkNotNullParameter(typographyFactory, "typographyFactory");
        Intrinsics.checkNotNullParameter(contentLineItemFactory, "contentLineItemFactory");
        this.typographyFactory = typographyFactory;
        this.contentLineItemFactory = contentLineItemFactory;
    }

    @Override // com.expedia.bookings.sdui.factory.TripsContentListFactory
    @NotNull
    public List<AbstractC36062d<?>> create(@NotNull SDUITripsContent.TripsContentList tripsContentList, SDUIImpressionAnalytics impressionAnalytics) {
        EnumC6044a enumC6044a;
        Intrinsics.checkNotNullParameter(tripsContentList, "tripsContentList");
        ArrayList arrayList = new ArrayList();
        String primary = tripsContentList.getPrimary();
        if (primary != null) {
            arrayList.add(EGCTypographyItemFactory.DefaultImpls.create$default(this.typographyFactory, primary, EnumC6044a.f31673h, null, null, null, null, null, 124, null));
        }
        List<String> secondaries = tripsContentList.getSecondaries();
        ArrayList arrayList2 = new ArrayList(C41064g.m123540y(secondaries, 10));
        Iterator<T> it = secondaries.iterator();
        while (it.hasNext()) {
            arrayList2.add(EGCTypographyItemFactory.DefaultImpls.create$default(this.typographyFactory, (String) it.next(), EnumC6044a.f31680o, null, null, null, null, null, 124, null));
        }
        C41068k.m123544E(arrayList, arrayList2);
        int i14 = WhenMappings.$EnumSwitchMapping$0[tripsContentList.getStyle().ordinal()];
        if (i14 == 1) {
            enumC6044a = EnumC6044a.f31688w;
        } else if (i14 == 2) {
            enumC6044a = EnumC6044a.f31691z;
        } else if (i14 == 3) {
            enumC6044a = EnumC6044a.f31661B;
        } else {
            if (i14 != 4) {
                throw new NoWhenBranchMatchedException();
            }
            enumC6044a = EnumC6044a.f31663D;
        }
        List<SDUITripsViewContentLineItem> items = tripsContentList.getItems();
        if (items.isEmpty()) {
            items = null;
        }
        if (items != null) {
            List<SDUITripsViewContentLineItem> list = items;
            ArrayList arrayList3 = new ArrayList(C41064g.m123540y(list, 10));
            int i15 = 0;
            for (Object obj : list) {
                int i16 = i15 + 1;
                if (i15 < 0) {
                    C41063f.m123537x();
                }
                arrayList3.add(this.contentLineItemFactory.create((SDUITripsViewContentLineItem) obj, enumC6044a, i15, impressionAnalytics));
                i15 = i16;
            }
            C41068k.m123544E(arrayList, arrayList3);
        }
        return arrayList;
    }
}
