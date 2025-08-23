package p240ff;

import com.expedia.bookings.androidcommon.mojo.adapters.extension.share.MJExtensionShareKt;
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
import p240ff.EgdsDatePicker;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: EgdsDatePickerImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lff/b;", "Lma/a;", "Lff/a;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lff/a;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lff/a;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ff.b */
/* loaded from: classes13.dex */
public final class C27061b implements InterfaceC46460a<EgdsDatePicker> {

    /* renamed from: a */
    @NotNull
    public static final C27061b f99227a = new C27061b();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q(MJExtensionShareKt.SHARE_TRIP_BUTTON_TEXT, "footerText", "selectedStartDate", "startDatePlaceholderText", "validDaysLowerBoundInclusive", "validDaysUpperBoundInclusive");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public EgdsDatePicker fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        String strFromJson2 = null;
        EgdsDatePicker.SelectedStartDate selectedStartDate = null;
        String strFromJson3 = null;
        EgdsDatePicker.ValidDaysLowerBoundInclusive validDaysLowerBoundInclusive = null;
        EgdsDatePicker.ValidDaysUpperBoundInclusive validDaysUpperBoundInclusive = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                selectedStartDate = (EgdsDatePicker.SelectedStartDate) C46463b.m146338b(C46463b.m146339c(C27062c.f99229a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                strFromJson3 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 4) {
                validDaysLowerBoundInclusive = (EgdsDatePicker.ValidDaysLowerBoundInclusive) C46463b.m146338b(C46463b.m146339c(C27063d.f99231a, true)).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 5) {
                    break;
                }
                validDaysUpperBoundInclusive = (EgdsDatePicker.ValidDaysUpperBoundInclusive) C46463b.m146338b(C46463b.m146339c(C27064e.f99233a, true)).fromJson(reader, customScalarAdapters);
            }
        }
        if (strFromJson == null) {
            C46471f.m146418a(reader, MJExtensionShareKt.SHARE_TRIP_BUTTON_TEXT);
            throw new KotlinNothingValueException();
        }
        if (strFromJson3 != null) {
            return new EgdsDatePicker(strFromJson, strFromJson2, selectedStartDate, strFromJson3, validDaysLowerBoundInclusive, validDaysUpperBoundInclusive);
        }
        C46471f.m146418a(reader, "startDatePlaceholderText");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull EgdsDatePicker value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0(MJExtensionShareKt.SHARE_TRIP_BUTTON_TEXT);
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getButtonText());
        writer.mo193593r0("footerText");
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getFooterText());
        writer.mo193593r0("selectedStartDate");
        C46463b.m146338b(C46463b.m146339c(C27062c.f99229a, true)).toJson(writer, customScalarAdapters, value.getSelectedStartDate());
        writer.mo193593r0("startDatePlaceholderText");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getStartDatePlaceholderText());
        writer.mo193593r0("validDaysLowerBoundInclusive");
        C46463b.m146338b(C46463b.m146339c(C27063d.f99231a, true)).toJson(writer, customScalarAdapters, value.getValidDaysLowerBoundInclusive());
        writer.mo193593r0("validDaysUpperBoundInclusive");
        C46463b.m146338b(C46463b.m146339c(C27064e.f99233a, true)).toJson(writer, customScalarAdapters, value.getValidDaysUpperBoundInclusive());
    }
}
