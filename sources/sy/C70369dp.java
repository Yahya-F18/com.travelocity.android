package sy;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46471f;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;
import sy.PropertySummaryHeader;

/* compiled from: PropertySummaryHeaderImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lsy/dp;", "Lma/a;", "Lsy/yo$d;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lsy/yo$d;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lsy/yo$d;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: sy.dp */
/* loaded from: classes15.dex */
public final class C70369dp implements InterfaceC46460a<PropertySummaryHeader.Summary> {

    /* renamed from: a */
    @NotNull
    public static final C70369dp f281924a = new C70369dp();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("id", "name", "latinAlphabetName", "tagline", "starRatingIcon", "overview", "featuredMessages");

    /* renamed from: c */
    public static final int f281926c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public PropertySummaryHeader.Summary fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        String strFromJson2 = null;
        String strFromJson3 = null;
        String strFromJson4 = null;
        PropertySummaryHeader.StarRatingIcon starRatingIcon = null;
        PropertySummaryHeader.Overview overview = null;
        List list = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    strFromJson3 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    strFromJson4 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    starRatingIcon = (PropertySummaryHeader.StarRatingIcon) C46463b.m146338b(C46463b.m146340d(C70333cp.f281781a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    overview = (PropertySummaryHeader.Overview) C46463b.m146338b(C46463b.m146339c(C70259ap.f281460a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C71186zo.f285272a, true))).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (strFromJson == null) {
                        C46471f.m146418a(reader, "id");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson2 == null) {
                        C46471f.m146418a(reader, "name");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson3 != null) {
                        return new PropertySummaryHeader.Summary(strFromJson, strFromJson2, strFromJson3, strFromJson4, starRatingIcon, overview, list);
                    }
                    C46471f.m146418a(reader, "latinAlphabetName");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull PropertySummaryHeader.Summary value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("id");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getId());
        writer.mo193593r0("name");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getName());
        writer.mo193593r0("latinAlphabetName");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getLatinAlphabetName());
        writer.mo193593r0("tagline");
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getTagline());
        writer.mo193593r0("starRatingIcon");
        C46463b.m146338b(C46463b.m146340d(C70333cp.f281781a, false, 1, null)).toJson(writer, customScalarAdapters, value.getStarRatingIcon());
        writer.mo193593r0("overview");
        C46463b.m146338b(C46463b.m146339c(C70259ap.f281460a, true)).toJson(writer, customScalarAdapters, value.getOverview());
        writer.mo193593r0("featuredMessages");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C71186zo.f285272a, true))).toJson(writer, customScalarAdapters, value.m222610a());
    }
}
