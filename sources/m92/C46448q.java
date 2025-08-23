package m92;

import android.content.Context;
import android.content.res.Resources;
import androidx.compose.animation.AbstractC1840u;
import androidx.compose.animation.C1811f;
import androidx.compose.animation.C1836s;
import androidx.compose.animation.InterfaceC1813g;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.material.C2733e2;
import androidx.compose.material.C2738f2;
import androidx.compose.material.EnumC2743g2;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import c92.C7762w2;
import cd3.AbstractC7990d;
import cd3.EnumC7989c;
import com.expedia.bookings.utils.Constants;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18518c;
import du3.C23268a;
import ge.EgdsDialogToolbar;
import ge.EgdsFullScreenDialog;
import ia2.C33965m;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.C20475j;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C76914j;
import kotlin.C76927m0;
import kotlin.C76969y1;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KFunction;
import l92.C43319j;
import l92.EnumC43315f;
import l92.EnumC43316g;
import l92.EnumC43317h;
import l92.EnumC43320k;
import m92.C46448q;
import md3.AbstractC52073a;
import n92.C53875b;
import nu.InsurtechClickstreamAnalyticsData;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import org.joda.time.DateTimeConstants;
import p390ku.InsurtechBenefitDialogContent;
import p390ku.InsurtechDialog;
import p390ku.InsurtechHeadingTextDialog;
import p390ku.InsurtechProductSelectAction;
import p390ku.InsurtechTextDialog;
import p658v0.C76975c;
import p92.C59779a;
import p92.C59781c;
import s72.C68042r;
import t21.InsuranceLinkSelected;
import tz2.InterfaceC74590v;
import xv3.C84086k;
import xv3.C84143y0;
import xv3.InterfaceC84103o0;
import y82.C85017h0;
import za3.C87004d;
import za3.C87005e;

