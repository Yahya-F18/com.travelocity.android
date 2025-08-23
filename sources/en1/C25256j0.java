package en1;

import android.content.Context;
import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.material.C2738f2;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.p019ui.window.C3632f;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cd3.AbstractC7990d;
import com.expedia.bookings.utils.Constants;
import com.expedia.cars.utils.CarConstants;
import com.expediagroup.egds.components.core.composables.C18409b0;
import com.expediagroup.egds.components.core.composables.C18422e0;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18518c;
import com.p063eg.shareduicomponents.checkout.C9031R;
import com.p063eg.shareduicomponents.checkout.common.ModulePresentedEvent;
import com.p063eg.shareduicomponents.checkout.common.composable.C9039d;
import com.p063eg.shareduicomponents.checkout.common.composable.C9047j;
import dl2.C22334h1;
import dn1.GiftCardFullSheetActionItem;
import dn1.GiftCardSheetContentState;
import dn1.GiftCardSheetData;
import dn1.GiftCardSheetUIState;
import du3.C23268a;
import en1.C25256j0;
import fn1.C27630b;
import ge.EgdsHeading;
import ge.EgdsStandardLink;
import ge.EgdsStandardMessagingCard;
import ge.EgdsText;
import gn1.C30407h;
import iz2.InterfaceC35841c;
import java.util.Iterator;
import java.util.List;
import jm1.C37256n;
import jm1.C37271s;
import jm1.C37276t1;
import jm1.ConflictBottomSheetData;
import jm1.EnumC37216d;
import jm1.InterfaceC37222e1;
import ke.ClientSideAnalytics;
import ke.UiLinkAction;
import ke.Uri;
import kotlin.C20475j;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.PaymentMethodAttributeInput;
import md0.hn0;
import md0.um0;
import md0.uq4;
import md0.xx1;
import md3.AbstractC52073a;
import nd3.EGDSToolBarActionItem;
import nd3.EnumC54971t;
import okhttp3.internal.http2.Http2;
import okhttp3.internal.p482ws.WebSocketProtocol;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p002a0.InterfaceC0016l;
import p607t1.C71326e;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p737xe.PaymentAction;
import p737xe.PaymentCard;
import p737xe.PaymentLink;
import p737xe.PaymentPrimaryButton;
import p737xe.PaymentSheet;
import p737xe.PaymentText;
import pc3.EnumC59867a;
import qq1.C62915c0;
import qq1.C62931l;
import qr1.C62963h;
import rz2.C66903q;
import sb3.AbstractC68185j;
import sb3.EGDSCardAttributes;
import sb3.EGDSCardContent;
import sb3.EnumC68178c;
import tc3.AbstractC72106j;
import tc3.EnumC72105i;
import tz2.AbstractC74583o;
import tz2.InterfaceC74589u;
import tz2.InterfaceC74590v;
import uz2.AbstractC76863d;
import ve.GiftCardQuery;
import vj0.InterfaceC77835d;
import vq1.C78226i;
import x12.C81455a;
import xv3.C84060e1;
import xv3.C84086k;
import xv3.InterfaceC84103o0;
import za3.C87006f;
import zm1.C88005b;
import zm1.EnumC88004a;

