package p819zq;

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
import p819zq.CrossSellLegalDisclaimerDialogFragment;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: CrossSellLegalDisclaimerDialogFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lzq/t;", "Lma/a;", "Lzq/q;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lzq/q;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lzq/q;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: zq.t */
/* loaded from: classes14.dex */
public final class C88239t implements InterfaceC46460a<CrossSellLegalDisclaimerDialogFragment> {

    /* renamed from: a */
    @NotNull
    public static final C88239t f365123a = new C88239t();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("dialog", "graphic", "content", "analytics");

    /* renamed from: c */
    public static final int f365125c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public CrossSellLegalDisclaimerDialogFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        CrossSellLegalDisclaimerDialogFragment.Dialog dialog = null;
        CrossSellLegalDisclaimerDialogFragment.Graphic graphic = null;
        List list = null;
        CrossSellLegalDisclaimerDialogFragment.Analytics analytics = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                dialog = (CrossSellLegalDisclaimerDialogFragment.Dialog) C46463b.m146340d(C88242u.f365132a, false, 1, null).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                graphic = (CrossSellLegalDisclaimerDialogFragment.Graphic) C46463b.m146339c(C88248w.f365168a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.f186407a)).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 3) {
                    break;
                }
                analytics = (CrossSellLegalDisclaimerDialogFragment.Analytics) C46463b.m146339c(C88233r.f365105a, true).fromJson(reader, customScalarAdapters);
            }
        }
        if (dialog == null) {
            C46471f.m146418a(reader, "dialog");
            throw new KotlinNothingValueException();
        }
        if (graphic == null) {
            C46471f.m146418a(reader, "graphic");
            throw new KotlinNothingValueException();
        }
        if (analytics != null) {
            return new CrossSellLegalDisclaimerDialogFragment(dialog, graphic, list, analytics);
        }
        C46471f.m146418a(reader, "analytics");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull CrossSellLegalDisclaimerDialogFragment value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("dialog");
        C46463b.m146340d(C88242u.f365132a, false, 1, null).toJson(writer, customScalarAdapters, value.getDialog());
        writer.mo193593r0("graphic");
        C46463b.m146339c(C88248w.f365168a, true).toJson(writer, customScalarAdapters, value.getGraphic());
        writer.mo193593r0("content");
        C46463b.m146338b(C46463b.m146337a(C46463b.f186407a)).toJson(writer, customScalarAdapters, value.m277679b());
        writer.mo193593r0("analytics");
        C46463b.m146339c(C88233r.f365105a, true).toJson(writer, customScalarAdapters, value.getAnalytics());
    }
}
