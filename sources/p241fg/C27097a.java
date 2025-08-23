package p241fg;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import eg.AndroidPackagesSelectProductsMutation;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46487n;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: AndroidPackagesSelectProductsMutation_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lfg/a;", "Lma/a;", "Leg/a$a;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Leg/a$a;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Leg/a$a;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: fg.a */
/* loaded from: classes13.dex */
public final class C27097a implements InterfaceC46460a<AndroidPackagesSelectProductsMutation.Action> {

    /* renamed from: a */
    @NotNull
    public static final C27097a f99379a = new C27097a();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41062e.m123518e("__typename");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public AndroidPackagesSelectProductsMutation.Action fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        AndroidPackagesSelectProductsMutation.OnFlightSearchMultiItemShoppingAction onFlightSearchMultiItemShoppingActionFromJson;
        AndroidPackagesSelectProductsMutation.OnDetailsMultiItemShoppingAction onDetailsMultiItemShoppingActionFromJson;
        AndroidPackagesSelectProductsMutation.OnPropertySearchMultiItemShoppingAction onPropertySearchMultiItemShoppingActionFromJson;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        AndroidPackagesSelectProductsMutation.OnCarSearchMultiItemShoppingAction onCarSearchMultiItemShoppingActionFromJson = null;
        String strFromJson = null;
        while (reader.selectName(RESPONSE_NAMES) == 0) {
            strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
        }
        if (strFromJson == null) {
            throw new IllegalStateException("__typename was not found");
        }
        if (C46487n.m146445c(C46487n.m146453k("FlightSearchMultiItemShoppingAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            onFlightSearchMultiItemShoppingActionFromJson = C27152l.f99488a.fromJson(reader, customScalarAdapters);
        } else {
            onFlightSearchMultiItemShoppingActionFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("DetailsMultiItemShoppingAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            onDetailsMultiItemShoppingActionFromJson = C27147k.f99478a.fromJson(reader, customScalarAdapters);
        } else {
            onDetailsMultiItemShoppingActionFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("PropertySearchMultiItemShoppingAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            onPropertySearchMultiItemShoppingActionFromJson = C27167o.f99517a.fromJson(reader, customScalarAdapters);
        } else {
            onPropertySearchMultiItemShoppingActionFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("CarSearchMultiItemShoppingAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            onCarSearchMultiItemShoppingActionFromJson = C27142j.f99469a.fromJson(reader, customScalarAdapters);
        }
        return new AndroidPackagesSelectProductsMutation.Action(strFromJson, onFlightSearchMultiItemShoppingActionFromJson, onDetailsMultiItemShoppingActionFromJson, onPropertySearchMultiItemShoppingActionFromJson, onCarSearchMultiItemShoppingActionFromJson);
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull AndroidPackagesSelectProductsMutation.Action value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
        if (value.getOnFlightSearchMultiItemShoppingAction() != null) {
            C27152l.f99488a.toJson(writer, customScalarAdapters, value.getOnFlightSearchMultiItemShoppingAction());
        }
        if (value.getOnDetailsMultiItemShoppingAction() != null) {
            C27147k.f99478a.toJson(writer, customScalarAdapters, value.getOnDetailsMultiItemShoppingAction());
        }
        if (value.getOnPropertySearchMultiItemShoppingAction() != null) {
            C27167o.f99517a.toJson(writer, customScalarAdapters, value.getOnPropertySearchMultiItemShoppingAction());
        }
        if (value.getOnCarSearchMultiItemShoppingAction() != null) {
            C27142j.f99469a.toJson(writer, customScalarAdapters, value.getOnCarSearchMultiItemShoppingAction());
        }
    }
}
