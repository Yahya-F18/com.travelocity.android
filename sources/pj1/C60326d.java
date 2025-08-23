package pj1;

import androidx.view.AbstractC4086d1;
import aw3.C5608k;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5625s0;
import ck1.AffiliatesAddRemoveInputData;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import ek1.C24987b;
import io.ably.lib.transport.Defaults;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.AffiliatesClientContextInput;
import md0.AffiliatesCreateCollectionRequestInput;
import md0.AffiliatesPropertyContextInput;
import md0.ContextInput;
import ok1.C57833a;
import org.jetbrains.annotations.NotNull;
import p176dc.CreateAffiliatesCollectionMutation;
import p237fc.AffiliateCreateCollectionFailureResponse;
import p237fc.AffiliateCreatorCollectionSuccessResponse;
import p237fc.AffiliatesCreateCollectionSuccessButSaveItemFailureResponse;
import p317ic.AddOrRemoveAffiliatesCollectionItemMutation;
import p317ic.InitiateAddOrRemoveCollectionItemValidationMutation;
import p378kc.AffiliatesAddOrRemoveCollectionItemFailureResponse;
import p378kc.AffiliatesAddOrRemoveCollectionItemSuccessResponse;
import p378kc.AffiliatesButtonAction;
import p378kc.AffiliatesFormError;
import p378kc.AffiliatesToast;
import p378kc.AffiliatesValidateTextFieldsFailureResponse;
import p378kc.CreateCollectionForm;
import tz2.InterfaceC74590v;
import uk1.C75878a;
import uz2.AbstractC76863d;
import zj1.AbstractC87885a;

