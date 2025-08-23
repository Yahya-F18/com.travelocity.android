package p511pc;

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
import p511pc.AffiliatesToolboxMenuSuccessResponseFragment;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: AffiliatesToolboxMenuSuccessResponseFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lpc/h;", "Lma/a;", "Lpc/g;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lpc/g;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lpc/g;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: pc.h */
/* loaded from: classes12.dex */
public final class C59857h implements InterfaceC46460a<AffiliatesToolboxMenuSuccessResponseFragment> {

    /* renamed from: a */
    @NotNull
    public static final C59857h f237916a = new C59857h();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("toolboxButton", "toolboxCoachMark", "menu", "impressionAnalytics");

    /* renamed from: c */
    public static final int f237918c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public AffiliatesToolboxMenuSuccessResponseFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        AffiliatesToolboxMenuSuccessResponseFragment.ToolboxButton toolboxButton = null;
        AffiliatesToolboxMenuSuccessResponseFragment.ToolboxCoachMark toolboxCoachMark = null;
        AffiliatesToolboxMenuSuccessResponseFragment.Menu menu = null;
        List listFromJson = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                toolboxButton = (AffiliatesToolboxMenuSuccessResponseFragment.ToolboxButton) C46463b.m146339c(C59860k.f237925a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                toolboxCoachMark = (AffiliatesToolboxMenuSuccessResponseFragment.ToolboxCoachMark) C46463b.m146339c(C59861l.f237928a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                menu = (AffiliatesToolboxMenuSuccessResponseFragment.Menu) C46463b.m146339c(C59859j.f237922a, true).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 3) {
                    break;
                }
                listFromJson = C46463b.m146337a(C46463b.m146339c(C59858i.f237919a, true)).fromJson(reader, customScalarAdapters);
            }
        }
        if (toolboxButton == null) {
            C46471f.m146418a(reader, "toolboxButton");
            throw new KotlinNothingValueException();
        }
        if (toolboxCoachMark == null) {
            C46471f.m146418a(reader, "toolboxCoachMark");
            throw new KotlinNothingValueException();
        }
        if (menu == null) {
            C46471f.m146418a(reader, "menu");
            throw new KotlinNothingValueException();
        }
        if (listFromJson != null) {
            return new AffiliatesToolboxMenuSuccessResponseFragment(toolboxButton, toolboxCoachMark, menu, listFromJson);
        }
        C46471f.m146418a(reader, "impressionAnalytics");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull AffiliatesToolboxMenuSuccessResponseFragment value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("toolboxButton");
        C46463b.m146339c(C59860k.f237925a, true).toJson(writer, customScalarAdapters, value.getToolboxButton());
        writer.mo193593r0("toolboxCoachMark");
        C46463b.m146339c(C59861l.f237928a, true).toJson(writer, customScalarAdapters, value.getToolboxCoachMark());
        writer.mo193593r0("menu");
        C46463b.m146339c(C59859j.f237922a, true).toJson(writer, customScalarAdapters, value.getMenu());
        writer.mo193593r0("impressionAnalytics");
        C46463b.m146337a(C46463b.m146339c(C59858i.f237919a, true)).toJson(writer, customScalarAdapters, value.m187114a());
    }
}
