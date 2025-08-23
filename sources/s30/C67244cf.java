package s30;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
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
import md0.e24;
import nd0.C54233gw;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;
import s30.TripsMenuItemToggle;

/* compiled from: TripsMenuItemToggleImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Ls30/cf;", "Lma/a;", "Ls30/ye;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Ls30/ye;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Ls30/ye;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: s30.cf */
/* loaded from: classes16.dex */
public final class C67244cf implements InterfaceC46460a<TripsMenuItemToggle> {

    /* renamed from: a */
    @NotNull
    public static final C67244cf f269065a = new C67244cf();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("disabledMenuItem", "enabledMenuItem", "initialStatus", "signal", "primary", TextNodeElement.JSON_PROPERTY_TEXT);

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public TripsMenuItemToggle fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        TripsMenuItemToggle.DisabledMenuItem disabledMenuItem = null;
        TripsMenuItemToggle.EnabledMenuItem enabledMenuItem = null;
        e24 e24VarFromJson = null;
        TripsMenuItemToggle.Signal signal = null;
        String strFromJson = null;
        String strFromJson2 = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                disabledMenuItem = (TripsMenuItemToggle.DisabledMenuItem) C46463b.m146338b(C46463b.m146339c(C67871ze.f271345a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                enabledMenuItem = (TripsMenuItemToggle.EnabledMenuItem) C46463b.m146338b(C46463b.m146339c(C67188af.f268899a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                e24VarFromJson = C54233gw.f216626a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                signal = (TripsMenuItemToggle.Signal) C46463b.m146338b(C46463b.m146339c(C67216bf.f269008a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 4) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 5) {
                    break;
                }
                strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            }
        }
        if (e24VarFromJson == null) {
            C46471f.m146418a(reader, "initialStatus");
            throw new KotlinNothingValueException();
        }
        if (strFromJson == null) {
            C46471f.m146418a(reader, "primary");
            throw new KotlinNothingValueException();
        }
        if (strFromJson2 != null) {
            return new TripsMenuItemToggle(disabledMenuItem, enabledMenuItem, e24VarFromJson, signal, strFromJson, strFromJson2);
        }
        C46471f.m146418a(reader, TextNodeElement.JSON_PROPERTY_TEXT);
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull TripsMenuItemToggle value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("disabledMenuItem");
        C46463b.m146338b(C46463b.m146339c(C67871ze.f271345a, true)).toJson(writer, customScalarAdapters, value.getDisabledMenuItem());
        writer.mo193593r0("enabledMenuItem");
        C46463b.m146338b(C46463b.m146339c(C67188af.f268899a, true)).toJson(writer, customScalarAdapters, value.getEnabledMenuItem());
        writer.mo193593r0("initialStatus");
        C54233gw.f216626a.toJson(writer, customScalarAdapters, value.getInitialStatus());
        writer.mo193593r0("signal");
        C46463b.m146338b(C46463b.m146339c(C67216bf.f269008a, true)).toJson(writer, customScalarAdapters, value.getSignal());
        writer.mo193593r0("primary");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getPrimary());
        writer.mo193593r0(TextNodeElement.JSON_PROPERTY_TEXT);
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getText());
    }
}
