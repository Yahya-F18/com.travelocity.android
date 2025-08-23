package e60;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ConditionArgument;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import e60.TripsUIItemCardMediaGalleryButton;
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

/* compiled from: TripsUIItemCardMediaGalleryButtonImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Le60/e2;", "Lma/a;", "Le60/z1;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Le60/z1;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Le60/z1;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: e60.e2 */
/* loaded from: classes16.dex */
public final class C24148e2 implements InterfaceC46460a<TripsUIItemCardMediaGalleryButton> {

    /* renamed from: a */
    @NotNull
    public static final C24148e2 f85327a = new C24148e2();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("analytics", "clickstreamAnalytics", IconElement.JSON_PROPERTY_ICON, ConditionArgument.JSON_PROPERTY_IDENTIFIER, "sheet");

    /* renamed from: c */
    public static final int f85329c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public TripsUIItemCardMediaGalleryButton fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        TripsUIItemCardMediaGalleryButton.Analytics analytics = null;
        TripsUIItemCardMediaGalleryButton.ClickstreamAnalytics clickstreamAnalytics = null;
        TripsUIItemCardMediaGalleryButton.Icon icon = null;
        String strFromJson = null;
        TripsUIItemCardMediaGalleryButton.Sheet sheet = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                analytics = (TripsUIItemCardMediaGalleryButton.Analytics) C46463b.m146339c(C24128a2.f85193a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                clickstreamAnalytics = (TripsUIItemCardMediaGalleryButton.ClickstreamAnalytics) C46463b.m146339c(C24133b2.f85208a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                icon = (TripsUIItemCardMediaGalleryButton.Icon) C46463b.m146339c(C24138c2.f85224a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 4) {
                    break;
                }
                sheet = (TripsUIItemCardMediaGalleryButton.Sheet) C46463b.m146339c(C24143d2.f85239a, true).fromJson(reader, customScalarAdapters);
            }
        }
        if (analytics == null) {
            C46471f.m146418a(reader, "analytics");
            throw new KotlinNothingValueException();
        }
        if (clickstreamAnalytics == null) {
            C46471f.m146418a(reader, "clickstreamAnalytics");
            throw new KotlinNothingValueException();
        }
        if (icon == null) {
            C46471f.m146418a(reader, IconElement.JSON_PROPERTY_ICON);
            throw new KotlinNothingValueException();
        }
        if (strFromJson == null) {
            C46471f.m146418a(reader, ConditionArgument.JSON_PROPERTY_IDENTIFIER);
            throw new KotlinNothingValueException();
        }
        if (sheet != null) {
            return new TripsUIItemCardMediaGalleryButton(analytics, clickstreamAnalytics, icon, strFromJson, sheet);
        }
        C46471f.m146418a(reader, "sheet");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull TripsUIItemCardMediaGalleryButton value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("analytics");
        C46463b.m146339c(C24128a2.f85193a, true).toJson(writer, customScalarAdapters, value.getAnalytics());
        writer.mo193593r0("clickstreamAnalytics");
        C46463b.m146339c(C24133b2.f85208a, true).toJson(writer, customScalarAdapters, value.getClickstreamAnalytics());
        writer.mo193593r0(IconElement.JSON_PROPERTY_ICON);
        C46463b.m146339c(C24138c2.f85224a, true).toJson(writer, customScalarAdapters, value.getIcon());
        writer.mo193593r0(ConditionArgument.JSON_PROPERTY_IDENTIFIER);
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getIdentifier());
        writer.mo193593r0("sheet");
        C46463b.m146339c(C24143d2.f85239a, true).toJson(writer, customScalarAdapters, value.getSheet());
    }
}
