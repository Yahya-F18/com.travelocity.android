package yj1;

import ak1.InterfaceC1248d;
import androidx.compose.runtime.InterfaceC3048a;
import du3.C23268a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.C53512x1;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import p378kc.AffiliateCollectionEmptyResponse;
import p378kc.AffiliatesAnalyticEvent;
import p378kc.AffiliatesButtonAction;
import p378kc.AffiliatesNavigateAction;
import uk1.InterfaceC75880c;
import xj1.C83043a;
import xv3.InterfaceC84103o0;

/* compiled from: CollectionListEmptyView.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a/\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lkc/j;", "affiliateCollectionEmptyResponse", "Lxj1/a;", "collectionListViewModel", "Lkotlin/Function0;", "", "onDismiss", "d", "(Lkc/j;Lxj1/a;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "affiliate_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: yj1.d */
/* loaded from: classes18.dex */
public final class C85587d {

    /* compiled from: CollectionListEmptyView.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.affiliate.collectionlist.ui.CollectionListEmptyViewKt$CollectionListEmptyView$1$1", m123675f = "CollectionListEmptyView.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: yj1.d$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f353105d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC75880c<List<AffiliatesAnalyticEvent>> f353106e;

        /* renamed from: f */
        public final /* synthetic */ AffiliateCollectionEmptyResponse f353107f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC75880c<List<AffiliatesAnalyticEvent>> interfaceC75880c, AffiliateCollectionEmptyResponse affiliateCollectionEmptyResponse, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f353106e = interfaceC75880c;
            this.f353107f = affiliateCollectionEmptyResponse;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f353106e, this.f353107f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f353105d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC75880c<List<AffiliatesAnalyticEvent>> interfaceC75880c = this.f353106e;
            List<AffiliateCollectionEmptyResponse.ImpressionAnalytic> listM118069f = this.f353107f.m118069f();
            ArrayList arrayList = new ArrayList(C41064g.m123540y(listM118069f, 10));
            Iterator<T> it = listM118069f.iterator();
            while (it.hasNext()) {
                arrayList.add(((AffiliateCollectionEmptyResponse.ImpressionAnalytic) it.next()).getAffiliatesAnalyticEvent());
            }
            interfaceC75880c.mo237696a(arrayList);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x02b5 A[LOOP:0: B:82:0x02af->B:84:0x02b5, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0318  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0338  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m268867d(@org.jetbrains.annotations.NotNull final p378kc.AffiliateCollectionEmptyResponse r31, xj1.C83043a r32, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r33, androidx.compose.runtime.InterfaceC3048a r34, final int r35, final int r36) {
        /*
            Method dump skipped, instructions count: 850
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: yj1.C85587d.m268867d(kc.j, xj1.a, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: e */
    public static final Unit m268868e(InterfaceC1248d interfaceC1248d, AffiliatesButtonAction it) {
        Intrinsics.checkNotNullParameter(it, "it");
        interfaceC1248d.mo3800a(new AffiliatesNavigateAction("/hotels", C41063f.m123527n()));
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final Unit m268869f(C83043a c83043a, AffiliateCollectionEmptyResponse affiliateCollectionEmptyResponse, Function0 function0, AffiliatesButtonAction it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.getAffiliatesShowCollectionFormAction() != null) {
            c83043a.m262197y3(affiliateCollectionEmptyResponse.getCreateCollectionForm().getCreateCollectionForm());
        }
        if (it.getAffiliatesCloseAction() != null) {
            function0.invoke();
        }
        if (it.getAffiliatesBackAction() != null) {
            function0.invoke();
        }
        if (it.getAffiliatesCancelAction() != null) {
            function0.invoke();
        }
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final Unit m268870g(AffiliateCollectionEmptyResponse affiliateCollectionEmptyResponse, C83043a c83043a, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m268867d(affiliateCollectionEmptyResponse, c83043a, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
