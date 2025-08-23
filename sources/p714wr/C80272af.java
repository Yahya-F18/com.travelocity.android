package p714wr;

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
import md0.hn0;
import md0.vm0;
import nd0.C54726u9;
import nd0.C54763v9;
import org.jetbrains.annotations.NotNull;
import p714wr.FlightsStandardLinkFragment;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: FlightsStandardLinkFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lwr/af;", "Lma/a;", "Lwr/ye;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lwr/ye;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lwr/ye;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wr.af */
/* loaded from: classes14.dex */
public final class C80272af implements InterfaceC46460a<FlightsStandardLinkFragment> {

    /* renamed from: a */
    @NotNull
    public static final C80272af f331882a = new C80272af();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("action", "standardLinkIcon", "iconPosition", "size", TextNodeElement.JSON_PROPERTY_TEXT, "disabled", "egdsElementId");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public FlightsStandardLinkFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Boolean boolFromJson = null;
        FlightsStandardLinkFragment.Action action = null;
        FlightsStandardLinkFragment.StandardLinkIcon standardLinkIcon = null;
        vm0 vm0Var = null;
        hn0 hn0VarFromJson = null;
        String strFromJson = null;
        String strFromJson2 = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    action = (FlightsStandardLinkFragment.Action) C46463b.m146339c(C80795ze.f333893a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    standardLinkIcon = (FlightsStandardLinkFragment.StandardLinkIcon) C46463b.m146338b(C46463b.m146339c(C80293bf.f332004a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    vm0Var = (vm0) C46463b.m146338b(C54726u9.f217126a).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    hn0VarFromJson = C54763v9.f217163a.fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    boolFromJson = C46463b.f186412f.fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (action == null) {
                        C46471f.m146418a(reader, "action");
                        throw new KotlinNothingValueException();
                    }
                    if (hn0VarFromJson == null) {
                        C46471f.m146418a(reader, "size");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson == null) {
                        C46471f.m146418a(reader, TextNodeElement.JSON_PROPERTY_TEXT);
                        throw new KotlinNothingValueException();
                    }
                    if (boolFromJson != null) {
                        return new FlightsStandardLinkFragment(action, standardLinkIcon, vm0Var, hn0VarFromJson, strFromJson, boolFromJson.booleanValue(), strFromJson2);
                    }
                    C46471f.m146418a(reader, "disabled");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull FlightsStandardLinkFragment value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("action");
        C46463b.m146339c(C80795ze.f333893a, true).toJson(writer, customScalarAdapters, value.getAction());
        writer.mo193593r0("standardLinkIcon");
        C46463b.m146338b(C46463b.m146339c(C80293bf.f332004a, true)).toJson(writer, customScalarAdapters, value.getStandardLinkIcon());
        writer.mo193593r0("iconPosition");
        C46463b.m146338b(C54726u9.f217126a).toJson(writer, customScalarAdapters, value.getIconPosition());
        writer.mo193593r0("size");
        C54763v9.f217163a.toJson(writer, customScalarAdapters, value.getSize());
        writer.mo193593r0(TextNodeElement.JSON_PROPERTY_TEXT);
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getText());
        writer.mo193593r0("disabled");
        C46463b.f186412f.toJson(writer, customScalarAdapters, Boolean.valueOf(value.getDisabled()));
        writer.mo193593r0("egdsElementId");
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getEgdsElementId());
    }
}
