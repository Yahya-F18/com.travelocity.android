package kotlin;

import ak1.InterfaceC1248d;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ek1.C24987b;
import kotlin.C90422h;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import ok1.C57833a;
import org.jetbrains.annotations.NotNull;
import p317ic.UpdateAffiliatesCollectionVisibilityMutation;
import p378kc.AffiliatesCollectionVisibilityEditAction;
import p378kc.AffiliatesFormError;
import p378kc.AffiliatesToast;
import p378kc.AffiliatesUpdateCollectionVisibilityFailureResponse;
import p378kc.AffiliatesUpdateCollectionVisibilitySuccessResponse;
import pk1.C60480o0;
import rk1.C65650a;
import uz2.AbstractC76863d;

/* compiled from: AffiliatesCollectionEditVisiblityAction.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aI\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0014\u0010\u0003\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0012\u0004\u0012\u00020\u00020\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00020\u0000H\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lkotlin/Function1;", "Lkc/bd;", "", "onError", "Lrk1/a;", "collectionDetailViewModel", "", "onLoad", "Lak1/d;", "Lkc/t6;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lkotlin/jvm/functions/Function1;Lrk1/a;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)Lak1/d;", "affiliate_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: mk1.h, reason: from Kotlin metadata and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C90422h {

    /* compiled from: AffiliatesCollectionEditVisiblityAction.kt */
    @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"mk1/h$a", "Lak1/d;", "Lkc/t6;", "data", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lkc/t6;)V", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mk1.h$a */
    public static final class a implements InterfaceC1248d<AffiliatesCollectionVisibilityEditAction> {

        /* renamed from: a */
        public final /* synthetic */ Function1<AffiliatesFormError, Unit> f209804a;

        /* renamed from: b */
        public final /* synthetic */ C65650a f209805b;

        /* renamed from: c */
        public final /* synthetic */ Function1<Boolean, Unit> f209806c;

        /* JADX WARN: Multi-variable type inference failed */
        public a(Function1<? super AffiliatesFormError, Unit> function1, C65650a c65650a, Function1<? super Boolean, Unit> function12) {
            this.f209804a = function1;
            this.f209805b = c65650a;
            this.f209806c = function12;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: d */
        public static final Unit m164799d(Function1 function1, Function1 function12, C65650a c65650a, AbstractC76863d it) {
            AffiliatesUpdateCollectionVisibilityFailureResponse.FormError formError;
            AffiliatesToast affiliatesToast;
            Intrinsics.checkNotNullParameter(it, "it");
            if (it instanceof AbstractC76863d.Success) {
                function1.invoke(Boolean.FALSE);
                AbstractC76863d.Success success = (AbstractC76863d.Success) it;
                AffiliatesUpdateCollectionVisibilitySuccessResponse affiliatesUpdateCollectionVisibilitySuccessResponse = ((UpdateAffiliatesCollectionVisibilityMutation.Data) success.mo240752a()).getUpdateAffiliatesCollectionVisibility().getAffiliatesUpdateCollectionVisibilitySuccessResponse();
                if (affiliatesUpdateCollectionVisibilitySuccessResponse != null) {
                    AffiliatesUpdateCollectionVisibilitySuccessResponse.Toast toast = affiliatesUpdateCollectionVisibilitySuccessResponse.getToast();
                    if (toast != null && (affiliatesToast = toast.getAffiliatesToast()) != null) {
                        c65650a.m205295V3(affiliatesToast);
                    }
                    c65650a.m205280G3();
                    c65650a.refreshPage();
                }
                AffiliatesUpdateCollectionVisibilityFailureResponse affiliatesUpdateCollectionVisibilityFailureResponse = ((UpdateAffiliatesCollectionVisibilityMutation.Data) success.mo240752a()).getUpdateAffiliatesCollectionVisibility().getAffiliatesUpdateCollectionVisibilityFailureResponse();
                function12.invoke((affiliatesUpdateCollectionVisibilityFailureResponse == null || (formError = affiliatesUpdateCollectionVisibilityFailureResponse.getFormError()) == null) ? null : formError.getAffiliatesFormError());
            } else if (it instanceof AbstractC76863d.Loading) {
                function1.invoke(Boolean.TRUE);
            } else {
                if (!(it instanceof AbstractC76863d.Error)) {
                    throw new NoWhenBranchMatchedException();
                }
                function12.invoke(C57833a.m180927d());
                function1.invoke(Boolean.FALSE);
            }
            return Unit.f159932a;
        }

        @Override // ak1.InterfaceC1248d
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public void mo3800a(AffiliatesCollectionVisibilityEditAction data) {
            Intrinsics.checkNotNullParameter(data, "data");
            this.f209804a.invoke(null);
            C24987b affliateProxy = this.f209805b.getAffliateProxy();
            String collectionId = data.getCollectionId();
            String visibilityType = data.getVisibilityType();
            final Function1<Boolean, Unit> function1 = this.f209806c;
            final Function1<AffiliatesFormError, Unit> function12 = this.f209804a;
            final C65650a c65650a = this.f209805b;
            affliateProxy.m74286n(collectionId, visibilityType, new Function1() { // from class: mk1.g
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C90422h.a.m164799d(function1, function12, c65650a, (AbstractC76863d) obj);
                }
            });
        }
    }

    @NotNull
    /* renamed from: a */
    public static final InterfaceC1248d<AffiliatesCollectionVisibilityEditAction> m164797a(@NotNull Function1<? super AffiliatesFormError, Unit> onError, C65650a c65650a, @NotNull Function1<? super Boolean, Unit> onLoad, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        Intrinsics.checkNotNullParameter(onError, "onError");
        Intrinsics.checkNotNullParameter(onLoad, "onLoad");
        interfaceC3048a.mo12271u(1283578956);
        if ((i15 & 2) != 0) {
            c65650a = C60480o0.m188938a(interfaceC3048a, 0);
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(1283578956, i14, -1, "com.eg.shareduicomponents.affiliate.managecollection.actions.button.affiliatesCollectionEditVisiblityAction (AffiliatesCollectionEditVisiblityAction.kt:16)");
        }
        a aVar = new a(onError, c65650a, onLoad);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return aVar;
    }
}
