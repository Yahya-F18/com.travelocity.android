package pk1;

import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.lazy.C2080b;
import androidx.compose.foundation.lazy.InterfaceC2082c;
import androidx.compose.foundation.lazy.InterfaceC2252x;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cd3.AbstractC7990d;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import du3.C23268a;
import fk1.C27381a0;
import fk1.C27387d0;
import fk1.C27420u;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.AffiliatesClientContextInput;
import md0.AffiliatesPreviewCollectionRequestInput;
import org.jetbrains.annotations.NotNull;
import p378kc.AffiliateButton;
import p378kc.AffiliatesAnalyticEvent;
import p378kc.AffiliatesButtonAction;
import p378kc.AffiliatesCollectionDetailsFailureResponse;
import p378kc.AffiliatesCollectionDetailsSuccessResponse;
import p378kc.AffiliatesCollectionItem;
import p378kc.AffiliatesErrorView;
import p378kc.AffiliatesMenu;
import p378kc.AffiliatesToast;
import p658v0.C76975c;
import p662v4.C77246a;
import pk1.C60466h0;
import qk1.C62535a0;
import qk1.C62545f0;
import qk1.C62546g;
import qk1.C62559m0;
import qk1.C62560n;
import qk1.C62568v;
import rk1.C65650a;
import uk1.C75878a;
import uk1.InterfaceC75880c;
import xv3.InterfaceC84103o0;
import za3.C87006f;

/* compiled from: CollectionDetail.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u001a/\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a\u001d\u0010\t\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\t\u0010\n\u001a\u001d\u0010\u000b\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u000b\u0010\n\u001a\u000f\u0010\f\u001a\u00020\u0003H\u0003¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"", "collectionId", "Lkotlin/Function0;", "", "onDismiss", "Lrk1/a;", "collectionDetailViewModel", "j", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lrk1/a;Landroidx/compose/runtime/a;II)V", "l", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "o", "t", "(Landroidx/compose/runtime/a;I)V", "affiliate_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: pk1.h0 */
/* loaded from: classes18.dex */
public final class C60466h0 {

    /* compiled from: CollectionDetail.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.affiliate.managecollection.ui.CollectionDetailKt$CollectionDetail$2$1", m123675f = "CollectionDetail.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: pk1.h0$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f240413d;

        /* renamed from: e */
        public final /* synthetic */ C65650a f240414e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C65650a c65650a, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f240414e = c65650a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f240414e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f240413d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f240414e.m205297p3();
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: CollectionDetail.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: pk1.h0$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function0<Unit> f240415d;

        public b(Function0<Unit> function0) {
            this.f240415d = function0;
        }

