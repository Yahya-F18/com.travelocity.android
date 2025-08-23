package lw2;

import a03.C0083j;
import android.content.res.Resources;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.analytics.appsflyer.AppsFlyerConstants;
import com.expediagroup.egds.components.core.composables.C18409b0;
import com.expediagroup.egds.components.core.composables.C18465v0;
import java.util.List;
import k50.TripsUIClickstreamAnalytics;
import k50.TripsUIEGClickstreamEvent;
import ke.UisPrimeClientSideAnalytics;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import lu2.C45417l;
import md0.ContextInput;
import md0.PropertyNaturalKeyInput;
import md0.vr0;
import md3.AbstractC52073a;
import md3.EnumC52075c;
import no0.Event;
import no0.MoreDetailsPresented;
import org.jetbrains.annotations.NotNull;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p724x1.TextLayoutResult;
import p90.TripsItemEnrichedPrice;
import p90.TripsItemLeadPrice;
import p90.TripsItemStrikethroughPrice;
import p90.TripsItemStrikethroughPriceDialog;
import p90.TripsUIGoToLodgingCheckoutWithInfoButton;
import p90.TripsUIImportantInfoSheet;
import rz2.C66903q;
import st2.C69680f0;
import t50.TripsUIButton;
import t50.TripsUITertiaryButton;
import tc3.AbstractC72106j;
import tc3.EnumC72105i;
import tz2.InterfaceC74589u;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import vj0.InterfaceC77835d;
import zz2.C89027h;

