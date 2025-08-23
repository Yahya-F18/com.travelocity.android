package tl;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46487n;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;
import tl.CarRecommendationCard;

/* compiled from: CarRecommendationCardImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Ltl/j5;", "Lma/a;", "Ltl/w4;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Ltl/w4;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Ltl/w4;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tl.j5 */
/* loaded from: classes14.dex */
public final class C73019j5 implements InterfaceC46460a<CarRecommendationCard> {

    /* renamed from: a */
    @NotNull
    public static final C73019j5 f294743a = new C73019j5();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("__typename", IconElement.JSON_PROPERTY_ICON, "action");

    /* renamed from: c */
    public static final int f294745c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public CarRecommendationCard fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        CarRecommendationCard.OnDateTimeRecommendationCard onDateTimeRecommendationCardFromJson;
        CarRecommendationCard.OnLocationRecommendationCard onLocationRecommendationCardFromJson;
        CarRecommendationCard.OnPartnerRecommendationCard onPartnerRecommendationCardFromJson;
        CarRecommendationCard.OnAlternateRecommendationCard onAlternateRecommendationCardFromJson;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        CarRecommendationCard.OnLimitedResultMessageOnRecommendationCard onLimitedResultMessageOnRecommendationCardFromJson = null;
        String strFromJson = null;
        CarRecommendationCard.Icon icon = null;
        CarRecommendationCard.Action action = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                icon = (CarRecommendationCard.Icon) C46463b.m146338b(C46463b.m146339c(C73160v5.f295392a, true)).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 2) {
                    break;
                }
                action = (CarRecommendationCard.Action) C46463b.m146338b(C46463b.m146339c(C72935c5.f294401a, true)).fromJson(reader, customScalarAdapters);
            }
        }
        if (strFromJson == null) {
            throw new IllegalStateException("__typename was not found");
        }
        if (C46487n.m146445c(C46487n.m146453k("DateTimeRecommendationCard"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            onDateTimeRecommendationCardFromJson = C72924b6.f294316a.fromJson(reader, customScalarAdapters);
        } else {
            onDateTimeRecommendationCardFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("LocationRecommendationCard"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            onLocationRecommendationCardFromJson = C72948d6.f294476a.fromJson(reader, customScalarAdapters);
        } else {
            onLocationRecommendationCardFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("PartnerRecommendationCard"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            onPartnerRecommendationCardFromJson = C72960e6.f294521a.fromJson(reader, customScalarAdapters);
        } else {
            onPartnerRecommendationCardFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("AlternateRecommendationCard"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            onAlternateRecommendationCardFromJson = C72912a6.f294280a.fromJson(reader, customScalarAdapters);
        } else {
            onAlternateRecommendationCardFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("LimitedResultMessageOnRecommendationCard"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            onLimitedResultMessageOnRecommendationCardFromJson = C72936c6.f294404a.fromJson(reader, customScalarAdapters);
        }
        return new CarRecommendationCard(strFromJson, icon, action, onDateTimeRecommendationCardFromJson, onLocationRecommendationCardFromJson, onPartnerRecommendationCardFromJson, onAlternateRecommendationCardFromJson, onLimitedResultMessageOnRecommendationCardFromJson);
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull CarRecommendationCard value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
        writer.mo193593r0(IconElement.JSON_PROPERTY_ICON);
        C46463b.m146338b(C46463b.m146339c(C73160v5.f295392a, true)).toJson(writer, customScalarAdapters, value.getIcon());
        writer.mo193593r0("action");
        C46463b.m146338b(C46463b.m146339c(C72935c5.f294401a, true)).toJson(writer, customScalarAdapters, value.getAction());
        if (value.getOnDateTimeRecommendationCard() != null) {
            C72924b6.f294316a.toJson(writer, customScalarAdapters, value.getOnDateTimeRecommendationCard());
        }
        if (value.getOnLocationRecommendationCard() != null) {
            C72948d6.f294476a.toJson(writer, customScalarAdapters, value.getOnLocationRecommendationCard());
        }
        if (value.getOnPartnerRecommendationCard() != null) {
            C72960e6.f294521a.toJson(writer, customScalarAdapters, value.getOnPartnerRecommendationCard());
        }
        if (value.getOnAlternateRecommendationCard() != null) {
            C72912a6.f294280a.toJson(writer, customScalarAdapters, value.getOnAlternateRecommendationCard());
        }
        if (value.getOnLimitedResultMessageOnRecommendationCard() != null) {
            C72936c6.f294404a.toJson(writer, customScalarAdapters, value.getOnLimitedResultMessageOnRecommendationCard());
        }
    }
}
