package w82;

import a03.C0083j;
import a03.InterfaceC0087n;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.AbstractC4086d1;
import androidx.view.InterfaceC4101i1;
import androidx.view.InterfaceC4121o;
import aw3.InterfaceC5625s0;
import b82.GenericError;
import b82.InterfaceC6214r;
import bw.IdentityUserDetailsFormQuery;
import com.apollographql.apollo.exception.ApolloException;
import com.expedia.cars.utils.ReqResponseLog;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.p063eg.shareduicomponents.identity.common.C9286i1;
import com.p063eg.shareduicomponents.identity.common.C9300p0;
import com.p063eg.shareduicomponents.identity.common.C9318y0;
import du3.C23268a;
import h82.MigrationIdentifiers;
import java.util.List;
import java.util.UUID;
import kotlin.C20488n0;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.ContextInput;
import okhttp3.internal.p482ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;
import p191dw.IdentityUserDetailsFormSuccessResponse;
import p251fw.LoginAnalyticsImpressionEvent;
import p662v4.C77246a;
import p692w4.AbstractC78835a;
import p723x0.C81225c;
import p727x4.C81550a;
import p727x4.C81552c;
import r72.C63812a;
import rz2.C66892f0;
import rz2.C66903q;
import t72.C71861f;
import t72.C71864i;
import tz2.C74592x;
import tz2.InterfaceC74589u;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import uz2.AbstractC76863d;
import uz2.EnumC76865f;
import wz2.EnumC81214a;
import xv3.InterfaceC84103o0;

