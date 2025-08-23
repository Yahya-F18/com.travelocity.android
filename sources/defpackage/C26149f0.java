package defpackage;

import a03.InterfaceC0078e;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import du3.C23268a;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.ContextInput;
import md0.PropertySearchCriteriaInput;
import org.jetbrains.annotations.NotNull;
import rz2.C66892f0;
import rz2.C66903q;
import tz2.InterfaceC74575g;
import x10.PreSearchResultMutation;
import xv3.InterfaceC84103o0;

/* compiled from: PreSearchResultHandler.kt */
@Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"Lmd0/w23;", "criteria", "", "b", "(Lmd0/w23;Landroidx/compose/runtime/a;I)V", "search_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: f0 */
/* loaded from: classes2.dex */
public final class C26149f0 {

    /* compiled from: PreSearchResultHandler.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "PreSearchResultHandlerKt$PrefetchSearchResultHandler$1$1", m123675f = "PreSearchResultHandler.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: f0$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f94766d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC0078e<PreSearchResultMutation.Data> f94767e;

        /* renamed from: f */
        public final /* synthetic */ ContextInput f94768f;

        /* renamed from: g */
        public final /* synthetic */ PropertySearchCriteriaInput f94769g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC0078e<PreSearchResultMutation.Data> interfaceC0078e, ContextInput contextInput, PropertySearchCriteriaInput propertySearchCriteriaInput, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f94767e = interfaceC0078e;
            this.f94768f = contextInput;
            this.f94769g = propertySearchCriteriaInput;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f94767e, this.f94768f, this.f94769g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f94766d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC0078e.a.m222a(this.f94767e, new PreSearchResultMutation(this.f94768f, this.f94769g, null, 4, null), null, 2, null);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: b */
    public static final void m77503b(@NotNull final PropertySearchCriteriaInput criteria, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(criteria, "criteria");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1052877866);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(criteria) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1052877866, i15, -1, "PrefetchSearchResultHandler (PreSearchResultHandler.kt:11)");
            }
            InterfaceC0078e interfaceC0078eM209693r = C66892f0.m209693r(interfaceC3048aMo12172C, 0);
            ContextInput contextInput = ((InterfaceC74575g) interfaceC3048aMo12172C.mo12231e(C66903q.m209712K())).contextInput();
            interfaceC3048aMo12172C.mo12271u(2108386370);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(interfaceC0078eM209693r) | interfaceC3048aMo12172C.mo12203Q(contextInput) | interfaceC3048aMo12172C.mo12203Q(criteria);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new a(interfaceC0078eM209693r, contextInput, criteria, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(criteria, (Function2) objMo12199O, interfaceC3048aMo12172C, i15 & 14);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: e0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C26149f0.m77504c(criteria, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: c */
    public static final Unit m77504c(PropertySearchCriteriaInput propertySearchCriteriaInput, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m77503b(propertySearchCriteriaInput, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
