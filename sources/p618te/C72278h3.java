package p618te;

import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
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
import ma.C46496r0;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import p618te.VacFeedbackFormAsReportProblemFragment;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: VacFeedbackFormAsReportProblemFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lte/h3;", "Lma/a;", "Lte/y2$i;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lte/y2$i;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lte/y2$i;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: te.h3 */
/* loaded from: classes13.dex */
public final class C72278h3 implements InterfaceC46460a<VacFeedbackFormAsReportProblemFragment.OnReportProblemForm> {

    /* renamed from: a */
    @NotNull
    public static final C72278h3 f289922a = new C72278h3();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("dismissForm", "primary", "secondary", UrlParamsAndKeys.optionsParam, "comments", "submitForm", "analytics");

    /* renamed from: c */
    public static final int f289924c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public VacFeedbackFormAsReportProblemFragment.OnReportProblemForm fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        VacFeedbackFormAsReportProblemFragment.DismissForm dismissForm = null;
        String strFromJson = null;
        String strFromJson2 = null;
        List list = null;
        VacFeedbackFormAsReportProblemFragment.Comments comments = null;
        VacFeedbackFormAsReportProblemFragment.SubmitForm submitForm = null;
        List list2 = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    dismissForm = (VacFeedbackFormAsReportProblemFragment.DismissForm) C46463b.m146339c(C72212b3.f289663a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C72344n3.f290280a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    comments = (VacFeedbackFormAsReportProblemFragment.Comments) C46463b.m146338b(C46463b.m146340d(C72201a3.f289626a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    submitForm = (VacFeedbackFormAsReportProblemFragment.SubmitForm) C46463b.m146339c(C72355o3.f290387a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    list2 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C72475z2.f290927a, true))).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (dismissForm == null) {
                        C46471f.m146418a(reader, "dismissForm");
                        throw new KotlinNothingValueException();
                    }
                    if (submitForm != null) {
                        return new VacFeedbackFormAsReportProblemFragment.OnReportProblemForm(dismissForm, strFromJson, strFromJson2, list, comments, submitForm, list2);
                    }
                    C46471f.m146418a(reader, "submitForm");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull VacFeedbackFormAsReportProblemFragment.OnReportProblemForm value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("dismissForm");
        C46463b.m146339c(C72212b3.f289663a, true).toJson(writer, customScalarAdapters, value.getDismissForm());
        writer.mo193593r0("primary");
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getPrimary());
        writer.mo193593r0("secondary");
        c46496r0.toJson(writer, customScalarAdapters, value.getSecondary());
        writer.mo193593r0(UrlParamsAndKeys.optionsParam);
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C72344n3.f290280a, true))).toJson(writer, customScalarAdapters, value.m226407d());
        writer.mo193593r0("comments");
        C46463b.m146338b(C46463b.m146340d(C72201a3.f289626a, false, 1, null)).toJson(writer, customScalarAdapters, value.getComments());
        writer.mo193593r0("submitForm");
        C46463b.m146339c(C72355o3.f290387a, true).toJson(writer, customScalarAdapters, value.getSubmitForm());
        writer.mo193593r0("analytics");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C72475z2.f290927a, true))).toJson(writer, customScalarAdapters, value.m226404a());
    }
}
