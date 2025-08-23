package lt;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import lt.HelpArticleSearchBarContent;
import ma.C46463b;
import ma.C46466c0;
import ma.C46471f;
import ma.InterfaceC46460a;
import md0.EnumC46784am;
import nd0.C54866y1;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: HelpArticleSearchBarContentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Llt/a2;", "Lma/a;", "Llt/z1;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Llt/z1;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Llt/z1;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "help-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: lt.a2 */
/* loaded from: classes14.dex */
public final class C45152a2 implements InterfaceC46460a<HelpArticleSearchBarContent> {

    /* renamed from: a */
    @NotNull
    public static final C45152a2 f181427a = new C45152a2();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q(OTUXParamsKeys.OT_UX_SEARCH_BAR, "searchButton", "searchType", "waitMessage");

    /* renamed from: c */
    public static final int f181429c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public HelpArticleSearchBarContent fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        HelpArticleSearchBarContent.SearchBar searchBar = null;
        HelpArticleSearchBarContent.SearchButton searchButton = null;
        EnumC46784am enumC46784amFromJson = null;
        String strFromJson = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                searchBar = (HelpArticleSearchBarContent.SearchBar) C46463b.m146339c(C45157b2.f181442a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                searchButton = (HelpArticleSearchBarContent.SearchButton) C46463b.m146339c(C45162c2.f181457a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                enumC46784amFromJson = C54866y1.f217266a.fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 3) {
                    break;
                }
                strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
            }
        }
        if (searchBar == null) {
            C46471f.m146418a(reader, OTUXParamsKeys.OT_UX_SEARCH_BAR);
            throw new KotlinNothingValueException();
        }
        if (searchButton == null) {
            C46471f.m146418a(reader, "searchButton");
            throw new KotlinNothingValueException();
        }
        if (enumC46784amFromJson != null) {
            return new HelpArticleSearchBarContent(searchBar, searchButton, enumC46784amFromJson, strFromJson);
        }
        C46471f.m146418a(reader, "searchType");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull HelpArticleSearchBarContent value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0(OTUXParamsKeys.OT_UX_SEARCH_BAR);
        C46463b.m146339c(C45157b2.f181442a, true).toJson(writer, customScalarAdapters, value.getSearchBar());
        writer.mo193593r0("searchButton");
        C46463b.m146339c(C45162c2.f181457a, true).toJson(writer, customScalarAdapters, value.getSearchButton());
        writer.mo193593r0("searchType");
        C54866y1.f217266a.toJson(writer, customScalarAdapters, value.getSearchType());
        writer.mo193593r0("waitMessage");
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getWaitMessage());
    }
}
