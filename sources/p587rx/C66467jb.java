package p587rx;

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
import p587rx.PriceInsightsOptOutDialogButtonAction;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: PriceInsightsOptOutDialogButtonActionImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lrx/jb;", "Lma/a;", "Lrx/db;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lrx/db;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lrx/db;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: rx.jb */
/* loaded from: classes15.dex */
public final class C66467jb implements InterfaceC46460a<PriceInsightsOptOutDialogButtonAction> {

    /* renamed from: a */
    @NotNull
    public static final C66467jb f266449a = new C66467jb();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("analytics", "clientSideErrorRepresentationDialog", "operationData", "egcsAnalytics");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public PriceInsightsOptOutDialogButtonAction fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        PriceInsightsOptOutDialogButtonAction.Analytics analytics = null;
        PriceInsightsOptOutDialogButtonAction.ClientSideErrorRepresentationDialog clientSideErrorRepresentationDialog = null;
        PriceInsightsOptOutDialogButtonAction.OperationData operationData = null;
        PriceInsightsOptOutDialogButtonAction.EgcsAnalytics egcsAnalytics = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                analytics = (PriceInsightsOptOutDialogButtonAction.Analytics) C46463b.m146338b(C46463b.m146339c(C66387eb.f266149a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                clientSideErrorRepresentationDialog = (PriceInsightsOptOutDialogButtonAction.ClientSideErrorRepresentationDialog) C46463b.m146338b(C46463b.m146339c(C66403fb.f266203a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                operationData = (PriceInsightsOptOutDialogButtonAction.OperationData) C46463b.m146339c(C66451ib.f266361a, true).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 3) {
                    break;
                }
                egcsAnalytics = (PriceInsightsOptOutDialogButtonAction.EgcsAnalytics) C46463b.m146338b(C46463b.m146340d(C66419gb.f266261a, false, 1, null)).fromJson(reader, customScalarAdapters);
            }
        }
        if (operationData != null) {
            return new PriceInsightsOptOutDialogButtonAction(analytics, clientSideErrorRepresentationDialog, operationData, egcsAnalytics);
        }
        C46471f.m146418a(reader, "operationData");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull PriceInsightsOptOutDialogButtonAction value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("analytics");
        C46463b.m146338b(C46463b.m146339c(C66387eb.f266149a, true)).toJson(writer, customScalarAdapters, value.getAnalytics());
        writer.mo193593r0("clientSideErrorRepresentationDialog");
        C46463b.m146338b(C46463b.m146339c(C66403fb.f266203a, true)).toJson(writer, customScalarAdapters, value.getClientSideErrorRepresentationDialog());
        writer.mo193593r0("operationData");
        C46463b.m146339c(C66451ib.f266361a, true).toJson(writer, customScalarAdapters, value.getOperationData());
        writer.mo193593r0("egcsAnalytics");
        C46463b.m146338b(C46463b.m146340d(C66419gb.f266261a, false, 1, null)).toJson(writer, customScalarAdapters, value.getEgcsAnalytics());
    }
}
