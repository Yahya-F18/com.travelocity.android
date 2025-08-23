package kotlin;

import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.AbstractC4126q;
import androidx.view.InterfaceC4139u;
import androidx.view.InterfaceC4149x;
import du3.C23268a;
import fk1.C27387d0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.C53423d0;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C90456d;
import kotlin.InterfaceC53418c0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import p378kc.AffiliateCollectionEmptyResponse;
import p378kc.AffiliateCollectionFailureResponse;
import p378kc.AffiliateCollectionResponse;
import p378kc.AffiliatesErrorView;
import p378kc.AffiliatesToast;
import p662v4.C77246a;
import qk1.C62545f0;
import xj1.C83043a;
import xv3.InterfaceC84103o0;
import yj1.C85587d;
import yj1.C85595l;
import yj1.C85602s;

/* compiled from: CollectionList.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a5\u0010\u0006\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\n²\u0006\f\u0010\t\u001a\u00020\b8\nX\u008a\u0084\u0002"}, m122960d2 = {"Lkotlin/Function0;", "", "onDismiss", "Lxj1/a;", "collectionListViewModel", "searchForStays", "d", "(Lkotlin/jvm/functions/Function0;Lxj1/a;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "Landroidx/lifecycle/x;", "lifecycleOwner", "affiliate_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: uj1.d, reason: from Kotlin metadata and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C90456d {

    /* compiled from: CollectionList.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.affiliate.collection.CollectionListKt$CollectionList$1$1", m123675f = "CollectionList.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: uj1.d$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f307052d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f307053e;

        /* renamed from: f */
        public final /* synthetic */ C83043a f307054f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC53449i1<Boolean> interfaceC53449i1, C83043a c83043a, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f307053e = interfaceC53449i1;
            this.f307054f = c83043a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f307053e, this.f307054f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f307052d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            if (this.f307053e.getValue().booleanValue()) {
                this.f307053e.setValue(Boxing.m123669a(false));
            } else {
                this.f307054f.m262187o3();
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: CollectionList.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: uj1.d$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C83043a f307055d;

        /* renamed from: e */
        public final /* synthetic */ Function0<Unit> f307056e;

        public b(C83043a c83043a, Function0<Unit> function0) {
            this.f307055d = c83043a;
            this.f307056e = function0;
        }

        /* renamed from: h */
        public static final Unit m237473h(C83043a c83043a) {
            c83043a.m262191s3().setValue(null);
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m237474g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(489062237, i14, -1, "com.eg.shareduicomponents.affiliate.collection.CollectionList.<anonymous> (CollectionList.kt:61)");
            }
            final C83043a c83043a = this.f307055d;
            Function0<Unit> function0 = this.f307056e;
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion2.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, companion);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2024l c2024l = C2024l.f10204a;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), companion2.m12808k(), interfaceC3048a, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a, companion);
            Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a2);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            AffiliateCollectionFailureResponse value = c83043a.m262189q3().getValue();
            interfaceC3048a.mo12271u(10853153);
            if (value != null) {
                AffiliatesErrorView affiliatesErrorView = value.getErrorView().getAffiliatesErrorView();
                List<AffiliateCollectionFailureResponse.ImpressionAnalytic> listM119364b = value.m119364b();
                ArrayList arrayList = new ArrayList(C41064g.m123540y(listM119364b, 10));
                Iterator<T> it = listM119364b.iterator();
                while (it.hasNext()) {
                    arrayList.add(((AffiliateCollectionFailureResponse.ImpressionAnalytic) it.next()).getAffiliatesAnalyticEvent());
                }
                C27387d0.m81577c(affiliatesErrorView, arrayList, function0, interfaceC3048a, 0, 0);
            }
            interfaceC3048a.mo12262r();
            AffiliateCollectionEmptyResponse value2 = c83043a.m262188p3().getValue();
            interfaceC3048a.mo12271u(10865647);
            if (value2 != null) {
                C85587d.m268867d(value2, null, function0, interfaceC3048a, 0, 2);
            }
            interfaceC3048a.mo12262r();
            AffiliateCollectionResponse value3 = c83043a.m262190r3().getValue();
            interfaceC3048a.mo12271u(10874444);
            if (value3 != null) {
                C85595l.m268883e(value3, null, function0, interfaceC3048a, 0, 2);
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12244l();
            C85602s.m268893f(null, interfaceC3048a, 0, 1);
            AffiliatesToast affiliatesToast = (AffiliatesToast) C77246a.m242495c(c83043a.m262191s3(), null, null, null, interfaceC3048a, 0, 7).getValue();
            interfaceC3048a.mo12271u(1456434144);
            if (affiliatesToast != null) {
                interfaceC3048a.mo12271u(10886627);
                boolean zMo12203Q = interfaceC3048a.mo12203Q(c83043a);
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: uj1.e
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C90456d.b.m237473h(c83043a);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                C62545f0.m194731e(affiliatesToast, (Function0) objMo12199O, interfaceC3048a, 0);
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m237474g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: Effects.kt */
    @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"uj1/d$c", "Ln0/c0;", "", "dispose", "()V", "runtime_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: uj1.d$c */
    public static final class c implements InterfaceC53418c0 {

        /* renamed from: a */
        public final /* synthetic */ AbstractC4126q f307057a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC4139u f307058b;

        public c(AbstractC4126q abstractC4126q, InterfaceC4139u interfaceC4139u) {
            this.f307057a = abstractC4126q;
            this.f307058b = interfaceC4139u;
        }

        @Override // kotlin.InterfaceC53418c0
        public void dispose() {
            this.f307057a.mo18746d(this.f307058b);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0160  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m237467d(@org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r18, xj1.C83043a r19, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r20, androidx.compose.runtime.InterfaceC3048a r21, final int r22, final int r23) {
        /*
            Method dump skipped, instructions count: 374
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C90456d.m237467d(kotlin.jvm.functions.Function0, xj1.a, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: e */
    public static final InterfaceC4149x m237468e(InterfaceC53426d3<? extends InterfaceC4149x> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* renamed from: f */
    public static final InterfaceC53418c0 m237469f(InterfaceC53426d3 interfaceC53426d3, final C83043a c83043a, C53423d0 DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        AbstractC4126q lifecycle = m237468e(interfaceC53426d3).getLifecycle();
        InterfaceC4139u interfaceC4139u = new InterfaceC4139u() { // from class: uj1.c
            @Override // androidx.view.InterfaceC4139u
            public final void onStateChanged(InterfaceC4149x interfaceC4149x, AbstractC4126q.a aVar) {
                C90456d.m237470g(c83043a, interfaceC4149x, aVar);
            }
        };
        lifecycle.mo18743a(interfaceC4139u);
        return new c(lifecycle, interfaceC4139u);
    }

    /* renamed from: g */
    public static final void m237470g(C83043a c83043a, InterfaceC4149x interfaceC4149x, AbstractC4126q.a event) {
        Intrinsics.checkNotNullParameter(interfaceC4149x, "<unused var>");
        Intrinsics.checkNotNullParameter(event, "event");
        if (event == AbstractC4126q.a.ON_START) {
            c83043a.refreshPage();
        }
    }

    /* renamed from: h */
    public static final Unit m237471h(Function0 function0, C83043a c83043a, Function0 function02, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m237467d(function0, c83043a, function02, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
