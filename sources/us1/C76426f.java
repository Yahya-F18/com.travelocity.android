package us1;

import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.material3.C2948i1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.AbstractC4086d1;
import androidx.view.InterfaceC4101i1;
import androidx.view.InterfaceC4121o;
import bk0.C6676g;
import bk0.ViewMetadata;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.egds.tokens.C18516a;
import du3.C23268a;
import java.util.UUID;
import kotlin.C20488n0;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.ContextInput;
import md0.PaginationDetailsInput;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import p662v4.C77246a;
import p692w4.AbstractC78835a;
import p699wb.CommunicationCenterMessagesQuery;
import p723x0.C81225c;
import p727x4.C81550a;
import p727x4.C81552c;
import qs1.ErrorModel;
import rz2.C66892f0;
import ss1.C69655d;
import ur1.CommunicationCenterAppContext;
import us1.InterfaceC76427g;
import vs1.C78297a;
import vz2.AbstractC78634e;
import xv3.InterfaceC84103o0;

/* compiled from: ConversationsScreen.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a!\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a'\u0010\t\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\t\u0010\n\u001a\u001f\u0010\u000b\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\u000b\u0010\f\u001a\u000f\u0010\u000e\u001a\u00020\rH\u0003¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010²\u0006\f\u0010\b\u001a\u00020\u00078\nX\u008a\u0084\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lur1/e;", "communicationCenterAppContext", "", PhoneLaunchActivity.TAG, "(Landroidx/compose/ui/Modifier;Lur1/e;Landroidx/compose/runtime/a;II)V", "Lus1/g;", "uiState", "g", "(Landroidx/compose/ui/Modifier;Lus1/g;Lur1/e;Landroidx/compose/runtime/a;I)V", "h", "(Lus1/g;Lur1/e;Landroidx/compose/runtime/a;I)V", "Lvs1/a$b$a;", "o", "(Landroidx/compose/runtime/a;I)Lvs1/a$b$a;", "communication-center_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: us1.f */
/* loaded from: classes18.dex */
public final class C76426f {

    /* compiled from: ConversationsScreen.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.communicationcenter.ui.messages.conversations.ConversationsScreenKt$ConversationsScreen$1$1", m123675f = "ConversationsScreen.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: us1.f$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f309948d;

        /* renamed from: e */
        public final /* synthetic */ C78297a f309949e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53449i1<CommunicationCenterMessagesQuery> f309950f;

        /* renamed from: g */
        public final /* synthetic */ ViewMetadata f309951g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C78297a c78297a, InterfaceC53449i1<CommunicationCenterMessagesQuery> interfaceC53449i1, ViewMetadata viewMetadata, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f309949e = c78297a;
            this.f309950f = interfaceC53449i1;
            this.f309951g = viewMetadata;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f309949e, this.f309950f, this.f309951g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f309948d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f309949e.m245961r3(this.f309950f.getValue(), this.f309951g);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ConversationsScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: us1.f$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC76427g f309952d;

        /* renamed from: e */
        public final /* synthetic */ CommunicationCenterAppContext f309953e;

        public b(InterfaceC76427g interfaceC76427g, CommunicationCenterAppContext communicationCenterAppContext) {
            this.f309952d = interfaceC76427g;
            this.f309953e = communicationCenterAppContext;
        }

