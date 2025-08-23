package es1;

import android.os.Bundle;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.communications.navigation.CommunicationCenterScreenKt;
import du3.C23268a;
import es1.AbstractC25589a;
import gs1.ConversationTopBarDto;
import kotlin.AbstractC33731g0;
import kotlin.C33721b0;
import kotlin.C33727e0;
import kotlin.C33730g;
import kotlin.C33742m;
import kotlin.C33744n;
import kotlin.C33752u;
import kotlin.C33756y;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.C41405k;
import org.jetbrains.annotations.NotNull;
import p163d.C21020d;
import p338j7.C36207i;
import p658v0.C76975c;
import ur1.C76272s;
import xv3.InterfaceC84103o0;

/* compiled from: AppShellLandscapeTabletNavigation.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u001aI\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u001a\u0010\b\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00070\u0006H\u0001¢\u0006\u0004\b\t\u0010\n\u001a;\u0010\r\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b2\u001a\u0010\b\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00070\u0006H\u0003¢\u0006\u0004\b\r\u0010\u000e\u001a\u001b\u0010\u0010\u001a\u00020\u0007*\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Li7/b0;", "navController", "Lgs1/a;", "conversationDetail", "Lkotlin/Function2;", "", "detailContent", "j", "(Landroidx/compose/ui/Modifier;Li7/b0;Lgs1/a;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/a;II)V", "Li7/n;", "backStackEntry", "g", "(Li7/b0;Li7/n;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/a;I)V", "dto", "o", "(Li7/b0;Lgs1/a;)V", "communication-center_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: es1.h */
/* loaded from: classes18.dex */
public final class C25596h {

    /* compiled from: AppShellLandscapeTabletNavigation.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.cc.navigation.AppShellLandscapeTabletNavigationKt$AppShellConversationDetail$2$1", m123675f = "AppShellLandscapeTabletNavigation.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: es1.h$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f92481d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<ConversationTopBarDto> f92482e;

        /* renamed from: f */
        public final /* synthetic */ String f92483f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC53449i1<ConversationTopBarDto> interfaceC53449i1, String str, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f92482e = interfaceC53449i1;
            this.f92483f = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f92482e, this.f92483f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f92481d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC53449i1<ConversationTopBarDto> interfaceC53449i1 = this.f92482e;
            String str = this.f92483f;
            interfaceC53449i1.setValue(str != null ? C76272s.m238953a(str) : null);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: AppShellLandscapeTabletNavigation.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.cc.navigation.AppShellLandscapeTabletNavigationKt$AppShellConversationDetail$3$1$1", m123675f = "AppShellLandscapeTabletNavigation.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: es1.h$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f92484d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<ConversationTopBarDto> f92485e;

        /* renamed from: f */
        public final /* synthetic */ String f92486f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC53449i1<ConversationTopBarDto> interfaceC53449i1, String str, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f92485e = interfaceC53449i1;
            this.f92486f = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f92485e, this.f92486f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f92484d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f92485e.setValue(C76272s.m238953a(this.f92486f));
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: AppShellLandscapeTabletNavigation.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.cc.navigation.AppShellLandscapeTabletNavigationKt$AppShellLandscapeTabletNavigation$1$1", m123675f = "AppShellLandscapeTabletNavigation.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: es1.h$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f92487d;

        /* renamed from: e */
        public final /* synthetic */ ConversationTopBarDto f92488e;

