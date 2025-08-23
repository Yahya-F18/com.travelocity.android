package tx2;

import android.content.Context;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.AbstractC4086d1;
import androidx.view.InterfaceC4101i1;
import androidx.view.InterfaceC4121o;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.p063eg.clickstream.serde.Key;
import du3.C23268a;
import fz2.C28638r;
import k22.C38626e;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53426d3;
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
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.ContextInput;
import md0.ConversationContextInput;
import oz2.InterfaceC59117a;
import p662v4.C77246a;
import p692w4.AbstractC78835a;
import p727x4.C81550a;
import p727x4.C81552c;
import rz2.C66892f0;
import rz2.C66903q;
import si2.C68779c;
import tz2.InterfaceC74571c;
import tz2.InterfaceC74589u;
import tz2.InterfaceC74591w;
import ux2.C76780d;
import ux2.C76781e;
import vx2.AbstractC78518i0;
import vx2.C78531p;
import vx2.ChatOptions;
import xv3.InterfaceC84103o0;

/* compiled from: CommunicationCentre.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aZ\u0010\r\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042!\u0010\f\u001a\u001d\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\u00060\u0004H\u0007¢\u0006\u0004\b\r\u0010\u000e\u001a:\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000f2!\u0010\f\u001a\u001d\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\u00060\u0004H\u0003¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0017\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u0013H\u0003¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0019²\u0006\u000e\u0010\u0018\u001a\u0004\u0018\u00010\u00178\nX\u008a\u0084\u0002"}, m122960d2 = {"Lvx2/j;", "chatOptions", "", "isOnLandscapeAppShellMode", "Lkotlin/Function1;", "Lvx2/p;", "", "onChatWindowStates", "Lvx2/i0;", "Lkotlin/ParameterName;", "name", Key.EVENTS, "vacChatEventsCallback", "h", "(Lvx2/j;ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Lux2/d;", "commViewModel", PhoneLaunchActivity.TAG, "(Lux2/d;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lmd0/x40;", "conversationContextInput", "n", "(Lmd0/x40;Landroidx/compose/runtime/a;I)Lux2/d;", "Landroidx/compose/foundation/lazy/LazyListState;", "lazyListState", "virtual-agent_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: tx2.f */
/* loaded from: classes2.dex */
public final class C74379f {

    /* compiled from: CommunicationCentre.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.virtualAgent.chatbot.commcentre.CommunicationCentreKt$CommunicationCentre$2$1", m123675f = "CommunicationCentre.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: tx2.f$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f300443d;

        /* renamed from: e */
        public final /* synthetic */ Function1<C78531p, Unit> f300444e;

        /* renamed from: f */
        public final /* synthetic */ C76780d f300445f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(Function1<? super C78531p, Unit> function1, C76780d c76780d, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f300444e = function1;
            this.f300445f = c76780d;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f300444e, this.f300445f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f300443d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f300444e.invoke(this.f300445f.getChatWindowStates());
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: CommunicationCentre.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.virtualAgent.chatbot.commcentre.CommunicationCentreKt$CommunicationCentre$4$1", m123675f = "CommunicationCentre.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: tx2.f$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f300446d;

        /* renamed from: e */
        public final /* synthetic */ C76780d f300447e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C76780d c76780d, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f300447e = c76780d;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f300447e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f300446d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f300447e.m240549E3();
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: f */
    public static final void m234415f(final C76780d c76780d, final Function1<? super AbstractC78518i0, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1053983760);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(c76780d) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1053983760, i15, -1, "com.eg.shareduicomponents.virtualAgent.chatbot.commcentre.CommCentreEventListener (CommunicationCentre.kt:103)");
            }
            InterfaceC53426d3 interfaceC53426d3M242495c = C77246a.m242495c(c76780d.getChatWindowStates().m246567y(), null, null, null, interfaceC3048aMo12172C, 0, 7);
            InterfaceC53426d3 interfaceC53426d3M242495c2 = C77246a.m242495c(c76780d.m240553I3(), null, null, null, interfaceC3048aMo12172C, 0, 7);
            if (((Boolean) interfaceC53426d3M242495c.getValue()).booleanValue() && ((Boolean) interfaceC53426d3M242495c2.getValue()).booleanValue()) {
                function1.invoke(AbstractC78518i0.b.f321665a);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: tx2.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C74379f.m234416g(c76780d, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: g */
    public static final Unit m234416g(C76780d c76780d, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m234415f(c76780d, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:98:? A[RETURN, SYNTHETIC] */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m234417h(@org.jetbrains.annotations.NotNull final vx2.ChatOptions r27, boolean r28, kotlin.jvm.functions.Function1<? super vx2.C78531p, kotlin.Unit> r29, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super vx2.AbstractC78518i0, kotlin.Unit> r30, androidx.compose.runtime.InterfaceC3048a r31, final int r32, final int r33) {
        /*
            Method dump skipped, instructions count: 524
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: tx2.C74379f.m234417h(vx2.j, boolean, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: i */
    public static final Unit m234418i(C78531p it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final InterfaceC53449i1 m234419j() {
        return C53513x2.m167685f(Boolean.FALSE, null, 2, null);
    }

    /* renamed from: k */
    public static final LazyListState m234420k(InterfaceC53426d3<LazyListState> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* renamed from: l */
    public static final Unit m234421l(InterfaceC53449i1 interfaceC53449i1) {
        interfaceC53449i1.setValue(Boolean.TRUE);
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m234422m(ChatOptions chatOptions, boolean z14, Function1 function1, Function1 function12, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m234417h(chatOptions, z14, function1, function12, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final C76780d m234423n(ConversationContextInput conversationContextInput, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-565875363);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-565875363, i14, -1, "com.eg.shareduicomponents.virtualAgent.chatbot.commcentre.getCommCentreViewModel (CommunicationCentre.kt:115)");
        }
        ContextInput contextInputM209675E = C66892f0.m209675E(interfaceC3048a, 0);
        C76781e c76781e = new C76781e(conversationContextInput);
        interfaceC3048a.mo12197N(1729797275);
        InterfaceC4101i1 interfaceC4101i1M258235a = C81550a.f337110a.m258235a(interfaceC3048a, 6);
        if (interfaceC4101i1M258235a == null) {
            throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
        }
        AbstractC4086d1 abstractC4086d1M258242e = C81552c.m258242e(Reflection.m123839c(C76780d.class), interfaceC4101i1M258235a, null, c76781e, interfaceC4101i1M258235a instanceof InterfaceC4121o ? ((InterfaceC4121o) interfaceC4101i1M258235a).getDefaultViewModelCreationExtras() : AbstractC78835a.a.f323498b, interfaceC3048a, 0, 0);
        interfaceC3048a.mo12221Z();
        C76780d c76780d = (C76780d) abstractC4086d1M258242e;
        InterfaceC74591w interfaceC74591w = (InterfaceC74591w) interfaceC3048a.mo12231e(C66903q.m209722U());
        InterfaceC74589u interfaceC74589u = (InterfaceC74589u) interfaceC3048a.mo12231e(C66903q.m209721T());
        Context context = (Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
        c76780d.m240555L3(((InterfaceC59117a.a) interfaceC3048a.mo12231e(C66903q.m209711J())).create(), contextInputM209675E, interfaceC74589u, new C74380g(interfaceC74591w.getTracking()), new C38626e(context, "commCenter", new C68779c(context)), new C28638r(context), ((InterfaceC74571c) interfaceC3048a.mo12231e(C66903q.m209710I())).getPointOfSaleUrl(), false);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return c76780d;
    }
}
