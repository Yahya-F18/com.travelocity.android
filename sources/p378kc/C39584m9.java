package p378kc;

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
import p378kc.AffiliatesCreateTagForm;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: AffiliatesCreateTagFormImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lkc/m9;", "Lma/a;", "Lkc/l9;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lkc/l9;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lkc/l9;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kc.m9 */
/* loaded from: classes12.dex */
public final class C39584m9 implements InterfaceC46460a<AffiliatesCreateTagForm> {

    /* renamed from: a */
    @NotNull
    public static final C39584m9 f153649a = new C39584m9();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("backButton", "title", "description", "tagHandle", "exampleCustomLink", "createTagButton", "serviceFailureError");

    /* renamed from: c */
    public static final int f153651c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public AffiliatesCreateTagForm fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        AffiliatesCreateTagForm.BackButton backButton = null;
        String strFromJson = null;
        List listFromJson = null;
        AffiliatesCreateTagForm.TagHandle tagHandle = null;
        AffiliatesCreateTagForm.ExampleCustomLink exampleCustomLink = null;
        AffiliatesCreateTagForm.CreateTagButton createTagButton = null;
        String strFromJson2 = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    backButton = (AffiliatesCreateTagForm.BackButton) C46463b.m146339c(C39621n9.f153835a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    listFromJson = C46463b.m146337a(C46463b.m146339c(C39695p9.f154173a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    tagHandle = (AffiliatesCreateTagForm.TagHandle) C46463b.m146339c(C39769r9.f154469a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    exampleCustomLink = (AffiliatesCreateTagForm.ExampleCustomLink) C46463b.m146339c(C39732q9.f154298a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    createTagButton = (AffiliatesCreateTagForm.CreateTagButton) C46463b.m146339c(C39658o9.f153998a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (backButton == null) {
                        C46471f.m146418a(reader, "backButton");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson == null) {
                        C46471f.m146418a(reader, "title");
                        throw new KotlinNothingValueException();
                    }
                    if (listFromJson == null) {
                        C46471f.m146418a(reader, "description");
                        throw new KotlinNothingValueException();
                    }
                    if (tagHandle == null) {
                        C46471f.m146418a(reader, "tagHandle");
                        throw new KotlinNothingValueException();
                    }
                    if (exampleCustomLink == null) {
                        C46471f.m146418a(reader, "exampleCustomLink");
                        throw new KotlinNothingValueException();
                    }
                    if (createTagButton != null) {
                        return new AffiliatesCreateTagForm(backButton, strFromJson, listFromJson, tagHandle, exampleCustomLink, createTagButton, strFromJson2);
                    }
                    C46471f.m146418a(reader, "createTagButton");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull AffiliatesCreateTagForm value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("backButton");
        C46463b.m146339c(C39621n9.f153835a, true).toJson(writer, customScalarAdapters, value.getBackButton());
        writer.mo193593r0("title");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getTitle());
        writer.mo193593r0("description");
        C46463b.m146337a(C46463b.m146339c(C39695p9.f154173a, true)).toJson(writer, customScalarAdapters, value.m118325c());
        writer.mo193593r0("tagHandle");
        C46463b.m146339c(C39769r9.f154469a, true).toJson(writer, customScalarAdapters, value.getTagHandle());
        writer.mo193593r0("exampleCustomLink");
        C46463b.m146339c(C39732q9.f154298a, true).toJson(writer, customScalarAdapters, value.getExampleCustomLink());
        writer.mo193593r0("createTagButton");
        C46463b.m146339c(C39658o9.f153998a, true).toJson(writer, customScalarAdapters, value.getCreateTagButton());
        writer.mo193593r0("serviceFailureError");
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getServiceFailureError());
    }
}
