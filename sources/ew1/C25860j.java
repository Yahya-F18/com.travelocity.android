package ew1;

import android.content.res.Resources;
import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.C2654u;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.foundation.lazy.C2080b;
import androidx.compose.foundation.lazy.InterfaceC2082c;
import androidx.compose.foundation.lazy.InterfaceC2252x;
import androidx.compose.material.C2821u2;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import aw1.C5475c;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.p063eg.shareduicomponents.customerprofile.C9139R;
import du3.C23268a;
import dw1.C23584b;
import dw1.C23593k;
import dw1.CommunicationPreferencesMessagingCardData;
import ew1.C25860j;
import ew1.InterfaceC25851a;
import fw1.C28404b;
import iz2.InterfaceC35841c;
import java.util.List;
import jm.CommunicationPreferencesAction;
import jm.CommunicationPreferencesMainComponent;
import jm.CommunicationPreferencesMessagingCard;
import jm.CommunicationPreferencesOptionsComponent;
import jm.UniversalProfileResponse;
import kotlin.C53512x1;
import kotlin.C88643b;
import kotlin.C88668j0;
import kotlin.C88680n0;
import kotlin.C88700u;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import nd3.EnumC54971t;
import org.jetbrains.annotations.NotNull;
import p607t1.C71330i;
import p658v0.C76975c;
import p659v1.C77017b;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import tm.UniversalProfileHeading;
import tm.UniversalProfileSignInComponent;
import tw1.C74307f;
import tw1.C74309h;
import tw1.InterfaceC74303b;
import tz2.InterfaceC74590v;
import vj0.InterfaceC77835d;
import xv3.InterfaceC84103o0;

