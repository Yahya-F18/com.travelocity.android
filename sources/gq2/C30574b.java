package gq2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import l10.EGDSSearchPlaybackFragment;
import org.jetbrains.annotations.NotNull;
import re.EgdsTextGraphicFragment;

/* compiled from: FocusedSearchPlaybackUtils.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001b\u0010\u0004\u001a\u0004\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m122960d2 = {"Ll10/v0;", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "Lre/ju;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ll10/v0;I)Lre/ju;", "search-tools_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: gq2.b */
/* loaded from: classes2.dex */
public final class C30574b {
    /* renamed from: a */
    public static final EgdsTextGraphicFragment m91259a(@NotNull EGDSSearchPlaybackFragment eGDSSearchPlaybackFragment, int i14) {
        Intrinsics.checkNotNullParameter(eGDSSearchPlaybackFragment, "<this>");
        EGDSSearchPlaybackFragment.Secondary secondary = (EGDSSearchPlaybackFragment.Secondary) CollectionsKt.m123365x0(eGDSSearchPlaybackFragment.m134585f(), i14);
        if (secondary != null) {
            return secondary.getEgdsTextGraphicFragment();
        }
        return null;
    }
}
