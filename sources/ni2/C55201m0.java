package ni2;

import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import ke.ClientSideAnalytics;
import kotlin.C20520z;
import kotlin.C53512x1;
import kotlin.FullScreenDialogData;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.SourceDebugExtension;
import p497oy.LodgingDialogToolbar;
import p658v0.C76975c;
import sy.LodgingDialogTriggerMessage;
import sy.LodgingPolicyDialog;
import tz2.InterfaceC74590v;

/* compiled from: LodgingPolicyDialog.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001aT\u0010\f\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042!\u0010\u000b\u001a\u001d\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u00050\u0007H\u0007¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lsy/s7;", "data", "Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function0;", "", "onMoreInfoClick", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "content", "dialogContent", "e", "(Lsy/s7;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;II)V", "common_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ni2.m0 */
/* loaded from: classes18.dex */
public final class C55201m0 {

    /* compiled from: LodgingPolicyDialog.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ni2.m0$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function3<LodgingPolicyDialog, InterfaceC3048a, Integer, Unit> f218509d;

        /* renamed from: e */
        public final /* synthetic */ LodgingPolicyDialog f218510e;

        /* JADX WARN: Multi-variable type inference failed */
        public a(Function3<? super LodgingPolicyDialog, ? super InterfaceC3048a, ? super Integer, Unit> function3, LodgingPolicyDialog lodgingPolicyDialog) {
            this.f218509d = function3;
            this.f218510e = lodgingPolicyDialog;
        }

        /* renamed from: a */
        public final void m171778a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2067007951, i14, -1, "com.eg.shareduicomponents.messages.LodgingPolicyDialog.<anonymous>.<anonymous>.<anonymous> (LodgingPolicyDialog.kt:36)");
            }
            this.f218509d.invoke(this.f218510e, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m171778a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:88:? A[RETURN, SYNTHETIC] */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m171773e(@org.jetbrains.annotations.NotNull final sy.LodgingPolicyDialog r16, androidx.compose.p019ui.Modifier r17, kotlin.jvm.functions.Function0<kotlin.Unit> r18, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function3<? super sy.LodgingPolicyDialog, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r19, androidx.compose.runtime.InterfaceC3048a r20, final int r21, final int r22) {
        /*
            Method dump skipped, instructions count: 389
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ni2.C55201m0.m171773e(sy.s7, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function3, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: f */
    public static final Unit m171774f() {
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final Unit m171775g(C20520z c20520z, LodgingPolicyDialog lodgingPolicyDialog, Function3 function3) {
        LodgingDialogToolbar lodgingDialogToolbar;
        LodgingPolicyDialog.Toolbar toolbar = lodgingPolicyDialog.getToolbar();
        c20520z.m59848h(new FullScreenDialogData((toolbar == null || (lodgingDialogToolbar = toolbar.getLodgingDialogToolbar()) == null) ? null : lodgingDialogToolbar.getTitle(), null, null, null, null, null, C76975c.m241306c(-2067007951, true, new a(function3, lodgingPolicyDialog)), 0, null, 446, null));
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final Unit m171776h(LodgingPolicyDialog lodgingPolicyDialog, Function0 function0, Function0 function02, InterfaceC74590v interfaceC74590v) {
        ClientSideAnalytics clientSideAnalytics;
        LodgingDialogTriggerMessage.ClientSideAnalytics clientSideAnalytics2 = lodgingPolicyDialog.getTrigger().getLodgingDialogTriggerMessage().getClientSideAnalytics();
        if (clientSideAnalytics2 != null && (clientSideAnalytics = clientSideAnalytics2.getClientSideAnalytics()) != null) {
            InterfaceC74590v.a.m234672f(interfaceC74590v, clientSideAnalytics.getReferrerId(), clientSideAnalytics.getLinkName(), null, null, 12, null);
        }
        function0.invoke();
        function02.invoke();
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m171777i(LodgingPolicyDialog lodgingPolicyDialog, Modifier modifier, Function0 function0, Function3 function3, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m171773e(lodgingPolicyDialog, modifier, function0, function3, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
