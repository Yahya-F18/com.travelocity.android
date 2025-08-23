package d92;

import b92.InsurtechRadioOption;
import b92.InsurtechRadioOptionElement;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.gson.AbstractC19433k;
import com.google.gson.C19427e;
import com.google.gson.C19435m;
import com.google.gson.JsonSyntaxException;
import com.p063eg.clickstream.serde.Key;
import e92.InsuranceTrackingData;
import ge.EgdsRadioGroup;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p390ku.InsurtechActionFragment;
import p390ku.InsurtechElement;
import p390ku.InsurtechRadioGroup;
import p390ku.InsurtechRadioGroupWrapper;
import p390ku.InsurtechSection;
import p390ku.InsurtechUpdateOfferAction;
import p518pu.InsuranceQuery;
import ru.InsurtechMessagingCard;

/* compiled from: InsurtechVMUtils.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\r\u001a9\u0010\b\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\b\u0010\t\u001a)\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a\u001b\u0010\u000f\u001a\u0004\u0018\u00010\u00002\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a5\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0012\u0010\u0013\u001a=\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001c0\u001a2\u0006\u0010\u0014\u001a\u00020\n2\u0018\b\u0002\u0010\u0019\u001a\u0012\u0012\b\u0012\u00060\u0016j\u0002`\u0017\u0012\u0004\u0012\u00020\u00180\u0015H\u0000¢\u0006\u0004\b\u001d\u0010\u001e\u001aR\u0010 \u001a\u00020\u00182\u0006\u0010\u0014\u001a\u00020\n2\u001e\u0010\u001f\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001c0\u001a\u0012\u0004\u0012\u00020\u00180\u00152\u0018\b\u0002\u0010\u0019\u001a\u0012\u0012\b\u0012\u00060\u0016j\u0002`\u0017\u0012\u0004\u0012\u00020\u00180\u0015H\u0080@¢\u0006\u0004\b \u0010!\u001a!\u0010$\u001a\u00020\u001c2\u0006\u0010\"\u001a\u00020\u001b2\b\u0010#\u001a\u0004\u0018\u00010\u001bH\u0000¢\u0006\u0004\b$\u0010%\u001a\u0017\u0010'\u001a\u00020\u00022\u0006\u0010&\u001a\u00020\u001bH\u0000¢\u0006\u0004\b'\u0010(¨\u0006)"}, m122960d2 = {"Lku/e6;", "insurtechRadioGroupWrapper", "", "isInsuranceTaken", "isCompactModuleEnable", "isRightCTAEnabled", "isBigBatchEnabled", "", "d", "(Lku/e6;ZZZZ)I", "Lpu/a$f;", "result", "Lb92/e;", "e", "(Lpu/a$f;ZZ)Lb92/e;", PhoneLaunchActivity.TAG, "(Lpu/a$f;)Lku/e6;", "Lb92/d;", "g", "(Lku/e6;ZZZ)Lb92/d;", "data", "Lkotlin/Function1;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "", "onError", "", "", "Le92/b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lpu/a$f;Lkotlin/jvm/functions/Function1;)Ljava/util/Map;", "onSuccess", "b", "(Lpu/a$f;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "eventName", "payloadString", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/String;Ljava/lang/String;)Le92/b;", "value", "h", "(Ljava/lang/String;)Z", "insurtech_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: d92.b */
/* loaded from: classes19.dex */
public final class C21383b {
    @NotNull
    /* renamed from: a */
    public static final Map<String, InsuranceTrackingData> m62767a(@NotNull InsuranceQuery.Data data, @NotNull Function1<? super Exception, Unit> onError) {
        InsurtechMessagingCard insurtechMessagingCard;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(onError, "onError");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        List<InsuranceQuery.EgClickstreamAnalytic> listM190521f = data.getShopInsurtechOffers().m190521f();
        InsuranceQuery.ResidencyCard residencyCard = data.getShopInsurtechOffers().getResidencyCard();
        List<InsurtechMessagingCard.EgClickstreamAnalyticsDatum> listM207055b = (residencyCard == null || (insurtechMessagingCard = residencyCard.getInsurtechMessagingCard()) == null) ? null : insurtechMessagingCard.m207055b();
        if (listM190521f != null) {
            for (InsuranceQuery.EgClickstreamAnalytic egClickstreamAnalytic : listM190521f) {
                String eventName = egClickstreamAnalytic.getInsurtechClickstreamAnalyticsData().getEventName();
                String payload = egClickstreamAnalytic.getInsurtechClickstreamAnalyticsData().getPayload();
                if (eventName != null) {
                    try {
                        linkedHashMap.put(eventName, m62769c(eventName, payload));
                    } catch (Exception e14) {
                        onError.invoke(e14);
                    }
                }
            }
        }
        if (listM207055b != null) {
            for (InsurtechMessagingCard.EgClickstreamAnalyticsDatum egClickstreamAnalyticsDatum : listM207055b) {
                String eventName2 = egClickstreamAnalyticsDatum.getInsurtechClickstreamAnalyticsData().getEventName();
                String payload2 = egClickstreamAnalyticsDatum.getInsurtechClickstreamAnalyticsData().getPayload();
                if (eventName2 != null) {
                    try {
                        linkedHashMap.put(eventName2, m62769c(eventName2, payload2));
                    } catch (Exception e15) {
                        onError.invoke(e15);
                    }
                }
            }
        }
        return linkedHashMap;
    }