/* compiled from: CommunicationPreferences.kt */
@Metadata(m122959d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\u001aA\u0010\u000b\u001a\u00020\n2\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bH\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a'\u0010\u0011\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000fH\u0001¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0014\u0010\u0015\u001a+\u0010\u0017\u001a\u00020\n*\u00020\u00162\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0017\u0010\u0018\u001a+\u0010\u0019\u001a\u00020\n*\u00020\u00162\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0019\u0010\u0018\u001a\u001f\u0010\u001c\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u001c\u0010\u001d\u001a'\u0010 \u001a\u00020\n2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0003¢\u0006\u0004\b \u0010!\u001a!\u0010%\u001a\n\u0012\u0004\u0012\u00020$\u0018\u00010#2\b\u0010\"\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b%\u0010&\u001a!\u0010'\u001a\n\u0012\u0004\u0012\u00020$\u0018\u00010#2\b\u0010\"\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b'\u0010&¨\u0006*²\u0006\u000e\u0010)\u001a\u00020(8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Ln0/d3;", "Luz2/d;", "Lhm/d$b;", "state", "Lew1/b;", "actionHandler", "Liz2/c;", "forceRefresh", "Ltw1/b;", "signInActionHandler", "", "h", "(Ln0/d3;Lew1/b;Liz2/c;Ltw1/b;Landroidx/compose/runtime/a;II)V", "Ljm/d2$a;", "communicationCommonPreferences", "Ltz2/v;", "tracking", "n", "(Ljm/d2$a;Lew1/b;Ltz2/v;Landroidx/compose/runtime/a;I)V", "Ljm/p;", "z", "(Ljm/d2$a;)Ljm/p;", "Landroidx/compose/foundation/lazy/x;", "x", "(Landroidx/compose/foundation/lazy/x;Ljm/d2$a;Lew1/b;Ltz2/v;)V", "B", "", "title", "p", "(Ljava/lang/String;Lew1/b;Landroidx/compose/runtime/a;I)V", "Ltm/ec;", "signInComponent", "s", "(Ltm/ec;Ltw1/b;Ltz2/v;Landroidx/compose/runtime/a;I)V", "communicationPreferencesMainComponent", "", "Ljm/y$b;", "y", "(Ljm/p;)Ljava/util/List;", "A", "", "networkUnavailable", "customer-profile_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ew1.j */
/* loaded from: classes18.dex */
public final class C25860j {

    /* compiled from: CommunicationPreferences.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ew1.j$a */
    public /* synthetic */ class a extends FunctionReferenceImpl implements Function0<Unit> {
        public a(Object obj) {
            super(0, obj, InterfaceC35841c.class, "invoke", "invoke()V", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ((InterfaceC35841c) this.receiver).invoke();
        }
    }

    /* compiled from: CommunicationPreferences.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ew1.j$b */
    public /* synthetic */ class b extends FunctionReferenceImpl implements Function0<Unit> {
        public b(Object obj) {
            super(0, obj, InterfaceC35841c.class, "invoke", "invoke()V", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ((InterfaceC35841c) this.receiver).invoke();
        }
    }

    /* compiled from: CommunicationPreferences.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.customerprofile.communicationpreferences.mainpage.CommunicationPreferencesKt$CommunicationPreferences$6$1", m123675f = "CommunicationPreferences.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: ew1.j$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f93618d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC77835d f93619e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC84103o0 f93620f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC35841c f93621g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(InterfaceC77835d interfaceC77835d, InterfaceC84103o0 interfaceC84103o0, InterfaceC35841c interfaceC35841c, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f93619e = interfaceC77835d;
            this.f93620f = interfaceC84103o0;
            this.f93621g = interfaceC35841c;
        }

        /* renamed from: n */
        public static final Unit m76654n(InterfaceC35841c interfaceC35841c, C88680n0 c88680n0) {
            interfaceC35841c.invoke();
            return Unit.f159932a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f93619e, this.f93620f, this.f93621g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f93618d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC77835d interfaceC77835d = this.f93619e;
            KClass kClassM123839c = Reflection.m123839c(C88680n0.class);
            InterfaceC84103o0 interfaceC84103o0 = this.f93620f;
            final InterfaceC35841c interfaceC35841c = this.f93621g;
            InterfaceC77835d.a.m244739a(interfaceC77835d, kClassM123839c, interfaceC84103o0, null, null, new Function1() { // from class: ew1.k
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return C25860j.c.m76654n(interfaceC35841c, (C88680n0) obj2);
                }
            }, 12, null);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: CommunicationPreferences.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ew1.j$d */
    public static final class d implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ UniversalProfileResponse.CommunicationCommonPreferences f93622d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC25852b f93623e;

        public d(UniversalProfileResponse.CommunicationCommonPreferences communicationCommonPreferences, InterfaceC25852b interfaceC25852b) {
            this.f93622d = communicationCommonPreferences;
            this.f93623e = interfaceC25852b;
        }

        /* renamed from: a */
        public final void m76655a(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(482413302, i14, -1, "com.eg.shareduicomponents.customerprofile.communicationpreferences.mainpage.CommunicationPreferencesMainPage.<anonymous> (CommunicationPreferences.kt:151)");
            }
            C25860j.m76642p(this.f93622d.getCommunicationPreferencesMainComponent().getTitle(), this.f93623e, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m76655a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: CommunicationPreferences.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ew1.j$e */
    public static final class e implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ UniversalProfileResponse.CommunicationCommonPreferences f93624d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC25852b f93625e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f93626f;

        public e(UniversalProfileResponse.CommunicationCommonPreferences communicationCommonPreferences, InterfaceC25852b interfaceC25852b, InterfaceC74590v interfaceC74590v) {
            this.f93624d = communicationCommonPreferences;
            this.f93625e = interfaceC25852b;
            this.f93626f = interfaceC74590v;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: i */
        public static final Unit m76658i(InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241626a0(semantics, new C77017b(0, 0));
            return Unit.f159932a;
        }

        /* renamed from: k */
        public static final Unit m76659k(UniversalProfileResponse.CommunicationCommonPreferences communicationCommonPreferences, InterfaceC25852b interfaceC25852b, InterfaceC74590v interfaceC74590v, InterfaceC2252x LazyColumn) {
            Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
            C25860j.m76650x(LazyColumn, communicationCommonPreferences, interfaceC25852b, interfaceC74590v);
            C25860j.m76626B(LazyColumn, communicationCommonPreferences, interfaceC25852b, interfaceC74590v);
            return Unit.f159932a;
        }

        /* renamed from: h */
        public final void m76660h(InterfaceC2006f1 padding, InterfaceC3048a interfaceC3048a, int i14) {
            int i15;
            Intrinsics.checkNotNullParameter(padding, "padding");
            if ((i14 & 6) == 0) {
                i15 = (interfaceC3048a.mo12268t(padding) ? 4 : 2) | i14;
            } else {
                i15 = i14;
            }
            if ((i15 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(94636765, i15, -1, "com.eg.shareduicomponents.customerprofile.communicationpreferences.mainpage.CommunicationPreferencesMainPage.<anonymous> (CommunicationPreferences.kt:157)");
            }
            Modifier modifierM7347j = C1998d1.m7347j(Modifier.INSTANCE, padding);
            interfaceC3048a.mo12271u(1025395859);
            Object objMo12199O = interfaceC3048a.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = new Function1() { // from class: ew1.l
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C25860j.e.m76658i((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM15206a = C3519q2.m15206a(C77028m.m241498f(modifierM7347j, false, (Function1) objMo12199O, 1, null), "CommunicationPreferencesLazyColumn");
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            InterfaceC2006f1 interfaceC2006f1M7341d = C1998d1.m7341d(c18518c.m48247R4(interfaceC3048a, i16), c18518c.m48112A5(interfaceC3048a, i16), c18518c.m48247R4(interfaceC3048a, i16), c18518c.m48112A5(interfaceC3048a, i16));
            C2008g.f fVarM7434o = C2008g.f10113a.m7434o(c18518c.m48112A5(interfaceC3048a, i16));
            interfaceC3048a.mo12271u(1025411990);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f93624d) | interfaceC3048a.mo12203Q(this.f93625e) | interfaceC3048a.mo12203Q(this.f93626f);
            final UniversalProfileResponse.CommunicationCommonPreferences communicationCommonPreferences = this.f93624d;
            final InterfaceC25852b interfaceC25852b = this.f93625e;
            final InterfaceC74590v interfaceC74590v = this.f93626f;
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function1() { // from class: ew1.m
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C25860j.e.m76659k(communicationCommonPreferences, interfaceC25852b, interfaceC74590v, (InterfaceC2252x) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            C2080b.m7739a(modifierM15206a, null, interfaceC2006f1M7341d, false, fVarM7434o, null, null, false, (Function1) objMo12199O2, interfaceC3048a, 0, 234);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
            m76660h(interfaceC2006f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: LazyDsl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0002\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0002\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0001\u001a\u00028\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"T", "it", "", "invoke", "(Ljava/lang/Object;)Ljava/lang/Void;", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
    /* renamed from: ew1.j$f */
    public static final class f extends Lambda implements Function1 {

        /* renamed from: d */
        public static final f f93627d = new f();

        public f() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return invoke((CommunicationPreferencesOptionsComponent.Option) obj);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Void invoke(CommunicationPreferencesOptionsComponent.Option option) {
            return null;
        }
    }

    /* compiled from: LazyDsl.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"T", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", "invoke", "(I)Ljava/lang/Object;", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
    /* renamed from: ew1.j$g */
    public static final class g extends Lambda implements Function1<Integer, Object> {

        /* renamed from: d */
        public final /* synthetic */ Function1 f93628d;

        /* renamed from: e */
        public final /* synthetic */ List f93629e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(Function1 function1, List list) {
            super(1);
            this.f93628d = function1;
            this.f93629e = list;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
            return invoke(num.intValue());
        }

        public final Object invoke(int i14) {
            return this.f93628d.invoke(this.f93629e.get(i14));
        }
    }

    /* compiled from: LazyDsl.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u000b¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"T", "Landroidx/compose/foundation/lazy/c;", "", "it", "", "invoke", "(Landroidx/compose/foundation/lazy/c;ILandroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
    @SourceDebugExtension
    /* renamed from: ew1.j$h */
    public static final class h extends Lambda implements Function4<InterfaceC2082c, Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List f93630d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74590v f93631e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC25852b f93632f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(List list, InterfaceC74590v interfaceC74590v, InterfaceC25852b interfaceC25852b) {
            super(4);
            this.f93630d = list;
            this.f93631e = interfaceC74590v;
            this.f93632f = interfaceC25852b;
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
            invoke(interfaceC2082c, num.intValue(), interfaceC3048a, num2.intValue());
            return Unit.f159932a;
        }

        public final void invoke(@NotNull InterfaceC2082c interfaceC2082c, int i14, InterfaceC3048a interfaceC3048a, int i15) {
            int i16;
            if ((i15 & 6) == 0) {
                i16 = (interfaceC3048a.mo12268t(interfaceC2082c) ? 4 : 2) | i15;
            } else {
                i16 = i15;
            }
            if ((i15 & 48) == 0) {
                i16 |= interfaceC3048a.mo12283y(i14) ? 32 : 16;
            }
            if ((i16 & 147) == 146 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-632812321, i16, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:152)");
            }
            CommunicationPreferencesOptionsComponent.Option option = (CommunicationPreferencesOptionsComponent.Option) this.f93630d.get(i14);
            interfaceC3048a.mo12271u(1518329879);
            CommunicationPreferencesMessagingCardData communicationPreferencesMessagingCardDataM69329a = C23584b.m69329a(option.getCommunicationPreferencesMessagingCard().getCard().getEgdsStandardMessagingCard());
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "CommunicationPreferencesBrandPreferencesMessagingCard");
            interfaceC3048a.mo12271u(1018818812);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(option) | interfaceC3048a.mo12203Q(this.f93631e) | interfaceC3048a.mo12203Q(this.f93632f);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new j(option, this.f93631e, this.f93632f);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C23593k.m69341l(communicationPreferencesMessagingCardDataM69329a, modifierM15206a, (Function0) objMo12199O, interfaceC3048a, 48, 0);
            interfaceC3048a.mo12262r();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: CommunicationPreferences.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ew1.j$i */
    public static final class i implements Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f93633d;

        public i(String str) {
            this.f93633d = str;
        }

        /* renamed from: a */
        public final void m76661a(InterfaceC2082c item, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(item, "$this$item");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1719960312, i14, -1, "com.eg.shareduicomponents.customerprofile.communicationpreferences.mainpage.brandPreferencesSectionItems.<anonymous>.<anonymous> (CommunicationPreferences.kt:199)");
            }
            String str = this.f93633d;
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            C28404b.m84639b(str, C3519q2.m15206a(C1998d1.m7352o(companion, 0.0f, c18518c.m48143E4(interfaceC3048a, i15), 0.0f, c18518c.m48143E4(interfaceC3048a, i15), 5, null), "CommunicationPreferencesBrandPreferencesHeading"), interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) {
            m76661a(interfaceC2082c, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: CommunicationPreferences.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ew1.j$j */
    public static final class j implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ CommunicationPreferencesOptionsComponent.Option f93634d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74590v f93635e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC25852b f93636f;

        public j(CommunicationPreferencesOptionsComponent.Option option, InterfaceC74590v interfaceC74590v, InterfaceC25852b interfaceC25852b) {
            this.f93634d = option;
            this.f93635e = interfaceC74590v;
            this.f93636f = interfaceC25852b;
        }

        /* renamed from: a */
        public final void m76662a() {
            CommunicationPreferencesAction communicationPreferencesAction;
            String redirectUrl;
            C88643b.m278529e(C5475c.m25239b(this.f93634d), this.f93635e);
            CommunicationPreferencesMessagingCard.Action action = this.f93634d.getCommunicationPreferencesMessagingCard().getAction();
            if (action == null || (communicationPreferencesAction = action.getCommunicationPreferencesAction()) == null || (redirectUrl = communicationPreferencesAction.getRedirectUrl()) == null) {
                return;
            }
            InterfaceC25852b interfaceC25852b = this.f93636f;
            CommunicationPreferencesOptionsComponent.Option option = this.f93634d;
            interfaceC25852b.handle(new InterfaceC25851a.Redirect(redirectUrl, option.getCommunicationPreferencesMessagingCard().getType(), option.getCommunicationPreferencesMessagingCard().getCommPrefsBrandExperienceType()));
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            m76662a();
            return Unit.f159932a;
        }
    }

    /* compiled from: LazyDsl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0002\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0002\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0001\u001a\u00028\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"T", "it", "", "invoke", "(Ljava/lang/Object;)Ljava/lang/Void;", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
    /* renamed from: ew1.j$k */
    public static final class k extends Lambda implements Function1 {

        /* renamed from: d */
        public static final k f93637d = new k();

        public k() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return invoke((CommunicationPreferencesOptionsComponent.Option) obj);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Void invoke(CommunicationPreferencesOptionsComponent.Option option) {
            return null;
        }
    }

    /* compiled from: LazyDsl.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"T", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", "invoke", "(I)Ljava/lang/Object;", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
    /* renamed from: ew1.j$l */
    public static final class l extends Lambda implements Function1<Integer, Object> {

        /* renamed from: d */
        public final /* synthetic */ Function1 f93638d;

        /* renamed from: e */
        public final /* synthetic */ List f93639e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(Function1 function1, List list) {
            super(1);
            this.f93638d = function1;
            this.f93639e = list;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
            return invoke(num.intValue());
        }

        public final Object invoke(int i14) {
            return this.f93638d.invoke(this.f93639e.get(i14));
        }
    }

    /* compiled from: LazyDsl.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u000b¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"T", "Landroidx/compose/foundation/lazy/c;", "", "it", "", "invoke", "(Landroidx/compose/foundation/lazy/c;ILandroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
    @SourceDebugExtension
    /* renamed from: ew1.j$m */
    public static final class m extends Lambda implements Function4<InterfaceC2082c, Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List f93640d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74590v f93641e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC25852b f93642f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(List list, InterfaceC74590v interfaceC74590v, InterfaceC25852b interfaceC25852b) {
            super(4);
            this.f93640d = list;
            this.f93641e = interfaceC74590v;
            this.f93642f = interfaceC25852b;
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
            invoke(interfaceC2082c, num.intValue(), interfaceC3048a, num2.intValue());
            return Unit.f159932a;
        }

        public final void invoke(@NotNull InterfaceC2082c interfaceC2082c, int i14, InterfaceC3048a interfaceC3048a, int i15) {
            int i16;
            if ((i15 & 6) == 0) {
                i16 = (interfaceC3048a.mo12268t(interfaceC2082c) ? 4 : 2) | i15;
            } else {
                i16 = i15;
            }
            if ((i15 & 48) == 0) {
                i16 |= interfaceC3048a.mo12283y(i14) ? 32 : 16;
            }
            if ((i16 & 147) == 146 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-632812321, i16, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:152)");
            }
            CommunicationPreferencesOptionsComponent.Option option = (CommunicationPreferencesOptionsComponent.Option) this.f93640d.get(i14);
            interfaceC3048a.mo12271u(927168620);
            CommunicationPreferencesMessagingCardData communicationPreferencesMessagingCardDataM69329a = C23584b.m69329a(option.getCommunicationPreferencesMessagingCard().getCard().getEgdsStandardMessagingCard());
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "CommunicationPreferencesGlobalPreferencesMessagingCard");
            interfaceC3048a.mo12271u(2108127782);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(option) | interfaceC3048a.mo12203Q(this.f93641e) | interfaceC3048a.mo12203Q(this.f93642f);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new o(option, this.f93641e, this.f93642f);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C23593k.m69341l(communicationPreferencesMessagingCardDataM69329a, modifierM15206a, (Function0) objMo12199O, interfaceC3048a, 48, 0);
            interfaceC3048a.mo12262r();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: CommunicationPreferences.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ew1.j$n */
    public static final class n implements Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f93643d;

        public n(String str) {
            this.f93643d = str;
        }

        /* renamed from: a */
        public final void m76663a(InterfaceC2082c item, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(item, "$this$item");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(423094810, i14, -1, "com.eg.shareduicomponents.customerprofile.communicationpreferences.mainpage.globalPreferencesSectionItems.<anonymous>.<anonymous> (CommunicationPreferences.kt:242)");
            }
            String str = this.f93643d;
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            C28404b.m84639b(str, C3519q2.m15206a(C1998d1.m7352o(companion, 0.0f, c18518c.m48143E4(interfaceC3048a, i15), 0.0f, c18518c.m48143E4(interfaceC3048a, i15), 5, null), "CommunicationPreferencesGlobalPreferencesHeading"), interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) {
            m76663a(interfaceC2082c, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: CommunicationPreferences.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ew1.j$o */
    public static final class o implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ CommunicationPreferencesOptionsComponent.Option f93644d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74590v f93645e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC25852b f93646f;

        public o(CommunicationPreferencesOptionsComponent.Option option, InterfaceC74590v interfaceC74590v, InterfaceC25852b interfaceC25852b) {
            this.f93644d = option;
            this.f93645e = interfaceC74590v;
            this.f93646f = interfaceC25852b;
        }

        /* renamed from: a */
        public final void m76664a() {
            CommunicationPreferencesAction communicationPreferencesAction;
            String redirectUrl;
            C88643b.m278529e(C5475c.m25239b(this.f93644d), this.f93645e);
            CommunicationPreferencesMessagingCard.Action action = this.f93644d.getCommunicationPreferencesMessagingCard().getAction();
            if (action == null || (communicationPreferencesAction = action.getCommunicationPreferencesAction()) == null || (redirectUrl = communicationPreferencesAction.getRedirectUrl()) == null) {
                return;
            }
            InterfaceC25852b interfaceC25852b = this.f93646f;
            CommunicationPreferencesOptionsComponent.Option option = this.f93644d;
            interfaceC25852b.handle(new InterfaceC25851a.Redirect(redirectUrl, option.getCommunicationPreferencesMessagingCard().getType(), option.getCommunicationPreferencesMessagingCard().getCommPrefsBrandExperienceType()));
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            m76664a();
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final List<CommunicationPreferencesOptionsComponent.Option> m76625A(CommunicationPreferencesMainComponent communicationPreferencesMainComponent) {
        CommunicationPreferencesMainComponent.SharedGlobalPreferences sharedGlobalPreferences;
        CommunicationPreferencesOptionsComponent communicationPreferencesOptionsComponent;
        if (communicationPreferencesMainComponent == null || (sharedGlobalPreferences = communicationPreferencesMainComponent.getSharedGlobalPreferences()) == null || (communicationPreferencesOptionsComponent = sharedGlobalPreferences.getCommunicationPreferencesOptionsComponent()) == null) {
            return null;
        }
        return communicationPreferencesOptionsComponent.m111319b();
    }

    /* renamed from: B */
    public static final void m76626B(InterfaceC2252x interfaceC2252x, UniversalProfileResponse.CommunicationCommonPreferences communicationCommonPreferences, InterfaceC25852b interfaceC25852b, InterfaceC74590v interfaceC74590v) {
        InterfaceC2252x interfaceC2252x2;
        CommunicationPreferencesOptionsComponent communicationPreferencesOptionsComponent;
        CommunicationPreferencesOptionsComponent.Heading heading;
        UniversalProfileHeading universalProfileHeading;
        CommunicationPreferencesMainComponent.SharedGlobalPreferences sharedGlobalPreferences = communicationCommonPreferences.getCommunicationPreferencesMainComponent().getSharedGlobalPreferences();
        String description = (sharedGlobalPreferences == null || (communicationPreferencesOptionsComponent = sharedGlobalPreferences.getCommunicationPreferencesOptionsComponent()) == null || (heading = communicationPreferencesOptionsComponent.getHeading()) == null || (universalProfileHeading = heading.getUniversalProfileHeading()) == null) ? null : universalProfileHeading.getDescription();
        if (description != null) {
            interfaceC2252x2 = interfaceC2252x;
            InterfaceC2252x.m8447f(interfaceC2252x2, null, null, C76975c.m241306c(423094810, true, new n(description)), 3, null);
        } else {
            interfaceC2252x2 = interfaceC2252x;
        }
        List<CommunicationPreferencesOptionsComponent.Option> listM76625A = m76625A(m76652z(communicationCommonPreferences));
        if (listM76625A == null) {
            listM76625A = C41063f.m123527n();
        }
        interfaceC2252x2.mo7967j(listM76625A.size(), null, new l(k.f93637d, listM76625A), C76975c.m241306c(-632812321, true, new m(listM76625A, interfaceC74590v, interfaceC25852b)));
    }

    /* JADX WARN: Removed duplicated region for block: B:119:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0298  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x02a3  */
    /* JADX WARN: Removed duplicated region for block: B:129:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x018e  */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m76634h(@org.jetbrains.annotations.NotNull final kotlin.InterfaceC53426d3<? extends uz2.AbstractC76863d<hm.UniversalProfileQuery.Data>> r16, @org.jetbrains.annotations.NotNull final ew1.InterfaceC25852b r17, iz2.InterfaceC35841c r18, tw1.InterfaceC74303b r19, androidx.compose.runtime.InterfaceC3048a r20, final int r21, final int r22) {
        /*
            Method dump skipped, instructions count: 702
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ew1.C25860j.m76634h(n0.d3, ew1.b, iz2.c, tw1.b, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: i */
    public static final Unit m76635i(InterfaceC53426d3 interfaceC53426d3, InterfaceC25852b interfaceC25852b, InterfaceC35841c interfaceC35841c, InterfaceC74303b interfaceC74303b, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m76634h(interfaceC53426d3, interfaceC25852b, interfaceC35841c, interfaceC74303b, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final boolean m76636j(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: k */
    public static final void m76637k(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: l */
    public static final Unit m76638l(InterfaceC35841c interfaceC35841c, InterfaceC53449i1 interfaceC53449i1) {
        m76637k(interfaceC53449i1, false);
        interfaceC35841c.invoke();
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m76639m(InterfaceC53449i1 interfaceC53449i1) {
        m76637k(interfaceC53449i1, false);
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final void m76640n(@NotNull final UniversalProfileResponse.CommunicationCommonPreferences communicationCommonPreferences, @NotNull final InterfaceC25852b actionHandler, @NotNull final InterfaceC74590v tracking, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(communicationCommonPreferences, "communicationCommonPreferences");
        Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(354838875);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(communicationCommonPreferences) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(actionHandler) : interfaceC3048aMo12172C.mo12203Q(actionHandler) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(tracking) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(354838875, i15, -1, "com.eg.shareduicomponents.customerprofile.communicationpreferences.mainpage.CommunicationPreferencesMainPage (CommunicationPreferences.kt:144)");
            }
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C2821u2.m11207a(C1998d1.m7352o(C2043r1.m7571f(C1882e.m6778d(Modifier.INSTANCE, C18516a.f60310a.m47704kp(interfaceC3048aMo12172C, C18516a.f60311b), null, 2, null), 0.0f, 1, null), 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48128C5(interfaceC3048aMo12172C, C18518c.f60318b), 7, null), null, C76975c.m241308e(482413302, true, new d(communicationCommonPreferences, actionHandler), interfaceC3048aMo12172C, 54), null, null, null, 0, false, null, false, null, 0.0f, 0L, 0L, 0L, 0L, 0L, C76975c.m241308e(94636765, true, new e(communicationCommonPreferences, actionHandler, tracking), interfaceC3048aMo12172C, 54), interfaceC3048a2, 384, 12582912, 131066);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ew1.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C25860j.m76641o(communicationCommonPreferences, actionHandler, tracking, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: o */
    public static final Unit m76641o(UniversalProfileResponse.CommunicationCommonPreferences communicationCommonPreferences, InterfaceC25852b interfaceC25852b, InterfaceC74590v interfaceC74590v, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m76640n(communicationCommonPreferences, interfaceC25852b, interfaceC74590v, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final void m76642p(String str, final InterfaceC25852b interfaceC25852b, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        final String str2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1736460103);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(interfaceC25852b) : interfaceC3048aMo12172C.mo12203Q(interfaceC25852b) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            str2 = str;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1736460103, i15, -1, "com.eg.shareduicomponents.customerprofile.communicationpreferences.mainpage.CommunicationPreferencesToolbar (CommunicationPreferences.kt:283)");
            }
            EnumC54971t enumC54971t = EnumC54971t.f217475e;
            boolean z14 = false;
            String strM223057b = C71330i.m223057b(C9139R.string.back_button, interfaceC3048aMo12172C, 0);
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "CommunicationPreferencesToolbar");
            interfaceC3048aMo12172C.mo12271u(137135053);
            if ((i15 & 112) == 32 || ((i15 & 64) != 0 && interfaceC3048aMo12172C.mo12203Q(interfaceC25852b))) {
                z14 = true;
            }
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: ew1.h
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C25860j.m76643q(interfaceC25852b);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            str2 = str;
            C88668j0.m278594b(enumC54971t, strM223057b, (Function0) objMo12199O, str2, modifierM15206a, interfaceC3048aMo12172C, ((i15 << 9) & 7168) | 24582, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ew1.i
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C25860j.m76644r(str2, interfaceC25852b, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: q */
    public static final Unit m76643q(InterfaceC25852b interfaceC25852b) {
        interfaceC25852b.handle(InterfaceC25851a.a.f93590a);
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final Unit m76644r(String str, InterfaceC25852b interfaceC25852b, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m76642p(str, interfaceC25852b, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final void m76645s(UniversalProfileSignInComponent universalProfileSignInComponent, InterfaceC74303b interfaceC74303b, final InterfaceC74590v interfaceC74590v, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final UniversalProfileSignInComponent universalProfileSignInComponent2;
        final InterfaceC74303b interfaceC74303b2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1691893780);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(universalProfileSignInComponent) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(interfaceC74303b) : interfaceC3048aMo12172C.mo12203Q(interfaceC74303b) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(interfaceC74590v) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            universalProfileSignInComponent2 = universalProfileSignInComponent;
            interfaceC74303b2 = interfaceC74303b;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1691893780, i15, -1, "com.eg.shareduicomponents.customerprofile.communicationpreferences.mainpage.SignInComponentCommPreferenceBasePage (CommunicationPreferences.kt:300)");
            }
            universalProfileSignInComponent2 = universalProfileSignInComponent;
            interfaceC74303b2 = interfaceC74303b;
            C74307f.m234076f(universalProfileSignInComponent2, new C88700u(new C74309h(interfaceC74303b), interfaceC74590v), interfaceC74303b2, C2654u.m10476a(interfaceC3048aMo12172C, 0), interfaceC3048aMo12172C, (i15 & 14) | ((i15 << 3) & 896));
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ew1.g
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C25860j.m76646t(universalProfileSignInComponent2, interfaceC74303b2, interfaceC74590v, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: t */
    public static final Unit m76646t(UniversalProfileSignInComponent universalProfileSignInComponent, InterfaceC74303b interfaceC74303b, InterfaceC74590v interfaceC74590v, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m76645s(universalProfileSignInComponent, interfaceC74303b, interfaceC74590v, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final void m76650x(InterfaceC2252x interfaceC2252x, UniversalProfileResponse.CommunicationCommonPreferences communicationCommonPreferences, InterfaceC25852b interfaceC25852b, InterfaceC74590v interfaceC74590v) {
        InterfaceC2252x interfaceC2252x2;
        CommunicationPreferencesOptionsComponent communicationPreferencesOptionsComponent;
        CommunicationPreferencesOptionsComponent.Heading heading;
        UniversalProfileHeading universalProfileHeading;
        CommunicationPreferencesMainComponent.CommunicationBrandPreferences communicationBrandPreferences = communicationCommonPreferences.getCommunicationPreferencesMainComponent().getCommunicationBrandPreferences();
        String description = (communicationBrandPreferences == null || (communicationPreferencesOptionsComponent = communicationBrandPreferences.getCommunicationPreferencesOptionsComponent()) == null || (heading = communicationPreferencesOptionsComponent.getHeading()) == null || (universalProfileHeading = heading.getUniversalProfileHeading()) == null) ? null : universalProfileHeading.getDescription();
        List<CommunicationPreferencesOptionsComponent.Option> listM76651y = m76651y(m76652z(communicationCommonPreferences));
        if (listM76651y == null) {
            listM76651y = C41063f.m123527n();
        }
        if (description != null) {
            interfaceC2252x2 = interfaceC2252x;
            InterfaceC2252x.m8447f(interfaceC2252x2, null, null, C76975c.m241306c(-1719960312, true, new i(description)), 3, null);
        } else {
            interfaceC2252x2 = interfaceC2252x;
        }
        interfaceC2252x2.mo7967j(listM76651y.size(), null, new g(f.f93627d, listM76651y), C76975c.m241306c(-632812321, true, new h(listM76651y, interfaceC74590v, interfaceC25852b)));
    }

    /* renamed from: y */
    public static final List<CommunicationPreferencesOptionsComponent.Option> m76651y(CommunicationPreferencesMainComponent communicationPreferencesMainComponent) {
        CommunicationPreferencesMainComponent.CommunicationBrandPreferences communicationBrandPreferences;
        CommunicationPreferencesOptionsComponent communicationPreferencesOptionsComponent;
        if (communicationPreferencesMainComponent == null || (communicationBrandPreferences = communicationPreferencesMainComponent.getCommunicationBrandPreferences()) == null || (communicationPreferencesOptionsComponent = communicationBrandPreferences.getCommunicationPreferencesOptionsComponent()) == null) {
            return null;
        }
        return communicationPreferencesOptionsComponent.m111319b();
    }

    /* renamed from: z */
    public static final CommunicationPreferencesMainComponent m76652z(UniversalProfileResponse.CommunicationCommonPreferences communicationCommonPreferences) {
        return communicationCommonPreferences.getCommunicationPreferencesMainComponent();
    }
}
