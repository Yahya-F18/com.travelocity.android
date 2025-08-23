package uk1;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.clickstream.schema_v5.Event;
import com.p063eg.clickstream.serde.Key;
import gr0.AffiliateCreatorAddPropertyDescriptionNextSelected;
import gr0.Event;
import hr0.AffiliateCreatorAddPropertyDescriptionPresented;
import hr0.Event;
import ir0.AffiliateCreatorAddToCollectionPresented;
import ir0.Event;
import it0.AffiliateTravelerCollectionShareSelected;
import it0.Event;
import java.util.List;
import jr0.AffiliateCreatorAddToCollectionSelected;
import jr0.Event;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kr0.AffiliateCreatorCollectionDetailPresented;
import kr0.Event;
import kt0.AffiliateTravelerSeeLessSelected;
import kt0.Event;
import lt0.AffiliateTravelerSeeMoreSelected;
import lt0.Event;
import nr0.AffiliateCreatorCollectionMenuEditDetailsSelected;
import nr0.Event;
import or0.AffiliateCreatorCollectionMenuPreviewSelected;
import or0.Event;
import org.jetbrains.annotations.NotNull;
import p378kc.AffiliatesAnalyticEvent;
import pr0.AffiliateCreatorCollectionMenuSelected;
import pr0.Event;
import qr0.AffiliateCreatorCollectionMenuUpdateVisibilitySelected;
import qr0.Event;
import rr0.AffiliateCreatorCollectionShareSelected;
import rr0.Event;
import rt0.AffiliateTravelerShopShareSelected;
import rt0.Event;
import rz2.C66903q;
import sr0.AffiliateCreatorCollectionsListPresented;
import sr0.Event;
import tr0.AffiliateCreatorCreateCollectionSelected;
import tr0.Event;
import tz2.C74592x;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import ur0.AffiliateCreatorGoToCollectionSelected;
import ur0.Event;
import vq0.AffiliateButtonSelected;
import vq0.Event;
import vr0.AffiliateCreatorManageCollectionEntryPointSelected;
import vr0.Event;
import vr0.Experience;
import vs0.AffiliateToolboxAccountSelected;
import vs0.Event;
import wr0.AffiliateCreatorPropertyAddToAnotherCollectionSelected;
import wr0.Event;
import ws0.AffiliateToolboxCloseSelected;
import ws0.Event;
import xr0.AffiliateCreatorPropertyEditDescriptionSelected;
import xr0.Event;
import yr0.AffiliateCreatorPropertyRemoveFromCollectionSelected;
import yr0.Event;
import zr0.AffiliateCreatorSavePropertyToCollectionSucceeded;
import zr0.Event;
import zt0.AffiliateTravelerViewMoreSelected;
import zt0.Event;

/* compiled from: AffiliateCollectionsEvents.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a'\u0010\u0005\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u00022\b\b\u0002\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a%\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000b\u0010\f\u001a!\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"", "pageName", "Luk1/c;", "", "Lkc/o2;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Landroidx/compose/runtime/a;II)Luk1/c;", "Ltz2/v;", "tracker", Key.EVENTS, "", "b", "(Ltz2/v;Ljava/util/List;)V", "eventName", "Lcom/eg/clickstream/schema_v5/Event;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/String;Ljava/lang/String;)Lcom/eg/clickstream/schema_v5/Event;", "affiliate_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: uk1.a */
/* loaded from: classes18.dex */
public final class C75878a {

