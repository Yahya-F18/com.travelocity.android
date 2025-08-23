package bt1;

import at1.AbstractC5388a;
import bt1.InterfaceC7001a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.clickstream.Event;
import e51.OnekeyCreditCardShowMoreSelected;
import f51.OnekeyCreditCardTermsSelected;
import h51.OnekeyCreditCardWellsFargoSelected;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import s41.OnekeyCreditCardBenefitsSelected;
import t41.AdditionalContext;
import t41.Experience;
import t41.OnekeyCreditCardCheckNowSelected;
import t41.UserInterface;
import u41.OnekeyCreditCardDisclosureSelected;
import v41.Article;
import v41.OnekeyCreditCardFaqArticleSelected;
import w41.OnekeyCreditCardFaqPresented;
import x41.OnekeyCreditCardInfoSelected;
import zs1.InterfaceC88499a;

/* compiled from: PillarPageClickstreamEventFactory.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lbt1/b;", "Lat1/a;", "<init>", "()V", "Lzs1/a;", "analyticsEvent", "Lcom/eg/clickstream/Event;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lzs1/a;)Lcom/eg/clickstream/Event;", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: bt1.b */
/* loaded from: classes18.dex */
public final class C7002b extends AbstractC5388a {
    @Override // at1.AbstractC5388a
    /* renamed from: a */
    public Event mo25082a(@NotNull InterfaceC88499a analyticsEvent) {
        Intrinsics.checkNotNullParameter(analyticsEvent, "analyticsEvent");
        if (analyticsEvent instanceof InterfaceC7001a.CheckNowSelected) {
            InterfaceC7001a.CheckNowSelected checkNowSelected = (InterfaceC7001a.CheckNowSelected) analyticsEvent;
            return new OnekeyCreditCardCheckNowSelected(new t41.Event(null, null, null, checkNowSelected.getActionLocation(), null, 23, null), new Experience(checkNowSelected.m29849c()), new AdditionalContext(new UserInterface(checkNowSelected.getComponentElementName())));
        }
        if (analyticsEvent instanceof InterfaceC7001a.i) {
            InterfaceC7001a.i iVar = (InterfaceC7001a.i) analyticsEvent;
            return new OnekeyCreditCardTermsSelected(new f51.Event(null, null, null, iVar.m29865a(), null, 23, null), new f51.Experience(iVar.m29866b()));
        }
        if (analyticsEvent instanceof InterfaceC7001a.a) {
            InterfaceC7001a.a aVar = (InterfaceC7001a.a) analyticsEvent;
            return new OnekeyCreditCardBenefitsSelected(new s41.Event(null, null, null, aVar.m29845a(), null, 23, null), new s41.Experience(aVar.m29846b()));
        }
        if (analyticsEvent instanceof InterfaceC7001a.InfoSelected) {
            InterfaceC7001a.InfoSelected infoSelected = (InterfaceC7001a.InfoSelected) analyticsEvent;
            return new OnekeyCreditCardInfoSelected(new x41.Event(null, null, null, infoSelected.m29860a(), null, 23, null), new x41.Experience(infoSelected.m29862c()), new x41.AdditionalContext(new x41.UserInterface(infoSelected.getComponentElementName())));
        }
        if (analyticsEvent instanceof InterfaceC7001a.DisclosureSelected) {
            InterfaceC7001a.DisclosureSelected disclosureSelected = (InterfaceC7001a.DisclosureSelected) analyticsEvent;
            return new OnekeyCreditCardDisclosureSelected(new u41.Event(null, null, null, disclosureSelected.m29852a(), null, 23, null), new u41.Experience(disclosureSelected.m29854c()), new u41.AdditionalContext(new u41.UserInterface(disclosureSelected.getComponentElementName())));
        }
        if (analyticsEvent instanceof InterfaceC7001a.f) {
            InterfaceC7001a.f fVar = (InterfaceC7001a.f) analyticsEvent;
            return new OnekeyCreditCardFaqPresented(new w41.Event(null, null, null, fVar.m29858a(), null, 23, null), new w41.Experience(fVar.m29859b()));
        }
        if (analyticsEvent instanceof InterfaceC7001a.FaqArticleSelected) {
            InterfaceC7001a.FaqArticleSelected faqArticleSelected = (InterfaceC7001a.FaqArticleSelected) analyticsEvent;
            return new OnekeyCreditCardFaqArticleSelected(new v41.Event(null, null, null, faqArticleSelected.m29855a(), null, 23, null), new v41.Experience(faqArticleSelected.m29857c()), new Article(faqArticleSelected.getArticleName()));
        }
        if (analyticsEvent instanceof InterfaceC7001a.j) {
            InterfaceC7001a.j jVar = (InterfaceC7001a.j) analyticsEvent;
            return new OnekeyCreditCardWellsFargoSelected(new h51.Event(null, null, null, jVar.m29867a(), null, 23, null), new h51.Experience(jVar.m29868b()));
        }
        if (!(analyticsEvent instanceof InterfaceC7001a.ShowMoreSelected)) {
            return null;
        }
        InterfaceC7001a.ShowMoreSelected showMoreSelected = (InterfaceC7001a.ShowMoreSelected) analyticsEvent;
        return new OnekeyCreditCardShowMoreSelected(new e51.Event(null, null, null, showMoreSelected.m29863a(), null, 23, null), new e51.Experience(showMoreSelected.m29864b()), null, 4, null);
    }
}