        /* renamed from: a */
        public final void m188904a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1932503036, i14, -1, "com.eg.shareduicomponents.affiliate.managecollection.ui.CollectionDetail.<anonymous> (CollectionDetail.kt:52)");
            }
            C60466h0.m188896o(this.f240415d, interfaceC3048a, 0);
            C60466h0.m188893l(this.f240415d, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m188904a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: CollectionDetail.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.affiliate.managecollection.ui.CollectionDetailKt$FailureDetail$1$1", m123675f = "CollectionDetail.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: pk1.h0$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f240416d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC75880c<List<AffiliatesAnalyticEvent>> f240417e;

        /* renamed from: f */
        public final /* synthetic */ AffiliatesCollectionDetailsFailureResponse f240418f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(InterfaceC75880c<List<AffiliatesAnalyticEvent>> interfaceC75880c, AffiliatesCollectionDetailsFailureResponse affiliatesCollectionDetailsFailureResponse, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f240417e = interfaceC75880c;
            this.f240418f = affiliatesCollectionDetailsFailureResponse;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f240417e, this.f240418f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ArrayList arrayList;
            List<AffiliatesCollectionDetailsFailureResponse.ImpressionAnalytic> listM119379b;
            C23268a.m68194g();
            if (this.f240416d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC75880c<List<AffiliatesAnalyticEvent>> interfaceC75880c = this.f240417e;
            AffiliatesCollectionDetailsFailureResponse affiliatesCollectionDetailsFailureResponse = this.f240418f;
            if (affiliatesCollectionDetailsFailureResponse == null || (listM119379b = affiliatesCollectionDetailsFailureResponse.m119379b()) == null) {
                arrayList = null;
            } else {
                List<AffiliatesCollectionDetailsFailureResponse.ImpressionAnalytic> list = listM119379b;
                arrayList = new ArrayList(C41064g.m123540y(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((AffiliatesCollectionDetailsFailureResponse.ImpressionAnalytic) it.next()).getAffiliatesAnalyticEvent());
                }
            }
            interfaceC75880c.mo237696a(arrayList);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: CollectionDetail.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: pk1.h0$d */
    public static final class d implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AffiliatesCollectionDetailsFailureResponse f240419d;

        /* renamed from: e */
        public final /* synthetic */ Function0<Unit> f240420e;

        public d(AffiliatesCollectionDetailsFailureResponse affiliatesCollectionDetailsFailureResponse, Function0<Unit> function0) {
            this.f240419d = affiliatesCollectionDetailsFailureResponse;
            this.f240420e = function0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: h */
        public static final Unit m188906h(Function0 function0) {
            function0.invoke();
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m188907g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1429471376, i14, -1, "com.eg.shareduicomponents.affiliate.managecollection.ui.FailureDetail.<anonymous>.<anonymous> (CollectionDetail.kt:76)");
            }
            AffiliatesErrorView affiliatesErrorView = this.f240419d.getErrorView().getAffiliatesErrorView();
            interfaceC3048a.mo12271u(-2048614504);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f240420e);
            final Function0<Unit> function0 = this.f240420e;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: pk1.i0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C60466h0.d.m188906h(function0);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C27387d0.m81577c(affiliatesErrorView, null, (Function0) objMo12199O, interfaceC3048a, 0, 2);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m188907g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: CollectionDetail.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.affiliate.managecollection.ui.CollectionDetailKt$SuccessDetail$1$1", m123675f = "CollectionDetail.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: pk1.h0$e */
    public static final class e extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f240421d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC75880c<List<AffiliatesAnalyticEvent>> f240422e;

        /* renamed from: f */
        public final /* synthetic */ AffiliatesCollectionDetailsSuccessResponse f240423f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(InterfaceC75880c<List<AffiliatesAnalyticEvent>> interfaceC75880c, AffiliatesCollectionDetailsSuccessResponse c39986x4, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f240422e = interfaceC75880c;
            this.f240423f = c39986x4;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e(this.f240422e, this.f240423f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ArrayList arrayList;
            List<AffiliatesCollectionDetailsSuccessResponse.ImpressionAnalytic> listM119937i;
            C23268a.m68194g();
            if (this.f240421d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC75880c<List<AffiliatesAnalyticEvent>> interfaceC75880c = this.f240422e;
            AffiliatesCollectionDetailsSuccessResponse c39986x4 = this.f240423f;
            if (c39986x4 == null || (listM119937i = c39986x4.m119937i()) == null) {
                arrayList = null;
            } else {
                List<AffiliatesCollectionDetailsSuccessResponse.ImpressionAnalytic> list = listM119937i;
                arrayList = new ArrayList(C41064g.m123540y(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((AffiliatesCollectionDetailsSuccessResponse.ImpressionAnalytic) it.next()).getAffiliatesAnalyticEvent());
                }
            }
            interfaceC75880c.mo237696a(arrayList);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((e) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: CollectionDetail.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: pk1.h0$f */
    public static final class f implements Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AffiliatesCollectionDetailsSuccessResponse f240424d;

        public f(AffiliatesCollectionDetailsSuccessResponse c39986x4) {
            this.f240424d = c39986x4;
        }

        /* renamed from: a */
        public final void m188908a(InterfaceC2082c item, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(item, "$this$item");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(479064808, i14, -1, "com.eg.shareduicomponents.affiliate.managecollection.ui.SuccessDetail.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CollectionDetail.kt:134)");
            }
            C60489x.m188957f(this.f240424d.m119929a(), this.f240424d.getHeroImage(), this.f240424d.getShareIconButton(), this.f240424d.getTitle(), interfaceC3048a, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) {
            m188908a(interfaceC2082c, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: CollectionDetail.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: pk1.h0$g */
    public static final class g implements Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AffiliatesCollectionDetailsSuccessResponse f240425d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f240426e;

        public g(AffiliatesCollectionDetailsSuccessResponse c39986x4, Modifier modifier) {
            this.f240425d = c39986x4;
            this.f240426e = modifier;
        }

        /* renamed from: a */
        public final void m188909a(InterfaceC2082c item, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(item, "$this$item");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2039598255, i14, -1, "com.eg.shareduicomponents.affiliate.managecollection.ui.SuccessDetail.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CollectionDetail.kt:143)");
            }
            List<AffiliatesCollectionDetailsSuccessResponse.Description> listM119932d = this.f240425d.m119932d();
            Modifier modifier = this.f240426e;
            Iterator<T> it = listM119932d.iterator();
            while (it.hasNext()) {
                C27420u.m81655c(((AffiliatesCollectionDetailsSuccessResponse.Description) it.next()).getAffiliatesSpannableText(), null, modifier, interfaceC3048a, 0, 2);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) {
            m188909a(interfaceC2082c, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: CollectionDetail.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: pk1.h0$h */
    public static final class h implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ C65650a f240427d;

        /* renamed from: e */
        public final /* synthetic */ AffiliatesCollectionDetailsSuccessResponse.Item f240428e;

        public h(C65650a c65650a, AffiliatesCollectionDetailsSuccessResponse.Item iVar) {
            this.f240427d = c65650a;
            this.f240428e = iVar;
        }

        /* renamed from: a */
        public final void m188910a() {
            this.f240427d.m205302u3().setValue(this.f240428e);
            this.f240427d.m205290Q3(this.f240428e.getAffiliatesCollectionItem().getMenu().getAffiliatesMenu());
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            m188910a();
            return Unit.f159932a;
        }
    }

    /* compiled from: CollectionDetail.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: pk1.h0$i */
    public static final class i implements Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f240429d;

        /* renamed from: e */
        public final /* synthetic */ AffiliatesCollectionDetailsSuccessResponse.Footer f240430e;

        public i(Modifier modifier, AffiliatesCollectionDetailsSuccessResponse.Footer fVar) {
            this.f240429d = modifier;
            this.f240430e = fVar;
        }

        /* renamed from: a */
        public final void m188911a(InterfaceC2082c item, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(item, "$this$item");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1529465278, i14, -1, "com.eg.shareduicomponents.affiliate.managecollection.ui.SuccessDetail.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CollectionDetail.kt:166)");
            }
            Modifier modifier = this.f240429d;
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            C60455c.m188874c(this.f240430e, C1998d1.m7352o(modifier, 0.0f, c18518c.m48144E5(interfaceC3048a, i15), 0.0f, c18518c.m48493w5(interfaceC3048a, i15), 5, null), interfaceC3048a, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) {
            m188911a(interfaceC2082c, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: LazyDsl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0002\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0002\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0001\u001a\u00028\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"T", "it", "", "invoke", "(Ljava/lang/Object;)Ljava/lang/Void;", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
    /* renamed from: pk1.h0$j */
    public static final class j extends Lambda implements Function1 {

        /* renamed from: d */
        public static final j f240431d = new j();

        public j() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return invoke((AffiliatesCollectionDetailsSuccessResponse.Item) obj);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Void invoke(AffiliatesCollectionDetailsSuccessResponse.Item iVar) {
            return null;
        }
    }

    /* compiled from: LazyDsl.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"T", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", "invoke", "(I)Ljava/lang/Object;", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
    /* renamed from: pk1.h0$k */
    public static final class k extends Lambda implements Function1<Integer, Object> {

        /* renamed from: d */
        public final /* synthetic */ Function1 f240432d;

        /* renamed from: e */
        public final /* synthetic */ List f240433e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(Function1 function1, List list) {
            super(1);
            this.f240432d = function1;
            this.f240433e = list;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
            return invoke(num.intValue());
        }

        public final Object invoke(int i14) {
            return this.f240432d.invoke(this.f240433e.get(i14));
        }
    }

    /* compiled from: LazyDsl.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u000b¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"T", "Landroidx/compose/foundation/lazy/c;", "", "it", "", "invoke", "(Landroidx/compose/foundation/lazy/c;ILandroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
    @SourceDebugExtension
    /* renamed from: pk1.h0$l */
    public static final class l extends Lambda implements Function4<InterfaceC2082c, Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List f240434d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f240435e;

        /* renamed from: f */
        public final /* synthetic */ C65650a f240436f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(List list, Modifier modifier, C65650a c65650a) {
            super(4);
            this.f240434d = list;
            this.f240435e = modifier;
            this.f240436f = c65650a;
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
            AffiliatesCollectionDetailsSuccessResponse.Item iVar = (AffiliatesCollectionDetailsSuccessResponse.Item) this.f240434d.get(i14);
            interfaceC3048a.mo12271u(1133660775);
            AffiliatesCollectionItem c39839t5M119960a = iVar.getAffiliatesCollectionItem();
            Modifier modifier = this.f240435e;
            interfaceC3048a.mo12271u(1837691592);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f240436f) | interfaceC3048a.mo12203Q(iVar);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new h(this.f240436f, iVar);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C60483r.m188946h(modifier, c39839t5M119960a, (Function0) objMo12199O, interfaceC3048a, 0, 0);
            interfaceC3048a.mo12262r();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0131  */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m188891j(@org.jetbrains.annotations.NotNull final java.lang.String r20, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r21, rk1.C65650a r22, androidx.compose.runtime.InterfaceC3048a r23, final int r24, final int r25) {
        /*
            Method dump skipped, instructions count: 325
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: pk1.C60466h0.m188891j(java.lang.String, kotlin.jvm.functions.Function0, rk1.a, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: k */
    public static final Unit m188892k(String str, Function0 function0, C65650a c65650a, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m188891j(str, function0, c65650a, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final void m188893l(@NotNull final Function0<Unit> onDismiss, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-296203416);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(onDismiss) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-296203416, i15, -1, "com.eg.shareduicomponents.affiliate.managecollection.ui.FailureDetail (CollectionDetail.kt:58)");
            }
            AffiliatesCollectionDetailsFailureResponse affiliatesCollectionDetailsFailureResponse = (AffiliatesCollectionDetailsFailureResponse) C77246a.m242495c(C60480o0.m188938a(interfaceC3048aMo12172C, 0).m205299r3(), null, null, null, interfaceC3048aMo12172C, 0, 7).getValue();
            InterfaceC75880c<List<AffiliatesAnalyticEvent>> interfaceC75880cM237693a = C75878a.m237693a(null, interfaceC3048aMo12172C, 0, 1);
            interfaceC3048aMo12172C.mo12271u(-428856205);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(interfaceC75880cM237693a) | interfaceC3048aMo12172C.mo12203Q(affiliatesCollectionDetailsFailureResponse);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new c(interfaceC75880cM237693a, affiliatesCollectionDetailsFailureResponse, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(affiliatesCollectionDetailsFailureResponse, (Function2) objMo12199O, interfaceC3048aMo12172C, 0);
            if (affiliatesCollectionDetailsFailureResponse != null) {
                interfaceC3048aMo12172C.mo12271u(2094074873);
                boolean z14 = (i15 & 14) == 4;
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (z14 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function0() { // from class: pk1.z
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C60466h0.m188894m(onDismiss);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                C87006f.m273043a(null, null, (Function0) objMo12199O2, new AbstractC7990d.c(false, C76975c.m241308e(1429471376, true, new d(affiliatesCollectionDetailsFailureResponse, onDismiss), interfaceC3048aMo12172C, 54)), true, interfaceC3048aMo12172C, (AbstractC7990d.c.f41033d << 9) | 24576, 3);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: pk1.a0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C60466h0.m188895n(onDismiss, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: m */
    public static final Unit m188894m(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m188895n(Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m188893l(function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final void m188896o(@NotNull final Function0<Unit> onDismiss, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        List listM123527n;
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1031203489);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(onDismiss) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1031203489, i15, -1, "com.eg.shareduicomponents.affiliate.managecollection.ui.SuccessDetail (CollectionDetail.kt:87)");
            }
            final C65650a c65650aM188938a = C60480o0.m188938a(interfaceC3048aMo12172C, 0);
            final AffiliatesCollectionDetailsSuccessResponse c39986x4 = (AffiliatesCollectionDetailsSuccessResponse) C77246a.m242495c(c65650aM188938a.m205300s3(), null, null, null, interfaceC3048aMo12172C, 0, 7).getValue();
            InterfaceC75880c<List<AffiliatesAnalyticEvent>> interfaceC75880cM237693a = C75878a.m237693a(null, interfaceC3048aMo12172C, 0, 1);
            interfaceC3048aMo12172C.mo12271u(22297324);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(interfaceC75880cM237693a) | interfaceC3048aMo12172C.mo12203Q(c39986x4);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new e(interfaceC75880cM237693a, c39986x4, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(c39986x4, (Function2) objMo12199O, interfaceC3048aMo12172C, 0);
            if (c39986x4 != null) {
                Modifier.Companion companion = Modifier.INSTANCE;
                InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
                InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion2.m12812o(), false);
                int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion);
                InterfaceC3377c.Companion aVar = InterfaceC3377c.INSTANCE;
                Function0<InterfaceC3377c> function0M14357a = aVar.m14357a();
                if (interfaceC3048aMo12172C.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048aMo12172C.mo12250n();
                if (interfaceC3048aMo12172C.getInserting()) {
                    interfaceC3048aMo12172C.mo12213V(function0M14357a);
                } else {
                    interfaceC3048aMo12172C.mo12241j();
                }
                InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, aVar.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, aVar.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = aVar.m14358b();
                if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, aVar.m14362f());
                C2024l c2024l = C2024l.f10204a;
                Modifier modifierM7573h = C2043r1.m7573h(companion, 0.0f, 1, null);
                C2008g c2008g = C2008g.f10113a;
                InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7427h(), companion2.m12808k(), interfaceC3048aMo12172C, 0);
                int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7573h);
                Function0<InterfaceC3377c> function0M14357a2 = aVar.m14357a();
                if (interfaceC3048aMo12172C.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048aMo12172C.mo12250n();
                if (interfaceC3048aMo12172C.getInserting()) {
                    interfaceC3048aMo12172C.mo12213V(function0M14357a2);
                } else {
                    interfaceC3048aMo12172C.mo12241j();
                }
                InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048aMo12172C);
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a, aVar.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, aVar.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = aVar.m14358b();
                if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                    interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                    interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                }
                C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, aVar.m14362f());
                C2044s c2044s = C2044s.f10280a;
                AffiliateButton affiliateButtonM119950a = c39986x4.getDismissButton().getAffiliateButton();
                AffiliatesCollectionDetailsSuccessResponse.MenuIconButton kVarM119940l = c39986x4.getMenuIconButton();
                if (kVarM119940l == null || (listM123527n = C41062e.m123518e(kVarM119940l.getAffiliateButton())) == null) {
                    listM123527n = C41063f.m123527n();
                }
                interfaceC3048aMo12172C.mo12271u(-1736890495);
                boolean zMo12203Q2 = ((i15 & 14) == 4) | interfaceC3048aMo12172C.mo12203Q(c39986x4) | interfaceC3048aMo12172C.mo12203Q(c65650aM188938a);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function1() { // from class: pk1.b0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C60466h0.m188897p(c39986x4, c65650aM188938a, onDismiss, (AffiliatesButtonAction) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                C27381a0.m81567c(affiliateButtonM119950a, listM123527n, (Function1) objMo12199O2, interfaceC3048aMo12172C, 0, 0);
                C18518c c18518c = C18518c.f60317a;
                int i16 = C18518c.f60318b;
                final Modifier modifierM7352o = C1998d1.m7352o(companion, c18518c.m48144E5(interfaceC3048aMo12172C, i16), 0.0f, c18518c.m48144E5(interfaceC3048aMo12172C, i16), 0.0f, 10, null);
                C2008g.f fVarM7434o = c2008g.m7434o(c18518c.m48144E5(interfaceC3048aMo12172C, i16));
                interfaceC3048aMo12172C.mo12271u(-1736859207);
                boolean zMo12203Q3 = interfaceC3048aMo12172C.mo12203Q(c39986x4) | interfaceC3048aMo12172C.mo12268t(modifierM7352o) | interfaceC3048aMo12172C.mo12203Q(c65650aM188938a);
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q3 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O3 = new Function1() { // from class: pk1.c0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C60466h0.m188898q(c39986x4, modifierM7352o, c65650aM188938a, (InterfaceC2252x) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                }
                interfaceC3048aMo12172C.mo12262r();
                C2080b.m7739a(null, null, null, false, fVarM7434o, null, null, false, (Function1) objMo12199O3, interfaceC3048aMo12172C, 0, 239);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                interfaceC3048aMo12172C.mo12244l();
                C62535a0.m194719d(interfaceC3048aMo12172C, 0);
                C62568v.m194790h(interfaceC3048aMo12172C, 0);
                m188901t(interfaceC3048aMo12172C, 0);
                C62559m0.m194758f(interfaceC3048aMo12172C, 0);
                C62546g.m194740d(interfaceC3048aMo12172C, 0);
                C62560n.m194773f(interfaceC3048aMo12172C, 0);
                AffiliatesToast affiliatesToast = (AffiliatesToast) C77246a.m242495c(c65650aM188938a.m205298q3(), null, null, null, interfaceC3048aMo12172C, 0, 7).getValue();
                interfaceC3048aMo12172C.mo12271u(2057283963);
                if (affiliatesToast != null) {
                    interfaceC3048aMo12172C.mo12271u(-1736790530);
                    boolean zMo12203Q4 = interfaceC3048aMo12172C.mo12203Q(c65650aM188938a);
                    Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
                    if (zMo12203Q4 || objMo12199O4 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O4 = new Function0() { // from class: pk1.d0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return C60466h0.m188899r(c65650aM188938a);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O4);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    C62545f0.m194731e(affiliatesToast, (Function0) objMo12199O4, interfaceC3048aMo12172C, 0);
                    Unit unit = Unit.f159932a;
                }
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12244l();
                Unit unit2 = Unit.f159932a;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: pk1.e0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C60466h0.m188900s(onDismiss, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: p */
    public static final Unit m188897p(AffiliatesCollectionDetailsSuccessResponse c39986x4, C65650a c65650a, Function0 function0, AffiliatesButtonAction it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.getAffiliatesOpenMenuAction() != null) {
            AffiliatesMenu affiliatesMenuM119962a = c39986x4.getMenu().getAffiliatesMenu();
            c65650a.m205302u3().setValue(null);
            c65650a.m205290Q3(affiliatesMenuM119962a);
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

    /* renamed from: q */
    public static final Unit m188898q(AffiliatesCollectionDetailsSuccessResponse c39986x4, Modifier modifier, C65650a c65650a, InterfaceC2252x LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        InterfaceC2252x.m8447f(LazyColumn, null, null, C76975c.m241306c(479064808, true, new f(c39986x4)), 3, null);
        InterfaceC2252x.m8447f(LazyColumn, null, null, C76975c.m241306c(-2039598255, true, new g(c39986x4, modifier)), 3, null);
        List<AffiliatesCollectionDetailsSuccessResponse.Item> listM119938j = c39986x4.m119938j();
        LazyColumn.mo7967j(listM119938j.size(), null, new k(j.f240431d, listM119938j), C76975c.m241306c(-632812321, true, new l(listM119938j, modifier, c65650a)));
        AffiliatesCollectionDetailsSuccessResponse.Footer fVarM119935g = c39986x4.getFooter();
        if (fVarM119935g != null) {
            InterfaceC2252x.m8447f(LazyColumn, null, null, C76975c.m241306c(1529465278, true, new i(modifier, fVarM119935g)), 3, null);
        }
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final Unit m188899r(C65650a c65650a) {
        c65650a.m205298q3().setValue(null);
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final Unit m188900s(Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m188896o(function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final void m188901t(InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1751273504);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1751273504, i14, -1, "com.eg.shareduicomponents.affiliate.managecollection.ui.addPreviewCollection (CollectionDetail.kt:192)");
            }
            final C65650a c65650aM188938a = C60480o0.m188938a(interfaceC3048aMo12172C, 0);
            Object value = C77246a.m242495c(c65650aM188938a.m205275B3(), null, null, null, interfaceC3048aMo12172C, 0, 7).getValue();
            if (!((Boolean) value).booleanValue()) {
                value = null;
            }
            if (((Boolean) value) != null) {
                AffiliatesClientContextInput affiliatesClientContextInputM205303v3 = c65650aM188938a.getClientContext();
                AffiliatesPreviewCollectionRequestInput affiliatesPreviewCollectionRequestInput = new AffiliatesPreviewCollectionRequestInput(c65650aM188938a.m205304w3());
                interfaceC3048aMo12172C.mo12271u(-2104059053);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(c65650aM188938a);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: pk1.f0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C60466h0.m188902u(c65650aM188938a);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                C60478n0.m188935b(null, affiliatesClientContextInputM205303v3, affiliatesPreviewCollectionRequestInput, null, null, null, false, null, null, null, (Function0) objMo12199O, interfaceC3048aMo12172C, 0, 0, 1017);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: pk1.g0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C60466h0.m188903v(i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: u */
    public static final Unit m188902u(C65650a c65650a) {
        c65650a.m205284K3();
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final Unit m188903v(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m188901t(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
