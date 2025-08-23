package pw2;

import android.content.res.Resources;
import androidx.compose.foundation.C2654u;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.layout.C1997d0;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.InterfaceC2022k0;
import androidx.compose.material.C2809s0;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.focus.C3107c;
import androidx.compose.p019ui.focus.InterfaceC3114f0;
import androidx.compose.p019ui.layout.C3297c0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.constraintlayout.compose.C3660f;
import androidx.constraintlayout.compose.C3662g;
import androidx.constraintlayout.compose.C3673l0;
import androidx.constraintlayout.compose.C3679o0;
import androidx.constraintlayout.compose.ConstraintLayoutKt;
import androidx.constraintlayout.compose.ConstraintLayoutScope;
import androidx.constraintlayout.compose.InterfaceC3661f0;
import androidx.constraintlayout.compose.InterfaceC3681p0;
import androidx.constraintlayout.compose.InterfaceC3691y;
import av2.C5461b;
import com.expedia.bookings.utils.Constants;
import com.expediagroup.egds.components.core.composables.C18400a1;
import com.expediagroup.egds.components.core.composables.C18439k0;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import cu2.C20689a;
import du3.C23268a;
import gb3.C29275d;
import ge.EgdsTextAreaInputField;
import ie.EgdsRegexInputValidationFragment;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ke.ClientSideAnalytics;
import ke.ClientSideImpressionEventAnalytics;
import ke.UisPrimeClientSideAnalytics;
import kotlin.C20475j;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53493s2;
import kotlin.C53498u;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C75355b;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import ma.AbstractC46506w0;
import md0.TripsUIItineraryPreferenceInput;
import md0.TripsUIItineraryPreferencesInput;
import md3.AbstractC52073a;
import md3.AbstractC52077e;
import nd3.EGDSToolBarActionItem;
import nd3.EnumC54971t;
import nd3.EnumC54975x;
import okhttp3.internal.http2.Http2;
import okhttp3.internal.p482ws.WebSocketProtocol;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import ot2.C58349o;
import p415lq.UIGraphicFragment;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p760y0.SnapshotStateList;
import pw2.C61357c1;
import rc3.InterfaceC64044a;
import re.EgdsBasicPillFragment;
import rz2.C66903q;
import s72.C68042r;
import sb3.EGDSTextAreaValidation;
import t50.TripsUIButton;
import t50.TripsUIPrimaryButton;
import t50.TripsUISheetToolbar;
import t50.TripsUITertiaryButton;
import t50.TripsUIToast;
import tv2.AbstractC74249l0;
import tz2.C74592x;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import u90.TripsUICreateTripItineraryTemplatePrimer;
import u90.TripsUIItineraryBuilderPreferencesSheet;
import u90.TripsUIItineraryBuilderPreferencesSheetToolbar;
import u90.TripsUIItineraryBuilderPreferencesSubmitButton;
import u90.TripsUIItineraryBuilderPreferencesTextArea;
import vu2.InterfaceC78415a;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xb3.EnumC82438h;
import xv2.C84037a;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: TripItineraryBuilderPreferencesSheet.kt */
@Metadata(m122959d1 = {"\u0000Ü\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aU\u0010\r\u001a\u00020\u00072\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u001c\u0010\f\u001a\u0018\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000b0\n\u0012\u0004\u0012\u00020\u00070\tH\u0001¢\u0006\u0004\b\r\u0010\u000e\u001a\u008d\u0001\u0010\u0018\u001a\u00020\u00072\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00070\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u001e\u0010\u0017\u001a\u001a\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00070\u0015H\u0003¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u007f\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00070\t2\u001e\u0010\u0017\u001a\u001a\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00070\u00152\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u00070\tH\u0003¢\u0006\u0004\b\u001e\u0010\u001f\u001a\u0017\u0010\"\u001a\u00020\u00072\u0006\u0010!\u001a\u00020 H\u0003¢\u0006\u0004\b\"\u0010#\u001a\u0017\u0010$\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b$\u0010%\u001ar\u0010+\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2K\u0010*\u001aG\u0012\u0013\u0012\u00110\u0016¢\u0006\f\b&\u0012\b\b'\u0012\u0004\b\b((\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b&\u0012\b\b'\u0012\u0004\b\b('\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b&\u0012\b\b'\u0012\u0004\b\b()\u0012\u0004\u0012\u00020\u00070\u0015H\u0003¢\u0006\u0004\b+\u0010,\u001a=\u0010/\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010-\u001a\u00020\u000f2\u0012\u0010.\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00070\tH\u0003¢\u0006\u0004\b/\u00100\u001a7\u00104\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\b\u00102\u001a\u0004\u0018\u0001012\u0006\u00103\u001a\u00020\u001b2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0003¢\u0006\u0004\b4\u00105\u001a)\u00109\u001a\u0004\u0018\u00010\u000f2\u000e\u00107\u001a\n\u0012\u0004\u0012\u000206\u0018\u00010\n2\u0006\u00108\u001a\u00020\u000fH\u0002¢\u0006\u0004\b9\u0010:\u001aM\u0010@\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010<\u001a\u00020;2\b\u0010>\u001a\u0004\u0018\u00010=2\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010?\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0003¢\u0006\u0004\b@\u0010A\u001a\u0013\u0010D\u001a\u00020C*\u00020BH\u0002¢\u0006\u0004\bD\u0010E\u001a\u0013\u0010G\u001a\u00020C*\u00020FH\u0002¢\u0006\u0004\bG\u0010H\u001a#\u0010M\u001a\b\u0012\u0004\u0012\u00020L0K2\f\u0010J\u001a\b\u0012\u0004\u0012\u00020I0\nH\u0002¢\u0006\u0004\bM\u0010N\"\u001a\u00102\u001a\u0004\u0018\u000101*\u00020\u00048BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bO\u0010P\"\u001a\u0010T\u001a\u0004\u0018\u00010Q*\u0002018BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bR\u0010S\"\u0018\u00103\u001a\u00020\u001b*\u0002018BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bU\u0010V\"\u001a\u0010Y\u001a\u0004\u0018\u00010\u000f*\u0002018BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bW\u0010X\"\u001a\u0010]\u001a\u0004\u0018\u00010Z*\u00020\u00048BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b[\u0010\\\"\u001a\u0010a\u001a\u0004\u0018\u00010^*\u00020\u00048BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b_\u0010`\"\u0018\u0010f\u001a\u00020c*\u00020b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bd\u0010e\"\u001a\u0010Y\u001a\u0004\u0018\u00010\u000f*\u00020b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bg\u0010h\"\u001a\u0010k\u001a\u0004\u0018\u00010C*\u00020b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bi\u0010j\"\u0018\u0010o\u001a\u00020;*\u00020l8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bm\u0010n\"\u001a\u0010>\u001a\u0004\u0018\u00010=*\u00020l8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bp\u0010q\"\u001a\u0010T\u001a\u0004\u0018\u00010Q*\u00020=8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\br\u0010s¨\u0006v²\u0006\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\n@\nX\u008a\u008e\u0002²\u0006\f\u0010u\u001a\u00020t8\nX\u008a\u0084\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lcq1/j;", "bottomSheetDialogHelper", "Lu90/d2;", "sheet", "Lkotlin/Function0;", "", "onDismiss", "Lkotlin/Function1;", "", "Ltv2/l0;", "onResult", "a0", "(Landroidx/compose/ui/Modifier;Lcq1/j;Lu90/d2;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "", "textAreaValue", "onTextChange", "Lpw2/l;", "submitAction", "onClearForm", "Lkotlin/Function3;", "", "onPillSelected", "H", "(Landroidx/compose/ui/Modifier;Lcq1/j;Lu90/d2;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lpw2/l;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;II)V", "", "", "selectedState", "submitButtonDisabled", "K", "(Landroidx/compose/ui/Modifier;Lu90/d2;Ljava/util/List;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Llq/fi;", "graphic", "S", "(Llq/fi;Landroidx/compose/runtime/a;I)V", "V", "(Lu90/d2;Landroidx/compose/runtime/a;I)V", "Lkotlin/ParameterName;", "name", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "urn", "onClick", "F", "(Lu90/d2;Ljava/util/List;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;I)V", "errorMessage", "onValueChange", "z", "(Lu90/d2;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lt50/c4;", "button", "disabled", "X", "(Landroidx/compose/ui/Modifier;Lt50/c4;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Lge/f9$c;", "validations", "inputValue", "F0", "(Ljava/util/List;Ljava/lang/String;)Ljava/lang/String;", "Lt50/g4;", "toolbar", "Lt50/c1;", "clearButton", "clearForm", "O", "(Landroidx/compose/ui/Modifier;Lt50/g4;Lt50/c1;Lcq1/j;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Lre/hs$a;", "Lke/l;", "I0", "(Lre/hs$a;)Lke/l;", "Lre/hs$e;", "J0", "(Lre/hs$e;)Lke/l;", "Lu90/d2$c;", "preferences", "Ly0/v;", "Lmd0/re4;", "H0", "(Ljava/util/List;)Ly0/v;", "u0", "(Lu90/d2;)Lt50/c4;", "Lke/m4;", "y0", "(Lt50/c4;)Lke/m4;", "clientSideClickAnalytic", "z0", "(Lt50/c4;)Z", "C0", "(Lt50/c4;)Ljava/lang/String;", "primary", "Lu90/d0;", "E0", "(Lu90/d2;)Lu90/d0;", "primer", "Lt50/r4;", "A0", "(Lu90/d2;)Lt50/r4;", "errorToast", "Lu90/d2$e;", "Lge/f9;", "B0", "(Lu90/d2$e;)Lge/f9;", "inputField", "D0", "(Lu90/d2$e;)Ljava/lang/String;", "w0", "(Lu90/d2$e;)Lke/l;", "clickAnalytics", "Lu90/d2$f;", "G0", "(Lu90/d2$f;)Lt50/g4;", "tripsUISheetToolbar", "v0", "(Lu90/d2$f;)Lt50/c1;", "x0", "(Lt50/c1;)Lke/m4;", "Lmd0/se4;", "preferencesInput", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: pw2.c1 */
/* loaded from: classes2.dex */
public final class C61357c1 {

    /* compiled from: TripItineraryBuilderPreferencesSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: pw2.c1$a */
    public static final class a implements Function3<InterfaceC2022k0, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ TripsUIItineraryBuilderPreferencesSheet f243982d;

        /* renamed from: e */
        public final /* synthetic */ List<Boolean> f243983e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f243984f;

        /* renamed from: g */
        public final /* synthetic */ Function3<Integer, String, String, Unit> f243985g;

        /* JADX WARN: Multi-variable type inference failed */
        public a(TripsUIItineraryBuilderPreferencesSheet tripsUIItineraryBuilderPreferencesSheet, List<Boolean> list, InterfaceC74590v interfaceC74590v, Function3<? super Integer, ? super String, ? super String, Unit> function3) {
            this.f243982d = tripsUIItineraryBuilderPreferencesSheet;
            this.f243983e = list;
            this.f243984f = interfaceC74590v;
            this.f243985g = function3;
        }

        /* renamed from: i */
        public static final Unit m191723i(TripsUIItineraryBuilderPreferencesSheet.Preference preference, InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            if (preference.getEgdsBasicPillFragment().getDisabled()) {
                C77035t.m241647l(semantics);
            }
            return Unit.f159932a;
        }

        /* renamed from: k */
        public static final Unit m191724k(TripsUIItineraryBuilderPreferencesSheet.Preference preference, InterfaceC74590v interfaceC74590v, ClientSideAnalytics clientSideAnalytics, Function3 function3, int i14) {
            if (!preference.getEgdsBasicPillFragment().getDisabled()) {
                C68042r.m213549l(interfaceC74590v, clientSideAnalytics);
                Integer numValueOf = Integer.valueOf(i14);
                String primary = preference.getEgdsBasicPillFragment().getPrimary();
                if (primary == null) {
                    primary = "";
                }
                String id4 = preference.getEgdsBasicPillFragment().getId();
                function3.invoke(numValueOf, primary, id4 != null ? id4 : "");
            }
            return Unit.f159932a;
        }

        /* renamed from: h */
        public final void m191725h(InterfaceC2022k0 FlowRow, InterfaceC3048a interfaceC3048a, int i14) {
            ClientSideAnalytics clientSideAnalyticsM191652J0;
            final ClientSideAnalytics clientSideAnalytics;
            InterfaceC74590v interfaceC74590v;
            Function3<Integer, String, String, Unit> function3;
            InterfaceC3048a interfaceC3048a2 = interfaceC3048a;
            Intrinsics.checkNotNullParameter(FlowRow, "$this$FlowRow");
            if ((i14 & 17) == 16 && interfaceC3048a2.mo12229d()) {
                interfaceC3048a2.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1925147956, i14, -1, "com.eg.shareduicomponents.trips.tripItinerary.InterestsList.<anonymous> (TripItineraryBuilderPreferencesSheet.kt:359)");
            }
            List<TripsUIItineraryBuilderPreferencesSheet.Preference> listM235469c = this.f243982d.m235469c();
            List<Boolean> list = this.f243983e;
            final InterfaceC74590v interfaceC74590v2 = this.f243984f;
            final Function3<Integer, String, String, Unit> function32 = this.f243985g;
            final int i15 = 0;
            for (Object obj : listM235469c) {
                int i16 = i15 + 1;
                if (i15 < 0) {
                    C41063f.m123537x();
                }
                final TripsUIItineraryBuilderPreferencesSheet.Preference preference = (TripsUIItineraryBuilderPreferencesSheet.Preference) obj;
                if (list.get(i15).booleanValue()) {
                    EgdsBasicPillFragment.DeselectAnalytics deselectAnalytics = preference.getEgdsBasicPillFragment().getDeselectAnalytics();
                    if (deselectAnalytics != null) {
                        clientSideAnalyticsM191652J0 = C61357c1.m191650I0(deselectAnalytics);
                        clientSideAnalytics = clientSideAnalyticsM191652J0;
                    }
                    clientSideAnalytics = null;
                } else {
                    EgdsBasicPillFragment.SelectAnalytics selectAnalytics = preference.getEgdsBasicPillFragment().getSelectAnalytics();
                    if (selectAnalytics != null) {
                        clientSideAnalyticsM191652J0 = C61357c1.m191652J0(selectAnalytics);
                        clientSideAnalytics = clientSideAnalyticsM191652J0;
                    }
                    clientSideAnalytics = null;
                }
                Modifier.Companion companion = Modifier.INSTANCE;
                interfaceC3048a2.mo12271u(1180926622);
                boolean zMo12203Q = interfaceC3048a2.mo12203Q(preference);
                Object objMo12199O = interfaceC3048a2.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: pw2.a1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return C61357c1.a.m191723i(preference, (InterfaceC77038w) obj2);
                        }
                    };
                    interfaceC3048a2.mo12187I(objMo12199O);
                }
                interfaceC3048a2.mo12262r();
                Modifier modifierM15206a = C3519q2.m15206a(C77028m.m241498f(companion, false, (Function1) objMo12199O, 1, null), "interestsList");
                C18518c c18518c = C18518c.f60317a;
                int i17 = C18518c.f60318b;
                Modifier modifierM7352o = C1998d1.m7352o(modifierM15206a, 0.0f, c18518c.m48517z5(interfaceC3048a2, i17), c18518c.m48112A5(interfaceC3048a2, i17), c18518c.m48112A5(interfaceC3048a2, i17), 1, null);
                String primary = preference.getEgdsBasicPillFragment().getPrimary();
                if (primary == null) {
                    primary = "";
                }
                boolean zBooleanValue = list.get(i15).booleanValue();
                interfaceC3048a2.mo12271u(1180945120);
                boolean zMo12203Q2 = interfaceC3048a2.mo12203Q(preference) | interfaceC3048a2.mo12203Q(interfaceC74590v2) | interfaceC3048a2.mo12203Q(clientSideAnalytics) | interfaceC3048a2.mo12268t(function32) | interfaceC3048a2.mo12283y(i15);
                Object objMo12199O2 = interfaceC3048a2.mo12199O();
                if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    Function0 function0 = new Function0() { // from class: pw2.b1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C61357c1.a.m191724k(preference, interfaceC74590v2, clientSideAnalytics, function32, i15);
                        }
                    };
                    interfaceC74590v = interfaceC74590v2;
                    function3 = function32;
                    interfaceC3048a2.mo12187I(function0);
                    objMo12199O2 = function0;
                } else {
                    interfaceC74590v = interfaceC74590v2;
                    function3 = function32;
                }
                interfaceC3048a2.mo12262r();
                C18439k0.m46044c(primary, zBooleanValue, modifierM7352o, null, null, false, null, false, null, (Function0) objMo12199O2, interfaceC3048a2, 0, 504);
                interfaceC3048a2 = interfaceC3048a;
                i15 = i16;
                interfaceC74590v2 = interfaceC74590v;
                function32 = function3;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2022k0 interfaceC2022k0, InterfaceC3048a interfaceC3048a, Integer num) {
            m191725h(interfaceC2022k0, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: TripItineraryBuilderPreferencesSheet.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.trips.tripItinerary.TripItineraryBuilderPreferencesSheetKt$PreferenceSheetContent$1$1", m123675f = "TripItineraryBuilderPreferencesSheet.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: pw2.c1$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f243986d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74590v f243987e;

        /* renamed from: f */
        public final /* synthetic */ ClientSideImpressionEventAnalytics f243988f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC74590v interfaceC74590v, ClientSideImpressionEventAnalytics clientSideImpressionEventAnalytics, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f243987e = interfaceC74590v;
            this.f243988f = clientSideImpressionEventAnalytics;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f243987e, this.f243988f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f243986d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            C84037a.m264406c(this.f243987e, this.f243988f, null, 2, null);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: TripItineraryBuilderPreferencesSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: pw2.c1$c */
    public static final class c implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ TripsUIItineraryBuilderPreferencesSheet f243989d;

        /* renamed from: e */
        public final /* synthetic */ C20475j f243990e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f243991f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC74590v f243992g;

        /* renamed from: h */
        public final /* synthetic */ Function0<Unit> f243993h;

        /* renamed from: i */
        public final /* synthetic */ SnapshotStateList<Boolean> f243994i;

        /* renamed from: j */
        public final /* synthetic */ String f243995j;

        /* renamed from: k */
        public final /* synthetic */ Function1<String, Unit> f243996k;

        /* renamed from: l */
        public final /* synthetic */ Function3<Integer, String, String, Unit> f243997l;

        /* renamed from: m */
        public final /* synthetic */ InterfaceC61418l f243998m;

        /* compiled from: TripItineraryBuilderPreferencesSheet.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: pw2.c1$c$a */
        public static final class a implements Function1<C3660f, Unit> {

            /* renamed from: d */
            public static final a f243999d = new a();

            /* renamed from: a */
            public final void m191727a(C3660f constrainAs) {
                Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
                InterfaceC3661f0.a.m15662a(constrainAs.getTop(), constrainAs.getParent().getTop(), 0.0f, 0.0f, 6, null);
                InterfaceC3681p0.a.m15753a(constrainAs.getStart(), constrainAs.getParent().getStart(), 0.0f, 0.0f, 6, null);
                InterfaceC3681p0.a.m15753a(constrainAs.getEnd(), constrainAs.getParent().getEnd(), 0.0f, 0.0f, 6, null);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
                m191727a(c3660f);
                return Unit.f159932a;
            }
        }

        /* compiled from: TripItineraryBuilderPreferencesSheet.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: pw2.c1$c$b */
        public static final class b implements Function0<Unit> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC74590v f244000d;

            /* renamed from: e */
            public final /* synthetic */ TripsUIItineraryBuilderPreferencesSheet f244001e;

            /* renamed from: f */
            public final /* synthetic */ SnapshotStateList<Boolean> f244002f;

            /* renamed from: g */
            public final /* synthetic */ Function0<Unit> f244003g;

            public b(InterfaceC74590v interfaceC74590v, TripsUIItineraryBuilderPreferencesSheet tripsUIItineraryBuilderPreferencesSheet, SnapshotStateList<Boolean> snapshotStateList, Function0<Unit> function0) {
                this.f244000d = interfaceC74590v;
                this.f244001e = tripsUIItineraryBuilderPreferencesSheet;
                this.f244002f = snapshotStateList;
                this.f244003g = function0;
            }

            /* renamed from: a */
            public final void m191728a() {
                InterfaceC74590v interfaceC74590v = this.f244000d;
                TripsUIButton tripsUIButtonM191712v0 = C61357c1.m191712v0(this.f244001e.getToolbar());
                C84037a.m264407d(interfaceC74590v, tripsUIButtonM191712v0 != null ? C61357c1.m191716x0(tripsUIButtonM191712v0) : null, null, null, 6, null);
                SnapshotStateList<Boolean> snapshotStateList = this.f244002f;
                InterfaceC74590v interfaceC74590v2 = this.f244000d;
                TripsUIItineraryBuilderPreferencesSheet tripsUIItineraryBuilderPreferencesSheet = this.f244001e;
                int i14 = 0;
                for (Boolean bool : snapshotStateList) {
                    int i15 = i14 + 1;
                    if (i14 < 0) {
                        C41063f.m123537x();
                    }
                    bool.getClass();
                    if (snapshotStateList.get(i14).booleanValue()) {
                        EgdsBasicPillFragment.DeselectAnalytics deselectAnalytics = tripsUIItineraryBuilderPreferencesSheet.m235469c().get(i14).getEgdsBasicPillFragment().getDeselectAnalytics();
                        C68042r.m213549l(interfaceC74590v2, deselectAnalytics != null ? C61357c1.m191650I0(deselectAnalytics) : null);
                        snapshotStateList.set(i14, Boolean.FALSE);
                    }
                    i14 = i15;
                }
                this.f244003g.invoke();
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                m191728a();
                return Unit.f159932a;
            }
        }

        /* compiled from: TripItineraryBuilderPreferencesSheet.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: pw2.c1$c$c, reason: collision with other inner class name */
        public static final class C90052c implements Function1<C3660f, Unit> {

            /* renamed from: d */
            public final /* synthetic */ C3662g f244004d;

            /* renamed from: e */
            public final /* synthetic */ C3662g f244005e;

            public C90052c(C3662g c3662g, C3662g c3662g2) {
                this.f244004d = c3662g;
                this.f244005e = c3662g2;
            }

            /* renamed from: a */
            public final void m191729a(C3660f constrainAs) {
                Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
                InterfaceC3661f0.a.m15662a(constrainAs.getTop(), this.f244004d.getBottom(), 0.0f, 0.0f, 6, null);
                InterfaceC3661f0.a.m15662a(constrainAs.getBottom(), this.f244005e.getTop(), 0.0f, 0.0f, 6, null);
                InterfaceC3681p0.a.m15753a(constrainAs.getStart(), constrainAs.getParent().getStart(), 0.0f, 0.0f, 6, null);
                InterfaceC3681p0.a.m15753a(constrainAs.getEnd(), constrainAs.getParent().getEnd(), 0.0f, 0.0f, 6, null);
                constrainAs.m15652s(InterfaceC3691y.INSTANCE.m15785a());
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
                m191729a(c3660f);
                return Unit.f159932a;
            }
        }

        /* compiled from: TripItineraryBuilderPreferencesSheet.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: pw2.c1$c$d */
        public static final class d implements Function1<Boolean, Unit> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC53449i1<Boolean> f244006d;

            public d(InterfaceC53449i1<Boolean> interfaceC53449i1) {
                this.f244006d = interfaceC53449i1;
            }

            /* renamed from: a */
            public final void m191730a(boolean z14) {
                this.f244006d.setValue(Boolean.valueOf(z14));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                m191730a(bool.booleanValue());
                return Unit.f159932a;
            }
        }

        /* compiled from: TripItineraryBuilderPreferencesSheet.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: pw2.c1$c$e */
        public static final class e implements Function1<C3660f, Unit> {

            /* renamed from: d */
            public static final e f244007d = new e();

            /* renamed from: a */
            public final void m191731a(C3660f constrainAs) {
                Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
                InterfaceC3661f0.a.m15662a(constrainAs.getBottom(), constrainAs.getParent().getBottom(), 0.0f, 0.0f, 6, null);
                InterfaceC3681p0.a.m15753a(constrainAs.getStart(), constrainAs.getParent().getStart(), 0.0f, 0.0f, 6, null);
                InterfaceC3681p0.a.m15753a(constrainAs.getEnd(), constrainAs.getParent().getEnd(), 0.0f, 0.0f, 6, null);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
                m191731a(c3660f);
                return Unit.f159932a;
            }
        }

        /* compiled from: TripItineraryBuilderPreferencesSheet.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: pw2.c1$c$f */
        public static final class f implements Function0<Unit> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC84103o0 f244008d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC61418l f244009e;

            /* renamed from: f */
            public final /* synthetic */ C20475j f244010f;

            /* compiled from: TripItineraryBuilderPreferencesSheet.kt */
            @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
            @DebugMetadata(m123674c = "com.eg.shareduicomponents.trips.tripItinerary.TripItineraryBuilderPreferencesSheetKt$PreferenceSheetContent$2$1$6$1$1", m123675f = "TripItineraryBuilderPreferencesSheet.kt", m123676l = {}, m123677m = "invokeSuspend")
            /* renamed from: pw2.c1$c$f$a */
            public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

                /* renamed from: d */
                public int f244011d;

                /* renamed from: e */
                public final /* synthetic */ C20475j f244012e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(C20475j c20475j, Continuation<? super a> continuation) {
                    super(2, continuation);
                    this.f244012e = c20475j;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new a(this.f244012e, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    C23268a.m68194g();
                    if (this.f244011d != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m122984b(obj);
                    this.f244012e.m59708g();
                    return Unit.f159932a;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                    return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
                }
            }

            public f(InterfaceC84103o0 interfaceC84103o0, InterfaceC61418l interfaceC61418l, C20475j c20475j) {
                this.f244008d = interfaceC84103o0;
                this.f244009e = interfaceC61418l;
                this.f244010f = c20475j;
            }

            /* renamed from: a */
            public final void m191732a() {
                C84086k.m264625d(this.f244008d, null, null, new a(this.f244010f, null), 3, null);
                InterfaceC61418l interfaceC61418l = this.f244009e;
                if (interfaceC61418l != null) {
                    interfaceC61418l.execute();
                }
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                m191732a();
                return Unit.f159932a;
            }
        }

        /* compiled from: ConstraintLayout.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: pw2.c1$c$g */
        public static final class g extends Lambda implements Function1<InterfaceC77038w, Unit> {

            /* renamed from: d */
            public final /* synthetic */ C3673l0 f244013d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public g(C3673l0 c3673l0) {
                super(1);
                this.f244013d = c3673l0;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
                invoke2(interfaceC77038w);
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull InterfaceC77038w semantics) {
                Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
                C3679o0.m15752a(semantics, this.f244013d);
            }
        }

        /* compiled from: ConstraintLayout.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: pw2.c1$c$h */
        public static final class h extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ int f244014d;

            /* renamed from: e */
            public final /* synthetic */ ConstraintLayoutScope f244015e;

            /* renamed from: f */
            public final /* synthetic */ Function0 f244016f;

            /* renamed from: g */
            public final /* synthetic */ TripsUIItineraryBuilderPreferencesSheet f244017g;

            /* renamed from: h */
            public final /* synthetic */ C20475j f244018h;

            /* renamed from: i */
            public final /* synthetic */ Function0 f244019i;

            /* renamed from: j */
            public final /* synthetic */ InterfaceC74590v f244020j;

            /* renamed from: k */
            public final /* synthetic */ Function0 f244021k;

            /* renamed from: l */
            public final /* synthetic */ SnapshotStateList f244022l;

            /* renamed from: m */
            public final /* synthetic */ String f244023m;

            /* renamed from: n */
            public final /* synthetic */ Function1 f244024n;

            /* renamed from: o */
            public final /* synthetic */ Function3 f244025o;

            /* renamed from: p */
            public final /* synthetic */ InterfaceC61418l f244026p;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public h(ConstraintLayoutScope constraintLayoutScope, int i14, Function0 function0, TripsUIItineraryBuilderPreferencesSheet tripsUIItineraryBuilderPreferencesSheet, C20475j c20475j, Function0 function02, InterfaceC74590v interfaceC74590v, Function0 function03, SnapshotStateList snapshotStateList, String str, Function1 function1, Function3 function3, InterfaceC61418l interfaceC61418l) {
                super(2);
                this.f244015e = constraintLayoutScope;
                this.f244016f = function0;
                this.f244017g = tripsUIItineraryBuilderPreferencesSheet;
                this.f244018h = c20475j;
                this.f244019i = function02;
                this.f244020j = interfaceC74590v;
                this.f244021k = function03;
                this.f244022l = snapshotStateList;
                this.f244023m = str;
                this.f244024n = function1;
                this.f244025o = function3;
                this.f244026p = interfaceC61418l;
                this.f244014d = i14;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
                invoke(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
                Modifier modifier;
                TripsUISheetToolbar tripsUISheetToolbar;
                if (((i14 & 11) ^ 2) == 0 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                int helpersHashCode = this.f244015e.getHelpersHashCode();
                this.f244015e.mo15579m();
                ConstraintLayoutScope constraintLayoutScope = this.f244015e;
                interfaceC3048a.mo12271u(-2001257839);
                ConstraintLayoutScope.C3648a c3648aM15582q = constraintLayoutScope.m15582q();
                C3662g c3662gM15583a = c3648aM15582q.m15583a();
                C3662g c3662gM15584b = c3648aM15582q.m15584b();
                C3662g c3662gM15585c = c3648aM15582q.m15585c();
                Modifier.Companion companion = Modifier.INSTANCE;
                interfaceC3048a.mo12271u(-1588573965);
                Object objMo12199O = interfaceC3048a.mo12199O();
                InterfaceC3048a.Companion companion2 = InterfaceC3048a.INSTANCE;
                if (objMo12199O == companion2.m12453a()) {
                    objMo12199O = a.f243999d;
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                Modifier modifierM15580o = constraintLayoutScope.m15580o(companion, c3662gM15583a, (Function1) objMo12199O);
                TripsUISheetToolbar tripsUISheetToolbarM191646G0 = C61357c1.m191646G0(this.f244017g.getToolbar());
                TripsUIButton tripsUIButtonM191712v0 = C61357c1.m191712v0(this.f244017g.getToolbar());
                C20475j c20475j = this.f244018h;
                Function0 function0 = this.f244019i;
                interfaceC3048a.mo12271u(-1588556484);
                boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f244020j) | interfaceC3048a.mo12203Q(this.f244017g) | interfaceC3048a.mo12268t(this.f244021k);
                Object objMo12199O2 = interfaceC3048a.mo12199O();
                if (zMo12203Q || objMo12199O2 == companion2.m12453a()) {
                    modifier = modifierM15580o;
                    tripsUISheetToolbar = tripsUISheetToolbarM191646G0;
                    objMo12199O2 = new b(this.f244020j, this.f244017g, this.f244022l, this.f244021k);
                    interfaceC3048a.mo12187I(objMo12199O2);
                } else {
                    modifier = modifierM15580o;
                    tripsUISheetToolbar = tripsUISheetToolbarM191646G0;
                }
                interfaceC3048a.mo12262r();
                Modifier modifier2 = modifier;
                C61357c1.m191657O(modifier2, tripsUISheetToolbar, tripsUIButtonM191712v0, c20475j, function0, (Function0) objMo12199O2, interfaceC3048a, C20475j.f70343e << 9);
                interfaceC3048a.mo12271u(-1588530185);
                Object objMo12199O3 = interfaceC3048a.mo12199O();
                if (objMo12199O3 == companion2.m12453a()) {
                    TripsUIPrimaryButton tripsUIPrimaryButtonM191710u0 = C61357c1.m191710u0(this.f244017g);
                    objMo12199O3 = C53513x2.m167685f(Boolean.valueOf(tripsUIPrimaryButtonM191710u0 != null ? C61357c1.m191720z0(tripsUIPrimaryButtonM191710u0) : false), null, 2, null);
                    interfaceC3048a.mo12187I(objMo12199O3);
                }
                InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O3;
                interfaceC3048a.mo12262r();
                interfaceC3048a.mo12271u(-1588523004);
                boolean zMo12268t = interfaceC3048a.mo12268t(c3662gM15583a) | interfaceC3048a.mo12268t(c3662gM15585c);
                Object objMo12199O4 = interfaceC3048a.mo12199O();
                if (zMo12268t || objMo12199O4 == companion2.m12453a()) {
                    objMo12199O4 = new C90052c(c3662gM15583a, c3662gM15585c);
                    interfaceC3048a.mo12187I(objMo12199O4);
                }
                interfaceC3048a.mo12262r();
                Modifier modifierM15580o2 = constraintLayoutScope.m15580o(companion, c3662gM15584b, (Function1) objMo12199O4);
                TripsUIItineraryBuilderPreferencesSheet tripsUIItineraryBuilderPreferencesSheet = this.f244017g;
                SnapshotStateList snapshotStateList = this.f244022l;
                String str = this.f244023m;
                Function1 function1 = this.f244024n;
                Function3 function3 = this.f244025o;
                interfaceC3048a.mo12271u(-1588501066);
                Object objMo12199O5 = interfaceC3048a.mo12199O();
                if (objMo12199O5 == companion2.m12453a()) {
                    objMo12199O5 = new d(interfaceC53449i1);
                    interfaceC3048a.mo12187I(objMo12199O5);
                }
                interfaceC3048a.mo12262r();
                C61357c1.m191653K(modifierM15580o2, tripsUIItineraryBuilderPreferencesSheet, snapshotStateList, str, function1, function3, (Function1) objMo12199O5, interfaceC3048a, 1573248);
                Object objMo12199O6 = interfaceC3048a.mo12199O();
                if (objMo12199O6 == companion2.m12453a()) {
                    Object c53498u = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048a));
                    interfaceC3048a.mo12187I(c53498u);
                    objMo12199O6 = c53498u;
                }
                InterfaceC84103o0 coroutineScope = ((C53498u) objMo12199O6).getCoroutineScope();
                interfaceC3048a.mo12271u(-1588491447);
                Object objMo12199O7 = interfaceC3048a.mo12199O();
                if (objMo12199O7 == companion2.m12453a()) {
                    objMo12199O7 = e.f244007d;
                    interfaceC3048a.mo12187I(objMo12199O7);
                }
                interfaceC3048a.mo12262r();
                Modifier modifierM15580o3 = constraintLayoutScope.m15580o(companion, c3662gM15585c, (Function1) objMo12199O7);
                TripsUIPrimaryButton tripsUIPrimaryButtonM191710u02 = C61357c1.m191710u0(this.f244017g);
                boolean zBooleanValue = ((Boolean) interfaceC53449i1.getValue()).booleanValue();
                interfaceC3048a.mo12271u(-1588480266);
                boolean zMo12203Q2 = interfaceC3048a.mo12203Q(coroutineScope) | interfaceC3048a.mo12203Q(this.f244018h) | interfaceC3048a.mo12203Q(this.f244026p);
                Object objMo12199O8 = interfaceC3048a.mo12199O();
                if (zMo12203Q2 || objMo12199O8 == companion2.m12453a()) {
                    objMo12199O8 = new f(coroutineScope, this.f244026p, this.f244018h);
                    interfaceC3048a.mo12187I(objMo12199O8);
                }
                interfaceC3048a.mo12262r();
                C61357c1.m191666X(modifierM15580o3, tripsUIPrimaryButtonM191710u02, zBooleanValue, (Function0) objMo12199O8, interfaceC3048a, 0);
                interfaceC3048a.mo12262r();
                if (this.f244015e.getHelpersHashCode() != helpersHashCode) {
                    this.f244016f.invoke();
                }
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public c(TripsUIItineraryBuilderPreferencesSheet tripsUIItineraryBuilderPreferencesSheet, C20475j c20475j, Function0<Unit> function0, InterfaceC74590v interfaceC74590v, Function0<Unit> function02, SnapshotStateList<Boolean> snapshotStateList, String str, Function1<? super String, Unit> function1, Function3<? super Integer, ? super String, ? super String, Unit> function3, InterfaceC61418l interfaceC61418l) {
            this.f243989d = tripsUIItineraryBuilderPreferencesSheet;
            this.f243990e = c20475j;
            this.f243991f = function0;
            this.f243992g = interfaceC74590v;
            this.f243993h = function02;
            this.f243994i = snapshotStateList;
            this.f243995j = str;
            this.f243996k = function1;
            this.f243997l = function3;
            this.f243998m = interfaceC61418l;
        }

        /* renamed from: a */
        public final void m191726a(InterfaceC3048a interfaceC3048a, int i14) {
            InterfaceC61418l interfaceC61418l;
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1654634659, i14, -1, "com.eg.shareduicomponents.trips.tripItinerary.PreferenceSheetContent.<anonymous> (TripItineraryBuilderPreferencesSheet.kt:191)");
            }
            Modifier modifierM7571f = C2043r1.m7571f(Modifier.INSTANCE, 0.0f, 1, null);
            TripsUIItineraryBuilderPreferencesSheet tripsUIItineraryBuilderPreferencesSheet = this.f243989d;
            C20475j c20475j = this.f243990e;
            Function0<Unit> function0 = this.f243991f;
            InterfaceC74590v interfaceC74590v = this.f243992g;
            Function0<Unit> function02 = this.f243993h;
            SnapshotStateList<Boolean> snapshotStateList = this.f243994i;
            String str = this.f243995j;
            Function1<String, Unit> function1 = this.f243996k;
            Function3<Integer, String, String, Unit> function3 = this.f243997l;
            InterfaceC61418l interfaceC61418l2 = this.f243998m;
            interfaceC3048a.mo12197N(-270267587);
            interfaceC3048a.mo12197N(-3687241);
            Object objMo12199O = interfaceC3048a.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = new C3673l0();
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12221Z();
            C3673l0 c3673l0 = (C3673l0) objMo12199O;
            interfaceC3048a.mo12197N(-3687241);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new ConstraintLayoutScope();
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12221Z();
            ConstraintLayoutScope constraintLayoutScope = (ConstraintLayoutScope) objMo12199O2;
            interfaceC3048a.mo12197N(-3687241);
            Object objMo12199O3 = interfaceC3048a.mo12199O();
            if (objMo12199O3 == companion.m12453a()) {
                interfaceC61418l = interfaceC61418l2;
                objMo12199O3 = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048a.mo12187I(objMo12199O3);
            } else {
                interfaceC61418l = interfaceC61418l2;
            }
            interfaceC3048a.mo12221Z();
            Pair<InterfaceC3321k0, Function0<Unit>> pairM15574j = ConstraintLayoutKt.m15574j(257, constraintLayoutScope, (InterfaceC53449i1) objMo12199O3, c3673l0, interfaceC3048a, 4544);
            C3297c0.m13978a(C77028m.m241498f(modifierM7571f, false, new g(c3673l0), 1, null), C76975c.m241305b(interfaceC3048a, -819894182, true, new h(constraintLayoutScope, 6, pairM15574j.m122968b(), tripsUIItineraryBuilderPreferencesSheet, c20475j, function0, interfaceC74590v, function02, snapshotStateList, str, function1, function3, interfaceC61418l)), pairM15574j.m122967a(), interfaceC3048a, 48, 0);
            interfaceC3048a.mo12221Z();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m191726a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: TripItineraryBuilderPreferencesSheet.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.trips.tripItinerary.TripItineraryBuilderPreferencesSheetKt$PreferencesFormToolbar$1$1$1$1", m123675f = "TripItineraryBuilderPreferencesSheet.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: pw2.c1$d */
    public static final class d extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f244027d;

        /* renamed from: e */
        public final /* synthetic */ C20475j f244028e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(C20475j c20475j, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f244028e = c20475j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.f244028e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f244027d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f244028e.m59708g();
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((d) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: TripItineraryBuilderPreferencesSheet.kt */
    @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"pw2/c1$e", "Lpw2/l;", "", "execute", "()V", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: pw2.c1$e */
    public static final class e implements InterfaceC61418l {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC78415a f244029a;

        public e(InterfaceC78415a interfaceC78415a) {
            this.f244029a = interfaceC78415a;
        }

        @Override // pw2.InterfaceC61418l
        public void execute() {
            this.f244029a.execute();
        }
    }

    /* renamed from: A */
    public static final Unit m191633A(TripsUIItineraryBuilderPreferencesSheet tripsUIItineraryBuilderPreferencesSheet, String str, String str2, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m191719z(tripsUIItineraryBuilderPreferencesSheet, str, str2, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: A0 */
    public static final TripsUIToast m191634A0(TripsUIItineraryBuilderPreferencesSheet tripsUIItineraryBuilderPreferencesSheet) {
        TripsUIItineraryBuilderPreferencesSubmitButton tripsUIItineraryBuilderPreferencesSubmitButton;
        TripsUIItineraryBuilderPreferencesSubmitButton.ErrorToast errorToast;
        TripsUIItineraryBuilderPreferencesSheet.SubmitButton submitButton = tripsUIItineraryBuilderPreferencesSheet.getSubmitButton();
        if (submitButton == null || (tripsUIItineraryBuilderPreferencesSubmitButton = submitButton.getTripsUIItineraryBuilderPreferencesSubmitButton()) == null || (errorToast = tripsUIItineraryBuilderPreferencesSubmitButton.getErrorToast()) == null) {
            return null;
        }
        return errorToast.getTripsUIToast();
    }

    /* renamed from: B */
    public static final Unit m191635B(TripsUIItineraryBuilderPreferencesSheet tripsUIItineraryBuilderPreferencesSheet, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241600E0(semantics, 0.0f);
        m191636B0(tripsUIItineraryBuilderPreferencesSheet.getTextArea()).getLabel();
        return Unit.f159932a;
    }

    /* renamed from: B0 */
    public static final EgdsTextAreaInputField m191636B0(TripsUIItineraryBuilderPreferencesSheet.TextArea textArea) {
        return textArea.getTripsUIItineraryBuilderPreferencesTextArea().getTextArea().getEgdsTextAreaInputField();
    }

    /* renamed from: C */
    public static final Unit m191637C(InterfaceC74590v interfaceC74590v, TripsUIItineraryBuilderPreferencesSheet tripsUIItineraryBuilderPreferencesSheet, InterfaceC3114f0 focusState) {
        Intrinsics.checkNotNullParameter(focusState, "focusState");
        if (focusState.mo12972a()) {
            C68042r.m213549l(interfaceC74590v, m191714w0(tripsUIItineraryBuilderPreferencesSheet.getTextArea()));
        }
        return Unit.f159932a;
    }

    /* renamed from: C0 */
    public static final String m191638C0(TripsUIPrimaryButton tripsUIPrimaryButton) {
        return tripsUIPrimaryButton.getTripsUIButton().getPrimary();
    }

    /* renamed from: D */
    public static final Unit m191639D(Function1 function1, String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        function1.invoke(value);
        return Unit.f159932a;
    }

    /* renamed from: D0 */
    public static final String m191640D0(TripsUIItineraryBuilderPreferencesSheet.TextArea textArea) {
        return textArea.getTripsUIItineraryBuilderPreferencesTextArea().getDescription();
    }

    /* renamed from: E */
    public static final Unit m191641E(TripsUIItineraryBuilderPreferencesSheet tripsUIItineraryBuilderPreferencesSheet, String str, String str2, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m191719z(tripsUIItineraryBuilderPreferencesSheet, str, str2, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: E0 */
    public static final TripsUICreateTripItineraryTemplatePrimer m191642E0(TripsUIItineraryBuilderPreferencesSheet tripsUIItineraryBuilderPreferencesSheet) {
        TripsUIItineraryBuilderPreferencesSubmitButton tripsUIItineraryBuilderPreferencesSubmitButton;
        TripsUIItineraryBuilderPreferencesSubmitButton.Primer primer;
        TripsUIItineraryBuilderPreferencesSheet.SubmitButton submitButton = tripsUIItineraryBuilderPreferencesSheet.getSubmitButton();
        if (submitButton == null || (tripsUIItineraryBuilderPreferencesSubmitButton = submitButton.getTripsUIItineraryBuilderPreferencesSubmitButton()) == null || (primer = tripsUIItineraryBuilderPreferencesSubmitButton.getPrimer()) == null) {
            return null;
        }
        return primer.getTripsUICreateTripItineraryTemplatePrimer();
    }

    /* renamed from: F */
    public static final void m191643F(final TripsUIItineraryBuilderPreferencesSheet tripsUIItineraryBuilderPreferencesSheet, final List<Boolean> list, final Function3<? super Integer, ? super String, ? super String, Unit> function3, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1306803495);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(tripsUIItineraryBuilderPreferencesSheet) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(list) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function3) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1306803495, i15, -1, "com.eg.shareduicomponents.trips.tripItinerary.InterestsList (TripItineraryBuilderPreferencesSheet.kt:350)");
            }
            InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U()));
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            C1997d0.m7318a(C1998d1.m7352o(companion, 0.0f, c18518c.m48128C5(interfaceC3048aMo12172C, i16), 0.0f, c18518c.m48144E5(interfaceC3048aMo12172C, i16), 5, null), null, null, 0, 0, null, C76975c.m241308e(-1925147956, true, new a(tripsUIItineraryBuilderPreferencesSheet, list, interfaceC74590vM234673a, function3), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 1572864, 62);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: pw2.k0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C61357c1.m191645G(tripsUIItineraryBuilderPreferencesSheet, list, function3, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: F0 */
    public static final String m191644F0(List<EgdsTextAreaInputField.Validation> list, String str) {
        Object next;
        String pattern;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (((EgdsTextAreaInputField.Validation) next).getEgdsInputValidation().getEgdsRegexInputValidationFragment() != null) {
                    break;
                }
            }
            EgdsTextAreaInputField.Validation validation = (EgdsTextAreaInputField.Validation) next;
            if (validation != null) {
                EgdsRegexInputValidationFragment egdsRegexInputValidationFragment = validation.getEgdsInputValidation().getEgdsRegexInputValidationFragment();
                Regex regex = (egdsRegexInputValidationFragment == null || (pattern = egdsRegexInputValidationFragment.getPattern()) == null) ? null : new Regex(pattern);
                if (regex != null && !regex.m130253h(str)) {
                    return validation.getEgdsInputValidation().getErrorMessage();
                }
            }
        }
        return null;
    }

    /* renamed from: G */
    public static final Unit m191645G(TripsUIItineraryBuilderPreferencesSheet tripsUIItineraryBuilderPreferencesSheet, List list, Function3 function3, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m191643F(tripsUIItineraryBuilderPreferencesSheet, list, function3, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: G0 */
    public static final TripsUISheetToolbar m191646G0(TripsUIItineraryBuilderPreferencesSheet.Toolbar toolbar) {
        return toolbar.getTripsUIItineraryBuilderPreferencesSheetToolbar().getAction().getTripsUISheetToolbar();
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0252  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0260  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x026a  */
    /* JADX WARN: Removed duplicated region for block: B:145:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0105  */
    /* renamed from: H */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m191647H(androidx.compose.p019ui.Modifier r21, final kotlin.C20475j r22, final u90.TripsUIItineraryBuilderPreferencesSheet r23, final java.lang.String r24, final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r25, final kotlin.jvm.functions.Function0<kotlin.Unit> r26, final pw2.InterfaceC61418l r27, final kotlin.jvm.functions.Function0<kotlin.Unit> r28, final kotlin.jvm.functions.Function3<? super java.lang.Integer, ? super java.lang.String, ? super java.lang.String, kotlin.Unit> r29, androidx.compose.runtime.InterfaceC3048a r30, final int r31, final int r32) {
        /*
            Method dump skipped, instructions count: 647
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: pw2.C61357c1.m191647H(androidx.compose.ui.Modifier, cq1.j, u90.d2, java.lang.String, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, pw2.l, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function3, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: H0 */
    public static final SnapshotStateList<TripsUIItineraryPreferenceInput> m191648H0(List<TripsUIItineraryBuilderPreferencesSheet.Preference> list) {
        SnapshotStateList<TripsUIItineraryPreferenceInput> snapshotStateListM167619f = C53493s2.m167619f();
        List<TripsUIItineraryBuilderPreferencesSheet.Preference> list2 = list;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
        for (TripsUIItineraryBuilderPreferencesSheet.Preference preference : list2) {
            if (preference.getEgdsBasicPillFragment().getSelected()) {
                String primary = preference.getEgdsBasicPillFragment().getPrimary();
                if (primary == null) {
                    primary = "";
                }
                String id4 = preference.getEgdsBasicPillFragment().getId();
                snapshotStateListM167619f.add(new TripsUIItineraryPreferenceInput(primary, id4 != null ? id4 : ""));
            }
            arrayList.add(Unit.f159932a);
        }
        return snapshotStateListM167619f;
    }

    /* renamed from: I */
    public static final Unit m191649I(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241645k(semantics);
        return Unit.f159932a;
    }

    /* renamed from: I0 */
    public static final ClientSideAnalytics m191650I0(EgdsBasicPillFragment.DeselectAnalytics deselectAnalytics) {
        return new ClientSideAnalytics(deselectAnalytics.getOnClientSideAnalytics().getLinkName(), deselectAnalytics.getOnClientSideAnalytics().getReferrerId(), deselectAnalytics.getOnClientSideAnalytics().getEventType());
    }

    /* renamed from: J */
    public static final Unit m191651J(Modifier modifier, C20475j c20475j, TripsUIItineraryBuilderPreferencesSheet tripsUIItineraryBuilderPreferencesSheet, String str, Function1 function1, Function0 function0, InterfaceC61418l interfaceC61418l, Function0 function02, Function3 function3, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m191647H(modifier, c20475j, tripsUIItineraryBuilderPreferencesSheet, str, function1, function0, interfaceC61418l, function02, function3, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: J0 */
    public static final ClientSideAnalytics m191652J0(EgdsBasicPillFragment.SelectAnalytics selectAnalytics) {
        return new ClientSideAnalytics(selectAnalytics.getOnClientSideAnalytics().getLinkName(), selectAnalytics.getOnClientSideAnalytics().getReferrerId(), selectAnalytics.getOnClientSideAnalytics().getEventType());
    }

    /* renamed from: K */
    public static final void m191653K(final Modifier modifier, final TripsUIItineraryBuilderPreferencesSheet tripsUIItineraryBuilderPreferencesSheet, final List<Boolean> list, final String str, final Function1<? super String, Unit> function1, final Function3<? super Integer, ? super String, ? super String, Unit> function3, final Function1<? super Boolean, Unit> function12, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        String str2;
        boolean z14;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1709267427);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(tripsUIItineraryBuilderPreferencesSheet) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(list) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            str2 = str;
            i15 |= interfaceC3048aMo12172C.mo12268t(str2) ? 2048 : 1024;
        } else {
            str2 = str;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function3) ? 131072 : 65536;
        }
        if ((1572864 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function12) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        if ((599187 & i15) == 599186 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1709267427, i15, -1, "com.eg.shareduicomponents.trips.tripItinerary.PreferenceSheetContentBody (TripItineraryBuilderPreferencesSheet.kt:273)");
            }
            ScrollState scrollStateM6664c = ScrollKt.m6664c(0, interfaceC3048aMo12172C, 0, 1);
            interfaceC3048aMo12172C.mo12271u(-1808358036);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                String errorMessage = m191636B0(tripsUIItineraryBuilderPreferencesSheet.getTextArea()).getErrorMessage();
                if (errorMessage == null) {
                    errorMessage = "";
                }
                objMo12199O = C53513x2.m167685f(errorMessage, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM6667f = ScrollKt.m6667f(C3519q2.m15206a(C1998d1.m7350m(modifier, C18518c.f60317a.m48144E5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 2, null), "preferenceSheetContentBody"), scrollStateM6664c, false, null, false, 14, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM6667f);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            TripsUIItineraryBuilderPreferencesSheet.Graphic graphic = tripsUIItineraryBuilderPreferencesSheet.getGraphic();
            interfaceC3048aMo12172C.mo12271u(-1567684184);
            if (graphic == null) {
                z14 = false;
            } else {
                z14 = false;
                m191661S(graphic.getUIGraphicFragment(), interfaceC3048aMo12172C, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            int i16 = i15 >> 3;
            int i17 = i16 & 14;
            m191664V(tripsUIItineraryBuilderPreferencesSheet, interfaceC3048aMo12172C, i17);
            interfaceC3048aMo12172C.mo12271u(-1567678065);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(list) | ((458752 & i15) == 131072 ? true : z14);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function3() { // from class: pw2.f0
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return C61357c1.m191654L(list, function3, ((Integer) obj).intValue(), (String) obj2, (String) obj3);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            m191643F(tripsUIItineraryBuilderPreferencesSheet, list, (Function3) objMo12199O2, interfaceC3048aMo12172C, i16 & WebSocketProtocol.PAYLOAD_SHORT);
            String str3 = (String) interfaceC53449i1.getValue();
            interfaceC3048aMo12172C.mo12271u(-1567666787);
            boolean zMo12203Q2 = ((57344 & i15) == 16384 ? true : z14) | interfaceC3048aMo12172C.mo12203Q(tripsUIItineraryBuilderPreferencesSheet);
            if ((3670016 & i15) == 1048576) {
                z14 = true;
            }
            boolean z15 = z14 | zMo12203Q2;
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (z15 || objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new Function1() { // from class: pw2.g0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C61357c1.m191655M(function1, interfaceC53449i1, tripsUIItineraryBuilderPreferencesSheet, function12, (String) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            m191719z(tripsUIItineraryBuilderPreferencesSheet, str2, str3, (Function1) objMo12199O3, interfaceC3048aMo12172C, ((i15 >> 6) & 112) | i17);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: pw2.h0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C61357c1.m191656N(modifier, tripsUIItineraryBuilderPreferencesSheet, list, str, function1, function3, function12, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: L */
    public static final Unit m191654L(List list, Function3 function3, int i14, String name, String urn) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(urn, "urn");
        list.set(i14, Boolean.valueOf(!((Boolean) list.get(i14)).booleanValue()));
        function3.invoke(Integer.valueOf(i14), name, urn);
        return Unit.f159932a;
    }

    /* renamed from: M */
    public static final Unit m191655M(Function1 function1, InterfaceC53449i1 interfaceC53449i1, TripsUIItineraryBuilderPreferencesSheet tripsUIItineraryBuilderPreferencesSheet, Function1 function12, String input) {
        Integer maxChars;
        Intrinsics.checkNotNullParameter(input, "input");
        function1.invoke(input);
        String strM191644F0 = m191644F0(m191636B0(tripsUIItineraryBuilderPreferencesSheet.getTextArea()).m87594l(), input);
        if (strM191644F0 == null) {
            strM191644F0 = "";
        }
        interfaceC53449i1.setValue(strM191644F0);
        int length = input.length();
        EGDSTextAreaValidation eGDSTextAreaValidationM60621a = C20689a.m60621a(m191636B0(tripsUIItineraryBuilderPreferencesSheet.getTextArea()).m87594l());
        function12.invoke(Boolean.valueOf(length > ((eGDSTextAreaValidationM60621a == null || (maxChars = eGDSTextAreaValidationM60621a.getMaxChars()) == null) ? Constants.SWIPE_THRESHOLD_VELOCITY : maxChars.intValue()) || ((CharSequence) interfaceC53449i1.getValue()).length() > 0));
        return Unit.f159932a;
    }

    /* renamed from: N */
    public static final Unit m191656N(Modifier modifier, TripsUIItineraryBuilderPreferencesSheet tripsUIItineraryBuilderPreferencesSheet, List list, String str, Function1 function1, Function3 function3, Function1 function12, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m191653K(modifier, tripsUIItineraryBuilderPreferencesSheet, list, str, function1, function3, function12, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: O */
    public static final void m191657O(final Modifier modifier, final TripsUISheetToolbar tripsUISheetToolbar, final TripsUIButton tripsUIButton, final C20475j c20475j, final Function0<Unit> function0, final Function0<Unit> function02, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final Function0<Unit> function03;
        boolean z14;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1005911512);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(tripsUISheetToolbar) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(tripsUIButton) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= (i14 & 4096) == 0 ? interfaceC3048aMo12172C.mo12268t(c20475j) : interfaceC3048aMo12172C.mo12203Q(c20475j) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            function03 = function0;
            i15 |= interfaceC3048aMo12172C.mo12203Q(function03) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        } else {
            function03 = function0;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function02) ? 131072 : 65536;
        }
        int i16 = i15;
        if ((74899 & i16) == 74898 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1005911512, i16, -1, "com.eg.shareduicomponents.trips.tripItinerary.PreferencesFormToolbar (TripItineraryBuilderPreferencesSheet.kt:505)");
            }
            final InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U()));
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                C53498u c53498u = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048aMo12172C));
                interfaceC3048aMo12172C.mo12187I(c53498u);
                objMo12199O = c53498u;
            }
            final InterfaceC84103o0 coroutineScope = ((C53498u) objMo12199O).getCoroutineScope();
            Modifier modifierM7348k = C1998d1.m7348k(C2043r1.m7573h(modifier, 0.0f, 1, null), C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b));
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7348k);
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
            EnumC54975x enumC54975x = C2654u.m10476a(interfaceC3048aMo12172C, 0) ? EnumC54975x.f217500i : EnumC54975x.f217496e;
            EnumC54971t enumC54971t = EnumC54971t.f217476f;
            String closeAccessibility = tripsUISheetToolbar.getCloseAccessibility();
            String title = tripsUISheetToolbar.getTitle();
            String closeText = tripsUISheetToolbar.getCloseText();
            String primary = tripsUIButton != null ? tripsUIButton.getPrimary() : null;
            if (primary == null) {
                primary = "";
            }
            List listM123518e = C41062e.m123518e(new EGDSToolBarActionItem("clear_preferences_form", null, primary, null, null, false, null, 122, null));
            interfaceC3048aMo12172C.mo12271u(830720764);
            boolean zMo12203Q = ((i16 & 7168) == 2048 || ((i16 & 4096) != 0 && interfaceC3048aMo12172C.mo12203Q(c20475j))) | interfaceC3048aMo12172C.mo12203Q(interfaceC74590vM234673a) | interfaceC3048aMo12172C.mo12203Q(tripsUISheetToolbar) | interfaceC3048aMo12172C.mo12203Q(coroutineScope) | ((57344 & i16) == 16384);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                z14 = false;
                Function0 function04 = new Function0() { // from class: pw2.c0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C61357c1.m191658P(interfaceC74590vM234673a, tripsUISheetToolbar, coroutineScope, function03, c20475j);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(function04);
                objMo12199O2 = function04;
            } else {
                z14 = false;
            }
            Function0 function05 = (Function0) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(830739801);
            if ((458752 & i16) == 131072) {
                z14 = true;
            }
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new Function1() { // from class: pw2.d0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C61357c1.m191659Q(function02, (EGDSToolBarActionItem) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C29275d.m87113d(enumC54975x, enumC54971t, null, function05, title, null, null, null, false, closeAccessibility, closeText, listM123518e, (Function1) objMo12199O3, null, interfaceC3048a2, 48, 0, 8676);
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: pw2.e0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C61357c1.m191660R(modifier, tripsUISheetToolbar, tripsUIButton, c20475j, function0, function02, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: P */
    public static final Unit m191658P(InterfaceC74590v interfaceC74590v, TripsUISheetToolbar tripsUISheetToolbar, InterfaceC84103o0 interfaceC84103o0, Function0 function0, C20475j c20475j) {
        C68042r.m213549l(interfaceC74590v, tripsUISheetToolbar.getCloseAnalytics().getClientSideAnalytics());
        C84086k.m264625d(interfaceC84103o0, null, null, new d(c20475j, null), 3, null);
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: Q */
    public static final Unit m191659Q(Function0 function0, EGDSToolBarActionItem it) {
        Intrinsics.checkNotNullParameter(it, "it");
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: R */
    public static final Unit m191660R(Modifier modifier, TripsUISheetToolbar tripsUISheetToolbar, TripsUIButton tripsUIButton, C20475j c20475j, Function0 function0, Function0 function02, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m191657O(modifier, tripsUISheetToolbar, tripsUIButton, c20475j, function0, function02, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: S */
    public static final void m191661S(UIGraphicFragment uIGraphicFragment, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final UIGraphicFragment uIGraphicFragment2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1675278007);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(uIGraphicFragment) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            uIGraphicFragment2 = uIGraphicFragment;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1675278007, i15, -1, "com.eg.shareduicomponents.trips.tripItinerary.SheetGraphic (TripItineraryBuilderPreferencesSheet.kt:318)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            interfaceC3048aMo12172C.mo12271u(-1923318709);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: pw2.i0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C61357c1.m191662T((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            uIGraphicFragment2 = uIGraphicFragment;
            C58349o.m182600k(C2043r1.m7587v(C77028m.m241497e(companion, true, (Function1) objMo12199O), C18518c.f60317a.m48444q4(interfaceC3048aMo12172C, C18518c.f60318b)), false, uIGraphicFragment2, interfaceC3048aMo12172C, (i15 << 6) & 896, 2);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: pw2.j0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C61357c1.m191663U(uIGraphicFragment2, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: T */
    public static final Unit m191662T(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241675z(semantics);
        return Unit.f159932a;
    }

    /* renamed from: U */
    public static final Unit m191663U(UIGraphicFragment uIGraphicFragment, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m191661S(uIGraphicFragment, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: V */
    public static final void m191664V(final TripsUIItineraryBuilderPreferencesSheet tripsUIItineraryBuilderPreferencesSheet, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1827237128);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(tripsUIItineraryBuilderPreferencesSheet) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1827237128, i15, -1, "com.eg.shareduicomponents.trips.tripItinerary.SheetHeading (TripItineraryBuilderPreferencesSheet.kt:328)");
            }
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C18400a1.m45686b(tripsUIItineraryBuilderPreferencesSheet.getPrimary(), AbstractC52077e.f.f208203b, C1998d1.m7352o(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b), 7, null), null, false, null, null, 0, interfaceC3048a2, AbstractC52077e.f.f208212k << 3, 248);
            Iterator<T> it = tripsUIItineraryBuilderPreferencesSheet.m235471e().iterator();
            while (it.hasNext()) {
                InterfaceC3048a interfaceC3048a3 = interfaceC3048a2;
                C18465v0.m46468a((String) it.next(), new AbstractC52073a.c(null, null, 0, null, 15, null), null, 0, 0, null, interfaceC3048a3, AbstractC52073a.c.f208127f << 3, 60);
                interfaceC3048a2 = interfaceC3048a3;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: pw2.l0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C61357c1.m191665W(tripsUIItineraryBuilderPreferencesSheet, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: W */
    public static final Unit m191665W(TripsUIItineraryBuilderPreferencesSheet tripsUIItineraryBuilderPreferencesSheet, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m191664V(tripsUIItineraryBuilderPreferencesSheet, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: X */
    public static final void m191666X(final Modifier modifier, final TripsUIPrimaryButton tripsUIPrimaryButton, final boolean z14, final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1544083307);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(tripsUIPrimaryButton) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 2048 : 1024;
        }
        int i16 = i15;
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1544083307, i16, -1, "com.eg.shareduicomponents.trips.tripItinerary.SubmitButton (TripItineraryBuilderPreferencesSheet.kt:451)");
            }
            final InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U()));
            if (tripsUIPrimaryButton != null) {
                InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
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
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
                if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
                C2044s c2044s = C2044s.f10280a;
                C2809s0.m11172a(null, 0L, 0.0f, 0.0f, interfaceC3048aMo12172C, 0, 15);
                Modifier modifierM7573h = C2043r1.m7573h(C3519q2.m15206a(Modifier.INSTANCE, "submitButton"), 0.0f, 1, null);
                C18518c c18518c = C18518c.f60317a;
                int i17 = C18518c.f60318b;
                Modifier modifierM7351n = C1998d1.m7351n(modifierM7573h, c18518c.m48144E5(interfaceC3048aMo12172C, i17), c18518c.m48120B5(interfaceC3048aMo12172C, i17), c18518c.m48144E5(interfaceC3048aMo12172C, i17), c18518c.m48120B5(interfaceC3048aMo12172C, i17));
                boolean z15 = !z14;
                AbstractC82441k.Primary primary = new AbstractC82441k.Primary(EnumC82438h.f340253g);
                String strM191638C0 = m191638C0(tripsUIPrimaryButton);
                if (strM191638C0 == null) {
                    strM191638C0 = "";
                }
                EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(primary, null, strM191638C0, false, z15, false, null, 106, null);
                interfaceC3048aMo12172C.mo12271u(75413861);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(interfaceC74590vM234673a) | interfaceC3048aMo12172C.mo12203Q(tripsUIPrimaryButton) | ((i16 & 7168) == 2048);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: pw2.y0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C61357c1.m191667Y(interfaceC74590vM234673a, tripsUIPrimaryButton, function0);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                EGDSButtonKt.m45617f(eGDSButtonAttributes, (Function0) objMo12199O, modifierM7351n, null, interfaceC3048aMo12172C, 0, 8);
                interfaceC3048a2 = interfaceC3048aMo12172C;
                interfaceC3048a2.mo12244l();
            } else {
                interfaceC3048a2 = interfaceC3048aMo12172C;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: pw2.z0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C61357c1.m191668Z(modifier, tripsUIPrimaryButton, z14, function0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: Y */
    public static final Unit m191667Y(InterfaceC74590v interfaceC74590v, TripsUIPrimaryButton tripsUIPrimaryButton, Function0 function0) {
        C84037a.m264407d(interfaceC74590v, m191718y0(tripsUIPrimaryButton), null, null, 6, null);
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: Z */
    public static final Unit m191668Z(Modifier modifier, TripsUIPrimaryButton tripsUIPrimaryButton, boolean z14, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m191666X(modifier, tripsUIPrimaryButton, z14, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: a0 */
    public static final void m191670a0(Modifier modifier, @NotNull final C20475j bottomSheetDialogHelper, @NotNull final TripsUIItineraryBuilderPreferencesSheet sheet, @NotNull final Function0<Unit> onDismiss, @NotNull final Function1<? super List<? extends AbstractC74249l0<?>>, Unit> onResult, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        final Modifier modifier3;
        Intrinsics.checkNotNullParameter(bottomSheetDialogHelper, "bottomSheetDialogHelper");
        Intrinsics.checkNotNullParameter(sheet, "sheet");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        Intrinsics.checkNotNullParameter(onResult, "onResult");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1421104399);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
            modifier2 = modifier;
        } else if ((i14 & 6) == 0) {
            modifier2 = modifier;
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier2) ? 4 : 2) | i14;
        } else {
            modifier2 = modifier;
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(bottomSheetDialogHelper) : interfaceC3048aMo12172C.mo12203Q(bottomSheetDialogHelper) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(sheet) ? 256 : 128;
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onDismiss) ? 2048 : 1024;
        }
        if ((i15 & 16) != 0) {
            i16 |= 24576;
        } else if ((i14 & 24576) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onResult) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i16 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier2;
        } else {
            Modifier modifierM15206a = i17 != 0 ? C3519q2.m15206a(Modifier.INSTANCE, "TripItineraryBuilderPreferencesSheet") : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(1421104399, i16, -1, "com.eg.shareduicomponents.trips.tripItinerary.TripItineraryBuilderPreferencesSheet (TripItineraryBuilderPreferencesSheet.kt:93)");
            }
            interfaceC3048aMo12172C.mo12271u(826205306);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = m191648H0(sheet.m235469c());
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final SnapshotStateList snapshotStateList = (SnapshotStateList) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(826208192);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = C53513x2.m167685f(m191636B0(sheet.getTextArea()).getValue(), null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(826211363);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = C53493s2.m167617d(new Function0() { // from class: pw2.b0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C61357c1.m191684h0(snapshotStateList, interfaceC53449i1);
                    }
                });
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            InterfaceC53426d3 interfaceC53426d3 = (InterfaceC53426d3) objMo12199O3;
            interfaceC3048aMo12172C.mo12262r();
            TripsUICreateTripItineraryTemplatePrimer tripsUICreateTripItineraryTemplatePrimerM191642E0 = m191642E0(sheet);
            String tripId = tripsUICreateTripItineraryTemplatePrimerM191642E0 != null ? tripsUICreateTripItineraryTemplatePrimerM191642E0.getTripId() : null;
            if (tripId == null) {
                tripId = "";
            }
            TripsUICreateTripItineraryTemplatePrimer tripsUICreateTripItineraryTemplatePrimerM191642E02 = m191642E0(sheet);
            Integer pollingInterval = tripsUICreateTripItineraryTemplatePrimerM191642E02 != null ? tripsUICreateTripItineraryTemplatePrimerM191642E02.getPollingInterval() : null;
            int i18 = i16;
            TripsUIToast tripsUIToastM191634A0 = m191634A0(sheet);
            TripsUIItineraryPreferencesInput tripsUIItineraryPreferencesInputM191686i0 = m191686i0(interfaceC53426d3);
            interfaceC3048aMo12172C.mo12271u(826232359);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O4 == companion.m12453a()) {
                objMo12199O4 = new Function0() { // from class: pw2.m0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C61357c1.m191688j0();
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            interfaceC3048aMo12172C.mo12262r();
            int i19 = i18 << 6;
            InterfaceC78415a interfaceC78415aM25206a = C5461b.m25206a(tripId, pollingInterval, tripsUIToastM191634A0, "TripItineraryView", tripsUIItineraryPreferencesInputM191686i0, (Function0) objMo12199O4, onResult, interfaceC3048aMo12172C, (i19 & 3670016) | 199680, 0);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            interfaceC3048aMo12172C.mo12271u(826235882);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(interfaceC78415aM25206a);
            Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O5 == companion.m12453a()) {
                e eVar = m191642E0(sheet) != null ? new e(interfaceC78415aM25206a) : null;
                interfaceC3048aMo12172C.mo12187I(eVar);
                objMo12199O5 = eVar;
            }
            e eVar2 = (e) objMo12199O5;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(826243852);
            Object objMo12199O6 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O6 == companion.m12453a()) {
                objMo12199O6 = new Function0() { // from class: pw2.s0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C61357c1.m191672b0(snapshotStateList, interfaceC53449i1);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O6);
            }
            Function0 function0 = (Function0) objMo12199O6;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(826248302);
            Object objMo12199O7 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O7 == companion.m12453a()) {
                objMo12199O7 = new Function3() { // from class: pw2.t0
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return C61357c1.m191674c0(snapshotStateList, ((Integer) obj).intValue(), (String) obj2, (String) obj3);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O7);
            }
            Function3 function3 = (Function3) objMo12199O7;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(826260942);
            Object objMo12199O8 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O8 == companion.m12453a()) {
                objMo12199O8 = new Function1() { // from class: pw2.u0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C61357c1.m191676d0(interfaceC53449i1, (String) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O8);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifier4 = modifierM15206a;
            m191647H(modifier4, bottomSheetDialogHelper, sheet, m191680f0(interfaceC53449i1), (Function1) objMo12199O8, onDismiss, eVar2, function0, function3, interfaceC3048aMo12172C, (i18 & 896) | (i18 & 14) | 113270784 | (C20475j.f70343e << 3) | (i18 & 112) | (i19 & 458752), 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier3 = modifier4;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: pw2.v0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C61357c1.m191678e0(modifier3, bottomSheetDialogHelper, sheet, onDismiss, onResult, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: b0 */
    public static final Unit m191672b0(SnapshotStateList snapshotStateList, InterfaceC53449i1 interfaceC53449i1) {
        m191682g0(interfaceC53449i1, null);
        snapshotStateList.clear();
        return Unit.f159932a;
    }

    /* renamed from: c0 */
    public static final Unit m191674c0(SnapshotStateList snapshotStateList, int i14, String name, String value) {
        Object next;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(value, "value");
        Iterator<T> it = snapshotStateList.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            TripsUIItineraryPreferenceInput tripsUIItineraryPreferenceInput = (TripsUIItineraryPreferenceInput) next;
            if (Intrinsics.m123810e(tripsUIItineraryPreferenceInput.getText(), name) && Intrinsics.m123810e(tripsUIItineraryPreferenceInput.getUrn(), value)) {
                break;
            }
        }
        TripsUIItineraryPreferenceInput tripsUIItineraryPreferenceInput2 = (TripsUIItineraryPreferenceInput) next;
        if (tripsUIItineraryPreferenceInput2 != null) {
            snapshotStateList.remove(tripsUIItineraryPreferenceInput2);
        } else {
            snapshotStateList.add(new TripsUIItineraryPreferenceInput(name, value));
        }
        return Unit.f159932a;
    }

    /* renamed from: d0 */
    public static final Unit m191676d0(InterfaceC53449i1 interfaceC53449i1, String inputText) {
        Intrinsics.checkNotNullParameter(inputText, "inputText");
        m191682g0(interfaceC53449i1, inputText);
        return Unit.f159932a;
    }

    /* renamed from: e0 */
    public static final Unit m191678e0(Modifier modifier, C20475j c20475j, TripsUIItineraryBuilderPreferencesSheet tripsUIItineraryBuilderPreferencesSheet, Function0 function0, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m191670a0(modifier, c20475j, tripsUIItineraryBuilderPreferencesSheet, function0, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: f0 */
    public static final String m191680f0(InterfaceC53449i1<String> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: g0 */
    public static final void m191682g0(InterfaceC53449i1<String> interfaceC53449i1, String str) {
        interfaceC53449i1.setValue(str);
    }

    /* renamed from: h0 */
    public static final TripsUIItineraryPreferencesInput m191684h0(SnapshotStateList snapshotStateList, InterfaceC53449i1 interfaceC53449i1) {
        return new TripsUIItineraryPreferencesInput(AbstractC46506w0.INSTANCE.m146519c(m191680f0(interfaceC53449i1)), snapshotStateList.isEmpty() ? AbstractC46506w0.INSTANCE.m146517a() : AbstractC46506w0.INSTANCE.m146518b(snapshotStateList));
    }

    /* renamed from: i0 */
    public static final TripsUIItineraryPreferencesInput m191686i0(InterfaceC53426d3<TripsUIItineraryPreferencesInput> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* renamed from: j0 */
    public static final Unit m191688j0() {
        return Unit.f159932a;
    }

    /* renamed from: u0 */
    public static final TripsUIPrimaryButton m191710u0(TripsUIItineraryBuilderPreferencesSheet tripsUIItineraryBuilderPreferencesSheet) {
        TripsUIItineraryBuilderPreferencesSubmitButton tripsUIItineraryBuilderPreferencesSubmitButton;
        TripsUIItineraryBuilderPreferencesSubmitButton.Button button;
        TripsUIItineraryBuilderPreferencesSheet.SubmitButton submitButton = tripsUIItineraryBuilderPreferencesSheet.getSubmitButton();
        if (submitButton == null || (tripsUIItineraryBuilderPreferencesSubmitButton = submitButton.getTripsUIItineraryBuilderPreferencesSubmitButton()) == null || (button = tripsUIItineraryBuilderPreferencesSubmitButton.getButton()) == null) {
            return null;
        }
        return button.getTripsUIPrimaryButton();
    }

    /* renamed from: v0 */
    public static final TripsUIButton m191712v0(TripsUIItineraryBuilderPreferencesSheet.Toolbar toolbar) {
        TripsUITertiaryButton tripsUITertiaryButton;
        TripsUIItineraryBuilderPreferencesSheetToolbar.ClearButton clearButton = toolbar.getTripsUIItineraryBuilderPreferencesSheetToolbar().getClearButton();
        if (clearButton == null || (tripsUITertiaryButton = clearButton.getTripsUITertiaryButton()) == null) {
            return null;
        }
        return tripsUITertiaryButton.getTripsUIButton();
    }

    /* renamed from: w0 */
    public static final ClientSideAnalytics m191714w0(TripsUIItineraryBuilderPreferencesSheet.TextArea textArea) {
        TripsUIItineraryBuilderPreferencesTextArea.Analytics analytics = textArea.getTripsUIItineraryBuilderPreferencesTextArea().getAnalytics();
        if (analytics != null) {
            return analytics.getClientSideAnalytics();
        }
        return null;
    }

    /* renamed from: x0 */
    public static final UisPrimeClientSideAnalytics m191716x0(TripsUIButton tripsUIButton) {
        TripsUIButton.ClickAnalytics clickAnalytics = tripsUIButton.getClickAnalytics();
        if (clickAnalytics != null) {
            return clickAnalytics.getUisPrimeClientSideAnalytics();
        }
        return null;
    }

    /* renamed from: y0 */
    public static final UisPrimeClientSideAnalytics m191718y0(TripsUIPrimaryButton tripsUIPrimaryButton) {
        return m191716x0(tripsUIPrimaryButton.getTripsUIButton());
    }

    /* renamed from: z */
    public static final void m191719z(final TripsUIItineraryBuilderPreferencesSheet tripsUIItineraryBuilderPreferencesSheet, final String str, final String str2, final Function1<? super String, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-395249359);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(tripsUIItineraryBuilderPreferencesSheet) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str2) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-395249359, i15, -1, "com.eg.shareduicomponents.trips.tripItinerary.AdditionalInfoTextArea (TripItineraryBuilderPreferencesSheet.kt:401)");
            }
            final InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U()));
            String strM191640D0 = m191640D0(tripsUIItineraryBuilderPreferencesSheet.getTextArea());
            interfaceC3048aMo12172C.mo12271u(645269553);
            if (strM191640D0 == null) {
                i16 = 2048;
            } else {
                i16 = 2048;
                C18465v0.m46468a(strM191640D0, new AbstractC52073a.c(null, null, 0, null, 15, null), C1998d1.m7352o(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48128C5(interfaceC3048aMo12172C, C18518c.f60318b), 7, null), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.c.f208127f << 3, 56);
                Unit unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            if (m191636B0(tripsUIItineraryBuilderPreferencesSheet.getTextArea()).getReadOnly() && (str == null || str.length() == 0)) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: pw2.n0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C61357c1.m191633A(tripsUIItineraryBuilderPreferencesSheet, str, str2, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "interestTestArea");
            interfaceC3048aMo12172C.mo12271u(645283226);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(tripsUIItineraryBuilderPreferencesSheet);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: pw2.o0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C61357c1.m191635B(tripsUIItineraryBuilderPreferencesSheet, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241498f = C77028m.m241498f(modifierM15206a, false, (Function1) objMo12199O, 1, null);
            interfaceC3048aMo12172C.mo12271u(645287380);
            boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(interfaceC74590vM234673a) | interfaceC3048aMo12172C.mo12203Q(tripsUIItineraryBuilderPreferencesSheet);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function1() { // from class: pw2.p0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C61357c1.m191637C(interfaceC74590vM234673a, tripsUIItineraryBuilderPreferencesSheet, (InterfaceC3114f0) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM12936a = C3107c.m12936a(modifierM241498f, (Function1) objMo12199O2);
            InterfaceC64044a.b bVar = InterfaceC64044a.b.f255411a;
            String placeholder = m191636B0(tripsUIItineraryBuilderPreferencesSheet.getTextArea()).getPlaceholder();
            Integer minRows = m191636B0(tripsUIItineraryBuilderPreferencesSheet.getTextArea()).getMinRows();
            int iIntValue = minRows != null ? minRows.intValue() : 1;
            Integer maxRows = m191636B0(tripsUIItineraryBuilderPreferencesSheet.getTextArea()).getMaxRows();
            int iIntValue2 = maxRows != null ? maxRows.intValue() : 4;
            EGDSTextAreaValidation eGDSTextAreaValidationM60621a = C20689a.m60621a(m191636B0(tripsUIItineraryBuilderPreferencesSheet.getTextArea()).m87594l());
            boolean readOnly = m191636B0(tripsUIItineraryBuilderPreferencesSheet.getTextArea()).getReadOnly();
            Integer numValueOf = Integer.valueOf(iIntValue2);
            interfaceC3048aMo12172C.mo12271u(645300076);
            boolean z14 = (i15 & 7168) == i16;
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O3 = new Function1() { // from class: pw2.q0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C61357c1.m191639D(function1, (String) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            C75355b.m236223b("", modifierM12936a, str, placeholder, str2, eGDSTextAreaValidationM60621a, readOnly, false, false, numValueOf, iIntValue, bVar, (Function1) objMo12199O3, interfaceC3048aMo12172C, ((i15 << 6) & 57344) | ((i15 << 3) & 896) | 100663302 | (EGDSTextAreaValidation.f272800f << 15), InterfaceC64044a.b.f255412b << 3, 128);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: pw2.r0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C61357c1.m191641E(tripsUIItineraryBuilderPreferencesSheet, str, str2, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: z0 */
    public static final boolean m191720z0(TripsUIPrimaryButton tripsUIPrimaryButton) {
        return tripsUIPrimaryButton.getTripsUIButton().getDisabled();
    }
}