/* compiled from: ItemEnrichedPrice.kt */
@Metadata(m122959d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\u001a)\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a\u001f\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\u000b\u0010\f\u001a\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\rH\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001a;\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0017\u001a\u00020\u00132\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0018\u0010\u0019\u001a9\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u000e\b\u0002\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00060\u001aH\u0007¢\u0006\u0004\b\u001c\u0010\u001d\u001ac\u0010\"\u001a\u00020\u00062\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u001f\u001a\u00020\u001e2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u000e\b\u0002\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00060\u001a2\u000e\b\u0002\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00060\u001a2\u000e\b\u0002\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00060\u001aH\u0007¢\u0006\u0004\b\"\u0010#\u001a'\u0010'\u001a\u00020\u00062\f\u0010&\u001a\b\u0012\u0004\u0012\u00020%0$2\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b'\u0010(\u001aE\u00101\u001a\u00020\u00062\u0006\u0010*\u001a\u00020)2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010,\u001a\u00020+2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010.\u001a\u00020-2\b\b\u0002\u00100\u001a\u00020/H\u0007¢\u0006\u0004\b1\u00102\u001a\u0013\u00105\u001a\u000204*\u000203H\u0002¢\u0006\u0004\b5\u00106\"\u001a\u00109\u001a\u0004\u0018\u00010\u0015*\u00020\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b7\u00108\"\u0018\u0010=\u001a\u00020:*\u00020\u00158BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b;\u0010<\"\u0018\u0010@\u001a\u00020\u0011*\u00020\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b>\u0010?¨\u0006C²\u0006\u000e\u0010A\u001a\u00020\u001e8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u001f\u001a\u00020\u001e8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010B\u001a\u00020\u001e8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lp90/q;", AppsFlyerConstants.PRICE, "Lmd0/u40;", "contextInput", "Landroidx/compose/ui/Modifier;", "modifier", "", "f0", "(Lp90/q;Lmd0/u40;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "Lp90/q0;", "data", "W", "(Lp90/q0;Lmd0/u40;Landroidx/compose/runtime/a;I)V", "Lp90/q$b;", "availability", "c0", "(Lp90/q$b;Landroidx/compose/runtime/a;I)V", "Lp90/x;", "lead", "Lmd3/a;", "leadTextStyle", "Lp90/f0;", "strikethrough", "strikethroughTextStyle", "K", "(Lp90/x;Lmd3/a;Lp90/f0;Lmd3/a;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "Lkotlin/Function0;", "onOverflow", "i0", "(Lp90/x;Lmd3/a;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "", "showDialog", "onClick", "onDismissDialog", "q0", "(Lp90/f0;Lmd3/a;ZLandroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "", "", "secondaries", "n0", "(Ljava/util/List;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "Lt50/p4;", "button", "La03/j;", "viewModel", "Lmd0/t13;", "propertyNaturalKeyInput", "Llw2/i0;", "enrichedPriceViewModel", "F", "(Lt50/p4;Landroidx/compose/ui/Modifier;La03/j;Lmd0/u40;Lmd0/t13;Llw2/i0;Landroidx/compose/runtime/a;II)V", "Lk50/c;", "Lno0/b;", "B0", "(Lk50/c;)Lno0/b;", "A0", "(Lp90/q;)Lp90/f0;", "strikethroughPrice", "Lp90/g0;", "y0", "(Lp90/f0;)Lp90/g0;", "dialog", "z0", "(Lp90/q;)Lp90/x;", "itemLeadPrice", "showInfoSheet", "isLongCurrency", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: lw2.g0 */
/* loaded from: classes2.dex */
public final class C45536g0 {
    /* renamed from: A0 */
    public static final TripsItemStrikethroughPrice m143412A0(TripsItemEnrichedPrice tripsItemEnrichedPrice) {
        TripsItemEnrichedPrice.Strikethrough strikethrough = tripsItemEnrichedPrice.getStrikethrough();
        if (strikethrough != null) {
            return strikethrough.getTripsItemStrikethroughPrice();
        }
        return null;
    }

    /* renamed from: B0 */
    public static final MoreDetailsPresented m143414B0(TripsUIClickstreamAnalytics tripsUIClickstreamAnalytics) {
        TripsUIEGClickstreamEvent tripsUIEGClickstreamEvent = tripsUIClickstreamAnalytics.getClickstreamEvent().getTripsUIEGClickstreamEvent();
        return new MoreDetailsPresented(new Event(tripsUIEGClickstreamEvent.getEventType(), tripsUIEGClickstreamEvent.getEventCategory(), tripsUIEGClickstreamEvent.getEventName(), tripsUIEGClickstreamEvent.getEventVersion(), tripsUIEGClickstreamEvent.getActionLocation(), null, null, null, 224, null));
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x038f  */
    /* JADX WARN: Removed duplicated region for block: B:161:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0155  */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r15v5 */
    /* renamed from: F */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m143418F(@org.jetbrains.annotations.NotNull final t50.TripsUITertiaryButton r28, androidx.compose.p019ui.Modifier r29, a03.C0083j r30, @org.jetbrains.annotations.NotNull final md0.ContextInput r31, @org.jetbrains.annotations.NotNull final md0.PropertyNaturalKeyInput r32, lw2.C45541i0 r33, androidx.compose.runtime.InterfaceC3048a r34, final int r35, final int r36) {
        /*
            Method dump skipped, instructions count: 930
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: lw2.C45536g0.m143418F(t50.p4, androidx.compose.ui.Modifier, a03.j, md0.u40, md0.t13, lw2.i0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: G */
    public static final Unit m143419G(TripsUITertiaryButton tripsUITertiaryButton, Modifier modifier, C0083j c0083j, ContextInput contextInput, PropertyNaturalKeyInput propertyNaturalKeyInput, C45541i0 c45541i0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m143418F(tripsUITertiaryButton, modifier, c0083j, contextInput, propertyNaturalKeyInput, c45541i0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: H */
    public static final Unit m143420H(TripsUITertiaryButton tripsUITertiaryButton, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        String accessibility = tripsUITertiaryButton.getTripsUIButton().getAccessibility();
        if (accessibility != null) {
            C77035t.m241632d0(semantics, accessibility);
        }
        return Unit.f159932a;
    }

    /* renamed from: I */
    public static final Unit m143421I(InterfaceC74589u interfaceC74589u, TripsUITertiaryButton tripsUITertiaryButton, C45541i0 c45541i0, C0083j c0083j, ContextInput contextInput, PropertyNaturalKeyInput propertyNaturalKeyInput, InterfaceC77835d interfaceC77835d, Resources resources, InterfaceC74590v interfaceC74590v) {
        UisPrimeClientSideAnalytics uisPrimeClientSideAnalytics;
        C89027h.m279704k(interfaceC74589u, "TO_CHECKOUT_BUTTON_SELECTED", null, 2, null);
        TripsUIButton.ClickAnalytics clickAnalytics = tripsUITertiaryButton.getTripsUIButton().getClickAnalytics();
        if (clickAnalytics != null && (uisPrimeClientSideAnalytics = clickAnalytics.getUisPrimeClientSideAnalytics()) != null) {
            interfaceC74590v.trackEvent(uisPrimeClientSideAnalytics.getReferrerId(), uisPrimeClientSideAnalytics.getLinkName(), vr0.f205000g.getRawValue(), C69680f0.m217567D0(uisPrimeClientSideAnalytics.m120756c()));
        }
        Intrinsics.m123812g(resources);
        c45541i0.m143500s3(c0083j, contextInput, propertyNaturalKeyInput, interfaceC77835d, interfaceC74589u, resources);
        return Unit.f159932a;
    }

    /* renamed from: J */
    public static final Unit m143422J(TripsUITertiaryButton tripsUITertiaryButton, Modifier modifier, C0083j c0083j, ContextInput contextInput, PropertyNaturalKeyInput propertyNaturalKeyInput, C45541i0 c45541i0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m143418F(tripsUITertiaryButton, modifier, c0083j, contextInput, propertyNaturalKeyInput, c45541i0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x02fd  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0307  */
    /* JADX WARN: Removed duplicated region for block: B:121:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01a9  */
    /* renamed from: K */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m143423K(@org.jetbrains.annotations.NotNull final p90.TripsItemLeadPrice r18, @org.jetbrains.annotations.NotNull final md3.AbstractC52073a r19, final p90.TripsItemStrikethroughPrice r20, @org.jetbrains.annotations.NotNull final md3.AbstractC52073a r21, androidx.compose.p019ui.Modifier r22, androidx.compose.runtime.InterfaceC3048a r23, final int r24, final int r25) {
        /*
            Method dump skipped, instructions count: 795
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: lw2.C45536g0.m143423K(p90.x, md3.a, p90.f0, md3.a, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: L */
    public static final boolean m143424L(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: M */
    public static final void m143425M(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: N */
    public static final boolean m143426N(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: O */
    public static final void m143427O(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: P */
    public static final Unit m143428P(InterfaceC53449i1 interfaceC53449i1) {
        m143425M(interfaceC53449i1, true);
        return Unit.f159932a;
    }

    /* renamed from: Q */
    public static final Unit m143429Q(InterfaceC53449i1 interfaceC53449i1) {
        m143425M(interfaceC53449i1, false);
        return Unit.f159932a;
    }

    /* renamed from: R */
    public static final Unit m143430R(InterfaceC53449i1 interfaceC53449i1) {
        m143425M(interfaceC53449i1, true);
        return Unit.f159932a;
    }

    /* renamed from: S */
    public static final Unit m143431S(InterfaceC53449i1 interfaceC53449i1) {
        m143425M(interfaceC53449i1, false);
        return Unit.f159932a;
    }

    /* renamed from: T */
    public static final Unit m143432T(InterfaceC53449i1 interfaceC53449i1) {
        m143427O(interfaceC53449i1, true);
        return Unit.f159932a;
    }

    /* renamed from: U */
    public static final Unit m143433U(InterfaceC53449i1 interfaceC53449i1) {
        m143427O(interfaceC53449i1, true);
        return Unit.f159932a;
    }

    /* renamed from: V */
    public static final Unit m143434V(TripsItemLeadPrice tripsItemLeadPrice, AbstractC52073a abstractC52073a, TripsItemStrikethroughPrice tripsItemStrikethroughPrice, AbstractC52073a abstractC52073a2, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m143423K(tripsItemLeadPrice, abstractC52073a, tripsItemStrikethroughPrice, abstractC52073a2, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: W */
    public static final void m143435W(final TripsUIGoToLodgingCheckoutWithInfoButton tripsUIGoToLodgingCheckoutWithInfoButton, final ContextInput contextInput, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-889122033);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(tripsUIGoToLodgingCheckoutWithInfoButton) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(contextInput) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-889122033, i15, -1, "com.eg.shareduicomponents.trips.tripItems.price.ImportantInfoSheetButton (ItemEnrichedPrice.kt:113)");
            }
            interfaceC3048aMo12172C.mo12271u(768828603);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            String accessibility = tripsUIGoToLodgingCheckoutWithInfoButton.getButton().getTripsUIButton().getAccessibility();
            String primary = tripsUIGoToLodgingCheckoutWithInfoButton.getButton().getTripsUIButton().getPrimary();
            if (primary == null) {
                primary = "";
            }
            AbstractC72106j.c cVar = new AbstractC72106j.c(primary, EnumC72105i.f289076g, false, false, 0.0f, 0, accessibility, 60, null);
            interfaceC3048aMo12172C.mo12271u(768840086);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(tripsUIGoToLodgingCheckoutWithInfoButton) | interfaceC3048aMo12172C.mo12203Q(tracking);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function0() { // from class: lw2.j
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C45536g0.m143437Y(tripsUIGoToLodgingCheckoutWithInfoButton, interfaceC53449i1, tracking);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18409b0.m45711a(cVar, null, (Function0) objMo12199O2, false, interfaceC3048aMo12172C, AbstractC72106j.c.f289105k, 10);
            if (m143442b0(interfaceC53449i1)) {
                Modifier.Companion companion2 = Modifier.INSTANCE;
                TripsUIImportantInfoSheet tripsUIImportantInfoSheet = tripsUIGoToLodgingCheckoutWithInfoButton.getSheet().getTripsUIImportantInfoSheet();
                interfaceC3048aMo12172C.mo12271u(768857746);
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O3 == companion.m12453a()) {
                    objMo12199O3 = new Function0() { // from class: lw2.k
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C45536g0.m143438Z(interfaceC53449i1);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                }
                interfaceC3048aMo12172C.mo12262r();
                C45417l.m143203n(companion2, tripsUIImportantInfoSheet, contextInput, null, null, (Function0) objMo12199O3, interfaceC3048aMo12172C, ((i15 << 3) & 896) | 196614, 24);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: lw2.l
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C45536g0.m143440a0(tripsUIGoToLodgingCheckoutWithInfoButton, contextInput, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: X */
    public static final void m143436X(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: Y */
    public static final Unit m143437Y(TripsUIGoToLodgingCheckoutWithInfoButton tripsUIGoToLodgingCheckoutWithInfoButton, InterfaceC53449i1 interfaceC53449i1, InterfaceC74590v interfaceC74590v) {
        m143436X(interfaceC53449i1, true);
        TripsUIClickstreamAnalytics tripsUIClickstreamAnalytics = tripsUIGoToLodgingCheckoutWithInfoButton.getSheet().getTripsUIImportantInfoSheet().getAnalytics().getTripsUIClickstreamAnalytics();
        interfaceC74590v.track(m143414B0(tripsUIClickstreamAnalytics), tripsUIClickstreamAnalytics.getPayload());
        return Unit.f159932a;
    }

    /* renamed from: Z */
    public static final Unit m143438Z(InterfaceC53449i1 interfaceC53449i1) {
        m143436X(interfaceC53449i1, false);
        return Unit.f159932a;
    }

    /* renamed from: a0 */
    public static final Unit m143440a0(TripsUIGoToLodgingCheckoutWithInfoButton tripsUIGoToLodgingCheckoutWithInfoButton, ContextInput contextInput, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m143435W(tripsUIGoToLodgingCheckoutWithInfoButton, contextInput, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: b0 */
    public static final boolean m143442b0(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: c0 */
    public static final void m143444c0(@NotNull final TripsItemEnrichedPrice.Availability availability, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(availability, "availability");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1232616389);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(availability) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1232616389, i15, -1, "com.eg.shareduicomponents.trips.tripItems.price.Inventory (ItemEnrichedPrice.kt:142)");
            }
            final TripsItemEnrichedPrice.OnEGDSPlainText onEGDSPlainText = availability.getOnEGDSPlainText();
            Modifier.Companion companion = Modifier.INSTANCE;
            interfaceC3048aMo12172C.mo12271u(1557928549);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(onEGDSPlainText);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: lw2.h
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C45536g0.m143446d0(onEGDSPlainText, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18465v0.m46468a(onEGDSPlainText.getEgdsPlainText().getText(), new AbstractC52073a.b(null, EnumC52075c.f208137h, 0, null, 13, null), C3519q2.m15206a(C77028m.m241497e(companion, true, (Function1) objMo12199O), "inventory-text-tag"), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.b.f208126f << 3, 56);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: lw2.i
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C45536g0.m143448e0(availability, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: d0 */
    public static final Unit m143446d0(TripsItemEnrichedPrice.OnEGDSPlainText onEGDSPlainText, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        String accessibility = onEGDSPlainText.getAccessibility();
        if (accessibility != null) {
            C77035t.m241632d0(semantics, accessibility);
        }
        return Unit.f159932a;
    }

    /* renamed from: e0 */
    public static final Unit m143448e0(TripsItemEnrichedPrice.Availability availability, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m143444c0(availability, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0242  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x024c  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0268  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0272  */
    /* JADX WARN: Removed duplicated region for block: B:99:? A[RETURN, SYNTHETIC] */
    /* renamed from: f0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m143450f0(@org.jetbrains.annotations.NotNull final p90.TripsItemEnrichedPrice r24, @org.jetbrains.annotations.NotNull md0.ContextInput r25, androidx.compose.p019ui.Modifier r26, androidx.compose.runtime.InterfaceC3048a r27, final int r28, final int r29) {
        /*
            Method dump skipped, instructions count: 639
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: lw2.C45536g0.m143450f0(p90.q, md0.u40, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: g0 */
    public static final Unit m143452g0(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241598D0(semantics, true);
        return Unit.f159932a;
    }

    /* renamed from: h0 */
    public static final Unit m143454h0(TripsItemEnrichedPrice tripsItemEnrichedPrice, ContextInput contextInput, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m143450f0(tripsItemEnrichedPrice, contextInput, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:91:? A[RETURN, SYNTHETIC] */
    /* renamed from: i0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m143456i0(@org.jetbrains.annotations.NotNull final p90.TripsItemLeadPrice r14, @org.jetbrains.annotations.NotNull final md3.AbstractC52073a r15, androidx.compose.p019ui.Modifier r16, kotlin.jvm.functions.Function0<kotlin.Unit> r17, androidx.compose.runtime.InterfaceC3048a r18, final int r19, final int r20) {
        /*
            Method dump skipped, instructions count: 346
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: lw2.C45536g0.m143456i0(p90.x, md3.a, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: j0 */
    public static final Unit m143458j0() {
        return Unit.f159932a;
    }

    /* renamed from: k0 */
    public static final Unit m143460k0(TripsItemLeadPrice tripsItemLeadPrice, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, tripsItemLeadPrice.getAccessibility());
        return Unit.f159932a;
    }

    /* renamed from: l0 */
    public static final Unit m143462l0(Function0 function0, TextLayoutResult textLayoutResult) {
        Intrinsics.checkNotNullParameter(textLayoutResult, "textLayoutResult");
        if (textLayoutResult.m257698i()) {
            function0.invoke();
        }
        return Unit.f159932a;
    }

    /* renamed from: m0 */
    public static final Unit m143464m0(TripsItemLeadPrice tripsItemLeadPrice, AbstractC52073a abstractC52073a, Modifier modifier, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m143456i0(tripsItemLeadPrice, abstractC52073a, modifier, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:53:? A[RETURN, SYNTHETIC] */
    /* renamed from: n0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m143466n0(@org.jetbrains.annotations.NotNull final java.util.List<java.lang.String> r22, androidx.compose.p019ui.Modifier r23, androidx.compose.runtime.InterfaceC3048a r24, final int r25, final int r26) {
        /*
            Method dump skipped, instructions count: 238
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: lw2.C45536g0.m143466n0(java.util.List, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: o0 */
    public static final Unit m143468o0(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        return Unit.f159932a;
    }

    /* renamed from: p0 */
    public static final Unit m143470p0(List list, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m143466n0(list, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x026d  */
    /* JADX WARN: Removed duplicated region for block: B:146:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0119  */
    /* renamed from: q0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m143472q0(final p90.TripsItemStrikethroughPrice r25, @org.jetbrains.annotations.NotNull final md3.AbstractC52073a r26, final boolean r27, androidx.compose.p019ui.Modifier r28, kotlin.jvm.functions.Function0<kotlin.Unit> r29, kotlin.jvm.functions.Function0<kotlin.Unit> r30, kotlin.jvm.functions.Function0<kotlin.Unit> r31, androidx.compose.runtime.InterfaceC3048a r32, final int r33, final int r34) {
        /*
            Method dump skipped, instructions count: 637
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: lw2.C45536g0.m143472q0(p90.f0, md3.a, boolean, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: r0 */
    public static final Unit m143474r0() {
        return Unit.f159932a;
    }

    /* renamed from: s0 */
    public static final Unit m143476s0() {
        return Unit.f159932a;
    }

    /* renamed from: t0 */
    public static final Unit m143478t0() {
        return Unit.f159932a;
    }

    /* renamed from: u0 */
    public static final Unit m143480u0(TripsItemStrikethroughPrice tripsItemStrikethroughPrice, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, tripsItemStrikethroughPrice.getAccessibility());
        return Unit.f159932a;
    }

    /* renamed from: v0 */
    public static final Unit m143482v0(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: w0 */
    public static final Unit m143484w0(Function0 function0, TextLayoutResult textLayoutResult) {
        Intrinsics.checkNotNullParameter(textLayoutResult, "textLayoutResult");
        if (textLayoutResult.m257698i()) {
            function0.invoke();
        }
        return Unit.f159932a;
    }

    /* renamed from: x0 */
    public static final Unit m143486x0(TripsItemStrikethroughPrice tripsItemStrikethroughPrice, AbstractC52073a abstractC52073a, boolean z14, Modifier modifier, Function0 function0, Function0 function02, Function0 function03, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m143472q0(tripsItemStrikethroughPrice, abstractC52073a, z14, modifier, function0, function02, function03, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: y0 */
    public static final TripsItemStrikethroughPriceDialog m143488y0(TripsItemStrikethroughPrice tripsItemStrikethroughPrice) {
        return tripsItemStrikethroughPrice.getStrikethroughDialog().getTripsItemStrikethroughPriceDialog();
    }

    /* renamed from: z0 */
    public static final TripsItemLeadPrice m143490z0(TripsItemEnrichedPrice tripsItemEnrichedPrice) {
        return tripsItemEnrichedPrice.getLeadPrice().getTripsItemLeadPrice();
    }
}
