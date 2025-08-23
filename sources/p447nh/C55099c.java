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
import p447nh.LikeSocialInteractionElement;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: LikeSocialInteractionElementImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lnh/c;", "Lma/a;", "Lnh/a;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lnh/a;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lnh/a;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "one-graph-experience_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: nh.c */
/* loaded from: classes13.dex */
public final class C55099c implements InterfaceC46460a<LikeSocialInteractionElement> {

    /* renamed from: a */
    @NotNull
    public static final C55099c f218065a = new C55099c();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q(Constants.HOTEL_FILTER_ACCESSIBILITY, "count", "isSelected", "likeActionAnalytics", "unlikeActionAnalytics", "primaryIcon", "selectedIcon");

    /* renamed from: c */
    public static final int f218067c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public LikeSocialInteractionElement fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Boolean bool;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Boolean boolFromJson = null;
        String strFromJson = null;
        Integer numFromJson = null;
        LikeSocialInteractionElement.LikeActionAnalytics likeActionAnalytics = null;
        LikeSocialInteractionElement.UnlikeActionAnalytics unlikeActionAnalytics = null;
        LikeSocialInteractionElement.PrimaryIcon primaryIcon = null;
        LikeSocialInteractionElement.SelectedIcon selectedIcon = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    bool = boolFromJson;
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    bool = boolFromJson;
                    numFromJson = C46463b.f186417k.fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    boolFromJson = C46463b.f186412f.fromJson(reader, customScalarAdapters);
                    continue;
                case 3:
                    bool = boolFromJson;
                    likeActionAnalytics = (LikeSocialInteractionElement.LikeActionAnalytics) C46463b.m146338b(C46463b.m146339c(C55097b.f218059a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    bool = boolFromJson;
                    unlikeActionAnalytics = (LikeSocialInteractionElement.UnlikeActionAnalytics) C46463b.m146338b(C46463b.m146339c(C55105f.f218083a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    bool = boolFromJson;
                    primaryIcon = (LikeSocialInteractionElement.PrimaryIcon) C46463b.m146340d(C55101d.f218071a, false, 1, null).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    bool = boolFromJson;
                    selectedIcon = (LikeSocialInteractionElement.SelectedIcon) C46463b.m146338b(C46463b.m146340d(C55103e.f218077a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    Boolean bool2 = boolFromJson;
                    if (strFromJson == null) {
                        C46471f.m146418a(reader, Constants.HOTEL_FILTER_ACCESSIBILITY);
                        throw new KotlinNothingValueException();
                    }
                    if (bool2 == null) {
                        C46471f.m146418a(reader, "isSelected");
                        throw new KotlinNothingValueException();
                    }
                    boolean zBooleanValue = bool2.booleanValue();
                    if (primaryIcon != null) {
                        return new LikeSocialInteractionElement(strFromJson, numFromJson, zBooleanValue, likeActionAnalytics, unlikeActionAnalytics, primaryIcon, selectedIcon);
                    }
                    C46471f.m146418a(reader, "primaryIcon");
                    throw new KotlinNothingValueException();
            }
            boolFromJson = bool;
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull LikeSocialInteractionElement value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0(Constants.HOTEL_FILTER_ACCESSIBILITY);
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getAccessibility());
        writer.mo193593r0("count");
        C46463b.f186417k.toJson(writer, customScalarAdapters, value.getCount());
        writer.mo193593r0("isSelected");
        C46463b.f186412f.toJson(writer, customScalarAdapters, Boolean.valueOf(value.getIsSelected()));
        writer.mo193593r0("likeActionAnalytics");
        C46463b.m146338b(C46463b.m146339c(C55097b.f218059a, true)).toJson(writer, customScalarAdapters, value.getLikeActionAnalytics());
        writer.mo193593r0("unlikeActionAnalytics");
        C46463b.m146338b(C46463b.m146339c(C55105f.f218083a, true)).toJson(writer, customScalarAdapters, value.getUnlikeActionAnalytics());
        writer.mo193593r0("primaryIcon");
        C46463b.m146340d(C55101d.f218071a, false, 1, null).toJson(writer, customScalarAdapters, value.getPrimaryIcon());
        writer.mo193593r0("selectedIcon");
        C46463b.m146338b(C46463b.m146340d(C55103e.f218077a, false, 1, null)).toJson(writer, customScalarAdapters, value.getSelectedIcon());
    }
}
