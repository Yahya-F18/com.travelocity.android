package p582rp;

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
import md0.fd1;
import nd0.C54179ff;
import org.jetbrains.annotations.NotNull;
import p582rp.FlightsTravelerTabsFragment;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: FlightsTravelerTabsFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lrp/n0;", "Lma/a;", "Lrp/j0$c;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lrp/j0$c;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lrp/j0$c;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: rp.n0 */
/* loaded from: classes14.dex */
public final class C65835n0 implements InterfaceC46460a<FlightsTravelerTabsFragment.SubLabel> {

    /* renamed from: a */
    @NotNull
    public static final C65835n0 f264398a = new C65835n0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("accessibilityMessage", "selectionState", "subLabelLocalized");

    /* renamed from: c */
    public static final int f264400c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public FlightsTravelerTabsFragment.SubLabel fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        fd1 fd1VarFromJson = null;
        FlightsTravelerTabsFragment.SubLabelLocalized subLabelLocalized = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                fd1VarFromJson = C54179ff.f216571a.fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 2) {
                    break;
                }
                subLabelLocalized = (FlightsTravelerTabsFragment.SubLabelLocalized) C46463b.m146339c(C65837o0.f264404a, true).fromJson(reader, customScalarAdapters);
            }
        }
        if (strFromJson == null) {
            C46471f.m146418a(reader, "accessibilityMessage");
            throw new KotlinNothingValueException();
        }
        if (fd1VarFromJson == null) {
            C46471f.m146418a(reader, "selectionState");
            throw new KotlinNothingValueException();
        }
        if (subLabelLocalized != null) {
            return new FlightsTravelerTabsFragment.SubLabel(strFromJson, fd1VarFromJson, subLabelLocalized);
        }
        C46471f.m146418a(reader, "subLabelLocalized");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull FlightsTravelerTabsFragment.SubLabel value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("accessibilityMessage");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getAccessibilityMessage());
        writer.mo193593r0("selectionState");
        C54179ff.f216571a.toJson(writer, customScalarAdapters, value.getSelectionState());
        writer.mo193593r0("subLabelLocalized");
        C46463b.m146339c(C65837o0.f264404a, true).toJson(writer, customScalarAdapters, value.getSubLabelLocalized());
    }
}