/* compiled from: GiftCardModule.kt */
@Metadata(m122959d1 = {"\u0000º\u0001\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u001a\u008d\u0001\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\u0014\b\u0002\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u000fH\u0001¢\u0006\u0004\b\u0015\u0010\u0016\u001aE\u0010 \u001a\u00020\u00072\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u001a\u001a\u00020\u00192\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00070\u001b2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00070\u001b2\u0006\u0010\u001f\u001a\u00020\u001eH\u0003¢\u0006\u0004\b \u0010!\u001aÅ\u0001\u00100\u001a\u00020\u00072\u0006\u0010#\u001a\u00020\"2\u0006\u0010\n\u001a\u00020\t2\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00070\u00062\u0018\u0010'\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020&0%\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010)\u001a\u00020(2\u0018\u0010+\u001a\u0014\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00070*2\u001a\u0010,\u001a\u0016\u0012\u0004\u0012\u00020\u0000\u0012\u0006\u0012\u0004\u0018\u00010\u0000\u0012\u0004\u0012\u00020\u00070*2\u0012\u0010.\u001a\u000e\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u000f2\f\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00070\u001bH\u0003¢\u0006\u0004\b0\u00101\u001a\u009f\u0001\u0010<\u001a\u00020\u00072\u000e\u00103\u001a\n\u0012\u0004\u0012\u000202\u0018\u00010%2\u0006\u0010\n\u001a\u00020\t2\u0018\u00104\u001a\u0014\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00070*2\u0012\u00106\u001a\u000e\u0012\u0004\u0012\u000205\u0012\u0004\u0012\u00020\u00070\u00062\f\u00107\u001a\b\u0012\u0004\u0012\u00020\u00070\u001b2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u00109\u001a\u0002082\u0006\u0010;\u001a\u00020:2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00112\u0012\u0010.\u001a\u000e\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020\u00070\u0006H\u0003¢\u0006\u0004\b<\u0010=\u001a}\u0010?\u001a\u00020\u00072\u0006\u00103\u001a\u00020>2\u0006\u0010\n\u001a\u00020\t2\u0012\u00106\u001a\u000e\u0012\u0004\u0012\u000205\u0012\u0004\u0012\u00020\u00070\u00062\f\u00107\u001a\b\u0012\u0004\u0012\u00020\u00070\u001b2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u00109\u001a\u0002082\u0006\u0010;\u001a\u00020:2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00112\u0012\u0010.\u001a\u000e\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020\u00070\u0006H\u0003¢\u0006\u0004\b?\u0010@\u001ao\u0010A\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u00103\u001a\u00020>2\u0012\u0010.\u001a\u000e\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u00109\u001a\u0002082\u0012\u00106\u001a\u000e\u0012\u0004\u0012\u000205\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010;\u001a\u00020:2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u0011H\u0003¢\u0006\u0004\bA\u0010B\u001a}\u0010C\u001a\u00020\u00072\u0006\u00103\u001a\u00020>2\u0006\u0010\n\u001a\u00020\t2\u0012\u00106\u001a\u000e\u0012\u0004\u0012\u000205\u0012\u0004\u0012\u00020\u00070\u00062\f\u00107\u001a\b\u0012\u0004\u0012\u00020\u00070\u001b2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u00109\u001a\u0002082\u0006\u0010;\u001a\u00020:2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00112\u0012\u0010.\u001a\u000e\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020\u00070\u0006H\u0003¢\u0006\u0004\bC\u0010@\u001a%\u0010D\u001a\u00020\u00072\u0006\u00103\u001a\u00020>2\f\u00107\u001a\b\u0012\u0004\u0012\u00020\u00070\u001bH\u0003¢\u0006\u0004\bD\u0010E\u001a%\u0010F\u001a\u00020\u00072\u0006\u00103\u001a\u00020>2\f\u00107\u001a\b\u0012\u0004\u0012\u00020\u00070\u001bH\u0003¢\u0006\u0004\bF\u0010E\u001a\u0017\u0010G\u001a\u00020\u00072\u0006\u00103\u001a\u00020>H\u0003¢\u0006\u0004\bG\u0010H\u001a\u0013\u0010K\u001a\u00020J*\u00020IH\u0000¢\u0006\u0004\bK\u0010L\u001a-\u0010Q\u001a\u00020\u00072\u0006\u0010N\u001a\u00020M2\u0006\u0010O\u001a\u0002082\f\u0010P\u001a\b\u0012\u0004\u0012\u00020\u00070\u001bH\u0002¢\u0006\u0004\bQ\u0010R¨\u0006U²\u0006\u000e\u0010S\u001a\u00020\u000f8\n@\nX\u008a\u008e\u0002²\u0006\u0010\u0010T\u001a\u0004\u0018\u00010\u00008\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"", "sessionId", "sessionToken", "Luz2/d;", "Lve/b$c;", "result", "Lkotlin/Function1;", "", "onShowToast", "Landroidx/compose/ui/Modifier;", "modifier", "Lgn1/h;", "giftCardViewModel", "Liz2/c;", "refreshDataAction", "", "toggleLoadingSpinnerState", "Lmd0/xx1;", CarConstants.KEY_LINE_OF_BUSINESS, "isPaypalTnlEnabled", "isNewInModuleErrorEnabled", "e0", "(Ljava/lang/String;Ljava/lang/String;Luz2/d;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Lgn1/h;Liz2/c;Lkotlin/jvm/functions/Function1;Lmd0/xx1;ZZLandroidx/compose/runtime/a;III)V", "Lxe/o1;", "sheetState", "Landroidx/compose/material/f2;", "bottomSheetState", "Lkotlin/Function0;", "onPrimaryButtonClick", "onTertiaryButtonClick", "Lcq1/j;", "dialogHelper", "J", "(Lxe/o1;Landroidx/compose/material/f2;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lcq1/j;Landroidx/compose/runtime/a;I)V", "Ldn1/c;", "sheetData", "showWebViewDialog", "", "Lmd0/jp2;", "onApplyGiftCard", "Ldn1/b;", "giftCardSheetContentState", "Lkotlin/Function2;", "onValueChange", "updateErrorMessage", "Lzm1/a;", "trackGiftCardModuleEvent", "onAdditionalDismissRequest", "U", "(Ldn1/c;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Ldn1/b;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Ljava/lang/String;Lmd0/xx1;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "Lve/b$d;", "data", "setSheetData", "Lxe/l;", "actionHandler", "onRemoveGiftCardClick", "Lxv3/o0;", "coroutineScope", "Ltz2/u;", "telemetryProvider", "S", "(Ljava/util/List;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/material/f2;Lxv3/o0;Ltz2/u;Ljava/lang/String;Lmd0/xx1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Lxe/y;", "H", "(Lxe/y;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/material/f2;Lxv3/o0;Ltz2/u;Ljava/lang/String;Lmd0/xx1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "a0", "(Landroidx/compose/ui/Modifier;Lxe/y;Lkotlin/jvm/functions/Function1;Lxv3/o0;Lkotlin/jvm/functions/Function1;Landroidx/compose/material/f2;Ltz2/u;Ljava/lang/String;Lmd0/xx1;Landroidx/compose/runtime/a;I)V", "y0", "L", "(Lxe/y;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "N", "Y", "(Lxe/y;Landroidx/compose/runtime/a;I)V", "Lxe/b1;", "Lge/x7;", "L0", "(Lxe/b1;)Lge/x7;", "Lvj0/d;", "signalProvider", "scope", "onModuleRefreshRequested", "I0", "(Lvj0/d;Lxv3/o0;Lkotlin/jvm/functions/Function0;)V", "isBottomSheetClosed", "webViewUrl", "checkout_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: en1.j0 */
/* loaded from: classes18.dex */
public final class C25256j0 {

    /* compiled from: GiftCardModule.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: en1.j0$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ GiftCardSheetData f91002d;

        /* renamed from: e */
        public final /* synthetic */ Function1<String, Unit> f91003e;

        /* renamed from: f */
        public final /* synthetic */ Function1<List<PaymentMethodAttributeInput>, Unit> f91004f;

        /* renamed from: g */
        public final /* synthetic */ GiftCardSheetContentState f91005g;

        /* renamed from: h */
        public final /* synthetic */ Function2<String, String, Unit> f91006h;

        /* renamed from: i */
        public final /* synthetic */ Function2<String, String, Unit> f91007i;

        /* renamed from: j */
        public final /* synthetic */ Function1<EnumC88004a, Unit> f91008j;

        /* renamed from: k */
        public final /* synthetic */ String f91009k;

        /* renamed from: l */
        public final /* synthetic */ xx1 f91010l;

        /* renamed from: m */
        public final /* synthetic */ boolean f91011m;

        /* renamed from: n */
        public final /* synthetic */ Function0<Unit> f91012n;

        /* JADX WARN: Multi-variable type inference failed */
        public a(GiftCardSheetData giftCardSheetData, Function1<? super String, Unit> function1, Function1<? super List<PaymentMethodAttributeInput>, Unit> function12, GiftCardSheetContentState giftCardSheetContentState, Function2<? super String, ? super String, Unit> function2, Function2<? super String, ? super String, Unit> function22, Function1<? super EnumC88004a, Unit> function13, String str, xx1 xx1Var, boolean z14, Function0<Unit> function0) {
            this.f91002d = giftCardSheetData;
            this.f91003e = function1;
            this.f91004f = function12;
            this.f91005g = giftCardSheetContentState;
            this.f91006h = function2;
            this.f91007i = function22;
            this.f91008j = function13;
            this.f91009k = str;
            this.f91010l = xx1Var;
            this.f91011m = z14;
            this.f91012n = function0;
        }

        /* renamed from: a */
        public final void m74999a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(578556344, i14, -1, "com.eg.shareduicomponents.checkout.giftcard.presentation.ui.GiftCardFullSheet.<anonymous> (GiftCardModule.kt:452)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7571f = C2043r1.m7571f(companion, 0.0f, 1, null);
            GiftCardSheetData giftCardSheetData = this.f91002d;
            Function1<String, Unit> function1 = this.f91003e;
            Function1<List<PaymentMethodAttributeInput>, Unit> function12 = this.f91004f;
            GiftCardSheetContentState giftCardSheetContentState = this.f91005g;
            Function2<String, String, Unit> function2 = this.f91006h;
            Function2<String, String, Unit> function22 = this.f91007i;
            Function1<EnumC88004a, Unit> function13 = this.f91008j;
            String str = this.f91009k;
            xx1 xx1Var = this.f91010l;
            boolean z14 = this.f91011m;
            Function0<Unit> function0 = this.f91012n;
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion2.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7571f);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2024l c2024l = C2024l.f10204a;
            C27630b.m82152b(giftCardSheetData.getPaymentSheet(), function1, function12, giftCardSheetContentState, function2, function22, function13, str, xx1Var, z14, function0, interfaceC3048a, 0, 0);
            interfaceC3048a.mo12271u(-1779427238);
            if (giftCardSheetData.getShouldShowLoading()) {
                C18422e0.m45866b(AbstractC68185j.b.f272771i, C3519q2.m15206a(c2024l.mo7508d(companion, companion2.m12802e()), "GiftCardSheetLoadingSpinner"), null, interfaceC3048a, AbstractC68185j.b.f272776n, 4);
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m74999a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: GiftCardModule.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: en1.j0$b */
    public /* synthetic */ class b extends FunctionReferenceImpl implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53449i1<String> f91013d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC53449i1<String> interfaceC53449i1) {
            super(0, Intrinsics.Kotlin.class, "hideWebViewDialog", "GiftCardModule$hideWebViewDialog(Landroidx/compose/runtime/MutableState;)V", 0);
            this.f91013d = interfaceC53449i1;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            C25256j0.m74958f0(this.f91013d);
        }
    }

    /* compiled from: GiftCardModule.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.checkout.giftcard.presentation.ui.GiftCardModuleKt$GiftCardModule$4$1", m123675f = "GiftCardModule.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: en1.j0$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f91014d;

        /* renamed from: e */
        public final /* synthetic */ C30407h f91015e;

        /* renamed from: f */
        public final /* synthetic */ boolean f91016f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(C30407h c30407h, boolean z14, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f91015e = c30407h;
            this.f91016f = z14;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f91015e, this.f91016f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f91014d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f91015e.m90804C3().invoke(Boxing.m123669a(this.f91016f));
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: GiftCardModule.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.checkout.giftcard.presentation.ui.GiftCardModuleKt$GiftCardModule$5$1", m123675f = "GiftCardModule.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: en1.j0$d */
    public static final class d extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f91017d;

        /* renamed from: e */
        public /* synthetic */ Object f91018e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC77835d f91019f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC35841c f91020g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(InterfaceC77835d interfaceC77835d, InterfaceC35841c interfaceC35841c, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f91019f = interfaceC77835d;
            this.f91020g = interfaceC35841c;
        }

        /* renamed from: n */
        public static final Unit m75001n(InterfaceC35841c interfaceC35841c) {
            interfaceC35841c.invoke();
            return Unit.f159932a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            d dVar = new d(this.f91019f, this.f91020g, continuation);
            dVar.f91018e = obj;
            return dVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f91017d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.f91018e;
            InterfaceC77835d interfaceC77835d = this.f91019f;
            final InterfaceC35841c interfaceC35841c = this.f91020g;
            C25256j0.m74926I0(interfaceC77835d, interfaceC84103o0, new Function0() { // from class: en1.k0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C25256j0.d.m75001n(interfaceC35841c);
                }
            });
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((d) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: GiftCardModule.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.checkout.giftcard.presentation.ui.GiftCardModuleKt$GiftCardModule$6$1", m123675f = "GiftCardModule.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: en1.j0$e */
    public static final class e extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f91021d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53426d3<GiftCardSheetUIState> f91022e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f91023f;

        /* renamed from: g */
        public final /* synthetic */ Function1<PaymentAction, Unit> f91024g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public e(InterfaceC53426d3<GiftCardSheetUIState> interfaceC53426d3, InterfaceC53449i1<Boolean> interfaceC53449i1, Function1<? super PaymentAction, Unit> function1, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f91022e = interfaceC53426d3;
            this.f91023f = interfaceC53449i1;
            this.f91024g = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e(this.f91022e, this.f91023f, this.f91024g, continuation);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            PaymentSheet conflictSheetData;
            List<PaymentSheet.Footer> listM260712b;
            C23268a.m68194g();
            if (this.f91021d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            if (C25256j0.m74976o0(this.f91023f)) {
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                GiftCardSheetUIState value = this.f91022e.getValue();
                if (value != null && (conflictSheetData = value.getConflictSheetData()) != null && (listM260712b = conflictSheetData.m260712b()) != null) {
                    for (PaymentSheet.Footer footer : listM260712b) {
                        if (footer.getPaymentPrimaryButton() != null) {
                            PaymentPrimaryButton.Action action = footer.getPaymentPrimaryButton().getAction();
                            objectRef.f160328d = action != null ? action.getPaymentAction() : 0;
                        }
                    }
                }
                PaymentAction paymentAction = (PaymentAction) objectRef.f160328d;
                if (paymentAction != null) {
                    this.f91024g.invoke(paymentAction);
                }
                C25256j0.m74978p0(this.f91023f, false);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((e) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: GiftCardModule.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: en1.j0$f */
    public /* synthetic */ class f extends FunctionReferenceImpl implements Function1<String, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53449i1<String> f91025d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(InterfaceC53449i1<String> interfaceC53449i1) {
            super(1, Intrinsics.Kotlin.class, "showWebViewDialog", "GiftCardModule$showWebViewDialog(Landroidx/compose/runtime/MutableState;Ljava/lang/String;)V", 0);
            this.f91025d = interfaceC53449i1;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            invoke2(str);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(String p04) {
            Intrinsics.checkNotNullParameter(p04, "p0");
            C25256j0.m74994x0(this.f91025d, p04);
        }
    }

    /* compiled from: GiftCardModule.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.checkout.giftcard.presentation.ui.GiftCardModuleKt$GiftCardModule$onPrimaryButtonClick$1$1$1", m123675f = "GiftCardModule.kt", m123676l = {270}, m123677m = "invokeSuspend")
    /* renamed from: en1.j0$g */
    public static final class g extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f91026d;

        /* renamed from: e */
        public final /* synthetic */ C2738f2 f91027e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f91028f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(C2738f2 c2738f2, InterfaceC53449i1<Boolean> interfaceC53449i1, Continuation<? super g> continuation) {
            super(2, continuation);
            this.f91027e = c2738f2;
            this.f91028f = interfaceC53449i1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new g(this.f91027e, this.f91028f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f91026d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C2738f2 c2738f2 = this.f91027e;
                this.f91026d = 1;
                if (c2738f2.m10810j(this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            C25256j0.m74978p0(this.f91028f, true);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((g) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: GiftCardModule.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.checkout.giftcard.presentation.ui.GiftCardModuleKt$GiftCardModule$onTertiaryButtonClick$1$1$1", m123675f = "GiftCardModule.kt", m123676l = {293}, m123677m = "invokeSuspend")
    /* renamed from: en1.j0$h */
    public static final class h extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f91029d;

        /* renamed from: e */
        public final /* synthetic */ C2738f2 f91030e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(C2738f2 c2738f2, Continuation<? super h> continuation) {
            super(2, continuation);
            this.f91030e = c2738f2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new h(this.f91030e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f91029d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C2738f2 c2738f2 = this.f91030e;
                this.f91029d = 1;
                if (c2738f2.m10810j(this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((h) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: GiftCardModule.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: en1.j0$i */
    public static final class i implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ PaymentCard f91031d;

        /* renamed from: e */
        public final /* synthetic */ Function0<Unit> f91032e;

        public i(PaymentCard paymentCard, Function0<Unit> function0) {
            this.f91031d = paymentCard;
            this.f91032e = function0;
        }

        /* renamed from: a */
        public final void m75002a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(521736933, i14, -1, "com.eg.shareduicomponents.checkout.giftcard.presentation.ui.GiftCardView.<anonymous> (GiftCardModule.kt:652)");
            }
            C25256j0.m74931L(this.f91031d, this.f91032e, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m75002a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: GiftCardModule.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: en1.j0$j */
    public /* synthetic */ class j {

        /* renamed from: a */
        public static final /* synthetic */ int[] f91033a;

        static {
            int[] iArr = new int[EnumC37216d.values().length];
            try {
                iArr[EnumC37216d.f143029o.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC37216d.f143034t.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC37216d.f143028n.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC37216d.f143037w.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f91033a = iArr;
        }
    }

    /* renamed from: A0 */
    public static final Unit m74910A0(PaymentCard paymentCard, Function1 function1, InterfaceC84103o0 interfaceC84103o0, C2738f2 c2738f2, Function1 function12) {
        PaymentCard.ClickAction clickAction = paymentCard.getClickAction();
        if (clickAction != null) {
            function1.invoke(EnumC88004a.f364175f);
            C22334h1.m65299V(interfaceC84103o0, c2738f2);
            function12.invoke(clickAction.getPaymentAction());
        }
        return Unit.f159932a;
    }

    /* renamed from: B0 */
    public static final Unit m74912B0(PaymentCard paymentCard, Modifier modifier, Function1 function1, Function0 function0, C2738f2 c2738f2, InterfaceC84103o0 interfaceC84103o0, InterfaceC74589u interfaceC74589u, String str, xx1 xx1Var, Function1 function12, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m74996y0(paymentCard, modifier, function1, function0, c2738f2, interfaceC84103o0, interfaceC74589u, str, xx1Var, function12, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: H */
    public static final void m74923H(final PaymentCard paymentCard, final Modifier modifier, final Function1<? super PaymentAction, Unit> function1, final Function0<Unit> function0, final C2738f2 c2738f2, final InterfaceC84103o0 interfaceC84103o0, final InterfaceC74589u interfaceC74589u, final String str, final xx1 xx1Var, final Function1<? super EnumC88004a, Unit> function12, InterfaceC3048a interfaceC3048a, final int i14) {
        PaymentCard paymentCard2;
        int i15;
        Modifier modifier2;
        Function1<? super PaymentAction, Unit> function13;
        InterfaceC84103o0 interfaceC84103o02;
        InterfaceC74589u interfaceC74589u2;
        String str2;
        xx1 xx1Var2;
        Function1<? super EnumC88004a, Unit> function14;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1363783523);
        if ((i14 & 6) == 0) {
            paymentCard2 = paymentCard;
            i15 = (interfaceC3048aMo12172C.mo12203Q(paymentCard2) ? 4 : 2) | i14;
        } else {
            paymentCard2 = paymentCard;
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            modifier2 = modifier;
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier2) ? 32 : 16;
        } else {
            modifier2 = modifier;
        }
        if ((i14 & 384) == 0) {
            function13 = function1;
            i15 |= interfaceC3048aMo12172C.mo12203Q(function13) ? 256 : 128;
        } else {
            function13 = function1;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= (32768 & i14) == 0 ? interfaceC3048aMo12172C.mo12268t(c2738f2) : interfaceC3048aMo12172C.mo12203Q(c2738f2) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            interfaceC84103o02 = interfaceC84103o0;
            i15 |= interfaceC3048aMo12172C.mo12203Q(interfaceC84103o02) ? 131072 : 65536;
        } else {
            interfaceC84103o02 = interfaceC84103o0;
        }
        if ((1572864 & i14) == 0) {
            interfaceC74589u2 = interfaceC74589u;
            i15 |= interfaceC3048aMo12172C.mo12203Q(interfaceC74589u2) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        } else {
            interfaceC74589u2 = interfaceC74589u;
        }
        if ((12582912 & i14) == 0) {
            str2 = str;
            i15 |= interfaceC3048aMo12172C.mo12268t(str2) ? 8388608 : 4194304;
        } else {
            str2 = str;
        }
        if ((100663296 & i14) == 0) {
            xx1Var2 = xx1Var;
            i15 |= interfaceC3048aMo12172C.mo12268t(xx1Var2) ? 67108864 : 33554432;
        } else {
            xx1Var2 = xx1Var;
        }
        if ((805306368 & i14) == 0) {
            function14 = function12;
            i15 |= interfaceC3048aMo12172C.mo12203Q(function14) ? 536870912 : 268435456;
        } else {
            function14 = function12;
        }
        if ((306783379 & i15) == 306783378 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1363783523, i15, -1, "com.eg.shareduicomponents.checkout.giftcard.presentation.ui.GiftCard (GiftCardModule.kt:546)");
            }
            if (C81455a.m257918a((AbstractC74583o) interfaceC3048aMo12172C.mo12231e(C66903q.m209714M())) && paymentCard2.m260813b() == null) {
                interfaceC3048aMo12172C.mo12271u(1145592068);
                int i16 = i15 << 3;
                int i17 = ((i15 >> 3) & 14) | (i16 & 112) | ((i15 >> 21) & 896) | ((i15 >> 6) & 7168) | ((i15 << 6) & 57344) | (C2738f2.f14586e << 15) | (i16 & 458752) | (i15 & 3670016) | (i15 & 29360128) | (i15 & 234881024);
                m74948a0(modifier2, paymentCard2, function14, interfaceC84103o02, function13, c2738f2, interfaceC74589u2, str2, xx1Var2, interfaceC3048aMo12172C, i17);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(1146030222);
                m74996y0(paymentCard, modifier, function1, function0, c2738f2, interfaceC84103o0, interfaceC74589u, str, xx1Var, function12, interfaceC3048aMo12172C, (i15 & 8190) | (C2738f2.f14586e << 12) | (i15 & 57344) | (i15 & 458752) | (i15 & 3670016) | (i15 & 29360128) | (i15 & 234881024) | (1879048192 & i15));
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: en1.g0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C25256j0.m74925I(paymentCard, modifier, function1, function0, c2738f2, interfaceC84103o0, interfaceC74589u, str, xx1Var, function12, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: I */
    public static final Unit m74925I(PaymentCard paymentCard, Modifier modifier, Function1 function1, Function0 function0, C2738f2 c2738f2, InterfaceC84103o0 interfaceC84103o0, InterfaceC74589u interfaceC74589u, String str, xx1 xx1Var, Function1 function12, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m74923H(paymentCard, modifier, function1, function0, c2738f2, interfaceC84103o0, interfaceC74589u, str, xx1Var, function12, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: I0 */
    public static final void m74926I0(InterfaceC77835d interfaceC77835d, InterfaceC84103o0 interfaceC84103o0, final Function0<Unit> function0) {
        Function1 function1 = new Function1() { // from class: en1.h0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C25256j0.m74928J0(function0, (C37276t1) obj);
            }
        };
        interfaceC77835d.subscribe(Reflection.m123839c(C37276t1.class), interfaceC84103o0, C84060e1.m264496c(), null, function1);
        Function1 function12 = new Function1() { // from class: en1.i0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C25256j0.m74930K0(function0, (C37271s) obj);
            }
        };
        interfaceC77835d.subscribe(Reflection.m123839c(C37271s.class), interfaceC84103o0, C84060e1.m264496c(), null, function12);
    }

    /* renamed from: J */
    public static final void m74927J(final PaymentSheet paymentSheet, final C2738f2 c2738f2, final Function0<Unit> function0, final Function0<Unit> function02, final C20475j c20475j, InterfaceC3048a interfaceC3048a, final int i14) {
        String str;
        String str2;
        String str3;
        String str4;
        List<PaymentSheet.Footer> listM260712b;
        List<PaymentSheet.Content> listM260711a;
        PaymentText.EgdsText egdsText;
        EgdsText egdsText2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2031174272);
        int i15 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(paymentSheet) ? 4 : 2) | i14 : i14;
        if ((i14 & 48) == 0) {
            i15 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(c2738f2) : interfaceC3048aMo12172C.mo12203Q(c2738f2) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function02) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= (32768 & i14) == 0 ? interfaceC3048aMo12172C.mo12268t(c20475j) : interfaceC3048aMo12172C.mo12203Q(c20475j) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i15 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(2031174272, i15, -1, "com.eg.shareduicomponents.checkout.giftcard.presentation.ui.GiftCardConflictSheet (GiftCardModule.kt:378)");
            }
            String text = "";
            String primary = null;
            if (paymentSheet == null || (listM260711a = paymentSheet.m260711a()) == null) {
                str = "";
                str2 = str;
            } else {
                String text2 = "";
                for (PaymentSheet.Content content : listM260711a) {
                    if (content.getPaymentHeading() != null) {
                        text = content.getPaymentHeading().getHeading().getEgdsHeading().getText();
                    } else {
                        PaymentText paymentText = content.getPaymentText();
                        if (((paymentText == null || (egdsText = paymentText.getEgdsText()) == null || (egdsText2 = egdsText.getEgdsText()) == null) ? null : egdsText2.getText()) != null) {
                            text2 = content.getPaymentText().getEgdsText().getEgdsText().getText();
                        }
                    }
                }
                str2 = text2;
                str = text;
            }
            if (paymentSheet == null || (listM260712b = paymentSheet.m260712b()) == null) {
                str3 = null;
                str4 = null;
            } else {
                String primary2 = null;
                for (PaymentSheet.Footer footer : listM260712b) {
                    if (footer.getPaymentPrimaryButton() != null) {
                        primary = footer.getPaymentPrimaryButton().getButton().getUiPrimaryButton().getPrimary();
                    } else if (footer.getPaymentTertiaryButton() != null) {
                        primary2 = footer.getPaymentTertiaryButton().getButton().getTertiaryButton().getPrimary();
                    }
                }
                str3 = primary;
                str4 = primary2;
            }
            C9047j.m35744e(null, new ConflictBottomSheetData(str, str2, str3, str4, function0, function02, null, null, false, 448, null), c2738f2, c20475j, interfaceC3048aMo12172C, (C2738f2.f14586e << 6) | ((i15 << 3) & 896) | (C20475j.f70343e << 9) | ((i15 >> 3) & 7168), 1);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: en1.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C25256j0.m74929K(paymentSheet, c2738f2, function0, function02, c20475j, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: J0 */
    public static final Unit m74928J0(Function0 function0, C37276t1 signal) {
        Intrinsics.checkNotNullParameter(signal, "signal");
        int i14 = j.f91033a[signal.getPayload().getSignal().ordinal()];
        if (i14 == 1 || i14 == 2 || i14 == 3 || i14 == 4) {
            function0.invoke();
        }
        return Unit.f159932a;
    }

    /* renamed from: K */
    public static final Unit m74929K(PaymentSheet paymentSheet, C2738f2 c2738f2, Function0 function0, Function0 function02, C20475j c20475j, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m74927J(paymentSheet, c2738f2, function0, function02, c20475j, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: K0 */
    public static final Unit m74930K0(Function0 function0, C37271s signal) {
        Intrinsics.checkNotNullParameter(signal, "signal");
        if (Intrinsics.m123810e(signal.getPayload().getTargetModule(), "gift_card_module")) {
            function0.invoke();
        }
        return Unit.f159932a;
    }

    /* renamed from: L */
    public static final void m74931L(final PaymentCard paymentCard, final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-335957265);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(paymentCard) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-335957265, i15, -1, "com.eg.shareduicomponents.checkout.giftcard.presentation.ui.GiftCardContent (GiftCardModule.kt:697)");
            }
            C2008g.f fVarM7434o = C2008g.f10113a.m7434o(C18518c.f60317a.m48128C5(interfaceC3048aMo12172C, C18518c.f60318b));
            Modifier modifierM6657c = FocusableKt.m6657c(C2043r1.m7561E(Modifier.INSTANCE, null, false, 3, null), false, null, 2, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(fVarM7434o, InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM6657c);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2044s c2044s = C2044s.f10280a;
            m74945Y(paymentCard, interfaceC3048aMo12172C, i15 & 14);
            List<PaymentCard.CardContent> listM260814c = paymentCard.m260814c();
            interfaceC3048aMo12172C.mo12271u(1787829075);
            if (listM260814c != null) {
                m74934N(paymentCard, function0, interfaceC3048aMo12172C, i15 & WebSocketProtocol.PAYLOAD_SHORT);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: en1.k
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C25256j0.m74933M(paymentCard, function0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @NotNull
    /* renamed from: L0 */
    public static final EgdsStandardLink m74932L0(@NotNull PaymentLink paymentLink) {
        Intrinsics.checkNotNullParameter(paymentLink, "<this>");
        String text = paymentLink.getText();
        hn0 hn0Var = hn0.f192392h;
        UiLinkAction.Analytics analytics = new UiLinkAction.Analytics("", new ClientSideAnalytics("", "", null));
        return new EgdsStandardLink(text, false, hn0Var, null, null, new EgdsStandardLink.LinkAction("", new UiLinkAction(null, new UiLinkAction.Resource("", new Uri("", "", null, null, null, null)), uq4.f202408i, analytics)));
    }

    /* renamed from: M */
    public static final Unit m74933M(PaymentCard paymentCard, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m74931L(paymentCard, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* renamed from: N */
    public static final void m74934N(final PaymentCard paymentCard, final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        int i16;
        InterfaceC3048a interfaceC3048a3;
        String text;
        int i17;
        InterfaceC3048a interfaceC3048a4;
        String text2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-79969160);
        int i18 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(paymentCard) ? 4 : 2) | i14 : i14;
        if ((i14 & 48) == 0) {
            i18 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 32 : 16;
        }
        int i19 = i18;
        if ((i19 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-79969160, i19, -1, "com.eg.shareduicomponents.checkout.giftcard.presentation.ui.GiftCardDetails (GiftCardModule.kt:716)");
            }
            final String string = ((Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g())).getString(C9031R.string.a11y_gift_card_details);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            C2008g.f fVarM7434o = C2008g.f10113a.m7434o(C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b));
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "GiftCardDetails");
            int i24 = 0;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(fVarM7434o, InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2044s c2044s = C2044s.f10280a;
            List<PaymentCard.CardContent> listM260814c = paymentCard.m260814c();
            InterfaceC0016l interfaceC0016l = null;
            List listI0 = listM260814c != null ? CollectionsKt.m123335i0(listM260814c, 2) : null;
            interfaceC3048aMo12172C.mo12271u(-878062247);
            ?? r64 = 1;
            if (listI0 == null) {
                i15 = 0;
                interfaceC3048a2 = interfaceC3048aMo12172C;
            } else {
                int i25 = 0;
                for (Object obj : listI0) {
                    int i26 = i25 + 1;
                    if (i25 < 0) {
                        C41063f.m123537x();
                    }
                    List list = (List) obj;
                    interfaceC3048aMo12172C.mo12271u(-878060986);
                    EgdsText egdsText = ((PaymentCard.CardContent) CollectionsKt.m123361v0(list)).getPaymentText().getEgdsText().getEgdsText();
                    if (egdsText == null || (text = egdsText.getText()) == null || text.length() <= 0) {
                        i16 = i24;
                        interfaceC3048a3 = interfaceC3048aMo12172C;
                    } else {
                        C2008g.f fVarM7424e = C2008g.f10113a.m7424e();
                        Modifier modifierM6657c = FocusableKt.m6657c(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, r64, interfaceC0016l), r64, interfaceC0016l, 2, interfaceC0016l);
                        InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(fVarM7424e, InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048aMo12172C, 6);
                        int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, i24);
                        InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
                        Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM6657c);
                        InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
                        Function0<InterfaceC3377c> function0M14357a2 = companion2.m14357a();
                        if (interfaceC3048aMo12172C.mo12178E() == null) {
                            C53447i.m167447c();
                        }
                        interfaceC3048aMo12172C.mo12250n();
                        if (interfaceC3048aMo12172C.getInserting()) {
                            interfaceC3048aMo12172C.mo12213V(function0M14357a2);
                        } else {
                            interfaceC3048aMo12172C.mo12241j();
                        }
                        InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048aMo12172C);
                        C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7537b, companion2.m14361e());
                        C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion2.m14363g());
                        Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion2.m14358b();
                        if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                            interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                            interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                        }
                        C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion2.m14362f());
                        C2038p1 c2038p1 = C2038p1.f10238a;
                        interfaceC3048aMo12172C.mo12271u(-1419472525);
                        int i27 = i24;
                        for (Object obj2 : list) {
                            int i28 = i27 + 1;
                            if (i27 < 0) {
                                C41063f.m123537x();
                            }
                            PaymentCard.CardContent cardContent = (PaymentCard.CardContent) obj2;
                            interfaceC3048aMo12172C.mo12271u(-1419470842);
                            EgdsText egdsText2 = cardContent.getPaymentText().getEgdsText().getEgdsText();
                            if (egdsText2 == null || (text2 = egdsText2.getText()) == null || text2.length() <= 0) {
                                i17 = i24;
                                interfaceC3048a4 = interfaceC3048aMo12172C;
                            } else {
                                String text3 = cardContent.getPaymentText().getEgdsText().getEgdsText().getText();
                                AbstractC52073a.c cVar = new AbstractC52073a.c(null, null, 0, null, 15, null);
                                Modifier modifierM15206a2 = C3519q2.m15206a(Modifier.INSTANCE, "GiftCardContentElement");
                                interfaceC3048aMo12172C.mo12271u(313633677);
                                boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(string);
                                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                                if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                                    objMo12199O = new Function1() { // from class: en1.m
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj3) {
                                            return C25256j0.m74935O(string, (InterfaceC77038w) obj3);
                                        }
                                    };
                                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                                }
                                interfaceC3048aMo12172C.mo12262r();
                                interfaceC3048a4 = interfaceC3048aMo12172C;
                                i17 = i24;
                                C18465v0.m46468a(text3, cVar, C77028m.m241495c(modifierM15206a2, (Function1) objMo12199O), 0, 0, null, interfaceC3048a4, AbstractC52073a.c.f208127f << 3, 56);
                            }
                            interfaceC3048a4.mo12262r();
                            interfaceC3048aMo12172C = interfaceC3048a4;
                            i24 = i17;
                            i27 = i28;
                        }
                        i16 = i24;
                        interfaceC3048a3 = interfaceC3048aMo12172C;
                        interfaceC3048a3.mo12262r();
                        interfaceC3048a3.mo12244l();
                    }
                    interfaceC3048a3.mo12262r();
                    interfaceC3048aMo12172C = interfaceC3048a3;
                    i25 = i26;
                    i24 = i16;
                    interfaceC0016l = null;
                    r64 = 1;
                }
                i15 = i24;
                interfaceC3048a2 = interfaceC3048aMo12172C;
                Unit unit = Unit.f159932a;
            }
            interfaceC3048a2.mo12262r();
            List<PaymentCard.CardActionLink> listM260813b = paymentCard.m260813b();
            interfaceC3048a2.mo12271u(-878025931);
            if (listM260813b != null) {
                for (final PaymentCard.CardActionLink cardActionLink : listM260813b) {
                    EgdsStandardLink egdsStandardLinkM74932L0 = m74932L0(cardActionLink.getPaymentLink());
                    interfaceC3048a2.mo12271u(-404808433);
                    int i29 = (i19 & 112) == 32 ? 1 : i15;
                    Object objMo12199O2 = interfaceC3048a2.mo12199O();
                    if (i29 != 0 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O2 = new Function0() { // from class: en1.o
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return C25256j0.m74936P(function0);
                            }
                        };
                        interfaceC3048a2.mo12187I(objMo12199O2);
                    }
                    Function0 function02 = (Function0) objMo12199O2;
                    interfaceC3048a2.mo12262r();
                    Modifier modifierM6657c2 = FocusableKt.m6657c(C3519q2.m15206a(Modifier.INSTANCE, "GiftCardLink"), true, null, 2, null);
                    interfaceC3048a2.mo12271u(-404802313);
                    boolean zMo12203Q = interfaceC3048a2.mo12203Q(cardActionLink);
                    Object objMo12199O3 = interfaceC3048a2.mo12199O();
                    if (zMo12203Q || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O3 = new Function1() { // from class: en1.p
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj3) {
                                return C25256j0.m74937Q(cardActionLink, (InterfaceC77038w) obj3);
                            }
                        };
                        interfaceC3048a2.mo12187I(objMo12199O3);
                    }
                    interfaceC3048a2.mo12262r();
                    InterfaceC3048a interfaceC3048a5 = interfaceC3048a2;
                    C62915c0.m195844f(egdsStandardLinkM74932L0, function02, C77028m.m241495c(modifierM6657c2, (Function1) objMo12199O3), 0.0f, null, interfaceC3048a5, 0, 24);
                    interfaceC3048a2 = interfaceC3048a5;
                }
                Unit unit2 = Unit.f159932a;
            }
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: en1.q
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj3, Object obj4) {
                    return C25256j0.m74938R(paymentCard, function0, i14, (InterfaceC3048a) obj3, ((Integer) obj4).intValue());
                }
            });
        }
    }

    /* renamed from: O */
    public static final Unit m74935O(String str, InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        C77035t.m241632d0(clearAndSetSemantics, str);
        return Unit.f159932a;
    }

    /* renamed from: P */
    public static final Unit m74936P(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: Q */
    public static final Unit m74937Q(PaymentCard.CardActionLink cardActionLink, InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        C77035t.m241632d0(clearAndSetSemantics, cardActionLink.getPaymentLink().getAccessibility());
        return Unit.f159932a;
    }

    /* renamed from: R */
    public static final Unit m74938R(PaymentCard paymentCard, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m74934N(paymentCard, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: S */
    public static final void m74939S(final List<GiftCardQuery.Element> list, final Modifier modifier, final Function2<? super String, ? super PaymentSheet, Unit> function2, final Function1<? super PaymentAction, Unit> function1, final Function0<Unit> function0, final C2738f2 c2738f2, final InterfaceC84103o0 interfaceC84103o0, final InterfaceC74589u interfaceC74589u, final String str, final xx1 xx1Var, final Function1<? super EnumC88004a, Unit> function12, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        Function1<? super PaymentAction, Unit> function13;
        Function0<Unit> function02;
        InterfaceC84103o0 interfaceC84103o02;
        InterfaceC74589u interfaceC74589u2;
        String str2;
        xx1 xx1Var2;
        int i17;
        int i18;
        int i19;
        String showOnAction;
        C2738f2 c2738f22 = c2738f2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(36384372);
        if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(list) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function2) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            function13 = function1;
            i16 |= interfaceC3048aMo12172C.mo12203Q(function13) ? 2048 : 1024;
        } else {
            function13 = function1;
        }
        if ((i14 & 24576) == 0) {
            function02 = function0;
            i16 |= interfaceC3048aMo12172C.mo12203Q(function02) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        } else {
            function02 = function0;
        }
        if ((196608 & i14) == 0) {
            i16 |= (262144 & i14) == 0 ? interfaceC3048aMo12172C.mo12268t(c2738f22) : interfaceC3048aMo12172C.mo12203Q(c2738f22) ? 131072 : 65536;
        }
        if ((1572864 & i14) == 0) {
            interfaceC84103o02 = interfaceC84103o0;
            i16 |= interfaceC3048aMo12172C.mo12203Q(interfaceC84103o02) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        } else {
            interfaceC84103o02 = interfaceC84103o0;
        }
        if ((12582912 & i14) == 0) {
            interfaceC74589u2 = interfaceC74589u;
            i16 |= interfaceC3048aMo12172C.mo12203Q(interfaceC74589u2) ? 8388608 : 4194304;
        } else {
            interfaceC74589u2 = interfaceC74589u;
        }
        if ((100663296 & i14) == 0) {
            str2 = str;
            i16 |= interfaceC3048aMo12172C.mo12268t(str2) ? 67108864 : 33554432;
        } else {
            str2 = str;
        }
        if ((805306368 & i14) == 0) {
            xx1Var2 = xx1Var;
            i16 |= interfaceC3048aMo12172C.mo12268t(xx1Var2) ? 536870912 : 268435456;
        } else {
            xx1Var2 = xx1Var;
        }
        Function1<? super EnumC88004a, Unit> function14 = function12;
        if ((i15 & 6) == 0) {
            i17 = i15 | (interfaceC3048aMo12172C.mo12203Q(function14) ? 4 : 2);
        } else {
            i17 = i15;
        }
        if ((i16 & 306783379) == 306783378 && (i17 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(36384372, i16, i17, "com.eg.shareduicomponents.checkout.giftcard.presentation.ui.GiftCardElements (GiftCardModule.kt:505)");
            }
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    GiftCardQuery.Element element = (GiftCardQuery.Element) it.next();
                    Iterator it4 = it;
                    interfaceC3048aMo12172C.mo12271u(-1397232959);
                    if (element.getPaymentCard() != null) {
                        i18 = i17;
                        int i24 = i16 >> 3;
                        i19 = i16;
                        m74923H(element.getPaymentCard(), C2043r1.m7573h(modifier, 0.0f, 1, null), function13, function02, c2738f22, interfaceC84103o02, interfaceC74589u2, str2, xx1Var2, function14, interfaceC3048aMo12172C, (i24 & 234881024) | (i24 & 8064) | (C2738f2.f14586e << 12) | (i24 & 57344) | (i24 & 458752) | (i24 & 3670016) | (i24 & 29360128) | ((i18 << 27) & 1879048192));
                    } else {
                        i18 = i17;
                        i19 = i16;
                        if (element.getPaymentSheet() != null && (showOnAction = element.getPaymentSheet().getShowOnAction()) != null) {
                            function2.invoke(showOnAction, element.getPaymentSheet());
                        }
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    function13 = function1;
                    function02 = function0;
                    c2738f22 = c2738f2;
                    interfaceC84103o02 = interfaceC84103o0;
                    interfaceC74589u2 = interfaceC74589u;
                    str2 = str;
                    xx1Var2 = xx1Var;
                    function14 = function12;
                    i16 = i19;
                    i17 = i18;
                    it = it4;
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: en1.d0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C25256j0.m74940T(list, modifier, function2, function1, function0, c2738f2, interfaceC84103o0, interfaceC74589u, str, xx1Var, function12, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: T */
    public static final Unit m74940T(List list, Modifier modifier, Function2 function2, Function1 function1, Function0 function0, C2738f2 c2738f2, InterfaceC84103o0 interfaceC84103o0, InterfaceC74589u interfaceC74589u, String str, xx1 xx1Var, Function1 function12, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m74939S(list, modifier, function2, function1, function0, c2738f2, interfaceC84103o0, interfaceC74589u, str, xx1Var, function12, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15));
        return Unit.f159932a;
    }

    /* renamed from: U */
    public static final void m74941U(final GiftCardSheetData giftCardSheetData, final Modifier modifier, final Function1<? super String, Unit> function1, final Function1<? super List<PaymentMethodAttributeInput>, Unit> function12, final GiftCardSheetContentState giftCardSheetContentState, final Function2<? super String, ? super String, Unit> function2, final Function2<? super String, ? super String, Unit> function22, final Function1<? super EnumC88004a, Unit> function13, final String str, final xx1 xx1Var, final boolean z14, final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        Function1<? super String, Unit> function14;
        Function1<? super List<PaymentMethodAttributeInput>, Unit> function15;
        GiftCardSheetContentState giftCardSheetContentState2;
        Function2<? super String, ? super String, Unit> function23;
        Function2<? super String, ? super String, Unit> function24;
        int i17;
        int i18;
        boolean z15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1276630242);
        if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(giftCardSheetData) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            function14 = function1;
            i16 |= interfaceC3048aMo12172C.mo12203Q(function14) ? 256 : 128;
        } else {
            function14 = function1;
        }
        if ((i14 & 3072) == 0) {
            function15 = function12;
            i16 |= interfaceC3048aMo12172C.mo12203Q(function15) ? 2048 : 1024;
        } else {
            function15 = function12;
        }
        if ((i14 & 24576) == 0) {
            giftCardSheetContentState2 = giftCardSheetContentState;
            i16 |= interfaceC3048aMo12172C.mo12203Q(giftCardSheetContentState2) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        } else {
            giftCardSheetContentState2 = giftCardSheetContentState;
        }
        if ((196608 & i14) == 0) {
            function23 = function2;
            i16 |= interfaceC3048aMo12172C.mo12203Q(function23) ? 131072 : 65536;
        } else {
            function23 = function2;
        }
        if ((1572864 & i14) == 0) {
            function24 = function22;
            i16 |= interfaceC3048aMo12172C.mo12203Q(function24) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        } else {
            function24 = function22;
        }
        if ((i14 & 12582912) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function13) ? 8388608 : 4194304;
        }
        if ((i14 & 100663296) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(str) ? 67108864 : 33554432;
        }
        if ((i14 & 805306368) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(xx1Var) ? 536870912 : 268435456;
        }
        if ((i15 & 6) == 0) {
            i17 = i15 | (interfaceC3048aMo12172C.mo12274v(z14) ? 4 : 2);
        } else {
            i17 = i15;
        }
        if ((i15 & 48) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 32 : 16;
        }
        int i19 = i17;
        if ((i16 & 306783379) == 306783378 && (i19 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1276630242, i16, i19, "com.eg.shareduicomponents.checkout.giftcard.presentation.ui.GiftCardFullSheet (GiftCardModule.kt:431)");
            }
            String toolbarTitle = giftCardSheetData.getToolbarTitle();
            interfaceC3048aMo12172C.mo12271u(-147517845);
            int i24 = i19 & 112;
            boolean zMo12203Q = (i24 == 32) | interfaceC3048aMo12172C.mo12203Q(giftCardSheetData);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: en1.n
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C25256j0.m74942V(function0, giftCardSheetData);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            Function0 function02 = (Function0) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            String navIconContentDescription = giftCardSheetData.getNavIconContentDescription();
            if (navIconContentDescription == null) {
                navIconContentDescription = "";
            }
            String str2 = navIconContentDescription;
            GiftCardFullSheetActionItem actionItem = giftCardSheetData.getActionItem();
            interfaceC3048aMo12172C.mo12271u(-147509749);
            List listM123518e = null;
            if (actionItem == null) {
                i18 = i24;
                z15 = true;
            } else {
                String id4 = actionItem.getId();
                Function0<Unit> function0M66714c = actionItem.m66714c();
                String description = actionItem.getDescription();
                String token = actionItem.getToken();
                interfaceC3048aMo12172C.mo12271u(-147500782);
                i18 = i24;
                z15 = true;
                Integer numM195972m = token != null ? C62963h.m195972m(token, null, interfaceC3048aMo12172C, 0, 1) : null;
                interfaceC3048aMo12172C.mo12262r();
                listM123518e = C41062e.m123518e(new EGDSToolBarActionItem(id4, numM195972m, null, description, null, false, function0M66714c, 52, null));
            }
            interfaceC3048aMo12172C.mo12262r();
            if (listM123518e == null) {
                listM123518e = C41063f.m123527n();
            }
            boolean z16 = z15;
            int i25 = i18;
            AbstractC7990d.e eVar = new AbstractC7990d.e(toolbarTitle, function02, str2, null, listM123518e, C25237a.f90872a.m74904a(), false, C76975c.m241308e(578556344, z16, new a(giftCardSheetData, function14, function15, giftCardSheetContentState2, function23, function24, function13, str, xx1Var, z14, function0), interfaceC3048aMo12172C, 54), 72, null);
            C3632f c3632f = new C3632f(true, false, false, 2, (DefaultConstructorMarker) null);
            Modifier modifierM15206a = C3519q2.m15206a(modifier, "GiftCardFullSheet");
            EnumC54971t navIcon = giftCardSheetData.getNavIcon();
            interfaceC3048aMo12172C.mo12271u(-147451073);
            if (i25 != 32) {
                z16 = false;
            }
            boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(giftCardSheetData) | z16;
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function0() { // from class: en1.y
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C25256j0.m74943W(function0, giftCardSheetData);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C87006f.m273045c(eVar, false, modifierM15206a, navIcon, c3632f, (Function0) objMo12199O2, interfaceC3048a2, AbstractC7990d.e.f41035o | 24624, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: en1.c0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C25256j0.m74944X(giftCardSheetData, modifier, function1, function12, giftCardSheetContentState, function2, function22, function13, str, xx1Var, z14, function0, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: V */
    public static final Unit m74942V(Function0 function0, GiftCardSheetData giftCardSheetData) {
        function0.invoke();
        giftCardSheetData.m66727f().invoke();
        return Unit.f159932a;
    }

    /* renamed from: W */
    public static final Unit m74943W(Function0 function0, GiftCardSheetData giftCardSheetData) {
        function0.invoke();
        giftCardSheetData.m66727f().invoke();
        return Unit.f159932a;
    }

    /* renamed from: X */
    public static final Unit m74944X(GiftCardSheetData giftCardSheetData, Modifier modifier, Function1 function1, Function1 function12, GiftCardSheetContentState giftCardSheetContentState, Function2 function2, Function2 function22, Function1 function13, String str, xx1 xx1Var, boolean z14, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m74941U(giftCardSheetData, modifier, function1, function12, giftCardSheetContentState, function2, function22, function13, str, xx1Var, z14, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15));
        return Unit.f159932a;
    }

    /* renamed from: Y */
    public static final void m74945Y(final PaymentCard paymentCard, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1796246572);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(paymentCard) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1796246572, i15, -1, "com.eg.shareduicomponents.checkout.giftcard.presentation.ui.GiftCardHeading (GiftCardModule.kt:764)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM6657c = FocusableKt.m6657c(C3519q2.m15206a(C2043r1.m7573h(companion, 0.0f, 1, null), "GiftCardHeadingSection"), true, null, 2, null);
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7424e(), InterfaceC3070c.INSTANCE.m12806i(), interfaceC3048aMo12172C, 54);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM6657c);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            PaymentCard.LeftIcon leftIcon = paymentCard.getLeftIcon();
            interfaceC3048aMo12172C.mo12271u(-1795570760);
            if (leftIcon == null) {
                interfaceC3048a2 = interfaceC3048aMo12172C;
            } else {
                C18470y.m46501b(C71326e.m223049c(C62963h.m195970k(leftIcon.getIcon().getToken(), null, C18515R.drawable.icon__card_giftcard, interfaceC3048aMo12172C, 0, 1), interfaceC3048aMo12172C, 0), EnumC59867a.f237977h, C3519q2.m15206a(companion, "GiftCardHeadingLeftIcon"), null, null, interfaceC3048aMo12172C, 432, 24);
                interfaceC3048a2 = interfaceC3048aMo12172C;
                C2049t1.m7612a(C2043r1.m7557A(companion, C18518c.f60317a.m48120B5(interfaceC3048a2, C18518c.f60318b)), interfaceC3048a2, 0);
            }
            interfaceC3048a2.mo12262r();
            String heading = paymentCard.getCard().getEgdsStandardMessagingCard().getHeading();
            interfaceC3048a2.mo12271u(-1795553701);
            if (heading != null) {
                InterfaceC3048a interfaceC3048a3 = interfaceC3048a2;
                C62931l.m195906b(InterfaceC2035o1.m7538e(c2038p1, C3519q2.m15206a(companion, "GiftCardHeading"), 1.0f, false, 2, null), new EgdsHeading(heading, um0.f202305l), null, null, 0, interfaceC3048a3, 0, 28);
                interfaceC3048a2 = interfaceC3048a3;
            }
            interfaceC3048a2.mo12262r();
            EgdsStandardMessagingCard.RightIcon rightIcon = paymentCard.getCard().getEgdsStandardMessagingCard().getRightIcon();
            interfaceC3048a2.mo12271u(-1795541356);
            if (rightIcon != null) {
                InterfaceC3048a interfaceC3048a4 = interfaceC3048a2;
                C18470y.m46501b(C71326e.m223049c(C62963h.m195970k(rightIcon.getIcon().getToken(), null, C18515R.drawable.icon__chevron_right, interfaceC3048a2, 0, 1), interfaceC3048a2, 0), EnumC59867a.f237977h, C3519q2.m15206a(companion, "GiftCardHeadingRightIcon"), null, null, interfaceC3048a4, 432, 24);
                interfaceC3048a2 = interfaceC3048a4;
            }
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: en1.l
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C25256j0.m74946Z(paymentCard, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: Z */
    public static final Unit m74946Z(PaymentCard paymentCard, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m74945Y(paymentCard, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: a0 */
    public static final void m74948a0(final Modifier modifier, final PaymentCard paymentCard, final Function1<? super EnumC88004a, Unit> function1, final InterfaceC84103o0 interfaceC84103o0, final Function1<? super PaymentAction, Unit> function12, final C2738f2 c2738f2, final InterfaceC74589u interfaceC74589u, final String str, final xx1 xx1Var, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        int i16;
        int i17;
        String string;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(140970928);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(paymentCard) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(interfaceC84103o0) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function12) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= (i14 & 262144) == 0 ? interfaceC3048aMo12172C.mo12268t(c2738f2) : interfaceC3048aMo12172C.mo12203Q(c2738f2) ? 131072 : 65536;
        }
        if ((1572864 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(interfaceC74589u) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        if ((12582912 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 8388608 : 4194304;
        }
        if ((i14 & 100663296) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(xx1Var) ? 67108864 : 33554432;
        }
        if ((i15 & 38347923) == 38347922 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(140970928, i15, -1, "com.eg.shareduicomponents.checkout.giftcard.presentation.ui.GiftCardLinkView (GiftCardModule.kt:589)");
            }
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifier);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            final C2038p1 c2038p1 = C2038p1.f10238a;
            Modifier modifierM6657c = FocusableKt.m6657c(C3519q2.m15206a(Modifier.INSTANCE, "GiftCardLinkView"), false, null, 2, null);
            interfaceC3048aMo12172C.mo12271u(-1641711233);
            int i18 = i15 & 896;
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(interfaceC74589u) | ((29360128 & i15) == 8388608) | ((234881024 & i15) == 67108864) | interfaceC3048aMo12172C.mo12203Q(paymentCard) | (i18 == 256);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                i16 = i15;
                i17 = i18;
                Function0 function0 = new Function0() { // from class: en1.h
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C25256j0.m74950b0(interfaceC74589u, str, xx1Var, paymentCard, c2038p1, function1);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(function0);
                objMo12199O = function0;
            } else {
                i16 = i15;
                i17 = i18;
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM245677h = C78226i.m245677h(modifierM6657c, "gift_card_module", false, true, (Function0) objMo12199O, 2, null);
            String heading = paymentCard.getCard().getEgdsStandardMessagingCard().getHeading();
            if (heading == null || (string = heading.toString()) == null) {
                string = "";
            }
            AbstractC72106j.c cVar = new AbstractC72106j.c(string, EnumC72105i.f289076g, false, false, 0.0f, 0, null, 124, null);
            interfaceC3048aMo12172C.mo12271u(-1641678395);
            boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(paymentCard) | (i17 == 256) | interfaceC3048aMo12172C.mo12203Q(interfaceC84103o0) | ((458752 & i16) == 131072 || ((i16 & 262144) != 0 && interfaceC3048aMo12172C.mo12203Q(c2738f2))) | ((i16 & 57344) == 16384);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function0() { // from class: en1.i
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C25256j0.m74952c0(paymentCard, function1, interfaceC84103o0, c2738f2, function12);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C18409b0.m45711a(cVar, modifierM245677h, (Function0) objMo12199O2, false, interfaceC3048a2, AbstractC72106j.c.f289105k, 8);
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: en1.j
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C25256j0.m74954d0(modifier, paymentCard, function1, interfaceC84103o0, function12, c2738f2, interfaceC74589u, str, xx1Var, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: b0 */
    public static final Unit m74950b0(InterfaceC74589u interfaceC74589u, String str, xx1 xx1Var, PaymentCard paymentCard, InterfaceC2035o1 interfaceC2035o1, Function1 function1) {
        C37256n.f143137a.m111428d(interfaceC74589u, new ModulePresentedEvent("gift_card_module", null, null, str, null, xx1Var, 22, null));
        if (paymentCard.getClickAction() != null) {
            function1.invoke(EnumC88004a.f364173d);
        } else {
            function1.invoke(EnumC88004a.f364177h);
        }
        return Unit.f159932a;
    }

    /* renamed from: c0 */
    public static final Unit m74952c0(PaymentCard paymentCard, Function1 function1, InterfaceC84103o0 interfaceC84103o0, C2738f2 c2738f2, Function1 function12) {
        PaymentCard.ClickAction clickAction = paymentCard.getClickAction();
        if (clickAction != null) {
            function1.invoke(EnumC88004a.f364175f);
            C22334h1.m65299V(interfaceC84103o0, c2738f2);
            function12.invoke(clickAction.getPaymentAction());
        }
        return Unit.f159932a;
    }

    /* renamed from: d0 */
    public static final Unit m74954d0(Modifier modifier, PaymentCard paymentCard, Function1 function1, InterfaceC84103o0 interfaceC84103o0, Function1 function12, C2738f2 c2738f2, InterfaceC74589u interfaceC74589u, String str, xx1 xx1Var, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m74948a0(modifier, paymentCard, function1, interfaceC84103o0, function12, c2738f2, interfaceC74589u, str, xx1Var, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0177 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:129:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0236  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x02b5  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x02f4  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0328  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0341  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0344  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0352  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x039e  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x03a0  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x03b7  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x03ea  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x03ec  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x03fc  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x0428  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x047f  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0493  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x0778  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x0788  */
    /* JADX WARN: Removed duplicated region for block: B:299:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0128  */
    /* renamed from: e0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m74956e0(@org.jetbrains.annotations.NotNull final java.lang.String r39, @org.jetbrains.annotations.NotNull final java.lang.String r40, @org.jetbrains.annotations.NotNull final uz2.AbstractC76863d<ve.GiftCardQuery.Data> r41, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r42, androidx.compose.p019ui.Modifier r43, gn1.C30407h r44, iz2.InterfaceC35841c r45, kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r46, @org.jetbrains.annotations.NotNull final md0.xx1 r47, final boolean r48, final boolean r49, androidx.compose.runtime.InterfaceC3048a r50, final int r51, final int r52, final int r53) {
        /*
            Method dump skipped, instructions count: 1976
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: en1.C25256j0.m74956e0(java.lang.String, java.lang.String, uz2.d, kotlin.jvm.functions.Function1, androidx.compose.ui.Modifier, gn1.h, iz2.c, kotlin.jvm.functions.Function1, md0.xx1, boolean, boolean, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: f0 */
    public static final void m74958f0(InterfaceC53449i1<String> interfaceC53449i1) {
        m74986t0(interfaceC53449i1, null);
    }

    /* renamed from: g0 */
    public static final Unit m74960g0(boolean z14) {
        return Unit.f159932a;
    }

    /* renamed from: h0 */
    public static final Unit m74962h0(final String str, InterfaceC77835d interfaceC77835d, InterfaceC37222e1 interfaceC37222e1, final InterfaceC74589u interfaceC74589u, final C30407h c30407h, final String str2, final Function1 function1, final xx1 xx1Var, final boolean z14, final InterfaceC35841c interfaceC35841c, final List it) {
        Intrinsics.checkNotNullParameter(it, "it");
        C9039d.m35723c("ApplyGiftCard", "gift_card_module", str, interfaceC77835d, interfaceC37222e1, interfaceC74589u, new Function0() { // from class: en1.e0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C25256j0.m74964i0(c30407h, str, str2, it, function1, xx1Var, z14, interfaceC74589u, interfaceC35841c);
            }
        });
        return Unit.f159932a;
    }

    /* renamed from: i0 */
    public static final Unit m74964i0(C30407h c30407h, String str, String str2, List list, Function1 function1, xx1 xx1Var, boolean z14, InterfaceC74589u interfaceC74589u, final InterfaceC35841c interfaceC35841c) {
        c30407h.m90821Y3(str, str2, list, function1, new Function0() { // from class: en1.d
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C25256j0.m74966j0(interfaceC35841c);
            }
        }, xx1Var, z14, interfaceC74589u);
        return Unit.f159932a;
    }

    /* renamed from: j0 */
    public static final Unit m74966j0(InterfaceC35841c interfaceC35841c) {
        interfaceC35841c.invoke();
        return Unit.f159932a;
    }

    /* renamed from: k0 */
    public static final Unit m74968k0(final String str, InterfaceC77835d interfaceC77835d, InterfaceC37222e1 interfaceC37222e1, final InterfaceC74589u interfaceC74589u, final Function1 function1, final C30407h c30407h, final String str2, final Function1 function12, final xx1 xx1Var, final boolean z14) {
        C9039d.m35723c("RemoveGiftCard", "gift_card_module", str, interfaceC77835d, interfaceC37222e1, interfaceC74589u, new Function0() { // from class: en1.f0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C25256j0.m74970l0(function1, c30407h, str, str2, function12, xx1Var, z14, interfaceC74589u);
            }
        });
        return Unit.f159932a;
    }

    /* renamed from: l0 */
    public static final Unit m74970l0(Function1 function1, C30407h c30407h, String str, String str2, Function1 function12, xx1 xx1Var, boolean z14, InterfaceC74589u interfaceC74589u) {
        function1.invoke(Boolean.TRUE);
        c30407h.m90824b4(str, str2, function12, function1, xx1Var, z14, interfaceC74589u);
        return Unit.f159932a;
    }

    /* renamed from: m0 */
    public static final Unit m74972m0(C30407h c30407h, Function1 function1, boolean z14, PaymentAction action) {
        Intrinsics.checkNotNullParameter(action, "action");
        c30407h.m90812L3(action, function1, z14);
        return Unit.f159932a;
    }

    /* renamed from: n0 */
    public static final Unit m74974n0(C30407h c30407h, Function1 function1, String showOnAction, PaymentSheet data) {
        Intrinsics.checkNotNullParameter(showOnAction, "showOnAction");
        Intrinsics.checkNotNullParameter(data, "data");
        c30407h.m90833m4(showOnAction, data, function1);
        return Unit.f159932a;
    }

    /* renamed from: o0 */
    public static final boolean m74976o0(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: p0 */
    public static final void m74978p0(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: q0 */
    public static final Unit m74980q0(InterfaceC84103o0 interfaceC84103o0, C2738f2 c2738f2, InterfaceC53449i1 interfaceC53449i1) {
        C84086k.m264625d(interfaceC84103o0, null, null, new g(c2738f2, interfaceC53449i1, null), 3, null);
        return Unit.f159932a;
    }

    /* renamed from: r0 */
    public static final Unit m74982r0(InterfaceC84103o0 interfaceC84103o0, C2738f2 c2738f2) {
        C84086k.m264625d(interfaceC84103o0, null, null, new h(c2738f2, null), 3, null);
        return Unit.f159932a;
    }

    /* renamed from: s0 */
    public static final String m74984s0(InterfaceC53449i1<String> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: t0 */
    public static final void m74986t0(InterfaceC53449i1<String> interfaceC53449i1, String str) {
        interfaceC53449i1.setValue(str);
    }

    /* renamed from: u0 */
    public static final Unit m74988u0(boolean z14, C30407h c30407h) {
        if (z14) {
            c30407h.m90829i4();
        }
        return Unit.f159932a;
    }

    /* renamed from: v0 */
    public static final Unit m74990v0(String str, String str2, AbstractC76863d abstractC76863d, Function1 function1, Modifier modifier, C30407h c30407h, InterfaceC35841c interfaceC35841c, Function1 function12, xx1 xx1Var, boolean z14, boolean z15, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m74956e0(str, str2, abstractC76863d, function1, modifier, c30407h, interfaceC35841c, function12, xx1Var, z14, z15, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), i16);
        return Unit.f159932a;
    }

    /* renamed from: w0 */
    public static final Unit m74992w0(xx1 xx1Var, String str, InterfaceC74590v interfaceC74590v, EnumC88004a event) {
        Intrinsics.checkNotNullParameter(event, "event");
        InterfaceC74590v.a.m234671e(interfaceC74590v, C88005b.m276768a(event, str, xx1Var), xx1Var.name(), null, 4, null);
        return Unit.f159932a;
    }

    /* renamed from: x0 */
    public static final void m74994x0(InterfaceC53449i1<String> interfaceC53449i1, String str) {
        m74986t0(interfaceC53449i1, str);
    }

    /* renamed from: y0 */
    public static final void m74996y0(final PaymentCard paymentCard, final Modifier modifier, final Function1<? super PaymentAction, Unit> function1, final Function0<Unit> function0, final C2738f2 c2738f2, final InterfaceC84103o0 interfaceC84103o0, final InterfaceC74589u interfaceC74589u, final String str, final xx1 xx1Var, final Function1<? super EnumC88004a, Unit> function12, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        String str2;
        int i16;
        final PaymentCard paymentCard2 = paymentCard;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-870736094);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(paymentCard2) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= (i14 & 32768) == 0 ? interfaceC3048aMo12172C.mo12268t(c2738f2) : interfaceC3048aMo12172C.mo12203Q(c2738f2) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(interfaceC84103o0) ? 131072 : 65536;
        }
        if ((1572864 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(interfaceC74589u) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        if ((12582912 & i14) == 0) {
            str2 = str;
            i15 |= interfaceC3048aMo12172C.mo12268t(str2) ? 8388608 : 4194304;
        } else {
            str2 = str;
        }
        if ((i14 & 100663296) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(xx1Var) ? 67108864 : 33554432;
        }
        if ((i14 & 805306368) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function12) ? 536870912 : 268435456;
        }
        if ((i15 & 306783379) == 306783378 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-870736094, i15, -1, "com.eg.shareduicomponents.checkout.giftcard.presentation.ui.GiftCardView (GiftCardModule.kt:647)");
            }
            EGDSCardAttributes eGDSCardAttributes = new EGDSCardAttributes(new EGDSCardContent(true, null, C76975c.m241308e(521736933, true, new i(paymentCard2, function0), interfaceC3048aMo12172C, 54), 2, null), null, null, null, EnumC68178c.f272728e, false, false, 110, null);
            Modifier modifierM6657c = FocusableKt.m6657c(C3519q2.m15206a(modifier, "GiftCardModule"), false, null, 2, null);
            interfaceC3048aMo12172C.mo12271u(337484366);
            int i17 = i15 & 1879048192;
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(interfaceC74589u) | ((29360128 & i15) == 8388608) | ((234881024 & i15) == 67108864) | interfaceC3048aMo12172C.mo12203Q(paymentCard2) | (i17 == 536870912);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                final String str3 = str2;
                i16 = i15;
                Function0 function02 = new Function0() { // from class: en1.e
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C25256j0.m74998z0(interfaceC74589u, str3, xx1Var, paymentCard2, function12);
                    }
                };
                paymentCard2 = paymentCard2;
                interfaceC3048aMo12172C.mo12187I(function02);
                objMo12199O = function02;
            } else {
                i16 = i15;
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM245677h = C78226i.m245677h(modifierM6657c, "gift_card_module", false, true, (Function0) objMo12199O, 2, null);
            interfaceC3048aMo12172C.mo12271u(337507560);
            boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(paymentCard2) | (i17 == 536870912) | interfaceC3048aMo12172C.mo12203Q(interfaceC84103o0) | ((57344 & i16) == 16384 || ((i16 & 32768) != 0 && interfaceC3048aMo12172C.mo12203Q(c2738f2))) | ((i16 & 896) == 256);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                Function0 function03 = new Function0() { // from class: en1.f
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C25256j0.m74910A0(paymentCard2, function12, interfaceC84103o0, c2738f2, function1);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(function03);
                objMo12199O2 = function03;
            }
            interfaceC3048aMo12172C.mo12262r();
            C18436j.m46018h(eGDSCardAttributes, modifierM245677h, (Function0) objMo12199O2, interfaceC3048aMo12172C, EGDSCardAttributes.f272704i, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: en1.g
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C25256j0.m74912B0(paymentCard, modifier, function1, function0, c2738f2, interfaceC84103o0, interfaceC74589u, str, xx1Var, function12, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: z0 */
    public static final Unit m74998z0(InterfaceC74589u interfaceC74589u, String str, xx1 xx1Var, PaymentCard paymentCard, Function1 function1) {
        C37256n.f143137a.m111428d(interfaceC74589u, new ModulePresentedEvent("gift_card_module", null, null, str, null, xx1Var, 22, null));
        if (paymentCard.getClickAction() != null) {
            function1.invoke(EnumC88004a.f364173d);
        } else {
            function1.invoke(EnumC88004a.f364177h);
        }
        return Unit.f159932a;
    }
}
