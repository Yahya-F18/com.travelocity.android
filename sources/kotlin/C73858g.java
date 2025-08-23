package kotlin;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.EnumC73855f;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import sy.PropertyExperimental;

/* compiled from: LodgingTemplate.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0005\u001a\u00020\u0004*\u00020\u0001¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Lsy/ej;", "Ltp1/f;", "b", "(Lsy/ej;)Ltp1/f;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ltp1/f;)Z", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tp1.g */
/* loaded from: classes18.dex */
public final class C73858g {
    /* renamed from: a */
    public static final boolean m232955a(@NotNull EnumC73855f enumC73855f) {
        Intrinsics.checkNotNullParameter(enumC73855f, "<this>");
        return enumC73855f == EnumC73855f.f298397h;
    }

    @NotNull
    /* renamed from: b */
    public static final EnumC73855f m232956b(@NotNull PropertyExperimental propertyExperimental) {
        Intrinsics.checkNotNullParameter(propertyExperimental, "<this>");
        EnumC73855f.Companion companion = EnumC73855f.INSTANCE;
        String templateName = propertyExperimental.getExperimental().getPageLayoutExperimentalFeature().getTemplateName();
        if (templateName == null) {
            templateName = "";
        }
        return companion.m232951a(templateName);
    }
}
