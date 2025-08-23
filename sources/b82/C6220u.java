package b82;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.shareduicomponents.identity.common.AbstractC9312v0;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p191dw.RegulationsFooterBlock;
import p251fw.IdentityStandardLink;

/* compiled from: HorizontalLinksListProviderImpl.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\n¨\u0006\u000b"}, m122960d2 = {"Lb82/u;", "Lb82/t;", "Ldw/u8;", "regulationsFooterBlock", "<init>", "(Ldw/u8;)V", "", "Lcom/eg/shareduicomponents/identity/common/v0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "Ldw/u8;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: b82.u */
/* loaded from: classes19.dex */
public final class C6220u implements InterfaceC6218t {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final RegulationsFooterBlock regulationsFooterBlock;

    public C6220u(@NotNull RegulationsFooterBlock regulationsFooterBlock) {
        Intrinsics.checkNotNullParameter(regulationsFooterBlock, "regulationsFooterBlock");
        this.regulationsFooterBlock = regulationsFooterBlock;
    }

    @Override // b82.InterfaceC6218t
    @NotNull
    /* renamed from: a */
    public List<AbstractC9312v0> mo27434a() {
        IdentityStandardLink identityStandardLink;
        IdentityStandardLink identityStandardLink2;
        IdentityStandardLink identityStandardLink3;
        IdentityStandardLink identityStandardLink4;
        ArrayList arrayList = new ArrayList();
        RegulationsFooterBlock.ContactUs contactUs = this.regulationsFooterBlock.getContactUs();
        List<IdentityStandardLink.InteractionAnalytic> listM84067a = null;
        IdentityStandardLink.Link link = (contactUs == null || (identityStandardLink4 = contactUs.getIdentityStandardLink()) == null) ? null : identityStandardLink4.getLink();
        RegulationsFooterBlock.ContactUs contactUs2 = this.regulationsFooterBlock.getContactUs();
        arrayList.add(new AbstractC9312v0.LinkItem(link, (contactUs2 == null || (identityStandardLink3 = contactUs2.getIdentityStandardLink()) == null) ? null : identityStandardLink3.m84067a()));
        RegulationsFooterBlock.TraderInformation traderInformation = this.regulationsFooterBlock.getTraderInformation();
        String heading = traderInformation != null ? traderInformation.getHeading() : null;
        RegulationsFooterBlock.TraderInformation traderInformation2 = this.regulationsFooterBlock.getTraderInformation();
        RegulationsFooterBlock.EgdsSheet egdsSheet = traderInformation2 != null ? traderInformation2.getEgdsSheet() : null;
        RegulationsFooterBlock.TraderInformation traderInformation3 = this.regulationsFooterBlock.getTraderInformation();
        List<String> listM69132a = traderInformation3 != null ? traderInformation3.m69132a() : null;
        RegulationsFooterBlock.TraderInformation traderInformation4 = this.regulationsFooterBlock.getTraderInformation();
        arrayList.add(new AbstractC9312v0.SheetItem(heading, egdsSheet, listM69132a, traderInformation4 != null ? traderInformation4.m69135d() : null));
        RegulationsFooterBlock.DeleteData deleteData = this.regulationsFooterBlock.getDeleteData();
        IdentityStandardLink.Link link2 = (deleteData == null || (identityStandardLink2 = deleteData.getIdentityStandardLink()) == null) ? null : identityStandardLink2.getLink();
        RegulationsFooterBlock.DeleteData deleteData2 = this.regulationsFooterBlock.getDeleteData();
        if (deleteData2 != null && (identityStandardLink = deleteData2.getIdentityStandardLink()) != null) {
            listM84067a = identityStandardLink.m84067a();
        }
        arrayList.add(new AbstractC9312v0.LinkItem(link2, listM84067a));
        return arrayList;
    }
}
