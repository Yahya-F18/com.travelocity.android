package p389kt;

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
import md0.uh1;
import md0.vh1;
import md0.wh1;
import nd0.C54217gg;
import nd0.C54254hg;
import nd0.C54290ig;
import org.jetbrains.annotations.NotNull;
import p358jt.HelpCenterVirtualAgentQuery;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: HelpCenterVirtualAgentQuery_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lkt/v1;", "Lma/a;", "Ljt/m$e;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Ljt/m$e;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Ljt/m$e;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "help-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kt.v1 */
/* loaded from: classes14.dex */
public final class C41775v1 implements InterfaceC46460a<HelpCenterVirtualAgentQuery.Icon> {

    /* renamed from: a */
    @NotNull
    public static final C41775v1 f165917a = new C41775v1();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("description", "id", "size", "spotLight", "theme", "title", "token", "withBackground");

    /* renamed from: c */
    public static final int f165919c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public HelpCenterVirtualAgentQuery.Icon fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        String strFromJson2 = null;
        uh1 uh1Var = null;
        vh1 vh1Var = null;
        wh1 wh1Var = null;
        String strFromJson3 = null;
        String strFromJson4 = null;
        Boolean boolFromJson = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    uh1Var = (uh1) C46463b.m146338b(C54217gg.f216610a).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    vh1Var = (vh1) C46463b.m146338b(C54254hg.f216648a).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    wh1Var = (wh1) C46463b.m146338b(C54290ig.f216685a).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    strFromJson3 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    strFromJson4 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    boolFromJson = C46463b.f186418l.fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (strFromJson == null) {
                        C46471f.m146418a(reader, "description");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson2 == null) {
                        C46471f.m146418a(reader, "id");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson4 != null) {
                        return new HelpCenterVirtualAgentQuery.Icon(strFromJson, strFromJson2, uh1Var, vh1Var, wh1Var, strFromJson3, strFromJson4, boolFromJson);
                    }
                    C46471f.m146418a(reader, "token");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull HelpCenterVirtualAgentQuery.Icon value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("description");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getDescription());
        writer.mo193593r0("id");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getId());
        writer.mo193593r0("size");
        C46463b.m146338b(C54217gg.f216610a).toJson(writer, customScalarAdapters, value.getSize());
        writer.mo193593r0("spotLight");
        C46463b.m146338b(C54254hg.f216648a).toJson(writer, customScalarAdapters, value.getSpotLight());
        writer.mo193593r0("theme");
        C46463b.m146338b(C54290ig.f216685a).toJson(writer, customScalarAdapters, value.getTheme());
        writer.mo193593r0("title");
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getTitle());
        writer.mo193593r0("token");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getToken());
        writer.mo193593r0("withBackground");
        C46463b.f186418l.toJson(writer, customScalarAdapters, value.getWithBackground());
    }
}
