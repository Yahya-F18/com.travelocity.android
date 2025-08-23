package com.expedia.bookings.sdui.factory;

import b53.EnumC6044a;
import com.expedia.bookings.androidcommon.egcomponents.EGCTypographyItemFactory;
import com.expedia.bookings.data.sdui.trips.SDUITripsContent;
import com.expedia.bookings.data.sdui.trips.SDUITripsContentTheme;
import com.expedia.bookings.data.sdui.trips.SDUITripsEmbeddedContentItem;
import com.expedia.bookings.data.sdui.trips.SDUITripsEmbeddedContentLineItem;
import com.expediagroup.p150ui.platform.mojo.protocol.model.HeadingElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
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

/* compiled from: TripsEmbeddedContentListFactory.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ/\u0010\u0010\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000f0\n2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J'\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J!\u0010\u001a\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000f0\n2\u0006\u0010\u0012\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001cR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001dR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001e¨\u0006\u001f"}, m122960d2 = {"Lcom/expedia/bookings/sdui/factory/TripsEmbeddedContentListFactoryImpl;", "Lcom/expedia/bookings/sdui/factory/TripsEmbeddedContentListFactory;", "Lcom/expedia/bookings/androidcommon/egcomponents/EGCTypographyItemFactory;", "typographyFactory", "Lcom/expedia/bookings/sdui/factory/TripsTypographyInlineLinkItemFactory;", "typographyInlineLinkFactory", "Lcom/expedia/bookings/sdui/factory/TripsTypographyInlineTextItemFactory;", "typographyInlineTextFactory", "<init>", "(Lcom/expedia/bookings/androidcommon/egcomponents/EGCTypographyItemFactory;Lcom/expedia/bookings/sdui/factory/TripsTypographyInlineLinkItemFactory;Lcom/expedia/bookings/sdui/factory/TripsTypographyInlineTextItemFactory;)V", "", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsEmbeddedContentLineItem;", "items", "Lb53/a;", HeadingElement.JSON_PROPERTY_TEXT_STYLE, "Lj23/d;", "createList", "(Ljava/util/List;Lb53/a;)Ljava/util/List;", "item", "style", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "Lj23/d$n1;", "createInlineLinkItem", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsEmbeddedContentLineItem;Lb53/a;I)Lj23/d$n1;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsContent$TripsEmbeddedContentList;", "create", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsContent$TripsEmbeddedContentList;)Ljava/util/List;", "Lcom/expedia/bookings/androidcommon/egcomponents/EGCTypographyItemFactory;", "Lcom/expedia/bookings/sdui/factory/TripsTypographyInlineLinkItemFactory;", "Lcom/expedia/bookings/sdui/factory/TripsTypographyInlineTextItemFactory;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class TripsEmbeddedContentListFactoryImpl implements TripsEmbeddedContentListFactory {
    public static final int $stable = 8;

    @NotNull
    private final EGCTypographyItemFactory typographyFactory;

    @NotNull
    private final TripsTypographyInlineLinkItemFactory typographyInlineLinkFactory;

    @NotNull
    private final TripsTypographyInlineTextItemFactory typographyInlineTextFactory;

    /* compiled from: TripsEmbeddedContentListFactory.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SDUITripsContentTheme.values().length];
            try {
                iArr[SDUITripsContentTheme.BULLETS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SDUITripsContentTheme.NO_BULLETS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SDUITripsContentTheme.ORDERED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[SDUITripsContentTheme.PARAGRAPH.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public TripsEmbeddedContentListFactoryImpl(@NotNull EGCTypographyItemFactory typographyFactory, @NotNull TripsTypographyInlineLinkItemFactory typographyInlineLinkFactory, @NotNull TripsTypographyInlineTextItemFactory typographyInlineTextFactory) {
        Intrinsics.checkNotNullParameter(typographyFactory, "typographyFactory");
        Intrinsics.checkNotNullParameter(typographyInlineLinkFactory, "typographyInlineLinkFactory");
        Intrinsics.checkNotNullParameter(typographyInlineTextFactory, "typographyInlineTextFactory");
        this.typographyFactory = typographyFactory;
        this.typographyInlineLinkFactory = typographyInlineLinkFactory;
        this.typographyInlineTextFactory = typographyInlineTextFactory;
    }

    private final AbstractC36062d.TypographyInlineLink createInlineLinkItem(SDUITripsEmbeddedContentLineItem item, EnumC6044a style, int index) {
        TripsTypographyInlineLinkItemFactory tripsTypographyInlineLinkItemFactory = this.typographyInlineLinkFactory;
        List<SDUITripsEmbeddedContentItem> items = item.getItems();
        TripsTypographyInlineTextItemFactory tripsTypographyInlineTextItemFactory = this.typographyInlineTextFactory;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(items, 10));
        Iterator<T> it = items.iterator();
        while (it.hasNext()) {
            arrayList.add(tripsTypographyInlineTextItemFactory.create((SDUITripsEmbeddedContentItem) it.next()));
        }
        return tripsTypographyInlineLinkItemFactory.create(arrayList, style, Integer.valueOf(index + 1), null);
    }

    private final List<AbstractC36062d<?>> createList(List<SDUITripsEmbeddedContentLineItem> items, EnumC6044a textStyle) {
        List<SDUITripsEmbeddedContentLineItem> list = items;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        int i14 = 0;
        for (Object obj : list) {
            int i15 = i14 + 1;
            if (i14 < 0) {
                C41063f.m123537x();
            }
            arrayList.add(createInlineLinkItem((SDUITripsEmbeddedContentLineItem) obj, textStyle, i14));
            i14 = i15;
        }
        return arrayList;
    }

    @Override // com.expedia.bookings.sdui.factory.TripsEmbeddedContentListFactory
    @NotNull
    public List<AbstractC36062d<?>> create(@NotNull SDUITripsContent.TripsEmbeddedContentList item) {
        List<AbstractC36062d<?>> listCreateList;
        Intrinsics.checkNotNullParameter(item, "item");
        ArrayList arrayList = new ArrayList();
        String primary = item.getPrimary();
        if (primary != null) {
            arrayList.add(EGCTypographyItemFactory.DefaultImpls.create$default(this.typographyFactory, primary, EnumC6044a.f31673h, null, null, null, null, null, 124, null));
        }
        List<String> secondaries = item.getSecondaries();
        ArrayList arrayList2 = new ArrayList(C41064g.m123540y(secondaries, 10));
        Iterator<T> it = secondaries.iterator();
        while (it.hasNext()) {
            arrayList2.add(EGCTypographyItemFactory.DefaultImpls.create$default(this.typographyFactory, (String) it.next(), EnumC6044a.f31680o, null, null, null, null, null, 124, null));
        }
        C41068k.m123544E(arrayList, arrayList2);
        List<SDUITripsEmbeddedContentLineItem> items = item.getItems();
        if (items != null) {
            int i14 = WhenMappings.$EnumSwitchMapping$0[item.getTheme().ordinal()];
            if (i14 == 1) {
                listCreateList = createList(items, EnumC6044a.f31661B);
            } else if (i14 == 2) {
                listCreateList = createList(items, EnumC6044a.f31663D);
            } else if (i14 == 3) {
                listCreateList = createList(items, EnumC6044a.f31691z);
            } else {
                if (i14 != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                listCreateList = createList(items, EnumC6044a.f31688w);
            }
            C41068k.m123544E(arrayList, listCreateList);
        }
        return arrayList;
    }
}
