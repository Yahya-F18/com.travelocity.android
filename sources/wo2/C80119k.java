package wo2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsBasicLocalizedText;
import ge.EgdsButton;
import ge.EgdsLocalizedText;
import gq2.C30573a;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import l10.EGDSSearchPlaybackFragment;
import org.jetbrains.annotations.NotNull;

/* compiled from: FallbackSearchPlaybackFieldData.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Lwo2/k;", "", "<init>", "()V", "Ll10/v0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ll10/v0;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wo2.k */
/* loaded from: classes2.dex */
public final class C80119k {
    @NotNull
    /* renamed from: a */
    public final EGDSSearchPlaybackFragment m253100a() {
        return new EGDSSearchPlaybackFragment(new EGDSSearchPlaybackFragment.Primary("", "", null), new EGDSSearchPlaybackFragment.PrimaryTemplate("", new EgdsLocalizedText("", new EgdsBasicLocalizedText(null, C41063f.m123527n(), "", ""), null, null)), C41063f.m123521h(C30573a.f114240a.m91256b("2 travelers")), new EGDSSearchPlaybackFragment.ShowAction("", new EGDSSearchPlaybackFragment.OnEGDSShowSearchFormAction("Click to expand search form", new EGDSSearchPlaybackFragment.Analytics("Search form expanded", "App.Hotels.Playback.Show.Button.Clicked"), new EGDSSearchPlaybackFragment.Icon("icon__mode_edit", "mode_edit"))), new EGDSSearchPlaybackFragment.HideButton("", new EgdsButton("", "Click to collapse search form", false, null, "Close", new EgdsButton.Analytics("ClientSideAnalytics", new ClientSideAnalytics("Search form collapsed", "App.Hotels.Playback.Hide.Button.Clicked", null)))));
    }
}