/* compiled from: InsurtechDialog.kt */
@Metadata(m122959d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aÜ\u0001\u0010!\u001a\u00020\u00162\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2#\b\u0002\u0010\u0017\u001a\u001d\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015\u0012\u0004\u0012\u00020\u00160\u00112\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00182\b\b\u0002\u0010\u001a\u001a\u00020\r2\u001c\b\u0002\u0010\u001e\u001a\u0016\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u001bj\n\u0012\u0004\u0012\u00020\u001c\u0018\u0001`\u001d2\u0010\b\u0002\u0010 \u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u001fH\u0007¢\u0006\u0004\b!\u0010\"\u001aÔ\u0001\u0010#\u001a\u00020\u00162\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2#\b\u0002\u0010\u0017\u001a\u001d\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015\u0012\u0004\u0012\u00020\u00160\u00112\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u001a\u001a\u00020\r2\u001c\b\u0002\u0010\u001e\u001a\u0016\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u001bj\n\u0012\u0004\u0012\u00020\u001c\u0018\u0001`\u001d2\u0010\b\u0002\u0010 \u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u001fH\u0001¢\u0006\u0004\b#\u0010\"\u001aS\u0010'\u001a\u00020\u00162\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010$\u001a\u00020\r2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00160\u001f2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00160\u001fH\u0001¢\u0006\u0004\b'\u0010(\u001a°\u0001\u0010)\u001a\u00020\u00162\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0012\u0010%\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00160\u00112\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\n2\u001c\b\u0002\u0010\u001e\u001a\u0016\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u001bj\n\u0012\u0004\u0012\u00020\u001c\u0018\u0001`\u001d2#\b\u0002\u0010\u0017\u001a\u001d\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015\u0012\u0004\u0012\u00020\u00160\u00112\u0010\b\u0002\u0010 \u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u001fH\u0003¢\u0006\u0004\b)\u0010*\u001a\u0017\u0010-\u001a\u00020\u00162\u0006\u0010,\u001a\u00020+H\u0003¢\u0006\u0004\b-\u0010.\u001aE\u0010/\u001a\u00020\u00162\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u001a\u001a\u00020\r2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00160\u001fH\u0003¢\u0006\u0004\b/\u00100\u001a9\u00101\u001a\u00020\u00162\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u001a\u001a\u00020\r2\b\u0010\t\u001a\u0004\u0018\u00010\b2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00160\u001fH\u0007¢\u0006\u0004\b1\u00102\u001a!\u00105\u001a\u00020\u00162\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u00104\u001a\u000203H\u0002¢\u0006\u0004\b5\u00106\u001a0\u0010;\u001a\u00020\u00162\u0006\u00107\u001a\u00020\r2\u0017\u0010:\u001a\u0013\u0012\u0004\u0012\u000208\u0012\u0004\u0012\u00020\u00160\u0011¢\u0006\u0002\b9H\u0003¢\u0006\u0004\b;\u0010<¨\u0006="}, m122960d2 = {"Lku/h1;", "data", "Lp92/a;", "insurtechViewModel", "Ll92/h;", "insurtechFeature", "Ll92/f;", "insurtechBottomSheetDialogType", "Lp92/c;", "insurtechUpdateProductSelectionViewModel", "", "insuranceContinuationToken", "selectedInsuranceProductId", "", "enableOnClickDialogBackgroundDismissRequest", "Ll92/g;", "insurtechDialogType", "Lkotlin/Function1;", "Lku/t5;", "Lkotlin/ParameterName;", "name", "action", "", "onInsurtechUpdateProductSelectionAction", "Lcq1/j;", "bottomSheetDialogHelper", "isResidency", "Ljava/util/ArrayList;", "Lnu/r;", "Lkotlin/collections/ArrayList;", "clickStream", "Lkotlin/Function0;", "composableContent", "A", "(Lku/h1;Lp92/a;Ll92/h;Ll92/f;Lp92/c;Ljava/lang/String;Ljava/lang/String;ZLl92/g;Lkotlin/jvm/functions/Function1;Lcq1/j;ZLjava/util/ArrayList;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;III)V", "H", "animateTrigger", "onDismiss", "onDismissRequest", "y", "(Lku/h1;ZLp92/c;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "u", "(Lku/h1;Lp92/c;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Ll92/h;Ljava/lang/String;Ljava/util/ArrayList;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "Lku/h1$b;", "it", "N", "(Lku/h1$b;Landroidx/compose/runtime/a;I)V", "p", "(Lcq1/j;Lku/h1;ZLp92/c;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "r", "(Lku/h1;ZLp92/c;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Ltz2/v;", "tracking", "V", "(Lku/h1;Ltz2/v;)V", "visible", "Landroidx/compose/animation/g;", "Lkotlin/ExtensionFunctionType;", "content", "D", "(ZLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;I)V", "insurtech_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: m92.q */
/* loaded from: classes19.dex */
public final class C46448q {

    /* compiled from: InsurtechDialog.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: m92.q$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InsurtechDialog f186294d;

        /* renamed from: e */
        public final /* synthetic */ boolean f186295e;

        /* renamed from: f */
        public final /* synthetic */ C59781c f186296f;

        /* renamed from: g */
        public final /* synthetic */ Function0<Unit> f186297g;

        /* renamed from: h */
        public final /* synthetic */ C20475j f186298h;

        public a(InsurtechDialog insurtechDialog, boolean z14, C59781c c59781c, Function0<Unit> function0, C20475j c20475j) {
            this.f186294d = insurtechDialog;
            this.f186295e = z14;
            this.f186296f = c59781c;
            this.f186297g = function0;
            this.f186298h = c20475j;
        }

        /* renamed from: h */
        public static final Unit m146308h(Function0 function0, C20475j c20475j) {
            function0.invoke();
            c20475j.m59708g();
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m146309g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1859193213, i14, -1, "com.eg.shareduicomponents.insurtech.insurtechdialog.BottomSheetDialog.<anonymous> (InsurtechDialog.kt:345)");
            }
            InsurtechDialog insurtechDialog = this.f186294d;
            boolean z14 = this.f186295e;
            C59781c c59781c = this.f186296f;
            interfaceC3048a.mo12271u(-32498085);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f186297g) | interfaceC3048a.mo12203Q(this.f186298h);
            final Function0<Unit> function0 = this.f186297g;
            final C20475j c20475j = this.f186298h;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: m92.p
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C46448q.a.m146308h(function0, c20475j);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C46448q.m146298r(insurtechDialog, z14, c59781c, (Function0) objMo12199O, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m146309g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: InsurtechDialog.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: m92.q$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f186299d;

        /* renamed from: e */
        public final /* synthetic */ InsurtechDialog f186300e;

        /* renamed from: f */
        public final /* synthetic */ C59781c f186301f;

        /* renamed from: g */
        public final /* synthetic */ Function0<Unit> f186302g;

        public b(boolean z14, InsurtechDialog insurtechDialog, C59781c c59781c, Function0<Unit> function0) {
            this.f186299d = z14;
            this.f186300e = insurtechDialog;
            this.f186301f = c59781c;
            this.f186302g = function0;
        }

        /* renamed from: i */
        public static final Unit m146312i(Function0 function0) {
            function0.invoke();
            return Unit.f159932a;
        }

        /* renamed from: k */
        public static final Unit m146313k(Function0 function0) {
            function0.invoke();
            return Unit.f159932a;
        }

        /* JADX WARN: Removed duplicated region for block: B:40:0x00f1  */
        /* renamed from: h */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void m146314h(androidx.compose.runtime.InterfaceC3048a r11, int r12) {
            /*
                Method dump skipped, instructions count: 365
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: m92.C46448q.b.m146314h(androidx.compose.runtime.a, int):void");
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m146314h(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: InsurtechDialog.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: m92.q$c */
    public static final class c implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f186303d;

        /* renamed from: e */
        public final /* synthetic */ EnumC43317h f186304e;

        /* renamed from: f */
        public final /* synthetic */ InsurtechDialog f186305f;

        /* renamed from: g */
        public final /* synthetic */ String f186306g;

        /* renamed from: h */
        public final /* synthetic */ Function1<InsurtechProductSelectAction, Unit> f186307h;

        /* renamed from: i */
        public final /* synthetic */ C59781c f186308i;

        /* renamed from: j */
        public final /* synthetic */ String f186309j;

        /* renamed from: k */
        public final /* synthetic */ ArrayList<InsurtechClickstreamAnalyticsData> f186310k;

        /* renamed from: l */
        public final /* synthetic */ Function1<Boolean, Unit> f186311l;

        /* JADX WARN: Multi-variable type inference failed */
        public c(Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, EnumC43317h enumC43317h, InsurtechDialog insurtechDialog, String str, Function1<? super InsurtechProductSelectAction, Unit> function1, C59781c c59781c, String str2, ArrayList<InsurtechClickstreamAnalyticsData> arrayList, Function1<? super Boolean, Unit> function12) {
            this.f186303d = function2;
            this.f186304e = enumC43317h;
            this.f186305f = insurtechDialog;
            this.f186306g = str;
            this.f186307h = function1;
            this.f186308i = c59781c;
            this.f186309j = str2;
            this.f186310k = arrayList;
            this.f186311l = function12;
        }

        /* renamed from: h */
        public static final Unit m146316h(Function1 function1, boolean z14) {
            function1.invoke(Boolean.valueOf(z14));
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m146317g(InterfaceC3048a interfaceC3048a, int i14) {
            Unit unit;
            InsurtechDialog.DialogContent dialogContent;
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1902895308, i14, -1, "com.eg.shareduicomponents.insurtech.insurtechdialog.DialogPresentation.<anonymous> (InsurtechDialog.kt:288)");
            }
            if (this.f186303d != null) {
                interfaceC3048a.mo12271u(-1406916115);
                this.f186303d.invoke(interfaceC3048a, 0);
                interfaceC3048a.mo12262r();
            } else if (this.f186304e == EnumC43317h.f173192d) {
                interfaceC3048a.mo12271u(-1406767377);
                C33965m.m101060l(this.f186305f, this.f186306g, this.f186307h, interfaceC3048a, 0, 0);
                interfaceC3048a.mo12262r();
            } else {
                interfaceC3048a.mo12271u(-1406437289);
                InsurtechDialog insurtechDialog = this.f186305f;
                InsurtechBenefitDialogContent insurtechBenefitDialogContent = (insurtechDialog == null || (dialogContent = insurtechDialog.getDialogContent()) == null) ? null : dialogContent.getInsurtechBenefitDialogContent();
                interfaceC3048a.mo12271u(-183914083);
                if (insurtechBenefitDialogContent == null) {
                    unit = null;
                } else {
                    InsurtechDialog insurtechDialog2 = this.f186305f;
                    C59781c c59781c = this.f186308i;
                    String str = this.f186309j;
                    ArrayList<InsurtechClickstreamAnalyticsData> arrayList = this.f186310k;
                    final Function1<Boolean, Unit> function1 = this.f186311l;
                    interfaceC3048a.mo12271u(1883006499);
                    boolean zMo12268t = interfaceC3048a.mo12268t(function1);
                    Object objMo12199O = interfaceC3048a.mo12199O();
                    if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = new Function1() { // from class: m92.t
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return C46448q.c.m146316h(function1, ((Boolean) obj).booleanValue());
                            }
                        };
                        interfaceC3048a.mo12187I(objMo12199O);
                    }
                    interfaceC3048a.mo12262r();
                    C85017h0.m267375b(insurtechDialog2, c59781c, str, arrayList, (Function1) objMo12199O, interfaceC3048a, 0, 0);
                    unit = Unit.f159932a;
                }
                interfaceC3048a.mo12262r();
                if (unit == null) {
                    InsurtechDialog insurtechDialog3 = this.f186305f;
                    InsurtechDialog.DialogContent dialogContent2 = insurtechDialog3 != null ? insurtechDialog3.getDialogContent() : null;
                    if (dialogContent2 != null) {
                        C46448q.m146272N(dialogContent2, interfaceC3048a, 0);
                        Unit unit2 = Unit.f159932a;
                    }
                }
                interfaceC3048a.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m146317g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: InsurtechDialog.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: m92.q$d */
    public static final class d implements Function3<InterfaceC1813g, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f186312d;

        /* renamed from: e */
        public final /* synthetic */ EgdsDialogToolbar f186313e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f186314f;

        /* renamed from: g */
        public final /* synthetic */ boolean f186315g;

        /* renamed from: h */
        public final /* synthetic */ Function0<Unit> f186316h;

        /* renamed from: i */
        public final /* synthetic */ InsurtechDialog f186317i;

        /* renamed from: j */
        public final /* synthetic */ C59781c f186318j;

        /* compiled from: InsurtechDialog.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: m92.q$d$a */
        public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ InsurtechDialog f186319d;

            /* renamed from: e */
            public final /* synthetic */ C59781c f186320e;

            /* renamed from: f */
            public final /* synthetic */ Function0<Unit> f186321f;

            public a(InsurtechDialog insurtechDialog, C59781c c59781c, Function0<Unit> function0) {
                this.f186319d = insurtechDialog;
                this.f186320e = c59781c;
                this.f186321f = function0;
            }

            /* renamed from: h */
            public static final Unit m146322h(Function0 function0, int i14) {
                function0.invoke();
                return Unit.f159932a;
            }

            /* renamed from: g */
            public final void m146323g(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-655011039, i14, -1, "com.eg.shareduicomponents.insurtech.insurtechdialog.InsurtechCenteredSheetDialog.<anonymous>.<anonymous> (InsurtechDialog.kt:246)");
                }
                if (this.f186319d.getDialogContent().getInsurtechResidencyDialogContent() != null) {
                    InsurtechDialog insurtechDialog = this.f186319d;
                    C59781c c59781c = this.f186320e;
                    final Function0<Unit> function0 = this.f186321f;
                    interfaceC3048a.mo12271u(1317976492);
                    boolean zMo12268t = interfaceC3048a.mo12268t(function0);
                    Object objMo12199O = interfaceC3048a.mo12199O();
                    if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = new Function1() { // from class: m92.v
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return C46448q.d.a.m146322h(function0, ((Integer) obj).intValue());
                            }
                        };
                        interfaceC3048a.mo12187I(objMo12199O);
                    }
                    interfaceC3048a.mo12262r();
                    C7762w2.m32142g(insurtechDialog, c59781c, (Function1) objMo12199O, interfaceC3048a, 0);
                }
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m146323g(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* compiled from: InsurtechDialog.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: m92.q$d$b */
        public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ InsurtechDialog f186322d;

            public b(InsurtechDialog insurtechDialog) {
                this.f186322d = insurtechDialog;
            }

            /* renamed from: a */
            public final void m146324a(InterfaceC3048a interfaceC3048a, int i14) {
                InsurtechDialog.DialogContent dialogContent;
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-307565404, i14, -1, "com.eg.shareduicomponents.insurtech.insurtechdialog.InsurtechCenteredSheetDialog.<anonymous>.<anonymous> (InsurtechDialog.kt:259)");
                }
                InsurtechDialog insurtechDialog = this.f186322d;
                InsurtechTextDialog insurtechTextDialog = (insurtechDialog == null || (dialogContent = insurtechDialog.getDialogContent()) == null) ? null : dialogContent.getInsurtechTextDialog();
                if (insurtechTextDialog != null) {
                    C53875b.m168811b(insurtechTextDialog, interfaceC3048a, 0);
                }
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m146324a(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        public d(String str, EgdsDialogToolbar egdsDialogToolbar, Function0<Unit> function0, boolean z14, Function0<Unit> function02, InsurtechDialog insurtechDialog, C59781c c59781c) {
            this.f186312d = str;
            this.f186313e = egdsDialogToolbar;
            this.f186314f = function0;
            this.f186315g = z14;
            this.f186316h = function02;
            this.f186317i = insurtechDialog;
            this.f186318j = c59781c;
        }

        /* renamed from: h */
        public static final Unit m146319h(boolean z14, Function0 function0) {
            if (z14) {
                function0.invoke();
            }
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m146320g(InterfaceC1813g InsurtechDialogAnimation, InterfaceC3048a interfaceC3048a, int i14) {
            AbstractC7990d cVar;
            String closeText;
            Intrinsics.checkNotNullParameter(InsurtechDialogAnimation, "$this$InsurtechDialogAnimation");
            if (C3049b.m12463J()) {
                C3049b.m12472S(919491535, i14, -1, "com.eg.shareduicomponents.insurtech.insurtechdialog.InsurtechCenteredSheetDialog.<anonymous> (InsurtechDialog.kt:232)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "InsurtechShoppingActionDialog");
            EnumC7989c enumC7989c = EnumC7989c.f41017g;
            if (Intrinsics.m123810e(this.f186312d, "RESIDENCY_DIALOG")) {
                interfaceC3048a.mo12271u(-101460240);
                EgdsDialogToolbar egdsDialogToolbar = this.f186313e;
                if (egdsDialogToolbar == null || (closeText = egdsDialogToolbar.getCloseText()) == null) {
                    closeText = "";
                }
                String str = closeText;
                Function0<Unit> function0 = this.f186314f;
                cVar = new AbstractC7990d.e("", function0, str, null, null, null, false, C76975c.m241308e(-655011039, true, new a(this.f186317i, this.f186318j, function0), interfaceC3048a, 54), Constants.SWIPE_MIN_DISTANCE, null);
                interfaceC3048a.mo12262r();
            } else {
                interfaceC3048a.mo12271u(-100783510);
                cVar = new AbstractC7990d.c(false, C76975c.m241308e(-307565404, true, new b(this.f186317i), interfaceC3048a, 54));
                interfaceC3048a.mo12262r();
            }
            interfaceC3048a.mo12271u(1105093838);
            boolean zMo12274v = interfaceC3048a.mo12274v(this.f186315g) | interfaceC3048a.mo12268t(this.f186316h);
            final boolean z14 = this.f186315g;
            final Function0<Unit> function02 = this.f186316h;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12274v || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: m92.u
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C46448q.d.m146319h(z14, function02);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C87005e.m273033a(cVar, modifierM15206a, false, enumC7989c, (Function0) objMo12199O, interfaceC3048a, AbstractC7990d.f41022c | 3120, 4);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1813g interfaceC1813g, InterfaceC3048a interfaceC3048a, Integer num) {
            m146320g(interfaceC1813g, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: InsurtechDialog.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.insurtech.insurtechdialog.InsurtechDialogKt$InsurtechDialogComponent$2$1", m123675f = "InsurtechDialog.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: m92.q$e */
    public static final class e extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f186323d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74590v f186324e;

        /* renamed from: f */
        public final /* synthetic */ ClientSideAnalytics f186325f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f186326g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(InterfaceC74590v interfaceC74590v, ClientSideAnalytics clientSideAnalytics, InterfaceC53449i1<Boolean> interfaceC53449i1, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f186324e = interfaceC74590v;
            this.f186325f = clientSideAnalytics;
            this.f186326g = interfaceC53449i1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e(this.f186324e, this.f186325f, this.f186326g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f186323d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            C68042r.m213549l(this.f186324e, this.f186325f);
            this.f186326g.setValue(Boxing.m123669a(true));
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((e) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: InsurtechDialog.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: m92.q$f */
    public /* synthetic */ class f extends FunctionReferenceImpl implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ C59779a f186327d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74590v f186328e;

        /* renamed from: f */
        public final /* synthetic */ InsurtechDialog f186329f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC84103o0 f186330g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f186331h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(C59779a c59779a, InterfaceC74590v interfaceC74590v, InsurtechDialog insurtechDialog, InterfaceC84103o0 interfaceC84103o0, InterfaceC53449i1<Boolean> interfaceC53449i1) {
            super(0, Intrinsics.Kotlin.class, "onDismiss", "InsurtechDialogComponent$onDismiss(Lcom/eg/shareduicomponents/insurtech/insurtechdialog/viewmodel/InsurtechQueryDialogViewModel;Lcom/eg/shareduicore/providers/Tracking;Lcom/bex/graphqlmodels/spinner/insurtech/common/fragment/InsurtechDialog;Lkotlinx/coroutines/CoroutineScope;Landroidx/compose/runtime/MutableState;)V", 0);
            this.f186327d = c59779a;
            this.f186328e = interfaceC74590v;
            this.f186329f = insurtechDialog;
            this.f186330g = interfaceC84103o0;
            this.f186331h = interfaceC53449i1;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            C46448q.m146269K(this.f186327d, this.f186328e, this.f186329f, this.f186330g, this.f186331h);
        }
    }

    /* compiled from: InsurtechDialog.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: m92.q$g */
    public /* synthetic */ class g extends FunctionReferenceImpl implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ C59779a f186332d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74590v f186333e;

        /* renamed from: f */
        public final /* synthetic */ InsurtechDialog f186334f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC84103o0 f186335g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f186336h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(C59779a c59779a, InterfaceC74590v interfaceC74590v, InsurtechDialog insurtechDialog, InterfaceC84103o0 interfaceC84103o0, InterfaceC53449i1<Boolean> interfaceC53449i1) {
            super(0, Intrinsics.Kotlin.class, "onDismiss", "InsurtechDialogComponent$onDismiss(Lcom/eg/shareduicomponents/insurtech/insurtechdialog/viewmodel/InsurtechQueryDialogViewModel;Lcom/eg/shareduicore/providers/Tracking;Lcom/bex/graphqlmodels/spinner/insurtech/common/fragment/InsurtechDialog;Lkotlinx/coroutines/CoroutineScope;Landroidx/compose/runtime/MutableState;)V", 0);
            this.f186332d = c59779a;
            this.f186333e = interfaceC74590v;
            this.f186334f = insurtechDialog;
            this.f186335g = interfaceC84103o0;
            this.f186336h = interfaceC53449i1;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            C46448q.m146269K(this.f186332d, this.f186333e, this.f186334f, this.f186335g, this.f186336h);
        }
    }

    /* compiled from: InsurtechDialog.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: m92.q$h */
    public /* synthetic */ class h extends FunctionReferenceImpl implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ C59779a f186337d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74590v f186338e;

        /* renamed from: f */
        public final /* synthetic */ InsurtechDialog f186339f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC84103o0 f186340g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f186341h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(C59779a c59779a, InterfaceC74590v interfaceC74590v, InsurtechDialog insurtechDialog, InterfaceC84103o0 interfaceC84103o0, InterfaceC53449i1<Boolean> interfaceC53449i1) {
            super(0, Intrinsics.Kotlin.class, "onDismissRequest", "InsurtechDialogComponent$onDismissRequest(Lcom/eg/shareduicomponents/insurtech/insurtechdialog/viewmodel/InsurtechQueryDialogViewModel;Lcom/eg/shareduicore/providers/Tracking;Lcom/bex/graphqlmodels/spinner/insurtech/common/fragment/InsurtechDialog;Lkotlinx/coroutines/CoroutineScope;Landroidx/compose/runtime/MutableState;)V", 0);
            this.f186337d = c59779a;
            this.f186338e = interfaceC74590v;
            this.f186339f = insurtechDialog;
            this.f186340g = interfaceC84103o0;
            this.f186341h = interfaceC53449i1;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            C46448q.m146271M(this.f186337d, this.f186338e, this.f186339f, this.f186340g, this.f186341h);
        }
    }

    /* compiled from: InsurtechDialog.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: m92.q$i */
    public /* synthetic */ class i extends FunctionReferenceImpl implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ C59779a f186342d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74590v f186343e;

        /* renamed from: f */
        public final /* synthetic */ InsurtechDialog f186344f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC84103o0 f186345g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f186346h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(C59779a c59779a, InterfaceC74590v interfaceC74590v, InsurtechDialog insurtechDialog, InterfaceC84103o0 interfaceC84103o0, InterfaceC53449i1<Boolean> interfaceC53449i1) {
            super(0, Intrinsics.Kotlin.class, "onDismissRequest", "InsurtechDialogComponent$onDismissRequest(Lcom/eg/shareduicomponents/insurtech/insurtechdialog/viewmodel/InsurtechQueryDialogViewModel;Lcom/eg/shareduicore/providers/Tracking;Lcom/bex/graphqlmodels/spinner/insurtech/common/fragment/InsurtechDialog;Lkotlinx/coroutines/CoroutineScope;Landroidx/compose/runtime/MutableState;)V", 0);
            this.f186342d = c59779a;
            this.f186343e = interfaceC74590v;
            this.f186344f = insurtechDialog;
            this.f186345g = interfaceC84103o0;
            this.f186346h = interfaceC53449i1;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            C46448q.m146271M(this.f186342d, this.f186343e, this.f186344f, this.f186345g, this.f186346h);
        }
    }

    /* compiled from: InsurtechDialog.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: m92.q$j */
    public static final class j implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f186347d;

        /* renamed from: e */
        public final /* synthetic */ InsurtechDialog f186348e;

        /* renamed from: f */
        public final /* synthetic */ C59781c f186349f;

        /* renamed from: g */
        public final /* synthetic */ String f186350g;

        /* renamed from: h */
        public final /* synthetic */ C59779a f186351h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC74590v f186352i;

        /* renamed from: j */
        public final /* synthetic */ InterfaceC84103o0 f186353j;

        /* renamed from: k */
        public final /* synthetic */ EnumC43317h f186354k;

        /* renamed from: l */
        public final /* synthetic */ String f186355l;

        /* renamed from: m */
        public final /* synthetic */ ArrayList<InsurtechClickstreamAnalyticsData> f186356m;

        /* renamed from: n */
        public final /* synthetic */ Function1<InsurtechProductSelectAction, Unit> f186357n;

        /* renamed from: o */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f186358o;

        /* compiled from: InsurtechDialog.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: m92.q$j$a */
        public static final class a implements Function3<InterfaceC1813g, InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ InsurtechDialog f186359d;

            /* renamed from: e */
            public final /* synthetic */ C59781c f186360e;

            /* renamed from: f */
            public final /* synthetic */ String f186361f;

            /* renamed from: g */
            public final /* synthetic */ C59779a f186362g;

            /* renamed from: h */
            public final /* synthetic */ InterfaceC74590v f186363h;

            /* renamed from: i */
            public final /* synthetic */ InterfaceC84103o0 f186364i;

            /* renamed from: j */
            public final /* synthetic */ EnumC43317h f186365j;

            /* renamed from: k */
            public final /* synthetic */ String f186366k;

            /* renamed from: l */
            public final /* synthetic */ ArrayList<InsurtechClickstreamAnalyticsData> f186367l;

            /* renamed from: m */
            public final /* synthetic */ Function1<InsurtechProductSelectAction, Unit> f186368m;

            /* renamed from: n */
            public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f186369n;

            /* renamed from: o */
            public final /* synthetic */ InterfaceC53449i1<Boolean> f186370o;

            /* compiled from: InsurtechDialog.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            /* renamed from: m92.q$j$a$a, reason: collision with other inner class name */
            public /* synthetic */ class C89957a extends FunctionReferenceImpl implements Function1<Boolean, Unit> {

                /* renamed from: d */
                public final /* synthetic */ C59779a f186371d;

                /* renamed from: e */
                public final /* synthetic */ InterfaceC74590v f186372e;

                /* renamed from: f */
                public final /* synthetic */ InsurtechDialog f186373f;

                /* renamed from: g */
                public final /* synthetic */ InterfaceC84103o0 f186374g;

                /* renamed from: h */
                public final /* synthetic */ InterfaceC53449i1<Boolean> f186375h;

                /* renamed from: i */
                public final /* synthetic */ C59781c f186376i;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C89957a(C59779a c59779a, InterfaceC74590v interfaceC74590v, InsurtechDialog insurtechDialog, InterfaceC84103o0 interfaceC84103o0, InterfaceC53449i1<Boolean> interfaceC53449i1, C59781c c59781c) {
                    super(1, Intrinsics.Kotlin.class, "onDismiss", "InsurtechDialogComponent$onDismiss$7(Lcom/eg/shareduicomponents/insurtech/insurtechdialog/viewmodel/InsurtechQueryDialogViewModel;Lcom/eg/shareduicore/providers/Tracking;Lcom/bex/graphqlmodels/spinner/insurtech/common/fragment/InsurtechDialog;Lkotlinx/coroutines/CoroutineScope;Landroidx/compose/runtime/MutableState;Lcom/eg/shareduicomponents/insurtech/insurtechdialog/viewmodel/InsurtechUpdateProductSelectionViewModel;Z)V", 0);
                    this.f186371d = c59779a;
                    this.f186372e = interfaceC74590v;
                    this.f186373f = insurtechDialog;
                    this.f186374g = interfaceC84103o0;
                    this.f186375h = interfaceC53449i1;
                    this.f186376i = c59781c;
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                    invoke(bool.booleanValue());
                    return Unit.f159932a;
                }

                public final void invoke(boolean z14) {
                    C46448q.m146270L(this.f186371d, this.f186372e, this.f186373f, this.f186374g, this.f186375h, this.f186376i, z14);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            public a(InsurtechDialog insurtechDialog, C59781c c59781c, String str, C59779a c59779a, InterfaceC74590v interfaceC74590v, InterfaceC84103o0 interfaceC84103o0, EnumC43317h enumC43317h, String str2, ArrayList<InsurtechClickstreamAnalyticsData> arrayList, Function1<? super InsurtechProductSelectAction, Unit> function1, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, InterfaceC53449i1<Boolean> interfaceC53449i1) {
                this.f186359d = insurtechDialog;
                this.f186360e = c59781c;
                this.f186361f = str;
                this.f186362g = c59779a;
                this.f186363h = interfaceC74590v;
                this.f186364i = interfaceC84103o0;
                this.f186365j = enumC43317h;
                this.f186366k = str2;
                this.f186367l = arrayList;
                this.f186368m = function1;
                this.f186369n = function2;
                this.f186370o = interfaceC53449i1;
            }

            /* renamed from: a */
            public final void m146326a(InterfaceC1813g InsurtechDialogAnimation, InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
                Intrinsics.checkNotNullParameter(InsurtechDialogAnimation, "$this$InsurtechDialogAnimation");
                if (C3049b.m12463J()) {
                    C3049b.m12472S(1891215063, i14, -1, "com.eg.shareduicomponents.insurtech.insurtechdialog.InsurtechDialogComponent.<anonymous>.<anonymous> (InsurtechDialog.kt:202)");
                }
                InsurtechDialog insurtechDialog = this.f186359d;
                C59781c c59781c = this.f186360e;
                String str = this.f186361f;
                interfaceC3048a.mo12271u(2015657775);
                boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f186362g) | interfaceC3048a.mo12203Q(this.f186363h) | interfaceC3048a.mo12203Q(this.f186359d) | interfaceC3048a.mo12203Q(this.f186364i) | interfaceC3048a.mo12203Q(this.f186360e);
                C59779a c59779a = this.f186362g;
                InterfaceC74590v interfaceC74590v = this.f186363h;
                InsurtechDialog insurtechDialog2 = this.f186359d;
                InterfaceC84103o0 interfaceC84103o0 = this.f186364i;
                InterfaceC53449i1<Boolean> interfaceC53449i1 = this.f186370o;
                C59781c c59781c2 = this.f186360e;
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    C89957a c89957a = new C89957a(c59779a, interfaceC74590v, insurtechDialog2, interfaceC84103o0, interfaceC53449i1, c59781c2);
                    interfaceC3048a.mo12187I(c89957a);
                    objMo12199O = c89957a;
                }
                interfaceC3048a.mo12262r();
                C46448q.m146301u(insurtechDialog, c59781c, str, (Function1) ((KFunction) objMo12199O), this.f186365j, this.f186366k, this.f186367l, this.f186368m, this.f186369n, interfaceC3048a, 0, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1813g interfaceC1813g, InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
                m146326a(interfaceC1813g, interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public j(InterfaceC53449i1<Boolean> interfaceC53449i1, InsurtechDialog insurtechDialog, C59781c c59781c, String str, C59779a c59779a, InterfaceC74590v interfaceC74590v, InterfaceC84103o0 interfaceC84103o0, EnumC43317h enumC43317h, String str2, ArrayList<InsurtechClickstreamAnalyticsData> arrayList, Function1<? super InsurtechProductSelectAction, Unit> function1, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2) {
            this.f186347d = interfaceC53449i1;
            this.f186348e = insurtechDialog;
            this.f186349f = c59781c;
            this.f186350g = str;
            this.f186351h = c59779a;
            this.f186352i = interfaceC74590v;
            this.f186353j = interfaceC84103o0;
            this.f186354k = enumC43317h;
            this.f186355l = str2;
            this.f186356m = arrayList;
            this.f186357n = function1;
            this.f186358o = function2;
        }

        /* renamed from: a */
        public final void m146325a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(987035921, i14, -1, "com.eg.shareduicomponents.insurtech.insurtechdialog.InsurtechDialogComponent.<anonymous> (InsurtechDialog.kt:201)");
            }
            C46448q.m146262D(this.f186347d.getValue().booleanValue(), C76975c.m241308e(1891215063, true, new a(this.f186348e, this.f186349f, this.f186350g, this.f186351h, this.f186352i, this.f186353j, this.f186354k, this.f186355l, this.f186356m, this.f186357n, this.f186358o, this.f186347d), interfaceC3048a, 54), interfaceC3048a, 48);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m146325a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: InsurtechDialog.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.insurtech.insurtechdialog.InsurtechDialogKt$InsurtechDialogComponent$onDismiss$1", m123675f = "InsurtechDialog.kt", m123676l = {157}, m123677m = "invokeSuspend")
    /* renamed from: m92.q$k */
    public static final class k extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f186377d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f186378e;

        /* renamed from: f */
        public final /* synthetic */ C59779a f186379f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(InterfaceC53449i1<Boolean> interfaceC53449i1, C59779a c59779a, Continuation<? super k> continuation) {
            super(2, continuation);
            this.f186378e = interfaceC53449i1;
            this.f186379f = c59779a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new k(this.f186378e, this.f186379f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f186377d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                this.f186378e.setValue(Boxing.m123669a(false));
                this.f186377d = 1;
                if (C84143y0.m264760b(200L, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            this.f186379f.m186882o3();
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((k) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: InsurtechDialog.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.insurtech.insurtechdialog.InsurtechDialogKt$InsurtechDialogComponent$onDismiss$2", m123675f = "InsurtechDialog.kt", m123676l = {DateTimeConstants.HOURS_PER_WEEK}, m123677m = "invokeSuspend")
    /* renamed from: m92.q$l */
    public static final class l extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f186380d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f186381e;

        /* renamed from: f */
        public final /* synthetic */ boolean f186382f;

        /* renamed from: g */
        public final /* synthetic */ C59781c f186383g;

        /* renamed from: h */
        public final /* synthetic */ C59779a f186384h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14, C59781c c59781c, C59779a c59779a, Continuation<? super l> continuation) {
            super(2, continuation);
            this.f186381e = interfaceC53449i1;
            this.f186382f = z14;
            this.f186383g = c59781c;
            this.f186384h = c59779a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new l(this.f186381e, this.f186382f, this.f186383g, this.f186384h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C59781c c59781c;
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f186380d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                this.f186381e.setValue(Boxing.m123669a(false));
                this.f186380d = 1;
                if (C84143y0.m264760b(200L, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            if (this.f186382f && (c59781c = this.f186383g) != null) {
                Boxing.m123669a(c59781c.m186908z3().mo25601h(EnumC43320k.f173198d));
            }
            this.f186384h.m186882o3();
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((l) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: InsurtechDialog.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.insurtech.insurtechdialog.InsurtechDialogKt$InsurtechDialogComponent$onDismissRequest$1", m123675f = "InsurtechDialog.kt", m123676l = {146}, m123677m = "invokeSuspend")
    /* renamed from: m92.q$m */
    public static final class m extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f186385d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f186386e;

        /* renamed from: f */
        public final /* synthetic */ C59779a f186387f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(InterfaceC53449i1<Boolean> interfaceC53449i1, C59779a c59779a, Continuation<? super m> continuation) {
            super(2, continuation);
            this.f186386e = interfaceC53449i1;
            this.f186387f = c59779a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new m(this.f186386e, this.f186387f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f186385d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                this.f186386e.setValue(Boxing.m123669a(false));
                this.f186385d = 1;
                if (C84143y0.m264760b(200L, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            this.f186387f.m186882o3();
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((m) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: InsurtechDialog.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: m92.q$n */
    public /* synthetic */ class n {

        /* renamed from: a */
        public static final /* synthetic */ int[] f186388a;

        static {
            int[] iArr = new int[EnumC43316g.values().length];
            try {
                iArr[EnumC43316g.f173189e.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC43316g.f173188d.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f186388a = iArr;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0247  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x025c  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0266  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0271  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x02a5  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x02bb  */
    /* JADX WARN: Removed duplicated region for block: B:212:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0127  */
    /* renamed from: A */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m146259A(final p390ku.InsurtechDialog r33, @org.jetbrains.annotations.NotNull final p92.C59779a r34, l92.EnumC43317h r35, l92.EnumC43315f r36, p92.C59781c r37, java.lang.String r38, java.lang.String r39, boolean r40, l92.EnumC43316g r41, kotlin.jvm.functions.Function1<? super p390ku.InsurtechProductSelectAction, kotlin.Unit> r42, kotlin.C20475j r43, boolean r44, java.util.ArrayList<nu.InsurtechClickstreamAnalyticsData> r45, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r46, androidx.compose.runtime.InterfaceC3048a r47, final int r48, final int r49, final int r50) {
        /*
            Method dump skipped, instructions count: 723
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: m92.C46448q.m146259A(ku.h1, p92.a, l92.h, l92.f, p92.c, java.lang.String, java.lang.String, boolean, l92.g, kotlin.jvm.functions.Function1, cq1.j, boolean, java.util.ArrayList, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: B */
    public static final Unit m146260B(InsurtechProductSelectAction it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final Unit m146261C(InsurtechDialog insurtechDialog, C59779a c59779a, EnumC43317h enumC43317h, EnumC43315f enumC43315f, C59781c c59781c, String str, String str2, boolean z14, EnumC43316g enumC43316g, Function1 function1, C20475j c20475j, boolean z15, ArrayList arrayList, Function2 function2, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m146259A(insurtechDialog, c59779a, enumC43317h, enumC43315f, c59781c, str, str2, z14, enumC43316g, function1, c20475j, z15, arrayList, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), i16);
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final void m146262D(boolean z14, Function3<? super InterfaceC1813g, ? super InterfaceC3048a, ? super Integer, Unit> function3, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final Function3<? super InterfaceC1813g, ? super InterfaceC3048a, ? super Integer, Unit> function32;
        final boolean z15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(328926944);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12274v(z14) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function3) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            z15 = z14;
            function32 = function3;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(328926944, i15, -1, "com.eg.shareduicomponents.insurtech.insurtechdialog.InsurtechDialogAnimation (InsurtechDialog.kt:443)");
            }
            final int i16 = ((Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g())).getResources().getDisplayMetrics().heightPixels;
            C76969y1 c76969y1M240974n = C76914j.m240974n(0, 0, C76927m0.m241043e(), 3, null);
            interfaceC3048aMo12172C.mo12271u(-369307312);
            boolean zMo12283y = interfaceC3048aMo12172C.mo12283y(i16);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12283y || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: m92.m
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Integer.valueOf(C46448q.m146263E(i16, ((Integer) obj).intValue()));
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            AbstractC1840u abstractC1840uM6492F = C1836s.m6492F(c76969y1M240974n, (Function1) objMo12199O);
            C76969y1 c76969y1M240974n2 = C76914j.m240974n(0, 0, C76927m0.m241043e(), 3, null);
            interfaceC3048aMo12172C.mo12271u(-369301955);
            boolean zMo12283y2 = interfaceC3048aMo12172C.mo12283y(i16);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12283y2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function1() { // from class: m92.n
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Integer.valueOf(C46448q.m146264F(i16, ((Integer) obj).intValue()));
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            function32 = function3;
            z15 = z14;
            C1811f.m6367g(z15, null, abstractC1840uM6492F, C1836s.m6498L(c76969y1M240974n2, (Function1) objMo12199O2), null, function32, interfaceC3048aMo12172C, (i15 & 14) | ((i15 << 12) & 458752), 18);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: m92.o
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C46448q.m146265G(z15, function32, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: E */
    public static final int m146263E(int i14, int i15) {
        return i14 + (i14 / 2);
    }

    /* renamed from: G */
    public static final Unit m146265G(boolean z14, Function3 function3, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m146262D(z14, function3, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0221  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0228  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x0514  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x0526  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x0545  */
    /* JADX WARN: Removed duplicated region for block: B:259:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0121  */
    /* renamed from: H */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m146266H(final p390ku.InsurtechDialog r32, @org.jetbrains.annotations.NotNull final p92.C59779a r33, final l92.EnumC43317h r34, final l92.EnumC43315f r35, p92.C59781c r36, java.lang.String r37, java.lang.String r38, boolean r39, l92.EnumC43316g r40, kotlin.jvm.functions.Function1<? super p390ku.InsurtechProductSelectAction, kotlin.Unit> r41, final kotlin.C20475j r42, final boolean r43, java.util.ArrayList<nu.InsurtechClickstreamAnalyticsData> r44, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r45, androidx.compose.runtime.InterfaceC3048a r46, final int r47, final int r48, final int r49) {
        /*
            Method dump skipped, instructions count: 1357
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: m92.C46448q.m146266H(ku.h1, p92.a, l92.h, l92.f, p92.c, java.lang.String, java.lang.String, boolean, l92.g, kotlin.jvm.functions.Function1, cq1.j, boolean, java.util.ArrayList, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: I */
    public static final Unit m146267I(InsurtechDialog insurtechDialog, C59779a c59779a, EnumC43317h enumC43317h, EnumC43315f enumC43315f, C59781c c59781c, String str, String str2, boolean z14, EnumC43316g enumC43316g, Function1 function1, C20475j c20475j, boolean z15, ArrayList arrayList, Function2 function2, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m146266H(insurtechDialog, c59779a, enumC43317h, enumC43315f, c59781c, str, str2, z14, enumC43316g, function1, c20475j, z15, arrayList, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), i16);
        return Unit.f159932a;
    }

    /* renamed from: J */
    public static final Unit m146268J(InsurtechProductSelectAction it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: K */
    public static final void m146269K(C59779a c59779a, InterfaceC74590v interfaceC74590v, InsurtechDialog insurtechDialog, InterfaceC84103o0 interfaceC84103o0, InterfaceC53449i1<Boolean> interfaceC53449i1) {
        InsurtechDialog.Dialog dialog;
        EgdsFullScreenDialog egdsFullScreenDialog;
        EgdsFullScreenDialog.CloseAnalytics closeAnalytics;
        c59779a.m186882o3();
        C68042r.m213549l(interfaceC74590v, (insurtechDialog == null || (dialog = insurtechDialog.getDialog()) == null || (egdsFullScreenDialog = dialog.getEgdsFullScreenDialog()) == null || (closeAnalytics = egdsFullScreenDialog.getCloseAnalytics()) == null) ? null : closeAnalytics.getClientSideAnalytics());
        m146280V(insurtechDialog, interfaceC74590v);
        C84086k.m264625d(interfaceC84103o0, null, null, new k(interfaceC53449i1, c59779a, null), 3, null);
    }

    /* renamed from: L */
    public static final void m146270L(C59779a c59779a, InterfaceC74590v interfaceC74590v, InsurtechDialog insurtechDialog, InterfaceC84103o0 interfaceC84103o0, InterfaceC53449i1<Boolean> interfaceC53449i1, C59781c c59781c, boolean z14) {
        InsurtechDialog.Dialog dialog;
        EgdsFullScreenDialog egdsFullScreenDialog;
        EgdsFullScreenDialog.CloseAnalytics closeAnalytics;
        c59779a.m186882o3();
        C68042r.m213549l(interfaceC74590v, (insurtechDialog == null || (dialog = insurtechDialog.getDialog()) == null || (egdsFullScreenDialog = dialog.getEgdsFullScreenDialog()) == null || (closeAnalytics = egdsFullScreenDialog.getCloseAnalytics()) == null) ? null : closeAnalytics.getClientSideAnalytics());
        m146280V(insurtechDialog, interfaceC74590v);
        C84086k.m264625d(interfaceC84103o0, null, null, new l(interfaceC53449i1, z14, c59781c, c59779a, null), 3, null);
    }

    /* renamed from: M */
    public static final void m146271M(C59779a c59779a, InterfaceC74590v interfaceC74590v, InsurtechDialog insurtechDialog, InterfaceC84103o0 interfaceC84103o0, InterfaceC53449i1<Boolean> interfaceC53449i1) {
        InsurtechDialog.Dialog dialog;
        EgdsFullScreenDialog egdsFullScreenDialog;
        EgdsFullScreenDialog.CloseAnalytics closeAnalytics;
        c59779a.m186882o3();
        C68042r.m213549l(interfaceC74590v, (insurtechDialog == null || (dialog = insurtechDialog.getDialog()) == null || (egdsFullScreenDialog = dialog.getEgdsFullScreenDialog()) == null || (closeAnalytics = egdsFullScreenDialog.getCloseAnalytics()) == null) ? null : closeAnalytics.getClientSideAnalytics());
        m146280V(insurtechDialog, interfaceC74590v);
        C84086k.m264625d(interfaceC84103o0, null, null, new m(interfaceC53449i1, c59779a, null), 3, null);
    }

    /* renamed from: N */
    public static final void m146272N(final InsurtechDialog.DialogContent dialogContent, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1710122700);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(dialogContent) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1710122700, i15, -1, "com.eg.shareduicomponents.insurtech.insurtechdialog.InsurtechDialogDrawer (InsurtechDialog.kt:315)");
            }
            Modifier modifierM7348k = C1998d1.m7348k(ScrollKt.m6667f(Modifier.INSTANCE, new ScrollState(0), true, null, false, 12, null), C18518c.f60317a.m48128C5(interfaceC3048aMo12172C, C18518c.f60318b));
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7348k);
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
            InsurtechHeadingTextDialog insurtechHeadingTextDialog = dialogContent.getInsurtechHeadingTextDialog();
            interfaceC3048aMo12172C.mo12271u(-1223682009);
            if (insurtechHeadingTextDialog != null) {
                C18465v0.m46468a(insurtechHeadingTextDialog.getHeading(), new AbstractC52073a.c(null, null, 0, null, 15, null), null, 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.c.f208127f << 3, 60);
            }
            interfaceC3048aMo12172C.mo12262r();
            InsurtechTextDialog insurtechTextDialog = dialogContent.getInsurtechTextDialog();
            interfaceC3048aMo12172C.mo12271u(-1223677852);
            if (insurtechTextDialog != null) {
                C18465v0.m46468a(insurtechTextDialog.getText(), new AbstractC52073a.b(null, null, 0, null, 15, null), null, 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.b.f208126f << 3, 60);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: m92.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C46448q.m146273O(dialogContent, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: O */
    public static final Unit m146273O(InsurtechDialog.DialogContent dialogContent, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m146272N(dialogContent, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: V */
    public static final void m146280V(InsurtechDialog insurtechDialog, InterfaceC74590v interfaceC74590v) {
        List<InsurtechDialog.EgClickStreamAnalytic> listM132050f;
        if (insurtechDialog == null || (listM132050f = insurtechDialog.m132050f()) == null || listM132050f.isEmpty()) {
            return;
        }
        Iterator<T> it = listM132050f.iterator();
        while (it.hasNext()) {
            Pair<InsuranceLinkSelected, String> pairM136617a = C43319j.m136617a(((InsurtechDialog.EgClickStreamAnalytic) it.next()).getInsurtechClickstreamAnalyticsData(), "Booking Form");
            InsuranceLinkSelected insuranceLinkSelectedM122967a = pairM136617a.m122967a();
            String strM122968b = pairM136617a.m122968b();
            if (insuranceLinkSelectedM122967a != null && strM122968b != null) {
                interfaceC74590v.track(insuranceLinkSelectedM122967a, strM122968b);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:81:? A[RETURN, SYNTHETIC] */
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m146296p(final kotlin.C20475j r16, final p390ku.InsurtechDialog r17, final boolean r18, p92.C59781c r19, final kotlin.jvm.functions.Function0<kotlin.Unit> r20, androidx.compose.runtime.InterfaceC3048a r21, final int r22, final int r23) {
        /*
            Method dump skipped, instructions count: 265
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: m92.C46448q.m146296p(cq1.j, ku.h1, boolean, p92.c, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: q */
    public static final Unit m146297q(C20475j c20475j, InsurtechDialog insurtechDialog, boolean z14, C59781c c59781c, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m146296p(c20475j, insurtechDialog, z14, c59781c, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final void m146298r(final InsurtechDialog insurtechDialog, final boolean z14, final C59781c c59781c, @NotNull final Function0<Unit> onDismiss, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(63829851);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(insurtechDialog) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(c59781c) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onDismiss) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(63829851, i15, -1, "com.eg.shareduicomponents.insurtech.insurtechdialog.CreateBottomSheet (InsurtechDialog.kt:367)");
            }
            EnumC2743g2 enumC2743g2 = EnumC2743g2.Expanded;
            interfaceC3048aMo12172C.mo12271u(-1571777471);
            boolean z15 = (i15 & 7168) == 2048;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z15 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: m92.d
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(C46448q.m146299s(onDismiss, (EnumC2743g2) obj));
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C87004d.m273024e(new AbstractC7990d.c(false, C76975c.m241308e(1770197848, true, new b(z14, insurtechDialog, c59781c, onDismiss), interfaceC3048aMo12172C, 54)), C3519q2.m15206a(C2043r1.m7571f(Modifier.INSTANCE, 0.0f, 1, null), "BottomSheet"), C2733e2.m10779j(enumC2743g2, null, (Function1) objMo12199O, false, interfaceC3048aMo12172C, 3078, 2), false, false, false, null, interfaceC3048aMo12172C, AbstractC7990d.c.f41033d | 24624 | (C2738f2.f14586e << 6), 104);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: m92.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C46448q.m146300t(insurtechDialog, z14, c59781c, onDismiss, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: s */
    public static final boolean m146299s(Function0 function0, EnumC2743g2 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it != EnumC2743g2.Hidden) {
            return false;
        }
        function0.invoke();
        return true;
    }

    /* renamed from: t */
    public static final Unit m146300t(InsurtechDialog insurtechDialog, boolean z14, C59781c c59781c, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m146298r(insurtechDialog, z14, c59781c, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:160:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00f8  */
    /* renamed from: u */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m146301u(final p390ku.InsurtechDialog r27, p92.C59781c r28, java.lang.String r29, final kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r30, final l92.EnumC43317h r31, java.lang.String r32, java.util.ArrayList<nu.InsurtechClickstreamAnalyticsData> r33, kotlin.jvm.functions.Function1<? super p390ku.InsurtechProductSelectAction, kotlin.Unit> r34, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r35, androidx.compose.runtime.InterfaceC3048a r36, final int r37, final int r38) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 545
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: m92.C46448q.m146301u(ku.h1, p92.c, java.lang.String, kotlin.jvm.functions.Function1, l92.h, java.lang.String, java.util.ArrayList, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: v */
    public static final Unit m146302v(InsurtechProductSelectAction it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final Unit m146303w(Function1 function1) {
        function1.invoke(Boolean.FALSE);
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final Unit m146304x(InsurtechDialog insurtechDialog, C59781c c59781c, String str, Function1 function1, EnumC43317h enumC43317h, String str2, ArrayList arrayList, Function1 function12, Function2 function2, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m146301u(insurtechDialog, c59781c, str, function1, enumC43317h, str2, arrayList, function12, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final void m146305y(final InsurtechDialog insurtechDialog, final boolean z14, C59781c c59781c, boolean z15, @NotNull final Function0<Unit> onDismiss, @NotNull final Function0<Unit> onDismissRequest, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        final boolean z16;
        final C59781c c59781c2;
        InsurtechDialog.Dialog dialog;
        EgdsFullScreenDialog egdsFullScreenDialog;
        EgdsFullScreenDialog.Toolbar toolbar;
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        Intrinsics.checkNotNullParameter(onDismissRequest, "onDismissRequest");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-21135863);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(insurtechDialog) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12274v(z14) ? 32 : 16;
        }
        int i17 = i15 & 4;
        if (i17 != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(c59781c) ? 256 : 128;
        }
        int i18 = i15 & 8;
        if (i18 != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12274v(z15) ? 2048 : 1024;
        }
        if ((i15 & 16) != 0) {
            i16 |= 24576;
        } else if ((i14 & 24576) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onDismiss) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i15 & 32) != 0) {
            i16 |= 196608;
        } else if ((i14 & 196608) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onDismissRequest) ? 131072 : 65536;
        }
        int i19 = i16;
        if ((74899 & i19) == 74898 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            c59781c2 = c59781c;
            z16 = z15;
        } else {
            EgdsDialogToolbar egdsDialogToolbar = null;
            C59781c c59781c3 = i17 != 0 ? null : c59781c;
            boolean z17 = i18 != 0 ? true : z15;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-21135863, i19, -1, "com.eg.shareduicomponents.insurtech.insurtechdialog.InsurtechCenteredSheetDialog (InsurtechDialog.kt:228)");
            }
            String dialogId = insurtechDialog != null ? insurtechDialog.getDialogId() : null;
            if (insurtechDialog != null && (dialog = insurtechDialog.getDialog()) != null && (egdsFullScreenDialog = dialog.getEgdsFullScreenDialog()) != null && (toolbar = egdsFullScreenDialog.getToolbar()) != null) {
                egdsDialogToolbar = toolbar.getEgdsDialogToolbar();
            }
            boolean z18 = z17;
            C59781c c59781c4 = c59781c3;
            z16 = z18;
            m146262D(z14, C76975c.m241308e(919491535, true, new d(dialogId, egdsDialogToolbar, onDismiss, z16, onDismissRequest, insurtechDialog, c59781c4), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, ((i19 >> 3) & 14) | 48);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            c59781c2 = c59781c4;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: m92.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C46448q.m146306z(insurtechDialog, z14, c59781c2, z16, onDismiss, onDismissRequest, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: z */
    public static final Unit m146306z(InsurtechDialog insurtechDialog, boolean z14, C59781c c59781c, boolean z15, Function0 function0, Function0 function02, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m146305y(insurtechDialog, z14, c59781c, z15, function0, function02, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final int m146264F(int i14, int i15) {
        return i14;
    }
}
