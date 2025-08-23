package zb2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.salesforce.marketingcloud.storage.InterfaceC20301b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import kotlin.text.C41405k;
import org.jetbrains.annotations.NotNull;
import p325iv.PropertySearchQuery;
import p556qy.BottomBarQuery;
import sy.PropertyUnitCategorization;
import zb2.CoachMarkTnlFields;

/* compiled from: PricingCoachMarkTnlFields.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0017\u0010\u0006\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00050\u0000¢\u0006\u0004\b\u0006\u0010\u0004\u001a\u0017\u0010\b\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00070\u0000¢\u0006\u0004\b\b\u0010\u0004\u001a#\u0010\f\u001a\u0004\u0018\u00010\n*\b\u0012\u0004\u0012\u00020\t0\u00002\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\r\u001a#\u0010\u000f\u001a\u0004\u0018\u00010\u000e*\b\u0012\u0004\u0012\u00020\t0\u00002\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"", "Liv/b$r0;", "Lzb2/i0;", "g", "(Ljava/util/List;)Lzb2/i0;", "Lsy/np$x0;", PhoneLaunchActivity.TAG, "Lqy/c$p;", "e", "Lzb2/b;", "", Element.JSON_PROPERTY_KEY, "d", "(Ljava/util/List;Ljava/lang/String;)Ljava/lang/String;", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/util/List;Ljava/lang/String;)Ljava/lang/Boolean;", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: zb2.j0 */
/* loaded from: classes19.dex */
public final class C87048j0 {
    /* renamed from: c */
    public static final Boolean m273265c(List<CoachMarkTnlFields> list, String str) {
        Object next;
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (C41405k.m130398A(((CoachMarkTnlFields) next).getKey(), str, true)) {
                break;
            }
        }
        CoachMarkTnlFields coachMarkTnlFields = (CoachMarkTnlFields) next;
        String value = coachMarkTnlFields != null ? coachMarkTnlFields.getValue() : null;
        if (C41405k.m130398A(value, InterfaceC20301b.a.f69438p, true)) {
            return Boolean.TRUE;
        }
        if (C41405k.m130398A(value, "false", true)) {
            return Boolean.FALSE;
        }
        return null;
    }

    /* renamed from: d */
    public static final String m273266d(List<CoachMarkTnlFields> list, String str) {
        Object next;
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (C41405k.m130398A(((CoachMarkTnlFields) next).getKey(), str, true)) {
                break;
            }
        }
        CoachMarkTnlFields coachMarkTnlFields = (CoachMarkTnlFields) next;
        if (coachMarkTnlFields != null) {
            return coachMarkTnlFields.getValue();
        }
        return null;
    }

    @NotNull
    /* renamed from: e */
    public static final PricingCoachMarkTnlFields m273267e(@NotNull List<BottomBarQuery.TnlField> list) {
        List listM123527n;
        Intrinsics.checkNotNullParameter(list, "<this>");
        CoachMarkTnlFields.Companion companion = CoachMarkTnlFields.INSTANCE;
        KClass kClassM123839c = Reflection.m123839c(BottomBarQuery.TnlField.class);
        if (Intrinsics.m123810e(kClassM123839c, Reflection.m123839c(PropertyUnitCategorization.TnlField.class))) {
            List<BottomBarQuery.TnlField> list2 = list;
            listM123527n = new ArrayList(C41064g.m123540y(list2, 10));
            for (Object obj : list2) {
                Intrinsics.m123813h(obj, "null cannot be cast to non-null type com.bex.graphqlmodels.spinner.property.info.fragment.PropertyUnitCategorization.TnlField");
                PropertyUnitCategorization.TnlField tnlField = (PropertyUnitCategorization.TnlField) obj;
                listM123527n.add(new CoachMarkTnlFields(tnlField.getKey(), tnlField.getValue()));
            }
        } else if (Intrinsics.m123810e(kClassM123839c, Reflection.m123839c(PropertySearchQuery.TnlField.class))) {
            List<BottomBarQuery.TnlField> list3 = list;
            listM123527n = new ArrayList(C41064g.m123540y(list3, 10));
            for (Object obj2 : list3) {
                Intrinsics.m123813h(obj2, "null cannot be cast to non-null type com.bex.graphqlmodels.spinner.lodging.PropertySearchQuery.TnlField");
                PropertySearchQuery.OnGraphQLPair onGraphQLPair = ((PropertySearchQuery.TnlField) obj2).getOnGraphQLPair();
                listM123527n.add(new CoachMarkTnlFields(onGraphQLPair.getKey(), onGraphQLPair.getValue()));
            }
        } else if (Intrinsics.m123810e(kClassM123839c, Reflection.m123839c(BottomBarQuery.TnlField.class))) {
            List<BottomBarQuery.TnlField> list4 = list;
            listM123527n = new ArrayList(C41064g.m123540y(list4, 10));
            for (Object obj3 : list4) {
                Intrinsics.m123813h(obj3, "null cannot be cast to non-null type com.bex.graphqlmodels.spinner.property.info.BottomBarQuery.TnlField");
                BottomBarQuery.OnGraphQLPair onGraphQLPair2 = ((BottomBarQuery.TnlField) obj3).getOnGraphQLPair();
                listM123527n.add(new CoachMarkTnlFields(onGraphQLPair2.getKey(), onGraphQLPair2.getValue()));
            }
        } else {
            listM123527n = C41063f.m123527n();
        }
        String strM273266d = m273266d(listM123527n, "USFTC_SLIM_COACHMARK_TEXT");
        String strM273266d2 = m273266d(listM123527n, "USFTC_SLIM_COACHMARK_URL");
        EnumC87044h0 enumC87044h0 = null;
        EnumC87033c enumC87033c = Intrinsics.m123810e(m273265c(listM123527n, "placeCoachmarkAbovePriceSummary"), Boolean.TRUE) ? EnumC87033c.f359818g : null;
        String strM273266d3 = m273266d(listM123527n, "coachmarkTarget");
        if (strM273266d3 != null) {
            Iterator<EnumC87044h0> it = EnumC87044h0.m273258b().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                EnumC87044h0 next = it.next();
                if (C41405k.m130398A(next.name(), strM273266d3, true)) {
                    enumC87044h0 = next;
                    break;
                }
            }
            enumC87044h0 = enumC87044h0;
        }
        return new PricingCoachMarkTnlFields(strM273266d, strM273266d2, enumC87033c, enumC87044h0, m273265c(listM123527n, "disableFeeInclusiveMessaging"), m273266d(listM123527n, "SLIM_BANNER_TEXT_VALUE"));
    }

    @NotNull
    /* renamed from: f */
    public static final PricingCoachMarkTnlFields m273268f(@NotNull List<PropertyUnitCategorization.TnlField> list) {
        List listM123527n;
        Intrinsics.checkNotNullParameter(list, "<this>");
        CoachMarkTnlFields.Companion companion = CoachMarkTnlFields.INSTANCE;
        KClass kClassM123839c = Reflection.m123839c(PropertyUnitCategorization.TnlField.class);
        if (Intrinsics.m123810e(kClassM123839c, Reflection.m123839c(PropertyUnitCategorization.TnlField.class))) {
            List<PropertyUnitCategorization.TnlField> list2 = list;
            listM123527n = new ArrayList(C41064g.m123540y(list2, 10));
            for (Object obj : list2) {
                Intrinsics.m123813h(obj, "null cannot be cast to non-null type com.bex.graphqlmodels.spinner.property.info.fragment.PropertyUnitCategorization.TnlField");
                PropertyUnitCategorization.TnlField tnlField = (PropertyUnitCategorization.TnlField) obj;
                listM123527n.add(new CoachMarkTnlFields(tnlField.getKey(), tnlField.getValue()));
            }
        } else if (Intrinsics.m123810e(kClassM123839c, Reflection.m123839c(PropertySearchQuery.TnlField.class))) {
            List<PropertyUnitCategorization.TnlField> list3 = list;
            listM123527n = new ArrayList(C41064g.m123540y(list3, 10));
            for (Object obj2 : list3) {
                Intrinsics.m123813h(obj2, "null cannot be cast to non-null type com.bex.graphqlmodels.spinner.lodging.PropertySearchQuery.TnlField");
                PropertySearchQuery.OnGraphQLPair onGraphQLPair = ((PropertySearchQuery.TnlField) obj2).getOnGraphQLPair();
                listM123527n.add(new CoachMarkTnlFields(onGraphQLPair.getKey(), onGraphQLPair.getValue()));
            }
        } else if (Intrinsics.m123810e(kClassM123839c, Reflection.m123839c(BottomBarQuery.TnlField.class))) {
            List<PropertyUnitCategorization.TnlField> list4 = list;
            listM123527n = new ArrayList(C41064g.m123540y(list4, 10));
            for (Object obj3 : list4) {
                Intrinsics.m123813h(obj3, "null cannot be cast to non-null type com.bex.graphqlmodels.spinner.property.info.BottomBarQuery.TnlField");
                BottomBarQuery.OnGraphQLPair onGraphQLPair2 = ((BottomBarQuery.TnlField) obj3).getOnGraphQLPair();
                listM123527n.add(new CoachMarkTnlFields(onGraphQLPair2.getKey(), onGraphQLPair2.getValue()));
            }
        } else {
            listM123527n = C41063f.m123527n();
        }
        String strM273266d = m273266d(listM123527n, "USFTC_SLIM_COACHMARK_TEXT");
        String strM273266d2 = m273266d(listM123527n, "USFTC_SLIM_COACHMARK_URL");
        EnumC87044h0 enumC87044h0 = null;
        EnumC87033c enumC87033c = Intrinsics.m123810e(m273265c(listM123527n, "placeCoachmarkAbovePriceSummary"), Boolean.TRUE) ? EnumC87033c.f359818g : null;
        String strM273266d3 = m273266d(listM123527n, "coachmarkTarget");
        if (strM273266d3 != null) {
            Iterator<EnumC87044h0> it = EnumC87044h0.m273258b().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                EnumC87044h0 next = it.next();
                if (C41405k.m130398A(next.name(), strM273266d3, true)) {
                    enumC87044h0 = next;
                    break;
                }
            }
            enumC87044h0 = enumC87044h0;
        }
        return new PricingCoachMarkTnlFields(strM273266d, strM273266d2, enumC87033c, enumC87044h0, m273265c(listM123527n, "disableFeeInclusiveMessaging"), m273266d(listM123527n, "SLIM_BANNER_TEXT_VALUE"));
    }

    @NotNull
    /* renamed from: g */
    public static final PricingCoachMarkTnlFields m273269g(@NotNull List<PropertySearchQuery.TnlField> list) {
        List listM123527n;
        Intrinsics.checkNotNullParameter(list, "<this>");
        CoachMarkTnlFields.Companion companion = CoachMarkTnlFields.INSTANCE;
        KClass kClassM123839c = Reflection.m123839c(PropertySearchQuery.TnlField.class);
        if (Intrinsics.m123810e(kClassM123839c, Reflection.m123839c(PropertyUnitCategorization.TnlField.class))) {
            List<PropertySearchQuery.TnlField> list2 = list;
            listM123527n = new ArrayList(C41064g.m123540y(list2, 10));
            for (Object obj : list2) {
                Intrinsics.m123813h(obj, "null cannot be cast to non-null type com.bex.graphqlmodels.spinner.property.info.fragment.PropertyUnitCategorization.TnlField");
                PropertyUnitCategorization.TnlField tnlField = (PropertyUnitCategorization.TnlField) obj;
                listM123527n.add(new CoachMarkTnlFields(tnlField.getKey(), tnlField.getValue()));
            }
        } else if (Intrinsics.m123810e(kClassM123839c, Reflection.m123839c(PropertySearchQuery.TnlField.class))) {
            List<PropertySearchQuery.TnlField> list3 = list;
            listM123527n = new ArrayList(C41064g.m123540y(list3, 10));
            for (Object obj2 : list3) {
                Intrinsics.m123813h(obj2, "null cannot be cast to non-null type com.bex.graphqlmodels.spinner.lodging.PropertySearchQuery.TnlField");
                PropertySearchQuery.OnGraphQLPair onGraphQLPair = ((PropertySearchQuery.TnlField) obj2).getOnGraphQLPair();
                listM123527n.add(new CoachMarkTnlFields(onGraphQLPair.getKey(), onGraphQLPair.getValue()));
            }
        } else if (Intrinsics.m123810e(kClassM123839c, Reflection.m123839c(BottomBarQuery.TnlField.class))) {
            List<PropertySearchQuery.TnlField> list4 = list;
            listM123527n = new ArrayList(C41064g.m123540y(list4, 10));
            for (Object obj3 : list4) {
                Intrinsics.m123813h(obj3, "null cannot be cast to non-null type com.bex.graphqlmodels.spinner.property.info.BottomBarQuery.TnlField");
                BottomBarQuery.OnGraphQLPair onGraphQLPair2 = ((BottomBarQuery.TnlField) obj3).getOnGraphQLPair();
                listM123527n.add(new CoachMarkTnlFields(onGraphQLPair2.getKey(), onGraphQLPair2.getValue()));
            }
        } else {
            listM123527n = C41063f.m123527n();
        }
        String strM273266d = m273266d(listM123527n, "USFTC_SLIM_COACHMARK_TEXT");
        String strM273266d2 = m273266d(listM123527n, "USFTC_SLIM_COACHMARK_URL");
        EnumC87044h0 enumC87044h0 = null;
        EnumC87033c enumC87033c = Intrinsics.m123810e(m273265c(listM123527n, "placeCoachmarkAbovePriceSummary"), Boolean.TRUE) ? EnumC87033c.f359818g : null;
        String strM273266d3 = m273266d(listM123527n, "coachmarkTarget");
        if (strM273266d3 != null) {
            Iterator<EnumC87044h0> it = EnumC87044h0.m273258b().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                EnumC87044h0 next = it.next();
                if (C41405k.m130398A(next.name(), strM273266d3, true)) {
                    enumC87044h0 = next;
                    break;
                }
            }
            enumC87044h0 = enumC87044h0;
        }
        return new PricingCoachMarkTnlFields(strM273266d, strM273266d2, enumC87033c, enumC87044h0, m273265c(listM123527n, "disableFeeInclusiveMessaging"), m273266d(listM123527n, "SLIM_BANNER_TEXT_VALUE"));
    }
}
