package p321ij;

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
import md0.o82;
import nd0.C54258hk;
import org.jetbrains.annotations.NotNull;
import p293hj.ManagedBannerContentQuery;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: ManagedBannerContentQuery_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lij/g;", "Lma/a;", "Lhj/a$h;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lhj/a$h;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lhj/a$h;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "managed-banners_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ij.g */
/* loaded from: classes13.dex */
public final class C34711g implements InterfaceC46460a<ManagedBannerContentQuery.ManagedBannerContent> {

    /* renamed from: a */
    @NotNull
    public static final C34711g f132033a = new C34711g();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("contentTopic", "header", "subHeader", "description", "additionalInfo", "callToActions", "managedBannerTheme", "graphic", "revealActions");

    /* renamed from: c */
    public static final int f132035c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public ManagedBannerContentQuery.ManagedBannerContent fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        ManagedBannerContentQuery.Header header = null;
        ManagedBannerContentQuery.SubHeader subHeader = null;
        ManagedBannerContentQuery.Description description = null;
        ManagedBannerContentQuery.AdditionalInfo additionalInfo = null;
        ManagedBannerContentQuery.CallToActions callToActions = null;
        o82 o82Var = null;
        ManagedBannerContentQuery.Graphic graphic = null;
        ManagedBannerContentQuery.RevealActions revealActions = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    header = (ManagedBannerContentQuery.Header) C46463b.m146338b(C46463b.m146339c(C34710f.f132030a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    subHeader = (ManagedBannerContentQuery.SubHeader) C46463b.m146338b(C46463b.m146339c(C34716l.f132048a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    description = (ManagedBannerContentQuery.Description) C46463b.m146338b(C46463b.m146339c(C34708d.f132024a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    additionalInfo = (ManagedBannerContentQuery.AdditionalInfo) C46463b.m146338b(C46463b.m146339c(C34705a.f132015a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    callToActions = (ManagedBannerContentQuery.CallToActions) C46463b.m146338b(C46463b.m146339c(C34706b.f132018a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    o82Var = (o82) C46463b.m146338b(C54258hk.f216652a).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    graphic = (ManagedBannerContentQuery.Graphic) C46463b.m146338b(C46463b.m146339c(C34709e.f132027a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 8:
                    revealActions = (ManagedBannerContentQuery.RevealActions) C46463b.m146338b(C46463b.m146339c(C34715k.f132045a, true)).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (strFromJson != null) {
                        return new ManagedBannerContentQuery.ManagedBannerContent(strFromJson, header, subHeader, description, additionalInfo, callToActions, o82Var, graphic, revealActions);
                    }
                    C46471f.m146418a(reader, "contentTopic");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull ManagedBannerContentQuery.ManagedBannerContent value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("contentTopic");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getContentTopic());
        writer.mo193593r0("header");
        C46463b.m146338b(C46463b.m146339c(C34710f.f132030a, true)).toJson(writer, customScalarAdapters, value.getHeader());
        writer.mo193593r0("subHeader");
        C46463b.m146338b(C46463b.m146339c(C34716l.f132048a, true)).toJson(writer, customScalarAdapters, value.getSubHeader());
        writer.mo193593r0("description");
        C46463b.m146338b(C46463b.m146339c(C34708d.f132024a, true)).toJson(writer, customScalarAdapters, value.getDescription());
        writer.mo193593r0("additionalInfo");
        C46463b.m146338b(C46463b.m146339c(C34705a.f132015a, true)).toJson(writer, customScalarAdapters, value.getAdditionalInfo());
        writer.mo193593r0("callToActions");
        C46463b.m146338b(C46463b.m146339c(C34706b.f132018a, true)).toJson(writer, customScalarAdapters, value.getCallToActions());
        writer.mo193593r0("managedBannerTheme");
        C46463b.m146338b(C54258hk.f216652a).toJson(writer, customScalarAdapters, value.getManagedBannerTheme());
        writer.mo193593r0("graphic");
        C46463b.m146338b(C46463b.m146339c(C34709e.f132027a, true)).toJson(writer, customScalarAdapters, value.getGraphic());
        writer.mo193593r0("revealActions");
        C46463b.m146338b(C46463b.m146339c(C34715k.f132045a, true)).toJson(writer, customScalarAdapters, value.getRevealActions());
    }
}