    /* renamed from: b */
    public static final Object m62768b(@NotNull InsuranceQuery.Data data, @NotNull Function1<? super Map<String, InsuranceTrackingData>, Unit> function1, @NotNull Function1<? super Exception, Unit> function12, @NotNull Continuation<? super Unit> continuation) {
        InsurtechRadioGroupWrapper.Action action;
        InsurtechActionFragment insurtechActionFragment;
        InsurtechUpdateOfferAction insurtechUpdateOfferAction;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        InsurtechRadioGroupWrapper insurtechRadioGroupWrapperM62772f = m62772f(data);
        List<InsurtechUpdateOfferAction.EgClickStreamAnalytic> listM132253b = (insurtechRadioGroupWrapperM62772f == null || (action = insurtechRadioGroupWrapperM62772f.getAction()) == null || (insurtechActionFragment = action.getInsurtechActionFragment()) == null || (insurtechUpdateOfferAction = insurtechActionFragment.getInsurtechUpdateOfferAction()) == null) ? null : insurtechUpdateOfferAction.m132253b();
        if (listM132253b != null) {
            for (InsurtechUpdateOfferAction.EgClickStreamAnalytic egClickStreamAnalytic : listM132253b) {
                String eventName = egClickStreamAnalytic.getInsurtechClickstreamAnalyticsData().getEventName();
                String payload = egClickStreamAnalytic.getInsurtechClickstreamAnalyticsData().getPayload();
                if (eventName != null) {
                    try {
                        linkedHashMap.put(eventName, m62769c(eventName, payload));
                    } catch (Exception e14) {
                        function12.invoke(e14);
                    }
                }
            }
        }
        function1.invoke(linkedHashMap);
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: c */
    public static final InsuranceTrackingData m62769c(@NotNull String eventName, String str) throws JsonSyntaxException {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Object objM53906l = new C19427e().m53906l(str, C19435m.class);
        Intrinsics.checkNotNullExpressionValue(objM53906l, "fromJson(...)");
        String strMo53949o = null;
        try {
            AbstractC19433k abstractC19433kM53965D = ((C19435m) objM53906l).m53967F(Key.EVENTS).m53967F(eventName).m53967F("event").m53965D("action_reason");
            if (abstractC19433kM53965D != null) {
                strMo53949o = abstractC19433kM53965D.mo53949o();
            }
        } catch (Exception unused) {
        }
        return new InsuranceTrackingData(eventName, strMo53949o, str);
    }

    /* renamed from: d */
    public static final int m62770d(@NotNull InsurtechRadioGroupWrapper insurtechRadioGroupWrapper, boolean z14, boolean z15, boolean z16, boolean z17) {
        Intrinsics.checkNotNullParameter(insurtechRadioGroupWrapper, "insurtechRadioGroupWrapper");
        InsurtechRadioOption insurtechRadioOptionM62773g = m62773g(insurtechRadioGroupWrapper, z15, z16, z17);
        return z14 ? insurtechRadioOptionM62773g.getYesOption().getIndex() : insurtechRadioOptionM62773g.getNoOption().getIndex();
    }

    /* renamed from: e */
    public static final InsurtechRadioOptionElement m62771e(@NotNull InsuranceQuery.Data result, boolean z14, boolean z15) {
        InsurtechRadioGroupWrapper.InsurtechRadioGroup insurtechRadioGroup;
        InsurtechRadioGroup insurtechRadioGroup2;
        InsurtechRadioGroup.RadioGroup radioGroup;
        EgdsRadioGroup egdsRadioGroup;
        Intrinsics.checkNotNullParameter(result, "result");
        InsurtechRadioGroupWrapper insurtechRadioGroupWrapperM62772f = m62772f(result);
        String selected = (insurtechRadioGroupWrapperM62772f == null || (insurtechRadioGroup = insurtechRadioGroupWrapperM62772f.getInsurtechRadioGroup()) == null || (insurtechRadioGroup2 = insurtechRadioGroup.getInsurtechRadioGroup()) == null || (radioGroup = insurtechRadioGroup2.getRadioGroup()) == null || (egdsRadioGroup = radioGroup.getEgdsRadioGroup()) == null) ? null : egdsRadioGroup.getSelected();
        if (insurtechRadioGroupWrapperM62772f != null) {
            InsurtechRadioOption insurtechRadioOptionM62773g = m62773g(insurtechRadioGroupWrapperM62772f, z14, z15, z14);
            if (Intrinsics.m123810e(selected, insurtechRadioOptionM62773g.getNoOption().getValue())) {
                return insurtechRadioOptionM62773g.getNoOption();
            }
            if (Intrinsics.m123810e(selected, insurtechRadioOptionM62773g.getYesOption().getValue())) {
                return insurtechRadioOptionM62773g.getYesOption();
            }
        }
        return null;
    }

    /* renamed from: f */
    public static final InsurtechRadioGroupWrapper m62772f(InsuranceQuery.Data data) {
        InsuranceQuery.ShopInsurtechOffers shopInsurtechOffers;
        List<InsuranceQuery.ContentSection> listM190519d;
        InsuranceQuery.ContentSection contentSection;
        InsurtechSection insurtechSection;
        List<InsurtechSection.Element> listM132307b;
        Object next;
        InsurtechElement insurtechElement;
        if (data != null && (shopInsurtechOffers = data.getShopInsurtechOffers()) != null && (listM190519d = shopInsurtechOffers.m190519d()) != null && (contentSection = (InsuranceQuery.ContentSection) CollectionsKt.firstOrNull(listM190519d)) != null && (insurtechSection = contentSection.getInsurtechSection()) != null && (listM132307b = insurtechSection.m132307b()) != null) {
            Iterator<T> it = listM132307b.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (((InsurtechSection.Element) next).getInsurtechElement().getInsurtechRadioGroupWrapper() != null) {
                    break;
                }
            }
            InsurtechSection.Element element = (InsurtechSection.Element) next;
            if (element != null && (insurtechElement = element.getInsurtechElement()) != null) {
                return insurtechElement.getInsurtechRadioGroupWrapper();
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00c0 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00c2 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    @org.jetbrains.annotations.NotNull
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final b92.InsurtechRadioOption m62773g(@org.jetbrains.annotations.NotNull p390ku.InsurtechRadioGroupWrapper r10, boolean r11, boolean r12, boolean r13) {
        /*
            java.lang.String r0 = "insurtechRadioGroupWrapper"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            ku.e6$c r10 = r10.getInsurtechRadioGroup()
            ku.a6 r10 = r10.getInsurtechRadioGroup()
            java.util.List r10 = r10.m131693a()
            java.lang.Iterable r10 = (java.lang.Iterable) r10
            java.util.Iterator r10 = r10.iterator()
            r0 = -1
            java.lang.String r1 = ""
            r2 = 0
            r3 = r0
            r4 = r3
            r5 = r1
            r6 = r5
        L1f:
            boolean r7 = r10.hasNext()
            if (r7 == 0) goto Lc5
            java.lang.Object r7 = r10.next()
            int r8 = r2 + 1
            if (r2 >= 0) goto L30
            kotlin.collections.C41063f.m123537x()
        L30:
            ku.a6$a r7 = (p390ku.InsurtechRadioGroup.Option) r7
            r9 = 0
            if (r12 == 0) goto L55
            if (r2 != 0) goto L55
            ku.y5 r7 = r7.getInsurtechRadioButton()
            ku.p8 r7 = r7.getInsurtechShoppingRadioButton()
            if (r7 == 0) goto L51
            ku.p8$d r7 = r7.getItem()
            if (r7 == 0) goto L51
            ge.t6 r7 = r7.getEgdsRadioButton()
            if (r7 == 0) goto L51
            java.lang.String r9 = r7.getValue()
        L51:
            if (r9 != 0) goto Lb3
        L53:
            r9 = r1
            goto Lb3
        L55:
            if (r12 == 0) goto L74
            ku.y5 r7 = r7.getInsurtechRadioButton()
            ku.d5 r7 = r7.getInsurtechPriceRadioButton()
            if (r7 == 0) goto L71
            ku.d5$b r7 = r7.getItem()
            if (r7 == 0) goto L71
            ge.t6 r7 = r7.getEgdsRadioButton()
            if (r7 == 0) goto L71
            java.lang.String r9 = r7.getValue()
        L71:
            if (r9 != 0) goto Lb3
            goto L53
        L74:
            if (r11 != 0) goto L96
            if (r13 == 0) goto L79
            goto L96
        L79:
            ku.y5 r7 = r7.getInsurtechRadioButton()
            ku.d5 r7 = r7.getInsurtechPriceRadioButton()
            if (r7 == 0) goto L93
            ku.d5$b r7 = r7.getItem()
            if (r7 == 0) goto L93
            ge.t6 r7 = r7.getEgdsRadioButton()
            if (r7 == 0) goto L93
            java.lang.String r9 = r7.getValue()
        L93:
            if (r9 != 0) goto Lb3
            goto L53
        L96:
            ku.y5 r7 = r7.getInsurtechRadioButton()
            ku.p8 r7 = r7.getInsurtechShoppingRadioButton()
            if (r7 == 0) goto Lb0
            ku.p8$d r7 = r7.getItem()
            if (r7 == 0) goto Lb0
            ge.t6 r7 = r7.getEgdsRadioButton()
            if (r7 == 0) goto Lb0
            java.lang.String r9 = r7.getValue()
        Lb0:
            if (r9 != 0) goto Lb3
            goto L53
        Lb3:
            boolean r7 = m62774h(r9)
            if (r7 == 0) goto Lbc
            r3 = r2
            r5 = r9
            goto Lbe
        Lbc:
            r4 = r2
            r6 = r9
        Lbe:
            if (r3 == r0) goto Lc2
            if (r4 != r0) goto Lc5
        Lc2:
            r2 = r8
            goto L1f
        Lc5:
            b92.d r10 = new b92.d
            b92.e r11 = new b92.e
            r11.<init>(r3, r5)
            b92.e r12 = new b92.e
            r12.<init>(r4, r6)
            r10.<init>(r11, r12)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: d92.C21383b.m62773g(ku.e6, boolean, boolean, boolean):b92.d");
    }

    /* renamed from: h */
    public static final boolean m62774h(@NotNull String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        return !Intrinsics.m123810e(value, "-1");
    }
}
