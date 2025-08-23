package p654uv;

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
import org.jetbrains.annotations.NotNull;
import p654uv.ShoppingListingContainer;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: ShoppingListingContainerImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Luv/n;", "Lma/a;", "Luv/g$c;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Luv/g$c;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Luv/g$c;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: uv.n */
/* loaded from: classes15.dex */
public final class C76520n implements InterfaceC46460a<ShoppingListingContainer.ClickstreamAnalytics> {

    /* renamed from: a */
    @NotNull
    public static final C76520n f310388a = new C76520n();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("presented", "selected", "searchId", "additionalContext", "contentListAttributes", "eventContext");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public ShoppingListingContainer.ClickstreamAnalytics fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        ShoppingListingContainer.Presented presented = null;
        ShoppingListingContainer.Selected selected = null;
        String strFromJson = null;
        ShoppingListingContainer.AdditionalContext additionalContext = null;
        List listFromJson = null;
        List listFromJson2 = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                presented = (ShoppingListingContainer.Presented) C46463b.m146338b(C46463b.m146339c(C76527u.f310402a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                selected = (ShoppingListingContainer.Selected) C46463b.m146338b(C46463b.m146339c(C76528v.f310404a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                additionalContext = (ShoppingListingContainer.AdditionalContext) C46463b.m146340d(C76519m.f310386a, false, 1, null).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 4) {
                listFromJson = C46463b.m146337a(C46463b.m146339c(C76522p.f310392a, true)).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 5) {
                    break;
                }
                listFromJson2 = C46463b.m146337a(C46463b.m146339c(C76523q.f310394a, true)).fromJson(reader, customScalarAdapters);
            }
        }
        if (additionalContext == null) {
            C46471f.m146418a(reader, "additionalContext");
            throw new KotlinNothingValueException();
        }
        if (listFromJson == null) {
            C46471f.m146418a(reader, "contentListAttributes");
            throw new KotlinNothingValueException();
        }
        if (listFromJson2 != null) {
            return new ShoppingListingContainer.ClickstreamAnalytics(presented, selected, strFromJson, additionalContext, listFromJson, listFromJson2);
        }
        C46471f.m146418a(reader, "eventContext");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull ShoppingListingContainer.ClickstreamAnalytics value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("presented");
        C46463b.m146338b(C46463b.m146339c(C76527u.f310402a, true)).toJson(writer, customScalarAdapters, value.getPresented());
        writer.mo193593r0("selected");
        C46463b.m146338b(C46463b.m146339c(C76528v.f310404a, true)).toJson(writer, customScalarAdapters, value.getSelected());
        writer.mo193593r0("searchId");
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getSearchId());
        writer.mo193593r0("additionalContext");
        C46463b.m146340d(C76519m.f310386a, false, 1, null).toJson(writer, customScalarAdapters, value.getAdditionalContext());
        writer.mo193593r0("contentListAttributes");
        C46463b.m146337a(C46463b.m146339c(C76522p.f310392a, true)).toJson(writer, customScalarAdapters, value.m239734b());
        writer.mo193593r0("eventContext");
        C46463b.m146337a(C46463b.m146339c(C76523q.f310394a, true)).toJson(writer, customScalarAdapters, value.m239735c());
    }
}
