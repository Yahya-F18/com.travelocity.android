package tl;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;
import tl.CarRecommendationCard;

/* compiled from: CarRecommendationCardImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Ltl/b6;", "Lma/a;", "Ltl/w4$d0;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Ltl/w4$d0;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Ltl/w4$d0;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tl.b6 */
/* loaded from: classes14.dex */
public final class C72924b6 implements InterfaceC46460a<CarRecommendationCard.OnDateTimeRecommendationCard> {

    /* renamed from: a */
    @NotNull
    public static final C72924b6 f294316a = new C72924b6();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q(IconElement.JSON_PROPERTY_ICON, TextNodeElement.JSON_PROPERTY_TEXT, "subText", "action");

    /* renamed from: c */
    public static final int f294318c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public CarRecommendationCard.OnDateTimeRecommendationCard fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        CarRecommendationCard.Icon1 icon1 = null;
        CarRecommendationCard.Text text = null;
        CarRecommendationCard.SubText subText = null;
        CarRecommendationCard.Action1 action1 = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                icon1 = (CarRecommendationCard.Icon1) C46463b.m146338b(C46463b.m146339c(C73103q5.f295125a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                text = (CarRecommendationCard.Text) C46463b.m146338b(C46463b.m146339c(C73080o6.f295033a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                subText = (CarRecommendationCard.SubText) C46463b.m146338b(C46463b.m146339c(C73044l6.f294825a, true)).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 3) {
                    return new CarRecommendationCard.OnDateTimeRecommendationCard(icon1, text, subText, action1);
                }
                action1 = (CarRecommendationCard.Action1) C46463b.m146338b(C46463b.m146339c(C73181x4.f295603a, true)).fromJson(reader, customScalarAdapters);
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull CarRecommendationCard.OnDateTimeRecommendationCard value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0(IconElement.JSON_PROPERTY_ICON);
        C46463b.m146338b(C46463b.m146339c(C73103q5.f295125a, true)).toJson(writer, customScalarAdapters, value.getIcon());
        writer.mo193593r0(TextNodeElement.JSON_PROPERTY_TEXT);
        C46463b.m146338b(C46463b.m146339c(C73080o6.f295033a, true)).toJson(writer, customScalarAdapters, value.getText());
        writer.mo193593r0("subText");
        C46463b.m146338b(C46463b.m146339c(C73044l6.f294825a, true)).toJson(writer, customScalarAdapters, value.getSubText());
        writer.mo193593r0("action");
        C46463b.m146338b(C46463b.m146339c(C73181x4.f295603a, true)).toJson(writer, customScalarAdapters, value.getAction());
    }
}
