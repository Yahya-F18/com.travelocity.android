package kotlin;

import ak1.InterfaceC1248d;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import ck1.AffiliatesAddRemoveInputData;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ek1.C24987b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.C52386b;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.AffiliatesPropertyContextInput;
import ok1.C57833a;
import org.jetbrains.annotations.NotNull;
import p317ic.AddOrRemoveAffiliatesCollectionItemMutation;
import p378kc.AffiliatesAddOrRemoveCollectionItemFailureResponse;
import p378kc.AffiliatesAddOrRemoveCollectionItemSuccessResponse;
import p378kc.AffiliatesAnalyticEvent;
import p378kc.AffiliatesFormError;
import p378kc.AffiliatesToast;
import pk1.C60480o0;
import rk1.C65650a;
import uk1.C75878a;
import uk1.InterfaceC75880c;
import uz2.AbstractC76863d;

/* compiled from: AffiliatesAddOrRemoveCollectionItemAction.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0003\u001aY\u0010\f\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\t0\b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0014\u0010\u0005\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00040\u0002H\u0007¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lrk1/a;", "collectionDetailViewModel", "Lkotlin/Function1;", "Lkc/bd;", "", "onError", "", "onLoad", "Lak1/d;", "Lkotlin/Pair;", "", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lrk1/a;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)Lak1/d;", "affiliate_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: mk1.b */
/* loaded from: classes18.dex */
public final class C52386b {

