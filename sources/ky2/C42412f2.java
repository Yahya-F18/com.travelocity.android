package ky2;

import android.content.res.Resources;
import androidx.compose.foundation.C1965l;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.material.C2738f2;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.focus.InterfaceC3114f0;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.constraintlayout.compose.C3660f;
import androidx.constraintlayout.compose.C3662g;
import androidx.constraintlayout.compose.C3673l0;
import androidx.constraintlayout.compose.C3679o0;
import androidx.constraintlayout.compose.ConstraintLayoutScope;
import androidx.constraintlayout.compose.InterfaceC3661f0;
import androidx.constraintlayout.compose.InterfaceC3681p0;
import androidx.constraintlayout.compose.InterfaceC3691y;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.searchresults.helpers.TripsIconAnimationConstants;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.p063eg.clickstream.serde.Key;
import du3.C23268a;
import fz2.C28628h;
import ix2.AbstractC35723f;
import ix2.AbstractC35730m;
import ix2.ClientSideAttributes;
import ix2.EnumC35718a;
import ix2.EnumC35727j;
import ix2.InterfaceC35731n;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.AbstractC21010a;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C76886c;
import kotlin.C76914j;
import kotlin.C76927m0;
import kotlin.C76956u0;
import kotlin.C90401f;
import kotlin.EnumC76908h1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.collections.C41076s;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import md3.AbstractC52073a;
import md3.EnumC52075c;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p166d2.TextFieldValue;
import p226f1.InterfaceC26244f;
import p396l2.C42759h;
import p607t1.C71323b;
import p659v1.C77024i;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p724x1.C81433t0;
import re.VacAnalyticsFragment;
import re.VirtualAgentControlButtonFragment;
import vx2.AbstractC78518i0;
import vx2.C78532p0;
import vx2.VacChatFooterData;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: VacChatFooter.kt */
@Metadata(m122959d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u0007\n\u0002\b\u0002\u001aÚ\u0001\u0010\u001b\u001a\u00020\f2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0014\b\u0002\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n2!\u0010\u0012\u001a\u001d\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\f0\n2@\b\u0002\u0010\u0017\u001a:\u0012\u0015\u0012\u0013\u0018\u00010\u000b¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0014\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u00150\u0007¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0016\u0012\u0004\u0012\u00020\f0\u00132\u000e\b\u0002\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u00042\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0004H\u0001¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u001d\u0010\u001f\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u001f\u0010 \u001a\u0015\u0010!\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b!\u0010\"\u001a]\u0010'\u001a\u00020\f2\u0006\u0010#\u001a\u00020\u00052!\u0010%\u001a\u001d\u0012\u0013\u0012\u00110\u0018¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b($\u0012\u0004\u0012\u00020\f0\n2!\u0010&\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(&\u0012\u0004\u0012\u00020\f0\nH\u0007¢\u0006\u0004\b'\u0010(\u001a\u0083\u0001\u00103\u001a\u00020\f2\u0006\u0010)\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010+\u001a\u00020*2!\u0010.\u001a\u001d\u0012\u0013\u0012\u00110,¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(-\u0012\u0004\u0012\u00020\f0\n2!\u00100\u001a\u001d\u0012\u0013\u0012\u00110/¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(-\u0012\u0004\u0012\u00020\f0\n2\f\u00102\u001a\b\u0012\u0004\u0012\u00020\f012\u0006\u0010\u0006\u001a\u00020\u0005H\u0007¢\u0006\u0004\b3\u00104\u001a5\u00106\u001a\u00020\f2\u0006\u00105\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\f\u00102\u001a\b\u0012\u0004\u0012\u00020\f01H\u0007¢\u0006\u0004\b6\u00107\u001aJ\u00108\u001a\u00020\f2\u0006\u00105\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022!\u0010%\u001a\u001d\u0012\u0013\u0012\u00110\u0018¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b($\u0012\u0004\u0012\u00020\f0\nH\u0007¢\u0006\u0004\b8\u00109\u001a7\u0010:\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u000b2\f\u00102\u001a\b\u0012\u0004\u0012\u00020\f012\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u0001¢\u0006\u0004\b:\u0010;\u001a\u0088\u0001\u0010?\u001a\u00020\f2\u0006\u0010<\u001a\u00020\u000b2\u0006\u0010=\u001a\u00020\u000b2\u0006\u0010>\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072!\u0010\u0012\u001a\u001d\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\f0\n2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0004H\u0001¢\u0006\u0004\b?\u0010@\u001a+\u0010A\u001a\u00020\f2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00042\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u0004H\u0007¢\u0006\u0004\bA\u0010B¨\u0006E²\u0006\f\u00105\u001a\u00020\u000b8\nX\u008a\u0084\u0002²\u0006\u000e\u0010&\u001a\u00020\u00058\n@\nX\u008a\u008e\u0002²\u0006\f\u0010D\u001a\u00020C8\nX\u008a\u0084\u0002²\u0006\u000e\u0010#\u001a\u00020\u00058\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lvx2/j0;", "data", "Landroidx/compose/ui/Modifier;", "modifier", "Ln0/i1;", "", "enabled", "", "Lwb/o1$a;", "popupItems", "Lkotlin/Function1;", "", "", "sendMessage", "Lvx2/i0;", "Lkotlin/ParameterName;", "name", Key.EVENTS, "vacChatEventsCallback", "Lkotlin/Function2;", "id", "Landroid/net/Uri;", "files", "uploadFiles", "Ld2/q0;", "input", "errorMessage", "T", "(Lvx2/j0;Landroidx/compose/ui/Modifier;Ln0/i1;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Ln0/i1;Ln0/i1;Landroidx/compose/runtime/a;II)V", "Lix2/n;", "tracker", "i0", "(Lix2/n;Lvx2/j0;)V", "h0", "(Lix2/n;)V", "startVoiceRecognition", "inputValue", "updateInput", "isRecording", "Q", "(ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "attachmentId", "", "screenWidth", "", "value", "updateInputWidth", "Ll2/h;", "updateInputStartPadding", "Lkotlin/Function0;", "onClick", "y", "(Ljava/lang/String;Landroidx/compose/ui/Modifier;ILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;ZLandroidx/compose/runtime/a;I)V", "buttonId", "M", "(Ljava/lang/String;ZLandroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "B", "(Ljava/lang/String;ZLandroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "a0", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZLandroidx/compose/runtime/a;II)V", PillElement.JSON_PROPERTY_LABEL, "placeholder", "disabledPlaceholder", "c0", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/Modifier;Ln0/i1;ZLjava/util/List;Lkotlin/jvm/functions/Function1;Ln0/i1;Landroidx/compose/runtime/a;II)V", "w", "(Ln0/i1;Ln0/i1;Landroidx/compose/runtime/a;I)V", "", "rippleRadius", "virtual-agent_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ky2.f2 */
/* loaded from: classes2.dex */
public final class C42412f2 {

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ky2.f2$a */
    public static final class a extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3673l0 f168237d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C3673l0 c3673l0) {
            super(1);
            this.f168237d = c3673l0;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C3679o0.m15752a(semantics, this.f168237d);
        }
    }

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ky2.f2$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f168238d;

        /* renamed from: e */
        public final /* synthetic */ ConstraintLayoutScope f168239e;

        /* renamed from: f */
        public final /* synthetic */ Function0 f168240f;

        /* renamed from: g */
        public final /* synthetic */ String f168241g;

        /* renamed from: h */
        public final /* synthetic */ int f168242h;

        /* renamed from: i */
        public final /* synthetic */ C2738f2 f168243i;

        /* renamed from: j */
        public final /* synthetic */ InterfaceC84103o0 f168244j;

        /* renamed from: k */
        public final /* synthetic */ InterfaceC35731n f168245k;

        /* renamed from: l */
        public final /* synthetic */ VacChatFooterData f168246l;

        /* renamed from: m */
        public final /* synthetic */ InterfaceC53449i1 f168247m;

        /* renamed from: n */
        public final /* synthetic */ Ref.FloatRef f168248n;

        /* renamed from: o */
        public final /* synthetic */ Ref.DoubleRef f168249o;

        /* renamed from: p */
        public final /* synthetic */ InterfaceC53449i1 f168250p;

        /* renamed from: q */
        public final /* synthetic */ List f168251q;

        /* renamed from: r */
        public final /* synthetic */ Function1 f168252r;

        /* renamed from: s */
        public final /* synthetic */ InterfaceC53449i1 f168253s;

        /* renamed from: t */
        public final /* synthetic */ C28628h f168254t;

        /* renamed from: u */
        public final /* synthetic */ Function1 f168255u;

        /* renamed from: v */
        public final /* synthetic */ InterfaceC53426d3 f168256v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(ConstraintLayoutScope constraintLayoutScope, int i14, Function0 function0, String str, int i15, C2738f2 c2738f2, InterfaceC84103o0 interfaceC84103o0, InterfaceC35731n interfaceC35731n, VacChatFooterData vacChatFooterData, InterfaceC53449i1 interfaceC53449i1, Ref.FloatRef floatRef, Ref.DoubleRef doubleRef, InterfaceC53449i1 interfaceC53449i12, List list, Function1 function1, InterfaceC53449i1 interfaceC53449i13, C28628h c28628h, Function1 function12, InterfaceC53426d3 interfaceC53426d3) {
            super(2);
            this.f168239e = constraintLayoutScope;
            this.f168240f = function0;
            this.f168241g = str;
            this.f168242h = i15;
            this.f168243i = c2738f2;
            this.f168244j = interfaceC84103o0;
            this.f168245k = interfaceC35731n;
            this.f168246l = vacChatFooterData;
            this.f168247m = interfaceC53449i1;
            this.f168248n = floatRef;
            this.f168249o = doubleRef;
            this.f168250p = interfaceC53449i12;
            this.f168251q = list;
            this.f168252r = function1;
            this.f168253s = interfaceC53449i13;
            this.f168254t = c28628h;
            this.f168255u = function12;
            this.f168256v = interfaceC53426d3;
            this.f168238d = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            String str;
            Modifier modifier;
            if (((i14 & 11) ^ 2) == 0 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            int helpersHashCode = this.f168239e.getHelpersHashCode();
            this.f168239e.mo15579m();
            ConstraintLayoutScope constraintLayoutScope = this.f168239e;
            interfaceC3048a.mo12271u(-550346570);
            ConstraintLayoutScope.C3648a c3648aM15582q = constraintLayoutScope.m15582q();
            C3662g c3662gM15583a = c3648aM15582q.m15583a();
            C3662g c3662gM15584b = c3648aM15582q.m15584b();
            C3662g c3662gM15585c = c3648aM15582q.m15585c();
            Modifier.Companion companion = Modifier.INSTANCE;
            interfaceC3048a.mo12271u(259342422);
            boolean zMo12268t = interfaceC3048a.mo12268t(c3662gM15584b);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new i(c3662gM15584b);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM15580o = constraintLayoutScope.m15580o(companion, c3662gM15583a, (Function1) objMo12199O);
            String str2 = this.f168241g;
            int i15 = this.f168242h;
            c cVar = new c(this.f168249o);
            d dVar = new d(this.f168248n);
            interfaceC3048a.mo12271u(259359281);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f168243i) | interfaceC3048a.mo12203Q(this.f168244j) | interfaceC3048a.mo12203Q(this.f168245k) | interfaceC3048a.mo12203Q(this.f168246l);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                str = str2;
                modifier = modifierM15580o;
                objMo12199O2 = new e(this.f168243i, this.f168244j, this.f168245k, this.f168246l);
                interfaceC3048a.mo12187I(objMo12199O2);
            } else {
                str = str2;
                modifier = modifierM15580o;
            }
            interfaceC3048a.mo12262r();
            C42412f2.m133617y(str, modifier, i15, cVar, dVar, (Function0) objMo12199O2, ((Boolean) this.f168247m.getValue()).booleanValue(), interfaceC3048a, 0);
            String label = this.f168246l.getLabel();
            String placeholder = this.f168246l.getPlaceholder();
            String disabledInputPlaceholder = this.f168246l.getDisabledInputPlaceholder();
            interfaceC3048a.mo12271u(259380338);
            boolean zMo12268t2 = interfaceC3048a.mo12268t(this.f168241g) | interfaceC3048a.mo12268t(c3662gM15583a) | interfaceC3048a.mo12268t(c3662gM15585c);
            Object objMo12199O3 = interfaceC3048a.mo12199O();
            if (zMo12268t2 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O3 = new f(this.f168241g, c3662gM15583a, c3662gM15585c);
                interfaceC3048a.mo12187I(objMo12199O3);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM15580o2 = constraintLayoutScope.m15580o(companion, c3662gM15584b, (Function1) objMo12199O3);
            float f14 = this.f168248n.f160325d;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            C42412f2.m133589c0(label, placeholder, disabledInputPlaceholder, C2043r1.m7559C(C1998d1.m7352o(modifierM15580o2, f14, c18518c.m48183J4(interfaceC3048a, i16), 0.0f, c18518c.m48183J4(interfaceC3048a, i16), 4, null), 0.0f, C42759h.m134762p((float) this.f168249o.f160324d), 1, null), this.f168250p, ((Boolean) this.f168247m.getValue()).booleanValue(), this.f168251q, this.f168252r, this.f168253s, interfaceC3048a, 0, 0);
            interfaceC3048a.mo12271u(259407314);
            boolean zMo12268t3 = interfaceC3048a.mo12268t(c3662gM15584b);
            Object objMo12199O4 = interfaceC3048a.mo12199O();
            if (zMo12268t3 || objMo12199O4 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O4 = new j(c3662gM15584b);
                interfaceC3048a.mo12187I(objMo12199O4);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM15580o3 = constraintLayoutScope.m15580o(companion, c3662gM15585c, (Function1) objMo12199O4);
            if (Intrinsics.m123810e(C42412f2.m133579V(this.f168256v), this.f168246l.getMicrophone()) && ((TextFieldValue) this.f168250p.getValue()).m62133h().length() == 0) {
                interfaceC3048a.mo12271u(-548091631);
                String strM133579V = C42412f2.m133579V(this.f168256v);
                boolean zBooleanValue = ((Boolean) this.f168247m.getValue()).booleanValue();
                interfaceC3048a.mo12271u(259419859);
                boolean zMo12268t4 = interfaceC3048a.mo12268t(this.f168250p);
                Object objMo12199O5 = interfaceC3048a.mo12199O();
                if (zMo12268t4 || objMo12199O5 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O5 = new g(this.f168250p);
                    interfaceC3048a.mo12187I(objMo12199O5);
                }
                interfaceC3048a.mo12262r();
                C42412f2.m133559B(strM133579V, zBooleanValue, modifierM15580o3, (Function1) objMo12199O5, interfaceC3048a, 0);
                interfaceC3048a.mo12262r();
            } else {
                interfaceC3048a.mo12271u(-547838361);
                String strM133579V2 = C42412f2.m133579V(this.f168256v);
                boolean zBooleanValue2 = (StringsKt.m130339n0(((TextFieldValue) this.f168250p.getValue()).m62133h()) || ((CharSequence) this.f168253s.getValue()).length() > 0) ? false : ((Boolean) this.f168247m.getValue()).booleanValue();
                interfaceC3048a.mo12271u(259431239);
                boolean zMo12203Q2 = interfaceC3048a.mo12203Q(this.f168254t) | interfaceC3048a.mo12268t(this.f168250p) | interfaceC3048a.mo12268t(this.f168255u) | interfaceC3048a.mo12268t(this.f168252r);
                Object objMo12199O6 = interfaceC3048a.mo12199O();
                if (zMo12203Q2 || objMo12199O6 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O6 = new h(this.f168254t, this.f168250p, this.f168255u, this.f168252r);
                    interfaceC3048a.mo12187I(objMo12199O6);
                }
                interfaceC3048a.mo12262r();
                C42412f2.m133570M(strM133579V2, zBooleanValue2, modifierM15580o3, (Function0) objMo12199O6, interfaceC3048a, 0);
                interfaceC3048a.mo12262r();
            }
            interfaceC3048a.mo12262r();
            if (this.f168239e.getHelpersHashCode() != helpersHashCode) {
                this.f168240f.invoke();
            }
        }
    }

    /* compiled from: VacChatFooter.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ky2.f2$c */
    public static final class c implements Function1<Double, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Ref.DoubleRef f168257d;

        public c(Ref.DoubleRef doubleRef) {
            this.f168257d = doubleRef;
        }

        /* renamed from: a */
        public final void m133619a(double d14) {
            this.f168257d.f160324d = d14;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Double d14) {
            m133619a(d14.doubleValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: VacChatFooter.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ky2.f2$d */
    public static final class d implements Function1<C42759h, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Ref.FloatRef f168258d;

        public d(Ref.FloatRef floatRef) {
            this.f168258d = floatRef;
        }

        /* renamed from: a */
        public final void m133620a(float f14) {
            this.f168258d.f160325d = f14;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C42759h c42759h) {
            m133620a(c42759h.m134769v());
            return Unit.f159932a;
        }
    }

    /* compiled from: VacChatFooter.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ky2.f2$e */
    public static final class e implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ C2738f2 f168259d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC84103o0 f168260e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC35731n f168261f;

        /* renamed from: g */
        public final /* synthetic */ VacChatFooterData f168262g;

        /* compiled from: VacChatFooter.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.virtualAgent.chatbot.ui.VacChatFooterKt$VacChatFooter$4$3$1$1", m123675f = "VacChatFooter.kt", m123676l = {ModuleDescriptor.MODULE_VERSION}, m123677m = "invokeSuspend")
        /* renamed from: ky2.f2$e$a */
        public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f168263d;

            /* renamed from: e */
            public final /* synthetic */ C2738f2 f168264e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C2738f2 c2738f2, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f168264e = c2738f2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f168264e, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f168263d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    C2738f2 c2738f2 = this.f168264e;
                    this.f168263d = 1;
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
                return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* compiled from: VacChatFooter.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.virtualAgent.chatbot.ui.VacChatFooterKt$VacChatFooter$4$3$1$2", m123675f = "VacChatFooter.kt", m123676l = {138}, m123677m = "invokeSuspend")
        /* renamed from: ky2.f2$e$b */
        public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f168265d;

            /* renamed from: e */
            public final /* synthetic */ C2738f2 f168266e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(C2738f2 c2738f2, Continuation<? super b> continuation) {
                super(2, continuation);
                this.f168266e = c2738f2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new b(this.f168266e, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f168265d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    C2738f2 c2738f2 = this.f168266e;
                    this.f168265d = 1;
                    if (c2738f2.m10814n(this) == objM68194g) {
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
                return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        public e(C2738f2 c2738f2, InterfaceC84103o0 interfaceC84103o0, InterfaceC35731n interfaceC35731n, VacChatFooterData vacChatFooterData) {
            this.f168259d = c2738f2;
            this.f168260e = interfaceC84103o0;
            this.f168261f = interfaceC35731n;
            this.f168262g = vacChatFooterData;
        }

        /* renamed from: a */
        public final void m133621a() {
            if (this.f168259d.m10812l()) {
                C84086k.m264625d(this.f168260e, null, null, new a(this.f168259d, null), 3, null);
            } else {
                C84086k.m264625d(this.f168260e, null, null, new b(this.f168259d, null), 3, null);
            }
            C42412f2.m133601i0(this.f168261f, this.f168262g);
            C42412f2.m133599h0(this.f168261f);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            m133621a();
            return Unit.f159932a;
        }
    }

    /* compiled from: VacChatFooter.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ky2.f2$f */
    public static final class f implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f168267d;

        /* renamed from: e */
        public final /* synthetic */ C3662g f168268e;

        /* renamed from: f */
        public final /* synthetic */ C3662g f168269f;

        public f(String str, C3662g c3662g, C3662g c3662g2) {
            this.f168267d = str;
            this.f168268e = c3662g;
            this.f168269f = c3662g2;
        }

        /* renamed from: a */
        public final void m133622a(C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            if (StringsKt.m130339n0(this.f168267d)) {
                InterfaceC3681p0.a.m15753a(constrainAs.getStart(), constrainAs.getParent().getStart(), 0.0f, 0.0f, 6, null);
            } else {
                InterfaceC3681p0.a.m15753a(constrainAs.getStart(), this.f168268e.getEnd(), 0.0f, 0.0f, 6, null);
            }
            InterfaceC3661f0.a.m15662a(constrainAs.getTop(), constrainAs.getParent().getTop(), 0.0f, 0.0f, 6, null);
            InterfaceC3681p0.a.m15753a(constrainAs.getEnd(), this.f168269f.getStart(), 0.0f, 0.0f, 6, null);
            InterfaceC3661f0.a.m15662a(constrainAs.getBottom(), constrainAs.getParent().getBottom(), 0.0f, 0.0f, 6, null);
            constrainAs.m15655v(InterfaceC3691y.INSTANCE.m15785a());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m133622a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: VacChatFooter.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ky2.f2$g */
    public static final class g implements Function1<TextFieldValue, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53449i1<TextFieldValue> f168270d;

        public g(InterfaceC53449i1<TextFieldValue> interfaceC53449i1) {
            this.f168270d = interfaceC53449i1;
        }

        /* renamed from: a */
        public final void m133623a(TextFieldValue it) {
            Intrinsics.checkNotNullParameter(it, "it");
            this.f168270d.setValue(it);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(TextFieldValue textFieldValue) {
            m133623a(textFieldValue);
            return Unit.f159932a;
        }
    }

    /* compiled from: VacChatFooter.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ky2.f2$h */
    public static final class h implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ C28628h f168271d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<TextFieldValue> f168272e;

        /* renamed from: f */
        public final /* synthetic */ Function1<String, Unit> f168273f;

        /* renamed from: g */
        public final /* synthetic */ Function1<AbstractC78518i0, Unit> f168274g;

        /* JADX WARN: Multi-variable type inference failed */
        public h(C28628h c28628h, InterfaceC53449i1<TextFieldValue> interfaceC53449i1, Function1<? super String, Unit> function1, Function1<? super AbstractC78518i0, Unit> function12) {
            this.f168271d = c28628h;
            this.f168272e = interfaceC53449i1;
            this.f168273f = function1;
            this.f168274g = function12;
        }

        /* renamed from: a */
        public final void m133624a() {
            this.f168273f.invoke(this.f168271d.m85264i(this.f168272e.getValue().m62133h()));
            this.f168272e.setValue(new TextFieldValue((String) null, 0L, (C81433t0) null, 7, (DefaultConstructorMarker) null));
            this.f168274g.invoke(new AbstractC78518i0.UserTyping(false));
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            m133624a();
            return Unit.f159932a;
        }
    }

    /* compiled from: VacChatFooter.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ky2.f2$i */
    public static final class i implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3662g f168275d;

        public i(C3662g c3662g) {
            this.f168275d = c3662g;
        }

        /* renamed from: a */
        public final void m133625a(C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            InterfaceC3681p0.a.m15753a(constrainAs.getStart(), constrainAs.getParent().getStart(), 0.0f, 0.0f, 6, null);
            InterfaceC3681p0.a.m15753a(constrainAs.getEnd(), this.f168275d.getStart(), 0.0f, 0.0f, 6, null);
            InterfaceC3661f0.a.m15662a(constrainAs.getBottom(), constrainAs.getParent().getBottom(), 0.0f, 0.0f, 6, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m133625a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: VacChatFooter.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ky2.f2$j */
    public static final class j implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3662g f168276d;

        public j(C3662g c3662g) {
            this.f168276d = c3662g;
        }

        /* renamed from: a */
        public final void m133626a(C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            InterfaceC3681p0.a.m15753a(constrainAs.getStart(), this.f168276d.getEnd(), 0.0f, 0.0f, 6, null);
            InterfaceC3681p0.a.m15753a(constrainAs.getEnd(), constrainAs.getParent().getEnd(), 0.0f, 0.0f, 6, null);
            InterfaceC3661f0.a.m15662a(constrainAs.getBottom(), constrainAs.getParent().getBottom(), 0.0f, 0.0f, 6, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m133626a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: VacChatFooter.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.virtualAgent.chatbot.ui.VacChatFooterKt$VacChatFooter$5$1$1", m123675f = "VacChatFooter.kt", m123676l = {202}, m123677m = "invokeSuspend")
    /* renamed from: ky2.f2$k */
    public static final class k extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f168277d;

        /* renamed from: e */
        public final /* synthetic */ C2738f2 f168278e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(C2738f2 c2738f2, Continuation<? super k> continuation) {
            super(2, continuation);
            this.f168278e = c2738f2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new k(this.f168278e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f168277d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C2738f2 c2738f2 = this.f168278e;
                this.f168277d = 1;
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
            return ((k) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: A */
    public static final Unit m133558A(String str, Modifier modifier, int i14, Function1 function1, Function1 function12, Function0 function0, boolean z14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m133617y(str, modifier, i14, function1, function12, function0, z14, interfaceC3048a, C53512x1.m167679a(i15 | 1));
        return Unit.f159932a;
    }

    /* renamed from: B */
    public static final void m133559B(@NotNull final String buttonId, final boolean z14, @NotNull final Modifier modifier, @NotNull final Function1<? super TextFieldValue, Unit> updateInput, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        boolean z15;
        Intrinsics.checkNotNullParameter(buttonId, "buttonId");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(updateInput, "updateInput");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1923409691);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(buttonId) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            z15 = z14;
            i15 |= interfaceC3048aMo12172C.mo12274v(z15) ? 32 : 16;
        } else {
            z15 = z14;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(updateInput) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1923409691, i15, -1, "com.eg.shareduicomponents.virtualAgent.chatbot.ui.HandleMicrophoneButton (VacChatFooter.kt:326)");
            }
            interfaceC3048aMo12172C.mo12271u(-364408423);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            final InterfaceC53426d3<Float> interfaceC53426d3M240890d = C76886c.m240890d(m133560C(interfaceC53449i1) ? 70.0f : 0.0f, C76914j.m240965e(C76914j.m240974n(1000, 0, C76927m0.m241043e(), 2, null), EnumC76908h1.Restart, 0L, 4, null), 0.0f, "ripple radius animation", null, interfaceC3048aMo12172C, (C76956u0.f312377d << 3) | 3072, 20);
            interfaceC3048aMo12172C.mo12271u(-364395559);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            final InterfaceC53449i1 interfaceC53449i12 = (InterfaceC53449i1) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            final long jM13120n = Color.m13120n(C71323b.m223039a(C18515R.color.accent__1__500, interfaceC3048aMo12172C, 0), 0.2f, 0.0f, 0.0f, 0.0f, 14, null);
            int i16 = i15 >> 6;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifier);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2024l c2024l = C2024l.f10204a;
            interfaceC3048aMo12172C.mo12271u(-86236011);
            if (m133560C(interfaceC53449i1)) {
                Modifier modifierM15206a = C3519q2.m15206a(c2024l.mo7509j(Modifier.INSTANCE), "ripple_effect");
                interfaceC3048aMo12172C.mo12271u(-86230689);
                boolean zMo12286z = interfaceC3048aMo12172C.mo12286z(jM13120n) | interfaceC3048aMo12172C.mo12268t(interfaceC53426d3M240890d);
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12286z || objMo12199O3 == companion.m12453a()) {
                    objMo12199O3 = new Function1() { // from class: ky2.m1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C42412f2.m133565H(jM13120n, interfaceC53426d3M240890d, (InterfaceC26244f) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                }
                interfaceC3048aMo12172C.mo12262r();
                C1965l.m7193a(modifierM15206a, (Function1) objMo12199O3, interfaceC3048aMo12172C, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-86223112);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O4 == companion.m12453a()) {
                objMo12199O4 = new Function0() { // from class: ky2.n1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C42412f2.m133566I(interfaceC53449i12);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            Function0 function0 = (Function0) objMo12199O4;
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM7348k = C1998d1.m7348k(modifier, C18518c.f60317a.m48111A4(interfaceC3048aMo12172C, C18518c.f60318b));
            interfaceC3048aMo12172C.mo12271u(-86215802);
            Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O5 == companion.m12453a()) {
                objMo12199O5 = new Function1() { // from class: ky2.o1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C42412f2.m133567J((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O5);
            }
            interfaceC3048aMo12172C.mo12262r();
            m133585a0(buttonId, function0, C77028m.m241498f(modifierM7348k, false, (Function1) objMo12199O5, 1, null), z15, interfaceC3048aMo12172C, (i15 & 14) | 48 | ((i15 << 6) & 7168), 0);
            interfaceC3048aMo12172C.mo12244l();
            boolean zM133563F = m133563F(interfaceC53449i12);
            interfaceC3048aMo12172C.mo12271u(-364359371);
            Object objMo12199O6 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O6 == companion.m12453a()) {
                objMo12199O6 = new Function1() { // from class: ky2.p1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C42412f2.m133568K(interfaceC53449i1, interfaceC53449i12, ((Boolean) obj).booleanValue());
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O6);
            }
            interfaceC3048aMo12172C.mo12262r();
            m133574Q(zM133563F, updateInput, (Function1) objMo12199O6, interfaceC3048aMo12172C, (i16 & 112) | 384);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ky2.q1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C42412f2.m133569L(buttonId, z14, modifier, updateInput, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: C */
    public static final boolean m133560C(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: D */
    public static final void m133561D(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: E */
    public static final float m133562E(InterfaceC53426d3<Float> interfaceC53426d3) {
        return interfaceC53426d3.getValue().floatValue();
    }

    /* renamed from: F */
    public static final boolean m133563F(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: G */
    public static final void m133564G(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: H */
    public static final Unit m133565H(long j14, InterfaceC53426d3 interfaceC53426d3, InterfaceC26244f Canvas) {
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        InterfaceC26244f.m77887a1(Canvas, j14, m133562E(interfaceC53426d3), 0L, 0.0f, null, null, 0, 124, null);
        return Unit.f159932a;
    }

    /* renamed from: I */
    public static final Unit m133566I(InterfaceC53449i1 interfaceC53449i1) {
        m133564G(interfaceC53449i1, !m133563F(interfaceC53449i1));
        return Unit.f159932a;
    }

    /* renamed from: J */
    public static final Unit m133567J(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, "Microphone Message");
        C77035t.m241654o0(semantics, C77024i.INSTANCE.m241445a());
        return Unit.f159932a;
    }

    /* renamed from: K */
    public static final Unit m133568K(InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, boolean z14) {
        m133561D(interfaceC53449i1, z14);
        m133564G(interfaceC53449i12, z14);
        return Unit.f159932a;
    }

    /* renamed from: L */
    public static final Unit m133569L(String str, boolean z14, Modifier modifier, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m133559B(str, z14, modifier, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: M */
    public static final void m133570M(@NotNull String buttonId, boolean z14, @NotNull final Modifier modifier, @NotNull final Function0<Unit> onClick, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        boolean z15;
        final String str;
        Intrinsics.checkNotNullParameter(buttonId, "buttonId");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1711782488);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(buttonId) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onClick) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            z15 = z14;
            str = buttonId;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1711782488, i15, -1, "com.eg.shareduicomponents.virtualAgent.chatbot.ui.HandleSendButton (VacChatFooter.kt:299)");
            }
            interfaceC3048aMo12172C.mo12271u(1738592618);
            boolean z16 = (i15 & 7168) == 2048;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z16 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: ky2.r1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C42412f2.m133571N(onClick);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            Function0 function0 = (Function0) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM7351n = C1998d1.m7351n(modifier, c18518c.m48143E4(interfaceC3048aMo12172C, i16), c18518c.m48183J4(interfaceC3048aMo12172C, i16), c18518c.m48143E4(interfaceC3048aMo12172C, i16), c18518c.m48183J4(interfaceC3048aMo12172C, i16));
            interfaceC3048aMo12172C.mo12271u(1738602234);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function1() { // from class: ky2.s1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C42412f2.m133572O((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            z15 = z14;
            m133585a0(buttonId, function0, C77028m.m241498f(modifierM7351n, false, (Function1) objMo12199O2, 1, null), z15, interfaceC3048aMo12172C, (i15 & 14) | ((i15 << 6) & 7168), 0);
            str = buttonId;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            final boolean z17 = z15;
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ky2.t1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C42412f2.m133573P(str, z17, modifier, onClick, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: N */
    public static final Unit m133571N(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: O */
    public static final Unit m133572O(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, "Send Message");
        C77035t.m241654o0(semantics, C77024i.INSTANCE.m241445a());
        return Unit.f159932a;
    }

    /* renamed from: P */
    public static final Unit m133573P(String str, boolean z14, Modifier modifier, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m133570M(str, z14, modifier, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: Q */
    public static final void m133574Q(final boolean z14, @NotNull final Function1<? super TextFieldValue, Unit> updateInput, @NotNull final Function1<? super Boolean, Unit> isRecording, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        Intrinsics.checkNotNullParameter(updateInput, "updateInput");
        Intrinsics.checkNotNullParameter(isRecording, "isRecording");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-568051683);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12274v(z14) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(updateInput) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(isRecording) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-568051683, i15, -1, "com.eg.shareduicomponents.virtualAgent.chatbot.ui.HandleVoiceRecognition (VacChatFooter.kt:239)");
            }
            interfaceC3048aMo12172C.mo12271u(1631636703);
            boolean z15 = ((i15 & 896) == 256) | ((i15 & 112) == 32);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z15 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: ky2.x1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C42412f2.m133575R(isRecording, updateInput, (AbstractC21010a) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90401f.m61595f((Function1) objMo12199O, z14, interfaceC3048aMo12172C, (i15 << 3) & 112);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ky2.y1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C42412f2.m133576S(z14, updateInput, isRecording, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: R */
    public static final Unit m133575R(Function1 function1, Function1 function12, AbstractC21010a state) {
        Intrinsics.checkNotNullParameter(state, "state");
        if ((state instanceof AbstractC21010a.a) || Intrinsics.m123810e(state, AbstractC21010a.d.f72484a)) {
            function1.invoke(Boolean.FALSE);
        } else if (state instanceof AbstractC21010a.c) {
            function1.invoke(Boolean.TRUE);
        } else {
            if (!(state instanceof AbstractC21010a.b)) {
                throw new NoWhenBranchMatchedException();
            }
            function12.invoke(new TextFieldValue(CollectionsKt.m123302E0(((AbstractC21010a.b) state).m61588a(), " ", null, null, 0, null, null, 62, null), 0L, (C81433t0) null, 6, (DefaultConstructorMarker) null));
        }
        return Unit.f159932a;
    }

    /* renamed from: S */
    public static final Unit m133576S(boolean z14, Function1 function1, Function1 function12, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m133574Q(z14, function1, function12, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x02ad  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x02b7  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x02bd  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x02d8  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x02da  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x02e7  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0321  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x033f  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0359  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0374  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0382  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x040f  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0432  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0444  */
    /* JADX WARN: Removed duplicated region for block: B:205:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x011e  */
    /* renamed from: T */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m133577T(@org.jetbrains.annotations.NotNull final vx2.VacChatFooterData r29, androidx.compose.p019ui.Modifier r30, kotlin.InterfaceC53449i1<java.lang.Boolean> r31, java.util.List<p699wb.VirtualAgentControlChatbotPopupQuery.Child> r32, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r33, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super vx2.AbstractC78518i0, kotlin.Unit> r34, kotlin.jvm.functions.Function2<? super java.lang.String, ? super java.util.List<? extends android.net.Uri>, kotlin.Unit> r35, kotlin.InterfaceC53449i1<p166d2.TextFieldValue> r36, @org.jetbrains.annotations.NotNull final kotlin.InterfaceC53449i1<java.lang.String> r37, androidx.compose.runtime.InterfaceC3048a r38, final int r39, final int r40) {
        /*
            Method dump skipped, instructions count: 1111
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ky2.C42412f2.m133577T(vx2.j0, androidx.compose.ui.Modifier, n0.i1, java.util.List, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function2, n0.i1, n0.i1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: U */
    public static final Unit m133578U(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: V */
    public static final String m133579V(InterfaceC53426d3<String> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* renamed from: W */
    public static final Unit m133580W(InterfaceC84103o0 interfaceC84103o0, C2738f2 c2738f2) {
        C84086k.m264625d(interfaceC84103o0, null, null, new k(c2738f2, null), 3, null);
        return Unit.f159932a;
    }

    /* renamed from: X */
    public static final Unit m133581X(VacChatFooterData vacChatFooterData, Modifier modifier, InterfaceC53449i1 interfaceC53449i1, List list, Function1 function1, Function1 function12, Function2 function2, InterfaceC53449i1 interfaceC53449i12, InterfaceC53449i1 interfaceC53449i13, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m133577T(vacChatFooterData, modifier, interfaceC53449i1, list, function1, function12, function2, interfaceC53449i12, interfaceC53449i13, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: Y */
    public static final Unit m133582Y(String str, List list) {
        Intrinsics.checkNotNullParameter(list, "<unused var>");
        return Unit.f159932a;
    }

    /* renamed from: Z */
    public static final String m133583Z(InterfaceC53449i1 interfaceC53449i1, VacChatFooterData vacChatFooterData, String str) {
        return ((TextFieldValue) interfaceC53449i1.getValue()).m62133h().length() > 0 ? vacChatFooterData.getSend() : str;
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:73:? A[RETURN, SYNTHETIC] */
    /* renamed from: a0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m133585a0(@org.jetbrains.annotations.NotNull final java.lang.String r19, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r20, @org.jetbrains.annotations.NotNull final androidx.compose.p019ui.Modifier r21, boolean r22, androidx.compose.runtime.InterfaceC3048a r23, final int r24, final int r25) {
        /*
            Method dump skipped, instructions count: 280
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ky2.C42412f2.m133585a0(java.lang.String, kotlin.jvm.functions.Function0, androidx.compose.ui.Modifier, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: b0 */
    public static final Unit m133587b0(String str, Function0 function0, Modifier modifier, boolean z14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m133585a0(str, function0, modifier, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x01fc A[LOOP:0: B:122:0x01f6->B:124:0x01fc, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0239  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0277  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x027b  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x028a  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x029f  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x02e5  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x02f0  */
    /* JADX WARN: Removed duplicated region for block: B:164:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x010d  */
    /* renamed from: c0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m133589c0(@org.jetbrains.annotations.NotNull final java.lang.String r23, @org.jetbrains.annotations.NotNull final java.lang.String r24, @org.jetbrains.annotations.NotNull final java.lang.String r25, @org.jetbrains.annotations.NotNull final androidx.compose.p019ui.Modifier r26, @org.jetbrains.annotations.NotNull kotlin.InterfaceC53449i1<p166d2.TextFieldValue> r27, boolean r28, java.util.List<p699wb.VirtualAgentControlChatbotPopupQuery.Child> r29, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super vx2.AbstractC78518i0, kotlin.Unit> r30, @org.jetbrains.annotations.NotNull kotlin.InterfaceC53449i1<java.lang.String> r31, androidx.compose.runtime.InterfaceC3048a r32, final int r33, final int r34) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 779
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ky2.C42412f2.m133589c0(java.lang.String, java.lang.String, java.lang.String, androidx.compose.ui.Modifier, n0.i1, boolean, java.util.List, kotlin.jvm.functions.Function1, n0.i1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: d0 */
    public static final Unit m133591d0(Function1 function1, InterfaceC35731n interfaceC35731n, InterfaceC3114f0 focusState) {
        Intrinsics.checkNotNullParameter(focusState, "focusState");
        function1.invoke(new AbstractC78518i0.UserInputTapped(focusState.mo12973b()));
        if (focusState.mo12973b()) {
            InterfaceC35731n.a.m106906a(interfaceC35731n, EnumC35727j.f136784f, null, 2, null);
        }
        return Unit.f159932a;
    }

    /* renamed from: e0 */
    public static final Unit m133593e0(InterfaceC53449i1 interfaceC53449i1, Function1 function1, InterfaceC53449i1 interfaceC53449i12, TextFieldValue it) {
        Intrinsics.checkNotNullParameter(it, "it");
        interfaceC53449i1.setValue(it);
        if (((TextFieldValue) interfaceC53449i1.getValue()).m62133h().length() > 0) {
            function1.invoke(new AbstractC78518i0.UserTyping(true));
        }
        if (((TextFieldValue) interfaceC53449i1.getValue()).m62133h().length() > 500) {
            int length = ((TextFieldValue) interfaceC53449i1.getValue()).m62133h().length() - TripsIconAnimationConstants.RingAnimation.ANIMATION_SCALE_DELAY;
            interfaceC53449i12.setValue(length == 1 ? C78532p0.f321752a.m246589n() : C78532p0.f321752a.m246588m(String.valueOf(length)));
        } else {
            interfaceC53449i12.setValue("");
        }
        return Unit.f159932a;
    }

    /* renamed from: f0 */
    public static final Unit m133595f0(String str, String str2, String str3, Modifier modifier, InterfaceC53449i1 interfaceC53449i1, boolean z14, List list, Function1 function1, InterfaceC53449i1 interfaceC53449i12, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m133589c0(str, str2, str3, modifier, interfaceC53449i1, z14, list, function1, interfaceC53449i12, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: h0 */
    public static final void m133599h0(@NotNull InterfaceC35731n tracker) {
        Intrinsics.checkNotNullParameter(tracker, "tracker");
        EnumEntries<EnumC35718a> enumEntriesM106864b = EnumC35718a.m106864b();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(enumEntriesM106864b, 10));
        Iterator<EnumC35718a> it = enumEntriesM106864b.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getValue());
        }
        AbstractC35723f.AttachmentOptions attachmentOptions = new AbstractC35723f.AttachmentOptions(arrayList);
        InterfaceC35731n.a.m106908c(tracker, null, new ClientSideAttributes(null, AbstractC35730m.a.f136797b.getEventName(), C41076s.m123584f(TuplesKt.m122991a(attachmentOptions.getRawValue(), attachmentOptions)), null, 9, null), null, null, null, 28, null);
    }

    /* renamed from: i0 */
    public static final void m133601i0(@NotNull InterfaceC35731n tracker, @NotNull VacChatFooterData data) {
        List<VirtualAgentControlButtonFragment.Analytic> listM201484a;
        InterfaceC35731n interfaceC35731n;
        VacAnalyticsFragment vacAnalyticsFragment;
        Intrinsics.checkNotNullParameter(tracker, "tracker");
        Intrinsics.checkNotNullParameter(data, "data");
        VirtualAgentControlButtonFragment attach = data.getAttach();
        if (attach == null || (listM201484a = attach.m201484a()) == null) {
            return;
        }
        for (VirtualAgentControlButtonFragment.Analytic analytic : listM201484a) {
            if (analytic == null || (vacAnalyticsFragment = analytic.getVacAnalyticsFragment()) == null || vacAnalyticsFragment.getOnVirtualAgentControlInteractionAnalyticEvent() == null) {
                interfaceC35731n = tracker;
            } else {
                interfaceC35731n = tracker;
                InterfaceC35731n.a.m106908c(interfaceC35731n, analytic.getVacAnalyticsFragment(), null, null, null, null, 30, null);
            }
            tracker = interfaceC35731n;
        }
    }

    /* renamed from: w */
    public static final void m133615w(@NotNull final InterfaceC53449i1<String> errorMessage, @NotNull final InterfaceC53449i1<TextFieldValue> input, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        String str;
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        Intrinsics.checkNotNullParameter(input, "input");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1652649427);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(errorMessage) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(input) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1652649427, i15, -1, "com.eg.shareduicomponents.virtualAgent.chatbot.ui.FooterValidationErrorMessage (VacChatFooter.kt:462)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7352o = C1998d1.m7352o(companion, 0.0f, C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null);
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7352o);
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
            interfaceC3048aMo12172C.mo12271u(1020043164);
            if (errorMessage.getValue().length() > 0) {
                C18465v0.m46468a(errorMessage.getValue(), new AbstractC52073a.c(null, EnumC52075c.f208137h, 0, null, 13, null), C3519q2.m15206a(companion, "footer_error_message"), 0, 0, null, interfaceC3048aMo12172C, (AbstractC52073a.c.f208127f << 3) | 384, 56);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(1020053993);
            if (input.getValue().m62133h().length() >= 480) {
                C2049t1.m7612a(InterfaceC2035o1.m7538e(c2038p1, companion, 1.0f, false, 2, null), interfaceC3048aMo12172C, 0);
                if (input.getValue().m62133h().length() >= 480) {
                    str = input.getValue().m62133h().length() + "/500";
                } else {
                    str = "";
                }
                C18465v0.m46468a(str, new AbstractC52073a.c(null, input.getValue().m62133h().length() >= 500 ? EnumC52075c.f208137h : EnumC52075c.f208134e, 0, null, 13, null), C3519q2.m15206a(companion, "right_counter_message"), 0, 0, null, interfaceC3048aMo12172C, (AbstractC52073a.c.f208127f << 3) | 384, 56);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ky2.u1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C42412f2.m133616x(errorMessage, input, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: x */
    public static final Unit m133616x(InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m133615w(interfaceC53449i1, interfaceC53449i12, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final void m133617y(@NotNull final String attachmentId, @NotNull final Modifier modifier, final int i14, @NotNull final Function1<? super Double, Unit> updateInputWidth, @NotNull final Function1<? super C42759h, Unit> updateInputStartPadding, @NotNull final Function0<Unit> onClick, final boolean z14, InterfaceC3048a interfaceC3048a, final int i15) {
        int i16;
        boolean z15;
        Intrinsics.checkNotNullParameter(attachmentId, "attachmentId");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(updateInputWidth, "updateInputWidth");
        Intrinsics.checkNotNullParameter(updateInputStartPadding, "updateInputStartPadding");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1290660120);
        if ((i15 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(attachmentId) ? 4 : 2) | i15;
        } else {
            i16 = i15;
        }
        if ((i15 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i15 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12283y(i14) ? 256 : 128;
        }
        if ((i15 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(updateInputWidth) ? 2048 : 1024;
        }
        if ((i15 & 24576) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(updateInputStartPadding) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i15) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onClick) ? 131072 : 65536;
        }
        if ((1572864 & i15) == 0) {
            z15 = z14;
            i16 |= interfaceC3048aMo12172C.mo12274v(z15) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        } else {
            z15 = z14;
        }
        if ((599187 & i16) == 599186 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1290660120, i16, -1, "com.eg.shareduicomponents.virtualAgent.chatbot.ui.HandleAttachmentButton (VacChatFooter.kt:270)");
            }
            if (!StringsKt.m130339n0(attachmentId)) {
                updateInputWidth.invoke(Double.valueOf(i14 * 0.7d));
                C18518c c18518c = C18518c.f60317a;
                int i17 = C18518c.f60318b;
                updateInputStartPadding.invoke(C42759h.m134760k(c18518c.m48380i4(interfaceC3048aMo12172C, i17)));
                Modifier modifierM7351n = C1998d1.m7351n(modifier, c18518c.m48111A4(interfaceC3048aMo12172C, i17), c18518c.m48183J4(interfaceC3048aMo12172C, i17), c18518c.m48111A4(interfaceC3048aMo12172C, i17), c18518c.m48183J4(interfaceC3048aMo12172C, i17));
                interfaceC3048aMo12172C.mo12271u(686344739);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: ky2.v1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C42412f2.m133618z((InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                m133585a0(attachmentId, onClick, C77028m.m241498f(modifierM7351n, false, (Function1) objMo12199O, 1, null), z15, interfaceC3048aMo12172C, ((i16 >> 9) & 7168) | (i16 & 14) | ((i16 >> 12) & 112), 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ky2.w1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C42412f2.m133558A(attachmentId, modifier, i14, updateInputWidth, updateInputStartPadding, onClick, z14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: z */
    public static final Unit m133618z(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, "Attach File");
        C77035t.m241654o0(semantics, C77024i.INSTANCE.m241445a());
        return Unit.f159932a;
    }
}
