package y72;

import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.p063eg.shareduicomponents.identity.common.C9286i1;
import du3.C23268a;
import kotlin.C20488n0;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.AccountMergeRequestContextInput;
import p699wb.AccountMergeQuery;
import tz2.InterfaceC74589u;
import uz2.AbstractC76863d;
import xv3.InterfaceC84103o0;
import y72.InterfaceC84932h;

/* compiled from: AccountMergeScreen.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a]\u0010\u000f\u001a\u00020\r2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u0010\b\u0002\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\b2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000bH\u0007¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Ln0/d3;", "Luz2/d;", "Lwb/a$e;", "state", "", "disableBackPress", "Lma/w0;", "Lmd0/q;", "accountMergeRequestContextInput", "Lkotlin/Function1;", "Ly72/h;", "", "onAction", "b", "(Landroidx/compose/ui/Modifier;Ln0/d3;ZLma/w0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "identity_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: y72.j */
/* loaded from: classes19.dex */
public final class C84934j {

    /* compiled from: AccountMergeScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: y72.j$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53426d3<AbstractC76863d<AccountMergeQuery.Data>> f349791d;

        /* renamed from: e */
        public final /* synthetic */ boolean f349792e;

        /* renamed from: f */
        public final /* synthetic */ AbstractC46506w0<AccountMergeRequestContextInput> f349793f;

        /* renamed from: g */
        public final /* synthetic */ Function1<InterfaceC84932h, Unit> f349794g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC74589u f349795h;

        /* compiled from: AccountMergeScreen.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.identity.merge.AccountMergeScreenKt$AccountMergeScreen$1$1$1", m123675f = "AccountMergeScreen.kt", m123676l = {}, m123677m = "invokeSuspend")
        /* renamed from: y72.j$a$a, reason: collision with other inner class name */
        public static final class C90328a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f349796d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC74589u f349797e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C90328a(InterfaceC74589u interfaceC74589u, Continuation<? super C90328a> continuation) {
                super(2, continuation);
                this.f349797e = interfaceC74589u;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C90328a(this.f349797e, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                C23268a.m68194g();
                if (this.f349796d != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                C9286i1.m36446f(this.f349797e, "LoginTelemetry.AccountMergeQuery");
                return Unit.f159932a;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((C90328a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC53426d3<? extends AbstractC76863d<AccountMergeQuery.Data>> interfaceC53426d3, boolean z14, AbstractC46506w0<AccountMergeRequestContextInput> abstractC46506w0, Function1<? super InterfaceC84932h, Unit> function1, InterfaceC74589u interfaceC74589u) {
            this.f349791d = interfaceC53426d3;
            this.f349792e = z14;
            this.f349793f = abstractC46506w0;
            this.f349794g = function1;
            this.f349795h = interfaceC74589u;
        }

        /* renamed from: a */
        public final void m267173a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(527876113, i14, -1, "com.eg.shareduicomponents.identity.merge.AccountMergeScreen.<anonymous> (AccountMergeScreen.kt:41)");
            }
            AbstractC76863d<AccountMergeQuery.Data> value = this.f349791d.getValue();
            if (value instanceof AbstractC76863d.Success) {
                interfaceC3048a.mo12271u(-1498929094);
                C84931g.m267153g((AccountMergeQuery.Data) ((AbstractC76863d.Success) value).mo240752a(), this.f349792e, this.f349793f, this.f349794g, interfaceC3048a, 0, 0);
                this.f349794g.invoke(InterfaceC84932h.d.f349783a);
                Unit unit = Unit.f159932a;
                interfaceC3048a.mo12271u(-602530796);
                boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f349795h);
                InterfaceC74589u interfaceC74589u = this.f349795h;
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new C90328a(interfaceC74589u, null);
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                C90423g0.m167427g(unit, (Function2) objMo12199O, interfaceC3048a, 6);
                interfaceC3048a.mo12262r();
            } else if (value instanceof AbstractC76863d.Error) {
                interfaceC3048a.mo12271u(-1498445680);
                interfaceC3048a.mo12262r();
                this.f349794g.invoke(InterfaceC84932h.d.f349783a);
                this.f349794g.invoke(InterfaceC84932h.a.f349776a);
                C9286i1.m36444d(this.f349795h, "LoginTelemetry.AccountMergeQuery", (AbstractC76863d.Error) value);
            } else {
                if (!(value instanceof AbstractC76863d.Loading)) {
                    interfaceC3048a.mo12271u(-602543530);
                    interfaceC3048a.mo12262r();
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC3048a.mo12271u(-1498197339);
                C20488n0.m59765b(C3519q2.m15206a(C2043r1.m7571f(Modifier.INSTANCE, 0.0f, 1, null), "accountMergeLoading"), interfaceC3048a, 6, 0);
                interfaceC3048a.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m267173a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:83:? A[RETURN, SYNTHETIC] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m267171b(androidx.compose.p019ui.Modifier r20, @org.jetbrains.annotations.NotNull final kotlin.InterfaceC53426d3<? extends uz2.AbstractC76863d<p699wb.AccountMergeQuery.Data>> r21, boolean r22, ma.AbstractC46506w0<md0.AccountMergeRequestContextInput> r23, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super y72.InterfaceC84932h, kotlin.Unit> r24, androidx.compose.runtime.InterfaceC3048a r25, final int r26, final int r27) {
        /*
            Method dump skipped, instructions count: 312
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: y72.C84934j.m267171b(androidx.compose.ui.Modifier, n0.d3, boolean, ma.w0, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: c */
    public static final Unit m267172c(Modifier modifier, InterfaceC53426d3 interfaceC53426d3, boolean z14, AbstractC46506w0 abstractC46506w0, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m267171b(modifier, interfaceC53426d3, z14, abstractC46506w0, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
