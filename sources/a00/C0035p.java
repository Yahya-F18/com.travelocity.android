package a00;

import a00.GuestImages;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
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
import md0.rf1;
import nd0.C54070cg;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: GuestImagesImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"La00/p;", "Lma/a;", "La00/f$i;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)La00/f$i;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;La00/f$i;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: a00.p */
/* loaded from: classes15.dex */
public final class C0035p implements InterfaceC46460a<GuestImages.Scrim> {

    /* renamed from: a */
    @NotNull
    public static final C0035p f112a = new C0035p();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("analytics", IconElement.JSON_PROPERTY_ICON, TextNodeElement.JSON_PROPERTY_TEXT, "type");

    /* renamed from: c */
    public static final int f114c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public GuestImages.Scrim fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String str = null;
        GuestImages.Icon icon = null;
        GuestImages.Text text = null;
        rf1 rf1VarFromJson = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                str = (String) C46463b.m146338b(C46463b.f186407a).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                icon = (GuestImages.Icon) C46463b.m146338b(C46463b.m146340d(C0029j.f94a, false, 1, null)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                text = (GuestImages.Text) C46463b.m146340d(C0036q.f115a, false, 1, null).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 3) {
                    break;
                }
                rf1VarFromJson = C54070cg.f216459a.fromJson(reader, customScalarAdapters);
            }
        }
        if (text == null) {
            C46471f.m146418a(reader, TextNodeElement.JSON_PROPERTY_TEXT);
            throw new KotlinNothingValueException();
        }
        if (rf1VarFromJson != null) {
            return new GuestImages.Scrim(str, icon, text, rf1VarFromJson);
        }
        C46471f.m146418a(reader, "type");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull GuestImages.Scrim value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("analytics");
        C46463b.m146338b(C46463b.f186407a).toJson(writer, customScalarAdapters, value.getAnalytics());
        writer.mo193593r0(IconElement.JSON_PROPERTY_ICON);
        C46463b.m146338b(C46463b.m146340d(C0029j.f94a, false, 1, null)).toJson(writer, customScalarAdapters, value.getIcon());
        writer.mo193593r0(TextNodeElement.JSON_PROPERTY_TEXT);
        C46463b.m146340d(C0036q.f115a, false, 1, null).toJson(writer, customScalarAdapters, value.getText());
        writer.mo193593r0("type");
        C54070cg.f216459a.toJson(writer, customScalarAdapters, value.getType());
    }
}
