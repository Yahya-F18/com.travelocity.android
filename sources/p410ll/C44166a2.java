package p410ll;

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
import p410ll.ErrorDialog;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: ErrorDialogImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lll/a2;", "Lma/a;", "Lll/w1;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lll/w1;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lll/w1;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "engagement_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ll.a2 */
/* loaded from: classes13.dex */
public final class C44166a2 implements InterfaceC46460a<ErrorDialog> {

    /* renamed from: a */
    @NotNull
    public static final C44166a2 f177081a = new C44166a2();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("closeAnalytics", "header", "details", "footer");

    /* renamed from: c */
    public static final int f177083c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public ErrorDialog fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        ErrorDialog.CloseAnalytics closeAnalytics = null;
        ErrorDialog.Header header = null;
        ErrorDialog.Details details = null;
        ErrorDialog.Footer footer = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                closeAnalytics = (ErrorDialog.CloseAnalytics) C46463b.m146338b(C46463b.m146340d(C44314y1.f177795a, false, 1, null)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                header = (ErrorDialog.Header) C46463b.m146340d(C44180c2.f177131a, false, 1, null).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                details = (ErrorDialog.Details) C46463b.m146338b(C46463b.m146340d(C44320z1.f177813a, false, 1, null)).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 3) {
                    break;
                }
                footer = (ErrorDialog.Footer) C46463b.m146338b(C46463b.m146340d(C44173b2.f177110a, false, 1, null)).fromJson(reader, customScalarAdapters);
            }
        }
        if (header != null) {
            return new ErrorDialog(closeAnalytics, header, details, footer);
        }
        C46471f.m146418a(reader, "header");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull ErrorDialog value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("closeAnalytics");
        C46463b.m146338b(C46463b.m146340d(C44314y1.f177795a, false, 1, null)).toJson(writer, customScalarAdapters, value.getCloseAnalytics());
        writer.mo193593r0("header");
        C46463b.m146340d(C44180c2.f177131a, false, 1, null).toJson(writer, customScalarAdapters, value.getHeader());
        writer.mo193593r0("details");
        C46463b.m146338b(C46463b.m146340d(C44320z1.f177813a, false, 1, null)).toJson(writer, customScalarAdapters, value.getDetails());
        writer.mo193593r0("footer");
        C46463b.m146338b(C46463b.m146340d(C44173b2.f177110a, false, 1, null)).toJson(writer, customScalarAdapters, value.getFooter());
    }
}
