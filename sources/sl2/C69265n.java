package sl2;

import a03.InterfaceC0087n;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import ma.InterfaceC46510y0;
import md0.ContextInput;
import md0.ProductIdentifierInput;
import md0.PropertySearchCriteriaInput;
import org.jetbrains.annotations.NotNull;
import p662v4.C77246a;
import rz2.C66892f0;
import uz2.AbstractC76863d;
import vz2.AbstractC78634e;
import xv3.InterfaceC84103o0;
import yl2.C85701a;

/* compiled from: ProductQuery.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a}\u0010\u0013\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0012\u0018\u00010\u0011\"\b\b\u0000\u0010\u0001*\u00020\u00002\u000e\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00022\u0006\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\u001e\u0010\u0010\u001a\u001a\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000f0\rH\u0007¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lma/y0$a;", "T", "Lma/w0;", "Lmd0/w23;", "searchCriteria", "", "propertyId", "Lmd0/u40;", "context", "Lvz2/e;", "batching", "", "forceRefresh", "Lkotlin/Function2;", "Lmd0/jx2;", "Lma/y0;", "query", "Ln0/d3;", "Luz2/d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lma/w0;Ljava/lang/String;Lmd0/u40;Lvz2/e;ZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)Ln0/d3;", "product_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: sl2.n */
/* loaded from: classes2.dex */
public final class C69265n {

    /* compiled from: ProductQuery.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.product.common.ProductQueryKt$getQueryResponseState$1$1", m123675f = "ProductQuery.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: sl2.n$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f277608d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC0087n<T> f277609e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC46510y0<T> f277610f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC0087n<T> interfaceC0087n, InterfaceC46510y0<T> interfaceC46510y0, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f277609e = interfaceC0087n;
            this.f277610f = interfaceC46510y0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f277609e, this.f277610f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f277608d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC0087n.a.m243a(this.f277609e, this.f277610f, null, null, false, 14, null);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: a */
    public static final <T extends InterfaceC46510y0.a> InterfaceC53426d3<AbstractC76863d<T>> m216369a(@NotNull AbstractC46506w0<PropertySearchCriteriaInput> searchCriteria, @NotNull String propertyId, ContextInput contextInput, AbstractC78634e abstractC78634e, boolean z14, @NotNull Function2<? super ProductIdentifierInput, ? super ContextInput, ? extends InterfaceC46510y0<T>> query, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        Intrinsics.checkNotNullParameter(searchCriteria, "searchCriteria");
        Intrinsics.checkNotNullParameter(propertyId, "propertyId");
        Intrinsics.checkNotNullParameter(query, "query");
        interfaceC3048a.mo12271u(-810143610);
        if ((i15 & 4) != 0) {
            contextInput = C66892f0.m209675E(interfaceC3048a, 0);
        }
        AbstractC78634e abstractC78634e2 = (i15 & 8) != 0 ? AbstractC78634e.b.f322201b : abstractC78634e;
        boolean z15 = (i15 & 16) != 0 ? false : z14;
        if (C3049b.m12463J()) {
            C3049b.m12472S(-810143610, i14, -1, "com.eg.shareduicomponents.product.common.getQueryResponseState (ProductQuery.kt:26)");
        }
        PropertySearchCriteriaInput propertySearchCriteriaInputM146515a = searchCriteria.m146515a();
        if (propertySearchCriteriaInputM146515a == null) {
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return null;
        }
        ProductIdentifierInput productIdentifierInputM269156a = C85701a.m269156a(propertySearchCriteriaInputM146515a, propertyId);
        interfaceC3048a.mo12271u(-1334956311);
        boolean zMo12268t = interfaceC3048a.mo12268t(searchCriteria) | ((((i14 & 112) ^ 48) > 32 && interfaceC3048a.mo12268t(propertyId)) || (i14 & 48) == 32);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = (InterfaceC46510y0) ((InterfaceC46510y0<T>) query.invoke(productIdentifierInputM269156a, contextInput));
            interfaceC3048a.mo12187I(objMo12199O);
        }
        InterfaceC46510y0 interfaceC46510y0 = (InterfaceC46510y0) objMo12199O;
        interfaceC3048a.mo12262r();
        InterfaceC0087n interfaceC0087nM209700y = C66892f0.m209700y(abstractC78634e2, false, false, interfaceC3048a, AbstractC78634e.f322198a | ((i14 >> 9) & 14), 6);
        Boolean boolValueOf = Boolean.valueOf(z15);
        interfaceC3048a.mo12271u(-1334949847);
        boolean zMo12203Q = interfaceC3048a.mo12203Q(interfaceC0087nM209700y) | interfaceC3048a.mo12203Q(interfaceC46510y0);
        Object objMo12199O2 = interfaceC3048a.mo12199O();
        if (zMo12203Q || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O2 = new a(interfaceC0087nM209700y, interfaceC46510y0, null);
            interfaceC3048a.mo12187I(objMo12199O2);
        }
        interfaceC3048a.mo12262r();
        C90423g0.m167426f(boolValueOf, interfaceC46510y0, (Function2) objMo12199O2, interfaceC3048a, (i14 >> 12) & 14);
        InterfaceC53426d3<AbstractC76863d<T>> interfaceC53426d3M242495c = C77246a.m242495c(interfaceC0087nM209700y.getState(), null, null, null, interfaceC3048a, 0, 7);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return interfaceC53426d3M242495c;
    }
}
