package lt;

import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import lt.ArticleByIDContent;
import ma.C46463b;
import ma.C46466c0;
import ma.C46471f;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: ArticleByIDContentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Llt/j;", "Lma/a;", "Llt/i;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Llt/i;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Llt/i;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "help-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: lt.j */
/* loaded from: classes14.dex */
public final class C45194j implements InterfaceC46460a<ArticleByIDContent> {

    /* renamed from: a */
    @NotNull
    public static final C45194j f181617a = new C45194j();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q(Constants.DEEPLINK_CATEGORIES_KEY, "heading", "helpArticleContent", "moreAboutCategory", "productTitle", "productId", "helpArticleClickStreamAnalytics");

    /* renamed from: c */
    public static final int f181619c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public ArticleByIDContent fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        List list = null;
        ArticleByIDContent.Heading heading = null;
        ArticleByIDContent.HelpArticleContent helpArticleContent = null;
        String strFromJson = null;
        String strFromJson2 = null;
        String strFromJson3 = null;
        ArticleByIDContent.HelpArticleClickStreamAnalytics helpArticleClickStreamAnalytics = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C45199k.f181642a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    heading = (ArticleByIDContent.Heading) C46463b.m146339c(C45204l.f181657a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    helpArticleContent = (ArticleByIDContent.HelpArticleContent) C46463b.m146338b(C46463b.m146340d(C45213n.f181700a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    strFromJson3 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    helpArticleClickStreamAnalytics = (ArticleByIDContent.HelpArticleClickStreamAnalytics) C46463b.m146339c(C45209m.f181674a, true).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (heading == null) {
                        C46471f.m146418a(reader, "heading");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson2 == null) {
                        C46471f.m146418a(reader, "productTitle");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson3 == null) {
                        C46471f.m146418a(reader, "productId");
                        throw new KotlinNothingValueException();
                    }
                    if (helpArticleClickStreamAnalytics != null) {
                        return new ArticleByIDContent(list, heading, helpArticleContent, strFromJson, strFromJson2, strFromJson3, helpArticleClickStreamAnalytics);
                    }
                    C46471f.m146418a(reader, "helpArticleClickStreamAnalytics");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull ArticleByIDContent value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0(Constants.DEEPLINK_CATEGORIES_KEY);
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C45199k.f181642a, true))).toJson(writer, customScalarAdapters, value.m142671a());
        writer.mo193593r0("heading");
        C46463b.m146339c(C45204l.f181657a, true).toJson(writer, customScalarAdapters, value.getHeading());
        writer.mo193593r0("helpArticleContent");
        C46463b.m146338b(C46463b.m146340d(C45213n.f181700a, false, 1, null)).toJson(writer, customScalarAdapters, value.getHelpArticleContent());
        writer.mo193593r0("moreAboutCategory");
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getMoreAboutCategory());
        writer.mo193593r0("productTitle");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getProductTitle());
        writer.mo193593r0("productId");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getProductId());
        writer.mo193593r0("helpArticleClickStreamAnalytics");
        C46463b.m146339c(C45209m.f181674a, true).toJson(writer, customScalarAdapters, value.getHelpArticleClickStreamAnalytics());
    }
}
