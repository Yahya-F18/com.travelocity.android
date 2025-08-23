package mw1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import nw1.CardData;
import org.jetbrains.annotations.NotNull;

/* compiled from: HelpFeedback.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0001\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000b\u001a\u0004\b\u000e\u0010\rR\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006¢\u0006\f\n\u0004\b\f\u0010\u000f\u001a\u0004\b\n\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Lmw1/w;", "", "", "toolbarTitle", "headingDescription", "", "Lnw1/a;", "cardsData", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/lang/String;", "b", "Ljava/util/List;", "()Ljava/util/List;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: mw1.w */
/* loaded from: classes18.dex */
public final class C53316w {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String toolbarTitle;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final String headingDescription;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final List<CardData> cardsData;

    public C53316w(@NotNull String toolbarTitle, @NotNull String headingDescription, @NotNull List<CardData> cardsData) {
        Intrinsics.checkNotNullParameter(toolbarTitle, "toolbarTitle");
        Intrinsics.checkNotNullParameter(headingDescription, "headingDescription");
        Intrinsics.checkNotNullParameter(cardsData, "cardsData");
        this.toolbarTitle = toolbarTitle;
        this.headingDescription = headingDescription;
        this.cardsData = cardsData;
    }

    @NotNull
    /* renamed from: a */
    public final List<CardData> m167131a() {
        return this.cardsData;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getHeadingDescription() {
        return this.headingDescription;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getToolbarTitle() {
        return this.toolbarTitle;
    }
}
