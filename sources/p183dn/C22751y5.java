package p183dn;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import p183dn.EstimatorSheetFragment;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: EstimatorSheetFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Ldn/y5;", "Lma/a;", "Ldn/x5;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Ldn/x5;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Ldn/x5;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: dn.y5 */
/* loaded from: classes14.dex */
public final class C22751y5 implements InterfaceC46460a<EstimatorSheetFragment> {

    /* renamed from: a */
    @NotNull
    public static final C22751y5 f78734a = new C22751y5();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("toolbar", "sheetCloseAnalyticsPayload", "monthsToggleButtonGroup", "stayDurationLabel", "sheetDoneButton");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public EstimatorSheetFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        EstimatorSheetFragment.Toolbar toolbar = null;
        String str = null;
        EstimatorSheetFragment.MonthsToggleButtonGroup monthsToggleButtonGroup = null;
        String strFromJson = null;
        EstimatorSheetFragment.SheetDoneButton sheetDoneButton = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                toolbar = (EstimatorSheetFragment.Toolbar) C46463b.m146338b(C46463b.m146340d(C22535e6.f77871a, false, 1, null)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                str = (String) C46463b.m146338b(C46463b.f186407a).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                monthsToggleButtonGroup = (EstimatorSheetFragment.MonthsToggleButtonGroup) C46463b.m146338b(C46463b.m146340d(C22761z5.f78762a, false, 1, null)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 4) {
                    return new EstimatorSheetFragment(toolbar, str, monthsToggleButtonGroup, strFromJson, sheetDoneButton);
                }
                sheetDoneButton = (EstimatorSheetFragment.SheetDoneButton) C46463b.m146338b(C46463b.m146339c(C22502b6.f77765a, true)).fromJson(reader, customScalarAdapters);
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull EstimatorSheetFragment value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("toolbar");
        C46463b.m146338b(C46463b.m146340d(C22535e6.f77871a, false, 1, null)).toJson(writer, customScalarAdapters, value.getToolbar());
        writer.mo193593r0("sheetCloseAnalyticsPayload");
        C46463b.m146338b(C46463b.f186407a).toJson(writer, customScalarAdapters, value.getSheetCloseAnalyticsPayload());
        writer.mo193593r0("monthsToggleButtonGroup");
        C46463b.m146338b(C46463b.m146340d(C22761z5.f78762a, false, 1, null)).toJson(writer, customScalarAdapters, value.getMonthsToggleButtonGroup());
        writer.mo193593r0("stayDurationLabel");
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getStayDurationLabel());
        writer.mo193593r0("sheetDoneButton");
        C46463b.m146338b(C46463b.m146339c(C22502b6.f77765a, true)).toJson(writer, customScalarAdapters, value.getSheetDoneButton());
    }
}
