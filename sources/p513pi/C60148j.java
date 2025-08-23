package p513pi;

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
import md0.lq2;
import md0.mp2;
import nd0.C54042bo;
import nd0.C54888yn;
import org.jetbrains.annotations.NotNull;
import p513pi.CreditCardPaymentFop;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: CreditCardPaymentFopImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lpi/j;", "Lma/a;", "Lpi/i;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lpi/i;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lpi/i;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: pi.j */
/* loaded from: classes13.dex */
public final class C60148j implements InterfaceC46460a<CreditCardPaymentFop> {

    /* renamed from: a */
    @NotNull
    public static final C60148j f239124a = new C60148j();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("id", "state", "paymentAmount", "paymentMethod", "paymentSubMethods", "rank", "splittable", "paymentMethodAttribute");

    /* renamed from: c */
    public static final int f239126c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public CreditCardPaymentFop fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        lq2 lq2VarFromJson = null;
        CreditCardPaymentFop.PaymentAmount paymentAmount = null;
        mp2 mp2VarFromJson = null;
        List list = null;
        Integer numFromJson = null;
        Boolean boolFromJson = null;
        CreditCardPaymentFop.PaymentMethodAttribute paymentMethodAttribute = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    lq2VarFromJson = C54042bo.f216430a.fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    paymentAmount = (CreditCardPaymentFop.PaymentAmount) C46463b.m146338b(C46463b.m146339c(C60155k.f239151a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    mp2VarFromJson = C54888yn.f217288a.fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.f186407a)).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    numFromJson = C46463b.f186417k.fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    boolFromJson = C46463b.f186418l.fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    paymentMethodAttribute = (CreditCardPaymentFop.PaymentMethodAttribute) C46463b.m146339c(C60162l.f239192a, true).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (strFromJson == null) {
                        C46471f.m146418a(reader, "id");
                        throw new KotlinNothingValueException();
                    }
                    if (lq2VarFromJson == null) {
                        C46471f.m146418a(reader, "state");
                        throw new KotlinNothingValueException();
                    }
                    if (mp2VarFromJson == null) {
                        C46471f.m146418a(reader, "paymentMethod");
                        throw new KotlinNothingValueException();
                    }
                    if (paymentMethodAttribute != null) {
                        return new CreditCardPaymentFop(strFromJson, lq2VarFromJson, paymentAmount, mp2VarFromJson, list, numFromJson, boolFromJson, paymentMethodAttribute);
                    }
                    C46471f.m146418a(reader, "paymentMethodAttribute");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull CreditCardPaymentFop value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("id");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getId());
        writer.mo193593r0("state");
        C54042bo.f216430a.toJson(writer, customScalarAdapters, value.getState());
        writer.mo193593r0("paymentAmount");
        C46463b.m146338b(C46463b.m146339c(C60155k.f239151a, true)).toJson(writer, customScalarAdapters, value.getPaymentAmount());
        writer.mo193593r0("paymentMethod");
        C54888yn.f217288a.toJson(writer, customScalarAdapters, value.getPaymentMethod());
        writer.mo193593r0("paymentSubMethods");
        C46463b.m146338b(C46463b.m146337a(interfaceC46460a)).toJson(writer, customScalarAdapters, value.m187807e());
        writer.mo193593r0("rank");
        C46463b.f186417k.toJson(writer, customScalarAdapters, value.getRank());
        writer.mo193593r0("splittable");
        C46463b.f186418l.toJson(writer, customScalarAdapters, value.getSplittable());
        writer.mo193593r0("paymentMethodAttribute");
        C46463b.m146339c(C60162l.f239192a, true).toJson(writer, customScalarAdapters, value.getPaymentMethodAttribute());
    }
}
