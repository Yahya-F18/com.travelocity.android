package rb0;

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
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;
import rb0.ManageExternalItemsEntryPointManageItemsAction;

/* compiled from: ManageExternalItemsEntryPointManageItemsActionImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lrb0/x0;", "Lma/a;", "Lrb0/v0;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lrb0/v0;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lrb0/v0;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: rb0.x0 */
/* loaded from: classes16.dex */
public final class C64016x0 implements InterfaceC46460a<ManageExternalItemsEntryPointManageItemsAction> {

    /* renamed from: a */
    @NotNull
    public static final C64016x0 f255308a = new C64016x0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("primary", "sections", "toolbar", "submitButton", "analytics", "toolbarButton");

    /* renamed from: c */
    public static final int f255310c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public ManageExternalItemsEntryPointManageItemsAction fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        List listFromJson = null;
        ManageExternalItemsEntryPointManageItemsAction.Toolbar toolbar = null;
        ManageExternalItemsEntryPointManageItemsAction.SubmitButton submitButton = null;
        ManageExternalItemsEntryPointManageItemsAction.Analytics analytics = null;
        ManageExternalItemsEntryPointManageItemsAction.ToolbarButton toolbarButton = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                listFromJson = C46463b.m146337a(C46463b.m146339c(C64020y0.f255320a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                toolbar = (ManageExternalItemsEntryPointManageItemsAction.Toolbar) C46463b.m146339c(C63925a1.f254920a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                submitButton = (ManageExternalItemsEntryPointManageItemsAction.SubmitButton) C46463b.m146339c(C64024z0.f255332a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 4) {
                analytics = (ManageExternalItemsEntryPointManageItemsAction.Analytics) C46463b.m146339c(C64012w0.f255289a, true).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 5) {
                    break;
                }
                toolbarButton = (ManageExternalItemsEntryPointManageItemsAction.ToolbarButton) C46463b.m146338b(C46463b.m146339c(C63929b1.f254935a, true)).fromJson(reader, customScalarAdapters);
            }
        }
        if (strFromJson == null) {
            C46471f.m146418a(reader, "primary");
            throw new KotlinNothingValueException();
        }
        if (listFromJson == null) {
            C46471f.m146418a(reader, "sections");
            throw new KotlinNothingValueException();
        }
        if (toolbar == null) {
            C46471f.m146418a(reader, "toolbar");
            throw new KotlinNothingValueException();
        }
        if (submitButton == null) {
            C46471f.m146418a(reader, "submitButton");
            throw new KotlinNothingValueException();
        }
        if (analytics != null) {
            return new ManageExternalItemsEntryPointManageItemsAction(strFromJson, listFromJson, toolbar, submitButton, analytics, toolbarButton);
        }
        C46471f.m146418a(reader, "analytics");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull ManageExternalItemsEntryPointManageItemsAction value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("primary");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getPrimary());
        writer.mo193593r0("sections");
        C46463b.m146337a(C46463b.m146339c(C64020y0.f255320a, true)).toJson(writer, customScalarAdapters, value.m199098e());
        writer.mo193593r0("toolbar");
        C46463b.m146339c(C63925a1.f254920a, true).toJson(writer, customScalarAdapters, value.getToolbar());
        writer.mo193593r0("submitButton");
        C46463b.m146339c(C64024z0.f255332a, true).toJson(writer, customScalarAdapters, value.getSubmitButton());
        writer.mo193593r0("analytics");
        C46463b.m146339c(C64012w0.f255289a, true).toJson(writer, customScalarAdapters, value.getAnalytics());
        writer.mo193593r0("toolbarButton");
        C46463b.m146338b(C46463b.m146339c(C63929b1.f254935a, true)).toJson(writer, customScalarAdapters, value.getToolbarButton());
    }
}
