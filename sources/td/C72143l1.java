package td;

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
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;
import td.SocialConnectionsDialog;

/* compiled from: SocialConnectionsDialogImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Ltd/l1;", "Lma/a;", "Ltd/e1;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Ltd/e1;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Ltd/e1;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "connections_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: td.l1 */
/* loaded from: classes12.dex */
public final class C72143l1 implements InterfaceC46460a<SocialConnectionsDialog> {

    /* renamed from: a */
    @NotNull
    public static final C72143l1 f289270a = new C72143l1();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("__typename", "primaryButton", "secondaryButton", "dismissButton", TextNodeElement.JSON_PROPERTY_TEXT, "analytics");

    /* renamed from: c */
    public static final int f289272c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public SocialConnectionsDialog fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        SocialConnectionsDialog.PrimaryButton primaryButton = null;
        SocialConnectionsDialog.SecondaryButton secondaryButton = null;
        SocialConnectionsDialog.DismissButton dismissButton = null;
        List listFromJson = null;
        List listFromJson2 = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                primaryButton = (SocialConnectionsDialog.PrimaryButton) C46463b.m146338b(C46463b.m146339c(C72137j1.f289251a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                secondaryButton = (SocialConnectionsDialog.SecondaryButton) C46463b.m146338b(C46463b.m146339c(C72140k1.f289261a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                dismissButton = (SocialConnectionsDialog.DismissButton) C46463b.m146339c(C72128g1.f289212a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 4) {
                listFromJson = C46463b.m146337a(C46463b.m146339c(C72146m1.f289279a, true)).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 5) {
                    break;
                }
                listFromJson2 = C46463b.m146337a(C46463b.m146340d(C72125f1.f289203a, false, 1, null)).fromJson(reader, customScalarAdapters);
            }
        }
        if (strFromJson == null) {
            C46471f.m146418a(reader, "__typename");
            throw new KotlinNothingValueException();
        }
        if (dismissButton == null) {
            C46471f.m146418a(reader, "dismissButton");
            throw new KotlinNothingValueException();
        }
        if (listFromJson == null) {
            C46471f.m146418a(reader, TextNodeElement.JSON_PROPERTY_TEXT);
            throw new KotlinNothingValueException();
        }
        if (listFromJson2 != null) {
            return new SocialConnectionsDialog(strFromJson, primaryButton, secondaryButton, dismissButton, listFromJson, listFromJson2);
        }
        C46471f.m146418a(reader, "analytics");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull SocialConnectionsDialog value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
        writer.mo193593r0("primaryButton");
        C46463b.m146338b(C46463b.m146339c(C72137j1.f289251a, true)).toJson(writer, customScalarAdapters, value.getPrimaryButton());
        writer.mo193593r0("secondaryButton");
        C46463b.m146338b(C46463b.m146339c(C72140k1.f289261a, true)).toJson(writer, customScalarAdapters, value.getSecondaryButton());
        writer.mo193593r0("dismissButton");
        C46463b.m146339c(C72128g1.f289212a, true).toJson(writer, customScalarAdapters, value.getDismissButton());
        writer.mo193593r0(TextNodeElement.JSON_PROPERTY_TEXT);
        C46463b.m146337a(C46463b.m146339c(C72146m1.f289279a, true)).toJson(writer, customScalarAdapters, value.m225070e());
        writer.mo193593r0("analytics");
        C46463b.m146337a(C46463b.m146340d(C72125f1.f289203a, false, 1, null)).toJson(writer, customScalarAdapters, value.m225066a());
    }
}
