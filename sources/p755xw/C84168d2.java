package p755xw;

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
import p755xw.MishopUINonFullscreenDialog;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: MishopUINonFullscreenDialogImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lxw/d2;", "Lma/a;", "Lxw/w1;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lxw/w1;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lxw/w1;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xw.d2 */
/* loaded from: classes15.dex */
public final class C84168d2 implements InterfaceC46460a<MishopUINonFullscreenDialog> {

    /* renamed from: a */
    @NotNull
    public static final C84168d2 f346910a = new C84168d2();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("closeAnalytics", "content", "footer", "trigger");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public MishopUINonFullscreenDialog fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        MishopUINonFullscreenDialog.CloseAnalytics closeAnalytics = null;
        MishopUINonFullscreenDialog.Content content = null;
        MishopUINonFullscreenDialog.Footer footer = null;
        MishopUINonFullscreenDialog.Trigger trigger = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                closeAnalytics = (MishopUINonFullscreenDialog.CloseAnalytics) C46463b.m146339c(C84258z1.f347215a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                content = (MishopUINonFullscreenDialog.Content) C46463b.m146340d(C84153a2.f346865a, false, 1, null).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                footer = (MishopUINonFullscreenDialog.Footer) C46463b.m146340d(C84163c2.f346900a, false, 1, null).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 3) {
                    break;
                }
                trigger = (MishopUINonFullscreenDialog.Trigger) C46463b.m146339c(C84183g2.f346941a, true).fromJson(reader, customScalarAdapters);
            }
        }
        if (closeAnalytics == null) {
            C46471f.m146418a(reader, "closeAnalytics");
            throw new KotlinNothingValueException();
        }
        if (content == null) {
            C46471f.m146418a(reader, "content");
            throw new KotlinNothingValueException();
        }
        if (footer == null) {
            C46471f.m146418a(reader, "footer");
            throw new KotlinNothingValueException();
        }
        if (trigger != null) {
            return new MishopUINonFullscreenDialog(closeAnalytics, content, footer, trigger);
        }
        C46471f.m146418a(reader, "trigger");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull MishopUINonFullscreenDialog value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("closeAnalytics");
        C46463b.m146339c(C84258z1.f347215a, true).toJson(writer, customScalarAdapters, value.getCloseAnalytics());
        writer.mo193593r0("content");
        C46463b.m146340d(C84153a2.f346865a, false, 1, null).toJson(writer, customScalarAdapters, value.getContent());
        writer.mo193593r0("footer");
        C46463b.m146340d(C84163c2.f346900a, false, 1, null).toJson(writer, customScalarAdapters, value.getFooter());
        writer.mo193593r0("trigger");
        C46463b.m146339c(C84183g2.f346941a, true).toJson(writer, customScalarAdapters, value.getTrigger());
    }
}
