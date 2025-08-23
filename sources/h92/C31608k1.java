package h92;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3073a;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import du3.C23268a;
import ge.EgdsExpandoPeekFragment;
import ge.EgdsIconText;
import h92.C31608k1;
import ke.ClientSideAnalytics;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p390ku.InsurtechTestimonialFragment;
import p396l2.C42759h;
import p396l2.C42769r;
import p396l2.InterfaceC42755d;
import p658v0.C76975c;
import p659v1.InterfaceC77038w;
import p724x1.TextLayoutResult;
import qq1.C62934o;
import s72.C68042r;
import tz2.InterfaceC74590v;
import xv3.InterfaceC84103o0;

/* compiled from: TestimonialComponent.kt */
@Metadata(m122959d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a5\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\b\u0010\t\u001a)\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a'\u0010\u0010\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u0010\u0010\u0011\u001am\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042!\u0010\u0019\u001a\u001d\u0012\u0013\u0012\u00110\u0015¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u0018\u0012\u0004\u0012\u00020\u00070\u00142!\u0010\u001b\u001a\u001d\u0012\u0013\u0012\u00110\u0015¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u001a\u0012\u0004\u0012\u00020\u00070\u0014H\u0003¢\u0006\u0004\b\u001c\u0010\u001d\u001au\u0010 \u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u00042!\u0010\u0019\u001a\u001d\u0012\u0013\u0012\u00110\u0015¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u0018\u0012\u0004\u0012\u00020\u00070\u00142!\u0010\u001b\u001a\u001d\u0012\u0013\u0012\u00110\u0015¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u0018\u0012\u0004\u0012\u00020\u00070\u00142\u000e\b\u0002\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00070\u001eH\u0003¢\u0006\u0004\b \u0010!\u001aZ\u0010&\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\"\u001a\u00020\u00042\u0006\u0010#\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042!\u0010%\u001a\u001d\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b($\u0012\u0004\u0012\u00020\u00070\u0014H\u0003¢\u0006\u0004\b&\u0010'\u001af\u0010*\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020\u00042\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010)\u001a\u00020(2\u0006\u0010\u0006\u001a\u00020\u00042!\u0010\u0019\u001a\u001d\u0012\u0013\u0012\u00110\u0015¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u0018\u0012\u0004\u0012\u00020\u00070\u0014H\u0003¢\u0006\u0004\b*\u0010+\u001a'\u0010,\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0004H\u0007¢\u0006\u0004\b,\u0010-\u001aB\u00100\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u00152\u0006\u0010.\u001a\u00020\u00152!\u0010/\u001a\u001d\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\"\u0012\u0004\u0012\u00020\u00070\u0014H\u0002¢\u0006\u0004\b0\u00101\u001a+\u00103\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u000e2\u0012\u00102\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070\u0014H\u0001¢\u0006\u0004\b3\u00104\u001a\u001f\u00106\u001a\u0002052\u0006\u0010\u0018\u001a\u00020\u00152\u0006\u0010.\u001a\u00020\u0015H\u0002¢\u0006\u0004\b6\u00107\u001a\u0017\u00109\u001a\u00020\u00042\u0006\u00108\u001a\u000205H\u0002¢\u0006\u0004\b9\u0010:¨\u0006?²\u0006\u000e\u0010\u0018\u001a\u00020\u00158\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010.\u001a\u00020\u00158\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\"\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010#\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010;\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010=\u001a\u0004\u0018\u00010<8\nX\u008a\u0084\u0002²\u0006\u000e\u0010>\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lku/na;", "testimonialData", "", "showBorder", "isRightCTAEnabled", "", "j0", "(Landroidx/compose/ui/Modifier;Lku/na;ZZLandroidx/compose/runtime/a;II)V", "l0", "(Landroidx/compose/ui/Modifier;Lku/na;ZLandroidx/compose/runtime/a;II)V", "Lge/m3;", "expandoData", "", GrowthMobileProviderImpl.MESSAGE, "I", "(Lge/m3;Ljava/lang/String;ZLandroidx/compose/runtime/a;I)V", TextNodeElement.JSON_PROPERTY_TEXT, "isExpand", "Lkotlin/Function1;", "Ll2/h;", "Lkotlin/ParameterName;", "name", "displayHeight", "callbackDisplayHeight", "childrenHeight", "callBackTotalHeight", "f0", "(Ljava/lang/String;ZZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lkotlin/Function0;", "addContentIfAlreadyCalculate", "y", "(Ljava/lang/String;ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "isLinkVisible", "expanded", "newValue", "updateIsExpand", "X", "(Lge/m3;Ljava/lang/String;ZZZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Ll2/d;", "density", "b0", "(Ljava/lang/String;ZZLandroidx/compose/ui/Modifier;Ll2/d;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "n0", "(Landroidx/compose/ui/Modifier;Lku/na;ZLandroidx/compose/runtime/a;I)V", "totalHeight", "updateLinkVisibility", "w0", "(FFLkotlin/jvm/functions/Function1;)V", "onTwoLines", "F", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "", "v0", "(FF)F", "percentageToShow", "u0", "(F)Z", "calculateHeightFirstTime", "Lke/l;", "trackingEvent", "isTwoLines", "insurtech_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: h92.k1 */
/* loaded from: classes19.dex */
public final class C31608k1 {

    /* compiled from: TestimonialComponent.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.insurtech.common.TestimonialComponentKt$CalculateHeightOfTextViewsExpandCollapse$4$1", m123675f = "TestimonialComponent.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: h92.k1$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f118785d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f118786e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC53449i1<Boolean> interfaceC53449i1, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f118786e = interfaceC53449i1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f118786e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f118785d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            C31608k1.m93878A(this.f118786e, false);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: TestimonialComponent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: h92.k1$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f118787d;

        /* renamed from: e */
        public final /* synthetic */ String f118788e;

        /* renamed from: f */
        public final /* synthetic */ boolean f118789f;

        public b(boolean z14, String str, boolean z15) {
            this.f118787d = z14;
            this.f118788e = str;
            this.f118789f = z15;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: h */
        public static final Unit m93954h(C42759h c42759h) {
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m93955g(InterfaceC3048a interfaceC3048a, int i14) {
            String str;
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-435312698, i14, -1, "com.eg.shareduicomponents.insurtech.common.ExpandoWidget.<anonymous>.<anonymous> (TestimonialComponent.kt:275)");
            }
            if (this.f118787d) {
                String strSubstring = this.f118788e.substring(0, 40);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                str = StringsKt.m130352t1(strSubstring).toString() + "...";
            } else {
                str = this.f118788e;
            }
            String str2 = str;
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "Testimonial component collapsed text");
            boolean z14 = this.f118787d;
            boolean z15 = this.f118789f;
            interfaceC3048a.mo12271u(1139166307);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: h92.l1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C31608k1.b.m93954h((C42759h) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C31608k1.m93907b0(str2, false, z14, modifierM15206a, null, z15, (Function1) objMo12199O, interfaceC3048a, 1575984, 16);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m93955g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: TestimonialComponent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: h92.k1$c */
    public static final class c implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f118790d;

        /* renamed from: e */
        public final /* synthetic */ boolean f118791e;

        /* renamed from: f */
        public final /* synthetic */ boolean f118792f;

        public c(String str, boolean z14, boolean z15) {
            this.f118790d = str;
            this.f118791e = z14;
            this.f118792f = z15;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: h */
        public static final Unit m93957h(C42759h c42759h) {
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m93958g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2092420955, i14, -1, "com.eg.shareduicomponents.insurtech.common.ExpandoWidget.<anonymous>.<anonymous> (TestimonialComponent.kt:287)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "Testimonial component expanded text");
            String str = this.f118790d;
            boolean z14 = this.f118791e;
            boolean z15 = this.f118792f;
            interfaceC3048a.mo12271u(1139179715);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: h92.m1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C31608k1.c.m93957h((C42759h) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C31608k1.m93907b0(str, true, z14, modifierM15206a, null, z15, (Function1) objMo12199O, interfaceC3048a, 1575984, 16);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m93958g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: TestimonialComponent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: h92.k1$d */
    public static final class d implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f118793d;

        /* renamed from: e */
        public final /* synthetic */ boolean f118794e;

        /* renamed from: f */
        public final /* synthetic */ boolean f118795f;

        /* renamed from: g */
        public final /* synthetic */ Function1<C42759h, Unit> f118796g;

        /* JADX WARN: Multi-variable type inference failed */
        public d(String str, boolean z14, boolean z15, Function1<? super C42759h, Unit> function1) {
            this.f118793d = str;
            this.f118794e = z14;
            this.f118795f = z15;
            this.f118796g = function1;
        }

        /* renamed from: a */
        public final void m93959a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1920326096, i14, -1, "com.eg.shareduicomponents.insurtech.common.ExpandoWidgetHeightCalculate.<anonymous> (TestimonialComponent.kt:187)");
            }
            C31608k1.m93907b0(this.f118793d, this.f118794e, false, null, null, this.f118795f, this.f118796g, interfaceC3048a, 384, 24);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m93959a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: TestimonialComponent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: h92.k1$e */
    public static final class e implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InsurtechTestimonialFragment f118797d;

        /* renamed from: e */
        public final /* synthetic */ boolean f118798e;

        public e(InsurtechTestimonialFragment insurtechTestimonialFragment, boolean z14) {
            this.f118797d = insurtechTestimonialFragment;
            this.f118798e = z14;
        }

        /* renamed from: a */
        public final void m93960a(InterfaceC2006f1 it, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(it, "it");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-384209510, i14, -1, "com.eg.shareduicomponents.insurtech.common.TestimonialComponent.<anonymous> (TestimonialComponent.kt:67)");
            }
            C31608k1.m93927l0(C1998d1.m7348k(Modifier.INSTANCE, C18518c.f60317a.m48120B5(interfaceC3048a, C18518c.f60318b)), this.f118797d, this.f118798e, interfaceC3048a, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
            m93960a(interfaceC2006f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final void m93878A(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: B */
    public static final Unit m93879B(Function1 function1, C42759h c42759h) {
        function1.invoke(c42759h);
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final Unit m93880C(Function1 function1, C42759h c42759h) {
        function1.invoke(c42759h);
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final Unit m93881D(InterfaceC53449i1 interfaceC53449i1) {
        m93878A(interfaceC53449i1, false);
        return Unit.f159932a;
    }

    /* renamed from: E */
    public static final Unit m93882E(String str, boolean z14, Function1 function1, Function1 function12, Function2 function2, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m93951y(str, z14, function1, function12, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final void m93883F(@NotNull final String text, @NotNull final Function1<? super Boolean, Unit> onTwoLines, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(onTwoLines, "onTwoLines");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(355509842);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(text) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onTwoLines) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(355509842, i15, -1, "com.eg.shareduicomponents.insurtech.common.DetectTwoLineText (TestimonialComponent.kt:392)");
            }
            AbstractC52073a.c cVar = new AbstractC52073a.c(null, null, 0, null, 15, null);
            Modifier modifierM12816a = C3073a.m12816a(C2043r1.m7574i(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), C42759h.m134762p(0)), 0.0f);
            interfaceC3048aMo12172C.mo12271u(1606414691);
            boolean z14 = (i15 & 112) == 32;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: h92.j1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C31608k1.m93884G(onTwoLines, (TextLayoutResult) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18465v0.m46468a(text, cVar, modifierM12816a, 0, Integer.MAX_VALUE, (Function1) objMo12199O, interfaceC3048aMo12172C, (i15 & 14) | 24960 | (AbstractC52073a.c.f208127f << 3), 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: h92.n0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C31608k1.m93885H(text, onTwoLines, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: G */
    public static final Unit m93884G(Function1 function1, TextLayoutResult layoutResult) {
        Intrinsics.checkNotNullParameter(layoutResult, "layoutResult");
        function1.invoke(Boolean.valueOf(layoutResult.m257703n() <= 2));
        return Unit.f159932a;
    }

    /* renamed from: H */
    public static final Unit m93885H(String str, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m93883F(str, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: I */
    public static final void m93886I(EgdsExpandoPeekFragment egdsExpandoPeekFragment, String str, boolean z14, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final boolean z15;
        final String str2;
        final EgdsExpandoPeekFragment egdsExpandoPeekFragment2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2002320224);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(egdsExpandoPeekFragment) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            egdsExpandoPeekFragment2 = egdsExpandoPeekFragment;
            str2 = str;
            z15 = z14;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(2002320224, i15, -1, "com.eg.shareduicomponents.insurtech.common.ExpandoComponent (TestimonialComponent.kt:126)");
            }
            interfaceC3048aMo12172C.mo12271u(-935885793);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(C42759h.m134760k(C42759h.m134762p(0)), null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-935881953);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = C53513x2.m167685f(C42759h.m134760k(C42759h.m134762p(0)), null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            final InterfaceC53449i1 interfaceC53449i12 = (InterfaceC53449i1) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-935880032);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            final InterfaceC53449i1 interfaceC53449i13 = (InterfaceC53449i1) objMo12199O3;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-935878240);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O4 == companion.m12453a()) {
                objMo12199O4 = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            final InterfaceC53449i1 interfaceC53449i14 = (InterfaceC53449i1) objMo12199O4;
            interfaceC3048aMo12172C.mo12262r();
            if (m93899V(interfaceC53449i1) == 0.0f || m93887J(interfaceC53449i12) == 0.0f) {
                interfaceC3048aMo12172C.mo12271u(1052671246);
                boolean zM93891N = m93891N(interfaceC53449i14);
                interfaceC3048aMo12172C.mo12271u(-935868765);
                Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O5 == companion.m12453a()) {
                    objMo12199O5 = new Function1() { // from class: h92.q0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C31608k1.m93893P(interfaceC53449i1, interfaceC53449i12, interfaceC53449i13, (C42759h) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O5);
                }
                Function1 function1 = (Function1) objMo12199O5;
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12271u(-935856193);
                Object objMo12199O6 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O6 == companion.m12453a()) {
                    objMo12199O6 = new Function1() { // from class: h92.r0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C31608k1.m93895R(interfaceC53449i12, interfaceC53449i1, interfaceC53449i13, (C42759h) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O6);
                }
                interfaceC3048aMo12172C.mo12262r();
                z15 = z14;
                m93915f0(str, zM93891N, z15, function1, (Function1) objMo12199O6, interfaceC3048aMo12172C, (i15 & 896) | ((i15 >> 3) & 14) | 27648);
                str2 = str;
                interfaceC3048aMo12172C.mo12262r();
                egdsExpandoPeekFragment2 = egdsExpandoPeekFragment;
            } else {
                str2 = str;
                interfaceC3048aMo12172C.mo12271u(-935844173);
                boolean zM93889L = m93889L(interfaceC53449i13);
                boolean zM93891N2 = m93891N(interfaceC53449i14);
                interfaceC3048aMo12172C.mo12271u(-935841693);
                Object objMo12199O7 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O7 == companion.m12453a()) {
                    objMo12199O7 = new Function1() { // from class: h92.s0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C31608k1.m93897T(interfaceC53449i14, ((Boolean) obj).booleanValue());
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O7);
                }
                interfaceC3048aMo12172C.mo12262r();
                egdsExpandoPeekFragment2 = egdsExpandoPeekFragment;
                m93901X(egdsExpandoPeekFragment2, str2, zM93889L, zM93891N2, z14, (Function1) objMo12199O7, interfaceC3048aMo12172C, (i15 & 14) | 196608 | (i15 & 112) | ((i15 << 6) & 57344));
                z15 = z14;
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: h92.t0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C31608k1.m93898U(egdsExpandoPeekFragment2, str2, z15, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: J */
    public static final float m93887J(InterfaceC53449i1<C42759h> interfaceC53449i1) {
        return interfaceC53449i1.getValue().m134769v();
    }

    /* renamed from: K */
    public static final void m93888K(InterfaceC53449i1<C42759h> interfaceC53449i1, float f14) {
        interfaceC53449i1.setValue(C42759h.m134760k(f14));
    }

    /* renamed from: L */
    public static final boolean m93889L(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: M */
    public static final void m93890M(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: N */
    public static final boolean m93891N(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: O */
    public static final void m93892O(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: P */
    public static final Unit m93893P(InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, final InterfaceC53449i1 interfaceC53449i13, C42759h c42759h) {
        if (C42759h.m134764r(m93899V(interfaceC53449i1), C42759h.m134762p(0))) {
            m93900W(interfaceC53449i1, c42759h.m134769v());
            m93949w0(m93899V(interfaceC53449i1), m93887J(interfaceC53449i12), new Function1() { // from class: h92.b1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C31608k1.m93894Q(interfaceC53449i13, ((Boolean) obj).booleanValue());
                }
            });
        }
        return Unit.f159932a;
    }

    /* renamed from: Q */
    public static final Unit m93894Q(InterfaceC53449i1 interfaceC53449i1, boolean z14) {
        m93890M(interfaceC53449i1, z14);
        return Unit.f159932a;
    }

    /* renamed from: R */
    public static final Unit m93895R(InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, final InterfaceC53449i1 interfaceC53449i13, C42759h c42759h) {
        if (C42759h.m134764r(m93887J(interfaceC53449i1), C42759h.m134762p(0))) {
            m93888K(interfaceC53449i1, c42759h.m134769v());
            m93949w0(m93899V(interfaceC53449i12), m93887J(interfaceC53449i1), new Function1() { // from class: h92.w0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C31608k1.m93896S(interfaceC53449i13, ((Boolean) obj).booleanValue());
                }
            });
        }
        return Unit.f159932a;
    }

    /* renamed from: S */
    public static final Unit m93896S(InterfaceC53449i1 interfaceC53449i1, boolean z14) {
        m93890M(interfaceC53449i1, z14);
        return Unit.f159932a;
    }

    /* renamed from: T */
    public static final Unit m93897T(InterfaceC53449i1 interfaceC53449i1, boolean z14) {
        m93892O(interfaceC53449i1, z14);
        return Unit.f159932a;
    }

    /* renamed from: U */
    public static final Unit m93898U(EgdsExpandoPeekFragment egdsExpandoPeekFragment, String str, boolean z14, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m93886I(egdsExpandoPeekFragment, str, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: V */
    public static final float m93899V(InterfaceC53449i1<C42759h> interfaceC53449i1) {
        return interfaceC53449i1.getValue().m134769v();
    }

    /* renamed from: W */
    public static final void m93900W(InterfaceC53449i1<C42759h> interfaceC53449i1, float f14) {
        interfaceC53449i1.setValue(C42759h.m134760k(f14));
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x021d  */
    /* renamed from: X */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m93901X(final ge.EgdsExpandoPeekFragment r22, final java.lang.String r23, final boolean r24, final boolean r25, final boolean r26, final kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r27, androidx.compose.runtime.InterfaceC3048a r28, final int r29) {
        /*
            Method dump skipped, instructions count: 566
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: h92.C31608k1.m93901X(ge.m3, java.lang.String, boolean, boolean, boolean, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int):void");
    }

    /* renamed from: Y */
    public static final ClientSideAnalytics m93902Y(InterfaceC53426d3<ClientSideAnalytics> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* renamed from: Z */
    public static final Unit m93903Z(Function1 function1, InterfaceC74590v interfaceC74590v, InterfaceC53426d3 interfaceC53426d3, boolean z14) {
        function1.invoke(Boolean.valueOf(z14));
        C68042r.m213549l(interfaceC74590v, m93902Y(interfaceC53426d3));
        return Unit.f159932a;
    }

    /* renamed from: a0 */
    public static final Unit m93905a0(EgdsExpandoPeekFragment egdsExpandoPeekFragment, String str, boolean z14, boolean z15, boolean z16, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m93901X(egdsExpandoPeekFragment, str, z14, z15, z16, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:138:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0112  */
    /* renamed from: b0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m93907b0(final java.lang.String r25, final boolean r26, final boolean r27, androidx.compose.p019ui.Modifier r28, p396l2.InterfaceC42755d r29, final boolean r30, final kotlin.jvm.functions.Function1<? super p396l2.C42759h, kotlin.Unit> r31, androidx.compose.runtime.InterfaceC3048a r32, final int r33, final int r34) {
        /*
            Method dump skipped, instructions count: 523
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: h92.C31608k1.m93907b0(java.lang.String, boolean, boolean, androidx.compose.ui.Modifier, l2.d, boolean, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: c0 */
    public static final Unit m93909c0(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        return Unit.f159932a;
    }

    /* renamed from: d0 */
    public static final Unit m93911d0(Function1 function1, InterfaceC42755d interfaceC42755d, C42769r c42769r) {
        function1.invoke(C42759h.m134760k(interfaceC42755d.mo6764w(C42769r.m134845f(c42769r.getPackedValue()))));
        return Unit.f159932a;
    }

    /* renamed from: e0 */
    public static final Unit m93913e0(String str, boolean z14, boolean z15, Modifier modifier, InterfaceC42755d interfaceC42755d, boolean z16, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m93907b0(str, z14, z15, modifier, interfaceC42755d, z16, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: f0 */
    public static final void m93915f0(String str, final boolean z14, boolean z15, final Function1<? super C42759h, Unit> function1, final Function1<? super C42759h, Unit> function12, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        String str2;
        boolean z16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1479471419);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z15) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function12) ? 16384 : Segment.SIZE;
        }
        if ((i15 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            str2 = str;
            z16 = z15;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1479471419, i15, -1, "com.eg.shareduicomponents.insurtech.common.ExpandoWidgetHeightCalculate (TestimonialComponent.kt:177)");
            }
            interfaceC3048aMo12172C.mo12271u(-1558451404);
            boolean z17 = (i15 & 7168) == 2048;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z17 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: h92.y0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C31608k1.m93917g0(function1, (C42759h) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            Function1 function13 = (Function1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-1558448590);
            boolean z18 = (57344 & i15) == 16384;
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (z18 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function1() { // from class: h92.z0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C31608k1.m93919h0(function12, (C42759h) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            str2 = str;
            z16 = z15;
            m93951y(str2, z16, function13, (Function1) objMo12199O2, C76975c.m241308e(1920326096, true, new d(str, z14, z15, function1), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, (i15 & 14) | 24576 | ((i15 >> 3) & 112), 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            final String str3 = str2;
            final boolean z19 = z16;
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: h92.a1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C31608k1.m93921i0(str3, z14, z19, function1, function12, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: g0 */
    public static final Unit m93917g0(Function1 function1, C42759h c42759h) {
        function1.invoke(c42759h);
        return Unit.f159932a;
    }

    /* renamed from: h0 */
    public static final Unit m93919h0(Function1 function1, C42759h c42759h) {
        function1.invoke(c42759h);
        return Unit.f159932a;
    }

    /* renamed from: i0 */
    public static final Unit m93921i0(String str, boolean z14, boolean z15, Function1 function1, Function1 function12, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m93915f0(str, z14, z15, function1, function12, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:77:? A[RETURN, SYNTHETIC] */
    /* renamed from: j0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m93923j0(androidx.compose.p019ui.Modifier r23, @org.jetbrains.annotations.NotNull final p390ku.InsurtechTestimonialFragment r24, boolean r25, boolean r26, androidx.compose.runtime.InterfaceC3048a r27, final int r28, final int r29) {
        /*
            Method dump skipped, instructions count: 308
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: h92.C31608k1.m93923j0(androidx.compose.ui.Modifier, ku.na, boolean, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: k0 */
    public static final Unit m93925k0(Modifier modifier, InsurtechTestimonialFragment insurtechTestimonialFragment, boolean z14, boolean z15, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m93923j0(modifier, insurtechTestimonialFragment, z14, z15, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: l0 */
    public static final void m93927l0(Modifier modifier, @NotNull final InsurtechTestimonialFragment testimonialData, final boolean z14, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        final Modifier modifier3;
        InterfaceC3048a interfaceC3048a2;
        Modifier modifierM7352o;
        Unit unit;
        Unit unit2;
        InsurtechTestimonialFragment.OnTestimonialHeadingElements onTestimonialHeadingElements;
        Intrinsics.checkNotNullParameter(testimonialData, "testimonialData");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-951525667);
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
            i16 |= interfaceC3048aMo12172C.mo12203Q(testimonialData) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12274v(z14) ? 256 : 128;
        }
        int i18 = i16;
        if ((i18 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier2;
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            modifier3 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-951525667, i18, -1, "com.eg.shareduicomponents.insurtech.common.TestimonialContent (TestimonialComponent.kt:86)");
            }
            InsurtechTestimonialFragment.Expando expando = testimonialData.getExpando();
            EgdsExpandoPeekFragment egdsExpandoPeekFragment = expando != null ? expando.getEgdsExpandoPeekFragment() : null;
            String message = testimonialData.getMessage();
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifier3);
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
            InsurtechTestimonialFragment.Header header = testimonialData.getHeader();
            EgdsIconText egdsIconText = (header == null || (onTestimonialHeadingElements = header.getOnTestimonialHeadingElements()) == null) ? null : onTestimonialHeadingElements.getEgdsIconText();
            interfaceC3048aMo12172C.mo12271u(-1449991428);
            if (egdsIconText == null) {
                interfaceC3048a2 = interfaceC3048aMo12172C;
            } else {
                interfaceC3048a2 = interfaceC3048aMo12172C;
                C62934o.m195910c(C3519q2.m15206a(Modifier.INSTANCE, "Testimonial heading"), egdsIconText, C18518c.f60317a.m48111A4(interfaceC3048aMo12172C, C18518c.f60318b), new AbstractC52073a.c(EnumC52076d.f208149f, null, 0, null, 14, null), interfaceC3048a2, (AbstractC52073a.c.f208127f << 9) | 6, 0);
            }
            interfaceC3048a2.mo12262r();
            if (z14) {
                interfaceC3048a2.mo12271u(-1999675759);
                Modifier.Companion companion2 = Modifier.INSTANCE;
                C18518c c18518c = C18518c.f60317a;
                int i19 = C18518c.f60318b;
                modifierM7352o = C1998d1.m7352o(companion2, c18518c.m48144E5(interfaceC3048a2, i19), c18518c.m48112A5(interfaceC3048a2, i19), 0.0f, 0.0f, 12, null);
                interfaceC3048a2.mo12262r();
            } else {
                interfaceC3048a2.mo12271u(-1999573521);
                modifierM7352o = C1998d1.m7352o(Modifier.INSTANCE, 0.0f, C18518c.f60317a.m48112A5(interfaceC3048a2, C18518c.f60318b), 0.0f, 0.0f, 13, null);
                interfaceC3048a2.mo12262r();
            }
            Modifier modifier4 = modifierM7352o;
            interfaceC3048a2.mo12271u(-1449972717);
            if (message == null) {
                unit2 = null;
            } else {
                interfaceC3048a2.mo12271u(-1449971924);
                if (egdsExpandoPeekFragment == null) {
                    unit = null;
                } else {
                    m93886I(egdsExpandoPeekFragment, message, z14, interfaceC3048a2, i18 & 896);
                    unit = Unit.f159932a;
                }
                interfaceC3048a2.mo12262r();
                interfaceC3048a2.mo12271u(-1449972169);
                if (unit == null) {
                    InterfaceC3048a interfaceC3048a3 = interfaceC3048a2;
                    C18465v0.m46468a(message, new AbstractC52073a.c(null, null, 0, null, 15, null), modifier4, 0, 0, null, interfaceC3048a3, AbstractC52073a.c.f208127f << 3, 56);
                    interfaceC3048a2 = interfaceC3048a3;
                }
                interfaceC3048a2.mo12262r();
                unit2 = Unit.f159932a;
            }
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12271u(-1449972898);
            if (unit2 == null) {
                C2049t1.m7612a(C1998d1.m7352o(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48120B5(interfaceC3048a2, C18518c.f60318b), 7, null), interfaceC3048a2, 0);
            }
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: h92.p0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C31608k1.m93929m0(modifier3, testimonialData, z14, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: m0 */
    public static final Unit m93929m0(Modifier modifier, InsurtechTestimonialFragment insurtechTestimonialFragment, boolean z14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m93927l0(modifier, insurtechTestimonialFragment, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: n0 */
    public static final void m93931n0(@NotNull Modifier modifier, @NotNull final InsurtechTestimonialFragment testimonialData, final boolean z14, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Modifier.Companion companion;
        int i16;
        C18518c c18518c;
        int i17;
        Unit unit;
        InsurtechTestimonialFragment.OnTestimonialHeadingElements onTestimonialHeadingElements;
        final Modifier modifier2 = modifier;
        Intrinsics.checkNotNullParameter(modifier2, "modifier");
        Intrinsics.checkNotNullParameter(testimonialData, "testimonialData");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1708117503);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier2) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(testimonialData) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1708117503, i15, -1, "com.eg.shareduicomponents.insurtech.common.TestimonialNonExpandoComponent (TestimonialComponent.kt:332)");
            }
            InsurtechTestimonialFragment.Expando expando = testimonialData.getExpando();
            EgdsExpandoPeekFragment egdsExpandoPeekFragment = expando != null ? expando.getEgdsExpandoPeekFragment() : null;
            String message = testimonialData.getMessage();
            interfaceC3048aMo12172C.mo12271u(-2095751538);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion2 = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion2.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            Modifier.Companion companion3 = Modifier.INSTANCE;
            C18518c c18518c2 = C18518c.f60317a;
            int i18 = C18518c.f60318b;
            Modifier modifierM7352o = C1998d1.m7352o(companion3, 0.0f, c18518c2.m48144E5(interfaceC3048aMo12172C, i18), 0.0f, 0.0f, 13, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7352o);
            InterfaceC3377c.Companion companion4 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion4.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion4.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion4.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion4.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion4.m14362f());
            C2044s c2044s = C2044s.f10280a;
            InsurtechTestimonialFragment.Header header = testimonialData.getHeader();
            EgdsIconText egdsIconText = (header == null || (onTestimonialHeadingElements = header.getOnTestimonialHeadingElements()) == null) ? null : onTestimonialHeadingElements.getEgdsIconText();
            interfaceC3048aMo12172C.mo12271u(-591628232);
            if (egdsIconText == null) {
                companion = companion3;
            } else {
                companion = companion3;
                C62934o.m195910c(C3519q2.m15206a(companion3, "Testimonial heading"), egdsIconText, c18518c2.m48111A4(interfaceC3048aMo12172C, i18), new AbstractC52073a.c(EnumC52076d.f208149f, null, 0, null, 14, null), interfaceC3048aMo12172C, (AbstractC52073a.c.f208127f << 9) | 6, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-591616701);
            if (message == null) {
                i16 = 0;
                modifier2 = modifier;
                c18518c = c18518c2;
                i17 = i18;
                unit = null;
            } else {
                interfaceC3048aMo12172C.mo12271u(90220701);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O2 == companion2.m12453a()) {
                    objMo12199O2 = new Function1() { // from class: h92.h1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C31608k1.m93937q0(interfaceC53449i1, ((Boolean) obj).booleanValue());
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                m93883F(message, (Function1) objMo12199O2, interfaceC3048aMo12172C, 48);
                if (m93933o0(interfaceC53449i1)) {
                    interfaceC3048aMo12172C.mo12271u(-1498058572);
                    i17 = i18;
                    c18518c = c18518c2;
                    i16 = 0;
                    modifier2 = modifier;
                    C18465v0.m46468a(message, new AbstractC52073a.c(null, null, 0, null, 15, null), modifier2, 0, 0, null, interfaceC3048aMo12172C, (AbstractC52073a.c.f208127f << 3) | ((i15 << 6) & 896), 56);
                    interfaceC3048aMo12172C.mo12262r();
                } else {
                    i16 = 0;
                    modifier2 = modifier;
                    c18518c = c18518c2;
                    i17 = i18;
                    interfaceC3048aMo12172C.mo12271u(-1497856204);
                    if (egdsExpandoPeekFragment != null) {
                        m93886I(egdsExpandoPeekFragment, message, z14, interfaceC3048aMo12172C, i15 & 896);
                        Unit unit2 = Unit.f159932a;
                    }
                    interfaceC3048aMo12172C.mo12262r();
                }
                unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-591616882);
            if (unit == null) {
                C2049t1.m7612a(C1998d1.m7352o(companion, 0.0f, 0.0f, 0.0f, c18518c.m48120B5(interfaceC3048aMo12172C, i17), 7, null), interfaceC3048aMo12172C, i16);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: h92.i1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C31608k1.m93939r0(modifier2, testimonialData, z14, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: o0 */
    public static final boolean m93933o0(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: p0 */
    public static final void m93935p0(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: q0 */
    public static final Unit m93937q0(InterfaceC53449i1 interfaceC53449i1, boolean z14) {
        m93935p0(interfaceC53449i1, z14);
        return Unit.f159932a;
    }

    /* renamed from: r0 */
    public static final Unit m93939r0(Modifier modifier, InsurtechTestimonialFragment insurtechTestimonialFragment, boolean z14, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m93931n0(modifier, insurtechTestimonialFragment, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: u0 */
    public static final boolean m93945u0(float f14) {
        return !(f14 == 1.0f);
    }

    /* renamed from: v0 */
    public static final float m93947v0(float f14, float f15) {
        if (C42759h.m134761m(f14, f15) < 0) {
            return f14 / f15;
        }
        return 1.0f;
    }

    /* renamed from: w0 */
    public static final void m93949w0(float f14, float f15, Function1<? super Boolean, Unit> function1) {
        if (f14 == 0.0f || f15 == 0.0f) {
            return;
        }
        function1.invoke(Boolean.valueOf(m93945u0(m93947v0(f14, f15))));
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:103:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01d8  */
    /* renamed from: y */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m93951y(final java.lang.String r21, final boolean r22, final kotlin.jvm.functions.Function1<? super p396l2.C42759h, kotlin.Unit> r23, final kotlin.jvm.functions.Function1<? super p396l2.C42759h, kotlin.Unit> r24, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r25, androidx.compose.runtime.InterfaceC3048a r26, final int r27, final int r28) {
        /*
            Method dump skipped, instructions count: 496
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: h92.C31608k1.m93951y(java.lang.String, boolean, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: z */
    public static final boolean m93952z(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }
}
