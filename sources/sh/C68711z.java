package sh;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import java.io.IOException;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46471f;
import ma.C46496r0;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;
import sh.LoyaltySaveYourWayBannerCard;

/* compiled from: LoyaltySaveYourWayBannerCardImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lsh/z;", "Lma/a;", "Lsh/u;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lsh/u;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lsh/u;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: sh.z */
/* loaded from: classes13.dex */
public final class C68711z implements InterfaceC46460a<LoyaltySaveYourWayBannerCard> {

    /* renamed from: a */
    @NotNull
    public static final C68711z f275385a = new C68711z();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("financialAdjustmentId", "heading", PillElement.JSON_PROPERTY_LABEL, "graphic", "dialogAction", "egdsRadioGroup", "egClickStreamAnalytics");

    /* renamed from: c */
    public static final int f275387c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public LoyaltySaveYourWayBannerCard fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        String strFromJson2 = null;
        String strFromJson3 = null;
        LoyaltySaveYourWayBannerCard.Graphic graphic = null;
        LoyaltySaveYourWayBannerCard.DialogAction dialogAction = null;
        LoyaltySaveYourWayBannerCard.EgdsRadioGroup egdsRadioGroup = null;
        LoyaltySaveYourWayBannerCard.EgClickStreamAnalytics egClickStreamAnalytics = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    strFromJson3 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    graphic = (LoyaltySaveYourWayBannerCard.Graphic) C46463b.m146338b(C46463b.m146339c(C68710y.f275382a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    dialogAction = (LoyaltySaveYourWayBannerCard.DialogAction) C46463b.m146338b(C46463b.m146339c(C68707v.f275373a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    egdsRadioGroup = (LoyaltySaveYourWayBannerCard.EgdsRadioGroup) C46463b.m146339c(C68709x.f275379a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    egClickStreamAnalytics = (LoyaltySaveYourWayBannerCard.EgClickStreamAnalytics) C46463b.m146338b(C46463b.m146339c(C68708w.f275376a, true)).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (strFromJson == null) {
                        C46471f.m146418a(reader, "financialAdjustmentId");
                        throw new KotlinNothingValueException();
                    }
                    if (egdsRadioGroup != null) {
                        return new LoyaltySaveYourWayBannerCard(strFromJson, strFromJson2, strFromJson3, graphic, dialogAction, egdsRadioGroup, egClickStreamAnalytics);
                    }
                    C46471f.m146418a(reader, "egdsRadioGroup");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull LoyaltySaveYourWayBannerCard value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("financialAdjustmentId");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getFinancialAdjustmentId());
        writer.mo193593r0("heading");
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getHeading());
        writer.mo193593r0(PillElement.JSON_PROPERTY_LABEL);
        c46496r0.toJson(writer, customScalarAdapters, value.getLabel());
        writer.mo193593r0("graphic");
        C46463b.m146338b(C46463b.m146339c(C68710y.f275382a, true)).toJson(writer, customScalarAdapters, value.getGraphic());
        writer.mo193593r0("dialogAction");
        C46463b.m146338b(C46463b.m146339c(C68707v.f275373a, true)).toJson(writer, customScalarAdapters, value.getDialogAction());
        writer.mo193593r0("egdsRadioGroup");
        C46463b.m146339c(C68709x.f275379a, true).toJson(writer, customScalarAdapters, value.getEgdsRadioGroup());
        writer.mo193593r0("egClickStreamAnalytics");
        C46463b.m146338b(C46463b.m146339c(C68708w.f275376a, true)).toJson(writer, customScalarAdapters, value.getEgClickStreamAnalytics());
    }
}