    /* compiled from: AffiliatesAddOrRemoveCollectionItemAction.kt */
    @Metadata(m122959d1 = {"\u0000/\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u0018\u0012\u0014\u0012\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00020\u0001J'\u0010\u0007\u001a\u00020\u00062\u0016\u0010\u0005\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\bR%\u0010\u0010\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n0\t8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m122960d2 = {"mk1/b$a", "Lak1/d;", "Lkotlin/Pair;", "", "", "data", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lkotlin/Pair;)V", "Luk1/c;", "", "Lkc/o2;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Luk1/c;", "getAffiliateCollectionEvents", "()Luk1/c;", "affiliateCollectionEvents", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: mk1.b$a */
    public static final class a implements InterfaceC1248d<Pair<? extends String, ? extends Object>> {

        /* renamed from: a, reason: from kotlin metadata */
        public final InterfaceC75880c<List<AffiliatesAnalyticEvent>> affiliateCollectionEvents;

        /* renamed from: b */
        public final /* synthetic */ Function1<AffiliatesFormError, Unit> f209786b;

        /* renamed from: c */
        public final /* synthetic */ C65650a f209787c;

        /* renamed from: d */
        public final /* synthetic */ Function1<Boolean, Unit> f209788d;

        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC3048a interfaceC3048a, Function1<? super AffiliatesFormError, Unit> function1, C65650a c65650a, Function1<? super Boolean, Unit> function12) {
            this.f209786b = function1;
            this.f209787c = c65650a;
            this.f209788d = function12;
            this.affiliateCollectionEvents = C75878a.m237693a(null, interfaceC3048a, 0, 1);
        }

        /* renamed from: d */
        public static final Unit m164787d(Function1 function1, Function1 function12, a aVar, C65650a c65650a, AbstractC76863d it) {
            AffiliatesAddOrRemoveCollectionItemFailureResponse.FormError formError;
            AffiliatesToast affiliatesToast;
            Intrinsics.checkNotNullParameter(it, "it");
            if (it instanceof AbstractC76863d.Success) {
                function1.invoke(Boolean.FALSE);
                AbstractC76863d.Success success = (AbstractC76863d.Success) it;
                AffiliatesAddOrRemoveCollectionItemSuccessResponse affiliatesAddOrRemoveCollectionItemSuccessResponse = ((AddOrRemoveAffiliatesCollectionItemMutation.Data) success.mo240752a()).getAddOrRemoveAffiliatesCollectionItem().getAffiliatesAddOrRemoveCollectionItemSuccessResponse();
                if (affiliatesAddOrRemoveCollectionItemSuccessResponse != null) {
                    InterfaceC75880c<List<AffiliatesAnalyticEvent>> interfaceC75880c = aVar.affiliateCollectionEvents;
                    List<AffiliatesAddOrRemoveCollectionItemSuccessResponse.ImpressionAnalytic> listM118207a = affiliatesAddOrRemoveCollectionItemSuccessResponse.m118207a();
                    ArrayList arrayList = new ArrayList(C41064g.m123540y(listM118207a, 10));
                    Iterator<T> it4 = listM118207a.iterator();
                    while (it4.hasNext()) {
                        arrayList.add(((AffiliatesAddOrRemoveCollectionItemSuccessResponse.ImpressionAnalytic) it4.next()).getAffiliatesAnalyticEvent());
                    }
                    interfaceC75880c.mo237696a(arrayList);
                    AffiliatesAddOrRemoveCollectionItemSuccessResponse.Toast toast = affiliatesAddOrRemoveCollectionItemSuccessResponse.getToast();
                    if (toast != null && (affiliatesToast = toast.getAffiliatesToast()) != null) {
                        c65650a.m205279F3();
                        c65650a.m205295V3(affiliatesToast);
                        c65650a.refreshPage();
                    }
                }
                AffiliatesAddOrRemoveCollectionItemFailureResponse affiliatesAddOrRemoveCollectionItemFailureResponse = ((AddOrRemoveAffiliatesCollectionItemMutation.Data) success.mo240752a()).getAddOrRemoveAffiliatesCollectionItem().getAffiliatesAddOrRemoveCollectionItemFailureResponse();
                function12.invoke((affiliatesAddOrRemoveCollectionItemFailureResponse == null || (formError = affiliatesAddOrRemoveCollectionItemFailureResponse.getFormError()) == null) ? null : formError.getAffiliatesFormError());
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
        public void mo3800a(Pair<String, ? extends Object> data) {
            Intrinsics.checkNotNullParameter(data, "data");
            if (data != null) {
                final Function1<AffiliatesFormError, Unit> function1 = this.f209786b;
                final C65650a c65650a = this.f209787c;
                final Function1<Boolean, Unit> function12 = this.f209788d;
                AffiliatesAddRemoveInputData affiliatesAddRemoveInputData = (AffiliatesAddRemoveInputData) data.m122971f();
                function1.invoke(null);
                C24987b affliateProxy = c65650a.getAffliateProxy();
                AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
                C24987b.m74274c(affliateProxy, companion.m146518b(new AffiliatesPropertyContextInput(companion.m146519c(data.m122970e()), null, 2, null)), affiliatesAddRemoveInputData.m34127b(), affiliatesAddRemoveInputData.m34126a(), null, null, new Function1() { // from class: mk1.a
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C52386b.a.m164787d(function12, function1, this, c65650a, (AbstractC76863d) obj);
                    }
                }, 24, null);
            }
        }
    }

    @NotNull
    /* renamed from: a */
    public static final InterfaceC1248d<Pair<String, Object>> m164785a(C65650a c65650a, @NotNull Function1<? super AffiliatesFormError, Unit> onError, @NotNull Function1<? super Boolean, Unit> onLoad, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        Intrinsics.checkNotNullParameter(onError, "onError");
        Intrinsics.checkNotNullParameter(onLoad, "onLoad");
        interfaceC3048a.mo12271u(-1537681268);
        if ((i15 & 1) != 0) {
            c65650a = C60480o0.m188938a(interfaceC3048a, 0);
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1537681268, i14, -1, "com.eg.shareduicomponents.affiliate.managecollection.actions.button.affiliatesAddOrRemoveCollectionItemAction (AffiliatesAddOrRemoveCollectionItemAction.kt:20)");
        }
        a aVar = new a(interfaceC3048a, onError, c65650a, onLoad);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return aVar;
    }
}
