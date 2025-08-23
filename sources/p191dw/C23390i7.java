package p191dw;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.InterfaceC46460a;
import md0.EnumC49068lm;
import md0.d73;
import nd0.C54129e2;
import nd0.C54191fr;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: InitialAuthFormSubmitSuccessResponseFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Ldw/i7;", "Lma/a;", "Ldw/g7;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Ldw/g7;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Ldw/g7;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: dw.i7 */
/* loaded from: classes15.dex */
public final class C23390i7 implements InterfaceC46460a<InitialAuthFormSubmitSuccessResponseFragment> {

    /* renamed from: a */
    @NotNull
    public static final C23390i7 f81687a = new C23390i7();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("authenticationFlowVariant", "backButtonATOWidgets", "flowScenario", "outcomeAnalytics", "redirectURL");

    /* renamed from: c */
    public static final int f81689c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public InitialAuthFormSubmitSuccessResponseFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        EnumC49068lm enumC49068lm = null;
        List list = null;
        d73 d73Var = null;
        List list2 = null;
        String strFromJson = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                enumC49068lm = (EnumC49068lm) C46463b.m146338b(C54129e2.f216520a).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C23379h7.f81648a, true))).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                d73Var = (d73) C46463b.m146338b(C54191fr.f216583a).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                list2 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C23401j7.f81731a, true))).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 4) {
                    return new InitialAuthFormSubmitSuccessResponseFragment(enumC49068lm, list, d73Var, list2, strFromJson);
                }
                strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull InitialAuthFormSubmitSuccessResponseFragment value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("authenticationFlowVariant");
        C46463b.m146338b(C54129e2.f216520a).toJson(writer, customScalarAdapters, value.getAuthenticationFlowVariant());
        writer.mo193593r0("backButtonATOWidgets");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C23379h7.f81648a, true))).toJson(writer, customScalarAdapters, value.m68547b());
        writer.mo193593r0("flowScenario");
        C46463b.m146338b(C54191fr.f216583a).toJson(writer, customScalarAdapters, value.getFlowScenario());
        writer.mo193593r0("outcomeAnalytics");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C23401j7.f81731a, true))).toJson(writer, customScalarAdapters, value.m68549d());
        writer.mo193593r0("redirectURL");
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getRedirectURL());
    }
}
