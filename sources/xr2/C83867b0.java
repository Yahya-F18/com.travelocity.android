package xr2;

import android.content.res.Resources;
import androidx.compose.foundation.layout.InterfaceC2039q;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import du3.C23268a;
import ge.EgdsBulletedList;
import ge.EgdsPriceLockup;
import ge.EgdsStandardBadge;
import java.util.Iterator;
import java.util.List;
import js2.AbstractC37958f;
import ke.ClientSideAnalytics;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53434f1;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.C42769r;
import p415lq.ClientActionFragment;
import p415lq.FlightsActionButtonFragment;
import p415lq.FlightsDialogTriggerFragment;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p714wr.FlightsOfferSponsoredUpsell;
import p714wr.FlightsSponsoredFareInformation;
import p714wr.FlightsSponsoredTrackingBeacons;
import p714wr.FlightsSponsoredUpsellImage;
import p714wr.SponsoredEgdsExpandoLinkFragment;
import xv3.InterfaceC84103o0;

/* compiled from: FlightUpsellListing.kt */
@Metadata(m122959d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\u001a]\u0010\f\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00050\u00072\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00050\u0007H\u0007¢\u0006\u0004\b\f\u0010\r\u001a\u0095\u0001\u0010\u001b\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\n2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00050\u00072\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00050\u00072\b\b\u0002\u0010\u001a\u001a\u00020\u0019H\u0007¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u0081\u0001\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\n2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00050\u00072\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00050\u00072\b\b\u0002\u0010\u001a\u001a\u00020\u0019H\u0007¢\u0006\u0004\b\u001d\u0010\u001e\u001a)\u0010\u001f\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u001a\u001a\u00020\u0019H\u0007¢\u0006\u0004\b\u001f\u0010 \u001a\u0087\u0001\u0010+\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020!2\b\u0010$\u001a\u0004\u0018\u00010#2\b\u0010&\u001a\u0004\u0018\u00010%2\b\u0010(\u001a\u0004\u0018\u00010'2\u0006\u0010\u0014\u001a\u00020\n2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020#0)2\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00050\u00072\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00050\u0007H\u0007¢\u0006\u0004\b+\u0010,\u001aE\u0010.\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020!2\b\u0010$\u001a\u0004\u0018\u00010#2\b\u0010&\u001a\u0004\u0018\u00010%2\b\u0010(\u001a\u0004\u0018\u00010-2\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b.\u0010/\u001aU\u00101\u001a\u00020\u0005*\u0002002\u0006\u0010\u0014\u001a\u00020\n2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020#0)2\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00050\u00072\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00050\u0007H\u0007¢\u0006\u0004\b1\u00102\u001aO\u00103\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\n2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020#0)2\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00050\u00072\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\u0004\b3\u00104¨\u00069²\u0006\u000e\u00106\u001a\u0002058\n@\nX\u008a\u008e\u0002²\u0006\u000e\u00107\u001a\u0002058\n@\nX\u008a\u008e\u0002²\u0006\u000e\u00108\u001a\u00020\u00198\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lwr/lb;", "sponsoredUpsell", "Lkotlin/Function0;", "", "flightsPriceSummary", "Lkotlin/Function1;", "Ljs2/f;", "onAction", "Lwr/lb$f;", "onClickUpgrade", "Z", "(Landroidx/compose/ui/Modifier;Lwr/lb;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Lge/r7;", "badge", "Lwr/tj;", "heading", "Lwr/pd;", "flightsSponsoredFareInformation", "sponsoredUpsellAction", "Lwr/vd;", "beacons", "Lke/l;", "uisPrimeViewedAnalytics", "", "isExpanded", "d0", "(Landroidx/compose/ui/Modifier;Lge/r7;Lwr/tj;Lwr/pd;Lwr/lb$f;Lwr/vd;Lke/l;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ZLandroidx/compose/runtime/a;III)V", "K", "(Lge/r7;Lwr/tj;Lwr/pd;Lwr/lb$f;Lwr/vd;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ZLandroidx/compose/runtime/a;II)V", "U", "(Lge/r7;Lwr/tj;ZLandroidx/compose/runtime/a;II)V", "Lwr/xd;", "featuredImage", "", "paragraph", "Lge/j1;", "detailList", "Lwr/pd$d;", "priceLookup", "", "clickBeacons", "F", "(Lwr/xd;Ljava/lang/String;Lge/j1;Lwr/pd$d;Lwr/lb$f;Ljava/util/List;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Lge/r6;", "X", "(Lwr/xd;Ljava/lang/String;Lge/j1;Lge/r6;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "Landroidx/compose/foundation/layout/q;", "A", "(Landroidx/compose/foundation/layout/q;Lwr/lb$f;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "o0", "(Lwr/lb$f;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "", OTUXParamsKeys.OT_UX_HEIGHT, OTUXParamsKeys.OT_UX_WIDTH, "isExpandedState", "sponsored-content_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: xr2.b0 */
/* loaded from: classes2.dex */
public final class C83867b0 {

