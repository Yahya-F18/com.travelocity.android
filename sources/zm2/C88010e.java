package zm2;

import a03.InterfaceC0087n;
import android.content.res.Resources;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import aw3.InterfaceC5625s0;
import du3.C23268a;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.ContextInput;
import md0.ProductIdentifierInput;
import md0.PropertySearchCriteriaInput;
import org.jetbrains.annotations.NotNull;
import p662v4.C77246a;
import p686vz.RelevantContentQuery;
import rz2.C66892f0;
import uz2.AbstractC76863d;
import vz2.AbstractC78634e;
import xv3.InterfaceC84103o0;
import yl2.C85701a;

/* compiled from: RelevantContent.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\u001a[\u0010\u0010\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0018\u00010\r2\u000e\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001a/\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010\u0013\u001a\u00020\u00122\u0014\u0010\u0014\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0018\u00010\rH\u0007¢\u0006\u0004\b\u0016\u0010\u0017\u001a!\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u000f2\b\b\u0002\u0010\u0013\u001a\u00020\u0012H\u0003¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lma/w0;", "Lmd0/w23;", "searchCriteria", "", "propertyId", "Lmd0/u40;", "context", "Lvz2/e;", "batching", "", "relevantContentBucketValue", "", "forceRefresh", "Ln0/d3;", "Luz2/d;", "Lvz/a$c;", "i", "(Lma/w0;Ljava/lang/String;Lmd0/u40;Lvz2/e;IZLandroidx/compose/runtime/a;II)Ln0/d3;", "Landroidx/compose/ui/Modifier;", "modifier", "state", "", "d", "(Landroidx/compose/ui/Modifier;Ln0/d3;Landroidx/compose/runtime/a;II)V", "data", "e", "(Lvz/a$c;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "product_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: zm2.e */
/* loaded from: classes2.dex */
public final class C88010e {

    /* compiled from: RelevantContent.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.product.relevantcontent.RelevantContentKt$getRelevantContentStateFlow$1", m123675f = "RelevantContent.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: zm2.e$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f364193d;

        /* renamed from: e */
        public final /* synthetic */ Ref.ObjectRef<InterfaceC0087n<RelevantContentQuery.Data>> f364194e;

        /* renamed from: f */
        public final /* synthetic */ RelevantContentQuery f364195f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Ref.ObjectRef<InterfaceC0087n<RelevantContentQuery.Data>> objectRef, RelevantContentQuery relevantContentQuery, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f364194e = objectRef;
            this.f364195f = relevantContentQuery;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f364194e, this.f364195f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f364193d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC0087n.a.m243a(this.f364194e.f160328d, this.f364195f, null, null, false, 14, null);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: d */
    public static final void m276773d(final Modifier modifier, final InterfaceC53426d3<? extends AbstractC76863d<RelevantContentQuery.Data>> interfaceC53426d3, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(996362246);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(interfaceC53426d3) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(996362246, i16, -1, "com.eg.shareduicomponents.product.relevantcontent.RelevantContentContainer (RelevantContent.kt:94)");
            }
            AbstractC76863d<RelevantContentQuery.Data> value = interfaceC53426d3 != null ? interfaceC53426d3.getValue() : null;
            if (value instanceof AbstractC76863d.Success) {
                m276774e((RelevantContentQuery.Data) ((AbstractC76863d.Success) value).mo240752a(), modifier, interfaceC3048aMo12172C, (i16 << 3) & 112, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: zm2.b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C88010e.m276775f(modifier, interfaceC53426d3, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:124:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0273  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:133:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:134:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00aa  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m276774e(final p686vz.RelevantContentQuery.Data r22, androidx.compose.p019ui.Modifier r23, androidx.compose.runtime.InterfaceC3048a r24, final int r25, final int r26) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 645
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: zm2.C88010e.m276774e(vz.a$c, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: f */
    public static final Unit m276775f(Modifier modifier, InterfaceC53426d3 interfaceC53426d3, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m276773d(modifier, interfaceC53426d3, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final Unit m276776g(RelevantContentQuery.Data data, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m276774e(data, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final Unit m276777h(RelevantContentQuery.Data data, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m276774e(data, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Type inference failed for: r11v9, types: [T, a03.n] */
    /* renamed from: i */
    public static final InterfaceC53426d3<AbstractC76863d<RelevantContentQuery.Data>> m276778i(@NotNull AbstractC46506w0<PropertySearchCriteriaInput> searchCriteria, @NotNull String propertyId, ContextInput contextInput, AbstractC78634e abstractC78634e, int i14, boolean z14, InterfaceC3048a interfaceC3048a, int i15, int i16) {
        Intrinsics.checkNotNullParameter(searchCriteria, "searchCriteria");
        Intrinsics.checkNotNullParameter(propertyId, "propertyId");
        interfaceC3048a.mo12271u(-495676866);
        if ((i16 & 4) != 0) {
            contextInput = C66892f0.m209675E(interfaceC3048a, 0);
        }
        AbstractC78634e abstractC78634e2 = (i16 & 8) != 0 ? AbstractC78634e.b.f322201b : abstractC78634e;
        boolean z15 = (i16 & 32) != 0 ? false : z14;
        if (C3049b.m12463J()) {
            C3049b.m12472S(-495676866, i15, -1, "com.eg.shareduicomponents.product.relevantcontent.getRelevantContentStateFlow (RelevantContent.kt:41)");
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        interfaceC3048a.mo12271u(181979660);
        if (i14 > 0) {
            PropertySearchCriteriaInput propertySearchCriteriaInputM146515a = searchCriteria.m146515a();
            ProductIdentifierInput productIdentifierInputM269156a = propertySearchCriteriaInputM146515a != null ? C85701a.m269156a(propertySearchCriteriaInputM146515a, propertyId) : null;
            if (productIdentifierInputM269156a != null) {
                interfaceC3048a.mo12271u(181988021);
                boolean zMo12268t = interfaceC3048a.mo12268t(searchCriteria) | ((((i15 & 112) ^ 48) > 32 && interfaceC3048a.mo12268t(propertyId)) || (i15 & 48) == 32);
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new RelevantContentQuery(contextInput, productIdentifierInputM269156a);
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                RelevantContentQuery relevantContentQuery = (RelevantContentQuery) objMo12199O;
                interfaceC3048a.mo12262r();
                objectRef.f160328d = C66892f0.m209699x(relevantContentQuery, abstractC78634e2, false, false, interfaceC3048a, (AbstractC78634e.f322198a << 3) | ((i15 >> 6) & 112), 12);
                C90423g0.m167426f(Boolean.valueOf(z15), relevantContentQuery, new a(objectRef, relevantContentQuery, null), interfaceC3048a, (i15 >> 15) & 14);
            }
        }
        interfaceC3048a.mo12262r();
        InterfaceC0087n interfaceC0087n = (InterfaceC0087n) objectRef.f160328d;
        InterfaceC5625s0 state = interfaceC0087n != null ? interfaceC0087n.getState() : null;
        InterfaceC53426d3<AbstractC76863d<RelevantContentQuery.Data>> interfaceC53426d3M242495c = state != null ? C77246a.m242495c(state, null, null, null, interfaceC3048a, 0, 7) : null;
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return interfaceC53426d3M242495c;
    }
}
