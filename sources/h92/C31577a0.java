package h92;

import ad3.EGDSRadioButtonAttributes;
import android.content.res.Resources;
import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.C2258n;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.foundation.relocation.C2308d;
import androidx.compose.foundation.relocation.InterfaceC2306b;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18518c;
import du3.C23268a;
import ge.EgdsBadge;
import ge.EgdsHeading;
import ge.EgdsRadioButton;
import ge.EgdsStandardBadge;
import h92.C31577a0;
import iq1.C35325f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53434f1;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import l92.C43318i;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import nu.InsurtechClickstreamAnalyticsData;
import p390ku.InsurtechBenefitSection;
import p390ku.InsurtechDialog;
import p390ku.InsurtechHeadingTemplate;
import p390ku.InsurtechPriceRadioButton;
import p390ku.InsurtechRadioButton;
import p390ku.InsurtechRadioGroup;
import p390ku.InsurtechRadioGroupWrapper;
import p390ku.InsurtechShoppingRadioButton;
import p390ku.InsurtechShoppingRadioButtonSection;
import p396l2.C42759h;
import p396l2.C42769r;
import p396l2.InterfaceC42755d;
import p658v0.C76975c;
import p92.C59781c;
import ud3.C75493a;
import xv3.C84086k;
import xv3.C84143y0;
import xv3.InterfaceC84103o0;
import yd3.RadioButtonAttributes;