/* compiled from: AddToCollectionViewModel.kt */
@Metadata(m122959d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b$\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B1\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0013\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\b\u0013\u0010\u0012J\u0019\u0010\u0014\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\b\u0014\u0010\u0012J\u0019\u0010\u0015\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\b\u0015\u0010\u0012J\u000f\u0010\u0016\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0018\u0010\u0017J\r\u0010\u0019\u001a\u00020\u0010¢\u0006\u0004\b\u0019\u0010\u0017J\r\u0010\u001a\u001a\u00020\u0010¢\u0006\u0004\b\u001a\u0010\u0017J\u0017\u0010\u001d\u001a\u00020\u00102\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ!\u0010!\u001a\u00020\u00102\u0006\u0010 \u001a\u00020\u001f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b!\u0010\"R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106R\u001a\u0010;\u001a\b\u0012\u0004\u0012\u000208078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\u001d\u0010A\u001a\b\u0012\u0004\u0012\u0002080<8\u0006¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@R\u001a\u0010D\u001a\b\u0012\u0004\u0012\u00020B078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010:R\u001d\u0010G\u001a\b\u0012\u0004\u0012\u00020B0<8\u0006¢\u0006\f\n\u0004\bE\u0010>\u001a\u0004\bF\u0010@R\u0017\u0010M\u001a\u00020H8\u0006¢\u0006\f\n\u0004\bI\u0010J\u001a\u0004\bK\u0010LR\u001c\u0010P\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010N078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010:R\u001f\u0010S\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010N0<8\u0006¢\u0006\f\n\u0004\bQ\u0010>\u001a\u0004\bR\u0010@R\u001c\u0010U\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010N078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010:R\u001f\u0010X\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010N0<8\u0006¢\u0006\f\n\u0004\bV\u0010>\u001a\u0004\bW\u0010@R\u001c\u0010Z\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010N078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bY\u0010:R\u001f\u0010]\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010N0<8\u0006¢\u0006\f\n\u0004\b[\u0010>\u001a\u0004\b\\\u0010@R\u001a\u0010_\u001a\b\u0012\u0004\u0012\u000208078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b^\u0010:R\u001d\u0010b\u001a\b\u0012\u0004\u0012\u0002080<8\u0006¢\u0006\f\n\u0004\b`\u0010>\u001a\u0004\ba\u0010@R\u001a\u0010d\u001a\b\u0012\u0004\u0012\u000208078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bc\u0010:R\u001d\u0010g\u001a\b\u0012\u0004\u0012\u0002080<8\u0006¢\u0006\f\n\u0004\be\u0010>\u001a\u0004\bf\u0010@R\u001a\u0010i\u001a\b\u0012\u0004\u0012\u000208078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bh\u0010:R\u001d\u0010l\u001a\b\u0012\u0004\u0012\u0002080<8\u0006¢\u0006\f\n\u0004\bj\u0010>\u001a\u0004\bk\u0010@R\u001c\u0010n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001b078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bm\u0010:R\u001f\u0010q\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001b0<8\u0006¢\u0006\f\n\u0004\bo\u0010>\u001a\u0004\bp\u0010@¨\u0006r"}, m122960d2 = {"Lpj1/d;", "Landroidx/lifecycle/d1;", "", "Lmd0/u40;", "context", "Lmd0/s7;", "affiliatesContext", "Lmd0/ze;", "propertyContextInput", "", "collectionId", "Ltz2/v;", "tracker", "<init>", "(Lmd0/u40;Lmd0/s7;Lmd0/ze;Ljava/lang/String;Ltz2/v;)V", "data", "", "B3", "(Ljava/lang/Object;)V", "E3", "G3", "I3", "D3", "()V", "K3", "J3", "L3", "Lkc/zs;", "toast", "M3", "(Lkc/zs;)V", "Lkc/d3;", "action", "A3", "(Lkc/d3;Ljava/lang/Object;)V", "d", "Lmd0/u40;", "getContext", "()Lmd0/u40;", "e", "Lmd0/s7;", "getAffiliatesContext", "()Lmd0/s7;", PhoneLaunchActivity.TAG, "Lmd0/ze;", "getPropertyContextInput", "()Lmd0/ze;", "g", "Ljava/lang/String;", "getCollectionId", "()Ljava/lang/String;", "h", "Ltz2/v;", "getTracker", "()Ltz2/v;", "Law3/e0;", "", "i", "Law3/e0;", "mutableShowBottomSheet", "Law3/s0;", "j", "Law3/s0;", "y3", "()Law3/s0;", "showBottomSheet", "Lzj1/a;", "k", "mutableAffiliateScreen", "l", "t3", "affiliateViews", "Lek1/b;", "m", "Lek1/b;", "getAffliateProxy", "()Lek1/b;", "affliateProxy", "Lkc/bd;", "n", "mutableCollectionFormMutationError", "o", "u3", "collectionFormMutationError", "p", "mutableAddOrRemoveItemMutationError", "q", "r3", "addOrRemoveItemMutationError", "r", "mutablePropertyDescriptionItemValidationError", "s", "w3", "propertyDescriptionItemValidationError", "t", "mutableCollectionFormMutationLoading", "u", "v3", "collectionFormMutationLoading", Defaults.ABLY_VERSION_PARAM, "mutableAddOrRemoveItemMutationLoading", "w", "s3", "addOrRemoveItemMutationLoading", "x", "mutablePropertyDescriptionItemValidationLoading", "y", "x3", "propertyDescriptionItemValidationLoading", "z", "mutableToastMessage", "A", "z3", "toastMessage", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: pj1.d */
/* loaded from: classes18.dex */
public final class C60326d extends AbstractC4086d1 {

    /* renamed from: A, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<AffiliatesToast> toastMessage;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final ContextInput context;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final AffiliatesClientContextInput affiliatesContext;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final AffiliatesPropertyContextInput propertyContextInput;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final String collectionId;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC74590v tracker;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<Boolean> mutableShowBottomSheet;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<Boolean> showBottomSheet;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<AbstractC87885a> mutableAffiliateScreen;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<AbstractC87885a> affiliateViews;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final C24987b affliateProxy;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<AffiliatesFormError> mutableCollectionFormMutationError;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<AffiliatesFormError> collectionFormMutationError;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<AffiliatesFormError> mutableAddOrRemoveItemMutationError;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<AffiliatesFormError> addOrRemoveItemMutationError;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<AffiliatesFormError> mutablePropertyDescriptionItemValidationError;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<AffiliatesFormError> propertyDescriptionItemValidationError;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<Boolean> mutableCollectionFormMutationLoading;

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<Boolean> collectionFormMutationLoading;

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<Boolean> mutableAddOrRemoveItemMutationLoading;

    /* renamed from: w, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<Boolean> addOrRemoveItemMutationLoading;

    /* renamed from: x, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<Boolean> mutablePropertyDescriptionItemValidationLoading;

    /* renamed from: y, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<Boolean> propertyDescriptionItemValidationLoading;

    /* renamed from: z, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<AffiliatesToast> mutableToastMessage;

    public C60326d(@NotNull ContextInput context, @NotNull AffiliatesClientContextInput affiliatesContext, @NotNull AffiliatesPropertyContextInput propertyContextInput, @NotNull String collectionId, @NotNull InterfaceC74590v tracker) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(affiliatesContext, "affiliatesContext");
        Intrinsics.checkNotNullParameter(propertyContextInput, "propertyContextInput");
        Intrinsics.checkNotNullParameter(collectionId, "collectionId");
        Intrinsics.checkNotNullParameter(tracker, "tracker");
        this.context = context;
        this.affiliatesContext = affiliatesContext;
        this.propertyContextInput = propertyContextInput;
        this.collectionId = collectionId;
        this.tracker = tracker;
        InterfaceC5597e0<Boolean> interfaceC5597e0M25784a = C5629u0.m25784a(Boolean.TRUE);
        this.mutableShowBottomSheet = interfaceC5597e0M25784a;
        this.showBottomSheet = C5608k.m25678b(interfaceC5597e0M25784a);
        InterfaceC5597e0<AbstractC87885a> interfaceC5597e0M25784a2 = C5629u0.m25784a(AbstractC87885a.c.f363786a);
        this.mutableAffiliateScreen = interfaceC5597e0M25784a2;
        this.affiliateViews = C5608k.m25678b(interfaceC5597e0M25784a2);
        this.affliateProxy = new C24987b(context, affiliatesContext);
        InterfaceC5597e0<AffiliatesFormError> interfaceC5597e0M25784a3 = C5629u0.m25784a(null);
        this.mutableCollectionFormMutationError = interfaceC5597e0M25784a3;
        this.collectionFormMutationError = C5608k.m25678b(interfaceC5597e0M25784a3);
        InterfaceC5597e0<AffiliatesFormError> interfaceC5597e0M25784a4 = C5629u0.m25784a(null);
        this.mutableAddOrRemoveItemMutationError = interfaceC5597e0M25784a4;
        this.addOrRemoveItemMutationError = C5608k.m25678b(interfaceC5597e0M25784a4);
        InterfaceC5597e0<AffiliatesFormError> interfaceC5597e0M25784a5 = C5629u0.m25784a(null);
        this.mutablePropertyDescriptionItemValidationError = interfaceC5597e0M25784a5;
        this.propertyDescriptionItemValidationError = C5608k.m25678b(interfaceC5597e0M25784a5);
        Boolean bool = Boolean.FALSE;
        InterfaceC5597e0<Boolean> interfaceC5597e0M25784a6 = C5629u0.m25784a(bool);
        this.mutableCollectionFormMutationLoading = interfaceC5597e0M25784a6;
        this.collectionFormMutationLoading = C5608k.m25678b(interfaceC5597e0M25784a6);
        InterfaceC5597e0<Boolean> interfaceC5597e0M25784a7 = C5629u0.m25784a(bool);
        this.mutableAddOrRemoveItemMutationLoading = interfaceC5597e0M25784a7;
        this.addOrRemoveItemMutationLoading = C5608k.m25678b(interfaceC5597e0M25784a7);
        InterfaceC5597e0<Boolean> interfaceC5597e0M25784a8 = C5629u0.m25784a(bool);
        this.mutablePropertyDescriptionItemValidationLoading = interfaceC5597e0M25784a8;
        this.propertyDescriptionItemValidationLoading = C5608k.m25678b(interfaceC5597e0M25784a8);
        InterfaceC5597e0<AffiliatesToast> interfaceC5597e0M25784a9 = C5629u0.m25784a(null);
        this.mutableToastMessage = interfaceC5597e0M25784a9;
        this.toastMessage = C5608k.m25678b(interfaceC5597e0M25784a9);
        m188246L3();
    }

    /* renamed from: C3 */
    public static final Unit m188232C3(C60326d c60326d, AbstractC76863d it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it instanceof AbstractC76863d.Success) {
            c60326d.mutableAddOrRemoveItemMutationLoading.setValue(Boolean.FALSE);
            AbstractC76863d.Success success = (AbstractC76863d.Success) it;
            AffiliatesAddOrRemoveCollectionItemSuccessResponse affiliatesAddOrRemoveCollectionItemSuccessResponse = ((AddOrRemoveAffiliatesCollectionItemMutation.Data) success.mo240752a()).getAddOrRemoveAffiliatesCollectionItem().getAffiliatesAddOrRemoveCollectionItemSuccessResponse();
            if (affiliatesAddOrRemoveCollectionItemSuccessResponse != null) {
                InterfaceC74590v interfaceC74590v = c60326d.tracker;
                List<AffiliatesAddOrRemoveCollectionItemSuccessResponse.ImpressionAnalytic> listM118207a = affiliatesAddOrRemoveCollectionItemSuccessResponse.m118207a();
                ArrayList arrayList = new ArrayList(C41064g.m123540y(listM118207a, 10));
                Iterator<T> it4 = listM118207a.iterator();
                while (it4.hasNext()) {
                    arrayList.add(((AffiliatesAddOrRemoveCollectionItemSuccessResponse.ImpressionAnalytic) it4.next()).getAffiliatesAnalyticEvent());
                }
                C75878a.m237694b(interfaceC74590v, arrayList);
                c60326d.m188244J3();
                AffiliatesAddOrRemoveCollectionItemSuccessResponse.Toast toast = affiliatesAddOrRemoveCollectionItemSuccessResponse.getToast();
                c60326d.m188247M3(toast != null ? toast.getAffiliatesToast() : null);
            }
            AffiliatesAddOrRemoveCollectionItemFailureResponse affiliatesAddOrRemoveCollectionItemFailureResponse = ((AddOrRemoveAffiliatesCollectionItemMutation.Data) success.mo240752a()).getAddOrRemoveAffiliatesCollectionItem().getAffiliatesAddOrRemoveCollectionItemFailureResponse();
            if (affiliatesAddOrRemoveCollectionItemFailureResponse != null) {
                c60326d.mutableAddOrRemoveItemMutationError.setValue(affiliatesAddOrRemoveCollectionItemFailureResponse.getFormError().getAffiliatesFormError());
            }
        } else if (it instanceof AbstractC76863d.Error) {
            c60326d.mutableAddOrRemoveItemMutationLoading.setValue(Boolean.FALSE);
            c60326d.mutableAddOrRemoveItemMutationError.setValue(C57833a.m180927d());
        } else {
            if (!(it instanceof AbstractC76863d.Loading)) {
                throw new NoWhenBranchMatchedException();
            }
            c60326d.mutableAddOrRemoveItemMutationLoading.setValue(Boolean.TRUE);
        }
        return Unit.f159932a;
    }

    /* renamed from: F3 */
    public static final Unit m188233F3(C60326d c60326d, AffiliatesCreateCollectionRequestInput affiliatesCreateCollectionRequestInput, AbstractC76863d it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it instanceof AbstractC76863d.Success) {
            c60326d.mutableCollectionFormMutationLoading.setValue(Boolean.FALSE);
            CreateAffiliatesCollectionMutation.CreateAffiliatesCollection createAffiliatesCollection = ((CreateAffiliatesCollectionMutation.Data) ((AbstractC76863d.Success) it).mo240752a()).getCreateAffiliatesCollection();
            AffiliateCreatorCollectionSuccessResponse affiliateCreatorCollectionSuccessResponse = createAffiliatesCollection.getAffiliateCreatorCollectionSuccessResponse();
            if (affiliateCreatorCollectionSuccessResponse != null) {
                c60326d.m188244J3();
                AffiliateCreatorCollectionSuccessResponse.Toast toast = affiliateCreatorCollectionSuccessResponse.getToast();
                c60326d.m188247M3(toast != null ? toast.getAffiliatesToast() : null);
            }
            AffiliateCreateCollectionFailureResponse affiliateCreateCollectionFailureResponse = createAffiliatesCollection.getAffiliateCreateCollectionFailureResponse();
            if (affiliateCreateCollectionFailureResponse != null) {
                c60326d.mutableCollectionFormMutationError.setValue(affiliateCreateCollectionFailureResponse.getFormError().getAffiliatesFormError());
            }
            AffiliatesCreateCollectionSuccessButSaveItemFailureResponse affiliatesCreateCollectionSuccessButSaveItemFailureResponse = createAffiliatesCollection.getAffiliatesCreateCollectionSuccessButSaveItemFailureResponse();
            if (affiliatesCreateCollectionSuccessButSaveItemFailureResponse != null) {
                c60326d.m188247M3(new AffiliatesToast(new AffiliatesToast.Toast("Toast", affiliatesCreateCollectionSuccessButSaveItemFailureResponse.getItemFailureToast().getEgdsToast()), null));
                new AbstractC87885a.AddRemoveCollectionItem(new Pair(affiliatesCreateCollectionRequestInput.getName(), affiliatesCreateCollectionRequestInput.m150401a().toString()));
            }
        } else if (it instanceof AbstractC76863d.Error) {
            c60326d.mutableCollectionFormMutationLoading.setValue(Boolean.FALSE);
            c60326d.mutableCollectionFormMutationError.setValue(C57833a.m180927d());
        } else {
            if (!(it instanceof AbstractC76863d.Loading)) {
                throw new NoWhenBranchMatchedException();
            }
            c60326d.mutableCollectionFormMutationLoading.setValue(Boolean.TRUE);
        }
        return Unit.f159932a;
    }

    /* renamed from: H3 */
    public static final Unit m188234H3(C60326d c60326d, Pair pair, AbstractC76863d it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it instanceof AbstractC76863d.Success) {
            c60326d.mutablePropertyDescriptionItemValidationLoading.setValue(Boolean.FALSE);
            InitiateAddOrRemoveCollectionItemValidationMutation.InitiateAddOrRemoveCollectionItemValidation initiateAddOrRemoveCollectionItemValidation = ((InitiateAddOrRemoveCollectionItemValidationMutation.Data) ((AbstractC76863d.Success) it).mo240752a()).getInitiateAddOrRemoveCollectionItemValidation();
            AffiliatesValidateTextFieldsFailureResponse affiliatesValidateTextFieldsFailureResponse = initiateAddOrRemoveCollectionItemValidation.getAffiliatesValidateTextFieldsFailureResponse();
            if (affiliatesValidateTextFieldsFailureResponse != null) {
                c60326d.mutablePropertyDescriptionItemValidationError.setValue(affiliatesValidateTextFieldsFailureResponse.getFormError().getAffiliatesFormError());
            }
            if (initiateAddOrRemoveCollectionItemValidation.getAffiliatesValidateTextFieldsSuccessResponse() != null) {
                c60326d.mutableAffiliateScreen.setValue(new AbstractC87885a.AddRemoveCollectionItem(pair));
            }
        } else if (it instanceof AbstractC76863d.Loading) {
            c60326d.mutablePropertyDescriptionItemValidationLoading.setValue(Boolean.TRUE);
        } else {
            if (!(it instanceof AbstractC76863d.Error)) {
                throw new NoWhenBranchMatchedException();
            }
            c60326d.mutablePropertyDescriptionItemValidationLoading.setValue(Boolean.FALSE);
            c60326d.mutablePropertyDescriptionItemValidationError.setValue(C57833a.m180927d());
        }
        return Unit.f159932a;
    }

    /* renamed from: A3 */
    public void m188238A3(@NotNull AffiliatesButtonAction action, Object data) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (action.getAffiliatesAddOrRemoveCollectionItemAction() != null) {
            m188239B3(data);
        }
        if (action.getAffiliatesCreateCollectionWithItemAction() != null) {
            m188241E3(data);
        }
        if (action.getAffiliatesSaveAction() != null) {
            m188242G3(data);
        }
        if (action.getAffiliatesShowInitiateAddOrRemoveCollectionItemAction() != null) {
            m188242G3(data);
        }
        if (action.getAffiliatesShowCollectionFormAction() != null) {
            m188243I3(data);
        }
        if (action.getAffiliatesCloseAction() != null) {
            m188240D3();
        }
        if (action.getAffiliatesBackAction() != null) {
            m188240D3();
        }
        if (action.getAffiliatesCancelAction() != null) {
            m188240D3();
        }
    }

    /* renamed from: B3 */
    public final void m188239B3(Object data) {
        AffiliatesAddRemoveInputData affiliatesAddRemoveInputData = data instanceof AffiliatesAddRemoveInputData ? (AffiliatesAddRemoveInputData) data : null;
        this.mutableAddOrRemoveItemMutationError.setValue(null);
        if (affiliatesAddRemoveInputData != null) {
            this.affliateProxy.m74276b(AbstractC46506w0.INSTANCE.m146518b(this.propertyContextInput), affiliatesAddRemoveInputData.m34127b(), affiliatesAddRemoveInputData.m34126a(), affiliatesAddRemoveInputData.getName(), affiliatesAddRemoveInputData.m34128c(), new Function1() { // from class: pj1.b
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C60326d.m188232C3(this.f239846d, (AbstractC76863d) obj);
                }
            });
        }
    }

    /* renamed from: D3 */
    public final void m188240D3() {
        m188244J3();
    }

    /* renamed from: E3 */
    public final void m188241E3(Object data) {
        final AffiliatesCreateCollectionRequestInput affiliatesCreateCollectionRequestInput = data instanceof AffiliatesCreateCollectionRequestInput ? (AffiliatesCreateCollectionRequestInput) data : null;
        this.mutableCollectionFormMutationError.setValue(null);
        if (affiliatesCreateCollectionRequestInput != null) {
            this.affliateProxy.m74279f(affiliatesCreateCollectionRequestInput, new Function1() { // from class: pj1.a
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C60326d.m188233F3(this.f239844d, affiliatesCreateCollectionRequestInput, (AbstractC76863d) obj);
                }
            });
        }
    }

    /* renamed from: G3 */
    public final void m188242G3(Object data) {
        Intrinsics.m123813h(data, "null cannot be cast to non-null type kotlin.Pair<kotlin.String, kotlin.String>");
        final Pair pair = (Pair) data;
        this.mutablePropertyDescriptionItemValidationError.setValue(null);
        this.affliateProxy.m74283j((String) pair.m122971f(), new Function1() { // from class: pj1.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C60326d.m188234H3(this.f239847d, pair, (AbstractC76863d) obj);
            }
        });
    }

    /* renamed from: I3 */
    public final void m188243I3(Object data) {
        InterfaceC5597e0<AbstractC87885a> interfaceC5597e0 = this.mutableAffiliateScreen;
        Intrinsics.m123813h(data, "null cannot be cast to non-null type com.bex.graphqlmodels.affiliate.toolbox.fragment.CreateCollectionForm");
        interfaceC5597e0.setValue(new AbstractC87885a.CreateNewCollection((CreateCollectionForm) data));
    }

    /* renamed from: J3 */
    public final void m188244J3() {
        this.mutableShowBottomSheet.setValue(Boolean.FALSE);
        m188245K3();
    }

    /* renamed from: K3 */
    public final void m188245K3() {
        this.mutableCollectionFormMutationError.setValue(null);
        this.mutableAddOrRemoveItemMutationError.setValue(null);
        this.mutablePropertyDescriptionItemValidationError.setValue(null);
        InterfaceC5597e0<Boolean> interfaceC5597e0 = this.mutableCollectionFormMutationLoading;
        Boolean bool = Boolean.FALSE;
        interfaceC5597e0.setValue(bool);
        this.mutableAddOrRemoveItemMutationLoading.setValue(bool);
        this.mutablePropertyDescriptionItemValidationLoading.setValue(bool);
        this.mutableToastMessage.setValue(null);
    }

    /* renamed from: L3 */
    public final void m188246L3() {
        this.mutableAffiliateScreen.setValue(AbstractC87885a.c.f363786a);
        this.mutableShowBottomSheet.setValue(Boolean.TRUE);
        m188247M3(null);
    }

    /* renamed from: M3 */
    public final void m188247M3(AffiliatesToast toast) {
        this.mutableToastMessage.setValue(toast);
    }

    @NotNull
    /* renamed from: r3 */
    public final InterfaceC5625s0<AffiliatesFormError> m188248r3() {
        return this.addOrRemoveItemMutationError;
    }

    @NotNull
    /* renamed from: s3 */
    public final InterfaceC5625s0<Boolean> m188249s3() {
        return this.addOrRemoveItemMutationLoading;
    }

    @NotNull
    /* renamed from: t3 */
    public final InterfaceC5625s0<AbstractC87885a> m188250t3() {
        return this.affiliateViews;
    }

    @NotNull
    /* renamed from: u3 */
    public final InterfaceC5625s0<AffiliatesFormError> m188251u3() {
        return this.collectionFormMutationError;
    }

    @NotNull
    /* renamed from: v3 */
    public final InterfaceC5625s0<Boolean> m188252v3() {
        return this.collectionFormMutationLoading;
    }

    @NotNull
    /* renamed from: w3 */
    public final InterfaceC5625s0<AffiliatesFormError> m188253w3() {
        return this.propertyDescriptionItemValidationError;
    }

    @NotNull
    /* renamed from: x3 */
    public final InterfaceC5625s0<Boolean> m188254x3() {
        return this.propertyDescriptionItemValidationLoading;
    }

    @NotNull
    /* renamed from: y3 */
    public final InterfaceC5625s0<Boolean> m188255y3() {
        return this.showBottomSheet;
    }

    @NotNull
    /* renamed from: z3 */
    public final InterfaceC5625s0<AffiliatesToast> m188256z3() {
        return this.toastMessage;
    }
}
