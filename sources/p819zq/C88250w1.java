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
import md0.uq4;
import nd0.C54491nx;
import org.jetbrains.annotations.NotNull;
import p819zq.PackageUIActionDialogFooterButton;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: PackageUIActionDialogFooterButtonImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lzq/w1;", "Lma/a;", "Lzq/p1$g;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lzq/p1$g;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lzq/p1$g;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: zq.w1 */
/* loaded from: classes14.dex */
public final class C88250w1 implements InterfaceC46460a<PackageUIActionDialogFooterButton.OnPackageUIActionDialogSearchLinkAction> {

    /* renamed from: a */
    @NotNull
    public static final C88250w1 f365174a = new C88250w1();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("newTabAccessibilityText", "analytics", "resource", "target");

    /* renamed from: c */
    public static final int f365176c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public PackageUIActionDialogFooterButton.OnPackageUIActionDialogSearchLinkAction fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        PackageUIActionDialogFooterButton.Analytics1 analytics1 = null;
        PackageUIActionDialogFooterButton.Resource resource = null;
        uq4 uq4VarFromJson = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                analytics1 = (PackageUIActionDialogFooterButton.Analytics1) C46463b.m146340d(C88232q1.f365102a, false, 1, null).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                resource = (PackageUIActionDialogFooterButton.Resource) C46463b.m146339c(C88256y1.f365196a, true).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 3) {
                    break;
                }
                uq4VarFromJson = C54491nx.f216891a.fromJson(reader, customScalarAdapters);
            }
        }
        if (analytics1 == null) {
            C46471f.m146418a(reader, "analytics");
            throw new KotlinNothingValueException();
        }
        if (resource == null) {
            C46471f.m146418a(reader, "resource");
            throw new KotlinNothingValueException();
        }
        if (uq4VarFromJson != null) {
            return new PackageUIActionDialogFooterButton.OnPackageUIActionDialogSearchLinkAction(strFromJson, analytics1, resource, uq4VarFromJson);
        }
        C46471f.m146418a(reader, "target");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull PackageUIActionDialogFooterButton.OnPackageUIActionDialogSearchLinkAction value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("newTabAccessibilityText");
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getNewTabAccessibilityText());
        writer.mo193593r0("analytics");
        C46463b.m146340d(C88232q1.f365102a, false, 1, null).toJson(writer, customScalarAdapters, value.getAnalytics());
        writer.mo193593r0("resource");
        C46463b.m146339c(C88256y1.f365196a, true).toJson(writer, customScalarAdapters, value.getResource());
        writer.mo193593r0("target");
        C54491nx.f216891a.toJson(writer, customScalarAdapters, value.getTarget());
    }
}
