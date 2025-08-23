package as;

import as.FlightsSeatDetailsDialogFragment;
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
import md0.j31;
import nd0.C54582qd;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: FlightsSeatDetailsDialogFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Las/w3;", "Lma/a;", "Las/t3;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Las/t3;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Las/t3;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: as.w3 */
/* loaded from: classes14.dex */
public final class C5331w3 implements InterfaceC46460a<FlightsSeatDetailsDialogFragment> {

    /* renamed from: a */
    @NotNull
    public static final C5331w3 f28889a = new C5331w3();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("dialog", "dialogId", "displayAnalytics", "dynamicDialogId");

    /* renamed from: c */
    public static final int f28891c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public FlightsSeatDetailsDialogFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        FlightsSeatDetailsDialogFragment.Dialog dialog = null;
        j31 j31VarFromJson = null;
        FlightsSeatDetailsDialogFragment.DisplayAnalytics displayAnalytics = null;
        String strFromJson = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                dialog = (FlightsSeatDetailsDialogFragment.Dialog) C46463b.m146339c(C5317u3.f28848a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                j31VarFromJson = C54582qd.f216982a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                displayAnalytics = (FlightsSeatDetailsDialogFragment.DisplayAnalytics) C46463b.m146338b(C46463b.m146339c(C5324v3.f28868a, true)).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 3) {
                    break;
                }
                strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
            }
        }
        if (dialog == null) {
            C46471f.m146418a(reader, "dialog");
            throw new KotlinNothingValueException();
        }
        if (j31VarFromJson != null) {
            return new FlightsSeatDetailsDialogFragment(dialog, j31VarFromJson, displayAnalytics, strFromJson);
        }
        C46471f.m146418a(reader, "dialogId");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull FlightsSeatDetailsDialogFragment value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("dialog");
        C46463b.m146339c(C5317u3.f28848a, true).toJson(writer, customScalarAdapters, value.getDialog());
        writer.mo193593r0("dialogId");
        C54582qd.f216982a.toJson(writer, customScalarAdapters, value.getDialogId());
        writer.mo193593r0("displayAnalytics");
        C46463b.m146338b(C46463b.m146339c(C5324v3.f28868a, true)).toJson(writer, customScalarAdapters, value.getDisplayAnalytics());
        writer.mo193593r0("dynamicDialogId");
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getDynamicDialogId());
    }
}