/* compiled from: InsurtechRadioRightCTAWrapper.kt */
@Metadata(m122959d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\u00ad\u0001\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u001e\u0010\u0012\u001a\u001a\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00110\u00102\u001c\b\u0002\u0010\u0016\u001a\u0016\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013j\n\u0012\u0004\u0012\u00020\u0014\u0018\u0001`\u00152\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00110\u0017H\u0007¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u0099\u0001\u0010\u001b\u001a\u00020\u00112\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u001c\b\u0002\u0010\u0016\u001a\u0016\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013j\n\u0012\u0004\u0012\u00020\u0014\u0018\u0001`\u00152\u001e\u0010\u0012\u001a\u001a\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00110\u00102\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00110\u0017H\u0003¢\u0006\u0004\b\u001b\u0010\u001c\u001aM\u0010\u001f\u001a\u00020\u00112\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\u001c\b\u0002\u0010\u0016\u001a\u0016\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013j\n\u0012\u0004\u0012\u00020\u0014\u0018\u0001`\u0015H\u0003¢\u0006\u0004\b\u001f\u0010 \u001a{\u0010)\u001a\u00020\u00112\u0006\u0010\"\u001a\u00020!2\u000e\u0010$\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0#2\u001e\u0010\u0012\u001a\u001a\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010%\u001a\u00020\u00042\u0006\u0010&\u001a\u00020\u00042\u0006\u0010(\u001a\u00020'2\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00110\u0017H\u0002¢\u0006\u0004\b)\u0010*\u001a3\u0010.\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060-2\u0006\u0010\"\u001a\u00020!2\u0006\u0010+\u001a\u00020\u00062\u0006\u0010,\u001a\u00020\u0006H\u0003¢\u0006\u0004\b.\u0010/\u001a?\u00105\u001a\u0004\u0018\u00010\u001d2\u000e\u00102\u001a\n\u0012\u0004\u0012\u000201\u0018\u0001002\u000e\u0010$\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0#2\f\u00104\u001a\b\u0012\u0004\u0012\u0002030#H\u0002¢\u0006\u0004\b5\u00106\u001a\u001f\u0010:\u001a\u00020\u00112\u0006\u00108\u001a\u0002072\u0006\u00109\u001a\u000207H\u0003¢\u0006\u0004\b:\u0010;\u001a\u0017\u0010<\u001a\u00020\u00112\u0006\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\b<\u0010=¨\u0006>²\u0006\u000e\u00109\u001a\u0002078\n@\nX\u008a\u008e\u0002²\u0006\u000e\u00108\u001a\u0002078\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010+\u001a\u00020\u00068\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010,\u001a\u00020\u00068\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lku/e6;", "insurtechRadioGroupWrapper", "", "isRadioGroupLoading", "", "selectedRadioIndex", "", "errorMessage", "Lku/h1;", "insurtechDialog", "Lp92/c;", "insurtechUpdateProductSelectionViewModel", "Landroidx/compose/foundation/relocation/b;", "bringIntoViewRequester", "Lkotlin/Function3;", "", "handleInsuranceOptIn", "Ljava/util/ArrayList;", "Lnu/r;", "Lkotlin/collections/ArrayList;", "clickStream", "Lkotlin/Function1;", "onIndexChange", "l", "(Landroidx/compose/ui/Modifier;Lku/e6;ZILjava/lang/String;Lku/h1;Lp92/c;Landroidx/compose/foundation/relocation/b;Lkotlin/jvm/functions/Function3;Ljava/util/ArrayList;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;III)V", "u", "(Ljava/lang/String;Lku/e6;ILku/h1;Lp92/c;Landroidx/compose/foundation/relocation/b;Ljava/util/ArrayList;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Lku/u0;", "insurtechBenefitSection", "j", "(Lku/u0;Lku/h1;Lp92/c;Ljava/util/ArrayList;Landroidx/compose/runtime/a;II)V", "Ln0/f1;", "globalSelectedIndex", "", "valuesList", "radioOne", "radioTwo", "Lxv3/o0;", "coroutineScope", "L", "(Ln0/f1;Ljava/util/List;Lkotlin/jvm/functions/Function3;Lku/e6;ZZLxv3/o0;Lkotlin/jvm/functions/Function1;)V", "selectedIndexRadioOne", "selectedIndexRadioTwo", "Lkotlin/Pair;", "N", "(Ln0/f1;IILandroidx/compose/runtime/a;I)Lkotlin/Pair;", "", "Lku/a6$a;", UrlParamsAndKeys.optionsParam, "Lad3/a;", "optionList", "M", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;)Lku/u0;", "Ll2/h;", "boxWidth", "boxHeight", "D", "(FFLandroidx/compose/runtime/a;I)V", "s", "(Lku/e6;Landroidx/compose/runtime/a;I)V", "insurtech_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: h92.a0 */
/* loaded from: classes19.dex */
public final class C31577a0 {

    /* compiled from: InsurtechRadioRightCTAWrapper.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.insurtech.common.InsurtechRadioRightCTAWrapperKt$RadioButtonSection$1$1", m123675f = "InsurtechRadioRightCTAWrapper.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: h92.a0$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f118617d;

        /* renamed from: e */
        public final /* synthetic */ Function1<Integer, Unit> f118618e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53434f1 f118619f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(Function1<? super Integer, Unit> function1, InterfaceC53434f1 interfaceC53434f1, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f118618e = function1;
            this.f118619f = interfaceC53434f1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f118618e, this.f118619f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f118617d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f118618e.invoke(Boxing.m123672d(this.f118619f.getIntValue()));
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: InsurtechRadioRightCTAWrapper.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: h92.a0$b */
    public static final class b implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<EGDSRadioButtonAttributes> f118620d;

        /* renamed from: e */
        public final /* synthetic */ InsurtechRadioGroupWrapper f118621e;

        /* renamed from: f */
        public final /* synthetic */ InsurtechBenefitSection f118622f;

        /* renamed from: g */
        public final /* synthetic */ List<InsurtechRadioGroup.Option> f118623g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC53434f1 f118624h;

        /* renamed from: i */
        public final /* synthetic */ List<String> f118625i;

        /* renamed from: j */
        public final /* synthetic */ Function3<String, InsurtechRadioGroupWrapper, Integer, Unit> f118626j;

        /* renamed from: k */
        public final /* synthetic */ InterfaceC84103o0 f118627k;

        /* renamed from: l */
        public final /* synthetic */ Function1<Integer, Unit> f118628l;

        /* renamed from: m */
        public final /* synthetic */ InterfaceC53434f1 f118629m;

        /* renamed from: n */
        public final /* synthetic */ InsurtechDialog f118630n;

        /* renamed from: o */
        public final /* synthetic */ C59781c f118631o;

        /* renamed from: p */
        public final /* synthetic */ ArrayList<InsurtechClickstreamAnalyticsData> f118632p;

        /* JADX WARN: Multi-variable type inference failed */
        public b(List<EGDSRadioButtonAttributes> list, InsurtechRadioGroupWrapper insurtechRadioGroupWrapper, InsurtechBenefitSection insurtechBenefitSection, List<InsurtechRadioGroup.Option> list2, InterfaceC53434f1 interfaceC53434f1, List<String> list3, Function3<? super String, ? super InsurtechRadioGroupWrapper, ? super Integer, Unit> function3, InterfaceC84103o0 interfaceC84103o0, Function1<? super Integer, Unit> function1, InterfaceC53434f1 interfaceC53434f12, InsurtechDialog insurtechDialog, C59781c c59781c, ArrayList<InsurtechClickstreamAnalyticsData> arrayList) {
            this.f118620d = list;
            this.f118621e = insurtechRadioGroupWrapper;
            this.f118622f = insurtechBenefitSection;
            this.f118623g = list2;
            this.f118624h = interfaceC53434f1;
            this.f118625i = list3;
            this.f118626j = function3;
            this.f118627k = interfaceC84103o0;
            this.f118628l = function1;
            this.f118629m = interfaceC53434f12;
            this.f118630n = insurtechDialog;
            this.f118631o = c59781c;
            this.f118632p = arrayList;
        }

        /* renamed from: h */
        public static final Unit m93848h(InterfaceC53434f1 interfaceC53434f1, List list, Function3 function3, InsurtechRadioGroupWrapper insurtechRadioGroupWrapper, InterfaceC84103o0 interfaceC84103o0, Function1 function1, int i14) {
            C31577a0.m93818L(interfaceC53434f1, list, function3, insurtechRadioGroupWrapper, true, false, interfaceC84103o0, function1);
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m93849g(InterfaceC2006f1 it, InterfaceC3048a interfaceC3048a, int i14) {
            ArrayList<InsurtechClickstreamAnalyticsData> arrayList;
            Function1<Integer, Unit> function1;
            boolean z14;
            final InsurtechRadioGroupWrapper insurtechRadioGroupWrapper;
            Modifier.Companion companion;
            InsurtechRadioGroupWrapper insurtechRadioGroupWrapper2;
            EGDSRadioButtonAttributes eGDSRadioButtonAttributes;
            InsurtechRadioButton insurtechRadioButton;
            InsurtechShoppingRadioButton insurtechShoppingRadioButton;
            InsurtechShoppingRadioButton.Badge badge;
            EgdsBadge egdsBadge;
            Intrinsics.checkNotNullParameter(it, "it");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(386937874, i14, -1, "com.eg.shareduicomponents.insurtech.common.RadioButtonSection.<anonymous>.<anonymous> (InsurtechRadioRightCTAWrapper.kt:197)");
            }
            Modifier.Companion companion2 = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            Modifier modifierM7348k = C1998d1.m7348k(companion2, c18518c.m48144E5(interfaceC3048a, i15));
            List<EGDSRadioButtonAttributes> list = this.f118620d;
            InsurtechRadioGroupWrapper insurtechRadioGroupWrapper3 = this.f118621e;
            InsurtechBenefitSection insurtechBenefitSection = this.f118622f;
            List<InsurtechRadioGroup.Option> list2 = this.f118623g;
            final InterfaceC53434f1 interfaceC53434f1 = this.f118624h;
            final List<String> list3 = this.f118625i;
            final Function3<String, InsurtechRadioGroupWrapper, Integer, Unit> function3 = this.f118626j;
            final InterfaceC84103o0 interfaceC84103o0 = this.f118627k;
            Function1<Integer, Unit> function12 = this.f118628l;
            InterfaceC53434f1 interfaceC53434f12 = this.f118629m;
            InsurtechDialog insurtechDialog = this.f118630n;
            C59781c c59781c = this.f118631o;
            ArrayList<InsurtechClickstreamAnalyticsData> arrayList2 = this.f118632p;
            C2008g c2008g = C2008g.f10113a;
            C2008g.m mVarM7427h = c2008g.m7427h();
            InterfaceC3070c.Companion companion3 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion3.m12808k(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7348k);
            InterfaceC3377c.Companion companion4 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion4.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion4.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion4.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion4.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion4.m14362f());
            C2044s c2044s = C2044s.f10280a;
            InterfaceC3070c.c cVarM12806i = companion3.m12806i();
            Modifier modifierM7350m = C1998d1.m7350m(C3519q2.m15206a(C2043r1.m7573h(companion2, 0.0f, 1, null), "InsurtechRadioButtonSectionOne"), 0.0f, c18518c.m48517z5(interfaceC3048a, i15), 1, null);
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7426g(), cVarM12806i, interfaceC3048a, 48);
            int iM167445a2 = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a, modifierM7350m);
            Function0<InterfaceC3377c> function0M14357a2 = companion4.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a2);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7537b, companion4.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion4.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion4.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion4.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            InsurtechRadioGroup.Option option = (InsurtechRadioGroup.Option) CollectionsKt.firstOrNull(list2);
            EgdsStandardBadge egdsStandardBadge = (option == null || (insurtechRadioButton = option.getInsurtechRadioButton()) == null || (insurtechShoppingRadioButton = insurtechRadioButton.getInsurtechShoppingRadioButton()) == null || (badge = insurtechShoppingRadioButton.getBadge()) == null || (egdsBadge = badge.getEgdsBadge()) == null) ? null : egdsBadge.getEgdsStandardBadge();
            interfaceC3048a.mo12271u(-1157685079);
            if (egdsStandardBadge == null) {
                arrayList = arrayList2;
                function1 = function12;
                z14 = false;
            } else {
                arrayList = arrayList2;
                function1 = function12;
                z14 = false;
                C35325f.m105605c(C1998d1.m7352o(C3519q2.m15206a(companion2, "InsurtechRightCTABadge"), 0.0f, 0.0f, c18518c.m48112A5(interfaceC3048a, i15), 0.0f, 11, null), egdsStandardBadge, null, interfaceC3048a, 0, 4);
                Unit unit = Unit.f159932a;
            }
            interfaceC3048a.mo12262r();
            boolean z15 = z14;
            C2049t1.m7612a(InterfaceC2035o1.m7538e(c2038p1, companion2, 1.0f, false, 2, null), interfaceC3048a, z15 ? 1 : 0);
            RadioButtonAttributes radioButtonAttributes = new RadioButtonAttributes(null, false, C2043r1.m7565I(companion2, null, z15, 3, null), null, 11, null);
            int iM93843w = C31577a0.m93843w(interfaceC53434f12);
            interfaceC3048a.mo12271u(-1157657835);
            boolean zMo12268t = interfaceC3048a.mo12268t(interfaceC53434f1) | interfaceC3048a.mo12203Q(list3) | interfaceC3048a.mo12268t(function3) | interfaceC3048a.mo12203Q(insurtechRadioGroupWrapper3) | interfaceC3048a.mo12203Q(interfaceC84103o0);
            final Function1<Integer, Unit> function13 = function1;
            boolean zMo12268t2 = zMo12268t | interfaceC3048a.mo12268t(function13);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t2 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                insurtechRadioGroupWrapper = insurtechRadioGroupWrapper3;
                Object obj = new Function1() { // from class: h92.b0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return C31577a0.b.m93848h(interfaceC53434f1, list3, function3, insurtechRadioGroupWrapper, interfaceC84103o0, function13, ((Integer) obj2).intValue());
                    }
                };
                interfaceC3048a.mo12187I(obj);
                objMo12199O = obj;
            } else {
                insurtechRadioGroupWrapper = insurtechRadioGroupWrapper3;
            }
            interfaceC3048a.mo12262r();
            C75493a.m236679a(radioButtonAttributes, 0, iM93843w, (Function1) objMo12199O, C31576a.f118614a.m93805a(), interfaceC3048a, RadioButtonAttributes.f351961e | 24576, 2);
            InterfaceC3048a interfaceC3048a2 = interfaceC3048a;
            interfaceC3048a2.mo12244l();
            C2049t1.m7612a(C2043r1.m7574i(companion2, c18518c.m48112A5(interfaceC3048a2, i15)), interfaceC3048a2, 0);
            String label = (list == null || (eGDSRadioButtonAttributes = (EGDSRadioButtonAttributes) CollectionsKt.m123365x0(list, 0)) == null) ? null : eGDSRadioButtonAttributes.getLabel();
            interfaceC3048a2.mo12271u(-530193025);
            if (label == null) {
                companion = companion2;
                insurtechRadioGroupWrapper2 = insurtechRadioGroupWrapper;
            } else {
                companion = companion2;
                insurtechRadioGroupWrapper2 = insurtechRadioGroupWrapper;
                C18465v0.m46468a(label, new AbstractC52073a.d(EnumC52076d.f208149f, null, 0, null, 14, null), C1998d1.m7352o(companion2, 0.0f, 0.0f, c18518c.m48128C5(interfaceC3048a2, i15), 0.0f, 11, null), 0, 0, null, interfaceC3048a, AbstractC52073a.d.f208128f << 3, 56);
                interfaceC3048a2 = interfaceC3048a;
                Unit unit2 = Unit.f159932a;
            }
            interfaceC3048a2.mo12262r();
            C2049t1.m7612a(C2043r1.m7574i(companion, c18518c.m48517z5(interfaceC3048a2, i15)), interfaceC3048a2, 0);
            C31577a0.m93839s(insurtechRadioGroupWrapper2, interfaceC3048a2, 0);
            C2049t1.m7612a(C2043r1.m7574i(companion, c18518c.m48128C5(interfaceC3048a2, i15)), interfaceC3048a2, 0);
            interfaceC3048a2.mo12271u(-530169982);
            if (insurtechBenefitSection != null) {
                C31577a0.m93830j(insurtechBenefitSection, insurtechDialog, c59781c, arrayList, interfaceC3048a2, 0, 0);
                Unit unit3 = Unit.f159932a;
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
            m93849g(interfaceC2006f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: InsurtechRadioRightCTAWrapper.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: h92.a0$c */
    public static final class c implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53434f1 f118633d;

        /* renamed from: e */
        public final /* synthetic */ List<String> f118634e;

        /* renamed from: f */
        public final /* synthetic */ Function3<String, InsurtechRadioGroupWrapper, Integer, Unit> f118635f;

        /* renamed from: g */
        public final /* synthetic */ InsurtechRadioGroupWrapper f118636g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC84103o0 f118637h;

        /* renamed from: i */
        public final /* synthetic */ Function1<Integer, Unit> f118638i;

        /* renamed from: j */
        public final /* synthetic */ List<EGDSRadioButtonAttributes> f118639j;

        /* renamed from: k */
        public final /* synthetic */ InterfaceC53434f1 f118640k;

        /* compiled from: InsurtechRadioRightCTAWrapper.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: h92.a0$c$a */
        public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ List<EGDSRadioButtonAttributes> f118641d;

            public a(List<EGDSRadioButtonAttributes> list) {
                this.f118641d = list;
            }

            /* renamed from: a */
            public final void m93853a(InterfaceC3048a interfaceC3048a, int i14) {
                EGDSRadioButtonAttributes eGDSRadioButtonAttributes;
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-2060075164, i14, -1, "com.eg.shareduicomponents.insurtech.common.RadioButtonSection.<anonymous>.<anonymous>.<anonymous>.<anonymous> (InsurtechRadioRightCTAWrapper.kt:305)");
                }
                List<EGDSRadioButtonAttributes> list = this.f118641d;
                String label = (list == null || (eGDSRadioButtonAttributes = (EGDSRadioButtonAttributes) CollectionsKt.m123365x0(list, 1)) == null) ? null : eGDSRadioButtonAttributes.getLabel();
                if (label != null) {
                    C18465v0.m46468a(label, new AbstractC52073a.d(EnumC52076d.f208149f, null, 0, null, 14, null), C1998d1.m7352o(Modifier.INSTANCE, 0.0f, 0.0f, C18518c.f60317a.m48128C5(interfaceC3048a, C18518c.f60318b), 0.0f, 11, null), 0, 0, null, interfaceC3048a, AbstractC52073a.d.f208128f << 3, 56);
                }
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m93853a(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public c(InterfaceC53434f1 interfaceC53434f1, List<String> list, Function3<? super String, ? super InsurtechRadioGroupWrapper, ? super Integer, Unit> function3, InsurtechRadioGroupWrapper insurtechRadioGroupWrapper, InterfaceC84103o0 interfaceC84103o0, Function1<? super Integer, Unit> function1, List<EGDSRadioButtonAttributes> list2, InterfaceC53434f1 interfaceC53434f12) {
            this.f118633d = interfaceC53434f1;
            this.f118634e = list;
            this.f118635f = function3;
            this.f118636g = insurtechRadioGroupWrapper;
            this.f118637h = interfaceC84103o0;
            this.f118638i = function1;
            this.f118639j = list2;
            this.f118640k = interfaceC53434f12;
        }

        /* renamed from: h */
        public static final Unit m93851h(InterfaceC53434f1 interfaceC53434f1, List list, Function3 function3, InsurtechRadioGroupWrapper insurtechRadioGroupWrapper, InterfaceC84103o0 interfaceC84103o0, Function1 function1, int i14) {
            C31577a0.m93818L(interfaceC53434f1, list, function3, insurtechRadioGroupWrapper, false, true, interfaceC84103o0, function1);
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m93852g(InterfaceC2006f1 it, InterfaceC3048a interfaceC3048a, int i14) {
            EGDSRadioButtonAttributes eGDSRadioButtonAttributes;
            Intrinsics.checkNotNullParameter(it, "it");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(868023739, i14, -1, "com.eg.shareduicomponents.insurtech.common.RadioButtonSection.<anonymous>.<anonymous> (InsurtechRadioRightCTAWrapper.kt:284)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7348k(companion, c18518c.m48144E5(interfaceC3048a, i15)), "InsurtechRadioButtonSectionTwo");
            final InterfaceC53434f1 interfaceC53434f1 = this.f118633d;
            final List<String> list = this.f118634e;
            final Function3<String, InsurtechRadioGroupWrapper, Integer, Unit> function3 = this.f118635f;
            final InsurtechRadioGroupWrapper insurtechRadioGroupWrapper = this.f118636g;
            final InterfaceC84103o0 interfaceC84103o0 = this.f118637h;
            final Function1<Integer, Unit> function1 = this.f118638i;
            List<EGDSRadioButtonAttributes> list2 = this.f118639j;
            InterfaceC53434f1 interfaceC53434f12 = this.f118640k;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM15206a);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            RadioButtonAttributes radioButtonAttributes = new RadioButtonAttributes(null, false, C2043r1.m7565I(companion, null, false, 3, null), null, 11, null);
            int iM93845y = C31577a0.m93845y(interfaceC53434f12);
            interfaceC3048a.mo12271u(-530112310);
            boolean zMo12268t = interfaceC3048a.mo12268t(interfaceC53434f1) | interfaceC3048a.mo12203Q(list) | interfaceC3048a.mo12268t(function3) | interfaceC3048a.mo12203Q(insurtechRadioGroupWrapper) | interfaceC3048a.mo12203Q(interfaceC84103o0) | interfaceC3048a.mo12268t(function1);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                Object obj = new Function1() { // from class: h92.c0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return C31577a0.c.m93851h(interfaceC53434f1, list, function3, insurtechRadioGroupWrapper, interfaceC84103o0, function1, ((Integer) obj2).intValue());
                    }
                };
                interfaceC3048a.mo12187I(obj);
                objMo12199O = obj;
            }
            interfaceC3048a.mo12262r();
            C75493a.m236679a(radioButtonAttributes, 0, iM93845y, (Function1) objMo12199O, C76975c.m241308e(-2060075164, true, new a(list2), interfaceC3048a, 54), interfaceC3048a, RadioButtonAttributes.f351961e | 24576, 2);
            String description = (list2 == null || (eGDSRadioButtonAttributes = (EGDSRadioButtonAttributes) CollectionsKt.m123365x0(list2, 1)) == null) ? null : eGDSRadioButtonAttributes.getDescription();
            interfaceC3048a.mo12271u(-530068629);
            if (description != null) {
                C18465v0.m46468a(description, new AbstractC52073a.c(null, null, 0, null, 15, null), C1998d1.m7352o(C3519q2.m15206a(companion, "InsurtechRightCTADescription"), 0.0f, c18518c.m48112A5(interfaceC3048a, i15), c18518c.m48152F5(interfaceC3048a, i15), c18518c.m48112A5(interfaceC3048a, i15), 1, null), 0, 0, null, interfaceC3048a, AbstractC52073a.c.f208127f << 3, 56);
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
            m93852g(interfaceC2006f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: InsurtechRadioRightCTAWrapper.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.insurtech.common.InsurtechRadioRightCTAWrapperKt$handleClickRadio$1", m123675f = "InsurtechRadioRightCTAWrapper.kt", m123676l = {372}, m123677m = "invokeSuspend")
    /* renamed from: h92.a0$d */
    public static final class d extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f118642d;

        /* renamed from: e */
        public final /* synthetic */ List<String> f118643e;

        /* renamed from: f */
        public final /* synthetic */ Function3<String, InsurtechRadioGroupWrapper, Integer, Unit> f118644f;

        /* renamed from: g */
        public final /* synthetic */ InsurtechRadioGroupWrapper f118645g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC53434f1 f118646h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public d(List<String> list, Function3<? super String, ? super InsurtechRadioGroupWrapper, ? super Integer, Unit> function3, InsurtechRadioGroupWrapper insurtechRadioGroupWrapper, InterfaceC53434f1 interfaceC53434f1, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f118643e = list;
            this.f118644f = function3;
            this.f118645g = insurtechRadioGroupWrapper;
            this.f118646h = interfaceC53434f1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.f118643e, this.f118644f, this.f118645g, this.f118646h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f118642d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                this.f118642d = 1;
                if (C84143y0.m264760b(300L, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            String str = this.f118643e.get(1);
            if (str != null) {
                this.f118644f.invoke(str, this.f118645g, Boxing.m123672d(this.f118646h.getIntValue()));
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((d) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: InsurtechRadioRightCTAWrapper.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.insurtech.common.InsurtechRadioRightCTAWrapperKt$handleClickRadio$2", m123675f = "InsurtechRadioRightCTAWrapper.kt", m123676l = {385}, m123677m = "invokeSuspend")
    /* renamed from: h92.a0$e */
    public static final class e extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f118647d;

        /* renamed from: e */
        public final /* synthetic */ List<String> f118648e;

        /* renamed from: f */
        public final /* synthetic */ Function3<String, InsurtechRadioGroupWrapper, Integer, Unit> f118649f;

        /* renamed from: g */
        public final /* synthetic */ InsurtechRadioGroupWrapper f118650g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC53434f1 f118651h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public e(List<String> list, Function3<? super String, ? super InsurtechRadioGroupWrapper, ? super Integer, Unit> function3, InsurtechRadioGroupWrapper insurtechRadioGroupWrapper, InterfaceC53434f1 interfaceC53434f1, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f118648e = list;
            this.f118649f = function3;
            this.f118650g = insurtechRadioGroupWrapper;
            this.f118651h = interfaceC53434f1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e(this.f118648e, this.f118649f, this.f118650g, this.f118651h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f118647d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                this.f118647d = 1;
                if (C84143y0.m264760b(300L, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            String str = this.f118648e.get(0);
            if (str != null) {
                this.f118649f.invoke(str, this.f118650g, Boxing.m123672d(this.f118651h.getIntValue()));
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((e) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: A */
    public static final Unit m93807A(InterfaceC53434f1 interfaceC53434f1, List list, Function3 function3, InsurtechRadioGroupWrapper insurtechRadioGroupWrapper, InterfaceC84103o0 interfaceC84103o0, Function1 function1) {
        m93818L(interfaceC53434f1, list, function3, insurtechRadioGroupWrapper, true, false, interfaceC84103o0, function1);
        return Unit.f159932a;
    }

    /* renamed from: B */
    public static final Unit m93808B(InterfaceC53434f1 interfaceC53434f1, List list, Function3 function3, InsurtechRadioGroupWrapper insurtechRadioGroupWrapper, InterfaceC84103o0 interfaceC84103o0, Function1 function1) {
        m93818L(interfaceC53434f1, list, function3, insurtechRadioGroupWrapper, false, true, interfaceC84103o0, function1);
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final Unit m93809C(String str, InsurtechRadioGroupWrapper insurtechRadioGroupWrapper, int i14, InsurtechDialog insurtechDialog, C59781c c59781c, InterfaceC2306b interfaceC2306b, ArrayList arrayList, Function3 function3, Function1 function1, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m93841u(str, insurtechRadioGroupWrapper, i14, insurtechDialog, c59781c, interfaceC2306b, arrayList, function3, function1, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final void m93810D(final float f14, final float f15, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1901325447);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12277w(f14) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12277w(f15) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1901325447, i15, -1, "com.eg.shareduicomponents.insurtech.common.RadioGroupScrim (InsurtechRadioRightCTAWrapper.kt:473)");
            }
            Modifier modifierM6778d = C1882e.m6778d(C2043r1.m7589x(C3519q2.m15206a(Modifier.INSTANCE, "RadioGroupScrimComponent"), f14, f15), Color.INSTANCE.m13137g(), null, 2, null);
            interfaceC3048aMo12172C.mo12271u(-1310067090);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: h92.w
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C31577a0.m93811E();
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM8471d = C2258n.m8471d(modifierM6778d, false, null, null, (Function0) objMo12199O, 7, null);
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM8471d);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2024l c2024l = C2024l.f10204a;
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: h92.x
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C31577a0.m93812F(f14, f15, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: E */
    public static final Unit m93811E() {
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final Unit m93812F(float f14, float f15, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m93810D(f14, f15, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: L */
    public static final void m93818L(InterfaceC53434f1 interfaceC53434f1, List<String> list, Function3<? super String, ? super InsurtechRadioGroupWrapper, ? super Integer, Unit> function3, InsurtechRadioGroupWrapper insurtechRadioGroupWrapper, boolean z14, boolean z15, InterfaceC84103o0 interfaceC84103o0, Function1<? super Integer, Unit> function1) {
        if (1 != interfaceC53434f1.getIntValue() && z15) {
            interfaceC53434f1.setIntValue(1);
            function1.invoke(1);
            C84086k.m264625d(interfaceC84103o0, null, null, new d(list, function3, insurtechRadioGroupWrapper, interfaceC53434f1, null), 3, null);
        } else {
            if (interfaceC53434f1.getIntValue() == 0 || !z14) {
                return;
            }
            interfaceC53434f1.setIntValue(0);
            function1.invoke(0);
            C84086k.m264625d(interfaceC84103o0, null, null, new e(list, function3, insurtechRadioGroupWrapper, interfaceC53434f1, null), 3, null);
        }
    }

    /* renamed from: M */
    public static final InsurtechBenefitSection m93819M(List<InsurtechRadioGroup.Option> list, List<String> list2, List<EGDSRadioButtonAttributes> list3) {
        InsurtechHeadingTemplate insurtechHeadingTemplate;
        InsurtechHeadingTemplate insurtechHeadingTemplate2;
        InsurtechHeadingTemplate.Header header;
        EgdsHeading egdsHeading;
        InsurtechShoppingRadioButton.Item item;
        EgdsRadioButton egdsRadioButton;
        InsurtechPriceRadioButton.Item item2;
        EgdsRadioButton egdsRadioButton2;
        InsurtechPriceRadioButton.Item item3;
        EgdsRadioButton egdsRadioButton3;
        String value;
        InsurtechShoppingRadioButton.Body body;
        InsurtechShoppingRadioButtonSection insurtechShoppingRadioButtonSection;
        List<InsurtechShoppingRadioButtonSection.Content> listM132820a;
        InsurtechShoppingRadioButton.Item item4;
        EgdsRadioButton egdsRadioButton4;
        String value2;
        if (list == null) {
            return null;
        }
        InsurtechBenefitSection insurtechBenefitSection = null;
        for (InsurtechRadioGroup.Option option : list) {
            InsurtechShoppingRadioButton insurtechShoppingRadioButton = option.getInsurtechRadioButton().getInsurtechShoppingRadioButton();
            if (insurtechShoppingRadioButton != null && (item4 = insurtechShoppingRadioButton.getItem()) != null && (egdsRadioButton4 = item4.getEgdsRadioButton()) != null && (value2 = egdsRadioButton4.getValue()) != null) {
                list2.add(value2);
            }
            InsurtechShoppingRadioButton insurtechShoppingRadioButton2 = option.getInsurtechRadioButton().getInsurtechShoppingRadioButton();
            if (insurtechShoppingRadioButton2 != null && (body = insurtechShoppingRadioButton2.getBody()) != null && (insurtechShoppingRadioButtonSection = body.getInsurtechShoppingRadioButtonSection()) != null && (listM132820a = insurtechShoppingRadioButtonSection.m132820a()) != null && !listM132820a.isEmpty()) {
                Iterator<T> it = listM132820a.iterator();
                while (it.hasNext()) {
                    InsurtechBenefitSection insurtechBenefitSection2 = ((InsurtechShoppingRadioButtonSection.Content) it.next()).getCheckoutInsurtechShoppingModuleSection().getInsurtechBenefitSection();
                    if (insurtechBenefitSection2 != null) {
                        insurtechBenefitSection = insurtechBenefitSection2;
                    }
                }
            }
            InsurtechPriceRadioButton insurtechPriceRadioButton = option.getInsurtechRadioButton().getInsurtechPriceRadioButton();
            if (insurtechPriceRadioButton != null && (item3 = insurtechPriceRadioButton.getItem()) != null && (egdsRadioButton3 = item3.getEgdsRadioButton()) != null && (value = egdsRadioButton3.getValue()) != null) {
                list2.add(value);
            }
            InsurtechShoppingRadioButton insurtechShoppingRadioButton3 = option.getInsurtechRadioButton().getInsurtechShoppingRadioButton();
            if (insurtechShoppingRadioButton3 != null && (item = insurtechShoppingRadioButton3.getItem()) != null && (egdsRadioButton = item.getEgdsRadioButton()) != null) {
                String label = egdsRadioButton.getLabel();
                InsurtechPriceRadioButton insurtechPriceRadioButton2 = option.getInsurtechRadioButton().getInsurtechPriceRadioButton();
                list3.add(new EGDSRadioButtonAttributes(label, (String) null, (insurtechPriceRadioButton2 == null || (item2 = insurtechPriceRadioButton2.getItem()) == null || (egdsRadioButton2 = item2.getEgdsRadioButton()) == null) ? null : egdsRadioButton2.getDescription(), !egdsRadioButton.getDisabled(), 2, (DefaultConstructorMarker) null));
            }
            InsurtechPriceRadioButton insurtechPriceRadioButton3 = option.getInsurtechRadioButton().getInsurtechPriceRadioButton();
            if (insurtechPriceRadioButton3 != null) {
                InsurtechPriceRadioButton.Heading heading = insurtechPriceRadioButton3.getHeading();
                String text = (heading == null || (insurtechHeadingTemplate2 = heading.getInsurtechHeadingTemplate()) == null || (header = insurtechHeadingTemplate2.getHeader()) == null || (egdsHeading = header.getEgdsHeading()) == null) ? null : egdsHeading.getText();
                if (text == null) {
                    text = "";
                }
                InsurtechPriceRadioButton.Heading heading2 = insurtechPriceRadioButton3.getHeading();
                String subHeading = (heading2 == null || (insurtechHeadingTemplate = heading2.getInsurtechHeadingTemplate()) == null) ? null : insurtechHeadingTemplate.getSubHeading();
                if (subHeading == null) {
                    subHeading = "";
                }
                list3.add(new EGDSRadioButtonAttributes(text, (String) null, subHeading, !insurtechPriceRadioButton3.getItem().getEgdsRadioButton().getDisabled(), 2, (DefaultConstructorMarker) null));
            }
        }
        return insurtechBenefitSection;
    }

    /* renamed from: N */
    public static final Pair<Integer, Integer> m93820N(InterfaceC53434f1 interfaceC53434f1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        int i17;
        interfaceC3048a.mo12271u(869412797);
        int i18 = -1;
        if (C3049b.m12463J()) {
            C3049b.m12472S(869412797, i16, -1, "com.eg.shareduicomponents.insurtech.common.setIndex (InsurtechRadioRightCTAWrapper.kt:401)");
        }
        int intValue = interfaceC53434f1.getIntValue();
        if (intValue != -1) {
            i17 = 0;
            if (intValue == 0) {
                i18 = 0;
                i17 = -1;
            }
        } else {
            i17 = -1;
        }
        Pair<Integer, Integer> pair = new Pair<>(Integer.valueOf(i18), Integer.valueOf(i17));
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return pair;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:71:? A[RETURN, SYNTHETIC] */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m93830j(final p390ku.InsurtechBenefitSection r19, final p390ku.InsurtechDialog r20, p92.C59781c r21, java.util.ArrayList<nu.InsurtechClickstreamAnalyticsData> r22, androidx.compose.runtime.InterfaceC3048a r23, final int r24, final int r25) {
        /*
            Method dump skipped, instructions count: 260
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: h92.C31577a0.m93830j(ku.u0, ku.h1, p92.c, java.util.ArrayList, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: k */
    public static final Unit m93831k(InsurtechBenefitSection insurtechBenefitSection, InsurtechDialog insurtechDialog, C59781c c59781c, ArrayList arrayList, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m93830j(insurtechBenefitSection, insurtechDialog, c59781c, arrayList, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x020e  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0263  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x026f  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0273  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x02fd  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0317  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0324  */
    /* JADX WARN: Removed duplicated region for block: B:176:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0127  */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m93832l(@org.jetbrains.annotations.NotNull final androidx.compose.p019ui.Modifier r21, @org.jetbrains.annotations.NotNull final p390ku.InsurtechRadioGroupWrapper r22, final boolean r23, final int r24, java.lang.String r25, p390ku.InsurtechDialog r26, p92.C59781c r27, @org.jetbrains.annotations.NotNull final androidx.compose.foundation.relocation.InterfaceC2306b r28, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function3<? super java.lang.String, ? super p390ku.InsurtechRadioGroupWrapper, ? super java.lang.Integer, kotlin.Unit> r29, java.util.ArrayList<nu.InsurtechClickstreamAnalyticsData> r30, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> r31, androidx.compose.runtime.InterfaceC3048a r32, final int r33, final int r34, final int r35) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 833
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: h92.C31577a0.m93832l(androidx.compose.ui.Modifier, ku.e6, boolean, int, java.lang.String, ku.h1, p92.c, androidx.compose.foundation.relocation.b, kotlin.jvm.functions.Function3, java.util.ArrayList, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: m */
    public static final float m93833m(InterfaceC53449i1<C42759h> interfaceC53449i1) {
        return interfaceC53449i1.getValue().m134769v();
    }

    /* renamed from: n */
    public static final Unit m93834n(Modifier modifier, InsurtechRadioGroupWrapper insurtechRadioGroupWrapper, boolean z14, int i14, String str, InsurtechDialog insurtechDialog, C59781c c59781c, InterfaceC2306b interfaceC2306b, Function3 function3, ArrayList arrayList, Function1 function1, int i15, int i16, int i17, InterfaceC3048a interfaceC3048a, int i18) throws Resources.NotFoundException {
        m93832l(modifier, insurtechRadioGroupWrapper, z14, i14, str, insurtechDialog, c59781c, interfaceC2306b, function3, arrayList, function1, interfaceC3048a, C53512x1.m167679a(i15 | 1), C53512x1.m167679a(i16), i17);
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final void m93835o(InterfaceC53449i1<C42759h> interfaceC53449i1, float f14) {
        interfaceC53449i1.setValue(C42759h.m134760k(f14));
    }

    /* renamed from: p */
    public static final float m93836p(InterfaceC53449i1<C42759h> interfaceC53449i1) {
        return interfaceC53449i1.getValue().m134769v();
    }

    /* renamed from: q */
    public static final void m93837q(InterfaceC53449i1<C42759h> interfaceC53449i1, float f14) {
        interfaceC53449i1.setValue(C42759h.m134760k(f14));
    }

    /* renamed from: r */
    public static final Unit m93838r(InterfaceC42755d interfaceC42755d, InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, InterfaceC3348w boxCoordinates) {
        Intrinsics.checkNotNullParameter(boxCoordinates, "boxCoordinates");
        m93835o(interfaceC53449i1, interfaceC42755d.mo6764w(C42769r.m134845f(boxCoordinates.mo14052b())));
        m93837q(interfaceC53449i12, interfaceC42755d.mo6764w(C42769r.m134846g(boxCoordinates.mo14052b())));
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final void m93839s(final InsurtechRadioGroupWrapper insurtechRadioGroupWrapper, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1746852569);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(insurtechRadioGroupWrapper) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1746852569, i15, -1, "com.eg.shareduicomponents.insurtech.common.PriceDetailsSection (InsurtechRadioRightCTAWrapper.kt:486)");
            }
            Modifier modifierM7352o = C1998d1.m7352o(Modifier.INSTANCE, 0.0f, C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7352o);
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
            interfaceC3048aMo12172C.mo12271u(880649263);
            Iterator<T> it = insurtechRadioGroupWrapper.getInsurtechRadioGroup().getInsurtechRadioGroup().m131693a().iterator();
            while (it.hasNext()) {
                InsurtechShoppingRadioButton insurtechShoppingRadioButton = ((InsurtechRadioGroup.Option) it.next()).getInsurtechRadioButton().getInsurtechShoppingRadioButton();
                InsurtechShoppingRadioButton.Price price = insurtechShoppingRadioButton != null ? insurtechShoppingRadioButton.getPrice() : null;
                interfaceC3048aMo12172C.mo12271u(880653031);
                if (price != null) {
                    Modifier.Companion companion2 = Modifier.INSTANCE;
                    Modifier modifierM15206a = C3519q2.m15206a(companion2, "InsurtechPrice");
                    InterfaceC3070c.Companion companion3 = InterfaceC3070c.INSTANCE;
                    C18465v0.m46468a(price.getInsurancePricePresentation().getText(), new AbstractC52073a.e(EnumC52076d.f208149f, null, 0, null, 14, null), c2044s.mo7548c(modifierM15206a, companion3.m12808k()), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.e.f208129f << 3, 56);
                    C18465v0.m46468a(price.getInsurancePricePresentation().getSubstring(), new AbstractC52073a.b(null, null, 0, null, 15, null), C3519q2.m15206a(c2044s.mo7548c(companion2, companion3.m12807j()), "InsurtechPriceMessage"), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.b.f208126f << 3, 56);
                }
                interfaceC3048aMo12172C.mo12262r();
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: h92.z
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C31577a0.m93840t(insurtechRadioGroupWrapper, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: t */
    public static final Unit m93840t(InsurtechRadioGroupWrapper insurtechRadioGroupWrapper, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m93839s(insurtechRadioGroupWrapper, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0277  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0287  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x02a6  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x02b4  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x02d7  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0436  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0446  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0452  */
    /* JADX WARN: Removed duplicated region for block: B:199:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x010d  */
    /* renamed from: u */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m93841u(java.lang.String r35, final p390ku.InsurtechRadioGroupWrapper r36, final int r37, final p390ku.InsurtechDialog r38, final p92.C59781c r39, androidx.compose.foundation.relocation.InterfaceC2306b r40, java.util.ArrayList<nu.InsurtechClickstreamAnalyticsData> r41, final kotlin.jvm.functions.Function3<? super java.lang.String, ? super p390ku.InsurtechRadioGroupWrapper, ? super java.lang.Integer, kotlin.Unit> r42, final kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> r43, androidx.compose.runtime.InterfaceC3048a r44, final int r45, final int r46) {
        /*
            Method dump skipped, instructions count: 1132
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: h92.C31577a0.m93841u(java.lang.String, ku.e6, int, ku.h1, p92.c, androidx.compose.foundation.relocation.b, java.util.ArrayList, kotlin.jvm.functions.Function3, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: v */
    public static final Modifier m93842v(InterfaceC2306b interfaceC2306b, String str, boolean z14) {
        Modifier modifierM8650b = C2308d.m8650b(Modifier.INSTANCE, interfaceC2306b);
        return z14 ? C3519q2.m15206a(C43318i.m136612b(modifierM8650b), "InsurtechRadioGroupWrapperSelection") : str != null ? C3519q2.m15206a(C43318i.m136611a(modifierM8650b), "InsurtechRadioGroupWrapperError") : C3519q2.m15206a(modifierM8650b, "InsurtechRadioGroupWrapper");
    }

    /* renamed from: w */
    public static final int m93843w(InterfaceC53434f1 interfaceC53434f1) {
        return interfaceC53434f1.getIntValue();
    }

    /* renamed from: x */
    public static final void m93844x(InterfaceC53434f1 interfaceC53434f1, int i14) {
        interfaceC53434f1.setIntValue(i14);
    }

    /* renamed from: y */
    public static final int m93845y(InterfaceC53434f1 interfaceC53434f1) {
        return interfaceC53434f1.getIntValue();
    }

    /* renamed from: z */
    public static final void m93846z(InterfaceC53434f1 interfaceC53434f1, int i14) {
        interfaceC53434f1.setIntValue(i14);
    }
}
