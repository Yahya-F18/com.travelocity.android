package kotlin;

import ak1.InterfaceC1248d;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ek1.C24987b;
import kotlin.C52398n;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.AffiliatesCreateCollectionRequestInput;
import ok1.C57833a;
import org.jetbrains.annotations.NotNull;
import p176dc.CreateAffiliatesCollectionMutation;
import p237fc.AffiliateCreateCollectionFailureResponse;
import p237fc.AffiliateCreatorCollectionSuccessResponse;
import p378kc.AffiliatesFormError;
import p378kc.AffiliatesToast;
import pk1.C60480o0;
import rk1.C65650a;
import uz2.AbstractC76863d;

/* compiled from: AffiliatesCreateCollectionWithItemAction.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aI\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0014\u0010\u0005\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00040\u0002H\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lrk1/a;", "collectionDetailViewModel", "Lkotlin/Function1;", "Lkc/bd;", "", "onError", "", "onLoad", "Lak1/d;", "Lmd0/g9;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lrk1/a;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)Lak1/d;", "affiliate_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: mk1.n */
/* loaded from: classes18.dex */
public final class C52398n {

    /* compiled from: AffiliatesCreateCollectionWithItemAction.kt */
    @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"mk1/n$a", "Lak1/d;", "Lmd0/g9;", "data", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lmd0/g9;)V", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: mk1.n$a */
    public static final class a implements InterfaceC1248d<AffiliatesCreateCollectionRequestInput> {

        /* renamed from: a */
        public final /* synthetic */ Function1<AffiliatesFormError, Unit> f209823a;

        /* renamed from: b */
        public final /* synthetic */ C65650a f209824b;

        /* renamed from: c */
        public final /* synthetic */ Function1<Boolean, Unit> f209825c;

        /* JADX WARN: Multi-variable type inference failed */
        public a(Function1<? super AffiliatesFormError, Unit> function1, C65650a c65650a, Function1<? super Boolean, Unit> function12) {
            this.f209823a = function1;
            this.f209824b = c65650a;
            this.f209825c = function12;
        }

        /* renamed from: d */
        public static final Unit m164810d(Function1 function1, Function1 function12, C65650a c65650a, AffiliatesCreateCollectionRequestInput affiliatesCreateCollectionRequestInput, AbstractC76863d it) {
            AffiliateCreateCollectionFailureResponse.FormError formError;
            AffiliatesToast affiliatesToast;
            Intrinsics.checkNotNullParameter(it, "it");
            if (it instanceof AbstractC76863d.Success) {
                function1.invoke(Boolean.FALSE);
                AbstractC76863d.Success success = (AbstractC76863d.Success) it;
                AffiliateCreatorCollectionSuccessResponse affiliateCreatorCollectionSuccessResponse = ((CreateAffiliatesCollectionMutation.Data) success.mo240752a()).getCreateAffiliatesCollection().getAffiliateCreatorCollectionSuccessResponse();
                if (affiliateCreatorCollectionSuccessResponse != null) {
                    AffiliateCreatorCollectionSuccessResponse.Toast toast = affiliateCreatorCollectionSuccessResponse.getToast();
                    if (toast != null && (affiliatesToast = toast.getAffiliatesToast()) != null) {
                        c65650a.m205295V3(affiliatesToast);
                    }
                    c65650a.m205282I3();
                    c65650a.refreshPage();
                }
                AffiliateCreateCollectionFailureResponse affiliateCreateCollectionFailureResponse = ((CreateAffiliatesCollectionMutation.Data) success.mo240752a()).getCreateAffiliatesCollection().getAffiliateCreateCollectionFailureResponse();
                function12.invoke((affiliateCreateCollectionFailureResponse == null || (formError = affiliateCreateCollectionFailureResponse.getFormError()) == null) ? null : formError.getAffiliatesFormError());
                if (((CreateAffiliatesCollectionMutation.Data) success.mo240752a()).getCreateAffiliatesCollection().getAffiliatesCreateCollectionSuccessButSaveItemFailureResponse() != null) {
                    c65650a.m205288O3(C57833a.m180935l(affiliatesCreateCollectionRequestInput));
                }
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
        public void mo3800a(final AffiliatesCreateCollectionRequestInput data) {
            Intrinsics.checkNotNullParameter(data, "data");
            this.f209823a.invoke(null);
            C24987b affliateProxy = this.f209824b.getAffliateProxy();
            final Function1<Boolean, Unit> function1 = this.f209825c;
            final Function1<AffiliatesFormError, Unit> function12 = this.f209823a;
            final C65650a c65650a = this.f209824b;
            affliateProxy.m74279f(data, new Function1() { // from class: mk1.m
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C52398n.a.m164810d(function1, function12, c65650a, data, (AbstractC76863d) obj);
                }
            });
        }
    }

    @NotNull
    /* renamed from: a */
    public static final InterfaceC1248d<AffiliatesCreateCollectionRequestInput> m164808a(C65650a c65650a, @NotNull Function1<? super AffiliatesFormError, Unit> onError, @NotNull Function1<? super Boolean, Unit> onLoad, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        Intrinsics.checkNotNullParameter(onError, "onError");
        Intrinsics.checkNotNullParameter(onLoad, "onLoad");
        interfaceC3048a.mo12271u(577385512);
        if ((i15 & 1) != 0) {
            c65650a = C60480o0.m188938a(interfaceC3048a, 0);
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(577385512, i14, -1, "com.eg.shareduicomponents.affiliate.managecollection.actions.button.affiliatesCreateCollectionWithItemAction (AffiliatesCreateCollectionWithItemAction.kt:18)");
        }
        a aVar = new a(onError, c65650a, onLoad);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return aVar;
    }
}
