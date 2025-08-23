package p319ih;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46471f;
import ma.InterfaceC46460a;
import md0.xc0;
import md0.yc0;
import nd0.C54135e8;
import nd0.C54172f8;
import org.jetbrains.annotations.NotNull;
import p319ih.DealErrorResponse;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: DealErrorResponseImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lih/f;", "Lma/a;", "Lih/e;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lih/e;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lih/e;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "deal-discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ih.f */
/* loaded from: classes13.dex */
public final class C34542f implements InterfaceC46460a<DealErrorResponse> {

    /* renamed from: a */
    @NotNull
    public static final C34542f f131467a = new C34542f();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("description", "displayAnalytics", "recoveryButton", "errorType", "errorStateId", "graphic", "graphics", "heading");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public DealErrorResponse fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        List list = null;
        List listFromJson = null;
        DealErrorResponse.RecoveryButton recoveryButton = null;
        yc0 yc0VarFromJson = null;
        xc0 xc0VarFromJson = null;
        DealErrorResponse.Graphic graphic = null;
        List list2 = null;
        DealErrorResponse.Heading heading = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C34546g.f131475a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    listFromJson = C46463b.m146337a(C46463b.m146339c(C34550h.f131490a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    recoveryButton = (DealErrorResponse.RecoveryButton) C46463b.m146338b(C46463b.m146339c(C34562l.f131517a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    yc0VarFromJson = C54172f8.f216564a.fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    xc0VarFromJson = C54135e8.f216526a.fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    graphic = (DealErrorResponse.Graphic) C46463b.m146338b(C46463b.m146339c(C34556j.f131502a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    list2 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C34553i.f131496a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    heading = (DealErrorResponse.Heading) C46463b.m146340d(C34559k.f131508a, false, 1, null).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (listFromJson == null) {
                        C46471f.m146418a(reader, "displayAnalytics");
                        throw new KotlinNothingValueException();
                    }
                    if (yc0VarFromJson == null) {
                        C46471f.m146418a(reader, "errorType");
                        throw new KotlinNothingValueException();
                    }
                    if (xc0VarFromJson == null) {
                        C46471f.m146418a(reader, "errorStateId");
                        throw new KotlinNothingValueException();
                    }
                    if (heading != null) {
                        return new DealErrorResponse(list, listFromJson, recoveryButton, yc0VarFromJson, xc0VarFromJson, graphic, list2, heading);
                    }
                    C46471f.m146418a(reader, "heading");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull DealErrorResponse value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("description");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C34546g.f131475a, true))).toJson(writer, customScalarAdapters, value.m102841a());
        writer.mo193593r0("displayAnalytics");
        C46463b.m146337a(C46463b.m146339c(C34550h.f131490a, true)).toJson(writer, customScalarAdapters, value.m102842b());
        writer.mo193593r0("recoveryButton");
        C46463b.m146338b(C46463b.m146339c(C34562l.f131517a, true)).toJson(writer, customScalarAdapters, value.getRecoveryButton());
        writer.mo193593r0("errorType");
        C54172f8.f216564a.toJson(writer, customScalarAdapters, value.getErrorType());
        writer.mo193593r0("errorStateId");
        C54135e8.f216526a.toJson(writer, customScalarAdapters, value.getErrorStateId());
        writer.mo193593r0("graphic");
        C46463b.m146338b(C46463b.m146339c(C34556j.f131502a, true)).toJson(writer, customScalarAdapters, value.getGraphic());
        writer.mo193593r0("graphics");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C34553i.f131496a, true))).toJson(writer, customScalarAdapters, value.m102846f());
        writer.mo193593r0("heading");
        C46463b.m146340d(C34559k.f131508a, false, 1, null).toJson(writer, customScalarAdapters, value.getHeading());
    }
}
