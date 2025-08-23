package g72;

import a03.InterfaceC0087n;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.data.SuggestionResultType;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18518c;
import du3.C23268a;
import g72.C29062g;
import gb3.C29275d;
import h72.C31485b;
import iz2.InterfaceC35840b;
import j72.AbstractC36213a;
import j72.C36223k;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C57074k1;
import kotlin.C57101t1;
import kotlin.C57107v1;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.NotImplementedError;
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
import l72.AbstractC43223l;
import l72.InterfaceC43219h;
import l72.InterfaceC43220i;
import m72.C46401a;
import md0.ContextInput;
import md0.mt0;
import md0.pe1;
import md0.ze2;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import n72.C53813a0;
import nd3.EGDSToolBarAttributes;
import nd3.EGDSToolBarNavigationItem;
import nd3.EnumC54971t;
import nd3.EnumC54975x;
import org.jetbrains.annotations.NotNull;
import p358jt.HelpCenterConfigurationQuery;
import p358jt.HelpCenterTripViewQuery;
import p662v4.C77246a;
import p72.C59679c;
import p72.C59687k;
import rz2.C66892f0;
import tz2.AbstractC74583o;
import tz2.InterfaceC74590v;
import uv1.C76619x0;
import uz2.AbstractC76863d;
import xv3.InterfaceC84103o0;

/* compiled from: HelpCenter.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a7\u0010\t\u001a\u00020\b2\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\t\u0010\n\u001a\u000f\u0010\u000b\u001a\u00020\bH\u0001¢\u0006\u0004\b\u000b\u0010\f\u001a\u0017\u0010\u000f\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\rH\u0003¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u001f\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0012H\u0003¢\u0006\u0004\b\u0014\u0010\u0015\u001a%\u0010\u0019\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u00010\u00002\b\b\u0002\u0010\u0017\u001a\u00020\u0016H\u0007¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001d²\u0006\u000e\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\nX\u008a\u0084\u0002"}, m122960d2 = {"Ln0/d3;", "Luz2/d;", "Ljt/j$c;", "state", "Ll72/i;", "actionHandler", "", "helpCenterUrl", "", "h", "(Ln0/d3;Ll72/i;Ljava/lang/String;Landroidx/compose/runtime/a;II)V", "k", "(Landroidx/compose/runtime/a;I)V", "Ljt/j$a;", "banner", "n", "(Ljt/j$a;Landroidx/compose/runtime/a;I)V", "title", "Landroidx/compose/ui/Modifier;", "modifier", PhoneLaunchActivity.TAG, "(Ljava/lang/String;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)V", "Lmd0/u40;", "context", "Ljt/l$e;", "s", "(Lmd0/u40;Landroidx/compose/runtime/a;II)Ln0/d3;", "Ll72/l;", "initialChatInput", "help-center_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: g72.g */
/* loaded from: classes19.dex */
public final class C29062g {

