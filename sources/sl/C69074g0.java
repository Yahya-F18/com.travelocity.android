package sl;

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
import org.jetbrains.annotations.NotNull;
import p579rl.CarDetailQuery;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: CarDetailQuery_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lsl/g0;", "Lma/a;", "Lrl/a$h0;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lrl/a$h0;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lrl/a$h0;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: sl.g0 */
/* loaded from: classes14.dex */
public final class C69074g0 implements InterfaceC46460a<CarDetailQuery.EnhancedCleanlinessInfo> {

    /* renamed from: a */
    @NotNull
    public static final C69074g0 f277022a = new C69074g0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("title", "infos", "seeAllAction", "vendorCleanlinessBadge", "infoProviderText", "dialog");

    /* renamed from: c */
    public static final int f277024c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public CarDetailQuery.EnhancedCleanlinessInfo fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        List listFromJson = null;
        CarDetailQuery.SeeAllAction seeAllAction = null;
        CarDetailQuery.VendorCleanlinessBadge vendorCleanlinessBadge = null;
        String strFromJson2 = null;
        CarDetailQuery.Dialog dialog = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                listFromJson = C46463b.m146337a(C46463b.m146340d(C69033a1.f276901a, false, 1, null)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                seeAllAction = (CarDetailQuery.SeeAllAction) C46463b.m146339c(C69100k2.f277100a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                vendorCleanlinessBadge = (CarDetailQuery.VendorCleanlinessBadge) C46463b.m146340d(C69184y2.f277352a, false, 1, null).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 4) {
                strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 5) {
                    break;
                }
                dialog = (CarDetailQuery.Dialog) C46463b.m146340d(C69163v.f277289a, false, 1, null).fromJson(reader, customScalarAdapters);
            }
        }
        if (strFromJson == null) {
            C46471f.m146418a(reader, "title");
            throw new KotlinNothingValueException();
        }
        if (listFromJson == null) {
            C46471f.m146418a(reader, "infos");
            throw new KotlinNothingValueException();
        }
        if (seeAllAction == null) {
            C46471f.m146418a(reader, "seeAllAction");
            throw new KotlinNothingValueException();
        }
        if (vendorCleanlinessBadge == null) {
            C46471f.m146418a(reader, "vendorCleanlinessBadge");
            throw new KotlinNothingValueException();
        }
        if (strFromJson2 == null) {
            C46471f.m146418a(reader, "infoProviderText");
            throw new KotlinNothingValueException();
        }
        if (dialog != null) {
            return new CarDetailQuery.EnhancedCleanlinessInfo(strFromJson, listFromJson, seeAllAction, vendorCleanlinessBadge, strFromJson2, dialog);
        }
        C46471f.m146418a(reader, "dialog");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull CarDetailQuery.EnhancedCleanlinessInfo value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("title");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getTitle());
        writer.mo193593r0("infos");
        C46463b.m146337a(C46463b.m146340d(C69033a1.f276901a, false, 1, null)).toJson(writer, customScalarAdapters, value.m205414c());
        writer.mo193593r0("seeAllAction");
        C46463b.m146339c(C69100k2.f277100a, true).toJson(writer, customScalarAdapters, value.getSeeAllAction());
        writer.mo193593r0("vendorCleanlinessBadge");
        C46463b.m146340d(C69184y2.f277352a, false, 1, null).toJson(writer, customScalarAdapters, value.getVendorCleanlinessBadge());
        writer.mo193593r0("infoProviderText");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getInfoProviderText());
        writer.mo193593r0("dialog");
        C46463b.m146340d(C69163v.f277289a, false, 1, null).toJson(writer, customScalarAdapters, value.getDialog());
    }
}
