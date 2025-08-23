package p485oo;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.FigureElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ImageElement;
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
import md0.EnumC46996bm;
import md0.ru0;
import md0.su0;
import md0.tu0;
import md0.yt0;
import nd0.C54065cb;
import nd0.C54102db;
import nd0.C54138eb;
import nd0.C54801wa;
import nd0.C54903z1;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: ExperimentalImageImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Loo/m1;", "Lma/a;", "Loo/l1;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Loo/l1;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Loo/l1;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "fast-track_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: oo.m1 */
/* loaded from: classes14.dex */
public final class C58052m1 implements InterfaceC46460a<ExperimentalImage> {

    /* renamed from: a */
    @NotNull
    public static final C58052m1 f230877a = new C58052m1();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q(ImageElement.JSON_PROPERTY_ASPECT_RATIO, "aspectRatioV2", "description", FigureElement.JSON_PROPERTY_IMAGE_FIT, ImageElement.JSON_PROPERTY_LAZY_LOADING, "placeholder", "roundedCorner", "source", "useBlank");

    /* renamed from: c */
    public static final int f230879c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public ExperimentalImage fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Boolean bool;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Boolean boolFromJson = null;
        Boolean boolFromJson2 = null;
        EnumC46996bm enumC46996bm = null;
        yt0 yt0Var = null;
        String strFromJson = null;
        ru0 ru0VarFromJson = null;
        su0 su0VarFromJson = null;
        tu0 tu0VarFromJson = null;
        String strFromJson2 = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    bool = boolFromJson2;
                    enumC46996bm = (EnumC46996bm) C46463b.m146338b(C54903z1.f217303a).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    bool = boolFromJson2;
                    yt0Var = (yt0) C46463b.m146338b(C54801wa.f217201a).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    bool = boolFromJson2;
                    strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    bool = boolFromJson2;
                    ru0VarFromJson = C54065cb.f216454a.fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    bool = boolFromJson2;
                    su0VarFromJson = C54102db.f216492a.fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    boolFromJson = C46463b.f186412f.fromJson(reader, customScalarAdapters);
                    continue;
                case 6:
                    bool = boolFromJson2;
                    tu0VarFromJson = C54138eb.f216529a.fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    bool = boolFromJson2;
                    strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 8:
                    boolFromJson2 = C46463b.f186412f.fromJson(reader, customScalarAdapters);
                    continue;
                default:
                    Boolean bool2 = boolFromJson2;
                    if (ru0VarFromJson == null) {
                        C46471f.m146418a(reader, FigureElement.JSON_PROPERTY_IMAGE_FIT);
                        throw new KotlinNothingValueException();
                    }
                    if (su0VarFromJson == null) {
                        C46471f.m146418a(reader, ImageElement.JSON_PROPERTY_LAZY_LOADING);
                        throw new KotlinNothingValueException();
                    }
                    if (boolFromJson == null) {
                        C46471f.m146418a(reader, "placeholder");
                        throw new KotlinNothingValueException();
                    }
                    boolean zBooleanValue = boolFromJson.booleanValue();
                    if (tu0VarFromJson == null) {
                        C46471f.m146418a(reader, "roundedCorner");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson2 == null) {
                        C46471f.m146418a(reader, "source");
                        throw new KotlinNothingValueException();
                    }
                    if (bool2 != null) {
                        return new ExperimentalImage(enumC46996bm, yt0Var, strFromJson, ru0VarFromJson, su0VarFromJson, zBooleanValue, tu0VarFromJson, strFromJson2, bool2.booleanValue());
                    }
                    C46471f.m146418a(reader, "useBlank");
                    throw new KotlinNothingValueException();
            }
            boolFromJson2 = bool;
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull ExperimentalImage value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0(ImageElement.JSON_PROPERTY_ASPECT_RATIO);
        C46463b.m146338b(C54903z1.f217303a).toJson(writer, customScalarAdapters, value.getAspectRatio());
        writer.mo193593r0("aspectRatioV2");
        C46463b.m146338b(C54801wa.f217201a).toJson(writer, customScalarAdapters, value.getAspectRatioV2());
        writer.mo193593r0("description");
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getDescription());
        writer.mo193593r0(FigureElement.JSON_PROPERTY_IMAGE_FIT);
        C54065cb.f216454a.toJson(writer, customScalarAdapters, value.getImageFit());
        writer.mo193593r0(ImageElement.JSON_PROPERTY_LAZY_LOADING);
        C54102db.f216492a.toJson(writer, customScalarAdapters, value.getLazyLoading());
        writer.mo193593r0("placeholder");
        InterfaceC46460a<Boolean> interfaceC46460a = C46463b.f186412f;
        interfaceC46460a.toJson(writer, customScalarAdapters, Boolean.valueOf(value.getPlaceholder()));
        writer.mo193593r0("roundedCorner");
        C54138eb.f216529a.toJson(writer, customScalarAdapters, value.getRoundedCorner());
        writer.mo193593r0("source");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getSource());
        writer.mo193593r0("useBlank");
        interfaceC46460a.toJson(writer, customScalarAdapters, Boolean.valueOf(value.getUseBlank()));
    }
}
