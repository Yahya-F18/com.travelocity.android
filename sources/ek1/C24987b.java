package ek1;

import a03.C0083j;
import a03.InterfaceC0087n;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import ma.InterfaceC46494q0;
import ma.InterfaceC46510y0;
import md0.AffiliatesAddOrRemoveCollectionItemRequestInput;
import md0.AffiliatesClientContextInput;
import md0.AffiliatesCollectionDetailsRequestInput;
import md0.AffiliatesCollectionItemIdentifierInput;
import md0.AffiliatesCollectionItemRequestInput;
import md0.AffiliatesCreateCollectionRequestInput;
import md0.AffiliatesDeleteCollectionRequestInput;
import md0.AffiliatesEditCollectionItemRequestInput;
import md0.AffiliatesEditCollectionRequestInput;
import md0.AffiliatesPropertyContextInput;
import md0.AffiliatesUpdateCollectionVisibilityRequestInput;
import md0.AffiliatesValidateTextFieldRequestInput;
import md0.ContextInput;
import org.jetbrains.annotations.NotNull;
import p176dc.CreateAffiliatesCollectionMutation;
import p317ic.AddOrRemoveAffiliatesCollectionItemMutation;
import p317ic.AffiliateCollectionsDetailQuery;
import p317ic.AffiliateCollectionsQuery;
import p317ic.DeleteAffiliatesCollectionMutation;
import p317ic.EditAffiliatesCollectionItemMutation;
import p317ic.EditAffiliatesCollectionMutation;
import p317ic.InitiateAddOrRemoveCollectionItemValidationMutation;
import p317ic.UpdateAffiliatesCollectionVisibilityMutation;
import rz2.C66892f0;
import uz2.AbstractC76863d;