    /* compiled from: AffiliateCollectionsEvents.kt */
    @Metadata(m122959d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00052\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\r\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\u000e"}, m122960d2 = {"uk1/a$a", "Luk1/c;", "", "Lkc/o2;", Key.EVENTS, "", "b", "(Ljava/util/List;)V", "Ltz2/v;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ltz2/v;", "getTracker", "()Ltz2/v;", "tracker", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: uk1.a$a */
    public static final class a implements InterfaceC75880c<List<? extends AffiliatesAnalyticEvent>> {

        /* renamed from: a, reason: from kotlin metadata */
        public final InterfaceC74590v tracker;

        /* renamed from: b */
        public final /* synthetic */ String f307334b;

        public a(InterfaceC3048a interfaceC3048a, String str) {
            this.f307334b = str;
            this.tracker = C74592x.m234673a((InterfaceC74591w) interfaceC3048a.mo12231e(C66903q.m209722U()));
        }

        @Override // uk1.InterfaceC75880c
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo237696a(List<AffiliatesAnalyticEvent> events) {
            if (events != null) {
                String str = this.f307334b;
                for (AffiliatesAnalyticEvent affiliatesAnalyticEvent : events) {
                    Event eventM237695c = C75878a.m237695c(affiliatesAnalyticEvent.getEventName(), str);
                    if (eventM237695c != null) {
                        this.tracker.track(eventM237695c, affiliatesAnalyticEvent.getPayload());
                    }
                }
            }
        }
    }

    @NotNull
    /* renamed from: a */
    public static final InterfaceC75880c<List<AffiliatesAnalyticEvent>> m237693a(String str, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        interfaceC3048a.mo12271u(1187036395);
        if ((i15 & 1) != 0) {
            str = "Page.Landing.Affiliate";
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(1187036395, i14, -1, "com.eg.shareduicomponents.affiliate.tracking.affiliateCollectionEvents (AffiliateCollectionsEvents.kt:38)");
        }
        a aVar = new a(interfaceC3048a, str);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return aVar;
    }

    /* renamed from: b */
    public static final void m237694b(@NotNull InterfaceC74590v tracker, List<AffiliatesAnalyticEvent> list) {
        Intrinsics.checkNotNullParameter(tracker, "tracker");
        if (list != null) {
            for (AffiliatesAnalyticEvent affiliatesAnalyticEvent : list) {
                Event eventM237695c = m237695c(affiliatesAnalyticEvent.getEventName(), "Page.Landing.Affiliate");
                if (eventM237695c != null) {
                    tracker.track(eventM237695c, affiliatesAnalyticEvent.getPayload());
                }
            }
        }
    }

    /* renamed from: c */
    public static final Event m237695c(String str, @NotNull String pageName) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Event.Companion companion = vr0.Event.INSTANCE;
        if (Intrinsics.m123810e(str, companion.m245826a().m245825a().getEventName())) {
            return AffiliateCreatorManageCollectionEntryPointSelected.INSTANCE.m245823a(companion.m245826a().m245825a(), Experience.INSTANCE.m245828a(pageName).m245827a()).m245822a();
        }
        Event.Companion companion2 = tr0.Event.INSTANCE;
        if (Intrinsics.m123810e(str, companion2.m233456a().m233455a().getEventName())) {
            return AffiliateCreatorCreateCollectionSelected.INSTANCE.m233453a(companion2.m233456a().m233455a(), tr0.Experience.INSTANCE.m233458a(pageName).m233457a()).m233452a();
        }
        Event.Companion companion3 = sr0.Event.INSTANCE;
        if (Intrinsics.m123810e(str, companion3.m217407a().m217406a().getEventName())) {
            return AffiliateCreatorCollectionsListPresented.INSTANCE.m217404a(companion3.m217407a().m217406a(), sr0.Experience.INSTANCE.m217409a(pageName).m217408a()).m217403a();
        }
        Event.Companion companion4 = kr0.Event.INSTANCE;
        if (Intrinsics.m123810e(str, companion4.m131043a().m131042a().getEventName())) {
            return AffiliateCreatorCollectionDetailPresented.INSTANCE.m131040a(companion4.m131043a().m131042a(), kr0.Experience.INSTANCE.m131045a(pageName).m131044a()).m131039a();
        }
        Event.Companion companion5 = pr0.Event.INSTANCE;
        if (Intrinsics.m123810e(str, companion5.m190273a().m190272a().getEventName())) {
            return AffiliateCreatorCollectionMenuSelected.INSTANCE.m190270a(companion5.m190273a().m190272a(), pr0.Experience.INSTANCE.m190275a(pageName).m190274a()).m190269a();
        }
        Event.Companion companion6 = rr0.Event.INSTANCE;
        if (Intrinsics.m123810e(str, companion6.m206872a().m206871a().getEventName())) {
            return AffiliateCreatorCollectionShareSelected.INSTANCE.m206869a(companion6.m206872a().m206871a(), rr0.Experience.INSTANCE.m206874a(pageName).m206873a()).m206868a();
        }
        Event.Companion companion7 = or0.Event.INSTANCE;
        if (Intrinsics.m123810e(str, companion7.m182296a().m182295a().getEventName())) {
            return AffiliateCreatorCollectionMenuPreviewSelected.INSTANCE.m182293a(companion7.m182296a().m182295a(), or0.Experience.INSTANCE.m182298a(pageName).m182297a()).m182292a();
        }
        Event.Companion companion8 = qr0.Event.INSTANCE;
        if (Intrinsics.m123810e(str, companion8.m195945a().m195944a().getEventName())) {
            return AffiliateCreatorCollectionMenuUpdateVisibilitySelected.INSTANCE.m195942a(companion8.m195945a().m195944a(), qr0.Experience.INSTANCE.m195947a(pageName).m195946a()).m195941a();
        }
        Event.Companion companion9 = nr0.Event.INSTANCE;
        if (Intrinsics.m123810e(str, companion9.m174474a().m174473a().getEventName())) {
            return AffiliateCreatorCollectionMenuEditDetailsSelected.INSTANCE.m174471a(companion9.m174474a().m174473a(), nr0.Experience.INSTANCE.m174476a(pageName).m174475a()).m174470a();
        }
        Event.Companion companion10 = xr0.Event.INSTANCE;
        if (Intrinsics.m123810e(str, companion10.m263656a().m263655a().getEventName())) {
            return AffiliateCreatorPropertyEditDescriptionSelected.INSTANCE.m263653a(companion10.m263656a().m263655a(), xr0.Experience.INSTANCE.m263658a(pageName).m263657a()).m263652a();
        }
        Event.Companion companion11 = wr0.Event.INSTANCE;
        if (Intrinsics.m123810e(str, companion11.m255684a().m255683a().getEventName())) {
            return AffiliateCreatorPropertyAddToAnotherCollectionSelected.INSTANCE.m255681a(companion11.m255684a().m255683a(), wr0.Experience.INSTANCE.m255686a(pageName).m255685a()).m255680a();
        }
        Event.Companion companion12 = yr0.Event.INSTANCE;
        if (Intrinsics.m123810e(str, companion12.m270066a().m270065a().getEventName())) {
            return AffiliateCreatorPropertyRemoveFromCollectionSelected.INSTANCE.m270063a(companion12.m270066a().m270065a(), yr0.Experience.INSTANCE.m270068a(pageName).m270067a()).m270062a();
        }
        Event.Companion companion13 = jr0.Event.INSTANCE;
        if (Intrinsics.m123810e(str, companion13.m113585a().m113584a().getEventName())) {
            return AffiliateCreatorAddToCollectionSelected.INSTANCE.m113582a(companion13.m113585a().m113584a(), jr0.Experience.INSTANCE.m113587a(pageName).m113586a()).m113581a();
        }
        Event.Companion companion14 = hr0.Event.INSTANCE;
        if (Intrinsics.m123810e(str, companion14.m97225a().m97224a().getEventName())) {
            return AffiliateCreatorAddPropertyDescriptionPresented.INSTANCE.m97222a(companion14.m97225a().m97224a(), hr0.Experience.INSTANCE.m97227a(pageName).m97226a()).m97221a();
        }
        Event.Companion companion15 = gr0.Event.INSTANCE;
        if (Intrinsics.m123810e(str, companion15.m91306a().m91305a().getEventName())) {
            return AffiliateCreatorAddPropertyDescriptionNextSelected.INSTANCE.m91303a(companion15.m91306a().m91305a(), gr0.Experience.INSTANCE.m91308a(pageName).m91307a()).m91302a();
        }
        Event.Companion companion16 = zr0.Event.INSTANCE;
        if (Intrinsics.m123810e(str, companion16.m278240a().m278239a().getEventName())) {
            return AffiliateCreatorSavePropertyToCollectionSucceeded.INSTANCE.m278237a(companion16.m278240a().m278239a(), zr0.Experience.INSTANCE.m278242a(pageName).m278241a()).m278236a();
        }
        Event.Companion companion17 = ur0.Event.INSTANCE;
        if (Intrinsics.m123810e(str, companion17.m238867a().m238866a().getEventName())) {
            return AffiliateCreatorGoToCollectionSelected.INSTANCE.m238864a(companion17.m238867a().m238866a(), ur0.Experience.INSTANCE.m238869a(pageName).m238868a()).m238863a();
        }
        Event.Companion companion18 = ir0.Event.INSTANCE;
        if (Intrinsics.m123810e(str, companion18.m105821a().m105820a().getEventName())) {
            return new AffiliateCreatorAddToCollectionPresented.a(companion18.m105821a().m105820a(), ir0.Experience.INSTANCE.m105823a(pageName).m105822a()).m105818a();
        }
        Event.Companion companion19 = rt0.Event.INSTANCE;
        if (Intrinsics.m123810e(str, companion19.m207010a().m207009a().getEventName())) {
            return AffiliateTravelerShopShareSelected.INSTANCE.m207007a(companion19.m207010a().m207009a(), rt0.Experience.INSTANCE.m207012a(pageName).m207011a()).m207006a();
        }
        Event.Companion companion20 = it0.Event.INSTANCE;
        if (Intrinsics.m123810e(str, companion20.m106104a().m106103a().getEventName())) {
            return AffiliateTravelerCollectionShareSelected.INSTANCE.m106101a(companion20.m106104a().m106103a(), it0.Experience.INSTANCE.m106106a(pageName).m106105a()).m106100a();
        }
        Event.Companion companion21 = zt0.Event.INSTANCE;
        if (Intrinsics.m123810e(str, companion21.m278422a().m278421a().getEventName())) {
            return AffiliateTravelerViewMoreSelected.INSTANCE.m278419a(companion21.m278422a().m278421a(), zt0.Experience.INSTANCE.m278424a(pageName).m278423a()).m278418a();
        }
        Event.Companion companion22 = lt0.Event.INSTANCE;
        if (Intrinsics.m123810e(str, companion22.m142978a().m142977a().getEventName())) {
            return AffiliateTravelerSeeMoreSelected.INSTANCE.m142975a(companion22.m142978a().m142977a(), lt0.Experience.INSTANCE.m142980a(pageName).m142979a()).m142974a();
        }
        Event.Companion companion23 = kt0.Event.INSTANCE;
        if (Intrinsics.m123810e(str, companion23.m131601a().m131600a().getEventName())) {
            return AffiliateTravelerSeeLessSelected.INSTANCE.m131598a(companion23.m131601a().m131600a(), kt0.Experience.INSTANCE.m131603a(pageName).m131602a()).m131597a();
        }
        Event.Companion companion24 = ws0.Event.INSTANCE;
        if (Intrinsics.m123810e(str, companion24.m255728a().m255727a().getEventName())) {
            return AffiliateToolboxCloseSelected.INSTANCE.m255725a(companion24.m255728a().m255727a(), ws0.Experience.INSTANCE.m255730a(pageName).m255729a()).m255724a();
        }
        Event.Companion companion25 = vs0.Event.INSTANCE;
        if (Intrinsics.m123810e(str, companion25.m245955a().m245954a().getEventName())) {
            return AffiliateToolboxAccountSelected.INSTANCE.m245952a(companion25.m245955a().m245954a(), vs0.Experience.INSTANCE.m245957a(pageName).m245956a()).m245951a();
        }
        Event.Companion companion26 = vq0.Event.INSTANCE;
        if (!Intrinsics.m123810e(str, companion26.m245644a().m245643a().getEventName())) {
            return null;
        }
        return AffiliateButtonSelected.INSTANCE.m245641a(companion26.m245644a().m245643a(), vq0.Experience.INSTANCE.m245646a(pageName).m245645a()).m245640a();
    }
}
