package wn1;

import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.utils.Constants;
import com.expedia.cars.utils.CarConstants;
import du3.C23268a;
import java.util.List;
import jm1.C37257n0;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.ContextInput;
import md0.GraphQLPairInput;
import md0.UISignalPayloadSharedInput;
import md0.m82;
import md0.xx1;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p671vh.NewMessageModuleQuery;
import p740xh.MessageModuleDetails;
import p740xh.NewMessageModuleData;
import rz2.C66903q;
import tz2.InterfaceC74589u;
import tz2.InterfaceC74590v;
import uz2.AbstractC76863d;
import vj0.InterfaceC77835d;
import vq1.C78226i;
import wn1.C80082k;
import xn1.C83440c;
import xn1.C83447g;
import xv3.InterfaceC84103o0;
import yn1.C85768a;
import yn1.C85776i;

/* compiled from: NewMessageModule.kt */
@Metadata(m122959d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0084\u0002\u0010!\u001a\u00020\u000f2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2%\b\u0002\u0010\u0010\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u0002¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f0\u000b2\u0016\b\u0002\u0010\u0014\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00120\u00112\u0016\b\u0002\u0010\u0016\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00120\u00112\u0006\u0010\u0018\u001a\u00020\u00172\b\b\u0002\u0010\u001a\u001a\u00020\u00192\u001c\b\u0002\u0010\u001c\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000f0\u001b2\u001e\b\u0002\u0010\u001f\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u001d\u0012\u0006\u0012\u0004\u0018\u00010\u001e0\u000b2\u0016\b\u0002\u0010 \u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00120\u0011H\u0007¢\u0006\u0004\b!\u0010\"\u001a¹\u0001\u0010+\u001a\u00020\u000f2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020$0#2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010&\u001a\u00020\u00062\u0014\u0010\u0010\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u000f0\u000b2\u0006\u0010(\u001a\u00020'2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010*\u001a\u000e\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020\u000f0\u000b2\u001a\u0010\u001c\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000f0\u001b2\u001c\u0010\u001f\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u001d\u0012\u0006\u0012\u0004\u0018\u00010\u001e0\u000bH\u0001¢\u0006\u0004\b+\u0010,\u001as\u00100\u001a\u00020\u000f2\u0006\u0010&\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010(\u001a\u00020'2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010.\u001a\u00020-2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u00172\u000e\u0010%\u001a\n\u0012\u0004\u0012\u00020$\u0018\u00010/2\u001a\u0010\u001c\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000f0\u001bH\u0003¢\u0006\u0004\b0\u00101¨\u00063²\u0006\u000e\u00102\u001a\u00020\u00068\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "", "checkoutSessionId", "Lmd0/m82;", "mmLocation", "", "isErrorBanner", "Ll2/h;", "bottomSpacing", "topSpacing", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "url", "", "onPrimaryLinkClick", "Lma/w0;", "", "Lmd0/df1;", "dynamicData", "Lmd0/fr4;", "serverSideSignalPayload", "Lmd0/xx1;", CarConstants.KEY_LINE_OF_BUSINESS, "Lwn1/a;", "messageModuleViewModel", "Lkotlin/Function2;", "onButtonClick", "Lkotlin/coroutines/Continuation;", "", "scrollToContainerModule", "messageNames", "q", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Lmd0/m82;ZFFLkotlin/jvm/functions/Function1;Lma/w0;Lma/w0;Lmd0/xx1;Lwn1/a;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lma/w0;Landroidx/compose/runtime/a;III)V", "Luz2/d;", "Lvh/b$b;", "messageModuleUi", "shouldShowFallback", "Lwn1/o;", "spacing", "Lwn1/p;", "tracking", "j", "(Luz2/d;Landroidx/compose/ui/Modifier;ZZLkotlin/jvm/functions/Function1;Lwn1/o;Lmd0/m82;Lmd0/xx1;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Ltz2/u;", "telemetryProvider", "Luz2/d$a;", "o", "(ZLandroidx/compose/ui/Modifier;Lwn1/o;Lmd0/m82;Ltz2/u;Ljava/lang/String;Lmd0/xx1;Luz2/d$a;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;I)V", "shouldShowLoadingBanner", "checkout_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: wn1.k */
/* loaded from: classes18.dex */
public final class C80082k {

    /* compiled from: NewMessageModule.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.checkout.messageModule.newMessageModule.NewMessageModuleKt$NewMessageModule$3$1", m123675f = "NewMessageModule.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: wn1.k$a */
    public static final class a extends SuspendLambda implements Function1<Continuation<? super Boolean>, Object> {

        /* renamed from: d */
        public int f330847d;

        public a(Continuation<? super a> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new a(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f330847d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            return Boxing.m123669a(false);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Boolean> continuation) {
            return ((a) create(continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: NewMessageModule.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.checkout.messageModule.newMessageModule.NewMessageModuleKt$NewMessageModule$7$1", m123675f = "NewMessageModule.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: wn1.k$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f330848d;

        /* renamed from: e */
        public final /* synthetic */ C80072a f330849e;

        /* renamed from: f */
        public final /* synthetic */ String f330850f;

        /* renamed from: g */
        public final /* synthetic */ ContextInput f330851g;

        /* renamed from: h */
        public final /* synthetic */ m82 f330852h;

        /* renamed from: i */
        public final /* synthetic */ AbstractC46506w0<List<GraphQLPairInput>> f330853i;

        /* renamed from: j */
        public final /* synthetic */ AbstractC46506w0<List<UISignalPayloadSharedInput>> f330854j;

        /* renamed from: k */
        public final /* synthetic */ AbstractC46506w0<List<String>> f330855k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(C80072a c80072a, String str, ContextInput contextInput, m82 m82Var, AbstractC46506w0<? extends List<GraphQLPairInput>> abstractC46506w0, AbstractC46506w0<? extends List<UISignalPayloadSharedInput>> abstractC46506w02, AbstractC46506w0<? extends List<String>> abstractC46506w03, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f330849e = c80072a;
            this.f330850f = str;
            this.f330851g = contextInput;
            this.f330852h = m82Var;
            this.f330853i = abstractC46506w0;
            this.f330854j = abstractC46506w02;
            this.f330855k = abstractC46506w03;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f330849e, this.f330850f, this.f330851g, this.f330852h, this.f330853i, this.f330854j, this.f330855k, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f330848d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f330849e.m252908z3(this.f330850f, this.f330851g, this.f330852h, this.f330853i, this.f330854j, this.f330855k);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: NewMessageModule.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.checkout.messageModule.newMessageModule.NewMessageModuleKt$NewMessageModule$8$1", m123675f = "NewMessageModule.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: wn1.k$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f330856d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53426d3<AbstractC76863d<NewMessageModuleQuery.Data>> f330857e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC77835d f330858f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC84103o0 f330859g;

        /* renamed from: h */
        public final /* synthetic */ C80072a f330860h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(InterfaceC53426d3<? extends AbstractC76863d<NewMessageModuleQuery.Data>> interfaceC53426d3, InterfaceC77835d interfaceC77835d, InterfaceC84103o0 interfaceC84103o0, C80072a c80072a, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f330857e = interfaceC53426d3;
            this.f330858f = interfaceC77835d;
            this.f330859g = interfaceC84103o0;
            this.f330860h = c80072a;
        }

        /* renamed from: n */
        public static final Unit m252934n(C80072a c80072a, UISignalPayloadSharedInput uISignalPayloadSharedInput, boolean z14) {
            c80072a.m252899q3(AbstractC46506w0.INSTANCE.m146518b(C41062e.m123518e(uISignalPayloadSharedInput)), z14);
            return Unit.f159932a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f330857e, this.f330858f, this.f330859g, this.f330860h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            NewMessageModuleQuery.Data dataMo240752a;
            NewMessageModuleQuery.MessageModule messageModule;
            MessageModuleDetails messageModuleDetails;
            MessageModuleDetails.MessageModuleData messageModuleData;
            NewMessageModuleData newMessageModuleData;
            List<NewMessageModuleData.CheckoutSubscription> listM261829b;
            C23268a.m68194g();
            if (this.f330856d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            if ((this.f330857e.getValue() instanceof AbstractC76863d.Success) && (dataMo240752a = this.f330857e.getValue().mo240752a()) != null && (messageModule = dataMo240752a.getMessageModule()) != null && (messageModuleDetails = messageModule.getMessageModuleDetails()) != null && (messageModuleData = messageModuleDetails.getMessageModuleData()) != null && (newMessageModuleData = messageModuleData.getNewMessageModuleData()) != null && (listM261829b = newMessageModuleData.m261829b()) != null) {
                InterfaceC77835d interfaceC77835d = this.f330858f;
                InterfaceC84103o0 interfaceC84103o0 = this.f330859g;
                final C80072a c80072a = this.f330860h;
                C85776i.m269327n(listM261829b, interfaceC77835d, interfaceC84103o0, new Function2() { // from class: wn1.l
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        return C80082k.c.m252934n(c80072a, (UISignalPayloadSharedInput) obj2, ((Boolean) obj3).booleanValue());
                    }
                });
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: NewMessageModule.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.checkout.messageModule.newMessageModule.NewMessageModuleKt$NewMessageModule$9$1", m123675f = "NewMessageModule.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: wn1.k$d */
    public static final class d extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f330861d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC77835d f330862e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC84103o0 f330863f;

        /* renamed from: g */
        public final /* synthetic */ boolean f330864g;

        /* renamed from: h */
        public final /* synthetic */ m82 f330865h;

        /* renamed from: i */
        public final /* synthetic */ C80072a f330866i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(InterfaceC77835d interfaceC77835d, InterfaceC84103o0 interfaceC84103o0, boolean z14, m82 m82Var, C80072a c80072a, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f330862e = interfaceC77835d;
            this.f330863f = interfaceC84103o0;
            this.f330864g = z14;
            this.f330865h = m82Var;
            this.f330866i = c80072a;
        }

        /* renamed from: w */
        public static final Unit m252937w(C80072a c80072a) {
            c80072a.m252895F3();
            return Unit.f159932a;
        }

        /* renamed from: x */
        public static final Unit m252938x(C80072a c80072a) {
            c80072a.m252896G3();
            return Unit.f159932a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.f330862e, this.f330863f, this.f330864g, this.f330865h, this.f330866i, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f330861d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC77835d interfaceC77835d = this.f330862e;
            InterfaceC84103o0 interfaceC84103o0 = this.f330863f;
            boolean z14 = this.f330864g;
            final C80072a c80072a = this.f330866i;
            Function0 function0 = new Function0() { // from class: wn1.m
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C80082k.d.m252937w(c80072a);
                }
            };
            final C80072a c80072a2 = this.f330866i;
            C85776i.m269321h(interfaceC77835d, interfaceC84103o0, z14, function0, new Function0() { // from class: wn1.n
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C80082k.d.m252938x(c80072a2);
                }
            }, this.f330865h);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((d) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: j */
    public static final void m252919j(@NotNull final AbstractC76863d<NewMessageModuleQuery.Data> messageModuleUi, @NotNull final Modifier modifier, final boolean z14, final boolean z15, @NotNull final Function1<? super String, Unit> onPrimaryLinkClick, @NotNull final NewMessageModuleSpacing spacing, @NotNull final m82 mmLocation, @NotNull final xx1 lineOfBusiness, @NotNull final String str, @NotNull final Function1<? super NewMessageModuleTrackingData, Unit> tracking, @NotNull final Function2<? super String, ? super Boolean, Unit> function2, @NotNull final Function1<? super Continuation<? super Boolean>, ? extends Object> function1, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        boolean z16;
        InterfaceC3048a interfaceC3048a2;
        boolean z17;
        final String checkoutSessionId = str;
        Function2<? super String, ? super Boolean, Unit> onButtonClick = function2;
        Function1<? super Continuation<? super Boolean>, ? extends Object> scrollToContainerModule = function1;
        Intrinsics.checkNotNullParameter(messageModuleUi, "messageModuleUi");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(onPrimaryLinkClick, "onPrimaryLinkClick");
        Intrinsics.checkNotNullParameter(spacing, "spacing");
        Intrinsics.checkNotNullParameter(mmLocation, "mmLocation");
        Intrinsics.checkNotNullParameter(lineOfBusiness, "lineOfBusiness");
        Intrinsics.checkNotNullParameter(checkoutSessionId, "checkoutSessionId");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(onButtonClick, "onButtonClick");
        Intrinsics.checkNotNullParameter(scrollToContainerModule, "scrollToContainerModule");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1712634646);
        int i16 = (i14 & 6) == 0 ? ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(messageModuleUi) : interfaceC3048aMo12172C.mo12203Q(messageModuleUi) ? 4 : 2) | i14 : i14;
        if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            z16 = z14;
            i16 |= interfaceC3048aMo12172C.mo12274v(z16) ? 256 : 128;
        } else {
            z16 = z14;
        }
        if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12274v(z15) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onPrimaryLinkClick) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(spacing) ? 131072 : 65536;
        }
        if ((1572864 & i14) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(mmLocation) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        if ((12582912 & i14) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(lineOfBusiness) ? 8388608 : 4194304;
        }
        if ((100663296 & i14) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(checkoutSessionId) ? 67108864 : 33554432;
        }
        if ((805306368 & i14) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(tracking) ? 536870912 : 268435456;
        }
        int i17 = i16;
        int i18 = (i15 & 6) == 0 ? i15 | (interfaceC3048aMo12172C.mo12203Q(onButtonClick) ? 4 : 2) : i15;
        if ((i15 & 48) == 0) {
            i18 |= interfaceC3048aMo12172C.mo12203Q(scrollToContainerModule) ? 32 : 16;
        }
        if ((i17 & 306783379) == 306783378 && (i18 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1712634646, i17, i18, "com.eg.shareduicomponents.checkout.messageModule.newMessageModule.MessageModuleComponent (NewMessageModule.kt:191)");
            }
            interfaceC3048aMo12172C.mo12271u(-1125905436);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            final InterfaceC74589u interfaceC74589u = (InterfaceC74589u) interfaceC3048aMo12172C.mo12231e(C66903q.m209721T());
            if (messageModuleUi instanceof AbstractC76863d.Loading) {
                interfaceC3048aMo12172C.mo12271u(-543175766);
                if (m252920k(interfaceC53449i1)) {
                    Modifier.Companion companion = Modifier.INSTANCE;
                    InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
                    int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                    InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
                    Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion);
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
                    C2049t1.m7612a(C2043r1.m7574i(companion, spacing.getTopSpacing()), interfaceC3048aMo12172C, 0);
                    z17 = true;
                    C37257n0.m111430b(C2043r1.m7573h(companion, 0.0f, 1, null), null, interfaceC3048aMo12172C, 6, 2);
                    C2049t1.m7612a(C2043r1.m7574i(companion, spacing.getBottomSpacing()), interfaceC3048aMo12172C, 0);
                    interfaceC3048aMo12172C.mo12244l();
                } else {
                    z17 = true;
                }
                m252921l(interfaceC53449i1, z17);
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048a2 = interfaceC3048aMo12172C;
            } else if (messageModuleUi instanceof AbstractC76863d.Success) {
                interfaceC3048aMo12172C.mo12271u(-542773200);
                for (NewMessageModuleData.CheckoutMessage checkoutMessage : ((NewMessageModuleQuery.Data) ((AbstractC76863d.Success) messageModuleUi).mo240752a()).getMessageModule().getMessageModuleDetails().getMessageModuleData().getNewMessageModuleData().m261828a()) {
                    Modifier modifierM7573h = C2043r1.m7573h(modifier, 0.0f, 1, null);
                    interfaceC3048aMo12172C.mo12271u(-1759903421);
                    boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(interfaceC74589u) | ((i17 & 234881024) == 67108864) | ((i17 & 29360128) == 8388608);
                    Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                    if (zMo12203Q || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O2 = new Function0() { // from class: wn1.h
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return C80082k.m252922m(interfaceC74589u, checkoutSessionId, lineOfBusiness);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    Modifier modifierM245677h = C78226i.m245677h(modifierM7573h, "NEW_MESSAGE_MODULE_", false, true, (Function0) objMo12199O2, 2, null);
                    int i19 = i17 << 9;
                    int i24 = i18 << 21;
                    C83447g.m263045g(modifierM245677h, checkoutMessage, null, onPrimaryLinkClick, spacing, z16, tracking, onButtonClick, scrollToContainerModule, mmLocation, interfaceC3048aMo12172C, ((i17 >> 3) & 64512) | (i19 & 458752) | ((i17 >> 9) & 3670016) | (i24 & 29360128) | (i24 & 234881024) | (i19 & 1879048192), 4);
                    z16 = z14;
                    checkoutSessionId = str;
                    onButtonClick = function2;
                    scrollToContainerModule = function1;
                    i17 = i17;
                    i18 = i18;
                    interfaceC74589u = interfaceC74589u;
                }
                interfaceC3048a2 = interfaceC3048aMo12172C;
                interfaceC3048a2.mo12262r();
            } else {
                int i25 = i18;
                interfaceC3048a2 = interfaceC3048aMo12172C;
                if (!(messageModuleUi instanceof AbstractC76863d.Error)) {
                    interfaceC3048a2.mo12271u(-1125900302);
                    interfaceC3048a2.mo12262r();
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC3048a2.mo12271u(-541450988);
                int i26 = i17 >> 9;
                m252924o(z15, modifier, spacing, mmLocation, interfaceC74589u, str, lineOfBusiness, (AbstractC76863d.Error) messageModuleUi, function2, interfaceC3048a2, (i26 & 458752) | (i26 & 14) | (i17 & 112) | (i26 & 896) | (i26 & 7168) | ((i17 >> 3) & 3670016) | (AbstractC76863d.Error.f311897j << 21) | ((i25 << 24) & 234881024));
                interfaceC3048a2.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: wn1.i
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C80082k.m252923n(messageModuleUi, modifier, z14, z15, onPrimaryLinkClick, spacing, mmLocation, lineOfBusiness, str, tracking, function2, function1, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: k */
    public static final boolean m252920k(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: l */
    public static final void m252921l(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: m */
    public static final Unit m252922m(InterfaceC74589u interfaceC74589u, String str, xx1 xx1Var) {
        C85768a.m269311b(interfaceC74589u, str, xx1Var, false, null, 16, null);
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m252923n(AbstractC76863d abstractC76863d, Modifier modifier, boolean z14, boolean z15, Function1 function1, NewMessageModuleSpacing newMessageModuleSpacing, m82 m82Var, xx1 xx1Var, String str, Function1 function12, Function2 function2, Function1 function13, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m252919j(abstractC76863d, modifier, z14, z15, function1, newMessageModuleSpacing, m82Var, xx1Var, str, function12, function2, function13, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15));
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final void m252924o(final boolean z14, final Modifier modifier, NewMessageModuleSpacing newMessageModuleSpacing, final m82 m82Var, final InterfaceC74589u interfaceC74589u, final String str, final xx1 xx1Var, final AbstractC76863d.Error<NewMessageModuleQuery.Data> error, final Function2<? super String, ? super Boolean, Unit> function2, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        NewMessageModuleSpacing newMessageModuleSpacing2;
        Function2<? super String, ? super Boolean, Unit> function22;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1189465207);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12274v(z14) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            newMessageModuleSpacing2 = newMessageModuleSpacing;
            i15 |= interfaceC3048aMo12172C.mo12268t(newMessageModuleSpacing2) ? 256 : 128;
        } else {
            newMessageModuleSpacing2 = newMessageModuleSpacing;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(m82Var) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(interfaceC74589u) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 131072 : 65536;
        }
        if ((1572864 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(xx1Var) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        if ((12582912 & i14) == 0) {
            i15 |= (16777216 & i14) == 0 ? interfaceC3048aMo12172C.mo12268t(error) : interfaceC3048aMo12172C.mo12203Q(error) ? 8388608 : 4194304;
        }
        if ((100663296 & i14) == 0) {
            function22 = function2;
            i15 |= interfaceC3048aMo12172C.mo12203Q(function22) ? 67108864 : 33554432;
        } else {
            function22 = function2;
        }
        if ((38347923 & i15) == 38347922 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1189465207, i15, -1, "com.eg.shareduicomponents.checkout.messageModule.newMessageModule.MessageModuleErrorComponent (NewMessageModule.kt:262)");
            }
            if (z14) {
                interfaceC3048a2 = interfaceC3048aMo12172C;
                C83440c.m263029c(modifier, m82Var, newMessageModuleSpacing2.getBottomSpacing(), newMessageModuleSpacing2.getTopSpacing(), function22, interfaceC3048a2, ((i15 >> 3) & 14) | ((i15 >> 6) & 112) | ((i15 >> 12) & 57344), 0);
                C85768a.m269310a(interfaceC74589u, str, xx1Var, true, error);
            } else {
                interfaceC3048a2 = interfaceC3048aMo12172C;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            final NewMessageModuleSpacing newMessageModuleSpacing3 = newMessageModuleSpacing2;
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: wn1.j
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C80082k.m252925p(z14, modifier, newMessageModuleSpacing3, m82Var, interfaceC74589u, str, xx1Var, error, function2, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: p */
    public static final Unit m252925p(boolean z14, Modifier modifier, NewMessageModuleSpacing newMessageModuleSpacing, m82 m82Var, InterfaceC74589u interfaceC74589u, String str, xx1 xx1Var, AbstractC76863d.Error error, Function2 function2, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m252924o(z14, modifier, newMessageModuleSpacing, m82Var, interfaceC74589u, str, xx1Var, error, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0284  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x028a  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0299  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x02a6  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x02ac  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x02f2  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x02fc  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x031c  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x0322  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x0345  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x034b  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x0364  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x037e  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x03e6  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x0408  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x040b  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x0412  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x0415  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x042b  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x0448  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x0458  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x04a8  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x04ab  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x04b5  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x04be  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x04e3  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x04e9  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x0559  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x055c  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x056c  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x056f  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x059d  */
    /* JADX WARN: Removed duplicated region for block: B:302:0x05f4  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x0629  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x062c  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x0637  */
    /* JADX WARN: Removed duplicated region for block: B:317:0x064b  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x0671  */
    /* JADX WARN: Removed duplicated region for block: B:321:0x06c5  */
    /* JADX WARN: Removed duplicated region for block: B:324:0x06d5  */
    /* JADX WARN: Removed duplicated region for block: B:328:0x06ed  */
    /* JADX WARN: Removed duplicated region for block: B:330:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0128  */
    /* renamed from: q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m252926q(androidx.compose.p019ui.Modifier r53, @org.jetbrains.annotations.NotNull final java.lang.String r54, @org.jetbrains.annotations.NotNull final md0.m82 r55, final boolean r56, float r57, float r58, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r59, ma.AbstractC46506w0<? extends java.util.List<md0.GraphQLPairInput>> r60, ma.AbstractC46506w0<? extends java.util.List<md0.UISignalPayloadSharedInput>> r61, @org.jetbrains.annotations.NotNull final md0.xx1 r62, wn1.C80072a r63, kotlin.jvm.functions.Function2<? super java.lang.String, ? super java.lang.Boolean, kotlin.Unit> r64, kotlin.jvm.functions.Function1<? super kotlin.coroutines.Continuation<? super java.lang.Boolean>, ? extends java.lang.Object> r65, ma.AbstractC46506w0<? extends java.util.List<java.lang.String>> r66, androidx.compose.runtime.InterfaceC3048a r67, final int r68, final int r69, final int r70) {
        /*
            Method dump skipped, instructions count: 1801
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: wn1.C80082k.m252926q(androidx.compose.ui.Modifier, java.lang.String, md0.m82, boolean, float, float, kotlin.jvm.functions.Function1, ma.w0, ma.w0, md0.xx1, wn1.a, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function1, ma.w0, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: r */
    public static final Unit m252927r(String str) {
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final Unit m252928s(InterfaceC53426d3 interfaceC53426d3, C80072a c80072a, AbstractC76863d.Error it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (((Boolean) interfaceC53426d3.getValue()).booleanValue()) {
            c80072a.m252897H3();
            c80072a.m252898I3(false);
        }
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final Unit m252929t(Modifier modifier, String str, m82 m82Var, boolean z14, float f14, float f15, Function1 function1, AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, xx1 xx1Var, C80072a c80072a, Function2 function2, Function1 function12, AbstractC46506w0 abstractC46506w03, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m252926q(modifier, str, m82Var, z14, f14, f15, function1, abstractC46506w0, abstractC46506w02, xx1Var, c80072a, function2, function12, abstractC46506w03, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), i16);
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final Unit m252930u(String str, boolean z14) {
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final Unit m252931v(xx1 xx1Var, String str, InterfaceC74590v interfaceC74590v, NewMessageModuleTrackingData data) {
        Intrinsics.checkNotNullParameter(data, "data");
        InterfaceC74590v.a.m234671e(interfaceC74590v, C80089r.m252949a(data, xx1Var, str), xx1Var.name(), null, 4, null);
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final Unit m252932w(C80072a c80072a, AbstractC46506w0 abstractC46506w0, m82 m82Var) {
        c80072a.m252899q3(abstractC46506w0, m82Var == m82.f195604y);
        return Unit.f159932a;
    }
}