        /* renamed from: f */
        public final /* synthetic */ C33721b0 f92489f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(ConversationTopBarDto conversationTopBarDto, C33721b0 c33721b0, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f92488e = conversationTopBarDto;
            this.f92489f = c33721b0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f92488e, this.f92489f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f92487d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            ConversationTopBarDto conversationTopBarDto = this.f92488e;
            if (conversationTopBarDto != null) {
                C25596h.m76119o(this.f92489f, conversationTopBarDto);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: AppShellLandscapeTabletNavigation.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: es1.h$d */
    public static final class d implements Function3<C33744n, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C33721b0 f92490d;

        /* renamed from: e */
        public final /* synthetic */ Function4<ConversationTopBarDto, Modifier, InterfaceC3048a, Integer, Unit> f92491e;

        /* JADX WARN: Multi-variable type inference failed */
        public d(C33721b0 c33721b0, Function4<? super ConversationTopBarDto, ? super Modifier, ? super InterfaceC3048a, ? super Integer, Unit> function4) {
            this.f92490d = c33721b0;
            this.f92491e = function4;
        }

        /* renamed from: a */
        public final void m76121a(C33744n backStackEntry, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(backStackEntry, "backStackEntry");
            if (C3049b.m12463J()) {
                C3049b.m12472S(-468722241, i14, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.cc.navigation.AppShellLandscapeTabletNavigation.<anonymous>.<anonymous>.<anonymous> (AppShellLandscapeTabletNavigation.kt:52)");
            }
            C25596h.m76111g(this.f92490d, backStackEntry, this.f92491e, interfaceC3048a, (i14 << 3) & 112);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(C33744n c33744n, InterfaceC3048a interfaceC3048a, Integer num) {
            m76121a(c33744n, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: g */
    public static final void m76111g(final C33721b0 c33721b0, final C33744n c33744n, final Function4<? super ConversationTopBarDto, ? super Modifier, ? super InterfaceC3048a, ? super Integer, Unit> function4, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1559756361);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(c33721b0) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(c33744n) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function4) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1559756361, i15, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.cc.navigation.AppShellConversationDetail (AppShellLandscapeTabletNavigation.kt:66)");
            }
            interfaceC3048aMo12172C.mo12271u(-1527776517);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(c33721b0);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: es1.d
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C25596h.m76113i(c33721b0);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C21020d.m61607a(false, (Function0) objMo12199O, interfaceC3048aMo12172C, 0, 1);
            interfaceC3048aMo12172C.mo12271u(-1527774262);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = C53513x2.m167685f(null, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            Bundle arguments = c33744n.getArguments();
            String string = arguments != null ? arguments.getString(CommunicationCenterScreenKt.CONVERSATION_DESTINATION_ARG) : null;
            interfaceC3048aMo12172C.mo12271u(-1527768868);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(string);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new a(interfaceC53449i1, string, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(string, (Function2) objMo12199O3, interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12271u(-1527765916);
            if (string != null) {
                interfaceC3048aMo12172C.mo12271u(-1859053348);
                boolean zMo12268t2 = interfaceC3048aMo12172C.mo12268t(string);
                Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12268t2 || objMo12199O4 == companion.m12453a()) {
                    objMo12199O4 = new b(interfaceC53449i1, string, null);
                    interfaceC3048aMo12172C.mo12187I(objMo12199O4);
                }
                interfaceC3048aMo12172C.mo12262r();
                C90423g0.m167427g(string, (Function2) objMo12199O4, interfaceC3048aMo12172C, 0);
                Unit unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            function4.invoke(interfaceC53449i1.getValue(), C2043r1.m7571f(Modifier.INSTANCE, 0.0f, 1, null), interfaceC3048aMo12172C, Integer.valueOf((i15 & 896) | 48));
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: es1.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C25596h.m76112h(c33721b0, c33744n, function4, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: h */
    public static final Unit m76112h(C33721b0 c33721b0, C33744n c33744n, Function4 function4, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m76111g(c33721b0, c33744n, function4, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m76113i(C33721b0 c33721b0) {
        c33721b0.m100281d0();
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0136  */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m76114j(androidx.compose.p019ui.Modifier r14, kotlin.C33721b0 r15, final gs1.ConversationTopBarDto r16, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function4<? super gs1.ConversationTopBarDto, ? super androidx.compose.p019ui.Modifier, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r17, androidx.compose.runtime.InterfaceC3048a r18, final int r19, final int r20) {
        /*
            Method dump skipped, instructions count: 332
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: es1.C25596h.m76114j(androidx.compose.ui.Modifier, i7.b0, gs1.a, kotlin.jvm.functions.Function4, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: k */
    public static final Unit m76115k(C33721b0 c33721b0, Function4 function4, C33756y NavHost) {
        Intrinsics.checkNotNullParameter(NavHost, "$this$NavHost");
        C36207i.m108290b(NavHost, AbstractC25589a.b.f92465b.getRoute(), null, null, C25597i.f92492a.m76122a(), 6, null);
        C36207i.m108290b(NavHost, AbstractC25589a.a.f92464b.getRoute(), C41062e.m123518e(C33730g.m100094a(CommunicationCenterScreenKt.CONVERSATION_DESTINATION_ARG, new Function1() { // from class: es1.b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C25596h.m76116l((C33742m) obj);
            }
        })), null, C76975c.m241306c(-468722241, true, new d(c33721b0, function4)), 4, null);
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m76116l(C33742m navArgument) {
        Intrinsics.checkNotNullParameter(navArgument, "$this$navArgument");
        navArgument.m100205d(AbstractC33731g0.f127391m);
        navArgument.m100204c(true);
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m76117m(Modifier modifier, C33721b0 c33721b0, ConversationTopBarDto conversationTopBarDto, Function4 function4, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m76114j(modifier, c33721b0, conversationTopBarDto, function4, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final void m76119o(@NotNull final C33721b0 c33721b0, @NotNull ConversationTopBarDto dto) {
        Intrinsics.checkNotNullParameter(c33721b0, "<this>");
        Intrinsics.checkNotNullParameter(dto, "dto");
        C33752u c33752uM100252C = c33721b0.m100252C();
        final String str = c33752uM100252C != null ? c33752uM100252C.getCom.google.android.libraries.places.api.model.PlaceTypes.ROUTE java.lang.String() : null;
        c33721b0.m100279a0(C41405k.m130407J(AbstractC25589a.a.f92464b.getRoute(), "{transferJson}", C76272s.m238954b(dto), false, 4, null), new Function1() { // from class: es1.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C25596h.m76120p(str, c33721b0, (C33727e0) obj);
            }
        });
    }

    /* renamed from: p */
    public static final Unit m76120p(String str, C33721b0 c33721b0, C33727e0 navigate) {
        Intrinsics.checkNotNullParameter(navigate, "$this$navigate");
        if (Intrinsics.m123810e(str, AbstractC25589a.a.f92464b.getRoute())) {
            c33721b0.m100283f0();
        }
        return Unit.f159932a;
    }
}
