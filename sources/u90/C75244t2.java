package u90;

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
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;
import u90.TripsUIItineraryBuilderPreferencesSubmitButton;

/* compiled from: TripsUIItineraryBuilderPreferencesSubmitButtonImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lu90/t2;", "Lma/a;", "Lu90/p2;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lu90/p2;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lu90/p2;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: u90.t2 */
/* loaded from: classes16.dex */
public final class C75244t2 implements InterfaceC46460a<TripsUIItineraryBuilderPreferencesSubmitButton> {

    /* renamed from: a */
    @NotNull
    public static final C75244t2 f303823a = new C75244t2();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("button", "primer", "errorToast");

    /* renamed from: c */
    public static final int f303825c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public TripsUIItineraryBuilderPreferencesSubmitButton fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        TripsUIItineraryBuilderPreferencesSubmitButton.Button button = null;
        TripsUIItineraryBuilderPreferencesSubmitButton.Primer primer = null;
        TripsUIItineraryBuilderPreferencesSubmitButton.ErrorToast errorToast = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                button = (TripsUIItineraryBuilderPreferencesSubmitButton.Button) C46463b.m146339c(C75220q2.f303732a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                primer = (TripsUIItineraryBuilderPreferencesSubmitButton.Primer) C46463b.m146339c(C75236s2.f303796a, true).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 2) {
                    break;
                }
                errorToast = (TripsUIItineraryBuilderPreferencesSubmitButton.ErrorToast) C46463b.m146339c(C75228r2.f303769a, true).fromJson(reader, customScalarAdapters);
            }
        }
        if (button == null) {
            C46471f.m146418a(reader, "button");
            throw new KotlinNothingValueException();
        }
        if (primer == null) {
            C46471f.m146418a(reader, "primer");
            throw new KotlinNothingValueException();
        }
        if (errorToast != null) {
            return new TripsUIItineraryBuilderPreferencesSubmitButton(button, primer, errorToast);
        }
        C46471f.m146418a(reader, "errorToast");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull TripsUIItineraryBuilderPreferencesSubmitButton value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("button");
        C46463b.m146339c(C75220q2.f303732a, true).toJson(writer, customScalarAdapters, value.getButton());
        writer.mo193593r0("primer");
        C46463b.m146339c(C75236s2.f303796a, true).toJson(writer, customScalarAdapters, value.getPrimer());
        writer.mo193593r0("errorToast");
        C46463b.m146339c(C75228r2.f303769a, true).toJson(writer, customScalarAdapters, value.getErrorToast());
    }
}
