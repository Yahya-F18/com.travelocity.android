package r02;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.clickstream.schema_v5.Event;
import h81.EnumC31535d;
import h81.Pricing;
import i81.EnumC33835d;
import iw0.AdditionalContext;
import iw0.AlgorithmListItem;
import iw0.CategoryListItem;
import iw0.CategoryPresented;
import iw0.Experience;
import iw0.UserInterface;
import jw0.CategorySelected;
import k81.EnumC38865d;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n02.InterfaceC53526a;
import org.jetbrains.annotations.NotNull;
import p295ho.CollectionClickstreamAnalytics;
import p295ho.CollectionClickstreamPayload;
import qz2.C63487b;
import sw0.CollectionGroupSelected;
import sw0.Destination;
import sw0.EnumC70037c;
import sw0.Incentive;
import tw0.CollectionItemPresented;
import tw0.EnumC74295c;
import tw0.ProductListItem;
import uw0.CollectionItemSelected;
import uw0.EnumC76709c;
import vw0.CollectionPresented;
import vw0.EnumC78465c;
import ww0.CollectionViewAllSelected;
import ww0.EnumC80992b;

/* compiled from: CollectionClickstreamAnalyticsToEventMapper.kt */
@Metadata(m122959d1 = {"\u0000´\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 52\u00020\u0001:\u00015B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010!\u001a\u00020 2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b!\u0010\"J\u001f\u0010$\u001a\u00020#2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b$\u0010%J\u001f\u0010'\u001a\u00020&2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b'\u0010(J\u001f\u0010*\u001a\u00020)2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b*\u0010+J\u001f\u0010-\u001a\u00020,2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b-\u0010.J\u001f\u00100\u001a\u00020/2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b0\u00101J!\u00105\u001a\u0004\u0018\u0001042\u0006\u00103\u001a\u0002022\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b5\u00106J\u0019\u0010:\u001a\u0002092\b\u00108\u001a\u0004\u0018\u000107H\u0002¢\u0006\u0004\b:\u0010;J\u0019\u0010=\u001a\u00020<2\b\u00108\u001a\u0004\u0018\u000107H\u0002¢\u0006\u0004\b=\u0010>J\u0019\u0010@\u001a\u00020?2\b\u00108\u001a\u0004\u0018\u000107H\u0002¢\u0006\u0004\b@\u0010A¨\u0006B"}, m122960d2 = {"Lr02/e;", "Lr02/d;", "<init>", "()V", "Lho/a;", "data", "", "pageName", "Lvw0/b;", "k", "(Lho/a;Ljava/lang/String;)Lvw0/b;", "Ltw0/b;", "i", "(Lho/a;Ljava/lang/String;)Ltw0/b;", "Luw0/b;", "j", "(Lho/a;Ljava/lang/String;)Luw0/b;", "Lww0/c;", "l", "(Lho/a;Ljava/lang/String;)Lww0/c;", "Lsw0/b;", "h", "(Lho/a;Ljava/lang/String;)Lsw0/b;", "Ljw0/d;", "g", "(Lho/a;Ljava/lang/String;)Ljw0/d;", "Liw0/d;", PhoneLaunchActivity.TAG, "(Lho/a;Ljava/lang/String;)Liw0/d;", "Lh81/l;", "p", "(Lho/a;Ljava/lang/String;)Lh81/l;", "Li81/l;", "q", "(Lho/a;Ljava/lang/String;)Li81/l;", "Le81/h;", "o", "(Lho/a;Ljava/lang/String;)Le81/h;", "Lk81/j;", "r", "(Lho/a;Ljava/lang/String;)Lk81/j;", "Lhw0/d;", "e", "(Lho/a;Ljava/lang/String;)Lhw0/d;", "Lb81/h;", "n", "(Lho/a;Ljava/lang/String;)Lb81/h;", "Lj21/g;", "m", "(Lho/a;Ljava/lang/String;)Lj21/g;", "Ln02/a;", "clickstreamEvent", "Lcom/eg/clickstream/schema_v5/Event;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ln02/a;Ljava/lang/String;)Lcom/eg/clickstream/schema_v5/Event;", "Lho/e$d;", "pricing", "Lk81/g;", "d", "(Lho/e$d;)Lk81/g;", "Li81/i;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lho/e$d;)Li81/i;", "Lh81/i;", "b", "(Lho/e$d;)Lh81/i;", "discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: r02.e */
/* loaded from: classes19.dex */
public final class C63524e implements InterfaceC63523d {
    @Override // r02.InterfaceC63523d
    /* renamed from: a */
    public Event mo197764a(@NotNull InterfaceC53526a clickstreamEvent, @NotNull String pageName) {
        Intrinsics.checkNotNullParameter(clickstreamEvent, "clickstreamEvent");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        CollectionClickstreamAnalytics clickstreamAnalytics = clickstreamEvent.getClickstreamAnalytics();
        if (clickstreamAnalytics == null) {
            return null;
        }
        if (clickstreamEvent instanceof InterfaceC53526a.d) {
            return m197771h(clickstreamAnalytics, pageName);
        }
        if (clickstreamEvent instanceof InterfaceC53526a.e) {
            return m197772i(clickstreamAnalytics, pageName);
        }
        if (clickstreamEvent instanceof InterfaceC53526a.f) {
            return m197773j(clickstreamAnalytics, pageName);
        }
        if (clickstreamEvent instanceof InterfaceC53526a.g) {
            return m197774k(clickstreamAnalytics, pageName);
        }
        if (clickstreamEvent instanceof InterfaceC53526a.h) {
            return m197775l(clickstreamAnalytics, pageName);
        }
        if (clickstreamEvent instanceof InterfaceC53526a.c) {
            return m197770g(clickstreamAnalytics, pageName);
        }
        if (clickstreamEvent instanceof InterfaceC53526a.k) {
            return m197778o(clickstreamAnalytics, pageName);
        }
        if (clickstreamEvent instanceof InterfaceC53526a.l) {
            return m197779p(clickstreamAnalytics, pageName);
        }
        if (clickstreamEvent instanceof InterfaceC53526a.m) {
            return m197780q(clickstreamAnalytics, pageName);
        }
        if (clickstreamEvent instanceof InterfaceC53526a.n) {
            return m197781r(clickstreamAnalytics, pageName);
        }
        if (clickstreamEvent instanceof InterfaceC53526a.a) {
            return m197768e(clickstreamAnalytics, pageName);
        }
        if (clickstreamEvent instanceof InterfaceC53526a.j) {
            return m197777n(clickstreamAnalytics, pageName);
        }
        if (clickstreamEvent instanceof InterfaceC53526a.b) {
            return m197769f(clickstreamAnalytics, pageName);
        }
        if (clickstreamEvent instanceof InterfaceC53526a.i) {
            return m197776m(clickstreamAnalytics, pageName);
        }
        throw new NoWhenBranchMatchedException();
    }

    /* renamed from: b */
    public final Pricing m197765b(CollectionClickstreamPayload.Pricing pricing) {
        return pricing != null ? new Pricing(Double.valueOf(pricing.getPriceDisplayedDouble()), EnumC31535d.valueOf(pricing.getCurrencyDisplayed()), null, pricing.getPriceType(), null, 20, null) : new Pricing(null, null, null, null, null, 31, null);
    }

    /* renamed from: c */
    public final i81.Pricing m197766c(CollectionClickstreamPayload.Pricing pricing) {
        return pricing != null ? new i81.Pricing(Double.valueOf(pricing.getPriceDisplayedDouble()), EnumC33835d.valueOf(pricing.getCurrencyDisplayed()), null, pricing.getPriceType(), null, 20, null) : new i81.Pricing(null, null, null, null, null, 31, null);
    }

    /* renamed from: d */
    public final k81.Pricing m197767d(CollectionClickstreamPayload.Pricing pricing) {
        return pricing != null ? new k81.Pricing(Double.valueOf(pricing.getPriceDisplayedDouble()), EnumC38865d.valueOf(pricing.getCurrencyDisplayed()), pricing.getPriceType(), null, null, 24, null) : new k81.Pricing(null, null, null, null, null, 31, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x00af  */
    @org.jetbrains.annotations.NotNull
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public hw0.CategoryListPresented m197768e(@org.jetbrains.annotations.NotNull p295ho.CollectionClickstreamAnalytics r12, @org.jetbrains.annotations.NotNull java.lang.String r13) {
        /*
            r11 = this;
            java.lang.String r11 = "data"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r11)
            java.lang.String r11 = "pageName"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r11)
            ho.a$b r11 = r12.getPayload()
            ho.e r11 = r11.getCollectionClickstreamPayload()
            hw0.e r0 = new hw0.e
            ho.a$a r12 = r12.getEvent()
            ke.a r12 = r12.getClickStreamEventFragment()
            java.lang.String r2 = r12.getEventCategory()
            r9 = 253(0xfd, float:3.55E-43)
            r10 = 0
            r1 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            hw0.f r12 = new hw0.f
            r12.<init>(r13)
            hw0.a r13 = new hw0.a
            java.lang.Integer r1 = r11.getComponentPosition()
            if (r1 == 0) goto L3f
            int r1 = r1.intValue()
            goto L40
        L3f:
            r1 = -1
        L40:
            java.lang.String r2 = r11.getComponentName()
            java.lang.String r3 = "N/A"
            if (r2 != 0) goto L49
            r2 = r3
        L49:
            java.lang.String r4 = r11.getComponentId()
            if (r4 != 0) goto L50
            goto L51
        L50:
            r3 = r4
        L51:
            hw0.g r4 = new hw0.g
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r4.<init>(r2, r3, r1)
            hw0.b r1 = new hw0.b
            java.lang.String r2 = "eg-recommendations-service"
            java.lang.String r3 = r11.getGlobalResponseId()
            r1.<init>(r2, r3)
            hw0.b[] r1 = new hw0.AlgorithmListItem[]{r1}
            r13.<init>(r4, r1)
            java.util.List r11 = r11.m96317b()
            r1 = 0
            if (r11 == 0) goto Laf
            java.lang.Iterable r11 = (java.lang.Iterable) r11
            java.util.ArrayList r2 = new java.util.ArrayList
            r3 = 10
            int r3 = kotlin.collections.C41064g.m123540y(r11, r3)
            r2.<init>(r3)
            java.util.Iterator r11 = r11.iterator()
        L84:
            boolean r3 = r11.hasNext()
            if (r3 == 0) goto La5
            java.lang.Object r3 = r11.next()
            ho.e$a r3 = (p295ho.CollectionClickstreamPayload.CategoryList) r3
            hw0.c r4 = new hw0.c
            java.lang.String r5 = r3.getCategoryId()
            java.lang.String r6 = r3.getCategoryPosition()
            java.lang.String r3 = r3.getProductLine()
            r4.<init>(r5, r6, r3)
            r2.add(r4)
            goto L84
        La5:
            hw0.c[] r11 = new hw0.CategoryListItem[r1]
            java.lang.Object[] r11 = r2.toArray(r11)
            hw0.c[] r11 = (hw0.CategoryListItem[]) r11
            if (r11 != 0) goto Lb1
        Laf:
            hw0.c[] r11 = new hw0.CategoryListItem[r1]
        Lb1:
            hw0.d r1 = new hw0.d
            r1.<init>(r0, r12, r13, r11)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: r02.C63524e.m197768e(ho.a, java.lang.String):hw0.d");
    }

    @NotNull
    /* renamed from: f */
    public CategoryPresented m197769f(@NotNull CollectionClickstreamAnalytics data, @NotNull String pageName) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        CollectionClickstreamPayload collectionClickstreamPayload = data.getPayload().getCollectionClickstreamPayload();
        return new CategoryPresented(new iw0.Event(null, data.getEvent().getClickStreamEventFragment().getEventCategory(), null, null, null, null, null, null, 253, null), new Experience(pageName), new AdditionalContext(new UserInterface(collectionClickstreamPayload.getComponentName(), collectionClickstreamPayload.getComponentId(), collectionClickstreamPayload.getComponentPosition()), new AlgorithmListItem[]{new AlgorithmListItem("eg-recommendations-service", collectionClickstreamPayload.getGlobalResponseId())}), new CategoryListItem[]{new CategoryListItem(collectionClickstreamPayload.getCategoryId(), String.valueOf(collectionClickstreamPayload.getComponentPosition()), null, collectionClickstreamPayload.getCollectionType().getRawValue(), 4, null)});
    }

    @NotNull
    /* renamed from: g */
    public CategorySelected m197770g(@NotNull CollectionClickstreamAnalytics data, @NotNull String pageName) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        CollectionClickstreamPayload collectionClickstreamPayload = data.getPayload().getCollectionClickstreamPayload();
        return new CategorySelected(new jw0.Event(null, data.getEvent().getClickStreamEventFragment().getEventCategory(), null, null, null, null, null, null, 253, null), new jw0.Experience(pageName), new jw0.AdditionalContext(new jw0.UserInterface(collectionClickstreamPayload.getComponentName(), collectionClickstreamPayload.getComponentId(), collectionClickstreamPayload.getComponentPosition()), new jw0.AlgorithmListItem[]{new jw0.AlgorithmListItem("eg-recommendations-service", collectionClickstreamPayload.getGlobalResponseId())}), new jw0.CategoryListItem[]{new jw0.CategoryListItem(collectionClickstreamPayload.getCategoryId(), null, String.valueOf(collectionClickstreamPayload.getComponentPosition()), collectionClickstreamPayload.getCollectionType().getRawValue(), 2, null)});
    }

    @NotNull
    /* renamed from: h */
    public CollectionGroupSelected m197771h(@NotNull CollectionClickstreamAnalytics data, @NotNull String pageName) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        CollectionClickstreamPayload collectionClickstreamPayload = data.getPayload().getCollectionClickstreamPayload();
        sw0.Event event = new sw0.Event(null, data.getEvent().getClickStreamEventFragment().getEventCategory(), null, null, null, null, null, null, 253, null);
        String collectionId = collectionClickstreamPayload.getCollectionId();
        EnumC70037c enumC70037c = (EnumC70037c) C63487b.m197654a(collectionClickstreamPayload.getCollectionType(), EnumC70037c.class);
        if (enumC70037c == null) {
            enumC70037c = EnumC70037c.f280401d;
        }
        Incentive incentive = new Incentive(collectionId, enumC70037c, collectionClickstreamPayload.getTrackingId());
        Integer componentPosition = collectionClickstreamPayload.getComponentPosition();
        int iIntValue = componentPosition != null ? componentPosition.intValue() : -1;
        String componentName = collectionClickstreamPayload.getComponentName();
        if (componentName == null) {
            componentName = "N/A";
        }
        String componentId = collectionClickstreamPayload.getComponentId();
        if (componentId == null) {
            componentId = "N/A";
        }
        sw0.AdditionalContext additionalContext = new sw0.AdditionalContext(new sw0.UserInterface(componentName, componentId, iIntValue));
        sw0.Experience experience = new sw0.Experience(pageName, null, 2, null);
        String destinationGeoId = collectionClickstreamPayload.getDestinationGeoId();
        if (destinationGeoId == null) {
            destinationGeoId = "N/A";
        }
        return new CollectionGroupSelected(event, experience, incentive, additionalContext, new Destination(destinationGeoId));
    }

    @NotNull
    /* renamed from: i */
    public CollectionItemPresented m197772i(@NotNull CollectionClickstreamAnalytics data, @NotNull String pageName) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        CollectionClickstreamPayload collectionClickstreamPayload = data.getPayload().getCollectionClickstreamPayload();
        tw0.Event event = new tw0.Event(null, data.getEvent().getClickStreamEventFragment().getEventCategory(), null, null, null, null, null, null, 253, null);
        String collectionId = collectionClickstreamPayload.getCollectionId();
        EnumC74295c enumC74295c = (EnumC74295c) C63487b.m197654a(collectionClickstreamPayload.getCollectionType(), EnumC74295c.class);
        if (enumC74295c == null) {
            enumC74295c = EnumC74295c.f300172d;
        }
        tw0.Incentive incentive = new tw0.Incentive(collectionId, enumC74295c, collectionClickstreamPayload.getTrackingId());
        ProductListItem[] productListItemArr = {new ProductListItem(collectionClickstreamPayload.getProductId())};
        tw0.Destination destination = new tw0.Destination(collectionClickstreamPayload.getDestinationGeoId());
        Integer componentPosition = collectionClickstreamPayload.getComponentPosition();
        return new CollectionItemPresented(event, new tw0.Experience(pageName, null, 2, null), incentive, productListItemArr, destination, new tw0.AdditionalContext(new tw0.UserInterface(componentPosition != null ? componentPosition.intValue() : -1, collectionClickstreamPayload.getComponentName(), collectionClickstreamPayload.getComponentId())));
    }

    @NotNull
    /* renamed from: j */
    public CollectionItemSelected m197773j(@NotNull CollectionClickstreamAnalytics data, @NotNull String pageName) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        CollectionClickstreamPayload collectionClickstreamPayload = data.getPayload().getCollectionClickstreamPayload();
        uw0.Event event = new uw0.Event(null, data.getEvent().getClickStreamEventFragment().getEventCategory(), null, null, null, null, null, null, 253, null);
        String collectionId = collectionClickstreamPayload.getCollectionId();
        EnumC76709c enumC76709c = (EnumC76709c) C63487b.m197654a(collectionClickstreamPayload.getCollectionType(), EnumC76709c.class);
        if (enumC76709c == null) {
            enumC76709c = EnumC76709c.f311185d;
        }
        uw0.Incentive incentive = new uw0.Incentive(collectionId, enumC76709c, collectionClickstreamPayload.getTrackingId());
        uw0.ProductListItem[] productListItemArr = {new uw0.ProductListItem(collectionClickstreamPayload.getProductId())};
        uw0.Destination destination = new uw0.Destination(collectionClickstreamPayload.getDestinationGeoId());
        Integer componentPosition = collectionClickstreamPayload.getComponentPosition();
        return new CollectionItemSelected(event, new uw0.Experience(pageName, null, 2, null), incentive, productListItemArr, destination, new uw0.AdditionalContext(new uw0.UserInterface(componentPosition != null ? componentPosition.intValue() : -1, collectionClickstreamPayload.getComponentName(), collectionClickstreamPayload.getComponentId())));
    }

    @NotNull
    /* renamed from: k */
    public CollectionPresented m197774k(@NotNull CollectionClickstreamAnalytics data, @NotNull String pageName) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        CollectionClickstreamPayload collectionClickstreamPayload = data.getPayload().getCollectionClickstreamPayload();
        vw0.Event event = new vw0.Event(null, data.getEvent().getClickStreamEventFragment().getEventCategory(), null, null, null, null, null, null, 253, null);
        String collectionId = collectionClickstreamPayload.getCollectionId();
        EnumC78465c enumC78465c = (EnumC78465c) C63487b.m197654a(collectionClickstreamPayload.getCollectionType(), EnumC78465c.class);
        if (enumC78465c == null) {
            enumC78465c = EnumC78465c.f321457d;
        }
        return new CollectionPresented(event, new vw0.Experience(pageName, null, 2, null), new vw0.Incentive(collectionId, enumC78465c, collectionClickstreamPayload.getTrackingId()), new vw0.AdditionalContext(new vw0.UserInterface(collectionClickstreamPayload.getComponentPosition(), collectionClickstreamPayload.getComponentName(), collectionClickstreamPayload.getComponentId())));
    }

    @NotNull
    /* renamed from: l */
    public CollectionViewAllSelected m197775l(@NotNull CollectionClickstreamAnalytics data, @NotNull String pageName) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        CollectionClickstreamPayload collectionClickstreamPayload = data.getPayload().getCollectionClickstreamPayload();
        ww0.Event event = new ww0.Event(null, data.getEvent().getClickStreamEventFragment().getEventCategory(), null, null, null, null, null, null, 253, null);
        String collectionId = collectionClickstreamPayload.getCollectionId();
        EnumC80992b enumC80992b = (EnumC80992b) C63487b.m197654a(collectionClickstreamPayload.getCollectionType(), EnumC80992b.class);
        if (enumC80992b == null) {
            enumC80992b = EnumC80992b.f334570d;
        }
        ww0.Incentive incentive = new ww0.Incentive(collectionId, enumC80992b, collectionClickstreamPayload.getTrackingId());
        Integer componentPosition = collectionClickstreamPayload.getComponentPosition();
        return new CollectionViewAllSelected(event, new ww0.Experience(pageName, null, 2, null), new ww0.AdditionalContext(new ww0.UserInterface(collectionClickstreamPayload.getComponentName(), collectionClickstreamPayload.getComponentId(), Integer.valueOf(componentPosition != null ? componentPosition.intValue() : -1))), incentive);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0133  */
    @org.jetbrains.annotations.NotNull
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public j21.ImagePresented m197776m(@org.jetbrains.annotations.NotNull p295ho.CollectionClickstreamAnalytics r20, @org.jetbrains.annotations.NotNull java.lang.String r21) {
        /*
            Method dump skipped, instructions count: 335
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: r02.C63524e.m197776m(ho.a, java.lang.String):j21.g");
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0104  */
    @org.jetbrains.annotations.NotNull
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public b81.ProductListPresented m197777n(@org.jetbrains.annotations.NotNull p295ho.CollectionClickstreamAnalytics r13, @org.jetbrains.annotations.NotNull java.lang.String r14) {
        /*
            Method dump skipped, instructions count: 269
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: r02.C63524e.m197777n(ho.a, java.lang.String):b81.h");
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x010e  */
    @org.jetbrains.annotations.NotNull
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public e81.ProductListViewMoreSelected m197778o(@org.jetbrains.annotations.NotNull p295ho.CollectionClickstreamAnalytics r12, @org.jetbrains.annotations.NotNull java.lang.String r13) {
        /*
            Method dump skipped, instructions count: 279
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: r02.C63524e.m197778o(ho.a, java.lang.String):e81.h");
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01aa  */
    @org.jetbrains.annotations.NotNull
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public h81.ProductPresented m197779p(@org.jetbrains.annotations.NotNull p295ho.CollectionClickstreamAnalytics r23, @org.jetbrains.annotations.NotNull java.lang.String r24) {
        /*
            Method dump skipped, instructions count: 474
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: r02.C63524e.m197779p(ho.a, java.lang.String):h81.l");
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01aa  */
    @org.jetbrains.annotations.NotNull
    /* renamed from: q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public i81.ProductSelected m197780q(@org.jetbrains.annotations.NotNull p295ho.CollectionClickstreamAnalytics r23, @org.jetbrains.annotations.NotNull java.lang.String r24) {
        /*
            Method dump skipped, instructions count: 471
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: r02.C63524e.m197780q(ho.a, java.lang.String):i81.l");
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0135  */
    @org.jetbrains.annotations.NotNull
    /* renamed from: r */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public k81.ProductTripboardToggleSelected m197781r(@org.jetbrains.annotations.NotNull p295ho.CollectionClickstreamAnalytics r23, @org.jetbrains.annotations.NotNull java.lang.String r24) {
        /*
            Method dump skipped, instructions count: 351
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: r02.C63524e.m197781r(ho.a, java.lang.String):k81.j");
    }
}
