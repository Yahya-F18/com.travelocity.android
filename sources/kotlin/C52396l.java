package kotlin;

import ak1.InterfaceC1248d;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.C52396l;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import md0.AffiliatesEditCollectionItemRequestInput;
import ok1.C57833a;
import org.jetbrains.annotations.NotNull;
import p317ic.EditAffiliatesCollectionItemMutation;
import p378kc.AffiliatesCollectionDetailsSuccessResponse;
import p378kc.AffiliatesEditCollectionItemFailureResponse;
import p378kc.AffiliatesEditCollectionItemSuccessResponse;
import p378kc.AffiliatesFormError;
import pk1.C60480o0;
import rk1.C65650a;
import uz2.AbstractC76863d;

/* compiled from: AffiliatesCollectionItemEditAction.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u001aK\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0014\u0010\u0005\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00040\u0002H\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lrk1/a;", "collectionDetailViewModel", "Lkotlin/Function1;", "Lkc/bd;", "", "onError", "", "onLoad", "Lak1/d;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lrk1/a;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)Lak1/d;", "affiliate_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: mk1.l */
/* loaded from: classes18.dex */
public final class C52396l {

    /* compiled from: AffiliatesCollectionItemEditAction.kt */
    @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"mk1/l$a", "Lak1/d;", "", "data", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/Object;)V", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mk1.l$a */
    public static final class a implements InterfaceC1248d<Object> {

        /* renamed from: a */
        public final /* synthetic */ C65650a f209816a;

        /* renamed from: b */
        public final /* synthetic */ Function1<AffiliatesFormError, Unit> f209817b;

        /* renamed from: c */
        public final /* synthetic */ Function1<Boolean, Unit> f209818c;

        /* JADX WARN: Multi-variable type inference failed */
        public a(C65650a c65650a, Function1<? super AffiliatesFormError, Unit> function1, Function1<? super Boolean, Unit> function12) {
            this.f209816a = c65650a;
            this.f209817b = function1;
            this.f209818c = function12;
        }

        /* renamed from: c */
        public static final Unit m164807c(Function1 function1, Function1 function12, C65650a c65650a, AbstractC76863d editAffiliatesCollectionItemResponse) {
            AffiliatesEditCollectionItemFailureResponse.FormError formError;
            Intrinsics.checkNotNullParameter(editAffiliatesCollectionItemResponse, "editAffiliatesCollectionItemResponse");
            if (editAffiliatesCollectionItemResponse instanceof AbstractC76863d.Success) {
                function1.invoke(Boolean.FALSE);
                AbstractC76863d.Success success = (AbstractC76863d.Success) editAffiliatesCollectionItemResponse;
                AffiliatesEditCollectionItemSuccessResponse affiliatesEditCollectionItemSuccessResponse = ((EditAffiliatesCollectionItemMutation.Data) success.mo240752a()).getEditAffiliatesCollectionItem().getAffiliatesEditCollectionItemSuccessResponse();
                if (affiliatesEditCollectionItemSuccessResponse != null) {
                    c65650a.m205283J3();
                    AffiliatesEditCollectionItemSuccessResponse.Toast toast = affiliatesEditCollectionItemSuccessResponse.getToast();
                    if (toast != null) {
                        c65650a.m205295V3(toast.getAffiliatesToast());
                    }
                    c65650a.refreshPage();
                }
                AffiliatesEditCollectionItemFailureResponse affiliatesEditCollectionItemFailureResponse = ((EditAffiliatesCollectionItemMutation.Data) success.mo240752a()).getEditAffiliatesCollectionItem().getAffiliatesEditCollectionItemFailureResponse();
                function12.invoke((affiliatesEditCollectionItemFailureResponse == null || (formError = affiliatesEditCollectionItemFailureResponse.getFormError()) == null) ? null : formError.getAffiliatesFormError());
            } else if (editAffiliatesCollectionItemResponse instanceof AbstractC76863d.Loading) {
                function1.invoke(Boolean.TRUE);
            } else {
                if (!(editAffiliatesCollectionItemResponse instanceof AbstractC76863d.Error)) {
                    throw new NoWhenBranchMatchedException();
                }
                function12.invoke(C57833a.m180927d());
                function1.invoke(Boolean.FALSE);
            }
            return Unit.f159932a;
        }

        @Override // ak1.InterfaceC1248d
        /* renamed from: a */
        public void mo3800a(Object data) {
            Pair pair = data instanceof Pair ? (Pair) data : null;
            AffiliatesCollectionDetailsSuccessResponse.Item value = this.f209816a.m205302u3().getValue();
            if (value != null) {
                final C65650a c65650a = this.f209816a;
                final Function1<AffiliatesFormError, Unit> function1 = this.f209817b;
                final Function1<Boolean, Unit> function12 = this.f209818c;
                AffiliatesEditCollectionItemRequestInput affiliatesEditCollectionItemRequestInput = new AffiliatesEditCollectionItemRequestInput(c65650a.m205304w3(), AbstractC46506w0.INSTANCE.m146519c(pair != null ? (String) pair.m122971f() : null), value.getAffiliatesCollectionItem().getItemId());
                function1.invoke(null);
                c65650a.getAffliateProxy().m74282i(affiliatesEditCollectionItemRequestInput, new Function1() { // from class: mk1.k
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C52396l.a.m164807c(function12, function1, c65650a, (AbstractC76863d) obj);
                    }
                });
            }
        }
    }

    @NotNull
    /* renamed from: a */
    public static final InterfaceC1248d<Object> m164805a(C65650a c65650a, @NotNull Function1<? super AffiliatesFormError, Unit> onError, @NotNull Function1<? super Boolean, Unit> onLoad, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        Intrinsics.checkNotNullParameter(onError, "onError");
        Intrinsics.checkNotNullParameter(onLoad, "onLoad");
        interfaceC3048a.mo12271u(-1420946088);
        if ((i15 & 1) != 0) {
            c65650a = C60480o0.m188938a(interfaceC3048a, 0);
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1420946088, i14, -1, "com.eg.shareduicomponents.affiliate.managecollection.actions.button.affiliatesCollectionItemEditAction (AffiliatesCollectionItemEditAction.kt:18)");
        }
        a aVar = new a(c65650a, onError, onLoad);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return aVar;
    }
}
