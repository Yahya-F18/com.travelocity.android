package wj1;

import ak1.InterfaceC1248d;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import dk1.InterfaceC22230b;
import ek1.C24987b;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import md0.AffiliatesCreateCollectionRequestInput;
import ok1.C57833a;
import org.jetbrains.annotations.NotNull;
import p176dc.CreateAffiliatesCollectionMutation;
import p237fc.AffiliateCreateCollectionFailureResponse;
import p237fc.AffiliateCreatorCollectionSuccessResponse;
import p378kc.AffiliatesFormError;
import p378kc.AffiliatesToast;
import uz2.AbstractC76863d;
import wj1.C79568b;

/* compiled from: AffiliatesSaveAction.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aG\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0014\u0010\u0005\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00040\u0002H\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Ldk1/b;", "createCollectionInterface", "Lkotlin/Function1;", "Lkc/bd;", "", "onError", "", "onLoad", "Lak1/d;", "Lmd0/g9;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ldk1/b;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)Lak1/d;", "affiliate_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wj1.b */
/* loaded from: classes18.dex */
public final class C79568b {

    /* compiled from: AffiliatesSaveAction.kt */
    @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"wj1/b$a", "Lak1/d;", "Lmd0/g9;", "data", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lmd0/g9;)V", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wj1.b$a */
    public static final class a implements InterfaceC1248d<AffiliatesCreateCollectionRequestInput> {

        /* renamed from: a */
        public final /* synthetic */ Function1<AffiliatesFormError, Unit> f328377a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC22230b f328378b;

        /* renamed from: c */
        public final /* synthetic */ Function1<Boolean, Unit> f328379c;

        /* JADX WARN: Multi-variable type inference failed */
        public a(Function1<? super AffiliatesFormError, Unit> function1, InterfaceC22230b interfaceC22230b, Function1<? super Boolean, Unit> function12) {
            this.f328377a = function1;
            this.f328378b = interfaceC22230b;
            this.f328379c = function12;
        }

        /* renamed from: d */
        public static final Unit m250745d(Function1 function1, Function1 function12, InterfaceC22230b interfaceC22230b, AbstractC76863d it) {
            AffiliateCreateCollectionFailureResponse.FormError formError;
            Intrinsics.checkNotNullParameter(it, "it");
            if (it instanceof AbstractC76863d.Success) {
                function1.invoke(Boolean.FALSE);
                AbstractC76863d.Success success = (AbstractC76863d.Success) it;
                AffiliateCreatorCollectionSuccessResponse affiliateCreatorCollectionSuccessResponse = ((CreateAffiliatesCollectionMutation.Data) success.mo240752a()).getCreateAffiliatesCollection().getAffiliateCreatorCollectionSuccessResponse();
                AffiliatesFormError affiliatesFormError = null;
                if (affiliateCreatorCollectionSuccessResponse != null) {
                    AffiliateCreatorCollectionSuccessResponse.Toast toast = affiliateCreatorCollectionSuccessResponse.getToast();
                    AffiliatesToast affiliatesToast = toast != null ? toast.getAffiliatesToast() : null;
                    interfaceC22230b.mo65081b();
                    interfaceC22230b.mo65078a();
                    interfaceC22230b.mo65080d(affiliatesToast);
                }
                AffiliateCreateCollectionFailureResponse affiliateCreateCollectionFailureResponse = ((CreateAffiliatesCollectionMutation.Data) success.mo240752a()).getCreateAffiliatesCollection().getAffiliateCreateCollectionFailureResponse();
                if (affiliateCreateCollectionFailureResponse != null && (formError = affiliateCreateCollectionFailureResponse.getFormError()) != null) {
                    affiliatesFormError = formError.getAffiliatesFormError();
                }
                function12.invoke(affiliatesFormError);
            } else if (it instanceof AbstractC76863d.Loading) {
                function1.invoke(Boolean.TRUE);
            } else {
                if (!(it instanceof AbstractC76863d.Error)) {
                    throw new NoWhenBranchMatchedException();
                }
                function1.invoke(Boolean.FALSE);
                function12.invoke(C57833a.m180927d());
            }
            return Unit.f159932a;
        }

        @Override // ak1.InterfaceC1248d
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public void mo3800a(AffiliatesCreateCollectionRequestInput data) {
            Intrinsics.checkNotNullParameter(data, "data");
            this.f328377a.invoke(null);
            C24987b c24987bMo65079c = this.f328378b.mo65079c();
            final Function1<Boolean, Unit> function1 = this.f328379c;
            final Function1<AffiliatesFormError, Unit> function12 = this.f328377a;
            final InterfaceC22230b interfaceC22230b = this.f328378b;
            c24987bMo65079c.m74279f(data, new Function1() { // from class: wj1.a
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C79568b.a.m250745d(function1, function12, interfaceC22230b, (AbstractC76863d) obj);
                }
            });
        }
    }

    @NotNull
    /* renamed from: a */
    public static final InterfaceC1248d<AffiliatesCreateCollectionRequestInput> m250743a(@NotNull InterfaceC22230b createCollectionInterface, @NotNull Function1<? super AffiliatesFormError, Unit> onError, @NotNull Function1<? super Boolean, Unit> onLoad, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(createCollectionInterface, "createCollectionInterface");
        Intrinsics.checkNotNullParameter(onError, "onError");
        Intrinsics.checkNotNullParameter(onLoad, "onLoad");
        interfaceC3048a.mo12271u(-1864185741);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1864185741, i14, -1, "com.eg.shareduicomponents.affiliate.collectionlist.action.affiliatesSaveAction (AffiliatesSaveAction.kt:16)");
        }
        a aVar = new a(onError, createCollectionInterface, onLoad);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return aVar;
    }
}