    /* compiled from: HelpCenter.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.helpcenter.HelpCenterKt$HelpCenter$1$1", m123675f = "HelpCenter.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: g72.g$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f107882d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74590v f107883e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC74590v interfaceC74590v, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f107883e = interfaceC74590v;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f107883e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f107882d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            C31485b.m93686j(this.f107883e);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: HelpCenter.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: g72.g$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC43220i f107884d;

        public b(InterfaceC43220i interfaceC43220i) {
            this.f107884d = interfaceC43220i;
        }

        /* renamed from: h */
        public static final Unit m86540h(InterfaceC43220i interfaceC43220i) {
            interfaceC43220i.handle(InterfaceC43219h.a.f172788a);
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m86541g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1251881373, i14, -1, "com.eg.shareduicomponents.helpcenter.HelpCenter.<anonymous> (HelpCenter.kt:82)");
            }
            EnumC54975x enumC54975x = EnumC54975x.f217496e;
            EnumC54971t enumC54971t = EnumC54971t.f217475e;
            interfaceC3048a.mo12271u(144283452);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f107884d);
            final InterfaceC43220i interfaceC43220i = this.f107884d;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: g72.h
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C29062g.b.m86540h(interfaceC43220i);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C29275d.m87111b(new EGDSToolBarAttributes(enumC54975x, new EGDSToolBarNavigationItem(enumC54971t, null, false, null, (Function0) objMo12199O, 14, null), null, null, 12, null), C3519q2.m15206a(Modifier.INSTANCE, "Help Articles Toolbar"), null, interfaceC3048a, 48, 4);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m86541g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: HelpCenter.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: g72.g$c */
    public static final class c implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC74583o f107885d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC43220i f107886e;

        /* renamed from: f */
        public final /* synthetic */ HelpCenterTripViewQuery.HelpCenterPersonalization f107887f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f107888g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC53426d3<AbstractC76863d<HelpCenterConfigurationQuery.Data>> f107889h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC53449i1<AbstractC43223l> f107890i;

        /* JADX WARN: Multi-variable type inference failed */
        public c(AbstractC74583o abstractC74583o, InterfaceC43220i interfaceC43220i, HelpCenterTripViewQuery.HelpCenterPersonalization helpCenterPersonalization, InterfaceC53449i1<Boolean> interfaceC53449i1, InterfaceC53426d3<? extends AbstractC76863d<HelpCenterConfigurationQuery.Data>> interfaceC53426d3, InterfaceC53449i1<AbstractC43223l> interfaceC53449i12) {
            this.f107885d = abstractC74583o;
            this.f107886e = interfaceC43220i;
            this.f107887f = helpCenterPersonalization;
            this.f107888g = interfaceC53449i1;
            this.f107889h = interfaceC53426d3;
            this.f107890i = interfaceC53449i12;
        }

        /* renamed from: i */
        public static final Unit m86544i(InterfaceC43220i interfaceC43220i, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            interfaceC43220i.handle(new InterfaceC43219h.Redirect(it, null, 2, null));
            return Unit.f159932a;
        }

        /* renamed from: k */
        public static final Unit m86545k(InterfaceC43220i interfaceC43220i, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            interfaceC43220i.handle(new InterfaceC43219h.Redirect(it, null, 2, null));
            return Unit.f159932a;
        }

        /* renamed from: h */
        public final void m86546h(InterfaceC3048a interfaceC3048a, int i14) {
            HelpCenterConfigurationQuery.HelpCenterPersonalization helpCenterPersonalization;
            HelpCenterConfigurationQuery.HelpCenterPersonalizedView helpCenterPersonalizedView;
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-818652288, i14, -1, "com.eg.shareduicomponents.helpcenter.HelpCenter.<anonymous> (HelpCenter.kt:94)");
            }
            if (C46401a.m146189b(this.f107885d)) {
                interfaceC3048a.mo12271u(178125347);
                interfaceC3048a.mo12271u(144295428);
                boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f107886e);
                final InterfaceC43220i interfaceC43220i = this.f107886e;
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: g72.i
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C29062g.c.m86544i(interfaceC43220i, (String) obj);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                Function1 function1 = (Function1) objMo12199O;
                interfaceC3048a.mo12262r();
                C59687k.m186618b(null, null, null, null, false, null, null, null, function1, C29062g.m86528i(this.f107890i), C59679c.m186606a(this.f107887f) || this.f107888g.getValue().booleanValue(), interfaceC3048a, 0, 0, SuggestionResultType.REGION);
                interfaceC3048a.mo12262r();
            } else {
                HelpCenterConfigurationQuery.Data dataMo240752a = this.f107889h.getValue().mo240752a();
                if (dataMo240752a != null && (helpCenterPersonalization = dataMo240752a.getHelpCenterPersonalization()) != null && (helpCenterPersonalizedView = helpCenterPersonalization.getHelpCenterPersonalizedView()) != null) {
                    zM123810e = Intrinsics.m123810e(helpCenterPersonalizedView.getIsVacEnabled(), Boolean.TRUE);
                }
                if (zM123810e) {
                    interfaceC3048a.mo12271u(178562292);
                    interfaceC3048a.mo12271u(144309604);
                    boolean zMo12203Q2 = interfaceC3048a.mo12203Q(this.f107886e);
                    final InterfaceC43220i interfaceC43220i2 = this.f107886e;
                    Object objMo12199O2 = interfaceC3048a.mo12199O();
                    if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O2 = new Function1() { // from class: g72.j
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return C29062g.c.m86545k(interfaceC43220i2, (String) obj);
                            }
                        };
                        interfaceC3048a.mo12187I(objMo12199O2);
                    }
                    interfaceC3048a.mo12262r();
                    C59687k.m186618b(null, null, null, null, false, null, null, null, (Function1) objMo12199O2, C29062g.m86528i(this.f107890i), true, interfaceC3048a, 0, 6, SuggestionResultType.REGION);
                    interfaceC3048a.mo12262r();
                } else {
                    interfaceC3048a.mo12271u(178809269);
                    interfaceC3048a.mo12262r();
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m86546h(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: HelpCenter.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.helpcenter.HelpCenterKt$getTripState$1$1", m123675f = "HelpCenter.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: g72.g$e */
    public static final class e extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f107899d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC0087n<HelpCenterTripViewQuery.Data> f107900e;

        /* renamed from: f */
        public final /* synthetic */ HelpCenterTripViewQuery f107901f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(InterfaceC0087n<HelpCenterTripViewQuery.Data> interfaceC0087n, HelpCenterTripViewQuery helpCenterTripViewQuery, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f107900e = interfaceC0087n;
            this.f107901f = helpCenterTripViewQuery;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e(this.f107900e, this.f107901f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f107899d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC0087n.a.m243a(this.f107900e, this.f107901f, null, null, false, 14, null);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((e) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: f */
    public static final void m86525f(final String str, final Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1752894869);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1752894869, i15, -1, "com.eg.shareduicomponents.helpcenter.HelpArticleTitle (HelpCenter.kt:179)");
            }
            C18465v0.m46468a(str, new AbstractC52073a.d(EnumC52076d.f208150g, null, 0, null, 14, null), C3519q2.m15206a(modifier, "Help Article Title"), 0, 0, null, interfaceC3048aMo12172C, (i15 & 14) | (AbstractC52073a.d.f208128f << 3), 56);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: g72.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C29062g.m86526g(str, modifier, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: g */
    public static final Unit m86526g(String str, Modifier modifier, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m86525f(str, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:82:? A[RETURN, SYNTHETIC] */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m86527h(@org.jetbrains.annotations.NotNull final kotlin.InterfaceC53426d3<? extends uz2.AbstractC76863d<p358jt.HelpCenterConfigurationQuery.Data>> r37, @org.jetbrains.annotations.NotNull final l72.InterfaceC43220i r38, java.lang.String r39, androidx.compose.runtime.InterfaceC3048a r40, final int r41, final int r42) {
        /*
            Method dump skipped, instructions count: 484
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: g72.C29062g.m86527h(n0.d3, l72.i, java.lang.String, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: i */
    public static final AbstractC43223l m86528i(InterfaceC53449i1<AbstractC43223l> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: j */
    public static final Unit m86529j(InterfaceC53426d3 interfaceC53426d3, InterfaceC43220i interfaceC43220i, String str, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m86527h(interfaceC53426d3, interfaceC43220i, str, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final void m86530k(InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1489085771);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1489085771, i14, -1, "com.eg.shareduicomponents.helpcenter.HelpCenterCustomerNotification (HelpCenter.kt:158)");
            }
            pe1 pe1Var = pe1.f197707l;
            mt0 mt0Var = mt0.f195973o;
            ze2 ze2Var = ze2.f207567g;
            interfaceC3048aMo12172C.mo12271u(1406047582);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: g72.e
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C29062g.m86531l((InterfaceC35840b) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C76619x0.m240019b(null, pe1Var, mt0Var, ze2Var, null, null, null, null, false, null, null, null, (Function1) objMo12199O, interfaceC3048aMo12172C, 3504, 384, 4081);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: g72.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C29062g.m86532m(i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: l */
    public static final Unit m86531l(InterfaceC35840b it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m86532m(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m86530k(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final void m86533n(final HelpCenterConfigurationQuery.Banner banner, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(851306450);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(banner) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(851306450, i15, -1, "com.eg.shareduicomponents.helpcenter.WelcomeBanner (HelpCenter.kt:167)");
            }
            C18465v0.m46468a(banner.getHeading(), new AbstractC52073a.e(EnumC52076d.f208150g, null, 0, null, 14, null), C3519q2.m15206a(Modifier.INSTANCE, "Welcome Banner Heading"), 0, 0, null, interfaceC3048aMo12172C, (AbstractC52073a.e.f208129f << 3) | 384, 56);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: g72.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C29062g.m86534o(banner, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: o */
    public static final Unit m86534o(HelpCenterConfigurationQuery.Banner banner, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m86533n(banner, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: s */
    public static final InterfaceC53426d3<AbstractC76863d<HelpCenterTripViewQuery.Data>> m86538s(ContextInput contextInput, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        interfaceC3048a.mo12271u(-656520256);
        if ((i15 & 1) != 0) {
            contextInput = C66892f0.m209675E(interfaceC3048a, 0);
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(-656520256, i14, -1, "com.eg.shareduicomponents.helpcenter.getTripState (HelpCenter.kt:193)");
        }
        interfaceC3048a.mo12271u(-50521634);
        boolean zMo12268t = interfaceC3048a.mo12268t(contextInput);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new HelpCenterTripViewQuery(contextInput, null, 2, null);
            interfaceC3048a.mo12187I(objMo12199O);
        }
        HelpCenterTripViewQuery helpCenterTripViewQuery = (HelpCenterTripViewQuery) objMo12199O;
        interfaceC3048a.mo12262r();
        InterfaceC0087n interfaceC0087nM209701z = C66892f0.m209701z(null, false, false, helpCenterTripViewQuery.toString(), interfaceC3048a, 0, 7);
        interfaceC3048a.mo12271u(-50513242);
        boolean zMo12203Q = interfaceC3048a.mo12203Q(interfaceC0087nM209701z) | interfaceC3048a.mo12203Q(helpCenterTripViewQuery);
        Object objMo12199O2 = interfaceC3048a.mo12199O();
        if (zMo12203Q || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O2 = new e(interfaceC0087nM209701z, helpCenterTripViewQuery, null);
            interfaceC3048a.mo12187I(objMo12199O2);
        }
        interfaceC3048a.mo12262r();
        C90423g0.m167427g(helpCenterTripViewQuery, (Function2) objMo12199O2, interfaceC3048a, 0);
        InterfaceC53426d3<AbstractC76863d<HelpCenterTripViewQuery.Data>> interfaceC53426d3M242495c = C77246a.m242495c(interfaceC0087nM209701z.getState(), null, null, null, interfaceC3048a, 0, 7);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return interfaceC53426d3M242495c;
    }

    /* compiled from: HelpCenter.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: g72.g$d */
    public static final class d implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC74583o f107891d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53426d3<AbstractC76863d<HelpCenterConfigurationQuery.Data>> f107892e;

        /* renamed from: f */
        public final /* synthetic */ String f107893f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC43220i f107894g;

        /* renamed from: h */
        public final /* synthetic */ HelpCenterTripViewQuery.HelpCenterPersonalization f107895h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC53426d3<AbstractC76863d<HelpCenterTripViewQuery.Data>> f107896i;

        /* renamed from: j */
        public final /* synthetic */ AbstractC36213a f107897j;

        /* renamed from: k */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f107898k;

        /* JADX WARN: Multi-variable type inference failed */
        public d(AbstractC74583o abstractC74583o, InterfaceC53426d3<? extends AbstractC76863d<HelpCenterConfigurationQuery.Data>> interfaceC53426d3, String str, InterfaceC43220i interfaceC43220i, HelpCenterTripViewQuery.HelpCenterPersonalization helpCenterPersonalization, InterfaceC53426d3<? extends AbstractC76863d<HelpCenterTripViewQuery.Data>> interfaceC53426d32, AbstractC36213a abstractC36213a, InterfaceC53449i1<Boolean> interfaceC53449i1) {
            this.f107891d = abstractC74583o;
            this.f107892e = interfaceC53426d3;
            this.f107893f = str;
            this.f107894g = interfaceC43220i;
            this.f107895h = helpCenterPersonalization;
            this.f107896i = interfaceC53426d32;
            this.f107897j = abstractC36213a;
            this.f107898k = interfaceC53449i1;
        }

        /* renamed from: g */
        public final void m86549g(InterfaceC2006f1 padding, InterfaceC3048a interfaceC3048a, int i14) {
            int i15;
            int i16;
            String str;
            HelpCenterConfigurationQuery.HelpCenterPersonalization helpCenterPersonalization;
            HelpCenterConfigurationQuery.HelpCenterPersonalizedView helpCenterPersonalizedView;
            HelpCenterConfigurationQuery.HelpCenterPersonalization helpCenterPersonalization2;
            HelpCenterConfigurationQuery.HelpCenterPersonalizedView helpCenterPersonalizedView2;
            Intrinsics.checkNotNullParameter(padding, "padding");
            if ((i14 & 6) == 0) {
                i15 = i14 | (interfaceC3048a.mo12268t(padding) ? 4 : 2);
            } else {
                i15 = i14;
            }
            if ((i15 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-822699062, i15, -1, "com.eg.shareduicomponents.helpcenter.HelpCenter.<anonymous> (HelpCenter.kt:109)");
            }
            C2008g c2008g = C2008g.f10113a;
            C18518c c18518c = C18518c.f60317a;
            int i17 = C18518c.f60318b;
            C2008g.f fVarM7434o = c2008g.m7434o(c18518c.m48120B5(interfaceC3048a, i17));
            InterfaceC3070c.Companion companion = InterfaceC3070c.INSTANCE;
            InterfaceC3070c.b bVarM12808k = companion.m12808k();
            Modifier.Companion companion2 = Modifier.INSTANCE;
            Modifier modifierM15206a = C3519q2.m15206a(ScrollKt.m6667f(C2043r1.m7561E(C1998d1.m7351n(companion2, c18518c.m48144E5(interfaceC3048a, i17), padding.getTop(), c18518c.m48144E5(interfaceC3048a, i17), padding.getBottom()), null, false, 3, null), ScrollKt.m6664c(0, interfaceC3048a, 0, 1), false, null, false, 14, null), "Help Article Cards");
            AbstractC74583o abstractC74583o = this.f107891d;
            InterfaceC53426d3<AbstractC76863d<HelpCenterConfigurationQuery.Data>> interfaceC53426d3 = this.f107892e;
            String str2 = this.f107893f;
            InterfaceC43220i interfaceC43220i = this.f107894g;
            HelpCenterTripViewQuery.HelpCenterPersonalization helpCenterPersonalization3 = this.f107895h;
            InterfaceC53426d3<AbstractC76863d<HelpCenterTripViewQuery.Data>> interfaceC53426d32 = this.f107896i;
            AbstractC36213a abstractC36213a = this.f107897j;
            final InterfaceC53449i1<Boolean> interfaceC53449i1 = this.f107898k;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(fVarM7434o, bVarM12808k, interfaceC3048a, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM15206a);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            interfaceC3048a.mo12271u(1965845459);
            if (C46401a.m146188a(abstractC74583o)) {
                C29062g.m86530k(interfaceC3048a, 0);
            }
            interfaceC3048a.mo12262r();
            HelpCenterConfigurationQuery.Data dataMo240752a = interfaceC53426d3.getValue().mo240752a();
            HelpCenterConfigurationQuery.Banner banner = (dataMo240752a == null || (helpCenterPersonalization2 = dataMo240752a.getHelpCenterPersonalization()) == null || (helpCenterPersonalizedView2 = helpCenterPersonalization2.getHelpCenterPersonalizedView()) == null) ? null : helpCenterPersonalizedView2.getBanner();
            interfaceC3048a.mo12271u(1965851722);
            if (banner == null) {
                i16 = 0;
            } else {
                i16 = 0;
                C29062g.m86533n(banner, interfaceC3048a, 0);
            }
            interfaceC3048a.mo12262r();
            int i18 = i16;
            C53813a0.m168669b(null, null, null, null, false, null, null, null, str2, interfaceC43220i, interfaceC3048a, 0, SuggestionResultType.REGION);
            interfaceC3048a.mo12271u(1965859588);
            if (C46401a.m146189b(abstractC74583o)) {
                if ((helpCenterPersonalization3 != null ? helpCenterPersonalization3.getHelpCenterSignInCTAView() : null) == null) {
                    interfaceC3048a.mo12271u(812234883);
                    AbstractC76863d<HelpCenterTripViewQuery.Data> value = interfaceC53426d32.getValue();
                    if (value instanceof AbstractC76863d.Loading) {
                        interfaceC3048a.mo12271u(1965866283);
                        C57107v1.m177997b(interfaceC3048a, i18);
                        interfaceC3048a.mo12262r();
                    } else {
                        if (value instanceof AbstractC76863d.Error) {
                            interfaceC3048a.mo12271u(1965868818);
                            interfaceC3048a.mo12262r();
                            throw new NotImplementedError(null, 1, null);
                        }
                        if (!(value instanceof AbstractC76863d.Success)) {
                            interfaceC3048a.mo12271u(1965864439);
                            interfaceC3048a.mo12262r();
                            throw new NoWhenBranchMatchedException();
                        }
                        interfaceC3048a.mo12271u(812452751);
                        Modifier modifierMo7548c = c2044s.mo7548c(companion2, companion.m12808k());
                        interfaceC3048a.mo12271u(1965876730);
                        Object objMo12199O = interfaceC3048a.mo12199O();
                        if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                            objMo12199O = new Function0() { // from class: g72.k
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return C29062g.d.m86548h(interfaceC53449i1);
                                }
                            };
                            interfaceC3048a.mo12187I(objMo12199O);
                        }
                        interfaceC3048a.mo12262r();
                        C57101t1.m177981f(helpCenterPersonalization3, modifierMo7548c, interfaceC43220i, (Function0) objMo12199O, interfaceC3048a, 3072);
                        interfaceC3048a.mo12262r();
                    }
                    interfaceC3048a.mo12262r();
                    str = null;
                } else {
                    str = null;
                    interfaceC3048a.mo12271u(1965880561);
                    C57074k1.m177926d(helpCenterPersonalization3.getHelpCenterSignInCTAView(), c2044s.mo7548c(companion2, companion.m12808k()), interfaceC3048a, i18);
                    interfaceC3048a.mo12262r();
                }
            } else {
                str = null;
            }
            interfaceC3048a.mo12262r();
            HelpCenterConfigurationQuery.Data dataMo240752a2 = interfaceC53426d3.getValue().mo240752a();
            String helpArticleTitle = (dataMo240752a2 == null || (helpCenterPersonalization = dataMo240752a2.getHelpCenterPersonalization()) == null || (helpCenterPersonalizedView = helpCenterPersonalization.getHelpCenterPersonalizedView()) == null) ? str : helpCenterPersonalizedView.getHelpArticleTitle();
            interfaceC3048a.mo12271u(1965888568);
            if (helpArticleTitle != null) {
                C29062g.m86525f(helpArticleTitle, c2044s.mo7548c(companion2, companion.m12808k()), interfaceC3048a, i18);
            }
            interfaceC3048a.mo12262r();
            C36223k.m108343b(null, null, null, null, false, null, null, null, abstractC36213a, interfaceC43220i, interfaceC3048a, 0, SuggestionResultType.REGION);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
            m86549g(interfaceC2006f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        /* renamed from: h */
        public static final InterfaceC53449i1 m86548h(InterfaceC53449i1 interfaceC53449i1) {
            return interfaceC53449i1;
        }
    }
}
