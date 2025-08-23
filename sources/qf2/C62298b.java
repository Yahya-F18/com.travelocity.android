package qf2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.gson.AbstractC19433k;
import com.google.gson.C19427e;
import com.google.gson.C19430h;
import com.google.gson.C19435m;
import com.google.gson.JsonSyntaxException;
import com.p063eg.clickstream.serde.Key;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import lw0.AdditionalContext;
import lw0.CheaperDatesCardPresented;
import lw0.Event;
import lw0.Experience;
import lw0.Pricing;
import lw0.ProductListItem;
import lw0.SearchRequest;
import lw0.UserInterface;
import mw0.CheaperDatesCardSelected;
import nw0.CheaperDatesModuleFailed;
import nw0.ErrorListItem;
import org.jetbrains.annotations.NotNull;
import ow0.CheaperDatesModuleInfoSelected;
import pw0.CheaperDatesModulePresented;
import qf2.CheaperDatesEventData;
import qw0.CheaperDatesModuleScrollInitiated;
import tz2.InterfaceC74590v;

/* compiled from: TrackCheaperDates.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a-\u0010\n\u001a\u00020\u0003*\u00020\u00002\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a\u0011\u0010\f\u001a\u00020\u0003*\u00020\u0000¢\u0006\u0004\b\f\u0010\r\u001a!\u0010\u0011\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u00012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012\u001a!\u0010\u0013\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u00012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0013\u0010\u0012\u001a\u0011\u0010\u0014\u001a\u00020\u0003*\u00020\u0000¢\u0006\u0004\b\u0014\u0010\r\u001a\u001d\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0017\u0010\u0018\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u0017\u0010\u001a\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\u001a\u0010\u0019\u001a!\u0010\u001c\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u001b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001c\u0010\u001d\u001a!\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u001b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001f\u0010 ¨\u0006!"}, m122960d2 = {"Ltz2/v;", "", "count", "", "l", "(Ltz2/v;I)V", "", "", "errors", "payload", "j", "(Ltz2/v;Ljava/util/List;Ljava/lang/String;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ltz2/v;)V", "componentPosition", "Lqf2/a;", "eventData", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ltz2/v;ILqf2/a;)V", "b", "d", "Lnw0/b;", "h", "(Ljava/lang/String;)Ljava/util/List;", "e", "(Ljava/lang/String;)Lqf2/a;", PhoneLaunchActivity.TAG, "analyticsName", "g", "(Ljava/lang/String;Ljava/lang/String;)Lqf2/a;", "Lcom/google/gson/m;", "i", "(Ljava/lang/String;Ljava/lang/String;)Lcom/google/gson/m;", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: qf2.b */
/* loaded from: classes19.dex */
public final class C62298b {
    /* renamed from: a */
    public static final void m194094a(@NotNull InterfaceC74590v interfaceC74590v, int i14, @NotNull CheaperDatesEventData eventData) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(eventData, "eventData");
        Event eventM143313b = Event.INSTANCE.m143315a().m143314c("cheaper_dates_module").m143312a("Card in carousel of cheaper dates module").m143313b();
        Experience experienceM143316a = Experience.INSTANCE.m143317a("Product Details").m143316a();
        AdditionalContext additionalContextM143304a = AdditionalContext.INSTANCE.m143306a().m143305b(new UserInterface(Integer.valueOf(i14))).m143304a();
        SearchRequest searchRequest = new SearchRequest(eventData.getStartDate(), eventData.getEndDate());
        InterfaceC74590v.a.m234668b(interfaceC74590v, CheaperDatesCardPresented.INSTANCE.m143311a(eventM143313b, experienceM143316a).m143307a(additionalContextM143304a).m143310d(searchRequest).m143309c(new ProductListItem[]{new ProductListItem(new Pricing(eventData.getPriceDisplayed(), eventData.getPriceType(), eventData.getPriceTotalCostAmount(), eventData.getPricePercentageDifference(), eventData.getPriceAdjustmentAmount()))}).m143308b(), null, 2, null);
    }

    /* renamed from: b */
    public static final void m194095b(@NotNull InterfaceC74590v interfaceC74590v, int i14, @NotNull CheaperDatesEventData eventData) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(eventData, "eventData");
        mw0.Event eventM167059b = mw0.Event.INSTANCE.m167061a().m167060c("cheaper_dates_module").m167058a("Card in carousel of cheaper dates module").m167059b();
        mw0.Experience experienceM167062a = mw0.Experience.INSTANCE.m167063a("Product Details").m167062a();
        mw0.AdditionalContext additionalContextM167050a = mw0.AdditionalContext.INSTANCE.m167052a().m167051b(new mw0.UserInterface(Integer.valueOf(i14))).m167050a();
        mw0.SearchRequest searchRequest = new mw0.SearchRequest(eventData.getStartDate(), eventData.getEndDate());
        InterfaceC74590v.a.m234668b(interfaceC74590v, CheaperDatesCardSelected.INSTANCE.m167057a(eventM167059b, experienceM167062a).m167053a(additionalContextM167050a).m167056d(searchRequest).m167055c(new mw0.ProductListItem[]{new mw0.ProductListItem(new mw0.Pricing(eventData.getPriceDisplayed(), eventData.getPriceType(), eventData.getPriceTotalCostAmount(), eventData.getPricePercentageDifference(), eventData.getPriceAdjustmentAmount()))}).m167054b(), null, 2, null);
    }

    /* renamed from: c */
    public static final void m194096c(@NotNull InterfaceC74590v interfaceC74590v) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        InterfaceC74590v.a.m234668b(interfaceC74590v, CheaperDatesModuleInfoSelected.INSTANCE.m182713a(ow0.Event.INSTANCE.m182717a().m182716c("cheaper_dates_module").m182714a("Info icon in cheaper dates module").m182715b(), ow0.Experience.INSTANCE.m182719a("Product Details").m182718a()).m182712a(), null, 2, null);
    }

    /* renamed from: d */
    public static final void m194097d(@NotNull InterfaceC74590v interfaceC74590v) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        InterfaceC74590v.a.m234668b(interfaceC74590v, CheaperDatesModuleScrollInitiated.INSTANCE.m196678a(qw0.Event.INSTANCE.m196682a().m196681c("cheaper_dates_module").m196679a("Card in carousel of cheaper dates module").m196680b(), qw0.Experience.INSTANCE.m196684a("Product Details").m196683a()).m196677a(), null, 2, null);
    }

    /* renamed from: e */
    public static final CheaperDatesEventData m194098e(@NotNull String payload) {
        Intrinsics.checkNotNullParameter(payload, "payload");
        return m194100g("cheaper_dates_card.presented", payload);
    }

    /* renamed from: f */
    public static final CheaperDatesEventData m194099f(@NotNull String payload) {
        Intrinsics.checkNotNullParameter(payload, "payload");
        return m194100g("cheaper_dates_card.selected", payload);
    }

    /* renamed from: g */
    public static final CheaperDatesEventData m194100g(String str, String str2) {
        AbstractC19433k abstractC19433k;
        try {
            C19435m c19435mM194102i = m194102i(str, str2);
            if (c19435mM194102i != null) {
                C19435m c19435mM53967F = c19435mM194102i.m53967F("search_request");
                AbstractC19433k abstractC19433kM53965D = c19435mM53967F.m53965D("check_in_date");
                String strMo53949o = abstractC19433kM53965D != null ? abstractC19433kM53965D.mo53949o() : null;
                AbstractC19433k abstractC19433kM53965D2 = c19435mM53967F.m53965D("check_out_date");
                CheaperDatesEventData.a aVarM194093a = CheaperDatesEventData.INSTANCE.m194093a(strMo53949o, abstractC19433kM53965D2 != null ? abstractC19433kM53965D2.mo53949o() : null);
                C19430h c19430hM53966E = c19435mM194102i.m53966E("product_list");
                if (c19430hM53966E != null && (abstractC19433k = (AbstractC19433k) CollectionsKt.m123363w0(c19430hM53966E)) != null) {
                    C19435m c19435mM53967F2 = abstractC19433k.m53956k().m53967F("pricing");
                    AbstractC19433k abstractC19433kM53965D3 = c19435mM53967F2.m53956k().m53965D("price_type");
                    String strMo53949o2 = abstractC19433kM53965D3 != null ? abstractC19433kM53965D3.mo53949o() : null;
                    AbstractC19433k abstractC19433kM53965D4 = c19435mM53967F2.m53956k().m53965D("price_displayed");
                    Number numberMo53948n = abstractC19433kM53965D4 != null ? abstractC19433kM53965D4.mo53948n() : null;
                    AbstractC19433k abstractC19433kM53965D5 = c19435mM53967F2.m53956k().m53965D("price_total_cost_amount");
                    Number numberMo53948n2 = abstractC19433kM53965D5 != null ? abstractC19433kM53965D5.mo53948n() : null;
                    AbstractC19433k abstractC19433kM53965D6 = c19435mM53967F2.m53956k().m53965D("price_percentage_difference");
                    Integer numValueOf = abstractC19433kM53965D6 != null ? Integer.valueOf(abstractC19433kM53965D6.mo53946i()) : null;
                    AbstractC19433k abstractC19433kM53965D7 = c19435mM53967F2.m53956k().m53965D("price_adjusted_amount");
                    aVarM194093a.m194092b(strMo53949o2, numberMo53948n, numberMo53948n2, numValueOf, abstractC19433kM53965D7 != null ? abstractC19433kM53965D7.mo53948n() : null);
                }
                return aVarM194093a.m194091a();
            }
        } catch (Exception unused) {
        }
        return null;
    }

    /* renamed from: h */
    public static final List<ErrorListItem> m194101h(@NotNull String payload) {
        C19430h c19430hM53966E;
        String strMo53949o;
        Intrinsics.checkNotNullParameter(payload, "payload");
        try {
            C19435m c19435mM194102i = m194102i("cheaper_dates_module.failed", payload);
            if (c19435mM194102i != null && (c19430hM53966E = c19435mM194102i.m53966E("error_list")) != null) {
                ArrayList arrayList = new ArrayList();
                Iterator<AbstractC19433k> it = c19430hM53966E.iterator();
                while (it.hasNext()) {
                    AbstractC19433k abstractC19433kM53965D = it.next().m53956k().m53965D("error_name");
                    ErrorListItem errorListItem = (abstractC19433kM53965D == null || (strMo53949o = abstractC19433kM53965D.mo53949o()) == null) ? null : new ErrorListItem(strMo53949o);
                    if (errorListItem != null) {
                        arrayList.add(errorListItem);
                    }
                }
                return arrayList;
            }
        } catch (Exception unused) {
        }
        return null;
    }

    /* renamed from: i */
    public static final C19435m m194102i(String str, String str2) throws JsonSyntaxException {
        Object objM53906l = new C19427e().m53906l(str2, C19435m.class);
        Intrinsics.checkNotNullExpressionValue(objM53906l, "fromJson(...)");
        AbstractC19433k abstractC19433k = (AbstractC19433k) CollectionsKt.m123363w0(((C19435m) objM53906l).m53967F(Key.EVENTS).m53967F(str).m53963B().values());
        if (abstractC19433k instanceof C19435m) {
            return ((C19435m) abstractC19433k).m53967F(Key.EVENT_DATA);
        }
        return null;
    }

    /* renamed from: j */
    public static final void m194103j(@NotNull InterfaceC74590v interfaceC74590v, List<String> list, String str) {
        Collection collectionM194101h;
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        nw0.Event eventM175488b = nw0.Event.INSTANCE.m175490a().m175489c("cheaper_dates_module").m175487a("PDP").m175488b();
        nw0.Experience experienceM175491a = nw0.Experience.INSTANCE.m175492a("Product Details").m175491a();
        if (list != null) {
            List<String> list2 = list;
            collectionM194101h = new ArrayList(C41064g.m123540y(list2, 10));
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                collectionM194101h.add(new ErrorListItem((String) it.next()));
            }
        } else {
            collectionM194101h = str != null ? m194101h(str) : null;
        }
        InterfaceC74590v.a.m234668b(interfaceC74590v, CheaperDatesModuleFailed.INSTANCE.m175486a(eventM175488b, experienceM175491a).m175485b(collectionM194101h != null ? (ErrorListItem[]) collectionM194101h.toArray(new ErrorListItem[0]) : null).m175484a(), null, 2, null);
    }

    /* renamed from: k */
    public static /* synthetic */ void m194104k(InterfaceC74590v interfaceC74590v, List list, String str, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            str = null;
        }
        m194103j(interfaceC74590v, list, str);
    }

    /* renamed from: l */
    public static final void m194105l(@NotNull InterfaceC74590v interfaceC74590v, int i14) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        pw0.Event eventM191193b = pw0.Event.INSTANCE.m191195a().m191194c("cheaper_dates_module").m191192a("Rooms and Rates section on PDP").m191193b();
        pw0.Experience experienceM191196a = pw0.Experience.INSTANCE.m191197a("Product Details").m191196a();
        InterfaceC74590v.a.m234668b(interfaceC74590v, CheaperDatesModulePresented.INSTANCE.m191191a(eventM191193b, experienceM191196a).m191189a(new pw0.AdditionalContext(new pw0.UserInterface(Integer.valueOf(i14)))).m191190b(), null, 2, null);
    }
}
