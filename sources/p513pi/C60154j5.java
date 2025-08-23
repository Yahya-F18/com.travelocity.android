package p513pi;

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
import md0.vq2;
import nd0.C54151eo;
import org.jetbrains.annotations.NotNull;
import p513pi.PaymentTypeLogo;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: PaymentTypeLogoImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lpi/j5;", "Lma/a;", "Lpi/g5;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lpi/g5;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lpi/g5;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: pi.j5 */
/* loaded from: classes13.dex */
public final class C60154j5 implements InterfaceC46460a<PaymentTypeLogo> {

    /* renamed from: a */
    @NotNull
    public static final C60154j5 f239148a = new C60154j5();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q(IconElement.JSON_PROPERTY_ICON, "mark", "paymentMethod", "size");

    /* renamed from: c */
    public static final int f239150c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public PaymentTypeLogo fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        PaymentTypeLogo.Icon icon = null;
        PaymentTypeLogo.Mark mark = null;
        String strFromJson = null;
        vq2 vq2VarFromJson = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                icon = (PaymentTypeLogo.Icon) C46463b.m146338b(C46463b.m146339c(C60140h5.f239091a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                mark = (PaymentTypeLogo.Mark) C46463b.m146338b(C46463b.m146339c(C60147i5.f239121a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 3) {
                    break;
                }
                vq2VarFromJson = C54151eo.f216542a.fromJson(reader, customScalarAdapters);
            }
        }
        if (vq2VarFromJson != null) {
            return new PaymentTypeLogo(icon, mark, strFromJson, vq2VarFromJson);
        }
        C46471f.m146418a(reader, "size");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull PaymentTypeLogo value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0(IconElement.JSON_PROPERTY_ICON);
        C46463b.m146338b(C46463b.m146339c(C60140h5.f239091a, true)).toJson(writer, customScalarAdapters, value.getIcon());
        writer.mo193593r0("mark");
        C46463b.m146338b(C46463b.m146339c(C60147i5.f239121a, true)).toJson(writer, customScalarAdapters, value.getMark());
        writer.mo193593r0("paymentMethod");
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getPaymentMethod());
        writer.mo193593r0("size");
        C54151eo.f216542a.toJson(writer, customScalarAdapters, value.getSize());
    }
}
