package p214em;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.hotels.utils.HotelDetailConstants;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46471f;
import ma.InterfaceC46460a;
import md0.ez2;
import nd0.C54520op;
import org.jetbrains.annotations.NotNull;
import p214em.ProductVideoInfo;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: ProductVideoInfoImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lem/w;", "Lma/a;", "Lem/s;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lem/s;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lem/s;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: em.w */
/* loaded from: classes14.dex */
public final class C25147w implements InterfaceC46460a<ProductVideoInfo> {

    /* renamed from: a */
    @NotNull
    public static final C25147w f90440a = new C25147w();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("actions", "videoAnalytics", "caption", "creator", "videoDescription", HotelDetailConstants.LODGING_PDP_LOAD_VIEW_DURATION_KEY, "errorAnalytics", "resolutions", "thumbnail", "videoType");

    /* renamed from: c */
    public static final int f90442c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public ProductVideoInfo fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        List list = null;
        String str = null;
        ProductVideoInfo.Caption caption = null;
        ProductVideoInfo.Creator creator = null;
        ProductVideoInfo.VideoDescription videoDescription = null;
        String strFromJson = null;
        String str2 = null;
        List listFromJson = null;
        ProductVideoInfo.Thumbnail thumbnail = null;
        ez2 ez2Var = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C25135t.f90390a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    str = (String) C46463b.m146338b(C46463b.f186407a).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    caption = (ProductVideoInfo.Caption) C46463b.m146338b(C46463b.m146339c(C25139u.f90412a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    creator = (ProductVideoInfo.Creator) C46463b.m146338b(C46463b.m146339c(C25143v.f90428a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    videoDescription = (ProductVideoInfo.VideoDescription) C46463b.m146338b(C46463b.m146339c(C25159z.f90505a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    str2 = (String) C46463b.m146338b(C46463b.f186407a).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    listFromJson = C46463b.m146337a(C46463b.m146339c(C25151x.f90459a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 8:
                    thumbnail = (ProductVideoInfo.Thumbnail) C46463b.m146338b(C46463b.m146339c(C25155y.f90481a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 9:
                    ez2Var = (ez2) C46463b.m146338b(C54520op.f216920a).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (listFromJson != null) {
                        return new ProductVideoInfo(list, str, caption, creator, videoDescription, strFromJson, str2, listFromJson, thumbnail, ez2Var);
                    }
                    C46471f.m146418a(reader, "resolutions");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull ProductVideoInfo value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("actions");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C25135t.f90390a, true))).toJson(writer, customScalarAdapters, value.m74687a());
        writer.mo193593r0("videoAnalytics");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        C46463b.m146338b(interfaceC46460a).toJson(writer, customScalarAdapters, value.getVideoAnalytics());
        writer.mo193593r0("caption");
        C46463b.m146338b(C46463b.m146339c(C25139u.f90412a, true)).toJson(writer, customScalarAdapters, value.getCaption());
        writer.mo193593r0("creator");
        C46463b.m146338b(C46463b.m146339c(C25143v.f90428a, true)).toJson(writer, customScalarAdapters, value.getCreator());
        writer.mo193593r0("videoDescription");
        C46463b.m146338b(C46463b.m146339c(C25159z.f90505a, true)).toJson(writer, customScalarAdapters, value.getVideoDescription());
        writer.mo193593r0(HotelDetailConstants.LODGING_PDP_LOAD_VIEW_DURATION_KEY);
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getDuration());
        writer.mo193593r0("errorAnalytics");
        C46463b.m146338b(interfaceC46460a).toJson(writer, customScalarAdapters, value.getErrorAnalytics());
        writer.mo193593r0("resolutions");
        C46463b.m146337a(C46463b.m146339c(C25151x.f90459a, true)).toJson(writer, customScalarAdapters, value.m74692f());
        writer.mo193593r0("thumbnail");
        C46463b.m146338b(C46463b.m146339c(C25155y.f90481a, true)).toJson(writer, customScalarAdapters, value.getThumbnail());
        writer.mo193593r0("videoType");
        C46463b.m146338b(C54520op.f216920a).toJson(writer, customScalarAdapters, value.getVideoType());
    }
}
