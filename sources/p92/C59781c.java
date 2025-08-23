package p92;

import a03.C0083j;
import androidx.view.AbstractC4086d1;
import androidx.view.C4089e1;
import aw3.C5608k;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import du3.C23268a;
import gu.InsurtechUpdateProductSelectionMutation;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import l92.EnumC43320k;
import m92.InsurtechShoppingResponseModel;
import ma.AbstractC46506w0;
import md0.InsurtechUpdateProductSelectionRequestInput;
import md0.jt1;
import org.jetbrains.annotations.NotNull;
import p390ku.InsurtechActionFragment;
import p390ku.InsurtechUpdateOfferAction;
import p390ku.InsurtechUpdateProductSelectionAction;
import p92.C59781c;
import uz2.AbstractC76863d;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: InsurtechUpdateProductSelectionViewModel.kt */
@Metadata(m122959d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\u000b¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0011\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u0011\u0010\u000eJ\r\u0010\u0012\u001a\u00020\u000b¢\u0006\u0004\b\u0012\u0010\u0010J\u0015\u0010\u0013\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u0013\u0010\u000eJ\r\u0010\u0014\u001a\u00020\u000b¢\u0006\u0004\b\u0014\u0010\u0010J\u0015\u0010\u0015\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u0015\u0010\u000eJ\r\u0010\u0016\u001a\u00020\u000b¢\u0006\u0004\b\u0016\u0010\u0010J\u0015\u0010\u0018\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u0017¢\u0006\u0004\b\u0018\u0010\u0019J\u001d\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020 2\u0006\u0010\u001b\u001a\u00020\u001aH\u0007¢\u0006\u0004\b!\u0010\"R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u0016\u0010)\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0016\u0010+\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010(R\u0016\u0010-\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010(R\u0016\u00100\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u00102\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u0010(R\u001d\u00109\u001a\b\u0012\u0004\u0012\u000204038\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108R$\u0010A\u001a\u0004\u0018\u00010:8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R$\u0010E\u001a\u0004\u0018\u00010:8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bB\u0010<\u001a\u0004\bC\u0010>\"\u0004\bD\u0010@R\u001f\u0010H\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010:038\u0006¢\u0006\f\n\u0004\bF\u00106\u001a\u0004\bG\u00108R\u001f\u0010N\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010:0I8\u0006¢\u0006\f\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010MR\u001c\u0010P\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u0006038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u00106R\u001f\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060I8\u0006¢\u0006\f\n\u0004\bQ\u0010K\u001a\u0004\bR\u0010MR\"\u0010V\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bS\u0010(\u001a\u0004\bT\u0010\u0010\"\u0004\bU\u0010\u000eR\u001d\u0010Z\u001a\b\u0012\u0004\u0012\u00020W038\u0006¢\u0006\f\n\u0004\bX\u00106\u001a\u0004\bY\u00108R\u001d\u0010]\u001a\b\u0012\u0004\u0012\u00020W0I8\u0006¢\u0006\f\n\u0004\b[\u0010K\u001a\u0004\b\\\u0010MR\u001d\u0010`\u001a\b\u0012\u0004\u0012\u0002040I8\u0006¢\u0006\f\n\u0004\b^\u0010K\u001a\u0004\b_\u0010M¨\u0006a"}, m122960d2 = {"Lp92/c;", "Landroidx/lifecycle/d1;", "La03/j;", "sharedUIMutationsViewModel", "<init>", "(La03/j;)V", "Lku/kb;", "insurtechUpdateActionFragment", "", "H3", "(Lku/kb;)V", "", "value", "I3", "(Z)V", "w3", "()Z", "F3", "p3", "J3", "x3", "K3", "A3", "", "L3", "(I)V", "Lku/nb;", "insurtechUpdateProductSelectionAction", "", "insuranceContinuationToken", "D3", "(Lku/nb;Ljava/lang/String;)V", "Lmd0/rw1;", "s3", "(Lku/nb;)Lmd0/rw1;", "d", "La03/j;", "B3", "()La03/j;", "e", "Z", "_isPriceSummaryEnabled", PhoneLaunchActivity.TAG, "_addProtection", "g", "_residencyClick", "h", "I", "_isSelectedIndexForCompactResidency", "i", "_removeAddProtection", "Law3/e0;", "Lm92/e0;", "j", "Law3/e0;", "v3", "()Law3/e0;", "insurtechUpdateProductResponseStatusData", "Lku/p;", "k", "Lku/p;", "o3", "()Lku/p;", "E3", "(Lku/p;)V", "actionData", "l", "getInsurtechAction", "setInsurtechAction", "insurtechAction", "m", "q3", "insurtechActionData", "Law3/s0;", "n", "Law3/s0;", "r3", "()Law3/s0;", "insurtechActionFragment", "o", "_insurtechUpdateActionData", "p", "t3", "q", "C3", "G3", "isExpand", "Ll92/k;", "r", "z3", "removeButtonClick", "s", "y3", "removeButton", "t", "u3", "insurtechUpdateProductResponseStatus", "insurtech_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: p92.c */
/* loaded from: classes19.dex */
public final class C59781c extends AbstractC4086d1 {

    /* renamed from: d, reason: from kotlin metadata */
    public final C0083j sharedUIMutationsViewModel;

    /* renamed from: e, reason: from kotlin metadata */
    public boolean _isPriceSummaryEnabled;

    /* renamed from: f, reason: from kotlin metadata */
    public boolean _addProtection;

    /* renamed from: g, reason: from kotlin metadata */
    public boolean _residencyClick;

    /* renamed from: h, reason: from kotlin metadata */
    public int _isSelectedIndexForCompactResidency;

    /* renamed from: i, reason: from kotlin metadata */
    public boolean _removeAddProtection;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<InsurtechShoppingResponseModel> insurtechUpdateProductResponseStatusData;

    /* renamed from: k, reason: from kotlin metadata */
    public InsurtechActionFragment actionData;

    /* renamed from: l, reason: from kotlin metadata */
    public InsurtechActionFragment insurtechAction;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<InsurtechActionFragment> insurtechActionData;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<InsurtechActionFragment> insurtechActionFragment;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<InsurtechUpdateOfferAction> _insurtechUpdateActionData;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<InsurtechUpdateOfferAction> insurtechUpdateActionFragment;

    /* renamed from: q, reason: from kotlin metadata */
    public boolean isExpand;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<EnumC43320k> removeButtonClick;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<EnumC43320k> removeButton;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<InsurtechShoppingResponseModel> insurtechUpdateProductResponseStatus;

    /* compiled from: InsurtechUpdateProductSelectionViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.insurtech.insurtechdialog.viewmodel.InsurtechUpdateProductSelectionViewModel$performInsuranceUpdateMutation$1", m123675f = "InsurtechUpdateProductSelectionViewModel.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: p92.c$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f237508d;

        /* renamed from: f */
        public final /* synthetic */ InsurtechUpdateProductSelectionAction f237510f;

        /* renamed from: g */
        public final /* synthetic */ String f237511g;

        /* renamed from: h */
        public final /* synthetic */ Ref.ObjectRef<InsurtechShoppingResponseModel> f237512h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InsurtechUpdateProductSelectionAction insurtechUpdateProductSelectionAction, String str, Ref.ObjectRef<InsurtechShoppingResponseModel> objectRef, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f237510f = insurtechUpdateProductSelectionAction;
            this.f237511g = str;
            this.f237512h = objectRef;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [T, m92.e0] */
        /* JADX WARN: Type inference failed for: r0v2, types: [T, m92.e0] */
        /* JADX WARN: Type inference failed for: r1v2, types: [T, m92.e0] */
        /* renamed from: n */
        public static final Unit m186910n(InsurtechUpdateProductSelectionAction insurtechUpdateProductSelectionAction, C59781c c59781c, Ref.ObjectRef objectRef, AbstractC76863d abstractC76863d) {
            if (abstractC76863d instanceof AbstractC76863d.Success) {
                objectRef.f160328d = new InsurtechShoppingResponseModel(jt1.f193914h, insurtechUpdateProductSelectionAction.getResponseId(), ((InsurtechUpdateProductSelectionMutation.Data) ((AbstractC76863d.Success) abstractC76863d).mo240752a()).getInsurtechUpdateProductSelection().getInsurtechUpdateProductSelectionResponse().getInsuranceContinuationToken(), null, null);
                c59781c.m186904v3().mo25601h(objectRef.f160328d);
            } else if (abstractC76863d instanceof AbstractC76863d.Error) {
                objectRef.f160328d = new InsurtechShoppingResponseModel(jt1.f193913g, "", "", null, null);
                c59781c.m186904v3().mo25601h(objectRef.f160328d);
            } else {
                if (!(abstractC76863d instanceof AbstractC76863d.Loading)) {
                    throw new NoWhenBranchMatchedException();
                }
                objectRef.f160328d = new InsurtechShoppingResponseModel(jt1.INSTANCE.m152334b("LOADING"), "", "", null, null);
                c59781c.m186904v3().mo25601h(objectRef.f160328d);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C59781c.this.new a(this.f237510f, this.f237511g, this.f237512h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f237508d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InsurtechUpdateProductSelectionRequestInput insurtechUpdateProductSelectionRequestInputM186901s3 = C59781c.this.m186901s3(this.f237510f);
            final C59781c c59781c = C59781c.this;
            String str = this.f237511g;
            final InsurtechUpdateProductSelectionAction insurtechUpdateProductSelectionAction = this.f237510f;
            final Ref.ObjectRef<InsurtechShoppingResponseModel> objectRef = this.f237512h;
            C0083j sharedUIMutationsViewModel = c59781c.getSharedUIMutationsViewModel();
            if (sharedUIMutationsViewModel != null) {
                C0083j.m233s3(sharedUIMutationsViewModel, new InsurtechUpdateProductSelectionMutation(AbstractC46506w0.INSTANCE.m146519c(str), insurtechUpdateProductSelectionRequestInputM186901s3), null, new Function1() { // from class: p92.b
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return C59781c.a.m186910n(insurtechUpdateProductSelectionAction, c59781c, objectRef, (AbstractC76863d) obj2);
                    }
                }, 2, null);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C59781c() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* renamed from: A3, reason: from getter */
    public final boolean get_residencyClick() {
        return this._residencyClick;
    }

    /* renamed from: B3, reason: from getter */
    public final C0083j getSharedUIMutationsViewModel() {
        return this.sharedUIMutationsViewModel;
    }

    /* renamed from: C3, reason: from getter */
    public final boolean getIsExpand() {
        return this.isExpand;
    }

    /* renamed from: D3 */
    public final void m186888D3(@NotNull InsurtechUpdateProductSelectionAction insurtechUpdateProductSelectionAction, @NotNull String insuranceContinuationToken) {
        Intrinsics.checkNotNullParameter(insurtechUpdateProductSelectionAction, "insurtechUpdateProductSelectionAction");
        Intrinsics.checkNotNullParameter(insuranceContinuationToken, "insuranceContinuationToken");
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new a(insurtechUpdateProductSelectionAction, insuranceContinuationToken, new Ref.ObjectRef(), null), 3, null);
    }

    /* renamed from: E3 */
    public final void m186889E3(InsurtechActionFragment insurtechActionFragment) {
        this.actionData = insurtechActionFragment;
    }

    /* renamed from: F3 */
    public final void m186890F3(boolean value) {
        this._addProtection = value;
    }

    /* renamed from: G3 */
    public final void m186891G3(boolean z14) {
        this.isExpand = z14;
    }

    /* renamed from: H3 */
    public final void m186892H3(InsurtechUpdateOfferAction insurtechUpdateActionFragment) {
        this._insurtechUpdateActionData.mo25601h(insurtechUpdateActionFragment);
    }

    /* renamed from: I3 */
    public final void m186893I3(boolean value) {
        this._isPriceSummaryEnabled = value;
    }

    /* renamed from: J3 */
    public final void m186894J3(boolean value) {
        this._removeAddProtection = value;
    }

    /* renamed from: K3 */
    public final void m186895K3(boolean value) {
        this._residencyClick = value;
    }

    /* renamed from: L3 */
    public final void m186896L3(int value) {
        this._isSelectedIndexForCompactResidency = value;
    }

    /* renamed from: o3, reason: from getter */
    public final InsurtechActionFragment getActionData() {
        return this.actionData;
    }

    /* renamed from: p3, reason: from getter */
    public final boolean get_addProtection() {
        return this._addProtection;
    }

    @NotNull
    /* renamed from: q3 */
    public final InterfaceC5597e0<InsurtechActionFragment> m186899q3() {
        return this.insurtechActionData;
    }

    @NotNull
    /* renamed from: r3 */
    public final InterfaceC5625s0<InsurtechActionFragment> m186900r3() {
        return this.insurtechActionFragment;
    }

    @NotNull
    /* renamed from: s3 */
    public final InsurtechUpdateProductSelectionRequestInput m186901s3(@NotNull InsurtechUpdateProductSelectionAction insurtechUpdateProductSelectionAction) {
        Intrinsics.checkNotNullParameter(insurtechUpdateProductSelectionAction, "insurtechUpdateProductSelectionAction");
        return new InsurtechUpdateProductSelectionRequestInput(insurtechUpdateProductSelectionAction.getOperationType(), insurtechUpdateProductSelectionAction.getProductId(), null, insurtechUpdateProductSelectionAction.getResponseId(), 4, null);
    }

    @NotNull
    /* renamed from: t3 */
    public final InterfaceC5625s0<InsurtechUpdateOfferAction> m186902t3() {
        return this.insurtechUpdateActionFragment;
    }

    @NotNull
    /* renamed from: u3 */
    public final InterfaceC5625s0<InsurtechShoppingResponseModel> m186903u3() {
        return this.insurtechUpdateProductResponseStatus;
    }

    @NotNull
    /* renamed from: v3 */
    public final InterfaceC5597e0<InsurtechShoppingResponseModel> m186904v3() {
        return this.insurtechUpdateProductResponseStatusData;
    }

    /* renamed from: w3, reason: from getter */
    public final boolean get_isPriceSummaryEnabled() {
        return this._isPriceSummaryEnabled;
    }

    /* renamed from: x3, reason: from getter */
    public final boolean get_removeAddProtection() {
        return this._removeAddProtection;
    }

    @NotNull
    /* renamed from: y3 */
    public final InterfaceC5625s0<EnumC43320k> m186907y3() {
        return this.removeButton;
    }

    @NotNull
    /* renamed from: z3 */
    public final InterfaceC5597e0<EnumC43320k> m186908z3() {
        return this.removeButtonClick;
    }

    public /* synthetic */ C59781c(C0083j c0083j, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : c0083j);
    }

    public C59781c(C0083j c0083j) {
        this.sharedUIMutationsViewModel = c0083j;
        this._isPriceSummaryEnabled = true;
        this._isSelectedIndexForCompactResidency = -1;
        InterfaceC5597e0<InsurtechShoppingResponseModel> interfaceC5597e0M25784a = C5629u0.m25784a(new InsurtechShoppingResponseModel(jt1.f193915i, "", "", null, null));
        this.insurtechUpdateProductResponseStatusData = interfaceC5597e0M25784a;
        InterfaceC5597e0<InsurtechActionFragment> interfaceC5597e0M25784a2 = C5629u0.m25784a(this.insurtechAction);
        this.insurtechActionData = interfaceC5597e0M25784a2;
        this.insurtechActionFragment = C5608k.m25678b(interfaceC5597e0M25784a2);
        InterfaceC5597e0<InsurtechUpdateOfferAction> interfaceC5597e0M25784a3 = C5629u0.m25784a(null);
        this._insurtechUpdateActionData = interfaceC5597e0M25784a3;
        this.insurtechUpdateActionFragment = C5608k.m25678b(interfaceC5597e0M25784a3);
        InterfaceC5597e0<EnumC43320k> interfaceC5597e0M25784a4 = C5629u0.m25784a(EnumC43320k.f173200f);
        this.removeButtonClick = interfaceC5597e0M25784a4;
        this.removeButton = C5608k.m25678b(interfaceC5597e0M25784a4);
        this.insurtechUpdateProductResponseStatus = C5608k.m25678b(interfaceC5597e0M25784a);
    }
}
