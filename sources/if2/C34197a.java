package if2;

import aw0.CalendarRatesPresented;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import fe3.EnumC27057c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import pv0.CalendarCheckInSelected;
import pv0.Event;
import pv0.Experience;
import qv0.CalendarCheckOutSelected;
import rv0.CalendarClosed;
import sy.PropertyRatesDateSelectorData;
import tz2.InterfaceC74590v;
import uv0.CalendarFailed;
import vv0.CalendarInitiated;
import wv0.CalendarNewDatesSelected;
import wv0.Pricing;
import wv0.ProductListItem;
import yv0.CalendarOpened;
import zv0.CalendarPresented;

/* compiled from: TrackPropertyRateDateSelector.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a#\u0010\u0007\u001a\u00020\u0001*\u00020\u00002\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\b\u001a\u001d\u0010\u000b\u001a\u00020\u0001*\u00020\u00002\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\f\u001a#\u0010\r\u001a\u00020\u0001*\u00020\u00002\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0004\b\r\u0010\b\u001a#\u0010\u000e\u001a\u00020\u0001*\u00020\u00002\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0004\b\u000e\u0010\b\u001a3\u0010\u0011\u001a\u00020\u0001*\u00020\u00002\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00042\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0013\u0010\u0013\u001a\u00020\t*\u00020\u000fH\u0007¢\u0006\u0004\b\u0013\u0010\u0014\u001a#\u0010\u0015\u001a\u00020\u0001*\u00020\u00002\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0004\b\u0015\u0010\b\u001a#\u0010\u0016\u001a\u00020\u0001*\u00020\u00002\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0004\b\u0016\u0010\b\u001a#\u0010\u0017\u001a\u00020\u0001*\u00020\u00002\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0004\b\u0017\u0010\b¨\u0006\u0018"}, m122960d2 = {"Ltz2/v;", "", "g", "(Ltz2/v;)V", "", "Lsy/fn$a;", "analyticsPayload", "h", "(Ltz2/v;Ljava/util/List;)V", "", "payload", "e", "(Ltz2/v;Ljava/lang/String;)V", "i", "d", "Lfe3/c;", "listOfPriceThemes", "k", "(Ltz2/v;Ljava/util/List;Ljava/util/List;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lfe3/c;)Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "j", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: if2.a */
/* loaded from: classes19.dex */
public final class C34197a {

    /* compiled from: TrackPropertyRateDateSelector.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: if2.a$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f129888a;

        static {
            int[] iArr = new int[EnumC27057c.values().length];
            try {
                iArr[EnumC27057c.f99202d.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC27057c.f99203e.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC27057c.f99204f.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC27057c.f99205g.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f129888a = iArr;
        }
    }

    @NotNull
    /* renamed from: a */
    public static final String m101899a(@NotNull EnumC27057c enumC27057c) {
        Intrinsics.checkNotNullParameter(enumC27057c, "<this>");
        int i14 = a.f129888a[enumC27057c.ordinal()];
        if (i14 == 1) {
            return "default";
        }
        if (i14 == 2) {
            return "low";
        }
        if (i14 == 3) {
            return "high";
        }
        if (i14 == 4) {
            return "neutral";
        }
        throw new NoWhenBranchMatchedException();
    }

