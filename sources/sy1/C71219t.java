package sy1;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.eg.sharedui.NoTestCoverageGenerated;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import du3.C23268a;
import hn.DestinationHeadingExpandoPeek;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p244fn.DestinationGuideHeadingQuery;
import p396l2.C42759h;
import p396l2.C42769r;
import p396l2.InterfaceC42755d;
import p658v0.C76975c;
import p659v1.InterfaceC77038w;
import sy1.C71219t;
import xv3.InterfaceC84103o0;

/* compiled from: ReadMoreLessComponent.kt */
@NoTestCoverageGenerated
@Metadata(m122959d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aB\u0010\n\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022!\u0010\t\u001a\u001d\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b0\u0004H\u0001¢\u0006\u0004\b\n\u0010\u000b\u001a^\u0010\u0011\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u00022\b\b\u0002\u0010\u000f\u001a\u00020\f2\b\b\u0002\u0010\u0010\u001a\u00020\f2!\u0010\t\u001a\u001d\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b0\u0004H\u0003¢\u0006\u0004\b\u0011\u0010\u0012\u001aB\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00132!\u0010\u0016\u001a\u001d\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\b0\u0004H\u0002¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u001f\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u0017\u0010\u001d\u001a\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001d\u0010\u001e\u001ae\u0010\"\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00022!\u0010\u001f\u001a\u001d\u0012\u0013\u0012\u00110\u0013¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0014\u0012\u0004\u0012\u00020\b0\u00042!\u0010!\u001a\u001d\u0012\u0013\u0012\u00110\u0013¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b( \u0012\u0004\u0012\u00020\b0\u0004H\u0003¢\u0006\u0004\b\"\u0010#\u001a`\u0010*\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010%\u001a\u00020$2\b\b\u0002\u0010'\u001a\u00020&2\b\b\u0002\u0010)\u001a\u00020(2!\u0010\u001f\u001a\u001d\u0012\u0013\u0012\u00110\u0013¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0014\u0012\u0004\u0012\u00020\b0\u0004H\u0003¢\u0006\u0004\b*\u0010+\u001am\u0010.\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\f2!\u0010\u001f\u001a\u001d\u0012\u0013\u0012\u00110\u0013¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0014\u0012\u0004\u0012\u00020\b0\u00042!\u0010!\u001a\u001d\u0012\u0013\u0012\u00110\u0013¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0014\u0012\u0004\u0012\u00020\b0\u00042\u000e\b\u0002\u0010-\u001a\b\u0012\u0004\u0012\u00020\b0,H\u0003¢\u0006\u0004\b.\u0010/¨\u00061²\u0006\u000e\u0010\u0014\u001a\u00020\u00138\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u0015\u001a\u00020\u00138\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u000e\u001a\u00020\u00028\n@\nX\u008a\u008e\u0002²\u0006\u000e\u00100\u001a\u00020\u00028\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lfn/a$e;", "dataOfQuery", "", "isExpand", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "newValue", "", "updateIsExpand", "D", "(Lfn/a$e;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "", TextNodeElement.JSON_PROPERTY_TEXT, "isLinkVisible", "expandLabel", "collapseLabel", "Q", "(Ljava/lang/String;ZZLjava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Ll2/h;", "displayHeight", "childHeight", "updateLinkVisibility", "b0", "(FFLkotlin/jvm/functions/Function1;)V", "", "a0", "(FF)F", "percentageToShow", "Z", "(F)Z", "callbackDisplayHeight", "childrenHeight", "callBackTotalHeight", "T", "(Ljava/lang/String;ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "", "maxLines", "Li2/t;", "overflowText", "Ll2/d;", "density", "s", "(Ljava/lang/String;ZIILl2/d;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Lkotlin/Function0;", "addContentIfAlreadyCalculate", "w", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "calculateHeightFirstTime", "destination_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: sy1.t */
/* loaded from: classes18.dex */
public final class C71219t {

    /* compiled from: ReadMoreLessComponent.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.destination.heading.subcomponent.readmore.ReadMoreLessComponentKt$CalculateHeightOfTextViewsExpandCollapse$4$1", m123675f = "ReadMoreLessComponent.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: sy1.t$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f285364d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f285365e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC53449i1<Boolean> interfaceC53449i1, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f285365e = interfaceC53449i1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f285365e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f285364d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            C71219t.m222832y(this.f285365e, false);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ReadMoreLessComponent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: sy1.t$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f285366d;

        /* renamed from: e */
        public final /* synthetic */ String f285367e;

        public b(boolean z14, String str) {
            this.f285366d = z14;
            this.f285367e = str;
        }

        /* renamed from: h */
        public static final Unit m222835h(C42759h c42759h) {
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m222836g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1911417075, i14, -1, "com.eg.shareduicomponents.destination.heading.subcomponent.readmore.DestinationHeadingExpandoPeek.<anonymous> (ReadMoreLessComponent.kt:109)");
            }
            if (this.f285366d) {
                String str = this.f285367e;
                interfaceC3048a.mo12271u(-564697100);
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: sy1.u
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C71219t.b.m222835h((C42759h) obj);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                C71219t.m222826s(str, false, 0, 0, null, (Function1) objMo12199O, interfaceC3048a, 196656, 28);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m222836g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ReadMoreLessComponent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: sy1.t$c */
    public static final class c implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f285368d;

        public c(String str) {
            this.f285368d = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: h */
        public static final Unit m222838h(C42759h c42759h) {
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m222839g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1346539820, i14, -1, "com.eg.shareduicomponents.destination.heading.subcomponent.readmore.DestinationHeadingExpandoPeek.<anonymous> (ReadMoreLessComponent.kt:101)");
            }
            String str = this.f285368d;
            interfaceC3048a.mo12271u(-564705744);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: sy1.v
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C71219t.c.m222838h((C42759h) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C71219t.m222826s(str, true, 0, 0, null, (Function1) objMo12199O, interfaceC3048a, 196656, 28);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m222839g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ReadMoreLessComponent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy1.t$d */
    public static final class d implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f285369d;

        /* renamed from: e */
        public final /* synthetic */ boolean f285370e;

        /* renamed from: f */
        public final /* synthetic */ Function1<C42759h, Unit> f285371f;

        /* JADX WARN: Multi-variable type inference failed */
        public d(String str, boolean z14, Function1<? super C42759h, Unit> function1) {
            this.f285369d = str;
            this.f285370e = z14;
            this.f285371f = function1;
        }

        /* renamed from: a */
        public final void m222840a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(306204556, i14, -1, "com.eg.shareduicomponents.destination.heading.subcomponent.readmore.DestinationHeadingTextViewComponentAfterCalculateHeight.<anonymous> (ReadMoreLessComponent.kt:162)");
            }
            C71219t.m222826s(this.f285369d, this.f285370e, 0, 0, null, this.f285371f, interfaceC3048a, 0, 28);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m222840a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final Unit m222780A(Function1 function1, C42759h c42759h) {
        function1.invoke(c42759h);
        return Unit.f159932a;
    }

    /* renamed from: B */
    public static final Unit m222781B(InterfaceC53449i1 interfaceC53449i1) {
        m222832y(interfaceC53449i1, false);
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final Unit m222782C(String str, Function1 function1, Function1 function12, Function2 function2, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m222830w(str, function1, function12, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final void m222783D(@NotNull final DestinationGuideHeadingQuery.DestinationHeading dataOfQuery, final boolean z14, @NotNull final Function1<? super Boolean, Unit> updateIsExpand, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a.Companion companion;
        boolean z15;
        DestinationHeadingExpandoPeek destinationHeadingExpandoPeek;
        DestinationHeadingExpandoPeek destinationHeadingExpandoPeek2;
        Intrinsics.checkNotNullParameter(dataOfQuery, "dataOfQuery");
        Intrinsics.checkNotNullParameter(updateIsExpand, "updateIsExpand");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1085561123);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(dataOfQuery) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(updateIsExpand) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1085561123, i15, -1, "com.eg.shareduicomponents.destination.heading.subcomponent.readmore.DestinationHeadingComponentReadMoreReadLess (ReadMoreLessComponent.kt:33)");
            }
            String description = dataOfQuery.getDescription();
            if (description == null) {
                description = "";
            }
            interfaceC3048aMo12172C.mo12271u(-360495450);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion2 = InterfaceC3048a.INSTANCE;
            String expandedLabel = null;
            if (objMo12199O == companion2.m12453a()) {
                objMo12199O = C53513x2.m167685f(C42759h.m134760k(C42759h.m134762p(0)), null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-360491098);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion2.m12453a()) {
                objMo12199O2 = C53513x2.m167685f(C42759h.m134760k(C42759h.m134762p(0)), null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            final InterfaceC53449i1 interfaceC53449i12 = (InterfaceC53449i1) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-360489177);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O3 == companion2.m12453a()) {
                objMo12199O3 = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            final InterfaceC53449i1 interfaceC53449i13 = (InterfaceC53449i1) objMo12199O3;
            interfaceC3048aMo12172C.mo12262r();
            if (m222784E(interfaceC53449i1) == 0.0f || m222792M(interfaceC53449i12) == 0.0f) {
                interfaceC3048aMo12172C.mo12271u(1709862178);
                interfaceC3048aMo12172C.mo12271u(-360480566);
                Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O4 == companion2.m12453a()) {
                    objMo12199O4 = new Function1() { // from class: sy1.b
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C71219t.m222785F(interfaceC53449i1, interfaceC53449i12, interfaceC53449i13, (C42759h) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O4);
                }
                Function1 function1 = (Function1) objMo12199O4;
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12271u(-360467994);
                Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O5 == companion2.m12453a()) {
                    objMo12199O5 = new Function1() { // from class: sy1.k
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C71219t.m222787H(interfaceC53449i12, interfaceC53449i1, interfaceC53449i13, (C42759h) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O5);
                }
                interfaceC3048aMo12172C.mo12262r();
                m222799T(description, z14, function1, (Function1) objMo12199O5, interfaceC3048aMo12172C, (i15 & 112) | 3456);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(1710768215);
                if (z14 || !(m222794O(interfaceC53449i13) || z14)) {
                    companion = companion2;
                    z15 = true;
                } else {
                    companion = companion2;
                    z15 = false;
                }
                boolean zM222794O = m222794O(interfaceC53449i13);
                DestinationGuideHeadingQuery.ExpandoPeek expandoPeek = dataOfQuery.getExpandoPeek();
                String collapsedLabel = (expandoPeek == null || (destinationHeadingExpandoPeek2 = expandoPeek.getDestinationHeadingExpandoPeek()) == null) ? null : destinationHeadingExpandoPeek2.getCollapsedLabel();
                if (collapsedLabel == null) {
                    collapsedLabel = "";
                }
                DestinationGuideHeadingQuery.ExpandoPeek expandoPeek2 = dataOfQuery.getExpandoPeek();
                if (expandoPeek2 != null && (destinationHeadingExpandoPeek = expandoPeek2.getDestinationHeadingExpandoPeek()) != null) {
                    expandedLabel = destinationHeadingExpandoPeek.getExpandedLabel();
                }
                if (expandedLabel == null) {
                    expandedLabel = "";
                }
                interfaceC3048aMo12172C.mo12271u(-360444554);
                boolean z16 = (i15 & 896) == 256;
                Object objMo12199O6 = interfaceC3048aMo12172C.mo12199O();
                if (z16 || objMo12199O6 == companion.m12453a()) {
                    objMo12199O6 = new Function1() { // from class: sy1.l
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C71219t.m222789J(updateIsExpand, ((Boolean) obj).booleanValue());
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O6);
                }
                interfaceC3048aMo12172C.mo12262r();
                m222796Q(description, z15, zM222794O, collapsedLabel, expandedLabel, (Function1) objMo12199O6, interfaceC3048aMo12172C, 0, 0);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: sy1.m
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C71219t.m222790K(dataOfQuery, z14, updateIsExpand, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: E */
    public static final float m222784E(InterfaceC53449i1<C42759h> interfaceC53449i1) {
        return interfaceC53449i1.getValue().m134769v();
    }

    /* renamed from: F */
    public static final Unit m222785F(InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, final InterfaceC53449i1 interfaceC53449i13, C42759h c42759h) {
        if (C42759h.m134764r(m222784E(interfaceC53449i1), C42759h.m134762p(0))) {
            m222791L(interfaceC53449i1, c42759h.m134769v());
            m222809b0(m222784E(interfaceC53449i1), m222792M(interfaceC53449i12), new Function1() { // from class: sy1.c
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C71219t.m222786G(interfaceC53449i13, ((Boolean) obj).booleanValue());
                }
            });
        }
        return Unit.f159932a;
    }

    /* renamed from: G */
    public static final Unit m222786G(InterfaceC53449i1 interfaceC53449i1, boolean z14) {
        m222795P(interfaceC53449i1, z14);
        return Unit.f159932a;
    }

    /* renamed from: H */
    public static final Unit m222787H(InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, final InterfaceC53449i1 interfaceC53449i13, C42759h c42759h) {
        if (C42759h.m134764r(m222792M(interfaceC53449i1), C42759h.m134762p(0))) {
            m222793N(interfaceC53449i1, c42759h.m134769v());
            m222809b0(m222784E(interfaceC53449i12), m222792M(interfaceC53449i1), new Function1() { // from class: sy1.p
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C71219t.m222788I(interfaceC53449i13, ((Boolean) obj).booleanValue());
                }
            });
        }
        return Unit.f159932a;
    }

    /* renamed from: I */
    public static final Unit m222788I(InterfaceC53449i1 interfaceC53449i1, boolean z14) {
        m222795P(interfaceC53449i1, z14);
        return Unit.f159932a;
    }

    /* renamed from: J */
    public static final Unit m222789J(Function1 function1, boolean z14) {
        function1.invoke(Boolean.valueOf(z14));
        return Unit.f159932a;
    }

    /* renamed from: K */
    public static final Unit m222790K(DestinationGuideHeadingQuery.DestinationHeading destinationHeading, boolean z14, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m222783D(destinationHeading, z14, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: L */
    public static final void m222791L(InterfaceC53449i1<C42759h> interfaceC53449i1, float f14) {
        interfaceC53449i1.setValue(C42759h.m134760k(f14));
    }

    /* renamed from: M */
    public static final float m222792M(InterfaceC53449i1<C42759h> interfaceC53449i1) {
        return interfaceC53449i1.getValue().m134769v();
    }

    /* renamed from: N */
    public static final void m222793N(InterfaceC53449i1<C42759h> interfaceC53449i1, float f14) {
        interfaceC53449i1.setValue(C42759h.m134760k(f14));
    }

    /* renamed from: O */
    public static final boolean m222794O(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: P */
    public static final void m222795P(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:102:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0150  */
    /* renamed from: Q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m222796Q(final java.lang.String r23, final boolean r24, final boolean r25, java.lang.String r26, java.lang.String r27, final kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r28, androidx.compose.runtime.InterfaceC3048a r29, final int r30, final int r31) {
        /*
            Method dump skipped, instructions count: 362
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: sy1.C71219t.m222796Q(java.lang.String, boolean, boolean, java.lang.String, java.lang.String, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: R */
    public static final Unit m222797R(Function1 function1, boolean z14) {
        function1.invoke(Boolean.valueOf(z14));
        return Unit.f159932a;
    }

    /* renamed from: S */
    public static final Unit m222798S(String str, boolean z14, boolean z15, String str2, String str3, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m222796Q(str, z14, z15, str2, str3, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: T */
    public static final void m222799T(String str, final boolean z14, final Function1<? super C42759h, Unit> function1, final Function1<? super C42759h, Unit> function12, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        String str2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(372151736);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function12) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            str2 = str;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(372151736, i15, -1, "com.eg.shareduicomponents.destination.heading.subcomponent.readmore.DestinationHeadingTextViewComponentAfterCalculateHeight (ReadMoreLessComponent.kt:152)");
            }
            interfaceC3048aMo12172C.mo12271u(2008417218);
            boolean z15 = (i15 & 896) == 256;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z15 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: sy1.q
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C71219t.m222800U(function1, (C42759h) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            Function1 function13 = (Function1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(2008420032);
            boolean z16 = (i15 & 7168) == 2048;
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (z16 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function1() { // from class: sy1.r
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C71219t.m222801V(function12, (C42759h) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            str2 = str;
            m222830w(str2, function13, (Function1) objMo12199O2, C76975c.m241308e(306204556, true, new d(str, z14, function1), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, (i15 & 14) | 3072, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            final String str3 = str2;
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: sy1.s
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C71219t.m222802W(str3, z14, function1, function12, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: U */
    public static final Unit m222800U(Function1 function1, C42759h c42759h) {
        function1.invoke(c42759h);
        return Unit.f159932a;
    }

    /* renamed from: V */
    public static final Unit m222801V(Function1 function1, C42759h c42759h) {
        function1.invoke(c42759h);
        return Unit.f159932a;
    }

    /* renamed from: W */
    public static final Unit m222802W(String str, boolean z14, Function1 function1, Function1 function12, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m222799T(str, z14, function1, function12, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: Z */
    public static final boolean m222805Z(float f14) {
        return !(f14 == 1.0f);
    }

    /* renamed from: a0 */
    public static final float m222807a0(float f14, float f15) {
        if (C42759h.m134761m(f14, f15) < 0) {
            return f14 / f15;
        }
        return 1.0f;
    }

    /* renamed from: b0 */
    public static final void m222809b0(float f14, float f15, Function1<? super Boolean, Unit> function1) {
        if (f14 == 0.0f || f15 == 0.0f) {
            return;
        }
        function1.invoke(Boolean.valueOf(m222805Z(m222807a0(f14, f15))));
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:129:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0158  */
    /* renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m222826s(final java.lang.String r22, final boolean r23, int r24, int r25, p396l2.InterfaceC42755d r26, final kotlin.jvm.functions.Function1<? super p396l2.C42759h, kotlin.Unit> r27, androidx.compose.runtime.InterfaceC3048a r28, final int r29, final int r30) {
        /*
            Method dump skipped, instructions count: 462
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: sy1.C71219t.m222826s(java.lang.String, boolean, int, int, l2.d, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: t */
    public static final Unit m222827t(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final Unit m222828u(Function1 function1, InterfaceC42755d interfaceC42755d, C42769r c42769r) {
        function1.invoke(C42759h.m134760k(interfaceC42755d.mo6764w(C42769r.m134845f(c42769r.getPackedValue()))));
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final Unit m222829v(String str, boolean z14, int i14, int i15, InterfaceC42755d interfaceC42755d, Function1 function1, int i16, int i17, InterfaceC3048a interfaceC3048a, int i18) {
        m222826s(str, z14, i14, i15, interfaceC42755d, function1, interfaceC3048a, C53512x1.m167679a(i16 | 1), i17);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:92:? A[RETURN, SYNTHETIC] */
    /* renamed from: w */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m222830w(final java.lang.String r20, final kotlin.jvm.functions.Function1<? super p396l2.C42759h, kotlin.Unit> r21, final kotlin.jvm.functions.Function1<? super p396l2.C42759h, kotlin.Unit> r22, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r23, androidx.compose.runtime.InterfaceC3048a r24, final int r25, final int r26) {
        /*
            Method dump skipped, instructions count: 458
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: sy1.C71219t.m222830w(java.lang.String, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: x */
    public static final boolean m222831x(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: y */
    public static final void m222832y(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: z */
    public static final Unit m222833z(Function1 function1, C42759h c42759h) {
        function1.invoke(c42759h);
        return Unit.f159932a;
    }
}
