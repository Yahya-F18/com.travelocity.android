package rf2;

import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import ke.ClientSideAnalytics;
import kotlin.C20520z;
import kotlin.C53512x1;
import kotlin.FullScreenDialogData;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import mf2.C52164a;
import p497oy.LodgingDialogToolbar;
import p658v0.C76975c;
import sy.LodgingComplexDialog;
import sy.LodgingDialogTriggerMessage;
import tz2.InterfaceC74590v;

/* compiled from: LodgingComplexDialog.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a1\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\r²\u0006\f\u0010\n\u001a\u00020\t8\nX\u008a\u0084\u0002²\u0006\u000e\u0010\f\u001a\u00020\u000b8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lsy/k5;", "data", "Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function0;", "", "onTriggerAction", PhoneLaunchActivity.TAG, "(Lsy/k5;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "Lcq1/z;", "fullScreenDialogHelper", "", "showAlertDialog", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: rf2.j */
/* loaded from: classes19.dex */
public final class C65365j {

    /* compiled from: LodgingComplexDialog.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rf2.j$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ LodgingComplexDialog f261938d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74590v f261939e;

        public a(LodgingComplexDialog lodgingComplexDialog, InterfaceC74590v interfaceC74590v) {
            this.f261938d = lodgingComplexDialog;
            this.f261939e = interfaceC74590v;
        }

        /* renamed from: a */
        public final void m204516a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1198344312, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.common.LodgingComplexDialog.<anonymous>.<anonymous>.<anonymous> (LodgingComplexDialog.kt:38)");
            }
            C65367l.m204518b(this.f261938d, interfaceC3048a, 0);
            C52164a.f208801a.m164126a(this.f261939e);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m204516a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:90:? A[RETURN, SYNTHETIC] */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m204507f(@org.jetbrains.annotations.NotNull final sy.LodgingComplexDialog r16, androidx.compose.p019ui.Modifier r17, kotlin.jvm.functions.Function0<kotlin.Unit> r18, androidx.compose.runtime.InterfaceC3048a r19, final int r20, final int r21) {
        /*
            Method dump skipped, instructions count: 464
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: rf2.C65365j.m204507f(sy.k5, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: g */
    public static final Unit m204508g() {
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final Unit m204509h(LodgingComplexDialog lodgingComplexDialog, Function0 function0, Function0 function02, InterfaceC74590v interfaceC74590v, InterfaceC53449i1 interfaceC53449i1) {
        ClientSideAnalytics clientSideAnalytics;
        LodgingDialogTriggerMessage.ClientSideAnalytics clientSideAnalytics2 = lodgingComplexDialog.getTrigger().getLodgingDialogTriggerMessage().getClientSideAnalytics();
        if (clientSideAnalytics2 != null && (clientSideAnalytics = clientSideAnalytics2.getClientSideAnalytics()) != null) {
            InterfaceC74590v.a.m234672f(interfaceC74590v, clientSideAnalytics.getReferrerId(), clientSideAnalytics.getLinkName(), null, null, 12, null);
        }
        function0.invoke();
        if (lodgingComplexDialog.getToolbar() != null) {
            function02.invoke();
        } else {
            m204514m(interfaceC53449i1, true);
        }
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m204510i(InterfaceC53449i1 interfaceC53449i1) {
        m204514m(interfaceC53449i1, false);
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m204511j(LodgingComplexDialog lodgingComplexDialog, Modifier modifier, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m204507f(lodgingComplexDialog, modifier, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final C20520z m204512k(InterfaceC53449i1<C20520z> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: l */
    public static final boolean m204513l(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: m */
    public static final void m204514m(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: n */
    public static final Unit m204515n(LodgingComplexDialog lodgingComplexDialog, InterfaceC53449i1 interfaceC53449i1, InterfaceC74590v interfaceC74590v) {
        LodgingDialogToolbar lodgingDialogToolbar;
        C20520z c20520zM204512k = m204512k(interfaceC53449i1);
        LodgingComplexDialog.Toolbar toolbar = lodgingComplexDialog.getToolbar();
        c20520zM204512k.m59848h(new FullScreenDialogData((toolbar == null || (lodgingDialogToolbar = toolbar.getLodgingDialogToolbar()) == null) ? null : lodgingDialogToolbar.getTitle(), null, null, null, null, null, C76975c.m241306c(1198344312, true, new a(lodgingComplexDialog, interfaceC74590v)), 0, null, 446, null));
        return Unit.f159932a;
    }
}
