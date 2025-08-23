package p734xb;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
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
import p699wb.InstallmentPlanQuery;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: InstallmentPlanQuery_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lxb/e9;", "Lma/a;", "Lwb/j0$h;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lwb/j0$h;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lwb/j0$h;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "multi-item_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xb.e9 */
/* loaded from: classes12.dex */
public final class C82004e9 implements InterfaceC46460a<InstallmentPlanQuery.OnKlarnaAppDetails> {

    /* renamed from: a */
    @NotNull
    public static final C82004e9 f339031a = new C82004e9();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q(TextNodeElement.JSON_PROPERTY_TEXT, "link", "logo", "secondaryText");

    /* renamed from: c */
    public static final int f339033c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public InstallmentPlanQuery.OnKlarnaAppDetails fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        InstallmentPlanQuery.Text text = null;
        InstallmentPlanQuery.Link link = null;
        InstallmentPlanQuery.Logo logo = null;
        InstallmentPlanQuery.SecondaryText secondaryText = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                text = (InstallmentPlanQuery.Text) C46463b.m146339c(C82044g9.f339143a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                link = (InstallmentPlanQuery.Link) C46463b.m146339c(C81964c9.f338927a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                logo = (InstallmentPlanQuery.Logo) C46463b.m146339c(C81984d9.f338975a, true).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 3) {
                    break;
                }
                secondaryText = (InstallmentPlanQuery.SecondaryText) C46463b.m146338b(C46463b.m146339c(C82024f9.f339089a, true)).fromJson(reader, customScalarAdapters);
            }
        }
        if (text == null) {
            C46471f.m146418a(reader, TextNodeElement.JSON_PROPERTY_TEXT);
            throw new KotlinNothingValueException();
        }
        if (link == null) {
            C46471f.m146418a(reader, "link");
            throw new KotlinNothingValueException();
        }
        if (logo != null) {
            return new InstallmentPlanQuery.OnKlarnaAppDetails(text, link, logo, secondaryText);
        }
        C46471f.m146418a(reader, "logo");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull InstallmentPlanQuery.OnKlarnaAppDetails value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0(TextNodeElement.JSON_PROPERTY_TEXT);
        C46463b.m146339c(C82044g9.f339143a, true).toJson(writer, customScalarAdapters, value.getText());
        writer.mo193593r0("link");
        C46463b.m146339c(C81964c9.f338927a, true).toJson(writer, customScalarAdapters, value.getLink());
        writer.mo193593r0("logo");
        C46463b.m146339c(C81984d9.f338975a, true).toJson(writer, customScalarAdapters, value.getLogo());
        writer.mo193593r0("secondaryText");
        C46463b.m146338b(C46463b.m146339c(C82024f9.f339089a, true)).toJson(writer, customScalarAdapters, value.getSecondaryText());
    }
}