    /* renamed from: b */
    public static final void m101900b(@NotNull InterfaceC74590v interfaceC74590v, List<PropertyRatesDateSelectorData.AnalyticsPayload> list) {
        Object next;
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Event eventM191087a = Event.INSTANCE.m191088a().m191087a();
        String payload = null;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it.next();
                    if (Intrinsics.m123810e(((PropertyRatesDateSelectorData.AnalyticsPayload) next).getEventName(), eventM191087a.getEventName())) {
                        break;
                    }
                }
            }
            PropertyRatesDateSelectorData.AnalyticsPayload analyticsPayload = (PropertyRatesDateSelectorData.AnalyticsPayload) next;
            if (analyticsPayload != null) {
                payload = analyticsPayload.getPayload();
            }
        }
        interfaceC74590v.track(CalendarCheckInSelected.INSTANCE.m191085a(eventM191087a, Experience.INSTANCE.m191090a("Product Details").m191089a()).m191084a(), payload);
    }

    /* renamed from: c */
    public static final void m101901c(@NotNull InterfaceC74590v interfaceC74590v, List<PropertyRatesDateSelectorData.AnalyticsPayload> list) {
        Object next;
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        qv0.Event eventM196632a = qv0.Event.INSTANCE.m196633a().m196632a();
        String payload = null;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it.next();
                    if (Intrinsics.m123810e(((PropertyRatesDateSelectorData.AnalyticsPayload) next).getEventName(), eventM196632a.getEventName())) {
                        break;
                    }
                }
            }
            PropertyRatesDateSelectorData.AnalyticsPayload analyticsPayload = (PropertyRatesDateSelectorData.AnalyticsPayload) next;
            if (analyticsPayload != null) {
                payload = analyticsPayload.getPayload();
            }
        }
        interfaceC74590v.track(CalendarCheckOutSelected.INSTANCE.m196630a(eventM196632a, qv0.Experience.INSTANCE.m196635a("Product Details").m196634a()).m196629a(), payload);
    }

    /* renamed from: d */
    public static final void m101902d(@NotNull InterfaceC74590v interfaceC74590v, List<PropertyRatesDateSelectorData.AnalyticsPayload> list) {
        Object next;
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        rv0.Event eventM207274a = rv0.Event.INSTANCE.m207275a().m207274a();
        String payload = null;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it.next();
                    if (Intrinsics.m123810e(((PropertyRatesDateSelectorData.AnalyticsPayload) next).getEventName(), eventM207274a.getEventName())) {
                        break;
                    }
                }
            }
            PropertyRatesDateSelectorData.AnalyticsPayload analyticsPayload = (PropertyRatesDateSelectorData.AnalyticsPayload) next;
            if (analyticsPayload != null) {
                payload = analyticsPayload.getPayload();
            }
        }
        interfaceC74590v.track(CalendarClosed.INSTANCE.m207272a(eventM207274a, rv0.Experience.INSTANCE.m207277a("Product Details").m207276a()).m207271a(), payload);
    }

    /* renamed from: e */
    public static final void m101903e(@NotNull InterfaceC74590v interfaceC74590v, String str) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        interfaceC74590v.track(CalendarFailed.INSTANCE.m239823a(uv0.Event.INSTANCE.m239825a().m239824a(), uv0.Experience.INSTANCE.m239827a("Product Details").m239826a()).m239822a(), str);
    }

    /* renamed from: f */
    public static /* synthetic */ void m101904f(InterfaceC74590v interfaceC74590v, String str, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = null;
        }
        m101903e(interfaceC74590v, str);
    }

    /* renamed from: g */
    public static final void m101905g(@NotNull InterfaceC74590v interfaceC74590v) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        InterfaceC74590v.a.m234668b(interfaceC74590v, CalendarInitiated.INSTANCE.m246284a(vv0.Event.INSTANCE.m246286a().m246285a(), vv0.Experience.INSTANCE.m246288a("Product Details").m246287a()).m246283a(), null, 2, null);
    }

    /* renamed from: h */
    public static final void m101906h(@NotNull InterfaceC74590v interfaceC74590v, List<PropertyRatesDateSelectorData.AnalyticsPayload> list) {
        Object next;
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        yv0.Event eventM270525a = yv0.Event.INSTANCE.m270526a().m270525a();
        String payload = null;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it.next();
                    if (Intrinsics.m123810e(((PropertyRatesDateSelectorData.AnalyticsPayload) next).getEventName(), eventM270525a.getEventName())) {
                        break;
                    }
                }
            }
            PropertyRatesDateSelectorData.AnalyticsPayload analyticsPayload = (PropertyRatesDateSelectorData.AnalyticsPayload) next;
            if (analyticsPayload != null) {
                payload = analyticsPayload.getPayload();
            }
        }
        interfaceC74590v.track(CalendarOpened.INSTANCE.m270523a(eventM270525a, yv0.Experience.INSTANCE.m270528a("Product Details").m270527a()).m270522a(), payload);
    }

    /* renamed from: i */
    public static final void m101907i(@NotNull InterfaceC74590v interfaceC74590v, List<PropertyRatesDateSelectorData.AnalyticsPayload> list) {
        Object next;
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        zv0.Event eventM278516a = zv0.Event.INSTANCE.m278517a().m278516a();
        String payload = null;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it.next();
                    if (Intrinsics.m123810e(((PropertyRatesDateSelectorData.AnalyticsPayload) next).getEventName(), eventM278516a.getEventName())) {
                        break;
                    }
                }
            }
            PropertyRatesDateSelectorData.AnalyticsPayload analyticsPayload = (PropertyRatesDateSelectorData.AnalyticsPayload) next;
            if (analyticsPayload != null) {
                payload = analyticsPayload.getPayload();
            }
        }
        interfaceC74590v.track(CalendarPresented.INSTANCE.m278514a(eventM278516a, zv0.Experience.INSTANCE.m278519a("Product Details").m278518a()).m278513a(), payload);
    }

    /* renamed from: j */
    public static final void m101908j(@NotNull InterfaceC74590v interfaceC74590v, List<PropertyRatesDateSelectorData.AnalyticsPayload> list) {
        Object next;
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        aw0.Event eventM25225a = aw0.Event.INSTANCE.m25226a().m25225a();
        String payload = null;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it.next();
                    if (Intrinsics.m123810e(((PropertyRatesDateSelectorData.AnalyticsPayload) next).getEventName(), eventM25225a.getEventName())) {
                        break;
                    }
                }
            }
            PropertyRatesDateSelectorData.AnalyticsPayload analyticsPayload = (PropertyRatesDateSelectorData.AnalyticsPayload) next;
            if (analyticsPayload != null) {
                payload = analyticsPayload.getPayload();
            }
        }
        interfaceC74590v.track(CalendarRatesPresented.INSTANCE.m25223a(eventM25225a, aw0.Experience.INSTANCE.m25228a("Product Details").m25227a()).m25222a(), payload);
    }

    /* renamed from: k */
    public static final void m101909k(@NotNull InterfaceC74590v interfaceC74590v, @NotNull List<? extends EnumC27057c> listOfPriceThemes, List<PropertyRatesDateSelectorData.AnalyticsPayload> list) {
        Object next;
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(listOfPriceThemes, "listOfPriceThemes");
        wv0.Event eventM256131a = wv0.Event.INSTANCE.m256132a().m256131a();
        String payload = null;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it.next();
                    if (Intrinsics.m123810e(((PropertyRatesDateSelectorData.AnalyticsPayload) next).getEventName(), eventM256131a.getEventName())) {
                        break;
                    }
                }
            }
            PropertyRatesDateSelectorData.AnalyticsPayload analyticsPayload = (PropertyRatesDateSelectorData.AnalyticsPayload) next;
            if (analyticsPayload != null) {
                payload = analyticsPayload.getPayload();
            }
        }
        CalendarNewDatesSelected calendarNewDatesSelectedM256128a = CalendarNewDatesSelected.INSTANCE.m256129a(eventM256131a, wv0.Experience.INSTANCE.m256134a("Product Details").m256133a()).m256128a();
        if (!listOfPriceThemes.isEmpty()) {
            List<? extends EnumC27057c> list2 = listOfPriceThemes;
            ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
            Iterator<T> it4 = list2.iterator();
            while (it4.hasNext()) {
                arrayList.add(new ProductListItem(new Pricing(m101899a((EnumC27057c) it4.next()))));
            }
            calendarNewDatesSelectedM256128a.m256127a((ProductListItem[]) arrayList.toArray(new ProductListItem[0]));
        }
        interfaceC74590v.track(calendarNewDatesSelectedM256128a, payload);
    }
}
