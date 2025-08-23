package td;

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
import td.OtherProfileDetailsCtas;

/* compiled from: OtherProfileDetailsCtasImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Ltd/f;", "Lma/a;", "Ltd/c;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Ltd/c;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Ltd/c;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "connections_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: td.f */
/* loaded from: classes12.dex */
public final class C72123f implements InterfaceC46460a<OtherProfileDetailsCtas> {

    /* renamed from: a */
    @NotNull
    public static final C72123f f289197a = new C72123f();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("__typename", "chatButton", "chatDialog", "removeButton", "removeDialog");

    /* renamed from: c */
    public static final int f289199c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public OtherProfileDetailsCtas fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        OtherProfileDetailsCtas.ChatButton chatButton = null;
        OtherProfileDetailsCtas.ChatDialog chatDialog = null;
        OtherProfileDetailsCtas.RemoveButton removeButton = null;
        OtherProfileDetailsCtas.RemoveDialog removeDialog = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                chatButton = (OtherProfileDetailsCtas.ChatButton) C46463b.m146339c(C72117d.f289161a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                chatDialog = (OtherProfileDetailsCtas.ChatDialog) C46463b.m146339c(C72120e.f289170a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                removeButton = (OtherProfileDetailsCtas.RemoveButton) C46463b.m146339c(C72126g.f289206a, true).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 4) {
                    break;
                }
                removeDialog = (OtherProfileDetailsCtas.RemoveDialog) C46463b.m146339c(C72129h.f289215a, true).fromJson(reader, customScalarAdapters);
            }
        }
        if (strFromJson == null) {
            C46471f.m146418a(reader, "__typename");
            throw new KotlinNothingValueException();
        }
        if (chatButton == null) {
            C46471f.m146418a(reader, "chatButton");
            throw new KotlinNothingValueException();
        }
        if (chatDialog == null) {
            C46471f.m146418a(reader, "chatDialog");
            throw new KotlinNothingValueException();
        }
        if (removeButton == null) {
            C46471f.m146418a(reader, "removeButton");
            throw new KotlinNothingValueException();
        }
        if (removeDialog != null) {
            return new OtherProfileDetailsCtas(strFromJson, chatButton, chatDialog, removeButton, removeDialog);
        }
        C46471f.m146418a(reader, "removeDialog");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull OtherProfileDetailsCtas value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
        writer.mo193593r0("chatButton");
        C46463b.m146339c(C72117d.f289161a, true).toJson(writer, customScalarAdapters, value.getChatButton());
        writer.mo193593r0("chatDialog");
        C46463b.m146339c(C72120e.f289170a, true).toJson(writer, customScalarAdapters, value.getChatDialog());
        writer.mo193593r0("removeButton");
        C46463b.m146339c(C72126g.f289206a, true).toJson(writer, customScalarAdapters, value.getRemoveButton());
        writer.mo193593r0("removeDialog");
        C46463b.m146339c(C72129h.f289215a, true).toJson(writer, customScalarAdapters, value.getRemoveDialog());
    }
}
