package p513pi;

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
import md0.xp2;
import nd0.C54005ao;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: PaymentMetaInfoParametersImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lpi/f4;", "Lma/a;", "Lpi/e4;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lpi/e4;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lpi/e4;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: pi.f4 */
/* loaded from: classes13.dex */
public final class C60125f4 implements InterfaceC46460a<PaymentMetaInfoParameters> {

    /* renamed from: a */
    @NotNull
    public static final C60125f4 f239038a = new C60125f4();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("cardOnFile", "hasStoredCards", "insuranceDueNow", "paymentPayType");

    /* renamed from: c */
    public static final int f239040c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public PaymentMetaInfoParameters fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Boolean boolFromJson = null;
        Boolean boolFromJson2 = null;
        Boolean boolFromJson3 = null;
        xp2 xp2VarFromJson = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                boolFromJson = C46463b.f186412f.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                boolFromJson2 = C46463b.f186412f.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                boolFromJson3 = C46463b.f186412f.fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 3) {
                    break;
                }
                xp2VarFromJson = C54005ao.f216392a.fromJson(reader, customScalarAdapters);
            }
        }
        if (boolFromJson == null) {
            C46471f.m146418a(reader, "cardOnFile");
            throw new KotlinNothingValueException();
        }
        boolean zBooleanValue = boolFromJson.booleanValue();
        if (boolFromJson2 == null) {
            C46471f.m146418a(reader, "hasStoredCards");
            throw new KotlinNothingValueException();
        }
        boolean zBooleanValue2 = boolFromJson2.booleanValue();
        if (boolFromJson3 == null) {
            C46471f.m146418a(reader, "insuranceDueNow");
            throw new KotlinNothingValueException();
        }
        boolean zBooleanValue3 = boolFromJson3.booleanValue();
        if (xp2VarFromJson != null) {
            return new PaymentMetaInfoParameters(zBooleanValue, zBooleanValue2, zBooleanValue3, xp2VarFromJson);
        }
        C46471f.m146418a(reader, "paymentPayType");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull PaymentMetaInfoParameters value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("cardOnFile");
        InterfaceC46460a<Boolean> interfaceC46460a = C46463b.f186412f;
        interfaceC46460a.toJson(writer, customScalarAdapters, Boolean.valueOf(value.getCardOnFile()));
        writer.mo193593r0("hasStoredCards");
        interfaceC46460a.toJson(writer, customScalarAdapters, Boolean.valueOf(value.getHasStoredCards()));
        writer.mo193593r0("insuranceDueNow");
        interfaceC46460a.toJson(writer, customScalarAdapters, Boolean.valueOf(value.getInsuranceDueNow()));
        writer.mo193593r0("paymentPayType");
        C54005ao.f216392a.toJson(writer, customScalarAdapters, value.getPaymentPayType());
    }
}
