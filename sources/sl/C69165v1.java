package sl;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.DialogElement;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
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
import p579rl.CarDetailQuery;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: CarDetailQuery_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lsl/v1;", "Lma/a;", "Lrl/a$w1;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lrl/a$w1;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lrl/a$w1;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: sl.v1 */
/* loaded from: classes14.dex */
public final class C69165v1 implements InterfaceC46460a<CarDetailQuery.PriceDetails> {

    /* renamed from: a */
    @NotNull
    public static final C69165v1 f277295a = new C69165v1();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("title", DialogElement.JSON_PROPERTY_CLOSE_ACTION, "closeIcon", "breakupSection", OTUXParamsKeys.OT_UX_SUMMARY, "priceDetailsButton");

    /* renamed from: c */
    public static final int f277297c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public CarDetailQuery.PriceDetails fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        CarDetailQuery.CloseAction closeAction = null;
        CarDetailQuery.CloseIcon closeIcon = null;
        List listFromJson = null;
        CarDetailQuery.Summary summary = null;
        CarDetailQuery.PriceDetailsButton priceDetailsButton = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                closeAction = (CarDetailQuery.CloseAction) C46463b.m146339c(C69127p.f277181a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                closeIcon = (CarDetailQuery.CloseIcon) C46463b.m146339c(C69133q.f277199a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                listFromJson = C46463b.m146337a(C46463b.m146339c(C69097k.f277091a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 4) {
                summary = (CarDetailQuery.Summary) C46463b.m146340d(C69118n2.f277154a, false, 1, null).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 5) {
                    break;
                }
                priceDetailsButton = (CarDetailQuery.PriceDetailsButton) C46463b.m146339c(C69171w1.f277313a, true).fromJson(reader, customScalarAdapters);
            }
        }
        if (strFromJson == null) {
            C46471f.m146418a(reader, "title");
            throw new KotlinNothingValueException();
        }
        if (closeAction == null) {
            C46471f.m146418a(reader, DialogElement.JSON_PROPERTY_CLOSE_ACTION);
            throw new KotlinNothingValueException();
        }
        if (closeIcon == null) {
            C46471f.m146418a(reader, "closeIcon");
            throw new KotlinNothingValueException();
        }
        if (listFromJson == null) {
            C46471f.m146418a(reader, "breakupSection");
            throw new KotlinNothingValueException();
        }
        if (summary == null) {
            C46471f.m146418a(reader, OTUXParamsKeys.OT_UX_SUMMARY);
            throw new KotlinNothingValueException();
        }
        if (priceDetailsButton != null) {
            return new CarDetailQuery.PriceDetails(strFromJson, closeAction, closeIcon, listFromJson, summary, priceDetailsButton);
        }
        C46471f.m146418a(reader, "priceDetailsButton");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull CarDetailQuery.PriceDetails value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("title");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getTitle());
        writer.mo193593r0(DialogElement.JSON_PROPERTY_CLOSE_ACTION);
        C46463b.m146339c(C69127p.f277181a, true).toJson(writer, customScalarAdapters, value.getCloseAction());
        writer.mo193593r0("closeIcon");
        C46463b.m146339c(C69133q.f277199a, true).toJson(writer, customScalarAdapters, value.getCloseIcon());
        writer.mo193593r0("breakupSection");
        C46463b.m146337a(C46463b.m146339c(C69097k.f277091a, true)).toJson(writer, customScalarAdapters, value.m205578a());
        writer.mo193593r0(OTUXParamsKeys.OT_UX_SUMMARY);
        C46463b.m146340d(C69118n2.f277154a, false, 1, null).toJson(writer, customScalarAdapters, value.getSummary());
        writer.mo193593r0("priceDetailsButton");
        C46463b.m146339c(C69171w1.f277313a, true).toJson(writer, customScalarAdapters, value.getPriceDetailsButton());
    }
}
