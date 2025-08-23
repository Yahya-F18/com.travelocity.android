package nk1;

import ak1.InterfaceC1248d;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p378kc.AffiliatesCollectionDetailsSuccessResponse;
import p378kc.AffiliatesCollectionItem;
import p378kc.AffiliatesCollectionItemForm;
import pk1.C60480o0;
import rk1.C65650a;

/* compiled from: AffiliatesShowCollectionItemFormAction.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u001a\u001f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m122960d2 = {"Lrk1/a;", "collectionDetailViewModel", "Lak1/d;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lrk1/a;Landroidx/compose/runtime/a;II)Lak1/d;", "affiliate_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: nk1.c */
/* loaded from: classes18.dex */
public final class C55367c {

    /* compiled from: AffiliatesShowCollectionItemFormAction.kt */
    @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"nk1/c$a", "Lak1/d;", "", "data", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/Object;)V", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: nk1.c$a */
    public static final class a implements InterfaceC1248d<Object> {

        /* renamed from: a */
        public final /* synthetic */ C65650a f219227a;

        public a(C65650a c65650a) {
            this.f219227a = c65650a;
        }

        @Override // ak1.InterfaceC1248d
        /* renamed from: a */
        public void mo3800a(Object data) {
            AffiliatesCollectionItem affiliatesCollectionItem;
            AffiliatesCollectionItem.EditCollectionItemForm editCollectionItemForm;
            Intrinsics.checkNotNullParameter(data, "data");
            AffiliatesCollectionDetailsSuccessResponse.Item value = this.f219227a.m205302u3().getValue();
            AffiliatesCollectionItemForm affiliatesCollectionItemForm = (value == null || (affiliatesCollectionItem = value.getAffiliatesCollectionItem()) == null || (editCollectionItemForm = affiliatesCollectionItem.getEditCollectionItemForm()) == null) ? null : editCollectionItemForm.getAffiliatesCollectionItemForm();
            if (affiliatesCollectionItemForm != null) {
                this.f219227a.m205292S3(affiliatesCollectionItemForm);
            }
        }
    }

    @NotNull
    /* renamed from: a */
    public static final InterfaceC1248d<Object> m172455a(C65650a c65650a, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        interfaceC3048a.mo12271u(2092622839);
        if ((i15 & 1) != 0) {
            c65650a = C60480o0.m188938a(interfaceC3048a, 0);
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(2092622839, i14, -1, "com.eg.shareduicomponents.affiliate.managecollection.actions.menu.affiliatesShowCollectionItemFormAction (AffiliatesShowCollectionItemFormAction.kt:11)");
        }
        a aVar = new a(c65650a);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return aVar;
    }
}
