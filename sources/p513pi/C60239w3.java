package p513pi;

import com.expedia.cars.utils.CarsTestingTags;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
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
import md0.lq2;
import md0.mp2;
import nd0.C54042bo;
import nd0.C54888yn;
import org.jetbrains.annotations.NotNull;
import p513pi.PaymentInstrumentElement;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: PaymentInstrumentElementImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lpi/w3;", "Lma/a;", "Lpi/t3;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lpi/t3;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lpi/t3;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: pi.w3 */
/* loaded from: classes13.dex */
public final class C60239w3 implements InterfaceC46460a<PaymentInstrumentElement> {

    /* renamed from: a */
    @NotNull
    public static final C60239w3 f239449a = new C60239w3();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("elementId", "fopId", "logo", "fopText", "isDefault", "state", "isExpired", "isStoredCard", CarsTestingTags.CHECKBOX_COMPONENT, "paymentMethod", "paymentMethodUrn", "viewType", "paymentInstrumentType", "storedCardConfig");

    /* renamed from: c */
    public static final int f239451c = 8;

    /* JADX WARN: Failed to find 'out' block for switch in B:4:0x0025. Please report as an issue. */
    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public PaymentInstrumentElement fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Boolean bool;
        PaymentInstrumentElement.StoredCardConfig storedCardConfig;
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Boolean boolFromJson = null;
        String strFromJson = null;
        String strFromJson2 = null;
        PaymentInstrumentElement.Logo logo = null;
        PaymentInstrumentElement.FopText fopText = null;
        lq2 lq2VarFromJson = null;
        Boolean boolFromJson2 = null;
        Boolean boolFromJson3 = null;
        String strFromJson3 = null;
        mp2 mp2Var = null;
        String strFromJson4 = null;
        String strFromJson5 = null;
        String strFromJson6 = null;
        PaymentInstrumentElement.StoredCardConfig storedCardConfig2 = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    boolFromJson = boolFromJson;
                    strFromJson2 = strFromJson2;
                case 1:
                    bool = boolFromJson;
                    storedCardConfig = storedCardConfig2;
                    strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    storedCardConfig2 = storedCardConfig;
                    boolFromJson = bool;
                case 2:
                    bool = boolFromJson;
                    str = strFromJson2;
                    storedCardConfig = storedCardConfig2;
                    str2 = strFromJson;
                    logo = (PaymentInstrumentElement.Logo) C46463b.m146339c(C60233v3.f239426a, true).fromJson(reader, customScalarAdapters);
                    strFromJson = str2;
                    strFromJson2 = str;
                    storedCardConfig2 = storedCardConfig;
                    boolFromJson = bool;
                case 3:
                    bool = boolFromJson;
                    str = strFromJson2;
                    storedCardConfig = storedCardConfig2;
                    str2 = strFromJson;
                    fopText = (PaymentInstrumentElement.FopText) C46463b.m146340d(C60227u3.f239408a, false, 1, null).fromJson(reader, customScalarAdapters);
                    strFromJson = str2;
                    strFromJson2 = str;
                    storedCardConfig2 = storedCardConfig;
                    boolFromJson = bool;
                case 4:
                    storedCardConfig2 = storedCardConfig2;
                    boolFromJson = C46463b.f186412f.fromJson(reader, customScalarAdapters);
                case 5:
                    bool = boolFromJson;
                    storedCardConfig = storedCardConfig2;
                    lq2VarFromJson = C54042bo.f216430a.fromJson(reader, customScalarAdapters);
                    storedCardConfig2 = storedCardConfig;
                    boolFromJson = bool;
                case 6:
                    bool = boolFromJson;
                    storedCardConfig = storedCardConfig2;
                    boolFromJson2 = C46463b.f186418l.fromJson(reader, customScalarAdapters);
                    storedCardConfig2 = storedCardConfig;
                    boolFromJson = bool;
                case 7:
                    bool = boolFromJson;
                    storedCardConfig = storedCardConfig2;
                    boolFromJson3 = C46463b.f186418l.fromJson(reader, customScalarAdapters);
                    storedCardConfig2 = storedCardConfig;
                    boolFromJson = bool;
                case 8:
                    bool = boolFromJson;
                    storedCardConfig = storedCardConfig2;
                    strFromJson3 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    storedCardConfig2 = storedCardConfig;
                    boolFromJson = bool;
                case 9:
                    bool = boolFromJson;
                    storedCardConfig = storedCardConfig2;
                    mp2Var = (mp2) C46463b.m146338b(C54888yn.f217288a).fromJson(reader, customScalarAdapters);
                    storedCardConfig2 = storedCardConfig;
                    boolFromJson = bool;
                case 10:
                    bool = boolFromJson;
                    storedCardConfig = storedCardConfig2;
                    strFromJson4 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    storedCardConfig2 = storedCardConfig;
                    boolFromJson = bool;
                case 11:
                    bool = boolFromJson;
                    storedCardConfig = storedCardConfig2;
                    strFromJson5 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    storedCardConfig2 = storedCardConfig;
                    boolFromJson = bool;
                case 12:
                    bool = boolFromJson;
                    storedCardConfig = storedCardConfig2;
                    strFromJson6 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    storedCardConfig2 = storedCardConfig;
                    boolFromJson = bool;
                case 13:
                    boolFromJson = boolFromJson;
                    strFromJson = strFromJson;
                    strFromJson2 = strFromJson2;
                    storedCardConfig2 = (PaymentInstrumentElement.StoredCardConfig) C46463b.m146338b(C46463b.m146340d(C60245x3.f239467a, false, 1, null)).fromJson(reader, customScalarAdapters);
            }
            Boolean bool2 = boolFromJson;
            if (strFromJson2 == null) {
                C46471f.m146418a(reader, "fopId");
                throw new KotlinNothingValueException();
            }
            if (logo == null) {
                C46471f.m146418a(reader, "logo");
                throw new KotlinNothingValueException();
            }
            if (fopText == null) {
                C46471f.m146418a(reader, "fopText");
                throw new KotlinNothingValueException();
            }
            if (bool2 == null) {
                C46471f.m146418a(reader, "isDefault");
                throw new KotlinNothingValueException();
            }
            boolean zBooleanValue = bool2.booleanValue();
            if (lq2VarFromJson == null) {
                C46471f.m146418a(reader, "state");
                throw new KotlinNothingValueException();
            }
            if (strFromJson3 != null) {
                return new PaymentInstrumentElement(strFromJson, strFromJson2, logo, fopText, zBooleanValue, lq2VarFromJson, boolFromJson2, boolFromJson3, strFromJson3, mp2Var, strFromJson4, strFromJson5, strFromJson6, storedCardConfig2);
            }
            C46471f.m146418a(reader, CarsTestingTags.CHECKBOX_COMPONENT);
            throw new KotlinNothingValueException();
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull PaymentInstrumentElement value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("elementId");
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getElementId());
        writer.mo193593r0("fopId");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getFopId());
        writer.mo193593r0("logo");
        C46463b.m146339c(C60233v3.f239426a, true).toJson(writer, customScalarAdapters, value.getLogo());
        writer.mo193593r0("fopText");
        C46463b.m146340d(C60227u3.f239408a, false, 1, null).toJson(writer, customScalarAdapters, value.getFopText());
        writer.mo193593r0("isDefault");
        C46463b.f186412f.toJson(writer, customScalarAdapters, Boolean.valueOf(value.getIsDefault()));
        writer.mo193593r0("state");
        C54042bo.f216430a.toJson(writer, customScalarAdapters, value.getState());
        writer.mo193593r0("isExpired");
        C46496r0<Boolean> c46496r02 = C46463b.f186418l;
        c46496r02.toJson(writer, customScalarAdapters, value.getIsExpired());
        writer.mo193593r0("isStoredCard");
        c46496r02.toJson(writer, customScalarAdapters, value.getIsStoredCard());
        writer.mo193593r0(CarsTestingTags.CHECKBOX_COMPONENT);
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getComponent());
        writer.mo193593r0("paymentMethod");
        C46463b.m146338b(C54888yn.f217288a).toJson(writer, customScalarAdapters, value.getPaymentMethod());
        writer.mo193593r0("paymentMethodUrn");
        c46496r0.toJson(writer, customScalarAdapters, value.getPaymentMethodUrn());
        writer.mo193593r0("viewType");
        c46496r0.toJson(writer, customScalarAdapters, value.getViewType());
        writer.mo193593r0("paymentInstrumentType");
        c46496r0.toJson(writer, customScalarAdapters, value.getPaymentInstrumentType());
        writer.mo193593r0("storedCardConfig");
        C46463b.m146338b(C46463b.m146340d(C60245x3.f239467a, false, 1, null)).toJson(writer, customScalarAdapters, value.getStoredCardConfig());
    }
}
