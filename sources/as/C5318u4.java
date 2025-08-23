package as;

import as.FlightsSeatLegendVariantFragment;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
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
import md0.ka1;
import md0.pa1;
import nd0.C54657se;
import nd0.C54694te;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: FlightsSeatLegendVariantFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Las/u4;", "Lma/a;", "Las/r4$b;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Las/r4$b;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Las/r4$b;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: as.u4 */
/* loaded from: classes14.dex */
public final class C5318u4 implements InterfaceC46460a<FlightsSeatLegendVariantFragment.LegendCard> {

    /* renamed from: a */
    @NotNull
    public static final C5318u4 f28851a = new C5318u4();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("accessibilityMessage", "hasBorder", "theme", IconElement.JSON_PROPERTY_ICON, TextNodeElement.JSON_PROPERTY_TEXT, "__typename");

    /* renamed from: c */
    public static final int f28853c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public FlightsSeatLegendVariantFragment.LegendCard fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        ka1 ka1VarFromJson = null;
        pa1 pa1Var = null;
        FlightsSeatLegendVariantFragment.Icon icon = null;
        FlightsSeatLegendVariantFragment.Text text = null;
        String strFromJson2 = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                ka1VarFromJson = C54657se.f217057a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                pa1Var = (pa1) C46463b.m146338b(C54694te.f217094a).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                icon = (FlightsSeatLegendVariantFragment.Icon) C46463b.m146338b(C46463b.m146339c(C5311t4.f28824a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 4) {
                text = (FlightsSeatLegendVariantFragment.Text) C46463b.m146338b(C46463b.m146339c(C5325v4.f28871a, true)).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 5) {
                    break;
                }
                strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            }
        }
        if (ka1VarFromJson == null) {
            C46471f.m146418a(reader, "hasBorder");
            throw new KotlinNothingValueException();
        }
        if (strFromJson2 != null) {
            return new FlightsSeatLegendVariantFragment.LegendCard(strFromJson, ka1VarFromJson, pa1Var, icon, text, strFromJson2);
        }
        C46471f.m146418a(reader, "__typename");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull FlightsSeatLegendVariantFragment.LegendCard value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("accessibilityMessage");
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getAccessibilityMessage());
        writer.mo193593r0("hasBorder");
        C54657se.f217057a.toJson(writer, customScalarAdapters, value.getHasBorder());
        writer.mo193593r0("theme");
        C46463b.m146338b(C54694te.f217094a).toJson(writer, customScalarAdapters, value.getTheme());
        writer.mo193593r0(IconElement.JSON_PROPERTY_ICON);
        C46463b.m146338b(C46463b.m146339c(C5311t4.f28824a, true)).toJson(writer, customScalarAdapters, value.getIcon());
        writer.mo193593r0(TextNodeElement.JSON_PROPERTY_TEXT);
        C46463b.m146338b(C46463b.m146339c(C5325v4.f28871a, true)).toJson(writer, customScalarAdapters, value.getText());
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
    }
}
