package rk1;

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
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md0.AffiliatesClientContextInput;
import md0.ContextInput;
import ok1.C57833a;
import org.jetbrains.annotations.NotNull;
import p317ic.AffiliateCollectionsDetailQuery;
import p378kc.AffiliatesCollectionDetailsFailureResponse;
import p378kc.AffiliatesCollectionDetailsSuccessResponse;
import p378kc.AffiliatesCollectionItemForm;
import p378kc.AffiliatesDialog;
import p378kc.AffiliatesMenu;
import p378kc.AffiliatesShowCollectionListForSaveAction;
import p378kc.AffiliatesToast;
import p378kc.CreateCollectionForm;
import uz2.AbstractC76863d;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: CollectionDetailViewModel.kt */
@Metadata(m122959d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\b\u0017\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\f¢\u0006\u0004\b\u0011\u0010\u0010J\u0015\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\f¢\u0006\u0004\b\u0016\u0010\u0010J\r\u0010\u0017\u001a\u00020\f¢\u0006\u0004\b\u0017\u0010\u0010J\r\u0010\u0018\u001a\u00020\f¢\u0006\u0004\b\u0018\u0010\u0010J\u0017\u0010\u001b\u001a\u00020\f2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\f¢\u0006\u0004\b\u001d\u0010\u0010J\u0017\u0010 \u001a\u00020\f2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e¢\u0006\u0004\b \u0010!J\r\u0010\"\u001a\u00020\f¢\u0006\u0004\b\"\u0010\u0010J\u0015\u0010%\u001a\u00020\f2\u0006\u0010$\u001a\u00020#¢\u0006\u0004\b%\u0010&J\r\u0010'\u001a\u00020\f¢\u0006\u0004\b'\u0010\u0010J\r\u0010(\u001a\u00020\f¢\u0006\u0004\b(\u0010\u0010J\u0017\u0010+\u001a\u00020\f2\b\u0010*\u001a\u0004\u0018\u00010)¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\fH\u0016¢\u0006\u0004\b-\u0010\u0010J\u0017\u00100\u001a\u00020\f2\b\u0010/\u001a\u0004\u0018\u00010.¢\u0006\u0004\b0\u00101R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=R\"\u0010E\u001a\u00020>8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR(\u0010M\u001a\b\u0012\u0004\u0012\u00020\f0F8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bG\u0010H\u001a\u0004\bI\u0010J\"\u0004\bK\u0010LR\"\u0010S\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0N8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010RR\"\u0010V\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010#0N8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bT\u0010P\u001a\u0004\bU\u0010RR*\u0010\\\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010W0N8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bX\u0010P\u001a\u0004\bY\u0010R\"\u0004\bZ\u0010[R*\u0010*\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010)0N8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b]\u0010P\u001a\u0004\b^\u0010R\"\u0004\b_\u0010[R\"\u0010b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120N8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b`\u0010P\u001a\u0004\ba\u0010RR \u0010f\u001a\b\u0012\u0004\u0012\u00020c0N8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bd\u0010P\u001a\u0004\be\u0010RR \u0010i\u001a\b\u0012\u0004\u0012\u00020c0N8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bg\u0010P\u001a\u0004\bh\u0010RR\"\u0010l\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190N8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bj\u0010P\u001a\u0004\bk\u0010RR\"\u0010o\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001e0N8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bm\u0010P\u001a\u0004\bn\u0010RR\"\u0010r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010.0N8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bp\u0010P\u001a\u0004\bq\u0010RR\"\u0010v\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010s0N8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bt\u0010P\u001a\u0004\bu\u0010RR(\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020x0w8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\by\u0010z\u001a\u0004\b{\u0010|\"\u0004\b}\u0010~¨\u0006\u007f"}, m122960d2 = {"Lrk1/a;", "Landroidx/lifecycle/d1;", "Lmd0/u40;", "context", "Lmd0/s7;", "clientContext", "Lek1/b;", "affliateProxy", "<init>", "(Lmd0/u40;Lmd0/s7;Lek1/b;)V", "Lkc/oi;", "menu", "", "Q3", "(Lkc/oi;)V", "H3", "()V", "refreshPage", "Lkc/ra;", "affliateDialog", "P3", "(Lkc/ra;)V", "G3", "U3", "K3", "Lkc/dn;", "affiliatesShowCollectionListForSaveAction", "O3", "(Lkc/dn;)V", "F3", "Lkc/ox;", "createCollectionForm", "R3", "(Lkc/ox;)V", "I3", "Lkc/a6;", "editCollectionItemForm", "S3", "(Lkc/a6;)V", "o3", "J3", "Lkc/t4;", "affiliatesCollectionDetailsFailureResponse", "T3", "(Lkc/t4;)V", "p3", "Lkc/zs;", "toast", "V3", "(Lkc/zs;)V", "d", "Lmd0/u40;", "getContext", "()Lmd0/u40;", "e", "Lmd0/s7;", "v3", "()Lmd0/s7;", PhoneLaunchActivity.TAG, "Lek1/b;", "t3", "()Lek1/b;", "", "g", "Ljava/lang/String;", "w3", "()Ljava/lang/String;", "M3", "(Ljava/lang/String;)V", "collectionId", "Lkotlin/Function0;", "h", "Lkotlin/jvm/functions/Function0;", "x3", "()Lkotlin/jvm/functions/Function0;", "N3", "(Lkotlin/jvm/functions/Function0;)V", "onDismiss", "Law3/e0;", "i", "Law3/e0;", "C3", "()Law3/e0;", "_affiliateMenu", "j", "E3", "_editCollectionItemForm", "Lkc/x4;", "k", "s3", "setAffiliatesCollectionDetailsSuccessResponse", "(Law3/e0;)V", "affiliatesCollectionDetailsSuccessResponse", "l", "r3", "setAffiliatesCollectionDetailsFailureResponse", "m", "D3", "_affliateDialog", "", "n", "B3", "showPreview", "o", "L3", "isLoading", "p", "z3", "showAddToCollections", "q", "A3", "showCreateCollection", "r", "q3", "affiliateToast", "Lkc/x4$i;", "s", "u3", "clickedItem", "Ln0/i1;", "", "t", "Ln0/i1;", "y3", "()Ln0/i1;", "setRefreshPage$affiliate_productionRelease", "(Ln0/i1;)V", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: rk1.a */
/* loaded from: classes18.dex */
public class C65650a extends AbstractC4086d1 {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final ContextInput context;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final AffiliatesClientContextInput clientContext;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final C24987b affliateProxy;

    /* renamed from: g, reason: from kotlin metadata */
    public String collectionId;

    /* renamed from: h, reason: from kotlin metadata */
    public Function0<Unit> onDismiss;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<AffiliatesMenu> _affiliateMenu;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<AffiliatesCollectionItemForm> _editCollectionItemForm;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public InterfaceC5597e0<AffiliatesCollectionDetailsSuccessResponse> affiliatesCollectionDetailsSuccessResponse;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public InterfaceC5597e0<AffiliatesCollectionDetailsFailureResponse> affiliatesCollectionDetailsFailureResponse;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<AffiliatesDialog> _affliateDialog;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<Boolean> showPreview;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<Boolean> isLoading;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<AffiliatesShowCollectionListForSaveAction> showAddToCollections;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<CreateCollectionForm> showCreateCollection;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<AffiliatesToast> affiliateToast;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<AffiliatesCollectionDetailsSuccessResponse.Item> clickedItem;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public InterfaceC53449i1<Object> refreshPage;

    /* compiled from: CollectionDetailViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.affiliate.managecollection.viewmodel.CollectionDetailViewModel$fetchCollectionData$1", m123675f = "CollectionDetailViewModel.kt", m123676l = {118}, m123677m = "invokeSuspend")
    /* renamed from: rk1.a$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f262941d;

        /* compiled from: CollectionDetailViewModel.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: rk1.a$a$a, reason: collision with other inner class name */
        public static final class C90099a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ C65650a f262943d;

            public C90099a(C65650a c65650a) {
                this.f262943d = c65650a;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(AbstractC76863d<AffiliateCollectionsDetailQuery.Data> abstractC76863d, Continuation<? super Unit> continuation) {
                if (abstractC76863d instanceof AbstractC76863d.Loading) {
                    this.f262943d.m205285L3().setValue(Boxing.m123669a(true));
                } else if (abstractC76863d instanceof AbstractC76863d.Error) {
                    this.f262943d.m205285L3().setValue(Boxing.m123669a(false));
                    this.f262943d.m205293T3(new AffiliatesCollectionDetailsFailureResponse(new AffiliatesCollectionDetailsFailureResponse.ErrorView("ErrorView", C57833a.m180926c()), C41063f.m123527n()));
                } else {
                    if (!(abstractC76863d instanceof AbstractC76863d.Success)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    this.f262943d.m205285L3().setValue(Boxing.m123669a(false));
                    AbstractC76863d.Success success = (AbstractC76863d.Success) abstractC76863d;
                    AffiliatesCollectionDetailsSuccessResponse c39986x4M101186b = ((AffiliateCollectionsDetailQuery.Data) success.mo240752a()).getAffiliatesCreatorTooling().getCollectionDetails().getAffiliatesCollectionDetailsSuccessResponse();
                    if (c39986x4M101186b != null) {
                        this.f262943d.m205300s3().setValue(c39986x4M101186b);
                    }
                    AffiliatesCollectionDetailsFailureResponse affiliatesCollectionDetailsFailureResponseM101185a = ((AffiliateCollectionsDetailQuery.Data) success.mo240752a()).getAffiliatesCreatorTooling().getCollectionDetails().getAffiliatesCollectionDetailsFailureResponse();
                    if (affiliatesCollectionDetailsFailureResponseM101185a != null) {
                        this.f262943d.m205293T3(affiliatesCollectionDetailsFailureResponseM101185a);
                    }
                }
                return Unit.f159932a;
            }
        }

        public a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C65650a.this.new a(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f262941d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5625s0<AbstractC76863d<AffiliateCollectionsDetailQuery.Data>> interfaceC5625s0M74277d = C65650a.this.getAffliateProxy().m74277d(C65650a.this.m205304w3());
                C90099a c90099a = new C90099a(C65650a.this);
                this.f262941d = 1;
                if (interfaceC5625s0M74277d.collect(c90099a, this) == objM68194g) {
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

    public /* synthetic */ C65650a(ContextInput contextInput, AffiliatesClientContextInput affiliatesClientContextInput, C24987b c24987b, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(contextInput, affiliatesClientContextInput, (i14 & 4) != 0 ? new C24987b(contextInput, affiliatesClientContextInput) : c24987b);
    }

    @NotNull
    /* renamed from: A3 */
    public final InterfaceC5597e0<CreateCollectionForm> m205274A3() {
        return this.showCreateCollection;
    }

    @NotNull
    /* renamed from: B3 */
    public final InterfaceC5597e0<Boolean> m205275B3() {
        return this.showPreview;
    }

    @NotNull
    /* renamed from: C3 */
    public final InterfaceC5597e0<AffiliatesMenu> m205276C3() {
        return this._affiliateMenu;
    }

    @NotNull
    /* renamed from: D3 */
    public final InterfaceC5597e0<AffiliatesDialog> m205277D3() {
        return this._affliateDialog;
    }

    @NotNull
    /* renamed from: E3 */
    public final InterfaceC5597e0<AffiliatesCollectionItemForm> m205278E3() {
        return this._editCollectionItemForm;
    }

    /* renamed from: F3 */
    public final void m205279F3() {
        this.showAddToCollections.setValue(null);
    }

    /* renamed from: G3 */
    public final void m205280G3() {
        this._affliateDialog.setValue(null);
    }

    /* renamed from: H3 */
    public final void m205281H3() {
        this._affiliateMenu.setValue(null);
    }

    /* renamed from: I3 */
    public final void m205282I3() {
        this.showCreateCollection.setValue(null);
    }

    /* renamed from: J3 */
    public final void m205283J3() {
        this._editCollectionItemForm.setValue(null);
    }

    /* renamed from: K3 */
    public final void m205284K3() {
        this.showPreview.setValue(Boolean.FALSE);
    }

    @NotNull
    /* renamed from: L3 */
    public final InterfaceC5597e0<Boolean> m205285L3() {
        return this.isLoading;
    }

    /* renamed from: M3 */
    public final void m205286M3(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.collectionId = str;
    }

    /* renamed from: N3 */
    public final void m205287N3(@NotNull Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "<set-?>");
        this.onDismiss = function0;
    }

    /* renamed from: O3 */
    public final void m205288O3(AffiliatesShowCollectionListForSaveAction affiliatesShowCollectionListForSaveAction) {
        this.showAddToCollections.setValue(affiliatesShowCollectionListForSaveAction);
    }

    /* renamed from: P3 */
    public final void m205289P3(@NotNull AffiliatesDialog affliateDialog) {
        Intrinsics.checkNotNullParameter(affliateDialog, "affliateDialog");
        this._affliateDialog.setValue(affliateDialog);
    }

    /* renamed from: Q3 */
    public final void m205290Q3(AffiliatesMenu menu) {
        this._affiliateMenu.setValue(menu);
    }

    /* renamed from: R3 */
    public final void m205291R3(CreateCollectionForm createCollectionForm) {
        this.showCreateCollection.setValue(createCollectionForm);
    }

    /* renamed from: S3 */
    public final void m205292S3(@NotNull AffiliatesCollectionItemForm editCollectionItemForm) {
        Intrinsics.checkNotNullParameter(editCollectionItemForm, "editCollectionItemForm");
        this._editCollectionItemForm.setValue(editCollectionItemForm);
    }

    /* renamed from: T3 */
    public final void m205293T3(AffiliatesCollectionDetailsFailureResponse affiliatesCollectionDetailsFailureResponse) {
        this.affiliatesCollectionDetailsFailureResponse.setValue(affiliatesCollectionDetailsFailureResponse);
    }

    /* renamed from: U3 */
    public final void m205294U3() {
        this.showPreview.setValue(Boolean.TRUE);
    }

    /* renamed from: V3 */
    public final void m205295V3(AffiliatesToast toast) {
        this.affiliateToast.setValue(toast);
    }

    /* renamed from: o3 */
    public final void m205296o3() {
        m205305x3().invoke();
    }

    /* renamed from: p3 */
    public void m205297p3() {
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new a(null), 3, null);
    }

    @NotNull
    /* renamed from: q3 */
    public final InterfaceC5597e0<AffiliatesToast> m205298q3() {
        return this.affiliateToast;
    }

    @NotNull
    /* renamed from: r3 */
    public final InterfaceC5597e0<AffiliatesCollectionDetailsFailureResponse> m205299r3() {
        return this.affiliatesCollectionDetailsFailureResponse;
    }

    public final void refreshPage() {
        this.refreshPage.setValue(new Object());
    }

    @NotNull
    /* renamed from: s3 */
    public final InterfaceC5597e0<AffiliatesCollectionDetailsSuccessResponse> m205300s3() {
        return this.affiliatesCollectionDetailsSuccessResponse;
    }

    @NotNull
    /* renamed from: t3, reason: from getter */
    public final C24987b getAffliateProxy() {
        return this.affliateProxy;
    }

    @NotNull
    /* renamed from: u3 */
    public final InterfaceC5597e0<AffiliatesCollectionDetailsSuccessResponse.Item> m205302u3() {
        return this.clickedItem;
    }

    @NotNull
    /* renamed from: v3, reason: from getter */
    public final AffiliatesClientContextInput getClientContext() {
        return this.clientContext;
    }

    @NotNull
    /* renamed from: w3 */
    public final String m205304w3() {
        String str = this.collectionId;
        if (str != null) {
            return str;
        }
        Intrinsics.m123828w("collectionId");
        return null;
    }

    @NotNull
    /* renamed from: x3 */
    public final Function0<Unit> m205305x3() {
        Function0<Unit> function0 = this.onDismiss;
        if (function0 != null) {
            return function0;
        }
        Intrinsics.m123828w("onDismiss");
        return null;
    }

    @NotNull
    /* renamed from: y3 */
    public final InterfaceC53449i1<Object> m205306y3() {
        return this.refreshPage;
    }

    @NotNull
    /* renamed from: z3 */
    public final InterfaceC5597e0<AffiliatesShowCollectionListForSaveAction> m205307z3() {
        return this.showAddToCollections;
    }

    public C65650a(@NotNull ContextInput context, @NotNull AffiliatesClientContextInput clientContext, @NotNull C24987b affliateProxy) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(clientContext, "clientContext");
        Intrinsics.checkNotNullParameter(affliateProxy, "affliateProxy");
        this.context = context;
        this.clientContext = clientContext;
        this.affliateProxy = affliateProxy;
        this._affiliateMenu = C5629u0.m25784a(null);
        this._editCollectionItemForm = C5629u0.m25784a(null);
        this.affiliatesCollectionDetailsSuccessResponse = C5629u0.m25784a(null);
        this.affiliatesCollectionDetailsFailureResponse = C5629u0.m25784a(null);
        this._affliateDialog = C5629u0.m25784a(null);
        Boolean bool = Boolean.FALSE;
        this.showPreview = C5629u0.m25784a(bool);
        this.isLoading = C5629u0.m25784a(bool);
        this.showAddToCollections = C5629u0.m25784a(null);
        this.showCreateCollection = C5629u0.m25784a(null);
        this.affiliateToast = C5629u0.m25784a(null);
        this.clickedItem = C5629u0.m25784a(null);
        this.refreshPage = C53513x2.m167685f(new Object(), null, 2, null);
    }
}
