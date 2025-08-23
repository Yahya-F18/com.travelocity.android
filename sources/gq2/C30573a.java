package gq2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsBasicLocalizedText;
import ge.EgdsButton;
import ge.EgdsLocalizedText;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import l10.EGDSSearchPlaybackFragment;
import org.jetbrains.annotations.NotNull;
import re.EgdsTextGraphicFragment;
import re.IconFragment;

/* compiled from: FallbackFocusedSearchPlaybackData.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ-\u0010\f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lgq2/a;", "", "<init>", "()V", "", "secondaryText", "Ll10/v0$h;", "b", "(Ljava/lang/String;)Ll10/v0$h;", "accessibilityText", "secondaryIconDescription", "secondaryIconToken", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ll10/v0$h;", "", "useIcons", "Ll10/v0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Z)Ll10/v0;", "d", "(Z)Ll10/v0$h;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: gq2.a */
/* loaded from: classes2.dex */
public final class C30573a {

    /* renamed from: a */
    @NotNull
    public static final C30573a f114240a = new C30573a();

    @NotNull
    /* renamed from: a */
    public final EGDSSearchPlaybackFragment.Secondary m91255a(@NotNull String secondaryText, @NotNull String accessibilityText, @NotNull String secondaryIconDescription, @NotNull String secondaryIconToken) {
        Intrinsics.checkNotNullParameter(secondaryText, "secondaryText");
        Intrinsics.checkNotNullParameter(accessibilityText, "accessibilityText");
        Intrinsics.checkNotNullParameter(secondaryIconDescription, "secondaryIconDescription");
        Intrinsics.checkNotNullParameter(secondaryIconToken, "secondaryIconToken");
        return new EGDSSearchPlaybackFragment.Secondary("", new EgdsTextGraphicFragment("", new EgdsTextGraphicFragment.OnEGDSGraphicText(secondaryText, accessibilityText, new EgdsTextGraphicFragment.Graphic("", new IconFragment(secondaryIconDescription, secondaryIconToken, secondaryIconToken, null, null, null, null, null))), null, null, null));
    }

    @NotNull
    /* renamed from: b */
    public final EGDSSearchPlaybackFragment.Secondary m91256b(@NotNull String secondaryText) {
        Intrinsics.checkNotNullParameter(secondaryText, "secondaryText");
        return new EGDSSearchPlaybackFragment.Secondary("", new EgdsTextGraphicFragment("", new EgdsTextGraphicFragment.OnEGDSGraphicText(secondaryText, secondaryText, new EgdsTextGraphicFragment.Graphic("", null)), new EgdsTextGraphicFragment.OnEGDSPlainText(secondaryText, secondaryText), null, null));
    }

    @NotNull
    /* renamed from: c */
    public final EGDSSearchPlaybackFragment m91257c(boolean useIcons) {
        return new EGDSSearchPlaybackFragment(new EGDSSearchPlaybackFragment.Primary("", "", null), new EGDSSearchPlaybackFragment.PrimaryTemplate("", new EgdsLocalizedText("", new EgdsBasicLocalizedText(null, C41063f.m123527n(), "", ""), null, null)), C41063f.m123521h(m91258d(useIcons)), new EGDSSearchPlaybackFragment.ShowAction("", new EGDSSearchPlaybackFragment.OnEGDSShowSearchFormAction("Click to expand search form", new EGDSSearchPlaybackFragment.Analytics("Search form expanded", "App.Hotels.Playback.Show.Button.Clicked"), new EGDSSearchPlaybackFragment.Icon("icon__mode_edit", "mode_edit"))), new EGDSSearchPlaybackFragment.HideButton("", new EgdsButton("", "Click to collapse search form", false, null, "Close", new EgdsButton.Analytics("ClientSideAnalytics", new ClientSideAnalytics("Search form collapsed", "Web.Hotels.Playback.Hide.Button.Clicked", null)))));
    }

    /* renamed from: d */
    public final EGDSSearchPlaybackFragment.Secondary m91258d(boolean useIcons) {
        return useIcons ? m91255a("2", "2 travelers", "Person icon", "icon__person") : m91256b("2 travelers");
    }
}