/* compiled from: UserDetailsScreen.kt */
@Metadata(m122959d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u008a\u0001\u0010\u0016\u001a\u00020\u00142\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00022\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2#\b\u0002\u0010\u0015\u001a\u001d\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\u00140\u000fH\u0007¢\u0006\u0004\b\u0016\u0010\u0017\u001aZ\u0010\u001e\u001a\u00020\u00142\u0012\u0010\u001b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\u00190\u00182!\u0010\u0015\u001a\u001d\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\u00140\u000f2\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\u001d\u001a\u00020\u001cH\u0007¢\u0006\u0004\b\u001e\u0010\u001f\u001a'\u0010#\u001a\u00020\u00142\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010 \u001a\u00020\u001a2\u0006\u0010\"\u001a\u00020!H\u0003¢\u0006\u0004\b#\u0010$\u001a>\u0010%\u001a\u00020\u001c2!\u0010\u0015\u001a\u001d\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\u00140\u000f2\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0007¢\u0006\u0004\b%\u0010&¨\u0006'"}, m122960d2 = {"Lmd0/u40;", "context", "Lma/w0;", "Lmd0/dm1;", ReqResponseLog.KEY_REQUEST, "Lmd0/mz4;", "consentRequest", "Lh82/a;", "migrationIdentifiers", "Lwz2/a;", "cacheStrategy", "Luz2/f;", "fetchStrategy", "", Element.JSON_PROPERTY_KEY, "Lkotlin/Function1;", "Lw82/f;", "Lkotlin/ParameterName;", "name", "action", "", "onUserDetailsAction", "j", "(Lmd0/u40;Lma/w0;Lma/w0;Lh82/a;Lwz2/a;Luz2/f;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Ln0/d3;", "Luz2/d;", "Lbw/n$b;", "state", "Lw82/p;", "userDetailsViewModel", "k", "(Ln0/d3;Lkotlin/jvm/functions/Function1;Lh82/a;Lw82/p;Landroidx/compose/runtime/a;II)V", "result", "Ltz2/u;", "telemetry", "h", "(Lw82/p;Lbw/n$b;Ltz2/u;Landroidx/compose/runtime/a;I)V", "q", "(Lkotlin/jvm/functions/Function1;Lh82/a;Landroidx/compose/runtime/a;II)Lw82/p;", "identity_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: w82.n */
/* loaded from: classes19.dex */
public final class C79003n {

    /* compiled from: UserDetailsScreen.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.identity.userdetails.UserDetailsScreenKt$SuccessScreenComponent$1$1", m123675f = "UserDetailsScreen.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: w82.n$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f324218d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74589u f324219e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC74589u interfaceC74589u, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f324219e = interfaceC74589u;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f324219e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f324218d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            C9286i1.m36446f(this.f324219e, "LoginTelemetry.UserDetailQuery");
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: UserDetailsScreen.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.identity.userdetails.UserDetailsScreenKt$UserDetailsScreen$3$1", m123675f = "UserDetailsScreen.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: w82.n$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f324220d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC0087n<IdentityUserDetailsFormQuery.Data> f324221e;

        /* renamed from: f */
        public final /* synthetic */ IdentityUserDetailsFormQuery f324222f;

        /* renamed from: g */
        public final /* synthetic */ EnumC81214a f324223g;

        /* renamed from: h */
        public final /* synthetic */ EnumC76865f f324224h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC0087n<IdentityUserDetailsFormQuery.Data> interfaceC0087n, IdentityUserDetailsFormQuery identityUserDetailsFormQuery, EnumC81214a enumC81214a, EnumC76865f enumC76865f, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f324221e = interfaceC0087n;
            this.f324222f = identityUserDetailsFormQuery;
            this.f324223g = enumC81214a;
            this.f324224h = enumC76865f;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f324221e, this.f324222f, this.f324223g, this.f324224h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f324220d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC0087n.a.m243a(this.f324221e, this.f324222f, this.f324223g, this.f324224h, false, 8, null);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: UserDetailsScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: w82.n$c */
    public static final class c implements Function4<Modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends IdentityUserDetailsFormQuery.Data>>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53426d3<AbstractC76863d<IdentityUserDetailsFormQuery.Data>> f324225d;

        /* renamed from: e */
        public final /* synthetic */ Function1<InterfaceC78995f, Unit> f324226e;

        /* renamed from: f */
        public final /* synthetic */ MigrationIdentifiers f324227f;

        /* renamed from: g */
        public final /* synthetic */ C79005p f324228g;

        /* JADX WARN: Multi-variable type inference failed */
        public c(InterfaceC53426d3<? extends AbstractC76863d<IdentityUserDetailsFormQuery.Data>> interfaceC53426d3, Function1<? super InterfaceC78995f, Unit> function1, MigrationIdentifiers migrationIdentifiers, C79005p c79005p) {
            this.f324225d = interfaceC53426d3;
            this.f324226e = function1;
            this.f324227f = migrationIdentifiers;
            this.f324228g = c79005p;
        }

        /* renamed from: a */
        public final void m247973a(Modifier unused$var$, InterfaceC53426d3<? extends AbstractC76863d<IdentityUserDetailsFormQuery.Data>> unused$var$2, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(unused$var$, "$unused$var$");
            Intrinsics.checkNotNullParameter(unused$var$2, "$unused$var$");
            if ((i14 & 129) == 128 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1673741158, i14, -1, "com.eg.shareduicomponents.identity.userdetails.UserDetailsScreen.<anonymous> (UserDetailsScreen.kt:80)");
            }
            C79003n.m247964k(this.f324225d, this.f324226e, this.f324227f, this.f324228g, interfaceC3048a, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(Modifier modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends IdentityUserDetailsFormQuery.Data>> interfaceC53426d3, InterfaceC3048a interfaceC3048a, Integer num) {
            m247973a(modifier, interfaceC53426d3, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: UserDetailsScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: w82.n$d */
    public static final class d implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53426d3<AbstractC76863d<IdentityUserDetailsFormQuery.Data>> f324229d;

        /* renamed from: e */
        public final /* synthetic */ C79005p f324230e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74589u f324231f;

        /* JADX WARN: Multi-variable type inference failed */
        public d(InterfaceC53426d3<? extends AbstractC76863d<IdentityUserDetailsFormQuery.Data>> interfaceC53426d3, C79005p c79005p, InterfaceC74589u interfaceC74589u) {
            this.f324229d = interfaceC53426d3;
            this.f324230e = c79005p;
            this.f324231f = interfaceC74589u;
        }

        /* renamed from: a */
        public final void m247974a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1871256648, i14, -1, "com.eg.shareduicomponents.identity.userdetails.UserDetailsScreen.<anonymous> (UserDetailsScreen.kt:105)");
            }
            AbstractC76863d<IdentityUserDetailsFormQuery.Data> value = this.f324229d.getValue();
            if (value instanceof AbstractC76863d.Success) {
                interfaceC3048a.mo12271u(-709564445);
                C79003n.m247961h(this.f324230e, (IdentityUserDetailsFormQuery.Data) ((AbstractC76863d.Success) value).mo240752a(), this.f324231f, interfaceC3048a, 0);
                interfaceC3048a.mo12262r();
            } else if (value instanceof AbstractC76863d.Error) {
                interfaceC3048a.mo12271u(-709424790);
                AbstractC76863d.Error error = (AbstractC76863d.Error) value;
                C9300p0.m36499b0(error.getThrowable() instanceof ApolloException, this.f324230e, null, interfaceC3048a, 0, 4);
                C9286i1.m36444d(this.f324231f, "LoginTelemetry.UserDetailQuery", error);
                interfaceC3048a.mo12262r();
            } else {
                if (!(value instanceof AbstractC76863d.Loading)) {
                    interfaceC3048a.mo12271u(-1408364059);
                    interfaceC3048a.mo12262r();
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC3048a.mo12271u(-709107691);
                C20488n0.m59765b(C3519q2.m15206a(C2043r1.m7571f(Modifier.INSTANCE, 0.0f, 1, null), "UserDetailsLoading"), interfaceC3048a, 6, 0);
                interfaceC3048a.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m247974a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: h */
    public static final void m247961h(C79005p c79005p, final IdentityUserDetailsFormQuery.Data data, final InterfaceC74589u interfaceC74589u, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC53426d3 interfaceC53426d3M242495c;
        final C79005p c79005p2;
        IdentityUserDetailsFormSuccessResponse.ImpressionAnalytic impressionAnalytic;
        LoginAnalyticsImpressionEvent loginAnalyticsImpressionEvent;
        GenericError genericError;
        InterfaceC6214r interfaceC6214rM247991c;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-497314469);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(c79005p) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(data) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(interfaceC74589u) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            c79005p2 = c79005p;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-497314469, i15, -1, "com.eg.shareduicomponents.identity.userdetails.SuccessScreenComponent (UserDetailsScreen.kt:134)");
            }
            C79006q c79006qM247982q3 = c79005p.getUserDetailsWidgetsSource();
            InterfaceC5625s0<GenericError> interfaceC5625s0Mo27427a = (c79006qM247982q3 == null || (interfaceC6214rM247991c = c79006qM247982q3.getGenericErrorProvider()) == null) ? null : interfaceC6214rM247991c.mo27427a();
            interfaceC3048aMo12172C.mo12271u(1604974834);
            if (interfaceC5625s0Mo27427a == null) {
                interfaceC53426d3M242495c = null;
            } else {
                interfaceC53426d3M242495c = C77246a.m242495c(interfaceC5625s0Mo27427a, null, null, null, interfaceC3048aMo12172C, 0, 7);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            }
            interfaceC3048aMo12172C.mo12262r();
            if (interfaceC53426d3M242495c == null || (genericError = (GenericError) interfaceC53426d3M242495c.getValue()) == null || !genericError.getIsGenericError()) {
                interfaceC3048aMo12172C.mo12271u(-1785307623);
                InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U()));
                Unit unit = Unit.f159932a;
                interfaceC3048aMo12172C.mo12271u(1604979739);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(interfaceC74589u);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new a(interfaceC74589u, null);
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                C90423g0.m167427g(unit, (Function2) objMo12199O, interfaceC3048aMo12172C, 6);
                C78994e.m247947k(c79005p, data, null, interfaceC3048aMo12172C, i15 & WebSocketProtocol.PAYLOAD_SHORT, 4);
                c79005p2 = c79005p;
                IdentityUserDetailsFormSuccessResponse identityUserDetailsFormSuccessResponse = data.getIdentityUserDetailsForm().getIdentityUserDetailsFormSuccessResponse();
                List<IdentityUserDetailsFormSuccessResponse.ImpressionAnalytic> listM68493d = identityUserDetailsFormSuccessResponse != null ? identityUserDetailsFormSuccessResponse.m68493d() : null;
                if (listM68493d != null && (impressionAnalytic = (IdentityUserDetailsFormSuccessResponse.ImpressionAnalytic) CollectionsKt.m123361v0(listM68493d)) != null && (loginAnalyticsImpressionEvent = impressionAnalytic.getLoginAnalyticsImpressionEvent()) != null) {
                    C9318y0.m36583c(loginAnalyticsImpressionEvent, interfaceC74590vM234673a);
                }
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-1784845754);
                C9286i1.m36445e(interfaceC74589u, "LoginTelemetry.UserDetailQuery", null, 2, null);
                c79005p2 = c79005p;
                C9300p0.m36499b0(false, c79005p2, null, interfaceC3048aMo12172C, ((i15 << 3) & 112) | 6, 4);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: w82.m
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C79003n.m247962i(c79005p2, data, interfaceC74589u, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: i */
    public static final Unit m247962i(C79005p c79005p, IdentityUserDetailsFormQuery.Data data, InterfaceC74589u interfaceC74589u, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m247961h(c79005p, data, interfaceC74589u, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0267  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x028b  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0298  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x02ac  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x02fd  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0310  */
    /* JADX WARN: Removed duplicated region for block: B:188:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0104  */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m247963j(md0.ContextInput r27, ma.AbstractC46506w0<md0.IdentityUserDetailsFormRequestInput> r28, ma.AbstractC46506w0<md0.UserCommunicationConsentSectionRequestInput> r29, final h82.MigrationIdentifiers r30, wz2.EnumC81214a r31, uz2.EnumC76865f r32, java.lang.String r33, kotlin.jvm.functions.Function1<? super w82.InterfaceC78995f, kotlin.Unit> r34, androidx.compose.runtime.InterfaceC3048a r35, final int r36, final int r37) {
        /*
            Method dump skipped, instructions count: 793
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: w82.C79003n.m247963j(md0.u40, ma.w0, ma.w0, h82.a, wz2.a, uz2.f, java.lang.String, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0104  */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m247964k(@org.jetbrains.annotations.NotNull final kotlin.InterfaceC53426d3<? extends uz2.AbstractC76863d<bw.IdentityUserDetailsFormQuery.Data>> r19, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super w82.InterfaceC78995f, kotlin.Unit> r20, final h82.MigrationIdentifiers r21, w82.C79005p r22, androidx.compose.runtime.InterfaceC3048a r23, final int r24, final int r25) {
        /*
            Method dump skipped, instructions count: 280
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: w82.C79003n.m247964k(n0.d3, kotlin.jvm.functions.Function1, h82.a, w82.p, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: l */
    public static final String m247965l() {
        return UUID.randomUUID().toString();
    }

    /* renamed from: m */
    public static final Unit m247966m(InterfaceC78995f it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m247967n(ContextInput contextInput, AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, MigrationIdentifiers migrationIdentifiers, EnumC81214a enumC81214a, EnumC76865f enumC76865f, String str, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m247963j(contextInput, abstractC46506w0, abstractC46506w02, migrationIdentifiers, enumC81214a, enumC76865f, str, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m247968o(InterfaceC53426d3 interfaceC53426d3, Function1 function1, MigrationIdentifiers migrationIdentifiers, C79005p c79005p, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m247964k(interfaceC53426d3, function1, migrationIdentifiers, c79005p, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: q */
    public static final C79005p m247970q(@NotNull final Function1<? super InterfaceC78995f, Unit> onUserDetailsAction, MigrationIdentifiers migrationIdentifiers, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        Intrinsics.checkNotNullParameter(onUserDetailsAction, "onUserDetailsAction");
        interfaceC3048a.mo12271u(1516923033);
        MigrationIdentifiers migrationIdentifiers2 = (i15 & 2) != 0 ? null : migrationIdentifiers;
        if (C3049b.m12463J()) {
            C3049b.m12472S(1516923033, i14, -1, "com.eg.shareduicomponents.identity.userdetails.getUserDetailsViewModel (UserDetailsScreen.kt:159)");
        }
        Object[] objArr = new Object[0];
        interfaceC3048a.mo12271u(1248808380);
        Object objMo12199O = interfaceC3048a.mo12199O();
        InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
        if (objMo12199O == companion.m12453a()) {
            objMo12199O = new Function0() { // from class: w82.k
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C79003n.m247971r();
                }
            };
            interfaceC3048a.mo12187I(objMo12199O);
        }
        interfaceC3048a.mo12262r();
        Object objM256795d = C81225c.m256795d(objArr, null, null, (Function0) objMo12199O, interfaceC3048a, 3072, 6);
        Intrinsics.checkNotNullExpressionValue(objM256795d, "rememberSaveable(...)");
        String str = (String) objM256795d;
        final C0083j c0083jM209696u = C66892f0.m209696u(interfaceC3048a, 0);
        final ContextInput contextInputM209675E = C66892f0.m209675E(interfaceC3048a, 0);
        final InterfaceC74589u interfaceC74589u = (InterfaceC74589u) interfaceC3048a.mo12231e(C66903q.m209721T());
        final InterfaceC74591w interfaceC74591w = (InterfaceC74591w) interfaceC3048a.mo12231e(C66903q.m209722U());
        final C71864i c71864iM224259c = C71861f.m224259c(interfaceC3048a, 0);
        interfaceC3048a.mo12271u(1248818750);
        boolean z14 = true;
        boolean zMo12203Q = ((((i14 & 14) ^ 6) > 4 && interfaceC3048a.mo12268t(onUserDetailsAction)) || (i14 & 6) == 4) | interfaceC3048a.mo12203Q(contextInputM209675E) | interfaceC3048a.mo12203Q(c0083jM209696u) | interfaceC3048a.mo12203Q(interfaceC74589u) | interfaceC3048a.mo12203Q(c71864iM224259c);
        if ((((i14 & 112) ^ 48) <= 32 || !interfaceC3048a.mo12268t(migrationIdentifiers2)) && (i14 & 48) != 32) {
            z14 = false;
        }
        boolean zMo12203Q2 = zMo12203Q | z14 | interfaceC3048a.mo12203Q(interfaceC74591w);
        Object objMo12199O2 = interfaceC3048a.mo12199O();
        if (zMo12203Q2 || objMo12199O2 == companion.m12453a()) {
            final MigrationIdentifiers migrationIdentifiers3 = migrationIdentifiers2;
            Object obj = new Function0() { // from class: w82.l
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C79003n.m247972s(contextInputM209675E, c0083jM209696u, interfaceC74589u, c71864iM224259c, onUserDetailsAction, migrationIdentifiers3, interfaceC74591w);
                }
            };
            interfaceC3048a.mo12187I(obj);
            objMo12199O2 = obj;
        }
        interfaceC3048a.mo12262r();
        interfaceC3048a.mo12271u(1820531104);
        C63812a c63812a = new C63812a((Function0) objMo12199O2);
        interfaceC3048a.mo12197N(1729797275);
        InterfaceC4101i1 interfaceC4101i1M258235a = C81550a.f337110a.m258235a(interfaceC3048a, 6);
        if (interfaceC4101i1M258235a == null) {
            throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
        }
        AbstractC4086d1 abstractC4086d1M258242e = C81552c.m258242e(Reflection.m123839c(C79005p.class), interfaceC4101i1M258235a, str, c63812a, interfaceC4101i1M258235a instanceof InterfaceC4121o ? ((InterfaceC4121o) interfaceC4101i1M258235a).getDefaultViewModelCreationExtras() : AbstractC78835a.a.f323498b, interfaceC3048a, 0, 0);
        interfaceC3048a.mo12221Z();
        interfaceC3048a.mo12262r();
        Intrinsics.m123813h(abstractC4086d1M258242e, "null cannot be cast to non-null type com.eg.shareduicomponents.identity.userdetails.UserDetailsViewModel");
        C79005p c79005p = (C79005p) abstractC4086d1M258242e;
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return c79005p;
    }

    /* renamed from: r */
    public static final String m247971r() {
        return UUID.randomUUID().toString();
    }

    /* renamed from: s */
    public static final AbstractC4086d1 m247972s(ContextInput contextInput, C0083j c0083j, InterfaceC74589u interfaceC74589u, C71864i c71864i, Function1 function1, MigrationIdentifiers migrationIdentifiers, InterfaceC74591w interfaceC74591w) {
        return new C79005p(contextInput, c0083j, interfaceC74589u, c71864i, function1, migrationIdentifiers, interfaceC74591w);
    }
}
