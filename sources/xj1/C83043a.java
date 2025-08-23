package xj1;

import androidx.view.AbstractC4086d1;
import androidx.view.C4089e1;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5606j;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import du3.C23268a;
import ek1.C24987b;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md0.AffiliatesClientContextInput;
import md0.ContextInput;
import ok1.C57833a;
import org.jetbrains.annotations.NotNull;
import p317ic.AffiliateCollectionsQuery;
import p378kc.AffiliateCollectionEmptyResponse;
import p378kc.AffiliateCollectionFailureResponse;
import p378kc.AffiliateCollectionResponse;
import p378kc.AffiliatesToast;
import p378kc.CreateCollectionForm;
import uz2.AbstractC76863d;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: CollectionListViewModel.kt */
@Metadata(m122959d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0017\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0006\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\u000f¢\u0006\u0004\b\u0015\u0010\u0011J\u0017\u0010\u0017\u001a\u00020\u000f2\b\u0010\u0016\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\u000f¢\u0006\u0004\b\u0019\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u001f\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00068\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u001f\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00068\u0006¢\u0006\f\n\u0004\b&\u0010#\u001a\u0004\b'\u0010%R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u001f\u00102\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010-0,8\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u001f\u00106\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001030,8\u0006¢\u0006\f\n\u0004\b4\u0010/\u001a\u0004\b5\u00101R\u001f\u0010:\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001070,8\u0006¢\u0006\f\n\u0004\b8\u0010/\u001a\u0004\b9\u00101R(\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020;0,8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b<\u0010/\u001a\u0004\b=\u00101\"\u0004\b>\u0010?R \u0010C\u001a\b\u0012\u0004\u0012\u00020@0,8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bA\u0010/\u001a\u0004\bB\u00101¨\u0006D"}, m122960d2 = {"Lxj1/a;", "Landroidx/lifecycle/d1;", "Lmd0/u40;", "context", "Lmd0/s7;", "clientContext", "Law3/e0;", "Lkc/ox;", "showCreateCollection", "Lkc/zs;", "affiliateToast", "Lek1/b;", "affliateProxy", "<init>", "(Lmd0/u40;Lmd0/s7;Law3/e0;Law3/e0;Lek1/b;)V", "", "o3", "()V", "createCollectionForm", "y3", "(Lkc/ox;)V", "w3", "toast", "z3", "(Lkc/zs;)V", "refreshPage", "d", "Lmd0/u40;", "getContext", "()Lmd0/u40;", "e", "Lmd0/s7;", "getClientContext", "()Lmd0/s7;", PhoneLaunchActivity.TAG, "Law3/e0;", "v3", "()Law3/e0;", "g", "s3", "h", "Lek1/b;", "t3", "()Lek1/b;", "Ln0/i1;", "Lkc/t;", "i", "Ln0/i1;", "q3", "()Ln0/i1;", "affiliateCollectionFailureResponse", "Lkc/j;", "j", "p3", "affiliateCollectionEmptyResponse", "Lkc/x;", "k", "r3", "affiliateCollectionResponse", "", "l", "u3", "setRefreshPage$affiliate_productionRelease", "(Ln0/i1;)V", "", "m", "x3", "isLoading", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xj1.a */
/* loaded from: classes18.dex */
public class C83043a extends AbstractC4086d1 {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final ContextInput context;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final AffiliatesClientContextInput clientContext;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<CreateCollectionForm> showCreateCollection;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<AffiliatesToast> affiliateToast;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final C24987b affliateProxy;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1<AffiliateCollectionFailureResponse> affiliateCollectionFailureResponse;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1<AffiliateCollectionEmptyResponse> affiliateCollectionEmptyResponse;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1<AffiliateCollectionResponse> affiliateCollectionResponse;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public InterfaceC53449i1<Object> refreshPage;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1<Boolean> isLoading;

    /* compiled from: CollectionListViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.affiliate.collectionlist.model.CollectionListViewModel$fetchCollectionListData$1", m123675f = "CollectionListViewModel.kt", m123676l = {40}, m123677m = "invokeSuspend")
    /* renamed from: xj1.a$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f342712d;

        /* compiled from: CollectionListViewModel.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: xj1.a$a$a, reason: collision with other inner class name */
        public static final class C90308a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ C83043a f342714d;

            public C90308a(C83043a c83043a) {
                this.f342714d = c83043a;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(AbstractC76863d<AffiliateCollectionsQuery.Data> abstractC76863d, Continuation<? super Unit> continuation) {
                if (abstractC76863d instanceof AbstractC76863d.Loading) {
                    this.f342714d.m262196x3().setValue(Boxing.m123669a(true));
                } else if (abstractC76863d instanceof AbstractC76863d.Error) {
                    this.f342714d.m262189q3().setValue(new AffiliateCollectionFailureResponse(new AffiliateCollectionFailureResponse.ErrorView("AffiliateCollectionFailureResponse.ErrorView", C57833a.m180926c()), C41063f.m123527n()));
                    this.f342714d.m262196x3().setValue(Boxing.m123669a(false));
                } else {
                    if (!(abstractC76863d instanceof AbstractC76863d.Success)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    AbstractC76863d.Success success = (AbstractC76863d.Success) abstractC76863d;
                    this.f342714d.m262190r3().setValue(((AffiliateCollectionsQuery.Data) success.mo240752a()).getAffiliatesCreatorTooling().getCollections().getAffiliateCollectionResponse());
                    this.f342714d.m262188p3().setValue(((AffiliateCollectionsQuery.Data) success.mo240752a()).getAffiliatesCreatorTooling().getCollections().getAffiliateCollectionEmptyResponse());
                    this.f342714d.m262189q3().setValue(((AffiliateCollectionsQuery.Data) success.mo240752a()).getAffiliatesCreatorTooling().getCollections().getAffiliateCollectionFailureResponse());
                    this.f342714d.m262196x3().setValue(Boxing.m123669a(false));
                }
                return Unit.f159932a;
            }
        }

        public a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C83043a.this.new a(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f342712d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C83043a.this.m262189q3().setValue(null);
                InterfaceC5625s0<AbstractC76863d<AffiliateCollectionsQuery.Data>> interfaceC5625s0M74278e = C83043a.this.getAffliateProxy().m74278e();
                C90308a c90308a = new C90308a(C83043a.this);
                this.f342712d = 1;
                if (interfaceC5625s0M74278e.collect(c90308a, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            throw new KotlinNothingValueException();
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public /* synthetic */ C83043a(ContextInput contextInput, AffiliatesClientContextInput affiliatesClientContextInput, InterfaceC5597e0 interfaceC5597e0, InterfaceC5597e0 interfaceC5597e02, C24987b c24987b, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(contextInput, affiliatesClientContextInput, (i14 & 4) != 0 ? C5629u0.m25784a(null) : interfaceC5597e0, (i14 & 8) != 0 ? C5629u0.m25784a(null) : interfaceC5597e02, (i14 & 16) != 0 ? new C24987b(contextInput, affiliatesClientContextInput) : c24987b);
    }

    /* renamed from: o3 */
    public void m262187o3() {
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new a(null), 3, null);
    }

    @NotNull
    /* renamed from: p3 */
    public final InterfaceC53449i1<AffiliateCollectionEmptyResponse> m262188p3() {
        return this.affiliateCollectionEmptyResponse;
    }

    @NotNull
    /* renamed from: q3 */
    public final InterfaceC53449i1<AffiliateCollectionFailureResponse> m262189q3() {
        return this.affiliateCollectionFailureResponse;
    }

    @NotNull
    /* renamed from: r3 */
    public final InterfaceC53449i1<AffiliateCollectionResponse> m262190r3() {
        return this.affiliateCollectionResponse;
    }

    public final void refreshPage() {
        this.refreshPage.setValue(new Object());
    }

    @NotNull
    /* renamed from: s3 */
    public final InterfaceC5597e0<AffiliatesToast> m262191s3() {
        return this.affiliateToast;
    }

    @NotNull
    /* renamed from: t3, reason: from getter */
    public final C24987b getAffliateProxy() {
        return this.affliateProxy;
    }

    @NotNull
    /* renamed from: u3 */
    public final InterfaceC53449i1<Object> m262193u3() {
        return this.refreshPage;
    }

    @NotNull
    /* renamed from: v3 */
    public final InterfaceC5597e0<CreateCollectionForm> m262194v3() {
        return this.showCreateCollection;
    }

    /* renamed from: w3 */
    public final void m262195w3() {
        this.showCreateCollection.setValue(null);
    }

    @NotNull
    /* renamed from: x3 */
    public final InterfaceC53449i1<Boolean> m262196x3() {
        return this.isLoading;
    }

    /* renamed from: y3 */
    public final void m262197y3(CreateCollectionForm createCollectionForm) {
        this.showCreateCollection.setValue(createCollectionForm);
    }

    /* renamed from: z3 */
    public final void m262198z3(AffiliatesToast toast) {
        this.affiliateToast.setValue(toast);
    }

    public C83043a(@NotNull ContextInput context, @NotNull AffiliatesClientContextInput clientContext, @NotNull InterfaceC5597e0<CreateCollectionForm> showCreateCollection, @NotNull InterfaceC5597e0<AffiliatesToast> affiliateToast, @NotNull C24987b affliateProxy) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(clientContext, "clientContext");
        Intrinsics.checkNotNullParameter(showCreateCollection, "showCreateCollection");
        Intrinsics.checkNotNullParameter(affiliateToast, "affiliateToast");
        Intrinsics.checkNotNullParameter(affliateProxy, "affliateProxy");
        this.context = context;
        this.clientContext = clientContext;
        this.showCreateCollection = showCreateCollection;
        this.affiliateToast = affiliateToast;
        this.affliateProxy = affliateProxy;
        this.affiliateCollectionFailureResponse = C53513x2.m167685f(null, null, 2, null);
        this.affiliateCollectionEmptyResponse = C53513x2.m167685f(null, null, 2, null);
        this.affiliateCollectionResponse = C53513x2.m167685f(null, null, 2, null);
        this.refreshPage = C53513x2.m167685f(new Object(), null, 2, null);
        this.isLoading = C53513x2.m167685f(Boolean.TRUE, null, 2, null);
    }
}
