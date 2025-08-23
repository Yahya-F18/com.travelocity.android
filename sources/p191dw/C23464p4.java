package p191dw;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.InterfaceC46460a;
import md0.ml1;
import md0.ol1;
import nd0.C54218gh;
import nd0.C54291ih;
import org.jetbrains.annotations.NotNull;
import p191dw.IdentitySocialAuthButton;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: IdentitySocialAuthButtonImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Ldw/p4;", "Lma/a;", "Ldw/i4;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Ldw/i4;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Ldw/i4;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: dw.p4 */
/* loaded from: classes15.dex */
public final class C23464p4 implements InterfaceC46460a<IdentitySocialAuthButton> {

    /* renamed from: a */
    @NotNull
    public static final C23464p4 f82027a = new C23464p4();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("action", PillElement.JSON_PROPERTY_LABEL, "mark", "buttonType", "socialType");

    /* renamed from: c */
    public static final int f82029c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public IdentitySocialAuthButton fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        IdentitySocialAuthButton.Action action = null;
        String strFromJson = null;
        IdentitySocialAuthButton.Mark mark = null;
        ml1 ml1Var = null;
        ol1 ol1Var = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                action = (IdentitySocialAuthButton.Action) C46463b.m146338b(C46463b.m146339c(C23453o4.f81983a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                mark = (IdentitySocialAuthButton.Mark) C46463b.m146338b(C46463b.m146339c(C23475q4.f82076a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                ml1Var = (ml1) C46463b.m146338b(C54218gh.f216611a).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 4) {
                    return new IdentitySocialAuthButton(action, strFromJson, mark, ml1Var, ol1Var);
                }
                ol1Var = (ol1) C46463b.m146338b(C54291ih.f216686a).fromJson(reader, customScalarAdapters);
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull IdentitySocialAuthButton value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("action");
        C46463b.m146338b(C46463b.m146339c(C23453o4.f81983a, true)).toJson(writer, customScalarAdapters, value.getAction());
        writer.mo193593r0(PillElement.JSON_PROPERTY_LABEL);
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getLabel());
        writer.mo193593r0("mark");
        C46463b.m146338b(C46463b.m146339c(C23475q4.f82076a, true)).toJson(writer, customScalarAdapters, value.getMark());
        writer.mo193593r0("buttonType");
        C46463b.m146338b(C54218gh.f216611a).toJson(writer, customScalarAdapters, value.getButtonType());
        writer.mo193593r0("socialType");
        C46463b.m146338b(C54291ih.f216686a).toJson(writer, customScalarAdapters, value.getSocialType());
    }
}
