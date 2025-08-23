package p473od;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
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
import p473od.SocialConnectionsHubSuccessResponse;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: SocialConnectionsHubSuccessResponseImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lod/r1;", "Lma/a;", "Lod/j1;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lod/j1;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lod/j1;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "connections_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: od.r1 */
/* loaded from: classes12.dex */
public final class C57339r1 implements InterfaceC46460a<SocialConnectionsHubSuccessResponse> {

    /* renamed from: a */
    @NotNull
    public static final C57339r1 f227607a = new C57339r1();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("__typename", "impressionAnalytics", "footer", "navigationTitle", "backButton", "sections");

    /* renamed from: c */
    public static final int f227609c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public SocialConnectionsHubSuccessResponse fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        List listFromJson = null;
        SocialConnectionsHubSuccessResponse.Footer footer = null;
        String strFromJson2 = null;
        SocialConnectionsHubSuccessResponse.BackButton backButton = null;
        List listFromJson2 = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                listFromJson = C46463b.m146337a(C46463b.m146340d(C57330o1.f227580a, false, 1, null)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                footer = (SocialConnectionsHubSuccessResponse.Footer) C46463b.m146338b(C46463b.m146340d(C57324m1.f227510a, false, 1, null)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 4) {
                backButton = (SocialConnectionsHubSuccessResponse.BackButton) C46463b.m146340d(C57318k1.f227492a, false, 1, null).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 5) {
                    break;
                }
                listFromJson2 = C46463b.m146337a(C46463b.m146339c(C57336q1.f227598a, true)).fromJson(reader, customScalarAdapters);
            }
        }
        if (strFromJson == null) {
            C46471f.m146418a(reader, "__typename");
            throw new KotlinNothingValueException();
        }
        if (listFromJson == null) {
            C46471f.m146418a(reader, "impressionAnalytics");
            throw new KotlinNothingValueException();
        }
        if (strFromJson2 == null) {
            C46471f.m146418a(reader, "navigationTitle");
            throw new KotlinNothingValueException();
        }
        if (backButton == null) {
            C46471f.m146418a(reader, "backButton");
            throw new KotlinNothingValueException();
        }
        if (listFromJson2 != null) {
            return new SocialConnectionsHubSuccessResponse(strFromJson, listFromJson, footer, strFromJson2, backButton, listFromJson2);
        }
        C46471f.m146418a(reader, "sections");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull SocialConnectionsHubSuccessResponse value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.get__typename());
        writer.mo193593r0("impressionAnalytics");
        C46463b.m146337a(C46463b.m146340d(C57330o1.f227580a, false, 1, null)).toJson(writer, customScalarAdapters, value.m178679c());
        writer.mo193593r0("footer");
        C46463b.m146338b(C46463b.m146340d(C57324m1.f227510a, false, 1, null)).toJson(writer, customScalarAdapters, value.getFooter());
        writer.mo193593r0("navigationTitle");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getNavigationTitle());
        writer.mo193593r0("backButton");
        C46463b.m146340d(C57318k1.f227492a, false, 1, null).toJson(writer, customScalarAdapters, value.getBackButton());
        writer.mo193593r0("sections");
        C46463b.m146337a(C46463b.m146339c(C57336q1.f227598a, true)).toJson(writer, customScalarAdapters, value.m178681e());
    }
}
