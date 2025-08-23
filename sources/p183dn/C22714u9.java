package p183dn;

import com.expedia.destination.navigation.ScreenKt;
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
import p183dn.WishlistToggle;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: WishlistToggleImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Ldn/u9;", "Lma/a;", "Ldn/p9;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Ldn/p9;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Ldn/p9;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: dn.u9 */
/* loaded from: classes14.dex */
public final class C22714u9 implements InterfaceC46460a<WishlistToggle> {

    /* renamed from: a */
    @NotNull
    public static final C22714u9 f78593a = new C22714u9();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("activeIcon", "inactiveIcon", "clickAnalytics", "impression", "isSaved", ScreenKt.TRAVEL_GUIDE_ARGUMENT_NAME);

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public WishlistToggle fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Boolean boolFromJson = null;
        WishlistToggle.ActiveIcon activeIcon = null;
        WishlistToggle.InactiveIcon inactiveIcon = null;
        WishlistToggle.ClickAnalytics clickAnalytics = null;
        WishlistToggle.Impression impression = null;
        String strFromJson = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                activeIcon = (WishlistToggle.ActiveIcon) C46463b.m146338b(C46463b.m146339c(C22670q9.f78416a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                inactiveIcon = (WishlistToggle.InactiveIcon) C46463b.m146338b(C46463b.m146339c(C22703t9.f78561a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                clickAnalytics = (WishlistToggle.ClickAnalytics) C46463b.m146339c(C22681r9.f78448a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                impression = (WishlistToggle.Impression) C46463b.m146339c(C22692s9.f78487a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 4) {
                boolFromJson = C46463b.f186412f.fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 5) {
                    break;
                }
                strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
            }
        }
        if (clickAnalytics == null) {
            C46471f.m146418a(reader, "clickAnalytics");
            throw new KotlinNothingValueException();
        }
        if (impression == null) {
            C46471f.m146418a(reader, "impression");
            throw new KotlinNothingValueException();
        }
        if (boolFromJson != null) {
            return new WishlistToggle(activeIcon, inactiveIcon, clickAnalytics, impression, boolFromJson.booleanValue(), strFromJson);
        }
        C46471f.m146418a(reader, "isSaved");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull WishlistToggle value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("activeIcon");
        C46463b.m146338b(C46463b.m146339c(C22670q9.f78416a, true)).toJson(writer, customScalarAdapters, value.getActiveIcon());
        writer.mo193593r0("inactiveIcon");
        C46463b.m146338b(C46463b.m146339c(C22703t9.f78561a, true)).toJson(writer, customScalarAdapters, value.getInactiveIcon());
        writer.mo193593r0("clickAnalytics");
        C46463b.m146339c(C22681r9.f78448a, true).toJson(writer, customScalarAdapters, value.getClickAnalytics());
        writer.mo193593r0("impression");
        C46463b.m146339c(C22692s9.f78487a, true).toJson(writer, customScalarAdapters, value.getImpression());
        writer.mo193593r0("isSaved");
        C46463b.f186412f.toJson(writer, customScalarAdapters, Boolean.valueOf(value.getIsSaved()));
        writer.mo193593r0(ScreenKt.TRAVEL_GUIDE_ARGUMENT_NAME);
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getPlaceId());
    }
}
