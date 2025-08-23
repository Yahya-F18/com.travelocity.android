package p390ku;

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
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import p390ku.InsurtechRadioGroupWrapper;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: InsurtechRadioGroupWrapperImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lku/i6;", "Lma/a;", "Lku/e6;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lku/e6;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lku/e6;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ku.i6 */
/* loaded from: classes15.dex */
public final class C41945i6 implements InterfaceC46460a<InsurtechRadioGroupWrapper> {

    /* renamed from: a */
    @NotNull
    public static final C41945i6 f166552a = new C41945i6();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q(PillElement.JSON_PROPERTY_LABEL, "required", "insurtechRadioGroup", "action", "selectedOffer", "coveredOfferTokens", "targetOfferIdentity");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public InsurtechRadioGroupWrapper fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        Boolean boolFromJson = null;
        InsurtechRadioGroupWrapper.InsurtechRadioGroup insurtechRadioGroup = null;
        InsurtechRadioGroupWrapper.Action action = null;
        InsurtechRadioGroupWrapper.SelectedOffer selectedOffer = null;
        List list = null;
        InsurtechRadioGroupWrapper.TargetOfferIdentity targetOfferIdentity = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    boolFromJson = C46463b.f186418l.fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    insurtechRadioGroup = (InsurtechRadioGroupWrapper.InsurtechRadioGroup) C46463b.m146339c(C41931h6.f166497a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    action = (InsurtechRadioGroupWrapper.Action) C46463b.m146339c(C41903f6.f166376a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    selectedOffer = (InsurtechRadioGroupWrapper.SelectedOffer) C46463b.m146338b(C46463b.m146339c(C41959j6.f166610a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C41917g6.f166429a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    targetOfferIdentity = (InsurtechRadioGroupWrapper.TargetOfferIdentity) C46463b.m146339c(C41973k6.f166656a, true).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (strFromJson == null) {
                        C46471f.m146418a(reader, PillElement.JSON_PROPERTY_LABEL);
                        throw new KotlinNothingValueException();
                    }
                    if (insurtechRadioGroup == null) {
                        C46471f.m146418a(reader, "insurtechRadioGroup");
                        throw new KotlinNothingValueException();
                    }
                    if (action == null) {
                        C46471f.m146418a(reader, "action");
                        throw new KotlinNothingValueException();
                    }
                    if (targetOfferIdentity != null) {
                        return new InsurtechRadioGroupWrapper(strFromJson, boolFromJson, insurtechRadioGroup, action, selectedOffer, list, targetOfferIdentity);
                    }
                    C46471f.m146418a(reader, "targetOfferIdentity");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull InsurtechRadioGroupWrapper value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0(PillElement.JSON_PROPERTY_LABEL);
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getLabel());
        writer.mo193593r0("required");
        C46463b.f186418l.toJson(writer, customScalarAdapters, value.getRequired());
        writer.mo193593r0("insurtechRadioGroup");
        C46463b.m146339c(C41931h6.f166497a, true).toJson(writer, customScalarAdapters, value.getInsurtechRadioGroup());
        writer.mo193593r0("action");
        C46463b.m146339c(C41903f6.f166376a, true).toJson(writer, customScalarAdapters, value.getAction());
        writer.mo193593r0("selectedOffer");
        C46463b.m146338b(C46463b.m146339c(C41959j6.f166610a, true)).toJson(writer, customScalarAdapters, value.getSelectedOffer());
        writer.mo193593r0("coveredOfferTokens");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C41917g6.f166429a, true))).toJson(writer, customScalarAdapters, value.m131884b());
        writer.mo193593r0("targetOfferIdentity");
        C46463b.m146339c(C41973k6.f166656a, true).toJson(writer, customScalarAdapters, value.getTargetOfferIdentity());
    }
}