/* compiled from: AffiliateExperienceApiProxy.kt */
@Metadata(m122959d1 = {"\u0000Ä\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J>\u0010\u0012\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\b2'\u0010\u0011\u001a#\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00100\n¢\u0006\u0004\b\u0012\u0010\u0013J>\u0010\u0016\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\u00142'\u0010\u0011\u001a#\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u00150\u000b¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00100\n¢\u0006\u0004\b\u0016\u0010\u0017JF\u0010\u001c\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u00182'\u0010\u0011\u001a#\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u001b0\u000b¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00100\n¢\u0006\u0004\b\u001c\u0010\u001dJ\u0080\u0001\u0010'\u001a\u00020\u00102\u000e\u0010 \u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001f0\u001e2\u000e\b\u0002\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0!2\u000e\b\u0002\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00180!2\b\b\u0002\u0010\u000e\u001a\u00020\u00182\u000e\b\u0002\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00180\u001e2'\u0010\u0011\u001a#\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020&0\u000b¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00100\n¢\u0006\u0004\b'\u0010(J>\u0010*\u001a\u00020\u00102\u0006\u0010%\u001a\u00020\u00182'\u0010\u0011\u001a#\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020)0\u000b¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00100\n¢\u0006\u0004\b*\u0010+J>\u0010/\u001a\u00020\u00102\u0006\u0010-\u001a\u00020,2'\u0010\u0011\u001a#\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020.0\u000b¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00100\n¢\u0006\u0004\b/\u00100J>\u00102\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u00182'\u0010\u0011\u001a#\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u0002010\u000b¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00100\n¢\u0006\u0004\b2\u0010+J!\u00105\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002040\u000b032\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b5\u00106J\u0019\u00108\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002070\u000b03¢\u0006\u0004\b8\u00109JP\u0010>\u001a\u00020\u0010\"\b\b\u0000\u0010;*\u00020:2\f\u0010=\u001a\b\u0012\u0004\u0012\u00028\u00000<2'\u0010\u0011\u001a#\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00028\u00000\u000b¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00100\nH\u0002¢\u0006\u0004\b>\u0010?J3\u0010C\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000b03\"\b\b\u0000\u0010;*\u00020@2\f\u0010B\u001a\b\u0012\u0004\u0012\u00028\u00000AH\u0002¢\u0006\u0004\bC\u0010DR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010FR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010GR\u0014\u0010K\u001a\u00020H8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010J¨\u0006L"}, m122960d2 = {"Lek1/b;", "", "Lmd0/u40;", "context", "Lmd0/s7;", "clientContext", "<init>", "(Lmd0/u40;Lmd0/s7;)V", "Lmd0/pb;", ReqResponseLog.KEY_REQUEST, "Lkotlin/Function1;", "Luz2/d;", "Lic/q$b;", "Lkotlin/ParameterName;", "name", "value", "", "emission", "i", "(Lmd0/pb;Lkotlin/jvm/functions/Function1;)V", "Lmd0/sb;", "Lic/r$b;", "h", "(Lmd0/sb;Lkotlin/jvm/functions/Function1;)V", "", "collectionId", "visibilityType", "Lic/x$b;", "n", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "Lma/w0;", "Lmd0/ze;", "propertyContext", "", "Lmd0/j8;", "collectionItemsForRemove", "collectionIdsForAdd", "description", "Lic/a$c;", "b", "(Lma/w0;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Lma/w0;Lkotlin/jvm/functions/Function1;)V", "Lic/u$b;", "j", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "Lmd0/g9;", "data", "Ldc/d$c;", PhoneLaunchActivity.TAG, "(Lmd0/g9;Lkotlin/jvm/functions/Function1;)V", "Lic/p$b;", "g", "Law3/s0;", "Lic/b$d;", "d", "(Ljava/lang/String;)Law3/s0;", "Lic/d$d;", "e", "()Law3/s0;", "Lma/q0$a;", "D", "Lma/q0;", "mutation", "k", "(Lma/q0;Lkotlin/jvm/functions/Function1;)V", "Lma/y0$a;", "Lma/y0;", "query", "m", "(Lma/y0;)Law3/s0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "Lmd0/s7;", "La03/j;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "La03/j;", "sharedUIMutationsViewModel", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ek1.b */
/* loaded from: classes18.dex */
public final class C24987b {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final AffiliatesClientContextInput clientContext;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final C0083j sharedUIMutationsViewModel;

    public C24987b(@NotNull ContextInput context, @NotNull AffiliatesClientContextInput clientContext) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(clientContext, "clientContext");
        this.context = context;
        this.clientContext = clientContext;
        this.sharedUIMutationsViewModel = C66892f0.m209686k();
    }

    /* renamed from: c */
    public static /* synthetic */ void m74274c(C24987b c24987b, AbstractC46506w0 abstractC46506w0, List list, List list2, String str, AbstractC46506w0 abstractC46506w02, Function1 function1, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            list = C41063f.m123527n();
        }
        List list3 = list;
        if ((i14 & 4) != 0) {
            list2 = C41063f.m123527n();
        }
        List list4 = list2;
        if ((i14 & 8) != 0) {
            str = "";
        }
        String str2 = str;
        if ((i14 & 16) != 0) {
            abstractC46506w02 = AbstractC46506w0.INSTANCE.m146517a();
        }
        c24987b.m74276b(abstractC46506w0, list3, list4, str2, abstractC46506w02, function1);
    }

    /* renamed from: l */
    public static final Unit m74275l(Function1 function1, AbstractC76863d it) {
        Intrinsics.checkNotNullParameter(it, "it");
        function1.invoke(it);
        return Unit.f159932a;
    }

    /* renamed from: b */
    public final void m74276b(@NotNull AbstractC46506w0<AffiliatesPropertyContextInput> propertyContext, @NotNull List<AffiliatesCollectionItemIdentifierInput> collectionItemsForRemove, @NotNull List<String> collectionIdsForAdd, @NotNull String name, @NotNull AbstractC46506w0<String> description, @NotNull Function1<? super AbstractC76863d<AddOrRemoveAffiliatesCollectionItemMutation.Data>, Unit> emission) {
        Intrinsics.checkNotNullParameter(propertyContext, "propertyContext");
        Intrinsics.checkNotNullParameter(collectionItemsForRemove, "collectionItemsForRemove");
        Intrinsics.checkNotNullParameter(collectionIdsForAdd, "collectionIdsForAdd");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(emission, "emission");
        m74284k(new AddOrRemoveAffiliatesCollectionItemMutation(new AffiliatesAddOrRemoveCollectionItemRequestInput(collectionIdsForAdd, collectionItemsForRemove, new AffiliatesCollectionItemRequestInput(description, name, propertyContext, AbstractC46506w0.INSTANCE.m146517a())), this.context, this.clientContext), emission);
    }

    @NotNull
    /* renamed from: d */
    public final InterfaceC5625s0<AbstractC76863d<AffiliateCollectionsDetailQuery.Data>> m74277d(@NotNull String collectionId) {
        Intrinsics.checkNotNullParameter(collectionId, "collectionId");
        return m74285m(new AffiliateCollectionsDetailQuery(this.context, this.clientContext, new AffiliatesCollectionDetailsRequestInput(collectionId)));
    }

    @NotNull
    /* renamed from: e */
    public final InterfaceC5625s0<AbstractC76863d<AffiliateCollectionsQuery.Data>> m74278e() {
        return m74285m(new AffiliateCollectionsQuery(this.context, this.clientContext));
    }

    /* renamed from: f */
    public final void m74279f(@NotNull AffiliatesCreateCollectionRequestInput data, @NotNull Function1<? super AbstractC76863d<CreateAffiliatesCollectionMutation.Data>, Unit> emission) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(emission, "emission");
        m74284k(new CreateAffiliatesCollectionMutation(this.context, this.clientContext, data), emission);
    }

    /* renamed from: g */
    public final void m74280g(@NotNull String collectionId, @NotNull Function1<? super AbstractC76863d<DeleteAffiliatesCollectionMutation.Data>, Unit> emission) {
        Intrinsics.checkNotNullParameter(collectionId, "collectionId");
        Intrinsics.checkNotNullParameter(emission, "emission");
        m74284k(new DeleteAffiliatesCollectionMutation(new AffiliatesDeleteCollectionRequestInput(collectionId), this.context, this.clientContext), emission);
    }

    /* renamed from: h */
    public final void m74281h(@NotNull AffiliatesEditCollectionRequestInput request, @NotNull Function1<? super AbstractC76863d<EditAffiliatesCollectionMutation.Data>, Unit> emission) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(emission, "emission");
        m74284k(new EditAffiliatesCollectionMutation(request, this.context, this.clientContext), emission);
    }

    /* renamed from: i */
    public final void m74282i(@NotNull AffiliatesEditCollectionItemRequestInput request, @NotNull Function1<? super AbstractC76863d<EditAffiliatesCollectionItemMutation.Data>, Unit> emission) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(emission, "emission");
        m74284k(new EditAffiliatesCollectionItemMutation(request, this.context, this.clientContext), emission);
    }

    /* renamed from: j */
    public final void m74283j(@NotNull String description, @NotNull Function1<? super AbstractC76863d<InitiateAddOrRemoveCollectionItemValidationMutation.Data>, Unit> emission) {
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(emission, "emission");
        m74284k(new InitiateAddOrRemoveCollectionItemValidationMutation(this.clientContext, this.context, new AffiliatesValidateTextFieldRequestInput(AbstractC46506w0.INSTANCE.m146518b(description))), emission);
    }

    /* renamed from: k */
    public final <D extends InterfaceC46494q0.a> void m74284k(InterfaceC46494q0<D> mutation, final Function1<? super AbstractC76863d<? extends D>, Unit> emission) {
        C0083j.m233s3(this.sharedUIMutationsViewModel, mutation, null, new Function1() { // from class: ek1.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C24987b.m74275l(emission, (AbstractC76863d) obj);
            }
        }, 2, null);
    }

    /* renamed from: m */
    public final <D extends InterfaceC46510y0.a> InterfaceC5625s0<AbstractC76863d<D>> m74285m(InterfaceC46510y0<D> query) {
        InterfaceC0087n interfaceC0087nM209688m = C66892f0.m209688m(null, false, false, 7, null);
        InterfaceC0087n.a.m243a(interfaceC0087nM209688m, query, null, null, false, 14, null);
        return interfaceC0087nM209688m.getState();
    }

    /* renamed from: n */
    public final void m74286n(@NotNull String collectionId, @NotNull String visibilityType, @NotNull Function1<? super AbstractC76863d<UpdateAffiliatesCollectionVisibilityMutation.Data>, Unit> emission) {
        Intrinsics.checkNotNullParameter(collectionId, "collectionId");
        Intrinsics.checkNotNullParameter(visibilityType, "visibilityType");
        Intrinsics.checkNotNullParameter(emission, "emission");
        m74284k(new UpdateAffiliatesCollectionVisibilityMutation(new AffiliatesUpdateCollectionVisibilityRequestInput(collectionId, visibilityType), this.context, this.clientContext), emission);
    }
}
