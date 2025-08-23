package p587rx;

import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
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
import p587rx.APIPriceInsightsCardDisclaimerToolTip;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: APIPriceInsightsCardDisclaimerToolTipImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lrx/l1;", "Lma/a;", "Lrx/h1;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lrx/h1;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lrx/h1;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: rx.l1 */
/* loaded from: classes15.dex */
public final class C66489l1 implements InterfaceC46460a<APIPriceInsightsCardDisclaimerToolTip> {

    /* renamed from: a */
    @NotNull
    public static final C66489l1 f266495a = new C66489l1();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("__typename", Constants.HOTEL_FILTER_ACCESSIBILITY, "action", IconElement.JSON_PROPERTY_ICON);

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public APIPriceInsightsCardDisclaimerToolTip fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        APIPriceInsightsCardDisclaimerToolTip.Accessibility accessibility = null;
        APIPriceInsightsCardDisclaimerToolTip.Action action = null;
        APIPriceInsightsCardDisclaimerToolTip.Icon icon = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                accessibility = (APIPriceInsightsCardDisclaimerToolTip.Accessibility) C46463b.m146338b(C46463b.m146339c(C66505m1.f266530a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                action = (APIPriceInsightsCardDisclaimerToolTip.Action) C46463b.m146339c(C66521n1.f266582a, true).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 3) {
                    break;
                }
                icon = (APIPriceInsightsCardDisclaimerToolTip.Icon) C46463b.m146339c(C66536o1.f266629a, true).fromJson(reader, customScalarAdapters);
            }
        }
        if (strFromJson == null) {
            C46471f.m146418a(reader, "__typename");
            throw new KotlinNothingValueException();
        }
        if (action == null) {
            C46471f.m146418a(reader, "action");
            throw new KotlinNothingValueException();
        }
        if (icon != null) {
            return new APIPriceInsightsCardDisclaimerToolTip(strFromJson, accessibility, action, icon);
        }
        C46471f.m146418a(reader, IconElement.JSON_PROPERTY_ICON);
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull APIPriceInsightsCardDisclaimerToolTip value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
        writer.mo193593r0(Constants.HOTEL_FILTER_ACCESSIBILITY);
        C46463b.m146338b(C46463b.m146339c(C66505m1.f266530a, true)).toJson(writer, customScalarAdapters, value.getAccessibility());
        writer.mo193593r0("action");
        C46463b.m146339c(C66521n1.f266582a, true).toJson(writer, customScalarAdapters, value.getAction());
        writer.mo193593r0(IconElement.JSON_PROPERTY_ICON);
        C46463b.m146339c(C66536o1.f266629a, true).toJson(writer, customScalarAdapters, value.getIcon());
    }
}