        /* renamed from: a */
        public final void m239459a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(888034959, i14, -1, "com.eg.shareduicomponents.communicationcenter.ui.messages.conversations.ConversationsScreen.<anonymous> (ConversationsScreen.kt:80)");
            }
            C76426f.m239450h(this.f309952d, this.f309953e, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m239459a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: f */
    public static final void m239448f(Modifier modifier, @NotNull final CommunicationCenterAppContext communicationCenterAppContext, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        final Modifier modifier3;
        Intrinsics.checkNotNullParameter(communicationCenterAppContext, "communicationCenterAppContext");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1673419679);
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
            i16 |= interfaceC3048aMo12172C.mo12268t(communicationCenterAppContext) ? 32 : 16;
        }
        int i18 = i16;
        if ((i18 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier2;
        } else {
            modifier3 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1673419679, i18, -1, "com.eg.shareduicomponents.communicationcenter.ui.messages.conversations.ConversationsScreen (ConversationsScreen.kt:33)");
            }
            ContextInput contextInputM209675E = C66892f0.m209675E(interfaceC3048aMo12172C, 0);
            ViewMetadata viewMetadataM28999f = C6676g.m28999f(interfaceC3048aMo12172C, 0);
            C78297a.Companion.a aVarM239457o = m239457o(interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12197N(1729797275);
            InterfaceC4101i1 interfaceC4101i1M258235a = C81550a.f337110a.m258235a(interfaceC3048aMo12172C, 6);
            if (interfaceC4101i1M258235a == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
            AbstractC4086d1 abstractC4086d1M258242e = C81552c.m258242e(Reflection.m123839c(C78297a.class), interfaceC4101i1M258235a, null, aVarM239457o, interfaceC4101i1M258235a instanceof InterfaceC4121o ? ((InterfaceC4121o) interfaceC4101i1M258235a).getDefaultViewModelCreationExtras() : AbstractC78835a.a.f323498b, interfaceC3048aMo12172C, 0, 0);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            interfaceC3048aMo12172C.mo12221Z();
            C78297a c78297a = (C78297a) abstractC4086d1M258242e;
            interfaceC3048aMo12172C.mo12271u(-259163529);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(contextInputM209675E) | ((i18 & 112) == 32);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
                objMo12199O = C53513x2.m167685f(new CommunicationCenterMessagesQuery(contextInputM209675E, new PaginationDetailsInput(companion.m146517a(), companion.m146518b(100), companion.m146517a())), null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            Object value = interfaceC53449i1.getValue();
            interfaceC3048aMo12172C.mo12271u(-259149141);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(c78297a) | interfaceC3048aMo12172C.mo12268t(interfaceC53449i1) | interfaceC3048aMo12172C.mo12203Q(viewMetadataM28999f);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new a(c78297a, interfaceC53449i1, viewMetadataM28999f, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(value, (Function2) objMo12199O2, interfaceC3048aMo12172C, 0);
            m239449g(modifier3, m239451i(C77246a.m242495c(c78297a.getUiState(), null, null, null, interfaceC3048aMo12172C, 0, 7)), communicationCenterAppContext, interfaceC3048aMo12172C, (i18 & 14) | ((i18 << 3) & 896));
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: us1.a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C76426f.m239452j(modifier3, communicationCenterAppContext, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: g */
    public static final void m239449g(@NotNull final Modifier modifier, @NotNull final InterfaceC76427g uiState, @NotNull final CommunicationCenterAppContext communicationCenterAppContext, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(uiState, "uiState");
        Intrinsics.checkNotNullParameter(communicationCenterAppContext, "communicationCenterAppContext");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-669745142);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(uiState) : interfaceC3048aMo12172C.mo12203Q(uiState) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(communicationCenterAppContext) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-669745142, i15, -1, "com.eg.shareduicomponents.communicationcenter.ui.messages.conversations.ConversationsScreen (ConversationsScreen.kt:73)");
            }
            C2948i1.m11785a(C3519q2.m15206a(C2043r1.m7571f(modifier, 0.0f, 1, null), "InteractionsConversationsScreen"), null, C18516a.f60310a.m46865F0(interfaceC3048aMo12172C, C18516a.f60311b), 0L, 0.0f, 0.0f, null, C76975c.m241308e(888034959, true, new b(uiState, communicationCenterAppContext), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 12582912, 122);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: us1.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C76426f.m239453k(modifier, uiState, communicationCenterAppContext, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: h */
    public static final void m239450h(final InterfaceC76427g interfaceC76427g, final CommunicationCenterAppContext communicationCenterAppContext, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1984555147);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(interfaceC76427g) : interfaceC3048aMo12172C.mo12203Q(interfaceC76427g) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(communicationCenterAppContext) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1984555147, i15, -1, "com.eg.shareduicomponents.communicationcenter.ui.messages.conversations.ConversationsScreen (ConversationsScreen.kt:91)");
            }
            if (interfaceC76427g instanceof InterfaceC76427g.Loading) {
                interfaceC3048aMo12172C.mo12271u(-259114128);
                C20488n0.m59765b(C3519q2.m15206a(Modifier.INSTANCE, "ConversationsScreenLoadingState"), interfaceC3048aMo12172C, 6, 0);
                interfaceC3048aMo12172C.mo12262r();
            } else if (interfaceC76427g instanceof InterfaceC76427g.NoItems) {
                interfaceC3048aMo12172C.mo12271u(557499236);
                interfaceC3048aMo12172C.mo12262r();
            } else if (interfaceC76427g instanceof InterfaceC76427g.Populated) {
                interfaceC3048aMo12172C.mo12271u(557555780);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                if (!(interfaceC76427g instanceof InterfaceC76427g.Error)) {
                    interfaceC3048aMo12172C.mo12271u(-259115647);
                    interfaceC3048aMo12172C.mo12262r();
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC3048aMo12172C.mo12271u(-259107128);
                ErrorModel errorData = ((InterfaceC76427g.Error) interfaceC76427g).getErrorData();
                interfaceC3048aMo12172C.mo12271u(-259101899);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: us1.d
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C76426f.m239454l();
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                C69655d.m217512f(communicationCenterAppContext, errorData, (Function0) objMo12199O, interfaceC3048aMo12172C, ((i15 >> 3) & 14) | 384);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: us1.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C76426f.m239455m(interfaceC76427g, communicationCenterAppContext, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: i */
    public static final InterfaceC76427g m239451i(InterfaceC53426d3<? extends InterfaceC76427g> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* renamed from: j */
    public static final Unit m239452j(Modifier modifier, CommunicationCenterAppContext communicationCenterAppContext, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m239448f(modifier, communicationCenterAppContext, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m239453k(Modifier modifier, InterfaceC76427g interfaceC76427g, CommunicationCenterAppContext communicationCenterAppContext, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m239449g(modifier, interfaceC76427g, communicationCenterAppContext, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m239454l() {
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m239455m(InterfaceC76427g interfaceC76427g, CommunicationCenterAppContext communicationCenterAppContext, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m239450h(interfaceC76427g, communicationCenterAppContext, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final C78297a.Companion.a m239457o(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(1179124525);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1179124525, i14, -1, "com.eg.shareduicomponents.communicationcenter.ui.messages.conversations.getViewModelFactory (ConversationsScreen.kt:105)");
        }
        AbstractC78634e.b bVar = AbstractC78634e.b.f322201b;
        Object[] objArr = new Object[0];
        interfaceC3048a.mo12271u(-1818872077);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new Function0() { // from class: us1.b
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C76426f.m239458p();
                }
            };
            interfaceC3048a.mo12187I(objMo12199O);
        }
        interfaceC3048a.mo12262r();
        C78297a.Companion.a aVar = new C78297a.Companion.a(C66892f0.m209701z(bVar, false, false, (String) C81225c.m256795d(objArr, null, null, (Function0) objMo12199O, interfaceC3048a, 3072, 6), interfaceC3048a, AbstractC78634e.b.f322202c, 6));
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return aVar;
    }

    /* renamed from: p */
    public static final String m239458p() {
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
