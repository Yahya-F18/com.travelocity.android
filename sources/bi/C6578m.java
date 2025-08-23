package bi;

import ai.EgLabsTripCollaborationOnboardingScreenQuery;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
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
import md0.tn3;
import nd0.C54783vt;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: EgLabsTripCollaborationOnboardingScreenQuery_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lbi/m;", "Lma/a;", "Lai/a$n;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lai/a$n;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lai/a$n;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "one-graph-experience_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: bi.m */
/* loaded from: classes13.dex */
public final class C6578m implements InterfaceC46460a<EgLabsTripCollaborationOnboardingScreenQuery.TravelingWithGroupSection> {

    /* renamed from: a */
    @NotNull
    public static final C6578m f34630a = new C6578m();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q(IconElement.JSON_PROPERTY_ICON, "__typename", "primaryText", "primaryTextWeight", "secondaryText", "secondaryTextWeight");

    /* renamed from: c */
    public static final int f34632c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public EgLabsTripCollaborationOnboardingScreenQuery.TravelingWithGroupSection fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        EgLabsTripCollaborationOnboardingScreenQuery.Icon1 icon1 = null;
        String strFromJson = null;
        String strFromJson2 = null;
        tn3 tn3VarFromJson = null;
        String strFromJson3 = null;
        tn3 tn3VarFromJson2 = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                icon1 = (EgLabsTripCollaborationOnboardingScreenQuery.Icon1) C46463b.m146339c(C6568h.f34600a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                tn3VarFromJson = C54783vt.f217183a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 4) {
                strFromJson3 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 5) {
                    break;
                }
                tn3VarFromJson2 = C54783vt.f217183a.fromJson(reader, customScalarAdapters);
            }
        }
        if (icon1 == null) {
            C46471f.m146418a(reader, IconElement.JSON_PROPERTY_ICON);
            throw new KotlinNothingValueException();
        }
        if (strFromJson == null) {
            C46471f.m146418a(reader, "__typename");
            throw new KotlinNothingValueException();
        }
        if (strFromJson2 == null) {
            C46471f.m146418a(reader, "primaryText");
            throw new KotlinNothingValueException();
        }
        if (tn3VarFromJson == null) {
            C46471f.m146418a(reader, "primaryTextWeight");
            throw new KotlinNothingValueException();
        }
        if (strFromJson3 == null) {
            C46471f.m146418a(reader, "secondaryText");
            throw new KotlinNothingValueException();
        }
        if (tn3VarFromJson2 != null) {
            return new EgLabsTripCollaborationOnboardingScreenQuery.TravelingWithGroupSection(icon1, strFromJson, strFromJson2, tn3VarFromJson, strFromJson3, tn3VarFromJson2);
        }
        C46471f.m146418a(reader, "secondaryTextWeight");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull EgLabsTripCollaborationOnboardingScreenQuery.TravelingWithGroupSection value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0(IconElement.JSON_PROPERTY_ICON);
        C46463b.m146339c(C6568h.f34600a, true).toJson(writer, customScalarAdapters, value.getIcon());
        writer.mo193593r0("__typename");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.get__typename());
        writer.mo193593r0("primaryText");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getPrimaryText());
        writer.mo193593r0("primaryTextWeight");
        C54783vt c54783vt = C54783vt.f217183a;
        c54783vt.toJson(writer, customScalarAdapters, value.getPrimaryTextWeight());
        writer.mo193593r0("secondaryText");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getSecondaryText());
        writer.mo193593r0("secondaryTextWeight");
        c54783vt.toJson(writer, customScalarAdapters, value.getSecondaryTextWeight());
    }
}
