package p390ku;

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
import md0.lp0;
import nd0.C54101da;
import org.jetbrains.annotations.NotNull;
import p390ku.InsurtechDialog;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: InsurtechDialogImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lku/u1;", "Lma/a;", "Lku/h1;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lku/h1;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lku/h1;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ku.u1 */
/* loaded from: classes15.dex */
public final class C42098u1 implements InterfaceC46460a<InsurtechDialog> {

    /* renamed from: a */
    @NotNull
    public static final C42098u1 f167090a = new C42098u1();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("__typename", "dialog", "dialogContent", "dialogHeading", "dialogFooter", "dialogId", "onDisplayAnalytics", "egClickStreamAnalytics", "sheetType");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public InsurtechDialog fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        InsurtechDialog.Dialog dialog = null;
        InsurtechDialog.DialogContent dialogContent = null;
        InsurtechDialog.DialogHeading dialogHeading = null;
        InsurtechDialog.DialogFooter dialogFooter = null;
        String strFromJson2 = null;
        InsurtechDialog.OnDisplayAnalytics onDisplayAnalytics = null;
        List list = null;
        lp0 lp0Var = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    dialog = (InsurtechDialog.Dialog) C46463b.m146339c(C42033p1.f166842a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    dialogContent = (InsurtechDialog.DialogContent) C46463b.m146339c(C42046q1.f166896a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    dialogHeading = (InsurtechDialog.DialogHeading) C46463b.m146338b(C46463b.m146339c(C42072s1.f167003a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    dialogFooter = (InsurtechDialog.DialogFooter) C46463b.m146338b(C46463b.m146339c(C42059r1.f166952a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    onDisplayAnalytics = (InsurtechDialog.OnDisplayAnalytics) C46463b.m146338b(C46463b.m146339c(C42111v1.f167116a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C42085t1.f167035a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 8:
                    lp0Var = (lp0) C46463b.m146338b(C54101da.f216491a).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (strFromJson == null) {
                        C46471f.m146418a(reader, "__typename");
                        throw new KotlinNothingValueException();
                    }
                    if (dialog == null) {
                        C46471f.m146418a(reader, "dialog");
                        throw new KotlinNothingValueException();
                    }
                    if (dialogContent == null) {
                        C46471f.m146418a(reader, "dialogContent");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson2 != null) {
                        return new InsurtechDialog(strFromJson, dialog, dialogContent, dialogHeading, dialogFooter, strFromJson2, onDisplayAnalytics, list, lp0Var);
                    }
                    C46471f.m146418a(reader, "dialogId");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull InsurtechDialog value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.get__typename());
        writer.mo193593r0("dialog");
        C46463b.m146339c(C42033p1.f166842a, true).toJson(writer, customScalarAdapters, value.getDialog());
        writer.mo193593r0("dialogContent");
        C46463b.m146339c(C42046q1.f166896a, true).toJson(writer, customScalarAdapters, value.getDialogContent());
        writer.mo193593r0("dialogHeading");
        C46463b.m146338b(C46463b.m146339c(C42072s1.f167003a, true)).toJson(writer, customScalarAdapters, value.getDialogHeading());
        writer.mo193593r0("dialogFooter");
        C46463b.m146338b(C46463b.m146339c(C42059r1.f166952a, true)).toJson(writer, customScalarAdapters, value.getDialogFooter());
        writer.mo193593r0("dialogId");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getDialogId());
        writer.mo193593r0("onDisplayAnalytics");
        C46463b.m146338b(C46463b.m146339c(C42111v1.f167116a, true)).toJson(writer, customScalarAdapters, value.getOnDisplayAnalytics());
        writer.mo193593r0("egClickStreamAnalytics");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C42085t1.f167035a, true))).toJson(writer, customScalarAdapters, value.m132050f());
        writer.mo193593r0("sheetType");
        C46463b.m146338b(C54101da.f216491a).toJson(writer, customScalarAdapters, value.getSheetType());
    }
}
