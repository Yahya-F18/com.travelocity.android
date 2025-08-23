package p447nh;

import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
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
import p447nh.PhotosSocialInteractionElement;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: PhotosSocialInteractionElementImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lnh/i;", "Lma/a;", "Lnh/g;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lnh/g;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lnh/g;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "one-graph-experience_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: nh.i */
/* loaded from: classes13.dex */
public final class C55109i implements InterfaceC46460a<PhotosSocialInteractionElement> {

    /* renamed from: a */
    @NotNull
    public static final C55109i f218105a = new C55109i();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q(Constants.HOTEL_FILTER_ACCESSIBILITY, "analytics", "primaryIcon", "primaryText", "propertyId", "propertySearchCriteria");

    /* renamed from: c */
    public static final int f218107c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public PhotosSocialInteractionElement fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        PhotosSocialInteractionElement.Analytics analytics = null;
        PhotosSocialInteractionElement.PrimaryIcon primaryIcon = null;
        String strFromJson2 = null;
        String strFromJson3 = null;
        PhotosSocialInteractionElement.PropertySearchCriteria propertySearchCriteria = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                analytics = (PhotosSocialInteractionElement.Analytics) C46463b.m146338b(C46463b.m146339c(C55108h.f218102a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                primaryIcon = (PhotosSocialInteractionElement.PrimaryIcon) C46463b.m146340d(C55110j.f218108a, false, 1, null).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 4) {
                strFromJson3 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 5) {
                    break;
                }
                propertySearchCriteria = (PhotosSocialInteractionElement.PropertySearchCriteria) C46463b.m146338b(C46463b.m146339c(C55111k.f218111a, true)).fromJson(reader, customScalarAdapters);
            }
        }
        if (strFromJson == null) {
            C46471f.m146418a(reader, Constants.HOTEL_FILTER_ACCESSIBILITY);
            throw new KotlinNothingValueException();
        }
        if (primaryIcon == null) {
            C46471f.m146418a(reader, "primaryIcon");
            throw new KotlinNothingValueException();
        }
        if (strFromJson2 != null) {
            return new PhotosSocialInteractionElement(strFromJson, analytics, primaryIcon, strFromJson2, strFromJson3, propertySearchCriteria);
        }
        C46471f.m146418a(reader, "primaryText");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull PhotosSocialInteractionElement value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0(Constants.HOTEL_FILTER_ACCESSIBILITY);
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getAccessibility());
        writer.mo193593r0("analytics");
        C46463b.m146338b(C46463b.m146339c(C55108h.f218102a, true)).toJson(writer, customScalarAdapters, value.getAnalytics());
        writer.mo193593r0("primaryIcon");
        C46463b.m146340d(C55110j.f218108a, false, 1, null).toJson(writer, customScalarAdapters, value.getPrimaryIcon());
        writer.mo193593r0("primaryText");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getPrimaryText());
        writer.mo193593r0("propertyId");
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getPropertyId());
        writer.mo193593r0("propertySearchCriteria");
        C46463b.m146338b(C46463b.m146339c(C55111k.f218111a, true)).toJson(writer, customScalarAdapters, value.getPropertySearchCriteria());
    }
}