    /* compiled from: FlightUpsellListing.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xr2.b0$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ SponsoredEgdsExpandoLinkFragment f346027d;

        /* renamed from: e */
        public final /* synthetic */ EgdsStandardBadge f346028e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f346029f;

        public a(SponsoredEgdsExpandoLinkFragment sponsoredEgdsExpandoLinkFragment, EgdsStandardBadge egdsStandardBadge, InterfaceC53449i1<Boolean> interfaceC53449i1) {
            this.f346027d = sponsoredEgdsExpandoLinkFragment;
            this.f346028e = egdsStandardBadge;
            this.f346029f = interfaceC53449i1;
        }

        /* renamed from: a */
        public final void m264092a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(231605268, i14, -1, "com.eg.shareduicomponents.sponsoredcontent.ful.FlightUpsellListingExpando.<anonymous> (FlightUpsellListing.kt:187)");
            }
            SponsoredEgdsExpandoLinkFragment sponsoredEgdsExpandoLinkFragment = this.f346027d;
            if (sponsoredEgdsExpandoLinkFragment != null) {
                C83867b0.m264045U(this.f346028e, sponsoredEgdsExpandoLinkFragment, C83867b0.m264039O(this.f346029f), interfaceC3048a, 0, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m264092a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: FlightUpsellListing.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xr2.b0$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ FlightsSponsoredFareInformation f346030d;

        /* renamed from: e */
        public final /* synthetic */ FlightsOfferSponsoredUpsell.SponsoredUpsellAction f346031e;

        /* renamed from: f */
        public final /* synthetic */ FlightsSponsoredTrackingBeacons f346032f;

        /* renamed from: g */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f346033g;

        /* renamed from: h */
        public final /* synthetic */ Function1<AbstractC37958f, Unit> f346034h;

        /* renamed from: i */
        public final /* synthetic */ Function1<FlightsOfferSponsoredUpsell.SponsoredUpsellAction, Unit> f346035i;

        /* JADX WARN: Multi-variable type inference failed */
        public b(FlightsSponsoredFareInformation flightsSponsoredFareInformation, FlightsOfferSponsoredUpsell.SponsoredUpsellAction sponsoredUpsellAction, FlightsSponsoredTrackingBeacons flightsSponsoredTrackingBeacons, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, Function1<? super AbstractC37958f, Unit> function1, Function1<? super FlightsOfferSponsoredUpsell.SponsoredUpsellAction, Unit> function12) {
            this.f346030d = flightsSponsoredFareInformation;
            this.f346031e = sponsoredUpsellAction;
            this.f346032f = flightsSponsoredTrackingBeacons;
            this.f346033g = function2;
            this.f346034h = function1;
            this.f346035i = function12;
        }

        /* renamed from: a */
        public final void m264093a(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(463273779, i14, -1, "com.eg.shareduicomponents.sponsoredcontent.ful.FlightUpsellListingExpando.<anonymous> (FlightUpsellListing.kt:196)");
            }
            FlightsSponsoredUpsellImage flightsSponsoredUpsellImage = this.f346030d.getMediaSection().getSponsoredFareMediaSection().getFeatureImage().getFlightsSponsoredUpsellImage();
            String description = this.f346030d.getDescription();
            FlightsSponsoredFareInformation.Highlights highlights = this.f346030d.getHighlights();
            EgdsBulletedList egdsBulletedList = highlights != null ? highlights.getEgdsBulletedList() : null;
            FlightsSponsoredFareInformation.PriceLockup priceLockup = this.f346030d.getPriceLockup();
            FlightsOfferSponsoredUpsell.SponsoredUpsellAction sponsoredUpsellAction = this.f346031e;
            FlightsSponsoredTrackingBeacons flightsSponsoredTrackingBeacons = this.f346032f;
            List<String> listM255352a = flightsSponsoredTrackingBeacons != null ? flightsSponsoredTrackingBeacons.m255352a() : null;
            if (listM255352a == null) {
                listM255352a = C41063f.m123527n();
            }
            C83867b0.m264030F(flightsSponsoredUpsellImage, description, egdsBulletedList, priceLockup, sponsoredUpsellAction, listM255352a, this.f346033g, this.f346034h, this.f346035i, interfaceC3048a, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m264093a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: FlightUpsellListing.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.sponsoredcontent.ful.FlightUpsellListingKt$FlightsUpsellListing$3$1", m123675f = "FlightUpsellListing.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: xr2.b0$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f346036d;

        /* renamed from: e */
        public final /* synthetic */ Function1<AbstractC37958f, Unit> f346037e;

        /* renamed from: f */
        public final /* synthetic */ List<String> f346038f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(Function1<? super AbstractC37958f, Unit> function1, List<String> list, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f346037e = function1;
            this.f346038f = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f346037e, this.f346038f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f346036d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f346037e.invoke(new AbstractC37958f.GamBeaconCallback(this.f346038f));
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:108:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0127  */
    /* renamed from: A */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m264025A(@org.jetbrains.annotations.NotNull final androidx.compose.foundation.layout.InterfaceC2039q r23, @org.jetbrains.annotations.NotNull final p714wr.FlightsOfferSponsoredUpsell.SponsoredUpsellAction r24, @org.jetbrains.annotations.NotNull final java.util.List<java.lang.String> r25, kotlin.jvm.functions.Function1<? super js2.AbstractC37958f, kotlin.Unit> r26, kotlin.jvm.functions.Function1<? super p714wr.FlightsOfferSponsoredUpsell.SponsoredUpsellAction, kotlin.Unit> r27, androidx.compose.runtime.InterfaceC3048a r28, final int r29, final int r30) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 477
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: xr2.C83867b0.m264025A(androidx.compose.foundation.layout.q, wr.lb$f, java.util.List, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: B */
    public static final Unit m264026B(AbstractC37958f it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final Unit m264027C(FlightsOfferSponsoredUpsell.SponsoredUpsellAction it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final Unit m264028D(FlightsOfferSponsoredUpsell.SponsoredUpsellAction sponsoredUpsellAction, List list, Function1 function1, Function1 function12) {
        m264080o0(sponsoredUpsellAction, list, function1, function12);
        return Unit.f159932a;
    }

    /* renamed from: E */
    public static final Unit m264029E(InterfaceC2039q interfaceC2039q, FlightsOfferSponsoredUpsell.SponsoredUpsellAction sponsoredUpsellAction, List list, Function1 function1, Function1 function12, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m264025A(interfaceC2039q, sponsoredUpsellAction, list, function1, function12, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0236  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x028e  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0292  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x02c1  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x02da  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x02e0  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0321  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x032e  */
    /* JADX WARN: Removed duplicated region for block: B:168:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0116  */
    /* renamed from: F */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m264030F(@org.jetbrains.annotations.NotNull final p714wr.FlightsSponsoredUpsellImage r27, final java.lang.String r28, final ge.EgdsBulletedList r29, final p714wr.FlightsSponsoredFareInformation.PriceLockup r30, @org.jetbrains.annotations.NotNull final p714wr.FlightsOfferSponsoredUpsell.SponsoredUpsellAction r31, @org.jetbrains.annotations.NotNull final java.util.List<java.lang.String> r32, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r33, kotlin.jvm.functions.Function1<? super js2.AbstractC37958f, kotlin.Unit> r34, kotlin.jvm.functions.Function1<? super p714wr.FlightsOfferSponsoredUpsell.SponsoredUpsellAction, kotlin.Unit> r35, androidx.compose.runtime.InterfaceC3048a r36, final int r37, final int r38) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 837
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: xr2.C83867b0.m264030F(wr.xd, java.lang.String, ge.j1, wr.pd$d, wr.lb$f, java.util.List, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: G */
    public static final Unit m264031G(AbstractC37958f it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: H */
    public static final Unit m264032H(FlightsOfferSponsoredUpsell.SponsoredUpsellAction it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: I */
    public static final Unit m264033I(FlightsOfferSponsoredUpsell.SponsoredUpsellAction sponsoredUpsellAction, List list, Function1 function1, Function1 function12) {
        m264080o0(sponsoredUpsellAction, list, function1, function12);
        return Unit.f159932a;
    }

    /* renamed from: J */
    public static final Unit m264034J(FlightsSponsoredUpsellImage flightsSponsoredUpsellImage, String str, EgdsBulletedList egdsBulletedList, FlightsSponsoredFareInformation.PriceLockup priceLockup, FlightsOfferSponsoredUpsell.SponsoredUpsellAction sponsoredUpsellAction, List list, Function2 function2, Function1 function1, Function1 function12, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m264030F(flightsSponsoredUpsellImage, str, egdsBulletedList, priceLockup, sponsoredUpsellAction, list, function2, function1, function12, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0260  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x02eb  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x030a  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0345  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0354  */
    /* JADX WARN: Removed duplicated region for block: B:167:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x011a  */
    /* renamed from: K */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m264035K(@org.jetbrains.annotations.NotNull final ge.EgdsStandardBadge r38, final p714wr.SponsoredEgdsExpandoLinkFragment r39, @org.jetbrains.annotations.NotNull final p714wr.FlightsSponsoredFareInformation r40, @org.jetbrains.annotations.NotNull final p714wr.FlightsOfferSponsoredUpsell.SponsoredUpsellAction r41, final p714wr.FlightsSponsoredTrackingBeacons r42, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r43, kotlin.jvm.functions.Function1<? super js2.AbstractC37958f, kotlin.Unit> r44, kotlin.jvm.functions.Function1<? super p714wr.FlightsOfferSponsoredUpsell.SponsoredUpsellAction, kotlin.Unit> r45, boolean r46, androidx.compose.runtime.InterfaceC3048a r47, final int r48, final int r49) {
        /*
            Method dump skipped, instructions count: 869
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: xr2.C83867b0.m264035K(ge.r7, wr.tj, wr.pd, wr.lb$f, wr.vd, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: L */
    public static final Unit m264036L(AbstractC37958f it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: M */
    public static final Unit m264037M(FlightsOfferSponsoredUpsell.SponsoredUpsellAction it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: N */
    public static final InterfaceC53449i1 m264038N(boolean z14) {
        return C53513x2.m167685f(Boolean.valueOf(z14), null, 2, null);
    }

    /* renamed from: O */
    public static final boolean m264039O(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: P */
    public static final void m264040P(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: Q */
    public static final InterfaceC53449i1 m264041Q() {
        return C53513x2.m167685f(Boolean.FALSE, null, 2, null);
    }

    /* renamed from: R */
    public static final InterfaceC53449i1 m264042R() {
        return C53513x2.m167685f(Boolean.FALSE, null, 2, null);
    }

    /* renamed from: S */
    public static final Unit m264043S(InterfaceC53449i1 interfaceC53449i1, Function1 function1, ClientSideAnalytics clientSideAnalytics, InterfaceC53449i1 interfaceC53449i12, ClientSideAnalytics clientSideAnalytics2, InterfaceC53449i1 interfaceC53449i13, boolean z14) {
        m264040P(interfaceC53449i13, z14);
        if (z14) {
            if (!((Boolean) interfaceC53449i1.getValue()).booleanValue()) {
                function1.invoke(new AbstractC37958f.AdImpressionCallback(clientSideAnalytics));
                interfaceC53449i1.setValue(Boolean.TRUE);
            }
        } else if (!((Boolean) interfaceC53449i12.getValue()).booleanValue()) {
            function1.invoke(new AbstractC37958f.AdImpressionCallback(clientSideAnalytics2));
            interfaceC53449i12.setValue(Boolean.TRUE);
        }
        return Unit.f159932a;
    }

    /* renamed from: T */
    public static final Unit m264044T(EgdsStandardBadge egdsStandardBadge, SponsoredEgdsExpandoLinkFragment sponsoredEgdsExpandoLinkFragment, FlightsSponsoredFareInformation flightsSponsoredFareInformation, FlightsOfferSponsoredUpsell.SponsoredUpsellAction sponsoredUpsellAction, FlightsSponsoredTrackingBeacons flightsSponsoredTrackingBeacons, Function2 function2, Function1 function1, Function1 function12, boolean z14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m264035K(egdsStandardBadge, sponsoredEgdsExpandoLinkFragment, flightsSponsoredFareInformation, sponsoredUpsellAction, flightsSponsoredTrackingBeacons, function2, function1, function12, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:72:0x00f5, code lost:
    
        r3 = "";
     */
    /* JADX WARN: Removed duplicated region for block: B:100:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:102:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00f7  */
    /* renamed from: U */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m264045U(@org.jetbrains.annotations.NotNull final ge.EgdsStandardBadge r24, @org.jetbrains.annotations.NotNull final p714wr.SponsoredEgdsExpandoLinkFragment r25, boolean r26, androidx.compose.runtime.InterfaceC3048a r27, final int r28, final int r29) {
        /*
            Method dump skipped, instructions count: 522
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: xr2.C83867b0.m264045U(ge.r7, wr.tj, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: V */
    public static final Unit m264046V(String str, InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        C77035t.m241632d0(clearAndSetSemantics, str);
        return Unit.f159932a;
    }

    /* renamed from: W */
    public static final Unit m264047W(EgdsStandardBadge egdsStandardBadge, SponsoredEgdsExpandoLinkFragment sponsoredEgdsExpandoLinkFragment, boolean z14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m264045U(egdsStandardBadge, sponsoredEgdsExpandoLinkFragment, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x032c  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0337  */
    /* JADX WARN: Removed duplicated region for block: B:113:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x027b  */
    /* renamed from: X */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m264048X(@org.jetbrains.annotations.NotNull final p714wr.FlightsSponsoredUpsellImage r28, final java.lang.String r29, final ge.EgdsBulletedList r30, final ge.EgdsPriceLockup r31, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r32, androidx.compose.runtime.InterfaceC3048a r33, final int r34, final int r35) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 840
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: xr2.C83867b0.m264048X(wr.xd, java.lang.String, ge.j1, ge.r6, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: Y */
    public static final Unit m264049Y(FlightsSponsoredUpsellImage flightsSponsoredUpsellImage, String str, EgdsBulletedList egdsBulletedList, EgdsPriceLockup egdsPriceLockup, Function2 function2, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m264048X(flightsSponsoredUpsellImage, str, egdsBulletedList, egdsPriceLockup, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:111:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0152  */
    /* renamed from: Z */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m264050Z(androidx.compose.p019ui.Modifier r22, @org.jetbrains.annotations.NotNull final p714wr.FlightsOfferSponsoredUpsell r23, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r24, kotlin.jvm.functions.Function1<? super js2.AbstractC37958f, kotlin.Unit> r25, kotlin.jvm.functions.Function1<? super p714wr.FlightsOfferSponsoredUpsell.SponsoredUpsellAction, kotlin.Unit> r26, androidx.compose.runtime.InterfaceC3048a r27, final int r28, final int r29) {
        /*
            Method dump skipped, instructions count: 461
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: xr2.C83867b0.m264050Z(androidx.compose.ui.Modifier, wr.lb, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: a0 */
    public static final Unit m264052a0(AbstractC37958f it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: b0 */
    public static final Unit m264054b0(FlightsOfferSponsoredUpsell.SponsoredUpsellAction it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: c0 */
    public static final Unit m264056c0(Modifier modifier, FlightsOfferSponsoredUpsell flightsOfferSponsoredUpsell, Function2 function2, Function1 function1, Function1 function12, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m264050Z(modifier, flightsOfferSponsoredUpsell, function2, function1, function12, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0276  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0278  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x02dd  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x02e9  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x02ed  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x031c  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0368  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x037a  */
    /* JADX WARN: Removed duplicated region for block: B:186:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0121  */
    /* renamed from: d0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m264058d0(androidx.compose.p019ui.Modifier r30, @org.jetbrains.annotations.NotNull final ge.EgdsStandardBadge r31, final p714wr.SponsoredEgdsExpandoLinkFragment r32, @org.jetbrains.annotations.NotNull final p714wr.FlightsSponsoredFareInformation r33, @org.jetbrains.annotations.NotNull final p714wr.FlightsOfferSponsoredUpsell.SponsoredUpsellAction r34, final p714wr.FlightsSponsoredTrackingBeacons r35, final ke.ClientSideAnalytics r36, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r37, kotlin.jvm.functions.Function1<? super js2.AbstractC37958f, kotlin.Unit> r38, kotlin.jvm.functions.Function1<? super p714wr.FlightsOfferSponsoredUpsell.SponsoredUpsellAction, kotlin.Unit> r39, boolean r40, androidx.compose.runtime.InterfaceC3048a r41, final int r42, final int r43, final int r44) {
        /*
            Method dump skipped, instructions count: 913
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: xr2.C83867b0.m264058d0(androidx.compose.ui.Modifier, ge.r7, wr.tj, wr.pd, wr.lb$f, wr.vd, ke.l, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, boolean, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: e0 */
    public static final int m264060e0(InterfaceC53434f1 interfaceC53434f1) {
        return interfaceC53434f1.getIntValue();
    }

    /* renamed from: f0 */
    public static final void m264062f0(InterfaceC53434f1 interfaceC53434f1, int i14) {
        interfaceC53434f1.setIntValue(i14);
    }

    /* renamed from: g0 */
    public static final int m264064g0(InterfaceC53434f1 interfaceC53434f1) {
        return interfaceC53434f1.getIntValue();
    }

    /* renamed from: h0 */
    public static final void m264066h0(InterfaceC53434f1 interfaceC53434f1, int i14) {
        interfaceC53434f1.setIntValue(i14);
    }

    /* renamed from: i0 */
    public static final Unit m264068i0(InterfaceC53434f1 interfaceC53434f1, InterfaceC53434f1 interfaceC53434f12, InterfaceC3348w layoutCoordinates) {
        Intrinsics.checkNotNullParameter(layoutCoordinates, "layoutCoordinates");
        m264062f0(interfaceC53434f1, C42769r.m134845f(layoutCoordinates.mo14052b()));
        m264066h0(interfaceC53434f12, C42769r.m134846g(layoutCoordinates.mo14052b()));
        return Unit.f159932a;
    }

    /* renamed from: j0 */
    public static final Unit m264070j0(FlightsSponsoredTrackingBeacons flightsSponsoredTrackingBeacons, Function1 function1, ClientSideAnalytics clientSideAnalytics) {
        List<String> listM255354c;
        if (flightsSponsoredTrackingBeacons != null && (listM255354c = flightsSponsoredTrackingBeacons.m255354c()) != null) {
            function1.invoke(new AbstractC37958f.GamBeaconCallback(listM255354c));
        }
        function1.invoke(new AbstractC37958f.AdImpressionCallback(clientSideAnalytics));
        return Unit.f159932a;
    }

    /* renamed from: k0 */
    public static final Unit m264072k0(Modifier modifier, EgdsStandardBadge egdsStandardBadge, SponsoredEgdsExpandoLinkFragment sponsoredEgdsExpandoLinkFragment, FlightsSponsoredFareInformation flightsSponsoredFareInformation, FlightsOfferSponsoredUpsell.SponsoredUpsellAction sponsoredUpsellAction, FlightsSponsoredTrackingBeacons flightsSponsoredTrackingBeacons, ClientSideAnalytics clientSideAnalytics, Function2 function2, Function1 function1, Function1 function12, boolean z14, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m264058d0(modifier, egdsStandardBadge, sponsoredEgdsExpandoLinkFragment, flightsSponsoredFareInformation, sponsoredUpsellAction, flightsSponsoredTrackingBeacons, clientSideAnalytics, function2, function1, function12, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), i16);
        return Unit.f159932a;
    }

    /* renamed from: l0 */
    public static final Unit m264074l0(AbstractC37958f it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: m0 */
    public static final Unit m264076m0(FlightsOfferSponsoredUpsell.SponsoredUpsellAction it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: o0 */
    public static final void m264080o0(@NotNull FlightsOfferSponsoredUpsell.SponsoredUpsellAction sponsoredUpsellAction, @NotNull List<String> clickBeacons, @NotNull Function1<? super AbstractC37958f, Unit> onAction, @NotNull Function1<? super FlightsOfferSponsoredUpsell.SponsoredUpsellAction, Unit> onClickUpgrade) {
        String dynamicDialogId;
        FlightsActionButtonFragment flightsActionButtonFragment;
        FlightsActionButtonFragment.ClientAction clientAction;
        ClientActionFragment clientActionFragment;
        Intrinsics.checkNotNullParameter(sponsoredUpsellAction, "sponsoredUpsellAction");
        Intrinsics.checkNotNullParameter(clickBeacons, "clickBeacons");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        Intrinsics.checkNotNullParameter(onClickUpgrade, "onClickUpgrade");
        FlightsDialogTriggerFragment flightsDialogTriggerFragment = sponsoredUpsellAction.getFlightsDialogTriggerFragment();
        List<ClientActionFragment.AnalyticsList> listM140951b = null;
        FlightsDialogTriggerFragment.Trigger trigger = flightsDialogTriggerFragment != null ? flightsDialogTriggerFragment.getTrigger() : null;
        if (trigger != null && (flightsActionButtonFragment = trigger.getFlightsActionButtonFragment()) != null && (clientAction = flightsActionButtonFragment.getClientAction()) != null && (clientActionFragment = clientAction.getClientActionFragment()) != null) {
            listM140951b = clientActionFragment.m140951b();
        }
        FlightsDialogTriggerFragment flightsDialogTriggerFragment2 = sponsoredUpsellAction.getFlightsDialogTriggerFragment();
        if (flightsDialogTriggerFragment2 != null && (dynamicDialogId = flightsDialogTriggerFragment2.getDynamicDialogId()) != null && dynamicDialogId.length() > 0 && listM140951b != null) {
            Iterator<T> it = listM140951b.iterator();
            while (it.hasNext()) {
                onAction.invoke(new AbstractC37958f.AdImpressionCallback(((ClientActionFragment.AnalyticsList) it.next()).getClientSideAnalytics()));
            }
        }
        onAction.invoke(new AbstractC37958f.GamBeaconCallback(clickBeacons));
        onClickUpgrade.invoke(sponsoredUpsellAction);
    }
}
