package s30;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LayoutFlexElement;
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
import md0.kx0;
import md0.lx0;
import md0.mx0;
import md0.nx0;
import nd0.C54691tb;
import nd0.C54728ub;
import nd0.C54765vb;
import nd0.C54802wb;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: TripsFlexContainerImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Ls30/ha;", "Lma/a;", "Ls30/fa;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Ls30/fa;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Ls30/fa;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: s30.ha */
/* loaded from: classes16.dex */
public final class C67378ha implements InterfaceC46460a<TripsFlexContainer> {

    /* renamed from: a */
    @NotNull
    public static final C67378ha f269666a = new C67378ha();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("__typename", LayoutFlexElement.JSON_PROPERTY_ALIGN_ITEMS, LayoutFlexElement.JSON_PROPERTY_DIRECTION, "elements", LayoutFlexElement.JSON_PROPERTY_WRAP, LayoutFlexElement.JSON_PROPERTY_JUSTIFY_CONTENT);

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public TripsFlexContainer fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        kx0 kx0VarFromJson = null;
        lx0 lx0VarFromJson = null;
        List listFromJson = null;
        nx0 nx0VarFromJson = null;
        mx0 mx0VarFromJson = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                kx0VarFromJson = C54691tb.f217091a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                lx0VarFromJson = C54728ub.f217128a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                listFromJson = C46463b.m146337a(C46463b.m146339c(C67350ga.f269567a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 4) {
                nx0VarFromJson = C54802wb.f217202a.fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 5) {
                    break;
                }
                mx0VarFromJson = C54765vb.f217165a.fromJson(reader, customScalarAdapters);
            }
        }
        if (strFromJson == null) {
            C46471f.m146418a(reader, "__typename");
            throw new KotlinNothingValueException();
        }
        if (kx0VarFromJson == null) {
            C46471f.m146418a(reader, LayoutFlexElement.JSON_PROPERTY_ALIGN_ITEMS);
            throw new KotlinNothingValueException();
        }
        if (lx0VarFromJson == null) {
            C46471f.m146418a(reader, LayoutFlexElement.JSON_PROPERTY_DIRECTION);
            throw new KotlinNothingValueException();
        }
        if (listFromJson == null) {
            C46471f.m146418a(reader, "elements");
            throw new KotlinNothingValueException();
        }
        if (nx0VarFromJson == null) {
            C46471f.m146418a(reader, LayoutFlexElement.JSON_PROPERTY_WRAP);
            throw new KotlinNothingValueException();
        }
        if (mx0VarFromJson != null) {
            return new TripsFlexContainer(strFromJson, kx0VarFromJson, lx0VarFromJson, listFromJson, nx0VarFromJson, mx0VarFromJson);
        }
        C46471f.m146418a(reader, LayoutFlexElement.JSON_PROPERTY_JUSTIFY_CONTENT);
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull TripsFlexContainer value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
        writer.mo193593r0(LayoutFlexElement.JSON_PROPERTY_ALIGN_ITEMS);
        C54691tb.f217091a.toJson(writer, customScalarAdapters, value.getAlignItems());
        writer.mo193593r0(LayoutFlexElement.JSON_PROPERTY_DIRECTION);
        C54728ub.f217128a.toJson(writer, customScalarAdapters, value.getDirection());
        writer.mo193593r0("elements");
        C46463b.m146337a(C46463b.m146339c(C67350ga.f269567a, true)).toJson(writer, customScalarAdapters, value.m211060c());
        writer.mo193593r0(LayoutFlexElement.JSON_PROPERTY_WRAP);
        C54802wb.f217202a.toJson(writer, customScalarAdapters, value.getWrap());
        writer.mo193593r0(LayoutFlexElement.JSON_PROPERTY_JUSTIFY_CONTENT);
        C54765vb.f217165a.toJson(writer, customScalarAdapters, value.getJustifyContent());
    }
}
