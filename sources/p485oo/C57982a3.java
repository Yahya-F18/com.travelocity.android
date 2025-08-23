package p485oo;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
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
import md0.qv0;
import md0.vm0;
import nd0.C54286ib;
import nd0.C54726u9;
import org.jetbrains.annotations.NotNull;
import p485oo.ExperimentalLink;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: ExperimentalLinkImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Loo/a3;", "Lma/a;", "Loo/u2;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Loo/u2;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Loo/u2;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "fast-track_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: oo.a3 */
/* loaded from: classes14.dex */
public final class C57982a3 implements InterfaceC46460a<ExperimentalLink> {

    /* renamed from: a */
    @NotNull
    public static final C57982a3 f230582a = new C57982a3();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("disabled", TextNodeElement.JSON_PROPERTY_TEXT, IconElement.JSON_PROPERTY_ICON, "iconPosition", "action", "inlineSpaceV2");

    /* renamed from: c */
    public static final int f230584c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public ExperimentalLink fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Boolean boolFromJson = null;
        String strFromJson = null;
        ExperimentalLink.Icon icon = null;
        vm0 vm0Var = null;
        ExperimentalLink.Action action = null;
        qv0 qv0Var = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                boolFromJson = C46463b.f186418l.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                icon = (ExperimentalLink.Icon) C46463b.m146338b(C46463b.m146339c(C57988b3.f230600a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                vm0Var = (vm0) C46463b.m146338b(C54726u9.f217126a).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 4) {
                action = (ExperimentalLink.Action) C46463b.m146339c(C58122z2.f231176a, true).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 5) {
                    break;
                }
                qv0Var = (qv0) C46463b.m146338b(C54286ib.f216681a).fromJson(reader, customScalarAdapters);
            }
        }
        if (strFromJson == null) {
            C46471f.m146418a(reader, TextNodeElement.JSON_PROPERTY_TEXT);
            throw new KotlinNothingValueException();
        }
        if (action != null) {
            return new ExperimentalLink(boolFromJson, strFromJson, icon, vm0Var, action, qv0Var);
        }
        C46471f.m146418a(reader, "action");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull ExperimentalLink value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("disabled");
        C46463b.f186418l.toJson(writer, customScalarAdapters, value.getDisabled());
        writer.mo193593r0(TextNodeElement.JSON_PROPERTY_TEXT);
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getText());
        writer.mo193593r0(IconElement.JSON_PROPERTY_ICON);
        C46463b.m146338b(C46463b.m146339c(C57988b3.f230600a, true)).toJson(writer, customScalarAdapters, value.getIcon());
        writer.mo193593r0("iconPosition");
        C46463b.m146338b(C54726u9.f217126a).toJson(writer, customScalarAdapters, value.getIconPosition());
        writer.mo193593r0("action");
        C46463b.m146339c(C58122z2.f231176a, true).toJson(writer, customScalarAdapters, value.getAction());
        writer.mo193593r0("inlineSpaceV2");
        C46463b.m146338b(C54286ib.f216681a).toJson(writer, customScalarAdapters, value.getInlineSpaceV2());
    }
}
