package nk1;

import ak1.InterfaceC1248d;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p378kc.AffiliatesCollectionDetailsSuccessResponse;
import p378kc.AffiliatesDialog;
import p378kc.AffiliatesSetCollectionVisibilityAction;
import pk1.C60480o0;
import rk1.C65650a;

/* compiled from: AffiliatesSetCollectionVisibilityAction.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m122960d2 = {"Lrk1/a;", "collectionDetailViewModel", "Lak1/d;", "Lkc/jm;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lrk1/a;Landroidx/compose/runtime/a;II)Lak1/d;", "affiliate_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: nk1.a */
/* loaded from: classes18.dex */
public final class C55365a {

    /* compiled from: AffiliatesSetCollectionVisibilityAction.kt */
    @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"nk1/a$a", "Lak1/d;", "Lkc/jm;", "affiliatesSetCollectionVisibilityAction", "", "b", "(Lkc/jm;)V", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: nk1.a$a */
    public static final class a implements InterfaceC1248d<AffiliatesSetCollectionVisibilityAction> {

        /* renamed from: a */
        public final /* synthetic */ C65650a f219225a;

        public a(C65650a c65650a) {
            this.f219225a = c65650a;
        }

        @Override // ak1.InterfaceC1248d
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo3800a(AffiliatesSetCollectionVisibilityAction affiliatesSetCollectionVisibilityAction) {
            AffiliatesCollectionDetailsSuccessResponse.VisibilityInterstitial visibilityInterstitial;
            List<AffiliatesCollectionDetailsSuccessResponse.VisibilityTypeToConfirmDialogMap> listM119973b;
            Object next;
            AffiliatesCollectionDetailsSuccessResponse.Value value;
            Intrinsics.checkNotNullParameter(affiliatesSetCollectionVisibilityAction, "affiliatesSetCollectionVisibilityAction");
            AffiliatesCollectionDetailsSuccessResponse value2 = this.f219225a.m205300s3().getValue();
            AffiliatesDialog affiliatesDialog = null;
            if (value2 != null && (visibilityInterstitial = value2.getVisibilityInterstitial()) != null && (listM119973b = visibilityInterstitial.m119973b()) != null) {
                Iterator<T> it = listM119973b.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    } else {
                        next = it.next();
                        if (Intrinsics.m123810e(((AffiliatesCollectionDetailsSuccessResponse.VisibilityTypeToConfirmDialogMap) next).getKey(), affiliatesSetCollectionVisibilityAction.getVisibilityType())) {
                            break;
                        }
                    }
                }
                AffiliatesCollectionDetailsSuccessResponse.VisibilityTypeToConfirmDialogMap visibilityTypeToConfirmDialogMap = (AffiliatesCollectionDetailsSuccessResponse.VisibilityTypeToConfirmDialogMap) next;
                if (visibilityTypeToConfirmDialogMap != null && (value = visibilityTypeToConfirmDialogMap.getValue()) != null) {
                    affiliatesDialog = value.getAffiliatesDialog();
                }
            }
            if (affiliatesDialog != null) {
                this.f219225a.m205289P3(affiliatesDialog);
            }
        }
    }

    @NotNull
    /* renamed from: a */
    public static final InterfaceC1248d<AffiliatesSetCollectionVisibilityAction> m172451a(C65650a c65650a, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        interfaceC3048a.mo12271u(1140160511);
        if ((i15 & 1) != 0) {
            c65650a = C60480o0.m188938a(interfaceC3048a, 0);
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(1140160511, i14, -1, "com.eg.shareduicomponents.affiliate.managecollection.actions.menu.affiliatesSetCollectionVisibilityAction (AffiliatesSetCollectionVisibilityAction.kt:12)");
        }
        a aVar = new a(c65650a);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return aVar;
    }
}
