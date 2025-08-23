package pd0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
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
import md0.EnumC51124vm;
import nd0.C54203g2;
import od0.VideoExperienceCarousalQuery;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: VideoExperienceCarousalQuery_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lpd0/c;", "Lma/a;", "Lod0/a$c;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lod0/a$c;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lod0/a$c;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "one-graph-experience_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: pd0.c */
/* loaded from: classes17.dex */
public final class C59888c implements InterfaceC46460a<VideoExperienceCarousalQuery.Avatar> {

    /* renamed from: a */
    @NotNull
    public static final C59888c f238110a = new C59888c();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q(ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "border", IconElement.JSON_PROPERTY_ICON, "size", TextNodeElement.JSON_PROPERTY_TEXT);

    /* renamed from: c */
    public static final int f238112c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public VideoExperienceCarousalQuery.Avatar fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Boolean bool;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Boolean boolFromJson = null;
        VideoExperienceCarousalQuery.Image image = null;
        VideoExperienceCarousalQuery.Icon icon = null;
        EnumC51124vm enumC51124vm = null;
        String strFromJson = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                bool = boolFromJson;
                image = (VideoExperienceCarousalQuery.Image) C46463b.m146338b(C46463b.m146340d(C59918r.f238200a, false, 1, null)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                boolFromJson = C46463b.f186412f.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                bool = boolFromJson;
                icon = (VideoExperienceCarousalQuery.Icon) C46463b.m146338b(C46463b.m146340d(C59916q.f238194a, false, 1, null)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                bool = boolFromJson;
                enumC51124vm = (EnumC51124vm) C46463b.m146338b(C54203g2.f216596a).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 4) {
                    break;
                }
                bool = boolFromJson;
                strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
            }
            boolFromJson = bool;
        }
        Boolean bool2 = boolFromJson;
        if (bool2 != null) {
            return new VideoExperienceCarousalQuery.Avatar(image, bool2.booleanValue(), icon, enumC51124vm, strFromJson);
        }
        C46471f.m146418a(reader, "border");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull VideoExperienceCarousalQuery.Avatar value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0(ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG);
        C46463b.m146338b(C46463b.m146340d(C59918r.f238200a, false, 1, null)).toJson(writer, customScalarAdapters, value.getImage());
        writer.mo193593r0("border");
        C46463b.f186412f.toJson(writer, customScalarAdapters, Boolean.valueOf(value.getBorder()));
        writer.mo193593r0(IconElement.JSON_PROPERTY_ICON);
        C46463b.m146338b(C46463b.m146340d(C59916q.f238194a, false, 1, null)).toJson(writer, customScalarAdapters, value.getIcon());
        writer.mo193593r0("size");
        C46463b.m146338b(C54203g2.f216596a).toJson(writer, customScalarAdapters, value.getSize());
        writer.mo193593r0(TextNodeElement.JSON_PROPERTY_TEXT);
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getText());
    }
}
