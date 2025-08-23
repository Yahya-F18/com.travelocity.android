package p485oo;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.CardElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.HeadingElement;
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
import md0.ku0;
import nd0.C54838xa;
import org.jetbrains.annotations.NotNull;
import p485oo.ExperimentalCardConfig;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: ExperimentalCardConfigImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Loo/m;", "Lma/a;", "Loo/l;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Loo/l;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Loo/l;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "fast-track_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: oo.m */
/* loaded from: classes14.dex */
public final class C58050m implements InterfaceC46460a<ExperimentalCardConfig> {

    /* renamed from: a */
    @NotNull
    public static final C58050m f230871a = new C58050m();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("border", "background", HeadingElement.JSON_PROPERTY_OVERFLOW, CardElement.JSON_PROPERTY_PADDED, "selected", "featuredHeader", "featuredImage", "link", "size");

    /* renamed from: c */
    public static final int f230873c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public ExperimentalCardConfig fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Boolean bool;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Boolean boolFromJson = null;
        Boolean boolFromJson2 = null;
        Boolean boolFromJson3 = null;
        String strFromJson = null;
        Boolean boolFromJson4 = null;
        ExperimentalCardConfig.FeaturedHeader featuredHeader = null;
        ExperimentalCardConfig.FeaturedImage featuredImage = null;
        ExperimentalCardConfig.Link link = null;
        ku0 ku0Var = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    boolFromJson = C46463b.f186412f.fromJson(reader, customScalarAdapters);
                    continue;
                case 1:
                    bool = boolFromJson2;
                    strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    boolFromJson2 = C46463b.f186412f.fromJson(reader, customScalarAdapters);
                    continue;
                case 3:
                    bool = boolFromJson2;
                    boolFromJson3 = C46463b.f186412f.fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    bool = boolFromJson2;
                    boolFromJson4 = C46463b.f186412f.fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    bool = boolFromJson2;
                    featuredHeader = (ExperimentalCardConfig.FeaturedHeader) C46463b.m146338b(C46463b.m146339c(C58056n.f230889a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    bool = boolFromJson2;
                    featuredImage = (ExperimentalCardConfig.FeaturedImage) C46463b.m146338b(C46463b.m146339c(C58062o.f230910a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    bool = boolFromJson2;
                    link = (ExperimentalCardConfig.Link) C46463b.m146338b(C46463b.m146339c(C58068p.f230965a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 8:
                    bool = boolFromJson2;
                    ku0Var = (ku0) C46463b.m146338b(C54838xa.f217238a).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    Boolean bool2 = boolFromJson2;
                    if (boolFromJson == null) {
                        C46471f.m146418a(reader, "border");
                        throw new KotlinNothingValueException();
                    }
                    Boolean bool3 = boolFromJson3;
                    boolean zBooleanValue = boolFromJson.booleanValue();
                    if (bool2 == null) {
                        C46471f.m146418a(reader, HeadingElement.JSON_PROPERTY_OVERFLOW);
                        throw new KotlinNothingValueException();
                    }
                    Boolean bool4 = boolFromJson4;
                    boolean zBooleanValue2 = bool2.booleanValue();
                    if (bool3 == null) {
                        C46471f.m146418a(reader, CardElement.JSON_PROPERTY_PADDED);
                        throw new KotlinNothingValueException();
                    }
                    boolean zBooleanValue3 = bool3.booleanValue();
                    if (bool4 != null) {
                        return new ExperimentalCardConfig(zBooleanValue, strFromJson, zBooleanValue2, zBooleanValue3, bool4.booleanValue(), featuredHeader, featuredImage, link, ku0Var);
                    }
                    C46471f.m146418a(reader, "selected");
                    throw new KotlinNothingValueException();
            }
            boolFromJson2 = bool;
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull ExperimentalCardConfig value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("border");
        InterfaceC46460a<Boolean> interfaceC46460a = C46463b.f186412f;
        interfaceC46460a.toJson(writer, customScalarAdapters, Boolean.valueOf(value.getBorder()));
        writer.mo193593r0("background");
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getBackground());
        writer.mo193593r0(HeadingElement.JSON_PROPERTY_OVERFLOW);
        interfaceC46460a.toJson(writer, customScalarAdapters, Boolean.valueOf(value.getOverflow()));
        writer.mo193593r0(CardElement.JSON_PROPERTY_PADDED);
        interfaceC46460a.toJson(writer, customScalarAdapters, Boolean.valueOf(value.getPadded()));
        writer.mo193593r0("selected");
        interfaceC46460a.toJson(writer, customScalarAdapters, Boolean.valueOf(value.getSelected()));
        writer.mo193593r0("featuredHeader");
        C46463b.m146338b(C46463b.m146339c(C58056n.f230889a, true)).toJson(writer, customScalarAdapters, value.getFeaturedHeader());
        writer.mo193593r0("featuredImage");
        C46463b.m146338b(C46463b.m146339c(C58062o.f230910a, true)).toJson(writer, customScalarAdapters, value.getFeaturedImage());
        writer.mo193593r0("link");
        C46463b.m146338b(C46463b.m146339c(C58068p.f230965a, true)).toJson(writer, customScalarAdapters, value.getLink());
        writer.mo193593r0("size");
        C46463b.m146338b(C54838xa.f217238a).toJson(writer, customScalarAdapters, value.getSize());
    }
}
